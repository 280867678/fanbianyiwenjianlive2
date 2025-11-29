package net.lucode.hackware.magicindicator;

import android.util.SparseArray;
import android.util.SparseBooleanArray;

/* compiled from: NavigatorHelper.java */
/* loaded from: classes2.dex */
public class b {
    private SparseBooleanArray a = new SparseBooleanArray();
    private SparseArray<Float> b = new SparseArray<>();
    private int c;
    private int d;
    private int e;
    private float f;
    private int g;
    private boolean h;
    private a i;

    /* compiled from: NavigatorHelper.java */
    /* loaded from: classes2.dex */
    public interface a {
        void onDeselected(int i, int i2);

        void onEnter(int i, int i2, float f, boolean z);

        void onLeave(int i, int i2, float f, boolean z);

        void onSelected(int i, int i2);
    }

    private void b(int i, float f, boolean z, boolean z2) {
        if (!(this.h || i == this.e || this.g == 1)) {
            int i2 = this.d;
            if ((!(i == i2 - 1 || i == i2 + 1) || this.b.get(i, Float.valueOf(0.0f)).floatValue() == 1.0f) && !z2) {
                return;
            }
        }
        a aVar = this.i;
        if (aVar != null) {
            aVar.onLeave(i, this.c, f, z);
        }
        this.b.put(i, Float.valueOf(f));
    }

    private void d(int i) {
        a aVar = this.i;
        if (aVar != null) {
            aVar.onDeselected(i, this.c);
        }
        this.a.put(i, true);
    }

    private void e(int i) {
        a aVar = this.i;
        if (aVar != null) {
            aVar.onSelected(i, this.c);
        }
        this.a.put(i, false);
    }

    public void a(int i, float f, int i2) {
        boolean z;
        float f2 = i + f;
        boolean z2 = this.f <= f2;
        if (this.g == 0) {
            for (int i3 = 0; i3 < this.c; i3++) {
                if (i3 != this.d) {
                    if (!this.a.get(i3)) {
                        d(i3);
                    }
                    if (this.b.get(i3, Float.valueOf(0.0f)).floatValue() != 1.0f) {
                        b(i3, 1.0f, false, true);
                    }
                }
            }
            a(this.d, 1.0f, false, true);
            e(this.d);
        } else if (f2 != this.f) {
            int i4 = i + 1;
            if (f != 0.0f || !z2) {
                z = true;
            } else {
                i4 = i - 1;
                z = false;
            }
            for (int i5 = 0; i5 < this.c; i5++) {
                if (!(i5 == i || i5 == i4 || this.b.get(i5, Float.valueOf(0.0f)).floatValue() == 1.0f)) {
                    b(i5, 1.0f, z2, true);
                }
            }
            if (!z) {
                float f3 = 1.0f - f;
                b(i4, f3, true, false);
                a(i, f3, true, false);
            } else if (z2) {
                b(i, f, true, false);
                a(i4, f, true, false);
            } else {
                float f4 = 1.0f - f;
                b(i4, f4, false, false);
                a(i, f4, false, false);
            }
        } else {
            return;
        }
        this.f = f2;
    }

    public int c() {
        return this.c;
    }

    public void setNavigatorScrollListener(a aVar) {
        this.i = aVar;
    }

    public void c(int i) {
        this.c = i;
        this.a.clear();
        this.b.clear();
    }

    public void b(int i) {
        this.e = this.d;
        this.d = i;
        e(this.d);
        for (int i2 = 0; i2 < this.c; i2++) {
            if (i2 != this.d && !this.a.get(i2)) {
                d(i2);
            }
        }
    }

    public int b() {
        return this.g;
    }

    private void a(int i, float f, boolean z, boolean z2) {
        if (this.h || i == this.d || this.g == 1 || z2) {
            a aVar = this.i;
            if (aVar != null) {
                aVar.onEnter(i, this.c, f, z);
            }
            this.b.put(i, Float.valueOf(1.0f - f));
        }
    }

    public void a(int i) {
        this.g = i;
    }

    public void a(boolean z) {
        this.h = z;
    }

    public int a() {
        return this.d;
    }
}
