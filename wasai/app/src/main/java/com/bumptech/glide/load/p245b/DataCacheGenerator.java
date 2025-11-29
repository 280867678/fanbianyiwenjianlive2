package com.bumptech.glide.load.p245b;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.p243a.DataFetcher;
import com.bumptech.glide.load.p245b.DataFetcherGenerator;
import com.bumptech.glide.load.p250c.ModelLoader;
import java.io.File;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.b.c */
/* loaded from: classes.dex */
public class DataCacheGenerator implements DataFetcher.AbstractC2739a<Object>, DataFetcherGenerator {

    /* renamed from: a */
    private final List<Key> f13853a;

    /* renamed from: b */
    private final DecodeHelper<?> f13854b;

    /* renamed from: c */
    private final DataFetcherGenerator.AbstractC2780a f13855c;

    /* renamed from: d */
    private int f13856d;

    /* renamed from: e */
    private Key f13857e;

    /* renamed from: f */
    private List<ModelLoader<File, ?>> f13858f;

    /* renamed from: g */
    private int f13859g;

    /* renamed from: h */
    private volatile ModelLoader.C2845a<?> f13860h;

    /* renamed from: i */
    private File f13861i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DataCacheGenerator(DecodeHelper<?> gVar, DataFetcherGenerator.AbstractC2780a aVar) {
        this(gVar.m10921o(), gVar, aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public DataCacheGenerator(List<Key> list, DecodeHelper<?> gVar, DataFetcherGenerator.AbstractC2780a aVar) {
        this.f13856d = -1;
        this.f13853a = list;
        this.f13854b = gVar;
        this.f13855c = aVar;
    }

    @Override // com.bumptech.glide.load.p245b.DataFetcherGenerator
    /* renamed from: a */
    public boolean mo10801a() {
        while (true) {
            boolean z = false;
            if (this.f13858f == null || !m10957c()) {
                this.f13856d++;
                if (this.f13856d >= this.f13853a.size()) {
                    return false;
                }
                Key gVar = this.f13853a.get(this.f13856d);
                this.f13861i = this.f13854b.m10937b().mo10981a(new DataCacheKey(gVar, this.f13854b.m10930f()));
                File file = this.f13861i;
                if (file != null) {
                    this.f13857e = gVar;
                    this.f13858f = this.f13854b.m10940a(file);
                    this.f13859g = 0;
                }
            } else {
                this.f13860h = null;
                while (!z && m10957c()) {
                    List<ModelLoader<File, ?>> list = this.f13858f;
                    int i = this.f13859g;
                    this.f13859g = i + 1;
                    this.f13860h = list.get(i).mo10693a(this.f13861i, this.f13854b.m10929g(), this.f13854b.m10928h(), this.f13854b.m10931e());
                    if (this.f13860h != null && this.f13854b.m10939a(this.f13860h.f14151c.mo10704a())) {
                        this.f13860h.f14151c.mo10703a(this.f13854b.m10932d(), this);
                        z = true;
                    }
                }
                return z;
            }
        }
    }

    /* renamed from: c */
    private boolean m10957c() {
        return this.f13859g < this.f13858f.size();
    }

    @Override // com.bumptech.glide.load.p245b.DataFetcherGenerator
    /* renamed from: b */
    public void mo10798b() {
        ModelLoader.C2845a<?> aVar = this.f13860h;
        if (aVar != null) {
            aVar.f14151c.mo10701c();
        }
    }

    @Override // com.bumptech.glide.load.p243a.DataFetcher.AbstractC2739a
    /* renamed from: a */
    public void mo10726a(Object obj) {
        this.f13855c.mo10799a(this.f13857e, obj, this.f13860h.f14151c, DataSource.DATA_DISK_CACHE, this.f13857e);
    }

    @Override // com.bumptech.glide.load.p243a.DataFetcher.AbstractC2739a
    /* renamed from: a */
    public void mo10727a(Exception exc) {
        this.f13855c.mo10800a(this.f13857e, exc, this.f13860h.f14151c, DataSource.DATA_DISK_CACHE);
    }
}
