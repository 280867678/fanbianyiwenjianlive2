package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Encoder;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.DataFetcherGenerator;
import com.bumptech.glide.load.p135a.DataFetcher;
import com.bumptech.glide.load.p137b.ModelLoader;
import com.bumptech.glide.util.LogTime;
import java.util.Collections;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.engine.y */
/* loaded from: classes.dex */
public class SourceGenerator implements DataFetcherGenerator, DataFetcherGenerator.AbstractC1886a {

    /* renamed from: a */
    private static final String f12068a = "SourceGenerator";

    /* renamed from: b */
    private final DecodeHelper<?> f12069b;

    /* renamed from: c */
    private final DataFetcherGenerator.AbstractC1886a f12070c;

    /* renamed from: d */
    private int f12071d;

    /* renamed from: e */
    private DataCacheGenerator f12072e;

    /* renamed from: f */
    private Object f12073f;

    /* renamed from: g */
    private volatile ModelLoader.C1814a<?> f12074g;

    /* renamed from: h */
    private C1882d f12075h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public SourceGenerator(DecodeHelper<?> gVar, DataFetcherGenerator.AbstractC1886a aVar) {
        this.f12069b = gVar;
        this.f12070c = aVar;
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator
    /* renamed from: a */
    public boolean mo24804a() {
        Object obj = this.f12073f;
        if (obj != null) {
            this.f12073f = null;
            m24798a(obj);
        }
        DataCacheGenerator cVar = this.f12072e;
        if (cVar != null && cVar.mo24804a()) {
            return true;
        }
        this.f12072e = null;
        this.f12074g = null;
        boolean z = false;
        while (!z && m24794d()) {
            List<ModelLoader.C1814a<?>> n = this.f12069b.m24919n();
            int i = this.f12071d;
            this.f12071d = i + 1;
            this.f12074g = n.get(i);
            if (this.f12074g != null && (this.f12069b.m24931c().mo24878a(this.f12074g.f11613c.mo9393d()) || this.f12069b.m24936a(this.f12074g.f11613c.mo9397a()))) {
                m24796b(this.f12074g);
                z = true;
            }
        }
        return z;
    }

    /* renamed from: b */
    private void m24796b(final ModelLoader.C1814a<?> aVar) {
        this.f12074g.f11613c.mo9396a(this.f12069b.m24929d(), new DataFetcher.AbstractC1760a<Object>() { // from class: com.bumptech.glide.load.engine.y.1
            @Override // com.bumptech.glide.load.p135a.DataFetcher.AbstractC1760a
            /* renamed from: a */
            public void mo24792a(@Nullable Object obj) {
                if (SourceGenerator.this.m24803a(aVar)) {
                    SourceGenerator.this.m24801a(aVar, obj);
                }
            }

            @Override // com.bumptech.glide.load.p135a.DataFetcher.AbstractC1760a
            /* renamed from: a */
            public void mo24793a(@NonNull Exception exc) {
                if (SourceGenerator.this.m24803a(aVar)) {
                    SourceGenerator.this.m24802a(aVar, exc);
                }
            }
        });
    }

    /* renamed from: a */
    boolean m24803a(ModelLoader.C1814a<?> aVar) {
        ModelLoader.C1814a<?> aVar2 = this.f12074g;
        return aVar2 != null && aVar2 == aVar;
    }

    /* renamed from: d */
    private boolean m24794d() {
        return this.f12071d < this.f12069b.m24919n().size();
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    private void m24798a(Object obj) {
        long a = LogTime.m24208a();
        try {
            Encoder<X> a2 = this.f12069b.m24935a((DecodeHelper<?>) obj);
            DataCacheWriter eVar = new DataCacheWriter(a2, obj, this.f12069b.m24928e());
            this.f12075h = new C1882d(this.f12074g.f11611a, this.f12069b.m24927f());
            this.f12069b.m24934b().mo25022a(this.f12075h, eVar);
            if (Log.isLoggable(f12068a, 2)) {
                Log.v(f12068a, "Finished encoding source to cache, key: " + this.f12075h + ", data: " + obj + ", encoder: " + a2 + ", duration: " + LogTime.m24207a(a));
            }
            this.f12074g.f11613c.mo9395b();
            this.f12072e = new DataCacheGenerator(Collections.singletonList(this.f12074g.f11611a), this.f12069b, this);
        } catch (Throwable th) {
            this.f12074g.f11613c.mo9395b();
            throw th;
        }
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator
    /* renamed from: b */
    public void mo24797b() {
        ModelLoader.C1814a<?> aVar = this.f12074g;
        if (aVar != null) {
            aVar.f11613c.mo9394c();
        }
    }

    /* renamed from: a */
    void m24801a(ModelLoader.C1814a<?> aVar, Object obj) {
        DiskCacheStrategy c = this.f12069b.m24931c();
        if (obj == null || !c.mo24878a(aVar.f11613c.mo9393d())) {
            this.f12070c.mo24799a(aVar.f11611a, obj, aVar.f11613c, aVar.f11613c.mo9393d(), this.f12075h);
            return;
        }
        this.f12073f = obj;
        this.f12070c.mo24795c();
    }

    /* renamed from: a */
    void m24802a(ModelLoader.C1814a<?> aVar, @NonNull Exception exc) {
        this.f12070c.mo24800a(this.f12075h, exc, aVar.f11613c, aVar.f11613c.mo9393d());
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator.AbstractC1886a
    /* renamed from: c */
    public void mo24795c() {
        throw new UnsupportedOperationException();
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator.AbstractC1886a
    /* renamed from: a */
    public void mo24799a(Key cVar, Object obj, DataFetcher<?> dVar, DataSource dataSource, Key cVar2) {
        this.f12070c.mo24799a(cVar, obj, dVar, this.f12074g.f11613c.mo9393d(), cVar);
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator.AbstractC1886a
    /* renamed from: a */
    public void mo24800a(Key cVar, Exception exc, DataFetcher<?> dVar, DataSource dataSource) {
        this.f12070c.mo24800a(cVar, exc, dVar, this.f12074g.f11613c.mo9393d());
    }
}
