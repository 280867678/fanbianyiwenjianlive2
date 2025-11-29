package p007b.p012b.p013a.p016c.p018b;

import com.koushikdutta.async.http.filter.PrematureDataEndException;
import p007b.p012b.p013a.AbstractC0710p;
import p007b.p012b.p013a.C0707n;
import p007b.p012b.p013a.C0716u;

/* renamed from: b.b.a.c.b.c */
public class C0645c extends C0716u {

    /* renamed from: h */
    public static final /* synthetic */ boolean f215h = (!C0645c.class.desiredAssertionStatus());

    /* renamed from: i */
    public long f216i;

    /* renamed from: j */
    public long f217j;

    /* renamed from: k */
    public C0707n f218k = new C0707n();

    public C0645c(long j) {
        this.f216i = j;
    }

    @Override // p007b.p012b.p013a.p014a.AbstractC0606c, p007b.p012b.p013a.C0716u
    /* renamed from: a */
    public void mo11251a(AbstractC0710p pVar, C0707n nVar) {
        if (f215h || this.f217j < this.f216i) {
            nVar.mo11447a(this.f218k, (int) Math.min(this.f216i - this.f217j, (long) nVar.mo11463m()));
            int m = this.f218k.mo11463m();
            super.mo11251a(pVar, this.f218k);
            this.f217j += (long) (m - this.f218k.mo11463m());
            this.f218k.mo11446a(nVar);
            if (this.f217j == this.f216i) {
                mo11341b(null);
                return;
            }
            return;
        }
        throw new AssertionError();
    }

    @Override // p007b.p012b.p013a.AbstractC0711q
    /* renamed from: b */
    public void mo11341b(Exception exc) {
        if (exc == null && this.f217j != this.f216i) {
            exc = new PrematureDataEndException("End of data reached before content length was read: " + this.f217j + "/" + this.f216i + " Paused: " + mo11376f());
        }
        super.mo11341b(exc);
    }
}
