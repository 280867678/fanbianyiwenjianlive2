package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.database.ContentObserver;
import android.util.Log;
import androidx.core.content.PermissionChecker;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzcx implements zzcs {

    /* renamed from: a */
    public static zzcx f20374a;

    /* renamed from: b */
    public final Context f20375b;

    /* renamed from: c */
    public final ContentObserver f20376c;

    public zzcx(Context context) {
        this.f20375b = context;
        this.f20376c = new zzcz(this, null);
        context.getContentResolver().registerContentObserver(zzck.f20343a, true, this.f20376c);
    }

    /* renamed from: a */
    public static zzcx m23941a(Context context) {
        zzcx zzcxVar;
        synchronized (zzcx.class) {
            if (f20374a == null) {
                f20374a = PermissionChecker.m40127a(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0 ? new zzcx(context) : new zzcx();
            }
            zzcxVar = f20374a;
        }
        return zzcxVar;
    }

    /* renamed from: b */
    public final /* synthetic */ String m23940b(String str) {
        return zzck.m23958a(this.f20375b.getContentResolver(), str, (String) null);
    }

    /* renamed from: c */
    public final String mo23904a(final String str) {
        if (this.f20375b == null) {
            return null;
        }
        try {
            return (String) zzcv.m23944a(new zzcu(this, str) { // from class: com.google.android.gms.internal.measurement.zzcw

                /* renamed from: a */
                public final zzcx f20372a;

                /* renamed from: b */
                public final String f20373b;

                {
                    this.f20372a = this;
                    this.f20373b = str;
                }

                @Override // com.google.android.gms.internal.measurement.zzcu
                /* renamed from: b */
                public final Object mo23943b() {
                    return this.f20372a.m23940b(this.f20373b);
                }
            });
        } catch (IllegalStateException | SecurityException e) {
            String valueOf = String.valueOf(str);
            Log.e("GservicesLoader", valueOf.length() != 0 ? "Unable to read GServices for: ".concat(valueOf) : new String("Unable to read GServices for: "), e);
            return null;
        }
    }

    public zzcx() {
        this.f20375b = null;
        this.f20376c = null;
    }

    /* renamed from: a */
    public static synchronized void m23942a() {
        synchronized (zzcx.class) {
            if (!(f20374a == null || f20374a.f20375b == null || f20374a.f20376c == null)) {
                f20374a.f20375b.getContentResolver().unregisterContentObserver(f20374a.f20376c);
            }
            f20374a = null;
        }
    }
}
