package androidx.slidingpanelayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.content.C0464b;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import p006b.p028g.p038l.C1091a;
import p006b.p028g.p038l.C1158w;
import p006b.p028g.p038l.p039f0.C1124c;
import p006b.p042i.p043a.AbstractC1179a;
import p006b.p042i.p044b.C1190c;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public class SlidingPaneLayout extends ViewGroup {

    /* renamed from: a */
    private int f3936a;

    /* renamed from: b */
    private int f3937b;

    /* renamed from: c */
    private Drawable f3938c;

    /* renamed from: d */
    private Drawable f3939d;

    /* renamed from: e */
    private final int f3940e;

    /* renamed from: f */
    private boolean f3941f;

    /* renamed from: g */
    View f3942g;

    /* renamed from: h */
    float f3943h;

    /* renamed from: i */
    private float f3944i;

    /* renamed from: j */
    int f3945j;

    /* renamed from: k */
    boolean f3946k;

    /* renamed from: l */
    private int f3947l;

    /* renamed from: m */
    private float f3948m;

    /* renamed from: n */
    private float f3949n;

    /* renamed from: o */
    private AbstractC0798e f3950o;

    /* renamed from: p */
    final C1190c f3951p;

    /* renamed from: q */
    boolean f3952q;

    /* renamed from: r */
    private boolean f3953r;

    /* renamed from: s */
    private final Rect f3954s;

    /* renamed from: t */
    final ArrayList<RunnableC0795b> f3955t;

    /* renamed from: u */
    private Method f3956u;

    /* renamed from: v */
    private Field f3957v;

    /* renamed from: w */
    private boolean f3958w;

    /* renamed from: androidx.slidingpanelayout.widget.SlidingPaneLayout$a */
    /* loaded from: classes.dex */
    class C0794a extends C1091a {

        /* renamed from: d */
        private final Rect f3959d = new Rect();

        C0794a() {
        }

        /* renamed from: n */
        private void m24017n(C1124c c1124c, C1124c c1124c2) {
            Rect rect = this.f3959d;
            c1124c2.m22741m(rect);
            c1124c.m22768X(rect);
            c1124c2.m22739n(rect);
            c1124c.m22767Y(rect);
            c1124c.m22788F0(c1124c2.m22778N());
            c1124c.m22730r0(c1124c2.m22723v());
            c1124c.m22760c0(c1124c2.m22735p());
            c1124c.m22752g0(c1124c2.m22731r());
            c1124c.m22748i0(c1124c2.m22789F());
            c1124c.m22758d0(c1124c2.m22791E());
            c1124c.m22744k0(c1124c2.m22787G());
            c1124c.m22742l0(c1124c2.m22785H());
            c1124c.m22770V(c1124c2.m22797B());
            c1124c.m22714z0(c1124c2.m22780L());
            c1124c.m22736o0(c1124c2.m22783I());
            c1124c.m22765a(c1124c2.m22745k());
            c1124c.m22732q0(c1124c2.m22727t());
        }

        @Override // p006b.p028g.p038l.C1091a
        /* renamed from: f */
        public void mo10394f(View view, AccessibilityEvent accessibilityEvent) {
            super.mo10394f(view, accessibilityEvent);
            accessibilityEvent.setClassName(SlidingPaneLayout.class.getName());
        }

        @Override // p006b.p028g.p038l.C1091a
        /* renamed from: g */
        public void mo9474g(View view, C1124c c1124c) {
            C1124c m22775Q = C1124c.m22775Q(c1124c);
            super.mo9474g(view, m22775Q);
            m24017n(c1124c, m22775Q);
            m22775Q.m22773S();
            c1124c.m22760c0(SlidingPaneLayout.class.getName());
            c1124c.m22796B0(view);
            ViewParent m22632H = C1158w.m22632H(view);
            if (m22632H instanceof View) {
                c1124c.m22726t0((View) m22632H);
            }
            int childCount = SlidingPaneLayout.this.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = SlidingPaneLayout.this.getChildAt(i);
                if (!m24016o(childAt) && childAt.getVisibility() == 0) {
                    C1158w.m22552y0(childAt, 1);
                    c1124c.m22761c(childAt);
                }
            }
        }

        @Override // p006b.p028g.p038l.C1091a
        /* renamed from: i */
        public boolean mo22884i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (!m24016o(view)) {
                return super.mo22884i(viewGroup, view, accessibilityEvent);
            }
            return false;
        }

        /* renamed from: o */
        public boolean m24016o(View view) {
            return SlidingPaneLayout.this.m24029h(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.slidingpanelayout.widget.SlidingPaneLayout$b */
    /* loaded from: classes.dex */
    public class RunnableC0795b implements Runnable {

        /* renamed from: a */
        final View f3961a;

        RunnableC0795b(View view) {
            this.f3961a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f3961a.getParent() == SlidingPaneLayout.this) {
                this.f3961a.setLayerType(0, null);
                SlidingPaneLayout.this.m24030g(this.f3961a);
            }
            SlidingPaneLayout.this.f3955t.remove(this);
        }
    }

    /* renamed from: androidx.slidingpanelayout.widget.SlidingPaneLayout$c */
    /* loaded from: classes.dex */
    private class C0796c extends C1190c.AbstractC1193c {
        C0796c() {
        }

        @Override // p006b.p042i.p044b.C1190c.AbstractC1193c
        /* renamed from: a */
        public int mo11118a(View view, int i, int i2) {
            C0797d c0797d = (C0797d) SlidingPaneLayout.this.f3942g.getLayoutParams();
            if (SlidingPaneLayout.this.m24028i()) {
                int width = SlidingPaneLayout.this.getWidth() - ((SlidingPaneLayout.this.getPaddingRight() + ((ViewGroup.MarginLayoutParams) c0797d).rightMargin) + SlidingPaneLayout.this.f3942g.getWidth());
                return Math.max(Math.min(i, width), width - SlidingPaneLayout.this.f3945j);
            }
            int paddingLeft = SlidingPaneLayout.this.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c0797d).leftMargin;
            return Math.min(Math.max(i, paddingLeft), SlidingPaneLayout.this.f3945j + paddingLeft);
        }

        @Override // p006b.p042i.p044b.C1190c.AbstractC1193c
        /* renamed from: b */
        public int mo11117b(View view, int i, int i2) {
            return view.getTop();
        }

        @Override // p006b.p042i.p044b.C1190c.AbstractC1193c
        /* renamed from: d */
        public int mo11304d(View view) {
            return SlidingPaneLayout.this.f3945j;
        }

        @Override // p006b.p042i.p044b.C1190c.AbstractC1193c
        /* renamed from: f */
        public void mo22391f(int i, int i2) {
            SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
            slidingPaneLayout.f3951p.m22416c(slidingPaneLayout.f3942g, i2);
        }

        @Override // p006b.p042i.p044b.C1190c.AbstractC1193c
        /* renamed from: i */
        public void mo11303i(View view, int i) {
            SlidingPaneLayout.this.m24021p();
        }

        @Override // p006b.p042i.p044b.C1190c.AbstractC1193c
        /* renamed from: j */
        public void mo11115j(int i) {
            SlidingPaneLayout slidingPaneLayout;
            boolean z;
            if (SlidingPaneLayout.this.f3951p.m22435A() == 0) {
                SlidingPaneLayout slidingPaneLayout2 = SlidingPaneLayout.this;
                if (slidingPaneLayout2.f3943h == 0.0f) {
                    slidingPaneLayout2.m24019r(slidingPaneLayout2.f3942g);
                    SlidingPaneLayout slidingPaneLayout3 = SlidingPaneLayout.this;
                    slidingPaneLayout3.m24033d(slidingPaneLayout3.f3942g);
                    slidingPaneLayout = SlidingPaneLayout.this;
                    z = false;
                } else {
                    slidingPaneLayout2.m24032e(slidingPaneLayout2.f3942g);
                    slidingPaneLayout = SlidingPaneLayout.this;
                    z = true;
                }
                slidingPaneLayout.f3952q = z;
            }
        }

        @Override // p006b.p042i.p044b.C1190c.AbstractC1193c
        /* renamed from: k */
        public void mo11114k(View view, int i, int i2, int i3, int i4) {
            SlidingPaneLayout.this.m24025l(i);
            SlidingPaneLayout.this.invalidate();
        }

        @Override // p006b.p042i.p044b.C1190c.AbstractC1193c
        /* renamed from: l */
        public void mo11113l(View view, float f, float f2) {
            int paddingLeft;
            C0797d c0797d = (C0797d) view.getLayoutParams();
            if (SlidingPaneLayout.this.m24028i()) {
                int paddingRight = SlidingPaneLayout.this.getPaddingRight() + ((ViewGroup.MarginLayoutParams) c0797d).rightMargin;
                if (f < 0.0f || (f == 0.0f && SlidingPaneLayout.this.f3943h > 0.5f)) {
                    paddingRight += SlidingPaneLayout.this.f3945j;
                }
                paddingLeft = (SlidingPaneLayout.this.getWidth() - paddingRight) - SlidingPaneLayout.this.f3942g.getWidth();
            } else {
                paddingLeft = ((ViewGroup.MarginLayoutParams) c0797d).leftMargin + SlidingPaneLayout.this.getPaddingLeft();
                int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i > 0 || (i == 0 && SlidingPaneLayout.this.f3943h > 0.5f)) {
                    paddingLeft += SlidingPaneLayout.this.f3945j;
                }
            }
            SlidingPaneLayout.this.f3951p.m22422N(paddingLeft, view.getTop());
            SlidingPaneLayout.this.invalidate();
        }

        @Override // p006b.p042i.p044b.C1190c.AbstractC1193c
        /* renamed from: m */
        public boolean mo11112m(View view, int i) {
            if (SlidingPaneLayout.this.f3946k) {
                return false;
            }
            return ((C0797d) view.getLayoutParams()).f3966c;
        }
    }

    /* renamed from: androidx.slidingpanelayout.widget.SlidingPaneLayout$d */
    /* loaded from: classes.dex */
    public static class C0797d extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        private static final int[] f3964a = {16843137};

        /* renamed from: b */
        public float f3965b;

        /* renamed from: c */
        boolean f3966c;

        /* renamed from: d */
        boolean f3967d;

        /* renamed from: e */
        Paint f3968e;

        public C0797d() {
            super(-1, -1);
            this.f3965b = 0.0f;
        }

        public C0797d(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f3965b = 0.0f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f3964a);
            this.f3965b = obtainStyledAttributes.getFloat(0, 0.0f);
            obtainStyledAttributes.recycle();
        }

        public C0797d(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f3965b = 0.0f;
        }

        public C0797d(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f3965b = 0.0f;
        }
    }

    /* renamed from: androidx.slidingpanelayout.widget.SlidingPaneLayout$e */
    /* loaded from: classes.dex */
    public interface AbstractC0798e {
        /* renamed from: a */
        void m24015a(View view, float f);

        /* renamed from: b */
        void m24014b(View view);

        /* renamed from: c */
        void m24013c(View view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.slidingpanelayout.widget.SlidingPaneLayout$f */
    /* loaded from: classes.dex */
    public static class C0799f extends AbstractC1179a {
        public static final Parcelable.Creator<C0799f> CREATOR = new C0800a();

        /* renamed from: c */
        boolean f3969c;

        /* renamed from: androidx.slidingpanelayout.widget.SlidingPaneLayout$f$a */
        /* loaded from: classes.dex */
        static class C0800a implements Parcelable.ClassLoaderCreator<C0799f> {
            C0800a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C0799f createFromParcel(Parcel parcel) {
                return new C0799f(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public C0799f createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C0799f(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public C0799f[] newArray(int i) {
                return new C0799f[i];
            }
        }

        C0799f(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f3969c = parcel.readInt() != 0;
        }

        C0799f(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // p006b.p042i.p043a.AbstractC1179a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f3969c ? 1 : 0);
        }
    }

    public SlidingPaneLayout(Context context) {
        this(context, null);
    }

    public SlidingPaneLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SlidingPaneLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f3936a = -858993460;
        this.f3953r = true;
        this.f3954s = new Rect();
        this.f3955t = new ArrayList<>();
        float f = context.getResources().getDisplayMetrics().density;
        this.f3940e = (int) ((32.0f * f) + 0.5f);
        setWillNotDraw(false);
        C1158w.m22574n0(this, new C0794a());
        C1158w.m22552y0(this, 1);
        C1190c m22404o = C1190c.m22404o(this, 0.5f, new C0796c());
        this.f3951p = m22404o;
        m22404o.m22423M(f * 400.0f);
    }

    /* renamed from: b */
    private boolean m24035b(View view, int i) {
        if (this.f3953r || m24020q(0.0f, i)) {
            this.f3952q = false;
            return true;
        }
        return false;
    }

    /* renamed from: c */
    private void m24034c(View view, float f, int i) {
        C0797d c0797d = (C0797d) view.getLayoutParams();
        if (f > 0.0f && i != 0) {
            int i2 = (((int) ((((-16777216) & i) >>> 24) * f)) << 24) | (i & 16777215);
            if (c0797d.f3968e == null) {
                c0797d.f3968e = new Paint();
            }
            c0797d.f3968e.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_OVER));
            if (view.getLayerType() != 2) {
                view.setLayerType(2, c0797d.f3968e);
            }
            m24030g(view);
        } else if (view.getLayerType() == 0) {
        } else {
            Paint paint = c0797d.f3968e;
            if (paint != null) {
                paint.setColorFilter(null);
            }
            RunnableC0795b runnableC0795b = new RunnableC0795b(view);
            this.f3955t.add(runnableC0795b);
            C1158w.m22590f0(this, runnableC0795b);
        }
    }

    /* renamed from: n */
    private boolean m24023n(View view, int i) {
        if (this.f3953r || m24020q(1.0f, i)) {
            this.f3952q = true;
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m24022o(float f) {
        boolean z;
        int childCount;
        boolean m24028i = m24028i();
        C0797d c0797d = (C0797d) this.f3942g.getLayoutParams();
        if (c0797d.f3967d) {
            if ((m24028i ? ((ViewGroup.MarginLayoutParams) c0797d).rightMargin : ((ViewGroup.MarginLayoutParams) c0797d).leftMargin) <= 0) {
                z = true;
                childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = getChildAt(i);
                    if (childAt != this.f3942g) {
                        int i2 = this.f3947l;
                        this.f3944i = f;
                        int i3 = ((int) ((1.0f - this.f3944i) * i2)) - ((int) ((1.0f - f) * i2));
                        if (m24028i) {
                            i3 = -i3;
                        }
                        childAt.offsetLeftAndRight(i3);
                        if (z) {
                            float f2 = this.f3944i;
                            m24034c(childAt, m24028i ? f2 - 1.0f : 1.0f - f2, this.f3937b);
                        }
                    }
                }
            }
        }
        z = false;
        childCount = getChildCount();
        while (i < childCount) {
        }
    }

    /* renamed from: s */
    private static boolean m24018s(View view) {
        Drawable background;
        if (view.isOpaque()) {
            return true;
        }
        return Build.VERSION.SDK_INT < 18 && (background = view.getBackground()) != null && background.getOpacity() == -1;
    }

    /* renamed from: a */
    public boolean m24036a() {
        return m24035b(this.f3942g, 0);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C0797d) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f3951p.m22405n(true)) {
            if (!this.f3941f) {
                this.f3951p.m22418a();
            } else {
                C1158w.m22594d0(this);
            }
        }
    }

    /* renamed from: d */
    void m24033d(View view) {
        AbstractC0798e abstractC0798e = this.f3950o;
        if (abstractC0798e != null) {
            abstractC0798e.m24013c(view);
        }
        sendAccessibilityEvent(32);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int i;
        int i2;
        super.draw(canvas);
        Drawable drawable = m24028i() ? this.f3939d : this.f3938c;
        View childAt = getChildCount() > 1 ? getChildAt(1) : null;
        if (childAt == null || drawable == null) {
            return;
        }
        int top = childAt.getTop();
        int bottom = childAt.getBottom();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        if (m24028i()) {
            i2 = childAt.getRight();
            i = intrinsicWidth + i2;
        } else {
            int left = childAt.getLeft();
            int i3 = left - intrinsicWidth;
            i = left;
            i2 = i3;
        }
        drawable.setBounds(i2, top, i, bottom);
        drawable.draw(canvas);
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        C0797d c0797d = (C0797d) view.getLayoutParams();
        int save = canvas.save();
        if (this.f3941f && !c0797d.f3966c && this.f3942g != null) {
            canvas.getClipBounds(this.f3954s);
            if (m24028i()) {
                Rect rect = this.f3954s;
                rect.left = Math.max(rect.left, this.f3942g.getRight());
            } else {
                Rect rect2 = this.f3954s;
                rect2.right = Math.min(rect2.right, this.f3942g.getLeft());
            }
            canvas.clipRect(this.f3954s);
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(save);
        return drawChild;
    }

    /* renamed from: e */
    void m24032e(View view) {
        AbstractC0798e abstractC0798e = this.f3950o;
        if (abstractC0798e != null) {
            abstractC0798e.m24014b(view);
        }
        sendAccessibilityEvent(32);
    }

    /* renamed from: f */
    void m24031f(View view) {
        AbstractC0798e abstractC0798e = this.f3950o;
        if (abstractC0798e != null) {
            abstractC0798e.m24015a(view, this.f3943h);
        }
    }

    /* renamed from: g */
    void m24030g(View view) {
        Field field;
        int i = Build.VERSION.SDK_INT;
        if (i >= 17) {
            C1158w.m22645A0(view, ((C0797d) view.getLayoutParams()).f3968e);
            return;
        }
        if (i >= 16) {
            if (!this.f3958w) {
                try {
                    this.f3956u = View.class.getDeclaredMethod("getDisplayList", null);
                } catch (NoSuchMethodException e) {
                    Log.e("SlidingPaneLayout", "Couldn't fetch getDisplayList method; dimming won't work right.", e);
                }
                try {
                    Field declaredField = View.class.getDeclaredField("mRecreateDisplayList");
                    this.f3957v = declaredField;
                    declaredField.setAccessible(true);
                } catch (NoSuchFieldException e2) {
                    Log.e("SlidingPaneLayout", "Couldn't fetch mRecreateDisplayList field; dimming will be slow.", e2);
                }
                this.f3958w = true;
            }
            if (this.f3956u == null || (field = this.f3957v) == null) {
                view.invalidate();
                return;
            }
            try {
                field.setBoolean(view, true);
                this.f3956u.invoke(view, null);
            } catch (Exception e3) {
                Log.e("SlidingPaneLayout", "Error refreshing display list state", e3);
            }
        }
        C1158w.m22592e0(this, view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C0797d();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0797d(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0797d((ViewGroup.MarginLayoutParams) layoutParams) : new C0797d(layoutParams);
    }

    public int getCoveredFadeColor() {
        return this.f3937b;
    }

    public int getParallaxDistance() {
        return this.f3947l;
    }

    public int getSliderFadeColor() {
        return this.f3936a;
    }

    /* renamed from: h */
    boolean m24029h(View view) {
        if (view == null) {
            return false;
        }
        return this.f3941f && ((C0797d) view.getLayoutParams()).f3967d && this.f3943h > 0.0f;
    }

    /* renamed from: i */
    boolean m24028i() {
        return C1158w.m22644B(this) == 1;
    }

    /* renamed from: j */
    public boolean m24027j() {
        return !this.f3941f || this.f3943h == 1.0f;
    }

    /* renamed from: k */
    public boolean m24026k() {
        return this.f3941f;
    }

    /* renamed from: l */
    void m24025l(int i) {
        if (this.f3942g == null) {
            this.f3943h = 0.0f;
            return;
        }
        boolean m24028i = m24028i();
        C0797d c0797d = (C0797d) this.f3942g.getLayoutParams();
        int width = this.f3942g.getWidth();
        if (m24028i) {
            i = (getWidth() - i) - width;
        }
        float paddingRight = (i - ((m24028i ? getPaddingRight() : getPaddingLeft()) + (m24028i ? ((ViewGroup.MarginLayoutParams) c0797d).rightMargin : ((ViewGroup.MarginLayoutParams) c0797d).leftMargin))) / this.f3945j;
        this.f3943h = paddingRight;
        if (this.f3947l != 0) {
            m24022o(paddingRight);
        }
        if (c0797d.f3967d) {
            m24034c(this.f3942g, this.f3943h, this.f3936a);
        }
        m24031f(this.f3942g);
    }

    /* renamed from: m */
    public boolean m24024m() {
        return m24023n(this.f3942g, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f3953r = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f3953r = true;
        int size = this.f3955t.size();
        for (int i = 0; i < size; i++) {
            this.f3955t.get(i).run();
        }
        this.f3955t.clear();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        View childAt;
        int actionMasked = motionEvent.getActionMasked();
        if (!this.f3941f && actionMasked == 0 && getChildCount() > 1 && (childAt = getChildAt(1)) != null) {
            this.f3952q = !this.f3951p.m22431E(childAt, (int) motionEvent.getX(), (int) motionEvent.getY());
        }
        if (!this.f3941f || (this.f3946k && actionMasked != 0)) {
            this.f3951p.m22417b();
            return super.onInterceptTouchEvent(motionEvent);
        } else if (actionMasked == 3 || actionMasked == 1) {
            this.f3951p.m22417b();
            return false;
        } else {
            if (actionMasked == 0) {
                this.f3946k = false;
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                this.f3948m = x;
                this.f3949n = y;
                if (this.f3951p.m22431E(this.f3942g, (int) x, (int) y) && m24029h(this.f3942g)) {
                    z = true;
                    return this.f3951p.m22421O(motionEvent) || z;
                }
            } else if (actionMasked == 2) {
                float x2 = motionEvent.getX();
                float y2 = motionEvent.getY();
                float abs = Math.abs(x2 - this.f3948m);
                float abs2 = Math.abs(y2 - this.f3949n);
                if (abs > this.f3951p.m22393z() && abs2 > abs) {
                    this.f3951p.m22417b();
                    this.f3946k = true;
                    return false;
                }
            }
            z = false;
            if (this.f3951p.m22421O(motionEvent)) {
                return true;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        boolean m24028i = m24028i();
        C1190c c1190c = this.f3951p;
        if (m24028i) {
            c1190c.m22424L(2);
        } else {
            c1190c.m22424L(1);
        }
        int i9 = i3 - i;
        int paddingRight = m24028i ? getPaddingRight() : getPaddingLeft();
        int paddingLeft = m24028i ? getPaddingLeft() : getPaddingRight();
        int paddingTop = getPaddingTop();
        int childCount = getChildCount();
        if (this.f3953r) {
            this.f3943h = (!this.f3941f || !this.f3952q) ? 0.0f : 1.0f;
        }
        int i10 = paddingRight;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                C0797d c0797d = (C0797d) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                if (c0797d.f3966c) {
                    int i12 = i9 - paddingLeft;
                    int min = (Math.min(paddingRight, i12 - this.f3940e) - i10) - (((ViewGroup.MarginLayoutParams) c0797d).leftMargin + ((ViewGroup.MarginLayoutParams) c0797d).rightMargin);
                    this.f3945j = min;
                    int i13 = m24028i ? ((ViewGroup.MarginLayoutParams) c0797d).rightMargin : ((ViewGroup.MarginLayoutParams) c0797d).leftMargin;
                    c0797d.f3967d = ((i10 + i13) + min) + (measuredWidth / 2) > i12;
                    int i14 = (int) (min * this.f3943h);
                    i10 += i13 + i14;
                    this.f3943h = i14 / min;
                    i5 = 0;
                } else if (!this.f3941f || (i6 = this.f3947l) == 0) {
                    i10 = paddingRight;
                    i5 = 0;
                } else {
                    i5 = (int) ((1.0f - this.f3943h) * i6);
                    i10 = paddingRight;
                }
                if (m24028i) {
                    i8 = (i9 - i10) + i5;
                    i7 = i8 - measuredWidth;
                } else {
                    i7 = i10 - i5;
                    i8 = i7 + measuredWidth;
                }
                childAt.layout(i7, paddingTop, i8, childAt.getMeasuredHeight() + paddingTop);
                paddingRight += childAt.getWidth();
            }
        }
        if (this.f3953r) {
            if (this.f3941f) {
                if (this.f3947l != 0) {
                    m24022o(this.f3943h);
                }
                if (((C0797d) this.f3942g.getLayoutParams()).f3967d) {
                    m24034c(this.f3942g, this.f3943h, this.f3936a);
                }
            } else {
                for (int i15 = 0; i15 < childCount; i15++) {
                    m24034c(getChildAt(i15), 0.0f, this.f3936a);
                }
            }
            m24019r(this.f3942g);
        }
        this.f3953r = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01f3  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void onMeasure(int i, int i2) {
        int paddingTop;
        int i3;
        int i4;
        int i5;
        int measuredHeight;
        int makeMeasureSpec;
        int i6;
        int i7;
        int measuredHeight2;
        int makeMeasureSpec2;
        float f;
        int i8;
        int makeMeasureSpec3;
        int makeMeasureSpec4;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode != 1073741824) {
            if (!isInEditMode()) {
                throw new IllegalStateException("Width must have an exact value or MATCH_PARENT");
            }
            if (mode != Integer.MIN_VALUE && mode == 0) {
                size = IjkMediaCodecInfo.RANK_SECURE;
            }
        } else if (mode2 == 0) {
            if (!isInEditMode()) {
                throw new IllegalStateException("Height must not be UNSPECIFIED");
            }
            if (mode2 == 0) {
                mode2 = Integer.MIN_VALUE;
                size2 = IjkMediaCodecInfo.RANK_SECURE;
            }
        }
        boolean z = false;
        if (mode2 == Integer.MIN_VALUE) {
            paddingTop = (size2 - getPaddingTop()) - getPaddingBottom();
            i3 = 0;
        } else if (mode2 != 1073741824) {
            i3 = 0;
            paddingTop = 0;
        } else {
            i3 = (size2 - getPaddingTop()) - getPaddingBottom();
            paddingTop = i3;
        }
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int childCount = getChildCount();
        if (childCount > 2) {
            Log.e("SlidingPaneLayout", "onMeasure: More than two child views are not supported.");
        }
        this.f3942g = null;
        int i9 = paddingLeft;
        int i10 = 0;
        boolean z2 = false;
        float f2 = 0.0f;
        while (true) {
            i4 = 8;
            if (i10 >= childCount) {
                break;
            }
            View childAt = getChildAt(i10);
            C0797d c0797d = (C0797d) childAt.getLayoutParams();
            if (childAt.getVisibility() == 8) {
                c0797d.f3967d = z;
            } else {
                float f3 = c0797d.f3965b;
                if (f3 > 0.0f) {
                    f2 += f3;
                    if (((ViewGroup.MarginLayoutParams) c0797d).width == 0) {
                    }
                }
                int i11 = ((ViewGroup.MarginLayoutParams) c0797d).leftMargin + ((ViewGroup.MarginLayoutParams) c0797d).rightMargin;
                int i12 = ((ViewGroup.MarginLayoutParams) c0797d).width;
                if (i12 == -2) {
                    makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(paddingLeft - i11, Integer.MIN_VALUE);
                    f = f2;
                    i8 = Integer.MIN_VALUE;
                } else {
                    f = f2;
                    i8 = Integer.MIN_VALUE;
                    makeMeasureSpec3 = i12 == -1 ? View.MeasureSpec.makeMeasureSpec(paddingLeft - i11, 1073741824) : View.MeasureSpec.makeMeasureSpec(i12, 1073741824);
                }
                int i13 = ((ViewGroup.MarginLayoutParams) c0797d).height;
                if (i13 == -2) {
                    makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(paddingTop, i8);
                } else {
                    makeMeasureSpec4 = i13 == -1 ? View.MeasureSpec.makeMeasureSpec(paddingTop, 1073741824) : View.MeasureSpec.makeMeasureSpec(i13, 1073741824);
                }
                childAt.measure(makeMeasureSpec3, makeMeasureSpec4);
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight3 = childAt.getMeasuredHeight();
                if (mode2 == i8 && measuredHeight3 > i3) {
                    i3 = Math.min(measuredHeight3, paddingTop);
                }
                i9 -= measuredWidth;
                boolean z3 = i9 < 0;
                c0797d.f3966c = z3;
                z2 |= z3;
                if (z3) {
                    this.f3942g = childAt;
                }
                f2 = f;
            }
            i10++;
            z = false;
        }
        if (z2 || f2 > 0.0f) {
            int i14 = paddingLeft - this.f3940e;
            int i15 = 0;
            while (i15 < childCount) {
                View childAt2 = getChildAt(i15);
                if (childAt2.getVisibility() != i4) {
                    C0797d c0797d2 = (C0797d) childAt2.getLayoutParams();
                    if (childAt2.getVisibility() != i4) {
                        boolean z4 = ((ViewGroup.MarginLayoutParams) c0797d2).width == 0 && c0797d2.f3965b > 0.0f;
                        int measuredWidth2 = z4 ? 0 : childAt2.getMeasuredWidth();
                        if (!z2 || childAt2 == this.f3942g) {
                            if (c0797d2.f3965b > 0.0f) {
                                if (((ViewGroup.MarginLayoutParams) c0797d2).width == 0) {
                                    measuredHeight = ((ViewGroup.MarginLayoutParams) c0797d2).height;
                                    if (measuredHeight == -2) {
                                        makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(paddingTop, Integer.MIN_VALUE);
                                    } else if (measuredHeight == -1) {
                                        makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(paddingTop, 1073741824);
                                    } else {
                                        i5 = 1073741824;
                                    }
                                    if (!z2) {
                                        int i16 = paddingLeft - (((ViewGroup.MarginLayoutParams) c0797d2).leftMargin + ((ViewGroup.MarginLayoutParams) c0797d2).rightMargin);
                                        i6 = i14;
                                        int makeMeasureSpec5 = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                                        if (measuredWidth2 != i16) {
                                            childAt2.measure(makeMeasureSpec5, makeMeasureSpec);
                                        }
                                        i15++;
                                        i14 = i6;
                                        i4 = 8;
                                    } else {
                                        i6 = i14;
                                        childAt2.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth2 + ((int) ((c0797d2.f3965b * Math.max(0, i9)) / f2)), 1073741824), makeMeasureSpec);
                                        i15++;
                                        i14 = i6;
                                        i4 = 8;
                                    }
                                } else {
                                    i5 = 1073741824;
                                    measuredHeight = childAt2.getMeasuredHeight();
                                }
                                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredHeight, i5);
                                if (!z2) {
                                }
                            }
                        } else if (((ViewGroup.MarginLayoutParams) c0797d2).width < 0 && (measuredWidth2 > i14 || c0797d2.f3965b > 0.0f)) {
                            if (z4) {
                                measuredHeight2 = ((ViewGroup.MarginLayoutParams) c0797d2).height;
                                if (measuredHeight2 == -2) {
                                    makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(paddingTop, Integer.MIN_VALUE);
                                    i7 = 1073741824;
                                } else if (measuredHeight2 == -1) {
                                    i7 = 1073741824;
                                    makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(paddingTop, 1073741824);
                                } else {
                                    i7 = 1073741824;
                                }
                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i14, i7), makeMeasureSpec2);
                            } else {
                                i7 = 1073741824;
                                measuredHeight2 = childAt2.getMeasuredHeight();
                            }
                            makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i7);
                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i14, i7), makeMeasureSpec2);
                        }
                    }
                }
                i6 = i14;
                i15++;
                i14 = i6;
                i4 = 8;
            }
        }
        setMeasuredDimension(size, i3 + getPaddingTop() + getPaddingBottom());
        this.f3941f = z2;
        if (this.f3951p.m22435A() == 0 || z2) {
            return;
        }
        this.f3951p.m22418a();
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0799f)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0799f c0799f = (C0799f) parcelable;
        super.onRestoreInstanceState(c0799f.m22495n());
        if (c0799f.f3969c) {
            m24024m();
        } else {
            m24036a();
        }
        this.f3952q = c0799f.f3969c;
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        C0799f c0799f = new C0799f(super.onSaveInstanceState());
        c0799f.f3969c = m24026k() ? m24027j() : this.f3952q;
        return c0799f;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            this.f3953r = true;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f3941f) {
            return super.onTouchEvent(motionEvent);
        }
        this.f3951p.m22430F(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            this.f3948m = x;
            this.f3949n = y;
        } else if (actionMasked == 1 && m24029h(this.f3942g)) {
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            float f = x2 - this.f3948m;
            float f2 = y2 - this.f3949n;
            int m22393z = this.f3951p.m22393z();
            if ((f * f) + (f2 * f2) < m22393z * m22393z && this.f3951p.m22431E(this.f3942g, (int) x2, (int) y2)) {
                m24035b(this.f3942g, 0);
            }
        }
        return true;
    }

    /* renamed from: p */
    void m24021p() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 4) {
                childAt.setVisibility(0);
            }
        }
    }

    /* renamed from: q */
    boolean m24020q(float f, int i) {
        int paddingLeft;
        if (!this.f3941f) {
            return false;
        }
        boolean m24028i = m24028i();
        C0797d c0797d = (C0797d) this.f3942g.getLayoutParams();
        if (m24028i) {
            paddingLeft = (int) (getWidth() - (((getPaddingRight() + ((ViewGroup.MarginLayoutParams) c0797d).rightMargin) + (f * this.f3945j)) + this.f3942g.getWidth()));
        } else {
            paddingLeft = (int) (getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c0797d).leftMargin + (f * this.f3945j));
        }
        C1190c c1190c = this.f3951p;
        View view = this.f3942g;
        if (!c1190c.m22420P(view, paddingLeft, view.getTop())) {
            return false;
        }
        m24021p();
        C1158w.m22594d0(this);
        return true;
    }

    /* renamed from: r */
    void m24019r(View view) {
        int i;
        int i2;
        int i3;
        int i4;
        View childAt;
        boolean z;
        View view2 = view;
        boolean m24028i = m24028i();
        int width = m24028i ? getWidth() - getPaddingRight() : getPaddingLeft();
        int paddingLeft = m24028i ? getPaddingLeft() : getWidth() - getPaddingRight();
        int paddingTop = getPaddingTop();
        int height = getHeight() - getPaddingBottom();
        if (view2 == null || !m24018s(view)) {
            i = 0;
            i2 = 0;
            i3 = 0;
            i4 = 0;
        } else {
            i = view.getLeft();
            i2 = view.getRight();
            i3 = view.getTop();
            i4 = view.getBottom();
        }
        int childCount = getChildCount();
        int i5 = 0;
        while (i5 < childCount && (childAt = getChildAt(i5)) != view2) {
            if (childAt.getVisibility() == 8) {
                z = m24028i;
            } else {
                z = m24028i;
                childAt.setVisibility((Math.max(m24028i ? paddingLeft : width, childAt.getLeft()) < i || Math.max(paddingTop, childAt.getTop()) < i3 || Math.min(m24028i ? width : paddingLeft, childAt.getRight()) > i2 || Math.min(height, childAt.getBottom()) > i4) ? 0 : 4);
            }
            i5++;
            view2 = view;
            m24028i = z;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        super.requestChildFocus(view, view2);
        if (isInTouchMode() || this.f3941f) {
            return;
        }
        this.f3952q = view == this.f3942g;
    }

    public void setCoveredFadeColor(int i) {
        this.f3937b = i;
    }

    public void setPanelSlideListener(AbstractC0798e abstractC0798e) {
        this.f3950o = abstractC0798e;
    }

    public void setParallaxDistance(int i) {
        this.f3947l = i;
        requestLayout();
    }

    @Deprecated
    public void setShadowDrawable(Drawable drawable) {
        setShadowDrawableLeft(drawable);
    }

    public void setShadowDrawableLeft(Drawable drawable) {
        this.f3938c = drawable;
    }

    public void setShadowDrawableRight(Drawable drawable) {
        this.f3939d = drawable;
    }

    @Deprecated
    public void setShadowResource(int i) {
        setShadowDrawable(getResources().getDrawable(i));
    }

    public void setShadowResourceLeft(int i) {
        setShadowDrawableLeft(C0464b.m25680d(getContext(), i));
    }

    public void setShadowResourceRight(int i) {
        setShadowDrawableRight(C0464b.m25680d(getContext(), i));
    }

    public void setSliderFadeColor(int i) {
        this.f3936a = i;
    }
}
