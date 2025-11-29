package com.tencent.qcloud.core.logger;

import android.text.TextUtils;
import android.util.Log;

/* loaded from: classes2.dex */
public final class AndroidLogcatAdapter implements LogAdapter {
    /* renamed from: d */
    private int m12419d(String str, String str2, Throwable th) {
        if (th == null) {
            return Log.d(str, str2);
        }
        return Log.d(str, str2, th);
    }

    /* renamed from: e */
    private int m12418e(String str, String str2, Throwable th) {
        if (th == null) {
            return Log.e(str, str2);
        }
        return Log.e(str, str2, th);
    }

    /* renamed from: i */
    private int m12417i(String str, String str2, Throwable th) {
        if (th == null) {
            return Log.i(str, str2);
        }
        return Log.i(str, str2, th);
    }

    /* renamed from: v */
    private int m12416v(String str, String str2, Throwable th) {
        if (th == null) {
            return Log.v(str, str2);
        }
        return Log.v(str, str2, th);
    }

    /* renamed from: w */
    private int m12415w(String str, String str2, Throwable th) {
        if (th == null) {
            return Log.w(str, str2);
        }
        return Log.w(str, str2, th);
    }

    @Override // com.tencent.qcloud.core.logger.LogAdapter
    public boolean isLoggable(int i, String str) {
        if (TextUtils.isEmpty(str) || str.length() >= 23) {
            return false;
        }
        return Log.isLoggable(str, i);
    }

    @Override // com.tencent.qcloud.core.logger.LogAdapter
    public void log(int i, String str, String str2, Throwable th) {
        if (i == 2) {
            m12416v(str, str2, th);
        } else if (i == 3) {
            m12419d(str, str2, th);
        } else if (i == 4) {
            m12417i(str, str2, th);
        } else if (i == 5) {
            m12415w(str, str2, th);
        } else if (i == 6) {
            m12418e(str, str2, th);
        }
    }
}
