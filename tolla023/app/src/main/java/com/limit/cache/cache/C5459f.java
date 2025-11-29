package com.limit.cache.cache;

import com.basics.frame.bean.ImageModel;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.p283p.AbstractC3780n;
import com.bumptech.glide.load.p283p.AbstractC3782o;
import com.bumptech.glide.load.p283p.C3788r;
import com.bumptech.glide.p299s.C4014d;
import java.io.InputStream;
import p451h.AbstractC7661e;

/* renamed from: com.limit.cache.cache.f */
/* loaded from: classes.dex */
public class C5459f implements AbstractC3780n<ImageModel, InputStream> {

    /* renamed from: a */
    private final AbstractC7661e.AbstractC7662a f23154a;

    /* renamed from: com.limit.cache.cache.f$a */
    /* loaded from: classes.dex */
    public static class C5460a implements AbstractC3782o<ImageModel, InputStream> {

        /* renamed from: a */
        private final AbstractC7661e.AbstractC7662a f23155a;

        public C5460a(AbstractC7661e.AbstractC7662a abstractC7662a) {
            this.f23155a = abstractC7662a;
        }

        @Override // com.bumptech.glide.load.p283p.AbstractC3782o
        /* renamed from: b */
        public AbstractC3780n<ImageModel, InputStream> mo8349b(C3788r c3788r) {
            return new C5459f(this.f23155a);
        }
    }

    public C5459f(AbstractC7661e.AbstractC7662a abstractC7662a) {
        this.f23154a = abstractC7662a;
    }

    @Override // com.bumptech.glide.load.p283p.AbstractC3780n
    /* renamed from: c */
    public AbstractC3780n.C3781a<InputStream> mo8352b(ImageModel imageModel, int i, int i2, C3615j c3615j) {
        return new AbstractC3780n.C3781a<>(new C4014d(imageModel), new C5458e(this.f23154a, imageModel));
    }

    @Override // com.bumptech.glide.load.p283p.AbstractC3780n
    /* renamed from: d */
    public boolean mo8353a(ImageModel imageModel) {
        return true;
    }
}
