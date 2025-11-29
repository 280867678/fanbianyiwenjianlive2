package androidx.coordinatorlayout.widget;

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
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.coordinatorlayout.C0316R;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.p029h.C0414h;
import androidx.core.p029h.ObjectsCompat;
import androidx.core.view.GravityCompat;
import androidx.core.view.NestedScrollingParent2;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.customview.view.AbsSavedState;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class CoordinatorLayout extends ViewGroup implements NestedScrollingParent2 {

    /* renamed from: a */
    static final String f2670a = "CoordinatorLayout";

    /* renamed from: b */
    static final String f2671b;

    /* renamed from: c */
    static final Class<?>[] f2672c;

    /* renamed from: d */
    static final ThreadLocal<Map<String, Constructor<Behavior>>> f2673d;

    /* renamed from: e */
    static final int f2674e = 0;

    /* renamed from: f */
    static final int f2675f = 1;

    /* renamed from: g */
    static final int f2676g = 2;

    /* renamed from: h */
    static final Comparator<View> f2677h;

    /* renamed from: j */
    private static final int f2678j = 0;

    /* renamed from: k */
    private static final int f2679k = 1;

    /* renamed from: l */
    private static final C0414h.AbstractC0415a<Rect> f2680l;

    /* renamed from: A */
    private boolean f2681A;

    /* renamed from: B */
    private Drawable f2682B;

    /* renamed from: C */
    private OnApplyWindowInsetsListener f2683C;

    /* renamed from: D */
    private final NestedScrollingParentHelper f2684D;

    /* renamed from: i */
    ViewGroup.OnHierarchyChangeListener f2685i;

    /* renamed from: m */
    private final List<View> f2686m;

    /* renamed from: n */
    private final DirectedAcyclicGraph<View> f2687n;

    /* renamed from: o */
    private final List<View> f2688o;

    /* renamed from: p */
    private final List<View> f2689p;

    /* renamed from: q */
    private final int[] f2690q;

    /* renamed from: r */
    private Paint f2691r;

    /* renamed from: s */
    private boolean f2692s;

    /* renamed from: t */
    private boolean f2693t;

    /* renamed from: u */
    private int[] f2694u;

    /* renamed from: v */
    private View f2695v;

    /* renamed from: w */
    private View f2696w;

    /* renamed from: x */
    private ViewTreeObserver$OnPreDrawListenerC0325d f2697x;

    /* renamed from: y */
    private boolean f2698y;

    /* renamed from: z */
    private WindowInsetsCompat f2699z;

    @Retention(RetentionPolicy.RUNTIME)
    @Deprecated
    /* loaded from: classes.dex */
    public @interface DefaultBehavior {
        Class<? extends Behavior> value();
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes.dex */
    public @interface DispatchChangeEvent {
    }

    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$a */
    /* loaded from: classes.dex */
    public interface AbstractC0322a {
        @NonNull
        Behavior getBehavior();
    }

    /* renamed from: a */
    private static int m36603a(int i, int i2, int i3) {
        return i < i2 ? i2 : i > i3 ? i3 : i;
    }

    /* renamed from: c */
    private static int m36576c(int i) {
        if ((i & 7) == 0) {
            i |= GravityCompat.f4069b;
        }
        return (i & 112) == 0 ? i | 48 : i;
    }

    /* renamed from: d */
    private static int m36571d(int i) {
        if (i == 0) {
            return 8388661;
        }
        return i;
    }

    /* renamed from: e */
    private static int m36567e(int i) {
        if (i == 0) {
            return 17;
        }
        return i;
    }

    static {
        Package r0 = CoordinatorLayout.class.getPackage();
        f2671b = r0 != null ? r0.getName() : null;
        if (Build.VERSION.SDK_INT >= 21) {
            f2677h = new C0326e();
        } else {
            f2677h = null;
        }
        f2672c = new Class[]{Context.class, AttributeSet.class};
        f2673d = new ThreadLocal<>();
        f2680l = new C0414h.C0417c(12);
    }

    @NonNull
    /* renamed from: e */
    private static Rect m36568e() {
        Rect a = f2680l.mo24236a();
        return a == null ? new Rect() : a;
    }

    /* renamed from: a */
    private static void m36601a(@NonNull Rect rect) {
        rect.setEmpty();
        f2680l.mo24235a(rect);
    }

    public CoordinatorLayout(@NonNull Context context) {
        this(context, null);
    }

    public CoordinatorLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, C0316R.attr.coordinatorLayoutStyle);
    }

    public CoordinatorLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i) {
        super(context, attributeSet, i);
        TypedArray typedArray;
        this.f2686m = new ArrayList();
        this.f2687n = new DirectedAcyclicGraph<>();
        this.f2688o = new ArrayList();
        this.f2689p = new ArrayList();
        this.f2690q = new int[2];
        this.f2684D = new NestedScrollingParentHelper(this);
        if (i == 0) {
            typedArray = context.obtainStyledAttributes(attributeSet, C0316R.styleable.CoordinatorLayout, 0, C0316R.style.Widget_Support_CoordinatorLayout);
        } else {
            typedArray = context.obtainStyledAttributes(attributeSet, C0316R.styleable.CoordinatorLayout, i, 0);
        }
        int resourceId = typedArray.getResourceId(C0316R.styleable.CoordinatorLayout_keylines, 0);
        if (resourceId != 0) {
            Resources resources = context.getResources();
            this.f2694u = resources.getIntArray(resourceId);
            float f = resources.getDisplayMetrics().density;
            int length = this.f2694u.length;
            for (int i2 = 0; i2 < length; i2++) {
                int[] iArr = this.f2694u;
                iArr[i2] = (int) (iArr[i2] * f);
            }
        }
        this.f2682B = typedArray.getDrawable(C0316R.styleable.CoordinatorLayout_statusBarBackground);
        typedArray.recycle();
        m36562g();
        super.setOnHierarchyChangeListener(new ViewGroup$OnHierarchyChangeListenerC0323b());
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f2685i = onHierarchyChangeListener;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m36584a(false);
        if (this.f2698y) {
            if (this.f2697x == null) {
                this.f2697x = new ViewTreeObserver$OnPreDrawListenerC0325d();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f2697x);
        }
        if (this.f2699z == null && ViewCompat.m35329U(this)) {
            ViewCompat.m35330T(this);
        }
        this.f2693t = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m36584a(false);
        if (this.f2698y && this.f2697x != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f2697x);
        }
        View view = this.f2696w;
        if (view != null) {
            onStopNestedScroll(view);
        }
        this.f2693t = false;
    }

    public void setStatusBarBackground(@Nullable Drawable drawable) {
        Drawable drawable2 = this.f2682B;
        if (drawable2 != drawable) {
            Drawable drawable3 = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            if (drawable != null) {
                drawable3 = drawable.mutate();
            }
            this.f2682B = drawable3;
            Drawable drawable4 = this.f2682B;
            if (drawable4 != null) {
                if (drawable4.isStateful()) {
                    this.f2682B.setState(getDrawableState());
                }
                DrawableCompat.m35682b(this.f2682B, ViewCompat.m35191p(this));
                this.f2682B.setVisible(getVisibility() == 0, false);
                this.f2682B.setCallback(this);
            }
            ViewCompat.m35217h(this);
        }
    }

    @Nullable
    public Drawable getStatusBarBackground() {
        return this.f2682B;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f2682B;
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
        return super.verifyDrawable(drawable) || drawable == this.f2682B;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.f2682B;
        if (drawable != null && drawable.isVisible() != z) {
            this.f2682B.setVisible(z, false);
        }
    }

    public void setStatusBarBackgroundResource(@DrawableRes int i) {
        setStatusBarBackground(i != 0 ? ContextCompat.m35941a(getContext(), i) : null);
    }

    public void setStatusBarBackgroundColor(@ColorInt int i) {
        setStatusBarBackground(new ColorDrawable(i));
    }

    /* renamed from: a */
    final WindowInsetsCompat m36586a(WindowInsetsCompat amVar) {
        if (ObjectsCompat.m35571a(this.f2699z, amVar)) {
            return amVar;
        }
        this.f2699z = amVar;
        boolean z = true;
        this.f2681A = amVar != null && amVar.m34785b() > 0;
        if (this.f2681A || getBackground() != null) {
            z = false;
        }
        setWillNotDraw(z);
        WindowInsetsCompat b = m36577b(amVar);
        requestLayout();
        return b;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final WindowInsetsCompat getLastWindowInsets() {
        return this.f2699z;
    }

    /* renamed from: a */
    private void m36584a(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            Behavior b = ((C0324c) childAt.getLayoutParams()).m36538b();
            if (b != null) {
                long uptimeMillis = SystemClock.uptimeMillis();
                MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z) {
                    b.mo14587a(this, (CoordinatorLayout) childAt, obtain);
                } else {
                    b.mo14311b(this, (CoordinatorLayout) childAt, obtain);
                }
                obtain.recycle();
            }
        }
        for (int i2 = 0; i2 < childCount; i2++) {
            ((C0324c) getChildAt(i2).getLayoutParams()).m36530f();
        }
        this.f2695v = null;
        this.f2692s = false;
    }

    /* renamed from: a */
    private void m36585a(List<View> list) {
        list.clear();
        boolean isChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i = childCount - 1; i >= 0; i--) {
            list.add(getChildAt(isChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i) : i));
        }
        Comparator<View> comparator = f2677h;
        if (comparator != null) {
            Collections.sort(list, comparator);
        }
    }

    /* renamed from: a */
    private boolean m36599a(MotionEvent motionEvent, int i) {
        int actionMasked = motionEvent.getActionMasked();
        List<View> list = this.f2688o;
        m36585a(list);
        int size = list.size();
        MotionEvent motionEvent2 = null;
        boolean z = false;
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            View view = list.get(i2);
            C0324c cVar = (C0324c) view.getLayoutParams();
            Behavior b = cVar.m36538b();
            if (!(z || z2) || actionMasked == 0) {
                if (!z && b != null) {
                    switch (i) {
                        case 0:
                            z = b.mo14587a(this, (CoordinatorLayout) view, motionEvent);
                            break;
                        case 1:
                            z = b.mo14311b(this, (CoordinatorLayout) view, motionEvent);
                            break;
                    }
                    if (z) {
                        this.f2695v = view;
                    }
                }
                boolean e = cVar.m36531e();
                boolean a = cVar.m36541a(this, view);
                z2 = a && !e;
                if (a && !z2) {
                    list.clear();
                    return z;
                }
            } else if (b != null) {
                if (motionEvent2 == null) {
                    long uptimeMillis = SystemClock.uptimeMillis();
                    motionEvent2 = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                }
                switch (i) {
                    case 0:
                        b.mo14587a(this, (CoordinatorLayout) view, motionEvent2);
                        continue;
                    case 1:
                        b.mo14311b(this, (CoordinatorLayout) view, motionEvent2);
                        continue;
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
            m36584a(true);
        }
        boolean a = m36599a(motionEvent, 0);
        if (actionMasked == 1 || actionMasked == 3) {
            m36584a(true);
        }
        return a;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004e  */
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
            android.view.View r3 = r0.f2695v
            r4 = 1
            r5 = 0
            if (r3 != 0) goto L_0x0017
            boolean r3 = r0.m36599a(r1, r4)
            if (r3 == 0) goto L_0x0015
            goto L_0x0018
        L_0x0015:
            r6 = 0
            goto L_0x002e
        L_0x0017:
            r3 = 0
        L_0x0018:
            android.view.View r6 = r0.f2695v
            android.view.ViewGroup$LayoutParams r6 = r6.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r6 = (androidx.coordinatorlayout.widget.CoordinatorLayout.C0324c) r6
            androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior r6 = r6.m36538b()
            if (r6 == 0) goto L_0x002d
            android.view.View r7 = r0.f2695v
            boolean r6 = r6.mo14311b(r0, r7, r1)
            goto L_0x002e
        L_0x002d:
            r6 = 0
        L_0x002e:
            android.view.View r7 = r0.f2695v
            r8 = 0
            if (r7 != 0) goto L_0x0039
            boolean r1 = super.onTouchEvent(r18)
            r6 = r6 | r1
            goto L_0x004c
        L_0x0039:
            if (r3 == 0) goto L_0x004c
            long r11 = android.os.SystemClock.uptimeMillis()
            r13 = 3
            r14 = 0
            r15 = 0
            r16 = 0
            r9 = r11
            android.view.MotionEvent r8 = android.view.MotionEvent.obtain(r9, r11, r13, r14, r15, r16)
            super.onTouchEvent(r8)
        L_0x004c:
            if (r8 == 0) goto L_0x0051
            r8.recycle()
        L_0x0051:
            if (r2 == r4) goto L_0x0056
            r1 = 3
            if (r2 != r1) goto L_0x0059
        L_0x0056:
            r0.m36584a(r5)
        L_0x0059:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        if (z && !this.f2692s) {
            m36584a(false);
            this.f2692s = true;
        }
    }

    /* renamed from: b */
    private int m36582b(int i) {
        int[] iArr = this.f2694u;
        if (iArr == null) {
            Log.e(f2670a, "No keylines defined for " + this + " - attempted index lookup " + i);
            return 0;
        } else if (i >= 0 && i < iArr.length) {
            return iArr[i];
        } else {
            Log.e(f2670a, "Keyline index " + i + " out of range for " + this);
            return 0;
        }
    }

    /* renamed from: a */
    static Behavior m36602a(Context context, AttributeSet attributeSet, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith(".")) {
            str = context.getPackageName() + str;
        } else if (str.indexOf(46) < 0 && !TextUtils.isEmpty(f2671b)) {
            str = f2671b + '.' + str;
        }
        try {
            Map<String, Constructor<Behavior>> map = f2673d.get();
            if (map == null) {
                map = new HashMap<>();
                f2673d.set(map);
            }
            Constructor<Behavior> constructor = map.get(str);
            if (constructor == null) {
                constructor = context.getClassLoader().loadClass(str).getConstructor(f2672c);
                constructor.setAccessible(true);
                map.put(str, constructor);
            }
            return (Behavior) constructor.newInstance(context, attributeSet);
        } catch (Exception e) {
            throw new RuntimeException("Could not inflate Behavior subclass " + str, e);
        }
    }

    /* renamed from: a */
    C0324c m36598a(View view) {
        C0324c cVar = (C0324c) view.getLayoutParams();
        if (!cVar.f2704b) {
            if (view instanceof AbstractC0322a) {
                Behavior behavior = ((AbstractC0322a) view).getBehavior();
                if (behavior == null) {
                    Log.e(f2670a, "Attached behavior class is null");
                }
                cVar.m36542a(behavior);
                cVar.f2704b = true;
            } else {
                DefaultBehavior defaultBehavior = null;
                for (Class<?> cls = view.getClass(); cls != null; cls = cls.getSuperclass()) {
                    defaultBehavior = (DefaultBehavior) cls.getAnnotation(DefaultBehavior.class);
                    if (defaultBehavior != null) {
                        break;
                    }
                }
                if (defaultBehavior != null) {
                    try {
                        cVar.m36542a((Behavior) defaultBehavior.value().getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
                    } catch (Exception e) {
                        Log.e(f2670a, "Default behavior class " + defaultBehavior.value().getName() + " could not be instantiated. Did you forget a default constructor?", e);
                    }
                }
                cVar.f2704b = true;
            }
        }
        return cVar;
    }

    /* renamed from: f */
    private void m36564f() {
        this.f2686m.clear();
        this.f2687n.m36525a();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            C0324c a = m36598a(childAt);
            a.m36535b(this, childAt);
            this.f2687n.m36524a((DirectedAcyclicGraph<View>) childAt);
            for (int i2 = 0; i2 < childCount; i2++) {
                if (i2 != i) {
                    View childAt2 = getChildAt(i2);
                    if (a.m36540a(this, childAt, childAt2)) {
                        if (!this.f2687n.m36519b(childAt2)) {
                            this.f2687n.m36524a((DirectedAcyclicGraph<View>) childAt2);
                        }
                        this.f2687n.m36523a(childAt2, childAt);
                    }
                }
            }
        }
        this.f2686m.addAll(this.f2687n.m36520b());
        Collections.reverse(this.f2686m);
    }

    /* renamed from: a */
    void m36593a(View view, Rect rect) {
        ViewGroupUtils.m36511b(this, view, rect);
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
    public void m36596a(View view, int i, int i2, int i3, int i4) {
        measureChildWithMargins(view, i, i2, i3, i4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x011b, code lost:
        if (r0.mo15407a(r30, (androidx.coordinatorlayout.widget.CoordinatorLayout) r20, r11, r21, r23, 0) == false) goto L_0x012a;
     */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x011e  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onMeasure(int r31, int r32) {
        /*
            Method dump skipped, instructions count: 392
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onMeasure(int, int):void");
    }

    /* renamed from: b */
    private WindowInsetsCompat m36577b(WindowInsetsCompat amVar) {
        Behavior b;
        if (amVar.m34780g()) {
            return amVar;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (ViewCompat.m35329U(childAt) && (b = ((C0324c) childAt.getLayoutParams()).m36538b()) != null) {
                amVar = b.m36556a(this, (CoordinatorLayout) childAt, amVar);
                if (amVar.m34780g()) {
                    break;
                }
            }
        }
        return amVar;
    }

    /* renamed from: b */
    public void m36580b(@NonNull View view, int i) {
        C0324c cVar = (C0324c) view.getLayoutParams();
        if (cVar.m36532d()) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        } else if (cVar.f2713k != null) {
            m36590a(view, cVar.f2713k, i);
        } else if (cVar.f2707e >= 0) {
            m36579b(view, cVar.f2707e, i);
        } else {
            m36569d(view, i);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Behavior b;
        int p = ViewCompat.m35191p(this);
        int size = this.f2686m.size();
        for (int i5 = 0; i5 < size; i5++) {
            View view = this.f2686m.get(i5);
            if (view.getVisibility() != 8 && ((b = ((C0324c) view.getLayoutParams()).m36538b()) == null || !b.mo6159a(this, (CoordinatorLayout) view, p))) {
                m36580b(view, p);
            }
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f2681A && this.f2682B != null) {
            WindowInsetsCompat amVar = this.f2699z;
            int b = amVar != null ? amVar.m34785b() : 0;
            if (b > 0) {
                this.f2682B.setBounds(0, 0, getWidth(), b);
                this.f2682B.draw(canvas);
            }
        }
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z) {
        super.setFitsSystemWindows(z);
        m36562g();
    }

    /* renamed from: b */
    void m36578b(View view, Rect rect) {
        ((C0324c) view.getLayoutParams()).m36545a(rect);
    }

    /* renamed from: c */
    void m36573c(View view, Rect rect) {
        rect.set(((C0324c) view.getLayoutParams()).m36534c());
    }

    /* renamed from: a */
    void m36589a(View view, boolean z, Rect rect) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z) {
            m36593a(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    /* renamed from: a */
    private void m36594a(View view, int i, Rect rect, Rect rect2, C0324c cVar, int i2, int i3) {
        int i4;
        int i5;
        int a = GravityCompat.m34702a(m36567e(cVar.f2705c), i);
        int a2 = GravityCompat.m34702a(m36576c(cVar.f2706d), i);
        int i6 = a & 7;
        int i7 = a & 112;
        int i8 = a2 & 7;
        int i9 = a2 & 112;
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
    private void m36587a(C0324c cVar, Rect rect, int i, int i2) {
        int width = getWidth();
        int height = getHeight();
        int max = Math.max(getPaddingLeft() + cVar.leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i) - cVar.rightMargin));
        int max2 = Math.max(getPaddingTop() + cVar.topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i2) - cVar.bottomMargin));
        rect.set(max, max2, i + max, i2 + max2);
    }

    /* renamed from: a */
    void m36595a(View view, int i, Rect rect, Rect rect2) {
        C0324c cVar = (C0324c) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        m36594a(view, i, rect, rect2, cVar, measuredWidth, measuredHeight);
        m36587a(cVar, rect2, measuredWidth, measuredHeight);
    }

    /* renamed from: a */
    private void m36590a(View view, View view2, int i) {
        Rect e = m36568e();
        Rect e2 = m36568e();
        try {
            m36593a(view2, e);
            m36595a(view, i, e, e2);
            view.layout(e2.left, e2.top, e2.right, e2.bottom);
        } finally {
            m36601a(e);
            m36601a(e2);
        }
    }

    /* renamed from: b */
    private void m36579b(View view, int i, int i2) {
        C0324c cVar = (C0324c) view.getLayoutParams();
        int a = GravityCompat.m34702a(m36571d(cVar.f2705c), i2);
        int i3 = a & 7;
        int i4 = a & 112;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (i2 == 1) {
            i = width - i;
        }
        int b = m36582b(i) - measuredWidth;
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
        int max = Math.max(getPaddingLeft() + cVar.leftMargin, Math.min(b, ((width - getPaddingRight()) - measuredWidth) - cVar.rightMargin));
        int max2 = Math.max(getPaddingTop() + cVar.topMargin, Math.min(i5, ((height - getPaddingBottom()) - measuredHeight) - cVar.bottomMargin));
        view.layout(max, max2, measuredWidth + max, measuredHeight + max2);
    }

    /* renamed from: d */
    private void m36569d(View view, int i) {
        C0324c cVar = (C0324c) view.getLayoutParams();
        Rect e = m36568e();
        e.set(getPaddingLeft() + cVar.leftMargin, getPaddingTop() + cVar.topMargin, (getWidth() - getPaddingRight()) - cVar.rightMargin, (getHeight() - getPaddingBottom()) - cVar.bottomMargin);
        if (this.f2699z != null && ViewCompat.m35329U(this) && !ViewCompat.m35329U(view)) {
            e.left += this.f2699z.m34790a();
            e.top += this.f2699z.m34785b();
            e.right -= this.f2699z.m34784c();
            e.bottom -= this.f2699z.m34783d();
        }
        Rect e2 = m36568e();
        GravityCompat.m34700a(m36576c(cVar.f2705c), view.getMeasuredWidth(), view.getMeasuredHeight(), e, e2, i);
        view.layout(e2.left, e2.top, e2.right, e2.bottom);
        m36601a(e);
        m36601a(e2);
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        C0324c cVar = (C0324c) view.getLayoutParams();
        if (cVar.f2703a != null) {
            float b = cVar.f2703a.m36555b(this, view);
            if (b > 0.0f) {
                if (this.f2691r == null) {
                    this.f2691r = new Paint();
                }
                this.f2691r.setColor(cVar.f2703a.m36558a(this, (CoordinatorLayout) view));
                this.f2691r.setAlpha(m36603a(Math.round(b * 255.0f), 0, 255));
                int save = canvas.save();
                if (view.isOpaque()) {
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), Region.Op.DIFFERENCE);
                }
                canvas.drawRect(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom(), this.f2691r);
                canvas.restoreToCount(save);
            }
        }
        return super.drawChild(canvas, view, j);
    }

    /* renamed from: a */
    final void m36604a(int i) {
        boolean z;
        int p = ViewCompat.m35191p(this);
        int size = this.f2686m.size();
        Rect e = m36568e();
        Rect e2 = m36568e();
        Rect e3 = m36568e();
        for (int i2 = 0; i2 < size; i2++) {
            View view = this.f2686m.get(i2);
            C0324c cVar = (C0324c) view.getLayoutParams();
            if (i != 0 || view.getVisibility() != 8) {
                for (int i3 = 0; i3 < i2; i3++) {
                    if (cVar.f2714l == this.f2686m.get(i3)) {
                        m36574c(view, p);
                    }
                }
                m36589a(view, true, e2);
                if (cVar.f2709g != 0 && !e2.isEmpty()) {
                    int a = GravityCompat.m34702a(cVar.f2709g, p);
                    int i4 = a & 112;
                    if (i4 == 48) {
                        e.top = Math.max(e.top, e2.bottom);
                    } else if (i4 == 80) {
                        e.bottom = Math.max(e.bottom, getHeight() - e2.top);
                    }
                    int i5 = a & 7;
                    if (i5 == 3) {
                        e.left = Math.max(e.left, e2.right);
                    } else if (i5 == 5) {
                        e.right = Math.max(e.right, getWidth() - e2.left);
                    }
                }
                if (cVar.f2710h != 0 && view.getVisibility() == 0) {
                    m36592a(view, e, p);
                }
                if (i != 2) {
                    m36573c(view, e3);
                    if (!e3.equals(e2)) {
                        m36578b(view, e2);
                    }
                }
                for (int i6 = i2 + 1; i6 < size; i6++) {
                    View view2 = this.f2686m.get(i6);
                    C0324c cVar2 = (C0324c) view2.getLayoutParams();
                    Behavior b = cVar2.m36538b();
                    if (b != null && b.mo6158a(this, (CoordinatorLayout) view2, view)) {
                        if (i != 0 || !cVar2.m36529g()) {
                            if (i != 2) {
                                z = b.mo6150b(this, (CoordinatorLayout) view2, view);
                            } else {
                                b.m36552c(this, view2, view);
                                z = true;
                            }
                            if (i == 1) {
                                cVar2.m36539a(z);
                            }
                        } else {
                            cVar2.m36528h();
                        }
                    }
                }
            }
        }
        m36601a(e);
        m36601a(e2);
        m36601a(e3);
    }

    /* renamed from: a */
    private void m36592a(View view, Rect rect, int i) {
        boolean z;
        boolean z2;
        int width;
        int i2;
        int height;
        int i3;
        if (ViewCompat.m35274ae(view) && view.getWidth() > 0 && view.getHeight() > 0) {
            C0324c cVar = (C0324c) view.getLayoutParams();
            Behavior b = cVar.m36538b();
            Rect e = m36568e();
            Rect e2 = m36568e();
            e2.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            if (b == null || !b.mo14930a(this, (CoordinatorLayout) view, e)) {
                e.set(e2);
            } else if (!e2.contains(e)) {
                throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + e.toShortString() + " | Bounds:" + e2.toShortString());
            }
            m36601a(e2);
            if (e.isEmpty()) {
                m36601a(e);
                return;
            }
            int a = GravityCompat.m34702a(cVar.f2710h, i);
            if ((a & 48) != 48 || (i3 = (e.top - cVar.topMargin) - cVar.f2712j) >= rect.top) {
                z = false;
            } else {
                m36563f(view, rect.top - i3);
                z = true;
            }
            if ((a & 80) == 80 && (height = ((getHeight() - e.bottom) - cVar.bottomMargin) + cVar.f2712j) < rect.bottom) {
                m36563f(view, height - rect.bottom);
                z = true;
            }
            if (!z) {
                m36563f(view, 0);
            }
            if ((a & 3) != 3 || (i2 = (e.left - cVar.leftMargin) - cVar.f2711i) >= rect.left) {
                z2 = false;
            } else {
                m36565e(view, rect.left - i2);
                z2 = true;
            }
            if ((a & 5) == 5 && (width = ((getWidth() - e.right) - cVar.rightMargin) + cVar.f2711i) < rect.right) {
                m36565e(view, width - rect.right);
                z2 = true;
            }
            if (!z2) {
                m36565e(view, 0);
            }
            m36601a(e);
        }
    }

    /* renamed from: e */
    private void m36565e(View view, int i) {
        C0324c cVar = (C0324c) view.getLayoutParams();
        if (cVar.f2711i != i) {
            ViewCompat.m35192o(view, i - cVar.f2711i);
            cVar.f2711i = i;
        }
    }

    /* renamed from: f */
    private void m36563f(View view, int i) {
        C0324c cVar = (C0324c) view.getLayoutParams();
        if (cVar.f2712j != i) {
            ViewCompat.m35195n(view, i - cVar.f2712j);
            cVar.f2712j = i;
        }
    }

    /* renamed from: b */
    public void m36581b(@NonNull View view) {
        List c = this.f2687n.m36517c(view);
        if (!(c == null || c.isEmpty())) {
            for (int i = 0; i < c.size(); i++) {
                View view2 = (View) c.get(i);
                Behavior b = ((C0324c) view2.getLayoutParams()).m36538b();
                if (b != null) {
                    b.mo6150b(this, (CoordinatorLayout) view2, view);
                }
            }
        }
    }

    @NonNull
    /* renamed from: c */
    public List<View> m36575c(@NonNull View view) {
        List<View> d = this.f2687n.m36515d(view);
        this.f2689p.clear();
        if (d != null) {
            this.f2689p.addAll(d);
        }
        return this.f2689p;
    }

    @NonNull
    /* renamed from: d */
    public List<View> m36570d(@NonNull View view) {
        List c = this.f2687n.m36517c(view);
        this.f2689p.clear();
        if (c != null) {
            this.f2689p.addAll(c);
        }
        return this.f2689p;
    }

    @VisibleForTesting
    final List<View> getDependencySortedChildren() {
        m36564f();
        return Collections.unmodifiableList(this.f2686m);
    }

    /* renamed from: M_ */
    void m36606M_() {
        int childCount = getChildCount();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= childCount) {
                break;
            } else if (m36566e(getChildAt(i))) {
                z = true;
                break;
            } else {
                i++;
            }
        }
        if (z == this.f2698y) {
            return;
        }
        if (z) {
            m36583b();
        } else {
            m36605N_();
        }
    }

    /* renamed from: e */
    private boolean m36566e(View view) {
        return this.f2687n.m36514e(view);
    }

    /* renamed from: b */
    void m36583b() {
        if (this.f2693t) {
            if (this.f2697x == null) {
                this.f2697x = new ViewTreeObserver$OnPreDrawListenerC0325d();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f2697x);
        }
        this.f2698y = true;
    }

    /* renamed from: N_ */
    void m36605N_() {
        if (this.f2693t && this.f2697x != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f2697x);
        }
        this.f2698y = false;
    }

    /* renamed from: c */
    void m36574c(View view, int i) {
        Behavior b;
        C0324c cVar = (C0324c) view.getLayoutParams();
        if (cVar.f2713k != null) {
            Rect e = m36568e();
            Rect e2 = m36568e();
            Rect e3 = m36568e();
            m36593a(cVar.f2713k, e);
            boolean z = false;
            m36589a(view, false, e2);
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            m36594a(view, i, e, e3, cVar, measuredWidth, measuredHeight);
            if (!(e3.left == e2.left && e3.top == e2.top)) {
                z = true;
            }
            m36587a(cVar, e3, measuredWidth, measuredHeight);
            int i2 = e3.left - e2.left;
            int i3 = e3.top - e2.top;
            if (i2 != 0) {
                ViewCompat.m35192o(view, i2);
            }
            if (i3 != 0) {
                ViewCompat.m35195n(view, i3);
            }
            if (z && (b = cVar.m36538b()) != null) {
                b.mo6150b(this, (CoordinatorLayout) view, cVar.f2713k);
            }
            m36601a(e);
            m36601a(e2);
            m36601a(e3);
        }
    }

    /* renamed from: a */
    public boolean m36597a(@NonNull View view, int i, int i2) {
        Rect e = m36568e();
        m36593a(view, e);
        try {
            return e.contains(i, i2);
        } finally {
            m36601a(e);
        }
    }

    /* renamed from: a */
    public boolean m36591a(@NonNull View view, @NonNull View view2) {
        boolean z = false;
        if (view.getVisibility() != 0 || view2.getVisibility() != 0) {
            return false;
        }
        Rect e = m36568e();
        m36589a(view, view.getParent() != this, e);
        Rect e2 = m36568e();
        m36589a(view2, view2.getParent() != this, e2);
        try {
            if (e.left <= e2.right && e.top <= e2.bottom && e.right >= e2.left) {
                if (e.bottom >= e2.top) {
                    z = true;
                }
            }
            return z;
        } finally {
            m36601a(e);
            m36601a(e2);
        }
    }

    /* renamed from: a */
    public C0324c generateLayoutParams(AttributeSet attributeSet) {
        return new C0324c(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public C0324c generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof C0324c) {
            return new C0324c((C0324c) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new C0324c((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new C0324c(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public C0324c generateDefaultLayoutParams() {
        return new C0324c(-2, -2);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C0324c) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onStartNestedScroll(View view, View view2, int i) {
        return mo34589a(view, view2, i, 0);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: a */
    public boolean mo34589a(View view, View view2, int i, int i2) {
        int childCount = getChildCount();
        boolean z = false;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                C0324c cVar = (C0324c) childAt.getLayoutParams();
                Behavior b = cVar.m36538b();
                if (b != null) {
                    boolean a = b.mo6187a(this, (CoordinatorLayout) childAt, view, view2, i, i2);
                    z |= a;
                    cVar.m36546a(i2, a);
                } else {
                    cVar.m36546a(i2, false);
                }
            }
        }
        return z;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScrollAccepted(View view, View view2, int i) {
        mo34582b(view, view2, i, 0);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: b */
    public void mo34582b(View view, View view2, int i, int i2) {
        Behavior b;
        this.f2684D.m34615a(view, view2, i, i2);
        this.f2696w = view2;
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            C0324c cVar = (C0324c) childAt.getLayoutParams();
            if (cVar.m36533c(i2) && (b = cVar.m36538b()) != null) {
                b.m36554b(this, childAt, view, view2, i, i2);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onStopNestedScroll(View view) {
        mo34595a(view, 0);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: a */
    public void mo34595a(View view, int i) {
        this.f2684D.m34617a(view, i);
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            C0324c cVar = (C0324c) childAt.getLayoutParams();
            if (cVar.m36533c(i)) {
                Behavior b = cVar.m36538b();
                if (b != null) {
                    b.mo6189a(this, (CoordinatorLayout) childAt, view, i);
                }
                cVar.m36537b(i);
                cVar.m36528h();
            }
        }
        this.f2696w = null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        mo34593a(view, i, i2, i3, i4, 0);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: a */
    public void mo34593a(View view, int i, int i2, int i3, int i4, int i5) {
        Behavior b;
        int childCount = getChildCount();
        boolean z = false;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                C0324c cVar = (C0324c) childAt.getLayoutParams();
                if (cVar.m36533c(i5) && (b = cVar.m36538b()) != null) {
                    b.mo15473a(this, childAt, view, i, i2, i3, i4, i5);
                    z = true;
                }
            }
        }
        if (z) {
            m36604a(1);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        mo34591a(view, i, i2, iArr, 0);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: a */
    public void mo34591a(View view, int i, int i2, int[] iArr, int i3) {
        Behavior b;
        int childCount = getChildCount();
        boolean z = false;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                C0324c cVar = (C0324c) childAt.getLayoutParams();
                if (cVar.m36533c(i3) && (b = cVar.m36538b()) != null) {
                    int[] iArr2 = this.f2690q;
                    iArr2[1] = 0;
                    iArr2[0] = 0;
                    b.mo6188a(this, (CoordinatorLayout) childAt, view, i, i2, iArr2, i3);
                    if (i > 0) {
                        i4 = Math.max(i4, this.f2690q[0]);
                    } else {
                        i4 = Math.min(i4, this.f2690q[0]);
                    }
                    if (i2 > 0) {
                        i5 = Math.max(i5, this.f2690q[1]);
                    } else {
                        i5 = Math.min(i5, this.f2690q[1]);
                    }
                    z = true;
                }
            }
        }
        iArr[0] = i4;
        iArr[1] = i5;
        if (z) {
            m36604a(1);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        Behavior b;
        int childCount = getChildCount();
        boolean z2 = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() != 8) {
                C0324c cVar = (C0324c) childAt.getLayoutParams();
                if (cVar.m36533c(0) && (b = cVar.m36538b()) != null) {
                    z2 |= b.m36557a(this, (CoordinatorLayout) childAt, view, f, f2, z);
                }
            }
        }
        if (z2) {
            m36604a(1);
        }
        return z2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        Behavior b;
        int childCount = getChildCount();
        boolean z = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() != 8) {
                C0324c cVar = (C0324c) childAt.getLayoutParams();
                if (cVar.m36533c(0) && (b = cVar.m36538b()) != null) {
                    z |= b.mo6157a(this, (CoordinatorLayout) childAt, view, f, f2);
                }
            }
        }
        return z;
    }

    @Override // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return this.f2684D.m34619a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$d */
    /* loaded from: classes.dex */
    public class ViewTreeObserver$OnPreDrawListenerC0325d implements ViewTreeObserver.OnPreDrawListener {
        ViewTreeObserver$OnPreDrawListenerC0325d() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            CoordinatorLayout.this.m36604a(0);
            return true;
        }
    }

    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$e */
    /* loaded from: classes.dex */
    static class C0326e implements Comparator<View> {
        C0326e() {
        }

        /* renamed from: a */
        public int compare(View view, View view2) {
            float ag = ViewCompat.m35272ag(view);
            float ag2 = ViewCompat.m35272ag(view2);
            if (ag > ag2) {
                return -1;
            }
            return ag < ag2 ? 1 : 0;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class Behavior<V extends View> {
        @ColorInt
        /* renamed from: a */
        public int m36558a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v) {
            return ViewCompat.f3799s;
        }

        @NonNull
        /* renamed from: a */
        public WindowInsetsCompat m36556a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull WindowInsetsCompat amVar) {
            return amVar;
        }

        /* renamed from: a */
        public void m36561a() {
        }

        /* renamed from: a */
        public void mo14324a(@NonNull C0324c cVar) {
        }

        /* renamed from: a */
        public void mo15280a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull Parcelable parcelable) {
        }

        @Deprecated
        /* renamed from: a */
        public void mo6156a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, int i, int i2, int i3, int i4) {
        }

        @Deprecated
        /* renamed from: a */
        public void mo6155a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, int i, int i2, @NonNull int[] iArr) {
        }

        /* renamed from: a */
        public boolean mo6159a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, int i) {
            return false;
        }

        /* renamed from: a */
        public boolean mo15407a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, int i, int i2, int i3, int i4) {
            return false;
        }

        /* renamed from: a */
        public boolean mo14930a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull Rect rect) {
            return false;
        }

        /* renamed from: a */
        public boolean mo15441a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull Rect rect, boolean z) {
            return false;
        }

        /* renamed from: a */
        public boolean mo14587a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull MotionEvent motionEvent) {
            return false;
        }

        /* renamed from: a */
        public boolean mo6158a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view) {
            return false;
        }

        /* renamed from: a */
        public boolean mo6157a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, float f, float f2) {
            return false;
        }

        /* renamed from: a */
        public boolean m36557a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, float f, float f2, boolean z) {
            return false;
        }

        @Deprecated
        /* renamed from: a */
        public boolean mo6154a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, @NonNull View view2, int i) {
            return false;
        }

        @FloatRange(from = 0.0d, m38906to = 1.0d)
        /* renamed from: b */
        public float m36555b(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v) {
            return 0.0f;
        }

        @Deprecated
        /* renamed from: b */
        public void mo6149b(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, @NonNull View view2, int i) {
        }

        /* renamed from: b */
        public boolean mo14311b(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull MotionEvent motionEvent) {
            return false;
        }

        /* renamed from: b */
        public boolean mo6150b(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view) {
            return false;
        }

        /* renamed from: c */
        public void m36552c(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view) {
        }

        @Deprecated
        /* renamed from: d */
        public void mo6144d(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view) {
        }

        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
        }

        /* renamed from: c */
        public boolean m36553c(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v) {
            return m36555b(coordinatorLayout, v) > 0.0f;
        }

        /* renamed from: a */
        public static void m36559a(@NonNull View view, @Nullable Object obj) {
            ((C0324c) view.getLayoutParams()).f2716n = obj;
        }

        @Nullable
        /* renamed from: a */
        public static Object m36560a(@NonNull View view) {
            return ((C0324c) view.getLayoutParams()).f2716n;
        }

        /* renamed from: a */
        public boolean mo6187a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, @NonNull View view2, int i, int i2) {
            if (i2 == 0) {
                return mo6154a(coordinatorLayout, (CoordinatorLayout) v, view, view2, i);
            }
            return false;
        }

        /* renamed from: b */
        public void m36554b(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, @NonNull View view2, int i, int i2) {
            if (i2 == 0) {
                mo6149b(coordinatorLayout, v, view, view2, i);
            }
        }

        /* renamed from: a */
        public void mo6189a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, int i) {
            if (i == 0) {
                mo6144d(coordinatorLayout, v, view);
            }
        }

        /* renamed from: a */
        public void mo15473a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, int i, int i2, int i3, int i4, int i5) {
            if (i5 == 0) {
                mo6156a(coordinatorLayout, (CoordinatorLayout) v, view, i, i2, i3, i4);
            }
        }

        /* renamed from: a */
        public void mo6188a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, int i, int i2, @NonNull int[] iArr, int i3) {
            if (i3 == 0) {
                mo6155a(coordinatorLayout, (CoordinatorLayout) v, view, i, i2, iArr);
            }
        }

        @Nullable
        /* renamed from: d */
        public Parcelable mo15265d(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v) {
            return View.BaseSavedState.EMPTY_STATE;
        }
    }

    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$c */
    /* loaded from: classes.dex */
    public static class C0324c extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        Behavior f2703a;

        /* renamed from: b */
        boolean f2704b;

        /* renamed from: c */
        public int f2705c;

        /* renamed from: d */
        public int f2706d;

        /* renamed from: e */
        public int f2707e;

        /* renamed from: f */
        int f2708f;

        /* renamed from: g */
        public int f2709g;

        /* renamed from: h */
        public int f2710h;

        /* renamed from: i */
        int f2711i;

        /* renamed from: j */
        int f2712j;

        /* renamed from: k */
        View f2713k;

        /* renamed from: l */
        View f2714l;

        /* renamed from: m */
        final Rect f2715m;

        /* renamed from: n */
        Object f2716n;

        /* renamed from: o */
        private boolean f2717o;

        /* renamed from: p */
        private boolean f2718p;

        /* renamed from: q */
        private boolean f2719q;

        /* renamed from: r */
        private boolean f2720r;

        public C0324c(int i, int i2) {
            super(i, i2);
            this.f2704b = false;
            this.f2705c = 0;
            this.f2706d = 0;
            this.f2707e = -1;
            this.f2708f = -1;
            this.f2709g = 0;
            this.f2710h = 0;
            this.f2715m = new Rect();
        }

        C0324c(@NonNull Context context, @Nullable AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f2704b = false;
            this.f2705c = 0;
            this.f2706d = 0;
            this.f2707e = -1;
            this.f2708f = -1;
            this.f2709g = 0;
            this.f2710h = 0;
            this.f2715m = new Rect();
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0316R.styleable.CoordinatorLayout_Layout);
            this.f2705c = obtainStyledAttributes.getInteger(C0316R.styleable.CoordinatorLayout_Layout_android_layout_gravity, 0);
            this.f2708f = obtainStyledAttributes.getResourceId(C0316R.styleable.CoordinatorLayout_Layout_layout_anchor, -1);
            this.f2706d = obtainStyledAttributes.getInteger(C0316R.styleable.CoordinatorLayout_Layout_layout_anchorGravity, 0);
            this.f2707e = obtainStyledAttributes.getInteger(C0316R.styleable.CoordinatorLayout_Layout_layout_keyline, -1);
            this.f2709g = obtainStyledAttributes.getInt(C0316R.styleable.CoordinatorLayout_Layout_layout_insetEdge, 0);
            this.f2710h = obtainStyledAttributes.getInt(C0316R.styleable.CoordinatorLayout_Layout_layout_dodgeInsetEdges, 0);
            this.f2704b = obtainStyledAttributes.hasValue(C0316R.styleable.CoordinatorLayout_Layout_layout_behavior);
            if (this.f2704b) {
                this.f2703a = CoordinatorLayout.m36602a(context, attributeSet, obtainStyledAttributes.getString(C0316R.styleable.CoordinatorLayout_Layout_layout_behavior));
            }
            obtainStyledAttributes.recycle();
            Behavior behavior = this.f2703a;
            if (behavior != null) {
                behavior.mo14324a(this);
            }
        }

        public C0324c(C0324c cVar) {
            super((ViewGroup.MarginLayoutParams) cVar);
            this.f2704b = false;
            this.f2705c = 0;
            this.f2706d = 0;
            this.f2707e = -1;
            this.f2708f = -1;
            this.f2709g = 0;
            this.f2710h = 0;
            this.f2715m = new Rect();
        }

        public C0324c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f2704b = false;
            this.f2705c = 0;
            this.f2706d = 0;
            this.f2707e = -1;
            this.f2708f = -1;
            this.f2709g = 0;
            this.f2710h = 0;
            this.f2715m = new Rect();
        }

        public C0324c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f2704b = false;
            this.f2705c = 0;
            this.f2706d = 0;
            this.f2707e = -1;
            this.f2708f = -1;
            this.f2709g = 0;
            this.f2710h = 0;
            this.f2715m = new Rect();
        }

        @IdRes
        /* renamed from: a */
        public int m36548a() {
            return this.f2708f;
        }

        /* renamed from: a */
        public void m36547a(@IdRes int i) {
            m36527i();
            this.f2708f = i;
        }

        @Nullable
        /* renamed from: b */
        public Behavior m36538b() {
            return this.f2703a;
        }

        /* renamed from: a */
        public void m36542a(@Nullable Behavior behavior) {
            Behavior behavior2 = this.f2703a;
            if (behavior2 != behavior) {
                if (behavior2 != null) {
                    behavior2.m36561a();
                }
                this.f2703a = behavior;
                this.f2716n = null;
                this.f2704b = true;
                if (behavior != null) {
                    behavior.mo14324a(this);
                }
            }
        }

        /* renamed from: a */
        void m36545a(Rect rect) {
            this.f2715m.set(rect);
        }

        /* renamed from: c */
        Rect m36534c() {
            return this.f2715m;
        }

        /* renamed from: d */
        boolean m36532d() {
            return this.f2713k == null && this.f2708f != -1;
        }

        /* renamed from: e */
        boolean m36531e() {
            if (this.f2703a == null) {
                this.f2717o = false;
            }
            return this.f2717o;
        }

        /* renamed from: a */
        boolean m36541a(CoordinatorLayout coordinatorLayout, View view) {
            boolean z = this.f2717o;
            if (z) {
                return true;
            }
            Behavior behavior = this.f2703a;
            boolean c = (behavior != null ? behavior.m36553c(coordinatorLayout, view) : false) | z;
            this.f2717o = c;
            return c;
        }

        /* renamed from: f */
        void m36530f() {
            this.f2717o = false;
        }

        /* renamed from: b */
        void m36537b(int i) {
            m36546a(i, false);
        }

        /* renamed from: a */
        void m36546a(int i, boolean z) {
            switch (i) {
                case 0:
                    this.f2718p = z;
                    return;
                case 1:
                    this.f2719q = z;
                    return;
                default:
                    return;
            }
        }

        /* renamed from: c */
        boolean m36533c(int i) {
            switch (i) {
                case 0:
                    return this.f2718p;
                case 1:
                    return this.f2719q;
                default:
                    return false;
            }
        }

        /* renamed from: g */
        boolean m36529g() {
            return this.f2720r;
        }

        /* renamed from: a */
        void m36539a(boolean z) {
            this.f2720r = z;
        }

        /* renamed from: h */
        void m36528h() {
            this.f2720r = false;
        }

        /* renamed from: a */
        boolean m36540a(CoordinatorLayout coordinatorLayout, View view, View view2) {
            Behavior behavior;
            return view2 == this.f2714l || m36544a(view2, ViewCompat.m35191p(coordinatorLayout)) || ((behavior = this.f2703a) != null && behavior.mo6158a(coordinatorLayout, (CoordinatorLayout) view, view2));
        }

        /* renamed from: i */
        void m36527i() {
            this.f2714l = null;
            this.f2713k = null;
        }

        /* renamed from: b */
        View m36535b(CoordinatorLayout coordinatorLayout, View view) {
            if (this.f2708f == -1) {
                this.f2714l = null;
                this.f2713k = null;
                return null;
            }
            if (this.f2713k == null || !m36536b(view, coordinatorLayout)) {
                m36543a(view, coordinatorLayout);
            }
            return this.f2713k;
        }

        /* renamed from: a */
        private void m36543a(View view, CoordinatorLayout coordinatorLayout) {
            this.f2713k = coordinatorLayout.findViewById(this.f2708f);
            View view2 = this.f2713k;
            if (view2 != null) {
                if (view2 != coordinatorLayout) {
                    for (ViewParent parent = view2.getParent(); parent != coordinatorLayout && parent != null; parent = parent.getParent()) {
                        if (parent != view) {
                            if (parent instanceof View) {
                                view2 = (View) parent;
                            }
                        } else if (coordinatorLayout.isInEditMode()) {
                            this.f2714l = null;
                            this.f2713k = null;
                            return;
                        } else {
                            throw new IllegalStateException("Anchor must not be a descendant of the anchored view");
                        }
                    }
                    this.f2714l = view2;
                } else if (coordinatorLayout.isInEditMode()) {
                    this.f2714l = null;
                    this.f2713k = null;
                } else {
                    throw new IllegalStateException("View can not be anchored to the the parent CoordinatorLayout");
                }
            } else if (coordinatorLayout.isInEditMode()) {
                this.f2714l = null;
                this.f2713k = null;
            } else {
                throw new IllegalStateException("Could not find CoordinatorLayout descendant view with id " + coordinatorLayout.getResources().getResourceName(this.f2708f) + " to anchor view " + view);
            }
        }

        /* renamed from: b */
        private boolean m36536b(View view, CoordinatorLayout coordinatorLayout) {
            if (this.f2713k.getId() != this.f2708f) {
                return false;
            }
            View view2 = this.f2713k;
            for (ViewParent parent = view2.getParent(); parent != coordinatorLayout; parent = parent.getParent()) {
                if (parent == null || parent == view) {
                    this.f2714l = null;
                    this.f2713k = null;
                    return false;
                }
                if (parent instanceof View) {
                    view2 = (View) parent;
                }
            }
            this.f2714l = view2;
            return true;
        }

        /* renamed from: a */
        private boolean m36544a(View view, int i) {
            int a = GravityCompat.m34702a(((C0324c) view.getLayoutParams()).f2709g, i);
            return a != 0 && (GravityCompat.m34702a(this.f2710h, i) & a) == a;
        }
    }

    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$b */
    /* loaded from: classes.dex */
    private class ViewGroup$OnHierarchyChangeListenerC0323b implements ViewGroup.OnHierarchyChangeListener {
        ViewGroup$OnHierarchyChangeListenerC0323b() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            if (CoordinatorLayout.this.f2685i != null) {
                CoordinatorLayout.this.f2685i.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            CoordinatorLayout.this.m36604a(2);
            if (CoordinatorLayout.this.f2685i != null) {
                CoordinatorLayout.this.f2685i.onChildViewRemoved(view, view2);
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
        SparseArray<Parcelable> sparseArray = savedState.f2701a;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int id = childAt.getId();
            Behavior b = m36598a(childAt).m36538b();
            if (!(id == -1 || b == null || (parcelable2 = sparseArray.get(id)) == null)) {
                b.mo15280a(this, (CoordinatorLayout) childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Parcelable d;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int id = childAt.getId();
            Behavior b = ((C0324c) childAt.getLayoutParams()).m36538b();
            if (!(id == -1 || b == null || (d = b.mo15265d(this, childAt)) == null)) {
                sparseArray.append(id, d);
            }
        }
        savedState.f2701a = sparseArray;
        return savedState;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        Behavior b = ((C0324c) view.getLayoutParams()).m36538b();
        if (b == null || !b.mo15441a(this, (CoordinatorLayout) view, rect, z)) {
            return super.requestChildRectangleOnScreen(view, rect, z);
        }
        return true;
    }

    /* renamed from: g */
    private void m36562g() {
        if (Build.VERSION.SDK_INT >= 21) {
            if (ViewCompat.m35329U(this)) {
                if (this.f2683C == null) {
                    this.f2683C = new OnApplyWindowInsetsListener() { // from class: androidx.coordinatorlayout.widget.CoordinatorLayout.1
                        @Override // androidx.core.view.OnApplyWindowInsetsListener
                        public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat amVar) {
                            return CoordinatorLayout.this.m36586a(amVar);
                        }
                    };
                }
                ViewCompat.m35289a(this, this.f2683C);
                setSystemUiVisibility(1280);
                return;
            }
            ViewCompat.m35289a(this, (OnApplyWindowInsetsListener) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: androidx.coordinatorlayout.widget.CoordinatorLayout.SavedState.1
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
        SparseArray<Parcelable> f2701a;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            int readInt = parcel.readInt();
            int[] iArr = new int[readInt];
            parcel.readIntArray(iArr);
            Parcelable[] readParcelableArray = parcel.readParcelableArray(classLoader);
            this.f2701a = new SparseArray<>(readInt);
            for (int i = 0; i < readInt; i++) {
                this.f2701a.append(iArr[i], readParcelableArray[i]);
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            SparseArray<Parcelable> sparseArray = this.f2701a;
            int size = sparseArray != null ? sparseArray.size() : 0;
            parcel.writeInt(size);
            int[] iArr = new int[size];
            Parcelable[] parcelableArr = new Parcelable[size];
            for (int i2 = 0; i2 < size; i2++) {
                iArr[i2] = this.f2701a.keyAt(i2);
                parcelableArr[i2] = this.f2701a.valueAt(i2);
            }
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i);
        }
    }
}
