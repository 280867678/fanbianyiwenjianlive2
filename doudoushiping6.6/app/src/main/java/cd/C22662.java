package cd;

/* renamed from: cd.̖̙̙̙̙̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22662 {
    public static final int UNDEFINED = Integer.MIN_VALUE;

    /* renamed from: ̗̗̗̙̙̗̗  reason: not valid java name and contains not printable characters */
    private int f68573 = 0;

    /* renamed from: ̗̗̗̙̙̗̖  reason: not valid java name and contains not printable characters */
    private int f68572 = 0;

    /* renamed from: ̗̗̗̖̙̗̙  reason: not valid java name and contains not printable characters */
    private int f68569 = Integer.MIN_VALUE;
    private int mEnd = Integer.MIN_VALUE;

    /* renamed from: ̗̗̗̖̙̙̙  reason: not valid java name and contains not printable characters */
    private int f68570 = 0;

    /* renamed from: ̗̗̗̙̗̙̙  reason: not valid java name and contains not printable characters */
    private int f68571 = 0;

    /* renamed from: ̗̙̖̗̙̙  reason: not valid java name and contains not printable characters */
    private boolean f68574 = false;

    /* renamed from: ̗̗̗̖̖̙̙  reason: not valid java name and contains not printable characters */
    private boolean f68568 = false;

    public int getLeft() {
        return this.f68573;
    }

    public int getRight() {
        return this.f68572;
    }

    public int getStart() {
        return this.f68574 ? this.f68572 : this.f68573;
    }

    public int getEnd() {
        return this.f68574 ? this.f68573 : this.f68572;
    }

    /* renamed from: ̗̙̗̗  reason: not valid java name and contains not printable characters */
    public void m72999(int i, int i2) {
        this.f68569 = i;
        this.mEnd = i2;
        this.f68568 = true;
        if (this.f68574) {
            if (i2 != Integer.MIN_VALUE) {
                this.f68573 = i2;
            }
            if (i != Integer.MIN_VALUE) {
                this.f68572 = i;
                return;
            }
            return;
        }
        if (i != Integer.MIN_VALUE) {
            this.f68573 = i;
        }
        if (i2 != Integer.MIN_VALUE) {
            this.f68572 = i2;
        }
    }

    /* renamed from: ̗̖̖̖  reason: not valid java name and contains not printable characters */
    public void m72997(int i, int i2) {
        this.f68568 = false;
        if (i != Integer.MIN_VALUE) {
            this.f68570 = i;
            this.f68573 = i;
        }
        if (i2 != Integer.MIN_VALUE) {
            this.f68571 = i2;
            this.f68572 = i2;
        }
    }

    /* renamed from: ̗̗̖̙  reason: not valid java name and contains not printable characters */
    public void m72998(boolean z) {
        if (z != this.f68574) {
            this.f68574 = z;
            if (!this.f68568) {
                this.f68573 = this.f68570;
                this.f68572 = this.f68571;
            } else if (z) {
                int i = this.mEnd;
                if (i == Integer.MIN_VALUE) {
                    i = this.f68570;
                }
                this.f68573 = i;
                int i2 = this.f68569;
                if (i2 == Integer.MIN_VALUE) {
                    i2 = this.f68571;
                }
                this.f68572 = i2;
            } else {
                int i3 = this.f68569;
                if (i3 == Integer.MIN_VALUE) {
                    i3 = this.f68570;
                }
                this.f68573 = i3;
                int i4 = this.mEnd;
                if (i4 == Integer.MIN_VALUE) {
                    i4 = this.f68571;
                }
                this.f68572 = i4;
            }
        }
    }
}
