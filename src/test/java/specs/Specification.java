package specs;

import helpers.CustomAllureListener;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import static io.restassured.filter.log.LogDetail.BODY;
import static io.restassured.filter.log.LogDetail.STATUS;
import static io.restassured.http.ContentType.JSON;


public class Specification {

private static final String xApiKey = "reqres_a535a25592ef4af1ab2f0f81eee8a362";

public static RequestSpecification getListUsersRequestSpec = new RequestSpecBuilder()
        .addFilter(CustomAllureListener.withCustomTemplates())
        .addQueryParam("page", "2")
        .addHeader("x-api-key", xApiKey)
        .setBasePath("/api/users")
        .build();

    public static ResponseSpecification getStatus200 = new ResponseSpecBuilder()
            .expectStatusCode(200)
            .log(STATUS)
            .log(BODY)
            .build();

    public static ResponseSpecification getStatus201 = new ResponseSpecBuilder()
            .expectStatusCode(201)
            .log(STATUS)
            .log(BODY)
            .build();

    public static ResponseSpecification getStatus204 = new ResponseSpecBuilder()
            .expectStatusCode(204)
            .log(STATUS)
            .log(BODY)
            .build();

    public static RequestSpecification getUserByIdRequestSpec = new RequestSpecBuilder()
            .addFilter(CustomAllureListener.withCustomTemplates())
            .addHeader("x-api-key", xApiKey)
            .setContentType(JSON)
            .setBasePath("/api/users/1")
            .build();

    public static RequestSpecification registerUserRequestSpec = new RequestSpecBuilder()
           // .addFilter(CustomAllureListener.withCustomTemplates())
            .addHeader("x-api-key", xApiKey)
            .setContentType(JSON)
            .setBasePath("/api/users")
            .addFilter(CustomAllureListener.withCustomTemplates())
            .build();


    public static RequestSpecification changeDataByUserRequestSpec = new RequestSpecBuilder()
            //.addFilter(CustomAllureListener.withCustomTemplates())
            .addHeader("x-api-key", xApiKey)
            .setContentType(JSON)
            .setBasePath("/api/users/333")
            .addFilter(CustomAllureListener.withCustomTemplates())
            .build();

}
