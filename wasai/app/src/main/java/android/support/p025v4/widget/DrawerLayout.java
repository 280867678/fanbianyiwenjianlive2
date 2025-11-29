package android.support.p025v4.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.p025v4.content.ContextCompat;
import android.support.p025v4.graphics.drawable.DrawableCompat;
import android.support.p025v4.view.AbsSavedState;
import android.support.p025v4.view.AccessibilityDelegateCompat;
import android.support.p025v4.view.GravityCompat;
import android.support.p025v4.view.ViewCompat;
import android.support.p025v4.view.p034a.AccessibilityNodeInfoCompat;
import android.support.p025v4.widget.ViewDragHelper;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import com.tencent.imsdk.TIMImageElem;
import java.util.ArrayList;
import java.util.List;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* renamed from: android.support.v4.widget.g */
/* loaded from: classes.dex */
public class DrawerLayout extends ViewGroup {

    /* renamed from: b */
    static final boolean f2554b;

    /* renamed from: d */
    private static final boolean f2556d;

    /* renamed from: A */
    private float f2557A;

    /* renamed from: B */
    private Drawable f2558B;

    /* renamed from: C */
    private Drawable f2559C;

    /* renamed from: D */
    private Drawable f2560D;

    /* renamed from: E */
    private Object f2561E;

    /* renamed from: F */
    private boolean f2562F;

    /* renamed from: G */
    private Drawable f2563G;

    /* renamed from: H */
    private Drawable f2564H;

    /* renamed from: I */
    private Drawable f2565I;

    /* renamed from: J */
    private Drawable f2566J;

    /* renamed from: K */
    private final ArrayList<View> f2567K;

    /* renamed from: L */
    private Rect f2568L;

    /* renamed from: M */
    private Matrix f2569M;

    /* renamed from: e */
    private final C0501a f2570e;

    /* renamed from: f */
    private float f2571f;

    /* renamed from: g */
    private int f2572g;

    /* renamed from: h */
    private int f2573h;

    /* renamed from: i */
    private float f2574i;

    /* renamed from: j */
    private Paint f2575j;

    /* renamed from: k */
    private final ViewDragHelper f2576k;

    /* renamed from: l */
    private final ViewDragHelper f2577l;

    /* renamed from: m */
    private final C0506e f2578m;

    /* renamed from: n */
    private final C0506e f2579n;

    /* renamed from: o */
    private int f2580o;

    /* renamed from: p */
    private boolean f2581p;

    /* renamed from: q */
    private boolean f2582q;

    /* renamed from: r */
    private int f2583r;

    /* renamed from: s */
    private int f2584s;

    /* renamed from: t */
    private int f2585t;

    /* renamed from: u */
    private int f2586u;

    /* renamed from: v */
    private boolean f2587v;

    /* renamed from: w */
    private boolean f2588w;

    /* renamed from: x */
    private AbstractC0502b f2589x;

    /* renamed from: y */
    private List<AbstractC0502b> f2590y;

    /* renamed from: z */
    private float f2591z;

    /* renamed from: c */
    private static final int[] f2555c = {16843828};

    /* renamed from: a */
    static final int[] f2553a = {16842931};

    /* compiled from: DrawerLayout.java */
    /* renamed from: android.support.v4.widget.g$b */
    /* loaded from: classes.dex */
    public interface AbstractC0502b {
        /* renamed from: a */
        void mo23351a(int i);

        /* renamed from: a */
        void mo23350a(View view);

        /* renamed from: a */
        void mo23349a(View view, float f);

        /* renamed from: b */
        void mo23347b(View view);
    }

    static {
        boolean z = true;
        f2554b = Build.VERSION.SDK_INT >= 19;
        if (Build.VERSION.SDK_INT < 21) {
            z = false;
        }
        f2556d = z;
    }

    public void setDrawerElevation(float f) {
        this.f2571f = f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (m23494g(childAt)) {
                ViewCompat.m23700a(childAt, this.f2571f);
            }
        }
    }

    public float getDrawerElevation() {
        if (f2556d) {
            return this.f2571f;
        }
        return 0.0f;
    }

    public void setScrimColor(int i) {
        this.f2573h = i;
        invalidate();
    }

    @Deprecated
    public void setDrawerListener(AbstractC0502b bVar) {
        AbstractC0502b bVar2 = this.f2589x;
        if (bVar2 != null) {
            m23511b(bVar2);
        }
        if (bVar != null) {
            m23520a(bVar);
        }
        this.f2589x = bVar;
    }

    /* renamed from: a */
    public void m23520a(AbstractC0502b bVar) {
        if (bVar != null) {
            if (this.f2590y == null) {
                this.f2590y = new ArrayList();
            }
            this.f2590y.add(bVar);
        }
    }

    /* renamed from: b */
    public void m23511b(AbstractC0502b bVar) {
        List<AbstractC0502b> list;
        if (bVar != null && (list = this.f2590y) != null) {
            list.remove(bVar);
        }
    }

    public void setDrawerLockMode(int i) {
        m23523a(i, 3);
        m23523a(i, 5);
    }

    /* renamed from: a */
    public void m23523a(int i, int i2) {
        int a = GravityCompat.m23753a(i2, ViewCompat.m23671f(this));
        if (i2 == 3) {
            this.f2583r = i;
        } else if (i2 == 5) {
            this.f2584s = i;
        } else if (i2 == 8388611) {
            this.f2585t = i;
        } else if (i2 == 8388613) {
            this.f2586u = i;
        }
        if (i != 0) {
            (a == 3 ? this.f2576k : this.f2577l).m23411e();
        }
        switch (i) {
            case 1:
                View b = m23512b(a);
                if (b != null) {
                    m23491i(b);
                    return;
                }
                return;
            case 2:
                View b2 = m23512b(a);
                if (b2 != null) {
                    m23492h(b2);
                    return;
                }
                return;
            default:
                return;
        }
    }

    /* renamed from: a */
    public int m23524a(int i) {
        int f = ViewCompat.m23671f(this);
        if (i == 3) {
            int i2 = this.f2583r;
            if (i2 != 3) {
                return i2;
            }
            int i3 = f == 0 ? this.f2585t : this.f2586u;
            if (i3 != 3) {
                return i3;
            }
            return 0;
        } else if (i == 5) {
            int i4 = this.f2584s;
            if (i4 != 3) {
                return i4;
            }
            int i5 = f == 0 ? this.f2586u : this.f2585t;
            if (i5 != 3) {
                return i5;
            }
            return 0;
        } else if (i == 8388611) {
            int i6 = this.f2585t;
            if (i6 != 3) {
                return i6;
            }
            int i7 = f == 0 ? this.f2583r : this.f2584s;
            if (i7 != 3) {
                return i7;
            }
            return 0;
        } else if (i != 8388613) {
            return 0;
        } else {
            int i8 = this.f2586u;
            if (i8 != 3) {
                return i8;
            }
            int i9 = f == 0 ? this.f2584s : this.f2583r;
            if (i9 != 3) {
                return i9;
            }
            return 0;
        }
    }

    /* renamed from: a */
    public int m23518a(View view) {
        if (m23494g(view)) {
            return m23524a(((C0503c) view.getLayoutParams()).f2592a);
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    /* renamed from: a */
    private boolean m23525a(float f, float f2, View view) {
        if (this.f2568L == null) {
            this.f2568L = new Rect();
        }
        view.getHitRect(this.f2568L);
        return this.f2568L.contains((int) f, (int) f2);
    }

    /* renamed from: a */
    private boolean m23519a(MotionEvent motionEvent, View view) {
        if (!view.getMatrix().isIdentity()) {
            MotionEvent b = m23510b(motionEvent, view);
            boolean dispatchGenericMotionEvent = view.dispatchGenericMotionEvent(b);
            b.recycle();
            return dispatchGenericMotionEvent;
        }
        float scrollX = getScrollX() - view.getLeft();
        float scrollY = getScrollY() - view.getTop();
        motionEvent.offsetLocation(scrollX, scrollY);
        boolean dispatchGenericMotionEvent2 = view.dispatchGenericMotionEvent(motionEvent);
        motionEvent.offsetLocation(-scrollX, -scrollY);
        return dispatchGenericMotionEvent2;
    }

    /* renamed from: b */
    private MotionEvent m23510b(MotionEvent motionEvent, View view) {
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.offsetLocation(getScrollX() - view.getLeft(), getScrollY() - view.getTop());
        Matrix matrix = view.getMatrix();
        if (!matrix.isIdentity()) {
            if (this.f2569M == null) {
                this.f2569M = new Matrix();
            }
            matrix.invert(this.f2569M);
            obtain.transform(this.f2569M);
        }
        return obtain;
    }

    /* renamed from: a */
    void m23522a(int i, int i2, View view) {
        int a = this.f2576k.m23445a();
        int a2 = this.f2577l.m23445a();
        int i3 = 2;
        if (a == 1 || a2 == 1) {
            i3 = 1;
        } else if (!(a == 2 || a2 == 2)) {
            i3 = 0;
        }
        if (view != null && i2 == 0) {
            C0503c cVar = (C0503c) view.getLayoutParams();
            if (cVar.f2593b == 0.0f) {
                m23509b(view);
            } else if (cVar.f2593b == 1.0f) {
                m23504c(view);
            }
        }
        if (i3 != this.f2580o) {
            this.f2580o = i3;
            List<AbstractC0502b> list = this.f2590y;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f2590y.get(size).mo23351a(i3);
                }
            }
        }
    }

    /* renamed from: b */
    void m23509b(View view) {
        View rootView;
        C0503c cVar = (C0503c) view.getLayoutParams();
        if ((cVar.f2595d & 1) == 1) {
            cVar.f2595d = 0;
            List<AbstractC0502b> list = this.f2590y;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f2590y.get(size).mo23347b(view);
                }
            }
            m23502c(view, false);
            if (hasWindowFocus() && (rootView = getRootView()) != null) {
                rootView.sendAccessibilityEvent(32);
            }
        }
    }

    /* renamed from: c */
    void m23504c(View view) {
        C0503c cVar = (C0503c) view.getLayoutParams();
        if ((cVar.f2595d & 1) == 0) {
            cVar.f2595d = 1;
            List<AbstractC0502b> list = this.f2590y;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f2590y.get(size).mo23350a(view);
                }
            }
            m23502c(view, true);
            if (hasWindowFocus()) {
                sendAccessibilityEvent(32);
            }
        }
    }

    /* renamed from: c */
    private void m23502c(View view, boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if ((z || m23494g(childAt)) && (!z || childAt != view)) {
                ViewCompat.m23676c(childAt, 4);
            } else {
                ViewCompat.m23676c(childAt, 1);
            }
        }
    }

    /* renamed from: a */
    void m23517a(View view, float f) {
        List<AbstractC0502b> list = this.f2590y;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f2590y.get(size).mo23349a(view, f);
            }
        }
    }

    /* renamed from: b */
    void m23508b(View view, float f) {
        C0503c cVar = (C0503c) view.getLayoutParams();
        if (f != cVar.f2593b) {
            cVar.f2593b = f;
            m23517a(view, f);
        }
    }

    /* renamed from: d */
    float m23500d(View view) {
        return ((C0503c) view.getLayoutParams()).f2593b;
    }

    /* renamed from: e */
    int m23498e(View view) {
        return GravityCompat.m23753a(((C0503c) view.getLayoutParams()).f2592a, ViewCompat.m23671f(this));
    }

    /* renamed from: a */
    boolean m23516a(View view, int i) {
        return (m23498e(view) & i) == i;
    }

    /* renamed from: a */
    View m23526a() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if ((((C0503c) childAt.getLayoutParams()).f2595d & 1) == 1) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: c */
    void m23503c(View view, float f) {
        float d = m23500d(view);
        float width = view.getWidth();
        int i = ((int) (width * f)) - ((int) (d * width));
        if (!m23516a(view, 3)) {
            i = -i;
        }
        view.offsetLeftAndRight(i);
        m23508b(view, f);
    }

    /* renamed from: b */
    View m23512b(int i) {
        int a = GravityCompat.m23753a(i, ViewCompat.m23671f(this)) & 7;
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if ((m23498e(childAt) & 7) == a) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: c */
    static String m23505c(int i) {
        return (i & 3) == 3 ? "LEFT" : (i & 5) == 5 ? "RIGHT" : Integer.toHexString(i);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f2582q = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f2582q = true;
    }

    @Override // android.view.View
    @SuppressLint({"WrongConstant"})
    protected void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (!(mode == 1073741824 && mode2 == 1073741824)) {
            if (isInEditMode()) {
                if (mode != Integer.MIN_VALUE && mode == 0) {
                    size = 300;
                }
                if (mode2 != Integer.MIN_VALUE && mode2 == 0) {
                    size2 = 300;
                }
            } else {
                throw new IllegalArgumentException("DrawerLayout must be measured with MeasureSpec.EXACTLY.");
            }
        }
        setMeasuredDimension(size, size2);
        int i3 = 0;
        boolean z = this.f2561E != null && ViewCompat.m23658p(this);
        int f = ViewCompat.m23671f(this);
        int childCount = getChildCount();
        int i4 = 0;
        boolean z2 = false;
        boolean z3 = false;
        while (i4 < childCount) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8) {
                C0503c cVar = (C0503c) childAt.getLayoutParams();
                if (z) {
                    int a = GravityCompat.m23753a(cVar.f2592a, f);
                    if (ViewCompat.m23658p(childAt)) {
                        if (Build.VERSION.SDK_INT >= 21) {
                            WindowInsets windowInsets = (WindowInsets) this.f2561E;
                            if (a == 3) {
                                windowInsets = windowInsets.replaceSystemWindowInsets(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), i3, windowInsets.getSystemWindowInsetBottom());
                            } else if (a == 5) {
                                windowInsets = windowInsets.replaceSystemWindowInsets(i3, windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
                            }
                            childAt.dispatchApplyWindowInsets(windowInsets);
                        }
                    } else if (Build.VERSION.SDK_INT >= 21) {
                        WindowInsets windowInsets2 = (WindowInsets) this.f2561E;
                        if (a == 3) {
                            windowInsets2 = windowInsets2.replaceSystemWindowInsets(windowInsets2.getSystemWindowInsetLeft(), windowInsets2.getSystemWindowInsetTop(), i3, windowInsets2.getSystemWindowInsetBottom());
                        } else if (a == 5) {
                            windowInsets2 = windowInsets2.replaceSystemWindowInsets(i3, windowInsets2.getSystemWindowInsetTop(), windowInsets2.getSystemWindowInsetRight(), windowInsets2.getSystemWindowInsetBottom());
                        }
                        cVar.leftMargin = windowInsets2.getSystemWindowInsetLeft();
                        cVar.topMargin = windowInsets2.getSystemWindowInsetTop();
                        cVar.rightMargin = windowInsets2.getSystemWindowInsetRight();
                        cVar.bottomMargin = windowInsets2.getSystemWindowInsetBottom();
                    }
                }
                if (m23496f(childAt)) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((size - cVar.leftMargin) - cVar.rightMargin, NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE), View.MeasureSpec.makeMeasureSpec((size2 - cVar.topMargin) - cVar.bottomMargin, NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE));
                } else if (m23494g(childAt)) {
                    if (f2556d) {
                        float l = ViewCompat.m23662l(childAt);
                        float f2 = this.f2571f;
                        if (l != f2) {
                            ViewCompat.m23700a(childAt, f2);
                        }
                    }
                    int e = m23498e(childAt) & 7;
                    boolean z4 = e == 3;
                    if ((!z4 || !z2) && (z4 || !z3)) {
                        if (z4) {
                            z2 = true;
                        } else {
                            z3 = true;
                        }
                        childAt.measure(getChildMeasureSpec(i, this.f2572g + cVar.leftMargin + cVar.rightMargin, cVar.width), getChildMeasureSpec(i2, cVar.topMargin + cVar.bottomMargin, cVar.height));
                        i4++;
                        i3 = 0;
                    } else {
                        throw new IllegalStateException("Child drawer has absolute gravity " + m23505c(e) + " but this DrawerLayout already has a drawer view along that edge");
                    }
                } else {
                    throw new IllegalStateException("Child " + childAt + " at index " + i4 + " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
                }
            }
            i4++;
            i3 = 0;
        }
    }

    /* renamed from: d */
    private void m23501d() {
        if (!f2556d) {
            this.f2559C = m23499e();
            this.f2560D = m23497f();
        }
    }

    /* renamed from: e */
    private Drawable m23499e() {
        int f = ViewCompat.m23671f(this);
        if (f == 0) {
            Drawable drawable = this.f2563G;
            if (drawable != null) {
                m23521a(drawable, f);
                return this.f2563G;
            }
        } else {
            Drawable drawable2 = this.f2564H;
            if (drawable2 != null) {
                m23521a(drawable2, f);
                return this.f2564H;
            }
        }
        return this.f2565I;
    }

    /* renamed from: f */
    private Drawable m23497f() {
        int f = ViewCompat.m23671f(this);
        if (f == 0) {
            Drawable drawable = this.f2564H;
            if (drawable != null) {
                m23521a(drawable, f);
                return this.f2564H;
            }
        } else {
            Drawable drawable2 = this.f2563G;
            if (drawable2 != null) {
                m23521a(drawable2, f);
                return this.f2563G;
            }
        }
        return this.f2566J;
    }

    /* renamed from: a */
    private boolean m23521a(Drawable drawable, int i) {
        if (drawable == null || !DrawableCompat.m24194b(drawable)) {
            return false;
        }
        DrawableCompat.m24193b(drawable, i);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        int i5;
        int i6;
        this.f2581p = true;
        int i7 = i3 - i;
        int childCount = getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                C0503c cVar = (C0503c) childAt.getLayoutParams();
                if (m23496f(childAt)) {
                    childAt.layout(cVar.leftMargin, cVar.topMargin, cVar.leftMargin + childAt.getMeasuredWidth(), cVar.topMargin + childAt.getMeasuredHeight());
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (m23516a(childAt, 3)) {
                        float f2 = measuredWidth;
                        i5 = (-measuredWidth) + ((int) (cVar.f2593b * f2));
                        f = (measuredWidth + i5) / f2;
                    } else {
                        float f3 = measuredWidth;
                        f = (i7 - i6) / f3;
                        i5 = i7 - ((int) (cVar.f2593b * f3));
                    }
                    boolean z2 = f != cVar.f2593b;
                    int i9 = cVar.f2592a & 112;
                    if (i9 == 16) {
                        int i10 = i4 - i2;
                        int i11 = (i10 - measuredHeight) / 2;
                        if (i11 < cVar.topMargin) {
                            i11 = cVar.topMargin;
                        } else if (i11 + measuredHeight > i10 - cVar.bottomMargin) {
                            i11 = (i10 - cVar.bottomMargin) - measuredHeight;
                        }
                        childAt.layout(i5, i11, measuredWidth + i5, measuredHeight + i11);
                    } else if (i9 != 80) {
                        childAt.layout(i5, cVar.topMargin, measuredWidth + i5, cVar.topMargin + measuredHeight);
                    } else {
                        int i12 = i4 - i2;
                        childAt.layout(i5, (i12 - cVar.bottomMargin) - childAt.getMeasuredHeight(), measuredWidth + i5, i12 - cVar.bottomMargin);
                    }
                    if (z2) {
                        m23508b(childAt, f);
                    }
                    int i13 = cVar.f2593b > 0.0f ? 0 : 4;
                    if (childAt.getVisibility() != i13) {
                        childAt.setVisibility(i13);
                    }
                }
            }
        }
        this.f2581p = false;
        this.f2582q = false;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (!this.f2581p) {
            super.requestLayout();
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        int childCount = getChildCount();
        float f = 0.0f;
        for (int i = 0; i < childCount; i++) {
            f = Math.max(f, ((C0503c) getChildAt(i).getLayoutParams()).f2593b);
        }
        this.f2574i = f;
        boolean a = this.f2576k.m23428a(true);
        boolean a2 = this.f2577l.m23428a(true);
        if (a || a2) {
            ViewCompat.m23675d(this);
        }
    }

    /* renamed from: m */
    private static boolean m23487m(View view) {
        Drawable background = view.getBackground();
        return background != null && background.getOpacity() == -1;
    }

    public void setStatusBarBackground(Drawable drawable) {
        this.f2558B = drawable;
        invalidate();
    }

    public Drawable getStatusBarBackgroundDrawable() {
        return this.f2558B;
    }

    public void setStatusBarBackground(int i) {
        this.f2558B = i != 0 ? ContextCompat.m24404a(getContext(), i) : null;
        invalidate();
    }

    public void setStatusBarBackgroundColor(int i) {
        this.f2558B = new ColorDrawable(i);
        invalidate();
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        m23501d();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i;
        super.onDraw(canvas);
        if (this.f2562F && this.f2558B != null) {
            if (Build.VERSION.SDK_INT >= 21) {
                Object obj = this.f2561E;
                i = obj != null ? ((WindowInsets) obj).getSystemWindowInsetTop() : 0;
            } else {
                i = 0;
            }
            if (i > 0) {
                this.f2558B.setBounds(0, 0, getWidth(), i);
                this.f2558B.draw(canvas);
            }
        }
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        int height = getHeight();
        boolean f = m23496f(view);
        int width = getWidth();
        int save = canvas.save();
        int i2 = 0;
        if (f) {
            int childCount = getChildCount();
            i = width;
            int i3 = 0;
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = getChildAt(i4);
                if (childAt != view && childAt.getVisibility() == 0 && m23487m(childAt) && m23494g(childAt) && childAt.getHeight() >= height) {
                    if (m23516a(childAt, 3)) {
                        int right = childAt.getRight();
                        if (right > i3) {
                            i3 = right;
                        }
                    } else {
                        int left = childAt.getLeft();
                        if (left < i) {
                            i = left;
                        }
                    }
                }
            }
            canvas.clipRect(i3, 0, i, getHeight());
            i2 = i3;
        } else {
            i = width;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(save);
        float f2 = this.f2574i;
        if (f2 > 0.0f && f) {
            int i5 = this.f2573h;
            this.f2575j.setColor((i5 & 16777215) | (((int) ((((-16777216) & i5) >>> 24) * f2)) << 24));
            canvas.drawRect(i2, 0.0f, i, getHeight(), this.f2575j);
        } else if (this.f2559C != null && m23516a(view, 3)) {
            int intrinsicWidth = this.f2559C.getIntrinsicWidth();
            int right2 = view.getRight();
            float max = Math.max(0.0f, Math.min(right2 / this.f2576k.m23427b(), 1.0f));
            this.f2559C.setBounds(right2, view.getTop(), intrinsicWidth + right2, view.getBottom());
            this.f2559C.setAlpha((int) (max * 255.0f));
            this.f2559C.draw(canvas);
        } else if (this.f2560D != null && m23516a(view, 5)) {
            int intrinsicWidth2 = this.f2560D.getIntrinsicWidth();
            int left2 = view.getLeft();
            float max2 = Math.max(0.0f, Math.min((getWidth() - left2) / this.f2577l.m23427b(), 1.0f));
            this.f2560D.setBounds(left2 - intrinsicWidth2, view.getTop(), left2, view.getBottom());
            this.f2560D.setAlpha((int) (max2 * 255.0f));
            this.f2560D.draw(canvas);
        }
        return drawChild;
    }

    /* renamed from: f */
    boolean m23496f(View view) {
        return ((C0503c) view.getLayoutParams()).f2592a == 0;
    }

    /* renamed from: g */
    boolean m23494g(View view) {
        int a = GravityCompat.m23753a(((C0503c) view.getLayoutParams()).f2592a, ViewCompat.m23671f(view));
        return ((a & 3) == 0 && (a & 5) == 0) ? false : true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        View d;
        int actionMasked = motionEvent.getActionMasked();
        boolean a = this.f2576k.m23435a(motionEvent) | this.f2577l.m23435a(motionEvent);
        switch (actionMasked) {
            case 0:
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                this.f2591z = x;
                this.f2557A = y;
                z = this.f2574i > 0.0f && (d = this.f2576k.m23412d((int) x, (int) y)) != null && m23496f(d);
                this.f2587v = false;
                this.f2588w = false;
                break;
            case 1:
            case 3:
                m23514a(true);
                this.f2587v = false;
                this.f2588w = false;
                z = false;
                break;
            case 2:
                if (this.f2576k.m23417c(3)) {
                    this.f2578m.m23483a();
                    this.f2579n.m23483a();
                }
                z = false;
                break;
            default:
                z = false;
                break;
        }
        return a || z || m23495g() || this.f2588w;
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        if ((motionEvent.getSource() & 2) == 0 || motionEvent.getAction() == 10 || this.f2574i <= 0.0f) {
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
            if (m23525a(x, y, childAt) && !m23496f(childAt) && m23519a(motionEvent, childAt)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        View a;
        this.f2576k.m23421b(motionEvent);
        this.f2577l.m23421b(motionEvent);
        int action = motionEvent.getAction() & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN;
        if (action != 3) {
            switch (action) {
                case 0:
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    this.f2591z = x;
                    this.f2557A = y;
                    this.f2587v = false;
                    this.f2588w = false;
                    break;
                case 1:
                    float x2 = motionEvent.getX();
                    float y2 = motionEvent.getY();
                    View d = this.f2576k.m23412d((int) x2, (int) y2);
                    if (d != null && m23496f(d)) {
                        float f = x2 - this.f2591z;
                        float f2 = y2 - this.f2557A;
                        int d2 = this.f2576k.m23414d();
                        if ((f * f) + (f2 * f2) < d2 * d2 && (a = m23526a()) != null) {
                            z = m23518a(a) == 2;
                            m23514a(z);
                            this.f2587v = false;
                            break;
                        }
                    }
                    z = true;
                    m23514a(z);
                    this.f2587v = false;
                    break;
            }
        } else {
            m23514a(true);
            this.f2587v = false;
            this.f2588w = false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.f2587v = z;
        if (z) {
            m23514a(true);
        }
    }

    /* renamed from: b */
    public void m23513b() {
        m23514a(false);
    }

    /* renamed from: a */
    void m23514a(boolean z) {
        int childCount = getChildCount();
        boolean z2 = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            C0503c cVar = (C0503c) childAt.getLayoutParams();
            if (m23494g(childAt) && (!z || cVar.f2594c)) {
                int width = childAt.getWidth();
                if (m23516a(childAt, 3)) {
                    z2 |= this.f2576k.m23432a(childAt, -width, childAt.getTop());
                } else {
                    z2 |= this.f2577l.m23432a(childAt, getWidth(), childAt.getTop());
                }
                cVar.f2594c = false;
            }
        }
        this.f2578m.m23483a();
        this.f2579n.m23483a();
        if (z2) {
            invalidate();
        }
    }

    /* renamed from: h */
    public void m23492h(View view) {
        m23515a(view, true);
    }

    /* renamed from: a */
    public void m23515a(View view, boolean z) {
        if (m23494g(view)) {
            C0503c cVar = (C0503c) view.getLayoutParams();
            if (this.f2582q) {
                cVar.f2593b = 1.0f;
                cVar.f2595d = 1;
                m23502c(view, true);
            } else if (z) {
                cVar.f2595d |= 2;
                if (m23516a(view, 3)) {
                    this.f2576k.m23432a(view, 0, view.getTop());
                } else {
                    this.f2577l.m23432a(view, getWidth() - view.getWidth(), view.getTop());
                }
            } else {
                m23503c(view, 1.0f);
                m23522a(cVar.f2592a, 0, view);
                view.setVisibility(0);
            }
            invalidate();
            return;
        }
        throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
    }

    /* renamed from: i */
    public void m23491i(View view) {
        m23507b(view, true);
    }

    /* renamed from: b */
    public void m23507b(View view, boolean z) {
        if (m23494g(view)) {
            C0503c cVar = (C0503c) view.getLayoutParams();
            if (this.f2582q) {
                cVar.f2593b = 0.0f;
                cVar.f2595d = 0;
            } else if (z) {
                cVar.f2595d |= 4;
                if (m23516a(view, 3)) {
                    this.f2576k.m23432a(view, -view.getWidth(), view.getTop());
                } else {
                    this.f2577l.m23432a(view, getWidth(), view.getTop());
                }
            } else {
                m23503c(view, 0.0f);
                m23522a(cVar.f2592a, 0, view);
                view.setVisibility(4);
            }
            invalidate();
            return;
        }
        throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
    }

    /* renamed from: j */
    public boolean m23490j(View view) {
        if (m23494g(view)) {
            return (((C0503c) view.getLayoutParams()).f2595d & 1) == 1;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    /* renamed from: k */
    public boolean m23489k(View view) {
        if (m23494g(view)) {
            return ((C0503c) view.getLayoutParams()).f2593b > 0.0f;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    /* renamed from: g */
    private boolean m23495g() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (((C0503c) getChildAt(i).getLayoutParams()).f2594c) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C0503c(-1, -1);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0503c ? new C0503c((C0503c) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0503c((ViewGroup.MarginLayoutParams) layoutParams) : new C0503c(layoutParams);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C0503c) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0503c(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        if (getDescendantFocusability() != 393216) {
            int childCount = getChildCount();
            boolean z = false;
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                if (!m23494g(childAt)) {
                    this.f2567K.add(childAt);
                } else if (m23490j(childAt)) {
                    childAt.addFocusables(arrayList, i, i2);
                    z = true;
                }
            }
            if (!z) {
                int size = this.f2567K.size();
                for (int i4 = 0; i4 < size; i4++) {
                    View view = this.f2567K.get(i4);
                    if (view.getVisibility() == 0) {
                        view.addFocusables(arrayList, i, i2);
                    }
                }
            }
            this.f2567K.clear();
        }
    }

    /* renamed from: h */
    private boolean m23493h() {
        return m23506c() != null;
    }

    /* renamed from: c */
    View m23506c() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (m23494g(childAt) && m23489k(childAt)) {
                return childAt;
            }
        }
        return null;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4 || !m23493h()) {
            return super.onKeyDown(i, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i != 4) {
            return super.onKeyUp(i, keyEvent);
        }
        View c = m23506c();
        if (c != null && m23518a(c) == 0) {
            m23513b();
        }
        return c != null;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        View b;
        if (!(parcelable instanceof C0504d)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0504d dVar = (C0504d) parcelable;
        super.onRestoreInstanceState(dVar.m23825a());
        if (!(dVar.f2596a == 0 || (b = m23512b(dVar.f2596a)) == null)) {
            m23492h(b);
        }
        if (dVar.f2597b != 3) {
            m23523a(dVar.f2597b, 3);
        }
        if (dVar.f2598c != 3) {
            m23523a(dVar.f2598c, 5);
        }
        if (dVar.f2599e != 3) {
            m23523a(dVar.f2599e, 8388611);
        }
        if (dVar.f2600f != 3) {
            m23523a(dVar.f2600f, 8388613);
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        C0504d dVar = new C0504d(super.onSaveInstanceState());
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            C0503c cVar = (C0503c) getChildAt(i).getLayoutParams();
            boolean z = true;
            boolean z2 = cVar.f2595d == 1;
            if (cVar.f2595d != 2) {
                z = false;
            }
            if (z2 || z) {
                dVar.f2596a = cVar.f2592a;
                break;
            }
        }
        dVar.f2597b = this.f2583r;
        dVar.f2598c = this.f2584s;
        dVar.f2599e = this.f2585t;
        dVar.f2600f = this.f2586u;
        return dVar;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (m23526a() != null || m23494g(view)) {
            ViewCompat.m23676c(view, 4);
        } else {
            ViewCompat.m23676c(view, 1);
        }
        if (!f2554b) {
            ViewCompat.m23690a(view, this.f2570e);
        }
    }

    /* renamed from: l */
    static boolean m23488l(View view) {
        return (ViewCompat.m23673e(view) == 4 || ViewCompat.m23673e(view) == 2) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: DrawerLayout.java */
    /* renamed from: android.support.v4.widget.g$d */
    /* loaded from: classes.dex */
    public static class C0504d extends AbsSavedState {
        public static final Parcelable.Creator<C0504d> CREATOR = new Parcelable.ClassLoaderCreator<C0504d>() { // from class: android.support.v4.widget.g.d.1
            /* renamed from: a */
            public C0504d createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C0504d(parcel, classLoader);
            }

            /* renamed from: a */
            public C0504d createFromParcel(Parcel parcel) {
                return new C0504d(parcel, null);
            }

            /* renamed from: a */
            public C0504d[] newArray(int i) {
                return new C0504d[i];
            }
        };

        /* renamed from: a */
        int f2596a;

        /* renamed from: b */
        int f2597b;

        /* renamed from: c */
        int f2598c;

        /* renamed from: e */
        int f2599e;

        /* renamed from: f */
        int f2600f;

        public C0504d(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f2596a = 0;
            this.f2596a = parcel.readInt();
            this.f2597b = parcel.readInt();
            this.f2598c = parcel.readInt();
            this.f2599e = parcel.readInt();
            this.f2600f = parcel.readInt();
        }

        public C0504d(Parcelable parcelable) {
            super(parcelable);
            this.f2596a = 0;
        }

        @Override // android.support.p025v4.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f2596a);
            parcel.writeInt(this.f2597b);
            parcel.writeInt(this.f2598c);
            parcel.writeInt(this.f2599e);
            parcel.writeInt(this.f2600f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DrawerLayout.java */
    /* renamed from: android.support.v4.widget.g$e */
    /* loaded from: classes.dex */
    public class C0506e extends ViewDragHelper.AbstractC0510a {

        /* renamed from: a */
        final /* synthetic */ DrawerLayout f2601a;

        /* renamed from: b */
        private final int f2602b;

        /* renamed from: c */
        private ViewDragHelper f2603c;

        /* renamed from: d */
        private final Runnable f2604d;

        @Override // android.support.p025v4.widget.ViewDragHelper.AbstractC0510a
        /* renamed from: b */
        public boolean mo23398b(int i) {
            return false;
        }

        /* renamed from: a */
        public void m23483a() {
            this.f2601a.removeCallbacks(this.f2604d);
        }

        @Override // android.support.p025v4.widget.ViewDragHelper.AbstractC0510a
        /* renamed from: a */
        public boolean mo23401a(View view, int i) {
            return this.f2601a.m23494g(view) && this.f2601a.m23516a(view, this.f2602b) && this.f2601a.m23518a(view) == 0;
        }

        @Override // android.support.p025v4.widget.ViewDragHelper.AbstractC0510a
        /* renamed from: a */
        public void mo23405a(int i) {
            this.f2601a.m23522a(this.f2602b, i, this.f2603c.m23418c());
        }

        @Override // android.support.p025v4.widget.ViewDragHelper.AbstractC0510a
        /* renamed from: a */
        public void mo23399a(View view, int i, int i2, int i3, int i4) {
            int width = view.getWidth();
            float width2 = this.f2601a.m23516a(view, 3) ? (i + width) / width : (this.f2601a.getWidth() - i) / width;
            this.f2601a.m23508b(view, width2);
            view.setVisibility(width2 == 0.0f ? 4 : 0);
            this.f2601a.invalidate();
        }

        @Override // android.support.p025v4.widget.ViewDragHelper.AbstractC0510a
        /* renamed from: b */
        public void mo23395b(View view, int i) {
            ((C0503c) view.getLayoutParams()).f2594c = false;
            m23482b();
        }

        /* renamed from: b */
        private void m23482b() {
            int i = 3;
            if (this.f2602b == 3) {
                i = 5;
            }
            View b = this.f2601a.m23512b(i);
            if (b != null) {
                this.f2601a.m23491i(b);
            }
        }

        @Override // android.support.p025v4.widget.ViewDragHelper.AbstractC0510a
        /* renamed from: a */
        public void mo23402a(View view, float f, float f2) {
            int i;
            float d = this.f2601a.m23500d(view);
            int width = view.getWidth();
            if (this.f2601a.m23516a(view, 3)) {
                int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                i = (i2 > 0 || (i2 == 0 && d > 0.5f)) ? 0 : -width;
            } else {
                i = this.f2601a.getWidth();
                if (f < 0.0f || (f == 0.0f && d > 0.5f)) {
                    i -= width;
                }
            }
            this.f2603c.m23438a(i, view.getTop());
            this.f2601a.invalidate();
        }

        @Override // android.support.p025v4.widget.ViewDragHelper.AbstractC0510a
        /* renamed from: a */
        public void mo23404a(int i, int i2) {
            this.f2601a.postDelayed(this.f2604d, 160L);
        }

        @Override // android.support.p025v4.widget.ViewDragHelper.AbstractC0510a
        /* renamed from: b */
        public void mo23397b(int i, int i2) {
            View view;
            if ((i & 1) == 1) {
                view = this.f2601a.m23512b(3);
            } else {
                view = this.f2601a.m23512b(5);
            }
            if (view != null && this.f2601a.m23518a(view) == 0) {
                this.f2603c.m23433a(view, i2);
            }
        }

        @Override // android.support.p025v4.widget.ViewDragHelper.AbstractC0510a
        /* renamed from: b */
        public int mo23396b(View view) {
            if (this.f2601a.m23494g(view)) {
                return view.getWidth();
            }
            return 0;
        }

        @Override // android.support.p025v4.widget.ViewDragHelper.AbstractC0510a
        /* renamed from: b */
        public int mo23394b(View view, int i, int i2) {
            if (this.f2601a.m23516a(view, 3)) {
                return Math.max(-view.getWidth(), Math.min(i, 0));
            }
            int width = this.f2601a.getWidth();
            return Math.max(width - view.getWidth(), Math.min(i, width));
        }

        @Override // android.support.p025v4.widget.ViewDragHelper.AbstractC0510a
        /* renamed from: a */
        public int mo23400a(View view, int i, int i2) {
            return view.getTop();
        }
    }

    /* compiled from: DrawerLayout.java */
    /* renamed from: android.support.v4.widget.g$c */
    /* loaded from: classes.dex */
    public static class C0503c extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        public int f2592a;

        /* renamed from: b */
        float f2593b;

        /* renamed from: c */
        boolean f2594c;

        /* renamed from: d */
        int f2595d;

        public C0503c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f2592a = 0;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, DrawerLayout.f2553a);
            this.f2592a = obtainStyledAttributes.getInt(0, 0);
            obtainStyledAttributes.recycle();
        }

        public C0503c(int i, int i2) {
            super(i, i2);
            this.f2592a = 0;
        }

        public C0503c(C0503c cVar) {
            super((ViewGroup.MarginLayoutParams) cVar);
            this.f2592a = 0;
            this.f2592a = cVar.f2592a;
        }

        public C0503c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f2592a = 0;
        }

        public C0503c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f2592a = 0;
        }
    }

    /* compiled from: DrawerLayout.java */
    /* renamed from: android.support.v4.widget.g$a */
    /* loaded from: classes.dex */
    static final class C0501a extends AccessibilityDelegateCompat {
        @Override // android.support.p025v4.view.AccessibilityDelegateCompat
        /* renamed from: a */
        public void mo3357a(View view, AccessibilityNodeInfoCompat cVar) {
            super.mo3357a(view, cVar);
            if (!DrawerLayout.m23488l(view)) {
                cVar.m23812a((View) null);
            }
        }
    }
}
