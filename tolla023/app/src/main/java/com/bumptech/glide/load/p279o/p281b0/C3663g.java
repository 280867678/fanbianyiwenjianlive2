package com.bumptech.glide.load.p279o.p281b0;

import android.annotation.SuppressLint;
import com.bumptech.glide.load.AbstractC3610g;
import com.bumptech.glide.load.p279o.AbstractC3731v;
import com.bumptech.glide.load.p279o.p281b0.AbstractC3664h;
import com.bumptech.glide.p300t.C4025g;

/* renamed from: com.bumptech.glide.load.o.b0.g */
/* loaded from: classes.dex */
public class C3663g extends C4025g<AbstractC3610g, AbstractC3731v<?>> implements AbstractC3664h {

    /* renamed from: e */
    private AbstractC3664h.AbstractC3665a f14340e;

    public C3663g(long j) {
        super(j);
    }

    @Override // com.bumptech.glide.load.p279o.p281b0.AbstractC3664h
    @SuppressLint({"InlinedApi"})
    /* renamed from: a */
    public void mo14736a(int i) {
        if (i >= 40) {
            m13887b();
        } else if (i < 20 && i != 15) {
        } else {
            m13879m(m13884h() / 2);
        }
    }

    @Override // com.bumptech.glide.load.p279o.p281b0.AbstractC3664h
    /* renamed from: c */
    public /* bridge */ /* synthetic */ AbstractC3731v mo14734c(AbstractC3610g abstractC3610g, AbstractC3731v abstractC3731v) {
        return (AbstractC3731v) super.m13881k(abstractC3610g, abstractC3731v);
    }

    @Override // com.bumptech.glide.load.p279o.p281b0.AbstractC3664h
    /* renamed from: d */
    public /* bridge */ /* synthetic */ AbstractC3731v mo14733d(AbstractC3610g abstractC3610g) {
        return (AbstractC3731v) super.m13880l(abstractC3610g);
    }

    @Override // com.bumptech.glide.load.p279o.p281b0.AbstractC3664h
    /* renamed from: e */
    public void mo14732e(AbstractC3664h.AbstractC3665a abstractC3665a) {
        this.f14340e = abstractC3665a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bumptech.glide.p300t.C4025g
    /* renamed from: n */
    public int mo13883i(AbstractC3731v<?> abstractC3731v) {
        return abstractC3731v == null ? super.mo13883i(null) : abstractC3731v.getSize();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bumptech.glide.p300t.C4025g
    /* renamed from: o */
    public void mo13882j(AbstractC3610g abstractC3610g, AbstractC3731v<?> abstractC3731v) {
        AbstractC3664h.AbstractC3665a abstractC3665a = this.f14340e;
        if (abstractC3665a == null || abstractC3731v == null) {
            return;
        }
        abstractC3665a.mo14637a(abstractC3731v);
    }
}
