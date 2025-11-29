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
import androidx.annotation.CallSuper;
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

@Deprecated
/* renamed from: com.bumptech.glide.request.a.r */
/* loaded from: classes.dex */
public abstract class ViewTarget<T extends View, Z> extends BaseTarget<Z> {

    /* renamed from: b */
    private static final String f14215b = "ViewTarget";

    /* renamed from: d */
    private static boolean f14216d;

    /* renamed from: e */
    private static int f14217e = C2015R.C2017id.glide_custom_view_target_tag;

    /* renamed from: a */
    protected final T f14218a;

    /* renamed from: f */
    private final C2253a f14219f;
    @Nullable

    /* renamed from: g */
    private View.OnAttachStateChangeListener f14220g;

    /* renamed from: h */
    private boolean f14221h;

    /* renamed from: i */
    private boolean f14222i;

    public ViewTarget(@NonNull T t) {
        this.f14218a = (T) ((View) C2280k.m27322a(t));
        this.f14219f = new C2253a(t);
    }

    @Deprecated
    public ViewTarget(@NonNull T t, boolean z) {
        this(t);
        if (z) {
            m27499i();
        }
    }

    @NonNull
    /* renamed from: f */
    public final ViewTarget<T, Z> m27502f() {
        if (this.f14220g != null) {
            return this;
        }
        this.f14220g = new View.OnAttachStateChangeListener() { // from class: com.bumptech.glide.request.a.r.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                ViewTarget.this.m27501g();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                ViewTarget.this.m27500h();
            }
        };
        m27497k();
        return this;
    }

    /* renamed from: g */
    void m27501g() {
        Request a = mo27463a();
        if (a != null && a.mo27393f()) {
            a.mo27404a();
        }
    }

    /* renamed from: h */
    void m27500h() {
        Request a = mo27463a();
        if (a != null) {
            this.f14221h = true;
            a.mo27401b();
            this.f14221h = false;
        }
    }

    @NonNull
    /* renamed from: i */
    public final ViewTarget<T, Z> m27499i() {
        this.f14219f.f14226b = true;
        return this;
    }

    @Override // com.bumptech.glide.request.p155a.BaseTarget, com.bumptech.glide.request.p155a.Target
    @CallSuper
    /* renamed from: a */
    public void mo27462a(@Nullable Drawable drawable) {
        super.mo27462a(drawable);
        m27497k();
    }

    /* renamed from: k */
    private void m27497k() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f14220g;
        if (onAttachStateChangeListener != null && !this.f14222i) {
            this.f14218a.addOnAttachStateChangeListener(onAttachStateChangeListener);
            this.f14222i = true;
        }
    }

    /* renamed from: l */
    private void m27496l() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f14220g;
        if (onAttachStateChangeListener != null && this.f14222i) {
            this.f14218a.removeOnAttachStateChangeListener(onAttachStateChangeListener);
            this.f14222i = false;
        }
    }

    @NonNull
    /* renamed from: j */
    public T m27498j() {
        return this.f14218a;
    }

    @Override // com.bumptech.glide.request.p155a.Target
    @CallSuper
    /* renamed from: a */
    public void mo27461a(@NonNull SizeReadyCallback oVar) {
        this.f14219f.m27489a(oVar);
    }

    @Override // com.bumptech.glide.request.p155a.Target
    @CallSuper
    /* renamed from: b */
    public void mo27457b(@NonNull SizeReadyCallback oVar) {
        this.f14219f.m27486b(oVar);
    }

    @Override // com.bumptech.glide.request.p155a.BaseTarget, com.bumptech.glide.request.p155a.Target
    @CallSuper
    /* renamed from: c */
    public void mo27455c(@Nullable Drawable drawable) {
        super.mo27455c(drawable);
        this.f14219f.m27488b();
        if (!this.f14221h) {
            m27496l();
        }
    }

    @Override // com.bumptech.glide.request.p155a.BaseTarget, com.bumptech.glide.request.p155a.Target
    /* renamed from: a */
    public void mo27460a(@Nullable Request dVar) {
        m27503a((Object) dVar);
    }

    @Override // com.bumptech.glide.request.p155a.BaseTarget, com.bumptech.glide.request.p155a.Target
    @Nullable
    /* renamed from: a */
    public Request mo27463a() {
        Object m = m27495m();
        if (m == null) {
            return null;
        }
        if (m instanceof Request) {
            return (Request) m;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    public String toString() {
        return "Target for: " + this.f14218a;
    }

    /* renamed from: a */
    private void m27503a(@Nullable Object obj) {
        f14216d = true;
        this.f14218a.setTag(f14217e, obj);
    }

    @Nullable
    /* renamed from: m */
    private Object m27495m() {
        return this.f14218a.getTag(f14217e);
    }

    @Deprecated
    /* renamed from: a */
    public static void m27504a(int i) {
        if (!f14216d) {
            f14217e = i;
            return;
        }
        throw new IllegalArgumentException("You cannot set the tag id more than once or change the tag id after the first request has been made");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ViewTarget.java */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.request.a.r$a */
    /* loaded from: classes.dex */
    public static final class C2253a {
        @Nullable
        @VisibleForTesting

        /* renamed from: a */
        static Integer f14224a;

        /* renamed from: c */
        private static final int f14225c = 0;

        /* renamed from: b */
        boolean f14226b;

        /* renamed from: d */
        private final View f14227d;

        /* renamed from: e */
        private final List<SizeReadyCallback> f14228e = new ArrayList();
        @Nullable

        /* renamed from: f */
        private ViewTreeObserver$OnPreDrawListenerC2254a f14229f;

        /* renamed from: a */
        private boolean m27493a(int i) {
            return i > 0 || i == Integer.MIN_VALUE;
        }

        C2253a(@NonNull View view) {
            this.f14227d = view;
        }

        /* renamed from: a */
        private static int m27490a(@NonNull Context context) {
            if (f14224a == null) {
                Display defaultDisplay = ((WindowManager) C2280k.m27322a((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f14224a = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f14224a.intValue();
        }

        /* renamed from: a */
        private void m27492a(int i, int i2) {
            Iterator it = new ArrayList(this.f14228e).iterator();
            while (it.hasNext()) {
                ((SizeReadyCallback) it.next()).mo27294a(i, i2);
            }
        }

        /* renamed from: a */
        void m27494a() {
            if (!this.f14228e.isEmpty()) {
                int d = m27484d();
                int c = m27485c();
                if (m27487b(d, c)) {
                    m27492a(d, c);
                    m27488b();
                }
            }
        }

        /* renamed from: a */
        void m27489a(@NonNull SizeReadyCallback oVar) {
            int d = m27484d();
            int c = m27485c();
            if (m27487b(d, c)) {
                oVar.mo27294a(d, c);
                return;
            }
            if (!this.f14228e.contains(oVar)) {
                this.f14228e.add(oVar);
            }
            if (this.f14229f == null) {
                ViewTreeObserver viewTreeObserver = this.f14227d.getViewTreeObserver();
                this.f14229f = new ViewTreeObserver$OnPreDrawListenerC2254a(this);
                viewTreeObserver.addOnPreDrawListener(this.f14229f);
            }
        }

        /* renamed from: b */
        void m27486b(@NonNull SizeReadyCallback oVar) {
            this.f14228e.remove(oVar);
        }

        /* renamed from: b */
        void m27488b() {
            ViewTreeObserver viewTreeObserver = this.f14227d.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f14229f);
            }
            this.f14229f = null;
            this.f14228e.clear();
        }

        /* renamed from: b */
        private boolean m27487b(int i, int i2) {
            return m27493a(i) && m27493a(i2);
        }

        /* renamed from: c */
        private int m27485c() {
            int paddingTop = this.f14227d.getPaddingTop() + this.f14227d.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.f14227d.getLayoutParams();
            return m27491a(this.f14227d.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
        }

        /* renamed from: d */
        private int m27484d() {
            int paddingLeft = this.f14227d.getPaddingLeft() + this.f14227d.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.f14227d.getLayoutParams();
            return m27491a(this.f14227d.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
        }

        /* renamed from: a */
        private int m27491a(int i, int i2, int i3) {
            int i4 = i2 - i3;
            if (i4 > 0) {
                return i4;
            }
            if (this.f14226b && this.f14227d.isLayoutRequested()) {
                return 0;
            }
            int i5 = i - i3;
            if (i5 > 0) {
                return i5;
            }
            if (this.f14227d.isLayoutRequested() || i2 != -2) {
                return 0;
            }
            if (Log.isLoggable(ViewTarget.f14215b, 4)) {
                Log.i(ViewTarget.f14215b, "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            return m27490a(this.f14227d.getContext());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: ViewTarget.java */
        /* renamed from: com.bumptech.glide.request.a.r$a$a */
        /* loaded from: classes.dex */
        public static final class ViewTreeObserver$OnPreDrawListenerC2254a implements ViewTreeObserver.OnPreDrawListener {

            /* renamed from: a */
            private final WeakReference<C2253a> f14230a;

            ViewTreeObserver$OnPreDrawListenerC2254a(@NonNull C2253a aVar) {
                this.f14230a = new WeakReference<>(aVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable(ViewTarget.f14215b, 2)) {
                    Log.v(ViewTarget.f14215b, "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                C2253a aVar = this.f14230a.get();
                if (aVar == null) {
                    return true;
                }
                aVar.m27494a();
                return true;
            }
        }
    }
}
