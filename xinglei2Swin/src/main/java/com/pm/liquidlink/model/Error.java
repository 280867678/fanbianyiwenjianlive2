package com.pm.liquidlink.model;

public class Error {
    public static final int DATA_ERROR = -5;
    public static final int INIT_ERROR = -12;
    public static final int INIT_FAIL = -11;
    @Deprecated
    public static final int INVALID_INSTALL = -6;
    @Deprecated
    public static final int INVALID_INTENT = -7;
    public static final int NETWORK_NULL = -10;
    public static final int REQUEST_ERROR = -2;
    public static final int REQUEST_FAIL = -1;
    public static final int STATS_DISABLE = -20;
    public static final int TIMEOUT = -4;
    private int a;
    private String b;

    public Error(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public int getErrorCode() {
        return this.a;
    }

    public String getErrorMsg() {
        return this.b;
    }

    public void setErrorCode(int i) {
        this.a = i;
    }

    public void setErrorMsg(String str) {
        this.b = str;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Error{errorCode=");
        stringBuilder.append(this.a);
        stringBuilder.append(", errorMsg='");
        stringBuilder.append(this.b);
        stringBuilder.append('\'');
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
