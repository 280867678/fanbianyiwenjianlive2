package p063c.p120j.p121a.p122a.p153m2;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.AbstractC4612l0;
import com.google.android.exoplayer2.upstream.AbstractC4649o;
import com.google.android.exoplayer2.upstream.C4653r;
import java.util.List;
import java.util.Map;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* renamed from: c.j.a.a.m2.v */
/* loaded from: classes.dex */
final class C2299v implements AbstractC4649o {

    /* renamed from: b */
    private final AbstractC4649o f9687b;

    /* renamed from: c */
    private final int f9688c;

    /* renamed from: d */
    private final AbstractC2300a f9689d;

    /* renamed from: e */
    private final byte[] f9690e;

    /* renamed from: f */
    private int f9691f;

    /* renamed from: c.j.a.a.m2.v$a */
    /* loaded from: classes.dex */
    public interface AbstractC2300a {
        /* renamed from: b */
        void mo19254b(C2461b0 c2461b0);
    }

    public C2299v(AbstractC4649o abstractC4649o, int i, AbstractC2300a abstractC2300a) {
        C2469f.m18571a(i > 0);
        this.f9687b = abstractC4649o;
        this.f9688c = i;
        this.f9689d = abstractC2300a;
        this.f9690e = new byte[1];
        this.f9691f = i;
    }

    /* renamed from: p */
    private boolean m19255p() {
        if (this.f9687b.read(this.f9690e, 0, 1) == -1) {
            return false;
        }
        int i = (this.f9690e[0] & 255) << 4;
        if (i == 0) {
            return true;
        }
        byte[] bArr = new byte[i];
        int i2 = i;
        int i3 = 0;
        while (i2 > 0) {
            int read = this.f9687b.read(bArr, i3, i2);
            if (read == -1) {
                return false;
            }
            i3 += read;
            i2 -= read;
        }
        while (i > 0 && bArr[i - 1] == 0) {
            i--;
        }
        if (i > 0) {
            this.f9689d.mo19254b(new C2461b0(bArr, i));
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: a */
    public long mo7986a(C4653r c4653r) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    public void close() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: d */
    public void mo11857d(AbstractC4612l0 abstractC4612l0) {
        C2469f.m18567e(abstractC4612l0);
        this.f9687b.mo11857d(abstractC4612l0);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: j */
    public Map<String, List<String>> mo7985j() {
        return this.f9687b.mo7985j();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: n */
    public Uri mo7984n() {
        return this.f9687b.mo7984n();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4609k
    public int read(byte[] bArr, int i, int i2) {
        if (this.f9691f == 0) {
            if (!m19255p()) {
                return -1;
            }
            this.f9691f = this.f9688c;
        }
        int read = this.f9687b.read(bArr, i, Math.min(this.f9691f, i2));
        if (read != -1) {
            this.f9691f -= read;
        }
        return read;
    }
}
