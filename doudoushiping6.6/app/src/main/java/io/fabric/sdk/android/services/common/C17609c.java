package io.fabric.sdk.android.services.common;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import io.fabric.sdk.android.C17558d;
import io.fabric.sdk.android.services.p463c.AbstractC17602d;
import io.fabric.sdk.android.services.p463c.C17603e;

/* renamed from: io.fabric.sdk.android.services.common.c */
/* loaded from: classes.dex */
class C17609c {

    /* renamed from: a */
    private static final String f55921a = "TwitterAdvertisingInfoPreferences";

    /* renamed from: b */
    private static final String f55922b = "limit_ad_tracking_enabled";

    /* renamed from: c */
    private static final String f55923c = "advertising_id";

    /* renamed from: d */
    private final Context f55924d;

    /* renamed from: e */
    private final AbstractC17602d f55925e;

    public C17609c(Context context) {
        this.f55924d = context.getApplicationContext();
        this.f55925e = new C17603e(context, f55921a);
    }

    /* renamed from: a */
    public C17608b m17836a() {
        C17608b b = m17832b();
        if (m17829c(b)) {
            C17558d.m18063i().mo18001a(C17558d.f55732a, "Using AdvertisingInfo from Preference Store");
            m17835a(b);
            return b;
        }
        C17608b e = m17827e();
        m17831b(e);
        return e;
    }

    /* renamed from: a */
    private void m17835a(final C17608b bVar) {
        new Thread(new AbstractRunnableC17618h() { // from class: io.fabric.sdk.android.services.common.c.1
            @Override // io.fabric.sdk.android.services.common.AbstractRunnableC17618h
            /* renamed from: a */
            public void mo17801a() {
                C17608b e = C17609c.this.m17827e();
                if (!bVar.equals(e)) {
                    C17558d.m18063i().mo18001a(C17558d.f55732a, "Asychronously getting Advertising Info and storing it to preferences");
                    C17609c.this.m17831b(e);
                }
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"CommitPrefEdits"})
    /* renamed from: b */
    public void m17831b(C17608b bVar) {
        if (m17829c(bVar)) {
            AbstractC17602d dVar = this.f55925e;
            dVar.mo17929a(dVar.mo17928b().putString(f55923c, bVar.f55919a).putBoolean(f55922b, bVar.f55920b));
            return;
        }
        AbstractC17602d dVar2 = this.f55925e;
        dVar2.mo17929a(dVar2.mo17928b().remove(f55923c).remove(f55922b));
    }

    /* renamed from: b */
    protected C17608b m17832b() {
        return new C17608b(this.f55925e.mo17930a().getString(f55923c, ""), this.f55925e.mo17930a().getBoolean(f55922b, false));
    }

    /* renamed from: c */
    public AbstractC17616f m17830c() {
        return new C17611d(this.f55924d);
    }

    /* renamed from: d */
    public AbstractC17616f m17828d() {
        return new C17612e(this.f55924d);
    }

    /* renamed from: c */
    private boolean m17829c(C17608b bVar) {
        return bVar != null && !TextUtils.isEmpty(bVar.f55919a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public C17608b m17827e() {
        C17608b a = m17830c().mo17819a();
        if (!m17829c(a)) {
            a = m17828d().mo17819a();
            if (!m17829c(a)) {
                C17558d.m18063i().mo18001a(C17558d.f55732a, "AdvertisingInfo not present");
            } else {
                C17558d.m18063i().mo18001a(C17558d.f55732a, "Using AdvertisingInfo from Service Provider");
            }
        } else {
            C17558d.m18063i().mo18001a(C17558d.f55732a, "Using AdvertisingInfo from Reflection Provider");
        }
        return a;
    }
}
