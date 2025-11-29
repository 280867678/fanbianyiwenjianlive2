package p063c.p118i.p195d.p207x.p208r.p209g.p210e;

import p063c.p118i.p195d.p199u.C2939a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.d.x.r.g.e.i */
/* loaded from: classes.dex */
public abstract class AbstractC3012i extends AbstractC3011h {
    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC3012i(C2939a c2939a) {
        super(c2939a);
    }

    /* renamed from: h */
    protected abstract void mo10324h(StringBuilder sb, int i);

    /* renamed from: i */
    protected abstract int mo10325i(int i);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public final void mo10329j(StringBuilder sb, int i, int i2) {
        int mo10354f = mo10330b().mo10354f(i, i2);
        mo10324h(sb, mo10354f);
        int mo10325i = mo10325i(mo10354f);
        int i3 = 100000;
        for (int i4 = 0; i4 < 5; i4++) {
            if (mo10325i / i3 == 0) {
                sb.append('0');
            }
            i3 /= 10;
        }
        sb.append(mo10325i);
    }
}
