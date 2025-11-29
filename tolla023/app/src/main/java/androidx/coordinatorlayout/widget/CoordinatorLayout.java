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
import androidx.core.content.C0464b;
import androidx.core.graphics.drawable.C0485a;
import com.p385uc.crashsdk.export.LogType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p006b.p027f.C1019a;
import p006b.p027f.C1020b;
import p006b.p027f.C1021c;
import p006b.p028g.p037k.AbstractC1086e;
import p006b.p028g.p037k.C1084c;
import p006b.p028g.p037k.C1088g;
import p006b.p028g.p038l.AbstractC1148m;
import p006b.p028g.p038l.AbstractC1149n;
import p006b.p028g.p038l.AbstractC1152q;
import p006b.p028g.p038l.C1109e;
import p006b.p028g.p038l.C1110e0;
import p006b.p028g.p038l.C1151p;
import p006b.p028g.p038l.C1158w;
import p006b.p042i.p043a.AbstractC1179a;

/* loaded from: classes.dex */
public class CoordinatorLayout extends ViewGroup implements AbstractC1148m, AbstractC1149n {

    /* renamed from: a */
    static final String f2623a;

    /* renamed from: b */
    static final Class<?>[] f2624b;

    /* renamed from: c */
    static final ThreadLocal<Map<String, Constructor<AbstractC0422c>>> f2625c;

    /* renamed from: d */
    static final Comparator<View> f2626d;

    /* renamed from: e */
    private static final AbstractC1086e<Rect> f2627e;

    /* renamed from: f */
    private final List<View> f2628f;

    /* renamed from: g */
    private final C0430a<View> f2629g;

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
    private ViewTreeObserver$OnPreDrawListenerC0426g f2640r;

    /* renamed from: s */
    private boolean f2641s;

    /* renamed from: t */
    private C1110e0 f2642t;

    /* renamed from: u */
    private boolean f2643u;

    /* renamed from: v */
    private Drawable f2644v;

    /* renamed from: w */
    ViewGroup.OnHierarchyChangeListener f2645w;

    /* renamed from: x */
    private AbstractC1152q f2646x;

    /* renamed from: y */
    private final C1151p f2647y;

    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$a */
    /* loaded from: classes.dex */
    public class C0420a implements AbstractC1152q {
        C0420a() {
            CoordinatorLayout.this = r1;
        }

        @Override // p006b.p028g.p038l.AbstractC1152q
        /* renamed from: a */
        public C1110e0 mo9903a(View view, C1110e0 c1110e0) {
            return CoordinatorLayout.this.m25837a0(c1110e0);
        }
    }

    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$b */
    /* loaded from: classes.dex */
    public interface AbstractC0421b {
        /* renamed from: getBehavior */
        AbstractC0422c mo27667getBehavior();
    }

    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0422c<V extends View> {
        public AbstractC0422c() {
        }

        public AbstractC0422c(Context context, AttributeSet attributeSet) {
        }

        /* renamed from: A */
        public boolean mo11175A(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i, int i2) {
            if (i2 == 0) {
                return m25808z(coordinatorLayout, v, view, view2, i);
            }
            return false;
        }

        @Deprecated
        /* renamed from: B */
        public void m25819B(CoordinatorLayout coordinatorLayout, V v, View view) {
        }

        /* renamed from: C */
        public void mo11173C(CoordinatorLayout coordinatorLayout, V v, View view, int i) {
            if (i == 0) {
                m25819B(coordinatorLayout, v, view);
            }
        }

        /* renamed from: D */
        public boolean mo9400D(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
            return false;
        }

        /* renamed from: a */
        public boolean m25818a(CoordinatorLayout coordinatorLayout, V v) {
            return m25816d(coordinatorLayout, v) > 0.0f;
        }

        /* renamed from: b */
        public boolean mo10505b(CoordinatorLayout coordinatorLayout, V v, Rect rect) {
            return false;
        }

        /* renamed from: c */
        public int m25817c(CoordinatorLayout coordinatorLayout, V v) {
            return -16777216;
        }

        /* renamed from: d */
        public float m25816d(CoordinatorLayout coordinatorLayout, V v) {
            return 0.0f;
        }

        /* renamed from: e */
        public boolean mo9397e(CoordinatorLayout coordinatorLayout, V v, View view) {
            return false;
        }

        /* renamed from: f */
        public C1110e0 m25815f(CoordinatorLayout coordinatorLayout, V v, C1110e0 c1110e0) {
            return c1110e0;
        }

        /* renamed from: g */
        public void mo9401g(C0425f c0425f) {
        }

        /* renamed from: h */
        public boolean mo9425h(CoordinatorLayout coordinatorLayout, V v, View view) {
            return false;
        }

        /* renamed from: i */
        public void mo11376i(CoordinatorLayout coordinatorLayout, V v, View view) {
        }

        /* renamed from: j */
        public void mo11141j() {
        }

        /* renamed from: k */
        public boolean mo9905k(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
            return false;
        }

        /* renamed from: l */
        public boolean mo9424l(CoordinatorLayout coordinatorLayout, V v, int i) {
            return false;
        }

        /* renamed from: m */
        public boolean mo11331m(CoordinatorLayout coordinatorLayout, V v, int i, int i2, int i3, int i4) {
            return false;
        }

        /* renamed from: n */
        public boolean m25814n(CoordinatorLayout coordinatorLayout, V v, View view, float f, float f2, boolean z) {
            return false;
        }

        /* renamed from: o */
        public boolean mo11135o(CoordinatorLayout coordinatorLayout, V v, View view, float f, float f2) {
            return false;
        }

        @Deprecated
        /* renamed from: p */
        public void m25813p(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int[] iArr) {
        }

        /* renamed from: q */
        public void mo11132q(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int[] iArr, int i3) {
            if (i3 == 0) {
                m25813p(coordinatorLayout, v, view, i, i2, iArr);
            }
        }

        @Deprecated
        /* renamed from: r */
        public void m25812r(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int i3, int i4) {
        }

        @Deprecated
        /* renamed from: s */
        public void m25811s(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int i3, int i4, int i5) {
            if (i5 == 0) {
                m25812r(coordinatorLayout, v, view, i, i2, i3, i4);
            }
        }

        /* renamed from: t */
        public void mo11128t(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
            iArr[0] = iArr[0] + i3;
            iArr[1] = iArr[1] + i4;
            m25811s(coordinatorLayout, v, view, i, i2, i3, i4, i5);
        }

        @Deprecated
        /* renamed from: u */
        public void m25810u(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i) {
        }

        /* renamed from: v */
        public void m25809v(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i, int i2) {
            if (i2 == 0) {
                m25810u(coordinatorLayout, v, view, view2, i);
            }
        }

        /* renamed from: w */
        public boolean mo11375w(CoordinatorLayout coordinatorLayout, V v, Rect rect, boolean z) {
            return false;
        }

        /* renamed from: x */
        public void mo11123x(CoordinatorLayout coordinatorLayout, V v, Parcelable parcelable) {
        }

        /* renamed from: y */
        public Parcelable mo11121y(CoordinatorLayout coordinatorLayout, V v) {
            return View.BaseSavedState.EMPTY_STATE;
        }

        @Deprecated
        /* renamed from: z */
        public boolean m25808z(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i) {
            return false;
        }
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Deprecated
    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$d */
    /* loaded from: classes.dex */
    public @interface AbstractC0423d {
        Class<? extends AbstractC0422c> value();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$e */
    /* loaded from: classes.dex */
    public class ViewGroup$OnHierarchyChangeListenerC0424e implements ViewGroup.OnHierarchyChangeListener {
        ViewGroup$OnHierarchyChangeListenerC0424e() {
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
            CoordinatorLayout.this.m25852L(2);
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f2645w;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }

    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$f */
    /* loaded from: classes.dex */
    public static class C0425f extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        AbstractC0422c f2650a;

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

        public C0425f(int i, int i2) {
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

        C0425f(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f2651b = false;
            this.f2652c = 0;
            this.f2653d = 0;
            this.f2654e = -1;
            this.f2655f = -1;
            this.f2656g = 0;
            this.f2657h = 0;
            this.f2666q = new Rect();
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1021c.f5398e);
            this.f2652c = obtainStyledAttributes.getInteger(C1021c.f5399f, 0);
            this.f2655f = obtainStyledAttributes.getResourceId(C1021c.f5400g, -1);
            this.f2653d = obtainStyledAttributes.getInteger(C1021c.f5401h, 0);
            this.f2654e = obtainStyledAttributes.getInteger(C1021c.f5405l, -1);
            this.f2656g = obtainStyledAttributes.getInt(C1021c.f5404k, 0);
            this.f2657h = obtainStyledAttributes.getInt(C1021c.f5403j, 0);
            int i = C1021c.f5402i;
            boolean hasValue = obtainStyledAttributes.hasValue(i);
            this.f2651b = hasValue;
            if (hasValue) {
                this.f2650a = CoordinatorLayout.m25849O(context, attributeSet, obtainStyledAttributes.getString(i));
            }
            obtainStyledAttributes.recycle();
            AbstractC0422c abstractC0422c = this.f2650a;
            if (abstractC0422c != null) {
                abstractC0422c.mo9401g(this);
            }
        }

        public C0425f(ViewGroup.LayoutParams layoutParams) {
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

        public C0425f(ViewGroup.MarginLayoutParams marginLayoutParams) {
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

        public C0425f(C0425f c0425f) {
            super((ViewGroup.MarginLayoutParams) c0425f);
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
        private void m25794n(View view, CoordinatorLayout coordinatorLayout) {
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
        private boolean m25789s(View view, int i) {
            int m22842b = C1109e.m22842b(((C0425f) view.getLayoutParams()).f2656g, i);
            return m22842b != 0 && (C1109e.m22842b(this.f2657h, i) & m22842b) == m22842b;
        }

        /* renamed from: t */
        private boolean m25788t(View view, CoordinatorLayout coordinatorLayout) {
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
        boolean m25807a() {
            return this.f2660k == null && this.f2655f != -1;
        }

        /* renamed from: b */
        boolean m25806b(CoordinatorLayout coordinatorLayout, View view, View view2) {
            AbstractC0422c abstractC0422c;
            return view2 == this.f2661l || m25789s(view2, C1158w.m22644B(coordinatorLayout)) || ((abstractC0422c = this.f2650a) != null && abstractC0422c.mo9397e(coordinatorLayout, view, view2));
        }

        /* renamed from: c */
        boolean m25805c() {
            if (this.f2650a == null) {
                this.f2662m = false;
            }
            return this.f2662m;
        }

        /* renamed from: d */
        View m25804d(CoordinatorLayout coordinatorLayout, View view) {
            if (this.f2655f == -1) {
                this.f2661l = null;
                this.f2660k = null;
                return null;
            }
            if (this.f2660k == null || !m25788t(view, coordinatorLayout)) {
                m25794n(view, coordinatorLayout);
            }
            return this.f2660k;
        }

        /* renamed from: e */
        public int m25803e() {
            return this.f2655f;
        }

        /* renamed from: f */
        public AbstractC0422c m25802f() {
            return this.f2650a;
        }

        /* renamed from: g */
        boolean m25801g() {
            return this.f2665p;
        }

        /* renamed from: h */
        Rect m25800h() {
            return this.f2666q;
        }

        /* renamed from: i */
        boolean m25799i(CoordinatorLayout coordinatorLayout, View view) {
            boolean z = this.f2662m;
            if (z) {
                return true;
            }
            AbstractC0422c abstractC0422c = this.f2650a;
            boolean m25818a = (abstractC0422c != null ? abstractC0422c.m25818a(coordinatorLayout, view) : false) | z;
            this.f2662m = m25818a;
            return m25818a;
        }

        /* renamed from: j */
        boolean m25798j(int i) {
            if (i != 0) {
                if (i == 1) {
                    return this.f2664o;
                }
                return false;
            }
            return this.f2663n;
        }

        /* renamed from: k */
        void m25797k() {
            this.f2665p = false;
        }

        /* renamed from: l */
        void m25796l(int i) {
            m25790r(i, false);
        }

        /* renamed from: m */
        void m25795m() {
            this.f2662m = false;
        }

        /* renamed from: o */
        public void m25793o(AbstractC0422c abstractC0422c) {
            AbstractC0422c abstractC0422c2 = this.f2650a;
            if (abstractC0422c2 != abstractC0422c) {
                if (abstractC0422c2 != null) {
                    abstractC0422c2.mo11141j();
                }
                this.f2650a = abstractC0422c;
                this.f2667r = null;
                this.f2651b = true;
                if (abstractC0422c == null) {
                    return;
                }
                abstractC0422c.mo9401g(this);
            }
        }

        /* renamed from: p */
        void m25792p(boolean z) {
            this.f2665p = z;
        }

        /* renamed from: q */
        void m25791q(Rect rect) {
            this.f2666q.set(rect);
        }

        /* renamed from: r */
        void m25790r(int i, boolean z) {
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
    public class ViewTreeObserver$OnPreDrawListenerC0426g implements ViewTreeObserver.OnPreDrawListener {
        ViewTreeObserver$OnPreDrawListenerC0426g() {
            CoordinatorLayout.this = r1;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            CoordinatorLayout.this.m25852L(0);
            return true;
        }
    }

    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$h */
    /* loaded from: classes.dex */
    public static class C0427h extends AbstractC1179a {
        public static final Parcelable.Creator<C0427h> CREATOR = new C0428a();

        /* renamed from: c */
        SparseArray<Parcelable> f2669c;

        /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$h$a */
        /* loaded from: classes.dex */
        static class C0428a implements Parcelable.ClassLoaderCreator<C0427h> {
            C0428a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C0427h createFromParcel(Parcel parcel) {
                return new C0427h(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public C0427h createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C0427h(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public C0427h[] newArray(int i) {
                return new C0427h[i];
            }
        }

        public C0427h(Parcel parcel, ClassLoader classLoader) {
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

        public C0427h(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // p006b.p042i.p043a.AbstractC1179a, android.os.Parcelable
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
    static class C0429i implements Comparator<View> {
        C0429i() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(View view, View view2) {
            float m22622M = C1158w.m22622M(view);
            float m22622M2 = C1158w.m22622M(view2);
            if (m22622M > m22622M2) {
                return -1;
            }
            return m22622M < m22622M2 ? 1 : 0;
        }
    }

    static {
        Package r0 = CoordinatorLayout.class.getPackage();
        f2623a = r0 != null ? r0.getName() : null;
        if (Build.VERSION.SDK_INT >= 21) {
            f2626d = new C0429i();
        } else {
            f2626d = null;
        }
        f2624b = new Class[]{Context.class, AttributeSet.class};
        f2625c = new ThreadLocal<>();
        f2627e = new C1088g(12);
    }

    public CoordinatorLayout(Context context) {
        this(context, null);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C1019a.f5392a);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f2628f = new ArrayList();
        this.f2629g = new C0430a<>();
        this.f2630h = new ArrayList();
        this.f2631i = new ArrayList();
        this.f2633k = new int[2];
        this.f2634l = new int[2];
        this.f2647y = new C1151p(this);
        int[] iArr = C1021c.f5395b;
        TypedArray obtainStyledAttributes = i == 0 ? context.obtainStyledAttributes(attributeSet, iArr, 0, C1020b.f5393a) : context.obtainStyledAttributes(attributeSet, iArr, i, 0);
        if (Build.VERSION.SDK_INT >= 29) {
            int[] iArr2 = C1021c.f5395b;
            if (i == 0) {
                saveAttributeDataForStyleable(context, iArr2, attributeSet, obtainStyledAttributes, 0, C1020b.f5393a);
            } else {
                saveAttributeDataForStyleable(context, iArr2, attributeSet, obtainStyledAttributes, i, 0);
            }
        }
        int resourceId = obtainStyledAttributes.getResourceId(C1021c.f5396c, 0);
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
        this.f2644v = obtainStyledAttributes.getDrawable(C1021c.f5397d);
        obtainStyledAttributes.recycle();
        m25836b0();
        super.setOnHierarchyChangeListener(new ViewGroup$OnHierarchyChangeListenerC0424e());
        if (C1158w.m22551z(this) == 0) {
            C1158w.m22552y0(this, 1);
        }
    }

    /* renamed from: A */
    private int m25863A(int i) {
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
    private void m25860D(List<View> list) {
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
    private boolean m25859E(View view) {
        return this.f2629g.m25774j(view);
    }

    /* renamed from: G */
    private void m25857G(View view, int i) {
        C0425f c0425f = (C0425f) view.getLayoutParams();
        Rect m25835f = m25835f();
        m25835f.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c0425f).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) c0425f).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) c0425f).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) c0425f).bottomMargin);
        if (this.f2642t != null && C1158w.m22553y(this) && !C1158w.m22553y(view)) {
            m25835f.left += this.f2642t.m22836f();
            m25835f.top += this.f2642t.m22834h();
            m25835f.right -= this.f2642t.m22835g();
            m25835f.bottom -= this.f2642t.m22837e();
        }
        Rect m25835f2 = m25835f();
        C1109e.m22843a(m25841W(c0425f.f2652c), view.getMeasuredWidth(), view.getMeasuredHeight(), m25835f, m25835f2, i);
        view.layout(m25835f2.left, m25835f2.top, m25835f2.right, m25835f2.bottom);
        m25845S(m25835f);
        m25845S(m25835f2);
    }

    /* renamed from: H */
    private void m25856H(View view, View view2, int i) {
        Rect m25835f = m25835f();
        Rect m25835f2 = m25835f();
        try {
            m25822x(view2, m25835f);
            m25821y(view, i, m25835f, m25835f2);
            view.layout(m25835f2.left, m25835f2.top, m25835f2.right, m25835f2.bottom);
        } finally {
            m25845S(m25835f);
            m25845S(m25835f2);
        }
    }

    /* renamed from: I */
    private void m25855I(View view, int i, int i2) {
        C0425f c0425f = (C0425f) view.getLayoutParams();
        int m22842b = C1109e.m22842b(m25840X(c0425f.f2652c), i2);
        int i3 = m22842b & 7;
        int i4 = m22842b & 112;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (i2 == 1) {
            i = width - i;
        }
        int m25863A = m25863A(i) - measuredWidth;
        int i5 = 0;
        if (i3 == 1) {
            m25863A += measuredWidth / 2;
        } else if (i3 == 5) {
            m25863A += measuredWidth;
        }
        if (i4 == 16) {
            i5 = 0 + (measuredHeight / 2);
        } else if (i4 == 80) {
            i5 = measuredHeight + 0;
        }
        int max = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c0425f).leftMargin, Math.min(m25863A, ((width - getPaddingRight()) - measuredWidth) - ((ViewGroup.MarginLayoutParams) c0425f).rightMargin));
        int max2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) c0425f).topMargin, Math.min(i5, ((height - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) c0425f).bottomMargin));
        view.layout(max, max2, measuredWidth + max, measuredHeight + max2);
    }

    /* renamed from: J */
    private void m25854J(View view, Rect rect, int i) {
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
        if (C1158w.m22610S(view) && view.getWidth() > 0 && view.getHeight() > 0) {
            C0425f c0425f = (C0425f) view.getLayoutParams();
            AbstractC0422c m25802f = c0425f.m25802f();
            Rect m25835f = m25835f();
            Rect m25835f2 = m25835f();
            m25835f2.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            if (m25802f == null || !m25802f.mo10505b(this, view, m25835f)) {
                m25835f.set(m25835f2);
            } else if (!m25835f2.contains(m25835f)) {
                throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + m25835f.toShortString() + " | Bounds:" + m25835f2.toShortString());
            }
            m25845S(m25835f2);
            if (m25835f.isEmpty()) {
                m25845S(m25835f);
                return;
            }
            int m22842b = C1109e.m22842b(c0425f.f2657h, i);
            boolean z3 = true;
            if ((m22842b & 48) != 48 || (i6 = (m25835f.top - ((ViewGroup.MarginLayoutParams) c0425f).topMargin) - c0425f.f2659j) >= (i7 = rect.top)) {
                z = false;
            } else {
                m25838Z(view, i7 - i6);
                z = true;
            }
            if ((m22842b & 80) == 80 && (height = ((getHeight() - m25835f.bottom) - ((ViewGroup.MarginLayoutParams) c0425f).bottomMargin) + c0425f.f2659j) < (i5 = rect.bottom)) {
                m25838Z(view, height - i5);
                z = true;
            }
            if (!z) {
                m25838Z(view, 0);
            }
            if ((m22842b & 3) != 3 || (i3 = (m25835f.left - ((ViewGroup.MarginLayoutParams) c0425f).leftMargin) - c0425f.f2658i) >= (i4 = rect.left)) {
                z2 = false;
            } else {
                m25839Y(view, i4 - i3);
                z2 = true;
            }
            if ((m22842b & 5) != 5 || (width = ((getWidth() - m25835f.right) - ((ViewGroup.MarginLayoutParams) c0425f).rightMargin) + c0425f.f2658i) >= (i2 = rect.right)) {
                z3 = z2;
            } else {
                m25839Y(view, width - i2);
            }
            if (!z3) {
                m25839Y(view, 0);
            }
            m25845S(m25835f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: O */
    static AbstractC0422c m25849O(Context context, AttributeSet attributeSet, String str) {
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
            ThreadLocal<Map<String, Constructor<AbstractC0422c>>> threadLocal = f2625c;
            Map<String, Constructor<AbstractC0422c>> map = threadLocal.get();
            if (map == null) {
                map = new HashMap<>();
                threadLocal.set(map);
            }
            Constructor<AbstractC0422c> constructor = map.get(str);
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
    private boolean m25848P(MotionEvent motionEvent, int i) {
        int actionMasked = motionEvent.getActionMasked();
        List<View> list = this.f2630h;
        m25860D(list);
        int size = list.size();
        MotionEvent motionEvent2 = null;
        boolean z = false;
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            View view = list.get(i2);
            C0425f c0425f = (C0425f) view.getLayoutParams();
            AbstractC0422c m25802f = c0425f.m25802f();
            if (!(z || z2) || actionMasked == 0) {
                if (!z && m25802f != null) {
                    if (i == 0) {
                        z = m25802f.mo9905k(this, view, motionEvent);
                    } else if (i == 1) {
                        z = m25802f.mo9400D(this, view, motionEvent);
                    }
                    if (z) {
                        this.f2638p = view;
                    }
                }
                boolean m25805c = c0425f.m25805c();
                boolean m25799i = c0425f.m25799i(this, view);
                z2 = m25799i && !m25805c;
                if (m25799i && !z2) {
                    break;
                }
            } else if (m25802f != null) {
                if (motionEvent2 == null) {
                    long uptimeMillis = SystemClock.uptimeMillis();
                    motionEvent2 = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                }
                if (i == 0) {
                    m25802f.mo9905k(this, view, motionEvent2);
                } else if (i == 1) {
                    m25802f.mo9400D(this, view, motionEvent2);
                }
            }
        }
        list.clear();
        return z;
    }

    /* renamed from: Q */
    private void m25847Q() {
        this.f2628f.clear();
        this.f2629g.m25781c();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            C0425f m25861C = m25861C(childAt);
            m25861C.m25804d(this, childAt);
            this.f2629g.m25782b(childAt);
            for (int i2 = 0; i2 < childCount; i2++) {
                if (i2 != i) {
                    View childAt2 = getChildAt(i2);
                    if (m25861C.m25806b(this, childAt, childAt2)) {
                        if (!this.f2629g.m25780d(childAt2)) {
                            this.f2629g.m25782b(childAt2);
                        }
                        this.f2629g.m25783a(childAt2, childAt);
                    }
                }
            }
        }
        this.f2628f.addAll(this.f2629g.m25775i());
        Collections.reverse(this.f2628f);
    }

    /* renamed from: S */
    private static void m25845S(Rect rect) {
        rect.setEmpty();
        f2627e.mo13839a(rect);
    }

    /* renamed from: U */
    private void m25843U(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            AbstractC0422c m25802f = ((C0425f) childAt.getLayoutParams()).m25802f();
            if (m25802f != null) {
                long uptimeMillis = SystemClock.uptimeMillis();
                MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z) {
                    m25802f.mo9905k(this, childAt, obtain);
                } else {
                    m25802f.mo9400D(this, childAt, obtain);
                }
                obtain.recycle();
            }
        }
        for (int i2 = 0; i2 < childCount; i2++) {
            ((C0425f) getChildAt(i2).getLayoutParams()).m25795m();
        }
        this.f2638p = null;
        this.f2635m = false;
    }

    /* renamed from: V */
    private static int m25842V(int i) {
        if (i == 0) {
            return 17;
        }
        return i;
    }

    /* renamed from: W */
    private static int m25841W(int i) {
        if ((i & 7) == 0) {
            i |= 8388611;
        }
        return (i & 112) == 0 ? i | 48 : i;
    }

    /* renamed from: X */
    private static int m25840X(int i) {
        if (i == 0) {
            return 8388661;
        }
        return i;
    }

    /* renamed from: Y */
    private void m25839Y(View view, int i) {
        C0425f c0425f = (C0425f) view.getLayoutParams();
        int i2 = c0425f.f2658i;
        if (i2 != i) {
            C1158w.m22604X(view, i - i2);
            c0425f.f2658i = i;
        }
    }

    /* renamed from: Z */
    private void m25838Z(View view, int i) {
        C0425f c0425f = (C0425f) view.getLayoutParams();
        int i2 = c0425f.f2659j;
        if (i2 != i) {
            C1158w.m22603Y(view, i - i2);
            c0425f.f2659j = i;
        }
    }

    /* renamed from: b0 */
    private void m25836b0() {
        if (Build.VERSION.SDK_INT < 21) {
            return;
        }
        if (!C1158w.m22553y(this)) {
            C1158w.m22643B0(this, null);
            return;
        }
        if (this.f2646x == null) {
            this.f2646x = new C0420a();
        }
        C1158w.m22643B0(this, this.f2646x);
        setSystemUiVisibility(LogType.UNEXP_ANR);
    }

    /* renamed from: f */
    private static Rect m25835f() {
        Rect mo13838b = f2627e.mo13838b();
        return mo13838b == null ? new Rect() : mo13838b;
    }

    /* renamed from: h */
    private static int m25833h(int i, int i2, int i3) {
        return i < i2 ? i2 : i > i3 ? i3 : i;
    }

    /* renamed from: i */
    private void m25832i(C0425f c0425f, Rect rect, int i, int i2) {
        int width = getWidth();
        int height = getHeight();
        int max = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c0425f).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i) - ((ViewGroup.MarginLayoutParams) c0425f).rightMargin));
        int max2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) c0425f).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i2) - ((ViewGroup.MarginLayoutParams) c0425f).bottomMargin));
        rect.set(max, max2, i + max, i2 + max2);
    }

    /* renamed from: j */
    private C1110e0 m25831j(C1110e0 c1110e0) {
        AbstractC0422c m25802f;
        if (c1110e0.m22829m()) {
            return c1110e0;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (C1158w.m22553y(childAt) && (m25802f = ((C0425f) childAt.getLayoutParams()).m25802f()) != null) {
                c1110e0 = m25802f.m25815f(this, childAt, c1110e0);
                if (c1110e0.m22829m()) {
                    break;
                }
            }
        }
        return c1110e0;
    }

    /* renamed from: z */
    private void m25820z(View view, int i, Rect rect, Rect rect2, C0425f c0425f, int i2, int i3) {
        int m22842b = C1109e.m22842b(m25842V(c0425f.f2652c), i);
        int m22842b2 = C1109e.m22842b(m25841W(c0425f.f2653d), i);
        int i4 = m22842b & 7;
        int i5 = m22842b & 112;
        int i6 = m22842b2 & 7;
        int i7 = m22842b2 & 112;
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
    void m25862B(View view, Rect rect) {
        rect.set(((C0425f) view.getLayoutParams()).m25800h());
    }

    /* renamed from: C */
    C0425f m25861C(View view) {
        C0425f c0425f = (C0425f) view.getLayoutParams();
        if (!c0425f.f2651b) {
            if (view instanceof AbstractC0421b) {
                AbstractC0422c mo27667getBehavior = ((AbstractC0421b) view).mo27667getBehavior();
                if (mo27667getBehavior == null) {
                    Log.e("CoordinatorLayout", "Attached behavior class is null");
                }
                c0425f.m25793o(mo27667getBehavior);
            } else {
                AbstractC0423d abstractC0423d = null;
                for (Class<?> cls = view.getClass(); cls != null; cls = cls.getSuperclass()) {
                    abstractC0423d = (AbstractC0423d) cls.getAnnotation(AbstractC0423d.class);
                    if (abstractC0423d != null) {
                        break;
                    }
                }
                if (abstractC0423d != null) {
                    try {
                        c0425f.m25793o(abstractC0423d.value().getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
                    } catch (Exception e) {
                        Log.e("CoordinatorLayout", "Default behavior class " + abstractC0423d.value().getName() + " could not be instantiated. Did you forget a default constructor?", e);
                    }
                }
            }
            c0425f.f2651b = true;
        }
        return c0425f;
    }

    /* renamed from: F */
    public boolean m25858F(View view, int i, int i2) {
        Rect m25835f = m25835f();
        m25822x(view, m25835f);
        try {
            return m25835f.contains(i, i2);
        } finally {
            m25845S(m25835f);
        }
    }

    /* renamed from: K */
    void m25853K(View view, int i) {
        AbstractC0422c m25802f;
        C0425f c0425f = (C0425f) view.getLayoutParams();
        if (c0425f.f2660k != null) {
            Rect m25835f = m25835f();
            Rect m25835f2 = m25835f();
            Rect m25835f3 = m25835f();
            m25822x(c0425f.f2660k, m25835f);
            boolean z = false;
            m25825u(view, false, m25835f2);
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            m25820z(view, i, m25835f, m25835f3, c0425f, measuredWidth, measuredHeight);
            if (m25835f3.left != m25835f2.left || m25835f3.top != m25835f2.top) {
                z = true;
            }
            m25832i(c0425f, m25835f3, measuredWidth, measuredHeight);
            int i2 = m25835f3.left - m25835f2.left;
            int i3 = m25835f3.top - m25835f2.top;
            if (i2 != 0) {
                C1158w.m22604X(view, i2);
            }
            if (i3 != 0) {
                C1158w.m22603Y(view, i3);
            }
            if (z && (m25802f = c0425f.m25802f()) != null) {
                m25802f.mo9425h(this, view, c0425f.f2660k);
            }
            m25845S(m25835f);
            m25845S(m25835f2);
            m25845S(m25835f3);
        }
    }

    /* renamed from: L */
    final void m25852L(int i) {
        boolean z;
        int m22644B = C1158w.m22644B(this);
        int size = this.f2628f.size();
        Rect m25835f = m25835f();
        Rect m25835f2 = m25835f();
        Rect m25835f3 = m25835f();
        for (int i2 = 0; i2 < size; i2++) {
            View view = this.f2628f.get(i2);
            C0425f c0425f = (C0425f) view.getLayoutParams();
            if (i != 0 || view.getVisibility() != 8) {
                for (int i3 = 0; i3 < i2; i3++) {
                    if (c0425f.f2661l == this.f2628f.get(i3)) {
                        m25853K(view, m22644B);
                    }
                }
                m25825u(view, true, m25835f2);
                if (c0425f.f2656g != 0 && !m25835f2.isEmpty()) {
                    int m22842b = C1109e.m22842b(c0425f.f2656g, m22644B);
                    int i4 = m22842b & 112;
                    if (i4 == 48) {
                        m25835f.top = Math.max(m25835f.top, m25835f2.bottom);
                    } else if (i4 == 80) {
                        m25835f.bottom = Math.max(m25835f.bottom, getHeight() - m25835f2.top);
                    }
                    int i5 = m22842b & 7;
                    if (i5 == 3) {
                        m25835f.left = Math.max(m25835f.left, m25835f2.right);
                    } else if (i5 == 5) {
                        m25835f.right = Math.max(m25835f.right, getWidth() - m25835f2.left);
                    }
                }
                if (c0425f.f2657h != 0 && view.getVisibility() == 0) {
                    m25854J(view, m25835f, m22644B);
                }
                if (i != 2) {
                    m25862B(view, m25835f3);
                    if (!m25835f3.equals(m25835f2)) {
                        m25846R(view, m25835f2);
                    }
                }
                for (int i6 = i2 + 1; i6 < size; i6++) {
                    View view2 = this.f2628f.get(i6);
                    C0425f c0425f2 = (C0425f) view2.getLayoutParams();
                    AbstractC0422c m25802f = c0425f2.m25802f();
                    if (m25802f != null && m25802f.mo9397e(this, view2, view)) {
                        if (i != 0 || !c0425f2.m25801g()) {
                            if (i != 2) {
                                z = m25802f.mo9425h(this, view2, view);
                            } else {
                                m25802f.mo11376i(this, view2, view);
                                z = true;
                            }
                            if (i == 1) {
                                c0425f2.m25792p(z);
                            }
                        } else {
                            c0425f2.m25797k();
                        }
                    }
                }
            }
        }
        m25845S(m25835f);
        m25845S(m25835f2);
        m25845S(m25835f3);
    }

    /* renamed from: M */
    public void m25851M(View view, int i) {
        C0425f c0425f = (C0425f) view.getLayoutParams();
        if (!c0425f.m25807a()) {
            View view2 = c0425f.f2660k;
            if (view2 != null) {
                m25856H(view, view2, i);
                return;
            }
            int i2 = c0425f.f2654e;
            if (i2 >= 0) {
                m25855I(view, i2, i);
                return;
            } else {
                m25857G(view, i);
                return;
            }
        }
        throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
    }

    /* renamed from: N */
    public void m25850N(View view, int i, int i2, int i3, int i4) {
        measureChildWithMargins(view, i, i2, i3, i4);
    }

    /* renamed from: R */
    void m25846R(View view, Rect rect) {
        ((C0425f) view.getLayoutParams()).m25791q(rect);
    }

    /* renamed from: T */
    void m25844T() {
        if (this.f2636n && this.f2640r != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f2640r);
        }
        this.f2641s = false;
    }

    /* renamed from: a0 */
    final C1110e0 m25837a0(C1110e0 c1110e0) {
        if (!C1084c.m22901a(this.f2642t, c1110e0)) {
            this.f2642t = c1110e0;
            boolean z = true;
            boolean z2 = c1110e0 != null && c1110e0.m22834h() > 0;
            this.f2643u = z2;
            if (z2 || getBackground() != null) {
                z = false;
            }
            setWillNotDraw(z);
            C1110e0 m25831j = m25831j(c1110e0);
            requestLayout();
            return m25831j;
        }
        return c1110e0;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C0425f) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        C0425f c0425f = (C0425f) view.getLayoutParams();
        AbstractC0422c abstractC0422c = c0425f.f2650a;
        if (abstractC0422c != null) {
            float m25816d = abstractC0422c.m25816d(this, view);
            if (m25816d > 0.0f) {
                if (this.f2632j == null) {
                    this.f2632j = new Paint();
                }
                this.f2632j.setColor(c0425f.f2650a.m25817c(this, view));
                this.f2632j.setAlpha(m25833h(Math.round(m25816d * 255.0f), 0, 255));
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

    @Override // p006b.p028g.p038l.AbstractC1149n
    /* renamed from: e */
    public void mo22657e(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        AbstractC0422c m25802f;
        int childCount = getChildCount();
        boolean z = false;
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                C0425f c0425f = (C0425f) childAt.getLayoutParams();
                if (c0425f.m25798j(i5) && (m25802f = c0425f.m25802f()) != null) {
                    int[] iArr2 = this.f2633k;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    m25802f.mo11128t(this, childAt, view, i, i2, i3, i4, i5, iArr2);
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
            m25852L(1);
        }
    }

    /* renamed from: g */
    void m25834g() {
        if (this.f2636n) {
            if (this.f2640r == null) {
                this.f2640r = new ViewTreeObserver$OnPreDrawListenerC0426g();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f2640r);
        }
        this.f2641s = true;
    }

    final List<View> getDependencySortedChildren() {
        m25847Q();
        return Collections.unmodifiableList(this.f2628f);
    }

    public final C1110e0 getLastWindowInsets() {
        return this.f2642t;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f2647y.m22656a();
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

    @Override // p006b.p028g.p038l.AbstractC1148m
    /* renamed from: k */
    public void mo22662k(View view, int i, int i2, int i3, int i4, int i5) {
        mo22657e(view, i, i2, i3, i4, 0, this.f2634l);
    }

    @Override // p006b.p028g.p038l.AbstractC1148m
    /* renamed from: l */
    public boolean mo22661l(View view, View view2, int i, int i2) {
        int childCount = getChildCount();
        boolean z = false;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                C0425f c0425f = (C0425f) childAt.getLayoutParams();
                AbstractC0422c m25802f = c0425f.m25802f();
                if (m25802f != null) {
                    boolean mo11175A = m25802f.mo11175A(this, childAt, view, view2, i, i2);
                    z |= mo11175A;
                    c0425f.m25790r(i2, mo11175A);
                } else {
                    c0425f.m25790r(i2, false);
                }
            }
        }
        return z;
    }

    @Override // p006b.p028g.p038l.AbstractC1148m
    /* renamed from: m */
    public void mo22660m(View view, View view2, int i, int i2) {
        AbstractC0422c m25802f;
        this.f2647y.m22654c(view, view2, i, i2);
        this.f2639q = view2;
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            C0425f c0425f = (C0425f) childAt.getLayoutParams();
            if (c0425f.m25798j(i2) && (m25802f = c0425f.m25802f()) != null) {
                m25802f.m25809v(this, childAt, view, view2, i, i2);
            }
        }
    }

    @Override // p006b.p028g.p038l.AbstractC1148m
    /* renamed from: n */
    public void mo22659n(View view, int i) {
        this.f2647y.m22652e(view, i);
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            C0425f c0425f = (C0425f) childAt.getLayoutParams();
            if (c0425f.m25798j(i)) {
                AbstractC0422c m25802f = c0425f.m25802f();
                if (m25802f != null) {
                    m25802f.mo11173C(this, childAt, view, i);
                }
                c0425f.m25796l(i);
                c0425f.m25797k();
            }
        }
        this.f2639q = null;
    }

    @Override // p006b.p028g.p038l.AbstractC1148m
    /* renamed from: o */
    public void mo22658o(View view, int i, int i2, int[] iArr, int i3) {
        AbstractC0422c m25802f;
        int childCount = getChildCount();
        boolean z = false;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                C0425f c0425f = (C0425f) childAt.getLayoutParams();
                if (c0425f.m25798j(i3) && (m25802f = c0425f.m25802f()) != null) {
                    int[] iArr2 = this.f2633k;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    m25802f.mo11132q(this, childAt, view, i, i2, iArr2, i3);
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
            m25852L(1);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m25843U(false);
        if (this.f2641s) {
            if (this.f2640r == null) {
                this.f2640r = new ViewTreeObserver$OnPreDrawListenerC0426g();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f2640r);
        }
        if (this.f2642t == null && C1158w.m22553y(this)) {
            C1158w.m22580k0(this);
        }
        this.f2636n = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m25843U(false);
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
        C1110e0 c1110e0 = this.f2642t;
        int m22834h = c1110e0 != null ? c1110e0.m22834h() : 0;
        if (m22834h <= 0) {
            return;
        }
        this.f2644v.setBounds(0, 0, getWidth(), m22834h);
        this.f2644v.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            m25843U(true);
        }
        boolean m25848P = m25848P(motionEvent, 0);
        if (actionMasked == 1 || actionMasked == 3) {
            m25843U(true);
        }
        return m25848P;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        AbstractC0422c m25802f;
        int m22644B = C1158w.m22644B(this);
        int size = this.f2628f.size();
        for (int i5 = 0; i5 < size; i5++) {
            View view = this.f2628f.get(i5);
            if (view.getVisibility() != 8 && ((m25802f = ((C0425f) view.getLayoutParams()).m25802f()) == null || !m25802f.mo9424l(this, view, m22644B))) {
                m25851M(view, m22644B);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x011a, code lost:
        if (r0.mo11331m(r30, r20, r11, r21, r23, 0) == false) goto L33;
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
        AbstractC0422c m25802f;
        C0425f c0425f;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        m25847Q();
        m25829q();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int m22644B = C1158w.m22644B(this);
        boolean z = m22644B == 1;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        int i13 = paddingLeft + paddingRight;
        int i14 = paddingTop + paddingBottom;
        int suggestedMinimumWidth = getSuggestedMinimumWidth();
        int suggestedMinimumHeight = getSuggestedMinimumHeight();
        boolean z2 = this.f2642t != null && C1158w.m22553y(this);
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
                C0425f c0425f2 = (C0425f) view.getLayoutParams();
                int i19 = c0425f2.f2654e;
                if (i19 < 0 || mode == 0) {
                    i3 = i17;
                } else {
                    int m25863A = m25863A(i19);
                    int m22842b = C1109e.m22842b(m25840X(c0425f2.f2652c), m22644B) & 7;
                    i3 = i17;
                    if ((m22842b == 3 && !z) || (m22842b == 5 && z)) {
                        i4 = Math.max(0, (size - paddingRight) - m25863A);
                    } else if ((m22842b == 5 && !z) || (m22842b == 3 && z)) {
                        i4 = Math.max(0, m25863A - paddingLeft);
                    }
                    if (z2 || C1158w.m22553y(view)) {
                        i5 = i;
                        i6 = i2;
                    } else {
                        i5 = View.MeasureSpec.makeMeasureSpec(size - (this.f2642t.m22836f() + this.f2642t.m22835g()), mode);
                        i6 = View.MeasureSpec.makeMeasureSpec(size2 - (this.f2642t.m22834h() + this.f2642t.m22837e()), mode2);
                    }
                    m25802f = c0425f2.m25802f();
                    if (m25802f == null) {
                        c0425f = c0425f2;
                        i10 = i3;
                        i11 = i18;
                        i7 = i16;
                        i9 = paddingLeft;
                        i12 = i15;
                        i8 = size3;
                    } else {
                        c0425f = c0425f2;
                        i7 = i16;
                        i8 = size3;
                        i9 = paddingLeft;
                        i10 = i3;
                        i11 = i18;
                        i12 = i15;
                    }
                    m25850N(view, i5, i4, i6, 0);
                    C0425f c0425f3 = c0425f;
                    int max = Math.max(i12, i13 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c0425f3).leftMargin + ((ViewGroup.MarginLayoutParams) c0425f3).rightMargin);
                    int max2 = Math.max(i7, i14 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0425f3).topMargin + ((ViewGroup.MarginLayoutParams) c0425f3).bottomMargin);
                    i17 = View.combineMeasuredStates(i10, view.getMeasuredState());
                    i15 = max;
                    i16 = max2;
                }
                i4 = 0;
                if (z2) {
                }
                i5 = i;
                i6 = i2;
                m25802f = c0425f2.m25802f();
                if (m25802f == null) {
                }
                m25850N(view, i5, i4, i6, 0);
                C0425f c0425f32 = c0425f;
                int max3 = Math.max(i12, i13 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c0425f32).leftMargin + ((ViewGroup.MarginLayoutParams) c0425f32).rightMargin);
                int max22 = Math.max(i7, i14 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0425f32).topMargin + ((ViewGroup.MarginLayoutParams) c0425f32).bottomMargin);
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

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1150o
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        AbstractC0422c m25802f;
        int childCount = getChildCount();
        boolean z2 = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() != 8) {
                C0425f c0425f = (C0425f) childAt.getLayoutParams();
                if (c0425f.m25798j(0) && (m25802f = c0425f.m25802f()) != null) {
                    z2 |= m25802f.m25814n(this, childAt, view, f, f2, z);
                }
            }
        }
        if (z2) {
            m25852L(1);
        }
        return z2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1150o
    public boolean onNestedPreFling(View view, float f, float f2) {
        AbstractC0422c m25802f;
        int childCount = getChildCount();
        boolean z = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() != 8) {
                C0425f c0425f = (C0425f) childAt.getLayoutParams();
                if (c0425f.m25798j(0) && (m25802f = c0425f.m25802f()) != null) {
                    z |= m25802f.mo11135o(this, childAt, view, f, f2);
                }
            }
        }
        return z;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1150o
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        mo22658o(view, i, i2, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1150o
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        mo22662k(view, i, i2, i3, i4, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1150o
    public void onNestedScrollAccepted(View view, View view2, int i) {
        mo22660m(view, view2, i, 0);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof C0427h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0427h c0427h = (C0427h) parcelable;
        super.onRestoreInstanceState(c0427h.m22495n());
        SparseArray<Parcelable> sparseArray = c0427h.f2669c;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int id = childAt.getId();
            AbstractC0422c m25802f = m25861C(childAt).m25802f();
            if (id != -1 && m25802f != null && (parcelable2 = sparseArray.get(id)) != null) {
                m25802f.mo11123x(this, childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Parcelable mo11121y;
        C0427h c0427h = new C0427h(super.onSaveInstanceState());
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int id = childAt.getId();
            AbstractC0422c m25802f = ((C0425f) childAt.getLayoutParams()).m25802f();
            if (id != -1 && m25802f != null && (mo11121y = m25802f.mo11121y(this, childAt)) != null) {
                sparseArray.append(id, mo11121y);
            }
        }
        c0427h.f2669c = sparseArray;
        return c0427h;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1150o
    public boolean onStartNestedScroll(View view, View view2, int i) {
        return mo22661l(view, view2, i, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1150o
    public void onStopNestedScroll(View view) {
        mo22659n(view, 0);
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
        boolean mo9400D;
        MotionEvent motionEvent2;
        int actionMasked = motionEvent.getActionMasked();
        if (this.f2638p == null) {
            z = m25848P(motionEvent, 1);
        } else {
            z = false;
        }
        AbstractC0422c m25802f = ((C0425f) this.f2638p.getLayoutParams()).m25802f();
        if (m25802f != null) {
            mo9400D = m25802f.mo9400D(this, this.f2638p, motionEvent);
            motionEvent2 = null;
            if (this.f2638p != null) {
                mo9400D |= super.onTouchEvent(motionEvent);
            } else if (z) {
                long uptimeMillis = SystemClock.uptimeMillis();
                motionEvent2 = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(motionEvent2);
            }
            if (motionEvent2 != null) {
                motionEvent2.recycle();
            }
            if (actionMasked != 1 || actionMasked == 3) {
                m25843U(false);
            }
            return mo9400D;
        }
        mo9400D = false;
        motionEvent2 = null;
        if (this.f2638p != null) {
        }
        if (motionEvent2 != null) {
        }
        if (actionMasked != 1) {
        }
        m25843U(false);
        return mo9400D;
    }

    /* renamed from: p */
    public void m25830p(View view) {
        List m25777g = this.f2629g.m25777g(view);
        if (m25777g == null || m25777g.isEmpty()) {
            return;
        }
        for (int i = 0; i < m25777g.size(); i++) {
            View view2 = (View) m25777g.get(i);
            AbstractC0422c m25802f = ((C0425f) view2.getLayoutParams()).m25802f();
            if (m25802f != null) {
                m25802f.mo9425h(this, view2, view);
            }
        }
    }

    /* renamed from: q */
    void m25829q() {
        int childCount = getChildCount();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= childCount) {
                break;
            } else if (m25859E(getChildAt(i))) {
                z = true;
                break;
            } else {
                i++;
            }
        }
        if (z != this.f2641s) {
            if (z) {
                m25834g();
            } else {
                m25844T();
            }
        }
    }

    @Override // android.view.ViewGroup
    /* renamed from: r */
    public C0425f generateDefaultLayoutParams() {
        return new C0425f(-2, -2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        AbstractC0422c m25802f = ((C0425f) view.getLayoutParams()).m25802f();
        if (m25802f == null || !m25802f.mo11375w(this, view, rect, z)) {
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
        m25843U(false);
        this.f2635m = true;
    }

    @Override // android.view.ViewGroup
    /* renamed from: s */
    public C0425f generateLayoutParams(AttributeSet attributeSet) {
        return new C0425f(getContext(), attributeSet);
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z) {
        super.setFitsSystemWindows(z);
        m25836b0();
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
                C0485a.m25577m(this.f2644v, C1158w.m22644B(this));
                this.f2644v.setVisible(getVisibility() == 0, false);
                this.f2644v.setCallback(this);
            }
            C1158w.m22594d0(this);
        }
    }

    public void setStatusBarBackgroundColor(int i) {
        setStatusBarBackground(new ColorDrawable(i));
    }

    public void setStatusBarBackgroundResource(int i) {
        setStatusBarBackground(i != 0 ? C0464b.m25680d(getContext(), i) : null);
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
    public C0425f generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0425f ? new C0425f((C0425f) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0425f((ViewGroup.MarginLayoutParams) layoutParams) : new C0425f(layoutParams);
    }

    /* renamed from: u */
    void m25825u(View view, boolean z, Rect rect) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z) {
            m25822x(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    /* renamed from: v */
    public List<View> m25824v(View view) {
        List<View> m25776h = this.f2629g.m25776h(view);
        this.f2631i.clear();
        if (m25776h != null) {
            this.f2631i.addAll(m25776h);
        }
        return this.f2631i;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f2644v;
    }

    /* renamed from: w */
    public List<View> m25823w(View view) {
        List m25777g = this.f2629g.m25777g(view);
        this.f2631i.clear();
        if (m25777g != null) {
            this.f2631i.addAll(m25777g);
        }
        return this.f2631i;
    }

    /* renamed from: x */
    void m25822x(View view, Rect rect) {
        C0431b.m25772a(this, view, rect);
    }

    /* renamed from: y */
    void m25821y(View view, int i, Rect rect, Rect rect2) {
        C0425f c0425f = (C0425f) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        m25820z(view, i, rect, rect2, c0425f, measuredWidth, measuredHeight);
        m25832i(c0425f, rect2, measuredWidth, measuredHeight);
    }
}
