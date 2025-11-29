package com.bumptech.glide.load.p137b;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p135a.DataFetcher;
import com.bumptech.glide.util.C1995k;
import java.util.Collections;
import java.util.List;

/* renamed from: com.bumptech.glide.load.b.n */
/* loaded from: classes.dex */
public interface ModelLoader<Model, Data> {
    @Nullable
    /* renamed from: a */
    C1814a<Data> mo9389a(@NonNull Model model, int i, int i2, @NonNull Options fVar);

    /* renamed from: a */
    boolean mo9390a(@NonNull Model model);

    /* compiled from: ModelLoader.java */
    /* renamed from: com.bumptech.glide.load.b.n$a */
    /* loaded from: classes.dex */
    public static class C1814a<Data> {

        /* renamed from: a */
        public final Key f11611a;

        /* renamed from: b */
        public final List<Key> f11612b;

        /* renamed from: c */
        public final DataFetcher<Data> f11613c;

        public C1814a(@NonNull Key cVar, @NonNull DataFetcher<Data> dVar) {
            this(cVar, Collections.emptyList(), dVar);
        }

        public C1814a(@NonNull Key cVar, @NonNull List<Key> list, @NonNull DataFetcher<Data> dVar) {
            this.f11611a = (Key) C1995k.m24189a(cVar);
            this.f11612b = (List) C1995k.m24189a(list);
            this.f11613c = (DataFetcher) C1995k.m24189a(dVar);
        }
    }
}
