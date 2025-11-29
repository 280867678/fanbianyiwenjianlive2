package com.one.cucumber.base.tinker;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Environment;
import android.os.StatFs;
import com.tencent.tinker.lib.util.TinkerLog;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;

/* renamed from: com.one.cucumber.base.tinker.d */
/* loaded from: classes3.dex */
public class C8861d {

    /* renamed from: a */
    public static final int f28795a = -20;

    /* renamed from: b */
    public static final int f28796b = -21;

    /* renamed from: c */
    public static final int f28797c = -22;

    /* renamed from: d */
    public static final int f28798d = -23;

    /* renamed from: e */
    public static final int f28799e = -24;

    /* renamed from: f */
    public static final String f28800f = "platform";

    /* renamed from: g */
    public static final int f28801g = 45;

    /* renamed from: h */
    private static final String f28802h = "Tinker.Utils";

    /* renamed from: i */
    private static boolean f28803i;

    /* renamed from: a */
    public static boolean m41480a() {
        return false;
    }

    /* renamed from: b */
    public static boolean m41474b() {
        return f28803i;
    }

    /* renamed from: a */
    public static void m41475a(boolean z) {
        f28803i = z;
    }

    /* renamed from: a */
    public static int m41478a(long j, int i) {
        if (m41480a()) {
            return -20;
        }
        if (i < 45) {
            return -22;
        }
        return !m41479a(j) ? -21 : 0;
    }

    /* renamed from: a */
    public static boolean m41476a(Throwable th) {
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            String className = stackTraceElement.getClassName();
            if (className != null && className.contains("de.robv.android.xposed.XposedBridge")) {
                return true;
            }
        }
        return false;
    }

    @Deprecated
    /* renamed from: a */
    public static boolean m41479a(long j) {
        long j2;
        long j3;
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            j2 = statFs.getAvailableBlocks() * statFs.getBlockSize();
            try {
                j3 = statFs.getBlockSize() * statFs.getBlockCount();
            } catch (Exception unused) {
                j3 = 0;
                return j3 == 0 ? false : false;
            }
        } catch (Exception unused2) {
            j2 = 0;
        }
        if (j3 == 0 && j2 > j) {
            return true;
        }
    }

    /* renamed from: b */
    public static String m41473b(Throwable th) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        PrintStream printStream = new PrintStream(byteArrayOutputStream);
        while (th.getCause() != null) {
            try {
                th = th.getCause();
            } finally {
                try {
                    byteArrayOutputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        th.printStackTrace(printStream);
        return m41477a(byteArrayOutputStream.toString());
    }

    /* renamed from: a */
    private static String m41477a(String str) {
        char[] charArray;
        boolean z;
        if (str == null || (charArray = str.toCharArray()) == null) {
            return null;
        }
        int i = 0;
        while (true) {
            if (i >= charArray.length) {
                z = false;
                break;
            } else if (charArray[i] > 127) {
                charArray[i] = 0;
                z = true;
                break;
            } else {
                i++;
            }
        }
        return z ? new String(charArray, 0, i) : str;
    }

    /* renamed from: com.one.cucumber.base.tinker.d$a */
    /* loaded from: classes3.dex */
    public static class C8862a {

        /* renamed from: com.one.cucumber.base.tinker.d$a$a */
        /* loaded from: classes3.dex */
        public interface AbstractC8864a {
            /* renamed from: a */
            void mo41472a();
        }

        public C8862a(Context context, final AbstractC8864a aVar) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            context.registerReceiver(new BroadcastReceiver() { // from class: com.one.cucumber.base.tinker.d.a.1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context2, Intent intent) {
                    AbstractC8864a aVar2;
                    String action = intent == null ? "" : intent.getAction();
                    TinkerLog.m26426i(C8861d.f28802h, "ScreenReceiver action [%s] ", action);
                    if ("android.intent.action.SCREEN_OFF".equals(action) && (aVar2 = aVar) != null) {
                        aVar2.mo41472a();
                    }
                    context2.unregisterReceiver(this);
                }
            }, intentFilter);
        }
    }
}
