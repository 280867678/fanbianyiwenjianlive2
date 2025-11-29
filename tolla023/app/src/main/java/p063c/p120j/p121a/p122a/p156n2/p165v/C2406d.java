package p063c.p120j.p121a.p122a.p156n2.p165v;

import java.util.ArrayList;
import java.util.Collections;
import p063c.p120j.p121a.p122a.p156n2.AbstractC2341d;
import p063c.p120j.p121a.p122a.p156n2.AbstractC2343f;
import p063c.p120j.p121a.p122a.p156n2.C2338c;
import p063c.p120j.p121a.p122a.p156n2.C2345h;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.n2.v.d */
/* loaded from: classes.dex */
public final class C2406d extends AbstractC2341d {

    /* renamed from: o */
    private final C2461b0 f10173o = new C2461b0();

    public C2406d() {
        super("Mp4WebvttDecoder");
    }

    /* renamed from: B */
    private static C2338c m18868B(C2461b0 c2461b0, int i) {
        CharSequence charSequence = null;
        C2338c.C2340b c2340b = null;
        while (i > 0) {
            if (i < 8) {
                throw new C2345h("Incomplete vtt cue box header found.");
            }
            int m18601n = c2461b0.m18601n();
            int m18601n2 = c2461b0.m18601n();
            int i2 = m18601n - 8;
            String m18454E = C2500p0.m18454E(c2461b0.m18611d(), c2461b0.m18610e(), i2);
            c2461b0.m18615Q(i2);
            i = (i - 8) - i2;
            if (m18601n2 == 1937011815) {
                c2340b = C2410h.m18827o(m18454E);
            } else if (m18601n2 == 1885436268) {
                charSequence = C2410h.m18825q(null, m18454E.trim(), Collections.emptyList());
            }
        }
        if (charSequence == null) {
            charSequence = "";
        }
        return c2340b != null ? c2340b.m19136m(charSequence).m19148a() : C2410h.m18830l(charSequence);
    }

    @Override // p063c.p120j.p121a.p122a.p156n2.AbstractC2341d
    /* renamed from: y */
    protected AbstractC2343f mo18802y(byte[] bArr, int i, boolean z) {
        this.f10173o.m18618N(bArr, i);
        ArrayList arrayList = new ArrayList();
        while (this.f10173o.m18614a() > 0) {
            if (this.f10173o.m18614a() < 8) {
                throw new C2345h("Incomplete Mp4Webvtt Top Level box header found.");
            }
            int m18601n = this.f10173o.m18601n();
            if (this.f10173o.m18601n() == 1987343459) {
                arrayList.add(m18868B(this.f10173o, m18601n - 8));
            } else {
                this.f10173o.m18615Q(m18601n - 8);
            }
        }
        return new C2407e(arrayList);
    }
}
