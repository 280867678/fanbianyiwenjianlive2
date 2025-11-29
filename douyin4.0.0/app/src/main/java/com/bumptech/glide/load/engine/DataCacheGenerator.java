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
/* renamed from: com.bumptech.glide.load.engine.c */
/* loaded from: classes.dex */
public class DataCacheGenerator implements DataFetcher.AbstractC2044a<Object>, DataFetcherGenerator {

    /* renamed from: a */
    private final List<AbstractC2119c> f13543a;

    /* renamed from: b */
    private final DecodeHelper<?> f13544b;

    /* renamed from: c */
    private final DataFetcherGenerator.AbstractC2171a f13545c;

    /* renamed from: d */
    private int f13546d;

    /* renamed from: e */
    private AbstractC2119c f13547e;

    /* renamed from: f */
    private List<ModelLoader<File, ?>> f13548f;

    /* renamed from: g */
    private int f13549g;

    /* renamed from: h */
    private volatile ModelLoader.C2098a<?> f13550h;

    /* renamed from: i */
    private File f13551i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DataCacheGenerator(DecodeHelper<?> gVar, DataFetcherGenerator.AbstractC2171a aVar) {
        this(gVar.m28051o(), gVar, aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public DataCacheGenerator(List<AbstractC2119c> list, DecodeHelper<?> gVar, DataFetcherGenerator.AbstractC2171a aVar) {
        this.f13546d = -1;
        this.f13543a = list;
        this.f13544b = gVar;
        this.f13545c = aVar;
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator
    /* renamed from: a */
    public boolean mo27937a() {
        while (true) {
            boolean z = false;
            if (this.f13548f == null || !m28118c()) {
                this.f13546d++;
                if (this.f13546d >= this.f13543a.size()) {
                    return false;
                }
                AbstractC2119c cVar = this.f13543a.get(this.f13546d);
                this.f13551i = this.f13544b.m28067b().mo28156a(new C2167d(cVar, this.f13544b.m28060f()));
                File file = this.f13551i;
                if (file != null) {
                    this.f13547e = cVar;
                    this.f13548f = this.f13544b.m28070a(file);
                    this.f13549g = 0;
                }
            } else {
                this.f13550h = null;
                while (!z && m28118c()) {
                    List<ModelLoader<File, ?>> list = this.f13548f;
                    int i = this.f13549g;
                    this.f13549g = i + 1;
                    this.f13550h = list.get(i).mo11769a(this.f13551i, this.f13544b.m28059g(), this.f13544b.m28058h(), this.f13544b.m28061e());
                    if (this.f13550h != null && this.f13544b.m28069a(this.f13550h.f13357c.mo11777a())) {
                        this.f13550h.f13357c.mo11776a(this.f13544b.m28062d(), this);
                        z = true;
                    }
                }
                return z;
            }
        }
    }

    /* renamed from: c */
    private boolean m28118c() {
        return this.f13549g < this.f13548f.size();
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator
    /* renamed from: b */
    public void mo27930b() {
        ModelLoader.C2098a<?> aVar = this.f13550h;
        if (aVar != null) {
            aVar.f13357c.mo11774c();
        }
    }

    @Override // com.bumptech.glide.load.p142a.DataFetcher.AbstractC2044a
    /* renamed from: a */
    public void mo27925a(Object obj) {
        this.f13545c.mo27932a(this.f13547e, obj, this.f13550h.f13357c, DataSource.DATA_DISK_CACHE, this.f13547e);
    }

    @Override // com.bumptech.glide.load.p142a.DataFetcher.AbstractC2044a
    /* renamed from: a */
    public void mo27926a(@NonNull Exception exc) {
        this.f13545c.mo27933a(this.f13547e, exc, this.f13550h.f13357c, DataSource.DATA_DISK_CACHE);
    }
}
