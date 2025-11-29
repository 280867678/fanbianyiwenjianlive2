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
import androidx.annotation.IdRes;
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

/* compiled from: CustomViewTarget.java */
/* loaded from: classes.dex */
public abstract class f<T extends View, Z> implements p<Z> {
    private static final String t0 = "CustomViewTarget";
    @IdRes
    private static final int u0 = R.id.glide_custom_view_target_tag;
    private final b o0;
    protected final T p0;
    @Nullable
    private View.OnAttachStateChangeListener q0;
    private boolean r0;
    private boolean s0;

    /* compiled from: CustomViewTarget.java */
    /* loaded from: classes.dex */
    class a implements View.OnAttachStateChangeListener {
        a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            f.this.f();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            f.this.e();
        }
    }

    public f(@NonNull T t) {
        this.p0 = (T) ((View) k.a(t));
        this.o0 = new b(t);
    }

    @Nullable
    private Object h() {
        return this.p0.getTag(u0);
    }

    private void i() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.q0;
        if (onAttachStateChangeListener != null && !this.s0) {
            this.p0.addOnAttachStateChangeListener(onAttachStateChangeListener);
            this.s0 = true;
        }
    }

    private void j() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.q0;
        if (onAttachStateChangeListener != null && this.s0) {
            this.p0.removeOnAttachStateChangeListener(onAttachStateChangeListener);
            this.s0 = false;
        }
    }

    @Deprecated
    public final f<T, Z> a(@IdRes int i) {
        return this;
    }

    @Override // com.bumptech.glide.manager.i
    public void a() {
    }

    @Override // com.bumptech.glide.request.k.p
    public final void a(@NonNull o oVar) {
        this.o0.b(oVar);
    }

    @NonNull
    public final f<T, Z> b() {
        if (this.q0 != null) {
            return this;
        }
        this.q0 = new a();
        i();
        return this;
    }

    @Override // com.bumptech.glide.request.k.p
    public final void c(@Nullable Drawable drawable) {
        this.o0.b();
        d(drawable);
        if (!this.r0) {
            j();
        }
    }

    @NonNull
    public final T d() {
        return this.p0;
    }

    protected abstract void d(@Nullable Drawable drawable);

    final void e() {
        d c2 = c();
        if (c2 != null) {
            this.r0 = true;
            c2.clear();
            this.r0 = false;
        }
    }

    protected void e(@Nullable Drawable drawable) {
    }

    final void f() {
        d c2 = c();
        if (c2 != null && c2.c()) {
            c2.a();
        }
    }

    @NonNull
    public final f<T, Z> g() {
        this.o0.f4193c = true;
        return this;
    }

    @Override // com.bumptech.glide.manager.i
    public void onStart() {
    }

    @Override // com.bumptech.glide.manager.i
    public void onStop() {
    }

    public String toString() {
        return "Target for: " + this.p0;
    }

    /* compiled from: CustomViewTarget.java */
    @VisibleForTesting
    /* loaded from: classes.dex */
    static final class b {
        private static final int e = 0;
        @Nullable
        @VisibleForTesting
        static Integer f;

        /* renamed from: a  reason: collision with root package name */
        private final View f4191a;

        /* renamed from: b  reason: collision with root package name */
        private final List<o> f4192b = new ArrayList();

        /* renamed from: c  reason: collision with root package name */
        boolean f4193c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        private a f4194d;

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: CustomViewTarget.java */
        /* loaded from: classes.dex */
        public static final class a implements ViewTreeObserver.OnPreDrawListener {
            private final WeakReference<b> o0;

            a(@NonNull b bVar) {
                this.o0 = new WeakReference<>(bVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable(f.t0, 2)) {
                    Log.v(f.t0, "OnGlobalLayoutListener called attachStateListener=" + this);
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
            this.f4191a = view;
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
            Iterator it = new ArrayList(this.f4192b).iterator();
            while (it.hasNext()) {
                ((o) it.next()).a(i, i2);
            }
        }

        private int c() {
            int paddingTop = this.f4191a.getPaddingTop() + this.f4191a.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.f4191a.getLayoutParams();
            return a(this.f4191a.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
        }

        private int d() {
            int paddingLeft = this.f4191a.getPaddingLeft() + this.f4191a.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.f4191a.getLayoutParams();
            return a(this.f4191a.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
        }

        void b(@NonNull o oVar) {
            this.f4192b.remove(oVar);
        }

        void b() {
            ViewTreeObserver viewTreeObserver = this.f4191a.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f4194d);
            }
            this.f4194d = null;
            this.f4192b.clear();
        }

        void a() {
            if (!this.f4192b.isEmpty()) {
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
            if (!this.f4192b.contains(oVar)) {
                this.f4192b.add(oVar);
            }
            if (this.f4194d == null) {
                ViewTreeObserver viewTreeObserver = this.f4191a.getViewTreeObserver();
                this.f4194d = new a(this);
                viewTreeObserver.addOnPreDrawListener(this.f4194d);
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
            if (this.f4193c && this.f4191a.isLayoutRequested()) {
                return 0;
            }
            int i5 = i - i3;
            if (i5 > 0) {
                return i5;
            }
            if (this.f4191a.isLayoutRequested() || i2 != -2) {
                return 0;
            }
            if (Log.isLoggable(f.t0, 4)) {
                Log.i(f.t0, "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use .override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            return a(this.f4191a.getContext());
        }
    }

    @Override // com.bumptech.glide.request.k.p
    public final void a(@Nullable d dVar) {
        a((Object) dVar);
    }

    private void a(@Nullable Object obj) {
        this.p0.setTag(u0, obj);
    }

    @Override // com.bumptech.glide.request.k.p
    public final void b(@NonNull o oVar) {
        this.o0.a(oVar);
    }

    @Override // com.bumptech.glide.request.k.p
    public final void b(@Nullable Drawable drawable) {
        i();
        e(drawable);
    }

    @Override // com.bumptech.glide.request.k.p
    @Nullable
    public final d c() {
        Object h = h();
        if (h == null) {
            return null;
        }
        if (h instanceof d) {
            return (d) h;
        }
        throw new IllegalArgumentException("You must not pass non-R.id ids to setTag(id)");
    }
}
