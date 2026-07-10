package com.qsp.util;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ValidateDataUtil {

    private final String nameRegex =
            "^[A-Za-z]+(?: [A-Za-z]+)*$";

    private final String ageRegex =
            "^(120|1[01][0-9]|[1-9][0-9]?|0)$";

    private final String emailRegex =
            "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

    private final String passwordRegex =
            "^(?=.*[!@#$%^&*()_+=\\[\\]{};':\"\\\\|,.<>/?-]).{4,}$";
    private final String idRegex="^[1-9][0-9]*$";
    
    

    private final Pattern namePattern =Pattern.compile(nameRegex);
            

    private final Pattern agePattern = Pattern.compile(ageRegex);
           

    private final Pattern emailPattern =Pattern.compile(emailRegex);
            

    private final Pattern passwordPattern =Pattern.compile(passwordRegex);
    private final Pattern idPattern=Pattern.compile(idRegex);
            
    
    

    private final Matcher nameMatcher =
            namePattern.matcher(nameRegex);

    private final Matcher ageMatcher =
            agePattern.matcher(ageRegex);

    private final Matcher emailMatcher =
            emailPattern.matcher(emailRegex);

    private final Matcher passwordMatcher =
            passwordPattern.matcher(passwordRegex);
    private final Matcher IdMatcher =
            idPattern.matcher(idRegex);

    public boolean ValidateName(String name) {
        Matcher nameMatcher = namePattern.matcher(name);
        return nameMatcher.matches();
    }

    public boolean ValidateAge(String age) {
        Matcher ageMatcher = agePattern.matcher(age);
        return ageMatcher.matches();
    }

    public boolean ValidateEmail(String email) {
        Matcher emailMatcher = emailPattern.matcher(email);
        return emailMatcher.matches();
    }

    public boolean ValidatePassword(String password) {
        Matcher passwordMatcher =passwordPattern.matcher(password);
             
        return passwordMatcher.matches();
    }

    public boolean validateId(String id) {
    	Matcher idMatcher=idPattern.matcher(id);
    	return idMatcher.matches();
    }
    private ValidateDataUtil() {

    }

    // Early initialization of the single instance
    private static final ValidateDataUtil instance =
            new ValidateDataUtil();

    // Public static method to globalize access
    public static ValidateDataUtil getValidateObject() {
        return instance;
    }
}