package com.bumptech.glide.request.k;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.R;
import com.bumptech.glide.request.d;
import com.bumptech.glide.util.k;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: ViewTarget.java */
@Deprecated
/* loaded from: classes.dex */
public abstract class r<T extends View, Z> extends com.bumptech.glide.request.k.b<Z> {
    private static final String u0 = "ViewTarget";
    private static boolean v0;
    private static int w0 = R.id.glide_custom_view_target_tag;
    protected final T p0;
    private final b q0;
    @Nullable
    private View.OnAttachStateChangeListener r0;
    private boolean s0;
    private boolean t0;

    /* compiled from: ViewTarget.java */
    /* loaded from: classes.dex */
    class a implements View.OnAttachStateChangeListener {
        a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            r.this.f();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            r.this.e();
        }
    }

    public r(@NonNull T t) {
        this.p0 = (T) ((View) k.a(t));
        this.q0 = new b(t);
    }

    @Nullable
    private Object h() {
        return this.p0.getTag(w0);
    }

    private void i() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.r0;
        if (onAttachStateChangeListener != null && !this.t0) {
            this.p0.addOnAttachStateChangeListener(onAttachStateChangeListener);
            this.t0 = true;
        }
    }

    private void j() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.r0;
        if (onAttachStateChangeListener != null && this.t0) {
            this.p0.removeOnAttachStateChangeListener(onAttachStateChangeListener);
            this.t0 = false;
        }
    }

    @Override // com.bumptech.glide.request.k.p
    @CallSuper
    public void a(@NonNull o oVar) {
        this.q0.b(oVar);
    }

    @Override // com.bumptech.glide.request.k.b, com.bumptech.glide.request.k.p
    @CallSuper
    public void b(@Nullable Drawable drawable) {
        super.b(drawable);
        i();
    }

    @Override // com.bumptech.glide.request.k.b, com.bumptech.glide.request.k.p
    @CallSuper
    public void c(@Nullable Drawable drawable) {
        super.c(drawable);
        this.q0.b();
        if (!this.s0) {
            j();
        }
    }

    @NonNull
    public final r<T, Z> d() {
        if (this.r0 != null) {
            return this;
        }
        this.r0 = new a();
        i();
        return this;
    }

    void e() {
        d c2 = c();
        if (c2 != null) {
            this.s0 = true;
            c2.clear();
            this.s0 = false;
        }
    }

    void f() {
        d c2 = c();
        if (c2 != null && c2.c()) {
            c2.a();
        }
    }

    @NonNull
    public final r<T, Z> g() {
        this.q0.f4205c = true;
        return this;
    }

    @NonNull
    public T getView() {
        return this.p0;
    }

    public String toString() {
        return "Target for: " + this.p0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ViewTarget.java */
    @VisibleForTesting
    /* loaded from: classes.dex */
    public static final class b {
        private static final int e = 0;
        @Nullable
        @VisibleForTesting
        static Integer f;

        /* renamed from: a  reason: collision with root package name */
        private final View f4203a;

        /* renamed from: b  reason: collision with root package name */
        private final List<o> f4204b = new ArrayList();

        /* renamed from: c  reason: collision with root package name */
        boolean f4205c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        private a f4206d;

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: ViewTarget.java */
        /* loaded from: classes.dex */
        public static final class a implements ViewTreeObserver.OnPreDrawListener {
            private final WeakReference<b> o0;

            a(@NonNull b bVar) {
                this.o0 = new WeakReference<>(bVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable(r.u0, 2)) {
                    Log.v(r.u0, "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                b bVar = this.o0.get();
                if (bVar == null) {
                    return true;
                }
                bVar.a();
                return true;
            }
        }

        b(@NonNull View view) {
            this.f4203a = view;
        }

        private static int a(@NonNull Context context) {
            if (f == null) {
                Display defaultDisplay = ((WindowManager) k.a((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f.intValue();
        }

        private boolean a(int i) {
            return i > 0 || i == Integer.MIN_VALUE;
        }

        private void b(int i, int i2) {
            Iterator it = new ArrayList(this.f4204b).iterator();
            while (it.hasNext()) {
                ((o) it.next()).a(i, i2);
            }
        }

        private int c() {
            int paddingTop = this.f4203a.getPaddingTop() + this.f4203a.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.f4203a.getLayoutParams();
            return a(this.f4203a.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
        }

        private int d() {
            int paddingLeft = this.f4203a.getPaddingLeft() + this.f4203a.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.f4203a.getLayoutParams();
            return a(this.f4203a.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
        }

        void b(@NonNull o oVar) {
            this.f4204b.remove(oVar);
        }

        void b() {
            ViewTreeObserver viewTreeObserver = this.f4203a.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f4206d);
            }
            this.f4206d = null;
            this.f4204b.clear();
        }

        void a() {
            if (!this.f4204b.isEmpty()) {
                int d2 = d();
                int c2 = c();
                if (a(d2, c2)) {
                    b(d2, c2);
                    b();
                }
            }
        }

        void a(@NonNull o oVar) {
            int d2 = d();
            int c2 = c();
            if (a(d2, c2)) {
                oVar.a(d2, c2);
                return;
            }
            if (!this.f4204b.contains(oVar)) {
                this.f4204b.add(oVar);
            }
            if (this.f4206d == null) {
                ViewTreeObserver viewTreeObserver = this.f4203a.getViewTreeObserver();
                this.f4206d = new a(this);
                viewTreeObserver.addOnPreDrawListener(this.f4206d);
            }
        }

        private boolean a(int i, int i2) {
            return a(i) && a(i2);
        }

        private int a(int i, int i2, int i3) {
            int i4 = i2 - i3;
            if (i4 > 0) {
                return i4;
            }
            if (this.f4205c && this.f4203a.isLayoutRequested()) {
                return 0;
            }
            int i5 = i - i3;
            if (i5 > 0) {
                return i5;
            }
            if (this.f4203a.isLayoutRequested() || i2 != -2) {
                return 0;
            }
            if (Log.isLoggable(r.u0, 4)) {
                Log.i(r.u0, "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            return a(this.f4203a.getContext());
        }
    }

    @Override // com.bumptech.glide.request.k.b, com.bumptech.glide.request.k.p
    public void a(@Nullable d dVar) {
        a((Object) dVar);
    }

    private void a(@Nullable Object obj) {
        v0 = true;
        this.p0.setTag(w0, obj);
    }

    @Override // com.bumptech.glide.request.k.p
    @CallSuper
    public void b(@NonNull o oVar) {
        this.q0.a(oVar);
    }

    @Deprecated
    public r(@NonNull T t, boolean z) {
        this(t);
        if (z) {
            g();
        }
    }

    @Deprecated
    public static void a(int i) {
        if (!v0) {
            w0 = i;
            return;
        }
        throw new IllegalArgumentException("You cannot set the tag id more than once or change the tag id after the first request has been made");
    }

    @Override // com.bumptech.glide.request.k.b, com.bumptech.glide.request.k.p
    @Nullable
    public d c() {
        Object h = h();
        if (h == null) {
            return null;
        }
        if (h instanceof d) {
            return (d) h;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }
}
