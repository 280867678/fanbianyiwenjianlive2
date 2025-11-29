package com.bumptech.glide.p291r.p292j;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import com.bumptech.glide.C3449i;
import com.bumptech.glide.p291r.AbstractC3908c;
import com.bumptech.glide.p295t.C3956j;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@Deprecated
/* renamed from: com.bumptech.glide.r.j.j */
/* loaded from: classes.dex */
public abstract class AbstractC3927j<T extends View, Z> extends AbstractC3917a<Z> {

    /* renamed from: a */
    private static boolean f14923a;

    /* renamed from: b */
    private static int f14924b = C3449i.f13887a;

    /* renamed from: c */
    protected final T f14925c;

    /* renamed from: d */
    private final C3928a f14926d;

    /* renamed from: e */
    private View.OnAttachStateChangeListener f14927e;

    /* renamed from: f */
    private boolean f14928f;

    /* renamed from: g */
    private boolean f14929g;

    /* renamed from: com.bumptech.glide.r.j.j$a */
    /* loaded from: classes.dex */
    public static final class C3928a {

        /* renamed from: a */
        static Integer f14930a;

        /* renamed from: b */
        private final View f14931b;

        /* renamed from: c */
        private final List<AbstractC3925h> f14932c = new ArrayList();

        /* renamed from: d */
        boolean f14933d;

        /* renamed from: e */
        private ViewTreeObserver$OnPreDrawListenerC3929a f14934e;

        /* renamed from: com.bumptech.glide.r.j.j$a$a */
        /* loaded from: classes.dex */
        public static final class ViewTreeObserver$OnPreDrawListenerC3929a implements ViewTreeObserver.OnPreDrawListener {

            /* renamed from: a */
            private final WeakReference<C3928a> f14935a;

            ViewTreeObserver$OnPreDrawListenerC3929a(C3928a c3928a) {
                this.f14935a = new WeakReference<>(c3928a);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable("ViewTarget", 2)) {
                    Log.v("ViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                C3928a c3928a = this.f14935a.get();
                if (c3928a != null) {
                    c3928a.m13021a();
                    return true;
                }
                return true;
            }
        }

        C3928a(View view) {
            this.f14931b = view;
        }

        /* renamed from: c */
        private static int m13019c(Context context) {
            if (f14930a == null) {
                Display defaultDisplay = ((WindowManager) C3956j.m12961d((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f14930a = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f14930a.intValue();
        }

        /* renamed from: e */
        private int m13017e(int i, int i2, int i3) {
            int i4 = i2 - i3;
            if (i4 > 0) {
                return i4;
            }
            if (this.f14933d && this.f14931b.isLayoutRequested()) {
                return 0;
            }
            int i5 = i - i3;
            if (i5 > 0) {
                return i5;
            }
            if (this.f14931b.isLayoutRequested() || i2 != -2) {
                return 0;
            }
            if (Log.isLoggable("ViewTarget", 4)) {
                Log.i("ViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            return m13019c(this.f14931b.getContext());
        }

        /* renamed from: f */
        private int m13016f() {
            int paddingTop = this.f14931b.getPaddingTop() + this.f14931b.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.f14931b.getLayoutParams();
            return m13017e(this.f14931b.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
        }

        /* renamed from: g */
        private int m13015g() {
            int paddingLeft = this.f14931b.getPaddingLeft() + this.f14931b.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.f14931b.getLayoutParams();
            return m13017e(this.f14931b.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
        }

        /* renamed from: h */
        private boolean m13014h(int i) {
            return i > 0 || i == Integer.MIN_VALUE;
        }

        /* renamed from: i */
        private boolean m13013i(int i, int i2) {
            return m13014h(i) && m13014h(i2);
        }

        /* renamed from: j */
        private void m13012j(int i, int i2) {
            Iterator it = new ArrayList(this.f14932c).iterator();
            while (it.hasNext()) {
                ((AbstractC3925h) it.next()).mo13034e(i, i2);
            }
        }

        /* renamed from: a */
        void m13021a() {
            if (this.f14932c.isEmpty()) {
                return;
            }
            int m13015g = m13015g();
            int m13016f = m13016f();
            if (!m13013i(m13015g, m13016f)) {
                return;
            }
            m13012j(m13015g, m13016f);
            m13020b();
        }

        /* renamed from: b */
        void m13020b() {
            ViewTreeObserver viewTreeObserver = this.f14931b.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f14934e);
            }
            this.f14934e = null;
            this.f14932c.clear();
        }

        /* renamed from: d */
        void m13018d(AbstractC3925h abstractC3925h) {
            int m13015g = m13015g();
            int m13016f = m13016f();
            if (m13013i(m13015g, m13016f)) {
                abstractC3925h.mo13034e(m13015g, m13016f);
                return;
            }
            if (!this.f14932c.contains(abstractC3925h)) {
                this.f14932c.add(abstractC3925h);
            }
            if (this.f14934e != null) {
                return;
            }
            ViewTreeObserver viewTreeObserver = this.f14931b.getViewTreeObserver();
            ViewTreeObserver$OnPreDrawListenerC3929a viewTreeObserver$OnPreDrawListenerC3929a = new ViewTreeObserver$OnPreDrawListenerC3929a(this);
            this.f14934e = viewTreeObserver$OnPreDrawListenerC3929a;
            viewTreeObserver.addOnPreDrawListener(viewTreeObserver$OnPreDrawListenerC3929a);
        }

        /* renamed from: k */
        void m13011k(AbstractC3925h abstractC3925h) {
            this.f14932c.remove(abstractC3925h);
        }
    }

    public AbstractC3927j(T t) {
        this.f14925c = (T) C3956j.m12961d(t);
        this.f14926d = new C3928a(t);
    }

    /* renamed from: m */
    private Object m13025m() {
        return this.f14925c.getTag(f14924b);
    }

    /* renamed from: n */
    private void m13024n() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f14927e;
        if (onAttachStateChangeListener == null || this.f14929g) {
            return;
        }
        this.f14925c.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f14929g = true;
    }

    /* renamed from: o */
    private void m13023o() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f14927e;
        if (onAttachStateChangeListener == null || !this.f14929g) {
            return;
        }
        this.f14925c.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f14929g = false;
    }

    /* renamed from: p */
    private void m13022p(Object obj) {
        f14923a = true;
        this.f14925c.setTag(f14924b, obj);
    }

    @Override // com.bumptech.glide.p291r.p292j.AbstractC3926i
    /* renamed from: c */
    public void mo13031c(AbstractC3925h abstractC3925h) {
        this.f14926d.m13011k(abstractC3925h);
    }

    @Override // com.bumptech.glide.p291r.p292j.AbstractC3926i
    /* renamed from: e */
    public void mo13030e(AbstractC3908c abstractC3908c) {
        m13022p(abstractC3908c);
    }

    @Override // com.bumptech.glide.p291r.p292j.AbstractC3917a, com.bumptech.glide.p291r.p292j.AbstractC3926i
    /* renamed from: i */
    public void mo13029i(Drawable drawable) {
        super.mo13029i(drawable);
        m13024n();
    }

    @Override // com.bumptech.glide.p291r.p292j.AbstractC3926i
    /* renamed from: j */
    public AbstractC3908c mo13028j() {
        Object m13025m = m13025m();
        if (m13025m != null) {
            if (!(m13025m instanceof AbstractC3908c)) {
                throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
            }
            return (AbstractC3908c) m13025m;
        }
        return null;
    }

    @Override // com.bumptech.glide.p291r.p292j.AbstractC3917a, com.bumptech.glide.p291r.p292j.AbstractC3926i
    /* renamed from: k */
    public void mo13027k(Drawable drawable) {
        super.mo13027k(drawable);
        this.f14926d.m13020b();
        if (!this.f14928f) {
            m13023o();
        }
    }

    @Override // com.bumptech.glide.p291r.p292j.AbstractC3926i
    /* renamed from: l */
    public void mo13026l(AbstractC3925h abstractC3925h) {
        this.f14926d.m13018d(abstractC3925h);
    }

    public String toString() {
        return "Target for: " + this.f14925c;
    }
}
