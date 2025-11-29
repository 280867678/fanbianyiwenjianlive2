package e.t.a.h.f.k.y.b;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewParent;
import java.lang.ref.WeakReference;

/* compiled from: PopupBlurOption.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public WeakReference<View> f13791a;

    /* renamed from: b  reason: collision with root package name */
    public float f13792b = 10.0f;

    /* renamed from: c  reason: collision with root package name */
    public float f13793c = 0.15f;

    /* renamed from: d  reason: collision with root package name */
    public long f13794d = 500;

    /* renamed from: e  reason: collision with root package name */
    public long f13795e = 500;

    /* renamed from: f  reason: collision with root package name */
    public boolean f13796f = true;

    /* renamed from: g  reason: collision with root package name */
    public boolean f13797g = true;

    public c a(View view) {
        this.f13791a = new WeakReference<>(view);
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
        a(z);
        return this;
    }

    public long b() {
        long j = this.f13794d;
        if (j < 0) {
            return 500L;
        }
        return j;
    }

    public long c() {
        long j = this.f13795e;
        if (j < 0) {
            return 500L;
        }
        return j;
    }

    public float d() {
        return this.f13793c;
    }

    public float e() {
        return this.f13792b;
    }

    public View f() {
        WeakReference<View> weakReference = this.f13791a;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public boolean g() {
        return f() != null;
    }

    public boolean h() {
        return this.f13796f;
    }

    public boolean i() {
        return this.f13797g;
    }

    public c b(long j) {
        this.f13795e = j;
        return this;
    }

    public c a(long j) {
        this.f13794d = j;
        return this;
    }

    public c a(boolean z) {
        this.f13797g = z;
        return this;
    }

    public final void a() {
        WeakReference<View> weakReference = this.f13791a;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f13791a = null;
    }
}
