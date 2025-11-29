package com.bumptech.glide.p296r.p297j;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import com.bumptech.glide.C3522i;
import com.bumptech.glide.p296r.AbstractC3981c;
import com.bumptech.glide.p300t.C4029j;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@Deprecated
/* renamed from: com.bumptech.glide.r.j.j */
/* loaded from: classes.dex */
public abstract class AbstractC4000j<T extends View, Z> extends AbstractC3990a<Z> {

    /* renamed from: a */
    private static boolean f15096a;

    /* renamed from: b */
    private static int f15097b = C3522i.f14060a;

    /* renamed from: c */
    protected final T f15098c;

    /* renamed from: d */
    private final C4001a f15099d;

    /* renamed from: e */
    private View.OnAttachStateChangeListener f15100e;

    /* renamed from: f */
    private boolean f15101f;

    /* renamed from: g */
    private boolean f15102g;

    /* renamed from: com.bumptech.glide.r.j.j$a */
    /* loaded from: classes.dex */
    public static final class C4001a {

        /* renamed from: a */
        static Integer f15103a;

        /* renamed from: b */
        private final View f15104b;

        /* renamed from: c */
        private final List<AbstractC3998h> f15105c = new ArrayList();

        /* renamed from: d */
        boolean f15106d;

        /* renamed from: e */
        private ViewTreeObserver$OnPreDrawListenerC4002a f15107e;

        /* renamed from: com.bumptech.glide.r.j.j$a$a */
        /* loaded from: classes.dex */
        public static final class ViewTreeObserver$OnPreDrawListenerC4002a implements ViewTreeObserver.OnPreDrawListener {

            /* renamed from: a */
            private final WeakReference<C4001a> f15108a;

            ViewTreeObserver$OnPreDrawListenerC4002a(C4001a c4001a) {
                this.f15108a = new WeakReference<>(c4001a);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable("ViewTarget", 2)) {
                    Log.v("ViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                C4001a c4001a = this.f15108a.get();
                if (c4001a != null) {
                    c4001a.m13932a();
                    return true;
                }
                return true;
            }
        }

        C4001a(View view) {
            this.f15104b = view;
        }

        /* renamed from: c */
        private static int m13930c(Context context) {
            if (f15103a == null) {
                Display defaultDisplay = ((WindowManager) C4029j.m13872d((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f15103a = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f15103a.intValue();
        }

        /* renamed from: e */
        private int m13928e(int i, int i2, int i3) {
            int i4 = i2 - i3;
            if (i4 > 0) {
                return i4;
            }
            if (this.f15106d && this.f15104b.isLayoutRequested()) {
                return 0;
            }
            int i5 = i - i3;
            if (i5 > 0) {
                return i5;
            }
            if (this.f15104b.isLayoutRequested() || i2 != -2) {
                return 0;
            }
            if (Log.isLoggable("ViewTarget", 4)) {
                Log.i("ViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            return m13930c(this.f15104b.getContext());
        }

        /* renamed from: f */
        private int m13927f() {
            int paddingTop = this.f15104b.getPaddingTop() + this.f15104b.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.f15104b.getLayoutParams();
            return m13928e(this.f15104b.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
        }

        /* renamed from: g */
        private int m13926g() {
            int paddingLeft = this.f15104b.getPaddingLeft() + this.f15104b.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.f15104b.getLayoutParams();
            return m13928e(this.f15104b.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
        }

        /* renamed from: h */
        private boolean m13925h(int i) {
            return i > 0 || i == Integer.MIN_VALUE;
        }

        /* renamed from: i */
        private boolean m13924i(int i, int i2) {
            return m13925h(i) && m13925h(i2);
        }

        /* renamed from: j */
        private void m13923j(int i, int i2) {
            Iterator it = new ArrayList(this.f15105c).iterator();
            while (it.hasNext()) {
                ((AbstractC3998h) it.next()).mo13945e(i, i2);
            }
        }

        /* renamed from: a */
        void m13932a() {
            if (this.f15105c.isEmpty()) {
                return;
            }
            int m13926g = m13926g();
            int m13927f = m13927f();
            if (!m13924i(m13926g, m13927f)) {
                return;
            }
            m13923j(m13926g, m13927f);
            m13931b();
        }

        /* renamed from: b */
        void m13931b() {
            ViewTreeObserver viewTreeObserver = this.f15104b.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f15107e);
            }
            this.f15107e = null;
            this.f15105c.clear();
        }

        /* renamed from: d */
        void m13929d(AbstractC3998h abstractC3998h) {
            int m13926g = m13926g();
            int m13927f = m13927f();
            if (m13924i(m13926g, m13927f)) {
                abstractC3998h.mo13945e(m13926g, m13927f);
                return;
            }
            if (!this.f15105c.contains(abstractC3998h)) {
                this.f15105c.add(abstractC3998h);
            }
            if (this.f15107e != null) {
                return;
            }
            ViewTreeObserver viewTreeObserver = this.f15104b.getViewTreeObserver();
            ViewTreeObserver$OnPreDrawListenerC4002a viewTreeObserver$OnPreDrawListenerC4002a = new ViewTreeObserver$OnPreDrawListenerC4002a(this);
            this.f15107e = viewTreeObserver$OnPreDrawListenerC4002a;
            viewTreeObserver.addOnPreDrawListener(viewTreeObserver$OnPreDrawListenerC4002a);
        }

        /* renamed from: k */
        void m13922k(AbstractC3998h abstractC3998h) {
            this.f15105c.remove(abstractC3998h);
        }
    }

    public AbstractC4000j(T t) {
        this.f15098c = (T) C4029j.m13872d(t);
        this.f15099d = new C4001a(t);
    }

    /* renamed from: m */
    private Object m13936m() {
        return this.f15098c.getTag(f15097b);
    }

    /* renamed from: n */
    private void m13935n() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f15100e;
        if (onAttachStateChangeListener == null || this.f15102g) {
            return;
        }
        this.f15098c.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f15102g = true;
    }

    /* renamed from: o */
    private void m13934o() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f15100e;
        if (onAttachStateChangeListener == null || !this.f15102g) {
            return;
        }
        this.f15098c.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f15102g = false;
    }

    /* renamed from: p */
    private void m13933p(Object obj) {
        f15096a = true;
        this.f15098c.setTag(f15097b, obj);
    }

    @Override // com.bumptech.glide.p296r.p297j.AbstractC3999i
    /* renamed from: c */
    public void mo13942c(AbstractC3998h abstractC3998h) {
        this.f15099d.m13922k(abstractC3998h);
    }

    @Override // com.bumptech.glide.p296r.p297j.AbstractC3999i
    /* renamed from: e */
    public void mo13941e(AbstractC3981c abstractC3981c) {
        m13933p(abstractC3981c);
    }

    @Override // com.bumptech.glide.p296r.p297j.AbstractC3990a, com.bumptech.glide.p296r.p297j.AbstractC3999i
    /* renamed from: i */
    public void mo13940i(Drawable drawable) {
        super.mo13940i(drawable);
        m13935n();
    }

    @Override // com.bumptech.glide.p296r.p297j.AbstractC3999i
    /* renamed from: j */
    public AbstractC3981c mo13939j() {
        Object m13936m = m13936m();
        if (m13936m != null) {
            if (!(m13936m instanceof AbstractC3981c)) {
                throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
            }
            return (AbstractC3981c) m13936m;
        }
        return null;
    }

    @Override // com.bumptech.glide.p296r.p297j.AbstractC3990a, com.bumptech.glide.p296r.p297j.AbstractC3999i
    /* renamed from: k */
    public void mo13938k(Drawable drawable) {
        super.mo13938k(drawable);
        this.f15099d.m13931b();
        if (!this.f15101f) {
            m13934o();
        }
    }

    @Override // com.bumptech.glide.p296r.p297j.AbstractC3999i
    /* renamed from: l */
    public void mo13937l(AbstractC3998h abstractC3998h) {
        this.f15099d.m13929d(abstractC3998h);
    }

    public String toString() {
        return "Target for: " + this.f15098c;
    }
}
