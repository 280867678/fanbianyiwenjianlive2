package com.efs.sdk.base.core.util;

import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import java.io.File;
import java.util.UUID;

/* renamed from: com.efs.sdk.base.core.util.e */
/* loaded from: classes.dex */
public class C4207e {

    /* renamed from: a */
    private static volatile String f15488a = "";

    /* renamed from: a */
    public static String m13421a(Context context) {
        if (TextUtils.isEmpty(f15488a)) {
            synchronized (C4207e.class) {
                if (TextUtils.isEmpty(f15488a)) {
                    String m13420b = m13420b(context);
                    f15488a = m13420b;
                    if (TextUtils.isEmpty(m13420b)) {
                        f15488a = m13419c(context);
                    }
                }
            }
        }
        return f15488a;
    }

    /* renamed from: b */
    private static String m13420b(Context context) {
        try {
            File file = new File(C4191a.m13471a(context), "efsid");
            if (!file.exists()) {
                return null;
            }
            return C4197b.m13456a(file);
        } catch (Exception e) {
            Log.m13485e("efs.base", "get uuid error", e);
            return null;
        }
    }

    /* renamed from: c */
    private static String m13419c(Context context) {
        String str = "";
        for (int i = 0; i < 3; i++) {
            try {
                str = UUID.randomUUID().toString();
            } catch (Throwable unused) {
            }
            if (TextUtils.isEmpty(str)) {
            }
        }
        try {
            File m13471a = C4191a.m13471a(context);
            File file = new File(m13471a, "efsid" + Process.myPid());
            if (file.exists()) {
                file.delete();
            }
            file.createNewFile();
            C4197b.m13454a(file, str);
            if (file.renameTo(new File(m13471a, "efsid"))) {
                file.delete();
            }
        } catch (Exception e) {
            Log.m13485e("efs.base", "save uuid '" + str + "' error", e);
        }
        return str;
    }
}
