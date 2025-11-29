package com.bumptech.glide.load.p279p.p280y;

import com.bumptech.glide.load.C3521i;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.data.C3495j;
import com.bumptech.glide.load.p279p.AbstractC3689n;
import com.bumptech.glide.load.p279p.AbstractC3691o;
import com.bumptech.glide.load.p279p.C3675g;
import com.bumptech.glide.load.p279p.C3686m;
import com.bumptech.glide.load.p279p.C3697r;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.p.y.a */
/* loaded from: classes.dex */
public class C3721a implements AbstractC3689n<C3675g, InputStream> {

    /* renamed from: a */
    public static final C3521i<Integer> f14496a = C3521i.m16026f("com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout", 2500);

    /* renamed from: b */
    private final C3686m<C3675g, C3675g> f14497b;

    /* renamed from: com.bumptech.glide.load.p.y.a$a */
    /* loaded from: classes.dex */
    public static class C3722a implements AbstractC3691o<C3675g, InputStream> {

        /* renamed from: a */
        private final C3686m<C3675g, C3675g> f14498a = new C3686m<>(500);

        @Override // com.bumptech.glide.load.p279p.AbstractC3691o
        /* renamed from: b */
        public AbstractC3689n<C3675g, InputStream> mo13260b(C3697r c3697r) {
            return new C3721a(this.f14498a);
        }
    }

    public C3721a(C3686m<C3675g, C3675g> c3686m) {
        this.f14497b = c3686m;
    }

    @Override // com.bumptech.glide.load.p279p.AbstractC3689n
    /* renamed from: c */
    public AbstractC3689n.C3690a<InputStream> mo13256b(C3675g c3675g, int i, int i2, C3524j c3524j) {
        C3686m<C3675g, C3675g> c3686m = this.f14497b;
        if (c3686m != null) {
            C3675g mo13301a = c3686m.mo13301a(c3675g, 0, 0);
            if (mo13301a == null) {
                this.f14497b.mo13302b(c3675g, 0, 0, c3675g);
            } else {
                c3675g = mo13301a;
            }
        }
        return new AbstractC3689n.C3690a<>(c3675g, new C3495j(c3675g, ((Integer) c3524j.mo13002b(f14496a)).intValue()));
    }

    @Override // com.bumptech.glide.load.p279p.AbstractC3689n
    /* renamed from: d */
    public boolean mo13255a(C3675g c3675g) {
        return true;
    }
}
