package com.limit.cache.cache;

import com.limit.cache.ApplicationC5319b;
import com.shuyu.gsyvideoplayer.utils.NetworkUtils;
import java.util.concurrent.TimeUnit;
import p448h.AbstractC7530x;
import p448h.C7281c0;
import p448h.C7283d;
import p448h.C7293e0;

/* renamed from: com.limit.cache.cache.d */
/* loaded from: classes.dex */
public class C5336d {

    /* renamed from: a */
    public static final AbstractC7530x f20717a = new C5337a();

    /* renamed from: b */
    public static final AbstractC7530x f20718b = new C5338b();

    /* renamed from: c */
    public static final AbstractC7530x f20719c = new C5339c();

    /* renamed from: com.limit.cache.cache.d$a */
    /* loaded from: classes.dex */
    static class C5337a implements AbstractC7530x {
        C5337a() {
        }

        @Override // p448h.AbstractC7530x
        public C7293e0 intercept(AbstractC7530x.AbstractC7531a abstractC7531a) {
            C7281c0 mo25528S = abstractC7531a.mo25528S();
            C7293e0 mo25529a = abstractC7531a.mo25529a(mo25528S);
            String mo25186d = mo25528S.mo25186d("Cache-Control");
            if (mo25529a.mo25244J()) {
                if (mo25186d != null && !mo25186d.contains("no-store") && !mo25186d.contains("no-cache") && !mo25186d.contains("must-revalidate") && !mo25186d.contains("max-age=0")) {
                    return mo25529a;
                }
                C7293e0.C7294a mo25273r = mo25529a.mo25247M().mo25273r("Pragma");
                return mo25273r.mo25265j("Cache-Control", "public, max-age=216000").mo25260c();
            }
            return mo25529a;
        }
    }

    /* renamed from: com.limit.cache.cache.d$b */
    /* loaded from: classes.dex */
    static class C5338b implements AbstractC7530x {
        C5338b() {
        }

        @Override // p448h.AbstractC7530x
        public C7293e0 intercept(AbstractC7530x.AbstractC7531a abstractC7531a) {
            return abstractC7531a.mo25529a(abstractC7531a.mo25528S().mo25191i().mo25196b(new C7283d.C7284a().mo25216c(7200, TimeUnit.SECONDS).mo25218e().mo25215a()).mo25195a());
        }
    }

    /* renamed from: com.limit.cache.cache.d$c */
    /* loaded from: classes.dex */
    static class C5339c implements AbstractC7530x {
        C5339c() {
        }

        @Override // p448h.AbstractC7530x
        public C7293e0 intercept(AbstractC7530x.AbstractC7531a abstractC7531a) {
            C7281c0 mo25528S = abstractC7531a.mo25528S();
            if (!NetworkUtils.isConnected(ApplicationC5319b.f20658h)) {
                mo25528S = mo25528S.mo25191i().mo25196b(new C7283d.C7284a().mo25216c(1800, TimeUnit.SECONDS).mo25218e().mo25215a()).mo25195a();
            }
            return abstractC7531a.mo25529a(mo25528S);
        }
    }
}
