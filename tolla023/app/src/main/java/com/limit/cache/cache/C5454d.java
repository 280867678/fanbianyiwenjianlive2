package com.limit.cache.cache;

import com.limit.cache.ApplicationC5437b;
import com.shuyu.gsyvideoplayer.utils.NetworkUtils;
import java.util.concurrent.TimeUnit;
import p451h.AbstractC7921x;
import p451h.C7651c0;
import p451h.C7653d;
import p451h.C7663e0;

/* renamed from: com.limit.cache.cache.d */
/* loaded from: classes.dex */
public class C5454d {

    /* renamed from: a */
    public static final AbstractC7921x f23145a = new C5455a();

    /* renamed from: b */
    public static final AbstractC7921x f23146b = new C5456b();

    /* renamed from: c */
    public static final AbstractC7921x f23147c = new C5457c();

    /* renamed from: com.limit.cache.cache.d$a */
    /* loaded from: classes.dex */
    static class C5455a implements AbstractC7921x {
        C5455a() {
        }

        @Override // p451h.AbstractC7921x
        public C7663e0 intercept(AbstractC7921x.AbstractC7922a abstractC7922a) {
            C7651c0 mo762S = abstractC7922a.mo762S();
            C7663e0 mo761a = abstractC7922a.mo761a(mo762S);
            String m1784d = mo762S.m1784d("Cache-Control");
            if (mo761a.m1724L()) {
                if (m1784d != null && !m1784d.contains("no-store") && !m1784d.contains("no-cache") && !m1784d.contains("must-revalidate") && !m1784d.contains("max-age=0")) {
                    return mo761a;
                }
                C7663e0.C7664a m1695r = mo761a.m1721O().m1695r("Pragma");
                return m1695r.m1703j("Cache-Control", "public, max-age=216000").m1710c();
            }
            return mo761a;
        }
    }

    /* renamed from: com.limit.cache.cache.d$b */
    /* loaded from: classes.dex */
    static class C5456b implements AbstractC7921x {
        C5456b() {
        }

        @Override // p451h.AbstractC7921x
        public C7663e0 intercept(AbstractC7921x.AbstractC7922a abstractC7922a) {
            return abstractC7922a.mo761a(abstractC7922a.mo762S().m1779i().m1775b(new C7653d.C7654a().m1755c(7200, TimeUnit.SECONDS).m1753e().m1757a()).m1776a());
        }
    }

    /* renamed from: com.limit.cache.cache.d$c */
    /* loaded from: classes.dex */
    static class C5457c implements AbstractC7921x {
        C5457c() {
        }

        @Override // p451h.AbstractC7921x
        public C7663e0 intercept(AbstractC7921x.AbstractC7922a abstractC7922a) {
            C7651c0 mo762S = abstractC7922a.mo762S();
            if (!NetworkUtils.isConnected(ApplicationC5437b.f23061h)) {
                mo762S = mo762S.m1779i().m1775b(new C7653d.C7654a().m1755c(1800, TimeUnit.SECONDS).m1753e().m1757a()).m1776a();
            }
            return abstractC7922a.mo761a(mo762S);
        }
    }
}
