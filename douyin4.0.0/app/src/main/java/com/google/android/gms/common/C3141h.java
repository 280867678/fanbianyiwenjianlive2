package com.google.android.gms.common;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.p210e.C3138c;
import javax.annotation.CheckReturnValue;

@ShowFirstParty
@KeepForSdk
@CheckReturnValue
/* renamed from: com.google.android.gms.common.h */
/* loaded from: classes.dex */
public class C3141h {

    /* renamed from: a */
    private static C3141h f21370a;

    /* renamed from: b */
    private final Context f21371b;

    /* renamed from: c */
    private volatile String f21372c;

    private C3141h(Context context) {
        this.f21371b = context.getApplicationContext();
    }

    @KeepForSdk
    /* renamed from: a */
    public static C3141h m21719a(Context context) {
        C3156aa.m21635a(context);
        synchronized (C3141h.class) {
            if (f21370a == null) {
                C3272o.m21251a(context);
                f21370a = new C3141h(context);
            }
        }
        return f21370a;
    }

    @ShowFirstParty
    @KeepForSdk
    /* renamed from: a */
    public boolean m21720a(int i) {
        C3343y yVar;
        String[] a = C3138c.m21757a(this.f21371b).m21765a(i);
        if (a == null || a.length == 0) {
            yVar = C3343y.m20967a("no pkgs");
        } else {
            yVar = null;
            for (String str : a) {
                yVar = m21714a(str, i);
                if (yVar.f21828a) {
                    break;
                }
            }
        }
        yVar.m20962c();
        return yVar.f21828a;
    }

    @ShowFirstParty
    @KeepForSdk
    /* renamed from: a */
    public boolean m21715a(String str) {
        C3343y b = m21713b(str);
        b.m20962c();
        return b.f21828a;
    }

    /* renamed from: a */
    public static boolean m21717a(PackageInfo packageInfo, boolean z) {
        if (!(packageInfo == null || packageInfo.signatures == null)) {
            if ((z ? m21716a(packageInfo, C3302u.f21767a) : m21716a(packageInfo, C3302u.f21767a[0])) != null) {
                return true;
            }
        }
        return false;
    }

    @KeepForSdk
    /* renamed from: a */
    public boolean m21718a(PackageInfo packageInfo) {
        if (packageInfo == null) {
            return false;
        }
        if (m21717a(packageInfo, false)) {
            return true;
        }
        if (m21717a(packageInfo, true)) {
            if (C3140g.m21730e(this.f21371b)) {
                return true;
            }
            Log.w("GoogleSignatureVerifier", "Test-keys aren't accepted on this build.");
        }
        return false;
    }

    /* renamed from: a */
    private final C3343y m21714a(String str, int i) {
        try {
            PackageInfo a = C3138c.m21757a(this.f21371b).m21761a(str, 64, i);
            boolean e = C3140g.m21730e(this.f21371b);
            if (a == null) {
                return C3343y.m20967a("null pkg");
            }
            if (a.signatures.length != 1) {
                return C3343y.m20967a("single cert required");
            }
            BinderC3275s sVar = new BinderC3275s(a.signatures[0].toByteArray());
            String str2 = a.packageName;
            C3343y a2 = C3272o.m21250a(str2, sVar, e, false);
            return (!a2.f21828a || a.applicationInfo == null || (a.applicationInfo.flags & 2) == 0 || !C3272o.m21250a(str2, sVar, false, true).f21828a) ? a2 : C3343y.m20967a("debuggable release cert app rejected");
        } catch (PackageManager.NameNotFoundException unused) {
            String valueOf = String.valueOf(str);
            return C3343y.m20967a(valueOf.length() != 0 ? "no pkg ".concat(valueOf) : new String("no pkg "));
        }
    }

    /* renamed from: b */
    private final C3343y m21713b(String str) {
        C3343y yVar;
        if (str == null) {
            return C3343y.m20967a("null pkg");
        }
        if (str.equals(this.f21372c)) {
            return C3343y.m20968a();
        }
        try {
            PackageInfo b = C3138c.m21757a(this.f21371b).m21758b(str, 64);
            boolean e = C3140g.m21730e(this.f21371b);
            if (b == null) {
                yVar = C3343y.m20967a("null pkg");
            } else if (b.signatures.length != 1) {
                yVar = C3343y.m20967a("single cert required");
            } else {
                BinderC3275s sVar = new BinderC3275s(b.signatures[0].toByteArray());
                String str2 = b.packageName;
                C3343y a = C3272o.m21250a(str2, sVar, e, false);
                yVar = (!a.f21828a || b.applicationInfo == null || (b.applicationInfo.flags & 2) == 0 || !C3272o.m21250a(str2, sVar, false, true).f21828a) ? a : C3343y.m20967a("debuggable release cert app rejected");
            }
            if (yVar.f21828a) {
                this.f21372c = str;
            }
            return yVar;
        } catch (PackageManager.NameNotFoundException unused) {
            String valueOf = String.valueOf(str);
            return C3343y.m20967a(valueOf.length() != 0 ? "no pkg ".concat(valueOf) : new String("no pkg "));
        }
    }

    /* renamed from: a */
    private static AbstractBinderC3274q m21716a(PackageInfo packageInfo, AbstractBinderC3274q... qVarArr) {
        if (packageInfo.signatures == null) {
            return null;
        }
        if (packageInfo.signatures.length != 1) {
            Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
            return null;
        }
        BinderC3275s sVar = new BinderC3275s(packageInfo.signatures[0].toByteArray());
        for (int i = 0; i < qVarArr.length; i++) {
            if (qVarArr[i].equals(sVar)) {
                return qVarArr[i];
            }
        }
        return null;
    }
}
