package com.google.android.gms.common;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.p190e.C2775c;
import javax.annotation.CheckReturnValue;

@ShowFirstParty
@KeepForSdk
@CheckReturnValue
/* renamed from: com.google.android.gms.common.h */
/* loaded from: classes.dex */
public class C2778h {

    /* renamed from: a */
    private static C2778h f19344a;

    /* renamed from: b */
    private final Context f19345b;

    /* renamed from: c */
    private volatile String f19346c;

    private C2778h(Context context) {
        this.f19345b = context.getApplicationContext();
    }

    @KeepForSdk
    /* renamed from: a */
    public static C2778h m19134a(Context context) {
        C2793aa.m19050a(context);
        synchronized (C2778h.class) {
            if (f19344a == null) {
                C2909o.m18666a(context);
                f19344a = new C2778h(context);
            }
        }
        return f19344a;
    }

    @ShowFirstParty
    @KeepForSdk
    /* renamed from: a */
    public boolean m19135a(int i) {
        C2980y yVar;
        String[] a = C2775c.m19172a(this.f19345b).m19180a(i);
        if (a == null || a.length == 0) {
            yVar = C2980y.m18382a("no pkgs");
        } else {
            yVar = null;
            for (String str : a) {
                yVar = m19129a(str, i);
                if (yVar.f19802a) {
                    break;
                }
            }
        }
        yVar.m18377c();
        return yVar.f19802a;
    }

    @ShowFirstParty
    @KeepForSdk
    /* renamed from: a */
    public boolean m19130a(String str) {
        C2980y b = m19128b(str);
        b.m18377c();
        return b.f19802a;
    }

    /* renamed from: a */
    public static boolean m19132a(PackageInfo packageInfo, boolean z) {
        if (!(packageInfo == null || packageInfo.signatures == null)) {
            if ((z ? m19131a(packageInfo, C2939u.f19741a) : m19131a(packageInfo, C2939u.f19741a[0])) != null) {
                return true;
            }
        }
        return false;
    }

    @KeepForSdk
    /* renamed from: a */
    public boolean m19133a(PackageInfo packageInfo) {
        if (packageInfo == null) {
            return false;
        }
        if (m19132a(packageInfo, false)) {
            return true;
        }
        if (m19132a(packageInfo, true)) {
            if (C2777g.m19145e(this.f19345b)) {
                return true;
            }
            Log.w("GoogleSignatureVerifier", "Test-keys aren't accepted on this build.");
        }
        return false;
    }

    /* renamed from: a */
    private final C2980y m19129a(String str, int i) {
        try {
            PackageInfo a = C2775c.m19172a(this.f19345b).m19176a(str, 64, i);
            boolean e = C2777g.m19145e(this.f19345b);
            if (a == null) {
                return C2980y.m18382a("null pkg");
            }
            if (a.signatures.length != 1) {
                return C2980y.m18382a("single cert required");
            }
            BinderC2912s sVar = new BinderC2912s(a.signatures[0].toByteArray());
            String str2 = a.packageName;
            C2980y a2 = C2909o.m18665a(str2, sVar, e, false);
            return (!a2.f19802a || a.applicationInfo == null || (a.applicationInfo.flags & 2) == 0 || !C2909o.m18665a(str2, sVar, false, true).f19802a) ? a2 : C2980y.m18382a("debuggable release cert app rejected");
        } catch (PackageManager.NameNotFoundException unused) {
            String valueOf = String.valueOf(str);
            return C2980y.m18382a(valueOf.length() != 0 ? "no pkg ".concat(valueOf) : new String("no pkg "));
        }
    }

    /* renamed from: b */
    private final C2980y m19128b(String str) {
        C2980y yVar;
        if (str == null) {
            return C2980y.m18382a("null pkg");
        }
        if (str.equals(this.f19346c)) {
            return C2980y.m18383a();
        }
        try {
            PackageInfo b = C2775c.m19172a(this.f19345b).m19173b(str, 64);
            boolean e = C2777g.m19145e(this.f19345b);
            if (b == null) {
                yVar = C2980y.m18382a("null pkg");
            } else if (b.signatures.length != 1) {
                yVar = C2980y.m18382a("single cert required");
            } else {
                BinderC2912s sVar = new BinderC2912s(b.signatures[0].toByteArray());
                String str2 = b.packageName;
                C2980y a = C2909o.m18665a(str2, sVar, e, false);
                yVar = (!a.f19802a || b.applicationInfo == null || (b.applicationInfo.flags & 2) == 0 || !C2909o.m18665a(str2, sVar, false, true).f19802a) ? a : C2980y.m18382a("debuggable release cert app rejected");
            }
            if (yVar.f19802a) {
                this.f19346c = str;
            }
            return yVar;
        } catch (PackageManager.NameNotFoundException unused) {
            String valueOf = String.valueOf(str);
            return C2980y.m18382a(valueOf.length() != 0 ? "no pkg ".concat(valueOf) : new String("no pkg "));
        }
    }

    /* renamed from: a */
    private static AbstractBinderC2911q m19131a(PackageInfo packageInfo, AbstractBinderC2911q... qVarArr) {
        if (packageInfo.signatures == null) {
            return null;
        }
        if (packageInfo.signatures.length != 1) {
            Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
            return null;
        }
        BinderC2912s sVar = new BinderC2912s(packageInfo.signatures[0].toByteArray());
        for (int i = 0; i < qVarArr.length; i++) {
            if (qVarArr[i].equals(sVar)) {
                return qVarArr[i];
            }
        }
        return null;
    }
}
