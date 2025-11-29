package com.bumptech.glide.load.p250c;

import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p243a.DataFetcher;
import com.bumptech.glide.p241g.C2725j;
import java.util.Collections;
import java.util.List;

/* renamed from: com.bumptech.glide.load.c.n */
/* loaded from: classes.dex */
public interface ModelLoader<Model, Data> {
    /* renamed from: a */
    C2845a<Data> mo10693a(Model model, int i, int i2, Options jVar);

    /* renamed from: a */
    boolean mo10694a(Model model);

    /* compiled from: ModelLoader.java */
    /* renamed from: com.bumptech.glide.load.c.n$a */
    /* loaded from: classes.dex */
    public static class C2845a<Data> {

        /* renamed from: a */
        public final Key f14149a;

        /* renamed from: b */
        public final List<Key> f14150b;

        /* renamed from: c */
        public final DataFetcher<Data> f14151c;

        public C2845a(Key gVar, DataFetcher<Data> dVar) {
            this(gVar, Collections.emptyList(), dVar);
        }

        public C2845a(Key gVar, List<Key> list, DataFetcher<Data> dVar) {
            this.f14149a = (Key) C2725j.m11214a(gVar);
            this.f14150b = (List) C2725j.m11214a(list);
            this.f14151c = (DataFetcher) C2725j.m11214a(dVar);
        }
    }
}
