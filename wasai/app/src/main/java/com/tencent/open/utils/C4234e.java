package com.tencent.open.utils;

import android.content.Context;
import java.io.File;

/* compiled from: ProGuard */
/* renamed from: com.tencent.open.utils.e */
/* loaded from: classes.dex */
public final class C4234e {

    /* renamed from: a */
    private static Context f18993a;

    /* renamed from: a */
    public static final Context m5503a() {
        Context context = f18993a;
        if (context == null) {
            return null;
        }
        return context;
    }

    /* renamed from: a */
    public static final void m5502a(Context context) {
        f18993a = context;
    }

    /* renamed from: b */
    public static final String m5501b() {
        return m5503a() == null ? "" : m5503a().getPackageName();
    }

    /* renamed from: c */
    public static final File m5500c() {
        if (m5503a() == null) {
            return null;
        }
        return m5503a().getFilesDir();
    }
}
