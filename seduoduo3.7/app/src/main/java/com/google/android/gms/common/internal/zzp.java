package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.common.wrappers.Wrappers;

/* loaded from: classes.dex */
public final class zzp {

    /* renamed from: a */
    public static Object f20034a = new Object();

    /* renamed from: b */
    public static boolean f20035b;

    /* renamed from: c */
    public static String f20036c;

    /* renamed from: d */
    public static int f20037d;

    /* renamed from: a */
    public static String m24778a(Context context) {
        m24776c(context);
        return f20036c;
    }

    /* renamed from: b */
    public static int m24777b(Context context) {
        m24776c(context);
        return f20037d;
    }

    /* renamed from: c */
    public static void m24776c(Context context) {
        Bundle bundle;
        synchronized (f20034a) {
            if (!f20035b) {
                f20035b = true;
                try {
                    bundle = Wrappers.m24714a(context).m24717a(context.getPackageName(), 128).metaData;
                } catch (PackageManager.NameNotFoundException e) {
                    Log.wtf("MetadataValueReader", "This should never happen.", e);
                }
                if (bundle != null) {
                    f20036c = bundle.getString("com.google.app.id");
                    f20037d = bundle.getInt("com.google.android.gms.version");
                }
            }
        }
    }
}
