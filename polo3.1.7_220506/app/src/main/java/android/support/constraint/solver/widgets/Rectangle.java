package android.support.constraint.solver.widgets;

/* loaded from: classes.dex */
public class Rectangle {
    public int height;
    public int width;

    /* renamed from: x */
    public int f29x;

    /* renamed from: y */
    public int f30y;

    public boolean contains(int i, int i2) {
        int i3;
        int i4 = this.f29x;
        return i >= i4 && i < i4 + this.width && i2 >= (i3 = this.f30y) && i2 < i3 + this.height;
    }

    public int getCenterX() {
        return (this.f29x + this.width) / 2;
    }

    public int getCenterY() {
        return (this.f30y + this.height) / 2;
    }

    public void grow(int i, int i2) {
        this.f29x -= i;
        this.f30y -= i2;
        this.width += i * 2;
        this.height += i2 * 2;
    }

    public boolean intersects(Rectangle rectangle) {
        int i;
        int i2;
        int i3 = this.f29x;
        int i4 = rectangle.f29x;
        return i3 >= i4 && i3 < i4 + rectangle.width && (i = this.f30y) >= (i2 = rectangle.f30y) && i < i2 + rectangle.height;
    }

    public void setBounds(int i, int i2, int i3, int i4) {
        this.f29x = i;
        this.f30y = i2;
        this.width = i3;
        this.height = i4;
    }
}
