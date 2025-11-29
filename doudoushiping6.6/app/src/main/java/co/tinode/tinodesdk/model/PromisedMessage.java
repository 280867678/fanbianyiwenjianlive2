package co.tinode.tinodesdk.model;

import java.io.Serializable;

/* loaded from: classes2.dex */
public class PromisedMessage implements Serializable {
    int errorCode;
    String message;

    public PromisedMessage(int i, String str) {
        this.errorCode = i;
        this.message = str;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public void setErrorCode(int i) {
        this.errorCode = i;
    }

    public String getMessage() {
        return this.message;
    }

    public void setMessage(String str) {
        this.message = str;
    }
}
