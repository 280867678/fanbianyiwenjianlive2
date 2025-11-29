package com.p265d.p266a.p268b;

import android.content.Context;
import com.p265d.p266a.p267a.PackerCommon;
import java.io.File;
import java.io.IOException;

/* renamed from: com.d.a.b.a */
/* loaded from: classes.dex */
public final class PackerNg {
    /* renamed from: a */
    public static String m10256a(Context context) {
        try {
            return m10255b(context);
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: b */
    public static synchronized String m10255b(Context context) throws IOException {
        String a;
        synchronized (PackerNg.class) {
            a = PackerCommon.m10263a(new File(context.getApplicationInfo().sourceDir));
        }
        return a;
    }
}
