package android.support.constraint.solver.widgets;

public class Rectangle {
    public int height;
    public int width;

    /* renamed from: x */
    public int f33x;

    /* renamed from: y */
    public int f34y;

    public void setBounds(int i, int i2, int i3, int i4) {
        this.f33x = i;
        this.f34y = i2;
        this.width = i3;
        this.height = i4;
    }

    /* access modifiers changed from: package-private */
    public void grow(int i, int i2) {
        this.f33x -= i;
        this.f34y -= i2;
        this.width += i * 2;
        this.height += i2 * 2;
    }

    /* access modifiers changed from: package-private */
    public boolean intersects(Rectangle rectangle) {
        int i;
        int i2;
        int i3 = this.f33x;
        int i4 = rectangle.f33x;
        return i3 >= i4 && i3 < i4 + rectangle.width && (i = this.f34y) >= (i2 = rectangle.f34y) && i < i2 + rectangle.height;
    }

    public boolean contains(int i, int i2) {
        int i3;
        int i4 = this.f33x;
        return i >= i4 && i < i4 + this.width && i2 >= (i3 = this.f34y) && i2 < i3 + this.height;
    }

    public int getCenterX() {
        return (this.f33x + this.width) / 2;
    }

    public int getCenterY() {
        return (this.f34y + this.height) / 2;
    }
}
