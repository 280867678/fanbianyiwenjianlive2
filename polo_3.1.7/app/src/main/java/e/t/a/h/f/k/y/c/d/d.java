package e.t.a.h.f.k.y.c.d;

import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import com.slzhibo.library.ui.view.widget.pop.util.animation.Direction;

/* compiled from: ScaleConfig.java */
/* loaded from: classes2.dex */
public class d extends e.t.a.h.f.k.y.c.d.c<d> {
    public static final d t = new e(true, true);
    public float n = 0.0f;
    public float o = 0.0f;
    public float p = 1.0f;
    public float q = 1.0f;
    public boolean r;
    public boolean s;

    /* compiled from: ScaleConfig.java */
    /* loaded from: classes2.dex */
    public static class a extends d {
        public a(boolean z, boolean z2) {
            super(z, z2);
        }

        @Override // e.t.a.h.f.k.y.c.d.d, e.t.a.h.f.k.y.c.d.c
        public void e() {
            d.super.e();
            a(Direction.LEFT);
            b(Direction.RIGHT);
        }
    }

    /* compiled from: ScaleConfig.java */
    /* loaded from: classes2.dex */
    public static class b extends d {
        public b(boolean z, boolean z2) {
            super(z, z2);
        }

        @Override // e.t.a.h.f.k.y.c.d.d, e.t.a.h.f.k.y.c.d.c
        public void e() {
            d.super.e();
            a(Direction.RIGHT);
            b(Direction.LEFT);
        }
    }

    /* compiled from: ScaleConfig.java */
    /* loaded from: classes2.dex */
    public static class c extends d {
        public c(boolean z, boolean z2) {
            super(z, z2);
        }

        @Override // e.t.a.h.f.k.y.c.d.d, e.t.a.h.f.k.y.c.d.c
        public void e() {
            d.super.e();
            a(Direction.TOP);
            b(Direction.BOTTOM);
        }
    }

    /* compiled from: ScaleConfig.java */
    /* renamed from: e.t.a.h.f.k.y.c.d.d$d  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0162d extends d {
        public C0162d(boolean z, boolean z2) {
            super(z, z2);
        }

        @Override // e.t.a.h.f.k.y.c.d.d, e.t.a.h.f.k.y.c.d.c
        public void e() {
            d.super.e();
            a(Direction.BOTTOM);
            b(Direction.TOP);
        }
    }

    /* compiled from: ScaleConfig.java */
    /* loaded from: classes2.dex */
    public static class e extends d {
        public e(boolean z, boolean z2) {
            super(z, z2);
        }

        @Override // e.t.a.h.f.k.y.c.d.d, e.t.a.h.f.k.y.c.d.c
        public void e() {
            d.super.e();
            a(Direction.CENTER);
            b(Direction.CENTER);
        }
    }

    static {
        new a(true, true);
        new b(true, true);
        new c(true, true);
        new C0162d(true, true);
    }

    public d(boolean z, boolean z2) {
        super(z, z2);
        e();
    }

    public d a(Direction... directionArr) {
        if (directionArr != null) {
            if (!this.r) {
                this.o = 1.0f;
                this.n = 1.0f;
            }
            int i2 = 0;
            for (Direction direction : directionArr) {
                i2 |= direction.flag;
            }
            float f2 = 0.0f;
            if (Direction.isDirectionFlag(Direction.LEFT, i2)) {
                this.f13813d = 0.0f;
                this.n = this.r ? this.n : 0.0f;
            }
            if (Direction.isDirectionFlag(Direction.RIGHT, i2)) {
                this.f13813d = 1.0f;
                this.n = this.r ? this.n : 0.0f;
            }
            if (Direction.isDirectionFlag(Direction.CENTER_HORIZONTAL, i2)) {
                this.f13813d = 0.5f;
                this.n = this.r ? this.n : 0.0f;
            }
            if (Direction.isDirectionFlag(Direction.TOP, i2)) {
                this.f13814e = 0.0f;
                this.o = this.r ? this.o : 0.0f;
            }
            if (Direction.isDirectionFlag(Direction.BOTTOM, i2)) {
                this.f13814e = 1.0f;
                this.o = this.r ? this.o : 0.0f;
            }
            if (Direction.isDirectionFlag(Direction.CENTER_VERTICAL, i2)) {
                this.f13814e = 0.5f;
                if (this.r) {
                    f2 = this.o;
                }
                this.o = f2;
            }
        }
        return this;
    }

    public d b(Direction... directionArr) {
        if (directionArr != null) {
            if (!this.s) {
                this.q = 1.0f;
                this.p = 1.0f;
            }
            int i2 = 0;
            for (Direction direction : directionArr) {
                i2 |= direction.flag;
            }
            if (Direction.isDirectionFlag(Direction.LEFT, i2)) {
                this.f13815f = 0.0f;
            }
            if (Direction.isDirectionFlag(Direction.RIGHT, i2)) {
                this.f13815f = 1.0f;
            }
            if (Direction.isDirectionFlag(Direction.CENTER_HORIZONTAL, i2)) {
                this.f13815f = 0.5f;
            }
            if (Direction.isDirectionFlag(Direction.TOP, i2)) {
                this.f13816g = 0.0f;
            }
            if (Direction.isDirectionFlag(Direction.BOTTOM, i2)) {
                this.f13816g = 1.0f;
            }
            if (Direction.isDirectionFlag(Direction.CENTER_VERTICAL, i2)) {
                this.f13816g = 0.5f;
            }
        }
        return this;
    }

    public float[] c(boolean z) {
        float[] fArr = new float[6];
        fArr[0] = z ? this.p : this.n;
        fArr[1] = z ? this.n : this.p;
        fArr[2] = z ? this.q : this.o;
        fArr[3] = z ? this.o : this.q;
        fArr[4] = z ? this.f13815f : this.f13813d;
        fArr[5] = z ? this.f13816g : this.f13814e;
        return fArr;
    }

    @Override // e.t.a.h.f.k.y.c.d.c
    public void e() {
        this.n = 0.0f;
        this.o = 0.0f;
        this.p = 1.0f;
        this.q = 1.0f;
        this.r = false;
        this.s = false;
        a(0.5f, 0.5f);
        b(0.5f, 0.5f);
    }

    public String toString() {
        return "ScaleConfig{scaleFromX=" + this.n + ", scaleFromY=" + this.o + ", scaleToX=" + this.p + ", scaleToY=" + this.q + '}';
    }

    @Override // e.t.a.h.f.k.y.c.d.c
    public Animation b(boolean z) {
        float[] c2 = c(z);
        ScaleAnimation scaleAnimation = new ScaleAnimation(c2[0], c2[1], c2[2], c2[3], 1, c2[4], 1, c2[5]);
        a(scaleAnimation);
        return scaleAnimation;
    }
}
