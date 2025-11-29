package p063c.p118i.p119a.p120a.p151m2;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.AbstractC4517l0;
import com.google.android.exoplayer2.upstream.AbstractC4554o;
import com.google.android.exoplayer2.upstream.C4558r;
import java.util.List;
import java.util.Map;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* renamed from: c.i.a.a.m2.v */
/* loaded from: classes.dex */
final class C2257v implements AbstractC4554o {

    /* renamed from: b */
    private final AbstractC4554o f9653b;

    /* renamed from: c */
    private final int f9654c;

    /* renamed from: d */
    private final AbstractC2258a f9655d;

    /* renamed from: e */
    private final byte[] f9656e;

    /* renamed from: f */
    private int f9657f;

    /* renamed from: c.i.a.a.m2.v$a */
    /* loaded from: classes.dex */
    public interface AbstractC2258a {
        /* renamed from: b */
        void mo8368b(C2419b0 c2419b0);
    }

    public C2257v(AbstractC4554o abstractC4554o, int i, AbstractC2258a abstractC2258a) {
        C2427f.m11762a(i > 0);
        this.f9653b = abstractC4554o;
        this.f9654c = i;
        this.f9655d = abstractC2258a;
        this.f9656e = new byte[1];
        this.f9657f = i;
    }

    /* renamed from: p */
    private boolean m10850p() {
        if (this.f9653b.read(this.f9656e, 0, 1) == -1) {
            return false;
        }
        int i = (this.f9656e[0] & 255) << 4;
        if (i == 0) {
            return true;
        }
        byte[] bArr = new byte[i];
        int i2 = i;
        int i3 = 0;
        while (i2 > 0) {
            int read = this.f9653b.read(bArr, i3, i2);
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
            this.f9655d.mo8368b(new C2419b0(bArr, i));
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: a */
    public long mo7588a(C4558r c4558r) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    public void close() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: d */
    public void mo8484d(AbstractC4517l0 abstractC4517l0) {
        C2427f.m11766e(abstractC4517l0);
        this.f9653b.mo8484d(abstractC4517l0);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: j */
    public Map<String, List<String>> mo8485j() {
        return this.f9653b.mo8485j();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: n */
    public Uri mo7590n() {
        return this.f9653b.mo7590n();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4514k
    public int read(byte[] bArr, int i, int i2) {
        if (this.f9657f == 0) {
            if (!m10850p()) {
                return -1;
            }
            this.f9657f = this.f9654c;
        }
        int read = this.f9653b.read(bArr, i, Math.min(this.f9657f, i2));
        if (read != -1) {
            this.f9657f -= read;
        }
        return read;
    }
}
