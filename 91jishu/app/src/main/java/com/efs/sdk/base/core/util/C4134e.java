package com.efs.sdk.base.core.util;

import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import java.io.File;
import java.util.UUID;

/* renamed from: com.efs.sdk.base.core.util.e */
/* loaded from: classes.dex */
public class C4134e {

    /* renamed from: a */
    private static volatile String f15315a = "";

    /* renamed from: a */
    public static String m12510a(Context context) {
        if (TextUtils.isEmpty(f15315a)) {
            synchronized (C4134e.class) {
                if (TextUtils.isEmpty(f15315a)) {
                    String m12509b = m12509b(context);
                    f15315a = m12509b;
                    if (TextUtils.isEmpty(m12509b)) {
                        f15315a = m12508c(context);
                    }
                }
            }
        }
        return f15315a;
    }

    /* renamed from: b */
    private static String m12509b(Context context) {
        try {
            File file = new File(C4118a.m12560a(context), "efsid");
            if (!file.exists()) {
                return null;
            }
            return C4124b.m12545a(file);
        } catch (Exception e) {
            Log.m12574e("efs.base", "get uuid error", e);
            return null;
        }
    }

    /* renamed from: c */
    private static String m12508c(Context context) {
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
            File m12560a = C4118a.m12560a(context);
            File file = new File(m12560a, "efsid" + Process.myPid());
            if (file.exists()) {
                file.delete();
            }
            file.createNewFile();
            C4124b.m12543a(file, str);
            if (file.renameTo(new File(m12560a, "efsid"))) {
                file.delete();
            }
        } catch (Exception e) {
            Log.m12574e("efs.base", "save uuid '" + str + "' error", e);
        }
        return str;
    }
}
