package cd;

/* renamed from: cd.̗̖̗̗̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22722 {
    public int height;
    public int width;

    /* renamed from: x */
    public int f3441x;

    /* renamed from: y */
    public int f3442y;

    public void setBounds(int i, int i2, int i3, int i4) {
        this.f3441x = i;
        this.f3442y = i2;
        this.width = i3;
        this.height = i4;
    }

    /* renamed from: ̖̗̗  reason: not valid java name and contains not printable characters */
    void m73131(int i, int i2) {
        this.f3441x -= i;
        this.f3442y -= i2;
        this.width += i * 2;
        this.height += i2 * 2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗ */
    public boolean m69155(C22722 r4) {
        int i;
        int i2;
        int i3 = this.f3441x;
        int i4 = r4.f3441x;
        return i3 >= i4 && i3 < i4 + r4.width && (i = this.f3442y) >= (i2 = r4.f3442y) && i < i2 + r4.height;
    }

    public boolean contains(int i, int i2) {
        int i3;
        int i4 = this.f3441x;
        return i >= i4 && i < i4 + this.width && i2 >= (i3 = this.f3442y) && i2 < i3 + this.height;
    }

    /* renamed from: ̗̗̗̗̙  reason: not valid java name and contains not printable characters */
    public int m73133() {
        return (this.f3441x + this.width) / 2;
    }

    /* renamed from: ̗̗̗̖̗  reason: not valid java name and contains not printable characters */
    public int m73132() {
        return (this.f3442y + this.height) / 2;
    }
}
