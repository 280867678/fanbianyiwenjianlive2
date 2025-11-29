package okhttp3.internal.p347a;

import java.io.IOException;
import okio.C7593c;
import okio.ForwardingSink;
import okio.Sink;

/* renamed from: okhttp3.internal.a.e */
/* loaded from: classes2.dex */
class FaultHidingSink extends ForwardingSink {

    /* renamed from: a */
    private boolean f36723a;

    /* renamed from: a */
    protected void mo1661a(IOException iOException) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FaultHidingSink(Sink wVar) {
        super(wVar);
    }

    @Override // okio.ForwardingSink, okio.Sink
    /* renamed from: a_ */
    public void mo615a_(C7593c cVar, long j) throws IOException {
        if (this.f36723a) {
            cVar.mo645i(j);
            return;
        }
        try {
            super.mo615a_(cVar, j);
        } catch (IOException e) {
            this.f36723a = true;
            mo1661a(e);
        }
    }

    @Override // okio.ForwardingSink, okio.Sink, java.io.Flushable
    public void flush() throws IOException {
        if (!this.f36723a) {
            try {
                super.flush();
            } catch (IOException e) {
                this.f36723a = true;
                mo1661a(e);
            }
        }
    }

    @Override // okio.ForwardingSink, okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f36723a) {
            try {
                super.close();
            } catch (IOException e) {
                this.f36723a = true;
                mo1661a(e);
            }
        }
    }
}
