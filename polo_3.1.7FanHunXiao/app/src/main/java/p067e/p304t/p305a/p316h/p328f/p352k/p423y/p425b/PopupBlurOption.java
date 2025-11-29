package p067e.p304t.p305a.p316h.p328f.p352k.p423y.p425b;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewParent;
import java.lang.ref.WeakReference;

/* renamed from: e.t.a.h.f.k.y.b.c */
/* loaded from: classes2.dex */
public class PopupBlurOption {

    /* renamed from: a */
    public WeakReference<View> f19981a;

    /* renamed from: b */
    public float f19982b = 10.0f;

    /* renamed from: c */
    public float f19983c = 0.15f;

    /* renamed from: d */
    public long f19984d = 500;

    /* renamed from: e */
    public long f19985e = 500;

    /* renamed from: f */
    public boolean f19986f = true;

    /* renamed from: g */
    public boolean f19987g = true;

    /* renamed from: a */
    public PopupBlurOption m1710a(View view) {
        this.f19981a = new WeakReference<>(view);
        boolean z = false;
        if (view != null) {
            ViewParent parent = view.getParent();
            boolean equals = parent != null ? TextUtils.equals(parent.getClass().getName(), "com.android.internal.policy.DecorView") : false;
            if (equals) {
                z = equals;
            } else if (view.getId() == 16908290) {
                z = true;
            }
            if (!z) {
                z = TextUtils.equals(view.getClass().getName(), "com.android.internal.policy.DecorView");
            }
        }
        m1709a(z);
        return this;
    }

    /* renamed from: b */
    public long m1708b() {
        long j = this.f19984d;
        if (j < 0) {
            return 500L;
        }
        return j;
    }

    /* renamed from: c */
    public long m1706c() {
        long j = this.f19985e;
        if (j < 0) {
            return 500L;
        }
        return j;
    }

    /* renamed from: d */
    public float m1705d() {
        return this.f19983c;
    }

    /* renamed from: e */
    public float m1704e() {
        return this.f19982b;
    }

    /* renamed from: f */
    public View m1703f() {
        WeakReference<View> weakReference = this.f19981a;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    /* renamed from: g */
    public boolean m1702g() {
        return m1703f() != null;
    }

    /* renamed from: h */
    public boolean m1701h() {
        return this.f19986f;
    }

    /* renamed from: i */
    public boolean m1700i() {
        return this.f19987g;
    }

    /* renamed from: b */
    public PopupBlurOption m1707b(long j) {
        this.f19985e = j;
        return this;
    }

    /* renamed from: a */
    public PopupBlurOption m1711a(long j) {
        this.f19984d = j;
        return this;
    }

    /* renamed from: a */
    public PopupBlurOption m1709a(boolean z) {
        this.f19987g = z;
        return this;
    }

    /* renamed from: a */
    public final void m1712a() {
        WeakReference<View> weakReference = this.f19981a;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f19981a = null;
    }
}
