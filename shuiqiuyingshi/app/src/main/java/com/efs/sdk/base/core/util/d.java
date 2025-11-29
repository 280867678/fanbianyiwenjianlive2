package com.efs.sdk.base.core.util;

import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import java.io.File;
import java.util.UUID;

/* loaded from: classes7.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private static volatile String f1248a = "";

    public static String a(Context context) {
        if (TextUtils.isEmpty(f1248a)) {
            synchronized (d.class) {
                if (TextUtils.isEmpty(f1248a)) {
                    String b2 = b(context);
                    f1248a = b2;
                    if (TextUtils.isEmpty(b2)) {
                        f1248a = c(context);
                    }
                }
            }
        }
        return f1248a;
    }

    private static String b(Context context) {
        try {
            File file = new File(a.a(context), "efsid");
            if (!file.exists()) {
                return null;
            }
            return b.a(file);
        } catch (Exception e) {
            Log.e("efs.base", "get uuid error", e);
            return null;
        }
    }

    private static String c(Context context) {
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
            File a2 = a.a(context);
            File file = new File(a2, "efsid" + Process.myPid());
            if (file.exists()) {
                file.delete();
            }
            file.createNewFile();
            b.a(file, str);
            if (file.renameTo(new File(a2, "efsid"))) {
                file.delete();
            }
        } catch (Exception e) {
            Log.e("efs.base", "save uuid '" + str + "' error", e);
        }
        return str;
    }
}
