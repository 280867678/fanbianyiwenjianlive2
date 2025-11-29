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
import androidx.coordinatorlayout.C0429R;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.p032h.C0534h;
import androidx.core.p032h.ObjectsCompat;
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
    static final String f3998a = "CoordinatorLayout";

    /* renamed from: b */
    static final String f3999b;

    /* renamed from: c */
    static final Class<?>[] f4000c;

    /* renamed from: d */
    static final ThreadLocal<Map<String, Constructor<Behavior>>> f4001d;

    /* renamed from: e */
    static final int f4002e = 0;

    /* renamed from: f */
    static final int f4003f = 1;

    /* renamed from: g */
    static final int f4004g = 2;

    /* renamed from: h */
    static final Comparator<View> f4005h;

    /* renamed from: j */
    private static final int f4006j = 0;

    /* renamed from: k */
    private static final int f4007k = 1;

    /* renamed from: l */
    private static final C0534h.AbstractC0535a<Rect> f4008l;

    /* renamed from: A */
    private boolean f4009A;

    /* renamed from: B */
    private Drawable f4010B;

    /* renamed from: C */
    private OnApplyWindowInsetsListener f4011C;

    /* renamed from: D */
    private final NestedScrollingParentHelper f4012D;

    /* renamed from: i */
    ViewGroup.OnHierarchyChangeListener f4013i;

    /* renamed from: m */
    private final List<View> f4014m;

    /* renamed from: n */
    private final DirectedAcyclicGraph<View> f4015n;

    /* renamed from: o */
    private final List<View> f4016o;

    /* renamed from: p */
    private final List<View> f4017p;

    /* renamed from: q */
    private final int[] f4018q;

    /* renamed from: r */
    private Paint f4019r;

    /* renamed from: s */
    private boolean f4020s;

    /* renamed from: t */
    private boolean f4021t;

    /* renamed from: u */
    private int[] f4022u;

    /* renamed from: v */
    private View f4023v;

    /* renamed from: w */
    private View f4024w;

    /* renamed from: x */
    private ViewTreeObserver$OnPreDrawListenerC0438d f4025x;

    /* renamed from: y */
    private boolean f4026y;

    /* renamed from: z */
    private WindowInsetsCompat f4027z;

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
    public interface AbstractC0435a {
        @NonNull
        Behavior getBehavior();
    }

    /* renamed from: a */
    private static int m40438a(int i, int i2, int i3) {
        return i < i2 ? i2 : i > i3 ? i3 : i;
    }

    /* renamed from: c */
    private static int m40411c(int i) {
        if ((i & 7) == 0) {
            i |= GravityCompat.f5497b;
        }
        return (i & 112) == 0 ? i | 48 : i;
    }

    /* renamed from: d */
    private static int m40406d(int i) {
        if (i == 0) {
            return 8388661;
        }
        return i;
    }

    /* renamed from: e */
    private static int m40402e(int i) {
        if (i == 0) {
            return 17;
        }
        return i;
    }

    static {
        Package r0 = CoordinatorLayout.class.getPackage();
        f3999b = r0 != null ? r0.getName() : null;
        if (Build.VERSION.SDK_INT >= 21) {
            f4005h = new C0439e();
        } else {
            f4005h = null;
        }
        f4000c = new Class[]{Context.class, AttributeSet.class};
        f4001d = new ThreadLocal<>();
        f4008l = new C0534h.C0537c(12);
    }

    @NonNull
    /* renamed from: e */
    private static Rect m40403e() {
        Rect a = f4008l.mo27369a();
        return a == null ? new Rect() : a;
    }

    /* renamed from: a */
    private static void m40436a(@NonNull Rect rect) {
        rect.setEmpty();
        f4008l.mo27368a(rect);
    }

    public CoordinatorLayout(@NonNull Context context) {
        this(context, null);
    }

    public CoordinatorLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, C0429R.attr.coordinatorLayoutStyle);
    }

    public CoordinatorLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i) {
        super(context, attributeSet, i);
        TypedArray typedArray;
        this.f4014m = new ArrayList();
        this.f4015n = new DirectedAcyclicGraph<>();
        this.f4016o = new ArrayList();
        this.f4017p = new ArrayList();
        this.f4018q = new int[2];
        this.f4012D = new NestedScrollingParentHelper(this);
        if (i == 0) {
            typedArray = context.obtainStyledAttributes(attributeSet, C0429R.styleable.CoordinatorLayout, 0, C0429R.style.Widget_Support_CoordinatorLayout);
        } else {
            typedArray = context.obtainStyledAttributes(attributeSet, C0429R.styleable.CoordinatorLayout, i, 0);
        }
        int resourceId = typedArray.getResourceId(C0429R.styleable.CoordinatorLayout_keylines, 0);
        if (resourceId != 0) {
            Resources resources = context.getResources();
            this.f4022u = resources.getIntArray(resourceId);
            float f = resources.getDisplayMetrics().density;
            int length = this.f4022u.length;
            for (int i2 = 0; i2 < length; i2++) {
                int[] iArr = this.f4022u;
                iArr[i2] = (int) (iArr[i2] * f);
            }
        }
        this.f4010B = typedArray.getDrawable(C0429R.styleable.CoordinatorLayout_statusBarBackground);
        typedArray.recycle();
        m40397g();
        super.setOnHierarchyChangeListener(new ViewGroup$OnHierarchyChangeListenerC0436b());
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f4013i = onHierarchyChangeListener;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m40419a(false);
        if (this.f4026y) {
            if (this.f4025x == null) {
                this.f4025x = new ViewTreeObserver$OnPreDrawListenerC0438d();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f4025x);
        }
        if (this.f4027z == null && ViewCompat.m39097U(this)) {
            ViewCompat.m39098T(this);
        }
        this.f4021t = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m40419a(false);
        if (this.f4026y && this.f4025x != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f4025x);
        }
        View view = this.f4024w;
        if (view != null) {
            onStopNestedScroll(view);
        }
        this.f4021t = false;
    }

    public void setStatusBarBackground(@Nullable Drawable drawable) {
        Drawable drawable2 = this.f4010B;
        if (drawable2 != drawable) {
            Drawable drawable3 = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            if (drawable != null) {
                drawable3 = drawable.mutate();
            }
            this.f4010B = drawable3;
            Drawable drawable4 = this.f4010B;
            if (drawable4 != null) {
                if (drawable4.isStateful()) {
                    this.f4010B.setState(getDrawableState());
                }
                DrawableCompat.m39481b(this.f4010B, ViewCompat.m38953p(this));
                this.f4010B.setVisible(getVisibility() == 0, false);
                this.f4010B.setCallback(this);
            }
            ViewCompat.m38979h(this);
        }
    }

    @Nullable
    public Drawable getStatusBarBackground() {
        return this.f4010B;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f4010B;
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
        return super.verifyDrawable(drawable) || drawable == this.f4010B;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.f4010B;
        if (drawable != null && drawable.isVisible() != z) {
            this.f4010B.setVisible(z, false);
        }
    }

    public void setStatusBarBackgroundResource(@DrawableRes int i) {
        setStatusBarBackground(i != 0 ? ContextCompat.m39737a(getContext(), i) : null);
    }

    public void setStatusBarBackgroundColor(@ColorInt int i) {
        setStatusBarBackground(new ColorDrawable(i));
    }

    /* renamed from: a */
    final WindowInsetsCompat m40421a(WindowInsetsCompat anVar) {
        if (ObjectsCompat.m39346a(this.f4027z, anVar)) {
            return anVar;
        }
        this.f4027z = anVar;
        boolean z = true;
        this.f4009A = anVar != null && anVar.m38536b() > 0;
        if (this.f4009A || getBackground() != null) {
            z = false;
        }
        setWillNotDraw(z);
        WindowInsetsCompat b = m40412b(anVar);
        requestLayout();
        return b;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final WindowInsetsCompat getLastWindowInsets() {
        return this.f4027z;
    }

    /* renamed from: a */
    private void m40419a(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            Behavior b = ((C0437c) childAt.getLayoutParams()).m40373b();
            if (b != null) {
                long uptimeMillis = SystemClock.uptimeMillis();
                MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z) {
                    b.mo17172a(this, (CoordinatorLayout) childAt, obtain);
                } else {
                    b.mo16896b(this, (CoordinatorLayout) childAt, obtain);
                }
                obtain.recycle();
            }
        }
        for (int i2 = 0; i2 < childCount; i2++) {
            ((C0437c) getChildAt(i2).getLayoutParams()).m40365f();
        }
        this.f4023v = null;
        this.f4020s = false;
    }

    /* renamed from: a */
    private void m40420a(List<View> list) {
        list.clear();
        boolean isChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i = childCount - 1; i >= 0; i--) {
            list.add(getChildAt(isChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i) : i));
        }
        Comparator<View> comparator = f4005h;
        if (comparator != null) {
            Collections.sort(list, comparator);
        }
    }

    /* renamed from: a */
    private boolean m40434a(MotionEvent motionEvent, int i) {
        int actionMasked = motionEvent.getActionMasked();
        List<View> list = this.f4016o;
        m40420a(list);
        int size = list.size();
        MotionEvent motionEvent2 = null;
        boolean z = false;
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            View view = list.get(i2);
            C0437c cVar = (C0437c) view.getLayoutParams();
            Behavior b = cVar.m40373b();
            if (!(z || z2) || actionMasked == 0) {
                if (!z && b != null) {
                    switch (i) {
                        case 0:
                            z = b.mo17172a(this, (CoordinatorLayout) view, motionEvent);
                            break;
                        case 1:
                            z = b.mo16896b(this, (CoordinatorLayout) view, motionEvent);
                            break;
                    }
                    if (z) {
                        this.f4023v = view;
                    }
                }
                boolean e = cVar.m40366e();
                boolean a = cVar.m40376a(this, view);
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
                        b.mo17172a(this, (CoordinatorLayout) view, motionEvent2);
                        continue;
                    case 1:
                        b.mo16896b(this, (CoordinatorLayout) view, motionEvent2);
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
            m40419a(true);
        }
        boolean a = m40434a(motionEvent, 0);
        if (actionMasked == 1 || actionMasked == 3) {
            m40419a(true);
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
            android.view.View r3 = r0.f4023v
            r4 = 1
            r5 = 0
            if (r3 != 0) goto L_0x0017
            boolean r3 = r0.m40434a(r1, r4)
            if (r3 == 0) goto L_0x0015
            goto L_0x0018
        L_0x0015:
            r6 = 0
            goto L_0x002e
        L_0x0017:
            r3 = 0
        L_0x0018:
            android.view.View r6 = r0.f4023v
            android.view.ViewGroup$LayoutParams r6 = r6.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r6 = (androidx.coordinatorlayout.widget.CoordinatorLayout.C0437c) r6
            androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior r6 = r6.m40373b()
            if (r6 == 0) goto L_0x002d
            android.view.View r7 = r0.f4023v
            boolean r6 = r6.mo16896b(r0, r7, r1)
            goto L_0x002e
        L_0x002d:
            r6 = 0
        L_0x002e:
            android.view.View r7 = r0.f4023v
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
            r0.m40419a(r5)
        L_0x0059:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        if (z && !this.f4020s) {
            m40419a(false);
            this.f4020s = true;
        }
    }

    /* renamed from: b */
    private int m40417b(int i) {
        int[] iArr = this.f4022u;
        if (iArr == null) {
            Log.e(f3998a, "No keylines defined for " + this + " - attempted index lookup " + i);
            return 0;
        } else if (i >= 0 && i < iArr.length) {
            return iArr[i];
        } else {
            Log.e(f3998a, "Keyline index " + i + " out of range for " + this);
            return 0;
        }
    }

    /* renamed from: a */
    static Behavior m40437a(Context context, AttributeSet attributeSet, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith(".")) {
            str = context.getPackageName() + str;
        } else if (str.indexOf(46) < 0 && !TextUtils.isEmpty(f3999b)) {
            str = f3999b + '.' + str;
        }
        try {
            Map<String, Constructor<Behavior>> map = f4001d.get();
            if (map == null) {
                map = new HashMap<>();
                f4001d.set(map);
            }
            Constructor<Behavior> constructor = map.get(str);
            if (constructor == null) {
                constructor = context.getClassLoader().loadClass(str).getConstructor(f4000c);
                constructor.setAccessible(true);
                map.put(str, constructor);
            }
            return (Behavior) constructor.newInstance(context, attributeSet);
        } catch (Exception e) {
            throw new RuntimeException("Could not inflate Behavior subclass " + str, e);
        }
    }

    /* renamed from: a */
    C0437c m40433a(View view) {
        C0437c cVar = (C0437c) view.getLayoutParams();
        if (!cVar.f4032b) {
            if (view instanceof AbstractC0435a) {
                Behavior behavior = ((AbstractC0435a) view).getBehavior();
                if (behavior == null) {
                    Log.e(f3998a, "Attached behavior class is null");
                }
                cVar.m40377a(behavior);
                cVar.f4032b = true;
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
                        cVar.m40377a((Behavior) defaultBehavior.value().getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
                    } catch (Exception e) {
                        Log.e(f3998a, "Default behavior class " + defaultBehavior.value().getName() + " could not be instantiated. Did you forget a default constructor?", e);
                    }
                }
                cVar.f4032b = true;
            }
        }
        return cVar;
    }

    /* renamed from: f */
    private void m40399f() {
        this.f4014m.clear();
        this.f4015n.m40360a();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            C0437c a = m40433a(childAt);
            a.m40370b(this, childAt);
            this.f4015n.m40359a((DirectedAcyclicGraph<View>) childAt);
            for (int i2 = 0; i2 < childCount; i2++) {
                if (i2 != i) {
                    View childAt2 = getChildAt(i2);
                    if (a.m40375a(this, childAt, childAt2)) {
                        if (!this.f4015n.m40354b(childAt2)) {
                            this.f4015n.m40359a((DirectedAcyclicGraph<View>) childAt2);
                        }
                        this.f4015n.m40358a(childAt2, childAt);
                    }
                }
            }
        }
        this.f4014m.addAll(this.f4015n.m40355b());
        Collections.reverse(this.f4014m);
    }

    /* renamed from: a */
    void m40428a(View view, Rect rect) {
        ViewGroupUtils.m40346b(this, view, rect);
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
    public void m40431a(View view, int i, int i2, int i3, int i4) {
        measureChildWithMargins(view, i, i2, i3, i4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x011b, code lost:
        if (r0.mo17992a(r30, (androidx.coordinatorlayout.widget.CoordinatorLayout) r20, r11, r21, r23, 0) == false) goto L_0x012a;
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
    private WindowInsetsCompat m40412b(WindowInsetsCompat anVar) {
        Behavior b;
        if (anVar.m38530g()) {
            return anVar;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (ViewCompat.m39097U(childAt) && (b = ((C0437c) childAt.getLayoutParams()).m40373b()) != null) {
                anVar = b.m40391a(this, (CoordinatorLayout) childAt, anVar);
                if (anVar.m38530g()) {
                    break;
                }
            }
        }
        return anVar;
    }

    /* renamed from: b */
    public void m40415b(@NonNull View view, int i) {
        C0437c cVar = (C0437c) view.getLayoutParams();
        if (cVar.m40367d()) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        } else if (cVar.f4041k != null) {
            m40425a(view, cVar.f4041k, i);
        } else if (cVar.f4035e >= 0) {
            m40414b(view, cVar.f4035e, i);
        } else {
            m40404d(view, i);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Behavior b;
        int p = ViewCompat.m38953p(this);
        int size = this.f4014m.size();
        for (int i5 = 0; i5 < size; i5++) {
            View view = this.f4014m.get(i5);
            if (view.getVisibility() != 8 && ((b = ((C0437c) view.getLayoutParams()).m40373b()) == null || !b.mo6088a(this, (CoordinatorLayout) view, p))) {
                m40415b(view, p);
            }
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f4009A && this.f4010B != null) {
            WindowInsetsCompat anVar = this.f4027z;
            int b = anVar != null ? anVar.m38536b() : 0;
            if (b > 0) {
                this.f4010B.setBounds(0, 0, getWidth(), b);
                this.f4010B.draw(canvas);
            }
        }
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z) {
        super.setFitsSystemWindows(z);
        m40397g();
    }

    /* renamed from: b */
    void m40413b(View view, Rect rect) {
        ((C0437c) view.getLayoutParams()).m40380a(rect);
    }

    /* renamed from: c */
    void m40408c(View view, Rect rect) {
        rect.set(((C0437c) view.getLayoutParams()).m40369c());
    }

    /* renamed from: a */
    void m40424a(View view, boolean z, Rect rect) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z) {
            m40428a(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    /* renamed from: a */
    private void m40429a(View view, int i, Rect rect, Rect rect2, C0437c cVar, int i2, int i3) {
        int i4;
        int i5;
        int a = GravityCompat.m38406a(m40402e(cVar.f4033c), i);
        int a2 = GravityCompat.m38406a(m40411c(cVar.f4034d), i);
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
    private void m40422a(C0437c cVar, Rect rect, int i, int i2) {
        int width = getWidth();
        int height = getHeight();
        int max = Math.max(getPaddingLeft() + cVar.leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i) - cVar.rightMargin));
        int max2 = Math.max(getPaddingTop() + cVar.topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i2) - cVar.bottomMargin));
        rect.set(max, max2, i + max, i2 + max2);
    }

    /* renamed from: a */
    void m40430a(View view, int i, Rect rect, Rect rect2) {
        C0437c cVar = (C0437c) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        m40429a(view, i, rect, rect2, cVar, measuredWidth, measuredHeight);
        m40422a(cVar, rect2, measuredWidth, measuredHeight);
    }

    /* renamed from: a */
    private void m40425a(View view, View view2, int i) {
        Rect e = m40403e();
        Rect e2 = m40403e();
        try {
            m40428a(view2, e);
            m40430a(view, i, e, e2);
            view.layout(e2.left, e2.top, e2.right, e2.bottom);
        } finally {
            m40436a(e);
            m40436a(e2);
        }
    }

    /* renamed from: b */
    private void m40414b(View view, int i, int i2) {
        C0437c cVar = (C0437c) view.getLayoutParams();
        int a = GravityCompat.m38406a(m40406d(cVar.f4033c), i2);
        int i3 = a & 7;
        int i4 = a & 112;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (i2 == 1) {
            i = width - i;
        }
        int b = m40417b(i) - measuredWidth;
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
    private void m40404d(View view, int i) {
        C0437c cVar = (C0437c) view.getLayoutParams();
        Rect e = m40403e();
        e.set(getPaddingLeft() + cVar.leftMargin, getPaddingTop() + cVar.topMargin, (getWidth() - getPaddingRight()) - cVar.rightMargin, (getHeight() - getPaddingBottom()) - cVar.bottomMargin);
        if (this.f4027z != null && ViewCompat.m39097U(this) && !ViewCompat.m39097U(view)) {
            e.left += this.f4027z.m38542a();
            e.top += this.f4027z.m38536b();
            e.right -= this.f4027z.m38534c();
            e.bottom -= this.f4027z.m38533d();
        }
        Rect e2 = m40403e();
        GravityCompat.m38404a(m40411c(cVar.f4033c), view.getMeasuredWidth(), view.getMeasuredHeight(), e, e2, i);
        view.layout(e2.left, e2.top, e2.right, e2.bottom);
        m40436a(e);
        m40436a(e2);
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        C0437c cVar = (C0437c) view.getLayoutParams();
        if (cVar.f4031a != null) {
            float b = cVar.f4031a.m40390b(this, view);
            if (b > 0.0f) {
                if (this.f4019r == null) {
                    this.f4019r = new Paint();
                }
                this.f4019r.setColor(cVar.f4031a.m40393a(this, (CoordinatorLayout) view));
                this.f4019r.setAlpha(m40438a(Math.round(b * 255.0f), 0, 255));
                int save = canvas.save();
                if (view.isOpaque()) {
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), Region.Op.DIFFERENCE);
                }
                canvas.drawRect(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom(), this.f4019r);
                canvas.restoreToCount(save);
            }
        }
        return super.drawChild(canvas, view, j);
    }

    /* renamed from: a */
    final void m40439a(int i) {
        boolean z;
        int p = ViewCompat.m38953p(this);
        int size = this.f4014m.size();
        Rect e = m40403e();
        Rect e2 = m40403e();
        Rect e3 = m40403e();
        for (int i2 = 0; i2 < size; i2++) {
            View view = this.f4014m.get(i2);
            C0437c cVar = (C0437c) view.getLayoutParams();
            if (i != 0 || view.getVisibility() != 8) {
                for (int i3 = 0; i3 < i2; i3++) {
                    if (cVar.f4042l == this.f4014m.get(i3)) {
                        m40409c(view, p);
                    }
                }
                m40424a(view, true, e2);
                if (cVar.f4037g != 0 && !e2.isEmpty()) {
                    int a = GravityCompat.m38406a(cVar.f4037g, p);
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
                if (cVar.f4038h != 0 && view.getVisibility() == 0) {
                    m40427a(view, e, p);
                }
                if (i != 2) {
                    m40408c(view, e3);
                    if (!e3.equals(e2)) {
                        m40413b(view, e2);
                    }
                }
                for (int i6 = i2 + 1; i6 < size; i6++) {
                    View view2 = this.f4014m.get(i6);
                    C0437c cVar2 = (C0437c) view2.getLayoutParams();
                    Behavior b = cVar2.m40373b();
                    if (b != null && b.mo6087a(this, (CoordinatorLayout) view2, view)) {
                        if (i != 0 || !cVar2.m40364g()) {
                            if (i != 2) {
                                z = b.mo6079b(this, (CoordinatorLayout) view2, view);
                            } else {
                                b.m40387c(this, view2, view);
                                z = true;
                            }
                            if (i == 1) {
                                cVar2.m40374a(z);
                            }
                        } else {
                            cVar2.m40363h();
                        }
                    }
                }
            }
        }
        m40436a(e);
        m40436a(e2);
        m40436a(e3);
    }

    /* renamed from: a */
    private void m40427a(View view, Rect rect, int i) {
        boolean z;
        boolean z2;
        int width;
        int i2;
        int height;
        int i3;
        if (ViewCompat.m39035ag(view) && view.getWidth() > 0 && view.getHeight() > 0) {
            C0437c cVar = (C0437c) view.getLayoutParams();
            Behavior b = cVar.m40373b();
            Rect e = m40403e();
            Rect e2 = m40403e();
            e2.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            if (b == null || !b.mo17515a(this, (CoordinatorLayout) view, e)) {
                e.set(e2);
            } else if (!e2.contains(e)) {
                throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + e.toShortString() + " | Bounds:" + e2.toShortString());
            }
            m40436a(e2);
            if (e.isEmpty()) {
                m40436a(e);
                return;
            }
            int a = GravityCompat.m38406a(cVar.f4038h, i);
            if ((a & 48) != 48 || (i3 = (e.top - cVar.topMargin) - cVar.f4040j) >= rect.top) {
                z = false;
            } else {
                m40398f(view, rect.top - i3);
                z = true;
            }
            if ((a & 80) == 80 && (height = ((getHeight() - e.bottom) - cVar.bottomMargin) + cVar.f4040j) < rect.bottom) {
                m40398f(view, height - rect.bottom);
                z = true;
            }
            if (!z) {
                m40398f(view, 0);
            }
            if ((a & 3) != 3 || (i2 = (e.left - cVar.leftMargin) - cVar.f4039i) >= rect.left) {
                z2 = false;
            } else {
                m40400e(view, rect.left - i2);
                z2 = true;
            }
            if ((a & 5) == 5 && (width = ((getWidth() - e.right) - cVar.rightMargin) + cVar.f4039i) < rect.right) {
                m40400e(view, width - rect.right);
                z2 = true;
            }
            if (!z2) {
                m40400e(view, 0);
            }
            m40436a(e);
        }
    }

    /* renamed from: e */
    private void m40400e(View view, int i) {
        C0437c cVar = (C0437c) view.getLayoutParams();
        if (cVar.f4039i != i) {
            ViewCompat.m38954o(view, i - cVar.f4039i);
            cVar.f4039i = i;
        }
    }

    /* renamed from: f */
    private void m40398f(View view, int i) {
        C0437c cVar = (C0437c) view.getLayoutParams();
        if (cVar.f4040j != i) {
            ViewCompat.m38957n(view, i - cVar.f4040j);
            cVar.f4040j = i;
        }
    }

    /* renamed from: b */
    public void m40416b(@NonNull View view) {
        List c = this.f4015n.m40352c(view);
        if (!(c == null || c.isEmpty())) {
            for (int i = 0; i < c.size(); i++) {
                View view2 = (View) c.get(i);
                Behavior b = ((C0437c) view2.getLayoutParams()).m40373b();
                if (b != null) {
                    b.mo6079b(this, (CoordinatorLayout) view2, view);
                }
            }
        }
    }

    @NonNull
    /* renamed from: c */
    public List<View> m40410c(@NonNull View view) {
        List<View> d = this.f4015n.m40350d(view);
        this.f4017p.clear();
        if (d != null) {
            this.f4017p.addAll(d);
        }
        return this.f4017p;
    }

    @NonNull
    /* renamed from: d */
    public List<View> m40405d(@NonNull View view) {
        List c = this.f4015n.m40352c(view);
        this.f4017p.clear();
        if (c != null) {
            this.f4017p.addAll(c);
        }
        return this.f4017p;
    }

    @VisibleForTesting
    final List<View> getDependencySortedChildren() {
        m40399f();
        return Collections.unmodifiableList(this.f4014m);
    }

    /* renamed from: L_ */
    void m40441L_() {
        int childCount = getChildCount();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= childCount) {
                break;
            } else if (m40401e(getChildAt(i))) {
                z = true;
                break;
            } else {
                i++;
            }
        }
        if (z == this.f4026y) {
            return;
        }
        if (z) {
            m40418b();
        } else {
            m40440M_();
        }
    }

    /* renamed from: e */
    private boolean m40401e(View view) {
        return this.f4015n.m40349e(view);
    }

    /* renamed from: b */
    void m40418b() {
        if (this.f4021t) {
            if (this.f4025x == null) {
                this.f4025x = new ViewTreeObserver$OnPreDrawListenerC0438d();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f4025x);
        }
        this.f4026y = true;
    }

    /* renamed from: M_ */
    void m40440M_() {
        if (this.f4021t && this.f4025x != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f4025x);
        }
        this.f4026y = false;
    }

    /* renamed from: c */
    void m40409c(View view, int i) {
        Behavior b;
        C0437c cVar = (C0437c) view.getLayoutParams();
        if (cVar.f4041k != null) {
            Rect e = m40403e();
            Rect e2 = m40403e();
            Rect e3 = m40403e();
            m40428a(cVar.f4041k, e);
            boolean z = false;
            m40424a(view, false, e2);
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            m40429a(view, i, e, e3, cVar, measuredWidth, measuredHeight);
            if (!(e3.left == e2.left && e3.top == e2.top)) {
                z = true;
            }
            m40422a(cVar, e3, measuredWidth, measuredHeight);
            int i2 = e3.left - e2.left;
            int i3 = e3.top - e2.top;
            if (i2 != 0) {
                ViewCompat.m38954o(view, i2);
            }
            if (i3 != 0) {
                ViewCompat.m38957n(view, i3);
            }
            if (z && (b = cVar.m40373b()) != null) {
                b.mo6079b(this, (CoordinatorLayout) view, cVar.f4041k);
            }
            m40436a(e);
            m40436a(e2);
            m40436a(e3);
        }
    }

    /* renamed from: a */
    public boolean m40432a(@NonNull View view, int i, int i2) {
        Rect e = m40403e();
        m40428a(view, e);
        try {
            return e.contains(i, i2);
        } finally {
            m40436a(e);
        }
    }

    /* renamed from: a */
    public boolean m40426a(@NonNull View view, @NonNull View view2) {
        boolean z = false;
        if (view.getVisibility() != 0 || view2.getVisibility() != 0) {
            return false;
        }
        Rect e = m40403e();
        m40424a(view, view.getParent() != this, e);
        Rect e2 = m40403e();
        m40424a(view2, view2.getParent() != this, e2);
        try {
            if (e.left <= e2.right && e.top <= e2.bottom && e.right >= e2.left) {
                if (e.bottom >= e2.top) {
                    z = true;
                }
            }
            return z;
        } finally {
            m40436a(e);
            m40436a(e2);
        }
    }

    /* renamed from: a */
    public C0437c generateLayoutParams(AttributeSet attributeSet) {
        return new C0437c(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public C0437c generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof C0437c) {
            return new C0437c((C0437c) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new C0437c((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new C0437c(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public C0437c generateDefaultLayoutParams() {
        return new C0437c(-2, -2);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C0437c) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onStartNestedScroll(View view, View view2, int i) {
        return mo38294a(view, view2, i, 0);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: a */
    public boolean mo38294a(View view, View view2, int i, int i2) {
        int childCount = getChildCount();
        boolean z = false;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                C0437c cVar = (C0437c) childAt.getLayoutParams();
                Behavior b = cVar.m40373b();
                if (b != null) {
                    boolean a = b.mo6114a(this, (CoordinatorLayout) childAt, view, view2, i, i2);
                    z |= a;
                    cVar.m40381a(i2, a);
                } else {
                    cVar.m40381a(i2, false);
                }
            }
        }
        return z;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScrollAccepted(View view, View view2, int i) {
        mo38285b(view, view2, i, 0);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: b */
    public void mo38285b(View view, View view2, int i, int i2) {
        Behavior b;
        this.f4012D.m38319a(view, view2, i, i2);
        this.f4024w = view2;
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            C0437c cVar = (C0437c) childAt.getLayoutParams();
            if (cVar.m40368c(i2) && (b = cVar.m40373b()) != null) {
                b.m40389b(this, childAt, view, view2, i, i2);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onStopNestedScroll(View view) {
        mo38300a(view, 0);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: a */
    public void mo38300a(View view, int i) {
        this.f4012D.m38321a(view, i);
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            C0437c cVar = (C0437c) childAt.getLayoutParams();
            if (cVar.m40368c(i)) {
                Behavior b = cVar.m40373b();
                if (b != null) {
                    b.mo6116a(this, (CoordinatorLayout) childAt, view, i);
                }
                cVar.m40372b(i);
                cVar.m40363h();
            }
        }
        this.f4024w = null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        mo38298a(view, i, i2, i3, i4, 0);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: a */
    public void mo38298a(View view, int i, int i2, int i3, int i4, int i5) {
        Behavior b;
        int childCount = getChildCount();
        boolean z = false;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                C0437c cVar = (C0437c) childAt.getLayoutParams();
                if (cVar.m40368c(i5) && (b = cVar.m40373b()) != null) {
                    b.mo18058a(this, childAt, view, i, i2, i3, i4, i5);
                    z = true;
                }
            }
        }
        if (z) {
            m40439a(1);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        mo38296a(view, i, i2, iArr, 0);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: a */
    public void mo38296a(View view, int i, int i2, int[] iArr, int i3) {
        Behavior b;
        int childCount = getChildCount();
        boolean z = false;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                C0437c cVar = (C0437c) childAt.getLayoutParams();
                if (cVar.m40368c(i3) && (b = cVar.m40373b()) != null) {
                    int[] iArr2 = this.f4018q;
                    iArr2[1] = 0;
                    iArr2[0] = 0;
                    b.mo6115a(this, (CoordinatorLayout) childAt, view, i, i2, iArr2, i3);
                    if (i > 0) {
                        i4 = Math.max(i4, this.f4018q[0]);
                    } else {
                        i4 = Math.min(i4, this.f4018q[0]);
                    }
                    if (i2 > 0) {
                        i5 = Math.max(i5, this.f4018q[1]);
                    } else {
                        i5 = Math.min(i5, this.f4018q[1]);
                    }
                    z = true;
                }
            }
        }
        iArr[0] = i4;
        iArr[1] = i5;
        if (z) {
            m40439a(1);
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
                C0437c cVar = (C0437c) childAt.getLayoutParams();
                if (cVar.m40368c(0) && (b = cVar.m40373b()) != null) {
                    z2 |= b.m40392a(this, (CoordinatorLayout) childAt, view, f, f2, z);
                }
            }
        }
        if (z2) {
            m40439a(1);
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
                C0437c cVar = (C0437c) childAt.getLayoutParams();
                if (cVar.m40368c(0) && (b = cVar.m40373b()) != null) {
                    z |= b.mo6086a(this, (CoordinatorLayout) childAt, view, f, f2);
                }
            }
        }
        return z;
    }

    @Override // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return this.f4012D.m38323a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$d */
    /* loaded from: classes.dex */
    public class ViewTreeObserver$OnPreDrawListenerC0438d implements ViewTreeObserver.OnPreDrawListener {
        ViewTreeObserver$OnPreDrawListenerC0438d() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            CoordinatorLayout.this.m40439a(0);
            return true;
        }
    }

    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$e */
    /* loaded from: classes.dex */
    static class C0439e implements Comparator<View> {
        C0439e() {
        }

        /* renamed from: a */
        public int compare(View view, View view2) {
            float ai = ViewCompat.m39033ai(view);
            float ai2 = ViewCompat.m39033ai(view2);
            if (ai > ai2) {
                return -1;
            }
            return ai < ai2 ? 1 : 0;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class Behavior<V extends View> {
        @ColorInt
        /* renamed from: a */
        public int m40393a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v) {
            return ViewCompat.f5179s;
        }

        @NonNull
        /* renamed from: a */
        public WindowInsetsCompat m40391a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull WindowInsetsCompat anVar) {
            return anVar;
        }

        /* renamed from: a */
        public void m40396a() {
        }

        /* renamed from: a */
        public void mo16909a(@NonNull C0437c cVar) {
        }

        /* renamed from: a */
        public void mo17865a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull Parcelable parcelable) {
        }

        @Deprecated
        /* renamed from: a */
        public void mo6085a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, int i, int i2, int i3, int i4) {
        }

        @Deprecated
        /* renamed from: a */
        public void mo6084a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, int i, int i2, @NonNull int[] iArr) {
        }

        /* renamed from: a */
        public boolean mo6088a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, int i) {
            return false;
        }

        /* renamed from: a */
        public boolean mo17992a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, int i, int i2, int i3, int i4) {
            return false;
        }

        /* renamed from: a */
        public boolean mo17515a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull Rect rect) {
            return false;
        }

        /* renamed from: a */
        public boolean mo18026a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull Rect rect, boolean z) {
            return false;
        }

        /* renamed from: a */
        public boolean mo17172a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull MotionEvent motionEvent) {
            return false;
        }

        /* renamed from: a */
        public boolean mo6087a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view) {
            return false;
        }

        /* renamed from: a */
        public boolean mo6086a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, float f, float f2) {
            return false;
        }

        /* renamed from: a */
        public boolean m40392a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, float f, float f2, boolean z) {
            return false;
        }

        @Deprecated
        /* renamed from: a */
        public boolean mo6083a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, @NonNull View view2, int i) {
            return false;
        }

        @FloatRange(from = 0.0d, m43839to = 1.0d)
        /* renamed from: b */
        public float m40390b(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v) {
            return 0.0f;
        }

        @Deprecated
        /* renamed from: b */
        public void mo6078b(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, @NonNull View view2, int i) {
        }

        /* renamed from: b */
        public boolean mo16896b(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull MotionEvent motionEvent) {
            return false;
        }

        /* renamed from: b */
        public boolean mo6079b(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view) {
            return false;
        }

        /* renamed from: c */
        public void m40387c(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view) {
        }

        @Deprecated
        /* renamed from: d */
        public void mo6073d(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view) {
        }

        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
        }

        /* renamed from: c */
        public boolean m40388c(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v) {
            return m40390b(coordinatorLayout, v) > 0.0f;
        }

        /* renamed from: a */
        public static void m40394a(@NonNull View view, @Nullable Object obj) {
            ((C0437c) view.getLayoutParams()).f4044n = obj;
        }

        @Nullable
        /* renamed from: a */
        public static Object m40395a(@NonNull View view) {
            return ((C0437c) view.getLayoutParams()).f4044n;
        }

        /* renamed from: a */
        public boolean mo6114a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, @NonNull View view2, int i, int i2) {
            if (i2 == 0) {
                return mo6083a(coordinatorLayout, (CoordinatorLayout) v, view, view2, i);
            }
            return false;
        }

        /* renamed from: b */
        public void m40389b(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, @NonNull View view2, int i, int i2) {
            if (i2 == 0) {
                mo6078b(coordinatorLayout, v, view, view2, i);
            }
        }

        /* renamed from: a */
        public void mo6116a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, int i) {
            if (i == 0) {
                mo6073d(coordinatorLayout, v, view);
            }
        }

        /* renamed from: a */
        public void mo18058a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, int i, int i2, int i3, int i4, int i5) {
            if (i5 == 0) {
                mo6085a(coordinatorLayout, (CoordinatorLayout) v, view, i, i2, i3, i4);
            }
        }

        /* renamed from: a */
        public void mo6115a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, int i, int i2, @NonNull int[] iArr, int i3) {
            if (i3 == 0) {
                mo6084a(coordinatorLayout, (CoordinatorLayout) v, view, i, i2, iArr);
            }
        }

        @Nullable
        /* renamed from: d */
        public Parcelable mo17850d(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v) {
            return View.BaseSavedState.EMPTY_STATE;
        }
    }

    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$c */
    /* loaded from: classes.dex */
    public static class C0437c extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        Behavior f4031a;

        /* renamed from: b */
        boolean f4032b;

        /* renamed from: c */
        public int f4033c;

        /* renamed from: d */
        public int f4034d;

        /* renamed from: e */
        public int f4035e;

        /* renamed from: f */
        int f4036f;

        /* renamed from: g */
        public int f4037g;

        /* renamed from: h */
        public int f4038h;

        /* renamed from: i */
        int f4039i;

        /* renamed from: j */
        int f4040j;

        /* renamed from: k */
        View f4041k;

        /* renamed from: l */
        View f4042l;

        /* renamed from: m */
        final Rect f4043m;

        /* renamed from: n */
        Object f4044n;

        /* renamed from: o */
        private boolean f4045o;

        /* renamed from: p */
        private boolean f4046p;

        /* renamed from: q */
        private boolean f4047q;

        /* renamed from: r */
        private boolean f4048r;

        public C0437c(int i, int i2) {
            super(i, i2);
            this.f4032b = false;
            this.f4033c = 0;
            this.f4034d = 0;
            this.f4035e = -1;
            this.f4036f = -1;
            this.f4037g = 0;
            this.f4038h = 0;
            this.f4043m = new Rect();
        }

        C0437c(@NonNull Context context, @Nullable AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f4032b = false;
            this.f4033c = 0;
            this.f4034d = 0;
            this.f4035e = -1;
            this.f4036f = -1;
            this.f4037g = 0;
            this.f4038h = 0;
            this.f4043m = new Rect();
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0429R.styleable.CoordinatorLayout_Layout);
            this.f4033c = obtainStyledAttributes.getInteger(C0429R.styleable.CoordinatorLayout_Layout_android_layout_gravity, 0);
            this.f4036f = obtainStyledAttributes.getResourceId(C0429R.styleable.CoordinatorLayout_Layout_layout_anchor, -1);
            this.f4034d = obtainStyledAttributes.getInteger(C0429R.styleable.CoordinatorLayout_Layout_layout_anchorGravity, 0);
            this.f4035e = obtainStyledAttributes.getInteger(C0429R.styleable.CoordinatorLayout_Layout_layout_keyline, -1);
            this.f4037g = obtainStyledAttributes.getInt(C0429R.styleable.CoordinatorLayout_Layout_layout_insetEdge, 0);
            this.f4038h = obtainStyledAttributes.getInt(C0429R.styleable.CoordinatorLayout_Layout_layout_dodgeInsetEdges, 0);
            this.f4032b = obtainStyledAttributes.hasValue(C0429R.styleable.CoordinatorLayout_Layout_layout_behavior);
            if (this.f4032b) {
                this.f4031a = CoordinatorLayout.m40437a(context, attributeSet, obtainStyledAttributes.getString(C0429R.styleable.CoordinatorLayout_Layout_layout_behavior));
            }
            obtainStyledAttributes.recycle();
            Behavior behavior = this.f4031a;
            if (behavior != null) {
                behavior.mo16909a(this);
            }
        }

        public C0437c(C0437c cVar) {
            super((ViewGroup.MarginLayoutParams) cVar);
            this.f4032b = false;
            this.f4033c = 0;
            this.f4034d = 0;
            this.f4035e = -1;
            this.f4036f = -1;
            this.f4037g = 0;
            this.f4038h = 0;
            this.f4043m = new Rect();
        }

        public C0437c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f4032b = false;
            this.f4033c = 0;
            this.f4034d = 0;
            this.f4035e = -1;
            this.f4036f = -1;
            this.f4037g = 0;
            this.f4038h = 0;
            this.f4043m = new Rect();
        }

        public C0437c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f4032b = false;
            this.f4033c = 0;
            this.f4034d = 0;
            this.f4035e = -1;
            this.f4036f = -1;
            this.f4037g = 0;
            this.f4038h = 0;
            this.f4043m = new Rect();
        }

        @IdRes
        /* renamed from: a */
        public int m40383a() {
            return this.f4036f;
        }

        /* renamed from: a */
        public void m40382a(@IdRes int i) {
            m40362i();
            this.f4036f = i;
        }

        @Nullable
        /* renamed from: b */
        public Behavior m40373b() {
            return this.f4031a;
        }

        /* renamed from: a */
        public void m40377a(@Nullable Behavior behavior) {
            Behavior behavior2 = this.f4031a;
            if (behavior2 != behavior) {
                if (behavior2 != null) {
                    behavior2.m40396a();
                }
                this.f4031a = behavior;
                this.f4044n = null;
                this.f4032b = true;
                if (behavior != null) {
                    behavior.mo16909a(this);
                }
            }
        }

        /* renamed from: a */
        void m40380a(Rect rect) {
            this.f4043m.set(rect);
        }

        /* renamed from: c */
        Rect m40369c() {
            return this.f4043m;
        }

        /* renamed from: d */
        boolean m40367d() {
            return this.f4041k == null && this.f4036f != -1;
        }

        /* renamed from: e */
        boolean m40366e() {
            if (this.f4031a == null) {
                this.f4045o = false;
            }
            return this.f4045o;
        }

        /* renamed from: a */
        boolean m40376a(CoordinatorLayout coordinatorLayout, View view) {
            boolean z = this.f4045o;
            if (z) {
                return true;
            }
            Behavior behavior = this.f4031a;
            boolean c = (behavior != null ? behavior.m40388c(coordinatorLayout, view) : false) | z;
            this.f4045o = c;
            return c;
        }

        /* renamed from: f */
        void m40365f() {
            this.f4045o = false;
        }

        /* renamed from: b */
        void m40372b(int i) {
            m40381a(i, false);
        }

        /* renamed from: a */
        void m40381a(int i, boolean z) {
            switch (i) {
                case 0:
                    this.f4046p = z;
                    return;
                case 1:
                    this.f4047q = z;
                    return;
                default:
                    return;
            }
        }

        /* renamed from: c */
        boolean m40368c(int i) {
            switch (i) {
                case 0:
                    return this.f4046p;
                case 1:
                    return this.f4047q;
                default:
                    return false;
            }
        }

        /* renamed from: g */
        boolean m40364g() {
            return this.f4048r;
        }

        /* renamed from: a */
        void m40374a(boolean z) {
            this.f4048r = z;
        }

        /* renamed from: h */
        void m40363h() {
            this.f4048r = false;
        }

        /* renamed from: a */
        boolean m40375a(CoordinatorLayout coordinatorLayout, View view, View view2) {
            Behavior behavior;
            return view2 == this.f4042l || m40379a(view2, ViewCompat.m38953p(coordinatorLayout)) || ((behavior = this.f4031a) != null && behavior.mo6087a(coordinatorLayout, (CoordinatorLayout) view, view2));
        }

        /* renamed from: i */
        void m40362i() {
            this.f4042l = null;
            this.f4041k = null;
        }

        /* renamed from: b */
        View m40370b(CoordinatorLayout coordinatorLayout, View view) {
            if (this.f4036f == -1) {
                this.f4042l = null;
                this.f4041k = null;
                return null;
            }
            if (this.f4041k == null || !m40371b(view, coordinatorLayout)) {
                m40378a(view, coordinatorLayout);
            }
            return this.f4041k;
        }

        /* renamed from: a */
        private void m40378a(View view, CoordinatorLayout coordinatorLayout) {
            this.f4041k = coordinatorLayout.findViewById(this.f4036f);
            View view2 = this.f4041k;
            if (view2 != null) {
                if (view2 != coordinatorLayout) {
                    for (ViewParent parent = view2.getParent(); parent != coordinatorLayout && parent != null; parent = parent.getParent()) {
                        if (parent != view) {
                            if (parent instanceof View) {
                                view2 = (View) parent;
                            }
                        } else if (coordinatorLayout.isInEditMode()) {
                            this.f4042l = null;
                            this.f4041k = null;
                            return;
                        } else {
                            throw new IllegalStateException("Anchor must not be a descendant of the anchored view");
                        }
                    }
                    this.f4042l = view2;
                } else if (coordinatorLayout.isInEditMode()) {
                    this.f4042l = null;
                    this.f4041k = null;
                } else {
                    throw new IllegalStateException("View can not be anchored to the the parent CoordinatorLayout");
                }
            } else if (coordinatorLayout.isInEditMode()) {
                this.f4042l = null;
                this.f4041k = null;
            } else {
                throw new IllegalStateException("Could not find CoordinatorLayout descendant view with id " + coordinatorLayout.getResources().getResourceName(this.f4036f) + " to anchor view " + view);
            }
        }

        /* renamed from: b */
        private boolean m40371b(View view, CoordinatorLayout coordinatorLayout) {
            if (this.f4041k.getId() != this.f4036f) {
                return false;
            }
            View view2 = this.f4041k;
            for (ViewParent parent = view2.getParent(); parent != coordinatorLayout; parent = parent.getParent()) {
                if (parent == null || parent == view) {
                    this.f4042l = null;
                    this.f4041k = null;
                    return false;
                }
                if (parent instanceof View) {
                    view2 = (View) parent;
                }
            }
            this.f4042l = view2;
            return true;
        }

        /* renamed from: a */
        private boolean m40379a(View view, int i) {
            int a = GravityCompat.m38406a(((C0437c) view.getLayoutParams()).f4037g, i);
            return a != 0 && (GravityCompat.m38406a(this.f4038h, i) & a) == a;
        }
    }

    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$b */
    /* loaded from: classes.dex */
    private class ViewGroup$OnHierarchyChangeListenerC0436b implements ViewGroup.OnHierarchyChangeListener {
        ViewGroup$OnHierarchyChangeListenerC0436b() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            if (CoordinatorLayout.this.f4013i != null) {
                CoordinatorLayout.this.f4013i.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            CoordinatorLayout.this.m40439a(2);
            if (CoordinatorLayout.this.f4013i != null) {
                CoordinatorLayout.this.f4013i.onChildViewRemoved(view, view2);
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
        SparseArray<Parcelable> sparseArray = savedState.f4029a;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int id = childAt.getId();
            Behavior b = m40433a(childAt).m40373b();
            if (!(id == -1 || b == null || (parcelable2 = sparseArray.get(id)) == null)) {
                b.mo17865a(this, (CoordinatorLayout) childAt, parcelable2);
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
            Behavior b = ((C0437c) childAt.getLayoutParams()).m40373b();
            if (!(id == -1 || b == null || (d = b.mo17850d(this, childAt)) == null)) {
                sparseArray.append(id, d);
            }
        }
        savedState.f4029a = sparseArray;
        return savedState;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        Behavior b = ((C0437c) view.getLayoutParams()).m40373b();
        if (b == null || !b.mo18026a(this, (CoordinatorLayout) view, rect, z)) {
            return super.requestChildRectangleOnScreen(view, rect, z);
        }
        return true;
    }

    /* renamed from: g */
    private void m40397g() {
        if (Build.VERSION.SDK_INT >= 21) {
            if (ViewCompat.m39097U(this)) {
                if (this.f4011C == null) {
                    this.f4011C = new OnApplyWindowInsetsListener() { // from class: androidx.coordinatorlayout.widget.CoordinatorLayout.1
                        @Override // androidx.core.view.OnApplyWindowInsetsListener
                        public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat anVar) {
                            return CoordinatorLayout.this.m40421a(anVar);
                        }
                    };
                }
                ViewCompat.m39054a(this, this.f4011C);
                setSystemUiVisibility(1280);
                return;
            }
            ViewCompat.m39054a(this, (OnApplyWindowInsetsListener) null);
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
        SparseArray<Parcelable> f4029a;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            int readInt = parcel.readInt();
            int[] iArr = new int[readInt];
            parcel.readIntArray(iArr);
            Parcelable[] readParcelableArray = parcel.readParcelableArray(classLoader);
            this.f4029a = new SparseArray<>(readInt);
            for (int i = 0; i < readInt; i++) {
                this.f4029a.append(iArr[i], readParcelableArray[i]);
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            SparseArray<Parcelable> sparseArray = this.f4029a;
            int size = sparseArray != null ? sparseArray.size() : 0;
            parcel.writeInt(size);
            int[] iArr = new int[size];
            Parcelable[] parcelableArr = new Parcelable[size];
            for (int i2 = 0; i2 < size; i2++) {
                iArr[i2] = this.f4029a.keyAt(i2);
                parcelableArr[i2] = this.f4029a.valueAt(i2);
            }
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i);
        }
    }
}
