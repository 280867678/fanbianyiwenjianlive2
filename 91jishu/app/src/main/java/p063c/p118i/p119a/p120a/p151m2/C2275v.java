package p063c.p118i.p119a.p120a.p151m2;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.AbstractC4539l0;
import com.google.android.exoplayer2.upstream.AbstractC4576o;
import com.google.android.exoplayer2.upstream.C4580r;
import java.util.List;
import java.util.Map;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* renamed from: c.i.a.a.m2.v */
/* loaded from: classes.dex */
final class C2275v implements AbstractC4576o {

    /* renamed from: b */
    private final AbstractC4576o f9659b;

    /* renamed from: c */
    private final int f9660c;

    /* renamed from: d */
    private final AbstractC2276a f9661d;

    /* renamed from: e */
    private final byte[] f9662e;

    /* renamed from: f */
    private int f9663f;

    /* renamed from: c.i.a.a.m2.v$a */
    /* loaded from: classes.dex */
    public interface AbstractC2276a {
        /* renamed from: b */
        void mo18247b(C2437b0 c2437b0);
    }

    public C2275v(AbstractC4576o abstractC4576o, int i, AbstractC2276a abstractC2276a) {
        C2445f.m17564a(i > 0);
        this.f9659b = abstractC4576o;
        this.f9660c = i;
        this.f9661d = abstractC2276a;
        this.f9662e = new byte[1];
        this.f9663f = i;
    }

    /* renamed from: p */
    private boolean m18248p() {
        if (this.f9659b.read(this.f9662e, 0, 1) == -1) {
            return false;
        }
        int i = (this.f9662e[0] & 255) << 4;
        if (i == 0) {
            return true;
        }
        byte[] bArr = new byte[i];
        int i2 = i;
        int i3 = 0;
        while (i2 > 0) {
            int read = this.f9659b.read(bArr, i3, i2);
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
            this.f9661d.mo18247b(new C2437b0(bArr, i));
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: a */
    public long mo7225a(C4580r c4580r) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    public void close() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: d */
    public void mo10947d(AbstractC4539l0 abstractC4539l0) {
        C2445f.m17560e(abstractC4539l0);
        this.f9659b.mo10947d(abstractC4539l0);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: j */
    public Map<String, List<String>> mo7224j() {
        return this.f9659b.mo7224j();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: n */
    public Uri mo7223n() {
        return this.f9659b.mo7223n();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4536k
    public int read(byte[] bArr, int i, int i2) {
        if (this.f9663f == 0) {
            if (!m18248p()) {
                return -1;
            }
            this.f9663f = this.f9660c;
        }
        int read = this.f9659b.read(bArr, i, Math.min(this.f9663f, i2));
        if (read != -1) {
            this.f9663f -= read;
        }
        return read;
    }
}
