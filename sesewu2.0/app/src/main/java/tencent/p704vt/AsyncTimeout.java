package tencent.p704vt;

import java.io.IOException;
import tencent.p583s1.outline;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: tencent.vt.a */
/* loaded from: classes.dex */
public class AsyncTimeout implements Sink {

    /* renamed from: a */
    public final /* synthetic */ Sink f22779a;
    public final /* synthetic */ C5967c this$0;

    public AsyncTimeout(C5967c cVar, Sink xVar) {
        this.this$0 = cVar;
        this.f22779a = xVar;
    }

    @Override // tencent.p704vt.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.this$0.m2140i();
        try {
            try {
                this.f22779a.close();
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

    @Override // tencent.p704vt.Sink
    /* renamed from: d */
    public Timeout mo2043d() {
        return this.this$0;
    }

    @Override // tencent.p704vt.Sink, java.io.Flushable
    public void flush() {
        this.this$0.m2140i();
        try {
            try {
                this.f22779a.flush();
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

    @Override // tencent.p704vt.Sink
    /* renamed from: i */
    public void mo2042i(C5969f fVar, long j) {
        C5965a0.m2142b(fVar.f22791b, 0L, j);
        while (true) {
            long j2 = 0;
            if (j > 0) {
                Segment uVar = fVar.f22790a;
                while (true) {
                    if (j2 >= IjkMediaMeta.AV_CH_TOP_BACK_CENTER) {
                        break;
                    }
                    j2 += uVar.f22825c - uVar.f22824b;
                    if (j2 >= j) {
                        j2 = j;
                        break;
                    }
                    uVar = uVar.f22828f;
                }
                boolean z = false;
                this.this$0.m2140i();
                try {
                    try {
                        this.f22779a.mo2042i(fVar, j2);
                        j -= j2;
                        z = true;
                    } catch (IOException e) {
                        C5967c cVar = this.this$0;
                        if (cVar.m2138k()) {
                            throw cVar.mo2093l(e);
                        }
                        throw e;
                    }
                } finally {
                    this.this$0.m2139j(z);
                }
            } else {
                return;
            }
        }
    }

    public String toString() {
        StringBuilder T = outline.m3646T("AsyncTimeout.sink(");
        T.append(this.f22779a);
        T.append(")");
        return T.toString();
    }
}
