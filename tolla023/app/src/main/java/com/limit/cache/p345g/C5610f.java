package com.limit.cache.p345g;

import android.app.Activity;
import com.limit.cache.bean.chat.ChatHomeBean;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p347i.AbstractC5691a;
import com.trello.rxlifecycle2.components.support.RxFragment;
import p063c.p089d.p090a.p093l.C1493w;

/* renamed from: com.limit.cache.g.e */
/* loaded from: classes.dex */
public class C5608e {

    /* renamed from: a */
    private AbstractC5691a f23444a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.g.e$a */
    /* loaded from: classes.dex */
    public class C5609a extends AbstractC5583c<ChatHomeBean> {
        C5609a(Activity activity, boolean z) {
            super(activity, z);
        }

        @Override // com.limit.cache.p343f.AbstractC5583c, p397d.p398a.AbstractC7256j
        /* renamed from: a */
        public void mo248a(Throwable th) {
            super.mo248a(th);
            C5608e.this.f23444a.mo7064a(th.getMessage());
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ChatHomeBean chatHomeBean) {
            C5608e.this.f23444a.mo7056u(chatHomeBean);
        }
    }

    public C5608e(AbstractC5691a abstractC5691a) {
        this.f23444a = abstractC5691a;
    }

    /* renamed from: b */
    public void m7798b() {
        C5594i.m7839b().m7929W0().m2583k(C1493w.m21633g((RxFragment) this.f23444a)).mo2505d(new C5609a(((RxFragment) this.f23444a).getActivity(), false));
    }
}
