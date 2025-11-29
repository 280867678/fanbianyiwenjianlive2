package p063c.p118i.p119a.p120a.p151m2;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.AbstractC4536k;
import java.io.EOFException;
import java.util.List;
import java.util.Map;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1917j;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1928k;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1962l;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2038o;
import p063c.p118i.p119a.p120a.p129i2.C1887g;
import p063c.p118i.p119a.p120a.p129i2.C2059x;
import p063c.p118i.p119a.p120a.p129i2.p135j0.C1923f;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.m2.m */
/* loaded from: classes.dex */
final class C2243m implements AbstractC2228i0 {

    /* renamed from: a */
    private final AbstractC2038o f9549a;

    /* renamed from: b */
    private AbstractC1917j f9550b;

    /* renamed from: c */
    private AbstractC1928k f9551c;

    public C2243m(AbstractC2038o abstractC2038o) {
        this.f9549a = abstractC2038o;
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
    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2228i0
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo18350a(AbstractC4536k abstractC4536k, Uri uri, Map<String, List<String>> map, long j, long j2, AbstractC1962l abstractC1962l) {
        C1887g c1887g = new C1887g(abstractC4536k, j, j2);
        this.f9551c = c1887g;
        if (this.f9550b != null) {
            return;
        }
        AbstractC1917j[] mo18948b = this.f9549a.mo18948b(uri, map);
        boolean z = false;
        if (mo18948b.length == 1) {
            this.f9550b = mo18948b[0];
        } else {
            int length = mo18948b.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                AbstractC1917j abstractC1917j = mo18948b[i];
                try {
                } catch (EOFException unused) {
                    if (this.f9550b == null) {
                    }
                } catch (Throwable th) {
                    if (this.f9550b != null || c1887g.getPosition() == j) {
                        z = true;
                    }
                    C2445f.m17559f(z);
                    c1887g.mo18892k();
                    throw th;
                }
                if (abstractC1917j.mo11858e(c1887g)) {
                    this.f9550b = abstractC1917j;
                    C2445f.m17559f(true);
                    c1887g.mo18892k();
                    break;
                }
                if (this.f9550b == null) {
                }
                boolean z2 = true;
                C2445f.m17559f(z2);
                c1887g.mo18892k();
                i++;
            }
            if (this.f9550b == null) {
                String m17435K = C2476p0.m17435K(mo18948b);
                StringBuilder sb = new StringBuilder(String.valueOf(m17435K).length() + 58);
                sb.append("None of the available extractors (");
                sb.append(m17435K);
                sb.append(") could read the stream.");
                throw new C2268t0(sb.toString(), (Uri) C2445f.m17560e(uri));
            }
        }
        this.f9550b.mo11861b(abstractC1962l);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2228i0
    /* renamed from: b */
    public int mo18349b(C2059x c2059x) {
        return ((AbstractC1917j) C2445f.m17560e(this.f9550b)).mo11857g((AbstractC1928k) C2445f.m17560e(this.f9551c), c2059x);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2228i0
    /* renamed from: c */
    public void mo18348c(long j, long j2) {
        ((AbstractC1917j) C2445f.m17560e(this.f9550b)).mo11860c(j, j2);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2228i0
    /* renamed from: d */
    public long mo18347d() {
        AbstractC1928k abstractC1928k = this.f9551c;
        if (abstractC1928k != null) {
            return abstractC1928k.getPosition();
        }
        return -1L;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2228i0
    /* renamed from: e */
    public void mo18346e() {
        AbstractC1917j abstractC1917j = this.f9550b;
        if (abstractC1917j instanceof C1923f) {
            ((C1923f) abstractC1917j).m19367h();
        }
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2228i0
    public void release() {
        AbstractC1917j abstractC1917j = this.f9550b;
        if (abstractC1917j != null) {
            abstractC1917j.release();
            this.f9550b = null;
        }
        this.f9551c = null;
    }
}
