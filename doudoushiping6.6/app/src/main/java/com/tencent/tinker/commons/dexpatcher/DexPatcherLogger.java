package com.tencent.tinker.commons.dexpatcher;

/* loaded from: classes5.dex */
public final class DexPatcherLogger {
    private IDexPatcherLogger loggerImpl = null;

    /* loaded from: classes5.dex */
    public interface IDexPatcherLogger {
        /* renamed from: d */
        void m26433d(String str);

        /* renamed from: e */
        void m26432e(String str);

        /* renamed from: i */
        void m26431i(String str);

        /* renamed from: v */
        void m26430v(String str);

        /* renamed from: w */
        void m26429w(String str);
    }

    public IDexPatcherLogger getLoggerImpl() {
        return this.loggerImpl;
    }

    public void setLoggerImpl(IDexPatcherLogger iDexPatcherLogger) {
        this.loggerImpl = iDexPatcherLogger;
    }

    /* renamed from: v */
    public void m26435v(String str, String str2, Object... objArr) {
        if (this.loggerImpl != null) {
            String str3 = "[V][" + str + "] " + str2;
            IDexPatcherLogger iDexPatcherLogger = this.loggerImpl;
            if (!(objArr == null || objArr.length == 0)) {
                str3 = String.format(str3, objArr);
            }
            iDexPatcherLogger.m26430v(str3);
        }
    }

    /* renamed from: d */
    public void m26438d(String str, String str2, Object... objArr) {
        if (this.loggerImpl != null) {
            String str3 = "[D][" + str + "] " + str2;
            IDexPatcherLogger iDexPatcherLogger = this.loggerImpl;
            if (!(objArr == null || objArr.length == 0)) {
                str3 = String.format(str3, objArr);
            }
            iDexPatcherLogger.m26433d(str3);
        }
    }

    /* renamed from: i */
    public void m26436i(String str, String str2, Object... objArr) {
        if (this.loggerImpl != null) {
            String str3 = "[I][" + str + "] " + str2;
            IDexPatcherLogger iDexPatcherLogger = this.loggerImpl;
            if (!(objArr == null || objArr.length == 0)) {
                str3 = String.format(str3, objArr);
            }
            iDexPatcherLogger.m26431i(str3);
        }
    }

    /* renamed from: w */
    public void m26434w(String str, String str2, Object... objArr) {
        if (this.loggerImpl != null) {
            String str3 = "[W][" + str + "] " + str2;
            IDexPatcherLogger iDexPatcherLogger = this.loggerImpl;
            if (!(objArr == null || objArr.length == 0)) {
                str3 = String.format(str3, objArr);
            }
            iDexPatcherLogger.m26429w(str3);
        }
    }

    /* renamed from: e */
    public void m26437e(String str, String str2, Object... objArr) {
        if (this.loggerImpl != null) {
            String str3 = "[E][" + str + "] " + str2;
            IDexPatcherLogger iDexPatcherLogger = this.loggerImpl;
            if (!(objArr == null || objArr.length == 0)) {
                str3 = String.format(str3, objArr);
            }
            iDexPatcherLogger.m26432e(str3);
        }
    }
}
