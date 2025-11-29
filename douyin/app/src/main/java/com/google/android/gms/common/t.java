package com.google.android.gms.common;

import android.content.Context;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.internal.j1;
import com.google.android.gms.common.internal.k1;
import com.google.android.gms.dynamic.f;
import com.google.android.gms.dynamite.DynamiteModule;
import java.util.concurrent.Callable;
import javax.annotation.CheckReturnValue;

/* JADX INFO: Access modifiers changed from: package-private */
@CheckReturnValue
/* loaded from: classes.dex */
public final class t {

    /* renamed from: a  reason: collision with root package name */
    private static volatile j1 f6081a;

    /* renamed from: b  reason: collision with root package name */
    private static final Object f6082b = new Object();

    /* renamed from: c  reason: collision with root package name */
    private static Context f6083c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized void a(Context context) {
        synchronized (t.class) {
            if (f6083c != null) {
                Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
            } else if (context != null) {
                f6083c = context.getApplicationContext();
            }
        }
    }

    private static c0 b(final String str, final v vVar, final boolean z, boolean z2) {
        try {
            if (f6081a == null) {
                a0.a(f6083c);
                synchronized (f6082b) {
                    if (f6081a == null) {
                        f6081a = k1.a(DynamiteModule.a(f6083c, DynamiteModule.l, "com.google.android.gms.googlecertificates").a("com.google.android.gms.common.GoogleCertificatesImpl"));
                    }
                }
            }
            a0.a(f6083c);
            try {
                if (f6081a.a(new zzk(str, vVar, z, z2), f.a(f6083c.getPackageManager()))) {
                    return c0.c();
                }
                return c0.a(new Callable(z, str, vVar) { // from class: com.google.android.gms.common.u

                    /* renamed from: a  reason: collision with root package name */
                    private final boolean f6084a;

                    /* renamed from: b  reason: collision with root package name */
                    private final String f6085b;

                    /* renamed from: c  reason: collision with root package name */
                    private final v f6086c;

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f6084a = z;
                        this.f6085b = str;
                        this.f6086c = vVar;
                    }

                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return t.a(this.f6084a, this.f6085b, this.f6086c);
                    }
                });
            } catch (RemoteException e) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
                return c0.a("module call", e);
            }
        } catch (DynamiteModule.LoadingException e2) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
            String valueOf = String.valueOf(e2.getMessage());
            return c0.a(valueOf.length() != 0 ? "module init: ".concat(valueOf) : new String("module init: "), e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static c0 a(String str, v vVar, boolean z, boolean z2) {
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            return b(str, vVar, z, z2);
        } finally {
            StrictMode.setThreadPolicy(allowThreadDiskReads);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ String a(boolean z, String str, v vVar) throws Exception {
        boolean z2 = true;
        if (z || !b(str, vVar, true, false).f5929a) {
            z2 = false;
        }
        return c0.a(str, vVar, z, z2);
    }
}
