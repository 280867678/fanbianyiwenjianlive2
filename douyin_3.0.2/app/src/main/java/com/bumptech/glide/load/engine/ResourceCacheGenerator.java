package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.DataFetcherGenerator;
import com.bumptech.glide.load.p135a.DataFetcher;
import com.bumptech.glide.load.p137b.ModelLoader;
import java.io.File;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.engine.v */
/* loaded from: classes.dex */
public class ResourceCacheGenerator implements DataFetcher.AbstractC1760a<Object>, DataFetcherGenerator {

    /* renamed from: a */
    private final DataFetcherGenerator.AbstractC1886a f12046a;

    /* renamed from: b */
    private final DecodeHelper<?> f12047b;

    /* renamed from: c */
    private int f12048c;

    /* renamed from: d */
    private int f12049d = -1;

    /* renamed from: e */
    private Key f12050e;

    /* renamed from: f */
    private List<ModelLoader<File, ?>> f12051f;

    /* renamed from: g */
    private int f12052g;

    /* renamed from: h */
    private volatile ModelLoader.C1814a<?> f12053h;

    /* renamed from: i */
    private File f12054i;

    /* renamed from: j */
    private ResourceCacheKey f12055j;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ResourceCacheGenerator(DecodeHelper<?> gVar, DataFetcherGenerator.AbstractC1886a aVar) {
        this.f12047b = gVar;
        this.f12046a = aVar;
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator
    /* renamed from: a */
    public boolean mo24804a() {
        List<Key> o = this.f12047b.m24918o();
        boolean z = false;
        if (o.isEmpty()) {
            return false;
        }
        List<Class<?>> l = this.f12047b.m24921l();
        if (!l.isEmpty()) {
            while (true) {
                if (this.f12051f == null || !m24807c()) {
                    this.f12049d++;
                    if (this.f12049d >= l.size()) {
                        this.f12048c++;
                        if (this.f12048c >= o.size()) {
                            return false;
                        }
                        this.f12049d = 0;
                    }
                    Key cVar = o.get(this.f12048c);
                    Class<?> cls = l.get(this.f12049d);
                    this.f12055j = new ResourceCacheKey(this.f12047b.m24924i(), cVar, this.f12047b.m24927f(), this.f12047b.m24926g(), this.f12047b.m24925h(), this.f12047b.m24930c(cls), cls, this.f12047b.m24928e());
                    this.f12054i = this.f12047b.m24934b().mo25023a(this.f12055j);
                    File file = this.f12054i;
                    if (file != null) {
                        this.f12050e = cVar;
                        this.f12051f = this.f12047b.m24937a(file);
                        this.f12052g = 0;
                    }
                } else {
                    this.f12053h = null;
                    while (!z && m24807c()) {
                        List<ModelLoader<File, ?>> list = this.f12051f;
                        int i = this.f12052g;
                        this.f12052g = i + 1;
                        this.f12053h = list.get(i).mo9389a(this.f12054i, this.f12047b.m24926g(), this.f12047b.m24925h(), this.f12047b.m24928e());
                        if (this.f12053h != null && this.f12047b.m24936a(this.f12053h.f11613c.mo9397a())) {
                            this.f12053h.f11613c.mo9396a(this.f12047b.m24929d(), this);
                            z = true;
                        }
                    }
                    return z;
                }
            }
        } else if (File.class.equals(this.f12047b.m24923j())) {
            return false;
        } else {
            throw new IllegalStateException("Failed to find any load path from " + this.f12047b.m24922k() + " to " + this.f12047b.m24923j());
        }
    }

    /* renamed from: c */
    private boolean m24807c() {
        return this.f12052g < this.f12051f.size();
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator
    /* renamed from: b */
    public void mo24797b() {
        ModelLoader.C1814a<?> aVar = this.f12053h;
        if (aVar != null) {
            aVar.f11613c.mo9394c();
        }
    }

    @Override // com.bumptech.glide.load.p135a.DataFetcher.AbstractC1760a
    /* renamed from: a */
    public void mo24792a(Object obj) {
        this.f12046a.mo24799a(this.f12050e, obj, this.f12053h.f11613c, DataSource.RESOURCE_DISK_CACHE, this.f12055j);
    }

    @Override // com.bumptech.glide.load.p135a.DataFetcher.AbstractC1760a
    /* renamed from: a */
    public void mo24793a(@NonNull Exception exc) {
        this.f12046a.mo24800a(this.f12055j, exc, this.f12053h.f11613c, DataSource.RESOURCE_DISK_CACHE);
    }
}
