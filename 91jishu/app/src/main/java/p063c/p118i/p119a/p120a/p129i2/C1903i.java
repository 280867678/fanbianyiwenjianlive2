package p063c.p118i.p119a.p120a.p129i2;

import com.google.android.exoplayer2.upstream.AbstractC4536k;
import java.io.EOFException;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;

/* renamed from: c.i.a.a.i2.i */
/* loaded from: classes.dex */
public final class C1903i implements AbstractC1867b0 {

    /* renamed from: a */
    private final byte[] f8157a = new byte[4096];

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0
    /* renamed from: a */
    public int mo11883a(AbstractC4536k abstractC4536k, int i, boolean z, int i2) {
        int read = abstractC4536k.read(this.f8157a, 0, Math.min(this.f8157a.length, i));
        if (read == -1) {
            if (!z) {
                throw new EOFException();
            }
            return -1;
        }
        return read;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0
    /* renamed from: b */
    public /* synthetic */ int mo11882b(AbstractC4536k abstractC4536k, int i, boolean z) {
        return C1859a0.m19585a(this, abstractC4536k, i, z);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0
    /* renamed from: c */
    public /* synthetic */ void mo11881c(C2437b0 c2437b0, int i) {
        C1859a0.m19584b(this, c2437b0, i);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0
    /* renamed from: d */
    public void mo11875d(long j, int i, int i2, int i3, AbstractC1867b0.C1868a c1868a) {
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0
    /* renamed from: e */
    public void mo11880e(C2521v0 c2521v0) {
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0
    /* renamed from: f */
    public void mo11879f(C2437b0 c2437b0, int i, int i2) {
        c2437b0.m17608Q(i);
    }
}
