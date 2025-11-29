package net.lucode.hackware.magicindicator;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.yalantis.ucrop.view.CropImageView;

/* compiled from: NavigatorHelper.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private SparseBooleanArray f13111a = new SparseBooleanArray();

    /* renamed from: b  reason: collision with root package name */
    private SparseArray<Float> f13112b = new SparseArray<>();

    /* renamed from: c  reason: collision with root package name */
    private int f13113c;

    /* renamed from: d  reason: collision with root package name */
    private int f13114d;

    /* renamed from: e  reason: collision with root package name */
    private int f13115e;

    /* renamed from: f  reason: collision with root package name */
    private float f13116f;

    /* renamed from: g  reason: collision with root package name */
    private int f13117g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f13118h;

    /* renamed from: i  reason: collision with root package name */
    private a f13119i;

    /* compiled from: NavigatorHelper.java */
    /* loaded from: classes.dex */
    public interface a {
        void a(int i2, int i3);

        void a(int i2, int i3, float f2, boolean z);

        void b(int i2, int i3);

        void b(int i2, int i3, float f2, boolean z);
    }

    private void b(int i2, float f2, boolean z, boolean z2) {
        if (!(this.f13118h || i2 == this.f13115e || this.f13117g == 1)) {
            int i3 = this.f13114d;
            if ((!(i2 == i3 - 1 || i2 == i3 + 1) || this.f13112b.get(i2, Float.valueOf((float) CropImageView.DEFAULT_ASPECT_RATIO)).floatValue() == 1.0f) && !z2) {
                return;
            }
        }
        a aVar = this.f13119i;
        if (aVar != null) {
            aVar.b(i2, this.f13113c, f2, z);
        }
        this.f13112b.put(i2, Float.valueOf(f2));
    }

    private void d(int i2) {
        a aVar = this.f13119i;
        if (aVar != null) {
            aVar.a(i2, this.f13113c);
        }
        this.f13111a.put(i2, true);
    }

    private void e(int i2) {
        a aVar = this.f13119i;
        if (aVar != null) {
            aVar.b(i2, this.f13113c);
        }
        this.f13111a.put(i2, false);
    }

    public void a(int i2, float f2, int i3) {
        boolean z;
        float f3 = i2 + f2;
        boolean z2 = this.f13116f <= f3;
        if (this.f13117g == 0) {
            for (int i4 = 0; i4 < this.f13113c; i4++) {
                if (i4 != this.f13114d) {
                    if (!this.f13111a.get(i4)) {
                        d(i4);
                    }
                    if (this.f13112b.get(i4, Float.valueOf((float) CropImageView.DEFAULT_ASPECT_RATIO)).floatValue() != 1.0f) {
                        b(i4, 1.0f, false, true);
                    }
                }
            }
            a(this.f13114d, 1.0f, false, true);
            e(this.f13114d);
        } else if (f3 != this.f13116f) {
            int i5 = i2 + 1;
            if (f2 != CropImageView.DEFAULT_ASPECT_RATIO || !z2) {
                z = true;
            } else {
                i5 = i2 - 1;
                z = false;
            }
            for (int i6 = 0; i6 < this.f13113c; i6++) {
                if (!(i6 == i2 || i6 == i5 || this.f13112b.get(i6, Float.valueOf((float) CropImageView.DEFAULT_ASPECT_RATIO)).floatValue() == 1.0f)) {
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
        this.f13116f = f3;
    }

    public int c() {
        return this.f13113c;
    }

    public void c(int i2) {
        this.f13113c = i2;
        this.f13111a.clear();
        this.f13112b.clear();
    }

    public void b(int i2) {
        this.f13115e = this.f13114d;
        this.f13114d = i2;
        e(this.f13114d);
        for (int i3 = 0; i3 < this.f13113c; i3++) {
            if (i3 != this.f13114d && !this.f13111a.get(i3)) {
                d(i3);
            }
        }
    }

    public int b() {
        return this.f13117g;
    }

    private void a(int i2, float f2, boolean z, boolean z2) {
        if (this.f13118h || i2 == this.f13114d || this.f13117g == 1 || z2) {
            a aVar = this.f13119i;
            if (aVar != null) {
                aVar.a(i2, this.f13113c, f2, z);
            }
            this.f13112b.put(i2, Float.valueOf(1.0f - f2));
        }
    }

    public void a(int i2) {
        this.f13117g = i2;
    }

    public void a(a aVar) {
        this.f13119i = aVar;
    }

    public void a(boolean z) {
        this.f13118h = z;
    }

    public int a() {
        return this.f13114d;
    }
}
