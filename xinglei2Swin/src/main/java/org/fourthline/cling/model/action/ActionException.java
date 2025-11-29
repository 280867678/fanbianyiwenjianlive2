package org.fourthline.cling.model.action;

import org.fourthline.cling.model.types.ErrorCode;

public class ActionException extends Exception {
    private int errorCode;

    public ActionException(int i, String str) {
        super(str);
        this.errorCode = i;
    }

    public ActionException(int i, String str, Throwable th) {
        super(str, th);
        this.errorCode = i;
    }

    public ActionException(ErrorCode errorCode) {
        this(errorCode.getCode(), errorCode.getDescription());
    }

    public ActionException(ErrorCode errorCode, String str) {
        this(errorCode, str, true);
    }

    public ActionException(ErrorCode errorCode, String str, boolean z) {
        int code = errorCode.getCode();
        if (z) {
            z = new StringBuilder();
            z.append(errorCode.getDescription());
            z.append(". ");
            z.append(str);
            z.append(".");
            str = z.toString();
        }
        this(code, str);
    }

    public ActionException(ErrorCode errorCode, String str, Throwable th) {
        int code = errorCode.getCode();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(errorCode.getDescription());
        stringBuilder.append(". ");
        stringBuilder.append(str);
        stringBuilder.append(".");
        this(code, stringBuilder.toString(), th);
    }

    public int getErrorCode() {
        return this.errorCode;
    }
}
