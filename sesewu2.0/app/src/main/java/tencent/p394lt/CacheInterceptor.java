package tencent.p394lt;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import tencent.p332jt.C2782g;
import tencent.p363kt.C3002e;
import tencent.p704vt.AbstractC5977y;
import tencent.p704vt.BufferedSink;
import tencent.p704vt.BufferedSource;
import tencent.p704vt.C5969f;
import tencent.p704vt.Timeout;

/* renamed from: tencent.lt.a */
/* loaded from: classes.dex */
public class CacheInterceptor implements AbstractC5977y {

    /* renamed from: a */
    public boolean f13566a;

    /* renamed from: b */
    public final /* synthetic */ BufferedSource f13567b;

    /* renamed from: c */
    public final /* synthetic */ CacheRequest f13568c;

    /* renamed from: d */
    public final /* synthetic */ BufferedSink f13569d;

    public CacheInterceptor(C3198b bVar, BufferedSource hVar, CacheRequest cVar, BufferedSink gVar) {
        this.f13567b = hVar;
        this.f13568c = cVar;
        this.f13569d = gVar;
    }

    @Override // tencent.p704vt.AbstractC5977y
    /* renamed from: L */
    public long mo2041L(C5969f fVar, long j) {
        try {
            long L = this.f13567b.mo2041L(fVar, j);
            if (L == -1) {
                if (!this.f13566a) {
                    this.f13566a = true;
                    this.f13569d.close();
                }
                return -1L;
            }
            fVar.m2130Q(this.f13569d.mo2075c(), fVar.f22791b - L, L);
            this.f13569d.mo2089I();
            return L;
        } catch (IOException e) {
            if (!this.f13566a) {
                this.f13566a = true;
                ((C2782g.C2784b) this.f13568c).m7651a();
            }
            throw e;
        }
    }

    @Override // tencent.p704vt.AbstractC5977y, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.f13566a && !C3002e.m7297k(this, 100, TimeUnit.MILLISECONDS)) {
            this.f13566a = true;
            ((C2782g.C2784b) this.f13568c).m7651a();
        }
        this.f13567b.close();
    }

    @Override // tencent.p704vt.AbstractC5977y
    /* renamed from: d */
    public Timeout mo2040d() {
        return this.f13567b.mo2040d();
    }
}
