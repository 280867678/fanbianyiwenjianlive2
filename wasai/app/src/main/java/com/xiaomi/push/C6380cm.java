package com.xiaomi.push;

import android.os.Build;
import android.system.Os;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import java.io.File;

/* renamed from: com.xiaomi.push.cm */
/* loaded from: classes2.dex */
public class C6380cm {
    /* renamed from: a */
    public static long m2395a(String str) {
        if (Build.VERSION.SDK_INT < 21) {
            return 0L;
        }
        try {
            if (new File(str).exists()) {
                return Os.stat(str).st_size;
            }
            return 0L;
        } catch (Exception e) {
            AbstractC6188c.m3170a(e);
            return 0L;
        }
    }
}
