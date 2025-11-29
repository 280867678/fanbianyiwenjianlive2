package com.bumptech.glide.load.p245b;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.p243a.DataFetcher;
import com.bumptech.glide.load.p245b.DataFetcherGenerator;
import com.bumptech.glide.load.p250c.ModelLoader;
import java.io.File;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.b.w */
/* loaded from: classes.dex */
public class ResourceCacheGenerator implements DataFetcher.AbstractC2739a<Object>, DataFetcherGenerator {

    /* renamed from: a */
    private final DataFetcherGenerator.AbstractC2780a f14057a;

    /* renamed from: b */
    private final DecodeHelper<?> f14058b;

    /* renamed from: c */
    private int f14059c;

    /* renamed from: d */
    private int f14060d = -1;

    /* renamed from: e */
    private Key f14061e;

    /* renamed from: f */
    private List<ModelLoader<File, ?>> f14062f;

    /* renamed from: g */
    private int f14063g;

    /* renamed from: h */
    private volatile ModelLoader.C2845a<?> f14064h;

    /* renamed from: i */
    private File f14065i;

    /* renamed from: j */
    private ResourceCacheKey f14066j;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ResourceCacheGenerator(DecodeHelper<?> gVar, DataFetcherGenerator.AbstractC2780a aVar) {
        this.f14058b = gVar;
        this.f14057a = aVar;
    }

    @Override // com.bumptech.glide.load.p245b.DataFetcherGenerator
    /* renamed from: a */
    public boolean mo10801a() {
        List<Key> o = this.f14058b.m10921o();
        boolean z = false;
        if (o.isEmpty()) {
            return false;
        }
        List<Class<?>> l = this.f14058b.m10924l();
        if (!l.isEmpty()) {
            while (true) {
                if (this.f14062f == null || !m10804c()) {
                    this.f14060d++;
                    if (this.f14060d >= l.size()) {
                        this.f14059c++;
                        if (this.f14059c >= o.size()) {
                            return false;
                        }
                        this.f14060d = 0;
                    }
                    Key gVar = o.get(this.f14059c);
                    Class<?> cls = l.get(this.f14060d);
                    this.f14066j = new ResourceCacheKey(this.f14058b.m10927i(), gVar, this.f14058b.m10930f(), this.f14058b.m10929g(), this.f14058b.m10928h(), this.f14058b.m10933c(cls), cls, this.f14058b.m10931e());
                    this.f14065i = this.f14058b.m10937b().mo10981a(this.f14066j);
                    File file = this.f14065i;
                    if (file != null) {
                        this.f14061e = gVar;
                        this.f14062f = this.f14058b.m10940a(file);
                        this.f14063g = 0;
                    }
                } else {
                    this.f14064h = null;
                    while (!z && m10804c()) {
                        List<ModelLoader<File, ?>> list = this.f14062f;
                        int i = this.f14063g;
                        this.f14063g = i + 1;
                        this.f14064h = list.get(i).mo10693a(this.f14065i, this.f14058b.m10929g(), this.f14058b.m10928h(), this.f14058b.m10931e());
                        if (this.f14064h != null && this.f14058b.m10939a(this.f14064h.f14151c.mo10704a())) {
                            this.f14064h.f14151c.mo10703a(this.f14058b.m10932d(), this);
                            z = true;
                        }
                    }
                    return z;
                }
            }
        } else if (File.class.equals(this.f14058b.m10926j())) {
            return false;
        } else {
            throw new IllegalStateException("Failed to find any load path from " + this.f14058b.m10925k() + " to " + this.f14058b.m10926j());
        }
    }

    /* renamed from: c */
    private boolean m10804c() {
        return this.f14063g < this.f14062f.size();
    }

    @Override // com.bumptech.glide.load.p245b.DataFetcherGenerator
    /* renamed from: b */
    public void mo10798b() {
        ModelLoader.C2845a<?> aVar = this.f14064h;
        if (aVar != null) {
            aVar.f14151c.mo10701c();
        }
    }

    @Override // com.bumptech.glide.load.p243a.DataFetcher.AbstractC2739a
    /* renamed from: a */
    public void mo10726a(Object obj) {
        this.f14057a.mo10799a(this.f14061e, obj, this.f14064h.f14151c, DataSource.RESOURCE_DISK_CACHE, this.f14066j);
    }

    @Override // com.bumptech.glide.load.p243a.DataFetcher.AbstractC2739a
    /* renamed from: a */
    public void mo10727a(Exception exc) {
        this.f14057a.mo10800a(this.f14066j, exc, this.f14064h.f14151c, DataSource.RESOURCE_DISK_CACHE);
    }
}
