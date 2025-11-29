package androidx.drawerlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p179f0.ContextCompat;
import tencent.p458o0.AccessibilityDelegateCompat;
import tencent.p458o0.ViewCompat;
import tencent.p489p0.AccessibilityNodeInfoCompat;
import tencent.p613t0.AbsSavedState;
import tencent.p644u0.C5549e;

/* loaded from: classes.dex */
public class DrawerLayout extends ViewGroup {

    /* renamed from: C */
    public static final int[] f891C = {16843828};

    /* renamed from: D */
    public static final int[] f892D = {16842931};

    /* renamed from: A */
    public Rect f893A;

    /* renamed from: B */
    public Matrix f894B;

    /* renamed from: a */
    public final C0126c f895a;

    /* renamed from: b */
    public float f896b;

    /* renamed from: c */
    public int f897c;

    /* renamed from: d */
    public int f898d;

    /* renamed from: e */
    public float f899e;

    /* renamed from: f */
    public Paint f900f;

    /* renamed from: g */
    public final C5549e f901g;

    /* renamed from: h */
    public final C5549e f902h;

    /* renamed from: i */
    public final C0131g f903i;

    /* renamed from: j */
    public final C0131g f904j;

    /* renamed from: k */
    public int f905k;

    /* renamed from: l */
    public boolean f906l;

    /* renamed from: m */
    public boolean f907m;

    /* renamed from: n */
    public int f908n;

    /* renamed from: o */
    public int f909o;

    /* renamed from: p */
    public int f910p;

    /* renamed from: q */
    public int f911q;

    /* renamed from: r */
    public boolean f912r;

    /* renamed from: s */
    public AbstractC0127d f913s;

    /* renamed from: t */
    public List<AbstractC0127d> f914t;

    /* renamed from: u */
    public float f915u;

    /* renamed from: v */
    public float f916v;

    /* renamed from: w */
    public Drawable f917w;

    /* renamed from: x */
    public Object f918x;

    /* renamed from: y */
    public boolean f919y;

    /* renamed from: z */
    public final ArrayList<View> f920z;

    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$a */
    /* loaded from: classes.dex */
    public class View$OnApplyWindowInsetsListenerC0124a implements View.OnApplyWindowInsetsListener {
        public View$OnApplyWindowInsetsListenerC0124a(DrawerLayout drawerLayout) {
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
            DrawerLayout drawerLayout = (DrawerLayout) view;
            boolean z = true;
            boolean z2 = windowInsets.getSystemWindowInsetTop() > 0;
            drawerLayout.f918x = windowInsets;
            drawerLayout.f919y = z2;
            if (z2 || drawerLayout.getBackground() != null) {
                z = false;
            }
            drawerLayout.setWillNotDraw(z);
            drawerLayout.requestLayout();
            return windowInsets.consumeSystemWindowInsets();
        }
    }

    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$b */
    /* loaded from: classes.dex */
    public class C0125b extends AccessibilityDelegateCompat {

        /* renamed from: d */
        public final Rect f921d = new Rect();

        public C0125b() {
        }

        @Override // tencent.p458o0.AccessibilityDelegateCompat
        /* renamed from: a */
        public boolean mo6606a(View view, AccessibilityEvent accessibilityEvent) {
            if (accessibilityEvent.getEventType() != 32) {
                return this.f15228a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
            }
            accessibilityEvent.getText();
            View f = DrawerLayout.this.m12294f();
            if (f == null) {
                return true;
            }
            int h = DrawerLayout.this.m12292h(f);
            DrawerLayout drawerLayout = DrawerLayout.this;
            Objects.requireNonNull(drawerLayout);
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            Gravity.getAbsoluteGravity(h, drawerLayout.getLayoutDirection());
            return true;
        }

        @Override // tencent.p458o0.AccessibilityDelegateCompat
        /* renamed from: c */
        public void mo3216c(View view, AccessibilityEvent accessibilityEvent) {
            this.f15228a.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(DrawerLayout.class.getName());
        }

        @Override // tencent.p458o0.AccessibilityDelegateCompat
        /* renamed from: d */
        public void mo557d(View view, AccessibilityNodeInfoCompat bVar) {
            int[] iArr = DrawerLayout.f891C;
            this.f15228a.onInitializeAccessibilityNodeInfo(view, bVar.f16854a);
            bVar.f16854a.setClassName(DrawerLayout.class.getName());
            bVar.f16854a.setFocusable(false);
            bVar.f16854a.setFocused(false);
            bVar.m5043q(AccessibilityNodeInfoCompat.C4257a.f16857e);
            bVar.m5043q(AccessibilityNodeInfoCompat.C4257a.f16858f);
        }

        @Override // tencent.p458o0.AccessibilityDelegateCompat
        /* renamed from: f */
        public boolean mo6605f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            int[] iArr = DrawerLayout.f891C;
            return this.f15228a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        }
    }

    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$c */
    /* loaded from: classes.dex */
    public static final class C0126c extends AccessibilityDelegateCompat {
        @Override // tencent.p458o0.AccessibilityDelegateCompat
        /* renamed from: d */
        public void mo557d(View view, AccessibilityNodeInfoCompat bVar) {
            this.f15228a.onInitializeAccessibilityNodeInfo(view, bVar.f16854a);
            if (!DrawerLayout.m12291i(view)) {
                bVar.m5039u(null);
            }
        }
    }

    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$d */
    /* loaded from: classes.dex */
    public interface AbstractC0127d {
        /* renamed from: a */
        void m12283a(int i);

        /* renamed from: b */
        void m12282b(View view, float f);

        /* renamed from: c */
        void m12281c(View view);

        /* renamed from: d */
        void m12280d(View view);
    }

    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$g */
    /* loaded from: classes.dex */
    public class C0131g extends C5549e.AbstractC5552c {

        /* renamed from: a */
        public final int f931a;

        /* renamed from: b */
        public C5549e f932b;

        /* renamed from: c */
        public final Runnable f933c = new RunnableC0132a();

        /* renamed from: androidx.drawerlayout.widget.DrawerLayout$g$a */
        /* loaded from: classes.dex */
        public class RunnableC0132a implements Runnable {
            public RunnableC0132a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                int i;
                View view;
                C0131g gVar = C0131g.this;
                int i2 = gVar.f932b.f20970o;
                boolean z = gVar.f931a == 3;
                if (z) {
                    view = DrawerLayout.this.m12296d(3);
                    i = (view != null ? -view.getWidth() : 0) + i2;
                } else {
                    view = DrawerLayout.this.m12296d(5);
                    i = DrawerLayout.this.getWidth() - i2;
                }
                if (view == null) {
                    return;
                }
                if (((z && view.getLeft() < i) || (!z && view.getLeft() > i)) && DrawerLayout.this.m12293g(view) == 0) {
                    gVar.f932b.m3168z(view, i, view.getTop());
                    ((C0128e) view.getLayoutParams()).f924c = true;
                    DrawerLayout.this.invalidate();
                    gVar.m12279m();
                    DrawerLayout drawerLayout = DrawerLayout.this;
                    if (!drawerLayout.f912r) {
                        long uptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                        int childCount = drawerLayout.getChildCount();
                        for (int i3 = 0; i3 < childCount; i3++) {
                            drawerLayout.getChildAt(i3).dispatchTouchEvent(obtain);
                        }
                        obtain.recycle();
                        drawerLayout.f912r = true;
                    }
                }
            }
        }

        public C0131g(int i) {
            this.f931a = i;
        }

        @Override // tencent.p644u0.C5549e.AbstractC5552c
        /* renamed from: a */
        public int mo3167a(View view, int i, int i2) {
            if (DrawerLayout.this.m12299a(view, 3)) {
                return Math.max(-view.getWidth(), Math.min(i, 0));
            }
            int width = DrawerLayout.this.getWidth();
            return Math.max(width - view.getWidth(), Math.min(i, width));
        }

        @Override // tencent.p644u0.C5549e.AbstractC5552c
        /* renamed from: b */
        public int mo3166b(View view, int i, int i2) {
            return view.getTop();
        }

        @Override // tencent.p644u0.C5549e.AbstractC5552c
        /* renamed from: c */
        public int mo3165c(View view) {
            if (DrawerLayout.this.m12289k(view)) {
                return view.getWidth();
            }
            return 0;
        }

        @Override // tencent.p644u0.C5549e.AbstractC5552c
        /* renamed from: e */
        public void mo3163e(int i, int i2) {
            View view;
            if ((i & 1) == 1) {
                view = DrawerLayout.this.m12296d(3);
            } else {
                view = DrawerLayout.this.m12296d(5);
            }
            if (view != null && DrawerLayout.this.m12293g(view) == 0) {
                this.f932b.m3191c(view, i2);
            }
        }

        @Override // tencent.p644u0.C5549e.AbstractC5552c
        /* renamed from: f */
        public boolean mo3162f(int i) {
            return false;
        }

        @Override // tencent.p644u0.C5549e.AbstractC5552c
        /* renamed from: g */
        public void mo3161g(int i, int i2) {
            DrawerLayout.this.postDelayed(this.f933c, 160L);
        }

        @Override // tencent.p644u0.C5549e.AbstractC5552c
        /* renamed from: h */
        public void mo3160h(View view, int i) {
            ((C0128e) view.getLayoutParams()).f924c = false;
            m12279m();
        }

        @Override // tencent.p644u0.C5549e.AbstractC5552c
        /* renamed from: i */
        public void mo3159i(int i) {
            DrawerLayout.this.m12284p(i, this.f932b.f20974s);
        }

        @Override // tencent.p644u0.C5549e.AbstractC5552c
        /* renamed from: j */
        public void mo3158j(View view, int i, int i2, int i3, int i4) {
            int width = view.getWidth();
            float width2 = (DrawerLayout.this.m12299a(view, 3) ? i + width : DrawerLayout.this.getWidth() - i) / width;
            DrawerLayout.this.m12286n(view, width2);
            view.setVisibility(width2 == 0.0f ? 4 : 0);
            DrawerLayout.this.invalidate();
        }

        @Override // tencent.p644u0.C5549e.AbstractC5552c
        /* renamed from: k */
        public void mo3157k(View view, float f, float f2) {
            int i;
            Objects.requireNonNull(DrawerLayout.this);
            float f3 = ((C0128e) view.getLayoutParams()).f923b;
            int width = view.getWidth();
            if (DrawerLayout.this.m12299a(view, 3)) {
                int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                i = (i2 > 0 || (i2 == 0 && f3 > 0.5f)) ? 0 : -width;
            } else {
                int width2 = DrawerLayout.this.getWidth();
                if (f < 0.0f || (f == 0.0f && f3 > 0.5f)) {
                    width2 -= width;
                }
                i = width2;
            }
            this.f932b.m3170x(i, view.getTop());
            DrawerLayout.this.invalidate();
        }

        @Override // tencent.p644u0.C5549e.AbstractC5552c
        /* renamed from: l */
        public boolean mo3156l(View view, int i) {
            return DrawerLayout.this.m12289k(view) && DrawerLayout.this.m12299a(view, this.f931a) && DrawerLayout.this.m12293g(view) == 0;
        }

        /* renamed from: m */
        public final void m12279m() {
            int i = 3;
            if (this.f931a == 3) {
                i = 5;
            }
            View d = DrawerLayout.this.m12296d(i);
            if (d != null) {
                DrawerLayout.this.m12298b(d);
            }
        }

        /* renamed from: n */
        public void m12278n() {
            DrawerLayout.this.removeCallbacks(this.f933c);
        }
    }

    public DrawerLayout(Context context) {
        this(context, null);
    }

    /* renamed from: i */
    public static boolean m12291i(View view) {
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        return (view.getImportantForAccessibility() == 4 || view.getImportantForAccessibility() == 2) ? false : true;
    }

    /* renamed from: a */
    public boolean m12299a(View view, int i) {
        return (m12292h(view) & i) == i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        if (getDescendantFocusability() != 393216) {
            int childCount = getChildCount();
            boolean z = false;
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                if (!m12289k(childAt)) {
                    this.f920z.add(childAt);
                } else if (!m12289k(childAt)) {
                    throw new IllegalArgumentException("View " + childAt + " is not a drawer");
                } else if ((((C0128e) childAt.getLayoutParams()).f925d & 1) == 1) {
                    childAt.addFocusables(arrayList, i, i2);
                    z = true;
                }
            }
            if (!z) {
                int size = this.f920z.size();
                for (int i4 = 0; i4 < size; i4++) {
                    View view = this.f920z.get(i4);
                    if (view.getVisibility() == 0) {
                        view.addFocusables(arrayList, i, i2);
                    }
                }
            }
            this.f920z.clear();
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (m12295e() != null || m12289k(view)) {
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            view.setImportantForAccessibility(4);
            return;
        }
        AtomicInteger atomicInteger2 = ViewCompat.f15283a;
        view.setImportantForAccessibility(1);
    }

    /* renamed from: b */
    public void m12298b(View view) {
        if (m12289k(view)) {
            C0128e eVar = (C0128e) view.getLayoutParams();
            if (this.f907m) {
                eVar.f923b = 0.0f;
                eVar.f925d = 0;
            } else {
                eVar.f925d |= 4;
                if (m12299a(view, 3)) {
                    this.f901g.m3168z(view, -view.getWidth(), view.getTop());
                } else {
                    this.f902h.m3168z(view, getWidth(), view.getTop());
                }
            }
            invalidate();
            return;
        }
        throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
    }

    /* renamed from: c */
    public void m12297c(boolean z) {
        boolean z2;
        int childCount = getChildCount();
        boolean z3 = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            C0128e eVar = (C0128e) childAt.getLayoutParams();
            if (m12289k(childAt) && (!z || eVar.f924c)) {
                int width = childAt.getWidth();
                if (m12299a(childAt, 3)) {
                    z2 = this.f901g.m3168z(childAt, -width, childAt.getTop());
                } else {
                    z2 = this.f902h.m3168z(childAt, getWidth(), childAt.getTop());
                }
                z3 |= z2;
                eVar.f924c = false;
            }
        }
        this.f903i.m12278n();
        this.f904j.m12278n();
        if (z3) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C0128e) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        int childCount = getChildCount();
        float f = 0.0f;
        for (int i = 0; i < childCount; i++) {
            f = Math.max(f, ((C0128e) getChildAt(i).getLayoutParams()).f923b);
        }
        this.f899e = f;
        boolean j = this.f901g.m3184j(true);
        boolean j2 = this.f902h.m3184j(true);
        if (j || j2) {
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            postInvalidateOnAnimation();
        }
    }

    /* renamed from: d */
    public View m12296d(int i) {
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i, getLayoutDirection()) & 7;
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if ((m12292h(childAt) & 7) == absoluteGravity) {
                return childAt;
            }
        }
        return null;
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        boolean z;
        if ((motionEvent.getSource() & 2) == 0 || motionEvent.getAction() == 10 || this.f899e <= 0.0f) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        int childCount = getChildCount();
        if (childCount == 0) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        for (int i = childCount - 1; i >= 0; i--) {
            View childAt = getChildAt(i);
            if (this.f893A == null) {
                this.f893A = new Rect();
            }
            childAt.getHitRect(this.f893A);
            if (this.f893A.contains((int) x, (int) y) && !m12290j(childAt)) {
                if (!childAt.getMatrix().isIdentity()) {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.offsetLocation(getScrollX() - childAt.getLeft(), getScrollY() - childAt.getTop());
                    Matrix matrix = childAt.getMatrix();
                    if (!matrix.isIdentity()) {
                        if (this.f894B == null) {
                            this.f894B = new Matrix();
                        }
                        matrix.invert(this.f894B);
                        obtain.transform(this.f894B);
                    }
                    z = childAt.dispatchGenericMotionEvent(obtain);
                    obtain.recycle();
                } else {
                    float scrollX = getScrollX() - childAt.getLeft();
                    float scrollY = getScrollY() - childAt.getTop();
                    motionEvent.offsetLocation(scrollX, scrollY);
                    z = childAt.dispatchGenericMotionEvent(motionEvent);
                    motionEvent.offsetLocation(-scrollX, -scrollY);
                }
                if (z) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        int height = getHeight();
        boolean j2 = m12290j(view);
        int width = getWidth();
        int save = canvas.save();
        int i2 = 0;
        if (j2) {
            int childCount = getChildCount();
            int i3 = 0;
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = getChildAt(i4);
                if (childAt != view && childAt.getVisibility() == 0) {
                    Drawable background = childAt.getBackground();
                    if ((background != null && background.getOpacity() == -1) && m12289k(childAt) && childAt.getHeight() >= height) {
                        if (m12299a(childAt, 3)) {
                            int right = childAt.getRight();
                            if (right > i3) {
                                i3 = right;
                            }
                        } else {
                            int left = childAt.getLeft();
                            if (left < width) {
                                width = left;
                            }
                        }
                    }
                }
            }
            canvas.clipRect(i3, 0, width, getHeight());
            i2 = i3;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(save);
        float f = this.f899e;
        if (f > 0.0f && j2) {
            this.f900f.setColor((((int) ((((-16777216) & i) >>> 24) * f)) << 24) | (this.f898d & 16777215));
            canvas.drawRect(i2, 0.0f, width, getHeight(), this.f900f);
        }
        return drawChild;
    }

    /* renamed from: e */
    public View m12295e() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if ((((C0128e) childAt.getLayoutParams()).f925d & 1) == 1) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: f */
    public View m12294f() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (m12289k(childAt)) {
                if (m12289k(childAt)) {
                    if (((C0128e) childAt.getLayoutParams()).f923b > 0.0f) {
                        return childAt;
                    }
                } else {
                    throw new IllegalArgumentException("View " + childAt + " is not a drawer");
                }
            }
        }
        return null;
    }

    /* renamed from: g */
    public int m12293g(View view) {
        if (m12289k(view)) {
            int i = ((C0128e) view.getLayoutParams()).f922a;
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            int layoutDirection = getLayoutDirection();
            if (i == 3) {
                int i2 = this.f908n;
                if (i2 != 3) {
                    return i2;
                }
                int i3 = layoutDirection == 0 ? this.f910p : this.f911q;
                if (i3 != 3) {
                    return i3;
                }
            } else if (i == 5) {
                int i4 = this.f909o;
                if (i4 != 3) {
                    return i4;
                }
                int i5 = layoutDirection == 0 ? this.f911q : this.f910p;
                if (i5 != 3) {
                    return i5;
                }
            } else if (i == 8388611) {
                int i6 = this.f910p;
                if (i6 != 3) {
                    return i6;
                }
                int i7 = layoutDirection == 0 ? this.f908n : this.f909o;
                if (i7 != 3) {
                    return i7;
                }
            } else if (i == 8388613) {
                int i8 = this.f911q;
                if (i8 != 3) {
                    return i8;
                }
                int i9 = layoutDirection == 0 ? this.f909o : this.f908n;
                if (i9 != 3) {
                    return i9;
                }
            }
            return 0;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C0128e(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0128e ? new C0128e((C0128e) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0128e((ViewGroup.MarginLayoutParams) layoutParams) : new C0128e(layoutParams);
    }

    public float getDrawerElevation() {
        return this.f896b;
    }

    public Drawable getStatusBarBackgroundDrawable() {
        return this.f917w;
    }

    /* renamed from: h */
    public int m12292h(View view) {
        int i = ((C0128e) view.getLayoutParams()).f922a;
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        return Gravity.getAbsoluteGravity(i, getLayoutDirection());
    }

    /* renamed from: j */
    public boolean m12290j(View view) {
        return ((C0128e) view.getLayoutParams()).f922a == 0;
    }

    /* renamed from: k */
    public boolean m12289k(View view) {
        int i = ((C0128e) view.getLayoutParams()).f922a;
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        return ((absoluteGravity & 3) == 0 && (absoluteGravity & 5) == 0) ? false : true;
    }

    /* renamed from: l */
    public void m12288l(View view) {
        if (m12289k(view)) {
            C0128e eVar = (C0128e) view.getLayoutParams();
            if (this.f907m) {
                eVar.f923b = 1.0f;
                eVar.f925d = 1;
                m12285o(view, true);
            } else {
                eVar.f925d |= 2;
                if (m12299a(view, 3)) {
                    this.f901g.m3168z(view, 0, view.getTop());
                } else {
                    this.f902h.m3168z(view, getWidth() - view.getWidth(), view.getTop());
                }
            }
            invalidate();
            return;
        }
        throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
    }

    /* renamed from: m */
    public void m12287m(int i, int i2) {
        View d;
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i2, getLayoutDirection());
        if (i2 == 3) {
            this.f908n = i;
        } else if (i2 == 5) {
            this.f909o = i;
        } else if (i2 == 8388611) {
            this.f910p = i;
        } else if (i2 == 8388613) {
            this.f911q = i;
        }
        if (i != 0) {
            (absoluteGravity == 3 ? this.f901g : this.f902h).m3192b();
        }
        if (i == 1) {
            View d2 = m12296d(absoluteGravity);
            if (d2 != null) {
                m12298b(d2);
            }
        } else if (i == 2 && (d = m12296d(absoluteGravity)) != null) {
            m12288l(d);
        }
    }

    /* renamed from: n */
    public void m12286n(View view, float f) {
        C0128e eVar = (C0128e) view.getLayoutParams();
        if (f != eVar.f923b) {
            eVar.f923b = f;
            List<AbstractC0127d> list = this.f914t;
            if (list != null) {
                int size = list.size();
                while (true) {
                    size--;
                    if (size >= 0) {
                        this.f914t.get(size).m12282b(view, f);
                    } else {
                        return;
                    }
                }
            }
        }
    }

    /* renamed from: o */
    public final void m12285o(View view, boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if ((z || m12289k(childAt)) && (!z || childAt != view)) {
                AtomicInteger atomicInteger = ViewCompat.f15283a;
                childAt.setImportantForAccessibility(4);
            } else {
                AtomicInteger atomicInteger2 = ViewCompat.f15283a;
                childAt.setImportantForAccessibility(1);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f907m = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f907m = true;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f919y && this.f917w != null) {
            Object obj = this.f918x;
            int systemWindowInsetTop = obj != null ? ((WindowInsets) obj).getSystemWindowInsetTop() : 0;
            if (systemWindowInsetTop > 0) {
                this.f917w.setBounds(0, 0, getWidth(), systemWindowInsetTop);
                this.f917w.draw(canvas);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001b, code lost:
        if (r0 != 3) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0051 A[LOOP:0: B:10:0x0024->B:19:0x0051, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x004f A[SYNTHETIC] */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r9) {
        /*
            r8 = this;
            int r0 = r9.getActionMasked()
            tencent.u0.e r1 = r8.f901g
            boolean r1 = r1.m3169y(r9)
            tencent.u0.e r2 = r8.f902h
            boolean r2 = r2.m3169y(r9)
            r1 = r1 | r2
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L69
            if (r0 == r3) goto L62
            r9 = 2
            if (r0 == r9) goto L1e
            r9 = 3
            if (r0 == r9) goto L62
            goto L67
        L1e:
            tencent.u0.e r9 = r8.f901g
            float[] r0 = r9.f20959d
            int r0 = r0.length
            r4 = r2
        L24:
            if (r4 >= r0) goto L54
            boolean r5 = r9.m3179o(r4)
            if (r5 != 0) goto L2d
            goto L4c
        L2d:
            float[] r5 = r9.f20961f
            r5 = r5[r4]
            float[] r6 = r9.f20959d
            r6 = r6[r4]
            float r5 = r5 - r6
            float[] r6 = r9.f20962g
            r6 = r6[r4]
            float[] r7 = r9.f20960e
            r7 = r7[r4]
            float r6 = r6 - r7
            float r5 = r5 * r5
            float r6 = r6 * r6
            float r6 = r6 + r5
            int r5 = r9.f20957b
            int r5 = r5 * r5
            float r5 = (float) r5
            int r5 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r5 <= 0) goto L4c
            r5 = r3
            goto L4d
        L4c:
            r5 = r2
        L4d:
            if (r5 == 0) goto L51
            r9 = r3
            goto L55
        L51:
            int r4 = r4 + 1
            goto L24
        L54:
            r9 = r2
        L55:
            if (r9 == 0) goto L67
            androidx.drawerlayout.widget.DrawerLayout$g r9 = r8.f903i
            r9.m12278n()
            androidx.drawerlayout.widget.DrawerLayout$g r9 = r8.f904j
            r9.m12278n()
            goto L67
        L62:
            r8.m12297c(r3)
            r8.f912r = r2
        L67:
            r9 = r2
            goto L91
        L69:
            float r0 = r9.getX()
            float r9 = r9.getY()
            r8.f915u = r0
            r8.f916v = r9
            float r4 = r8.f899e
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto L8e
            tencent.u0.e r4 = r8.f901g
            int r0 = (int) r0
            int r9 = (int) r9
            android.view.View r9 = r4.m3181m(r0, r9)
            if (r9 == 0) goto L8e
            boolean r9 = r8.m12290j(r9)
            if (r9 == 0) goto L8e
            r9 = r3
            goto L8f
        L8e:
            r9 = r2
        L8f:
            r8.f912r = r2
        L91:
            if (r1 != 0) goto Lb6
            if (r9 != 0) goto Lb6
            int r9 = r8.getChildCount()
            r0 = r2
        L9a:
            if (r0 >= r9) goto Laf
            android.view.View r1 = r8.getChildAt(r0)
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            androidx.drawerlayout.widget.DrawerLayout$e r1 = (androidx.drawerlayout.widget.DrawerLayout.C0128e) r1
            boolean r1 = r1.f924c
            if (r1 == 0) goto Lac
            r9 = r3
            goto Lb0
        Lac:
            int r0 = r0 + 1
            goto L9a
        Laf:
            r9 = r2
        Lb0:
            if (r9 != 0) goto Lb6
            boolean r9 = r8.f912r
            if (r9 == 0) goto Lb7
        Lb6:
            r2 = r3
        Lb7:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.drawerlayout.widget.DrawerLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            if (m12294f() != null) {
                keyEvent.startTracking();
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i != 4) {
            return super.onKeyUp(i, keyEvent);
        }
        View f = m12294f();
        if (f != null && m12293g(f) == 0) {
            m12297c(false);
        }
        return f != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        int i5;
        int i6;
        boolean z2 = true;
        this.f906l = true;
        int i7 = i3 - i;
        int childCount = getChildCount();
        int i8 = 0;
        while (i8 < childCount) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                C0128e eVar = (C0128e) childAt.getLayoutParams();
                if (m12290j(childAt)) {
                    int i9 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin;
                    childAt.layout(i9, ((ViewGroup.MarginLayoutParams) eVar).topMargin, childAt.getMeasuredWidth() + i9, childAt.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar).topMargin);
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (m12299a(childAt, 3)) {
                        float f2 = measuredWidth;
                        i5 = (-measuredWidth) + ((int) (eVar.f923b * f2));
                        f = (measuredWidth + i5) / f2;
                    } else {
                        float f3 = measuredWidth;
                        f = (i7 - i6) / f3;
                        i5 = i7 - ((int) (eVar.f923b * f3));
                    }
                    boolean z3 = f != eVar.f923b ? z2 : false;
                    int i10 = eVar.f922a & UMErrorCode.E_UM_BE_DEFLATE_FAILED;
                    if (i10 == 16) {
                        int i11 = i4 - i2;
                        int i12 = (i11 - measuredHeight) / 2;
                        int i13 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
                        if (i12 < i13) {
                            i12 = i13;
                        } else {
                            int i14 = i12 + measuredHeight;
                            int i15 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
                            if (i14 > i11 - i15) {
                                i12 = (i11 - i15) - measuredHeight;
                            }
                        }
                        childAt.layout(i5, i12, measuredWidth + i5, measuredHeight + i12);
                    } else if (i10 != 80) {
                        int i16 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
                        childAt.layout(i5, i16, measuredWidth + i5, measuredHeight + i16);
                    } else {
                        int i17 = i4 - i2;
                        childAt.layout(i5, (i17 - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin) - childAt.getMeasuredHeight(), measuredWidth + i5, i17 - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
                    }
                    if (z3) {
                        m12286n(childAt, f);
                    }
                    int i18 = eVar.f923b > 0.0f ? 0 : 4;
                    if (childAt.getVisibility() != i18) {
                        childAt.setVisibility(i18);
                    }
                }
            }
            i8++;
            z2 = true;
        }
        this.f906l = false;
        this.f907m = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0050  */
    @Override // android.view.View
    @android.annotation.SuppressLint({"WrongConstant"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r17, int r18) {
        /*
            Method dump skipped, instructions count: 446
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.drawerlayout.widget.DrawerLayout.onMeasure(int, int):void");
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        View d;
        if (!(parcelable instanceof C0129f)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0129f fVar = (C0129f) parcelable;
        super.onRestoreInstanceState(fVar.f20428a);
        int i = fVar.f926c;
        if (!(i == 0 || (d = m12296d(i)) == null)) {
            m12288l(d);
        }
        int i2 = fVar.f927d;
        if (i2 != 3) {
            m12287m(i2, 3);
        }
        int i3 = fVar.f928e;
        if (i3 != 3) {
            m12287m(i3, 5);
        }
        int i4 = fVar.f929f;
        if (i4 != 3) {
            m12287m(i4, 8388611);
        }
        int i5 = fVar.f930g;
        if (i5 != 3) {
            m12287m(i5, 8388613);
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        C0129f fVar = new C0129f(super.onSaveInstanceState());
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            C0128e eVar = (C0128e) getChildAt(i).getLayoutParams();
            int i2 = eVar.f925d;
            boolean z = true;
            boolean z2 = i2 == 1;
            if (i2 != 2) {
                z = false;
            }
            if (z2 || z) {
                fVar.f926c = eVar.f922a;
                break;
            }
        }
        fVar.f927d = this.f908n;
        fVar.f928e = this.f909o;
        fVar.f929f = this.f910p;
        fVar.f930g = this.f911q;
        return fVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0056, code lost:
        if (m12293g(r7) != 2) goto L19;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            tencent.u0.e r0 = r6.f901g
            r0.m3176r(r7)
            tencent.u0.e r0 = r6.f902h
            r0.m3176r(r7)
            int r0 = r7.getAction()
            r0 = r0 & 255(0xff, float:3.57E-43)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L5d
            if (r0 == r2) goto L20
            r7 = 3
            if (r0 == r7) goto L1a
            goto L6b
        L1a:
            r6.m12297c(r2)
            r6.f912r = r1
            goto L6b
        L20:
            float r0 = r7.getX()
            float r7 = r7.getY()
            tencent.u0.e r3 = r6.f901g
            int r4 = (int) r0
            int r5 = (int) r7
            android.view.View r3 = r3.m3181m(r4, r5)
            if (r3 == 0) goto L58
            boolean r3 = r6.m12290j(r3)
            if (r3 == 0) goto L58
            float r3 = r6.f915u
            float r0 = r0 - r3
            float r3 = r6.f916v
            float r7 = r7 - r3
            tencent.u0.e r3 = r6.f901g
            int r3 = r3.f20957b
            float r0 = r0 * r0
            float r7 = r7 * r7
            float r7 = r7 + r0
            int r3 = r3 * r3
            float r0 = (float) r3
            int r7 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r7 >= 0) goto L58
            android.view.View r7 = r6.m12295e()
            if (r7 == 0) goto L58
            int r7 = r6.m12293g(r7)
            r0 = 2
            if (r7 != r0) goto L59
        L58:
            r1 = r2
        L59:
            r6.m12297c(r1)
            goto L6b
        L5d:
            float r0 = r7.getX()
            float r7 = r7.getY()
            r6.f915u = r0
            r6.f916v = r7
            r6.f912r = r1
        L6b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.drawerlayout.widget.DrawerLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* renamed from: p */
    public void m12284p(int i, View view) {
        View rootView;
        int i2 = this.f901g.f20956a;
        int i3 = this.f902h.f20956a;
        int i4 = 2;
        if (i2 == 1 || i3 == 1) {
            i4 = 1;
        } else if (!(i2 == 2 || i3 == 2)) {
            i4 = 0;
        }
        if (view != null && i == 0) {
            float f = ((C0128e) view.getLayoutParams()).f923b;
            if (f == 0.0f) {
                C0128e eVar = (C0128e) view.getLayoutParams();
                if ((eVar.f925d & 1) == 1) {
                    eVar.f925d = 0;
                    List<AbstractC0127d> list = this.f914t;
                    if (list != null) {
                        for (int size = list.size() - 1; size >= 0; size--) {
                            this.f914t.get(size).m12280d(view);
                        }
                    }
                    m12285o(view, false);
                    if (hasWindowFocus() && (rootView = getRootView()) != null) {
                        rootView.sendAccessibilityEvent(32);
                    }
                }
            } else if (f == 1.0f) {
                C0128e eVar2 = (C0128e) view.getLayoutParams();
                if ((eVar2.f925d & 1) == 0) {
                    eVar2.f925d = 1;
                    List<AbstractC0127d> list2 = this.f914t;
                    if (list2 != null) {
                        for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
                            this.f914t.get(size2).m12281c(view);
                        }
                    }
                    m12285o(view, true);
                    if (hasWindowFocus()) {
                        sendAccessibilityEvent(32);
                    }
                }
            }
        }
        if (i4 != this.f905k) {
            this.f905k = i4;
            List<AbstractC0127d> list3 = this.f914t;
            if (list3 != null) {
                for (int size3 = list3.size() - 1; size3 >= 0; size3--) {
                    this.f914t.get(size3).m12283a(i4);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        if (z) {
            m12297c(true);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (!this.f906l) {
            super.requestLayout();
        }
    }

    public void setDrawerElevation(float f) {
        this.f896b = f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (m12289k(childAt)) {
                float f2 = this.f896b;
                AtomicInteger atomicInteger = ViewCompat.f15283a;
                childAt.setElevation(f2);
            }
        }
    }

    @Deprecated
    public void setDrawerListener(AbstractC0127d dVar) {
        List<AbstractC0127d> list;
        AbstractC0127d dVar2 = this.f913s;
        if (!(dVar2 == null || dVar2 == null || (list = this.f914t) == null)) {
            list.remove(dVar2);
        }
        if (dVar != null) {
            if (this.f914t == null) {
                this.f914t = new ArrayList();
            }
            this.f914t.add(dVar);
        }
        this.f913s = dVar;
    }

    public void setDrawerLockMode(int i) {
        m12287m(i, 3);
        m12287m(i, 5);
    }

    public void setScrimColor(int i) {
        this.f898d = i;
        invalidate();
    }

    public void setStatusBarBackground(Drawable drawable) {
        this.f917w = drawable;
        invalidate();
    }

    public void setStatusBarBackgroundColor(int i) {
        this.f917w = new ColorDrawable(i);
        invalidate();
    }

    public DrawerLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0128e(getContext(), attributeSet);
    }

    public DrawerLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f895a = new C0126c();
        this.f898d = -1728053248;
        this.f900f = new Paint();
        this.f907m = true;
        this.f908n = 3;
        this.f909o = 3;
        this.f910p = 3;
        this.f911q = 3;
        setDescendantFocusability(NeuQuant.alpharadbias);
        float f = getResources().getDisplayMetrics().density;
        this.f897c = (int) ((64.0f * f) + 0.5f);
        float f2 = 400.0f * f;
        C0131g gVar = new C0131g(3);
        this.f903i = gVar;
        C0131g gVar2 = new C0131g(5);
        this.f904j = gVar2;
        C5549e k = C5549e.m3183k(this, 1.0f, gVar);
        this.f901g = k;
        k.f20971p = 1;
        k.f20969n = f2;
        gVar.f932b = k;
        C5549e k2 = C5549e.m3183k(this, 1.0f, gVar2);
        this.f902h = k2;
        k2.f20971p = 2;
        k2.f20969n = f2;
        gVar2.f932b = k2;
        setFocusableInTouchMode(true);
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        setImportantForAccessibility(1);
        ViewCompat.m6522q(this, new C0125b());
        setMotionEventSplittingEnabled(false);
        if (getFitsSystemWindows()) {
            setOnApplyWindowInsetsListener(new View$OnApplyWindowInsetsListenerC0124a(this));
            setSystemUiVisibility(1280);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(f891C);
            try {
                this.f917w = obtainStyledAttributes.getDrawable(0);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        this.f896b = f * 10.0f;
        this.f920z = new ArrayList<>();
    }

    public void setStatusBarBackground(int i) {
        Drawable drawable;
        if (i != 0) {
            Context context = getContext();
            Object obj = ContextCompat.f8603a;
            drawable = context.getDrawable(i);
        } else {
            drawable = null;
        }
        this.f917w = drawable;
        invalidate();
    }

    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$e */
    /* loaded from: classes.dex */
    public static class C0128e extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        public int f922a;

        /* renamed from: b */
        public float f923b;

        /* renamed from: c */
        public boolean f924c;

        /* renamed from: d */
        public int f925d;

        public C0128e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f922a = 0;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, DrawerLayout.f892D);
            this.f922a = obtainStyledAttributes.getInt(0, 0);
            obtainStyledAttributes.recycle();
        }

        public C0128e(int i, int i2) {
            super(i, i2);
            this.f922a = 0;
        }

        public C0128e(C0128e eVar) {
            super((ViewGroup.MarginLayoutParams) eVar);
            this.f922a = 0;
            this.f922a = eVar.f922a;
        }

        public C0128e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f922a = 0;
        }

        public C0128e(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f922a = 0;
        }
    }

    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$f */
    /* loaded from: classes.dex */
    public static class C0129f extends AbsSavedState {
        public static final Parcelable.Creator<C0129f> CREATOR = new C0130a();

        /* renamed from: c */
        public int f926c;

        /* renamed from: d */
        public int f927d;

        /* renamed from: e */
        public int f928e;

        /* renamed from: f */
        public int f929f;

        /* renamed from: g */
        public int f930g;

        /* renamed from: androidx.drawerlayout.widget.DrawerLayout$f$a */
        /* loaded from: classes.dex */
        public static class C0130a implements Parcelable.ClassLoaderCreator<C0129f> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public C0129f createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C0129f(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i) {
                return new C0129f[i];
            }

            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new C0129f(parcel, null);
            }
        }

        public C0129f(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f926c = 0;
            this.f926c = parcel.readInt();
            this.f927d = parcel.readInt();
            this.f928e = parcel.readInt();
            this.f929f = parcel.readInt();
            this.f930g = parcel.readInt();
        }

        @Override // tencent.p613t0.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f20428a, i);
            parcel.writeInt(this.f926c);
            parcel.writeInt(this.f927d);
            parcel.writeInt(this.f928e);
            parcel.writeInt(this.f929f);
            parcel.writeInt(this.f930g);
        }

        public C0129f(Parcelable parcelable) {
            super(parcelable);
            this.f926c = 0;
        }
    }
}
