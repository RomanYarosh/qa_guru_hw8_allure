import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Selectors.withText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.logevents.SelenideLogger.step;

public class GithubIssueTest {

    @BeforeAll
    static void configureEnv() {
        Configuration.browserSize = "1920x1080";
        Configuration.pageLoadStrategy = "eager";
    }

    @Test
    @Owner("Roman")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("Проверка названия Issue в репозитории (Selenide)")
    public void testIssueName() {
        SelenideLogger.addListener("allure", new AllureSelenide());

        open("https://github.com/RomanYarosh/qa_guru_hw8_allure");
        $("#issues-tab").click();
        $(withText("Test_1")).should(exist);
    }

    private final static String REPOSITORY = "RomanYarosh/qa_guru_hw8_allure";
    private final static String ISSUE_NAME = "Test_1";

    @Test
    @Owner("Roman")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("Проверка названия Issue в репозитории (Лябмда)")
    public void testIssueNameLambda() {
        SelenideLogger.addListener("allure", new AllureSelenide());

        step("Открываем главную страницу репозитория " + REPOSITORY, () -> {
            open("https://github.com/" + REPOSITORY);
        });

        step("Переходим на вкладку Issues", () -> {
            $("#issues-tab").click();
        });

        step("Проверяем наличие Issue с названием " + ISSUE_NAME, () -> {
            $(withText(ISSUE_NAME)).should(exist);
        });
    }

    @Test
    @Owner("Roman")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("Проверка названия Issue в репозитории (аннотация @Step)")
    public void testIssueNameSteps() {
        SelenideLogger.addListener("allure", new AllureSelenide());

        WebSteps steps = new WebSteps();

        steps.openRepositoryPage(REPOSITORY);
        steps.openIssuesTab();
        steps.shouldSeeIssueWithTitle(ISSUE_NAME);
    }
}
