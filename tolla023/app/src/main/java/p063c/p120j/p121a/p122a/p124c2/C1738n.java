package p063c.p120j.p121a.p122a.p124c2;

import android.media.AudioAttributes;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.c2.n */
/* loaded from: classes.dex */
public final class C1738n {

    /* renamed from: a */
    public static final C1738n f7537a = new C1740b().m21094a();

    /* renamed from: b */
    public final int f7538b;

    /* renamed from: c */
    public final int f7539c;

    /* renamed from: d */
    public final int f7540d;

    /* renamed from: e */
    public final int f7541e;

    /* renamed from: f */
    private AudioAttributes f7542f;

    /* renamed from: c.j.a.a.c2.n$b */
    /* loaded from: classes.dex */
    public static final class C1740b {

        /* renamed from: a */
        private int f7543a = 0;

        /* renamed from: b */
        private int f7544b = 0;

        /* renamed from: c */
        private int f7545c = 1;

        /* renamed from: d */
        private int f7546d = 1;

        /* renamed from: a */
        public C1738n m21094a() {
            return new C1738n(this.f7543a, this.f7544b, this.f7545c, this.f7546d);
        }
    }

    private C1738n(int i, int i2, int i3, int i4) {
        this.f7538b = i;
        this.f7539c = i2;
        this.f7540d = i3;
        this.f7541e = i4;
    }

    /* renamed from: a */
    public AudioAttributes m21095a() {
        if (this.f7542f == null) {
            AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(this.f7538b).setFlags(this.f7539c).setUsage(this.f7540d);
            if (C2500p0.f10500a >= 29) {
                usage.setAllowedCapturePolicy(this.f7541e);
            }
            this.f7542f = usage.build();
        }
        return this.f7542f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1738n.class != obj.getClass()) {
            return false;
        }
        C1738n c1738n = (C1738n) obj;
        return this.f7538b == c1738n.f7538b && this.f7539c == c1738n.f7539c && this.f7540d == c1738n.f7540d && this.f7541e == c1738n.f7541e;
    }

    public int hashCode() {
        return ((((((527 + this.f7538b) * 31) + this.f7539c) * 31) + this.f7540d) * 31) + this.f7541e;
    }
}
