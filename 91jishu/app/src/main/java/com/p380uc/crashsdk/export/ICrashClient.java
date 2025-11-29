package com.p380uc.crashsdk.export;

import java.io.File;

/* renamed from: com.uc.crashsdk.export.ICrashClient */
/* loaded from: classes.dex */
public interface ICrashClient {
    public static final int EVENT_TYPE_ADD_CRASH_STATS = 3;

    /* renamed from: EVENT_TYPE_CLIENT_PROCESS_LOG_GENERATED */
    public static final int f25986xaa910d10 = 4;
    public static final int EVENT_TYPE_CRASH_RESTARTING = 2;
    public static final int EVENT_TYPE_LOG_GENERATED = 1;

    void onAddCrashStats(String str, int i, int i2);

    File onBeforeUploadLog(File file);

    void onClientProcessLogGenerated(String str, File file, String str2);

    void onCrashRestarting(boolean z);

    String onGetCallbackInfo(String str, boolean z);

    void onLogGenerated(File file, String str);
}
