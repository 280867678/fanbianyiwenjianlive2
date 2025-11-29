package com.tencent.qcloud.core.logger;

import android.text.TextUtils;
import android.util.Log;

/* loaded from: classes2.dex */
public final class AndroidLogcatAdapter implements LogAdapter {
    private int d(String str, String str2, Throwable th) {
        if (th == null) {
            return Log.d(str, str2);
        }
        return Log.d(str, str2, th);
    }

    private int e(String str, String str2, Throwable th) {
        if (th == null) {
            return Log.e(str, str2);
        }
        return Log.e(str, str2, th);
    }

    private int i(String str, String str2, Throwable th) {
        if (th == null) {
            return Log.i(str, str2);
        }
        return Log.i(str, str2, th);
    }

    private int v(String str, String str2, Throwable th) {
        if (th == null) {
            return Log.v(str, str2);
        }
        return Log.v(str, str2, th);
    }

    private int w(String str, String str2, Throwable th) {
        if (th == null) {
            return Log.w(str, str2);
        }
        return Log.w(str, str2, th);
    }

    @Override // com.tencent.qcloud.core.logger.LogAdapter
    public boolean isLoggable(int i2, String str) {
        if (TextUtils.isEmpty(str) || str.length() >= 23) {
            return false;
        }
        return Log.isLoggable(str, i2);
    }

    @Override // com.tencent.qcloud.core.logger.LogAdapter
    public void log(int i2, String str, String str2, Throwable th) {
        if (i2 == 2) {
            v(str, str2, th);
        } else if (i2 == 3) {
            d(str, str2, th);
        } else if (i2 == 4) {
            i(str, str2, th);
        } else if (i2 == 5) {
            w(str, str2, th);
        } else if (i2 == 6) {
            e(str, str2, th);
        }
    }
}
