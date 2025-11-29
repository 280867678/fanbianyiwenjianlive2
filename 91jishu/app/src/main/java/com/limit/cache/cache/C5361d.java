package com.limit.cache.cache;

import com.limit.cache.ApplicationC5344b;
import com.shuyu.gsyvideoplayer.utils.NetworkUtils;
import java.util.concurrent.TimeUnit;
import p446h.AbstractC7557x;
import p446h.C7308c0;
import p446h.C7310d;
import p446h.C7320e0;

/* renamed from: com.limit.cache.cache.d */
/* loaded from: classes.dex */
public class C5361d {

    /* renamed from: a */
    public static final AbstractC7557x f22870a = new C5362a();

    /* renamed from: b */
    public static final AbstractC7557x f22871b = new C5363b();

    /* renamed from: c */
    public static final AbstractC7557x f22872c = new C5364c();

    /* renamed from: com.limit.cache.cache.d$a */
    /* loaded from: classes.dex */
    static class C5362a implements AbstractC7557x {
        C5362a() {
        }

        @Override // p446h.AbstractC7557x
        public C7320e0 intercept(AbstractC7557x.AbstractC7558a abstractC7558a) {
            C7308c0 mo714S = abstractC7558a.mo714S();
            C7320e0 mo713a = abstractC7558a.mo713a(mo714S);
            String m1670d = mo714S.m1670d("Cache-Control");
            if (mo713a.m1613J()) {
                if (m1670d != null && !m1670d.contains("no-store") && !m1670d.contains("no-cache") && !m1670d.contains("must-revalidate") && !m1670d.contains("max-age=0")) {
                    return mo713a;
                }
                C7320e0.C7321a m1584r = mo713a.m1610M().m1584r("Pragma");
                return m1584r.m1592j("Cache-Control", "public, max-age=216000").m1599c();
            }
            return mo713a;
        }
    }

    /* renamed from: com.limit.cache.cache.d$b */
    /* loaded from: classes.dex */
    static class C5363b implements AbstractC7557x {
        C5363b() {
        }

        @Override // p446h.AbstractC7557x
        public C7320e0 intercept(AbstractC7557x.AbstractC7558a abstractC7558a) {
            return abstractC7558a.mo713a(abstractC7558a.mo714S().m1665i().m1661b(new C7310d.C7311a().m1641c(7200, TimeUnit.SECONDS).m1639e().m1643a()).m1662a());
        }
    }

    /* renamed from: com.limit.cache.cache.d$c */
    /* loaded from: classes.dex */
    static class C5364c implements AbstractC7557x {
        C5364c() {
        }

        @Override // p446h.AbstractC7557x
        public C7320e0 intercept(AbstractC7557x.AbstractC7558a abstractC7558a) {
            C7308c0 mo714S = abstractC7558a.mo714S();
            if (!NetworkUtils.isConnected(ApplicationC5344b.f22811h)) {
                mo714S = mo714S.m1665i().m1661b(new C7310d.C7311a().m1641c(1800, TimeUnit.SECONDS).m1639e().m1643a()).m1662a();
            }
            return abstractC7558a.mo713a(mo714S);
        }
    }
}
