package g.k0.f;

import h.c;
import h.h;
import h.x;
import java.io.IOException;

/* compiled from: FaultHidingSink.java */
/* loaded from: classes.dex */
class e extends h {

    /* renamed from: b  reason: collision with root package name */
    private boolean f11946b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(x xVar) {
        super(xVar);
    }

    protected void a(IOException iOException) {
    }

    @Override // h.h, h.x
    public void b(c cVar, long j2) throws IOException {
        if (this.f11946b) {
            cVar.skip(j2);
            return;
        }
        try {
            super.b(cVar, j2);
        } catch (IOException e2) {
            this.f11946b = true;
            a(e2);
        }
    }

    @Override // h.h, h.x, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f11946b) {
            try {
                super.close();
            } catch (IOException e2) {
                this.f11946b = true;
                a(e2);
            }
        }
    }

    @Override // h.h, h.x, java.io.Flushable
    public void flush() throws IOException {
        if (!this.f11946b) {
            try {
                super.flush();
            } catch (IOException e2) {
                this.f11946b = true;
                a(e2);
            }
        }
    }
}
