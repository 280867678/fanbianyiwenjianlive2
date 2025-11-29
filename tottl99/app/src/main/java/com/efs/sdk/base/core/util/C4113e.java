package com.efs.sdk.base.core.util;

import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import java.io.File;
import java.util.UUID;

/* renamed from: com.efs.sdk.base.core.util.e */
/* loaded from: classes.dex */
public class C4113e {

    /* renamed from: a */
    private static volatile String f15304a = "";

    /* renamed from: a */
    public static String m17926a(Context context) {
        if (TextUtils.isEmpty(f15304a)) {
            synchronized (C4113e.class) {
                if (TextUtils.isEmpty(f15304a)) {
                    String m17927b = m17927b(context);
                    f15304a = m17927b;
                    if (TextUtils.isEmpty(m17927b)) {
                        f15304a = m17928c(context);
                    }
                }
            }
        }
        return f15304a;
    }

    /* renamed from: b */
    private static String m17927b(Context context) {
        try {
            File file = new File(C4097a.m17875a(context), "efsid");
            if (!file.exists()) {
                return null;
            }
            return C4103b.m17890a(file);
        } catch (Exception e) {
            Log.m17861e("efs.base", "get uuid error", e);
            return null;
        }
    }

    /* renamed from: c */
    private static String m17928c(Context context) {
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
            File m17875a = C4097a.m17875a(context);
            File file = new File(m17875a, "efsid" + Process.myPid());
            if (file.exists()) {
                file.delete();
            }
            file.createNewFile();
            C4103b.m17893a(file, str);
            if (file.renameTo(new File(m17875a, "efsid"))) {
                file.delete();
            }
        } catch (Exception e) {
            Log.m17861e("efs.base", "save uuid '" + str + "' error", e);
        }
        return str;
    }
}
