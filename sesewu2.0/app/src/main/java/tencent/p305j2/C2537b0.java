package tencent.p305j2;

import android.os.SystemClock;
import android.util.Log;
import java.util.Collections;
import java.util.List;
import tencent.p118d3.LogTime;
import tencent.p212g2.AbstractC2086d;
import tencent.p212g2.DataSource;
import tencent.p212g2.Key;
import tencent.p243h2.DataFetcher;
import tencent.p305j2.DataFetcherGenerator;
import tencent.p429n2.ModelLoader;

/* compiled from: SourceGenerator.java */
/* renamed from: tencent.j2.b0 */
/* loaded from: classes.dex */
public class C2537b0 implements DataFetcherGenerator, DataFetcherGenerator.AbstractC2538a {

    /* renamed from: a */
    public final DecodeHelper<?> f11161a;

    /* renamed from: b */
    public final DataFetcherGenerator.AbstractC2538a f11162b;

    /* renamed from: c */
    public int f11163c;

    /* renamed from: d */
    public DataCacheGenerator f11164d;

    /* renamed from: e */
    public Object f11165e;

    /* renamed from: f */
    public volatile ModelLoader.C3364a<?> f11166f;

    /* renamed from: g */
    public DataCacheKey f11167g;

    public C2537b0(DecodeHelper<?> hVar, DataFetcherGenerator.AbstractC2538a aVar) {
        this.f11161a = hVar;
        this.f11162b = aVar;
    }

    @Override // tencent.p305j2.DataFetcherGenerator.AbstractC2538a
    /* renamed from: a */
    public void mo7942a() {
        throw new UnsupportedOperationException();
    }

    @Override // tencent.p305j2.DataFetcherGenerator.AbstractC2538a
    /* renamed from: b */
    public void mo7941b(Key mVar, Exception exc, DataFetcher<?> dVar, DataSource aVar) {
        this.f11162b.mo7941b(mVar, exc, dVar, this.f11166f.f14224c.getDataSource());
    }

    @Override // tencent.p305j2.DataFetcherGenerator
    public void cancel() {
        ModelLoader.C3364a<?> aVar = this.f11166f;
        if (aVar != null) {
            aVar.f14224c.cancel();
        }
    }

    /* JADX WARN: Finally extract failed */
    @Override // tencent.p305j2.DataFetcherGenerator
    /* renamed from: e */
    public boolean mo7890e() {
        Object obj = this.f11165e;
        if (obj != null) {
            this.f11165e = null;
            int i = LogTime.f7202b;
            long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            try {
                AbstractC2086d<X> e = this.f11161a.m7945e(obj);
                DataCacheWriter fVar = new DataCacheWriter(e, obj, this.f11161a.f11190i);
                Key mVar = this.f11166f.f14222a;
                DecodeHelper<?> hVar = this.f11161a;
                this.f11167g = new DataCacheKey(mVar, hVar.f11195n);
                hVar.m7948b().mo7255a(this.f11167g, fVar);
                if (Log.isLoggable("SourceGenerator", 2)) {
                    Log.v("SourceGenerator", "Finished encoding source to cache, key: " + this.f11167g + ", data: " + obj + ", encoder: " + e + ", duration: " + LogTime.m9262a(elapsedRealtimeNanos));
                }
                this.f11166f.f14224c.mo101b();
                this.f11164d = new DataCacheGenerator(Collections.singletonList(this.f11166f.f14222a), this.f11161a, this);
            } catch (Throwable th) {
                this.f11166f.f14224c.mo101b();
                throw th;
            }
        }
        DataCacheGenerator dVar = this.f11164d;
        if (dVar != null && dVar.mo7890e()) {
            return true;
        }
        this.f11164d = null;
        this.f11166f = null;
        boolean z = false;
        while (!z) {
            if (!(this.f11163c < this.f11161a.m7947c().size())) {
                break;
            }
            List<ModelLoader.C3364a<?>> c = this.f11161a.m7947c();
            int i2 = this.f11163c;
            this.f11163c = i2 + 1;
            this.f11166f = c.get(i2);
            if (this.f11166f != null && (this.f11161a.f11197p.mo7923c(this.f11166f.f14224c.getDataSource()) || this.f11161a.m7943g(this.f11166f.f14224c.mo102a()))) {
                this.f11166f.f14224c.mo100e(this.f11161a.f11196o, new SourceGenerator(this, this.f11166f));
                z = true;
            }
        }
        return z;
    }

    @Override // tencent.p305j2.DataFetcherGenerator.AbstractC2538a
    /* renamed from: f */
    public void mo7940f(Key mVar, Object obj, DataFetcher<?> dVar, DataSource aVar, Key mVar2) {
        this.f11162b.mo7940f(mVar, obj, dVar, this.f11166f.f14224c.getDataSource(), mVar);
    }
}
