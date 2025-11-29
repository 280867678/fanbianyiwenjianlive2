package com.tencent.cos.xml.model.tag.eventstreaming;

/* loaded from: classes2.dex */
public class SelectObjectContentEventException extends Exception {
    public String errorCode;
    public String errorMessage;

    public SelectObjectContentEventException(String str) {
        super(str);
    }

    public String getErrorCode() {
        return this.errorCode;
    }

    public String getErrorMessage() {
        return this.errorMessage;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return super.getMessage();
    }

    public void setErrorCode(String str) {
        this.errorCode = str;
    }

    public void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public SelectObjectContentEventException(String str, Exception exc) {
        super(str, exc);
    }
}
