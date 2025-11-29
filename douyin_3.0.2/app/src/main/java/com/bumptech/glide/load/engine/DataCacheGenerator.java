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
/* renamed from: com.bumptech.glide.load.engine.c */
/* loaded from: classes.dex */
public class DataCacheGenerator implements DataFetcher.AbstractC1760a<Object>, DataFetcherGenerator {

    /* renamed from: a */
    private final List<Key> f11799a;

    /* renamed from: b */
    private final DecodeHelper<?> f11800b;

    /* renamed from: c */
    private final DataFetcherGenerator.AbstractC1886a f11801c;

    /* renamed from: d */
    private int f11802d;

    /* renamed from: e */
    private Key f11803e;

    /* renamed from: f */
    private List<ModelLoader<File, ?>> f11804f;

    /* renamed from: g */
    private int f11805g;

    /* renamed from: h */
    private volatile ModelLoader.C1814a<?> f11806h;

    /* renamed from: i */
    private File f11807i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DataCacheGenerator(DecodeHelper<?> gVar, DataFetcherGenerator.AbstractC1886a aVar) {
        this(gVar.m24918o(), gVar, aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public DataCacheGenerator(List<Key> list, DecodeHelper<?> gVar, DataFetcherGenerator.AbstractC1886a aVar) {
        this.f11802d = -1;
        this.f11799a = list;
        this.f11800b = gVar;
        this.f11801c = aVar;
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator
    /* renamed from: a */
    public boolean mo24804a() {
        while (true) {
            boolean z = false;
            if (this.f11804f == null || !m24985c()) {
                this.f11802d++;
                if (this.f11802d >= this.f11799a.size()) {
                    return false;
                }
                Key cVar = this.f11799a.get(this.f11802d);
                this.f11807i = this.f11800b.m24934b().mo25023a(new C1882d(cVar, this.f11800b.m24927f()));
                File file = this.f11807i;
                if (file != null) {
                    this.f11803e = cVar;
                    this.f11804f = this.f11800b.m24937a(file);
                    this.f11805g = 0;
                }
            } else {
                this.f11806h = null;
                while (!z && m24985c()) {
                    List<ModelLoader<File, ?>> list = this.f11804f;
                    int i = this.f11805g;
                    this.f11805g = i + 1;
                    this.f11806h = list.get(i).mo9389a(this.f11807i, this.f11800b.m24926g(), this.f11800b.m24925h(), this.f11800b.m24928e());
                    if (this.f11806h != null && this.f11800b.m24936a(this.f11806h.f11613c.mo9397a())) {
                        this.f11806h.f11613c.mo9396a(this.f11800b.m24929d(), this);
                        z = true;
                    }
                }
                return z;
            }
        }
    }

    /* renamed from: c */
    private boolean m24985c() {
        return this.f11805g < this.f11804f.size();
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator
    /* renamed from: b */
    public void mo24797b() {
        ModelLoader.C1814a<?> aVar = this.f11806h;
        if (aVar != null) {
            aVar.f11613c.mo9394c();
        }
    }

    @Override // com.bumptech.glide.load.p135a.DataFetcher.AbstractC1760a
    /* renamed from: a */
    public void mo24792a(Object obj) {
        this.f11801c.mo24799a(this.f11803e, obj, this.f11806h.f11613c, DataSource.DATA_DISK_CACHE, this.f11803e);
    }

    @Override // com.bumptech.glide.load.p135a.DataFetcher.AbstractC1760a
    /* renamed from: a */
    public void mo24793a(@NonNull Exception exc) {
        this.f11801c.mo24800a(this.f11803e, exc, this.f11806h.f11613c, DataSource.DATA_DISK_CACHE);
    }
}
