package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.AbstractC2119c;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.DataFetcherGenerator;
import com.bumptech.glide.load.p142a.DataFetcher;
import com.bumptech.glide.load.p144b.ModelLoader;
import java.io.File;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.engine.v */
/* loaded from: classes.dex */
public class ResourceCacheGenerator implements DataFetcher.AbstractC2044a<Object>, DataFetcherGenerator {

    /* renamed from: a */
    private final DataFetcherGenerator.AbstractC2171a f13790a;

    /* renamed from: b */
    private final DecodeHelper<?> f13791b;

    /* renamed from: c */
    private int f13792c;

    /* renamed from: d */
    private int f13793d = -1;

    /* renamed from: e */
    private AbstractC2119c f13794e;

    /* renamed from: f */
    private List<ModelLoader<File, ?>> f13795f;

    /* renamed from: g */
    private int f13796g;

    /* renamed from: h */
    private volatile ModelLoader.C2098a<?> f13797h;

    /* renamed from: i */
    private File f13798i;

    /* renamed from: j */
    private ResourceCacheKey f13799j;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ResourceCacheGenerator(DecodeHelper<?> gVar, DataFetcherGenerator.AbstractC2171a aVar) {
        this.f13791b = gVar;
        this.f13790a = aVar;
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator
    /* renamed from: a */
    public boolean mo27937a() {
        List<AbstractC2119c> o = this.f13791b.m28051o();
        boolean z = false;
        if (o.isEmpty()) {
            return false;
        }
        List<Class<?>> l = this.f13791b.m28054l();
        if (!l.isEmpty()) {
            while (true) {
                if (this.f13795f == null || !m27940c()) {
                    this.f13793d++;
                    if (this.f13793d >= l.size()) {
                        this.f13792c++;
                        if (this.f13792c >= o.size()) {
                            return false;
                        }
                        this.f13793d = 0;
                    }
                    AbstractC2119c cVar = o.get(this.f13792c);
                    Class<?> cls = l.get(this.f13793d);
                    this.f13799j = new ResourceCacheKey(this.f13791b.m28057i(), cVar, this.f13791b.m28060f(), this.f13791b.m28059g(), this.f13791b.m28058h(), this.f13791b.m28063c(cls), cls, this.f13791b.m28061e());
                    this.f13798i = this.f13791b.m28067b().mo28156a(this.f13799j);
                    File file = this.f13798i;
                    if (file != null) {
                        this.f13794e = cVar;
                        this.f13795f = this.f13791b.m28070a(file);
                        this.f13796g = 0;
                    }
                } else {
                    this.f13797h = null;
                    while (!z && m27940c()) {
                        List<ModelLoader<File, ?>> list = this.f13795f;
                        int i = this.f13796g;
                        this.f13796g = i + 1;
                        this.f13797h = list.get(i).mo11769a(this.f13798i, this.f13791b.m28059g(), this.f13791b.m28058h(), this.f13791b.m28061e());
                        if (this.f13797h != null && this.f13791b.m28069a(this.f13797h.f13357c.mo11777a())) {
                            this.f13797h.f13357c.mo11776a(this.f13791b.m28062d(), this);
                            z = true;
                        }
                    }
                    return z;
                }
            }
        } else if (File.class.equals(this.f13791b.m28056j())) {
            return false;
        } else {
            throw new IllegalStateException("Failed to find any load path from " + this.f13791b.m28055k() + " to " + this.f13791b.m28056j());
        }
    }

    /* renamed from: c */
    private boolean m27940c() {
        return this.f13796g < this.f13795f.size();
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator
    /* renamed from: b */
    public void mo27930b() {
        ModelLoader.C2098a<?> aVar = this.f13797h;
        if (aVar != null) {
            aVar.f13357c.mo11774c();
        }
    }

    @Override // com.bumptech.glide.load.p142a.DataFetcher.AbstractC2044a
    /* renamed from: a */
    public void mo27925a(Object obj) {
        this.f13790a.mo27932a(this.f13794e, obj, this.f13797h.f13357c, DataSource.RESOURCE_DISK_CACHE, this.f13799j);
    }

    @Override // com.bumptech.glide.load.p142a.DataFetcher.AbstractC2044a
    /* renamed from: a */
    public void mo27926a(@NonNull Exception exc) {
        this.f13790a.mo27933a(this.f13799j, exc, this.f13797h.f13357c, DataSource.RESOURCE_DISK_CACHE);
    }
}
