package com.p054pm.liquidlink.model;

/* renamed from: com.pm.liquidlink.model.Error */
/* loaded from: classes7.dex */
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

    /* renamed from: a */
    private int f1498a;

    /* renamed from: b */
    private String f1499b;

    public Error() {
    }

    public Error(int i, String str) {
        this.f1498a = i;
        this.f1499b = str;
    }

    public int getErrorCode() {
        return this.f1498a;
    }

    public String getErrorMsg() {
        return this.f1499b;
    }

    public void setErrorCode(int i) {
        this.f1498a = i;
    }

    public void setErrorMsg(String str) {
        this.f1499b = str;
    }

    public String toString() {
        return "Error{errorCode=" + this.f1498a + ", errorMsg='" + this.f1499b + "'}";
    }
}
