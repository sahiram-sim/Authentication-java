package org.example.authentication.utils;

import java.util.UUID;

public class Usertoken {

    public static String generateUserToken(String email) {
        return UUID.randomUUID().toString();
    }
}
