package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.util.Log;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzda {

    /* renamed from: a */
    public static volatile zzdx<Boolean> f20378a = zzdx.m23889d();

    /* renamed from: b */
    public static final Object f20379b = new Object();

    /* renamed from: a */
    public static boolean m23937a(Context context) {
        return (context.getPackageManager().getApplicationInfo("com.google.android.gms", 0).flags & 129) != 0;
    }

    /* renamed from: a */
    public static boolean m23936a(Context context, Uri uri) {
        boolean z;
        ProviderInfo resolveContentProvider;
        String authority = uri.getAuthority();
        boolean z2 = false;
        if (!"com.google.android.gms.phenotype".equals(authority)) {
            StringBuilder sb = new StringBuilder(String.valueOf(authority).length() + 91);
            sb.append(authority);
            sb.append(" is an unsupported authority. Only com.google.android.gms.phenotype authority is supported.");
            Log.e("PhenotypeClientHelper", sb.toString());
            return false;
        } else if (f20378a.mo23886b()) {
            return f20378a.mo23885c().booleanValue();
        } else {
            synchronized (f20379b) {
                if (f20378a.mo23886b()) {
                    return f20378a.mo23885c().booleanValue();
                }
                if (!"com.google.android.gms".equals(context.getPackageName()) && ((resolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.phenotype", 0)) == null || !"com.google.android.gms".equals(resolveContentProvider.packageName))) {
                    z = false;
                    if (z && m23937a(context)) {
                        z2 = true;
                    }
                    f20378a = zzdx.m23890a(Boolean.valueOf(z2));
                    return f20378a.mo23885c().booleanValue();
                }
                z = true;
                if (z) {
                    z2 = true;
                }
                f20378a = zzdx.m23890a(Boolean.valueOf(z2));
                return f20378a.mo23885c().booleanValue();
            }
        }
    }
}
