package com.limit.cache.cache;

import com.basics.frame.bean.ImageModel;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.p278p.AbstractC3707n;
import com.bumptech.glide.load.p278p.AbstractC3709o;
import com.bumptech.glide.load.p278p.C3715r;
import com.bumptech.glide.p294s.C3941d;
import java.io.InputStream;
import p446h.AbstractC7318e;

/* renamed from: com.limit.cache.cache.f */
/* loaded from: classes.dex */
public class C5366f implements AbstractC3707n<ImageModel, InputStream> {

    /* renamed from: a */
    private final AbstractC7318e.AbstractC7319a f22879a;

    /* renamed from: com.limit.cache.cache.f$a */
    /* loaded from: classes.dex */
    public static class C5367a implements AbstractC3709o<ImageModel, InputStream> {

        /* renamed from: a */
        private final AbstractC7318e.AbstractC7319a f22880a;

        public C5367a(AbstractC7318e.AbstractC7319a abstractC7319a) {
            this.f22880a = abstractC7319a;
        }

        @Override // com.bumptech.glide.load.p278p.AbstractC3709o
        /* renamed from: b */
        public AbstractC3707n<ImageModel, InputStream> mo7540b(C3715r c3715r) {
            return new C5366f(this.f22880a);
        }
    }

    public C5366f(AbstractC7318e.AbstractC7319a abstractC7319a) {
        this.f22879a = abstractC7319a;
    }

    @Override // com.bumptech.glide.load.p278p.AbstractC3707n
    /* renamed from: c */
    public AbstractC3707n.C3708a<InputStream> mo7543b(ImageModel imageModel, int i, int i2, C3542j c3542j) {
        return new AbstractC3707n.C3708a<>(new C3941d(imageModel), new C5365e(this.f22879a, imageModel));
    }

    @Override // com.bumptech.glide.load.p278p.AbstractC3707n
    /* renamed from: d */
    public boolean mo7544a(ImageModel imageModel) {
        return true;
    }
}
