package com.limit.cache.p340g;

import androidx.fragment.app.FragmentActivity;
import com.basics.frame.bean.EventType;
import com.limit.cache.bean.AdData;
import com.limit.cache.bean.Category;
import com.limit.cache.bean.ConfigEntity;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.p337d.C5354k;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.limit.cache.p342i.AbstractC5529a;
import com.limit.shortvideo.p348dc.MarqueeData;
import com.limit.shortvideo.p348dc.UpLoadLimit;
import com.trello.rxlifecycle2.components.support.RxFragment;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.greenrobot.eventbus.AbstractC7775m;
import org.greenrobot.eventbus.C7759c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.p093l.C1441g;
import p063c.p089d.p090a.p093l.C1459v;
import p063c.p242k.p243a.p244e.AbstractC3141d;
import p063c.p242k.p243a.p244e.C3140c;
import p423f.C7118r;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.g.e */
/* loaded from: classes.dex */
public final class C5461e {

    /* renamed from: a */
    private final AbstractC5529a f20974a;

    /* renamed from: b */
    private List<? extends Category> f20975b;

    /* renamed from: com.limit.cache.g.e$a */
    /* loaded from: classes.dex */
    public static final class C5462a extends AbstractC5445c<AdData> {
        C5462a(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(AdData adData) {
            if (adData != null) {
                C5354k.m23876p(adData);
            }
        }
    }

    /* renamed from: com.limit.cache.g.e$b */
    /* loaded from: classes.dex */
    public static final class C5463b extends AbstractC3141d<MarqueeData> {
        C5463b(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3141d
        /* renamed from: i */
        public void mo10577g(MarqueeData marqueeData) {
            if (marqueeData != null) {
                C5354k.m23881u(marqueeData);
            }
        }
    }

    /* renamed from: com.limit.cache.g.e$c */
    /* loaded from: classes.dex */
    public static final class C5464c extends AbstractC5445c<ListEntity<Category>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5464c(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            C5461e.this = r1;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: f */
        public void mo19353f(String str) {
            C7234l.m30617e(str, "msg");
            super.mo19353f(str);
            C5461e.this.f20974a.mo21184a();
            C5461e.this.f20974a.mo21185n(C5354k.m23865d());
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(ListEntity<Category> listEntity) {
            List<Category> list;
            Boolean bool = null;
            C5461e.this.f20975b = listEntity == null ? null : listEntity.getList();
            if (listEntity != null && (list = listEntity.getList()) != null) {
                bool = Boolean.valueOf(!list.isEmpty());
            }
            C7234l.m30615c(bool);
            if (bool.booleanValue()) {
                C5354k.m23885z(listEntity.getList());
            }
            ArrayList arrayList = (ArrayList) C5354k.m23870j();
            if (arrayList.isEmpty()) {
                List<Category> list2 = C5461e.this.f20975b;
                C7234l.m30615c(list2);
                for (Category category : list2) {
                    C7234l.m30615c(category);
                    arrayList.add(String.valueOf(category.getId()));
                }
                C5354k.m23880t(arrayList);
            }
            C5461e.this.m24306k();
        }
    }

    /* renamed from: com.limit.cache.g.e$d */
    /* loaded from: classes.dex */
    public static final class C5465d extends AbstractC3141d<UpLoadLimit> {
        C5465d(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p242k.p243a.p244e.AbstractC3141d
        /* renamed from: e */
        public void mo10575e(String str) {
            C7234l.m30617e(str, "msg");
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3141d
        /* renamed from: i */
        public void mo10577g(UpLoadLimit upLoadLimit) {
            C5354k.f20744a.mo20830E(upLoadLimit);
        }
    }

    public C5461e(AbstractC5529a abstractC5529a) {
        C7234l.m30617e(abstractC5529a, "mView");
        this.f20974a = abstractC5529a;
        C7759c.m32683c().mo26426p(this);
    }

    /* renamed from: i */
    private final C7118r m24305i() {
        C5456i.m24297b().mo21011Q0().mo24599k(C1459v.m7425g((RxFragment) this.f20974a)).mo24598d(new C5464c(((RxFragment) this.f20974a).getActivity()));
        return C7118r.f26294a;
    }

    /* renamed from: k */
    public final void m24306k() {
        if (this.f20975b == null) {
            return;
        }
        List<String> m23870j = C5354k.m23870j();
        ArrayList arrayList = new ArrayList();
        for (String str : m23870j) {
            List<? extends Category> list = this.f20975b;
            C7234l.m30615c(list);
            for (Category category : list) {
                C7234l.m30615c(category);
                if (C7234l.m30613a(str, String.valueOf(category.getId()))) {
                    arrayList.add(category);
                }
            }
        }
        Collections.sort(this.f20975b);
        AbstractC5529a abstractC5529a = this.f20974a;
        List<? extends Category> list2 = this.f20975b;
        C7234l.m30615c(list2);
        abstractC5529a.mo21185n(new ArrayList(list2));
    }

    /* renamed from: e */
    public void mo21091e() {
        C7759c.m32683c().mo26427r(this);
    }

    @AbstractC7775m(threadMode = ThreadMode.MAIN)
    public final void eventReceiver(String str) {
        C7234l.m30617e(str, "eventType");
        if (C7234l.m30613a(str, EventType.EVENT_REFRESH_HOME_CATEGORIES)) {
            m24306k();
        }
    }

    /* renamed from: f */
    public final void mo21093f() {
        mo21094g();
        mo21096j();
    }

    /* renamed from: g */
    public final void mo21094g() {
        C5456i.m24297b().mo21000L().mo24599k(C1459v.m7425g((RxFragment) this.f20974a)).mo24598d(new C5462a(((RxFragment) this.f20974a).getActivity()));
    }

    /* renamed from: h */
    public final void mo21095h(boolean z) {
        if (!z || C5354k.m23864c() == null) {
            m24305i();
            return;
        }
        try {
            ConfigEntity.CategoryHome m23864c = C5354k.m23864c();
            if (m23864c == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.limit.cache.bean.ConfigEntity.CategoryHome");
            }
            this.f20975b = m23864c.getList();
            List<Category> list = m23864c.getList();
            C7234l.m30616d(list, "mListEntity.list");
            if (!list.isEmpty()) {
                C5354k.m23885z(m23864c.getList());
            }
            ArrayList arrayList = (ArrayList) C5354k.m23870j();
            if (arrayList.isEmpty()) {
                List<? extends Category> list2 = this.f20975b;
                C7234l.m30615c(list2);
                for (Category category : list2) {
                    C7234l.m30615c(category);
                    arrayList.add(String.valueOf(category.getId()));
                }
                C5354k.m23880t(arrayList);
            }
            m24306k();
        } catch (Exception e) {
            m24305i();
            C1441g.f6854a.mo6765a(C7234l.m30623k("getCategory:", e));
        }
    }

    /* renamed from: j */
    public final void mo21096j() {
        C3140c.m14823c().mo10589j().mo24599k(C1459v.m7425g((RxFragment) this.f20974a)).mo24598d(new C5463b(((RxFragment) this.f20974a).getActivity()));
    }

    /* renamed from: l */
    public final void mo21097l() {
        C3140c.m14823c().mo10598s().mo24599k(C1459v.m7425g((RxFragment) this.f20974a)).mo24598d(new C5465d(((RxFragment) this.f20974a).getActivity()));
    }
}
