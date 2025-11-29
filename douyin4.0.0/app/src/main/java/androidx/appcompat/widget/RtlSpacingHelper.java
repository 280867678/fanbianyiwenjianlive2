package androidx.appcompat.widget;

/* renamed from: androidx.appcompat.widget.x */
/* loaded from: classes.dex */
class RtlSpacingHelper {

    /* renamed from: a */
    public static final int f1703a = Integer.MIN_VALUE;

    /* renamed from: b */
    private int f1704b = 0;

    /* renamed from: c */
    private int f1705c = 0;

    /* renamed from: d */
    private int f1706d = Integer.MIN_VALUE;

    /* renamed from: e */
    private int f1707e = Integer.MIN_VALUE;

    /* renamed from: f */
    private int f1708f = 0;

    /* renamed from: g */
    private int f1709g = 0;

    /* renamed from: h */
    private boolean f1710h = false;

    /* renamed from: i */
    private boolean f1711i = false;

    /* renamed from: a */
    public int m42355a() {
        return this.f1704b;
    }

    /* renamed from: b */
    public int m42352b() {
        return this.f1705c;
    }

    /* renamed from: c */
    public int m42350c() {
        return this.f1710h ? this.f1705c : this.f1704b;
    }

    /* renamed from: d */
    public int m42349d() {
        return this.f1710h ? this.f1704b : this.f1705c;
    }

    /* renamed from: a */
    public void m42354a(int i, int i2) {
        this.f1706d = i;
        this.f1707e = i2;
        this.f1711i = true;
        if (this.f1710h) {
            if (i2 != Integer.MIN_VALUE) {
                this.f1704b = i2;
            }
            if (i != Integer.MIN_VALUE) {
                this.f1705c = i;
                return;
            }
            return;
        }
        if (i != Integer.MIN_VALUE) {
            this.f1704b = i;
        }
        if (i2 != Integer.MIN_VALUE) {
            this.f1705c = i2;
        }
    }

    /* renamed from: b */
    public void m42351b(int i, int i2) {
        this.f1711i = false;
        if (i != Integer.MIN_VALUE) {
            this.f1708f = i;
            this.f1704b = i;
        }
        if (i2 != Integer.MIN_VALUE) {
            this.f1709g = i2;
            this.f1705c = i2;
        }
    }

    /* renamed from: a */
    public void m42353a(boolean z) {
        if (z != this.f1710h) {
            this.f1710h = z;
            if (!this.f1711i) {
                this.f1704b = this.f1708f;
                this.f1705c = this.f1709g;
            } else if (z) {
                int i = this.f1707e;
                if (i == Integer.MIN_VALUE) {
                    i = this.f1708f;
                }
                this.f1704b = i;
                int i2 = this.f1706d;
                if (i2 == Integer.MIN_VALUE) {
                    i2 = this.f1709g;
                }
                this.f1705c = i2;
            } else {
                int i3 = this.f1706d;
                if (i3 == Integer.MIN_VALUE) {
                    i3 = this.f1708f;
                }
                this.f1704b = i3;
                int i4 = this.f1707e;
                if (i4 == Integer.MIN_VALUE) {
                    i4 = this.f1709g;
                }
                this.f1705c = i4;
            }
        }
    }
}
