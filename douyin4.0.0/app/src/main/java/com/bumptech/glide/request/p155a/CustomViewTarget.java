package com.bumptech.glide.request.p155a;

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
import com.bumptech.glide.C2015R;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.util.C2280k;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.bumptech.glide.request.a.f */
/* loaded from: classes.dex */
public abstract class CustomViewTarget<T extends View, Z> implements Target<Z> {

    /* renamed from: b */
    private static final String f14178b = "CustomViewTarget";
    @IdRes

    /* renamed from: d */
    private static final int f14179d = C2015R.C2017id.glide_custom_view_target_tag;

    /* renamed from: a */
    protected final T f14180a;

    /* renamed from: e */
    private final C2248a f14181e;
    @Nullable

    /* renamed from: f */
    private View.OnAttachStateChangeListener f14182f;

    /* renamed from: g */
    private boolean f14183g;

    /* renamed from: h */
    private boolean f14184h;

    @Deprecated
    /* renamed from: a */
    public final CustomViewTarget<T, Z> m27539a(@IdRes int i) {
        return this;
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: b */
    public void mo27458b() {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: c */
    public void mo27456c() {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: d */
    public void mo27454d() {
    }

    /* renamed from: d */
    protected abstract void mo27291d(@Nullable Drawable drawable);

    /* renamed from: e */
    protected void m27536e(@Nullable Drawable drawable) {
    }

    public CustomViewTarget(@NonNull T t) {
        this.f14180a = (T) ((View) C2280k.m27322a(t));
        this.f14181e = new C2248a(t);
    }

    @NonNull
    /* renamed from: e */
    public final CustomViewTarget<T, Z> m27537e() {
        this.f14181e.f14188b = true;
        return this;
    }

    @NonNull
    /* renamed from: f */
    public final CustomViewTarget<T, Z> m27535f() {
        if (this.f14182f != null) {
            return this;
        }
        this.f14182f = new View.OnAttachStateChangeListener() { // from class: com.bumptech.glide.request.a.f.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                CustomViewTarget.this.m27533h();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                CustomViewTarget.this.m27532i();
            }
        };
        m27530k();
        return this;
    }

    @NonNull
    /* renamed from: g */
    public final T m27534g() {
        return this.f14180a;
    }

    @Override // com.bumptech.glide.request.p155a.Target
    /* renamed from: a */
    public final void mo27461a(@NonNull SizeReadyCallback oVar) {
        this.f14181e.m27523a(oVar);
    }

    @Override // com.bumptech.glide.request.p155a.Target
    /* renamed from: b */
    public final void mo27457b(@NonNull SizeReadyCallback oVar) {
        this.f14181e.m27520b(oVar);
    }

    @Override // com.bumptech.glide.request.p155a.Target
    /* renamed from: a */
    public final void mo27462a(@Nullable Drawable drawable) {
        m27530k();
        m27536e(drawable);
    }

    @Override // com.bumptech.glide.request.p155a.Target
    /* renamed from: c */
    public final void mo27455c(@Nullable Drawable drawable) {
        this.f14181e.m27522b();
        mo27291d(drawable);
        if (!this.f14183g) {
            m27529l();
        }
    }

    @Override // com.bumptech.glide.request.p155a.Target
    /* renamed from: a */
    public final void mo27460a(@Nullable Request dVar) {
        m27538a((Object) dVar);
    }

    @Override // com.bumptech.glide.request.p155a.Target
    @Nullable
    /* renamed from: a */
    public final Request mo27463a() {
        Object j = m27531j();
        if (j == null) {
            return null;
        }
        if (j instanceof Request) {
            return (Request) j;
        }
        throw new IllegalArgumentException("You must not pass non-R.id ids to setTag(id)");
    }

    public String toString() {
        return "Target for: " + this.f14180a;
    }

    /* renamed from: h */
    final void m27533h() {
        Request a = mo27463a();
        if (a != null && a.mo27393f()) {
            a.mo27404a();
        }
    }

    /* renamed from: i */
    final void m27532i() {
        Request a = mo27463a();
        if (a != null) {
            this.f14183g = true;
            a.mo27401b();
            this.f14183g = false;
        }
    }

    /* renamed from: a */
    private void m27538a(@Nullable Object obj) {
        this.f14180a.setTag(f14179d, obj);
    }

    @Nullable
    /* renamed from: j */
    private Object m27531j() {
        return this.f14180a.getTag(f14179d);
    }

    /* renamed from: k */
    private void m27530k() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f14182f;
        if (onAttachStateChangeListener != null && !this.f14184h) {
            this.f14180a.addOnAttachStateChangeListener(onAttachStateChangeListener);
            this.f14184h = true;
        }
    }

    /* renamed from: l */
    private void m27529l() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f14182f;
        if (onAttachStateChangeListener != null && this.f14184h) {
            this.f14180a.removeOnAttachStateChangeListener(onAttachStateChangeListener);
            this.f14184h = false;
        }
    }

    /* compiled from: CustomViewTarget.java */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.request.a.f$a */
    /* loaded from: classes.dex */
    static final class C2248a {
        @Nullable
        @VisibleForTesting

        /* renamed from: a */
        static Integer f14186a;

        /* renamed from: c */
        private static final int f14187c = 0;

        /* renamed from: b */
        boolean f14188b;

        /* renamed from: d */
        private final View f14189d;

        /* renamed from: e */
        private final List<SizeReadyCallback> f14190e = new ArrayList();
        @Nullable

        /* renamed from: f */
        private ViewTreeObserver$OnPreDrawListenerC2249a f14191f;

        /* renamed from: a */
        private boolean m27527a(int i) {
            return i > 0 || i == Integer.MIN_VALUE;
        }

        C2248a(@NonNull View view) {
            this.f14189d = view;
        }

        /* renamed from: a */
        private static int m27524a(@NonNull Context context) {
            if (f14186a == null) {
                Display defaultDisplay = ((WindowManager) C2280k.m27322a((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f14186a = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f14186a.intValue();
        }

        /* renamed from: a */
        private void m27526a(int i, int i2) {
            Iterator it = new ArrayList(this.f14190e).iterator();
            while (it.hasNext()) {
                ((SizeReadyCallback) it.next()).mo27294a(i, i2);
            }
        }

        /* renamed from: a */
        void m27528a() {
            if (!this.f14190e.isEmpty()) {
                int d = m27518d();
                int c = m27519c();
                if (m27521b(d, c)) {
                    m27526a(d, c);
                    m27522b();
                }
            }
        }

        /* renamed from: a */
        void m27523a(@NonNull SizeReadyCallback oVar) {
            int d = m27518d();
            int c = m27519c();
            if (m27521b(d, c)) {
                oVar.mo27294a(d, c);
                return;
            }
            if (!this.f14190e.contains(oVar)) {
                this.f14190e.add(oVar);
            }
            if (this.f14191f == null) {
                ViewTreeObserver viewTreeObserver = this.f14189d.getViewTreeObserver();
                this.f14191f = new ViewTreeObserver$OnPreDrawListenerC2249a(this);
                viewTreeObserver.addOnPreDrawListener(this.f14191f);
            }
        }

        /* renamed from: b */
        void m27520b(@NonNull SizeReadyCallback oVar) {
            this.f14190e.remove(oVar);
        }

        /* renamed from: b */
        void m27522b() {
            ViewTreeObserver viewTreeObserver = this.f14189d.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f14191f);
            }
            this.f14191f = null;
            this.f14190e.clear();
        }

        /* renamed from: b */
        private boolean m27521b(int i, int i2) {
            return m27527a(i) && m27527a(i2);
        }

        /* renamed from: c */
        private int m27519c() {
            int paddingTop = this.f14189d.getPaddingTop() + this.f14189d.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.f14189d.getLayoutParams();
            return m27525a(this.f14189d.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
        }

        /* renamed from: d */
        private int m27518d() {
            int paddingLeft = this.f14189d.getPaddingLeft() + this.f14189d.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.f14189d.getLayoutParams();
            return m27525a(this.f14189d.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
        }

        /* renamed from: a */
        private int m27525a(int i, int i2, int i3) {
            int i4 = i2 - i3;
            if (i4 > 0) {
                return i4;
            }
            if (this.f14188b && this.f14189d.isLayoutRequested()) {
                return 0;
            }
            int i5 = i - i3;
            if (i5 > 0) {
                return i5;
            }
            if (this.f14189d.isLayoutRequested() || i2 != -2) {
                return 0;
            }
            if (Log.isLoggable(CustomViewTarget.f14178b, 4)) {
                Log.i(CustomViewTarget.f14178b, "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use .override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            return m27524a(this.f14189d.getContext());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: CustomViewTarget.java */
        /* renamed from: com.bumptech.glide.request.a.f$a$a */
        /* loaded from: classes.dex */
        public static final class ViewTreeObserver$OnPreDrawListenerC2249a implements ViewTreeObserver.OnPreDrawListener {

            /* renamed from: a */
            private final WeakReference<C2248a> f14192a;

            ViewTreeObserver$OnPreDrawListenerC2249a(@NonNull C2248a aVar) {
                this.f14192a = new WeakReference<>(aVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable(CustomViewTarget.f14178b, 2)) {
                    Log.v(CustomViewTarget.f14178b, "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                C2248a aVar = this.f14192a.get();
                if (aVar == null) {
                    return true;
                }
                aVar.m27528a();
                return true;
            }
        }
    }
}
