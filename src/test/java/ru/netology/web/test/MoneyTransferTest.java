package ru.netology.web.test;


import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.netology.web.data.DataHelper;
import ru.netology.web.page.DashboardPage;
import static org.junit.jupiter.api.Assertions.assertAll;
import static ru.netology.web.data.DataHelper.generateValidAmount;
import static ru.netology.web.data.DataHelper.*;




public class MoneyTransferTest {

        DashboardPage dashboardPage;
        CardInfo firstCardInfo;
        CardInfo secondCardInfo;
        int firstCardBalance;
        int secondCardBalance;


        @BeforeEach
        void setup() {
                var loginPage = Selenide.open("http://localhost:9999", loginPage.class);
                var authInfo = DataHelper.getAuthInfo();
                var verificationPage = loginPage.validLogin(authInfo);
                var verificationCode = DataHelper.getVerificationCode();
                dashboardPage = verificationPage.validVerify(verificationCode);
                firstCardInfo = DataHelper.getFirstCardInfo();
                secondCardInfo = DataHelper.getSecondCardInfo();
                firstCardBalance = dashboardPage.getCardBalance(firstCardInfo);
                secondCardBalance = dashboardPage.getCardBalance(secondCardInfo);
        }


        @Test
        void shouldTransferFromFirstToSecond() {
                var amount = generateValidAmount(firstCardBalance);
                var expectedBalanceFirstCard = firstCardBalance - amount;
                var expectedBalanceSecondCard = secondCardBalance + amount;
                var transferPage = dashboardPage.selectCardToTransfer(secondCardInfo);
                dashboardPage = transferPage.makeValidTransfer(String.valueOf(amount), firstCardInfo);
                //dashboardPage.reloadDashboardPage();
                assertAll(
                        () -> dashboardPage.chechCardBalance(firstCardInfo, expectedBalanceFirstCard),
                        () -> dashboardPage.chechCardBalance(secondCardInfo, expectedBalanceSecondCard)

                );
        }




}


