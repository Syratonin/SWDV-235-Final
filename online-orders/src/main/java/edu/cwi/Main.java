package edu.cwi;

import static io.javalin.apibuilder.ApiBuilder.*;

import io.javalin.Javalin;
import io.javalin.http.UnauthorizedResponse;
import io.javalin.rendering.template.JavalinJte;

import gg.jte.ContentType;
import gg.jte.TemplateEngine;
import gg.jte.resolve.DirectoryCodeResolver;

import java.io.File;

public class Main {
    public static void main(String[] args) {

        var app = Javalin.create(config -> {

            config.fileRenderer(new JavalinJte(
                    TemplateEngine.create(
                            new DirectoryCodeResolver(
                                    new File("online-orders/src/main/resources/templates").toPath()),
                            ContentType.Html)));

            config.staticFiles.add("/public");

            config.routes.beforeMatched(ctx -> {

                if (ctx.routeRoles().isEmpty()) {
                    return;
                }

                String role = ctx.cookieStore().get("user-role");

                if (role == null) {
                    throw new UnauthorizedResponse();
                }

                AppRole appRole;

                try {
                    appRole = AppRole.valueOf(role);
                } catch (IllegalArgumentException e) {
                    throw new UnauthorizedResponse();
                }

                if (!ctx.routeRoles().contains(appRole)) {
                    throw new UnauthorizedResponse();
                }
            });

            config.routes.exception(
                    io.javalin.http.UnauthorizedResponse.class,
                    (e, ctx) -> ctx.redirect("/unauthorized.html"));

            config.routes.apiBuilder(() -> {

                OrdersController ordersController = new OrdersController();

                get("/", ctx -> ctx.redirect("/login.html"));

                post("/register", UsersController::create);
                post("/login", AuthController::authenticate);
                post("/logout", AuthController::logout);

                get("/orders", ordersController::getAll,
                        AppRole.CUSTOMER, AppRole.ADMIN);

                post("/orders", ordersController::create,
                        AppRole.CUSTOMER, AppRole.ADMIN);

                get("/orders/{id}", ctx -> ordersController.getOne(ctx, ctx.pathParam("id")),
                        AppRole.CUSTOMER, AppRole.ADMIN);

                post("/orders/{id}/items", ordersController::createOrderItem,
                        AppRole.CUSTOMER, AppRole.ADMIN);

                delete("/orders/{id}/items/{itemId}",
                        ordersController::deleteOrderItem,
                        AppRole.CUSTOMER, AppRole.ADMIN);

            });

        }).start(7070);
    }
}