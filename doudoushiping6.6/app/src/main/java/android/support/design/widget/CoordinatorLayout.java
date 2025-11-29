package android.support.design.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0225au;
import android.support.annotation.AbstractC0232f;
import android.support.annotation.AbstractC0237k;
import android.support.annotation.AbstractC0242p;
import android.support.annotation.AbstractC0243q;
import android.support.annotation.AbstractC0248v;
import android.support.annotation.RestrictTo;
import android.support.coordinatorlayout.C0301R;
import android.support.p019v4.content.ContextCompat;
import android.support.p019v4.graphics.drawable.DrawableCompat;
import android.support.p019v4.util.ObjectsCompat;
import android.support.p019v4.util.Pools;
import android.support.p019v4.view.AbsSavedState;
import android.support.p019v4.view.GravityCompat;
import android.support.p019v4.view.NestedScrollingParent2;
import android.support.p019v4.view.NestedScrollingParentHelper;
import android.support.p019v4.view.OnApplyWindowInsetsListener;
import android.support.p019v4.view.ViewCompat;
import android.support.p019v4.view.WindowInsetsCompat;
import android.support.p019v4.widget.DirectedAcyclicGraph;
import android.support.p019v4.widget.ViewGroupUtils;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import com.one.cucumber.utils.C10678bc;
import com.tomatolive.library.utils.ConstantUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class CoordinatorLayout extends ViewGroup implements NestedScrollingParent2 {

    /* renamed from: a */
    static final String f1242a = "CoordinatorLayout";

    /* renamed from: b */
    static final String f1243b;

    /* renamed from: c */
    static final Class<?>[] f1244c;

    /* renamed from: d */
    static final ThreadLocal<Map<String, Constructor<Behavior>>> f1245d;

    /* renamed from: e */
    static final int f1246e = 0;

    /* renamed from: f */
    static final int f1247f = 1;

    /* renamed from: g */
    static final int f1248g = 2;

    /* renamed from: h */
    static final Comparator<View> f1249h;

    /* renamed from: j */
    private static final int f1250j = 0;

    /* renamed from: k */
    private static final int f1251k = 1;

    /* renamed from: l */
    private static final Pools.Pool<Rect> f1252l;

    /* renamed from: A */
    private boolean f1253A;

    /* renamed from: B */
    private Drawable f1254B;

    /* renamed from: C */
    private OnApplyWindowInsetsListener f1255C;

    /* renamed from: D */
    private final NestedScrollingParentHelper f1256D;

    /* renamed from: i */
    ViewGroup.OnHierarchyChangeListener f1257i;

    /* renamed from: m */
    private final List<View> f1258m;

    /* renamed from: n */
    private final DirectedAcyclicGraph<View> f1259n;

    /* renamed from: o */
    private final List<View> f1260o;

    /* renamed from: p */
    private final List<View> f1261p;

    /* renamed from: q */
    private final int[] f1262q;

    /* renamed from: r */
    private Paint f1263r;

    /* renamed from: s */
    private boolean f1264s;

    /* renamed from: t */
    private boolean f1265t;

    /* renamed from: u */
    private int[] f1266u;

    /* renamed from: v */
    private View f1267v;

    /* renamed from: w */
    private View f1268w;

    /* renamed from: x */
    private ViewTreeObserver$OnPreDrawListenerC0394f f1269x;

    /* renamed from: y */
    private boolean f1270y;

    /* renamed from: z */
    private WindowInsetsCompat f1271z;

    /* renamed from: android.support.design.widget.CoordinatorLayout$a */
    /* loaded from: classes3.dex */
    public interface AbstractC0389a {
        @AbstractC0208af
        /* renamed from: a */
        Behavior m71439a();
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Deprecated
    /* renamed from: android.support.design.widget.CoordinatorLayout$b */
    /* loaded from: classes3.dex */
    public @interface AbstractC0390b {
        /* renamed from: a */
        Class<? extends Behavior> m71438a();
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: android.support.design.widget.CoordinatorLayout$c */
    /* loaded from: classes3.dex */
    public @interface AbstractC0391c {
    }

    /* renamed from: a */
    private static int m71503a(int i, int i2, int i3) {
        return i < i2 ? i2 : i > i3 ? i3 : i;
    }

    /* renamed from: c */
    private static int m71474c(int i) {
        if ((i & 7) == 0) {
            i |= GravityCompat.START;
        }
        return (i & 112) == 0 ? i | 48 : i;
    }

    /* renamed from: d */
    private static int m71469d(int i) {
        if (i == 0) {
            return 8388661;
        }
        return i;
    }

    /* renamed from: e */
    private static int m71465e(int i) {
        if (i == 0) {
            return 17;
        }
        return i;
    }

    static {
        Package r0 = CoordinatorLayout.class.getPackage();
        f1243b = r0 != null ? r0.getName() : null;
        if (Build.VERSION.SDK_INT >= 21) {
            f1249h = new C0395g();
        } else {
            f1249h = null;
        }
        f1244c = new Class[]{Context.class, AttributeSet.class};
        f1245d = new ThreadLocal<>();
        f1252l = new Pools.SynchronizedPool(12);
    }

    @AbstractC0208af
    /* renamed from: e */
    private static Rect m71466e() {
        Rect acquire = f1252l.acquire();
        return acquire == null ? new Rect() : acquire;
    }

    /* renamed from: a */
    private static void m71501a(@AbstractC0208af Rect rect) {
        rect.setEmpty();
        f1252l.release(rect);
    }

    public CoordinatorLayout(@AbstractC0208af Context context) {
        this(context, null);
    }

    public CoordinatorLayout(@AbstractC0208af Context context, @AbstractC0209ag AttributeSet attributeSet) {
        this(context, attributeSet, C0301R.attr.coordinatorLayoutStyle);
    }

    public CoordinatorLayout(@AbstractC0208af Context context, @AbstractC0209ag AttributeSet attributeSet, @AbstractC0232f int i) {
        super(context, attributeSet, i);
        TypedArray typedArray;
        this.f1258m = new ArrayList();
        this.f1259n = new DirectedAcyclicGraph<>();
        this.f1260o = new ArrayList();
        this.f1261p = new ArrayList();
        this.f1262q = new int[2];
        this.f1256D = new NestedScrollingParentHelper(this);
        if (i == 0) {
            typedArray = context.obtainStyledAttributes(attributeSet, C0301R.styleable.CoordinatorLayout, 0, C0301R.style.Widget_Support_CoordinatorLayout);
        } else {
            typedArray = context.obtainStyledAttributes(attributeSet, C0301R.styleable.CoordinatorLayout, i, 0);
        }
        int resourceId = typedArray.getResourceId(C0301R.styleable.CoordinatorLayout_keylines, 0);
        if (resourceId != 0) {
            Resources resources = context.getResources();
            this.f1266u = resources.getIntArray(resourceId);
            float f = resources.getDisplayMetrics().density;
            int length = this.f1266u.length;
            for (int i2 = 0; i2 < length; i2++) {
                int[] iArr = this.f1266u;
                iArr[i2] = (int) (iArr[i2] * f);
            }
        }
        this.f1254B = typedArray.getDrawable(C0301R.styleable.CoordinatorLayout_statusBarBackground);
        typedArray.recycle();
        m71461g();
        super.setOnHierarchyChangeListener(new ViewGroup$OnHierarchyChangeListenerC0392d());
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f1257i = onHierarchyChangeListener;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m71483a(false);
        if (this.f1270y) {
            if (this.f1269x == null) {
                this.f1269x = new ViewTreeObserver$OnPreDrawListenerC0394f();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f1269x);
        }
        if (this.f1271z == null && ViewCompat.getFitsSystemWindows(this)) {
            ViewCompat.requestApplyInsets(this);
        }
        this.f1265t = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m71483a(false);
        if (this.f1270y && this.f1269x != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f1269x);
        }
        View view = this.f1268w;
        if (view != null) {
            onStopNestedScroll(view);
        }
        this.f1265t = false;
    }

    public void setStatusBarBackground(@AbstractC0209ag Drawable drawable) {
        Drawable drawable2 = this.f1254B;
        if (drawable2 != drawable) {
            Drawable drawable3 = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            if (drawable != null) {
                drawable3 = drawable.mutate();
            }
            this.f1254B = drawable3;
            Drawable drawable4 = this.f1254B;
            if (drawable4 != null) {
                if (drawable4.isStateful()) {
                    this.f1254B.setState(getDrawableState());
                }
                DrawableCompat.setLayoutDirection(this.f1254B, ViewCompat.getLayoutDirection(this));
                this.f1254B.setVisible(getVisibility() == 0, false);
                this.f1254B.setCallback(this);
            }
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    @AbstractC0209ag
    public Drawable getStatusBarBackground() {
        return this.f1254B;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f1254B;
        boolean z = false;
        if (drawable != null && drawable.isStateful()) {
            z = false | drawable.setState(drawableState);
        }
        if (z) {
            invalidate();
        }
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f1254B;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.f1254B;
        if (drawable != null && drawable.isVisible() != z) {
            this.f1254B.setVisible(z, false);
        }
    }

    public void setStatusBarBackgroundResource(@AbstractC0242p int i) {
        setStatusBarBackground(i != 0 ? ContextCompat.getDrawable(getContext(), i) : null);
    }

    public void setStatusBarBackgroundColor(@AbstractC0237k int i) {
        setStatusBarBackground(new ColorDrawable(i));
    }

    /* renamed from: a */
    final WindowInsetsCompat m71499a(WindowInsetsCompat windowInsetsCompat) {
        if (ObjectsCompat.equals(this.f1271z, windowInsetsCompat)) {
            return windowInsetsCompat;
        }
        this.f1271z = windowInsetsCompat;
        boolean z = true;
        this.f1253A = windowInsetsCompat != null && windowInsetsCompat.getSystemWindowInsetTop() > 0;
        if (this.f1253A || getBackground() != null) {
            z = false;
        }
        setWillNotDraw(z);
        WindowInsetsCompat b = m71480b(windowInsetsCompat);
        requestLayout();
        return b;
    }

    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
    public final WindowInsetsCompat getLastWindowInsets() {
        return this.f1271z;
    }

    /* renamed from: a */
    private void m71483a(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            Behavior b = ((C0393e) childAt.getLayoutParams()).m71427b();
            if (b != null) {
                long uptimeMillis = SystemClock.uptimeMillis();
                MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z) {
                    b.mo71342a(this, (CoordinatorLayout) childAt, obtain);
                } else {
                    b.mo42040b(this, (CoordinatorLayout) childAt, obtain);
                }
                obtain.recycle();
            }
        }
        for (int i2 = 0; i2 < childCount; i2++) {
            ((C0393e) getChildAt(i2).getLayoutParams()).m71419f();
        }
        this.f1267v = null;
        this.f1264s = false;
    }

    /* renamed from: a */
    private void m71484a(List<View> list) {
        list.clear();
        boolean isChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i = childCount - 1; i >= 0; i--) {
            list.add(getChildAt(isChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i) : i));
        }
        Comparator<View> comparator = f1249h;
        if (comparator != null) {
            Collections.sort(list, comparator);
        }
    }

    /* renamed from: a */
    private boolean m71497a(MotionEvent motionEvent, int i) {
        int actionMasked = motionEvent.getActionMasked();
        List<View> list = this.f1260o;
        m71484a(list);
        int size = list.size();
        MotionEvent motionEvent2 = null;
        boolean z = false;
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            View view = list.get(i2);
            C0393e eVar = (C0393e) view.getLayoutParams();
            Behavior b = eVar.m71427b();
            boolean z3 = true;
            if (!(z || z2) || actionMasked == 0) {
                if (!z && b != null) {
                    if (i == 0) {
                        z = b.mo71342a(this, (CoordinatorLayout) view, motionEvent);
                    } else if (i == 1) {
                        z = b.mo42040b(this, (CoordinatorLayout) view, motionEvent);
                    }
                    if (z) {
                        this.f1267v = view;
                    }
                }
                boolean e = eVar.m71420e();
                boolean a = eVar.m71432a(this, view);
                if (!a || e) {
                    z3 = false;
                }
                if (a && !z3) {
                    break;
                }
                z2 = z3;
            } else if (b != null) {
                if (motionEvent2 == null) {
                    long uptimeMillis = SystemClock.uptimeMillis();
                    motionEvent2 = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                }
                if (i == 0) {
                    b.mo71342a(this, (CoordinatorLayout) view, motionEvent2);
                } else if (i == 1) {
                    b.mo42040b(this, (CoordinatorLayout) view, motionEvent2);
                }
            }
        }
        list.clear();
        return z;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            m71483a(true);
        }
        boolean a = m71497a(motionEvent, 0);
        if (actionMasked == 1 || actionMasked == 3) {
            m71483a(true);
        }
        return a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
        if (r3 != false) goto L7;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004c  */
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
            android.view.View r3 = r0.f1267v
            r4 = 1
            r5 = 0
            if (r3 != 0) goto L15
            boolean r3 = r0.m71497a(r1, r4)
            if (r3 == 0) goto L2b
            goto L16
        L15:
            r3 = 0
        L16:
            android.view.View r6 = r0.f1267v
            android.view.ViewGroup$LayoutParams r6 = r6.getLayoutParams()
            android.support.design.widget.CoordinatorLayout$e r6 = (android.support.design.widget.CoordinatorLayout.C0393e) r6
            android.support.design.widget.CoordinatorLayout$Behavior r6 = r6.m71427b()
            if (r6 == 0) goto L2b
            android.view.View r7 = r0.f1267v
            boolean r6 = r6.mo42040b(r0, r7, r1)
            goto L2c
        L2b:
            r6 = 0
        L2c:
            android.view.View r7 = r0.f1267v
            r8 = 0
            if (r7 != 0) goto L37
            boolean r1 = super.onTouchEvent(r18)
            r6 = r6 | r1
            goto L4a
        L37:
            if (r3 == 0) goto L4a
            long r11 = android.os.SystemClock.uptimeMillis()
            r13 = 3
            r14 = 0
            r15 = 0
            r16 = 0
            r9 = r11
            android.view.MotionEvent r8 = android.view.MotionEvent.obtain(r9, r11, r13, r14, r15, r16)
            super.onTouchEvent(r8)
        L4a:
            if (r8 == 0) goto L4f
            r8.recycle()
        L4f:
            if (r2 == r4) goto L54
            r1 = 3
            if (r2 != r1) goto L57
        L54:
            r0.m71483a(r5)
        L57:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.design.widget.CoordinatorLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        if (z && !this.f1264s) {
            m71483a(false);
            this.f1264s = true;
        }
    }

    /* renamed from: b */
    private int m71481b(int i) {
        int[] iArr = this.f1266u;
        if (iArr == null) {
            Log.e(f1242a, "No keylines defined for " + this + " - attempted index lookup " + i);
            return 0;
        } else if (i >= 0 && i < iArr.length) {
            return iArr[i];
        } else {
            Log.e(f1242a, "Keyline index " + i + " out of range for " + this);
            return 0;
        }
    }

    /* renamed from: a */
    static Behavior m71502a(Context context, AttributeSet attributeSet, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith(".")) {
            str = context.getPackageName() + str;
        } else if (str.indexOf(46) < 0 && !TextUtils.isEmpty(f1243b)) {
            str = f1243b + '.' + str;
        }
        try {
            Map<String, Constructor<Behavior>> map = f1245d.get();
            if (map == null) {
                map = new HashMap<>();
                f1245d.set(map);
            }
            Constructor<Behavior> constructor = map.get(str);
            if (constructor == null) {
                constructor = context.getClassLoader().loadClass(str).getConstructor(f1244c);
                constructor.setAccessible(true);
                map.put(str, constructor);
            }
            return (Behavior) constructor.newInstance(context, attributeSet);
        } catch (Exception e) {
            throw new RuntimeException("Could not inflate Behavior subclass " + str, e);
        }
    }

    /* renamed from: a */
    C0393e m71496a(View view) {
        C0393e eVar = (C0393e) view.getLayoutParams();
        if (!eVar.f1276b) {
            if (view instanceof AbstractC0389a) {
                Behavior a = ((AbstractC0389a) view).m71439a();
                if (a == null) {
                    Log.e(f1242a, "Attached behavior class is null");
                }
                eVar.m71433a(a);
                eVar.f1276b = true;
            } else {
                AbstractC0390b bVar = null;
                for (Class<?> cls = view.getClass(); cls != null; cls = cls.getSuperclass()) {
                    bVar = (AbstractC0390b) cls.getAnnotation(AbstractC0390b.class);
                    if (bVar != null) {
                        break;
                    }
                }
                if (bVar != null) {
                    try {
                        eVar.m71433a(bVar.m71438a().getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
                    } catch (Exception e) {
                        Log.e(f1242a, "Default behavior class " + bVar.m71438a().getName() + " could not be instantiated. Did you forget a default constructor?", e);
                    }
                }
                eVar.f1276b = true;
            }
        }
        return eVar;
    }

    /* renamed from: f */
    private void m71462f() {
        this.f1258m.clear();
        this.f1259n.clear();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            C0393e a = m71496a(childAt);
            a.m71425b(this, childAt);
            this.f1259n.addNode(childAt);
            for (int i2 = 0; i2 < childCount; i2++) {
                if (i2 != i) {
                    View childAt2 = getChildAt(i2);
                    if (a.m71431a(this, childAt, childAt2)) {
                        if (!this.f1259n.contains(childAt2)) {
                            this.f1259n.addNode(childAt2);
                        }
                        this.f1259n.addEdge(childAt2, childAt);
                    }
                }
            }
        }
        this.f1258m.addAll(this.f1259n.getSortedList());
        Collections.reverse(this.f1258m);
    }

    /* renamed from: a */
    void m71490a(View view, Rect rect) {
        ViewGroupUtils.getDescendantRect(this, view, rect);
    }

    @Override // android.view.View
    protected int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingLeft() + getPaddingRight());
    }

    @Override // android.view.View
    protected int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingTop() + getPaddingBottom());
    }

    /* renamed from: a */
    public void m71493a(View view, int i, int i2, int i3, int i4) {
        measureChildWithMargins(view, i, i2, i3, i4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0119, code lost:
        if (r0.mo42043a(r30, (android.support.design.widget.CoordinatorLayout) r20, r11, r21, r23, 0) == false) goto L45;
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x011c  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onMeasure(int r31, int r32) {
        /*
            Method dump skipped, instructions count: 390
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.design.widget.CoordinatorLayout.onMeasure(int, int):void");
    }

    /* renamed from: b */
    private WindowInsetsCompat m71480b(WindowInsetsCompat windowInsetsCompat) {
        Behavior b;
        if (windowInsetsCompat.isConsumed()) {
            return windowInsetsCompat;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (ViewCompat.getFitsSystemWindows(childAt) && (b = ((C0393e) childAt.getLayoutParams()).m71427b()) != null) {
                windowInsetsCompat = b.m71458a(this, (CoordinatorLayout) childAt, windowInsetsCompat);
                if (windowInsetsCompat.isConsumed()) {
                    break;
                }
            }
        }
        return windowInsetsCompat;
    }

    /* renamed from: a */
    public void m71495a(@AbstractC0208af View view, int i) {
        C0393e eVar = (C0393e) view.getLayoutParams();
        if (eVar.m71421d()) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        } else if (eVar.f1285k != null) {
            m71487a(view, eVar.f1285k, i);
        } else if (eVar.f1279e >= 0) {
            m71477b(view, eVar.f1279e, i);
        } else {
            m71472c(view, i);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Behavior b;
        int layoutDirection = ViewCompat.getLayoutDirection(this);
        int size = this.f1258m.size();
        for (int i5 = 0; i5 < size; i5++) {
            View view = this.f1258m.get(i5);
            if (view.getVisibility() != 8 && ((b = ((C0393e) view.getLayoutParams()).m71427b()) == null || !b.mo35614a(this, (CoordinatorLayout) view, layoutDirection))) {
                m71495a(view, layoutDirection);
            }
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f1253A && this.f1254B != null) {
            WindowInsetsCompat windowInsetsCompat = this.f1271z;
            int systemWindowInsetTop = windowInsetsCompat != null ? windowInsetsCompat.getSystemWindowInsetTop() : 0;
            if (systemWindowInsetTop > 0) {
                this.f1254B.setBounds(0, 0, getWidth(), systemWindowInsetTop);
                this.f1254B.draw(canvas);
            }
        }
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z) {
        super.setFitsSystemWindows(z);
        m71461g();
    }

    /* renamed from: b */
    void m71476b(View view, Rect rect) {
        ((C0393e) view.getLayoutParams()).m71434a(rect);
    }

    /* renamed from: c */
    void m71471c(View view, Rect rect) {
        rect.set(((C0393e) view.getLayoutParams()).m71423c());
    }

    /* renamed from: a */
    void m71486a(View view, boolean z, Rect rect) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z) {
            m71490a(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    /* renamed from: a */
    private void m71491a(View view, int i, Rect rect, Rect rect2, C0393e eVar, int i2, int i3) {
        int i4;
        int i5;
        int absoluteGravity = GravityCompat.getAbsoluteGravity(m71465e(eVar.f1277c), i);
        int absoluteGravity2 = GravityCompat.getAbsoluteGravity(m71474c(eVar.f1278d), i);
        int i6 = absoluteGravity & 7;
        int i7 = absoluteGravity & 112;
        int i8 = absoluteGravity2 & 7;
        int i9 = absoluteGravity2 & 112;
        if (i8 == 1) {
            i4 = rect.left + (rect.width() / 2);
        } else if (i8 != 5) {
            i4 = rect.left;
        } else {
            i4 = rect.right;
        }
        if (i9 == 16) {
            i5 = rect.top + (rect.height() / 2);
        } else if (i9 != 80) {
            i5 = rect.top;
        } else {
            i5 = rect.bottom;
        }
        if (i6 == 1) {
            i4 -= i2 / 2;
        } else if (i6 != 5) {
            i4 -= i2;
        }
        if (i7 == 16) {
            i5 -= i3 / 2;
        } else if (i7 != 80) {
            i5 -= i3;
        }
        rect2.set(i4, i5, i2 + i4, i3 + i5);
    }

    /* renamed from: a */
    private void m71500a(C0393e eVar, Rect rect, int i, int i2) {
        int width = getWidth();
        int height = getHeight();
        int max = Math.max(getPaddingLeft() + eVar.leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i) - eVar.rightMargin));
        int max2 = Math.max(getPaddingTop() + eVar.topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i2) - eVar.bottomMargin));
        rect.set(max, max2, i + max, i2 + max2);
    }

    /* renamed from: a */
    void m71492a(View view, int i, Rect rect, Rect rect2) {
        C0393e eVar = (C0393e) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        m71491a(view, i, rect, rect2, eVar, measuredWidth, measuredHeight);
        m71500a(eVar, rect2, measuredWidth, measuredHeight);
    }

    /* renamed from: a */
    private void m71487a(View view, View view2, int i) {
        Rect e = m71466e();
        Rect e2 = m71466e();
        try {
            m71490a(view2, e);
            m71492a(view, i, e, e2);
            view.layout(e2.left, e2.top, e2.right, e2.bottom);
        } finally {
            m71501a(e);
            m71501a(e2);
        }
    }

    /* renamed from: b */
    private void m71477b(View view, int i, int i2) {
        C0393e eVar = (C0393e) view.getLayoutParams();
        int absoluteGravity = GravityCompat.getAbsoluteGravity(m71469d(eVar.f1277c), i2);
        int i3 = absoluteGravity & 7;
        int i4 = absoluteGravity & 112;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (i2 == 1) {
            i = width - i;
        }
        int b = m71481b(i) - measuredWidth;
        int i5 = 0;
        if (i3 == 1) {
            b += measuredWidth / 2;
        } else if (i3 == 5) {
            b += measuredWidth;
        }
        if (i4 == 16) {
            i5 = 0 + (measuredHeight / 2);
        } else if (i4 == 80) {
            i5 = measuredHeight + 0;
        }
        int max = Math.max(getPaddingLeft() + eVar.leftMargin, Math.min(b, ((width - getPaddingRight()) - measuredWidth) - eVar.rightMargin));
        int max2 = Math.max(getPaddingTop() + eVar.topMargin, Math.min(i5, ((height - getPaddingBottom()) - measuredHeight) - eVar.bottomMargin));
        view.layout(max, max2, measuredWidth + max, measuredHeight + max2);
    }

    /* renamed from: c */
    private void m71472c(View view, int i) {
        C0393e eVar = (C0393e) view.getLayoutParams();
        Rect e = m71466e();
        e.set(getPaddingLeft() + eVar.leftMargin, getPaddingTop() + eVar.topMargin, (getWidth() - getPaddingRight()) - eVar.rightMargin, (getHeight() - getPaddingBottom()) - eVar.bottomMargin);
        if (this.f1271z != null && ViewCompat.getFitsSystemWindows(this) && !ViewCompat.getFitsSystemWindows(view)) {
            e.left += this.f1271z.getSystemWindowInsetLeft();
            e.top += this.f1271z.getSystemWindowInsetTop();
            e.right -= this.f1271z.getSystemWindowInsetRight();
            e.bottom -= this.f1271z.getSystemWindowInsetBottom();
        }
        Rect e2 = m71466e();
        GravityCompat.apply(m71474c(eVar.f1277c), view.getMeasuredWidth(), view.getMeasuredHeight(), e, e2, i);
        view.layout(e2.left, e2.top, e2.right, e2.bottom);
        m71501a(e);
        m71501a(e2);
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        C0393e eVar = (C0393e) view.getLayoutParams();
        if (eVar.f1275a != null) {
            float d = eVar.f1275a.m71447d(this, view);
            if (d > 0.0f) {
                if (this.f1263r == null) {
                    this.f1263r = new Paint();
                }
                this.f1263r.setColor(eVar.f1275a.m71449c(this, view));
                this.f1263r.setAlpha(m71503a(Math.round(d * 255.0f), 0, 255));
                int save = canvas.save();
                if (view.isOpaque()) {
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), Region.Op.DIFFERENCE);
                }
                canvas.drawRect(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom(), this.f1263r);
                canvas.restoreToCount(save);
            }
        }
        return super.drawChild(canvas, view, j);
    }

    /* renamed from: a */
    final void m71504a(int i) {
        boolean z;
        int layoutDirection = ViewCompat.getLayoutDirection(this);
        int size = this.f1258m.size();
        Rect e = m71466e();
        Rect e2 = m71466e();
        Rect e3 = m71466e();
        for (int i2 = 0; i2 < size; i2++) {
            View view = this.f1258m.get(i2);
            C0393e eVar = (C0393e) view.getLayoutParams();
            if (i != 0 || view.getVisibility() != 8) {
                for (int i3 = 0; i3 < i2; i3++) {
                    if (eVar.f1286l == this.f1258m.get(i3)) {
                        m71478b(view, layoutDirection);
                    }
                }
                m71486a(view, true, e2);
                if (eVar.f1281g != 0 && !e2.isEmpty()) {
                    int absoluteGravity = GravityCompat.getAbsoluteGravity(eVar.f1281g, layoutDirection);
                    int i4 = absoluteGravity & 112;
                    if (i4 == 48) {
                        e.top = Math.max(e.top, e2.bottom);
                    } else if (i4 == 80) {
                        e.bottom = Math.max(e.bottom, getHeight() - e2.top);
                    }
                    int i5 = absoluteGravity & 7;
                    if (i5 == 3) {
                        e.left = Math.max(e.left, e2.right);
                    } else if (i5 == 5) {
                        e.right = Math.max(e.right, getWidth() - e2.left);
                    }
                }
                if (eVar.f1282h != 0 && view.getVisibility() == 0) {
                    m71489a(view, e, layoutDirection);
                }
                if (i != 2) {
                    m71471c(view, e3);
                    if (!e3.equals(e2)) {
                        m71476b(view, e2);
                    }
                }
                for (int i6 = i2 + 1; i6 < size; i6++) {
                    View view2 = this.f1258m.get(i6);
                    C0393e eVar2 = (C0393e) view2.getLayoutParams();
                    Behavior b = eVar2.m71427b();
                    if (b != null && b.mo42042a(this, (CoordinatorLayout) view2, view)) {
                        if (i != 0 || !eVar2.m71418g()) {
                            if (i != 2) {
                                z = b.mo42039b(this, (CoordinatorLayout) view2, view);
                            } else {
                                b.m71446d(this, view2, view);
                                z = true;
                            }
                            if (i == 1) {
                                eVar2.m71428a(z);
                            }
                        } else {
                            eVar2.m71417h();
                        }
                    }
                }
            }
        }
        m71501a(e);
        m71501a(e2);
        m71501a(e3);
    }

    /* renamed from: a */
    private void m71489a(View view, Rect rect, int i) {
        boolean z;
        boolean z2;
        int width;
        int i2;
        int height;
        int i3;
        if (ViewCompat.isLaidOut(view) && view.getWidth() > 0 && view.getHeight() > 0) {
            C0393e eVar = (C0393e) view.getLayoutParams();
            Behavior b = eVar.m71427b();
            Rect e = m71466e();
            Rect e2 = m71466e();
            e2.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            if (b == null || !b.mo71397a(this, (CoordinatorLayout) view, e)) {
                e.set(e2);
            } else if (!e2.contains(e)) {
                throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + e.toShortString() + " | Bounds:" + e2.toShortString());
            }
            m71501a(e2);
            if (e.isEmpty()) {
                m71501a(e);
                return;
            }
            int absoluteGravity = GravityCompat.getAbsoluteGravity(eVar.f1282h, i);
            if ((absoluteGravity & 48) != 48 || (i3 = (e.top - eVar.topMargin) - eVar.f1284j) >= rect.top) {
                z = false;
            } else {
                m71463e(view, rect.top - i3);
                z = true;
            }
            if ((absoluteGravity & 80) == 80 && (height = ((getHeight() - e.bottom) - eVar.bottomMargin) + eVar.f1284j) < rect.bottom) {
                m71463e(view, height - rect.bottom);
                z = true;
            }
            if (!z) {
                m71463e(view, 0);
            }
            if ((absoluteGravity & 3) != 3 || (i2 = (e.left - eVar.leftMargin) - eVar.f1283i) >= rect.left) {
                z2 = false;
            } else {
                m71467d(view, rect.left - i2);
                z2 = true;
            }
            if ((absoluteGravity & 5) == 5 && (width = ((getWidth() - e.right) - eVar.rightMargin) + eVar.f1283i) < rect.right) {
                m71467d(view, width - rect.right);
                z2 = true;
            }
            if (!z2) {
                m71467d(view, 0);
            }
            m71501a(e);
        }
    }

    /* renamed from: d */
    private void m71467d(View view, int i) {
        C0393e eVar = (C0393e) view.getLayoutParams();
        if (eVar.f1283i != i) {
            ViewCompat.offsetLeftAndRight(view, i - eVar.f1283i);
            eVar.f1283i = i;
        }
    }

    /* renamed from: e */
    private void m71463e(View view, int i) {
        C0393e eVar = (C0393e) view.getLayoutParams();
        if (eVar.f1284j != i) {
            ViewCompat.offsetTopAndBottom(view, i - eVar.f1284j);
            eVar.f1284j = i;
        }
    }

    /* renamed from: b */
    public void m71479b(@AbstractC0208af View view) {
        List incomingEdges = this.f1259n.getIncomingEdges(view);
        if (!(incomingEdges == null || incomingEdges.isEmpty())) {
            for (int i = 0; i < incomingEdges.size(); i++) {
                View view2 = (View) incomingEdges.get(i);
                Behavior b = ((C0393e) view2.getLayoutParams()).m71427b();
                if (b != null) {
                    b.mo42039b(this, (CoordinatorLayout) view2, view);
                }
            }
        }
    }

    @AbstractC0208af
    /* renamed from: c */
    public List<View> m71473c(@AbstractC0208af View view) {
        List<View> outgoingEdges = this.f1259n.getOutgoingEdges(view);
        this.f1261p.clear();
        if (outgoingEdges != null) {
            this.f1261p.addAll(outgoingEdges);
        }
        return this.f1261p;
    }

    @AbstractC0208af
    /* renamed from: d */
    public List<View> m71468d(@AbstractC0208af View view) {
        List incomingEdges = this.f1259n.getIncomingEdges(view);
        this.f1261p.clear();
        if (incomingEdges != null) {
            this.f1261p.addAll(incomingEdges);
        }
        return this.f1261p;
    }

    @AbstractC0225au
    final List<View> getDependencySortedChildren() {
        m71462f();
        return Collections.unmodifiableList(this.f1258m);
    }

    /* renamed from: a */
    void m71505a() {
        int childCount = getChildCount();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= childCount) {
                break;
            } else if (m71464e(getChildAt(i))) {
                z = true;
                break;
            } else {
                i++;
            }
        }
        if (z == this.f1270y) {
            return;
        }
        if (z) {
            m71482b();
        } else {
            m71475c();
        }
    }

    /* renamed from: e */
    private boolean m71464e(View view) {
        return this.f1259n.hasOutgoingEdges(view);
    }

    /* renamed from: b */
    void m71482b() {
        if (this.f1265t) {
            if (this.f1269x == null) {
                this.f1269x = new ViewTreeObserver$OnPreDrawListenerC0394f();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f1269x);
        }
        this.f1270y = true;
    }

    /* renamed from: c */
    void m71475c() {
        if (this.f1265t && this.f1269x != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f1269x);
        }
        this.f1270y = false;
    }

    /* renamed from: b */
    void m71478b(View view, int i) {
        Behavior b;
        C0393e eVar = (C0393e) view.getLayoutParams();
        if (eVar.f1285k != null) {
            Rect e = m71466e();
            Rect e2 = m71466e();
            Rect e3 = m71466e();
            m71490a(eVar.f1285k, e);
            boolean z = false;
            m71486a(view, false, e2);
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            m71491a(view, i, e, e3, eVar, measuredWidth, measuredHeight);
            if (!(e3.left == e2.left && e3.top == e2.top)) {
                z = true;
            }
            m71500a(eVar, e3, measuredWidth, measuredHeight);
            int i2 = e3.left - e2.left;
            int i3 = e3.top - e2.top;
            if (i2 != 0) {
                ViewCompat.offsetLeftAndRight(view, i2);
            }
            if (i3 != 0) {
                ViewCompat.offsetTopAndBottom(view, i3);
            }
            if (z && (b = eVar.m71427b()) != null) {
                b.mo42039b(this, (CoordinatorLayout) view, eVar.f1285k);
            }
            m71501a(e);
            m71501a(e2);
            m71501a(e3);
        }
    }

    /* renamed from: a */
    public boolean m71494a(@AbstractC0208af View view, int i, int i2) {
        Rect e = m71466e();
        m71490a(view, e);
        try {
            return e.contains(i, i2);
        } finally {
            m71501a(e);
        }
    }

    /* renamed from: a */
    public boolean m71488a(@AbstractC0208af View view, @AbstractC0208af View view2) {
        boolean z = false;
        if (view.getVisibility() != 0 || view2.getVisibility() != 0) {
            return false;
        }
        Rect e = m71466e();
        m71486a(view, view.getParent() != this, e);
        Rect e2 = m71466e();
        m71486a(view2, view2.getParent() != this, e2);
        try {
            if (e.left <= e2.right && e.top <= e2.bottom && e.right >= e2.left) {
                if (e.bottom >= e2.top) {
                    z = true;
                }
            }
            return z;
        } finally {
            m71501a(e);
            m71501a(e2);
        }
    }

    /* renamed from: a */
    public C0393e generateLayoutParams(AttributeSet attributeSet) {
        return new C0393e(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public C0393e generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof C0393e) {
            return new C0393e((C0393e) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new C0393e((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new C0393e(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public C0393e generateDefaultLayoutParams() {
        return new C0393e(-2, -2);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C0393e) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p019v4.view.NestedScrollingParent
    public boolean onStartNestedScroll(View view, View view2, int i) {
        return onStartNestedScroll(view, view2, i, 0);
    }

    @Override // android.support.p019v4.view.NestedScrollingParent2
    public boolean onStartNestedScroll(View view, View view2, int i, int i2) {
        int childCount = getChildCount();
        boolean z = false;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                C0393e eVar = (C0393e) childAt.getLayoutParams();
                Behavior b = eVar.m71427b();
                if (b != null) {
                    boolean a = b.mo35610a(this, (CoordinatorLayout) childAt, view, view2, i, i2);
                    z |= a;
                    eVar.m71435a(i2, a);
                } else {
                    eVar.m71435a(i2, false);
                }
            }
        }
        return z;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p019v4.view.NestedScrollingParent
    public void onNestedScrollAccepted(View view, View view2, int i) {
        onNestedScrollAccepted(view, view2, i, 0);
    }

    @Override // android.support.p019v4.view.NestedScrollingParent2
    public void onNestedScrollAccepted(View view, View view2, int i, int i2) {
        Behavior b;
        this.f1256D.onNestedScrollAccepted(view, view2, i, i2);
        this.f1268w = view2;
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            C0393e eVar = (C0393e) childAt.getLayoutParams();
            if (eVar.m71422c(i2) && (b = eVar.m71427b()) != null) {
                b.m71450b(this, childAt, view, view2, i, i2);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p019v4.view.NestedScrollingParent
    public void onStopNestedScroll(View view) {
        onStopNestedScroll(view, 0);
    }

    @Override // android.support.p019v4.view.NestedScrollingParent2
    public void onStopNestedScroll(View view, int i) {
        this.f1256D.onStopNestedScroll(view, i);
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            C0393e eVar = (C0393e) childAt.getLayoutParams();
            if (eVar.m71422c(i)) {
                Behavior b = eVar.m71427b();
                if (b != null) {
                    b.mo35612a(this, (CoordinatorLayout) childAt, view, i);
                }
                eVar.m71426b(i);
                eVar.m71417h();
            }
        }
        this.f1268w = null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p019v4.view.NestedScrollingParent
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        onNestedScroll(view, i, i2, i3, i4, 0);
    }

    @Override // android.support.p019v4.view.NestedScrollingParent2
    public void onNestedScroll(View view, int i, int i2, int i3, int i4, int i5) {
        Behavior b;
        int childCount = getChildCount();
        boolean z = false;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                C0393e eVar = (C0393e) childAt.getLayoutParams();
                if (eVar.m71422c(i5) && (b = eVar.m71427b()) != null) {
                    b.mo42041a(this, childAt, view, i, i2, i3, i4, i5);
                    z = true;
                }
            }
        }
        if (z) {
            m71504a(1);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p019v4.view.NestedScrollingParent
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        onNestedPreScroll(view, i, i2, iArr, 0);
    }

    @Override // android.support.p019v4.view.NestedScrollingParent2
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr, int i3) {
        Behavior b;
        int i4;
        int i5;
        int childCount = getChildCount();
        boolean z = false;
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                C0393e eVar = (C0393e) childAt.getLayoutParams();
                if (eVar.m71422c(i3) && (b = eVar.m71427b()) != null) {
                    int[] iArr2 = this.f1262q;
                    iArr2[1] = 0;
                    iArr2[0] = 0;
                    b.mo35611a(this, (CoordinatorLayout) childAt, view, i, i2, iArr2, i3);
                    if (i > 0) {
                        i4 = Math.max(i6, this.f1262q[0]);
                    } else {
                        i4 = Math.min(i6, this.f1262q[0]);
                    }
                    if (i2 > 0) {
                        i5 = Math.max(i7, this.f1262q[1]);
                    } else {
                        i5 = Math.min(i7, this.f1262q[1]);
                    }
                    i6 = i4;
                    i7 = i5;
                    z = true;
                }
            }
        }
        iArr[0] = i6;
        iArr[1] = i7;
        if (z) {
            m71504a(1);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p019v4.view.NestedScrollingParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        Behavior b;
        int childCount = getChildCount();
        boolean z2 = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() != 8) {
                C0393e eVar = (C0393e) childAt.getLayoutParams();
                if (eVar.m71422c(0) && (b = eVar.m71427b()) != null) {
                    z2 |= b.m71457a(this, (CoordinatorLayout) childAt, view, f, f2, z);
                }
            }
        }
        if (z2) {
            m71504a(1);
        }
        return z2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p019v4.view.NestedScrollingParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        Behavior b;
        int childCount = getChildCount();
        boolean z = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() != 8) {
                C0393e eVar = (C0393e) childAt.getLayoutParams();
                if (eVar.m71422c(0) && (b = eVar.m71427b()) != null) {
                    z |= b.mo35613a(this, (CoordinatorLayout) childAt, view, f, f2);
                }
            }
        }
        return z;
    }

    @Override // android.view.ViewGroup, android.support.p019v4.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return this.f1256D.getNestedScrollAxes();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: android.support.design.widget.CoordinatorLayout$f */
    /* loaded from: classes3.dex */
    public class ViewTreeObserver$OnPreDrawListenerC0394f implements ViewTreeObserver.OnPreDrawListener {
        ViewTreeObserver$OnPreDrawListenerC0394f() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            CoordinatorLayout.this.m71504a(0);
            return true;
        }
    }

    /* renamed from: android.support.design.widget.CoordinatorLayout$g */
    /* loaded from: classes3.dex */
    static class C0395g implements Comparator<View> {
        C0395g() {
        }

        /* renamed from: a */
        public int compare(View view, View view2) {
            float z = ViewCompat.getZ(view);
            float z2 = ViewCompat.getZ(view2);
            if (z > z2) {
                return -1;
            }
            return z < z2 ? 1 : 0;
        }
    }

    /* loaded from: classes3.dex */
    public static abstract class Behavior<V extends View> {
        @AbstractC0208af
        /* renamed from: a */
        public WindowInsetsCompat m71458a(@AbstractC0208af CoordinatorLayout coordinatorLayout, @AbstractC0208af V v, @AbstractC0208af WindowInsetsCompat windowInsetsCompat) {
            return windowInsetsCompat;
        }

        /* renamed from: a */
        public void mo71403a(@AbstractC0208af C0393e eVar) {
        }

        /* renamed from: a */
        public void mo71459a(@AbstractC0208af CoordinatorLayout coordinatorLayout, @AbstractC0208af V v, @AbstractC0208af Parcelable parcelable) {
        }

        @Deprecated
        /* renamed from: a */
        public void m71456a(@AbstractC0208af CoordinatorLayout coordinatorLayout, @AbstractC0208af V v, @AbstractC0208af View view, int i, int i2, int i3, int i4) {
        }

        @Deprecated
        /* renamed from: a */
        public void mo71455a(@AbstractC0208af CoordinatorLayout coordinatorLayout, @AbstractC0208af V v, @AbstractC0208af View view, int i, int i2, @AbstractC0208af int[] iArr) {
        }

        /* renamed from: a */
        public boolean mo35614a(@AbstractC0208af CoordinatorLayout coordinatorLayout, @AbstractC0208af V v, int i) {
            return false;
        }

        /* renamed from: a */
        public boolean mo42043a(@AbstractC0208af CoordinatorLayout coordinatorLayout, @AbstractC0208af V v, int i, int i2, int i3, int i4) {
            return false;
        }

        /* renamed from: a */
        public boolean mo71397a(@AbstractC0208af CoordinatorLayout coordinatorLayout, @AbstractC0208af V v, @AbstractC0208af Rect rect) {
            return false;
        }

        /* renamed from: a */
        public boolean mo71460a(@AbstractC0208af CoordinatorLayout coordinatorLayout, @AbstractC0208af V v, @AbstractC0208af Rect rect, boolean z) {
            return false;
        }

        /* renamed from: a */
        public boolean mo71342a(@AbstractC0208af CoordinatorLayout coordinatorLayout, @AbstractC0208af V v, @AbstractC0208af MotionEvent motionEvent) {
            return false;
        }

        /* renamed from: a */
        public boolean mo42042a(@AbstractC0208af CoordinatorLayout coordinatorLayout, @AbstractC0208af V v, @AbstractC0208af View view) {
            return false;
        }

        /* renamed from: a */
        public boolean mo35613a(@AbstractC0208af CoordinatorLayout coordinatorLayout, @AbstractC0208af V v, @AbstractC0208af View view, float f, float f2) {
            return false;
        }

        /* renamed from: a */
        public boolean m71457a(@AbstractC0208af CoordinatorLayout coordinatorLayout, @AbstractC0208af V v, @AbstractC0208af View view, float f, float f2, boolean z) {
            return false;
        }

        @Deprecated
        /* renamed from: a */
        public boolean mo71454a(@AbstractC0208af CoordinatorLayout coordinatorLayout, @AbstractC0208af V v, @AbstractC0208af View view, @AbstractC0208af View view2, int i) {
            return false;
        }

        @Deprecated
        /* renamed from: b */
        public void m71451b(@AbstractC0208af CoordinatorLayout coordinatorLayout, @AbstractC0208af V v, @AbstractC0208af View view, @AbstractC0208af View view2, int i) {
        }

        /* renamed from: b */
        public boolean mo42040b(@AbstractC0208af CoordinatorLayout coordinatorLayout, @AbstractC0208af V v, @AbstractC0208af MotionEvent motionEvent) {
            return false;
        }

        /* renamed from: b */
        public boolean mo42039b(@AbstractC0208af CoordinatorLayout coordinatorLayout, @AbstractC0208af V v, @AbstractC0208af View view) {
            return false;
        }

        @AbstractC0237k
        /* renamed from: c */
        public int m71449c(@AbstractC0208af CoordinatorLayout coordinatorLayout, @AbstractC0208af V v) {
            return -16777216;
        }

        @Deprecated
        /* renamed from: c */
        public void mo71448c(@AbstractC0208af CoordinatorLayout coordinatorLayout, @AbstractC0208af V v, @AbstractC0208af View view) {
        }

        @AbstractC0243q(m72211a = 0.0d, m72210b = ConstantUtils.COMPONENTS_HEIGHT_PROPORTION)
        /* renamed from: d */
        public float m71447d(@AbstractC0208af CoordinatorLayout coordinatorLayout, @AbstractC0208af V v) {
            return 0.0f;
        }

        /* renamed from: d */
        public void m71446d(@AbstractC0208af CoordinatorLayout coordinatorLayout, @AbstractC0208af V v, @AbstractC0208af View view) {
        }

        /* renamed from: f */
        public void m71443f() {
        }

        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
        }

        /* renamed from: e */
        public boolean m71444e(@AbstractC0208af CoordinatorLayout coordinatorLayout, @AbstractC0208af V v) {
            return m71447d(coordinatorLayout, v) > 0.0f;
        }

        /* renamed from: a */
        public static void m71453a(@AbstractC0208af View view, @AbstractC0209ag Object obj) {
            ((C0393e) view.getLayoutParams()).f1288n = obj;
        }

        @AbstractC0209ag
        /* renamed from: d */
        public static Object m71445d(@AbstractC0208af View view) {
            return ((C0393e) view.getLayoutParams()).f1288n;
        }

        /* renamed from: a */
        public boolean mo35610a(@AbstractC0208af CoordinatorLayout coordinatorLayout, @AbstractC0208af V v, @AbstractC0208af View view, @AbstractC0208af View view2, int i, int i2) {
            if (i2 == 0) {
                return mo71454a(coordinatorLayout, (CoordinatorLayout) v, view, view2, i);
            }
            return false;
        }

        /* renamed from: b */
        public void m71450b(@AbstractC0208af CoordinatorLayout coordinatorLayout, @AbstractC0208af V v, @AbstractC0208af View view, @AbstractC0208af View view2, int i, int i2) {
            if (i2 == 0) {
                m71451b(coordinatorLayout, v, view, view2, i);
            }
        }

        /* renamed from: a */
        public void mo35612a(@AbstractC0208af CoordinatorLayout coordinatorLayout, @AbstractC0208af V v, @AbstractC0208af View view, int i) {
            if (i == 0) {
                mo71448c(coordinatorLayout, v, view);
            }
        }

        /* renamed from: a */
        public void mo42041a(@AbstractC0208af CoordinatorLayout coordinatorLayout, @AbstractC0208af V v, @AbstractC0208af View view, int i, int i2, int i3, int i4, int i5) {
            if (i5 == 0) {
                m71456a(coordinatorLayout, (CoordinatorLayout) v, view, i, i2, i3, i4);
            }
        }

        /* renamed from: a */
        public void mo35611a(@AbstractC0208af CoordinatorLayout coordinatorLayout, @AbstractC0208af V v, @AbstractC0208af View view, int i, int i2, @AbstractC0208af int[] iArr, int i3) {
            if (i3 == 0) {
                mo71455a(coordinatorLayout, (CoordinatorLayout) v, view, i, i2, iArr);
            }
        }

        @AbstractC0209ag
        /* renamed from: b */
        public Parcelable mo71452b(@AbstractC0208af CoordinatorLayout coordinatorLayout, @AbstractC0208af V v) {
            return View.BaseSavedState.EMPTY_STATE;
        }
    }

    /* renamed from: android.support.design.widget.CoordinatorLayout$e */
    /* loaded from: classes3.dex */
    public static class C0393e extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        Behavior f1275a;

        /* renamed from: b */
        boolean f1276b;

        /* renamed from: c */
        public int f1277c;

        /* renamed from: d */
        public int f1278d;

        /* renamed from: e */
        public int f1279e;

        /* renamed from: f */
        int f1280f;

        /* renamed from: g */
        public int f1281g;

        /* renamed from: h */
        public int f1282h;

        /* renamed from: i */
        int f1283i;

        /* renamed from: j */
        int f1284j;

        /* renamed from: k */
        View f1285k;

        /* renamed from: l */
        View f1286l;

        /* renamed from: m */
        final Rect f1287m;

        /* renamed from: n */
        Object f1288n;

        /* renamed from: o */
        private boolean f1289o;

        /* renamed from: p */
        private boolean f1290p;

        /* renamed from: q */
        private boolean f1291q;

        /* renamed from: r */
        private boolean f1292r;

        public C0393e(int i, int i2) {
            super(i, i2);
            this.f1276b = false;
            this.f1277c = 0;
            this.f1278d = 0;
            this.f1279e = -1;
            this.f1280f = -1;
            this.f1281g = 0;
            this.f1282h = 0;
            this.f1287m = new Rect();
        }

        C0393e(@AbstractC0208af Context context, @AbstractC0209ag AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1276b = false;
            this.f1277c = 0;
            this.f1278d = 0;
            this.f1279e = -1;
            this.f1280f = -1;
            this.f1281g = 0;
            this.f1282h = 0;
            this.f1287m = new Rect();
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0301R.styleable.CoordinatorLayout_Layout);
            this.f1277c = obtainStyledAttributes.getInteger(C0301R.styleable.CoordinatorLayout_Layout_android_layout_gravity, 0);
            this.f1280f = obtainStyledAttributes.getResourceId(C0301R.styleable.CoordinatorLayout_Layout_layout_anchor, -1);
            this.f1278d = obtainStyledAttributes.getInteger(C0301R.styleable.CoordinatorLayout_Layout_layout_anchorGravity, 0);
            this.f1279e = obtainStyledAttributes.getInteger(C0301R.styleable.CoordinatorLayout_Layout_layout_keyline, -1);
            this.f1281g = obtainStyledAttributes.getInt(C0301R.styleable.CoordinatorLayout_Layout_layout_insetEdge, 0);
            this.f1282h = obtainStyledAttributes.getInt(C0301R.styleable.CoordinatorLayout_Layout_layout_dodgeInsetEdges, 0);
            this.f1276b = obtainStyledAttributes.hasValue(C0301R.styleable.CoordinatorLayout_Layout_layout_behavior);
            if (this.f1276b) {
                this.f1275a = CoordinatorLayout.m71502a(context, attributeSet, obtainStyledAttributes.getString(C0301R.styleable.CoordinatorLayout_Layout_layout_behavior));
            }
            obtainStyledAttributes.recycle();
            Behavior behavior = this.f1275a;
            if (behavior != null) {
                behavior.mo71403a(this);
            }
        }

        public C0393e(C0393e eVar) {
            super((ViewGroup.MarginLayoutParams) eVar);
            this.f1276b = false;
            this.f1277c = 0;
            this.f1278d = 0;
            this.f1279e = -1;
            this.f1280f = -1;
            this.f1281g = 0;
            this.f1282h = 0;
            this.f1287m = new Rect();
        }

        public C0393e(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f1276b = false;
            this.f1277c = 0;
            this.f1278d = 0;
            this.f1279e = -1;
            this.f1280f = -1;
            this.f1281g = 0;
            this.f1282h = 0;
            this.f1287m = new Rect();
        }

        public C0393e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1276b = false;
            this.f1277c = 0;
            this.f1278d = 0;
            this.f1279e = -1;
            this.f1280f = -1;
            this.f1281g = 0;
            this.f1282h = 0;
            this.f1287m = new Rect();
        }

        @AbstractC0248v
        /* renamed from: a */
        public int m71437a() {
            return this.f1280f;
        }

        /* renamed from: a */
        public void m71436a(@AbstractC0248v int i) {
            m71416i();
            this.f1280f = i;
        }

        @AbstractC0209ag
        /* renamed from: b */
        public Behavior m71427b() {
            return this.f1275a;
        }

        /* renamed from: a */
        public void m71433a(@AbstractC0209ag Behavior behavior) {
            Behavior behavior2 = this.f1275a;
            if (behavior2 != behavior) {
                if (behavior2 != null) {
                    behavior2.m71443f();
                }
                this.f1275a = behavior;
                this.f1288n = null;
                this.f1276b = true;
                if (behavior != null) {
                    behavior.mo71403a(this);
                }
            }
        }

        /* renamed from: a */
        void m71434a(Rect rect) {
            this.f1287m.set(rect);
        }

        /* renamed from: c */
        Rect m71423c() {
            return this.f1287m;
        }

        /* renamed from: d */
        boolean m71421d() {
            return this.f1285k == null && this.f1280f != -1;
        }

        /* renamed from: e */
        boolean m71420e() {
            if (this.f1275a == null) {
                this.f1289o = false;
            }
            return this.f1289o;
        }

        /* renamed from: a */
        boolean m71432a(CoordinatorLayout coordinatorLayout, View view) {
            boolean z = this.f1289o;
            if (z) {
                return true;
            }
            Behavior behavior = this.f1275a;
            boolean e = (behavior != null ? behavior.m71444e(coordinatorLayout, view) : false) | z;
            this.f1289o = e;
            return e;
        }

        /* renamed from: f */
        void m71419f() {
            this.f1289o = false;
        }

        /* renamed from: b */
        void m71426b(int i) {
            m71435a(i, false);
        }

        /* renamed from: a */
        void m71435a(int i, boolean z) {
            if (i == 0) {
                this.f1290p = z;
            } else if (i == 1) {
                this.f1291q = z;
            }
        }

        /* renamed from: c */
        boolean m71422c(int i) {
            if (i == 0) {
                return this.f1290p;
            }
            if (i != 1) {
                return false;
            }
            return this.f1291q;
        }

        /* renamed from: g */
        boolean m71418g() {
            return this.f1292r;
        }

        /* renamed from: a */
        void m71428a(boolean z) {
            this.f1292r = z;
        }

        /* renamed from: h */
        void m71417h() {
            this.f1292r = false;
        }

        /* renamed from: a */
        boolean m71431a(CoordinatorLayout coordinatorLayout, View view, View view2) {
            Behavior behavior;
            return view2 == this.f1286l || m71430a(view2, ViewCompat.getLayoutDirection(coordinatorLayout)) || ((behavior = this.f1275a) != null && behavior.mo42042a(coordinatorLayout, (CoordinatorLayout) view, view2));
        }

        /* renamed from: i */
        void m71416i() {
            this.f1286l = null;
            this.f1285k = null;
        }

        /* renamed from: b */
        View m71425b(CoordinatorLayout coordinatorLayout, View view) {
            if (this.f1280f == -1) {
                this.f1286l = null;
                this.f1285k = null;
                return null;
            }
            if (this.f1285k == null || !m71424b(view, coordinatorLayout)) {
                m71429a(view, coordinatorLayout);
            }
            return this.f1285k;
        }

        /* renamed from: a */
        private void m71429a(View view, CoordinatorLayout coordinatorLayout) {
            this.f1285k = coordinatorLayout.findViewById(this.f1280f);
            View view2 = this.f1285k;
            if (view2 != null) {
                if (view2 != coordinatorLayout) {
                    for (ViewParent parent = view2.getParent(); parent != coordinatorLayout && parent != null; parent = parent.getParent()) {
                        if (parent != view) {
                            if (parent instanceof View) {
                                view2 = (View) parent;
                            }
                        } else if (coordinatorLayout.isInEditMode()) {
                            this.f1286l = null;
                            this.f1285k = null;
                            return;
                        } else {
                            throw new IllegalStateException("Anchor must not be a descendant of the anchored view");
                        }
                    }
                    this.f1286l = view2;
                } else if (coordinatorLayout.isInEditMode()) {
                    this.f1286l = null;
                    this.f1285k = null;
                } else {
                    throw new IllegalStateException("View can not be anchored to the the parent CoordinatorLayout");
                }
            } else if (coordinatorLayout.isInEditMode()) {
                this.f1286l = null;
                this.f1285k = null;
            } else {
                throw new IllegalStateException("Could not find CoordinatorLayout descendant view with id " + coordinatorLayout.getResources().getResourceName(this.f1280f) + " to anchor view " + view);
            }
        }

        /* renamed from: b */
        private boolean m71424b(View view, CoordinatorLayout coordinatorLayout) {
            if (this.f1285k.getId() != this.f1280f) {
                return false;
            }
            View view2 = this.f1285k;
            for (ViewParent parent = view2.getParent(); parent != coordinatorLayout; parent = parent.getParent()) {
                if (parent == null || parent == view) {
                    this.f1286l = null;
                    this.f1285k = null;
                    return false;
                }
                if (parent instanceof View) {
                    view2 = (View) parent;
                }
            }
            this.f1286l = view2;
            return true;
        }

        /* renamed from: a */
        private boolean m71430a(View view, int i) {
            int absoluteGravity = GravityCompat.getAbsoluteGravity(((C0393e) view.getLayoutParams()).f1281g, i);
            return absoluteGravity != 0 && (GravityCompat.getAbsoluteGravity(this.f1282h, i) & absoluteGravity) == absoluteGravity;
        }
    }

    /* renamed from: android.support.design.widget.CoordinatorLayout$d */
    /* loaded from: classes3.dex */
    private class ViewGroup$OnHierarchyChangeListenerC0392d implements ViewGroup.OnHierarchyChangeListener {
        ViewGroup$OnHierarchyChangeListenerC0392d() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            if (CoordinatorLayout.this.f1257i != null) {
                CoordinatorLayout.this.f1257i.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            CoordinatorLayout.this.m71504a(2);
            if (CoordinatorLayout.this.f1257i != null) {
                CoordinatorLayout.this.f1257i.onChildViewRemoved(view, view2);
            }
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        SparseArray<Parcelable> sparseArray = savedState.f1273a;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int id = childAt.getId();
            Behavior b = m71496a(childAt).m71427b();
            if (!(id == -1 || b == null || (parcelable2 = sparseArray.get(id)) == null)) {
                b.mo71459a(this, (CoordinatorLayout) childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Parcelable b;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int id = childAt.getId();
            Behavior b2 = ((C0393e) childAt.getLayoutParams()).m71427b();
            if (!(id == -1 || b2 == null || (b = b2.mo71452b(this, childAt)) == null)) {
                sparseArray.append(id, b);
            }
        }
        savedState.f1273a = sparseArray;
        return savedState;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        Behavior b = ((C0393e) view.getLayoutParams()).m71427b();
        if (b == null || !b.mo71460a(this, (CoordinatorLayout) view, rect, z)) {
            return super.requestChildRectangleOnScreen(view, rect, z);
        }
        return true;
    }

    /* renamed from: g */
    private void m71461g() {
        if (Build.VERSION.SDK_INT >= 21) {
            if (ViewCompat.getFitsSystemWindows(this)) {
                if (this.f1255C == null) {
                    this.f1255C = new OnApplyWindowInsetsListener() { // from class: android.support.design.widget.CoordinatorLayout.1
                        @Override // android.support.p019v4.view.OnApplyWindowInsetsListener
                        public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                            return CoordinatorLayout.this.m71499a(windowInsetsCompat);
                        }
                    };
                }
                ViewCompat.setOnApplyWindowInsetsListener(this, this.f1255C);
                setSystemUiVisibility(C10678bc.f36266a);
                return;
            }
            ViewCompat.setOnApplyWindowInsetsListener(this, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes3.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: android.support.design.widget.CoordinatorLayout.SavedState.1
            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            /* renamed from: a */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };

        /* renamed from: a */
        SparseArray<Parcelable> f1273a;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            int readInt = parcel.readInt();
            int[] iArr = new int[readInt];
            parcel.readIntArray(iArr);
            Parcelable[] readParcelableArray = parcel.readParcelableArray(classLoader);
            this.f1273a = new SparseArray<>(readInt);
            for (int i = 0; i < readInt; i++) {
                this.f1273a.append(iArr[i], readParcelableArray[i]);
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.support.p019v4.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            SparseArray<Parcelable> sparseArray = this.f1273a;
            int size = sparseArray != null ? sparseArray.size() : 0;
            parcel.writeInt(size);
            int[] iArr = new int[size];
            Parcelable[] parcelableArr = new Parcelable[size];
            for (int i2 = 0; i2 < size; i2++) {
                iArr[i2] = this.f1273a.keyAt(i2);
                parcelableArr[i2] = this.f1273a.valueAt(i2);
            }
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i);
        }
    }
}
