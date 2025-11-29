package com.xiaomi.push;

import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import android.util.Log;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import java.io.File;

/* renamed from: com.xiaomi.push.b */
/* loaded from: classes3.dex */
public class C16808b {
    /* renamed from: a */
    public static boolean m21324a() {
        try {
            return Environment.getExternalStorageState().equals("removed");
        } catch (Exception e) {
            AbstractC16662c.m22020a(e);
            return true;
        }
    }

    /* renamed from: b */
    public static boolean m21323b() {
        try {
            return true ^ Environment.getExternalStorageState().equals("mounted");
        } catch (Exception e) {
            Log.e("XMPush-", "check SDCard is busy: " + e);
            return true;
        }
    }

    /* renamed from: c */
    public static boolean m21322c() {
        return m21320e() <= 102400;
    }

    /* renamed from: d */
    public static boolean m21321d() {
        return !m21323b() && !m21322c() && !m21324a();
    }

    /* renamed from: e */
    public static long m21320e() {
        File externalStorageDirectory;
        if (!m21323b() && (externalStorageDirectory = Environment.getExternalStorageDirectory()) != null && !TextUtils.isEmpty(externalStorageDirectory.getPath())) {
            try {
                StatFs statFs = new StatFs(externalStorageDirectory.getPath());
                return statFs.getBlockSize() * (statFs.getAvailableBlocks() - 4);
            } catch (Throwable unused) {
            }
        }
        return 0L;
    }
}
