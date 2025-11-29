package com.bumptech.glide.load.p283p;

import com.bumptech.glide.load.AbstractC3610g;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.data.AbstractC3576d;
import com.bumptech.glide.p300t.C4029j;
import java.util.Collections;
import java.util.List;

/* renamed from: com.bumptech.glide.load.p.n */
/* loaded from: classes.dex */
public interface AbstractC3780n<Model, Data> {

    /* renamed from: com.bumptech.glide.load.p.n$a */
    /* loaded from: classes.dex */
    public static class C3781a<Data> {

        /* renamed from: a */
        public final AbstractC3610g f14632a;

        /* renamed from: b */
        public final List<AbstractC3610g> f14633b;

        /* renamed from: c */
        public final AbstractC3576d<Data> f14634c;

        public C3781a(AbstractC3610g abstractC3610g, AbstractC3576d<Data> abstractC3576d) {
            this(abstractC3610g, Collections.emptyList(), abstractC3576d);
        }

        public C3781a(AbstractC3610g abstractC3610g, List<AbstractC3610g> list, AbstractC3576d<Data> abstractC3576d) {
            this.f14632a = (AbstractC3610g) C4029j.m13872d(abstractC3610g);
            this.f14633b = (List) C4029j.m13872d(list);
            this.f14634c = (AbstractC3576d) C4029j.m13872d(abstractC3576d);
        }
    }

    /* renamed from: a */
    boolean mo8353a(Model model);

    /* renamed from: b */
    C3781a<Data> mo8352b(Model model, int i, int i2, C3615j c3615j);
}
