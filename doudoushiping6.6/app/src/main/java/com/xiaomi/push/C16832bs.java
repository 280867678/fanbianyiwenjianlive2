package com.xiaomi.push;

import android.os.Build;
import android.system.Os;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import java.io.File;

/* renamed from: com.xiaomi.push.bs */
/* loaded from: classes3.dex */
public class C16832bs {
    /* renamed from: a */
    public static long m21271a(String str) {
        if (Build.VERSION.SDK_INT < 21) {
            return 0L;
        }
        try {
            if (new File(str).exists()) {
                return Os.stat(str).st_size;
            }
            return 0L;
        } catch (Exception e) {
            AbstractC16662c.m22020a(e);
            return 0L;
        }
    }
}
