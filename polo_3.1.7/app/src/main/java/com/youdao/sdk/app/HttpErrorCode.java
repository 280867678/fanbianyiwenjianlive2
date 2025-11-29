package com.youdao.sdk.app;

/* loaded from: classes2.dex */
public enum HttpErrorCode {
    EMPTY_RESPONSE("Server returned empty response."),
    UNSPECIFICERROR("unspecified error occured."),
    REQUEST_ERROR("http request error.");
    
    public final int code;
    public final String message;

    HttpErrorCode(String str) {
        this.message = str;
        this.code = 0;
    }

    public int getCode() {
        return this.code;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.message;
    }

    HttpErrorCode(String str, int i2) {
        this.message = str;
        this.code = i2;
    }
}
