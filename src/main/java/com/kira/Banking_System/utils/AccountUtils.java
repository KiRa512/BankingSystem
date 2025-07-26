package com.kira.Banking_System.utils;

import java.time.Year;

public class AccountUtils {

    // User-related codes
    public static final String USER_ALREADY_EXISTS_CODE = "100";
    public static final String USER_ALREADY_EXISTS_MESSAGE = "A user with this email already exists";

    public static final String USER_CREATED_SUCCESSFULLY_CODE = "101";
    public static final String USER_CREATED_SUCCESSFULLY_MESSAGE = "User created successfully";

    public static final String USER_NOT_FOUND_CODE = "104";
    public static final String USER_NOT_FOUND_MESSAGE = "No user found with the provided email";

    public static final String USERS_NOT_FOUND_CODE = "105";
    public static final String USERS_NOT_FOUND_MESSAGE = "No users found in the system";

    // Account operation codes
    public static final String ACCOUNT_CREDIT_SUCCESS_CODE = "200";
    public static final String ACCOUNT_CREDIT_SUCCESS_MESSAGE = "Account credited successfully";

    public static final String INSUFFICIENT_FUNDS_CODE = "402";
    public static final String INSUFFICIENT_FUNDS_MESSAGE = "Insufficient funds for this transaction";



    public static String generateAccountNumber() {
        return Year.now() + String.valueOf(System.currentTimeMillis()).substring(5);
    }
}
