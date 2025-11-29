package e.f.b.a;

import android.util.SparseArray;
import android.util.SparseBooleanArray;

/* compiled from: NavigatorHelper.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public SparseBooleanArray f8766a = new SparseBooleanArray();

    /* renamed from: b  reason: collision with root package name */
    public SparseArray<Float> f8767b = new SparseArray<>();

    /* renamed from: c  reason: collision with root package name */
    public int f8768c;

    /* renamed from: d  reason: collision with root package name */
    public int f8769d;

    /* renamed from: e  reason: collision with root package name */
    public int f8770e;

    /* renamed from: f  reason: collision with root package name */
    public float f8771f;

    /* renamed from: g  reason: collision with root package name */
    public int f8772g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f8773h;

    /* renamed from: i  reason: collision with root package name */
    public a f8774i;

    /* compiled from: NavigatorHelper.java */
    /* loaded from: classes.dex */
    public interface a {
        void a(int i2, int i3);

        void a(int i2, int i3, float f2, boolean z);

        void b(int i2, int i3);

        void b(int i2, int i3, float f2, boolean z);
    }

    public void a(int i2, float f2, int i3) {
        boolean z;
        float f3 = i2 + f2;
        boolean z2 = this.f8771f <= f3;
        if (this.f8772g == 0) {
            for (int i4 = 0; i4 < this.f8768c; i4++) {
                if (i4 != this.f8769d) {
                    if (!this.f8766a.get(i4)) {
                        a(i4);
                    }
                    if (this.f8767b.get(i4, Float.valueOf(0.0f)).floatValue() != 1.0f) {
                        b(i4, 1.0f, false, true);
                    }
                }
            }
            a(this.f8769d, 1.0f, false, true);
            b(this.f8769d);
        } else if (f3 != this.f8771f) {
            int i5 = i2 + 1;
            if (f2 != 0.0f || !z2) {
                z = true;
            } else {
                i5 = i2 - 1;
                z = false;
            }
            for (int i6 = 0; i6 < this.f8768c; i6++) {
                if (!(i6 == i2 || i6 == i5 || this.f8767b.get(i6, Float.valueOf(0.0f)).floatValue() == 1.0f)) {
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
        this.f8771f = f3;
    }

    public final void b(int i2, float f2, boolean z, boolean z2) {
        if (!(this.f8773h || i2 == this.f8770e || this.f8772g == 1)) {
            int i3 = this.f8769d;
            if ((!(i2 == i3 - 1 || i2 == i3 + 1) || this.f8767b.get(i2, Float.valueOf(0.0f)).floatValue() == 1.0f) && !z2) {
                return;
            }
        }
        a aVar = this.f8774i;
        if (aVar != null) {
            aVar.b(i2, this.f8768c, f2, z);
        }
        this.f8767b.put(i2, Float.valueOf(f2));
    }

    public void c(int i2) {
        this.f8772g = i2;
    }

    public void d(int i2) {
        this.f8770e = this.f8769d;
        this.f8769d = i2;
        b(this.f8769d);
        for (int i3 = 0; i3 < this.f8768c; i3++) {
            if (i3 != this.f8769d && !this.f8766a.get(i3)) {
                a(i3);
            }
        }
    }

    public void e(int i2) {
        this.f8768c = i2;
        this.f8766a.clear();
        this.f8767b.clear();
    }

    public void setNavigatorScrollListener(a aVar) {
        this.f8774i = aVar;
    }

    public int c() {
        return this.f8768c;
    }

    public final void b(int i2) {
        a aVar = this.f8774i;
        if (aVar != null) {
            aVar.b(i2, this.f8768c);
        }
        this.f8766a.put(i2, false);
    }

    public int b() {
        return this.f8772g;
    }

    public final void a(int i2, float f2, boolean z, boolean z2) {
        if (this.f8773h || i2 == this.f8769d || this.f8772g == 1 || z2) {
            a aVar = this.f8774i;
            if (aVar != null) {
                aVar.a(i2, this.f8768c, f2, z);
            }
            this.f8767b.put(i2, Float.valueOf(1.0f - f2));
        }
    }

    public final void a(int i2) {
        a aVar = this.f8774i;
        if (aVar != null) {
            aVar.a(i2, this.f8768c);
        }
        this.f8766a.put(i2, true);
    }

    public void a(boolean z) {
        this.f8773h = z;
    }

    public int a() {
        return this.f8769d;
    }
}
