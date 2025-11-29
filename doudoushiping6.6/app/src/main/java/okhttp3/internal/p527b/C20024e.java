package okhttp3.internal.p527b;

import java.io.IOException;
import okio.AbstractC20180g;
import okio.AbstractC20203v;
import okio.C20173c;

/* renamed from: okhttp3.internal.b.e */
/* loaded from: classes.dex */
class C20024e extends AbstractC20180g {

    /* renamed from: a */
    private boolean f61673a;

    /* renamed from: a */
    protected void mo8346a(IOException iOException) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C20024e(AbstractC20203v vVar) {
        super(vVar);
    }

    @Override // okio.AbstractC20180g, okio.AbstractC20203v
    public void write(C20173c cVar, long j) throws IOException {
        if (this.f61673a) {
            cVar.mo7338i(j);
            return;
        }
        try {
            super.write(cVar, j);
        } catch (IOException e) {
            this.f61673a = true;
            mo8346a(e);
        }
    }

    @Override // okio.AbstractC20180g, okio.AbstractC20203v, java.io.Flushable
    public void flush() throws IOException {
        if (!this.f61673a) {
            try {
                super.flush();
            } catch (IOException e) {
                this.f61673a = true;
                mo8346a(e);
            }
        }
    }

    @Override // okio.AbstractC20180g, okio.AbstractC20203v, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f61673a) {
            try {
                super.close();
            } catch (IOException e) {
                this.f61673a = true;
                mo8346a(e);
            }
        }
    }
}
