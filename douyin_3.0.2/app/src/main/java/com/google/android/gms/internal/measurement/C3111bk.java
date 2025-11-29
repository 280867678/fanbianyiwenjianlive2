package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.util.Log;
import com.google.android.exoplayer2.extractor.p168ts.TsExtractor;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.bk */
/* loaded from: classes.dex */
public final class C3111bk {

    /* renamed from: a */
    private static volatile zzcy<Boolean> f19987a = zzcy.zzc();

    /* renamed from: b */
    private static final Object f19988b = new Object();

    /* renamed from: a */
    private static boolean m18158a(Context context) {
        try {
            return (context.getPackageManager().getApplicationInfo("com.google.android.gms", 0).flags & TsExtractor.f14778l) != 0;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m18157a(Context context, Uri uri) {
        boolean z;
        String authority = uri.getAuthority();
        boolean z2 = false;
        if (!"com.google.android.gms.phenotype".equals(authority)) {
            StringBuilder sb = new StringBuilder(String.valueOf(authority).length() + 91);
            sb.append(authority);
            sb.append(" is an unsupported authority. Only com.google.android.gms.phenotype authority is supported.");
            Log.e("PhenotypeClientHelper", sb.toString());
            return false;
        } else if (f19987a.zza()) {
            return f19987a.zzb().booleanValue();
        } else {
            synchronized (f19988b) {
                if (f19987a.zza()) {
                    return f19987a.zzb().booleanValue();
                }
                if ("com.google.android.gms".equals(context.getPackageName())) {
                    z = true;
                } else {
                    ProviderInfo resolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.phenotype", 0);
                    z = resolveContentProvider != null && "com.google.android.gms".equals(resolveContentProvider.packageName);
                }
                if (z && m18158a(context)) {
                    z2 = true;
                }
                f19987a = zzcy.zza(Boolean.valueOf(z2));
                return f19987a.zzb().booleanValue();
            }
        }
    }
}
