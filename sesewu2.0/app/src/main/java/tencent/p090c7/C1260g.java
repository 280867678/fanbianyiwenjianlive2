package tencent.p090c7;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule;
import java.util.Objects;
import javax.annotation.Nullable;
import tencent.p341k7.BinderC2848b;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.c7.g */
/* loaded from: classes.dex */
public class C1260g {
    @Nullable

    /* renamed from: c */
    public static C1260g f6607c;

    /* renamed from: a */
    public final Context f6608a;

    /* renamed from: b */
    public volatile String f6609b;

    public C1260g(Context context) {
        this.f6608a = context.getApplicationContext();
    }

    /* renamed from: a */
    public static C1260g m9497a(Context context) {
        Objects.requireNonNull(context, "null reference");
        synchronized (C1260g.class) {
            if (f6607c == null) {
                AbstractBinderC1270q qVar = C1272s.f6619a;
                synchronized (C1272s.class) {
                    if (C1272s.f6623e == null) {
                        C1272s.f6623e = context.getApplicationContext();
                    } else {
                        Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
                    }
                }
                f6607c = new C1260g(context);
            }
        }
        return f6607c;
    }

    @Nullable
    /* renamed from: c */
    public static final AbstractBinderC1268o m9495c(PackageInfo packageInfo, AbstractBinderC1268o... oVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr == null) {
            return null;
        }
        if (signatureArr.length != 1) {
            Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
            return null;
        }
        BinderC1269p pVar = new BinderC1269p(packageInfo.signatures[0].toByteArray());
        for (int i = 0; i < oVarArr.length; i++) {
            if (oVarArr[i].equals(pVar)) {
                return oVarArr[i];
            }
        }
        return null;
    }

    /* renamed from: d */
    public static final boolean m9494d(PackageInfo packageInfo, boolean z) {
        if (!(packageInfo == null || packageInfo.signatures == null)) {
            if ((z ? m9495c(packageInfo, C1271r.f6618a) : m9495c(packageInfo, C1271r.f6618a[0])) != null) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public boolean m9496b(int i) {
        C1254a0 a0Var;
        int length;
        boolean z;
        C1254a0 b;
        ApplicationInfo applicationInfo;
        String[] packagesForUid = this.f6608a.getPackageManager().getPackagesForUid(i);
        if (packagesForUid != null && (length = packagesForUid.length) != 0) {
            a0Var = null;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    Objects.requireNonNull(a0Var, "null reference");
                    break;
                }
                String str = packagesForUid[i2];
                if (str == null) {
                    a0Var = C1254a0.m9502b("null pkg");
                } else if (!str.equals(this.f6609b)) {
                    AbstractBinderC1270q qVar = C1272s.f6619a;
                    StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        try {
                            C1272s.m9489b();
                            z = C1272s.f6621c.mo8664g();
                            StrictMode.setThreadPolicy(allowThreadDiskReads);
                        } finally {
                        }
                    } catch (RemoteException | DynamiteModule.C0334a e) {
                        Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
                        StrictMode.setThreadPolicy(allowThreadDiskReads);
                        z = false;
                    }
                    if (z) {
                        boolean a = C1259f.m9498a(this.f6608a);
                        allowThreadDiskReads = StrictMode.allowThreadDiskReads();
                        try {
                            Objects.requireNonNull(C1272s.f6623e, "null reference");
                            try {
                                C1272s.m9489b();
                                try {
                                    C1275v z2 = C1272s.f6621c.mo8662z(new C1273t(str, a, false, new BinderC2848b(C1272s.f6623e), false));
                                    if (z2.f6629a) {
                                        b = C1254a0.f6590d;
                                    } else {
                                        String str2 = z2.f6630b;
                                        str2 = "error checking package certificate";
                                        if (str2 == null) {
                                        }
                                        b = C5817h0.m2520D0(z2.f6631c) == 4 ? C1254a0.m9501c(str2, new PackageManager.NameNotFoundException()) : C1254a0.m9502b(str2);
                                    }
                                } catch (RemoteException e2) {
                                    Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
                                    b = C1254a0.m9501c("module call", e2);
                                }
                            } catch (DynamiteModule.C0334a e3) {
                                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e3);
                                String valueOf = String.valueOf(e3.getMessage());
                                b = C1254a0.m9501c(valueOf.length() != 0 ? "module init: ".concat(valueOf) : new String("module init: "), e3);
                            }
                        } finally {
                        }
                    } else {
                        try {
                            PackageInfo packageInfo = this.f6608a.getPackageManager().getPackageInfo(str, 64);
                            boolean a2 = C1259f.m9498a(this.f6608a);
                            if (packageInfo == null) {
                                b = C1254a0.m9502b("null pkg");
                            } else {
                                Signature[] signatureArr = packageInfo.signatures;
                                if (signatureArr == null || signatureArr.length != 1) {
                                    b = C1254a0.m9502b("single cert required");
                                } else {
                                    BinderC1269p pVar = new BinderC1269p(packageInfo.signatures[0].toByteArray());
                                    String str3 = packageInfo.packageName;
                                    allowThreadDiskReads = StrictMode.allowThreadDiskReads();
                                    try {
                                        C1254a0 a3 = C1272s.m9490a(str3, pVar, a2, false);
                                        StrictMode.setThreadPolicy(allowThreadDiskReads);
                                        if (!(!a3.f6591a || (applicationInfo = packageInfo.applicationInfo) == null || (applicationInfo.flags & 2) == 0)) {
                                            allowThreadDiskReads = StrictMode.allowThreadDiskReads();
                                            try {
                                                C1254a0 a4 = C1272s.m9490a(str3, pVar, false, true);
                                                StrictMode.setThreadPolicy(allowThreadDiskReads);
                                                if (a4.f6591a) {
                                                    b = C1254a0.m9502b("debuggable release cert app rejected");
                                                }
                                            } finally {
                                            }
                                        }
                                        b = a3;
                                    } finally {
                                    }
                                }
                            }
                        } catch (PackageManager.NameNotFoundException e4) {
                            a0Var = C1254a0.m9501c(str.length() != 0 ? "no pkg ".concat(str) : new String("no pkg "), e4);
                        }
                    }
                    if (b.f6591a) {
                        this.f6609b = str;
                    }
                    a0Var = b;
                } else {
                    a0Var = C1254a0.f6590d;
                }
                if (a0Var.f6591a) {
                    break;
                }
                i2++;
            }
        } else {
            a0Var = C1254a0.m9502b("no pkgs");
        }
        if (!a0Var.f6591a && Log.isLoggable("GoogleCertificatesRslt", 3)) {
            if (a0Var.f6593c != null) {
                Log.d("GoogleCertificatesRslt", a0Var.mo9488a(), a0Var.f6593c);
            } else {
                Log.d("GoogleCertificatesRslt", a0Var.mo9488a());
            }
        }
        return a0Var.f6591a;
    }
}
