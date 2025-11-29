package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.common.p190e.C2775c;
import javax.annotation.concurrent.GuardedBy;

/* renamed from: com.google.android.gms.common.internal.bk */
/* loaded from: classes.dex */
public final class C2847bk {

    /* renamed from: a */
    private static Object f19481a = new Object();
    @GuardedBy("sLock")

    /* renamed from: b */
    private static boolean f19482b;

    /* renamed from: c */
    private static String f19483c;

    /* renamed from: d */
    private static int f19484d;

    /* renamed from: a */
    public static String m19002a(Context context) {
        m19000c(context);
        return f19483c;
    }

    /* renamed from: b */
    public static int m19001b(Context context) {
        m19000c(context);
        return f19484d;
    }

    /* renamed from: c */
    private static void m19000c(Context context) {
        Bundle bundle;
        synchronized (f19481a) {
            if (!f19482b) {
                f19482b = true;
                try {
                    bundle = C2775c.m19172a(context).m19177a(context.getPackageName(), 128).metaData;
                } catch (PackageManager.NameNotFoundException e) {
                    Log.wtf("MetadataValueReader", "This should never happen.", e);
                }
                if (bundle != null) {
                    f19483c = bundle.getString("com.google.app.id");
                    f19484d = bundle.getInt("com.google.android.gms.version");
                }
            }
        }
    }
}
