package p063c.p118i.p119a.p120a.p122c2;

import android.media.AudioAttributes;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.c2.n */
/* loaded from: classes.dex */
public final class C1696n {

    /* renamed from: a */
    public static final C1696n f7503a = new C1698b().mo7229a();

    /* renamed from: b */
    public final int f7504b;

    /* renamed from: c */
    public final int f7505c;

    /* renamed from: d */
    public final int f7506d;

    /* renamed from: e */
    public final int f7507e;

    /* renamed from: f */
    private AudioAttributes f7508f;

    /* renamed from: c.i.a.a.c2.n$b */
    /* loaded from: classes.dex */
    public static final class C1698b {

        /* renamed from: a */
        private int f7509a = 0;

        /* renamed from: b */
        private int f7510b = 0;

        /* renamed from: c */
        private int f7511c = 1;

        /* renamed from: d */
        private int f7512d = 1;

        /* renamed from: a */
        public C1696n mo7229a() {
            return new C1696n(this.f7509a, this.f7510b, this.f7511c, this.f7512d);
        }
    }

    private C1696n(int i, int i2, int i3, int i4) {
        this.f7504b = i;
        this.f7505c = i2;
        this.f7506d = i3;
        this.f7507e = i4;
    }

    /* renamed from: a */
    public AudioAttributes mo7226a() {
        if (this.f7508f == null) {
            AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(this.f7504b).setFlags(this.f7505c).setUsage(this.f7506d);
            if (C2458p0.f10466a >= 29) {
                usage.setAllowedCapturePolicy(this.f7507e);
            }
            this.f7508f = usage.build();
        }
        return this.f7508f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1696n.class != obj.getClass()) {
            return false;
        }
        C1696n c1696n = (C1696n) obj;
        return this.f7504b == c1696n.f7504b && this.f7505c == c1696n.f7505c && this.f7506d == c1696n.f7506d && this.f7507e == c1696n.f7507e;
    }

    public int hashCode() {
        return ((((((527 + this.f7504b) * 31) + this.f7505c) * 31) + this.f7506d) * 31) + this.f7507e;
    }
}
