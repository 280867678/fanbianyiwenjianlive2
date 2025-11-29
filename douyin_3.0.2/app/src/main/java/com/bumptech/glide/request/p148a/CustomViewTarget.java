package com.bumptech.glide.request.p148a;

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
import com.bumptech.glide.C1731R;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.util.C1995k;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.bumptech.glide.request.a.f */
/* loaded from: classes.dex */
public abstract class CustomViewTarget<T extends View, Z> implements Target<Z> {

    /* renamed from: b */
    private static final String f12434b = "CustomViewTarget";
    @IdRes

    /* renamed from: d */
    private static final int f12435d = C1731R.C1733id.glide_custom_view_target_tag;

    /* renamed from: a */
    protected final T f12436a;

    /* renamed from: e */
    private final C1963a f12437e;
    @Nullable

    /* renamed from: f */
    private View.OnAttachStateChangeListener f12438f;

    /* renamed from: g */
    private boolean f12439g;

    /* renamed from: h */
    private boolean f12440h;

    @Deprecated
    /* renamed from: a */
    public final CustomViewTarget<T, Z> m24406a(@IdRes int i) {
        return this;
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: b */
    public void mo24325b() {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: c */
    public void mo24323c() {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: d */
    public void mo24321d() {
    }

    /* renamed from: d */
    protected abstract void mo24157d(@Nullable Drawable drawable);

    /* renamed from: e */
    protected void m24403e(@Nullable Drawable drawable) {
    }

    public CustomViewTarget(@NonNull T t) {
        this.f12436a = (T) ((View) C1995k.m24189a(t));
        this.f12437e = new C1963a(t);
    }

    @NonNull
    /* renamed from: e */
    public final CustomViewTarget<T, Z> m24404e() {
        this.f12437e.f12444b = true;
        return this;
    }

    @NonNull
    /* renamed from: f */
    public final CustomViewTarget<T, Z> m24402f() {
        if (this.f12438f != null) {
            return this;
        }
        this.f12438f = new View.OnAttachStateChangeListener() { // from class: com.bumptech.glide.request.a.f.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                CustomViewTarget.this.m24400h();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                CustomViewTarget.this.m24399i();
            }
        };
        m24397k();
        return this;
    }

    @NonNull
    /* renamed from: g */
    public final T m24401g() {
        return this.f12436a;
    }

    @Override // com.bumptech.glide.request.p148a.Target
    /* renamed from: a */
    public final void mo24328a(@NonNull SizeReadyCallback oVar) {
        this.f12437e.m24390a(oVar);
    }

    @Override // com.bumptech.glide.request.p148a.Target
    /* renamed from: b */
    public final void mo24324b(@NonNull SizeReadyCallback oVar) {
        this.f12437e.m24387b(oVar);
    }

    @Override // com.bumptech.glide.request.p148a.Target
    /* renamed from: a */
    public final void mo24329a(@Nullable Drawable drawable) {
        m24397k();
        m24403e(drawable);
    }

    @Override // com.bumptech.glide.request.p148a.Target
    /* renamed from: c */
    public final void mo24322c(@Nullable Drawable drawable) {
        this.f12437e.m24389b();
        mo24157d(drawable);
        if (!this.f12439g) {
            m24396l();
        }
    }

    @Override // com.bumptech.glide.request.p148a.Target
    /* renamed from: a */
    public final void mo24327a(@Nullable Request dVar) {
        m24405a((Object) dVar);
    }

    @Override // com.bumptech.glide.request.p148a.Target
    @Nullable
    /* renamed from: a */
    public final Request mo24330a() {
        Object j = m24398j();
        if (j == null) {
            return null;
        }
        if (j instanceof Request) {
            return (Request) j;
        }
        throw new IllegalArgumentException("You must not pass non-R.id ids to setTag(id)");
    }

    public String toString() {
        return "Target for: " + this.f12436a;
    }

    /* renamed from: h */
    final void m24400h() {
        Request a = mo24330a();
        if (a != null && a.mo24260f()) {
            a.mo24271a();
        }
    }

    /* renamed from: i */
    final void m24399i() {
        Request a = mo24330a();
        if (a != null) {
            this.f12439g = true;
            a.mo24268b();
            this.f12439g = false;
        }
    }

    /* renamed from: a */
    private void m24405a(@Nullable Object obj) {
        this.f12436a.setTag(f12435d, obj);
    }

    @Nullable
    /* renamed from: j */
    private Object m24398j() {
        return this.f12436a.getTag(f12435d);
    }

    /* renamed from: k */
    private void m24397k() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f12438f;
        if (onAttachStateChangeListener != null && !this.f12440h) {
            this.f12436a.addOnAttachStateChangeListener(onAttachStateChangeListener);
            this.f12440h = true;
        }
    }

    /* renamed from: l */
    private void m24396l() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f12438f;
        if (onAttachStateChangeListener != null && this.f12440h) {
            this.f12436a.removeOnAttachStateChangeListener(onAttachStateChangeListener);
            this.f12440h = false;
        }
    }

    /* compiled from: CustomViewTarget.java */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.request.a.f$a */
    /* loaded from: classes.dex */
    static final class C1963a {
        @Nullable
        @VisibleForTesting

        /* renamed from: a */
        static Integer f12442a;

        /* renamed from: c */
        private static final int f12443c = 0;

        /* renamed from: b */
        boolean f12444b;

        /* renamed from: d */
        private final View f12445d;

        /* renamed from: e */
        private final List<SizeReadyCallback> f12446e = new ArrayList();
        @Nullable

        /* renamed from: f */
        private ViewTreeObserver$OnPreDrawListenerC1964a f12447f;

        /* renamed from: a */
        private boolean m24394a(int i) {
            return i > 0 || i == Integer.MIN_VALUE;
        }

        C1963a(@NonNull View view) {
            this.f12445d = view;
        }

        /* renamed from: a */
        private static int m24391a(@NonNull Context context) {
            if (f12442a == null) {
                Display defaultDisplay = ((WindowManager) C1995k.m24189a((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f12442a = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f12442a.intValue();
        }

        /* renamed from: a */
        private void m24393a(int i, int i2) {
            Iterator it = new ArrayList(this.f12446e).iterator();
            while (it.hasNext()) {
                ((SizeReadyCallback) it.next()).mo24161a(i, i2);
            }
        }

        /* renamed from: a */
        void m24395a() {
            if (!this.f12446e.isEmpty()) {
                int d = m24385d();
                int c = m24386c();
                if (m24388b(d, c)) {
                    m24393a(d, c);
                    m24389b();
                }
            }
        }

        /* renamed from: a */
        void m24390a(@NonNull SizeReadyCallback oVar) {
            int d = m24385d();
            int c = m24386c();
            if (m24388b(d, c)) {
                oVar.mo24161a(d, c);
                return;
            }
            if (!this.f12446e.contains(oVar)) {
                this.f12446e.add(oVar);
            }
            if (this.f12447f == null) {
                ViewTreeObserver viewTreeObserver = this.f12445d.getViewTreeObserver();
                this.f12447f = new ViewTreeObserver$OnPreDrawListenerC1964a(this);
                viewTreeObserver.addOnPreDrawListener(this.f12447f);
            }
        }

        /* renamed from: b */
        void m24387b(@NonNull SizeReadyCallback oVar) {
            this.f12446e.remove(oVar);
        }

        /* renamed from: b */
        void m24389b() {
            ViewTreeObserver viewTreeObserver = this.f12445d.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f12447f);
            }
            this.f12447f = null;
            this.f12446e.clear();
        }

        /* renamed from: b */
        private boolean m24388b(int i, int i2) {
            return m24394a(i) && m24394a(i2);
        }

        /* renamed from: c */
        private int m24386c() {
            int paddingTop = this.f12445d.getPaddingTop() + this.f12445d.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.f12445d.getLayoutParams();
            return m24392a(this.f12445d.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
        }

        /* renamed from: d */
        private int m24385d() {
            int paddingLeft = this.f12445d.getPaddingLeft() + this.f12445d.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.f12445d.getLayoutParams();
            return m24392a(this.f12445d.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
        }

        /* renamed from: a */
        private int m24392a(int i, int i2, int i3) {
            int i4 = i2 - i3;
            if (i4 > 0) {
                return i4;
            }
            if (this.f12444b && this.f12445d.isLayoutRequested()) {
                return 0;
            }
            int i5 = i - i3;
            if (i5 > 0) {
                return i5;
            }
            if (this.f12445d.isLayoutRequested() || i2 != -2) {
                return 0;
            }
            if (Log.isLoggable(CustomViewTarget.f12434b, 4)) {
                Log.i(CustomViewTarget.f12434b, "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use .override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            return m24391a(this.f12445d.getContext());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: CustomViewTarget.java */
        /* renamed from: com.bumptech.glide.request.a.f$a$a */
        /* loaded from: classes.dex */
        public static final class ViewTreeObserver$OnPreDrawListenerC1964a implements ViewTreeObserver.OnPreDrawListener {

            /* renamed from: a */
            private final WeakReference<C1963a> f12448a;

            ViewTreeObserver$OnPreDrawListenerC1964a(@NonNull C1963a aVar) {
                this.f12448a = new WeakReference<>(aVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable(CustomViewTarget.f12434b, 2)) {
                    Log.v(CustomViewTarget.f12434b, "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                C1963a aVar = this.f12448a.get();
                if (aVar == null) {
                    return true;
                }
                aVar.m24395a();
                return true;
            }
        }
    }
}
