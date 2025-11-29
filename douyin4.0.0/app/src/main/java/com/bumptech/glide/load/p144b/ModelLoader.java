package com.bumptech.glide.load.p144b;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.AbstractC2119c;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p142a.DataFetcher;
import com.bumptech.glide.util.C2280k;
import java.util.Collections;
import java.util.List;

/* renamed from: com.bumptech.glide.load.b.n */
/* loaded from: classes.dex */
public interface ModelLoader<Model, Data> {
    @Nullable
    /* renamed from: a */
    C2098a<Data> mo11769a(@NonNull Model model, int i, int i2, @NonNull Options fVar);

    /* renamed from: a */
    boolean mo11770a(@NonNull Model model);

    /* compiled from: ModelLoader.java */
    /* renamed from: com.bumptech.glide.load.b.n$a */
    /* loaded from: classes.dex */
    public static class C2098a<Data> {

        /* renamed from: a */
        public final AbstractC2119c f13355a;

        /* renamed from: b */
        public final List<AbstractC2119c> f13356b;

        /* renamed from: c */
        public final DataFetcher<Data> f13357c;

        public C2098a(@NonNull AbstractC2119c cVar, @NonNull DataFetcher<Data> dVar) {
            this(cVar, Collections.emptyList(), dVar);
        }

        public C2098a(@NonNull AbstractC2119c cVar, @NonNull List<AbstractC2119c> list, @NonNull DataFetcher<Data> dVar) {
            this.f13355a = (AbstractC2119c) C2280k.m27322a(cVar);
            this.f13356b = (List) C2280k.m27322a(list);
            this.f13357c = (DataFetcher) C2280k.m27322a(dVar);
        }
    }
}
