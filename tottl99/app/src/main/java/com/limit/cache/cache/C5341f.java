package com.limit.cache.cache;

import com.basics.frame.bean.ImageModel;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.p279p.AbstractC3689n;
import com.bumptech.glide.load.p279p.AbstractC3691o;
import com.bumptech.glide.load.p279p.C3697r;
import com.bumptech.glide.p295s.C3923d;
import java.io.InputStream;
import p448h.AbstractC7291e;

/* renamed from: com.limit.cache.cache.f */
/* loaded from: classes.dex */
public class C5341f implements AbstractC3689n<ImageModel, InputStream> {

    /* renamed from: a */
    private final AbstractC7291e.AbstractC7292a f20726a;

    /* renamed from: com.limit.cache.cache.f$a */
    /* loaded from: classes.dex */
    public static class C5342a implements AbstractC3691o<ImageModel, InputStream> {

        /* renamed from: a */
        private final AbstractC7291e.AbstractC7292a f20727a;

        public C5342a(AbstractC7291e.AbstractC7292a abstractC7292a) {
            this.f20727a = abstractC7292a;
        }

        @Override // com.bumptech.glide.load.p279p.AbstractC3691o
        /* renamed from: b */
        public AbstractC3689n<ImageModel, InputStream> mo13260b(C3697r c3697r) {
            return new C5341f(this.f20727a);
        }
    }

    public C5341f(AbstractC7291e.AbstractC7292a abstractC7292a) {
        this.f20726a = abstractC7292a;
    }

    @Override // com.bumptech.glide.load.p279p.AbstractC3689n
    /* renamed from: c */
    public AbstractC3689n.C3690a<InputStream> mo13256b(ImageModel imageModel, int i, int i2, C3524j c3524j) {
        return new AbstractC3689n.C3690a<>(new C3923d(imageModel), new C5340e(this.f20726a, imageModel));
    }

    @Override // com.bumptech.glide.load.p279p.AbstractC3689n
    /* renamed from: d */
    public boolean mo13255a(ImageModel imageModel) {
        return true;
    }
}
