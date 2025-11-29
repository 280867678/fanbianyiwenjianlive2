package androidx.appcompat.widget;

/* renamed from: androidx.appcompat.widget.x */
/* loaded from: classes.dex */
class RtlSpacingHelper {

    /* renamed from: a */
    public static final int f1710a = Integer.MIN_VALUE;

    /* renamed from: b */
    private int f1711b = 0;

    /* renamed from: c */
    private int f1712c = 0;

    /* renamed from: d */
    private int f1713d = Integer.MIN_VALUE;

    /* renamed from: e */
    private int f1714e = Integer.MIN_VALUE;

    /* renamed from: f */
    private int f1715f = 0;

    /* renamed from: g */
    private int f1716g = 0;

    /* renamed from: h */
    private boolean f1717h = false;

    /* renamed from: i */
    private boolean f1718i = false;

    /* renamed from: a */
    public int m37433a() {
        return this.f1711b;
    }

    /* renamed from: b */
    public int m37430b() {
        return this.f1712c;
    }

    /* renamed from: c */
    public int m37428c() {
        return this.f1717h ? this.f1712c : this.f1711b;
    }

    /* renamed from: d */
    public int m37427d() {
        return this.f1717h ? this.f1711b : this.f1712c;
    }

    /* renamed from: a */
    public void m37432a(int i, int i2) {
        this.f1713d = i;
        this.f1714e = i2;
        this.f1718i = true;
        if (this.f1717h) {
            if (i2 != Integer.MIN_VALUE) {
                this.f1711b = i2;
            }
            if (i != Integer.MIN_VALUE) {
                this.f1712c = i;
                return;
            }
            return;
        }
        if (i != Integer.MIN_VALUE) {
            this.f1711b = i;
        }
        if (i2 != Integer.MIN_VALUE) {
            this.f1712c = i2;
        }
    }

    /* renamed from: b */
    public void m37429b(int i, int i2) {
        this.f1718i = false;
        if (i != Integer.MIN_VALUE) {
            this.f1715f = i;
            this.f1711b = i;
        }
        if (i2 != Integer.MIN_VALUE) {
            this.f1716g = i2;
            this.f1712c = i2;
        }
    }

    /* renamed from: a */
    public void m37431a(boolean z) {
        if (z != this.f1717h) {
            this.f1717h = z;
            if (!this.f1718i) {
                this.f1711b = this.f1715f;
                this.f1712c = this.f1716g;
            } else if (z) {
                int i = this.f1714e;
                if (i == Integer.MIN_VALUE) {
                    i = this.f1715f;
                }
                this.f1711b = i;
                int i2 = this.f1713d;
                if (i2 == Integer.MIN_VALUE) {
                    i2 = this.f1716g;
                }
                this.f1712c = i2;
            } else {
                int i3 = this.f1713d;
                if (i3 == Integer.MIN_VALUE) {
                    i3 = this.f1715f;
                }
                this.f1711b = i3;
                int i4 = this.f1714e;
                if (i4 == Integer.MIN_VALUE) {
                    i4 = this.f1716g;
                }
                this.f1712c = i4;
            }
        }
    }
}
