package androidx.appcompat.widget;

/* compiled from: RtlSpacingHelper.java */
/* loaded from: classes.dex */
class x {
    public static final int i = Integer.MIN_VALUE;

    /* renamed from: a  reason: collision with root package name */
    private int f300a = 0;

    /* renamed from: b  reason: collision with root package name */
    private int f301b = 0;

    /* renamed from: c  reason: collision with root package name */
    private int f302c = Integer.MIN_VALUE;

    /* renamed from: d  reason: collision with root package name */
    private int f303d = Integer.MIN_VALUE;
    private int e = 0;
    private int f = 0;
    private boolean g = false;
    private boolean h = false;

    public int a() {
        return this.g ? this.f300a : this.f301b;
    }

    public int b() {
        return this.f300a;
    }

    public int c() {
        return this.f301b;
    }

    public int d() {
        return this.g ? this.f301b : this.f300a;
    }

    public void a(int i2, int i3) {
        this.h = false;
        if (i2 != Integer.MIN_VALUE) {
            this.e = i2;
            this.f300a = i2;
        }
        if (i3 != Integer.MIN_VALUE) {
            this.f = i3;
            this.f301b = i3;
        }
    }

    public void b(int i2, int i3) {
        this.f302c = i2;
        this.f303d = i3;
        this.h = true;
        if (this.g) {
            if (i3 != Integer.MIN_VALUE) {
                this.f300a = i3;
            }
            if (i2 != Integer.MIN_VALUE) {
                this.f301b = i2;
                return;
            }
            return;
        }
        if (i2 != Integer.MIN_VALUE) {
            this.f300a = i2;
        }
        if (i3 != Integer.MIN_VALUE) {
            this.f301b = i3;
        }
    }

    public void a(boolean z) {
        if (z != this.g) {
            this.g = z;
            if (!this.h) {
                this.f300a = this.e;
                this.f301b = this.f;
            } else if (z) {
                int i2 = this.f303d;
                if (i2 == Integer.MIN_VALUE) {
                    i2 = this.e;
                }
                this.f300a = i2;
                int i3 = this.f302c;
                if (i3 == Integer.MIN_VALUE) {
                    i3 = this.f;
                }
                this.f301b = i3;
            } else {
                int i4 = this.f302c;
                if (i4 == Integer.MIN_VALUE) {
                    i4 = this.e;
                }
                this.f300a = i4;
                int i5 = this.f303d;
                if (i5 == Integer.MIN_VALUE) {
                    i5 = this.f;
                }
                this.f301b = i5;
            }
        }
    }
}
