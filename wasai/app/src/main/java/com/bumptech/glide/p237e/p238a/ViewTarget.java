package com.bumptech.glide.p237e.p238a;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import com.bumptech.glide.p237e.AbstractC2707d;
import com.bumptech.glide.p241g.C2725j;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@Deprecated
/* renamed from: com.bumptech.glide.e.a.i */
/* loaded from: classes.dex */
public abstract class ViewTarget<T extends View, Z> extends BaseTarget<Z> {

    /* renamed from: b */
    private static boolean f13540b;

    /* renamed from: c */
    private static Integer f13541c;

    /* renamed from: a */
    protected final T f13542a;

    /* renamed from: d */
    private final C2701a f13543d;

    /* renamed from: e */
    private View.OnAttachStateChangeListener f13544e;

    /* renamed from: f */
    private boolean f13545f;

    /* renamed from: g */
    private boolean f13546g;

    public ViewTarget(T t) {
        this.f13542a = (T) ((View) C2725j.m11214a(t));
        this.f13543d = new C2701a(t);
    }

    @Override // com.bumptech.glide.p237e.p238a.BaseTarget, com.bumptech.glide.p237e.p238a.Target
    /* renamed from: b */
    public void mo11318b(Drawable drawable) {
        super.mo11318b(drawable);
        m11352f();
    }

    /* renamed from: f */
    private void m11352f() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f13544e;
        if (onAttachStateChangeListener != null && !this.f13546g) {
            this.f13542a.addOnAttachStateChangeListener(onAttachStateChangeListener);
            this.f13546g = true;
        }
    }

    /* renamed from: g */
    private void m11351g() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f13544e;
        if (onAttachStateChangeListener != null && this.f13546g) {
            this.f13542a.removeOnAttachStateChangeListener(onAttachStateChangeListener);
            this.f13546g = false;
        }
    }

    @Override // com.bumptech.glide.p237e.p238a.Target
    /* renamed from: a */
    public void mo11321a(SizeReadyCallback gVar) {
        this.f13543d.m11344a(gVar);
    }

    @Override // com.bumptech.glide.p237e.p238a.Target
    /* renamed from: b */
    public void mo11317b(SizeReadyCallback gVar) {
        this.f13543d.m11341b(gVar);
    }

    @Override // com.bumptech.glide.p237e.p238a.BaseTarget, com.bumptech.glide.p237e.p238a.Target
    /* renamed from: a */
    public void mo11322a(Drawable drawable) {
        super.mo11322a(drawable);
        this.f13543d.m11343b();
        if (!this.f13545f) {
            m11351g();
        }
    }

    @Override // com.bumptech.glide.p237e.p238a.BaseTarget, com.bumptech.glide.p237e.p238a.Target
    /* renamed from: a */
    public void mo11320a(AbstractC2707d dVar) {
        m11353a((Object) dVar);
    }

    @Override // com.bumptech.glide.p237e.p238a.BaseTarget, com.bumptech.glide.p237e.p238a.Target
    /* renamed from: a */
    public AbstractC2707d mo11323a() {
        Object h = m11350h();
        if (h == null) {
            return null;
        }
        if (h instanceof AbstractC2707d) {
            return (AbstractC2707d) h;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    public String toString() {
        return "Target for: " + this.f13542a;
    }

    /* renamed from: a */
    private void m11353a(Object obj) {
        Integer num = f13541c;
        if (num == null) {
            f13540b = true;
            this.f13542a.setTag(obj);
            return;
        }
        this.f13542a.setTag(num.intValue(), obj);
    }

    /* renamed from: h */
    private Object m11350h() {
        Integer num = f13541c;
        if (num == null) {
            return this.f13542a.getTag();
        }
        return this.f13542a.getTag(num.intValue());
    }

    /* compiled from: ViewTarget.java */
    /* renamed from: com.bumptech.glide.e.a.i$a */
    /* loaded from: classes.dex */
    static final class C2701a {

        /* renamed from: a */
        static Integer f13547a;

        /* renamed from: b */
        boolean f13548b;

        /* renamed from: c */
        private final View f13549c;

        /* renamed from: d */
        private final List<SizeReadyCallback> f13550d = new ArrayList();

        /* renamed from: e */
        private ViewTreeObserver$OnPreDrawListenerC2702a f13551e;

        /* renamed from: a */
        private boolean m11348a(int i) {
            return i > 0 || i == Integer.MIN_VALUE;
        }

        C2701a(View view) {
            this.f13549c = view;
        }

        /* renamed from: a */
        private static int m11345a(Context context) {
            if (f13547a == null) {
                Display defaultDisplay = ((WindowManager) C2725j.m11214a((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f13547a = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f13547a.intValue();
        }

        /* renamed from: a */
        private void m11347a(int i, int i2) {
            Iterator it2 = new ArrayList(this.f13550d).iterator();
            while (it2.hasNext()) {
                ((SizeReadyCallback) it2.next()).mo11308a(i, i2);
            }
        }

        /* renamed from: a */
        void m11349a() {
            if (!this.f13550d.isEmpty()) {
                int d = m11339d();
                int c = m11340c();
                if (m11342b(d, c)) {
                    m11347a(d, c);
                    m11343b();
                }
            }
        }

        /* renamed from: a */
        void m11344a(SizeReadyCallback gVar) {
            int d = m11339d();
            int c = m11340c();
            if (m11342b(d, c)) {
                gVar.mo11308a(d, c);
                return;
            }
            if (!this.f13550d.contains(gVar)) {
                this.f13550d.add(gVar);
            }
            if (this.f13551e == null) {
                ViewTreeObserver viewTreeObserver = this.f13549c.getViewTreeObserver();
                this.f13551e = new ViewTreeObserver$OnPreDrawListenerC2702a(this);
                viewTreeObserver.addOnPreDrawListener(this.f13551e);
            }
        }

        /* renamed from: b */
        void m11341b(SizeReadyCallback gVar) {
            this.f13550d.remove(gVar);
        }

        /* renamed from: b */
        void m11343b() {
            ViewTreeObserver viewTreeObserver = this.f13549c.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f13551e);
            }
            this.f13551e = null;
            this.f13550d.clear();
        }

        /* renamed from: b */
        private boolean m11342b(int i, int i2) {
            return m11348a(i) && m11348a(i2);
        }

        /* renamed from: c */
        private int m11340c() {
            int paddingTop = this.f13549c.getPaddingTop() + this.f13549c.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.f13549c.getLayoutParams();
            return m11346a(this.f13549c.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
        }

        /* renamed from: d */
        private int m11339d() {
            int paddingLeft = this.f13549c.getPaddingLeft() + this.f13549c.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.f13549c.getLayoutParams();
            return m11346a(this.f13549c.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
        }

        /* renamed from: a */
        private int m11346a(int i, int i2, int i3) {
            int i4 = i2 - i3;
            if (i4 > 0) {
                return i4;
            }
            if (this.f13548b && this.f13549c.isLayoutRequested()) {
                return 0;
            }
            int i5 = i - i3;
            if (i5 > 0) {
                return i5;
            }
            if (this.f13549c.isLayoutRequested() || i2 != -2) {
                return 0;
            }
            if (Log.isLoggable("ViewTarget", 4)) {
                Log.i("ViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use .override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            return m11345a(this.f13549c.getContext());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: ViewTarget.java */
        /* renamed from: com.bumptech.glide.e.a.i$a$a */
        /* loaded from: classes.dex */
        public static final class ViewTreeObserver$OnPreDrawListenerC2702a implements ViewTreeObserver.OnPreDrawListener {

            /* renamed from: a */
            private final WeakReference<C2701a> f13552a;

            ViewTreeObserver$OnPreDrawListenerC2702a(C2701a aVar) {
                this.f13552a = new WeakReference<>(aVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable("ViewTarget", 2)) {
                    Log.v("ViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                C2701a aVar = this.f13552a.get();
                if (aVar == null) {
                    return true;
                }
                aVar.m11349a();
                return true;
            }
        }
    }
}
