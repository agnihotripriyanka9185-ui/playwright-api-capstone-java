package tests;

import base.BaseTest;
import com.microsoft.playwright.*;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UserTests extends BaseTest {

    @Test
    public void getUserById() {

        APIResponse response = request.get("/users/2");
        Assert.assertEquals(response.status(), 200);

        JSONObject json = new JSONObject(response.text());
        Assert.assertEquals(json.getJSONObject("data").getInt("id"), 2);

        Assert.assertTrue(response.headers().get("content-type")
                .contains("application/json"));
    }

    @Test
    public void createUserPositive() {

        String body = "{\"name\":\"Priyanka\",\"job\":\"QA\"}";

        APIResponse response = request.post("/users",
                RequestOptions.create().setData(body));

        Assert.assertEquals(response.status(), 201);
    }

    @Test
    public void createUserNegative() {

        APIResponse response = request.post("/users",
                RequestOptions.create().setData("{}"));

        Assert.assertTrue(response.status() >= 400);
    }
}
