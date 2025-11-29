package p063c.p118i.p119a.p120a.p151m2;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.AbstractC4514k;
import java.io.EOFException;
import java.util.List;
import java.util.Map;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1899j;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1910k;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1944l;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2020o;
import p063c.p118i.p119a.p120a.p129i2.C1869g;
import p063c.p118i.p119a.p120a.p129i2.C2041x;
import p063c.p118i.p119a.p120a.p129i2.p135j0.C1905f;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.m2.m */
/* loaded from: classes.dex */
final class C2225m implements AbstractC2210i0 {

    /* renamed from: a */
    private final AbstractC2020o f9543a;

    /* renamed from: b */
    private AbstractC1899j f9544b;

    /* renamed from: c */
    private AbstractC1910k f9545c;

    public C2225m(AbstractC2020o abstractC2020o) {
        this.f9543a = abstractC2020o;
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
    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2210i0
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo8343a(AbstractC4514k abstractC4514k, Uri uri, Map<String, List<String>> map, long j, long j2, AbstractC1944l abstractC1944l) {
        C1869g c1869g = new C1869g(abstractC4514k, j, j2);
        this.f9545c = c1869g;
        if (this.f9544b != null) {
            return;
        }
        AbstractC1899j[] mo7605b = this.f9543a.mo7605b(uri, map);
        boolean z = false;
        if (mo7605b.length == 1) {
            this.f9544b = mo7605b[0];
        } else {
            int length = mo7605b.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                AbstractC1899j abstractC1899j = mo7605b[i];
                try {
                } catch (EOFException unused) {
                    if (this.f9544b == null) {
                    }
                } catch (Throwable th) {
                    if (this.f9544b != null || c1869g.getPosition() == j) {
                        z = true;
                    }
                    C2427f.m11767f(z);
                    c1869g.mo7650k();
                    throw th;
                }
                if (abstractC1899j.mo7638e(c1869g)) {
                    this.f9544b = abstractC1899j;
                    C2427f.m11767f(true);
                    c1869g.mo7650k();
                    break;
                }
                if (this.f9544b == null) {
                }
                boolean z2 = true;
                C2427f.m11767f(z2);
                c1869g.mo7650k();
                i++;
            }
            if (this.f9544b == null) {
                String m11914K = C2458p0.m11914K(mo7605b);
                StringBuilder sb = new StringBuilder(String.valueOf(m11914K).length() + 58);
                sb.append("None of the available extractors (");
                sb.append(m11914K);
                sb.append(") could read the stream.");
                throw new C2250t0(sb.toString(), (Uri) C2427f.m11766e(uri));
            }
        }
        this.f9544b.mo7636b(abstractC1944l);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2210i0
    /* renamed from: b */
    public int mo8344b(C2041x c2041x) {
        return ((AbstractC1899j) C2427f.m11766e(this.f9544b)).mo7639g((AbstractC1910k) C2427f.m11766e(this.f9545c), c2041x);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2210i0
    /* renamed from: c */
    public void mo8345c(long j, long j2) {
        ((AbstractC1899j) C2427f.m11766e(this.f9544b)).mo7637c(j, j2);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2210i0
    /* renamed from: d */
    public long mo8346d() {
        AbstractC1910k abstractC1910k = this.f9545c;
        if (abstractC1910k != null) {
            return abstractC1910k.getPosition();
        }
        return -1L;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2210i0
    /* renamed from: e */
    public void mo8347e() {
        AbstractC1899j abstractC1899j = this.f9544b;
        if (abstractC1899j instanceof C1905f) {
            ((C1905f) abstractC1899j).mo7704h();
        }
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2210i0
    public void release() {
        AbstractC1899j abstractC1899j = this.f9544b;
        if (abstractC1899j != null) {
            abstractC1899j.release();
            this.f9544b = null;
        }
        this.f9545c = null;
    }
}
