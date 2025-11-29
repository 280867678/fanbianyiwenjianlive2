package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.common.p.c;
import javax.annotation.concurrent.GuardedBy;

/* loaded from: classes.dex */
public final class m1 {

    /* renamed from: a  reason: collision with root package name */
    private static Object f6022a = new Object();
    @GuardedBy("sLock")

    /* renamed from: b  reason: collision with root package name */
    private static boolean f6023b;

    /* renamed from: c  reason: collision with root package name */
    private static String f6024c;

    /* renamed from: d  reason: collision with root package name */
    private static int f6025d;

    public static String a(Context context) {
        c(context);
        return f6024c;
    }

    public static int b(Context context) {
        c(context);
        return f6025d;
    }

    private static void c(Context context) {
        Bundle bundle;
        synchronized (f6022a) {
            if (!f6023b) {
                f6023b = true;
                try {
                    bundle = c.a(context).a(context.getPackageName(), 128).metaData;
                } catch (PackageManager.NameNotFoundException e) {
                    Log.wtf("MetadataValueReader", "This should never happen.", e);
                }
                if (bundle != null) {
                    f6024c = bundle.getString("com.google.app.id");
                    f6025d = bundle.getInt("com.google.android.gms.version");
                }
            }
        }
    }
}
