package p063c.p118i.p119a.p120a.p122c2;

import android.media.AudioAttributes;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.c2.n */
/* loaded from: classes.dex */
public final class C1714n {

    /* renamed from: a */
    public static final C1714n f7509a = new C1716b().m20087a();

    /* renamed from: b */
    public final int f7510b;

    /* renamed from: c */
    public final int f7511c;

    /* renamed from: d */
    public final int f7512d;

    /* renamed from: e */
    public final int f7513e;

    /* renamed from: f */
    private AudioAttributes f7514f;

    /* renamed from: c.i.a.a.c2.n$b */
    /* loaded from: classes.dex */
    public static final class C1716b {

        /* renamed from: a */
        private int f7515a = 0;

        /* renamed from: b */
        private int f7516b = 0;

        /* renamed from: c */
        private int f7517c = 1;

        /* renamed from: d */
        private int f7518d = 1;

        /* renamed from: a */
        public C1714n m20087a() {
            return new C1714n(this.f7515a, this.f7516b, this.f7517c, this.f7518d);
        }
    }

    private C1714n(int i, int i2, int i3, int i4) {
        this.f7510b = i;
        this.f7511c = i2;
        this.f7512d = i3;
        this.f7513e = i4;
    }

    /* renamed from: a */
    public AudioAttributes m20088a() {
        if (this.f7514f == null) {
            AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(this.f7510b).setFlags(this.f7511c).setUsage(this.f7512d);
            if (C2476p0.f10472a >= 29) {
                usage.setAllowedCapturePolicy(this.f7513e);
            }
            this.f7514f = usage.build();
        }
        return this.f7514f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1714n.class != obj.getClass()) {
            return false;
        }
        C1714n c1714n = (C1714n) obj;
        return this.f7510b == c1714n.f7510b && this.f7511c == c1714n.f7511c && this.f7512d == c1714n.f7512d && this.f7513e == c1714n.f7513e;
    }

    public int hashCode() {
        return ((((((527 + this.f7510b) * 31) + this.f7511c) * 31) + this.f7512d) * 31) + this.f7513e;
    }
}
