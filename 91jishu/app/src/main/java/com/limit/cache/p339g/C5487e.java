package com.limit.cache.p339g;

import androidx.fragment.app.FragmentActivity;
import com.basics.frame.bean.EventType;
import com.limit.cache.bean.AdData;
import com.limit.cache.bean.Category;
import com.limit.cache.bean.ConfigEntity;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.p336d.C5379k;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.limit.cache.p341i.AbstractC5555a;
import com.limit.shortvideo.p347dc.MarqueeData;
import com.limit.shortvideo.p347dc.UpLoadLimit;
import com.trello.rxlifecycle2.components.support.RxFragment;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.greenrobot.eventbus.AbstractC7802m;
import org.greenrobot.eventbus.C7786c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.p093l.C1459g;
import p063c.p089d.p090a.p093l.C1477v;
import p063c.p242k.p243a.p244e.AbstractC3159d;
import p063c.p242k.p243a.p244e.C3158c;
import p421f.C7145r;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.g.e */
/* loaded from: classes.dex */
public final class C5487e {

    /* renamed from: a */
    private final AbstractC5555a f23126a;

    /* renamed from: b */
    private List<? extends Category> f23127b;

    /* renamed from: com.limit.cache.g.e$a */
    /* loaded from: classes.dex */
    public static final class C5488a extends AbstractC5471c<AdData> {
        C5488a(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(AdData adData) {
            if (adData != null) {
                C5379k.m7454p(adData);
            }
        }
    }

    /* renamed from: com.limit.cache.g.e$b */
    /* loaded from: classes.dex */
    public static final class C5489b extends AbstractC3159d<MarqueeData> {
        C5489b(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3159d
        /* renamed from: i */
        public void mo5436g(MarqueeData marqueeData) {
            if (marqueeData != null) {
                C5379k.m7449u(marqueeData);
            }
        }
    }

    /* renamed from: com.limit.cache.g.e$c */
    /* loaded from: classes.dex */
    public static final class C5490c extends AbstractC5471c<ListEntity<Category>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5490c(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            C5487e.this = r1;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: f */
        public void mo5405f(String str) {
            C7261l.m1863e(str, "msg");
            super.mo5405f(str);
            C5487e.this.f23126a.mo6918a();
            C5487e.this.f23126a.mo6880n(C5379k.m7466d());
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(ListEntity<Category> listEntity) {
            List<Category> list;
            Boolean bool = null;
            C5487e.this.f23127b = listEntity == null ? null : listEntity.getList();
            if (listEntity != null && (list = listEntity.getList()) != null) {
                bool = Boolean.valueOf(!list.isEmpty());
            }
            C7261l.m1865c(bool);
            if (bool.booleanValue()) {
                C5379k.m7444z(listEntity.getList());
            }
            ArrayList arrayList = (ArrayList) C5379k.m7460j();
            if (arrayList.isEmpty()) {
                List<Category> list2 = C5487e.this.f23127b;
                C7261l.m1865c(list2);
                for (Category category : list2) {
                    C7261l.m1865c(category);
                    arrayList.add(String.valueOf(category.getId()));
                }
                C5379k.m7450t(arrayList);
            }
            C5487e.this.m7087k();
        }
    }

    /* renamed from: com.limit.cache.g.e$d */
    /* loaded from: classes.dex */
    public static final class C5491d extends AbstractC3159d<UpLoadLimit> {
        C5491d(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p242k.p243a.p244e.AbstractC3159d
        /* renamed from: e */
        public void mo5438e(String str) {
            C7261l.m1863e(str, "msg");
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3159d
        /* renamed from: i */
        public void mo5436g(UpLoadLimit upLoadLimit) {
            C5379k.f22897a.m7474E(upLoadLimit);
        }
    }

    public C5487e(AbstractC5555a abstractC5555a) {
        C7261l.m1863e(abstractC5555a, "mView");
        this.f23126a = abstractC5555a;
        C7786c.m177c().m164p(this);
    }

    /* renamed from: i */
    private final C7145r m7089i() {
        C5482i.m7101b().m7180Q0().m2454k(C1477v.m20620g((RxFragment) this.f23126a)).mo2376d(new C5490c(((RxFragment) this.f23126a).getActivity()));
        return C7145r.f29143a;
    }

    /* renamed from: k */
    public final void m7087k() {
        if (this.f23127b == null) {
            return;
        }
        List<String> m7460j = C5379k.m7460j();
        ArrayList arrayList = new ArrayList();
        for (String str : m7460j) {
            List<? extends Category> list = this.f23127b;
            C7261l.m1865c(list);
            for (Category category : list) {
                C7261l.m1865c(category);
                if (C7261l.m1867a(str, String.valueOf(category.getId()))) {
                    arrayList.add(category);
                }
            }
        }
        Collections.sort(this.f23127b);
        AbstractC5555a abstractC5555a = this.f23126a;
        List<? extends Category> list2 = this.f23127b;
        C7261l.m1865c(list2);
        abstractC5555a.mo6880n(new ArrayList(list2));
    }

    /* renamed from: e */
    public void m7093e() {
        C7786c.m177c().m162r(this);
    }

    @AbstractC7802m(threadMode = ThreadMode.MAIN)
    public final void eventReceiver(String str) {
        C7261l.m1863e(str, "eventType");
        if (C7261l.m1867a(str, EventType.EVENT_REFRESH_HOME_CATEGORIES)) {
            m7087k();
        }
    }

    /* renamed from: f */
    public final void m7092f() {
        m7091g();
        m7088j();
    }

    /* renamed from: g */
    public final void m7091g() {
        C5482i.m7101b().m7191L().m2454k(C1477v.m20620g((RxFragment) this.f23126a)).mo2376d(new C5488a(((RxFragment) this.f23126a).getActivity()));
    }

    /* renamed from: h */
    public final void m7090h(boolean z) {
        if (!z || C5379k.m7467c() == null) {
            m7089i();
            return;
        }
        try {
            ConfigEntity.CategoryHome m7467c = C5379k.m7467c();
            if (m7467c == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.limit.cache.bean.ConfigEntity.CategoryHome");
            }
            this.f23127b = m7467c.getList();
            List<Category> list = m7467c.getList();
            C7261l.m1864d(list, "mListEntity.list");
            if (!list.isEmpty()) {
                C5379k.m7444z(m7467c.getList());
            }
            ArrayList arrayList = (ArrayList) C5379k.m7460j();
            if (arrayList.isEmpty()) {
                List<? extends Category> list2 = this.f23127b;
                C7261l.m1865c(list2);
                for (Category category : list2) {
                    C7261l.m1865c(category);
                    arrayList.add(String.valueOf(category.getId()));
                }
                C5379k.m7450t(arrayList);
            }
            m7087k();
        } catch (Exception e) {
            m7089i();
            C1459g.f6860a.m20683a(C7261l.m1857k("getCategory:", e));
        }
    }

    /* renamed from: j */
    public final void m7088j() {
        C3158c.m14947c().m14933j().m2454k(C1477v.m20620g((RxFragment) this.f23126a)).mo2376d(new C5489b(((RxFragment) this.f23126a).getActivity()));
    }

    /* renamed from: l */
    public final void m7086l() {
        C3158c.m14947c().m14924s().m2454k(C1477v.m20620g((RxFragment) this.f23126a)).mo2376d(new C5491d(((RxFragment) this.f23126a).getActivity()));
    }
}
