package p063c.p120j.p121a.p122a.p153m2;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.AbstractC4609k;
import java.io.EOFException;
import java.util.List;
import java.util.Map;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1941j;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1952k;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1986l;
import p063c.p120j.p121a.p122a.p131i2.AbstractC2062o;
import p063c.p120j.p121a.p122a.p131i2.C1911g;
import p063c.p120j.p121a.p122a.p131i2.C2083x;
import p063c.p120j.p121a.p122a.p131i2.p137j0.C1947f;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.m2.m */
/* loaded from: classes.dex */
final class C2267m implements AbstractC2252i0 {

    /* renamed from: a */
    private final AbstractC2062o f9577a;

    /* renamed from: b */
    private AbstractC1941j f9578b;

    /* renamed from: c */
    private AbstractC1952k f9579c;

    public C2267m(AbstractC2062o abstractC2062o) {
        this.f9577a = abstractC2062o;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x003f, code lost:
        if (r6.getPosition() != r11) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0065, code lost:
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0062, code lost:
        if (r6.getPosition() != r11) goto L28;
     */
    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2252i0
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo19357a(AbstractC4609k abstractC4609k, Uri uri, Map<String, List<String>> map, long j, long j2, AbstractC1986l abstractC1986l) {
        C1911g c1911g = new C1911g(abstractC4609k, j, j2);
        this.f9579c = c1911g;
        if (this.f9578b != null) {
            return;
        }
        AbstractC1941j[] mo19955b = this.f9577a.mo19955b(uri, map);
        boolean z = false;
        if (mo19955b.length == 1) {
            this.f9578b = mo19955b[0];
        } else {
            int length = mo19955b.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                AbstractC1941j abstractC1941j = mo19955b[i];
                try {
                } catch (EOFException unused) {
                    if (this.f9578b == null) {
                    }
                } catch (Throwable th) {
                    if (this.f9578b != null || c1911g.getPosition() == j) {
                        z = true;
                    }
                    C2469f.m18566f(z);
                    c1911g.mo19899k();
                    throw th;
                }
                if (abstractC1941j.mo12768e(c1911g)) {
                    this.f9578b = abstractC1941j;
                    C2469f.m18566f(true);
                    c1911g.mo19899k();
                    break;
                }
                if (this.f9578b == null) {
                }
                boolean z2 = true;
                C2469f.m18566f(z2);
                c1911g.mo19899k();
                i++;
            }
            if (this.f9578b == null) {
                String m18442K = C2500p0.m18442K(mo19955b);
                StringBuilder sb = new StringBuilder(String.valueOf(m18442K).length() + 58);
                sb.append("None of the available extractors (");
                sb.append(m18442K);
                sb.append(") could read the stream.");
                throw new C2292t0(sb.toString(), (Uri) C2469f.m18567e(uri));
            }
        }
        this.f9578b.mo12771b(abstractC1986l);
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2252i0
    /* renamed from: b */
    public int mo19356b(C2083x c2083x) {
        return ((AbstractC1941j) C2469f.m18567e(this.f9578b)).mo12767g((AbstractC1952k) C2469f.m18567e(this.f9579c), c2083x);
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2252i0
    /* renamed from: c */
    public void mo19355c(long j, long j2) {
        ((AbstractC1941j) C2469f.m18567e(this.f9578b)).mo12770c(j, j2);
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2252i0
    /* renamed from: d */
    public long mo19354d() {
        AbstractC1952k abstractC1952k = this.f9579c;
        if (abstractC1952k != null) {
            return abstractC1952k.getPosition();
        }
        return -1L;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2252i0
    /* renamed from: e */
    public void mo19353e() {
        AbstractC1941j abstractC1941j = this.f9578b;
        if (abstractC1941j instanceof C1947f) {
            ((C1947f) abstractC1941j).m20374h();
        }
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2252i0
    public void release() {
        AbstractC1941j abstractC1941j = this.f9578b;
        if (abstractC1941j != null) {
            abstractC1941j.release();
            this.f9578b = null;
        }
        this.f9579c = null;
    }
}
