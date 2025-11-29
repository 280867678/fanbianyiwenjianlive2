package com.google.android.gms.common;

import android.content.Context;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.zzm;
import com.google.android.gms.common.internal.zzn;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final class zzc {

    /* renamed from: a */
    public static volatile zzm f20118a;

    /* renamed from: b */
    public static final Object f20119b = new Object();

    /* renamed from: c */
    public static Context f20120c;

    /* renamed from: a */
    public static synchronized void m24712a(Context context) {
        synchronized (zzc.class) {
            if (f20120c != null) {
                Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
            } else if (context != null) {
                f20120c = context.getApplicationContext();
            }
        }
    }

    /* renamed from: b */
    public static zzm m24709b(final String str, final zze zzeVar, final boolean z, boolean z2) {
        try {
            if (f20118a == null) {
                Preconditions.m24858a(f20120c);
                synchronized (f20119b) {
                    if (f20118a == null) {
                        f20118a = zzn.m24780a(DynamiteModule.m24666a(f20120c, DynamiteModule.f20151k, "com.google.android.gms.googlecertificates").m24661a("com.google.android.gms.common.GoogleCertificatesImpl"));
                    }
                }
            }
            Preconditions.m24858a(f20120c);
            try {
                if (f20118a.mo24779a(new zzk(str, zzeVar, z, z2), ObjectWrapper.m24693a(f20120c.getPackageManager()))) {
                    return zzm.m24698b();
                }
                return zzm.m24699a(new Callable(z, str, zzeVar) { // from class: com.google.android.gms.common.zzd

                    /* renamed from: a */
                    public final boolean f20121a;

                    /* renamed from: b */
                    public final String f20122b;

                    /* renamed from: c */
                    public final zze f20123c;

                    {
                        this.f20121a = z;
                        this.f20122b = str;
                        this.f20123c = zzeVar;
                    }

                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return zzc.m24710a(this.f20121a, this.f20122b, this.f20123c);
                    }
                });
            } catch (RemoteException e) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
                return zzm.m24700a("module call", e);
            }
        } catch (DynamiteModule.LoadingException e2) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
            String valueOf = String.valueOf(e2.getMessage());
            return zzm.m24700a(valueOf.length() != 0 ? "module init: ".concat(valueOf) : new String("module init: "), e2);
        }
    }

    /* renamed from: a */
    public static zzm m24711a(String str, zze zzeVar, boolean z, boolean z2) {
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            return m24709b(str, zzeVar, z, z2);
        } finally {
            StrictMode.setThreadPolicy(allowThreadDiskReads);
        }
    }

    /* renamed from: a */
    public static final /* synthetic */ String m24710a(boolean z, String str, zze zzeVar) throws Exception {
        boolean z2 = true;
        if (z || !m24709b(str, zzeVar, true, false).f20134b) {
            z2 = false;
        }
        return zzm.m24701a(str, zzeVar, z, z2);
    }
}
