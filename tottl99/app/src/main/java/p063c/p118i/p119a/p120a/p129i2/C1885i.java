package p063c.p118i.p119a.p120a.p129i2;

import com.google.android.exoplayer2.upstream.AbstractC4514k;
import java.io.EOFException;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;

/* renamed from: c.i.a.a.i2.i */
/* loaded from: classes.dex */
public final class C1885i implements AbstractC1849b0 {

    /* renamed from: a */
    private final byte[] f8151a = new byte[4096];

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0
    /* renamed from: a */
    public int mo7622a(AbstractC4514k abstractC4514k, int i, boolean z, int i2) {
        int read = abstractC4514k.read(this.f8151a, 0, Math.min(this.f8151a.length, i));
        if (read == -1) {
            if (!z) {
                throw new EOFException();
            }
            return -1;
        }
        return read;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0
    /* renamed from: b */
    public /* synthetic */ int mo7623b(AbstractC4514k abstractC4514k, int i, boolean z) {
        return C1841a0.m8833a(this, abstractC4514k, i, z);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0
    /* renamed from: c */
    public /* synthetic */ void mo7624c(C2419b0 c2419b0, int i) {
        C1841a0.m8834b(this, c2419b0, i);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0
    /* renamed from: d */
    public void mo7625d(long j, int i, int i2, int i3, AbstractC1849b0.C1850a c1850a) {
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0
    /* renamed from: e */
    public void mo7626e(C2503v0 c2503v0) {
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0
    /* renamed from: f */
    public void mo7627f(C2419b0 c2419b0, int i, int i2) {
        c2419b0.mo8866Q(i);
    }
}
