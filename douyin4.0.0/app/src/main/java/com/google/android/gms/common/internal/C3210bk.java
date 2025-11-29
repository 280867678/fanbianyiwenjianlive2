package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.common.p210e.C3138c;
import javax.annotation.concurrent.GuardedBy;

/* renamed from: com.google.android.gms.common.internal.bk */
/* loaded from: classes.dex */
public final class C3210bk {

    /* renamed from: a */
    private static Object f21507a = new Object();
    @GuardedBy("sLock")

    /* renamed from: b */
    private static boolean f21508b;

    /* renamed from: c */
    private static String f21509c;

    /* renamed from: d */
    private static int f21510d;

    /* renamed from: a */
    public static String m21587a(Context context) {
        m21585c(context);
        return f21509c;
    }

    /* renamed from: b */
    public static int m21586b(Context context) {
        m21585c(context);
        return f21510d;
    }

    /* renamed from: c */
    private static void m21585c(Context context) {
        Bundle bundle;
        synchronized (f21507a) {
            if (!f21508b) {
                f21508b = true;
                try {
                    bundle = C3138c.m21757a(context).m21762a(context.getPackageName(), 128).metaData;
                } catch (PackageManager.NameNotFoundException e) {
                    Log.wtf("MetadataValueReader", "This should never happen.", e);
                }
                if (bundle != null) {
                    f21509c = bundle.getString("com.google.app.id");
                    f21510d = bundle.getInt("com.google.android.gms.version");
                }
            }
        }
    }
}
