package b.b.a.c.b;

import b.b.a.n;
import b.b.a.p;
import b.b.a.u;
import com.koushikdutta.async.http.filter.PrematureDataEndException;

/* loaded from: classes2.dex */
public class c extends u {
    public static final /* synthetic */ boolean h = !c.class.desiredAssertionStatus();
    public long i;
    public long j;
    public n k = new n();

    public c(long j) {
        this.i = j;
    }

    @Override // b.b.a.u, b.b.a.a.c
    public void a(p pVar, n nVar) {
        if (h || this.j < this.i) {
            nVar.a(this.k, (int) Math.min(this.i - this.j, nVar.m()));
            int m = this.k.m();
            super.a(pVar, this.k);
            this.j += m - this.k.m();
            this.k.a(nVar);
            if (this.j == this.i) {
                b(null);
                return;
            }
            return;
        }
        throw new AssertionError();
    }

    @Override // b.b.a.q
    public void b(Exception exc) {
        if (exc == null && this.j != this.i) {
            exc = new PrematureDataEndException("End of data reached before content length was read: " + this.j + "/" + this.i + " Paused: " + f());
        }
        super.b(exc);
    }
}
