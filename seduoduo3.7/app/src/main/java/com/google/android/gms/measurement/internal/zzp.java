package com.google.android.gms.measurement.internal;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.WorkerThread;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzp {

    /* renamed from: a */
    public final zzgb f21996a;

    public zzp(zzgb zzgbVar) {
        this.f21996a = zzgbVar;
    }

    @WorkerThread
    /* renamed from: a */
    public final void m21952a() {
        this.f21996a.mo22087g().mo22342c();
        if (m21948d()) {
            if (m21949c()) {
                this.f21996a.m22379o().f21428B.m22454a(null);
                Bundle bundle = new Bundle();
                bundle.putString("source", "(not set)");
                bundle.putString("medium", "(not set)");
                bundle.putString("_cis", "intent");
                bundle.putLong("_cc", 1L);
                this.f21996a.m22374t().m22294a("auto", "_cmpx", bundle);
            } else {
                String a = this.f21996a.m22379o().f21428B.m22455a();
                if (TextUtils.isEmpty(a)) {
                    this.f21996a.mo22086h().m22575t().m22567a("Cache still valid but referrer not found");
                } else {
                    long a2 = ((this.f21996a.m22379o().f21429C.m22460a() / 3600000) - 1) * 3600000;
                    Uri parse = Uri.parse(a);
                    Bundle bundle2 = new Bundle();
                    Pair pair = new Pair(parse.getPath(), bundle2);
                    for (String str : parse.getQueryParameterNames()) {
                        bundle2.putString(str, parse.getQueryParameter(str));
                    }
                    ((Bundle) pair.second).putLong("_cc", a2);
                    this.f21996a.m22374t().m22294a((String) pair.first, "_cmp", (Bundle) pair.second);
                }
                this.f21996a.m22379o().f21428B.m22454a(null);
            }
            this.f21996a.m22379o().f21429C.m22459a(0L);
        }
    }

    /* renamed from: b */
    public final void m21950b() {
        if (m21948d() && m21949c()) {
            this.f21996a.m22379o().f21428B.m22454a(null);
        }
    }

    /* renamed from: c */
    public final boolean m21949c() {
        return m21948d() && this.f21996a.mo22132a().mo24756b() - this.f21996a.m22379o().f21429C.m22460a() > this.f21996a.m22391b().m21926a((String) null, zzat.f21147Oa);
    }

    /* renamed from: d */
    public final boolean m21948d() {
        return this.f21996a.m22379o().f21429C.m22460a() > 0;
    }

    @WorkerThread
    /* renamed from: a */
    public final void m21951a(String str, Bundle bundle) {
        String str2;
        this.f21996a.mo22087g().mo22342c();
        if (!this.f21996a.m22387c()) {
            if (bundle == null || bundle.isEmpty()) {
                str2 = null;
            } else {
                if (str == null || str.isEmpty()) {
                    str = "auto";
                }
                Uri.Builder builder = new Uri.Builder();
                builder.path(str);
                for (String str3 : bundle.keySet()) {
                    builder.appendQueryParameter(str3, bundle.getString(str3));
                }
                str2 = builder.build().toString();
            }
            if (!TextUtils.isEmpty(str2)) {
                this.f21996a.m22379o().f21428B.m22454a(str2);
                this.f21996a.m22379o().f21429C.m22459a(this.f21996a.mo22132a().mo24756b());
            }
        }
    }
}
