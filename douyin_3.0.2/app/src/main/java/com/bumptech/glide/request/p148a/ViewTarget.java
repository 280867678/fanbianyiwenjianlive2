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
import androidx.annotation.CallSuper;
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

@Deprecated
/* renamed from: com.bumptech.glide.request.a.r */
/* loaded from: classes.dex */
public abstract class ViewTarget<T extends View, Z> extends BaseTarget<Z> {

    /* renamed from: b */
    private static final String f12471b = "ViewTarget";

    /* renamed from: d */
    private static boolean f12472d;

    /* renamed from: e */
    private static int f12473e = C1731R.C1733id.glide_custom_view_target_tag;

    /* renamed from: a */
    protected final T f12474a;

    /* renamed from: f */
    private final C1968a f12475f;
    @Nullable

    /* renamed from: g */
    private View.OnAttachStateChangeListener f12476g;

    /* renamed from: h */
    private boolean f12477h;

    /* renamed from: i */
    private boolean f12478i;

    public ViewTarget(@NonNull T t) {
        this.f12474a = (T) ((View) C1995k.m24189a(t));
        this.f12475f = new C1968a(t);
    }

    @Deprecated
    public ViewTarget(@NonNull T t, boolean z) {
        this(t);
        if (z) {
            m24366i();
        }
    }

    @NonNull
    /* renamed from: f */
    public final ViewTarget<T, Z> m24369f() {
        if (this.f12476g != null) {
            return this;
        }
        this.f12476g = new View.OnAttachStateChangeListener() { // from class: com.bumptech.glide.request.a.r.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                ViewTarget.this.m24368g();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                ViewTarget.this.m24367h();
            }
        };
        m24364k();
        return this;
    }

    /* renamed from: g */
    void m24368g() {
        Request a = mo24330a();
        if (a != null && a.mo24260f()) {
            a.mo24271a();
        }
    }

    /* renamed from: h */
    void m24367h() {
        Request a = mo24330a();
        if (a != null) {
            this.f12477h = true;
            a.mo24268b();
            this.f12477h = false;
        }
    }

    @NonNull
    /* renamed from: i */
    public final ViewTarget<T, Z> m24366i() {
        this.f12475f.f12482b = true;
        return this;
    }

    @Override // com.bumptech.glide.request.p148a.BaseTarget, com.bumptech.glide.request.p148a.Target
    @CallSuper
    /* renamed from: a */
    public void mo24329a(@Nullable Drawable drawable) {
        super.mo24329a(drawable);
        m24364k();
    }

    /* renamed from: k */
    private void m24364k() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f12476g;
        if (onAttachStateChangeListener != null && !this.f12478i) {
            this.f12474a.addOnAttachStateChangeListener(onAttachStateChangeListener);
            this.f12478i = true;
        }
    }

    /* renamed from: l */
    private void m24363l() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f12476g;
        if (onAttachStateChangeListener != null && this.f12478i) {
            this.f12474a.removeOnAttachStateChangeListener(onAttachStateChangeListener);
            this.f12478i = false;
        }
    }

    @NonNull
    /* renamed from: j */
    public T m24365j() {
        return this.f12474a;
    }

    @Override // com.bumptech.glide.request.p148a.Target
    @CallSuper
    /* renamed from: a */
    public void mo24328a(@NonNull SizeReadyCallback oVar) {
        this.f12475f.m24356a(oVar);
    }

    @Override // com.bumptech.glide.request.p148a.Target
    @CallSuper
    /* renamed from: b */
    public void mo24324b(@NonNull SizeReadyCallback oVar) {
        this.f12475f.m24353b(oVar);
    }

    @Override // com.bumptech.glide.request.p148a.BaseTarget, com.bumptech.glide.request.p148a.Target
    @CallSuper
    /* renamed from: c */
    public void mo24322c(@Nullable Drawable drawable) {
        super.mo24322c(drawable);
        this.f12475f.m24355b();
        if (!this.f12477h) {
            m24363l();
        }
    }

    @Override // com.bumptech.glide.request.p148a.BaseTarget, com.bumptech.glide.request.p148a.Target
    /* renamed from: a */
    public void mo24327a(@Nullable Request dVar) {
        m24370a((Object) dVar);
    }

    @Override // com.bumptech.glide.request.p148a.BaseTarget, com.bumptech.glide.request.p148a.Target
    @Nullable
    /* renamed from: a */
    public Request mo24330a() {
        Object m = m24362m();
        if (m == null) {
            return null;
        }
        if (m instanceof Request) {
            return (Request) m;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    public String toString() {
        return "Target for: " + this.f12474a;
    }

    /* renamed from: a */
    private void m24370a(@Nullable Object obj) {
        f12472d = true;
        this.f12474a.setTag(f12473e, obj);
    }

    @Nullable
    /* renamed from: m */
    private Object m24362m() {
        return this.f12474a.getTag(f12473e);
    }

    @Deprecated
    /* renamed from: a */
    public static void m24371a(int i) {
        if (!f12472d) {
            f12473e = i;
            return;
        }
        throw new IllegalArgumentException("You cannot set the tag id more than once or change the tag id after the first request has been made");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ViewTarget.java */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.request.a.r$a */
    /* loaded from: classes.dex */
    public static final class C1968a {
        @Nullable
        @VisibleForTesting

        /* renamed from: a */
        static Integer f12480a;

        /* renamed from: c */
        private static final int f12481c = 0;

        /* renamed from: b */
        boolean f12482b;

        /* renamed from: d */
        private final View f12483d;

        /* renamed from: e */
        private final List<SizeReadyCallback> f12484e = new ArrayList();
        @Nullable

        /* renamed from: f */
        private ViewTreeObserver$OnPreDrawListenerC1969a f12485f;

        /* renamed from: a */
        private boolean m24360a(int i) {
            return i > 0 || i == Integer.MIN_VALUE;
        }

        C1968a(@NonNull View view) {
            this.f12483d = view;
        }

        /* renamed from: a */
        private static int m24357a(@NonNull Context context) {
            if (f12480a == null) {
                Display defaultDisplay = ((WindowManager) C1995k.m24189a((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f12480a = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f12480a.intValue();
        }

        /* renamed from: a */
        private void m24359a(int i, int i2) {
            Iterator it = new ArrayList(this.f12484e).iterator();
            while (it.hasNext()) {
                ((SizeReadyCallback) it.next()).mo24161a(i, i2);
            }
        }

        /* renamed from: a */
        void m24361a() {
            if (!this.f12484e.isEmpty()) {
                int d = m24351d();
                int c = m24352c();
                if (m24354b(d, c)) {
                    m24359a(d, c);
                    m24355b();
                }
            }
        }

        /* renamed from: a */
        void m24356a(@NonNull SizeReadyCallback oVar) {
            int d = m24351d();
            int c = m24352c();
            if (m24354b(d, c)) {
                oVar.mo24161a(d, c);
                return;
            }
            if (!this.f12484e.contains(oVar)) {
                this.f12484e.add(oVar);
            }
            if (this.f12485f == null) {
                ViewTreeObserver viewTreeObserver = this.f12483d.getViewTreeObserver();
                this.f12485f = new ViewTreeObserver$OnPreDrawListenerC1969a(this);
                viewTreeObserver.addOnPreDrawListener(this.f12485f);
            }
        }

        /* renamed from: b */
        void m24353b(@NonNull SizeReadyCallback oVar) {
            this.f12484e.remove(oVar);
        }

        /* renamed from: b */
        void m24355b() {
            ViewTreeObserver viewTreeObserver = this.f12483d.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f12485f);
            }
            this.f12485f = null;
            this.f12484e.clear();
        }

        /* renamed from: b */
        private boolean m24354b(int i, int i2) {
            return m24360a(i) && m24360a(i2);
        }

        /* renamed from: c */
        private int m24352c() {
            int paddingTop = this.f12483d.getPaddingTop() + this.f12483d.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.f12483d.getLayoutParams();
            return m24358a(this.f12483d.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
        }

        /* renamed from: d */
        private int m24351d() {
            int paddingLeft = this.f12483d.getPaddingLeft() + this.f12483d.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.f12483d.getLayoutParams();
            return m24358a(this.f12483d.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
        }

        /* renamed from: a */
        private int m24358a(int i, int i2, int i3) {
            int i4 = i2 - i3;
            if (i4 > 0) {
                return i4;
            }
            if (this.f12482b && this.f12483d.isLayoutRequested()) {
                return 0;
            }
            int i5 = i - i3;
            if (i5 > 0) {
                return i5;
            }
            if (this.f12483d.isLayoutRequested() || i2 != -2) {
                return 0;
            }
            if (Log.isLoggable(ViewTarget.f12471b, 4)) {
                Log.i(ViewTarget.f12471b, "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            return m24357a(this.f12483d.getContext());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: ViewTarget.java */
        /* renamed from: com.bumptech.glide.request.a.r$a$a */
        /* loaded from: classes.dex */
        public static final class ViewTreeObserver$OnPreDrawListenerC1969a implements ViewTreeObserver.OnPreDrawListener {

            /* renamed from: a */
            private final WeakReference<C1968a> f12486a;

            ViewTreeObserver$OnPreDrawListenerC1969a(@NonNull C1968a aVar) {
                this.f12486a = new WeakReference<>(aVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable(ViewTarget.f12471b, 2)) {
                    Log.v(ViewTarget.f12471b, "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                C1968a aVar = this.f12486a.get();
                if (aVar == null) {
                    return true;
                }
                aVar.m24361a();
                return true;
            }
        }
    }
}
