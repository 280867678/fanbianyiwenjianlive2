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
public class ResourceCacheGenerator implements DataFetcherGenerator, DataFetcher.DataCallback<Object> {

    /* renamed from: a */
    public final DataFetcherGenerator.FetcherReadyCallback f11654a;

    /* renamed from: b */
    public final DecodeHelper<?> f11655b;

    /* renamed from: c */
    public int f11656c;

    /* renamed from: d */
    public int f11657d = -1;

    /* renamed from: e */
    public Key f11658e;

    /* renamed from: f */
    public List<ModelLoader<File, ?>> f11659f;

    /* renamed from: g */
    public int f11660g;

    /* renamed from: h */
    public volatile ModelLoader.LoadData<?> f11661h;

    /* renamed from: i */
    public File f11662i;

    /* renamed from: j */
    public ResourceCacheKey f11663j;

    public ResourceCacheGenerator(DecodeHelper<?> decodeHelper, DataFetcherGenerator.FetcherReadyCallback fetcherReadyCallback) {
        this.f11655b = decodeHelper;
        this.f11654a = fetcherReadyCallback;
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator
    /* renamed from: a */
    public boolean mo32827a() {
        List<Key> c = this.f11655b.m32952c();
        boolean z = false;
        if (c.isEmpty()) {
            return false;
        }
        List<Class<?>> k = this.f11655b.m32943k();
        if (!k.isEmpty()) {
            while (true) {
                if (this.f11659f == null || !m32830b()) {
                    this.f11657d++;
                    if (this.f11657d >= k.size()) {
                        this.f11656c++;
                        if (this.f11656c >= c.size()) {
                            return false;
                        }
                        this.f11657d = 0;
                    }
                    Key key = c.get(this.f11656c);
                    Class<?> cls = k.get(this.f11657d);
                    this.f11663j = new ResourceCacheKey(this.f11655b.m32955b(), key, this.f11655b.m32942l(), this.f11655b.m32940n(), this.f11655b.m32948f(), this.f11655b.m32953b(cls), cls, this.f11655b.m32945i());
                    this.f11662i = this.f11655b.m32950d().mo32739a(this.f11663j);
                    File file = this.f11662i;
                    if (file != null) {
                        this.f11658e = key;
                        this.f11659f = this.f11655b.m32958a(file);
                        this.f11660g = 0;
                    }
                } else {
                    this.f11661h = null;
                    while (!z && m32830b()) {
                        List<ModelLoader<File, ?>> list = this.f11659f;
                        int i = this.f11660g;
                        this.f11660g = i + 1;
                        this.f11661h = list.get(i).mo14525a(this.f11662i, this.f11655b.m32940n(), this.f11655b.m32948f(), this.f11655b.m32945i());
                        if (this.f11661h != null && this.f11655b.m32951c(this.f11661h.f11860c.mo14519a())) {
                            this.f11661h.f11860c.mo14518a(this.f11655b.m32944j(), this);
                            z = true;
                        }
                    }
                    return z;
                }
            }
        } else if (File.class.equals(this.f11655b.m32941m())) {
            return false;
        } else {
            throw new IllegalStateException("Failed to find any load path from " + this.f11655b.m32946h() + " to " + this.f11655b.m32941m());
        }
    }

    /* renamed from: b */
    public final boolean m32830b() {
        return this.f11660g < this.f11659f.size();
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator
    public void cancel() {
        ModelLoader.LoadData<?> loadData = this.f11661h;
        if (loadData != null) {
            loadData.f11860c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.DataFetcher.DataCallback
    /* renamed from: a */
    public void mo32635a(Object obj) {
        this.f11654a.mo32825a(this.f11658e, obj, this.f11661h.f11860c, DataSource.RESOURCE_DISK_CACHE, this.f11663j);
    }

    @Override // com.bumptech.glide.load.data.DataFetcher.DataCallback
    /* renamed from: a */
    public void mo32636a(@NonNull Exception exc) {
        this.f11654a.mo32826a(this.f11663j, exc, this.f11661h.f11860c, DataSource.RESOURCE_DISK_CACHE);
    }
}
