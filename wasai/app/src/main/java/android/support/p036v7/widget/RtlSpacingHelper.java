package android.support.p036v7.widget;

/* renamed from: android.support.v7.widget.bf */
/* loaded from: classes.dex */
class RtlSpacingHelper {

    /* renamed from: a */
    private int f4057a = 0;

    /* renamed from: b */
    private int f4058b = 0;

    /* renamed from: c */
    private int f4059c = Integer.MIN_VALUE;

    /* renamed from: d */
    private int f4060d = Integer.MIN_VALUE;

    /* renamed from: e */
    private int f4061e = 0;

    /* renamed from: f */
    private int f4062f = 0;

    /* renamed from: g */
    private boolean f4063g = false;

    /* renamed from: h */
    private boolean f4064h = false;

    /* renamed from: a */
    public int m22097a() {
        return this.f4057a;
    }

    /* renamed from: b */
    public int m22094b() {
        return this.f4058b;
    }

    /* renamed from: c */
    public int m22092c() {
        return this.f4063g ? this.f4058b : this.f4057a;
    }

    /* renamed from: d */
    public int m22091d() {
        return this.f4063g ? this.f4057a : this.f4058b;
    }

    /* renamed from: a */
    public void m22096a(int i, int i2) {
        this.f4059c = i;
        this.f4060d = i2;
        this.f4064h = true;
        if (this.f4063g) {
            if (i2 != Integer.MIN_VALUE) {
                this.f4057a = i2;
            }
            if (i != Integer.MIN_VALUE) {
                this.f4058b = i;
                return;
            }
            return;
        }
        if (i != Integer.MIN_VALUE) {
            this.f4057a = i;
        }
        if (i2 != Integer.MIN_VALUE) {
            this.f4058b = i2;
        }
    }

    /* renamed from: b */
    public void m22093b(int i, int i2) {
        this.f4064h = false;
        if (i != Integer.MIN_VALUE) {
            this.f4061e = i;
            this.f4057a = i;
        }
        if (i2 != Integer.MIN_VALUE) {
            this.f4062f = i2;
            this.f4058b = i2;
        }
    }

    /* renamed from: a */
    public void m22095a(boolean z) {
        if (z != this.f4063g) {
            this.f4063g = z;
            if (!this.f4064h) {
                this.f4057a = this.f4061e;
                this.f4058b = this.f4062f;
            } else if (z) {
                int i = this.f4060d;
                if (i == Integer.MIN_VALUE) {
                    i = this.f4061e;
                }
                this.f4057a = i;
                int i2 = this.f4059c;
                if (i2 == Integer.MIN_VALUE) {
                    i2 = this.f4062f;
                }
                this.f4058b = i2;
            } else {
                int i3 = this.f4059c;
                if (i3 == Integer.MIN_VALUE) {
                    i3 = this.f4061e;
                }
                this.f4057a = i3;
                int i4 = this.f4060d;
                if (i4 == Integer.MIN_VALUE) {
                    i4 = this.f4062f;
                }
                this.f4058b = i4;
            }
        }
    }
}
