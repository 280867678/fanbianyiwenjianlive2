package com.tencent.qcloud.core.common;

/* loaded from: classes2.dex */
public class QCloudClientException extends Exception {
    public static final long serialVersionUID = 1;

    public QCloudClientException(String str, Throwable th) {
        super(str, th);
    }

    public boolean isRetryable() {
        return true;
    }

    public QCloudClientException(String str) {
        super(str);
    }

    public QCloudClientException(Throwable th) {
        super(th);
    }
}
