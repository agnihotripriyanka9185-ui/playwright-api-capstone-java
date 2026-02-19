package base;

import com.microsoft.playwright.APIRequestContext;
import org.testng.annotations.BeforeClass;

public class BaseTest {

    protected APIRequestContext request;

    @BeforeClass
    public void setup() {
        request = PlaywrightFactory.getRequest();
    }
}
