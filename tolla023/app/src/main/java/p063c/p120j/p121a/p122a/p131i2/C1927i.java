package p063c.p120j.p121a.p122a.p131i2;

import com.google.android.exoplayer2.upstream.AbstractC4609k;
import java.io.EOFException;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;

/* renamed from: c.j.a.a.i2.i */
/* loaded from: classes.dex */
public final class C1927i implements AbstractC1891b0 {

    /* renamed from: a */
    private final byte[] f8185a = new byte[4096];

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0
    /* renamed from: a */
    public int mo12793a(AbstractC4609k abstractC4609k, int i, boolean z, int i2) {
        int read = abstractC4609k.read(this.f8185a, 0, Math.min(this.f8185a.length, i));
        if (read == -1) {
            if (!z) {
                throw new EOFException();
            }
            return -1;
        }
        return read;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0
    /* renamed from: b */
    public /* synthetic */ int mo12792b(AbstractC4609k abstractC4609k, int i, boolean z) {
        return C1883a0.m20592a(this, abstractC4609k, i, z);
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0
    /* renamed from: c */
    public /* synthetic */ void mo12791c(C2461b0 c2461b0, int i) {
        C1883a0.m20591b(this, c2461b0, i);
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0
    /* renamed from: d */
    public void mo12785d(long j, int i, int i2, int i3, AbstractC1891b0.C1892a c1892a) {
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0
    /* renamed from: e */
    public void mo12790e(C2545v0 c2545v0) {
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0
    /* renamed from: f */
    public void mo12789f(C2461b0 c2461b0, int i, int i2) {
        c2461b0.m18615Q(i);
    }
}
