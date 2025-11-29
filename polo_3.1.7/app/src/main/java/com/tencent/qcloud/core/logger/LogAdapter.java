package com.tencent.qcloud.core.logger;

/* loaded from: classes2.dex */
public interface LogAdapter {
    boolean isLoggable(int i2, String str);

    void log(int i2, String str, String str2, Throwable th);
}
