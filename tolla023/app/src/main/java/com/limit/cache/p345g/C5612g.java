package com.limit.cache.p345g;

import androidx.fragment.app.FragmentActivity;
import com.basics.frame.bean.EventType;
import com.limit.cache.bean.AdData;
import com.limit.cache.bean.Category;
import com.limit.cache.bean.ConfigEntity;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.Recommend;
import com.limit.cache.p341d.C5479l;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p347i.AbstractC5693c;
import com.limit.shortvideo.p352dc.MarqueeData;
import com.limit.shortvideo.p352dc.UpLoadLimit;
import com.trello.rxlifecycle2.components.support.RxFragment;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import org.greenrobot.eventbus.AbstractC8178m;
import org.greenrobot.eventbus.C8162c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.p093l.C1474g;
import p063c.p089d.p090a.p093l.C1493w;
import p063c.p089d.p090a.p093l.C1495y;
import p063c.p244l.p245a.p246e.AbstractC3183d;
import p063c.p244l.p245a.p246e.C3182c;
import p426f.C7487r;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.g.g */
/* loaded from: classes.dex */
public final class C5612g {

    /* renamed from: a */
    private final AbstractC5693c f23448a;

    /* renamed from: b */
    private List<? extends Category> f23449b;

    /* renamed from: com.limit.cache.g.g$a */
    /* loaded from: classes.dex */
    public static final class C5613a extends AbstractC5583c<Object> {
        C5613a(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: f */
        public void mo5536f(String str) {
            C7603l.m1980e(str, "msg");
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: i */
        protected void mo5480i(Object obj) {
            C1495y.f6883a.m21624d("clickObGameTime", Long.valueOf(System.currentTimeMillis()));
        }
    }

    /* renamed from: com.limit.cache.g.g$b */
    /* loaded from: classes.dex */
    public static final class C5614b extends AbstractC5583c<AdData> {
        C5614b(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(AdData adData) {
            if (adData != null) {
                C5479l.m8242t(adData);
            }
        }
    }

    /* renamed from: com.limit.cache.g.g$c */
    /* loaded from: classes.dex */
    public static final class C5615c extends AbstractC3183d<MarqueeData> {
        C5615c(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
        }

        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: i */
        public void mo5611g(MarqueeData marqueeData) {
            if (marqueeData != null) {
                C5479l.m8237y(marqueeData);
            }
        }
    }

    /* renamed from: com.limit.cache.g.g$d */
    /* loaded from: classes.dex */
    public static final class C5616d extends AbstractC5583c<ListEntity<Category>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5616d(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            C5612g.this = r1;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: f */
        public void mo5536f(String str) {
            C7603l.m1980e(str, "msg");
            super.mo5536f(str);
            C5612g.this.f23448a.mo7322c();
            C5612g.this.f23448a.mo7486j(C5479l.m8258d());
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ListEntity<Category> listEntity) {
            List<Category> list;
            Boolean bool = null;
            C5612g.this.f23449b = listEntity == null ? null : listEntity.getList();
            if (listEntity != null && (list = listEntity.getList()) != null) {
                bool = Boolean.valueOf(!list.isEmpty());
            }
            C7603l.m1982c(bool);
            if (bool.booleanValue()) {
                C5479l.m8274D(listEntity.getList());
            }
            ArrayList arrayList = (ArrayList) C5479l.m8251k();
            if (arrayList.isEmpty()) {
                List<Category> list2 = C5612g.this.f23449b;
                C7603l.m1982c(list2);
                for (Category category : list2) {
                    C7603l.m1982c(category);
                    arrayList.add(String.valueOf(category.getId()));
                }
                C5479l.m8238x(arrayList);
            }
            C5612g.this.m7781m();
        }
    }

    /* renamed from: com.limit.cache.g.g$e */
    /* loaded from: classes.dex */
    public static final class C5617e extends AbstractC5583c<Recommend> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5617e(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            C5612g.this = r1;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c, p397d.p398a.AbstractC7256j
        /* renamed from: a */
        public void mo248a(Throwable th) {
            C7603l.m1980e(th, "e");
            super.mo248a(th);
            C5612g.this.f23448a.mo7322c();
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(Recommend recommend) {
            if ((recommend == null ? null : recommend.getList()) != null) {
                C5612g.this.f23448a.mo7309o(recommend.getList());
            }
        }

        @Override // com.limit.cache.p343f.AbstractC5583c, p397d.p398a.AbstractC7256j
        public void onComplete() {
            super.onComplete();
            C5612g.this.f23448a.mo7300w();
        }
    }

    /* renamed from: com.limit.cache.g.g$f */
    /* loaded from: classes.dex */
    public static final class C5618f extends AbstractC3183d<UpLoadLimit> {
        C5618f(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: e */
        public void mo5613e(String str) {
            C7603l.m1980e(str, "msg");
        }

        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: i */
        public void mo5611g(UpLoadLimit upLoadLimit) {
            C5479l.f23177a.m8267K(upLoadLimit);
        }
    }

    public C5612g(AbstractC5693c abstractC5693c) {
        C7603l.m1980e(abstractC5693c, "mView");
        this.f23448a = abstractC5693c;
        C8162c.m177c().m164p(this);
    }

    /* renamed from: j */
    private final C7487r m7784j() {
        C5594i.m7839b().m7881n1().m2583k(C1493w.m21633g((RxFragment) this.f23448a)).mo2505d(new C5616d(((RxFragment) this.f23448a).getActivity()));
        return C7487r.f29901a;
    }

    /* renamed from: m */
    public final void m7781m() {
        if (this.f23449b == null) {
            return;
        }
        List<String> m8251k = C5479l.m8251k();
        ArrayList arrayList = new ArrayList();
        for (String str : m8251k) {
            List<? extends Category> list = this.f23449b;
            C7603l.m1982c(list);
            for (Category category : list) {
                C7603l.m1982c(category);
                if (C7603l.m1984a(str, String.valueOf(category.getId()))) {
                    arrayList.add(category);
                }
            }
        }
        Collections.sort(this.f23449b);
        AbstractC5693c abstractC5693c = this.f23448a;
        List<? extends Category> list2 = this.f23449b;
        C7603l.m1982c(list2);
        abstractC5693c.mo7486j(new ArrayList(list2));
    }

    /* renamed from: e */
    public final void m7789e() {
        Object m21627a = C1495y.f6883a.m21627a("clickObGameTime", 0L);
        Objects.requireNonNull(m21627a, "null cannot be cast to non-null type kotlin.Long");
        long longValue = ((Long) m21627a).longValue();
        if (longValue == 0 || System.currentTimeMillis() - longValue > 86400000) {
            C5594i.m7839b().m7965E0().m2583k(C1493w.m21633g((RxFragment) this.f23448a)).mo2505d(new C5613a(((RxFragment) this.f23448a).getActivity()));
        }
    }

    @AbstractC8178m(threadMode = ThreadMode.MAIN)
    public final void eventReceiver(String str) {
        C7603l.m1980e(str, "eventType");
        if (C7603l.m1984a(str, EventType.EVENT_REFRESH_HOME_CATEGORIES)) {
            m7781m();
        }
    }

    /* renamed from: f */
    public void m7788f() {
        C8162c.m177c().m162r(this);
    }

    /* renamed from: g */
    public final void m7787g() {
        m7786h();
        m7782l();
    }

    /* renamed from: h */
    public final void m7786h() {
        C5594i.m7839b().m7932V().m2583k(C1493w.m21633g((RxFragment) this.f23448a)).mo2505d(new C5614b(((RxFragment) this.f23448a).getActivity()));
    }

    /* renamed from: i */
    public final void m7785i(boolean z) {
        if (!z || C5479l.m8259c() == null) {
            m7784j();
            return;
        }
        try {
            ConfigEntity.CategoryHome m8259c = C5479l.m8259c();
            if (m8259c == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.limit.cache.bean.ConfigEntity.CategoryHome");
            }
            this.f23449b = m8259c.getList();
            List<Category> list = m8259c.getList();
            C7603l.m1981d(list, "mListEntity.list");
            if (!list.isEmpty()) {
                C5479l.m8274D(m8259c.getList());
            }
            ArrayList arrayList = (ArrayList) C5479l.m8251k();
            if (arrayList.isEmpty()) {
                List<? extends Category> list2 = this.f23449b;
                C7603l.m1982c(list2);
                for (Category category : list2) {
                    C7603l.m1982c(category);
                    arrayList.add(String.valueOf(category.getId()));
                }
                C5479l.m8238x(arrayList);
            }
            m7781m();
        } catch (Exception e) {
            m7784j();
            C1474g.f6864a.m21704a(C7603l.m1974k("getCategory:", e));
        }
    }

    /* renamed from: k */
    public final C7487r m7783k() {
        C5594i.m7839b().m7854z0().m2583k(C1493w.m21633g((RxFragment) this.f23448a)).mo2505d(new C5617e(((RxFragment) this.f23448a).getActivity()));
        return C7487r.f29901a;
    }

    /* renamed from: l */
    public final void m7782l() {
        C3182c.m15947d().m15925n().m2583k(C1493w.m21633g((RxFragment) this.f23448a)).mo2505d(new C5615c(((RxFragment) this.f23448a).getActivity()));
    }

    /* renamed from: n */
    public final void m7780n() {
        C3182c.m15947d().m15940A().m2583k(C1493w.m21633g((RxFragment) this.f23448a)).mo2505d(new C5618f(((RxFragment) this.f23448a).getActivity()));
    }
}
