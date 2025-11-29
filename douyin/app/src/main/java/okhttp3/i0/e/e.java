package okhttp3.i0.e;

import java.io.IOException;
import okio.c;
import okio.g;
import okio.w;

/* compiled from: FaultHidingSink.java */
/* loaded from: classes2.dex */
class e extends g {
    private boolean p0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(w wVar) {
        super(wVar);
    }

    protected void a(IOException iOException) {
    }

    @Override // okio.g, okio.w
    public void b(c cVar, long j) throws IOException {
        if (this.p0) {
            cVar.skip(j);
            return;
        }
        try {
            super.b(cVar, j);
        } catch (IOException e) {
            this.p0 = true;
            a(e);
        }
    }

    @Override // okio.g, okio.w, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.p0) {
            try {
                super.close();
            } catch (IOException e) {
                this.p0 = true;
                a(e);
            }
        }
    }

    @Override // okio.g, okio.w, java.io.Flushable
    public void flush() throws IOException {
        if (!this.p0) {
            try {
                super.flush();
            } catch (IOException e) {
                this.p0 = true;
                a(e);
            }
        }
    }
}
