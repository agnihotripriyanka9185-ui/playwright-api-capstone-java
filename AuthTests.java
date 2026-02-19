package tests;

import base.BaseTest;
import com.microsoft.playwright.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AuthTests extends BaseTest {

    @Test
    public void loginPositive() {
        APIResponse response = request.post("/login",
                RequestOptions.create()
                        .setData("{\"email\":\"eve.holt@reqres.in\",\"password\":\"cityslicka\"}")
        );

        Assert.assertEquals(response.status(), 200);
        Assert.assertTrue(response.text().contains("token"));
    }

    @Test
    public void loginNegative() {
        APIResponse response = request.post("/login",
                RequestOptions.create()
                        .setData("{\"email\":\"peter@klaven\"}")
        );

        Assert.assertEquals(response.status(), 400);
    }
}
