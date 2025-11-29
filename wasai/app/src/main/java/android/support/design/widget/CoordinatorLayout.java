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
import android.support.p009b.C0024a;
import android.support.p025v4.content.ContextCompat;
import android.support.p025v4.graphics.drawable.DrawableCompat;
import android.support.p025v4.p033f.C0357k;
import android.support.p025v4.p033f.ObjectsCompat;
import android.support.p025v4.view.AbsSavedState;
import android.support.p025v4.view.GravityCompat;
import android.support.p025v4.view.NestedScrollingParent2;
import android.support.p025v4.view.NestedScrollingParentHelper;
import android.support.p025v4.view.OnApplyWindowInsetsListener;
import android.support.p025v4.view.ViewCompat;
import android.support.p025v4.view.WindowInsetsCompat;
import android.support.p025v4.widget.C0511s;
import android.support.p025v4.widget.DirectedAcyclicGraph;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import com.tencent.imsdk.TIMImageElem;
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
    static final String f1164a;

    /* renamed from: b */
    static final Class<?>[] f1165b;

    /* renamed from: c */
    static final ThreadLocal<Map<String, Constructor<AbstractC0176b>>> f1166c;

    /* renamed from: d */
    static final Comparator<View> f1167d;

    /* renamed from: f */
    private static final C0357k.AbstractC0358a<Rect> f1168f;

    /* renamed from: e */
    ViewGroup.OnHierarchyChangeListener f1169e;

    /* renamed from: g */
    private final List<View> f1170g;

    /* renamed from: h */
    private final DirectedAcyclicGraph<View> f1171h;

    /* renamed from: i */
    private final List<View> f1172i;

    /* renamed from: j */
    private final List<View> f1173j;

    /* renamed from: k */
    private final int[] f1174k;

    /* renamed from: l */
    private Paint f1175l;

    /* renamed from: m */
    private boolean f1176m;

    /* renamed from: n */
    private boolean f1177n;

    /* renamed from: o */
    private int[] f1178o;

    /* renamed from: p */
    private View f1179p;

    /* renamed from: q */
    private View f1180q;

    /* renamed from: r */
    private ViewTreeObserver$OnPreDrawListenerC0180f f1181r;

    /* renamed from: s */
    private boolean f1182s;

    /* renamed from: t */
    private WindowInsetsCompat f1183t;

    /* renamed from: u */
    private boolean f1184u;

    /* renamed from: v */
    private Drawable f1185v;

    /* renamed from: w */
    private OnApplyWindowInsetsListener f1186w;

    /* renamed from: x */
    private final NestedScrollingParentHelper f1187x;

    /* renamed from: android.support.design.widget.CoordinatorLayout$a */
    /* loaded from: classes.dex */
    public interface AbstractC0175a {
        AbstractC0176b getBehavior();
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Deprecated
    /* renamed from: android.support.design.widget.CoordinatorLayout$c */
    /* loaded from: classes.dex */
    public @interface AbstractC0177c {
        /* renamed from: a */
        Class<? extends AbstractC0176b> m25252a();
    }

    /* renamed from: a */
    private static int m25315a(int i, int i2, int i3) {
        return i < i2 ? i2 : i > i3 ? i3 : i;
    }

    /* renamed from: c */
    private static int m25287c(int i) {
        if ((i & 7) == 0) {
            i |= 8388611;
        }
        return (i & 112) == 0 ? i | 48 : i;
    }

    /* renamed from: d */
    private static int m25283d(int i) {
        if (i == 0) {
            return 8388661;
        }
        return i;
    }

    /* renamed from: e */
    private static int m25279e(int i) {
        if (i == 0) {
            return 17;
        }
        return i;
    }

    static {
        Package r0 = CoordinatorLayout.class.getPackage();
        f1164a = r0 != null ? r0.getName() : null;
        if (Build.VERSION.SDK_INT >= 21) {
            f1167d = new C0183h();
        } else {
            f1167d = null;
        }
        f1165b = new Class[]{Context.class, AttributeSet.class};
        f1166c = new ThreadLocal<>();
        f1168f = new C0357k.C0360c(12);
    }

    /* renamed from: e */
    private static Rect m25280e() {
        Rect a = f1168f.mo11247a();
        return a == null ? new Rect() : a;
    }

    /* renamed from: a */
    private static void m25313a(Rect rect) {
        rect.setEmpty();
        f1168f.mo11246a(rect);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C0024a.C0025a.coordinatorLayoutStyle);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray typedArray;
        this.f1170g = new ArrayList();
        this.f1171h = new DirectedAcyclicGraph<>();
        this.f1172i = new ArrayList();
        this.f1173j = new ArrayList();
        this.f1174k = new int[2];
        this.f1187x = new NestedScrollingParentHelper(this);
        if (i == 0) {
            typedArray = context.obtainStyledAttributes(attributeSet, C0024a.C0027c.CoordinatorLayout, 0, C0024a.C0026b.Widget_Support_CoordinatorLayout);
        } else {
            typedArray = context.obtainStyledAttributes(attributeSet, C0024a.C0027c.CoordinatorLayout, i, 0);
        }
        int resourceId = typedArray.getResourceId(C0024a.C0027c.CoordinatorLayout_keylines, 0);
        if (resourceId != 0) {
            Resources resources = context.getResources();
            this.f1178o = resources.getIntArray(resourceId);
            float f = resources.getDisplayMetrics().density;
            int length = this.f1178o.length;
            for (int i2 = 0; i2 < length; i2++) {
                int[] iArr = this.f1178o;
                iArr[i2] = (int) (iArr[i2] * f);
            }
        }
        this.f1185v = typedArray.getDrawable(C0024a.C0027c.CoordinatorLayout_statusBarBackground);
        typedArray.recycle();
        m25274g();
        super.setOnHierarchyChangeListener(new ViewGroup$OnHierarchyChangeListenerC0178d());
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f1169e = onHierarchyChangeListener;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m25296a(false);
        if (this.f1182s) {
            if (this.f1181r == null) {
                this.f1181r = new ViewTreeObserver$OnPreDrawListenerC0180f();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f1181r);
        }
        if (this.f1183t == null && ViewCompat.m23658p(this)) {
            ViewCompat.m23659o(this);
        }
        this.f1177n = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m25296a(false);
        if (this.f1182s && this.f1181r != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f1181r);
        }
        View view = this.f1180q;
        if (view != null) {
            onStopNestedScroll(view);
        }
        this.f1177n = false;
    }

    public void setStatusBarBackground(Drawable drawable) {
        Drawable drawable2 = this.f1185v;
        if (drawable2 != drawable) {
            Drawable drawable3 = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            if (drawable != null) {
                drawable3 = drawable.mutate();
            }
            this.f1185v = drawable3;
            Drawable drawable4 = this.f1185v;
            if (drawable4 != null) {
                if (drawable4.isStateful()) {
                    this.f1185v.setState(getDrawableState());
                }
                DrawableCompat.m24193b(this.f1185v, ViewCompat.m23671f(this));
                this.f1185v.setVisible(getVisibility() == 0, false);
                this.f1185v.setCallback(this);
            }
            ViewCompat.m23675d(this);
        }
    }

    public Drawable getStatusBarBackground() {
        return this.f1185v;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f1185v;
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
        return super.verifyDrawable(drawable) || drawable == this.f1185v;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.f1185v;
        if (drawable != null && drawable.isVisible() != z) {
            this.f1185v.setVisible(z, false);
        }
    }

    public void setStatusBarBackgroundResource(int i) {
        setStatusBarBackground(i != 0 ? ContextCompat.m24404a(getContext(), i) : null);
    }

    public void setStatusBarBackgroundColor(int i) {
        setStatusBarBackground(new ColorDrawable(i));
    }

    /* renamed from: a */
    final WindowInsetsCompat m25311a(WindowInsetsCompat adVar) {
        if (ObjectsCompat.m24269a(this.f1183t, adVar)) {
            return adVar;
        }
        this.f1183t = adVar;
        boolean z = true;
        this.f1184u = adVar != null && adVar.m23768b() > 0;
        if (this.f1184u || getBackground() != null) {
            z = false;
        }
        setWillNotDraw(z);
        WindowInsetsCompat b = m25293b(adVar);
        requestLayout();
        return b;
    }

    public final WindowInsetsCompat getLastWindowInsets() {
        return this.f1183t;
    }

    /* renamed from: a */
    private void m25296a(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            AbstractC0176b b = ((C0179e) childAt.getLayoutParams()).m25241b();
            if (b != null) {
                long uptimeMillis = SystemClock.uptimeMillis();
                MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z) {
                    b.mo24997b(this, (CoordinatorLayout) childAt, obtain);
                } else {
                    b.mo25001a(this, (CoordinatorLayout) childAt, obtain);
                }
                obtain.recycle();
            }
        }
        for (int i2 = 0; i2 < childCount; i2++) {
            ((C0179e) getChildAt(i2).getLayoutParams()).m25234f();
        }
        this.f1179p = null;
        this.f1176m = false;
    }

    /* renamed from: a */
    private void m25297a(List<View> list) {
        list.clear();
        boolean isChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i = childCount - 1; i >= 0; i--) {
            list.add(getChildAt(isChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i) : i));
        }
        Comparator<View> comparator = f1167d;
        if (comparator != null) {
            Collections.sort(list, comparator);
        }
    }

    /* renamed from: a */
    private boolean m25309a(MotionEvent motionEvent, int i) {
        int actionMasked = motionEvent.getActionMasked();
        List<View> list = this.f1172i;
        m25297a(list);
        int size = list.size();
        MotionEvent motionEvent2 = null;
        boolean z = false;
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            View view = list.get(i2);
            C0179e eVar = (C0179e) view.getLayoutParams();
            AbstractC0176b b = eVar.m25241b();
            if (!(z || z2) || actionMasked == 0) {
                if (!z && b != null) {
                    switch (i) {
                        case 0:
                            z = b.mo24997b(this, (CoordinatorLayout) view, motionEvent);
                            break;
                        case 1:
                            z = b.mo25001a(this, (CoordinatorLayout) view, motionEvent);
                            break;
                    }
                    if (z) {
                        this.f1179p = view;
                    }
                }
                boolean e = eVar.m25235e();
                boolean a = eVar.m25246a(this, view);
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
                        b.mo24997b(this, (CoordinatorLayout) view, motionEvent2);
                        continue;
                    case 1:
                        b.mo25001a(this, (CoordinatorLayout) view, motionEvent2);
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
            m25296a(true);
        }
        boolean a = m25309a(motionEvent, 0);
        if (actionMasked == 1 || actionMasked == 3) {
            m25296a(true);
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
            android.view.View r3 = r0.f1179p
            r4 = 1
            r5 = 0
            if (r3 != 0) goto L_0x0017
            boolean r3 = r0.m25309a(r1, r4)
            if (r3 == 0) goto L_0x0015
            goto L_0x0018
        L_0x0015:
            r6 = 0
            goto L_0x002e
        L_0x0017:
            r3 = 0
        L_0x0018:
            android.view.View r6 = r0.f1179p
            android.view.ViewGroup$LayoutParams r6 = r6.getLayoutParams()
            android.support.design.widget.CoordinatorLayout$e r6 = (android.support.design.widget.CoordinatorLayout.C0179e) r6
            android.support.design.widget.CoordinatorLayout$b r6 = r6.m25241b()
            if (r6 == 0) goto L_0x002d
            android.view.View r7 = r0.f1179p
            boolean r6 = r6.mo25001a(r0, r7, r1)
            goto L_0x002e
        L_0x002d:
            r6 = 0
        L_0x002e:
            android.view.View r7 = r0.f1179p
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
            r0.m25296a(r5)
        L_0x0059:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.design.widget.CoordinatorLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        if (z && !this.f1176m) {
            m25296a(false);
            this.f1176m = true;
        }
    }

    /* renamed from: b */
    private int m25294b(int i) {
        int[] iArr = this.f1178o;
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

    /* renamed from: a */
    static AbstractC0176b m25314a(Context context, AttributeSet attributeSet, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith(".")) {
            str = context.getPackageName() + str;
        } else if (str.indexOf(46) < 0 && !TextUtils.isEmpty(f1164a)) {
            str = f1164a + '.' + str;
        }
        try {
            Map<String, Constructor<AbstractC0176b>> map = f1166c.get();
            if (map == null) {
                map = new HashMap<>();
                f1166c.set(map);
            }
            Constructor<AbstractC0176b> constructor = map.get(str);
            if (constructor == null) {
                constructor = context.getClassLoader().loadClass(str).getConstructor(f1165b);
                constructor.setAccessible(true);
                map.put(str, constructor);
            }
            return (AbstractC0176b) constructor.newInstance(context, attributeSet);
        } catch (Exception e) {
            throw new RuntimeException("Could not inflate Behavior subclass " + str, e);
        }
    }

    /* renamed from: a */
    C0179e m25308a(View view) {
        C0179e eVar = (C0179e) view.getLayoutParams();
        if (!eVar.f1191b) {
            if (view instanceof AbstractC0175a) {
                AbstractC0176b behavior = ((AbstractC0175a) view).getBehavior();
                if (behavior == null) {
                    Log.e("CoordinatorLayout", "Attached behavior class is null");
                }
                eVar.m25247a(behavior);
                eVar.f1191b = true;
            } else {
                AbstractC0177c cVar = null;
                for (Class<?> cls = view.getClass(); cls != null; cls = cls.getSuperclass()) {
                    cVar = (AbstractC0177c) cls.getAnnotation(AbstractC0177c.class);
                    if (cVar != null) {
                        break;
                    }
                }
                if (cVar != null) {
                    try {
                        eVar.m25247a((AbstractC0176b) cVar.m25252a().getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
                    } catch (Exception e) {
                        Log.e("CoordinatorLayout", "Default behavior class " + cVar.m25252a().getName() + " could not be instantiated. Did you forget a default constructor?", e);
                    }
                }
                eVar.f1191b = true;
            }
        }
        return eVar;
    }

    /* renamed from: f */
    private void m25276f() {
        this.f1170g.clear();
        this.f1171h.m23537a();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            C0179e a = m25308a(childAt);
            a.m25239b(this, childAt);
            this.f1171h.m23536a((DirectedAcyclicGraph<View>) childAt);
            for (int i2 = 0; i2 < childCount; i2++) {
                if (i2 != i) {
                    View childAt2 = getChildAt(i2);
                    if (a.m25245a(this, childAt, childAt2)) {
                        if (!this.f1171h.m23531b(childAt2)) {
                            this.f1171h.m23536a((DirectedAcyclicGraph<View>) childAt2);
                        }
                        this.f1171h.m23535a(childAt2, childAt);
                    }
                }
            }
        }
        this.f1170g.addAll(this.f1171h.m23532b());
        Collections.reverse(this.f1170g);
    }

    /* renamed from: a */
    void m25302a(View view, Rect rect) {
        C0511s.m23390b(this, view, rect);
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
    public void m25305a(View view, int i, int i2, int i3, int i4) {
        measureChildWithMargins(view, i, i2, i3, i4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x011b, code lost:
        if (r0.mo24992a(r30, (android.support.design.widget.CoordinatorLayout) r20, r11, r21, r23, 0) == false) goto L_0x012a;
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
        throw new UnsupportedOperationException("Method not decompiled: android.support.design.widget.CoordinatorLayout.onMeasure(int, int):void");
    }

    /* renamed from: b */
    private WindowInsetsCompat m25293b(WindowInsetsCompat adVar) {
        AbstractC0176b b;
        if (adVar.m23765e()) {
            return adVar;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (ViewCompat.m23658p(childAt) && (b = ((C0179e) childAt.getLayoutParams()).m25241b()) != null) {
                adVar = b.m25271a(this, (CoordinatorLayout) childAt, adVar);
                if (adVar.m23765e()) {
                    break;
                }
            }
        }
        return adVar;
    }

    /* renamed from: a */
    public void m25307a(View view, int i) {
        C0179e eVar = (C0179e) view.getLayoutParams();
        if (eVar.m25236d()) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        } else if (eVar.f1200k != null) {
            m25300a(view, eVar.f1200k, i);
        } else if (eVar.f1194e >= 0) {
            m25290b(view, eVar.f1194e, i);
        } else {
            m25281d(view, i);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        AbstractC0176b b;
        int f = ViewCompat.m23671f(this);
        int size = this.f1170g.size();
        for (int i5 = 0; i5 < size; i5++) {
            View view = this.f1170g.get(i5);
            if (view.getVisibility() != 8 && ((b = ((C0179e) view.getLayoutParams()).m25241b()) == null || !b.mo24943a(this, (CoordinatorLayout) view, f))) {
                m25307a(view, f);
            }
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f1184u && this.f1185v != null) {
            WindowInsetsCompat adVar = this.f1183t;
            int b = adVar != null ? adVar.m23768b() : 0;
            if (b > 0) {
                this.f1185v.setBounds(0, 0, getWidth(), b);
                this.f1185v.draw(canvas);
            }
        }
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z) {
        super.setFitsSystemWindows(z);
        m25274g();
    }

    /* renamed from: b */
    void m25289b(View view, Rect rect) {
        ((C0179e) view.getLayoutParams()).m25248a(rect);
    }

    /* renamed from: c */
    void m25285c(View view, Rect rect) {
        rect.set(((C0179e) view.getLayoutParams()).m25237c());
    }

    /* renamed from: a */
    void m25299a(View view, boolean z, Rect rect) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z) {
            m25302a(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    /* renamed from: a */
    private void m25303a(View view, int i, Rect rect, Rect rect2, C0179e eVar, int i2, int i3) {
        int i4;
        int i5;
        int a = GravityCompat.m23753a(m25279e(eVar.f1192c), i);
        int a2 = GravityCompat.m23753a(m25287c(eVar.f1193d), i);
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
    private void m25312a(C0179e eVar, Rect rect, int i, int i2) {
        int width = getWidth();
        int height = getHeight();
        int max = Math.max(getPaddingLeft() + eVar.leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i) - eVar.rightMargin));
        int max2 = Math.max(getPaddingTop() + eVar.topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i2) - eVar.bottomMargin));
        rect.set(max, max2, i + max, i2 + max2);
    }

    /* renamed from: a */
    void m25304a(View view, int i, Rect rect, Rect rect2) {
        C0179e eVar = (C0179e) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        m25303a(view, i, rect, rect2, eVar, measuredWidth, measuredHeight);
        m25312a(eVar, rect2, measuredWidth, measuredHeight);
    }

    /* renamed from: a */
    private void m25300a(View view, View view2, int i) {
        Rect e = m25280e();
        Rect e2 = m25280e();
        try {
            m25302a(view2, e);
            m25304a(view, i, e, e2);
            view.layout(e2.left, e2.top, e2.right, e2.bottom);
        } finally {
            m25313a(e);
            m25313a(e2);
        }
    }

    /* renamed from: b */
    private void m25290b(View view, int i, int i2) {
        C0179e eVar = (C0179e) view.getLayoutParams();
        int a = GravityCompat.m23753a(m25283d(eVar.f1192c), i2);
        int i3 = a & 7;
        int i4 = a & 112;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (i2 == 1) {
            i = width - i;
        }
        int b = m25294b(i) - measuredWidth;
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

    /* renamed from: d */
    private void m25281d(View view, int i) {
        C0179e eVar = (C0179e) view.getLayoutParams();
        Rect e = m25280e();
        e.set(getPaddingLeft() + eVar.leftMargin, getPaddingTop() + eVar.topMargin, (getWidth() - getPaddingRight()) - eVar.rightMargin, (getHeight() - getPaddingBottom()) - eVar.bottomMargin);
        if (this.f1183t != null && ViewCompat.m23658p(this) && !ViewCompat.m23658p(view)) {
            e.left += this.f1183t.m23772a();
            e.top += this.f1183t.m23768b();
            e.right -= this.f1183t.m23767c();
            e.bottom -= this.f1183t.m23766d();
        }
        Rect e2 = m25280e();
        GravityCompat.m23752a(m25287c(eVar.f1192c), view.getMeasuredWidth(), view.getMeasuredHeight(), e, e2, i);
        view.layout(e2.left, e2.top, e2.right, e2.bottom);
        m25313a(e);
        m25313a(e2);
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        C0179e eVar = (C0179e) view.getLayoutParams();
        if (eVar.f1190a != null) {
            float d = eVar.f1190a.m25255d(this, view);
            if (d > 0.0f) {
                if (this.f1175l == null) {
                    this.f1175l = new Paint();
                }
                this.f1175l.setColor(eVar.f1190a.m25257c(this, view));
                this.f1175l.setAlpha(m25315a(Math.round(d * 255.0f), 0, (int) TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN));
                int save = canvas.save();
                if (view.isOpaque()) {
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), Region.Op.DIFFERENCE);
                }
                canvas.drawRect(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom(), this.f1175l);
                canvas.restoreToCount(save);
            }
        }
        return super.drawChild(canvas, view, j);
    }

    /* renamed from: a */
    final void m25316a(int i) {
        boolean z;
        int f = ViewCompat.m23671f(this);
        int size = this.f1170g.size();
        Rect e = m25280e();
        Rect e2 = m25280e();
        Rect e3 = m25280e();
        for (int i2 = 0; i2 < size; i2++) {
            View view = this.f1170g.get(i2);
            C0179e eVar = (C0179e) view.getLayoutParams();
            if (i != 0 || view.getVisibility() != 8) {
                for (int i3 = 0; i3 < i2; i3++) {
                    if (eVar.f1201l == this.f1170g.get(i3)) {
                        m25291b(view, f);
                    }
                }
                m25299a(view, true, e2);
                if (eVar.f1196g != 0 && !e2.isEmpty()) {
                    int a = GravityCompat.m23753a(eVar.f1196g, f);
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
                if (eVar.f1197h != 0 && view.getVisibility() == 0) {
                    m25301a(view, e, f);
                }
                if (i != 2) {
                    m25285c(view, e3);
                    if (!e3.equals(e2)) {
                        m25289b(view, e2);
                    }
                }
                for (int i6 = i2 + 1; i6 < size; i6++) {
                    View view2 = this.f1170g.get(i6);
                    C0179e eVar2 = (C0179e) view2.getLayoutParams();
                    AbstractC0176b b = eVar2.m25241b();
                    if (b != null && b.mo3536a(this, (CoordinatorLayout) view2, view)) {
                        if (i != 0 || !eVar2.m25233g()) {
                            if (i != 2) {
                                z = b.mo3534b(this, (CoordinatorLayout) view2, view);
                            } else {
                                b.m25256c(this, view2, view);
                                z = true;
                            }
                            if (i == 1) {
                                eVar2.m25242a(z);
                            }
                        } else {
                            eVar2.m25232h();
                        }
                    }
                }
            }
        }
        m25313a(e);
        m25313a(e2);
        m25313a(e3);
    }

    /* renamed from: a */
    private void m25301a(View view, Rect rect, int i) {
        boolean z;
        boolean z2;
        int width;
        int i2;
        int height;
        int i3;
        if (ViewCompat.m23651w(view) && view.getWidth() > 0 && view.getHeight() > 0) {
            C0179e eVar = (C0179e) view.getLayoutParams();
            AbstractC0176b b = eVar.m25241b();
            Rect e = m25280e();
            Rect e2 = m25280e();
            e2.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            if (b == null || !b.mo25207a(this, (CoordinatorLayout) view, e)) {
                e.set(e2);
            } else if (!e2.contains(e)) {
                throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + e.toShortString() + " | Bounds:" + e2.toShortString());
            }
            m25313a(e2);
            if (e.isEmpty()) {
                m25313a(e);
                return;
            }
            int a = GravityCompat.m23753a(eVar.f1197h, i);
            if ((a & 48) != 48 || (i3 = (e.top - eVar.topMargin) - eVar.f1199j) >= rect.top) {
                z = false;
            } else {
                m25275f(view, rect.top - i3);
                z = true;
            }
            if ((a & 80) == 80 && (height = ((getHeight() - e.bottom) - eVar.bottomMargin) + eVar.f1199j) < rect.bottom) {
                m25275f(view, height - rect.bottom);
                z = true;
            }
            if (!z) {
                m25275f(view, 0);
            }
            if ((a & 3) != 3 || (i2 = (e.left - eVar.leftMargin) - eVar.f1198i) >= rect.left) {
                z2 = false;
            } else {
                m25277e(view, rect.left - i2);
                z2 = true;
            }
            if ((a & 5) == 5 && (width = ((getWidth() - e.right) - eVar.rightMargin) + eVar.f1198i) < rect.right) {
                m25277e(view, width - rect.right);
                z2 = true;
            }
            if (!z2) {
                m25277e(view, 0);
            }
            m25313a(e);
        }
    }

    /* renamed from: e */
    private void m25277e(View view, int i) {
        C0179e eVar = (C0179e) view.getLayoutParams();
        if (eVar.f1198i != i) {
            ViewCompat.m23670f(view, i - eVar.f1198i);
            eVar.f1198i = i;
        }
    }

    /* renamed from: f */
    private void m25275f(View view, int i) {
        C0179e eVar = (C0179e) view.getLayoutParams();
        if (eVar.f1199j != i) {
            ViewCompat.m23672e(view, i - eVar.f1199j);
            eVar.f1199j = i;
        }
    }

    /* renamed from: b */
    public void m25292b(View view) {
        List c = this.f1171h.m23529c(view);
        if (!(c == null || c.isEmpty())) {
            for (int i = 0; i < c.size(); i++) {
                View view2 = (View) c.get(i);
                AbstractC0176b b = ((C0179e) view2.getLayoutParams()).m25241b();
                if (b != null) {
                    b.mo3534b(this, (CoordinatorLayout) view2, view);
                }
            }
        }
    }

    /* renamed from: c */
    public List<View> m25286c(View view) {
        List<View> d = this.f1171h.m23528d(view);
        this.f1173j.clear();
        if (d != null) {
            this.f1173j.addAll(d);
        }
        return this.f1173j;
    }

    /* renamed from: d */
    public List<View> m25282d(View view) {
        List c = this.f1171h.m23529c(view);
        this.f1173j.clear();
        if (c != null) {
            this.f1173j.addAll(c);
        }
        return this.f1173j;
    }

    final List<View> getDependencySortedChildren() {
        m25276f();
        return Collections.unmodifiableList(this.f1170g);
    }

    /* renamed from: a */
    void m25317a() {
        int childCount = getChildCount();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= childCount) {
                break;
            } else if (m25278e(getChildAt(i))) {
                z = true;
                break;
            } else {
                i++;
            }
        }
        if (z == this.f1182s) {
            return;
        }
        if (z) {
            m25295b();
        } else {
            m25288c();
        }
    }

    /* renamed from: e */
    private boolean m25278e(View view) {
        return this.f1171h.m23527e(view);
    }

    /* renamed from: b */
    void m25295b() {
        if (this.f1177n) {
            if (this.f1181r == null) {
                this.f1181r = new ViewTreeObserver$OnPreDrawListenerC0180f();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f1181r);
        }
        this.f1182s = true;
    }

    /* renamed from: c */
    void m25288c() {
        if (this.f1177n && this.f1181r != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f1181r);
        }
        this.f1182s = false;
    }

    /* renamed from: b */
    void m25291b(View view, int i) {
        AbstractC0176b b;
        C0179e eVar = (C0179e) view.getLayoutParams();
        if (eVar.f1200k != null) {
            Rect e = m25280e();
            Rect e2 = m25280e();
            Rect e3 = m25280e();
            m25302a(eVar.f1200k, e);
            boolean z = false;
            m25299a(view, false, e2);
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            m25303a(view, i, e, e3, eVar, measuredWidth, measuredHeight);
            if (!(e3.left == e2.left && e3.top == e2.top)) {
                z = true;
            }
            m25312a(eVar, e3, measuredWidth, measuredHeight);
            int i2 = e3.left - e2.left;
            int i3 = e3.top - e2.top;
            if (i2 != 0) {
                ViewCompat.m23670f(view, i2);
            }
            if (i3 != 0) {
                ViewCompat.m23672e(view, i3);
            }
            if (z && (b = eVar.m25241b()) != null) {
                b.mo3534b(this, (CoordinatorLayout) view, eVar.f1200k);
            }
            m25313a(e);
            m25313a(e2);
            m25313a(e3);
        }
    }

    /* renamed from: a */
    public boolean m25306a(View view, int i, int i2) {
        Rect e = m25280e();
        m25302a(view, e);
        try {
            return e.contains(i, i2);
        } finally {
            m25313a(e);
        }
    }

    /* renamed from: a */
    public C0179e generateLayoutParams(AttributeSet attributeSet) {
        return new C0179e(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public C0179e generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof C0179e) {
            return new C0179e((C0179e) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new C0179e((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new C0179e(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public C0179e generateDefaultLayoutParams() {
        return new C0179e(-2, -2);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C0179e) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p025v4.view.NestedScrollingParent
    public boolean onStartNestedScroll(View view, View view2, int i) {
        return mo23599a(view, view2, i, 0);
    }

    @Override // android.support.p025v4.view.NestedScrollingParent2
    /* renamed from: a */
    public boolean mo23599a(View view, View view2, int i, int i2) {
        int childCount = getChildCount();
        boolean z = false;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                C0179e eVar = (C0179e) childAt.getLayoutParams();
                AbstractC0176b b = eVar.m25241b();
                if (b != null) {
                    boolean a = b.mo25262a(this, (CoordinatorLayout) childAt, view, view2, i, i2);
                    z |= a;
                    eVar.m25249a(i2, a);
                } else {
                    eVar.m25249a(i2, false);
                }
            }
        }
        return z;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p025v4.view.NestedScrollingParent
    public void onNestedScrollAccepted(View view, View view2, int i) {
        mo23592b(view, view2, i, 0);
    }

    @Override // android.support.p025v4.view.NestedScrollingParent2
    /* renamed from: b */
    public void mo23592b(View view, View view2, int i, int i2) {
        AbstractC0176b b;
        this.f1187x.m23710a(view, view2, i, i2);
        this.f1180q = view2;
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            C0179e eVar = (C0179e) childAt.getLayoutParams();
            if (eVar.m25240b(i2) && (b = eVar.m25241b()) != null) {
                b.m25259b(this, childAt, view, view2, i, i2);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p025v4.view.NestedScrollingParent
    public void onStopNestedScroll(View view) {
        mo23588c(view, 0);
    }

    @Override // android.support.p025v4.view.NestedScrollingParent2
    /* renamed from: c */
    public void mo23588c(View view, int i) {
        this.f1187x.m23712a(view, i);
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            C0179e eVar = (C0179e) childAt.getLayoutParams();
            if (eVar.m25240b(i)) {
                AbstractC0176b b = eVar.m25241b();
                if (b != null) {
                    b.mo25268a(this, (CoordinatorLayout) childAt, view, i);
                }
                eVar.m25250a(i);
                eVar.m25232h();
            }
        }
        this.f1180q = null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p025v4.view.NestedScrollingParent
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        mo23602a(view, i, i2, i3, i4, 0);
    }

    @Override // android.support.p025v4.view.NestedScrollingParent2
    /* renamed from: a */
    public void mo23602a(View view, int i, int i2, int i3, int i4, int i5) {
        AbstractC0176b b;
        int childCount = getChildCount();
        boolean z = false;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                C0179e eVar = (C0179e) childAt.getLayoutParams();
                if (eVar.m25240b(i5) && (b = eVar.m25241b()) != null) {
                    b.mo25266a(this, childAt, view, i, i2, i3, i4, i5);
                    z = true;
                }
            }
        }
        if (z) {
            m25316a(1);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p025v4.view.NestedScrollingParent
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        mo23601a(view, i, i2, iArr, 0);
    }

    @Override // android.support.p025v4.view.NestedScrollingParent2
    /* renamed from: a */
    public void mo23601a(View view, int i, int i2, int[] iArr, int i3) {
        AbstractC0176b b;
        int childCount = getChildCount();
        boolean z = false;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                C0179e eVar = (C0179e) childAt.getLayoutParams();
                if (eVar.m25240b(i3) && (b = eVar.m25241b()) != null) {
                    int[] iArr2 = this.f1174k;
                    iArr2[1] = 0;
                    iArr2[0] = 0;
                    b.mo25264a(this, (CoordinatorLayout) childAt, view, i, i2, iArr2, i3);
                    if (i > 0) {
                        i4 = Math.max(i4, this.f1174k[0]);
                    } else {
                        i4 = Math.min(i4, this.f1174k[0]);
                    }
                    if (i2 > 0) {
                        i5 = Math.max(i5, this.f1174k[1]);
                    } else {
                        i5 = Math.min(i5, this.f1174k[1]);
                    }
                    z = true;
                }
            }
        }
        iArr[0] = i4;
        iArr[1] = i5;
        if (z) {
            m25316a(1);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p025v4.view.NestedScrollingParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        AbstractC0176b b;
        int childCount = getChildCount();
        boolean z2 = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() != 8) {
                C0179e eVar = (C0179e) childAt.getLayoutParams();
                if (eVar.m25240b(0) && (b = eVar.m25241b()) != null) {
                    z2 |= b.m25269a(this, (CoordinatorLayout) childAt, view, f, f2, z);
                }
            }
        }
        if (z2) {
            m25316a(1);
        }
        return z2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p025v4.view.NestedScrollingParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        AbstractC0176b b;
        int childCount = getChildCount();
        boolean z = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() != 8) {
                C0179e eVar = (C0179e) childAt.getLayoutParams();
                if (eVar.m25240b(0) && (b = eVar.m25241b()) != null) {
                    z |= b.mo25270a(this, (CoordinatorLayout) childAt, view, f, f2);
                }
            }
        }
        return z;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f1187x.m23714a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: android.support.design.widget.CoordinatorLayout$f */
    /* loaded from: classes.dex */
    public class ViewTreeObserver$OnPreDrawListenerC0180f implements ViewTreeObserver.OnPreDrawListener {
        ViewTreeObserver$OnPreDrawListenerC0180f() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            CoordinatorLayout.this.m25316a(0);
            return true;
        }
    }

    /* renamed from: android.support.design.widget.CoordinatorLayout$h */
    /* loaded from: classes.dex */
    static class C0183h implements Comparator<View> {
        C0183h() {
        }

        /* renamed from: a */
        public int compare(View view, View view2) {
            float x = ViewCompat.m23650x(view);
            float x2 = ViewCompat.m23650x(view2);
            if (x > x2) {
                return -1;
            }
            return x < x2 ? 1 : 0;
        }
    }

    /* renamed from: android.support.design.widget.CoordinatorLayout$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0176b<V extends View> {
        /* renamed from: a */
        public WindowInsetsCompat m25271a(CoordinatorLayout coordinatorLayout, V v, WindowInsetsCompat adVar) {
            return adVar;
        }

        /* renamed from: a */
        public void mo25203a(C0179e eVar) {
        }

        /* renamed from: a */
        public void mo25272a(CoordinatorLayout coordinatorLayout, V v, Parcelable parcelable) {
        }

        @Deprecated
        /* renamed from: a */
        public void mo25267a(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int i3, int i4) {
        }

        @Deprecated
        /* renamed from: a */
        public void m25265a(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int[] iArr) {
        }

        /* renamed from: a */
        public boolean mo24943a(CoordinatorLayout coordinatorLayout, V v, int i) {
            return false;
        }

        /* renamed from: a */
        public boolean mo24992a(CoordinatorLayout coordinatorLayout, V v, int i, int i2, int i3, int i4) {
            return false;
        }

        /* renamed from: a */
        public boolean mo25207a(CoordinatorLayout coordinatorLayout, V v, Rect rect) {
            return false;
        }

        /* renamed from: a */
        public boolean mo25273a(CoordinatorLayout coordinatorLayout, V v, Rect rect, boolean z) {
            return false;
        }

        /* renamed from: a */
        public boolean mo25001a(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
            return false;
        }

        /* renamed from: a */
        public boolean mo3536a(CoordinatorLayout coordinatorLayout, V v, View view) {
            return false;
        }

        /* renamed from: a */
        public boolean mo25270a(CoordinatorLayout coordinatorLayout, V v, View view, float f, float f2) {
            return false;
        }

        /* renamed from: a */
        public boolean m25269a(CoordinatorLayout coordinatorLayout, V v, View view, float f, float f2, boolean z) {
            return false;
        }

        @Deprecated
        /* renamed from: a */
        public boolean mo25263a(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i) {
            return false;
        }

        @Deprecated
        /* renamed from: b */
        public void m25260b(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i) {
        }

        /* renamed from: b */
        public boolean mo24997b(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
            return false;
        }

        /* renamed from: b */
        public boolean mo3534b(CoordinatorLayout coordinatorLayout, V v, View view) {
            return false;
        }

        /* renamed from: c */
        public int m25257c(CoordinatorLayout coordinatorLayout, V v) {
            return -16777216;
        }

        /* renamed from: c */
        public void m25258c() {
        }

        /* renamed from: c */
        public void m25256c(CoordinatorLayout coordinatorLayout, V v, View view) {
        }

        /* renamed from: d */
        public float m25255d(CoordinatorLayout coordinatorLayout, V v) {
            return 0.0f;
        }

        @Deprecated
        /* renamed from: d */
        public void m25254d(CoordinatorLayout coordinatorLayout, V v, View view) {
        }

        public AbstractC0176b() {
        }

        public AbstractC0176b(Context context, AttributeSet attributeSet) {
        }

        /* renamed from: e */
        public boolean m25253e(CoordinatorLayout coordinatorLayout, V v) {
            return m25255d(coordinatorLayout, v) > 0.0f;
        }

        /* renamed from: a */
        public boolean mo25262a(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i, int i2) {
            if (i2 == 0) {
                return mo25263a(coordinatorLayout, (CoordinatorLayout) v, view, view2, i);
            }
            return false;
        }

        /* renamed from: b */
        public void m25259b(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i, int i2) {
            if (i2 == 0) {
                m25260b(coordinatorLayout, v, view, view2, i);
            }
        }

        /* renamed from: a */
        public void mo25268a(CoordinatorLayout coordinatorLayout, V v, View view, int i) {
            if (i == 0) {
                m25254d(coordinatorLayout, v, view);
            }
        }

        /* renamed from: a */
        public void mo25266a(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int i3, int i4, int i5) {
            if (i5 == 0) {
                mo25267a(coordinatorLayout, (CoordinatorLayout) v, view, i, i2, i3, i4);
            }
        }

        /* renamed from: a */
        public void mo25264a(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int[] iArr, int i3) {
            if (i3 == 0) {
                m25265a(coordinatorLayout, (CoordinatorLayout) v, view, i, i2, iArr);
            }
        }

        /* renamed from: b */
        public Parcelable mo25261b(CoordinatorLayout coordinatorLayout, V v) {
            return View.BaseSavedState.EMPTY_STATE;
        }
    }

    /* renamed from: android.support.design.widget.CoordinatorLayout$e */
    /* loaded from: classes.dex */
    public static class C0179e extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        AbstractC0176b f1190a;

        /* renamed from: b */
        boolean f1191b;

        /* renamed from: c */
        public int f1192c;

        /* renamed from: d */
        public int f1193d;

        /* renamed from: e */
        public int f1194e;

        /* renamed from: f */
        int f1195f;

        /* renamed from: g */
        public int f1196g;

        /* renamed from: h */
        public int f1197h;

        /* renamed from: i */
        int f1198i;

        /* renamed from: j */
        int f1199j;

        /* renamed from: k */
        View f1200k;

        /* renamed from: l */
        View f1201l;

        /* renamed from: m */
        final Rect f1202m;

        /* renamed from: n */
        Object f1203n;

        /* renamed from: o */
        private boolean f1204o;

        /* renamed from: p */
        private boolean f1205p;

        /* renamed from: q */
        private boolean f1206q;

        /* renamed from: r */
        private boolean f1207r;

        public C0179e(int i, int i2) {
            super(i, i2);
            this.f1191b = false;
            this.f1192c = 0;
            this.f1193d = 0;
            this.f1194e = -1;
            this.f1195f = -1;
            this.f1196g = 0;
            this.f1197h = 0;
            this.f1202m = new Rect();
        }

        C0179e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1191b = false;
            this.f1192c = 0;
            this.f1193d = 0;
            this.f1194e = -1;
            this.f1195f = -1;
            this.f1196g = 0;
            this.f1197h = 0;
            this.f1202m = new Rect();
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0024a.C0027c.CoordinatorLayout_Layout);
            this.f1192c = obtainStyledAttributes.getInteger(C0024a.C0027c.CoordinatorLayout_Layout_android_layout_gravity, 0);
            this.f1195f = obtainStyledAttributes.getResourceId(C0024a.C0027c.CoordinatorLayout_Layout_layout_anchor, -1);
            this.f1193d = obtainStyledAttributes.getInteger(C0024a.C0027c.CoordinatorLayout_Layout_layout_anchorGravity, 0);
            this.f1194e = obtainStyledAttributes.getInteger(C0024a.C0027c.CoordinatorLayout_Layout_layout_keyline, -1);
            this.f1196g = obtainStyledAttributes.getInt(C0024a.C0027c.CoordinatorLayout_Layout_layout_insetEdge, 0);
            this.f1197h = obtainStyledAttributes.getInt(C0024a.C0027c.CoordinatorLayout_Layout_layout_dodgeInsetEdges, 0);
            this.f1191b = obtainStyledAttributes.hasValue(C0024a.C0027c.CoordinatorLayout_Layout_layout_behavior);
            if (this.f1191b) {
                this.f1190a = CoordinatorLayout.m25314a(context, attributeSet, obtainStyledAttributes.getString(C0024a.C0027c.CoordinatorLayout_Layout_layout_behavior));
            }
            obtainStyledAttributes.recycle();
            AbstractC0176b bVar = this.f1190a;
            if (bVar != null) {
                bVar.mo25203a(this);
            }
        }

        public C0179e(C0179e eVar) {
            super((ViewGroup.MarginLayoutParams) eVar);
            this.f1191b = false;
            this.f1192c = 0;
            this.f1193d = 0;
            this.f1194e = -1;
            this.f1195f = -1;
            this.f1196g = 0;
            this.f1197h = 0;
            this.f1202m = new Rect();
        }

        public C0179e(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f1191b = false;
            this.f1192c = 0;
            this.f1193d = 0;
            this.f1194e = -1;
            this.f1195f = -1;
            this.f1196g = 0;
            this.f1197h = 0;
            this.f1202m = new Rect();
        }

        public C0179e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1191b = false;
            this.f1192c = 0;
            this.f1193d = 0;
            this.f1194e = -1;
            this.f1195f = -1;
            this.f1196g = 0;
            this.f1197h = 0;
            this.f1202m = new Rect();
        }

        /* renamed from: a */
        public int m25251a() {
            return this.f1195f;
        }

        /* renamed from: b */
        public AbstractC0176b m25241b() {
            return this.f1190a;
        }

        /* renamed from: a */
        public void m25247a(AbstractC0176b bVar) {
            AbstractC0176b bVar2 = this.f1190a;
            if (bVar2 != bVar) {
                if (bVar2 != null) {
                    bVar2.m25258c();
                }
                this.f1190a = bVar;
                this.f1203n = null;
                this.f1191b = true;
                if (bVar != null) {
                    bVar.mo25203a(this);
                }
            }
        }

        /* renamed from: a */
        void m25248a(Rect rect) {
            this.f1202m.set(rect);
        }

        /* renamed from: c */
        Rect m25237c() {
            return this.f1202m;
        }

        /* renamed from: d */
        boolean m25236d() {
            return this.f1200k == null && this.f1195f != -1;
        }

        /* renamed from: e */
        boolean m25235e() {
            if (this.f1190a == null) {
                this.f1204o = false;
            }
            return this.f1204o;
        }

        /* renamed from: a */
        boolean m25246a(CoordinatorLayout coordinatorLayout, View view) {
            boolean z = this.f1204o;
            if (z) {
                return true;
            }
            AbstractC0176b bVar = this.f1190a;
            boolean e = (bVar != null ? bVar.m25253e(coordinatorLayout, view) : false) | z;
            this.f1204o = e;
            return e;
        }

        /* renamed from: f */
        void m25234f() {
            this.f1204o = false;
        }

        /* renamed from: a */
        void m25250a(int i) {
            m25249a(i, false);
        }

        /* renamed from: a */
        void m25249a(int i, boolean z) {
            switch (i) {
                case 0:
                    this.f1205p = z;
                    return;
                case 1:
                    this.f1206q = z;
                    return;
                default:
                    return;
            }
        }

        /* renamed from: b */
        boolean m25240b(int i) {
            switch (i) {
                case 0:
                    return this.f1205p;
                case 1:
                    return this.f1206q;
                default:
                    return false;
            }
        }

        /* renamed from: g */
        boolean m25233g() {
            return this.f1207r;
        }

        /* renamed from: a */
        void m25242a(boolean z) {
            this.f1207r = z;
        }

        /* renamed from: h */
        void m25232h() {
            this.f1207r = false;
        }

        /* renamed from: a */
        boolean m25245a(CoordinatorLayout coordinatorLayout, View view, View view2) {
            AbstractC0176b bVar;
            return view2 == this.f1201l || m25244a(view2, ViewCompat.m23671f(coordinatorLayout)) || ((bVar = this.f1190a) != null && bVar.mo3536a(coordinatorLayout, (CoordinatorLayout) view, view2));
        }

        /* renamed from: b */
        View m25239b(CoordinatorLayout coordinatorLayout, View view) {
            if (this.f1195f == -1) {
                this.f1201l = null;
                this.f1200k = null;
                return null;
            }
            if (this.f1200k == null || !m25238b(view, coordinatorLayout)) {
                m25243a(view, coordinatorLayout);
            }
            return this.f1200k;
        }

        /* renamed from: a */
        private void m25243a(View view, CoordinatorLayout coordinatorLayout) {
            this.f1200k = coordinatorLayout.findViewById(this.f1195f);
            View view2 = this.f1200k;
            if (view2 != null) {
                if (view2 != coordinatorLayout) {
                    for (ViewParent parent = view2.getParent(); parent != coordinatorLayout && parent != null; parent = parent.getParent()) {
                        if (parent != view) {
                            if (parent instanceof View) {
                                view2 = (View) parent;
                            }
                        } else if (coordinatorLayout.isInEditMode()) {
                            this.f1201l = null;
                            this.f1200k = null;
                            return;
                        } else {
                            throw new IllegalStateException("Anchor must not be a descendant of the anchored view");
                        }
                    }
                    this.f1201l = view2;
                } else if (coordinatorLayout.isInEditMode()) {
                    this.f1201l = null;
                    this.f1200k = null;
                } else {
                    throw new IllegalStateException("View can not be anchored to the the parent CoordinatorLayout");
                }
            } else if (coordinatorLayout.isInEditMode()) {
                this.f1201l = null;
                this.f1200k = null;
            } else {
                throw new IllegalStateException("Could not find CoordinatorLayout descendant view with id " + coordinatorLayout.getResources().getResourceName(this.f1195f) + " to anchor view " + view);
            }
        }

        /* renamed from: b */
        private boolean m25238b(View view, CoordinatorLayout coordinatorLayout) {
            if (this.f1200k.getId() != this.f1195f) {
                return false;
            }
            View view2 = this.f1200k;
            for (ViewParent parent = view2.getParent(); parent != coordinatorLayout; parent = parent.getParent()) {
                if (parent == null || parent == view) {
                    this.f1201l = null;
                    this.f1200k = null;
                    return false;
                }
                if (parent instanceof View) {
                    view2 = (View) parent;
                }
            }
            this.f1201l = view2;
            return true;
        }

        /* renamed from: a */
        private boolean m25244a(View view, int i) {
            int a = GravityCompat.m23753a(((C0179e) view.getLayoutParams()).f1196g, i);
            return a != 0 && (GravityCompat.m23753a(this.f1197h, i) & a) == a;
        }
    }

    /* renamed from: android.support.design.widget.CoordinatorLayout$d */
    /* loaded from: classes.dex */
    private class ViewGroup$OnHierarchyChangeListenerC0178d implements ViewGroup.OnHierarchyChangeListener {
        ViewGroup$OnHierarchyChangeListenerC0178d() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            if (CoordinatorLayout.this.f1169e != null) {
                CoordinatorLayout.this.f1169e.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            CoordinatorLayout.this.m25316a(2);
            if (CoordinatorLayout.this.f1169e != null) {
                CoordinatorLayout.this.f1169e.onChildViewRemoved(view, view2);
            }
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof C0181g)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0181g gVar = (C0181g) parcelable;
        super.onRestoreInstanceState(gVar.m23825a());
        SparseArray<Parcelable> sparseArray = gVar.f1209a;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int id = childAt.getId();
            AbstractC0176b b = m25308a(childAt).m25241b();
            if (!(id == -1 || b == null || (parcelable2 = sparseArray.get(id)) == null)) {
                b.mo25272a(this, (CoordinatorLayout) childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Parcelable b;
        C0181g gVar = new C0181g(super.onSaveInstanceState());
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int id = childAt.getId();
            AbstractC0176b b2 = ((C0179e) childAt.getLayoutParams()).m25241b();
            if (!(id == -1 || b2 == null || (b = b2.mo25261b(this, childAt)) == null)) {
                sparseArray.append(id, b);
            }
        }
        gVar.f1209a = sparseArray;
        return gVar;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        AbstractC0176b b = ((C0179e) view.getLayoutParams()).m25241b();
        if (b == null || !b.mo25273a(this, (CoordinatorLayout) view, rect, z)) {
            return super.requestChildRectangleOnScreen(view, rect, z);
        }
        return true;
    }

    /* renamed from: g */
    private void m25274g() {
        if (Build.VERSION.SDK_INT >= 21) {
            if (ViewCompat.m23658p(this)) {
                if (this.f1186w == null) {
                    this.f1186w = new OnApplyWindowInsetsListener() { // from class: android.support.design.widget.CoordinatorLayout.1
                        @Override // android.support.p025v4.view.OnApplyWindowInsetsListener
                        /* renamed from: a */
                        public WindowInsetsCompat mo3359a(View view, WindowInsetsCompat adVar) {
                            return CoordinatorLayout.this.m25311a(adVar);
                        }
                    };
                }
                ViewCompat.m23689a(this, this.f1186w);
                setSystemUiVisibility(1280);
                return;
            }
            ViewCompat.m23689a(this, (OnApplyWindowInsetsListener) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: android.support.design.widget.CoordinatorLayout$g */
    /* loaded from: classes.dex */
    public static class C0181g extends AbsSavedState {
        public static final Parcelable.Creator<C0181g> CREATOR = new Parcelable.ClassLoaderCreator<C0181g>() { // from class: android.support.design.widget.CoordinatorLayout.g.1
            /* renamed from: a */
            public C0181g createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C0181g(parcel, classLoader);
            }

            /* renamed from: a */
            public C0181g createFromParcel(Parcel parcel) {
                return new C0181g(parcel, null);
            }

            /* renamed from: a */
            public C0181g[] newArray(int i) {
                return new C0181g[i];
            }
        };

        /* renamed from: a */
        SparseArray<Parcelable> f1209a;

        public C0181g(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            int readInt = parcel.readInt();
            int[] iArr = new int[readInt];
            parcel.readIntArray(iArr);
            Parcelable[] readParcelableArray = parcel.readParcelableArray(classLoader);
            this.f1209a = new SparseArray<>(readInt);
            for (int i = 0; i < readInt; i++) {
                this.f1209a.append(iArr[i], readParcelableArray[i]);
            }
        }

        public C0181g(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.support.p025v4.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            SparseArray<Parcelable> sparseArray = this.f1209a;
            int size = sparseArray != null ? sparseArray.size() : 0;
            parcel.writeInt(size);
            int[] iArr = new int[size];
            Parcelable[] parcelableArr = new Parcelable[size];
            for (int i2 = 0; i2 < size; i2++) {
                iArr[i2] = this.f1209a.keyAt(i2);
                parcelableArr[i2] = this.f1209a.valueAt(i2);
            }
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i);
        }
    }
}
