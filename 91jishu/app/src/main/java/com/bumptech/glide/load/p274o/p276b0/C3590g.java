package com.bumptech.glide.load.p274o.p276b0;

import android.annotation.SuppressLint;
import com.bumptech.glide.load.AbstractC3537g;
import com.bumptech.glide.load.p274o.AbstractC3658v;
import com.bumptech.glide.load.p274o.p276b0.AbstractC3591h;
import com.bumptech.glide.p295t.C3952g;

/* renamed from: com.bumptech.glide.load.o.b0.g */
/* loaded from: classes.dex */
public class C3590g extends C3952g<AbstractC3537g, AbstractC3658v<?>> implements AbstractC3591h {

    /* renamed from: e */
    private AbstractC3591h.AbstractC3592a f14167e;

    public C3590g(long j) {
        super(j);
    }

    @Override // com.bumptech.glide.load.p274o.p276b0.AbstractC3591h
    @SuppressLint({"InlinedApi"})
    /* renamed from: a */
    public void mo13825a(int i) {
        if (i >= 40) {
            m12976b();
        } else if (i < 20 && i != 15) {
        } else {
            m12968m(m12973h() / 2);
        }
    }

    @Override // com.bumptech.glide.load.p274o.p276b0.AbstractC3591h
    /* renamed from: c */
    public /* bridge */ /* synthetic */ AbstractC3658v mo13823c(AbstractC3537g abstractC3537g, AbstractC3658v abstractC3658v) {
        return (AbstractC3658v) super.m12970k(abstractC3537g, abstractC3658v);
    }

    @Override // com.bumptech.glide.load.p274o.p276b0.AbstractC3591h
    /* renamed from: d */
    public /* bridge */ /* synthetic */ AbstractC3658v mo13822d(AbstractC3537g abstractC3537g) {
        return (AbstractC3658v) super.m12969l(abstractC3537g);
    }

    @Override // com.bumptech.glide.load.p274o.p276b0.AbstractC3591h
    /* renamed from: e */
    public void mo13821e(AbstractC3591h.AbstractC3592a abstractC3592a) {
        this.f14167e = abstractC3592a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bumptech.glide.p295t.C3952g
    /* renamed from: n */
    public int mo12972i(AbstractC3658v<?> abstractC3658v) {
        return abstractC3658v == null ? super.mo12972i(null) : abstractC3658v.getSize();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bumptech.glide.p295t.C3952g
    /* renamed from: o */
    public void mo12971j(AbstractC3537g abstractC3537g, AbstractC3658v<?> abstractC3658v) {
        AbstractC3591h.AbstractC3592a abstractC3592a = this.f14167e;
        if (abstractC3592a == null || abstractC3658v == null) {
            return;
        }
        abstractC3592a.mo13726a(abstractC3658v);
    }
}
