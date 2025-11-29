package com.bumptech.glide.load.p283p.p284y;

import com.bumptech.glide.load.C3612i;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.data.C3586j;
import com.bumptech.glide.load.p283p.AbstractC3780n;
import com.bumptech.glide.load.p283p.AbstractC3782o;
import com.bumptech.glide.load.p283p.C3766g;
import com.bumptech.glide.load.p283p.C3777m;
import com.bumptech.glide.load.p283p.C3788r;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.p.y.a */
/* loaded from: classes.dex */
public class C3812a implements AbstractC3780n<C3766g, InputStream> {

    /* renamed from: a */
    public static final C3612i<Integer> f14675a = C3612i.m14839f("com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout", 2500);

    /* renamed from: b */
    private final C3777m<C3766g, C3766g> f14676b;

    /* renamed from: com.bumptech.glide.load.p.y.a$a */
    /* loaded from: classes.dex */
    public static class C3813a implements AbstractC3782o<C3766g, InputStream> {

        /* renamed from: a */
        private final C3777m<C3766g, C3766g> f14677a = new C3777m<>(500);

        @Override // com.bumptech.glide.load.p283p.AbstractC3782o
        /* renamed from: b */
        public AbstractC3780n<C3766g, InputStream> mo8349b(C3788r c3788r) {
            return new C3812a(this.f14677a);
        }
    }

    public C3812a(C3777m<C3766g, C3766g> c3777m) {
        this.f14676b = c3777m;
    }

    @Override // com.bumptech.glide.load.p283p.AbstractC3780n
    /* renamed from: c */
    public AbstractC3780n.C3781a<InputStream> mo8352b(C3766g c3766g, int i, int i2, C3615j c3615j) {
        C3777m<C3766g, C3766g> c3777m = this.f14676b;
        if (c3777m != null) {
            C3766g m14518a = c3777m.m14518a(c3766g, 0, 0);
            if (m14518a == null) {
                this.f14676b.m14517b(c3766g, 0, 0, c3766g);
            } else {
                c3766g = m14518a;
            }
        }
        return new AbstractC3780n.C3781a<>(c3766g, new C3586j(c3766g, ((Integer) c3615j.m14837b(f14675a)).intValue()));
    }

    @Override // com.bumptech.glide.load.p283p.AbstractC3780n
    /* renamed from: d */
    public boolean mo8353a(C3766g c3766g) {
        return true;
    }
}
