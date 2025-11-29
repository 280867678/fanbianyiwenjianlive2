package com.google.android.gms.common;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.p.c;
import javax.annotation.CheckReturnValue;

@ShowFirstParty
@KeepForSdk
@CheckReturnValue
/* loaded from: classes.dex */
public class h {

    /* renamed from: c  reason: collision with root package name */
    private static h f5952c;

    /* renamed from: a  reason: collision with root package name */
    private final Context f5953a;

    /* renamed from: b  reason: collision with root package name */
    private volatile String f5954b;

    private h(Context context) {
        this.f5953a = context.getApplicationContext();
    }

    @KeepForSdk
    public static h a(Context context) {
        a0.a(context);
        synchronized (h.class) {
            if (f5952c == null) {
                t.a(context);
                f5952c = new h(context);
            }
        }
        return f5952c;
    }

    private final c0 b(String str) {
        c0 c0Var;
        ApplicationInfo applicationInfo;
        if (str == null) {
            return c0.a("null pkg");
        }
        if (str.equals(this.f5954b)) {
            return c0.c();
        }
        try {
            PackageInfo b2 = c.a(this.f5953a).b(str, 64);
            boolean f = g.f(this.f5953a);
            if (b2 == null) {
                c0Var = c0.a("null pkg");
            } else {
                Signature[] signatureArr = b2.signatures;
                if (signatureArr.length != 1) {
                    c0Var = c0.a("single cert required");
                } else {
                    w wVar = new w(signatureArr[0].toByteArray());
                    String str2 = b2.packageName;
                    c0 a2 = t.a(str2, wVar, f, false);
                    c0Var = (!a2.f5929a || (applicationInfo = b2.applicationInfo) == null || (applicationInfo.flags & 2) == 0 || !t.a(str2, wVar, false, true).f5929a) ? a2 : c0.a("debuggable release cert app rejected");
                }
            }
            if (c0Var.f5929a) {
                this.f5954b = str;
            }
            return c0Var;
        } catch (PackageManager.NameNotFoundException unused) {
            String valueOf = String.valueOf(str);
            return c0.a(valueOf.length() != 0 ? "no pkg ".concat(valueOf) : new String("no pkg "));
        }
    }

    @ShowFirstParty
    @KeepForSdk
    public boolean a(int i) {
        c0 c0Var;
        String[] a2 = c.a(this.f5953a).a(i);
        if (a2 == null || a2.length == 0) {
            c0Var = c0.a("no pkgs");
        } else {
            c0Var = null;
            for (String str : a2) {
                c0Var = a(str, i);
                if (c0Var.f5929a) {
                    break;
                }
            }
        }
        c0Var.b();
        return c0Var.f5929a;
    }

    @ShowFirstParty
    @KeepForSdk
    public boolean a(String str) {
        c0 b2 = b(str);
        b2.b();
        return b2.f5929a;
    }

    public static boolean a(PackageInfo packageInfo, boolean z) {
        if (!(packageInfo == null || packageInfo.signatures == null)) {
            if ((z ? a(packageInfo, y.f6121a) : a(packageInfo, y.f6121a[0])) != null) {
                return true;
            }
        }
        return false;
    }

    @KeepForSdk
    public boolean a(PackageInfo packageInfo) {
        if (packageInfo == null) {
            return false;
        }
        if (a(packageInfo, false)) {
            return true;
        }
        if (a(packageInfo, true)) {
            if (g.f(this.f5953a)) {
                return true;
            }
            Log.w("GoogleSignatureVerifier", "Test-keys aren't accepted on this build.");
        }
        return false;
    }

    private final c0 a(String str, int i) {
        try {
            PackageInfo a2 = c.a(this.f5953a).a(str, 64, i);
            boolean f = g.f(this.f5953a);
            if (a2 == null) {
                return c0.a("null pkg");
            }
            if (a2.signatures.length != 1) {
                return c0.a("single cert required");
            }
            w wVar = new w(a2.signatures[0].toByteArray());
            String str2 = a2.packageName;
            c0 a3 = t.a(str2, wVar, f, false);
            return (!a3.f5929a || a2.applicationInfo == null || (a2.applicationInfo.flags & 2) == 0 || !t.a(str2, wVar, false, true).f5929a) ? a3 : c0.a("debuggable release cert app rejected");
        } catch (PackageManager.NameNotFoundException unused) {
            String valueOf = String.valueOf(str);
            return c0.a(valueOf.length() != 0 ? "no pkg ".concat(valueOf) : new String("no pkg "));
        }
    }

    private static v a(PackageInfo packageInfo, v... vVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr == null) {
            return null;
        }
        if (signatureArr.length != 1) {
            Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
            return null;
        }
        w wVar = new w(signatureArr[0].toByteArray());
        for (int i = 0; i < vVarArr.length; i++) {
            if (vVarArr[i].equals(wVar)) {
                return vVarArr[i];
            }
        }
        return null;
    }
}
