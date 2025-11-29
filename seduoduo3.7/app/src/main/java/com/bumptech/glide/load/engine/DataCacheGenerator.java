package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.engine.DataFetcherGenerator;
import com.bumptech.glide.load.model.ModelLoader;
import java.io.File;
import java.util.List;

/* loaded from: classes.dex */
public class DataCacheGenerator implements DataFetcherGenerator, DataFetcher.DataCallback<Object> {

    /* renamed from: a */
    public final List<Key> f11469a;

    /* renamed from: b */
    public final DecodeHelper<?> f11470b;

    /* renamed from: c */
    public final DataFetcherGenerator.FetcherReadyCallback f11471c;

    /* renamed from: d */
    public int f11472d;

    /* renamed from: e */
    public Key f11473e;

    /* renamed from: f */
    public List<ModelLoader<File, ?>> f11474f;

    /* renamed from: g */
    public int f11475g;

    /* renamed from: h */
    public volatile ModelLoader.LoadData<?> f11476h;

    /* renamed from: i */
    public File f11477i;

    public DataCacheGenerator(DecodeHelper<?> decodeHelper, DataFetcherGenerator.FetcherReadyCallback fetcherReadyCallback) {
        this(decodeHelper.m32952c(), decodeHelper, fetcherReadyCallback);
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator
    /* renamed from: a */
    public boolean mo32827a() {
        while (true) {
            boolean z = false;
            if (this.f11474f == null || !m32963b()) {
                this.f11472d++;
                if (this.f11472d >= this.f11469a.size()) {
                    return false;
                }
                Key key = this.f11469a.get(this.f11472d);
                this.f11477i = this.f11470b.m32950d().mo32739a(new DataCacheKey(key, this.f11470b.m32942l()));
                File file = this.f11477i;
                if (file != null) {
                    this.f11473e = key;
                    this.f11474f = this.f11470b.m32958a(file);
                    this.f11475g = 0;
                }
            } else {
                this.f11476h = null;
                while (!z && m32963b()) {
                    List<ModelLoader<File, ?>> list = this.f11474f;
                    int i = this.f11475g;
                    this.f11475g = i + 1;
                    this.f11476h = list.get(i).mo14525a(this.f11477i, this.f11470b.m32940n(), this.f11470b.m32948f(), this.f11470b.m32945i());
                    if (this.f11476h != null && this.f11470b.m32951c(this.f11476h.f11860c.mo14519a())) {
                        this.f11476h.f11860c.mo14518a(this.f11470b.m32944j(), this);
                        z = true;
                    }
                }
                return z;
            }
        }
    }

    /* renamed from: b */
    public final boolean m32963b() {
        return this.f11475g < this.f11474f.size();
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator
    public void cancel() {
        ModelLoader.LoadData<?> loadData = this.f11476h;
        if (loadData != null) {
            loadData.f11860c.cancel();
        }
    }

    public DataCacheGenerator(List<Key> list, DecodeHelper<?> decodeHelper, DataFetcherGenerator.FetcherReadyCallback fetcherReadyCallback) {
        this.f11472d = -1;
        this.f11469a = list;
        this.f11470b = decodeHelper;
        this.f11471c = fetcherReadyCallback;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher.DataCallback
    /* renamed from: a */
    public void mo32635a(Object obj) {
        this.f11471c.mo32825a(this.f11473e, obj, this.f11476h.f11860c, DataSource.DATA_DISK_CACHE, this.f11473e);
    }

    @Override // com.bumptech.glide.load.data.DataFetcher.DataCallback
    /* renamed from: a */
    public void mo32636a(@NonNull Exception exc) {
        this.f11471c.mo32826a(this.f11473e, exc, this.f11476h.f11860c, DataSource.DATA_DISK_CACHE);
    }
}
