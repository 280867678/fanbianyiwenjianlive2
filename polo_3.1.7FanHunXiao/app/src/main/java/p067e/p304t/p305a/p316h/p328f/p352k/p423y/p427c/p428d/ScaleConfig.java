package p067e.p304t.p305a.p316h.p328f.p352k.p423y.p427c.p428d;

import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import com.slzhibo.library.p018ui.view.widget.pop.util.animation.Direction;

/* renamed from: e.t.a.h.f.k.y.c.d.d */
/* loaded from: classes2.dex */
public class ScaleConfig extends BaseAnimationConfig<ScaleConfig> {

    /* renamed from: t */
    public static final ScaleConfig f20013t = new C5961e(true, true);

    /* renamed from: n */
    public float f20014n = 0.0f;

    /* renamed from: o */
    public float f20015o = 0.0f;

    /* renamed from: p */
    public float f20016p = 1.0f;

    /* renamed from: q */
    public float f20017q = 1.0f;

    /* renamed from: r */
    public boolean f20018r;

    /* renamed from: s */
    public boolean f20019s;

    /* compiled from: ScaleConfig.java */
    /* renamed from: e.t.a.h.f.k.y.c.d.d$a */
    /* loaded from: classes2.dex */
    public static class C5957a extends ScaleConfig {
        public C5957a(boolean z, boolean z2) {
            super(z, z2);
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p423y.p427c.p428d.ScaleConfig, p067e.p304t.p305a.p316h.p328f.p352k.p423y.p427c.p428d.BaseAnimationConfig
        /* renamed from: e */
        public void mo1649e() {
            ScaleConfig.super.mo1649e();
            m1653a(Direction.LEFT);
            m1651b(Direction.RIGHT);
        }
    }

    /* compiled from: ScaleConfig.java */
    /* renamed from: e.t.a.h.f.k.y.c.d.d$b */
    /* loaded from: classes2.dex */
    public static class C5958b extends ScaleConfig {
        public C5958b(boolean z, boolean z2) {
            super(z, z2);
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p423y.p427c.p428d.ScaleConfig, p067e.p304t.p305a.p316h.p328f.p352k.p423y.p427c.p428d.BaseAnimationConfig
        /* renamed from: e */
        public void mo1649e() {
            ScaleConfig.super.mo1649e();
            m1653a(Direction.RIGHT);
            m1651b(Direction.LEFT);
        }
    }

    /* compiled from: ScaleConfig.java */
    /* renamed from: e.t.a.h.f.k.y.c.d.d$c */
    /* loaded from: classes2.dex */
    public static class C5959c extends ScaleConfig {
        public C5959c(boolean z, boolean z2) {
            super(z, z2);
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p423y.p427c.p428d.ScaleConfig, p067e.p304t.p305a.p316h.p328f.p352k.p423y.p427c.p428d.BaseAnimationConfig
        /* renamed from: e */
        public void mo1649e() {
            ScaleConfig.super.mo1649e();
            m1653a(Direction.TOP);
            m1651b(Direction.BOTTOM);
        }
    }

    /* compiled from: ScaleConfig.java */
    /* renamed from: e.t.a.h.f.k.y.c.d.d$d */
    /* loaded from: classes2.dex */
    public static class C5960d extends ScaleConfig {
        public C5960d(boolean z, boolean z2) {
            super(z, z2);
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p423y.p427c.p428d.ScaleConfig, p067e.p304t.p305a.p316h.p328f.p352k.p423y.p427c.p428d.BaseAnimationConfig
        /* renamed from: e */
        public void mo1649e() {
            ScaleConfig.super.mo1649e();
            m1653a(Direction.BOTTOM);
            m1651b(Direction.TOP);
        }
    }

    /* compiled from: ScaleConfig.java */
    /* renamed from: e.t.a.h.f.k.y.c.d.d$e */
    /* loaded from: classes2.dex */
    public static class C5961e extends ScaleConfig {
        public C5961e(boolean z, boolean z2) {
            super(z, z2);
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p423y.p427c.p428d.ScaleConfig, p067e.p304t.p305a.p316h.p328f.p352k.p423y.p427c.p428d.BaseAnimationConfig
        /* renamed from: e */
        public void mo1649e() {
            ScaleConfig.super.mo1649e();
            m1653a(Direction.CENTER);
            m1651b(Direction.CENTER);
        }
    }

    static {
        new C5957a(true, true);
        new C5958b(true, true);
        new C5959c(true, true);
        new C5960d(true, true);
    }

    public ScaleConfig(boolean z, boolean z2) {
        super(z, z2);
        mo1649e();
    }

    /* renamed from: a */
    public ScaleConfig m1653a(Direction... directionArr) {
        if (directionArr != null) {
            if (!this.f20018r) {
                this.f20015o = 1.0f;
                this.f20014n = 1.0f;
            }
            int i = 0;
            for (Direction direction : directionArr) {
                i |= direction.flag;
            }
            float f = 0.0f;
            if (Direction.isDirectionFlag(Direction.LEFT, i)) {
                this.f20005d = 0.0f;
                this.f20014n = this.f20018r ? this.f20014n : 0.0f;
            }
            if (Direction.isDirectionFlag(Direction.RIGHT, i)) {
                this.f20005d = 1.0f;
                this.f20014n = this.f20018r ? this.f20014n : 0.0f;
            }
            if (Direction.isDirectionFlag(Direction.CENTER_HORIZONTAL, i)) {
                this.f20005d = 0.5f;
                this.f20014n = this.f20018r ? this.f20014n : 0.0f;
            }
            if (Direction.isDirectionFlag(Direction.TOP, i)) {
                this.f20006e = 0.0f;
                this.f20015o = this.f20018r ? this.f20015o : 0.0f;
            }
            if (Direction.isDirectionFlag(Direction.BOTTOM, i)) {
                this.f20006e = 1.0f;
                this.f20015o = this.f20018r ? this.f20015o : 0.0f;
            }
            if (Direction.isDirectionFlag(Direction.CENTER_VERTICAL, i)) {
                this.f20006e = 0.5f;
                if (this.f20018r) {
                    f = this.f20015o;
                }
                this.f20015o = f;
            }
        }
        return this;
    }

    /* renamed from: b */
    public ScaleConfig m1651b(Direction... directionArr) {
        if (directionArr != null) {
            if (!this.f20019s) {
                this.f20017q = 1.0f;
                this.f20016p = 1.0f;
            }
            int i = 0;
            for (Direction direction : directionArr) {
                i |= direction.flag;
            }
            if (Direction.isDirectionFlag(Direction.LEFT, i)) {
                this.f20007f = 0.0f;
            }
            if (Direction.isDirectionFlag(Direction.RIGHT, i)) {
                this.f20007f = 1.0f;
            }
            if (Direction.isDirectionFlag(Direction.CENTER_HORIZONTAL, i)) {
                this.f20007f = 0.5f;
            }
            if (Direction.isDirectionFlag(Direction.TOP, i)) {
                this.f20008g = 0.0f;
            }
            if (Direction.isDirectionFlag(Direction.BOTTOM, i)) {
                this.f20008g = 1.0f;
            }
            if (Direction.isDirectionFlag(Direction.CENTER_VERTICAL, i)) {
                this.f20008g = 0.5f;
            }
        }
        return this;
    }

    /* renamed from: c */
    public float[] m1650c(boolean z) {
        float[] fArr = new float[6];
        fArr[0] = z ? this.f20016p : this.f20014n;
        fArr[1] = z ? this.f20014n : this.f20016p;
        fArr[2] = z ? this.f20017q : this.f20015o;
        fArr[3] = z ? this.f20015o : this.f20017q;
        fArr[4] = z ? this.f20007f : this.f20005d;
        fArr[5] = z ? this.f20008g : this.f20006e;
        return fArr;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p423y.p427c.p428d.BaseAnimationConfig
    /* renamed from: e */
    public void mo1649e() {
        this.f20014n = 0.0f;
        this.f20015o = 0.0f;
        this.f20016p = 1.0f;
        this.f20017q = 1.0f;
        this.f20018r = false;
        this.f20019s = false;
        m1660a(0.5f, 0.5f);
        m1656b(0.5f, 0.5f);
    }

    public String toString() {
        return "ScaleConfig{scaleFromX=" + this.f20014n + ", scaleFromY=" + this.f20015o + ", scaleToX=" + this.f20016p + ", scaleToY=" + this.f20017q + '}';
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p423y.p427c.p428d.BaseAnimationConfig
    /* renamed from: b */
    public Animation mo1652b(boolean z) {
        float[] c = m1650c(z);
        ScaleAnimation scaleAnimation = new ScaleAnimation(c[0], c[1], c[2], c[3], 1, c[4], 1, c[5]);
        m1659a(scaleAnimation);
        return scaleAnimation;
    }
}
