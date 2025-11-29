package com.google.android.gms.common;

import android.content.Context;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import com.google.android.gms.common.internal.AbstractBinderC3208bi;
import com.google.android.gms.common.internal.AbstractC3207bh;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.dynamic.BinderC3356f;
import com.google.android.gms.dynamite.DynamiteModule;
import java.util.concurrent.Callable;
import javax.annotation.CheckReturnValue;

/* JADX INFO: Access modifiers changed from: package-private */
@CheckReturnValue
/* renamed from: com.google.android.gms.common.o */
/* loaded from: classes.dex */
public final class C3272o {

    /* renamed from: a */
    private static volatile AbstractC3207bh f21659a;

    /* renamed from: b */
    private static final Object f21660b = new Object();

    /* renamed from: c */
    private static Context f21661c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static synchronized void m21251a(Context context) {
        synchronized (C3272o.class) {
            if (f21661c != null) {
                Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
            } else if (context != null) {
                f21661c = context.getApplicationContext();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C3343y m21250a(String str, AbstractBinderC3274q qVar, boolean z, boolean z2) {
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            return m21248b(str, qVar, z, z2);
        } finally {
            StrictMode.setThreadPolicy(allowThreadDiskReads);
        }
    }

    /* renamed from: b */
    private static C3343y m21248b(final String str, final AbstractBinderC3274q qVar, final boolean z, boolean z2) {
        try {
            if (f21659a == null) {
                C3156aa.m21635a(f21661c);
                synchronized (f21660b) {
                    if (f21659a == null) {
                        f21659a = AbstractBinderC3208bi.m21589a(DynamiteModule.m20889a(f21661c, DynamiteModule.f21863d, "com.google.android.gms.googlecertificates").m20884a("com.google.android.gms.common.GoogleCertificatesImpl"));
                    }
                }
            }
            C3156aa.m21635a(f21661c);
            try {
                if (f21659a.mo21588a(new zzk(str, qVar, z, z2), BinderC3356f.m20922a(f21661c.getPackageManager()))) {
                    return C3343y.m20968a();
                }
                return C3343y.m20964a(new Callable(z, str, qVar) { // from class: com.google.android.gms.common.p

                    /* renamed from: a */
                    private final boolean f21662a;

                    /* renamed from: b */
                    private final String f21663b;

                    /* renamed from: c */
                    private final AbstractBinderC3274q f21664c;

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f21662a = z;
                        this.f21663b = str;
                        this.f21664c = qVar;
                    }

                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return C3272o.m21249a(this.f21662a, this.f21663b, this.f21664c);
                    }
                });
            } catch (RemoteException e) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
                return C3343y.m20965a("module call", e);
            }
        } catch (DynamiteModule.LoadingException e2) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
            String valueOf = String.valueOf(e2.getMessage());
            return C3343y.m20965a(valueOf.length() != 0 ? "module init: ".concat(valueOf) : new String("module init: "), e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static final /* synthetic */ String m21249a(boolean z, String str, AbstractBinderC3274q qVar) throws Exception {
        boolean z2 = true;
        if (z || !m21248b(str, qVar, true, false).f21828a) {
            z2 = false;
        }
        return C3343y.m20966a(str, qVar, z, z2);
    }
}
