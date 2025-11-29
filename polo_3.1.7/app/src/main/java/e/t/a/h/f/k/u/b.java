package e.t.a.h.f.k.u;

import android.util.SparseArray;
import android.util.SparseBooleanArray;

/* compiled from: NavigatorHelper.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public SparseBooleanArray f13605a = new SparseBooleanArray();

    /* renamed from: b  reason: collision with root package name */
    public SparseArray<Float> f13606b = new SparseArray<>();

    /* renamed from: c  reason: collision with root package name */
    public int f13607c;

    /* renamed from: d  reason: collision with root package name */
    public int f13608d;

    /* renamed from: e  reason: collision with root package name */
    public int f13609e;

    /* renamed from: f  reason: collision with root package name */
    public float f13610f;

    /* renamed from: g  reason: collision with root package name */
    public int f13611g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f13612h;

    /* renamed from: i  reason: collision with root package name */
    public a f13613i;

    /* compiled from: NavigatorHelper.java */
    /* loaded from: classes2.dex */
    public interface a {
        void a(int i2, int i3);

        void a(int i2, int i3, float f2, boolean z);

        void b(int i2, int i3);

        void b(int i2, int i3, float f2, boolean z);
    }

    public void a(int i2, float f2, int i3) {
        boolean z;
        float f3 = i2 + f2;
        boolean z2 = this.f13610f <= f3;
        if (this.f13611g == 0) {
            for (int i4 = 0; i4 < this.f13607c; i4++) {
                if (i4 != this.f13608d) {
                    if (!this.f13605a.get(i4)) {
                        a(i4);
                    }
                    if (this.f13606b.get(i4, Float.valueOf(0.0f)).floatValue() != 1.0f) {
                        b(i4, 1.0f, false, true);
                    }
                }
            }
            a(this.f13608d, 1.0f, false, true);
            b(this.f13608d);
        } else if (f3 != this.f13610f) {
            int i5 = i2 + 1;
            if (f2 != 0.0f || !z2) {
                z = true;
            } else {
                i5 = i2 - 1;
                z = false;
            }
            for (int i6 = 0; i6 < this.f13607c; i6++) {
                if (!(i6 == i2 || i6 == i5 || this.f13606b.get(i6, Float.valueOf(0.0f)).floatValue() == 1.0f)) {
                    b(i6, 1.0f, z2, true);
                }
            }
            if (!z) {
                float f4 = 1.0f - f2;
                b(i5, f4, true, false);
                a(i2, f4, true, false);
            } else if (z2) {
                b(i2, f2, true, false);
                a(i5, f2, true, false);
            } else {
                float f5 = 1.0f - f2;
                b(i5, f5, false, false);
                a(i2, f5, false, false);
            }
        } else {
            return;
        }
        this.f13610f = f3;
    }

    public final void b(int i2, float f2, boolean z, boolean z2) {
        if (!(this.f13612h || i2 == this.f13609e || this.f13611g == 1)) {
            int i3 = this.f13608d;
            if ((!(i2 == i3 - 1 || i2 == i3 + 1) || this.f13606b.get(i2, Float.valueOf(0.0f)).floatValue() == 1.0f) && !z2) {
                return;
            }
        }
        a aVar = this.f13613i;
        if (aVar != null) {
            aVar.b(i2, this.f13607c, f2, z);
        }
        this.f13606b.put(i2, Float.valueOf(f2));
    }

    public void c(int i2) {
        this.f13611g = i2;
    }

    public void d(int i2) {
        this.f13609e = this.f13608d;
        this.f13608d = i2;
        b(this.f13608d);
        for (int i3 = 0; i3 < this.f13607c; i3++) {
            if (i3 != this.f13608d && !this.f13605a.get(i3)) {
                a(i3);
            }
        }
    }

    public void e(int i2) {
        this.f13607c = i2;
        this.f13605a.clear();
        this.f13606b.clear();
    }

    public void setNavigatorScrollListener(a aVar) {
        this.f13613i = aVar;
    }

    public int c() {
        return this.f13607c;
    }

    public final void b(int i2) {
        a aVar = this.f13613i;
        if (aVar != null) {
            aVar.b(i2, this.f13607c);
        }
        this.f13605a.put(i2, false);
    }

    public int b() {
        return this.f13611g;
    }

    public final void a(int i2, float f2, boolean z, boolean z2) {
        if (this.f13612h || i2 == this.f13608d || this.f13611g == 1 || z2) {
            a aVar = this.f13613i;
            if (aVar != null) {
                aVar.a(i2, this.f13607c, f2, z);
            }
            this.f13606b.put(i2, Float.valueOf(1.0f - f2));
        }
    }

    public final void a(int i2) {
        a aVar = this.f13613i;
        if (aVar != null) {
            aVar.a(i2, this.f13607c);
        }
        this.f13605a.put(i2, true);
    }

    public void a(boolean z) {
        this.f13612h = z;
    }

    public int a() {
        return this.f13608d;
    }
}
