package com.bumptech.glide.load.p279p;

import com.bumptech.glide.load.AbstractC3519g;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.data.AbstractC3485d;
import com.bumptech.glide.p296t.C3938j;
import java.util.Collections;
import java.util.List;

/* renamed from: com.bumptech.glide.load.p.n */
/* loaded from: classes.dex */
public interface AbstractC3689n<Model, Data> {

    /* renamed from: com.bumptech.glide.load.p.n$a */
    /* loaded from: classes.dex */
    public static class C3690a<Data> {

        /* renamed from: a */
        public final AbstractC3519g f14453a;

        /* renamed from: b */
        public final List<AbstractC3519g> f14454b;

        /* renamed from: c */
        public final AbstractC3485d<Data> f14455c;

        public C3690a(AbstractC3519g abstractC3519g, AbstractC3485d<Data> abstractC3485d) {
            this(abstractC3519g, Collections.emptyList(), abstractC3485d);
        }

        public C3690a(AbstractC3519g abstractC3519g, List<AbstractC3519g> list, AbstractC3485d<Data> abstractC3485d) {
            this.f14453a = (AbstractC3519g) C3938j.m17439d(abstractC3519g);
            this.f14454b = (List) C3938j.m17439d(list);
            this.f14455c = (AbstractC3485d) C3938j.m17439d(abstractC3485d);
        }
    }

    /* renamed from: a */
    boolean mo13255a(Model model);

    /* renamed from: b */
    C3690a<Data> mo13256b(Model model, int i, int i2, C3524j c3524j);
}
