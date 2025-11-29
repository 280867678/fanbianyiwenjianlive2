package tencent.p704vt;

import java.io.IOException;
import tencent.p583s1.outline;

/* compiled from: AsyncTimeout.java */
/* renamed from: tencent.vt.b */
/* loaded from: classes.dex */
public class C5966b implements AbstractC5977y {

    /* renamed from: a */
    public final /* synthetic */ AbstractC5977y f22781a;
    public final /* synthetic */ C5967c this$0;

    public C5966b(C5967c cVar, AbstractC5977y yVar) {
        this.this$0 = cVar;
        this.f22781a = yVar;
    }

    @Override // tencent.p704vt.AbstractC5977y
    /* renamed from: L */
    public long mo2041L(C5969f fVar, long j) {
        this.this$0.m2140i();
        try {
            try {
                long L = this.f22781a.mo2041L(fVar, j);
                this.this$0.m2139j(true);
                return L;
            } catch (IOException e) {
                C5967c cVar = this.this$0;
                if (!cVar.m2138k()) {
                    throw e;
                }
                throw cVar.mo2093l(e);
            }
        } catch (Throwable th) {
            this.this$0.m2139j(false);
            throw th;
        }
    }

    @Override // tencent.p704vt.AbstractC5977y, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.this$0.m2140i();
        try {
            try {
                this.f22781a.close();
                this.this$0.m2139j(true);
            } catch (IOException e) {
                C5967c cVar = this.this$0;
                if (cVar.m2138k()) {
                    throw cVar.mo2093l(e);
                }
            }
        } catch (Throwable th) {
            this.this$0.m2139j(false);
            throw th;
        }
    }

    @Override // tencent.p704vt.AbstractC5977y
    /* renamed from: d */
    public Timeout mo2040d() {
        return this.this$0;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("AsyncTimeout.source(");
        T.append(this.f22781a);
        T.append(")");
        return T.toString();
    }
}
