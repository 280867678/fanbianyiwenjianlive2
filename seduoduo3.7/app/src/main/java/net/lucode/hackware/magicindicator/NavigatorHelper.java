package net.lucode.hackware.magicindicator;

import android.util.SparseArray;
import android.util.SparseBooleanArray;

/* loaded from: classes2.dex */
public class NavigatorHelper {

    /* renamed from: a */
    public SparseBooleanArray f41122a = new SparseBooleanArray();

    /* renamed from: b */
    public SparseArray<Float> f41123b = new SparseArray<>();

    /* renamed from: c */
    public int f41124c;

    /* renamed from: d */
    public int f41125d;

    /* renamed from: e */
    public int f41126e;

    /* renamed from: f */
    public float f41127f;

    /* renamed from: g */
    public int f41128g;

    /* renamed from: h */
    public boolean f41129h;

    /* renamed from: i */
    public OnNavigatorScrollListener f41130i;

    /* loaded from: classes2.dex */
    public interface OnNavigatorScrollListener {
        /* renamed from: a */
        void mo3484a(int i, int i2);

        /* renamed from: a */
        void mo3483a(int i, int i2, float f, boolean z);

        /* renamed from: b */
        void mo3479b(int i, int i2);

        /* renamed from: b */
        void mo3478b(int i, int i2, float f, boolean z);
    }

    /* renamed from: a */
    public void m3510a(int i, float f, int i2) {
        boolean z;
        float f2 = i + f;
        boolean z2 = this.f41127f <= f2;
        if (this.f41128g == 0) {
            for (int i3 = 0; i3 < this.f41124c; i3++) {
                if (i3 != this.f41125d) {
                    if (!this.f41122a.get(i3)) {
                        m3511a(i3);
                    }
                    if (this.f41123b.get(i3, Float.valueOf(0.0f)).floatValue() != 1.0f) {
                        m3504b(i3, 1.0f, false, true);
                    }
                }
            }
            m3509a(this.f41125d, 1.0f, false, true);
            m3505b(this.f41125d);
        } else if (f2 != this.f41127f) {
            int i4 = i + 1;
            if (f != 0.0f || !z2) {
                z = true;
            } else {
                i4 = i - 1;
                z = false;
            }
            for (int i5 = 0; i5 < this.f41124c; i5++) {
                if (!(i5 == i || i5 == i4 || this.f41123b.get(i5, Float.valueOf(0.0f)).floatValue() == 1.0f)) {
                    m3504b(i5, 1.0f, z2, true);
                }
            }
            if (!z) {
                float f3 = 1.0f - f;
                m3504b(i4, f3, true, false);
                m3509a(i, f3, true, false);
            } else if (z2) {
                m3504b(i, f, true, false);
                m3509a(i4, f, true, false);
            } else {
                float f4 = 1.0f - f;
                m3504b(i4, f4, false, false);
                m3509a(i, f4, false, false);
            }
        } else {
            return;
        }
        this.f41127f = f2;
    }

    /* renamed from: b */
    public final void m3504b(int i, float f, boolean z, boolean z2) {
        if (!(this.f41129h || i == this.f41126e || this.f41128g == 1)) {
            int i2 = this.f41125d;
            if ((!(i == i2 - 1 || i == i2 + 1) || this.f41123b.get(i, Float.valueOf(0.0f)).floatValue() == 1.0f) && !z2) {
                return;
            }
        }
        OnNavigatorScrollListener onNavigatorScrollListener = this.f41130i;
        if (onNavigatorScrollListener != null) {
            onNavigatorScrollListener.mo3478b(i, this.f41124c, f, z);
        }
        this.f41123b.put(i, Float.valueOf(f));
    }

    /* renamed from: c */
    public void m3502c(int i) {
        this.f41128g = i;
    }

    /* renamed from: d */
    public void m3501d(int i) {
        this.f41126e = this.f41125d;
        this.f41125d = i;
        m3505b(this.f41125d);
        for (int i2 = 0; i2 < this.f41124c; i2++) {
            if (i2 != this.f41125d && !this.f41122a.get(i2)) {
                m3511a(i2);
            }
        }
    }

    /* renamed from: e */
    public void m3500e(int i) {
        this.f41124c = i;
        this.f41122a.clear();
        this.f41123b.clear();
    }

    /* renamed from: c */
    public int m3503c() {
        return this.f41124c;
    }

    /* renamed from: b */
    public final void m3505b(int i) {
        OnNavigatorScrollListener onNavigatorScrollListener = this.f41130i;
        if (onNavigatorScrollListener != null) {
            onNavigatorScrollListener.mo3479b(i, this.f41124c);
        }
        this.f41122a.put(i, false);
    }

    /* renamed from: b */
    public int m3506b() {
        return this.f41128g;
    }

    /* renamed from: a */
    public final void m3509a(int i, float f, boolean z, boolean z2) {
        if (this.f41129h || i == this.f41125d || this.f41128g == 1 || z2) {
            OnNavigatorScrollListener onNavigatorScrollListener = this.f41130i;
            if (onNavigatorScrollListener != null) {
                onNavigatorScrollListener.mo3483a(i, this.f41124c, f, z);
            }
            this.f41123b.put(i, Float.valueOf(1.0f - f));
        }
    }

    /* renamed from: a */
    public final void m3511a(int i) {
        OnNavigatorScrollListener onNavigatorScrollListener = this.f41130i;
        if (onNavigatorScrollListener != null) {
            onNavigatorScrollListener.mo3484a(i, this.f41124c);
        }
        this.f41122a.put(i, true);
    }

    /* renamed from: a */
    public void m3508a(OnNavigatorScrollListener onNavigatorScrollListener) {
        this.f41130i = onNavigatorScrollListener;
    }

    /* renamed from: a */
    public void m3507a(boolean z) {
        this.f41129h = z;
    }

    /* renamed from: a */
    public int m3512a() {
        return this.f41125d;
    }
}
