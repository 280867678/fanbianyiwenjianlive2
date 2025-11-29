package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.util.Log;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class k1 {

    /* renamed from: a  reason: collision with root package name */
    private static volatile zzcy<Boolean> f6248a = zzcy.zzc();

    /* renamed from: b  reason: collision with root package name */
    private static final Object f6249b = new Object();

    private static boolean a(Context context) {
        return (context.getPackageManager().getApplicationInfo("com.google.android.gms", 0).flags & TsExtractor.x) != 0;
    }

    public static boolean a(Context context, Uri uri) {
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
        } else if (f6248a.zza()) {
            return f6248a.zzb().booleanValue();
        } else {
            synchronized (f6249b) {
                if (f6248a.zza()) {
                    return f6248a.zzb().booleanValue();
                }
                if (!"com.google.android.gms".equals(context.getPackageName()) && ((resolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.phenotype", 0)) == null || !"com.google.android.gms".equals(resolveContentProvider.packageName))) {
                    z = false;
                    if (z && a(context)) {
                        z2 = true;
                    }
                    f6248a = zzcy.zza(Boolean.valueOf(z2));
                    return f6248a.zzb().booleanValue();
                }
                z = true;
                if (z) {
                    z2 = true;
                }
                f6248a = zzcy.zza(Boolean.valueOf(z2));
                return f6248a.zzb().booleanValue();
            }
        }
    }
}
