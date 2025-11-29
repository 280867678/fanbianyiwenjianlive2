package tencent.p305j2;

import java.io.File;
import java.util.List;
import tencent.p212g2.DataSource;
import tencent.p212g2.Key;
import tencent.p243h2.DataFetcher;
import tencent.p305j2.DataFetcherGenerator;
import tencent.p429n2.ModelLoader;

/* renamed from: tencent.j2.d */
/* loaded from: classes.dex */
public class DataCacheGenerator implements DataFetcherGenerator, DataFetcher.AbstractC2222a<Object> {

    /* renamed from: a */
    public final List<Key> f11168a;

    /* renamed from: b */
    public final DecodeHelper<?> f11169b;

    /* renamed from: c */
    public final DataFetcherGenerator.AbstractC2538a f11170c;

    /* renamed from: d */
    public int f11171d = -1;

    /* renamed from: e */
    public Key f11172e;

    /* renamed from: f */
    public List<ModelLoader<File, ?>> f11173f;

    /* renamed from: g */
    public int f11174g;

    /* renamed from: h */
    public volatile ModelLoader.C3364a<?> f11175h;

    /* renamed from: i */
    public File f11176i;

    public DataCacheGenerator(DecodeHelper<?> hVar, DataFetcherGenerator.AbstractC2538a aVar) {
        List<Key> a = hVar.m7949a();
        this.f11168a = a;
        this.f11169b = hVar;
        this.f11170c = aVar;
    }

    @Override // tencent.p243h2.DataFetcher.AbstractC2222a
    /* renamed from: c */
    public void mo6887c(Exception exc) {
        this.f11170c.mo7941b(this.f11172e, exc, this.f11175h.f14224c, DataSource.DATA_DISK_CACHE);
    }

    @Override // tencent.p305j2.DataFetcherGenerator
    public void cancel() {
        ModelLoader.C3364a<?> aVar = this.f11175h;
        if (aVar != null) {
            aVar.f14224c.cancel();
        }
    }

    @Override // tencent.p243h2.DataFetcher.AbstractC2222a
    /* renamed from: d */
    public void mo6886d(Object obj) {
        this.f11170c.mo7940f(this.f11172e, obj, this.f11175h.f14224c, DataSource.DATA_DISK_CACHE, this.f11172e);
    }

    @Override // tencent.p305j2.DataFetcherGenerator
    /* renamed from: e */
    public boolean mo7890e() {
        while (true) {
            List<ModelLoader<File, ?>> list = this.f11173f;
            if (list != null) {
                if (this.f11174g < list.size()) {
                    this.f11175h = null;
                    boolean z = false;
                    while (!z) {
                        if (!(this.f11174g < this.f11173f.size())) {
                            break;
                        }
                        List<ModelLoader<File, ?>> list2 = this.f11173f;
                        int i = this.f11174g;
                        this.f11174g = i + 1;
                        File file = this.f11176i;
                        DecodeHelper<?> hVar = this.f11169b;
                        this.f11175h = list2.get(i).mo99a(file, hVar.f11186e, hVar.f11187f, hVar.f11190i);
                        if (this.f11175h != null && this.f11169b.m7943g(this.f11175h.f14224c.mo102a())) {
                            this.f11175h.f14224c.mo100e(this.f11169b.f11196o, this);
                            z = true;
                        }
                    }
                    return z;
                }
            }
            int i2 = this.f11171d + 1;
            this.f11171d = i2;
            if (i2 >= this.f11168a.size()) {
                return false;
            }
            Key mVar = this.f11168a.get(this.f11171d);
            DecodeHelper<?> hVar2 = this.f11169b;
            File b = hVar2.m7948b().mo7254b(new DataCacheKey(mVar, hVar2.f11195n));
            this.f11176i = b;
            if (b != null) {
                this.f11172e = mVar;
                this.f11173f = this.f11169b.f11184c.f6443b.m9543f(b);
                this.f11174g = 0;
            }
        }
    }

    public DataCacheGenerator(List<Key> list, DecodeHelper<?> hVar, DataFetcherGenerator.AbstractC2538a aVar) {
        this.f11168a = list;
        this.f11169b = hVar;
        this.f11170c = aVar;
    }
}
