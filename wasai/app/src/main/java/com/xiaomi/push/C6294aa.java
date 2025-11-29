package com.xiaomi.push;

import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import android.util.Log;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import java.io.File;

/* renamed from: com.xiaomi.push.aa */
/* loaded from: classes2.dex */
public class C6294aa {
    /* renamed from: a */
    public static long m2705a() {
        File externalStorageDirectory;
        if (!m2703b() && (externalStorageDirectory = Environment.getExternalStorageDirectory()) != null && !TextUtils.isEmpty(externalStorageDirectory.getPath())) {
            try {
                StatFs statFs = new StatFs(externalStorageDirectory.getPath());
                return statFs.getBlockSize() * (statFs.getAvailableBlocks() - 4);
            } catch (Throwable unused) {
            }
        }
        return 0L;
    }

    /* renamed from: a */
    public static boolean m2704a() {
        try {
            return Environment.getExternalStorageState().equals("removed");
        } catch (Exception e) {
            AbstractC6188c.m3170a(e);
            return true;
        }
    }

    /* renamed from: b */
    public static boolean m2703b() {
        try {
            return true ^ Environment.getExternalStorageState().equals("mounted");
        } catch (Exception e) {
            Log.e("XMPush-", "check SDCard is busy: " + e);
            return true;
        }
    }

    /* renamed from: c */
    public static boolean m2702c() {
        return m2705a() <= 102400;
    }

    /* renamed from: d */
    public static boolean m2701d() {
        return !m2703b() && !m2702c() && !m2704a();
    }
}
