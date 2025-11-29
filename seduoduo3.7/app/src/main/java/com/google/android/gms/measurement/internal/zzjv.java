package com.google.android.gms.measurement.internal;

import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.internal.measurement.zzmb;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.Locale;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
/* loaded from: classes.dex */
public final class zzjv extends zzkm {

    /* renamed from: d */
    public String f21861d;

    /* renamed from: e */
    public boolean f21862e;

    /* renamed from: f */
    public long f21863f;

    public zzjv(zzkp zzkpVar) {
        super(zzkpVar);
    }

    @NonNull
    @WorkerThread
    /* renamed from: a */
    public final Pair<String, Boolean> m22181a(String str, zzad zzadVar) {
        if (!zzmb.m23010a() || !m22337l().m21929a(zzat.f21155Sa) || zzadVar.m22762c()) {
            return m22180b(str);
        }
        return new Pair<>("", false);
    }

    @NonNull
    @WorkerThread
    @Deprecated
    /* renamed from: b */
    public final Pair<String, Boolean> m22180b(String str) {
        mo22342c();
        long a = mo22132a().mo24757a();
        String str2 = this.f21861d;
        if (str2 != null && a < this.f21863f) {
            return new Pair<>(str2, Boolean.valueOf(this.f21862e));
        }
        this.f21863f = a + m22337l().m21917e(str);
        AdvertisingIdClient.m25003a(true);
        try {
            AdvertisingIdClient.Info a2 = AdvertisingIdClient.m25007a(mo22088f());
            if (a2 != null) {
                this.f21861d = a2.m24999a();
                this.f21862e = a2.m24998b();
            }
            if (this.f21861d == null) {
                this.f21861d = "";
            }
        } catch (Exception e) {
            mo22086h().m22569z().m22566a("Unable to get advertising id", e);
            this.f21861d = "";
        }
        AdvertisingIdClient.m25003a(false);
        return new Pair<>(this.f21861d, Boolean.valueOf(this.f21862e));
    }

    @Override // com.google.android.gms.measurement.internal.zzkm
    /* renamed from: u */
    public final boolean mo21953u() {
        return false;
    }

    @WorkerThread
    @Deprecated
    /* renamed from: a */
    public final String m22182a(String str) {
        mo22342c();
        String str2 = (String) m22180b(str).first;
        MessageDigest u = zzkx.m21960u();
        if (u == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, u.digest(str2.getBytes())));
    }
}
