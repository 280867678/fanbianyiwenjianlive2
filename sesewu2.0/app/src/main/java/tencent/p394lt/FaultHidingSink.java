package tencent.p394lt;

import java.io.IOException;
import tencent.p704vt.C5969f;
import tencent.p704vt.ForwardingSink;
import tencent.p704vt.Sink;

/* renamed from: tencent.lt.f */
/* loaded from: classes.dex */
public class FaultHidingSink extends ForwardingSink {

    /* renamed from: b */
    public boolean f13607b;

    public FaultHidingSink(Sink xVar) {
        super(xVar);
    }

    /* renamed from: b */
    public void mo7087b(IOException iOException) {
        throw null;
    }

    @Override // tencent.p704vt.ForwardingSink, tencent.p704vt.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.f13607b) {
            try {
                this.f22796a.close();
            } catch (IOException e) {
                this.f13607b = true;
                mo7087b(e);
            }
        }
    }

    @Override // tencent.p704vt.ForwardingSink, tencent.p704vt.Sink, java.io.Flushable
    public void flush() {
        if (!this.f13607b) {
            try {
                this.f22796a.flush();
            } catch (IOException e) {
                this.f13607b = true;
                mo7087b(e);
            }
        }
    }

    @Override // tencent.p704vt.ForwardingSink, tencent.p704vt.Sink
    /* renamed from: i */
    public void mo2042i(C5969f fVar, long j) {
        if (this.f13607b) {
            fVar.mo2077a(j);
            return;
        }
        try {
            this.f22796a.mo2042i(fVar, j);
        } catch (IOException e) {
            this.f13607b = true;
            mo7087b(e);
        }
    }
}
