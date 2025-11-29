package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.qq.ssw6.R;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p051b0.C0980a;
import tencent.p083c0.DirectedAcyclicGraph;
import tencent.p083c0.ViewGroupUtils;
import tencent.p179f0.ContextCompat;
import tencent.p427n0.C3331e;
import tencent.p427n0.Pools;
import tencent.p458o0.NestedScrollingParent2;
import tencent.p458o0.NestedScrollingParent3;
import tencent.p458o0.NestedScrollingParentHelper;
import tencent.p458o0.ViewCompat;
import tencent.p458o0.WindowInsetsCompat;
import tencent.p583s1.outline;
import tencent.p613t0.AbsSavedState;

/* loaded from: classes.dex */
public class CoordinatorLayout extends ViewGroup implements NestedScrollingParent2, NestedScrollingParent3 {

    /* renamed from: u */
    public static final String f794u;

    /* renamed from: v */
    public static final Class<?>[] f795v;

    /* renamed from: w */
    public static final ThreadLocal<Map<String, Constructor<AbstractC0108c>>> f796w;

    /* renamed from: x */
    public static final Comparator<View> f797x;

    /* renamed from: y */
    public static final Pools<Rect> f798y;

    /* renamed from: a */
    public final List<View> f799a;

    /* renamed from: b */
    public final DirectedAcyclicGraph<View> f800b;

    /* renamed from: c */
    public final List<View> f801c;

    /* renamed from: d */
    public final List<View> f802d;

    /* renamed from: e */
    public Paint f803e;

    /* renamed from: f */
    public final int[] f804f;

    /* renamed from: g */
    public final int[] f805g;

    /* renamed from: h */
    public boolean f806h;

    /* renamed from: i */
    public boolean f807i;

    /* renamed from: j */
    public int[] f808j;

    /* renamed from: k */
    public View f809k;

    /* renamed from: l */
    public View f810l;

    /* renamed from: m */
    public ViewTreeObserver$OnPreDrawListenerC0112g f811m;

    /* renamed from: n */
    public boolean f812n;

    /* renamed from: o */
    public WindowInsetsCompat f813o;

    /* renamed from: p */
    public boolean f814p;

    /* renamed from: q */
    public Drawable f815q;

    /* renamed from: r */
    public ViewGroup.OnHierarchyChangeListener f816r;

    /* renamed from: s */
    public OnApplyWindowInsetsListener f817s;

    /* renamed from: t */
    public final NestedScrollingParentHelper f818t;

    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$a */
    /* loaded from: classes.dex */
    public class C0106a implements OnApplyWindowInsetsListener {
        public C0106a() {
        }

        @Override // tencent.p458o0.OnApplyWindowInsetsListener
        /* renamed from: a */
        public WindowInsetsCompat mo6541a(View view, WindowInsetsCompat b0Var) {
            AbstractC0108c cVar;
            CoordinatorLayout coordinatorLayout = CoordinatorLayout.this;
            if (!Objects.equals(coordinatorLayout.f813o, b0Var)) {
                coordinatorLayout.f813o = b0Var;
                boolean z = true;
                boolean z2 = b0Var.m6588e() > 0;
                coordinatorLayout.f814p = z2;
                if (z2 || coordinatorLayout.getBackground() != null) {
                    z = false;
                }
                coordinatorLayout.setWillNotDraw(z);
                if (!b0Var.m6586g()) {
                    int childCount = coordinatorLayout.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = coordinatorLayout.getChildAt(i);
                        AtomicInteger atomicInteger = ViewCompat.f15283a;
                        if (childAt.getFitsSystemWindows() && (cVar = ((C0111f) childAt.getLayoutParams()).f819a) != null) {
                            b0Var = cVar.m12337e(b0Var);
                            if (b0Var.m6586g()) {
                                break;
                            }
                        }
                    }
                }
                coordinatorLayout.requestLayout();
            }
            return b0Var;
        }
    }

    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$b */
    /* loaded from: classes.dex */
    public interface AbstractC0107b {
        AbstractC0108c getBehavior();
    }

    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0108c<V extends View> {
        public AbstractC0108c() {
        }

        /* renamed from: A */
        public boolean mo1842A(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
            return false;
        }

        /* renamed from: a */
        public boolean mo11758a(CoordinatorLayout coordinatorLayout, V v, Rect rect) {
            return false;
        }

        /* renamed from: b */
        public int m12339b() {
            return -16777216;
        }

        /* renamed from: c */
        public float m12338c() {
            return 0.0f;
        }

        /* renamed from: d */
        public boolean mo11637d(CoordinatorLayout coordinatorLayout, V v, View view) {
            return false;
        }

        /* renamed from: e */
        public WindowInsetsCompat m12337e(WindowInsetsCompat b0Var) {
            return b0Var;
        }

        /* renamed from: f */
        public void mo11640f(C0111f fVar) {
        }

        /* renamed from: g */
        public boolean mo11651g(CoordinatorLayout coordinatorLayout, V v, View view) {
            return false;
        }

        /* renamed from: h */
        public void mo11881h(CoordinatorLayout coordinatorLayout, V v, View view) {
        }

        /* renamed from: i */
        public void mo11829i() {
        }

        /* renamed from: j */
        public boolean mo1837j(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
            return false;
        }

        /* renamed from: k */
        public boolean mo1832k(CoordinatorLayout coordinatorLayout, V v, int i) {
            return false;
        }

        /* renamed from: l */
        public boolean mo1835l(CoordinatorLayout coordinatorLayout, V v, int i, int i2, int i3, int i4) {
            return false;
        }

        /* renamed from: m */
        public boolean m12336m() {
            return false;
        }

        /* renamed from: n */
        public boolean mo11828n(CoordinatorLayout coordinatorLayout, V v, View view, float f, float f2) {
            return false;
        }

        @Deprecated
        /* renamed from: o */
        public void m12335o() {
        }

        /* renamed from: p */
        public void mo11827p(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int[] iArr, int i3) {
            if (i3 == 0) {
                m12335o();
            }
        }

        @Deprecated
        /* renamed from: q */
        public void m12334q() {
        }

        /* renamed from: r */
        public void mo11826r(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
            iArr[0] = iArr[0] + i3;
            iArr[1] = iArr[1] + i4;
            if (i5 == 0) {
                m12334q();
            }
        }

        @Deprecated
        /* renamed from: s */
        public void m12333s() {
        }

        /* renamed from: t */
        public boolean mo11880t(CoordinatorLayout coordinatorLayout, V v, Rect rect, boolean z) {
            return false;
        }

        /* renamed from: u */
        public void mo11825u(CoordinatorLayout coordinatorLayout, V v, Parcelable parcelable) {
        }

        /* renamed from: v */
        public Parcelable mo11824v(CoordinatorLayout coordinatorLayout, V v) {
            return View.BaseSavedState.EMPTY_STATE;
        }

        @Deprecated
        /* renamed from: w */
        public boolean m12332w() {
            return false;
        }

        /* renamed from: x */
        public boolean mo11823x(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i, int i2) {
            if (i2 == 0) {
                return m12332w();
            }
            return false;
        }

        @Deprecated
        /* renamed from: y */
        public void m12331y() {
        }

        /* renamed from: z */
        public void mo11822z(CoordinatorLayout coordinatorLayout, V v, View view, int i) {
            if (i == 0) {
                m12331y();
            }
        }

        public AbstractC0108c(Context context, AttributeSet attributeSet) {
        }
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Deprecated
    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$d */
    /* loaded from: classes.dex */
    public @interface AbstractC0109d {
        Class<? extends AbstractC0108c> value();
    }

    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$e */
    /* loaded from: classes.dex */
    public class ViewGroup$OnHierarchyChangeListenerC0110e implements ViewGroup.OnHierarchyChangeListener {
        public ViewGroup$OnHierarchyChangeListenerC0110e() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f816r;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            CoordinatorLayout.this.m12344v(2);
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f816r;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }

    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$g */
    /* loaded from: classes.dex */
    public class ViewTreeObserver$OnPreDrawListenerC0112g implements ViewTreeObserver.OnPreDrawListener {
        public ViewTreeObserver$OnPreDrawListenerC0112g() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            CoordinatorLayout.this.m12344v(0);
            return true;
        }
    }

    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$i */
    /* loaded from: classes.dex */
    public static class C0115i implements Comparator<View> {
        @Override // java.util.Comparator
        public int compare(View view, View view2) {
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            float z = view.getZ();
            float z2 = view2.getZ();
            if (z > z2) {
                return -1;
            }
            return z < z2 ? 1 : 0;
        }
    }

    static {
        Package r0 = CoordinatorLayout.class.getPackage();
        f794u = r0 != null ? r0.getName() : null;
        f797x = new C0115i();
        f795v = new Class[]{Context.class, AttributeSet.class};
        f796w = new ThreadLocal<>();
        f798y = new C3331e(12);
    }

    public CoordinatorLayout(Context context) {
        this(context, null);
    }

    /* renamed from: f */
    public static Rect m12355f() {
        Rect b = f798y.mo6910b();
        return b == null ? new Rect() : b;
    }

    /* renamed from: A */
    public final void m12359A(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            AbstractC0108c cVar = ((C0111f) childAt.getLayoutParams()).f819a;
            if (cVar != null) {
                long uptimeMillis = SystemClock.uptimeMillis();
                MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z) {
                    cVar.mo1837j(this, childAt, obtain);
                } else {
                    cVar.mo1842A(this, childAt, obtain);
                }
                obtain.recycle();
            }
        }
        for (int i2 = 0; i2 < childCount; i2++) {
            ((C0111f) getChildAt(i2).getLayoutParams()).f831m = false;
        }
        this.f809k = null;
        this.f806h = false;
    }

    /* renamed from: B */
    public final void m12358B(View view, int i) {
        C0111f fVar = (C0111f) view.getLayoutParams();
        int i2 = fVar.f827i;
        if (i2 != i) {
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            view.offsetLeftAndRight(i - i2);
            fVar.f827i = i;
        }
    }

    /* renamed from: C */
    public final void m12357C(View view, int i) {
        C0111f fVar = (C0111f) view.getLayoutParams();
        int i2 = fVar.f828j;
        if (i2 != i) {
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            view.offsetTopAndBottom(i - i2);
            fVar.f828j = i;
        }
    }

    /* renamed from: D */
    public final void m12356D() {
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        if (getFitsSystemWindows()) {
            if (this.f817s == null) {
                this.f817s = new C0106a();
            }
            ViewCompat.m6521r(this, this.f817s);
            setSystemUiVisibility(1280);
            return;
        }
        ViewCompat.m6521r(this, null);
    }

    @Override // tencent.p458o0.NestedScrollingParent2
    /* renamed from: c */
    public void mo6549c(View view, View view2, int i, int i2) {
        AbstractC0108c cVar;
        NestedScrollingParentHelper kVar = this.f818t;
        if (i2 == 1) {
            kVar.f15279b = i;
        } else {
            kVar.f15278a = i;
        }
        this.f810l = view2;
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            C0111f fVar = (C0111f) getChildAt(i3).getLayoutParams();
            if (fVar.m12330a(i2) && (cVar = fVar.f819a) != null && i2 == 0) {
                cVar.m12333s();
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C0111f) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        C0111f fVar = (C0111f) view.getLayoutParams();
        AbstractC0108c cVar = fVar.f819a;
        if (cVar != null) {
            float c = cVar.m12338c();
            if (c > 0.0f) {
                if (this.f803e == null) {
                    this.f803e = new Paint();
                }
                this.f803e.setColor(fVar.f819a.m12339b());
                Paint paint = this.f803e;
                int round = Math.round(c * 255.0f);
                round = 0;
                if (round >= 0 && round > 255) {
                    round = 255;
                }
                paint.setAlpha(round);
                int save = canvas.save();
                if (view.isOpaque()) {
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), Region.Op.DIFFERENCE);
                }
                canvas.drawRect(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom(), this.f803e);
                canvas.restoreToCount(save);
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f815q;
        boolean z = false;
        if (drawable != null && drawable.isStateful()) {
            z = false | drawable.setState(drawableState);
        }
        if (z) {
            invalidate();
        }
    }

    /* renamed from: g */
    public final void m12354g(C0111f fVar, Rect rect, int i, int i2) {
        int width = getWidth();
        int height = getHeight();
        int max = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin));
        int max2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i2) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin));
        rect.set(max, max2, i + max, i2 + max2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C0111f(-2, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0111f(getContext(), attributeSet);
    }

    public final List<View> getDependencySortedChildren() {
        m12340z();
        return Collections.unmodifiableList(this.f799a);
    }

    public final WindowInsetsCompat getLastWindowInsets() {
        return this.f813o;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f818t.m6543a();
    }

    public Drawable getStatusBarBackground() {
        return this.f815q;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingBottom() + getPaddingTop());
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingRight() + getPaddingLeft());
    }

    /* renamed from: h */
    public void m12353h(View view) {
        ArrayList<View> orDefault = this.f800b.f6406b.getOrDefault(view, null);
        if (!(orDefault == null || orDefault.isEmpty())) {
            for (int i = 0; i < orDefault.size(); i++) {
                View view2 = orDefault.get(i);
                AbstractC0108c cVar = ((C0111f) view2.getLayoutParams()).f819a;
                if (cVar != null) {
                    cVar.mo11651g(this, view2, view);
                }
            }
        }
    }

    @Override // tencent.p458o0.NestedScrollingParent2
    /* renamed from: i */
    public void mo6548i(View view, int i) {
        NestedScrollingParentHelper kVar = this.f818t;
        if (i == 1) {
            kVar.f15279b = 0;
        } else {
            kVar.f15278a = 0;
        }
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            C0111f fVar = (C0111f) childAt.getLayoutParams();
            if (fVar.m12330a(i)) {
                AbstractC0108c cVar = fVar.f819a;
                if (cVar != null) {
                    cVar.mo11822z(this, childAt, view, i);
                }
                fVar.m12329b(i, false);
                fVar.f834p = false;
            }
        }
        this.f810l = null;
    }

    @Override // tencent.p458o0.NestedScrollingParent2
    /* renamed from: j */
    public void mo6547j(View view, int i, int i2, int[] iArr, int i3) {
        AbstractC0108c cVar;
        int childCount = getChildCount();
        boolean z = false;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                C0111f fVar = (C0111f) childAt.getLayoutParams();
                if (fVar.m12330a(i3) && (cVar = fVar.f819a) != null) {
                    int[] iArr2 = this.f804f;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    cVar.mo11827p(this, childAt, view, i, i2, iArr2, i3);
                    int[] iArr3 = this.f804f;
                    i4 = i > 0 ? Math.max(i4, iArr3[0]) : Math.min(i4, iArr3[0]);
                    int[] iArr4 = this.f804f;
                    i5 = i2 > 0 ? Math.max(i5, iArr4[1]) : Math.min(i5, iArr4[1]);
                    z = true;
                }
            }
        }
        iArr[0] = i4;
        iArr[1] = i5;
        if (z) {
            m12344v(1);
        }
    }

    /* renamed from: k */
    public void m12352k(View view, boolean z, Rect rect) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z) {
            m12349q(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    /* renamed from: l */
    public List<View> m12351l(View view) {
        DirectedAcyclicGraph<View> aVar = this.f800b;
        int i = aVar.f6406b.f20933c;
        ArrayList arrayList = null;
        for (int i2 = 0; i2 < i; i2++) {
            ArrayList<View> l = aVar.f6406b.m3226l(i2);
            if (l != null && l.contains(view)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(aVar.f6406b.m3230h(i2));
            }
        }
        this.f802d.clear();
        if (arrayList != null) {
            this.f802d.addAll(arrayList);
        }
        return this.f802d;
    }

    @Override // tencent.p458o0.NestedScrollingParent3
    /* renamed from: m */
    public void mo6544m(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        AbstractC0108c cVar;
        boolean z;
        int i6;
        int childCount = getChildCount();
        boolean z2 = false;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                C0111f fVar = (C0111f) childAt.getLayoutParams();
                if (fVar.m12330a(i5) && (cVar = fVar.f819a) != null) {
                    int[] iArr2 = this.f804f;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    cVar.mo11826r(this, childAt, view, i, i2, i3, i4, i5, iArr2);
                    int[] iArr3 = this.f804f;
                    i7 = i3 > 0 ? Math.max(i7, iArr3[0]) : Math.min(i7, iArr3[0]);
                    if (i4 > 0) {
                        z = true;
                        i6 = Math.max(i8, this.f804f[1]);
                    } else {
                        z = true;
                        i6 = Math.min(i8, this.f804f[1]);
                    }
                    i8 = i6;
                    z2 = z;
                }
            }
        }
        iArr[0] = iArr[0] + i7;
        iArr[1] = iArr[1] + i8;
        if (z2) {
            m12344v(1);
        }
    }

    @Override // tencent.p458o0.NestedScrollingParent2
    /* renamed from: n */
    public void mo6546n(View view, int i, int i2, int i3, int i4, int i5) {
        mo6544m(view, i, i2, i3, i4, 0, this.f805g);
    }

    @Override // tencent.p458o0.NestedScrollingParent2
    /* renamed from: o */
    public boolean mo6545o(View view, View view2, int i, int i2) {
        int childCount = getChildCount();
        boolean z = false;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                C0111f fVar = (C0111f) childAt.getLayoutParams();
                AbstractC0108c cVar = fVar.f819a;
                if (cVar != null) {
                    boolean x = cVar.mo11823x(this, childAt, view, view2, i, i2);
                    z |= x;
                    fVar.m12329b(i2, x);
                } else {
                    fVar.m12329b(i2, false);
                }
            }
        }
        return z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m12359A(false);
        if (this.f812n) {
            if (this.f811m == null) {
                this.f811m = new ViewTreeObserver$OnPreDrawListenerC0112g();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f811m);
        }
        if (this.f813o == null) {
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            if (getFitsSystemWindows()) {
                requestApplyInsets();
            }
        }
        this.f807i = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m12359A(false);
        if (this.f812n && this.f811m != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f811m);
        }
        View view = this.f810l;
        if (view != null) {
            onStopNestedScroll(view);
        }
        this.f807i = false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f814p && this.f815q != null) {
            WindowInsetsCompat b0Var = this.f813o;
            int e = b0Var != null ? b0Var.m6588e() : 0;
            if (e > 0) {
                this.f815q.setBounds(0, 0, getWidth(), e);
                this.f815q.draw(canvas);
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            m12359A(true);
        }
        boolean y = m12341y(motionEvent, 0);
        if (actionMasked == 1 || actionMasked == 3) {
            m12359A(true);
        }
        return y;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        AbstractC0108c cVar;
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        int layoutDirection = getLayoutDirection();
        int size = this.f799a.size();
        for (int i5 = 0; i5 < size; i5++) {
            View view = this.f799a.get(i5);
            if (view.getVisibility() != 8 && ((cVar = ((C0111f) view.getLayoutParams()).f819a) == null || !cVar.mo1832k(this, view, layoutDirection))) {
                m12343w(view, layoutDirection);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:79:0x0180, code lost:
        if (r0.mo1835l(r30, r20, r8, r21, r23, 0) == false) goto L81;
     */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0183  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r31, int r32) {
        /*
            Method dump skipped, instructions count: 494
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        AbstractC0108c cVar;
        int childCount = getChildCount();
        boolean z2 = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() != 8) {
                C0111f fVar = (C0111f) childAt.getLayoutParams();
                if (fVar.m12330a(0) && (cVar = fVar.f819a) != null) {
                    z2 |= cVar.m12336m();
                }
            }
        }
        if (z2) {
            m12344v(1);
        }
        return z2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        AbstractC0108c cVar;
        int childCount = getChildCount();
        boolean z = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() != 8) {
                C0111f fVar = (C0111f) childAt.getLayoutParams();
                if (fVar.m12330a(0) && (cVar = fVar.f819a) != null) {
                    z |= cVar.mo11828n(this, childAt, view, f, f2);
                }
            }
        }
        return z;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        mo6547j(view, i, i2, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        mo6544m(view, i, i2, i3, i4, 0, this.f805g);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i) {
        mo6549c(view, view2, i, 0);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof C0113h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0113h hVar = (C0113h) parcelable;
        super.onRestoreInstanceState(hVar.f20428a);
        SparseArray<Parcelable> sparseArray = hVar.f836c;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int id = childAt.getId();
            AbstractC0108c cVar = m12346t(childAt).f819a;
            if (!(id == -1 || cVar == null || (parcelable2 = sparseArray.get(id)) == null)) {
                cVar.mo11825u(this, childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable v;
        C0113h hVar = new C0113h(super.onSaveInstanceState());
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int id = childAt.getId();
            AbstractC0108c cVar = ((C0111f) childAt.getLayoutParams()).f819a;
            if (!(id == -1 || cVar == null || (v = cVar.mo11824v(this, childAt)) == null)) {
                sparseArray.append(id, v);
            }
        }
        hVar.f836c = sparseArray;
        return hVar;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i) {
        return mo6545o(view, view2, i, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        mo6548i(view, 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
        if (r3 != false) goto L7;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004a  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            int r2 = r18.getActionMasked()
            android.view.View r3 = r0.f809k
            r4 = 1
            r5 = 0
            if (r3 != 0) goto L15
            boolean r3 = r0.m12341y(r1, r4)
            if (r3 == 0) goto L29
            goto L16
        L15:
            r3 = r5
        L16:
            android.view.View r6 = r0.f809k
            android.view.ViewGroup$LayoutParams r6 = r6.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r6 = (androidx.coordinatorlayout.widget.CoordinatorLayout.C0111f) r6
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r6 = r6.f819a
            if (r6 == 0) goto L29
            android.view.View r7 = r0.f809k
            boolean r6 = r6.mo1842A(r0, r7, r1)
            goto L2a
        L29:
            r6 = r5
        L2a:
            android.view.View r7 = r0.f809k
            r8 = 0
            if (r7 != 0) goto L35
            boolean r1 = super.onTouchEvent(r18)
            r6 = r6 | r1
            goto L48
        L35:
            if (r3 == 0) goto L48
            long r11 = android.os.SystemClock.uptimeMillis()
            r13 = 3
            r14 = 0
            r15 = 0
            r16 = 0
            r9 = r11
            android.view.MotionEvent r8 = android.view.MotionEvent.obtain(r9, r11, r13, r14, r15, r16)
            super.onTouchEvent(r8)
        L48:
            if (r8 == 0) goto L4d
            r8.recycle()
        L4d:
            if (r2 == r4) goto L52
            r1 = 3
            if (r2 != r1) goto L55
        L52:
            r0.m12359A(r5)
        L55:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* renamed from: p */
    public List<View> m12350p(View view) {
        ArrayList<View> orDefault = this.f800b.f6406b.getOrDefault(view, null);
        this.f802d.clear();
        if (orDefault != null) {
            this.f802d.addAll(orDefault);
        }
        return this.f802d;
    }

    /* renamed from: q */
    public void m12349q(View view, Rect rect) {
        ThreadLocal<Matrix> threadLocal = ViewGroupUtils.f6409a;
        rect.set(0, 0, view.getWidth(), view.getHeight());
        ThreadLocal<Matrix> threadLocal2 = ViewGroupUtils.f6409a;
        Matrix matrix = threadLocal2.get();
        if (matrix == null) {
            matrix = new Matrix();
            threadLocal2.set(matrix);
        } else {
            matrix.reset();
        }
        ViewGroupUtils.m9561a(this, view, matrix);
        ThreadLocal<RectF> threadLocal3 = ViewGroupUtils.f6410b;
        RectF rectF = threadLocal3.get();
        if (rectF == null) {
            rectF = new RectF();
            threadLocal3.set(rectF);
        }
        rectF.set(rect);
        matrix.mapRect(rectF);
        rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
    }

    /* renamed from: r */
    public final void m12348r(int i, Rect rect, Rect rect2, C0111f fVar, int i2, int i3) {
        int i4;
        int i5;
        int i6 = fVar.f821c;
        if (i6 == 0) {
            i6 = 17;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i6, i);
        int i7 = fVar.f822d;
        if ((i7 & 7) == 0) {
            i7 |= 8388611;
        }
        if ((i7 & UMErrorCode.E_UM_BE_DEFLATE_FAILED) == 0) {
            i7 |= 48;
        }
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i7, i);
        int i8 = absoluteGravity & 7;
        int i9 = absoluteGravity & UMErrorCode.E_UM_BE_DEFLATE_FAILED;
        int i10 = absoluteGravity2 & 7;
        int i11 = absoluteGravity2 & UMErrorCode.E_UM_BE_DEFLATE_FAILED;
        if (i10 == 1) {
            i4 = rect.left + (rect.width() / 2);
        } else if (i10 != 5) {
            i4 = rect.left;
        } else {
            i4 = rect.right;
        }
        if (i11 == 16) {
            i5 = rect.top + (rect.height() / 2);
        } else if (i11 != 80) {
            i5 = rect.top;
        } else {
            i5 = rect.bottom;
        }
        if (i8 == 1) {
            i4 -= i2 / 2;
        } else if (i8 != 5) {
            i4 -= i2;
        }
        if (i9 == 16) {
            i5 -= i3 / 2;
        } else if (i9 != 80) {
            i5 -= i3;
        }
        rect2.set(i4, i5, i2 + i4, i3 + i5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        AbstractC0108c cVar = ((C0111f) view.getLayoutParams()).f819a;
        if (cVar == null || !cVar.mo11880t(this, view, rect, z)) {
            return super.requestChildRectangleOnScreen(view, rect, z);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        if (z && !this.f806h) {
            m12359A(false);
            this.f806h = true;
        }
    }

    /* renamed from: s */
    public final int m12347s(int i) {
        int[] iArr = this.f808j;
        if (iArr == null) {
            Log.e("CoordinatorLayout", "No keylines defined for " + this + " - attempted index lookup " + i);
            return 0;
        } else if (i >= 0 && i < iArr.length) {
            return iArr[i];
        } else {
            Log.e("CoordinatorLayout", "Keyline index " + i + " out of range for " + this);
            return 0;
        }
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z) {
        super.setFitsSystemWindows(z);
        m12356D();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f816r = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable drawable) {
        Drawable drawable2 = this.f815q;
        if (drawable2 != drawable) {
            Drawable drawable3 = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            if (drawable != null) {
                drawable3 = drawable.mutate();
            }
            this.f815q = drawable3;
            if (drawable3 != null) {
                if (drawable3.isStateful()) {
                    this.f815q.setState(getDrawableState());
                }
                Drawable drawable4 = this.f815q;
                AtomicInteger atomicInteger = ViewCompat.f15283a;
                drawable4.setLayoutDirection(getLayoutDirection());
                this.f815q.setVisible(getVisibility() == 0, false);
                this.f815q.setCallback(this);
            }
            AtomicInteger atomicInteger2 = ViewCompat.f15283a;
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarBackgroundColor(int i) {
        setStatusBarBackground(new ColorDrawable(i));
    }

    public void setStatusBarBackgroundResource(int i) {
        Drawable drawable;
        if (i != 0) {
            Context context = getContext();
            Object obj = ContextCompat.f8603a;
            drawable = context.getDrawable(i);
        } else {
            drawable = null;
        }
        setStatusBarBackground(drawable);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.f815q;
        if (drawable != null && drawable.isVisible() != z) {
            this.f815q.setVisible(z, false);
        }
    }

    /* renamed from: t */
    public C0111f m12346t(View view) {
        C0111f fVar = (C0111f) view.getLayoutParams();
        if (!fVar.f820b) {
            if (view instanceof AbstractC0107b) {
                AbstractC0108c behavior = ((AbstractC0107b) view).getBehavior();
                if (behavior == null) {
                    Log.e("CoordinatorLayout", "Attached behavior class is null");
                }
                AbstractC0108c cVar = fVar.f819a;
                if (cVar != behavior) {
                    if (cVar != null) {
                        cVar.mo11829i();
                    }
                    fVar.f819a = behavior;
                    fVar.f820b = true;
                    if (behavior != null) {
                        behavior.mo11640f(fVar);
                    }
                }
                fVar.f820b = true;
            } else {
                AbstractC0109d dVar = null;
                for (Class<?> cls = view.getClass(); cls != null; cls = cls.getSuperclass()) {
                    dVar = (AbstractC0109d) cls.getAnnotation(AbstractC0109d.class);
                    if (dVar != null) {
                        break;
                    }
                }
                if (dVar != null) {
                    try {
                        AbstractC0108c newInstance = dVar.value().getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                        AbstractC0108c cVar2 = fVar.f819a;
                        if (cVar2 != newInstance) {
                            if (cVar2 != null) {
                                cVar2.mo11829i();
                            }
                            fVar.f819a = newInstance;
                            fVar.f820b = true;
                            if (newInstance != null) {
                                newInstance.mo11640f(fVar);
                            }
                        }
                    } catch (Exception e) {
                        StringBuilder T = outline.m3646T("Default behavior class ");
                        T.append(dVar.value().getName());
                        T.append(" could not be instantiated. Did you forget a default constructor?");
                        Log.e("CoordinatorLayout", T.toString(), e);
                    }
                }
                fVar.f820b = true;
            }
        }
        return fVar;
    }

    /* renamed from: u */
    public boolean m12345u(View view, int i, int i2) {
        Rect f = m12355f();
        m12349q(view, f);
        try {
            return f.contains(i, i2);
        } finally {
            f.setEmpty();
            f798y.mo6911a(f);
        }
    }

    /* renamed from: v */
    public final void m12344v(int i) {
        int i2;
        Rect rect;
        int i3;
        boolean z;
        boolean z2;
        boolean z3;
        int width;
        int i4;
        int i5;
        int i6;
        int height;
        int i7;
        int i8;
        int i9;
        Rect rect2;
        int i10;
        int i11;
        int i12;
        C0111f fVar;
        AbstractC0108c cVar;
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        int layoutDirection = getLayoutDirection();
        int size = this.f799a.size();
        Rect f = m12355f();
        Rect f2 = m12355f();
        Rect f3 = m12355f();
        int i13 = 0;
        while (i13 < size) {
            View view = this.f799a.get(i13);
            C0111f fVar2 = (C0111f) view.getLayoutParams();
            if (i == 0 && view.getVisibility() == 8) {
                i3 = size;
                rect = f3;
                i2 = i13;
            } else {
                int i14 = 0;
                while (i14 < i13) {
                    if (fVar2.f830l == this.f799a.get(i14)) {
                        C0111f fVar3 = (C0111f) view.getLayoutParams();
                        if (fVar3.f829k != null) {
                            Rect f4 = m12355f();
                            Rect f5 = m12355f();
                            Rect f6 = m12355f();
                            m12349q(fVar3.f829k, f4);
                            m12352k(view, false, f5);
                            int measuredWidth = view.getMeasuredWidth();
                            i12 = size;
                            int measuredHeight = view.getMeasuredHeight();
                            i11 = i13;
                            i10 = i14;
                            rect2 = f3;
                            fVar = fVar2;
                            m12348r(layoutDirection, f4, f6, fVar3, measuredWidth, measuredHeight);
                            boolean z4 = (f6.left == f5.left && f6.top == f5.top) ? false : true;
                            m12354g(fVar3, f6, measuredWidth, measuredHeight);
                            int i15 = f6.left - f5.left;
                            int i16 = f6.top - f5.top;
                            if (i15 != 0) {
                                AtomicInteger atomicInteger2 = ViewCompat.f15283a;
                                view.offsetLeftAndRight(i15);
                            }
                            if (i16 != 0) {
                                AtomicInteger atomicInteger3 = ViewCompat.f15283a;
                                view.offsetTopAndBottom(i16);
                            }
                            if (z4 && (cVar = fVar3.f819a) != null) {
                                cVar.mo11651g(this, view, fVar3.f829k);
                            }
                            f4.setEmpty();
                            Pools<Rect> cVar2 = f798y;
                            cVar2.mo6911a(f4);
                            f5.setEmpty();
                            cVar2.mo6911a(f5);
                            f6.setEmpty();
                            cVar2.mo6911a(f6);
                            i14 = i10 + 1;
                            fVar2 = fVar;
                            size = i12;
                            i13 = i11;
                            f3 = rect2;
                        }
                    }
                    i10 = i14;
                    i12 = size;
                    rect2 = f3;
                    i11 = i13;
                    fVar = fVar2;
                    i14 = i10 + 1;
                    fVar2 = fVar;
                    size = i12;
                    i13 = i11;
                    f3 = rect2;
                }
                int i17 = size;
                Rect rect3 = f3;
                i2 = i13;
                C0111f fVar4 = fVar2;
                m12352k(view, true, f2);
                if (fVar4.f825g != 0 && !f2.isEmpty()) {
                    int absoluteGravity = Gravity.getAbsoluteGravity(fVar4.f825g, layoutDirection);
                    int i18 = absoluteGravity & UMErrorCode.E_UM_BE_DEFLATE_FAILED;
                    if (i18 == 48) {
                        f.top = Math.max(f.top, f2.bottom);
                    } else if (i18 == 80) {
                        f.bottom = Math.max(f.bottom, getHeight() - f2.top);
                    }
                    int i19 = absoluteGravity & 7;
                    if (i19 == 3) {
                        f.left = Math.max(f.left, f2.right);
                    } else if (i19 == 5) {
                        f.right = Math.max(f.right, getWidth() - f2.left);
                    }
                }
                if (fVar4.f826h != 0 && view.getVisibility() == 0) {
                    AtomicInteger atomicInteger4 = ViewCompat.f15283a;
                    if (view.isLaidOut() && view.getWidth() > 0 && view.getHeight() > 0) {
                        C0111f fVar5 = (C0111f) view.getLayoutParams();
                        AbstractC0108c cVar3 = fVar5.f819a;
                        Rect f7 = m12355f();
                        Rect f8 = m12355f();
                        f8.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
                        if (cVar3 == null || !cVar3.mo11758a(this, view, f7)) {
                            f7.set(f8);
                        } else if (!f8.contains(f7)) {
                            StringBuilder T = outline.m3646T("Rect should be within the child's bounds. Rect:");
                            T.append(f7.toShortString());
                            T.append(" | Bounds:");
                            T.append(f8.toShortString());
                            throw new IllegalArgumentException(T.toString());
                        }
                        f8.setEmpty();
                        Pools<Rect> cVar4 = f798y;
                        cVar4.mo6911a(f8);
                        if (f7.isEmpty()) {
                            f7.setEmpty();
                            cVar4.mo6911a(f7);
                        } else {
                            int absoluteGravity2 = Gravity.getAbsoluteGravity(fVar5.f826h, layoutDirection);
                            if ((absoluteGravity2 & 48) != 48 || (i8 = (f7.top - ((ViewGroup.MarginLayoutParams) fVar5).topMargin) - fVar5.f828j) >= (i9 = f.top)) {
                                z2 = false;
                            } else {
                                m12357C(view, i9 - i8);
                                z2 = true;
                            }
                            if ((absoluteGravity2 & 80) == 80 && (height = ((getHeight() - f7.bottom) - ((ViewGroup.MarginLayoutParams) fVar5).bottomMargin) + fVar5.f828j) < (i7 = f.bottom)) {
                                m12357C(view, height - i7);
                                z2 = true;
                            }
                            if (!z2) {
                                m12357C(view, 0);
                            }
                            if ((absoluteGravity2 & 3) != 3 || (i5 = (f7.left - ((ViewGroup.MarginLayoutParams) fVar5).leftMargin) - fVar5.f827i) >= (i6 = f.left)) {
                                z3 = false;
                            } else {
                                m12358B(view, i6 - i5);
                                z3 = true;
                            }
                            if ((absoluteGravity2 & 5) == 5 && (width = ((getWidth() - f7.right) - ((ViewGroup.MarginLayoutParams) fVar5).rightMargin) + fVar5.f827i) < (i4 = f.right)) {
                                m12358B(view, width - i4);
                                z3 = true;
                            }
                            if (!z3) {
                                m12358B(view, 0);
                            }
                            f7.setEmpty();
                            cVar4.mo6911a(f7);
                        }
                    }
                }
                if (i != 2) {
                    rect = rect3;
                    rect.set(((C0111f) view.getLayoutParams()).f835q);
                    if (rect.equals(f2)) {
                        i3 = i17;
                    } else {
                        ((C0111f) view.getLayoutParams()).f835q.set(f2);
                    }
                } else {
                    rect = rect3;
                }
                i3 = i17;
                for (int i20 = i2 + 1; i20 < i3; i20++) {
                    View view2 = this.f799a.get(i20);
                    C0111f fVar6 = (C0111f) view2.getLayoutParams();
                    AbstractC0108c cVar5 = fVar6.f819a;
                    if (cVar5 != null && cVar5.mo11637d(this, view2, view)) {
                        if (i != 0 || !fVar6.f834p) {
                            if (i != 2) {
                                z = cVar5.mo11651g(this, view2, view);
                            } else {
                                cVar5.mo11881h(this, view2, view);
                                z = true;
                            }
                            if (i == 1) {
                                fVar6.f834p = z;
                            }
                        } else {
                            fVar6.f834p = false;
                        }
                    }
                }
            }
            i13 = i2 + 1;
            size = i3;
            f3 = rect;
        }
        Rect rect4 = f3;
        f.setEmpty();
        Pools<Rect> cVar6 = f798y;
        cVar6.mo6911a(f);
        f2.setEmpty();
        cVar6.mo6911a(f2);
        rect4.setEmpty();
        cVar6.mo6911a(rect4);
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f815q;
    }

    /* renamed from: w */
    public void m12343w(View view, int i) {
        Rect f;
        Rect f2;
        Pools<Rect> cVar;
        C0111f fVar = (C0111f) view.getLayoutParams();
        View view2 = fVar.f829k;
        int i2 = 0;
        if (view2 == null && fVar.f824f != -1) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        } else if (view2 != null) {
            f = m12355f();
            f2 = m12355f();
            try {
                m12349q(view2, f);
                C0111f fVar2 = (C0111f) view.getLayoutParams();
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                m12348r(i, f, f2, fVar2, measuredWidth, measuredHeight);
                m12354g(fVar2, f2, measuredWidth, measuredHeight);
                view.layout(f2.left, f2.top, f2.right, f2.bottom);
            } finally {
                f.setEmpty();
                cVar = f798y;
                cVar.mo6911a(f);
                f2.setEmpty();
                cVar.mo6911a(f2);
            }
        } else {
            int i3 = fVar.f823e;
            if (i3 >= 0) {
                C0111f fVar3 = (C0111f) view.getLayoutParams();
                int i4 = fVar3.f821c;
                if (i4 == 0) {
                    i4 = 8388661;
                }
                int absoluteGravity = Gravity.getAbsoluteGravity(i4, i);
                int i5 = absoluteGravity & 7;
                int i6 = absoluteGravity & UMErrorCode.E_UM_BE_DEFLATE_FAILED;
                int width = getWidth();
                int height = getHeight();
                int measuredWidth2 = view.getMeasuredWidth();
                int measuredHeight2 = view.getMeasuredHeight();
                if (i == 1) {
                    i3 = width - i3;
                }
                int s = m12347s(i3) - measuredWidth2;
                if (i5 == 1) {
                    s += measuredWidth2 / 2;
                } else if (i5 == 5) {
                    s += measuredWidth2;
                }
                if (i6 == 16) {
                    i2 = 0 + (measuredHeight2 / 2);
                } else if (i6 == 80) {
                    i2 = measuredHeight2 + 0;
                }
                int max = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar3).leftMargin, Math.min(s, ((width - getPaddingRight()) - measuredWidth2) - ((ViewGroup.MarginLayoutParams) fVar3).rightMargin));
                int max2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar3).topMargin, Math.min(i2, ((height - getPaddingBottom()) - measuredHeight2) - ((ViewGroup.MarginLayoutParams) fVar3).bottomMargin));
                view.layout(max, max2, measuredWidth2 + max, measuredHeight2 + max2);
                return;
            }
            C0111f fVar4 = (C0111f) view.getLayoutParams();
            f = m12355f();
            f.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar4).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar4).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) fVar4).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) fVar4).bottomMargin);
            if (this.f813o != null) {
                AtomicInteger atomicInteger = ViewCompat.f15283a;
                if (getFitsSystemWindows() && !view.getFitsSystemWindows()) {
                    f.left = this.f813o.m6590c() + f.left;
                    f.top = this.f813o.m6588e() + f.top;
                    f.right -= this.f813o.m6589d();
                    f.bottom -= this.f813o.m6591b();
                }
            }
            f2 = m12355f();
            int i7 = fVar4.f821c;
            if ((i7 & 7) == 0) {
                i7 |= 8388611;
            }
            if ((i7 & UMErrorCode.E_UM_BE_DEFLATE_FAILED) == 0) {
                i7 |= 48;
            }
            Gravity.apply(i7, view.getMeasuredWidth(), view.getMeasuredHeight(), f, f2, i);
            view.layout(f2.left, f2.top, f2.right, f2.bottom);
        }
    }

    /* renamed from: x */
    public void m12342x(View view, int i, int i2, int i3, int i4) {
        measureChildWithMargins(view, i, i2, i3, i4);
    }

    /* renamed from: y */
    public final boolean m12341y(MotionEvent motionEvent, int i) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        List<View> list = this.f801c;
        list.clear();
        boolean isChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i2 = childCount - 1; i2 >= 0; i2--) {
            list.add(getChildAt(isChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i2) : i2));
        }
        Comparator<View> comparator = f797x;
        if (comparator != null) {
            Collections.sort(list, comparator);
        }
        int size = list.size();
        MotionEvent motionEvent2 = null;
        boolean z2 = false;
        boolean z3 = false;
        for (int i3 = 0; i3 < size; i3++) {
            View view = list.get(i3);
            C0111f fVar = (C0111f) view.getLayoutParams();
            AbstractC0108c cVar = fVar.f819a;
            boolean z4 = true;
            if (!(z2 || z3) || actionMasked == 0) {
                if (!z2 && cVar != null) {
                    if (i == 0) {
                        z2 = cVar.mo1837j(this, view, motionEvent);
                    } else if (i == 1) {
                        z2 = cVar.mo1842A(this, view, motionEvent);
                    }
                    if (z2) {
                        this.f809k = view;
                    }
                }
                AbstractC0108c cVar2 = fVar.f819a;
                if (cVar2 == null) {
                    fVar.f831m = false;
                }
                boolean z5 = fVar.f831m;
                if (z5) {
                    z = true;
                } else {
                    z = (cVar2 != null && cVar2.m12338c() > 0.0f) | z5;
                    fVar.f831m = z;
                }
                if (!z || z5) {
                    z4 = false;
                }
                if (z && !z4) {
                    break;
                }
                z3 = z4;
            } else if (cVar != null) {
                if (motionEvent2 == null) {
                    long uptimeMillis = SystemClock.uptimeMillis();
                    motionEvent2 = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                }
                if (i == 0) {
                    cVar.mo1837j(this, view, motionEvent2);
                } else if (i == 1) {
                    cVar.mo1842A(this, view, motionEvent2);
                }
            }
        }
        list.clear();
        return z2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0074, code lost:
        if (r5 != false) goto L54;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:127:0x016b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0111  */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m12340z() {
        /*
            Method dump skipped, instructions count: 455
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.m12340z():void");
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.coordinatorLayoutStyle);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof C0111f) {
            return new C0111f((C0111f) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new C0111f((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new C0111f(layoutParams);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray typedArray;
        this.f799a = new ArrayList();
        this.f800b = new DirectedAcyclicGraph<>();
        this.f801c = new ArrayList();
        this.f802d = new ArrayList();
        this.f804f = new int[2];
        this.f805g = new int[2];
        this.f818t = new NestedScrollingParentHelper();
        if (i == 0) {
            typedArray = context.obtainStyledAttributes(attributeSet, C0980a.f5687a, 0, 2131755844);
        } else {
            typedArray = context.obtainStyledAttributes(attributeSet, C0980a.f5687a, i, 0);
        }
        if (Build.VERSION.SDK_INT >= 29) {
            if (i == 0) {
                saveAttributeDataForStyleable(context, C0980a.f5687a, attributeSet, typedArray, 0, 2131755844);
            } else {
                saveAttributeDataForStyleable(context, C0980a.f5687a, attributeSet, typedArray, i, 0);
            }
        }
        int resourceId = typedArray.getResourceId(0, 0);
        if (resourceId != 0) {
            Resources resources = context.getResources();
            this.f808j = resources.getIntArray(resourceId);
            float f = resources.getDisplayMetrics().density;
            int length = this.f808j.length;
            for (int i2 = 0; i2 < length; i2++) {
                int[] iArr = this.f808j;
                iArr[i2] = (int) (iArr[i2] * f);
            }
        }
        this.f815q = typedArray.getDrawable(1);
        typedArray.recycle();
        m12356D();
        super.setOnHierarchyChangeListener(new ViewGroup$OnHierarchyChangeListenerC0110e());
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$h */
    /* loaded from: classes.dex */
    public static class C0113h extends AbsSavedState {
        public static final Parcelable.Creator<C0113h> CREATOR = new C0114a();

        /* renamed from: c */
        public SparseArray<Parcelable> f836c;

        /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$h$a */
        /* loaded from: classes.dex */
        public static class C0114a implements Parcelable.ClassLoaderCreator<C0113h> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public C0113h createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C0113h(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i) {
                return new C0113h[i];
            }

            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new C0113h(parcel, null);
            }
        }

        public C0113h(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            int readInt = parcel.readInt();
            int[] iArr = new int[readInt];
            parcel.readIntArray(iArr);
            Parcelable[] readParcelableArray = parcel.readParcelableArray(classLoader);
            this.f836c = new SparseArray<>(readInt);
            for (int i = 0; i < readInt; i++) {
                this.f836c.append(iArr[i], readParcelableArray[i]);
            }
        }

        @Override // tencent.p613t0.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f20428a, i);
            SparseArray<Parcelable> sparseArray = this.f836c;
            int size = sparseArray != null ? sparseArray.size() : 0;
            parcel.writeInt(size);
            int[] iArr = new int[size];
            Parcelable[] parcelableArr = new Parcelable[size];
            for (int i2 = 0; i2 < size; i2++) {
                iArr[i2] = this.f836c.keyAt(i2);
                parcelableArr[i2] = this.f836c.valueAt(i2);
            }
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i);
        }

        public C0113h(Parcelable parcelable) {
            super(parcelable);
        }
    }

    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$f */
    /* loaded from: classes.dex */
    public static class C0111f extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        public AbstractC0108c f819a;

        /* renamed from: b */
        public boolean f820b;

        /* renamed from: c */
        public int f821c;

        /* renamed from: d */
        public int f822d;

        /* renamed from: e */
        public int f823e;

        /* renamed from: f */
        public int f824f;

        /* renamed from: g */
        public int f825g;

        /* renamed from: h */
        public int f826h;

        /* renamed from: i */
        public int f827i;

        /* renamed from: j */
        public int f828j;

        /* renamed from: k */
        public View f829k;

        /* renamed from: l */
        public View f830l;

        /* renamed from: m */
        public boolean f831m;

        /* renamed from: n */
        public boolean f832n;

        /* renamed from: o */
        public boolean f833o;

        /* renamed from: p */
        public boolean f834p;

        /* renamed from: q */
        public final Rect f835q;

        public C0111f(int i, int i2) {
            super(i, i2);
            this.f820b = false;
            this.f821c = 0;
            this.f822d = 0;
            this.f823e = -1;
            this.f824f = -1;
            this.f825g = 0;
            this.f826h = 0;
            this.f835q = new Rect();
        }

        /* renamed from: a */
        public boolean m12330a(int i) {
            if (i == 0) {
                return this.f832n;
            }
            if (i != 1) {
                return false;
            }
            return this.f833o;
        }

        /* renamed from: b */
        public void m12329b(int i, boolean z) {
            if (i == 0) {
                this.f832n = z;
            } else if (i == 1) {
                this.f833o = z;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public C0111f(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            AbstractC0108c cVar;
            this.f820b = false;
            this.f821c = 0;
            this.f822d = 0;
            this.f823e = -1;
            this.f824f = -1;
            this.f825g = 0;
            this.f826h = 0;
            this.f835q = new Rect();
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0980a.f5688b);
            this.f821c = obtainStyledAttributes.getInteger(0, 0);
            this.f824f = obtainStyledAttributes.getResourceId(1, -1);
            this.f822d = obtainStyledAttributes.getInteger(2, 0);
            this.f823e = obtainStyledAttributes.getInteger(6, -1);
            this.f825g = obtainStyledAttributes.getInt(5, 0);
            this.f826h = obtainStyledAttributes.getInt(4, 0);
            boolean hasValue = obtainStyledAttributes.hasValue(3);
            this.f820b = hasValue;
            if (hasValue) {
                String string = obtainStyledAttributes.getString(3);
                String str = CoordinatorLayout.f794u;
                if (TextUtils.isEmpty(string)) {
                    cVar = null;
                } else {
                    if (string.startsWith(".")) {
                        string = context.getPackageName() + string;
                    } else if (string.indexOf(46) < 0) {
                        String str2 = CoordinatorLayout.f794u;
                        if (!TextUtils.isEmpty(str2)) {
                            string = str2 + '.' + string;
                        }
                    }
                    try {
                        ThreadLocal<Map<String, Constructor<AbstractC0108c>>> threadLocal = CoordinatorLayout.f796w;
                        Map<String, Constructor<AbstractC0108c>> map = threadLocal.get();
                        if (map == null) {
                            map = new HashMap<>();
                            threadLocal.set(map);
                        }
                        Constructor<AbstractC0108c> constructor = map.get(string);
                        if (constructor == null) {
                            constructor = Class.forName(string, false, context.getClassLoader()).getConstructor(CoordinatorLayout.f795v);
                            constructor.setAccessible(true);
                            map.put(string, constructor);
                        }
                        cVar = constructor.newInstance(context, attributeSet);
                    } catch (Exception e) {
                        throw new RuntimeException(outline.m3662D("Could not inflate Behavior subclass ", string), e);
                    }
                }
                this.f819a = cVar;
            }
            obtainStyledAttributes.recycle();
            AbstractC0108c cVar2 = this.f819a;
            if (cVar2 != null) {
                cVar2.mo11640f(this);
            }
        }

        public C0111f(C0111f fVar) {
            super((ViewGroup.MarginLayoutParams) fVar);
            this.f820b = false;
            this.f821c = 0;
            this.f822d = 0;
            this.f823e = -1;
            this.f824f = -1;
            this.f825g = 0;
            this.f826h = 0;
            this.f835q = new Rect();
        }

        public C0111f(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f820b = false;
            this.f821c = 0;
            this.f822d = 0;
            this.f823e = -1;
            this.f824f = -1;
            this.f825g = 0;
            this.f826h = 0;
            this.f835q = new Rect();
        }

        public C0111f(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f820b = false;
            this.f821c = 0;
            this.f822d = 0;
            this.f823e = -1;
            this.f824f = -1;
            this.f825g = 0;
            this.f826h = 0;
            this.f835q = new Rect();
        }
    }
}
