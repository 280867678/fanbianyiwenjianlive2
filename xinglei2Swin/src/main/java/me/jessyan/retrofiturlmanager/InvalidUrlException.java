package me.jessyan.retrofiturlmanager;

import android.text.TextUtils;

public class InvalidUrlException extends RuntimeException {
    public InvalidUrlException(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("You've configured an invalid url : ");
        if (TextUtils.isEmpty(str)) {
            str = "EMPTY_OR_NULL_URL";
        }
        stringBuilder.append(str);
        super(stringBuilder.toString());
    }
}
