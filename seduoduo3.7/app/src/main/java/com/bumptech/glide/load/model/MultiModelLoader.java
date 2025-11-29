package com.bumptech.glide.load.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Pools;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.util.Preconditions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public class MultiModelLoader<Model, Data> implements ModelLoader<Model, Data> {

    /* renamed from: a */
    public final List<ModelLoader<Model, Data>> f11865a;

    /* renamed from: b */
    public final Pools.Pool<List<Throwable>> f11866b;

    public MultiModelLoader(@NonNull List<ModelLoader<Model, Data>> list, @NonNull Pools.Pool<List<Throwable>> pool) {
        this.f11865a = list;
        this.f11866b = pool;
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    /* renamed from: a */
    public ModelLoader.LoadData<Data> mo14525a(@NonNull Model model, int i, int i2, @NonNull Options options) {
        ModelLoader.LoadData<Data> a;
        int size = this.f11865a.size();
        ArrayList arrayList = new ArrayList(size);
        Key key = null;
        for (int i3 = 0; i3 < size; i3++) {
            ModelLoader<Model, Data> modelLoader = this.f11865a.get(i3);
            if (modelLoader.mo14526a(model) && (a = modelLoader.mo14525a(model, i, i2, options)) != null) {
                key = a.f11858a;
                arrayList.add(a.f11860c);
            }
        }
        if (arrayList.isEmpty() || key == null) {
            return null;
        }
        return new ModelLoader.LoadData<>(key, new MultiFetcher(arrayList, this.f11866b));
    }

    public String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.f11865a.toArray()) + '}';
    }

    /* loaded from: classes.dex */
    static class MultiFetcher<Data> implements DataFetcher<Data>, DataFetcher.DataCallback<Data> {

        /* renamed from: a */
        public final List<DataFetcher<Data>> f11867a;

        /* renamed from: b */
        public final Pools.Pool<List<Throwable>> f11868b;

        /* renamed from: c */
        public int f11869c = 0;

        /* renamed from: d */
        public Priority f11870d;

        /* renamed from: e */
        public DataFetcher.DataCallback<? super Data> f11871e;
        @Nullable

        /* renamed from: f */
        public List<Throwable> f11872f;

        /* renamed from: g */
        public boolean f11873g;

        public MultiFetcher(@NonNull List<DataFetcher<Data>> list, @NonNull Pools.Pool<List<Throwable>> pool) {
            this.f11868b = pool;
            Preconditions.m32078a(list);
            this.f11867a = list;
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        /* renamed from: a */
        public void mo14518a(@NonNull Priority priority, @NonNull DataFetcher.DataCallback<? super Data> dataCallback) {
            this.f11870d = priority;
            this.f11871e = dataCallback;
            this.f11872f = this.f11868b.mo32039a();
            this.f11867a.get(this.f11869c).mo14518a(priority, this);
            if (this.f11873g) {
                cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        /* renamed from: b */
        public void mo14517b() {
            List<Throwable> list = this.f11872f;
            if (list != null) {
                this.f11868b.mo32038a(list);
            }
            this.f11872f = null;
            for (DataFetcher<Data> dataFetcher : this.f11867a) {
                dataFetcher.mo14517b();
            }
        }

        /* renamed from: c */
        public final void m32634c() {
            if (!this.f11873g) {
                if (this.f11869c < this.f11867a.size() - 1) {
                    this.f11869c++;
                    mo14518a(this.f11870d, this.f11871e);
                    return;
                }
                Preconditions.m32081a(this.f11872f);
                this.f11871e.mo32636a((Exception) new GlideException("Fetch failed", new ArrayList(this.f11872f)));
            }
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public void cancel() {
            this.f11873g = true;
            for (DataFetcher<Data> dataFetcher : this.f11867a) {
                dataFetcher.cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        @NonNull
        public DataSource getDataSource() {
            return this.f11867a.get(0).getDataSource();
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        @NonNull
        /* renamed from: a */
        public Class<Data> mo14519a() {
            return this.f11867a.get(0).mo14519a();
        }

        @Override // com.bumptech.glide.load.data.DataFetcher.DataCallback
        /* renamed from: a */
        public void mo32635a(@Nullable Data data) {
            if (data != null) {
                this.f11871e.mo32635a((DataFetcher.DataCallback<? super Data>) data);
            } else {
                m32634c();
            }
        }

        @Override // com.bumptech.glide.load.data.DataFetcher.DataCallback
        /* renamed from: a */
        public void mo32636a(@NonNull Exception exc) {
            List<Throwable> list = this.f11872f;
            Preconditions.m32081a(list);
            list.add(exc);
            m32634c();
        }
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    /* renamed from: a */
    public boolean mo14526a(@NonNull Model model) {
        for (ModelLoader<Model, Data> modelLoader : this.f11865a) {
            if (modelLoader.mo14526a(model)) {
                return true;
            }
        }
        return false;
    }
}
