package com.bumptech.glide.load.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.util.Preconditions;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public interface ModelLoader<Model, Data> {

    /* loaded from: classes.dex */
    public static class LoadData<Data> {

        /* renamed from: a */
        public final Key f11858a;

        /* renamed from: b */
        public final List<Key> f11859b;

        /* renamed from: c */
        public final DataFetcher<Data> f11860c;

        public LoadData(@NonNull Key key, @NonNull DataFetcher<Data> dataFetcher) {
            this(key, Collections.emptyList(), dataFetcher);
        }

        public LoadData(@NonNull Key key, @NonNull List<Key> list, @NonNull DataFetcher<Data> dataFetcher) {
            Preconditions.m32081a(key);
            this.f11858a = key;
            Preconditions.m32081a(list);
            this.f11859b = list;
            Preconditions.m32081a(dataFetcher);
            this.f11860c = dataFetcher;
        }
    }

    @Nullable
    /* renamed from: a */
    LoadData<Data> mo14525a(@NonNull Model model, int i, int i2, @NonNull Options options);

    /* renamed from: a */
    boolean mo14526a(@NonNull Model model);
}
