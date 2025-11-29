package com.google.android.gms.common;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.wrappers.Wrappers;

@ShowFirstParty
@KeepForSdk
/* loaded from: classes.dex */
public class GoogleSignatureVerifier {

    /* renamed from: a */
    public static GoogleSignatureVerifier f19890a;

    /* renamed from: b */
    public final Context f19891b;

    public GoogleSignatureVerifier(Context context) {
        this.f19891b = context.getApplicationContext();
    }

    @KeepForSdk
    /* renamed from: a */
    public static GoogleSignatureVerifier m24966a(Context context) {
        Preconditions.m24858a(context);
        synchronized (GoogleSignatureVerifier.class) {
            if (f19890a == null) {
                zzc.m24712a(context);
                f19890a = new GoogleSignatureVerifier(context);
            }
        }
        return f19890a;
    }

    @ShowFirstParty
    @KeepForSdk
    /* renamed from: a */
    public boolean m24967a(int i) {
        zzm zzmVar;
        String[] a = Wrappers.m24714a(this.f19891b).m24720a(i);
        if (a == null || a.length == 0) {
            zzmVar = zzm.m24702a("no pkgs");
        } else {
            zzmVar = null;
            for (String str : a) {
                zzmVar = m24962a(str, i);
                if (zzmVar.f20134b) {
                    break;
                }
            }
        }
        zzmVar.m24697c();
        return zzmVar.f20134b;
    }

    /* renamed from: a */
    public static boolean m24964a(PackageInfo packageInfo, boolean z) {
        if (!(packageInfo == null || packageInfo.signatures == null)) {
            if ((z ? m24963a(packageInfo, zzh.f20128a) : m24963a(packageInfo, zzh.f20128a[0])) != null) {
                return true;
            }
        }
        return false;
    }

    @KeepForSdk
    /* renamed from: a */
    public boolean m24965a(PackageInfo packageInfo) {
        if (packageInfo == null) {
            return false;
        }
        if (m24964a(packageInfo, false)) {
            return true;
        }
        if (m24964a(packageInfo, true)) {
            if (GooglePlayServicesUtilLight.m24970c(this.f19891b)) {
                return true;
            }
            Log.w("GoogleSignatureVerifier", "Test-keys aren't accepted on this build.");
        }
        return false;
    }

    /* renamed from: a */
    public final zzm m24962a(String str, int i) {
        try {
            PackageInfo a = Wrappers.m24714a(this.f19891b).m24716a(str, 64, i);
            boolean c = GooglePlayServicesUtilLight.m24970c(this.f19891b);
            if (a == null) {
                return zzm.m24702a("null pkg");
            }
            if (a.signatures.length != 1) {
                return zzm.m24702a("single cert required");
            }
            zzf zzfVar = new zzf(a.signatures[0].toByteArray());
            String str2 = a.packageName;
            zzm a2 = zzc.m24711a(str2, zzfVar, c, false);
            return (!a2.f20134b || a.applicationInfo == null || (a.applicationInfo.flags & 2) == 0 || !zzc.m24711a(str2, zzfVar, false, true).f20134b) ? a2 : zzm.m24702a("debuggable release cert app rejected");
        } catch (PackageManager.NameNotFoundException unused) {
            String valueOf = String.valueOf(str);
            return zzm.m24702a(valueOf.length() != 0 ? "no pkg ".concat(valueOf) : new String("no pkg "));
        }
    }

    /* renamed from: a */
    public static zze m24963a(PackageInfo packageInfo, zze... zzeVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr == null) {
            return null;
        }
        if (signatureArr.length != 1) {
            Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
            return null;
        }
        zzf zzfVar = new zzf(signatureArr[0].toByteArray());
        for (int i = 0; i < zzeVarArr.length; i++) {
            if (zzeVarArr[i].equals(zzfVar)) {
                return zzeVarArr[i];
            }
        }
        return null;
    }
}
