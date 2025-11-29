package com.bumptech.glide.load.p245b;

import android.util.Log;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Encoder;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.p243a.DataFetcher;
import com.bumptech.glide.load.p245b.DataFetcherGenerator;
import com.bumptech.glide.load.p250c.ModelLoader;
import com.bumptech.glide.p241g.LogTime;
import java.util.Collections;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.b.z */
/* loaded from: classes.dex */
public class SourceGenerator implements DataFetcher.AbstractC2739a<Object>, DataFetcherGenerator, DataFetcherGenerator.AbstractC2780a {

    /* renamed from: a */
    private final DecodeHelper<?> f14078a;

    /* renamed from: b */
    private final DataFetcherGenerator.AbstractC2780a f14079b;

    /* renamed from: c */
    private int f14080c;

    /* renamed from: d */
    private DataCacheGenerator f14081d;

    /* renamed from: e */
    private Object f14082e;

    /* renamed from: f */
    private volatile ModelLoader.C2845a<?> f14083f;

    /* renamed from: g */
    private DataCacheKey f14084g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public SourceGenerator(DecodeHelper<?> gVar, DataFetcherGenerator.AbstractC2780a aVar) {
        this.f14078a = gVar;
        this.f14079b = aVar;
    }

    @Override // com.bumptech.glide.load.p245b.DataFetcherGenerator
    /* renamed from: a */
    public boolean mo10801a() {
        Object obj = this.f14082e;
        if (obj != null) {
            this.f14082e = null;
            m10797b(obj);
        }
        DataCacheGenerator cVar = this.f14081d;
        if (cVar != null && cVar.mo10801a()) {
            return true;
        }
        this.f14081d = null;
        this.f14083f = null;
        boolean z = false;
        while (!z && m10795d()) {
            List<ModelLoader.C2845a<?>> n = this.f14078a.m10922n();
            int i = this.f14080c;
            this.f14080c = i + 1;
            this.f14083f = n.get(i);
            if (this.f14083f != null && (this.f14078a.m10934c().mo10881a(this.f14083f.f14151c.mo10700d()) || this.f14078a.m10939a(this.f14083f.f14151c.mo10704a()))) {
                this.f14083f.f14151c.mo10703a(this.f14078a.m10932d(), this);
                z = true;
            }
        }
        return z;
    }

    /* renamed from: d */
    private boolean m10795d() {
        return this.f14080c < this.f14078a.m10922n().size();
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: b */
    private void m10797b(Object obj) {
        long a = LogTime.m11226a();
        try {
            Encoder<X> a2 = this.f14078a.m10938a((DecodeHelper<?>) obj);
            DataCacheWriter eVar = new DataCacheWriter(a2, obj, this.f14078a.m10931e());
            this.f14084g = new DataCacheKey(this.f14083f.f14149a, this.f14078a.m10930f());
            this.f14078a.m10937b().mo10980a(this.f14084g, eVar);
            if (Log.isLoggable("SourceGenerator", 2)) {
                Log.v("SourceGenerator", "Finished encoding source to cache, key: " + this.f14084g + ", data: " + obj + ", encoder: " + a2 + ", duration: " + LogTime.m11225a(a));
            }
            this.f14083f.f14151c.mo10702b();
            this.f14081d = new DataCacheGenerator(Collections.singletonList(this.f14083f.f14149a), this.f14078a, this);
        } catch (Throwable th) {
            this.f14083f.f14151c.mo10702b();
            throw th;
        }
    }

    @Override // com.bumptech.glide.load.p245b.DataFetcherGenerator
    /* renamed from: b */
    public void mo10798b() {
        ModelLoader.C2845a<?> aVar = this.f14083f;
        if (aVar != null) {
            aVar.f14151c.mo10701c();
        }
    }

    @Override // com.bumptech.glide.load.p243a.DataFetcher.AbstractC2739a
    /* renamed from: a */
    public void mo10726a(Object obj) {
        DiskCacheStrategy c = this.f14078a.m10934c();
        if (obj == null || !c.mo10881a(this.f14083f.f14151c.mo10700d())) {
            this.f14079b.mo10799a(this.f14083f.f14149a, obj, this.f14083f.f14151c, this.f14083f.f14151c.mo10700d(), this.f14084g);
            return;
        }
        this.f14082e = obj;
        this.f14079b.mo10796c();
    }

    @Override // com.bumptech.glide.load.p243a.DataFetcher.AbstractC2739a
    /* renamed from: a */
    public void mo10727a(Exception exc) {
        this.f14079b.mo10800a(this.f14084g, exc, this.f14083f.f14151c, this.f14083f.f14151c.mo10700d());
    }

    @Override // com.bumptech.glide.load.p245b.DataFetcherGenerator.AbstractC2780a
    /* renamed from: c */
    public void mo10796c() {
        throw new UnsupportedOperationException();
    }

    @Override // com.bumptech.glide.load.p245b.DataFetcherGenerator.AbstractC2780a
    /* renamed from: a */
    public void mo10799a(Key gVar, Object obj, DataFetcher<?> dVar, DataSource aVar, Key gVar2) {
        this.f14079b.mo10799a(gVar, obj, dVar, this.f14083f.f14151c.mo10700d(), gVar);
    }

    @Override // com.bumptech.glide.load.p245b.DataFetcherGenerator.AbstractC2780a
    /* renamed from: a */
    public void mo10800a(Key gVar, Exception exc, DataFetcher<?> dVar, DataSource aVar) {
        this.f14079b.mo10800a(gVar, exc, dVar, this.f14083f.f14151c.mo10700d());
    }
}
