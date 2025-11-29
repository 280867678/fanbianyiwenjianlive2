package e.n.a.k;

import android.graphics.Point;

/* compiled from: GridLayoutHelper.java */
/* loaded from: classes.dex */
public class a implements b {

    /* renamed from: a  reason: collision with root package name */
    public int f11485a;

    /* renamed from: b  reason: collision with root package name */
    public int f11486b;

    /* renamed from: c  reason: collision with root package name */
    public int f11487c;

    /* renamed from: d  reason: collision with root package name */
    public int f11488d;

    public a(int i2, int i3, int i4, int i5) {
        this.f11485a = i2;
        this.f11486b = i3;
        this.f11487c = i4;
        this.f11488d = i5;
    }

    @Override // e.n.a.k.b
    public Point a(int i2) {
        Point point = new Point();
        point.x = this.f11486b;
        point.y = this.f11487c;
        return point;
    }

    @Override // e.n.a.k.b
    public Point b(int i2) {
        Point point = new Point();
        int i3 = this.f11485a;
        int i4 = this.f11486b;
        int i5 = this.f11488d;
        point.x = (i2 % i3) * (i4 + i5);
        point.y = (i2 / i3) * (this.f11487c + i5);
        return point;
    }
}
