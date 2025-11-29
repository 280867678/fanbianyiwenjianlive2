package com;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Process;
import java.io.File;

/* compiled from: ۢۢۢۖۢۖۢۖۢۖۢۖۢۖۢۖۢۖۖۢۖۖۢۖۖۢۢۖۖۢ */
/* renamed from: com.oD */
/* loaded from: classes6.dex */
public class C8570oD {

    /* renamed from: a */
    public static final Object f27650a = new Object();

    /* renamed from: a */
    public static int m42122a(Context context, int i) {
        return Build.VERSION.SDK_INT >= 23 ? context.getColor(i) : context.getResources().getColor(i);
    }

    /* renamed from: a */
    public static int m42121a(Context context, String str) {
        if (str != null) {
            return context.checkPermission(str, Process.myPid(), Process.myUid());
        }
        throw new IllegalArgumentException("permission is null");
    }

    /* renamed from: a */
    public static File[] m42123a(Context context) {
        return context.getExternalCacheDirs();
    }

    /* renamed from: b */
    public static Drawable m42120b(Context context, int i) {
        return Build.VERSION.SDK_INT >= 21 ? context.getDrawable(i) : context.getResources().getDrawable(i);
    }

    /* renamed from: b */
    public static File[] m42119b(Context context, String str) {
        return context.getExternalFilesDirs(str);
    }
}
