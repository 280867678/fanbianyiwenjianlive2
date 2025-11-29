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
import p006b.p028g.p038l.C1083a;
import p006b.p028g.p038l.C1150w;
import p006b.p028g.p038l.p039f0.C1116c;
import p006b.p042i.p043a.AbstractC1171a;
import p006b.p042i.p044b.C1182c;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public class SlidingPaneLayout extends ViewGroup {

    /* renamed from: a */
    private int f3891a;

    /* renamed from: b */
    private int f3892b;

    /* renamed from: c */
    private Drawable f3893c;

    /* renamed from: d */
    private Drawable f3894d;

    /* renamed from: e */
    private final int f3895e;

    /* renamed from: f */
    private boolean f3896f;

    /* renamed from: g */
    View f3897g;

    /* renamed from: h */
    float f3898h;

    /* renamed from: i */
    private float f3899i;

    /* renamed from: j */
    int f3900j;

    /* renamed from: k */
    boolean f3901k;

    /* renamed from: l */
    private int f3902l;

    /* renamed from: m */
    private float f3903m;

    /* renamed from: n */
    private float f3904n;

    /* renamed from: o */
    private AbstractC0791e f3905o;

    /* renamed from: p */
    final C1182c f3906p;

    /* renamed from: q */
    boolean f3907q;

    /* renamed from: r */
    private boolean f3908r;

    /* renamed from: s */
    private final Rect f3909s;

    /* renamed from: t */
    final ArrayList<RunnableC0788b> f3910t;

    /* renamed from: u */
    private Method f3911u;

    /* renamed from: v */
    private Field f3912v;

    /* renamed from: w */
    private boolean f3913w;

    /* renamed from: androidx.slidingpanelayout.widget.SlidingPaneLayout$a */
    /* loaded from: classes.dex */
    class C0787a extends C1083a {

        /* renamed from: d */
        private final Rect f3914d = new Rect();

        C0787a() {
        }

        /* renamed from: n */
        private void m23015n(C1116c c1116c, C1116c c1116c2) {
            Rect rect = this.f3914d;
            c1116c2.m21696m(rect);
            c1116c.m21723X(rect);
            c1116c2.m21694n(rect);
            c1116c.m21722Y(rect);
            c1116c.m21743F0(c1116c2.m21733N());
            c1116c.m21685r0(c1116c2.m21678v());
            c1116c.m21715c0(c1116c2.m21690p());
            c1116c.m21707g0(c1116c2.m21686r());
            c1116c.m21703i0(c1116c2.m21744F());
            c1116c.m21713d0(c1116c2.m21746E());
            c1116c.m21699k0(c1116c2.m21742G());
            c1116c.m21697l0(c1116c2.m21740H());
            c1116c.m21725V(c1116c2.m21752B());
            c1116c.m21669z0(c1116c2.m21735L());
            c1116c.m21691o0(c1116c2.m21738I());
            c1116c.m21720a(c1116c2.m21700k());
            c1116c.m21687q0(c1116c2.m21682t());
        }

        @Override // p006b.p028g.p038l.C1083a
        /* renamed from: f */
        public void mo9484f(View view, AccessibilityEvent accessibilityEvent) {
            super.mo9484f(view, accessibilityEvent);
            accessibilityEvent.setClassName(SlidingPaneLayout.class.getName());
        }

        @Override // p006b.p028g.p038l.C1083a
        /* renamed from: g */
        public void mo8564g(View view, C1116c c1116c) {
            C1116c m21730Q = C1116c.m21730Q(c1116c);
            super.mo8564g(view, m21730Q);
            m23015n(c1116c, m21730Q);
            m21730Q.m21728S();
            c1116c.m21715c0(SlidingPaneLayout.class.getName());
            c1116c.m21751B0(view);
            ViewParent m21587H = C1150w.m21587H(view);
            if (m21587H instanceof View) {
                c1116c.m21681t0((View) m21587H);
            }
            int childCount = SlidingPaneLayout.this.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = SlidingPaneLayout.this.getChildAt(i);
                if (!m23014o(childAt) && childAt.getVisibility() == 0) {
                    C1150w.m21507y0(childAt, 1);
                    c1116c.m21716c(childAt);
                }
            }
        }

        @Override // p006b.p028g.p038l.C1083a
        /* renamed from: i */
        public boolean mo21839i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (!m23014o(view)) {
                return super.mo21839i(viewGroup, view, accessibilityEvent);
            }
            return false;
        }

        /* renamed from: o */
        public boolean m23014o(View view) {
            return SlidingPaneLayout.this.m23027h(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.slidingpanelayout.widget.SlidingPaneLayout$b */
    /* loaded from: classes.dex */
    public class RunnableC0788b implements Runnable {

        /* renamed from: a */
        final View f3916a;

        RunnableC0788b(View view) {
            this.f3916a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f3916a.getParent() == SlidingPaneLayout.this) {
                this.f3916a.setLayerType(0, null);
                SlidingPaneLayout.this.m23028g(this.f3916a);
            }
            SlidingPaneLayout.this.f3910t.remove(this);
        }
    }

    /* renamed from: androidx.slidingpanelayout.widget.SlidingPaneLayout$c */
    /* loaded from: classes.dex */
    private class C0789c extends C1182c.AbstractC1185c {
        C0789c() {
        }

        @Override // p006b.p042i.p044b.C1182c.AbstractC1185c
        /* renamed from: a */
        public int mo10208a(View view, int i, int i2) {
            C0790d c0790d = (C0790d) SlidingPaneLayout.this.f3897g.getLayoutParams();
            if (SlidingPaneLayout.this.m23026i()) {
                int width = SlidingPaneLayout.this.getWidth() - ((SlidingPaneLayout.this.getPaddingRight() + ((ViewGroup.MarginLayoutParams) c0790d).rightMargin) + SlidingPaneLayout.this.f3897g.getWidth());
                return Math.max(Math.min(i, width), width - SlidingPaneLayout.this.f3900j);
            }
            int paddingLeft = SlidingPaneLayout.this.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c0790d).leftMargin;
            return Math.min(Math.max(i, paddingLeft), SlidingPaneLayout.this.f3900j + paddingLeft);
        }

        @Override // p006b.p042i.p044b.C1182c.AbstractC1185c
        /* renamed from: b */
        public int mo10207b(View view, int i, int i2) {
            return view.getTop();
        }

        @Override // p006b.p042i.p044b.C1182c.AbstractC1185c
        /* renamed from: d */
        public int mo10394d(View view) {
            return SlidingPaneLayout.this.f3900j;
        }

        @Override // p006b.p042i.p044b.C1182c.AbstractC1185c
        /* renamed from: f */
        public void mo21346f(int i, int i2) {
            SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
            slidingPaneLayout.f3906p.m21371c(slidingPaneLayout.f3897g, i2);
        }

        @Override // p006b.p042i.p044b.C1182c.AbstractC1185c
        /* renamed from: i */
        public void mo10393i(View view, int i) {
            SlidingPaneLayout.this.m23019p();
        }

        @Override // p006b.p042i.p044b.C1182c.AbstractC1185c
        /* renamed from: j */
        public void mo10205j(int i) {
            SlidingPaneLayout slidingPaneLayout;
            boolean z;
            if (SlidingPaneLayout.this.f3906p.m21390A() == 0) {
                SlidingPaneLayout slidingPaneLayout2 = SlidingPaneLayout.this;
                if (slidingPaneLayout2.f3898h == 0.0f) {
                    slidingPaneLayout2.m23017r(slidingPaneLayout2.f3897g);
                    SlidingPaneLayout slidingPaneLayout3 = SlidingPaneLayout.this;
                    slidingPaneLayout3.m23031d(slidingPaneLayout3.f3897g);
                    slidingPaneLayout = SlidingPaneLayout.this;
                    z = false;
                } else {
                    slidingPaneLayout2.m23030e(slidingPaneLayout2.f3897g);
                    slidingPaneLayout = SlidingPaneLayout.this;
                    z = true;
                }
                slidingPaneLayout.f3907q = z;
            }
        }

        @Override // p006b.p042i.p044b.C1182c.AbstractC1185c
        /* renamed from: k */
        public void mo10204k(View view, int i, int i2, int i3, int i4) {
            SlidingPaneLayout.this.m23023l(i);
            SlidingPaneLayout.this.invalidate();
        }

        @Override // p006b.p042i.p044b.C1182c.AbstractC1185c
        /* renamed from: l */
        public void mo10203l(View view, float f, float f2) {
            int paddingLeft;
            C0790d c0790d = (C0790d) view.getLayoutParams();
            if (SlidingPaneLayout.this.m23026i()) {
                int paddingRight = SlidingPaneLayout.this.getPaddingRight() + ((ViewGroup.MarginLayoutParams) c0790d).rightMargin;
                if (f < 0.0f || (f == 0.0f && SlidingPaneLayout.this.f3898h > 0.5f)) {
                    paddingRight += SlidingPaneLayout.this.f3900j;
                }
                paddingLeft = (SlidingPaneLayout.this.getWidth() - paddingRight) - SlidingPaneLayout.this.f3897g.getWidth();
            } else {
                paddingLeft = ((ViewGroup.MarginLayoutParams) c0790d).leftMargin + SlidingPaneLayout.this.getPaddingLeft();
                int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i > 0 || (i == 0 && SlidingPaneLayout.this.f3898h > 0.5f)) {
                    paddingLeft += SlidingPaneLayout.this.f3900j;
                }
            }
            SlidingPaneLayout.this.f3906p.m21377N(paddingLeft, view.getTop());
            SlidingPaneLayout.this.invalidate();
        }

        @Override // p006b.p042i.p044b.C1182c.AbstractC1185c
        /* renamed from: m */
        public boolean mo10202m(View view, int i) {
            if (SlidingPaneLayout.this.f3901k) {
                return false;
            }
            return ((C0790d) view.getLayoutParams()).f3921c;
        }
    }

    /* renamed from: androidx.slidingpanelayout.widget.SlidingPaneLayout$d */
    /* loaded from: classes.dex */
    public static class C0790d extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        private static final int[] f3919a = {16843137};

        /* renamed from: b */
        public float f3920b;

        /* renamed from: c */
        boolean f3921c;

        /* renamed from: d */
        boolean f3922d;

        /* renamed from: e */
        Paint f3923e;

        public C0790d() {
            super(-1, -1);
            this.f3920b = 0.0f;
        }

        public C0790d(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f3920b = 0.0f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f3919a);
            this.f3920b = obtainStyledAttributes.getFloat(0, 0.0f);
            obtainStyledAttributes.recycle();
        }

        public C0790d(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f3920b = 0.0f;
        }

        public C0790d(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f3920b = 0.0f;
        }
    }

    /* renamed from: androidx.slidingpanelayout.widget.SlidingPaneLayout$e */
    /* loaded from: classes.dex */
    public interface AbstractC0791e {
        /* renamed from: a */
        void m23013a(View view, float f);

        /* renamed from: b */
        void m23012b(View view);

        /* renamed from: c */
        void m23011c(View view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.slidingpanelayout.widget.SlidingPaneLayout$f */
    /* loaded from: classes.dex */
    public static class C0792f extends AbstractC1171a {
        public static final Parcelable.Creator<C0792f> CREATOR = new C0793a();

        /* renamed from: c */
        boolean f3924c;

        /* renamed from: androidx.slidingpanelayout.widget.SlidingPaneLayout$f$a */
        /* loaded from: classes.dex */
        static class C0793a implements Parcelable.ClassLoaderCreator<C0792f> {
            C0793a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C0792f createFromParcel(Parcel parcel) {
                return new C0792f(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public C0792f createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C0792f(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public C0792f[] newArray(int i) {
                return new C0792f[i];
            }
        }

        C0792f(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f3924c = parcel.readInt() != 0;
        }

        C0792f(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // p006b.p042i.p043a.AbstractC1171a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f3924c ? 1 : 0);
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
        this.f3891a = -858993460;
        this.f3908r = true;
        this.f3909s = new Rect();
        this.f3910t = new ArrayList<>();
        float f = context.getResources().getDisplayMetrics().density;
        this.f3895e = (int) ((32.0f * f) + 0.5f);
        setWillNotDraw(false);
        C1150w.m21529n0(this, new C0787a());
        C1150w.m21507y0(this, 1);
        C1182c m21359o = C1182c.m21359o(this, 0.5f, new C0789c());
        this.f3906p = m21359o;
        m21359o.m21378M(f * 400.0f);
    }

    /* renamed from: b */
    private boolean m23033b(View view, int i) {
        if (this.f3908r || m23018q(0.0f, i)) {
            this.f3907q = false;
            return true;
        }
        return false;
    }

    /* renamed from: c */
    private void m23032c(View view, float f, int i) {
        C0790d c0790d = (C0790d) view.getLayoutParams();
        if (f > 0.0f && i != 0) {
            int i2 = (((int) ((((-16777216) & i) >>> 24) * f)) << 24) | (i & 16777215);
            if (c0790d.f3923e == null) {
                c0790d.f3923e = new Paint();
            }
            c0790d.f3923e.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_OVER));
            if (view.getLayerType() != 2) {
                view.setLayerType(2, c0790d.f3923e);
            }
            m23028g(view);
        } else if (view.getLayerType() == 0) {
        } else {
            Paint paint = c0790d.f3923e;
            if (paint != null) {
                paint.setColorFilter(null);
            }
            RunnableC0788b runnableC0788b = new RunnableC0788b(view);
            this.f3910t.add(runnableC0788b);
            C1150w.m21545f0(this, runnableC0788b);
        }
    }

    /* renamed from: n */
    private boolean m23021n(View view, int i) {
        if (this.f3908r || m23018q(1.0f, i)) {
            this.f3907q = true;
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m23020o(float f) {
        boolean z;
        int childCount;
        boolean m23026i = m23026i();
        C0790d c0790d = (C0790d) this.f3897g.getLayoutParams();
        if (c0790d.f3922d) {
            if ((m23026i ? ((ViewGroup.MarginLayoutParams) c0790d).rightMargin : ((ViewGroup.MarginLayoutParams) c0790d).leftMargin) <= 0) {
                z = true;
                childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = getChildAt(i);
                    if (childAt != this.f3897g) {
                        int i2 = this.f3902l;
                        this.f3899i = f;
                        int i3 = ((int) ((1.0f - this.f3899i) * i2)) - ((int) ((1.0f - f) * i2));
                        if (m23026i) {
                            i3 = -i3;
                        }
                        childAt.offsetLeftAndRight(i3);
                        if (z) {
                            float f2 = this.f3899i;
                            m23032c(childAt, m23026i ? f2 - 1.0f : 1.0f - f2, this.f3892b);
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
    private static boolean m23016s(View view) {
        Drawable background;
        if (view.isOpaque()) {
            return true;
        }
        return Build.VERSION.SDK_INT < 18 && (background = view.getBackground()) != null && background.getOpacity() == -1;
    }

    /* renamed from: a */
    public boolean m23034a() {
        return m23033b(this.f3897g, 0);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C0790d) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f3906p.m21360n(true)) {
            if (!this.f3896f) {
                this.f3906p.m21373a();
            } else {
                C1150w.m21549d0(this);
            }
        }
    }

    /* renamed from: d */
    void m23031d(View view) {
        AbstractC0791e abstractC0791e = this.f3905o;
        if (abstractC0791e != null) {
            abstractC0791e.m23011c(view);
        }
        sendAccessibilityEvent(32);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int i;
        int i2;
        super.draw(canvas);
        Drawable drawable = m23026i() ? this.f3894d : this.f3893c;
        View childAt = getChildCount() > 1 ? getChildAt(1) : null;
        if (childAt == null || drawable == null) {
            return;
        }
        int top = childAt.getTop();
        int bottom = childAt.getBottom();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        if (m23026i()) {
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
        C0790d c0790d = (C0790d) view.getLayoutParams();
        int save = canvas.save();
        if (this.f3896f && !c0790d.f3921c && this.f3897g != null) {
            canvas.getClipBounds(this.f3909s);
            if (m23026i()) {
                Rect rect = this.f3909s;
                rect.left = Math.max(rect.left, this.f3897g.getRight());
            } else {
                Rect rect2 = this.f3909s;
                rect2.right = Math.min(rect2.right, this.f3897g.getLeft());
            }
            canvas.clipRect(this.f3909s);
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(save);
        return drawChild;
    }

    /* renamed from: e */
    void m23030e(View view) {
        AbstractC0791e abstractC0791e = this.f3905o;
        if (abstractC0791e != null) {
            abstractC0791e.m23012b(view);
        }
        sendAccessibilityEvent(32);
    }

    /* renamed from: f */
    void m23029f(View view) {
        AbstractC0791e abstractC0791e = this.f3905o;
        if (abstractC0791e != null) {
            abstractC0791e.m23013a(view, this.f3898h);
        }
    }

    /* renamed from: g */
    void m23028g(View view) {
        Field field;
        int i = Build.VERSION.SDK_INT;
        if (i >= 17) {
            C1150w.m21600A0(view, ((C0790d) view.getLayoutParams()).f3923e);
            return;
        }
        if (i >= 16) {
            if (!this.f3913w) {
                try {
                    this.f3911u = View.class.getDeclaredMethod("getDisplayList", null);
                } catch (NoSuchMethodException e) {
                    Log.e("SlidingPaneLayout", "Couldn't fetch getDisplayList method; dimming won't work right.", e);
                }
                try {
                    Field declaredField = View.class.getDeclaredField("mRecreateDisplayList");
                    this.f3912v = declaredField;
                    declaredField.setAccessible(true);
                } catch (NoSuchFieldException e2) {
                    Log.e("SlidingPaneLayout", "Couldn't fetch mRecreateDisplayList field; dimming will be slow.", e2);
                }
                this.f3913w = true;
            }
            if (this.f3911u == null || (field = this.f3912v) == null) {
                view.invalidate();
                return;
            }
            try {
                field.setBoolean(view, true);
                this.f3911u.invoke(view, null);
            } catch (Exception e3) {
                Log.e("SlidingPaneLayout", "Error refreshing display list state", e3);
            }
        }
        C1150w.m21547e0(this, view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C0790d();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0790d(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0790d((ViewGroup.MarginLayoutParams) layoutParams) : new C0790d(layoutParams);
    }

    public int getCoveredFadeColor() {
        return this.f3892b;
    }

    public int getParallaxDistance() {
        return this.f3902l;
    }

    public int getSliderFadeColor() {
        return this.f3891a;
    }

    /* renamed from: h */
    boolean m23027h(View view) {
        if (view == null) {
            return false;
        }
        return this.f3896f && ((C0790d) view.getLayoutParams()).f3922d && this.f3898h > 0.0f;
    }

    /* renamed from: i */
    boolean m23026i() {
        return C1150w.m21599B(this) == 1;
    }

    /* renamed from: j */
    public boolean m23025j() {
        return !this.f3896f || this.f3898h == 1.0f;
    }

    /* renamed from: k */
    public boolean m23024k() {
        return this.f3896f;
    }

    /* renamed from: l */
    void m23023l(int i) {
        if (this.f3897g == null) {
            this.f3898h = 0.0f;
            return;
        }
        boolean m23026i = m23026i();
        C0790d c0790d = (C0790d) this.f3897g.getLayoutParams();
        int width = this.f3897g.getWidth();
        if (m23026i) {
            i = (getWidth() - i) - width;
        }
        float paddingRight = (i - ((m23026i ? getPaddingRight() : getPaddingLeft()) + (m23026i ? ((ViewGroup.MarginLayoutParams) c0790d).rightMargin : ((ViewGroup.MarginLayoutParams) c0790d).leftMargin))) / this.f3900j;
        this.f3898h = paddingRight;
        if (this.f3902l != 0) {
            m23020o(paddingRight);
        }
        if (c0790d.f3922d) {
            m23032c(this.f3897g, this.f3898h, this.f3891a);
        }
        m23029f(this.f3897g);
    }

    /* renamed from: m */
    public boolean m23022m() {
        return m23021n(this.f3897g, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f3908r = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f3908r = true;
        int size = this.f3910t.size();
        for (int i = 0; i < size; i++) {
            this.f3910t.get(i).run();
        }
        this.f3910t.clear();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        View childAt;
        int actionMasked = motionEvent.getActionMasked();
        if (!this.f3896f && actionMasked == 0 && getChildCount() > 1 && (childAt = getChildAt(1)) != null) {
            this.f3907q = !this.f3906p.m21386E(childAt, (int) motionEvent.getX(), (int) motionEvent.getY());
        }
        if (!this.f3896f || (this.f3901k && actionMasked != 0)) {
            this.f3906p.m21372b();
            return super.onInterceptTouchEvent(motionEvent);
        } else if (actionMasked == 3 || actionMasked == 1) {
            this.f3906p.m21372b();
            return false;
        } else {
            if (actionMasked == 0) {
                this.f3901k = false;
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                this.f3903m = x;
                this.f3904n = y;
                if (this.f3906p.m21386E(this.f3897g, (int) x, (int) y) && m23027h(this.f3897g)) {
                    z = true;
                    return this.f3906p.m21376O(motionEvent) || z;
                }
            } else if (actionMasked == 2) {
                float x2 = motionEvent.getX();
                float y2 = motionEvent.getY();
                float abs = Math.abs(x2 - this.f3903m);
                float abs2 = Math.abs(y2 - this.f3904n);
                if (abs > this.f3906p.m21348z() && abs2 > abs) {
                    this.f3906p.m21372b();
                    this.f3901k = true;
                    return false;
                }
            }
            z = false;
            if (this.f3906p.m21376O(motionEvent)) {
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
        boolean m23026i = m23026i();
        C1182c c1182c = this.f3906p;
        if (m23026i) {
            c1182c.m21379L(2);
        } else {
            c1182c.m21379L(1);
        }
        int i9 = i3 - i;
        int paddingRight = m23026i ? getPaddingRight() : getPaddingLeft();
        int paddingLeft = m23026i ? getPaddingLeft() : getPaddingRight();
        int paddingTop = getPaddingTop();
        int childCount = getChildCount();
        if (this.f3908r) {
            this.f3898h = (!this.f3896f || !this.f3907q) ? 0.0f : 1.0f;
        }
        int i10 = paddingRight;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                C0790d c0790d = (C0790d) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                if (c0790d.f3921c) {
                    int i12 = i9 - paddingLeft;
                    int min = (Math.min(paddingRight, i12 - this.f3895e) - i10) - (((ViewGroup.MarginLayoutParams) c0790d).leftMargin + ((ViewGroup.MarginLayoutParams) c0790d).rightMargin);
                    this.f3900j = min;
                    int i13 = m23026i ? ((ViewGroup.MarginLayoutParams) c0790d).rightMargin : ((ViewGroup.MarginLayoutParams) c0790d).leftMargin;
                    c0790d.f3922d = ((i10 + i13) + min) + (measuredWidth / 2) > i12;
                    int i14 = (int) (min * this.f3898h);
                    i10 += i13 + i14;
                    this.f3898h = i14 / min;
                    i5 = 0;
                } else if (!this.f3896f || (i6 = this.f3902l) == 0) {
                    i10 = paddingRight;
                    i5 = 0;
                } else {
                    i5 = (int) ((1.0f - this.f3898h) * i6);
                    i10 = paddingRight;
                }
                if (m23026i) {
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
        if (this.f3908r) {
            if (this.f3896f) {
                if (this.f3902l != 0) {
                    m23020o(this.f3898h);
                }
                if (((C0790d) this.f3897g.getLayoutParams()).f3922d) {
                    m23032c(this.f3897g, this.f3898h, this.f3891a);
                }
            } else {
                for (int i15 = 0; i15 < childCount; i15++) {
                    m23032c(getChildAt(i15), 0.0f, this.f3891a);
                }
            }
            m23017r(this.f3897g);
        }
        this.f3908r = false;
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
        this.f3897g = null;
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
            C0790d c0790d = (C0790d) childAt.getLayoutParams();
            if (childAt.getVisibility() == 8) {
                c0790d.f3922d = z;
            } else {
                float f3 = c0790d.f3920b;
                if (f3 > 0.0f) {
                    f2 += f3;
                    if (((ViewGroup.MarginLayoutParams) c0790d).width == 0) {
                    }
                }
                int i11 = ((ViewGroup.MarginLayoutParams) c0790d).leftMargin + ((ViewGroup.MarginLayoutParams) c0790d).rightMargin;
                int i12 = ((ViewGroup.MarginLayoutParams) c0790d).width;
                if (i12 == -2) {
                    makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(paddingLeft - i11, Integer.MIN_VALUE);
                    f = f2;
                    i8 = Integer.MIN_VALUE;
                } else {
                    f = f2;
                    i8 = Integer.MIN_VALUE;
                    makeMeasureSpec3 = i12 == -1 ? View.MeasureSpec.makeMeasureSpec(paddingLeft - i11, 1073741824) : View.MeasureSpec.makeMeasureSpec(i12, 1073741824);
                }
                int i13 = ((ViewGroup.MarginLayoutParams) c0790d).height;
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
                c0790d.f3921c = z3;
                z2 |= z3;
                if (z3) {
                    this.f3897g = childAt;
                }
                f2 = f;
            }
            i10++;
            z = false;
        }
        if (z2 || f2 > 0.0f) {
            int i14 = paddingLeft - this.f3895e;
            int i15 = 0;
            while (i15 < childCount) {
                View childAt2 = getChildAt(i15);
                if (childAt2.getVisibility() != i4) {
                    C0790d c0790d2 = (C0790d) childAt2.getLayoutParams();
                    if (childAt2.getVisibility() != i4) {
                        boolean z4 = ((ViewGroup.MarginLayoutParams) c0790d2).width == 0 && c0790d2.f3920b > 0.0f;
                        int measuredWidth2 = z4 ? 0 : childAt2.getMeasuredWidth();
                        if (!z2 || childAt2 == this.f3897g) {
                            if (c0790d2.f3920b > 0.0f) {
                                if (((ViewGroup.MarginLayoutParams) c0790d2).width == 0) {
                                    measuredHeight = ((ViewGroup.MarginLayoutParams) c0790d2).height;
                                    if (measuredHeight == -2) {
                                        makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(paddingTop, Integer.MIN_VALUE);
                                    } else if (measuredHeight == -1) {
                                        makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(paddingTop, 1073741824);
                                    } else {
                                        i5 = 1073741824;
                                    }
                                    if (!z2) {
                                        int i16 = paddingLeft - (((ViewGroup.MarginLayoutParams) c0790d2).leftMargin + ((ViewGroup.MarginLayoutParams) c0790d2).rightMargin);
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
                                        childAt2.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth2 + ((int) ((c0790d2.f3920b * Math.max(0, i9)) / f2)), 1073741824), makeMeasureSpec);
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
                        } else if (((ViewGroup.MarginLayoutParams) c0790d2).width < 0 && (measuredWidth2 > i14 || c0790d2.f3920b > 0.0f)) {
                            if (z4) {
                                measuredHeight2 = ((ViewGroup.MarginLayoutParams) c0790d2).height;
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
        this.f3896f = z2;
        if (this.f3906p.m21390A() == 0 || z2) {
            return;
        }
        this.f3906p.m21373a();
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0792f)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0792f c0792f = (C0792f) parcelable;
        super.onRestoreInstanceState(c0792f.m21450l());
        if (c0792f.f3924c) {
            m23022m();
        } else {
            m23034a();
        }
        this.f3907q = c0792f.f3924c;
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        C0792f c0792f = new C0792f(super.onSaveInstanceState());
        c0792f.f3924c = m23024k() ? m23025j() : this.f3907q;
        return c0792f;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            this.f3908r = true;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f3896f) {
            return super.onTouchEvent(motionEvent);
        }
        this.f3906p.m21385F(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            this.f3903m = x;
            this.f3904n = y;
        } else if (actionMasked == 1 && m23027h(this.f3897g)) {
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            float f = x2 - this.f3903m;
            float f2 = y2 - this.f3904n;
            int m21348z = this.f3906p.m21348z();
            if ((f * f) + (f2 * f2) < m21348z * m21348z && this.f3906p.m21386E(this.f3897g, (int) x2, (int) y2)) {
                m23033b(this.f3897g, 0);
            }
        }
        return true;
    }

    /* renamed from: p */
    void m23019p() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 4) {
                childAt.setVisibility(0);
            }
        }
    }

    /* renamed from: q */
    boolean m23018q(float f, int i) {
        int paddingLeft;
        if (!this.f3896f) {
            return false;
        }
        boolean m23026i = m23026i();
        C0790d c0790d = (C0790d) this.f3897g.getLayoutParams();
        if (m23026i) {
            paddingLeft = (int) (getWidth() - (((getPaddingRight() + ((ViewGroup.MarginLayoutParams) c0790d).rightMargin) + (f * this.f3900j)) + this.f3897g.getWidth()));
        } else {
            paddingLeft = (int) (getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c0790d).leftMargin + (f * this.f3900j));
        }
        C1182c c1182c = this.f3906p;
        View view = this.f3897g;
        if (!c1182c.m21375P(view, paddingLeft, view.getTop())) {
            return false;
        }
        m23019p();
        C1150w.m21549d0(this);
        return true;
    }

    /* renamed from: r */
    void m23017r(View view) {
        int i;
        int i2;
        int i3;
        int i4;
        View childAt;
        boolean z;
        View view2 = view;
        boolean m23026i = m23026i();
        int width = m23026i ? getWidth() - getPaddingRight() : getPaddingLeft();
        int paddingLeft = m23026i ? getPaddingLeft() : getWidth() - getPaddingRight();
        int paddingTop = getPaddingTop();
        int height = getHeight() - getPaddingBottom();
        if (view2 == null || !m23016s(view)) {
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
                z = m23026i;
            } else {
                z = m23026i;
                childAt.setVisibility((Math.max(m23026i ? paddingLeft : width, childAt.getLeft()) < i || Math.max(paddingTop, childAt.getTop()) < i3 || Math.min(m23026i ? width : paddingLeft, childAt.getRight()) > i2 || Math.min(height, childAt.getBottom()) > i4) ? 0 : 4);
            }
            i5++;
            view2 = view;
            m23026i = z;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        super.requestChildFocus(view, view2);
        if (isInTouchMode() || this.f3896f) {
            return;
        }
        this.f3907q = view == this.f3897g;
    }

    public void setCoveredFadeColor(int i) {
        this.f3892b = i;
    }

    public void setPanelSlideListener(AbstractC0791e abstractC0791e) {
        this.f3905o = abstractC0791e;
    }

    public void setParallaxDistance(int i) {
        this.f3902l = i;
        requestLayout();
    }

    @Deprecated
    public void setShadowDrawable(Drawable drawable) {
        setShadowDrawableLeft(drawable);
    }

    public void setShadowDrawableLeft(Drawable drawable) {
        this.f3893c = drawable;
    }

    public void setShadowDrawableRight(Drawable drawable) {
        this.f3894d = drawable;
    }

    @Deprecated
    public void setShadowResource(int i) {
        setShadowDrawable(getResources().getDrawable(i));
    }

    public void setShadowResourceLeft(int i) {
        setShadowDrawableLeft(C0464b.m24645d(getContext(), i));
    }

    public void setShadowResourceRight(int i) {
        setShadowDrawableRight(C0464b.m24645d(getContext(), i));
    }

    public void setSliderFadeColor(int i) {
        this.f3891a = i;
    }
}
