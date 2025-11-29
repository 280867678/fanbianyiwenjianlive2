package okhttp3.internal.p320a;

import java.io.IOException;
import okio.C6525c;
import okio.ForwardingSink;
import okio.Sink;

/* renamed from: okhttp3.internal.a.e */
/* loaded from: classes2.dex */
class FaultHidingSink extends ForwardingSink {

    /* renamed from: a */
    private boolean f33205a;

    /* renamed from: a */
    protected void mo1661a(IOException iOException) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FaultHidingSink(Sink wVar) {
        super(wVar);
    }

    @Override // okio.ForwardingSink, okio.Sink
    /* renamed from: a_ */
    public void mo615a_(C6525c cVar, long j) throws IOException {
        if (this.f33205a) {
            cVar.mo645i(j);
            return;
        }
        try {
            super.mo615a_(cVar, j);
        } catch (IOException e) {
            this.f33205a = true;
            mo1661a(e);
        }
    }

    @Override // okio.ForwardingSink, okio.Sink, java.io.Flushable
    public void flush() throws IOException {
        if (!this.f33205a) {
            try {
                super.flush();
            } catch (IOException e) {
                this.f33205a = true;
                mo1661a(e);
            }
        }
    }

    @Override // okio.ForwardingSink, okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f33205a) {
            try {
                super.close();
            } catch (IOException e) {
                this.f33205a = true;
                mo1661a(e);
            }
        }
    }
}
