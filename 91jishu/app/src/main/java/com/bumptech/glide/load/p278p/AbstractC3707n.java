package com.bumptech.glide.load.p278p;

import com.bumptech.glide.load.AbstractC3537g;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.data.AbstractC3503d;
import com.bumptech.glide.p295t.C3956j;
import java.util.Collections;
import java.util.List;

/* renamed from: com.bumptech.glide.load.p.n */
/* loaded from: classes.dex */
public interface AbstractC3707n<Model, Data> {

    /* renamed from: com.bumptech.glide.load.p.n$a */
    /* loaded from: classes.dex */
    public static class C3708a<Data> {

        /* renamed from: a */
        public final AbstractC3537g f14459a;

        /* renamed from: b */
        public final List<AbstractC3537g> f14460b;

        /* renamed from: c */
        public final AbstractC3503d<Data> f14461c;

        public C3708a(AbstractC3537g abstractC3537g, AbstractC3503d<Data> abstractC3503d) {
            this(abstractC3537g, Collections.emptyList(), abstractC3503d);
        }

        public C3708a(AbstractC3537g abstractC3537g, List<AbstractC3537g> list, AbstractC3503d<Data> abstractC3503d) {
            this.f14459a = (AbstractC3537g) C3956j.m12961d(abstractC3537g);
            this.f14460b = (List) C3956j.m12961d(list);
            this.f14461c = (AbstractC3503d) C3956j.m12961d(abstractC3503d);
        }
    }

    /* renamed from: a */
    boolean mo7544a(Model model);

    /* renamed from: b */
    C3708a<Data> mo7543b(Model model, int i, int i2, C3542j c3542j);
}
