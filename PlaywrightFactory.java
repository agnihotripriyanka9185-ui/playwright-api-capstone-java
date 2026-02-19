package base;

import com.microsoft.playwright.*;

public class PlaywrightFactory {

    public static APIRequestContext getRequest() {
        Playwright playwright = Playwright.create();

        return playwright.request().newContext(
                new APIRequest.NewContextOptions()
                        .setBaseURL("https://reqres.in/api")
        );
    }
}
