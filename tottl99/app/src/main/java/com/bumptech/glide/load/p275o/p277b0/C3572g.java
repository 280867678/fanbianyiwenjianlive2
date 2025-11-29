package com.bumptech.glide.load.p275o.p277b0;

import android.annotation.SuppressLint;
import com.bumptech.glide.load.AbstractC3519g;
import com.bumptech.glide.load.p275o.AbstractC3640v;
import com.bumptech.glide.load.p275o.p277b0.AbstractC3573h;
import com.bumptech.glide.p296t.C3934g;

/* renamed from: com.bumptech.glide.load.o.b0.g */
/* loaded from: classes.dex */
public class C3572g extends C3934g<AbstractC3519g, AbstractC3640v<?>> implements AbstractC3573h {

    /* renamed from: e */
    private AbstractC3573h.AbstractC3574a f14161e;

    public C3572g(long j) {
        super(j);
    }

    @Override // com.bumptech.glide.load.p275o.p277b0.AbstractC3573h
    @SuppressLint({"InlinedApi"})
    /* renamed from: a */
    public void mo13086a(int i) {
        if (i >= 40) {
            mo13726b();
        } else if (i < 20 && i != 15) {
        } else {
            mo13731m(mo13728h() / 2);
        }
    }

    @Override // com.bumptech.glide.load.p275o.p277b0.AbstractC3573h
    /* renamed from: c */
    public /* bridge */ /* synthetic */ AbstractC3640v mo13087c(AbstractC3519g abstractC3519g, AbstractC3640v abstractC3640v) {
        return (AbstractC3640v) super.mo13729k(abstractC3519g, abstractC3640v);
    }

    @Override // com.bumptech.glide.load.p275o.p277b0.AbstractC3573h
    /* renamed from: d */
    public /* bridge */ /* synthetic */ AbstractC3640v mo13088d(AbstractC3519g abstractC3519g) {
        return (AbstractC3640v) super.mo13730l(abstractC3519g);
    }

    @Override // com.bumptech.glide.load.p275o.p277b0.AbstractC3573h
    /* renamed from: e */
    public void mo13089e(AbstractC3573h.AbstractC3574a abstractC3574a) {
        this.f14161e = abstractC3574a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bumptech.glide.p296t.C3934g
    /* renamed from: n */
    public int mo13090i(AbstractC3640v<?> abstractC3640v) {
        return abstractC3640v == null ? super.mo13090i(null) : abstractC3640v.getSize();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bumptech.glide.p296t.C3934g
    /* renamed from: o */
    public void mo13091j(AbstractC3519g abstractC3519g, AbstractC3640v<?> abstractC3640v) {
        AbstractC3573h.AbstractC3574a abstractC3574a = this.f14161e;
        if (abstractC3574a == null || abstractC3640v == null) {
            return;
        }
        abstractC3574a.mo13095a(abstractC3640v);
    }
}
