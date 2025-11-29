package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Encoder;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.engine.DataFetcherGenerator;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.util.LogTime;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class SourceGenerator implements DataFetcherGenerator, DataFetcherGenerator.FetcherReadyCallback {

    /* renamed from: a */
    public final DecodeHelper<?> f11675a;

    /* renamed from: b */
    public final DataFetcherGenerator.FetcherReadyCallback f11676b;

    /* renamed from: c */
    public int f11677c;

    /* renamed from: d */
    public DataCacheGenerator f11678d;

    /* renamed from: e */
    public Object f11679e;

    /* renamed from: f */
    public volatile ModelLoader.LoadData<?> f11680f;

    /* renamed from: g */
    public DataCacheKey f11681g;

    public SourceGenerator(DecodeHelper<?> decodeHelper, DataFetcherGenerator.FetcherReadyCallback fetcherReadyCallback) {
        this.f11675a = decodeHelper;
        this.f11676b = fetcherReadyCallback;
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator
    /* renamed from: a */
    public boolean mo32827a() {
        Object obj = this.f11679e;
        if (obj != null) {
            this.f11679e = null;
            m32821a(obj);
        }
        DataCacheGenerator dataCacheGenerator = this.f11678d;
        if (dataCacheGenerator != null && dataCacheGenerator.mo32827a()) {
            return true;
        }
        this.f11678d = null;
        this.f11680f = null;
        boolean z = false;
        while (!z && m32820b()) {
            List<ModelLoader.LoadData<?>> g = this.f11675a.m32947g();
            int i = this.f11677c;
            this.f11677c = i + 1;
            this.f11680f = g.get(i);
            if (this.f11680f != null && (this.f11675a.m32949e().mo32899a(this.f11680f.f11860c.getDataSource()) || this.f11675a.m32951c(this.f11680f.f11860c.mo14519a()))) {
                m32819b(this.f11680f);
                z = true;
            }
        }
        return z;
    }

    /* renamed from: b */
    public final void m32819b(final ModelLoader.LoadData<?> loadData) {
        this.f11680f.f11860c.mo14518a(this.f11675a.m32944j(), new DataFetcher.DataCallback<Object>() { // from class: com.bumptech.glide.load.engine.SourceGenerator.1
            @Override // com.bumptech.glide.load.data.DataFetcher.DataCallback
            /* renamed from: a */
            public void mo32635a(@Nullable Object obj) {
                if (SourceGenerator.this.m32824a(loadData)) {
                    SourceGenerator.this.m32822a(loadData, obj);
                }
            }

            @Override // com.bumptech.glide.load.data.DataFetcher.DataCallback
            /* renamed from: a */
            public void mo32636a(@NonNull Exception exc) {
                if (SourceGenerator.this.m32824a(loadData)) {
                    SourceGenerator.this.m32823a(loadData, exc);
                }
            }
        });
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator
    public void cancel() {
        ModelLoader.LoadData<?> loadData = this.f11680f;
        if (loadData != null) {
            loadData.f11860c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator.FetcherReadyCallback
    /* renamed from: d */
    public void mo32818d() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: b */
    public final boolean m32820b() {
        return this.f11677c < this.f11675a.m32947g().size();
    }

    /* renamed from: a */
    public boolean m32824a(ModelLoader.LoadData<?> loadData) {
        ModelLoader.LoadData<?> loadData2 = this.f11680f;
        return loadData2 != null && loadData2 == loadData;
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    public final void m32821a(Object obj) {
        long a = LogTime.m32096a();
        try {
            Encoder<X> a2 = this.f11675a.m32956a((DecodeHelper<?>) obj);
            DataCacheWriter dataCacheWriter = new DataCacheWriter(a2, obj, this.f11675a.m32945i());
            this.f11681g = new DataCacheKey(this.f11680f.f11858a, this.f11675a.m32942l());
            this.f11675a.m32950d().mo32738a(this.f11681g, dataCacheWriter);
            if (Log.isLoggable("SourceGenerator", 2)) {
                Log.v("SourceGenerator", "Finished encoding source to cache, key: " + this.f11681g + ", data: " + obj + ", encoder: " + a2 + ", duration: " + LogTime.m32095a(a));
            }
            this.f11680f.f11860c.mo14517b();
            this.f11678d = new DataCacheGenerator(Collections.singletonList(this.f11680f.f11858a), this.f11675a, this);
        } catch (Throwable th) {
            this.f11680f.f11860c.mo14517b();
            throw th;
        }
    }

    /* renamed from: a */
    public void m32822a(ModelLoader.LoadData<?> loadData, Object obj) {
        DiskCacheStrategy e = this.f11675a.m32949e();
        if (obj == null || !e.mo32899a(loadData.f11860c.getDataSource())) {
            DataFetcherGenerator.FetcherReadyCallback fetcherReadyCallback = this.f11676b;
            Key key = loadData.f11858a;
            DataFetcher<?> dataFetcher = loadData.f11860c;
            fetcherReadyCallback.mo32825a(key, obj, dataFetcher, dataFetcher.getDataSource(), this.f11681g);
            return;
        }
        this.f11679e = obj;
        this.f11676b.mo32818d();
    }

    /* renamed from: a */
    public void m32823a(ModelLoader.LoadData<?> loadData, @NonNull Exception exc) {
        DataFetcherGenerator.FetcherReadyCallback fetcherReadyCallback = this.f11676b;
        DataCacheKey dataCacheKey = this.f11681g;
        DataFetcher<?> dataFetcher = loadData.f11860c;
        fetcherReadyCallback.mo32826a(dataCacheKey, exc, dataFetcher, dataFetcher.getDataSource());
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator.FetcherReadyCallback
    /* renamed from: a */
    public void mo32825a(Key key, Object obj, DataFetcher<?> dataFetcher, DataSource dataSource, Key key2) {
        this.f11676b.mo32825a(key, obj, dataFetcher, this.f11680f.f11860c.getDataSource(), key);
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator.FetcherReadyCallback
    /* renamed from: a */
    public void mo32826a(Key key, Exception exc, DataFetcher<?> dataFetcher, DataSource dataSource) {
        this.f11676b.mo32826a(key, exc, dataFetcher, this.f11680f.f11860c.getDataSource());
    }
}
