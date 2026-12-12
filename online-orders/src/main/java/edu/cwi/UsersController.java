package edu.cwi;

import edu.cwi.data.User;
import edu.cwi.data.UserMapper;
import edu.cwi.data.MyBatisConfiguration;

import io.javalin.http.Context;

import org.apache.ibatis.session.SqlSession;

import org.mindrot.jbcrypt.BCrypt;

public class UsersController {

    public static void create(Context ctx) {

        try (SqlSession session = MyBatisConfiguration.getSqlSessionFactory().openSession()) {

            UserMapper mapper = session.getMapper(UserMapper.class);

            User user = ctx.bodyAsClass(User.class);

            if (mapper.usernameExists(user.getUsername()) > 0) {
                ctx.status(409).result("Username already exists");
                return;
            }

            String hashedPassword = BCrypt.hashpw(user.getPassword(), BCrypt.gensalt());

            user.setPassword(hashedPassword);
            user.setRole("CUSTOMER");
            mapper.insert(user);
            session.commit();

            ctx.cookieStore().set("user-id", user.getId());
            ctx.cookieStore().set("user-role", user.getRole());

            ctx.redirect("/orders");
        }
    }

    public User authenticateUser(Context ctx, String username, String password) {

        try (SqlSession session = MyBatisConfiguration.getSqlSessionFactory().openSession()) {

            UserMapper mapper = session.getMapper(UserMapper.class);

            User user = mapper.getByUsername(username);

            if (user != null) {

                if (BCrypt.checkpw(password, user.getPassword())) {
                    return user;
                }
            }

            return null;
        }
    }
}