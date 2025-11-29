package com.bumptech.glide.p292r.p293j;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import com.bumptech.glide.C3431i;
import com.bumptech.glide.p292r.AbstractC3890c;
import com.bumptech.glide.p296t.C3938j;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@Deprecated
/* renamed from: com.bumptech.glide.r.j.j */
/* loaded from: classes.dex */
public abstract class AbstractC3909j<T extends View, Z> extends AbstractC3899a<Z> {

    /* renamed from: a */
    private static boolean f14917a;

    /* renamed from: b */
    private static int f14918b = C3431i.f13881a;

    /* renamed from: c */
    protected final T f14919c;

    /* renamed from: d */
    private final C3910a f14920d;

    /* renamed from: e */
    private View.OnAttachStateChangeListener f14921e;

    /* renamed from: f */
    private boolean f14922f;

    /* renamed from: g */
    private boolean f14923g;

    /* renamed from: com.bumptech.glide.r.j.j$a */
    /* loaded from: classes.dex */
    public static final class C3910a {

        /* renamed from: a */
        static Integer f14924a;

        /* renamed from: b */
        private final View f14925b;

        /* renamed from: c */
        private final List<AbstractC3907h> f14926c = new ArrayList();

        /* renamed from: d */
        boolean f14927d;

        /* renamed from: e */
        private ViewTreeObserver$OnPreDrawListenerC3911a f14928e;

        /* renamed from: com.bumptech.glide.r.j.j$a$a */
        /* loaded from: classes.dex */
        public static final class ViewTreeObserver$OnPreDrawListenerC3911a implements ViewTreeObserver.OnPreDrawListener {

            /* renamed from: a */
            private final WeakReference<C3910a> f14929a;

            ViewTreeObserver$OnPreDrawListenerC3911a(C3910a c3910a) {
                this.f14929a = new WeakReference<>(c3910a);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable("ViewTarget", 2)) {
                    Log.v("ViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                C3910a c3910a = this.f14929a.get();
                if (c3910a != null) {
                    c3910a.mo13690a();
                    return true;
                }
                return true;
            }
        }

        C3910a(View view) {
            this.f14925b = view;
        }

        /* renamed from: c */
        private static int m17375c(Context context) {
            if (f14924a == null) {
                Display defaultDisplay = ((WindowManager) C3938j.m17439d((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f14924a = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f14924a.intValue();
        }

        /* renamed from: e */
        private int m17376e(int i, int i2, int i3) {
            int i4 = i2 - i3;
            if (i4 > 0) {
                return i4;
            }
            if (this.f14927d && this.f14925b.isLayoutRequested()) {
                return 0;
            }
            int i5 = i - i3;
            if (i5 > 0) {
                return i5;
            }
            if (this.f14925b.isLayoutRequested() || i2 != -2) {
                return 0;
            }
            if (Log.isLoggable("ViewTarget", 4)) {
                Log.i("ViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            return m17375c(this.f14925b.getContext());
        }

        /* renamed from: f */
        private int m17377f() {
            int paddingTop = this.f14925b.getPaddingTop() + this.f14925b.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.f14925b.getLayoutParams();
            return m17376e(this.f14925b.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
        }

        /* renamed from: g */
        private int m17378g() {
            int paddingLeft = this.f14925b.getPaddingLeft() + this.f14925b.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.f14925b.getLayoutParams();
            return m17376e(this.f14925b.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
        }

        /* renamed from: h */
        private boolean m17379h(int i) {
            return i > 0 || i == Integer.MIN_VALUE;
        }

        /* renamed from: i */
        private boolean m17380i(int i, int i2) {
            return m17379h(i) && m17379h(i2);
        }

        /* renamed from: j */
        private void m17381j(int i, int i2) {
            Iterator it = new ArrayList(this.f14926c).iterator();
            while (it.hasNext()) {
                ((AbstractC3907h) it.next()).mo13673e(i, i2);
            }
        }

        /* renamed from: a */
        void mo13690a() {
            if (this.f14926c.isEmpty()) {
                return;
            }
            int m17378g = m17378g();
            int m17377f = m17377f();
            if (!m17380i(m17378g, m17377f)) {
                return;
            }
            m17381j(m17378g, m17377f);
            mo13691b();
        }

        /* renamed from: b */
        void mo13691b() {
            ViewTreeObserver viewTreeObserver = this.f14925b.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f14928e);
            }
            this.f14928e = null;
            this.f14926c.clear();
        }

        /* renamed from: d */
        void mo13692d(AbstractC3907h abstractC3907h) {
            int m17378g = m17378g();
            int m17377f = m17377f();
            if (m17380i(m17378g, m17377f)) {
                abstractC3907h.mo13673e(m17378g, m17377f);
                return;
            }
            if (!this.f14926c.contains(abstractC3907h)) {
                this.f14926c.add(abstractC3907h);
            }
            if (this.f14928e != null) {
                return;
            }
            ViewTreeObserver viewTreeObserver = this.f14925b.getViewTreeObserver();
            ViewTreeObserver$OnPreDrawListenerC3911a viewTreeObserver$OnPreDrawListenerC3911a = new ViewTreeObserver$OnPreDrawListenerC3911a(this);
            this.f14928e = viewTreeObserver$OnPreDrawListenerC3911a;
            viewTreeObserver.addOnPreDrawListener(viewTreeObserver$OnPreDrawListenerC3911a);
        }

        /* renamed from: k */
        void mo13693k(AbstractC3907h abstractC3907h) {
            this.f14926c.remove(abstractC3907h);
        }
    }

    public AbstractC3909j(T t) {
        this.f14919c = (T) C3938j.m17439d(t);
        this.f14920d = new C3910a(t);
    }

    /* renamed from: m */
    private Object m17365m() {
        return this.f14919c.getTag(f14918b);
    }

    /* renamed from: n */
    private void m17366n() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f14921e;
        if (onAttachStateChangeListener == null || this.f14923g) {
            return;
        }
        this.f14919c.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f14923g = true;
    }

    /* renamed from: o */
    private void m17367o() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f14921e;
        if (onAttachStateChangeListener == null || !this.f14923g) {
            return;
        }
        this.f14919c.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f14923g = false;
    }

    /* renamed from: p */
    private void m17368p(Object obj) {
        f14917a = true;
        this.f14919c.setTag(f14918b, obj);
    }

    @Override // com.bumptech.glide.p292r.p293j.AbstractC3908i
    /* renamed from: c */
    public void mo13679c(AbstractC3907h abstractC3907h) {
        this.f14920d.mo13693k(abstractC3907h);
    }

    @Override // com.bumptech.glide.p292r.p293j.AbstractC3908i
    /* renamed from: e */
    public void mo13680e(AbstractC3890c abstractC3890c) {
        m17368p(abstractC3890c);
    }

    @Override // com.bumptech.glide.p292r.p293j.AbstractC3899a, com.bumptech.glide.p292r.p293j.AbstractC3908i
    /* renamed from: i */
    public void mo13676i(Drawable drawable) {
        super.mo13676i(drawable);
        m17366n();
    }

    @Override // com.bumptech.glide.p292r.p293j.AbstractC3908i
    /* renamed from: j */
    public AbstractC3890c mo13681j() {
        Object m17365m = m17365m();
        if (m17365m != null) {
            if (!(m17365m instanceof AbstractC3890c)) {
                throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
            }
            return (AbstractC3890c) m17365m;
        }
        return null;
    }

    @Override // com.bumptech.glide.p292r.p293j.AbstractC3899a, com.bumptech.glide.p292r.p293j.AbstractC3908i
    /* renamed from: k */
    public void mo12864k(Drawable drawable) {
        super.mo12864k(drawable);
        this.f14920d.mo13691b();
        if (!this.f14922f) {
            m17367o();
        }
    }

    @Override // com.bumptech.glide.p292r.p293j.AbstractC3908i
    /* renamed from: l */
    public void mo13682l(AbstractC3907h abstractC3907h) {
        this.f14920d.mo13692d(abstractC3907h);
    }

    public String toString() {
        return "Target for: " + this.f14919c;
    }
}
