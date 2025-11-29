package com.google.android.gms.common;

import android.content.Context;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import com.google.android.gms.common.internal.AbstractBinderC2845bi;
import com.google.android.gms.common.internal.AbstractC2844bh;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.dynamic.BinderC2993f;
import com.google.android.gms.dynamite.DynamiteModule;
import java.util.concurrent.Callable;
import javax.annotation.CheckReturnValue;

/* JADX INFO: Access modifiers changed from: package-private */
@CheckReturnValue
/* renamed from: com.google.android.gms.common.o */
/* loaded from: classes.dex */
public final class C2909o {

    /* renamed from: a */
    private static volatile AbstractC2844bh f19633a;

    /* renamed from: b */
    private static final Object f19634b = new Object();

    /* renamed from: c */
    private static Context f19635c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static synchronized void m18666a(Context context) {
        synchronized (C2909o.class) {
            if (f19635c != null) {
                Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
            } else if (context != null) {
                f19635c = context.getApplicationContext();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C2980y m18665a(String str, AbstractBinderC2911q qVar, boolean z, boolean z2) {
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            return m18663b(str, qVar, z, z2);
        } finally {
            StrictMode.setThreadPolicy(allowThreadDiskReads);
        }
    }

    /* renamed from: b */
    private static C2980y m18663b(final String str, final AbstractBinderC2911q qVar, final boolean z, boolean z2) {
        try {
            if (f19633a == null) {
                C2793aa.m19050a(f19635c);
                synchronized (f19634b) {
                    if (f19633a == null) {
                        f19633a = AbstractBinderC2845bi.m19004a(DynamiteModule.m18304a(f19635c, DynamiteModule.f19837d, "com.google.android.gms.googlecertificates").m18299a("com.google.android.gms.common.GoogleCertificatesImpl"));
                    }
                }
            }
            C2793aa.m19050a(f19635c);
            try {
                if (f19633a.mo19003a(new zzk(str, qVar, z, z2), BinderC2993f.m18337a(f19635c.getPackageManager()))) {
                    return C2980y.m18383a();
                }
                return C2980y.m18379a(new Callable(z, str, qVar) { // from class: com.google.android.gms.common.p

                    /* renamed from: a */
                    private final boolean f19636a;

                    /* renamed from: b */
                    private final String f19637b;

                    /* renamed from: c */
                    private final AbstractBinderC2911q f19638c;

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f19636a = z;
                        this.f19637b = str;
                        this.f19638c = qVar;
                    }

                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return C2909o.m18664a(this.f19636a, this.f19637b, this.f19638c);
                    }
                });
            } catch (RemoteException e) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
                return C2980y.m18380a("module call", e);
            }
        } catch (DynamiteModule.LoadingException e2) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
            String valueOf = String.valueOf(e2.getMessage());
            return C2980y.m18380a(valueOf.length() != 0 ? "module init: ".concat(valueOf) : new String("module init: "), e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static final /* synthetic */ String m18664a(boolean z, String str, AbstractBinderC2911q qVar) throws Exception {
        boolean z2 = true;
        if (z || !m18663b(str, qVar, true, false).f19802a) {
            z2 = false;
        }
        return C2980y.m18381a(str, qVar, z, z2);
    }
}
