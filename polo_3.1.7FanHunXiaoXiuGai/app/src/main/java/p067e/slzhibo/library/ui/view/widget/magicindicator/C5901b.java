package p067e.slzhibo.library.ui.view.widget.magicindicator;

import android.util.SparseArray;
import android.util.SparseBooleanArray;

/* compiled from: NavigatorHelper.java */
/* renamed from: e.t.a.h.f.k.u.b */
/* loaded from: classes2.dex */
public class C5901b {

    /* renamed from: a */
    public SparseBooleanArray f19673a = new SparseBooleanArray();

    /* renamed from: b */
    public SparseArray<Float> f19674b = new SparseArray<>();

    /* renamed from: c */
    public int f19675c;

    /* renamed from: d */
    public int f19676d;

    /* renamed from: e */
    public int f19677e;

    /* renamed from: f */
    public float f19678f;

    /* renamed from: g */
    public int f19679g;

    /* renamed from: h */
    public boolean f19680h;

    /* renamed from: i */
    public AbstractC5902a f19681i;

    /* compiled from: NavigatorHelper.java */
    /* renamed from: e.t.a.h.f.k.u.b$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5902a {
        /* renamed from: a */
        void mo2083a(int i, int i2);

        /* renamed from: a */
        void mo2082a(int i, int i2, float f, boolean z);

        /* renamed from: b */
        void mo2081b(int i, int i2);

        /* renamed from: b */
        void mo2080b(int i, int i2, float f, boolean z);
    }

    /* renamed from: a */
    public void m2093a(int i, float f, int i2) {
        boolean z;
        float f2 = i + f;
        boolean z2 = this.f19678f <= f2;
        if (this.f19679g == 0) {
            for (int i3 = 0; i3 < this.f19675c; i3++) {
                if (i3 != this.f19676d) {
                    if (!this.f19673a.get(i3)) {
                        m2094a(i3);
                    }
                    if (this.f19674b.get(i3, Float.valueOf(0.0f)).floatValue() != 1.0f) {
                        m2088b(i3, 1.0f, false, true);
                    }
                }
            }
            m2092a(this.f19676d, 1.0f, false, true);
            m2089b(this.f19676d);
        } else if (f2 != this.f19678f) {
            int i4 = i + 1;
            if (f != 0.0f || !z2) {
                z = true;
            } else {
                i4 = i - 1;
                z = false;
            }
            for (int i5 = 0; i5 < this.f19675c; i5++) {
                if (!(i5 == i || i5 == i4 || this.f19674b.get(i5, Float.valueOf(0.0f)).floatValue() == 1.0f)) {
                    m2088b(i5, 1.0f, z2, true);
                }
            }
            if (!z) {
                float f3 = 1.0f - f;
                m2088b(i4, f3, true, false);
                m2092a(i, f3, true, false);
            } else if (z2) {
                m2088b(i, f, true, false);
                m2092a(i4, f, true, false);
            } else {
                float f4 = 1.0f - f;
                m2088b(i4, f4, false, false);
                m2092a(i, f4, false, false);
            }
        } else {
            return;
        }
        this.f19678f = f2;
    }

    /* renamed from: b */
    public final void m2088b(int i, float f, boolean z, boolean z2) {
        if (!(this.f19680h || i == this.f19677e || this.f19679g == 1)) {
            int i2 = this.f19676d;
            if ((!(i == i2 - 1 || i == i2 + 1) || this.f19674b.get(i, Float.valueOf(0.0f)).floatValue() == 1.0f) && !z2) {
                return;
            }
        }
        AbstractC5902a aVar = this.f19681i;
        if (aVar != null) {
            aVar.mo2080b(i, this.f19675c, f, z);
        }
        this.f19674b.put(i, Float.valueOf(f));
    }

    /* renamed from: c */
    public void m2086c(int i) {
        this.f19679g = i;
    }

    /* renamed from: d */
    public void m2085d(int i) {
        this.f19677e = this.f19676d;
        this.f19676d = i;
        m2089b(this.f19676d);
        for (int i2 = 0; i2 < this.f19675c; i2++) {
            if (i2 != this.f19676d && !this.f19673a.get(i2)) {
                m2094a(i2);
            }
        }
    }

    /* renamed from: e */
    public void m2084e(int i) {
        this.f19675c = i;
        this.f19673a.clear();
        this.f19674b.clear();
    }

    public void setNavigatorScrollListener(AbstractC5902a aVar) {
        this.f19681i = aVar;
    }

    /* renamed from: c */
    public int m2087c() {
        return this.f19675c;
    }

    /* renamed from: b */
    public final void m2089b(int i) {
        AbstractC5902a aVar = this.f19681i;
        if (aVar != null) {
            aVar.mo2081b(i, this.f19675c);
        }
        this.f19673a.put(i, false);
    }

    /* renamed from: b */
    public int m2090b() {
        return this.f19679g;
    }

    /* renamed from: a */
    public final void m2092a(int i, float f, boolean z, boolean z2) {
        if (this.f19680h || i == this.f19676d || this.f19679g == 1 || z2) {
            AbstractC5902a aVar = this.f19681i;
            if (aVar != null) {
                aVar.mo2082a(i, this.f19675c, f, z);
            }
            this.f19674b.put(i, Float.valueOf(1.0f - f));
        }
    }

    /* renamed from: a */
    public final void m2094a(int i) {
        AbstractC5902a aVar = this.f19681i;
        if (aVar != null) {
            aVar.mo2083a(i, this.f19675c);
        }
        this.f19673a.put(i, true);
    }

    /* renamed from: a */
    public void m2091a(boolean z) {
        this.f19680h = z;
    }

    /* renamed from: a */
    public int m2095a() {
        return this.f19676d;
    }
}
