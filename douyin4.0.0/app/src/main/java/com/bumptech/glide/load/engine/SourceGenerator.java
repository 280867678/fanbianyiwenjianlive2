package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.AbstractC2119c;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Encoder;
import com.bumptech.glide.load.engine.DataFetcherGenerator;
import com.bumptech.glide.load.p142a.DataFetcher;
import com.bumptech.glide.load.p144b.ModelLoader;
import com.bumptech.glide.util.LogTime;
import java.util.Collections;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.engine.y */
/* loaded from: classes.dex */
public class SourceGenerator implements DataFetcherGenerator, DataFetcherGenerator.AbstractC2171a {

    /* renamed from: a */
    private static final String f13812a = "SourceGenerator";

    /* renamed from: b */
    private final DecodeHelper<?> f13813b;

    /* renamed from: c */
    private final DataFetcherGenerator.AbstractC2171a f13814c;

    /* renamed from: d */
    private int f13815d;

    /* renamed from: e */
    private DataCacheGenerator f13816e;

    /* renamed from: f */
    private Object f13817f;

    /* renamed from: g */
    private volatile ModelLoader.C2098a<?> f13818g;

    /* renamed from: h */
    private C2167d f13819h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public SourceGenerator(DecodeHelper<?> gVar, DataFetcherGenerator.AbstractC2171a aVar) {
        this.f13813b = gVar;
        this.f13814c = aVar;
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator
    /* renamed from: a */
    public boolean mo27937a() {
        Object obj = this.f13817f;
        if (obj != null) {
            this.f13817f = null;
            m27931a(obj);
        }
        DataCacheGenerator cVar = this.f13816e;
        if (cVar != null && cVar.mo27937a()) {
            return true;
        }
        this.f13816e = null;
        this.f13818g = null;
        boolean z = false;
        while (!z && m27927d()) {
            List<ModelLoader.C2098a<?>> n = this.f13813b.m28052n();
            int i = this.f13815d;
            this.f13815d = i + 1;
            this.f13818g = n.get(i);
            if (this.f13818g != null && (this.f13813b.m28064c().mo28011a(this.f13818g.f13357c.mo11773d()) || this.f13813b.m28069a(this.f13818g.f13357c.mo11777a()))) {
                m27929b(this.f13818g);
                z = true;
            }
        }
        return z;
    }

    /* renamed from: b */
    private void m27929b(final ModelLoader.C2098a<?> aVar) {
        this.f13818g.f13357c.mo11776a(this.f13813b.m28062d(), new DataFetcher.AbstractC2044a<Object>() { // from class: com.bumptech.glide.load.engine.y.1
            @Override // com.bumptech.glide.load.p142a.DataFetcher.AbstractC2044a
            /* renamed from: a */
            public void mo27925a(@Nullable Object obj) {
                if (SourceGenerator.this.m27936a(aVar)) {
                    SourceGenerator.this.m27934a(aVar, obj);
                }
            }

            @Override // com.bumptech.glide.load.p142a.DataFetcher.AbstractC2044a
            /* renamed from: a */
            public void mo27926a(@NonNull Exception exc) {
                if (SourceGenerator.this.m27936a(aVar)) {
                    SourceGenerator.this.m27935a(aVar, exc);
                }
            }
        });
    }

    /* renamed from: a */
    boolean m27936a(ModelLoader.C2098a<?> aVar) {
        ModelLoader.C2098a<?> aVar2 = this.f13818g;
        return aVar2 != null && aVar2 == aVar;
    }

    /* renamed from: d */
    private boolean m27927d() {
        return this.f13815d < this.f13813b.m28052n().size();
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    private void m27931a(Object obj) {
        long a = LogTime.m27341a();
        try {
            Encoder<X> a2 = this.f13813b.m28068a((DecodeHelper<?>) obj);
            DataCacheWriter eVar = new DataCacheWriter(a2, obj, this.f13813b.m28061e());
            this.f13819h = new C2167d(this.f13818g.f13355a, this.f13813b.m28060f());
            this.f13813b.m28067b().mo28155a(this.f13819h, eVar);
            if (Log.isLoggable(f13812a, 2)) {
                Log.v(f13812a, "Finished encoding source to cache, key: " + this.f13819h + ", data: " + obj + ", encoder: " + a2 + ", duration: " + LogTime.m27340a(a));
            }
            this.f13818g.f13357c.mo11775b();
            this.f13816e = new DataCacheGenerator(Collections.singletonList(this.f13818g.f13355a), this.f13813b, this);
        } catch (Throwable th) {
            this.f13818g.f13357c.mo11775b();
            throw th;
        }
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator
    /* renamed from: b */
    public void mo27930b() {
        ModelLoader.C2098a<?> aVar = this.f13818g;
        if (aVar != null) {
            aVar.f13357c.mo11774c();
        }
    }

    /* renamed from: a */
    void m27934a(ModelLoader.C2098a<?> aVar, Object obj) {
        DiskCacheStrategy c = this.f13813b.m28064c();
        if (obj == null || !c.mo28011a(aVar.f13357c.mo11773d())) {
            this.f13814c.mo27932a(aVar.f13355a, obj, aVar.f13357c, aVar.f13357c.mo11773d(), this.f13819h);
            return;
        }
        this.f13817f = obj;
        this.f13814c.mo27928c();
    }

    /* renamed from: a */
    void m27935a(ModelLoader.C2098a<?> aVar, @NonNull Exception exc) {
        this.f13814c.mo27933a(this.f13819h, exc, aVar.f13357c, aVar.f13357c.mo11773d());
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator.AbstractC2171a
    /* renamed from: c */
    public void mo27928c() {
        throw new UnsupportedOperationException();
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator.AbstractC2171a
    /* renamed from: a */
    public void mo27932a(AbstractC2119c cVar, Object obj, DataFetcher<?> dVar, DataSource dataSource, AbstractC2119c cVar2) {
        this.f13814c.mo27932a(cVar, obj, dVar, this.f13818g.f13357c.mo11773d(), cVar);
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator.AbstractC2171a
    /* renamed from: a */
    public void mo27933a(AbstractC2119c cVar, Exception exc, DataFetcher<?> dVar, DataSource dataSource) {
        this.f13814c.mo27933a(cVar, exc, dVar, this.f13818g.f13357c.mo11773d());
    }
}
