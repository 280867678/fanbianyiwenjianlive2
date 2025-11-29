package tencent.p090c7;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule;
import java.security.MessageDigest;
import java.util.Objects;
import java.util.concurrent.Callable;
import tencent.p186f7.AbstractBinderC1891o;
import tencent.p186f7.AbstractC1892p;
import tencent.p186f7.C1890n;
import tencent.p279i7.C2382a;
import tencent.p279i7.C2385d;
import tencent.p341k7.BinderC2848b;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.c7.s */
/* loaded from: classes.dex */
public final class C1272s {

    /* renamed from: c */
    public static volatile AbstractC1892p f6621c;

    /* renamed from: e */
    public static Context f6623e;

    /* renamed from: a */
    public static final AbstractBinderC1270q f6619a = new BinderC1266m(AbstractBinderC1268o.m9493B("0\u0082\u0004C0\u0082\u0003+ \u0003\u0002\u0001\u0002\u0002\t\u0000Âà\u0087FdJ0\u008d0"));

    /* renamed from: b */
    public static final AbstractBinderC1270q f6620b = new BinderC1267n(AbstractBinderC1268o.m9493B("0\u0082\u0004¨0\u0082\u0003\u0090 \u0003\u0002\u0001\u0002\u0002\t\u0000Õ\u0085¸l}ÓNõ0"));

    /* renamed from: d */
    public static final Object f6622d = new Object();

    static {
        new BinderC1264k(AbstractBinderC1268o.m9493B("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u0010\u008ae\bsù/\u008eQí"));
        new BinderC1265l(AbstractBinderC1268o.m9493B("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014\u0003£²\u00ad×árÊkì"));
    }

    /* renamed from: a */
    public static C1254a0 m9490a(final String str, final AbstractBinderC1268o oVar, final boolean z, boolean z2) {
        try {
            m9489b();
            Objects.requireNonNull(f6623e, "null reference");
            try {
                return f6621c.mo8663w(new C1277x(str, oVar, z, z2), new BinderC2848b(f6623e.getPackageManager())) ? C1254a0.f6590d : new C1279z(new Callable() { // from class: tencent.c7.j
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        boolean z3 = z;
                        String str2 = str;
                        AbstractBinderC1268o oVar2 = oVar;
                        Object[] objArr = new Object[5];
                        objArr[0] = true != (!z3 && C1272s.m9490a(str2, oVar2, true, false).f6591a) ? "not allowed" : "debug cert rejected";
                        objArr[1] = str2;
                        MessageDigest a = C2382a.m8133a("SHA-1");
                        Objects.requireNonNull(a, "null reference");
                        byte[] digest = a.digest(oVar2.mo9492C());
                        int length = digest.length;
                        char[] cArr = new char[length + length];
                        int i = 0;
                        for (byte b : digest) {
                            int i2 = b & 255;
                            int i3 = i + 1;
                            char[] cArr2 = C2385d.f10801b;
                            cArr[i] = cArr2[i2 >>> 4];
                            i = i3 + 1;
                            cArr[i3] = cArr2[i2 & 15];
                        }
                        objArr[2] = new String(cArr);
                        objArr[3] = Boolean.valueOf(z3);
                        objArr[4] = "12451000.false";
                        return String.format("%s: pkg=%s, sha1=%s, atk=%s, ver=%s", objArr);
                    }
                });
            } catch (RemoteException e) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
                return C1254a0.m9501c("module call", e);
            }
        } catch (DynamiteModule.C0334a e2) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
            String valueOf = String.valueOf(e2.getMessage());
            return C1254a0.m9501c(valueOf.length() != 0 ? "module init: ".concat(valueOf) : new String("module init: "), e2);
        }
    }

    /* renamed from: b */
    public static void m9489b() {
        AbstractC1892p pVar;
        if (f6621c == null) {
            Objects.requireNonNull(f6623e, "null reference");
            synchronized (f6622d) {
                try {
                    if (f6621c == null) {
                        IBinder b = DynamiteModule.m11909c(f6623e, DynamiteModule.f1916c, "com.google.android.gms.googlecertificates").m11910b("com.google.android.gms.common.GoogleCertificatesImpl");
                        int i = AbstractBinderC1891o.f9020a;
                        if (b == null) {
                            pVar = null;
                        } else {
                            IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.common.internal.IGoogleCertificatesApi");
                            pVar = queryLocalInterface instanceof AbstractC1892p ? (AbstractC1892p) queryLocalInterface : new C1890n(b);
                        }
                        f6621c = pVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
