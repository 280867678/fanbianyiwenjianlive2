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
import androidx.core.content.C0453b;
import androidx.core.graphics.drawable.C0474a;
import com.p381uc.crashsdk.export.LogType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p006b.p027f.C0993a;
import p006b.p027f.C0994b;
import p006b.p027f.C0995c;
import p006b.p028g.p037k.AbstractC1060e;
import p006b.p028g.p037k.C1058c;
import p006b.p028g.p037k.C1062g;
import p006b.p028g.p038l.AbstractC1122m;
import p006b.p028g.p038l.AbstractC1123n;
import p006b.p028g.p038l.AbstractC1126q;
import p006b.p028g.p038l.C1083e;
import p006b.p028g.p038l.C1084e0;
import p006b.p028g.p038l.C1125p;
import p006b.p028g.p038l.C1132w;
import p006b.p042i.p043a.AbstractC1153a;

/* loaded from: classes.dex */
public class CoordinatorLayout extends ViewGroup implements AbstractC1122m, AbstractC1123n {

    /* renamed from: a */
    static final String f2623a;

    /* renamed from: b */
    static final Class<?>[] f2624b;

    /* renamed from: c */
    static final ThreadLocal<Map<String, Constructor<AbstractC0411c>>> f2625c;

    /* renamed from: d */
    static final Comparator<View> f2626d;

    /* renamed from: e */
    private static final AbstractC1060e<Rect> f2627e;

    /* renamed from: f */
    private final List<View> f2628f;

    /* renamed from: g */
    private final C0419a<View> f2629g;

    /* renamed from: h */
    private final List<View> f2630h;

    /* renamed from: i */
    private final List<View> f2631i;

    /* renamed from: j */
    private Paint f2632j;

    /* renamed from: k */
    private final int[] f2633k;

    /* renamed from: l */
    private final int[] f2634l;

    /* renamed from: m */
    private boolean f2635m;

    /* renamed from: n */
    private boolean f2636n;

    /* renamed from: o */
    private int[] f2637o;

    /* renamed from: p */
    private View f2638p;

    /* renamed from: q */
    private View f2639q;

    /* renamed from: r */
    private ViewTreeObserver$OnPreDrawListenerC0415g f2640r;

    /* renamed from: s */
    private boolean f2641s;

    /* renamed from: t */
    private C1084e0 f2642t;

    /* renamed from: u */
    private boolean f2643u;

    /* renamed from: v */
    private Drawable f2644v;

    /* renamed from: w */
    ViewGroup.OnHierarchyChangeListener f2645w;

    /* renamed from: x */
    private AbstractC1126q f2646x;

    /* renamed from: y */
    private final C1125p f2647y;

    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$a */
    /* loaded from: classes.dex */
    public class C0409a implements AbstractC1126q {
        C0409a() {
            CoordinatorLayout.this = r1;
        }

        @Override // p006b.p028g.p038l.AbstractC1126q
        /* renamed from: a */
        public C1084e0 mo332a(View view, C1084e0 c1084e0) {
            return CoordinatorLayout.this.mo2500a0(c1084e0);
        }
    }

    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$b */
    /* loaded from: classes.dex */
    public interface AbstractC0410b {
        /* renamed from: getBehavior */
        AbstractC0411c mo33097getBehavior();
    }

    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0411c<V extends View> {
        public AbstractC0411c() {
        }

        public AbstractC0411c(Context context, AttributeSet attributeSet) {
        }

        /* renamed from: A */
        public boolean mo2543A(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i, int i2) {
            if (i2 == 0) {
                return mo2572z(coordinatorLayout, v, view, view2, i);
            }
            return false;
        }

        @Deprecated
        /* renamed from: B */
        public void mo2544B(CoordinatorLayout coordinatorLayout, V v, View view) {
        }

        /* renamed from: C */
        public void mo2545C(CoordinatorLayout coordinatorLayout, V v, View view, int i) {
            if (i == 0) {
                mo2544B(coordinatorLayout, v, view);
            }
        }

        /* renamed from: D */
        public boolean mo2546D(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
            return false;
        }

        /* renamed from: a */
        public boolean mo2547a(CoordinatorLayout coordinatorLayout, V v) {
            return mo2550d(coordinatorLayout, v) > 0.0f;
        }

        /* renamed from: b */
        public boolean mo2548b(CoordinatorLayout coordinatorLayout, V v, Rect rect) {
            return false;
        }

        /* renamed from: c */
        public int mo2549c(CoordinatorLayout coordinatorLayout, V v) {
            return -16777216;
        }

        /* renamed from: d */
        public float mo2550d(CoordinatorLayout coordinatorLayout, V v) {
            return 0.0f;
        }

        /* renamed from: e */
        public boolean mo2551e(CoordinatorLayout coordinatorLayout, V v, View view) {
            return false;
        }

        /* renamed from: f */
        public C1084e0 mo2552f(CoordinatorLayout coordinatorLayout, V v, C1084e0 c1084e0) {
            return c1084e0;
        }

        /* renamed from: g */
        public void mo2553g(C0414f c0414f) {
        }

        /* renamed from: h */
        public boolean mo2554h(CoordinatorLayout coordinatorLayout, V v, View view) {
            return false;
        }

        /* renamed from: i */
        public void mo2555i(CoordinatorLayout coordinatorLayout, V v, View view) {
        }

        /* renamed from: j */
        public void mo2556j() {
        }

        /* renamed from: k */
        public boolean mo2557k(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
            return false;
        }

        /* renamed from: l */
        public boolean mo2558l(CoordinatorLayout coordinatorLayout, V v, int i) {
            return false;
        }

        /* renamed from: m */
        public boolean mo2559m(CoordinatorLayout coordinatorLayout, V v, int i, int i2, int i3, int i4) {
            return false;
        }

        /* renamed from: n */
        public boolean mo2560n(CoordinatorLayout coordinatorLayout, V v, View view, float f, float f2, boolean z) {
            return false;
        }

        /* renamed from: o */
        public boolean mo2561o(CoordinatorLayout coordinatorLayout, V v, View view, float f, float f2) {
            return false;
        }

        @Deprecated
        /* renamed from: p */
        public void mo2562p(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int[] iArr) {
        }

        /* renamed from: q */
        public void mo2563q(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int[] iArr, int i3) {
            if (i3 == 0) {
                mo2562p(coordinatorLayout, v, view, i, i2, iArr);
            }
        }

        @Deprecated
        /* renamed from: r */
        public void mo2564r(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int i3, int i4) {
        }

        @Deprecated
        /* renamed from: s */
        public void mo2565s(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int i3, int i4, int i5) {
            if (i5 == 0) {
                mo2564r(coordinatorLayout, v, view, i, i2, i3, i4);
            }
        }

        /* renamed from: t */
        public void mo2566t(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
            iArr[0] = iArr[0] + i3;
            iArr[1] = iArr[1] + i4;
            mo2565s(coordinatorLayout, v, view, i, i2, i3, i4, i5);
        }

        @Deprecated
        /* renamed from: u */
        public void mo2567u(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i) {
        }

        /* renamed from: v */
        public void mo2568v(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i, int i2) {
            if (i2 == 0) {
                mo2567u(coordinatorLayout, v, view, view2, i);
            }
        }

        /* renamed from: w */
        public boolean mo2569w(CoordinatorLayout coordinatorLayout, V v, Rect rect, boolean z) {
            return false;
        }

        /* renamed from: x */
        public void mo2570x(CoordinatorLayout coordinatorLayout, V v, Parcelable parcelable) {
        }

        /* renamed from: y */
        public Parcelable mo2571y(CoordinatorLayout coordinatorLayout, V v) {
            return View.BaseSavedState.EMPTY_STATE;
        }

        @Deprecated
        /* renamed from: z */
        public boolean mo2572z(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i) {
            return false;
        }
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Deprecated
    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$d */
    /* loaded from: classes.dex */
    public @interface AbstractC0412d {
        Class<? extends AbstractC0411c> value();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$e */
    /* loaded from: classes.dex */
    public class ViewGroup$OnHierarchyChangeListenerC0413e implements ViewGroup.OnHierarchyChangeListener {
        ViewGroup$OnHierarchyChangeListenerC0413e() {
            CoordinatorLayout.this = r1;
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f2645w;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            CoordinatorLayout.this.mo2495L(2);
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f2645w;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }

    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$f */
    /* loaded from: classes.dex */
    public static class C0414f extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        AbstractC0411c f2650a;

        /* renamed from: b */
        boolean f2651b;

        /* renamed from: c */
        public int f2652c;

        /* renamed from: d */
        public int f2653d;

        /* renamed from: e */
        public int f2654e;

        /* renamed from: f */
        int f2655f;

        /* renamed from: g */
        public int f2656g;

        /* renamed from: h */
        public int f2657h;

        /* renamed from: i */
        int f2658i;

        /* renamed from: j */
        int f2659j;

        /* renamed from: k */
        View f2660k;

        /* renamed from: l */
        View f2661l;

        /* renamed from: m */
        private boolean f2662m;

        /* renamed from: n */
        private boolean f2663n;

        /* renamed from: o */
        private boolean f2664o;

        /* renamed from: p */
        private boolean f2665p;

        /* renamed from: q */
        final Rect f2666q;

        /* renamed from: r */
        Object f2667r;

        public C0414f(int i, int i2) {
            super(i, i2);
            this.f2651b = false;
            this.f2652c = 0;
            this.f2653d = 0;
            this.f2654e = -1;
            this.f2655f = -1;
            this.f2656g = 0;
            this.f2657h = 0;
            this.f2666q = new Rect();
        }

        C0414f(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f2651b = false;
            this.f2652c = 0;
            this.f2653d = 0;
            this.f2654e = -1;
            this.f2655f = -1;
            this.f2656g = 0;
            this.f2657h = 0;
            this.f2666q = new Rect();
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0995c.f5407e);
            this.f2652c = obtainStyledAttributes.getInteger(C0995c.f5408f, 0);
            this.f2655f = obtainStyledAttributes.getResourceId(C0995c.f5409g, -1);
            this.f2653d = obtainStyledAttributes.getInteger(C0995c.f5410h, 0);
            this.f2654e = obtainStyledAttributes.getInteger(C0995c.f5414l, -1);
            this.f2656g = obtainStyledAttributes.getInt(C0995c.f5413k, 0);
            this.f2657h = obtainStyledAttributes.getInt(C0995c.f5412j, 0);
            int i = C0995c.f5411i;
            boolean hasValue = obtainStyledAttributes.hasValue(i);
            this.f2651b = hasValue;
            if (hasValue) {
                this.f2650a = CoordinatorLayout.m2263O(context, attributeSet, obtainStyledAttributes.getString(i));
            }
            obtainStyledAttributes.recycle();
            AbstractC0411c abstractC0411c = this.f2650a;
            if (abstractC0411c != null) {
                abstractC0411c.mo2553g(this);
            }
        }

        public C0414f(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f2651b = false;
            this.f2652c = 0;
            this.f2653d = 0;
            this.f2654e = -1;
            this.f2655f = -1;
            this.f2656g = 0;
            this.f2657h = 0;
            this.f2666q = new Rect();
        }

        public C0414f(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f2651b = false;
            this.f2652c = 0;
            this.f2653d = 0;
            this.f2654e = -1;
            this.f2655f = -1;
            this.f2656g = 0;
            this.f2657h = 0;
            this.f2666q = new Rect();
        }

        public C0414f(C0414f c0414f) {
            super((ViewGroup.MarginLayoutParams) c0414f);
            this.f2651b = false;
            this.f2652c = 0;
            this.f2653d = 0;
            this.f2654e = -1;
            this.f2655f = -1;
            this.f2656g = 0;
            this.f2657h = 0;
            this.f2666q = new Rect();
        }

        /* renamed from: n */
        private void m2337n(View view, CoordinatorLayout coordinatorLayout) {
            View findViewById = coordinatorLayout.findViewById(this.f2655f);
            this.f2660k = findViewById;
            if (findViewById != null) {
                if (findViewById != coordinatorLayout) {
                    for (ViewParent parent = findViewById.getParent(); parent != coordinatorLayout && parent != null; parent = parent.getParent()) {
                        if (parent != view) {
                            if (parent instanceof View) {
                                findViewById = (View) parent;
                            }
                        } else if (!coordinatorLayout.isInEditMode()) {
                            throw new IllegalStateException("Anchor must not be a descendant of the anchored view");
                        }
                    }
                    this.f2661l = findViewById;
                    return;
                } else if (!coordinatorLayout.isInEditMode()) {
                    throw new IllegalStateException("View can not be anchored to the the parent CoordinatorLayout");
                }
            } else if (!coordinatorLayout.isInEditMode()) {
                throw new IllegalStateException("Could not find CoordinatorLayout descendant view with id " + coordinatorLayout.getResources().getResourceName(this.f2655f) + " to anchor view " + view);
            }
            this.f2661l = null;
            this.f2660k = null;
        }

        /* renamed from: s */
        private boolean m2338s(View view, int i) {
            int m6030b = C1083e.m6030b(((C0414f) view.getLayoutParams()).f2656g, i);
            return m6030b != 0 && (C1083e.m6030b(this.f2657h, i) & m6030b) == m6030b;
        }

        /* renamed from: t */
        private boolean m2339t(View view, CoordinatorLayout coordinatorLayout) {
            if (this.f2660k.getId() != this.f2655f) {
                return false;
            }
            View view2 = this.f2660k;
            for (ViewParent parent = view2.getParent(); parent != coordinatorLayout; parent = parent.getParent()) {
                if (parent == null || parent == view) {
                    this.f2661l = null;
                    this.f2660k = null;
                    return false;
                }
                if (parent instanceof View) {
                    view2 = (View) parent;
                }
            }
            this.f2661l = view2;
            return true;
        }

        /* renamed from: a */
        boolean mo2576a() {
            return this.f2660k == null && this.f2655f != -1;
        }

        /* renamed from: b */
        boolean mo2577b(CoordinatorLayout coordinatorLayout, View view, View view2) {
            AbstractC0411c abstractC0411c;
            return view2 == this.f2661l || m2338s(view2, C1132w.m6249B(coordinatorLayout)) || ((abstractC0411c = this.f2650a) != null && abstractC0411c.mo2551e(coordinatorLayout, view, view2));
        }

        /* renamed from: c */
        boolean mo2578c() {
            if (this.f2650a == null) {
                this.f2662m = false;
            }
            return this.f2662m;
        }

        /* renamed from: d */
        View mo2579d(CoordinatorLayout coordinatorLayout, View view) {
            if (this.f2655f == -1) {
                this.f2661l = null;
                this.f2660k = null;
                return null;
            }
            if (this.f2660k == null || !m2339t(view, coordinatorLayout)) {
                m2337n(view, coordinatorLayout);
            }
            return this.f2660k;
        }

        /* renamed from: e */
        public int mo2580e() {
            return this.f2655f;
        }

        /* renamed from: f */
        public AbstractC0411c mo2581f() {
            return this.f2650a;
        }

        /* renamed from: g */
        boolean mo2582g() {
            return this.f2665p;
        }

        /* renamed from: h */
        Rect mo2583h() {
            return this.f2666q;
        }

        /* renamed from: i */
        boolean mo2584i(CoordinatorLayout coordinatorLayout, View view) {
            boolean z = this.f2662m;
            if (z) {
                return true;
            }
            AbstractC0411c abstractC0411c = this.f2650a;
            boolean mo2547a = (abstractC0411c != null ? abstractC0411c.mo2547a(coordinatorLayout, view) : false) | z;
            this.f2662m = mo2547a;
            return mo2547a;
        }

        /* renamed from: j */
        boolean mo2585j(int i) {
            if (i != 0) {
                if (i == 1) {
                    return this.f2664o;
                }
                return false;
            }
            return this.f2663n;
        }

        /* renamed from: k */
        void mo2586k() {
            this.f2665p = false;
        }

        /* renamed from: l */
        void mo2587l(int i) {
            mo2592r(i, false);
        }

        /* renamed from: m */
        void mo2588m() {
            this.f2662m = false;
        }

        /* renamed from: o */
        public void mo2589o(AbstractC0411c abstractC0411c) {
            AbstractC0411c abstractC0411c2 = this.f2650a;
            if (abstractC0411c2 != abstractC0411c) {
                if (abstractC0411c2 != null) {
                    abstractC0411c2.mo2556j();
                }
                this.f2650a = abstractC0411c;
                this.f2667r = null;
                this.f2651b = true;
                if (abstractC0411c == null) {
                    return;
                }
                abstractC0411c.mo2553g(this);
            }
        }

        /* renamed from: p */
        void mo2590p(boolean z) {
            this.f2665p = z;
        }

        /* renamed from: q */
        void mo2591q(Rect rect) {
            this.f2666q.set(rect);
        }

        /* renamed from: r */
        void mo2592r(int i, boolean z) {
            if (i == 0) {
                this.f2663n = z;
            } else if (i != 1) {
            } else {
                this.f2664o = z;
            }
        }
    }

    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$g */
    /* loaded from: classes.dex */
    public class ViewTreeObserver$OnPreDrawListenerC0415g implements ViewTreeObserver.OnPreDrawListener {
        ViewTreeObserver$OnPreDrawListenerC0415g() {
            CoordinatorLayout.this = r1;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            CoordinatorLayout.this.mo2495L(0);
            return true;
        }
    }

    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$h */
    /* loaded from: classes.dex */
    public static class C0416h extends AbstractC1153a {
        public static final Parcelable.Creator<C0416h> CREATOR = new C0417a();

        /* renamed from: c */
        SparseArray<Parcelable> f2669c;

        /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$h$a */
        /* loaded from: classes.dex */
        static class C0417a implements Parcelable.ClassLoaderCreator<C0416h> {
            C0417a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C0416h createFromParcel(Parcel parcel) {
                return new C0416h(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public C0416h createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C0416h(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public C0416h[] newArray(int i) {
                return new C0416h[i];
            }
        }

        public C0416h(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            int readInt = parcel.readInt();
            int[] iArr = new int[readInt];
            parcel.readIntArray(iArr);
            Parcelable[] readParcelableArray = parcel.readParcelableArray(classLoader);
            this.f2669c = new SparseArray<>(readInt);
            for (int i = 0; i < readInt; i++) {
                this.f2669c.append(iArr[i], readParcelableArray[i]);
            }
        }

        public C0416h(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // p006b.p042i.p043a.AbstractC1153a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            SparseArray<Parcelable> sparseArray = this.f2669c;
            int size = sparseArray != null ? sparseArray.size() : 0;
            parcel.writeInt(size);
            int[] iArr = new int[size];
            Parcelable[] parcelableArr = new Parcelable[size];
            for (int i2 = 0; i2 < size; i2++) {
                iArr[i2] = this.f2669c.keyAt(i2);
                parcelableArr[i2] = this.f2669c.valueAt(i2);
            }
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i);
        }
    }

    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$i */
    /* loaded from: classes.dex */
    static class C0418i implements Comparator<View> {
        C0418i() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(View view, View view2) {
            float m6271M = C1132w.m6271M(view);
            float m6271M2 = C1132w.m6271M(view2);
            if (m6271M > m6271M2) {
                return -1;
            }
            return m6271M < m6271M2 ? 1 : 0;
        }
    }

    static {
        Package r0 = CoordinatorLayout.class.getPackage();
        f2623a = r0 != null ? r0.getName() : null;
        if (Build.VERSION.SDK_INT >= 21) {
            f2626d = new C0418i();
        } else {
            f2626d = null;
        }
        f2624b = new Class[]{Context.class, AttributeSet.class};
        f2625c = new ThreadLocal<>();
        f2627e = new C1062g(12);
    }

    public CoordinatorLayout(Context context) {
        this(context, null);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C0993a.f5401a);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f2628f = new ArrayList();
        this.f2629g = new C0419a<>();
        this.f2630h = new ArrayList();
        this.f2631i = new ArrayList();
        this.f2633k = new int[2];
        this.f2634l = new int[2];
        this.f2647y = new C1125p(this);
        int[] iArr = C0995c.f5404b;
        TypedArray obtainStyledAttributes = i == 0 ? context.obtainStyledAttributes(attributeSet, iArr, 0, C0994b.f5402a) : context.obtainStyledAttributes(attributeSet, iArr, i, 0);
        if (Build.VERSION.SDK_INT >= 29) {
            int[] iArr2 = C0995c.f5404b;
            if (i == 0) {
                saveAttributeDataForStyleable(context, iArr2, attributeSet, obtainStyledAttributes, 0, C0994b.f5402a);
            } else {
                saveAttributeDataForStyleable(context, iArr2, attributeSet, obtainStyledAttributes, i, 0);
            }
        }
        int resourceId = obtainStyledAttributes.getResourceId(C0995c.f5405c, 0);
        if (resourceId != 0) {
            Resources resources = context.getResources();
            this.f2637o = resources.getIntArray(resourceId);
            float f = resources.getDisplayMetrics().density;
            int length = this.f2637o.length;
            for (int i2 = 0; i2 < length; i2++) {
                int[] iArr3 = this.f2637o;
                iArr3[i2] = (int) (iArr3[i2] * f);
            }
        }
        this.f2644v = obtainStyledAttributes.getDrawable(C0995c.f5406d);
        obtainStyledAttributes.recycle();
        m2273b0();
        super.setOnHierarchyChangeListener(new ViewGroup$OnHierarchyChangeListenerC0413e());
        if (C1132w.m6342z(this) == 0) {
            C1132w.m6341y0(this, 1);
        }
    }

    /* renamed from: A */
    private int m2256A(int i) {
        StringBuilder sb;
        int[] iArr = this.f2637o;
        if (iArr == null) {
            sb = new StringBuilder();
            sb.append("No keylines defined for ");
            sb.append(this);
            sb.append(" - attempted index lookup ");
            sb.append(i);
        } else if (i >= 0 && i < iArr.length) {
            return iArr[i];
        } else {
            sb = new StringBuilder();
            sb.append("Keyline index ");
            sb.append(i);
            sb.append(" out of range for ");
            sb.append(this);
        }
        Log.e("CoordinatorLayout", sb.toString());
        return 0;
    }

    /* renamed from: D */
    private void m2257D(List<View> list) {
        list.clear();
        boolean isChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i = childCount - 1; i >= 0; i--) {
            list.add(getChildAt(isChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i) : i));
        }
        Comparator<View> comparator = f2626d;
        if (comparator != null) {
            Collections.sort(list, comparator);
        }
    }

    /* renamed from: E */
    private boolean m2258E(View view) {
        return this.f2629g.mo2609j(view);
    }

    /* renamed from: G */
    private void m2259G(View view, int i) {
        C0414f c0414f = (C0414f) view.getLayoutParams();
        Rect m2274f = m2274f();
        m2274f.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c0414f).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) c0414f).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) c0414f).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) c0414f).bottomMargin);
        if (this.f2642t != null && C1132w.m6340y(this) && !C1132w.m6340y(view)) {
            m2274f.left += this.f2642t.mo5957f();
            m2274f.top += this.f2642t.mo5959h();
            m2274f.right -= this.f2642t.mo5958g();
            m2274f.bottom -= this.f2642t.mo5955e();
        }
        Rect m2274f2 = m2274f();
        C1083e.m6029a(m2269W(c0414f.f2652c), view.getMeasuredWidth(), view.getMeasuredHeight(), m2274f, m2274f2, i);
        view.layout(m2274f2.left, m2274f2.top, m2274f2.right, m2274f2.bottom);
        m2266S(m2274f);
        m2266S(m2274f2);
    }

    /* renamed from: H */
    private void m2260H(View view, View view2, int i) {
        Rect m2274f = m2274f();
        Rect m2274f2 = m2274f();
        try {
            mo2540x(view2, m2274f);
            mo2541y(view, i, m2274f, m2274f2);
            view.layout(m2274f2.left, m2274f2.top, m2274f2.right, m2274f2.bottom);
        } finally {
            m2266S(m2274f);
            m2266S(m2274f2);
        }
    }

    /* renamed from: I */
    private void m2261I(View view, int i, int i2) {
        C0414f c0414f = (C0414f) view.getLayoutParams();
        int m6030b = C1083e.m6030b(m2270X(c0414f.f2652c), i2);
        int i3 = m6030b & 7;
        int i4 = m6030b & 112;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (i2 == 1) {
            i = width - i;
        }
        int m2256A = m2256A(i) - measuredWidth;
        int i5 = 0;
        if (i3 == 1) {
            m2256A += measuredWidth / 2;
        } else if (i3 == 5) {
            m2256A += measuredWidth;
        }
        if (i4 == 16) {
            i5 = 0 + (measuredHeight / 2);
        } else if (i4 == 80) {
            i5 = measuredHeight + 0;
        }
        int max = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c0414f).leftMargin, Math.min(m2256A, ((width - getPaddingRight()) - measuredWidth) - ((ViewGroup.MarginLayoutParams) c0414f).rightMargin));
        int max2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) c0414f).topMargin, Math.min(i5, ((height - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) c0414f).bottomMargin));
        view.layout(max, max2, measuredWidth + max, measuredHeight + max2);
    }

    /* renamed from: J */
    private void m2262J(View view, Rect rect, int i) {
        boolean z;
        boolean z2;
        int width;
        int i2;
        int i3;
        int i4;
        int height;
        int i5;
        int i6;
        int i7;
        if (C1132w.m6283S(view) && view.getWidth() > 0 && view.getHeight() > 0) {
            C0414f c0414f = (C0414f) view.getLayoutParams();
            AbstractC0411c mo2581f = c0414f.mo2581f();
            Rect m2274f = m2274f();
            Rect m2274f2 = m2274f();
            m2274f2.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            if (mo2581f == null || !mo2581f.mo2548b(this, view, m2274f)) {
                m2274f.set(m2274f2);
            } else if (!m2274f2.contains(m2274f)) {
                throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + m2274f.toShortString() + " | Bounds:" + m2274f2.toShortString());
            }
            m2266S(m2274f2);
            if (m2274f.isEmpty()) {
                m2266S(m2274f);
                return;
            }
            int m6030b = C1083e.m6030b(c0414f.f2657h, i);
            boolean z3 = true;
            if ((m6030b & 48) != 48 || (i6 = (m2274f.top - ((ViewGroup.MarginLayoutParams) c0414f).topMargin) - c0414f.f2659j) >= (i7 = rect.top)) {
                z = false;
            } else {
                m2272Z(view, i7 - i6);
                z = true;
            }
            if ((m6030b & 80) == 80 && (height = ((getHeight() - m2274f.bottom) - ((ViewGroup.MarginLayoutParams) c0414f).bottomMargin) + c0414f.f2659j) < (i5 = rect.bottom)) {
                m2272Z(view, height - i5);
                z = true;
            }
            if (!z) {
                m2272Z(view, 0);
            }
            if ((m6030b & 3) != 3 || (i3 = (m2274f.left - ((ViewGroup.MarginLayoutParams) c0414f).leftMargin) - c0414f.f2658i) >= (i4 = rect.left)) {
                z2 = false;
            } else {
                m2271Y(view, i4 - i3);
                z2 = true;
            }
            if ((m6030b & 5) != 5 || (width = ((getWidth() - m2274f.right) - ((ViewGroup.MarginLayoutParams) c0414f).rightMargin) + c0414f.f2658i) >= (i2 = rect.right)) {
                z3 = z2;
            } else {
                m2271Y(view, width - i2);
            }
            if (!z3) {
                m2271Y(view, 0);
            }
            m2266S(m2274f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: O */
    static AbstractC0411c m2263O(Context context, AttributeSet attributeSet, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith(".")) {
            str = context.getPackageName() + str;
        } else if (str.indexOf(46) < 0) {
            String str2 = f2623a;
            if (!TextUtils.isEmpty(str2)) {
                str = str2 + '.' + str;
            }
        }
        try {
            ThreadLocal<Map<String, Constructor<AbstractC0411c>>> threadLocal = f2625c;
            Map<String, Constructor<AbstractC0411c>> map = threadLocal.get();
            if (map == null) {
                map = new HashMap<>();
                threadLocal.set(map);
            }
            Constructor<AbstractC0411c> constructor = map.get(str);
            if (constructor == null) {
                constructor = Class.forName(str, false, context.getClassLoader()).getConstructor(f2624b);
                constructor.setAccessible(true);
                map.put(str, constructor);
            }
            return constructor.newInstance(context, attributeSet);
        } catch (Exception e) {
            throw new RuntimeException("Could not inflate Behavior subclass " + str, e);
        }
    }

    /* renamed from: P */
    private boolean m2264P(MotionEvent motionEvent, int i) {
        int actionMasked = motionEvent.getActionMasked();
        List<View> list = this.f2630h;
        m2257D(list);
        int size = list.size();
        MotionEvent motionEvent2 = null;
        boolean z = false;
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            View view = list.get(i2);
            C0414f c0414f = (C0414f) view.getLayoutParams();
            AbstractC0411c mo2581f = c0414f.mo2581f();
            if (!(z || z2) || actionMasked == 0) {
                if (!z && mo2581f != null) {
                    if (i == 0) {
                        z = mo2581f.mo2557k(this, view, motionEvent);
                    } else if (i == 1) {
                        z = mo2581f.mo2546D(this, view, motionEvent);
                    }
                    if (z) {
                        this.f2638p = view;
                    }
                }
                boolean mo2578c = c0414f.mo2578c();
                boolean mo2584i = c0414f.mo2584i(this, view);
                z2 = mo2584i && !mo2578c;
                if (mo2584i && !z2) {
                    break;
                }
            } else if (mo2581f != null) {
                if (motionEvent2 == null) {
                    long uptimeMillis = SystemClock.uptimeMillis();
                    motionEvent2 = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                }
                if (i == 0) {
                    mo2581f.mo2557k(this, view, motionEvent2);
                } else if (i == 1) {
                    mo2581f.mo2546D(this, view, motionEvent2);
                }
            }
        }
        list.clear();
        return z;
    }

    /* renamed from: Q */
    private void m2265Q() {
        this.f2628f.clear();
        this.f2629g.mo2604c();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            C0414f mo2492C = mo2492C(childAt);
            mo2492C.mo2579d(this, childAt);
            this.f2629g.mo2603b(childAt);
            for (int i2 = 0; i2 < childCount; i2++) {
                if (i2 != i) {
                    View childAt2 = getChildAt(i2);
                    if (mo2492C.mo2577b(this, childAt, childAt2)) {
                        if (!this.f2629g.mo2605d(childAt2)) {
                            this.f2629g.mo2603b(childAt2);
                        }
                        this.f2629g.mo2602a(childAt2, childAt);
                    }
                }
            }
        }
        this.f2628f.addAll(this.f2629g.mo2608i());
        Collections.reverse(this.f2628f);
    }

    /* renamed from: S */
    private static void m2266S(Rect rect) {
        rect.setEmpty();
        f2627e.mo5914a(rect);
    }

    /* renamed from: U */
    private void m2267U(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            AbstractC0411c mo2581f = ((C0414f) childAt.getLayoutParams()).mo2581f();
            if (mo2581f != null) {
                long uptimeMillis = SystemClock.uptimeMillis();
                MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z) {
                    mo2581f.mo2557k(this, childAt, obtain);
                } else {
                    mo2581f.mo2546D(this, childAt, obtain);
                }
                obtain.recycle();
            }
        }
        for (int i2 = 0; i2 < childCount; i2++) {
            ((C0414f) getChildAt(i2).getLayoutParams()).mo2588m();
        }
        this.f2638p = null;
        this.f2635m = false;
    }

    /* renamed from: V */
    private static int m2268V(int i) {
        if (i == 0) {
            return 17;
        }
        return i;
    }

    /* renamed from: W */
    private static int m2269W(int i) {
        if ((i & 7) == 0) {
            i |= 8388611;
        }
        return (i & 112) == 0 ? i | 48 : i;
    }

    /* renamed from: X */
    private static int m2270X(int i) {
        if (i == 0) {
            return 8388661;
        }
        return i;
    }

    /* renamed from: Y */
    private void m2271Y(View view, int i) {
        C0414f c0414f = (C0414f) view.getLayoutParams();
        int i2 = c0414f.f2658i;
        if (i2 != i) {
            C1132w.m6289X(view, i - i2);
            c0414f.f2658i = i;
        }
    }

    /* renamed from: Z */
    private void m2272Z(View view, int i) {
        C0414f c0414f = (C0414f) view.getLayoutParams();
        int i2 = c0414f.f2659j;
        if (i2 != i) {
            C1132w.m6290Y(view, i - i2);
            c0414f.f2659j = i;
        }
    }

    /* renamed from: b0 */
    private void m2273b0() {
        if (Build.VERSION.SDK_INT < 21) {
            return;
        }
        if (!C1132w.m6340y(this)) {
            C1132w.m6250B0(this, null);
            return;
        }
        if (this.f2646x == null) {
            this.f2646x = new C0409a();
        }
        C1132w.m6250B0(this, this.f2646x);
        setSystemUiVisibility(LogType.UNEXP_ANR);
    }

    /* renamed from: f */
    private static Rect m2274f() {
        Rect mo5915b = f2627e.mo5915b();
        return mo5915b == null ? new Rect() : mo5915b;
    }

    /* renamed from: h */
    private static int m2275h(int i, int i2, int i3) {
        return i < i2 ? i2 : i > i3 ? i3 : i;
    }

    /* renamed from: i */
    private void m2276i(C0414f c0414f, Rect rect, int i, int i2) {
        int width = getWidth();
        int height = getHeight();
        int max = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c0414f).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i) - ((ViewGroup.MarginLayoutParams) c0414f).rightMargin));
        int max2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) c0414f).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i2) - ((ViewGroup.MarginLayoutParams) c0414f).bottomMargin));
        rect.set(max, max2, i + max, i2 + max2);
    }

    /* renamed from: j */
    private C1084e0 m2277j(C1084e0 c1084e0) {
        AbstractC0411c mo2581f;
        if (c1084e0.mo5964m()) {
            return c1084e0;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (C1132w.m6340y(childAt) && (mo2581f = ((C0414f) childAt.getLayoutParams()).mo2581f()) != null) {
                c1084e0 = mo2581f.mo2552f(this, childAt, c1084e0);
                if (c1084e0.mo5964m()) {
                    break;
                }
            }
        }
        return c1084e0;
    }

    /* renamed from: z */
    private void m2278z(View view, int i, Rect rect, Rect rect2, C0414f c0414f, int i2, int i3) {
        int m6030b = C1083e.m6030b(m2268V(c0414f.f2652c), i);
        int m6030b2 = C1083e.m6030b(m2269W(c0414f.f2653d), i);
        int i4 = m6030b & 7;
        int i5 = m6030b & 112;
        int i6 = m6030b2 & 7;
        int i7 = m6030b2 & 112;
        int width = i6 != 1 ? i6 != 5 ? rect.left : rect.right : rect.left + (rect.width() / 2);
        int height = i7 != 16 ? i7 != 80 ? rect.top : rect.bottom : rect.top + (rect.height() / 2);
        if (i4 == 1) {
            width -= i2 / 2;
        } else if (i4 != 5) {
            width -= i2;
        }
        if (i5 == 16) {
            height -= i3 / 2;
        } else if (i5 != 80) {
            height -= i3;
        }
        rect2.set(width, height, i2 + width, i3 + height);
    }

    /* renamed from: B */
    void mo2491B(View view, Rect rect) {
        rect.set(((C0414f) view.getLayoutParams()).mo2583h());
    }

    /* renamed from: C */
    C0414f mo2492C(View view) {
        C0414f c0414f = (C0414f) view.getLayoutParams();
        if (!c0414f.f2651b) {
            if (view instanceof AbstractC0410b) {
                AbstractC0411c mo33097getBehavior = ((AbstractC0410b) view).mo33097getBehavior();
                if (mo33097getBehavior == null) {
                    Log.e("CoordinatorLayout", "Attached behavior class is null");
                }
                c0414f.mo2589o(mo33097getBehavior);
            } else {
                AbstractC0412d abstractC0412d = null;
                for (Class<?> cls = view.getClass(); cls != null; cls = cls.getSuperclass()) {
                    abstractC0412d = (AbstractC0412d) cls.getAnnotation(AbstractC0412d.class);
                    if (abstractC0412d != null) {
                        break;
                    }
                }
                if (abstractC0412d != null) {
                    try {
                        c0414f.mo2589o(abstractC0412d.value().getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
                    } catch (Exception e) {
                        Log.e("CoordinatorLayout", "Default behavior class " + abstractC0412d.value().getName() + " could not be instantiated. Did you forget a default constructor?", e);
                    }
                }
            }
            c0414f.f2651b = true;
        }
        return c0414f;
    }

    /* renamed from: F */
    public boolean mo2493F(View view, int i, int i2) {
        Rect m2274f = m2274f();
        mo2540x(view, m2274f);
        try {
            return m2274f.contains(i, i2);
        } finally {
            m2266S(m2274f);
        }
    }

    /* renamed from: K */
    void mo2494K(View view, int i) {
        AbstractC0411c mo2581f;
        C0414f c0414f = (C0414f) view.getLayoutParams();
        if (c0414f.f2660k != null) {
            Rect m2274f = m2274f();
            Rect m2274f2 = m2274f();
            Rect m2274f3 = m2274f();
            mo2540x(c0414f.f2660k, m2274f);
            boolean z = false;
            mo2536u(view, false, m2274f2);
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            m2278z(view, i, m2274f, m2274f3, c0414f, measuredWidth, measuredHeight);
            if (m2274f3.left != m2274f2.left || m2274f3.top != m2274f2.top) {
                z = true;
            }
            m2276i(c0414f, m2274f3, measuredWidth, measuredHeight);
            int i2 = m2274f3.left - m2274f2.left;
            int i3 = m2274f3.top - m2274f2.top;
            if (i2 != 0) {
                C1132w.m6289X(view, i2);
            }
            if (i3 != 0) {
                C1132w.m6290Y(view, i3);
            }
            if (z && (mo2581f = c0414f.mo2581f()) != null) {
                mo2581f.mo2554h(this, view, c0414f.f2660k);
            }
            m2266S(m2274f);
            m2266S(m2274f2);
            m2266S(m2274f3);
        }
    }

    /* renamed from: L */
    final void mo2495L(int i) {
        boolean z;
        int m6249B = C1132w.m6249B(this);
        int size = this.f2628f.size();
        Rect m2274f = m2274f();
        Rect m2274f2 = m2274f();
        Rect m2274f3 = m2274f();
        for (int i2 = 0; i2 < size; i2++) {
            View view = this.f2628f.get(i2);
            C0414f c0414f = (C0414f) view.getLayoutParams();
            if (i != 0 || view.getVisibility() != 8) {
                for (int i3 = 0; i3 < i2; i3++) {
                    if (c0414f.f2661l == this.f2628f.get(i3)) {
                        mo2494K(view, m6249B);
                    }
                }
                mo2536u(view, true, m2274f2);
                if (c0414f.f2656g != 0 && !m2274f2.isEmpty()) {
                    int m6030b = C1083e.m6030b(c0414f.f2656g, m6249B);
                    int i4 = m6030b & 112;
                    if (i4 == 48) {
                        m2274f.top = Math.max(m2274f.top, m2274f2.bottom);
                    } else if (i4 == 80) {
                        m2274f.bottom = Math.max(m2274f.bottom, getHeight() - m2274f2.top);
                    }
                    int i5 = m6030b & 7;
                    if (i5 == 3) {
                        m2274f.left = Math.max(m2274f.left, m2274f2.right);
                    } else if (i5 == 5) {
                        m2274f.right = Math.max(m2274f.right, getWidth() - m2274f2.left);
                    }
                }
                if (c0414f.f2657h != 0 && view.getVisibility() == 0) {
                    m2262J(view, m2274f, m6249B);
                }
                if (i != 2) {
                    mo2491B(view, m2274f3);
                    if (!m2274f3.equals(m2274f2)) {
                        mo2498R(view, m2274f2);
                    }
                }
                for (int i6 = i2 + 1; i6 < size; i6++) {
                    View view2 = this.f2628f.get(i6);
                    C0414f c0414f2 = (C0414f) view2.getLayoutParams();
                    AbstractC0411c mo2581f = c0414f2.mo2581f();
                    if (mo2581f != null && mo2581f.mo2551e(this, view2, view)) {
                        if (i != 0 || !c0414f2.mo2582g()) {
                            if (i != 2) {
                                z = mo2581f.mo2554h(this, view2, view);
                            } else {
                                mo2581f.mo2555i(this, view2, view);
                                z = true;
                            }
                            if (i == 1) {
                                c0414f2.mo2590p(z);
                            }
                        } else {
                            c0414f2.mo2586k();
                        }
                    }
                }
            }
        }
        m2266S(m2274f);
        m2266S(m2274f2);
        m2266S(m2274f3);
    }

    /* renamed from: M */
    public void mo2496M(View view, int i) {
        C0414f c0414f = (C0414f) view.getLayoutParams();
        if (!c0414f.mo2576a()) {
            View view2 = c0414f.f2660k;
            if (view2 != null) {
                m2260H(view, view2, i);
                return;
            }
            int i2 = c0414f.f2654e;
            if (i2 >= 0) {
                m2261I(view, i2, i);
                return;
            } else {
                m2259G(view, i);
                return;
            }
        }
        throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
    }

    /* renamed from: N */
    public void mo2497N(View view, int i, int i2, int i3, int i4) {
        measureChildWithMargins(view, i, i2, i3, i4);
    }

    /* renamed from: R */
    void mo2498R(View view, Rect rect) {
        ((C0414f) view.getLayoutParams()).mo2591q(rect);
    }

    /* renamed from: T */
    void mo2499T() {
        if (this.f2636n && this.f2640r != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f2640r);
        }
        this.f2641s = false;
    }

    /* renamed from: a0 */
    final C1084e0 mo2500a0(C1084e0 c1084e0) {
        if (!C1058c.m5954a(this.f2642t, c1084e0)) {
            this.f2642t = c1084e0;
            boolean z = true;
            boolean z2 = c1084e0 != null && c1084e0.mo5959h() > 0;
            this.f2643u = z2;
            if (z2 || getBackground() != null) {
                z = false;
            }
            setWillNotDraw(z);
            C1084e0 m2277j = m2277j(c1084e0);
            requestLayout();
            return m2277j;
        }
        return c1084e0;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C0414f) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        C0414f c0414f = (C0414f) view.getLayoutParams();
        AbstractC0411c abstractC0411c = c0414f.f2650a;
        if (abstractC0411c != null) {
            float mo2550d = abstractC0411c.mo2550d(this, view);
            if (mo2550d > 0.0f) {
                if (this.f2632j == null) {
                    this.f2632j = new Paint();
                }
                this.f2632j.setColor(c0414f.f2650a.mo2549c(this, view));
                this.f2632j.setAlpha(m2275h(Math.round(mo2550d * 255.0f), 0, 255));
                int save = canvas.save();
                if (view.isOpaque()) {
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), Region.Op.DIFFERENCE);
                }
                canvas.drawRect(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom(), this.f2632j);
                canvas.restoreToCount(save);
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f2644v;
        boolean z = false;
        if (drawable != null && drawable.isStateful()) {
            z = false | drawable.setState(drawableState);
        }
        if (z) {
            invalidate();
        }
    }

    @Override // p006b.p028g.p038l.AbstractC1123n
    /* renamed from: e */
    public void mo927e(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        AbstractC0411c mo2581f;
        int childCount = getChildCount();
        boolean z = false;
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                C0414f c0414f = (C0414f) childAt.getLayoutParams();
                if (c0414f.mo2585j(i5) && (mo2581f = c0414f.mo2581f()) != null) {
                    int[] iArr2 = this.f2633k;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    mo2581f.mo2566t(this, childAt, view, i, i2, i3, i4, i5, iArr2);
                    int[] iArr3 = this.f2633k;
                    i6 = i3 > 0 ? Math.max(i6, iArr3[0]) : Math.min(i6, iArr3[0]);
                    i7 = i4 > 0 ? Math.max(i7, this.f2633k[1]) : Math.min(i7, this.f2633k[1]);
                    z = true;
                }
            }
        }
        iArr[0] = iArr[0] + i6;
        iArr[1] = iArr[1] + i7;
        if (z) {
            mo2495L(1);
        }
    }

    /* renamed from: g */
    void mo2504g() {
        if (this.f2636n) {
            if (this.f2640r == null) {
                this.f2640r = new ViewTreeObserver$OnPreDrawListenerC0415g();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f2640r);
        }
        this.f2641s = true;
    }

    final List<View> getDependencySortedChildren() {
        m2265Q();
        return Collections.unmodifiableList(this.f2628f);
    }

    public final C1084e0 getLastWindowInsets() {
        return this.f2642t;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f2647y.mo6089a();
    }

    public Drawable getStatusBarBackground() {
        return this.f2644v;
    }

    @Override // android.view.View
    protected int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingTop() + getPaddingBottom());
    }

    @Override // android.view.View
    protected int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingLeft() + getPaddingRight());
    }

    @Override // p006b.p028g.p038l.AbstractC1122m
    /* renamed from: k */
    public void mo940k(View view, int i, int i2, int i3, int i4, int i5) {
        mo927e(view, i, i2, i3, i4, 0, this.f2634l);
    }

    @Override // p006b.p028g.p038l.AbstractC1122m
    /* renamed from: l */
    public boolean mo941l(View view, View view2, int i, int i2) {
        int childCount = getChildCount();
        boolean z = false;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                C0414f c0414f = (C0414f) childAt.getLayoutParams();
                AbstractC0411c mo2581f = c0414f.mo2581f();
                if (mo2581f != null) {
                    boolean mo2543A = mo2581f.mo2543A(this, childAt, view, view2, i, i2);
                    z |= mo2543A;
                    c0414f.mo2592r(i2, mo2543A);
                } else {
                    c0414f.mo2592r(i2, false);
                }
            }
        }
        return z;
    }

    @Override // p006b.p028g.p038l.AbstractC1122m
    /* renamed from: m */
    public void mo942m(View view, View view2, int i, int i2) {
        AbstractC0411c mo2581f;
        this.f2647y.mo6091c(view, view2, i, i2);
        this.f2639q = view2;
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            C0414f c0414f = (C0414f) childAt.getLayoutParams();
            if (c0414f.mo2585j(i2) && (mo2581f = c0414f.mo2581f()) != null) {
                mo2581f.mo2568v(this, childAt, view, view2, i, i2);
            }
        }
    }

    @Override // p006b.p028g.p038l.AbstractC1122m
    /* renamed from: n */
    public void mo943n(View view, int i) {
        this.f2647y.mo6093e(view, i);
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            C0414f c0414f = (C0414f) childAt.getLayoutParams();
            if (c0414f.mo2585j(i)) {
                AbstractC0411c mo2581f = c0414f.mo2581f();
                if (mo2581f != null) {
                    mo2581f.mo2545C(this, childAt, view, i);
                }
                c0414f.mo2587l(i);
                c0414f.mo2586k();
            }
        }
        this.f2639q = null;
    }

    @Override // p006b.p028g.p038l.AbstractC1122m
    /* renamed from: o */
    public void mo944o(View view, int i, int i2, int[] iArr, int i3) {
        AbstractC0411c mo2581f;
        int childCount = getChildCount();
        boolean z = false;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                C0414f c0414f = (C0414f) childAt.getLayoutParams();
                if (c0414f.mo2585j(i3) && (mo2581f = c0414f.mo2581f()) != null) {
                    int[] iArr2 = this.f2633k;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    mo2581f.mo2563q(this, childAt, view, i, i2, iArr2, i3);
                    int[] iArr3 = this.f2633k;
                    i4 = i > 0 ? Math.max(i4, iArr3[0]) : Math.min(i4, iArr3[0]);
                    int[] iArr4 = this.f2633k;
                    i5 = i2 > 0 ? Math.max(i5, iArr4[1]) : Math.min(i5, iArr4[1]);
                    z = true;
                }
            }
        }
        iArr[0] = i4;
        iArr[1] = i5;
        if (z) {
            mo2495L(1);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m2267U(false);
        if (this.f2641s) {
            if (this.f2640r == null) {
                this.f2640r = new ViewTreeObserver$OnPreDrawListenerC0415g();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f2640r);
        }
        if (this.f2642t == null && C1132w.m6340y(this)) {
            C1132w.m6313k0(this);
        }
        this.f2636n = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m2267U(false);
        if (this.f2641s && this.f2640r != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f2640r);
        }
        View view = this.f2639q;
        if (view != null) {
            onStopNestedScroll(view);
        }
        this.f2636n = false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f2643u || this.f2644v == null) {
            return;
        }
        C1084e0 c1084e0 = this.f2642t;
        int mo5959h = c1084e0 != null ? c1084e0.mo5959h() : 0;
        if (mo5959h <= 0) {
            return;
        }
        this.f2644v.setBounds(0, 0, getWidth(), mo5959h);
        this.f2644v.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            m2267U(true);
        }
        boolean m2264P = m2264P(motionEvent, 0);
        if (actionMasked == 1 || actionMasked == 3) {
            m2267U(true);
        }
        return m2264P;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        AbstractC0411c mo2581f;
        int m6249B = C1132w.m6249B(this);
        int size = this.f2628f.size();
        for (int i5 = 0; i5 < size; i5++) {
            View view = this.f2628f.get(i5);
            if (view.getVisibility() != 8 && ((mo2581f = ((C0414f) view.getLayoutParams()).mo2581f()) == null || !mo2581f.mo2558l(this, view, m6249B))) {
                mo2496M(view, m6249B);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x011a, code lost:
        if (r0.mo2559m(r30, r20, r11, r21, r23, 0) == false) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x011d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        AbstractC0411c mo2581f;
        C0414f c0414f;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        m2265Q();
        mo2524q();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int m6249B = C1132w.m6249B(this);
        boolean z = m6249B == 1;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        int i13 = paddingLeft + paddingRight;
        int i14 = paddingTop + paddingBottom;
        int suggestedMinimumWidth = getSuggestedMinimumWidth();
        int suggestedMinimumHeight = getSuggestedMinimumHeight();
        boolean z2 = this.f2642t != null && C1132w.m6340y(this);
        int size3 = this.f2628f.size();
        int i15 = suggestedMinimumWidth;
        int i16 = suggestedMinimumHeight;
        int i17 = 0;
        int i18 = 0;
        while (i18 < size3) {
            View view = this.f2628f.get(i18);
            if (view.getVisibility() == 8) {
                i11 = i18;
                i8 = size3;
                i9 = paddingLeft;
            } else {
                C0414f c0414f2 = (C0414f) view.getLayoutParams();
                int i19 = c0414f2.f2654e;
                if (i19 < 0 || mode == 0) {
                    i3 = i17;
                } else {
                    int m2256A = m2256A(i19);
                    int m6030b = C1083e.m6030b(m2270X(c0414f2.f2652c), m6249B) & 7;
                    i3 = i17;
                    if ((m6030b == 3 && !z) || (m6030b == 5 && z)) {
                        i4 = Math.max(0, (size - paddingRight) - m2256A);
                    } else if ((m6030b == 5 && !z) || (m6030b == 3 && z)) {
                        i4 = Math.max(0, m2256A - paddingLeft);
                    }
                    if (z2 || C1132w.m6340y(view)) {
                        i5 = i;
                        i6 = i2;
                    } else {
                        i5 = View.MeasureSpec.makeMeasureSpec(size - (this.f2642t.mo5957f() + this.f2642t.mo5958g()), mode);
                        i6 = View.MeasureSpec.makeMeasureSpec(size2 - (this.f2642t.mo5959h() + this.f2642t.mo5955e()), mode2);
                    }
                    mo2581f = c0414f2.mo2581f();
                    if (mo2581f == null) {
                        c0414f = c0414f2;
                        i10 = i3;
                        i11 = i18;
                        i7 = i16;
                        i9 = paddingLeft;
                        i12 = i15;
                        i8 = size3;
                    } else {
                        c0414f = c0414f2;
                        i7 = i16;
                        i8 = size3;
                        i9 = paddingLeft;
                        i10 = i3;
                        i11 = i18;
                        i12 = i15;
                    }
                    mo2497N(view, i5, i4, i6, 0);
                    C0414f c0414f3 = c0414f;
                    int max = Math.max(i12, i13 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c0414f3).leftMargin + ((ViewGroup.MarginLayoutParams) c0414f3).rightMargin);
                    int max2 = Math.max(i7, i14 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0414f3).topMargin + ((ViewGroup.MarginLayoutParams) c0414f3).bottomMargin);
                    i17 = View.combineMeasuredStates(i10, view.getMeasuredState());
                    i15 = max;
                    i16 = max2;
                }
                i4 = 0;
                if (z2) {
                }
                i5 = i;
                i6 = i2;
                mo2581f = c0414f2.mo2581f();
                if (mo2581f == null) {
                }
                mo2497N(view, i5, i4, i6, 0);
                C0414f c0414f32 = c0414f;
                int max3 = Math.max(i12, i13 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c0414f32).leftMargin + ((ViewGroup.MarginLayoutParams) c0414f32).rightMargin);
                int max22 = Math.max(i7, i14 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0414f32).topMargin + ((ViewGroup.MarginLayoutParams) c0414f32).bottomMargin);
                i17 = View.combineMeasuredStates(i10, view.getMeasuredState());
                i15 = max3;
                i16 = max22;
            }
            i18 = i11 + 1;
            paddingLeft = i9;
            size3 = i8;
        }
        int i20 = i17;
        setMeasuredDimension(View.resolveSizeAndState(i15, i, (-16777216) & i20), View.resolveSizeAndState(i16, i2, i20 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1124o
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        AbstractC0411c mo2581f;
        int childCount = getChildCount();
        boolean z2 = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() != 8) {
                C0414f c0414f = (C0414f) childAt.getLayoutParams();
                if (c0414f.mo2585j(0) && (mo2581f = c0414f.mo2581f()) != null) {
                    z2 |= mo2581f.mo2560n(this, childAt, view, f, f2, z);
                }
            }
        }
        if (z2) {
            mo2495L(1);
        }
        return z2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1124o
    public boolean onNestedPreFling(View view, float f, float f2) {
        AbstractC0411c mo2581f;
        int childCount = getChildCount();
        boolean z = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() != 8) {
                C0414f c0414f = (C0414f) childAt.getLayoutParams();
                if (c0414f.mo2585j(0) && (mo2581f = c0414f.mo2581f()) != null) {
                    z |= mo2581f.mo2561o(this, childAt, view, f, f2);
                }
            }
        }
        return z;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1124o
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        mo944o(view, i, i2, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1124o
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        mo940k(view, i, i2, i3, i4, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1124o
    public void onNestedScrollAccepted(View view, View view2, int i) {
        mo942m(view, view2, i, 0);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof C0416h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0416h c0416h = (C0416h) parcelable;
        super.onRestoreInstanceState(c0416h.mo6138l());
        SparseArray<Parcelable> sparseArray = c0416h.f2669c;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int id = childAt.getId();
            AbstractC0411c mo2581f = mo2492C(childAt).mo2581f();
            if (id != -1 && mo2581f != null && (parcelable2 = sparseArray.get(id)) != null) {
                mo2581f.mo2570x(this, childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Parcelable mo2571y;
        C0416h c0416h = new C0416h(super.onSaveInstanceState());
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int id = childAt.getId();
            AbstractC0411c mo2581f = ((C0414f) childAt.getLayoutParams()).mo2581f();
            if (id != -1 && mo2581f != null && (mo2571y = mo2581f.mo2571y(this, childAt)) != null) {
                sparseArray.append(id, mo2571y);
            }
        }
        c0416h.f2669c = sparseArray;
        return c0416h;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1124o
    public boolean onStartNestedScroll(View view, View view2, int i) {
        return mo941l(view, view2, i, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1124o
    public void onStopNestedScroll(View view) {
        mo943n(view, 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0012, code lost:
        if (r3 != false) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean mo2546D;
        MotionEvent motionEvent2;
        int actionMasked = motionEvent.getActionMasked();
        if (this.f2638p == null) {
            z = m2264P(motionEvent, 1);
        } else {
            z = false;
        }
        AbstractC0411c mo2581f = ((C0414f) this.f2638p.getLayoutParams()).mo2581f();
        if (mo2581f != null) {
            mo2546D = mo2581f.mo2546D(this, this.f2638p, motionEvent);
            motionEvent2 = null;
            if (this.f2638p != null) {
                mo2546D |= super.onTouchEvent(motionEvent);
            } else if (z) {
                long uptimeMillis = SystemClock.uptimeMillis();
                motionEvent2 = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(motionEvent2);
            }
            if (motionEvent2 != null) {
                motionEvent2.recycle();
            }
            if (actionMasked != 1 || actionMasked == 3) {
                m2267U(false);
            }
            return mo2546D;
        }
        mo2546D = false;
        motionEvent2 = null;
        if (this.f2638p != null) {
        }
        if (motionEvent2 != null) {
        }
        if (actionMasked != 1) {
        }
        m2267U(false);
        return mo2546D;
    }

    /* renamed from: p */
    public void mo2523p(View view) {
        List mo2606g = this.f2629g.mo2606g(view);
        if (mo2606g == null || mo2606g.isEmpty()) {
            return;
        }
        for (int i = 0; i < mo2606g.size(); i++) {
            View view2 = (View) mo2606g.get(i);
            AbstractC0411c mo2581f = ((C0414f) view2.getLayoutParams()).mo2581f();
            if (mo2581f != null) {
                mo2581f.mo2554h(this, view2, view);
            }
        }
    }

    /* renamed from: q */
    void mo2524q() {
        int childCount = getChildCount();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= childCount) {
                break;
            } else if (m2258E(getChildAt(i))) {
                z = true;
                break;
            } else {
                i++;
            }
        }
        if (z != this.f2641s) {
            if (z) {
                mo2504g();
            } else {
                mo2499T();
            }
        }
    }

    @Override // android.view.ViewGroup
    /* renamed from: r */
    public C0414f generateDefaultLayoutParams() {
        return new C0414f(-2, -2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        AbstractC0411c mo2581f = ((C0414f) view.getLayoutParams()).mo2581f();
        if (mo2581f == null || !mo2581f.mo2569w(this, view, rect, z)) {
            return super.requestChildRectangleOnScreen(view, rect, z);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        if (!z || this.f2635m) {
            return;
        }
        m2267U(false);
        this.f2635m = true;
    }

    @Override // android.view.ViewGroup
    /* renamed from: s */
    public C0414f generateLayoutParams(AttributeSet attributeSet) {
        return new C0414f(getContext(), attributeSet);
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z) {
        super.setFitsSystemWindows(z);
        m2273b0();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f2645w = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable drawable) {
        Drawable drawable2 = this.f2644v;
        if (drawable2 != drawable) {
            Drawable drawable3 = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            if (drawable != null) {
                drawable3 = drawable.mutate();
            }
            this.f2644v = drawable3;
            if (drawable3 != null) {
                if (drawable3.isStateful()) {
                    this.f2644v.setState(getDrawableState());
                }
                C0474a.m2573m(this.f2644v, C1132w.m6249B(this));
                this.f2644v.setVisible(getVisibility() == 0, false);
                this.f2644v.setCallback(this);
            }
            C1132w.m6299d0(this);
        }
    }

    public void setStatusBarBackgroundColor(int i) {
        setStatusBarBackground(new ColorDrawable(i));
    }

    public void setStatusBarBackgroundResource(int i) {
        setStatusBarBackground(i != 0 ? C0453b.m2468d(getContext(), i) : null);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.f2644v;
        if (drawable == null || drawable.isVisible() == z) {
            return;
        }
        this.f2644v.setVisible(z, false);
    }

    @Override // android.view.ViewGroup
    /* renamed from: t */
    public C0414f generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0414f ? new C0414f((C0414f) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0414f((ViewGroup.MarginLayoutParams) layoutParams) : new C0414f(layoutParams);
    }

    /* renamed from: u */
    void mo2536u(View view, boolean z, Rect rect) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z) {
            mo2540x(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    /* renamed from: v */
    public List<View> mo2537v(View view) {
        List<View> mo2607h = this.f2629g.mo2607h(view);
        this.f2631i.clear();
        if (mo2607h != null) {
            this.f2631i.addAll(mo2607h);
        }
        return this.f2631i;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f2644v;
    }

    /* renamed from: w */
    public List<View> mo2539w(View view) {
        List mo2606g = this.f2629g.mo2606g(view);
        this.f2631i.clear();
        if (mo2606g != null) {
            this.f2631i.addAll(mo2606g);
        }
        return this.f2631i;
    }

    /* renamed from: x */
    void mo2540x(View view, Rect rect) {
        C0420b.m2372a(this, view, rect);
    }

    /* renamed from: y */
    void mo2541y(View view, int i, Rect rect, Rect rect2) {
        C0414f c0414f = (C0414f) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        m2278z(view, i, rect, rect2, c0414f, measuredWidth, measuredHeight);
        m2276i(c0414f, rect2, measuredWidth, measuredHeight);
    }
}
