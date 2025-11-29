package razerdp.blur;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewParent;
import java.lang.ref.WeakReference;

/* renamed from: razerdp.blur.c */
/* loaded from: classes.dex */
public class C21685c {

    /* renamed from: a */
    private static final float f67346a = 10.0f;

    /* renamed from: b */
    private static final float f67347b = 0.15f;

    /* renamed from: c */
    private static final long f67348c = 500;

    /* renamed from: d */
    private static final boolean f67349d = true;

    /* renamed from: e */
    private WeakReference<View> f67350e;

    /* renamed from: f */
    private float f67351f = 10.0f;

    /* renamed from: g */
    private float f67352g = f67347b;

    /* renamed from: h */
    private long f67353h = f67348c;

    /* renamed from: i */
    private long f67354i = f67348c;

    /* renamed from: j */
    private boolean f67355j = true;

    /* renamed from: k */
    private boolean f67356k = true;

    /* renamed from: a */
    public View m507a() {
        WeakReference<View> weakReference = this.f67350e;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    /* renamed from: a */
    public C21685c m504a(View view) {
        this.f67350e = new WeakReference<>(view);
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
        m499b(z);
        return this;
    }

    /* renamed from: b */
    public float m502b() {
        return this.f67351f;
    }

    /* renamed from: a */
    public C21685c m506a(float f) {
        this.f67351f = Math.min(Math.max(0.0f, f), 25.0f);
        return this;
    }

    /* renamed from: c */
    public float m498c() {
        return this.f67352g;
    }

    /* renamed from: b */
    public C21685c m501b(float f) {
        this.f67352g = f;
        return this;
    }

    /* renamed from: d */
    public long m497d() {
        long j = this.f67353h;
        return j < 0 ? f67348c : j;
    }

    /* renamed from: a */
    public C21685c m505a(long j) {
        this.f67353h = j;
        return this;
    }

    /* renamed from: e */
    public long m496e() {
        long j = this.f67354i;
        return j < 0 ? f67348c : j;
    }

    /* renamed from: b */
    public C21685c m500b(long j) {
        this.f67354i = j;
        return this;
    }

    /* renamed from: f */
    public boolean m495f() {
        return this.f67355j;
    }

    /* renamed from: a */
    public C21685c m503a(boolean z) {
        this.f67355j = z;
        return this;
    }

    /* renamed from: g */
    public boolean m494g() {
        return this.f67356k;
    }

    /* renamed from: b */
    public C21685c m499b(boolean z) {
        this.f67356k = z;
        return this;
    }

    /* renamed from: h */
    public boolean m493h() {
        return m507a() != null;
    }
}
