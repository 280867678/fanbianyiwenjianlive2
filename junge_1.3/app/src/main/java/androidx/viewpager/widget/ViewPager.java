package androidx.viewpager.widget;

import a.h.j.m;
import a.l.a.q;
import a.l.a.s;
import a.n.d;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import androidx.fragment.app.Fragment;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class ViewPager extends ViewGroup {
    public static final int[] a0 = {16842931};
    public static final Comparator<e> b0 = new a();
    public static final Interpolator c0 = new b();
    public static final l d0 = new l();
    public int A;
    public int B;
    public int C;
    public float D;
    public float E;
    public float F;
    public float G;
    public VelocityTracker I;
    public int J;
    public int K;
    public int L;
    public int M;
    public EdgeEffect N;
    public EdgeEffect O;
    public boolean Q;
    public int R;
    public List<i> S;
    public i T;
    public List<h> U;

    /* renamed from: b  reason: collision with root package name */
    public int f1941b;

    /* renamed from: f  reason: collision with root package name */
    public a.w.a.a f1945f;

    /* renamed from: g  reason: collision with root package name */
    public int f1946g;
    public Scroller k;
    public boolean l;
    public j m;
    public int n;
    public Drawable o;
    public int p;
    public int q;
    public int t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean y;
    public boolean z;

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList<e> f1942c = new ArrayList<>();

    /* renamed from: d  reason: collision with root package name */
    public final e f1943d = new e();

    /* renamed from: e  reason: collision with root package name */
    public final Rect f1944e = new Rect();
    public int h = -1;
    public Parcelable i = null;
    public ClassLoader j = null;
    public float r = -3.4028235E38f;
    public float s = Float.MAX_VALUE;
    public int x = 1;
    public int H = -1;
    public boolean P = true;
    public final Runnable V = new c();
    public int W = 0;

    /* loaded from: classes.dex */
    public static class a implements Comparator<e> {
        @Override // java.util.Comparator
        public int compare(e eVar, e eVar2) {
            return eVar.f1949b - eVar2.f1949b;
        }
    }

    /* loaded from: classes.dex */
    public static class b implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f2) {
            float f3 = f2 - 1.0f;
            return (f3 * f3 * f3 * f3 * f3) + 1.0f;
        }
    }

    /* loaded from: classes.dex */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewPager.this.setScrollState(0);
            ViewPager viewPager = ViewPager.this;
            viewPager.q(viewPager.f1946g);
        }
    }

    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    /* loaded from: classes.dex */
    public @interface d {
    }

    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: a  reason: collision with root package name */
        public Object f1948a;

        /* renamed from: b  reason: collision with root package name */
        public int f1949b;

        /* renamed from: c  reason: collision with root package name */
        public boolean f1950c;

        /* renamed from: d  reason: collision with root package name */
        public float f1951d;

        /* renamed from: e  reason: collision with root package name */
        public float f1952e;
    }

    /* loaded from: classes.dex */
    public static class f extends ViewGroup.LayoutParams {

        /* renamed from: a  reason: collision with root package name */
        public boolean f1953a;

        /* renamed from: b  reason: collision with root package name */
        public int f1954b;

        /* renamed from: c  reason: collision with root package name */
        public float f1955c = 0.0f;

        /* renamed from: d  reason: collision with root package name */
        public boolean f1956d;

        /* renamed from: e  reason: collision with root package name */
        public int f1957e;

        /* renamed from: f  reason: collision with root package name */
        public int f1958f;

        public f() {
            super(-1, -1);
        }

        public f(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ViewPager.a0);
            this.f1954b = obtainStyledAttributes.getInteger(0, 48);
            obtainStyledAttributes.recycle();
        }
    }

    /* loaded from: classes.dex */
    public class g extends a.h.j.a {
        public g() {
        }

        @Override // a.h.j.a
        public void c(View view, AccessibilityEvent accessibilityEvent) {
            a.w.a.a aVar;
            this.f892a.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(ViewPager.class.getName());
            a.w.a.a aVar2 = ViewPager.this.f1945f;
            boolean z = true;
            if (aVar2 == null || aVar2.c() <= 1) {
                z = false;
            }
            accessibilityEvent.setScrollable(z);
            if (accessibilityEvent.getEventType() == 4096 && (aVar = ViewPager.this.f1945f) != null) {
                accessibilityEvent.setItemCount(aVar.c());
                accessibilityEvent.setFromIndex(ViewPager.this.f1946g);
                accessibilityEvent.setToIndex(ViewPager.this.f1946g);
            }
        }

        @Override // a.h.j.a
        public void d(View view, a.h.j.w.b bVar) {
            this.f892a.onInitializeAccessibilityNodeInfo(view, bVar.f935a);
            bVar.f935a.setClassName(ViewPager.class.getName());
            a.w.a.a aVar = ViewPager.this.f1945f;
            bVar.f935a.setScrollable(aVar != null && aVar.c() > 1);
            if (ViewPager.this.canScrollHorizontally(1)) {
                bVar.f935a.addAction(4096);
            }
            if (ViewPager.this.canScrollHorizontally(-1)) {
                bVar.f935a.addAction(8192);
            }
        }

        @Override // a.h.j.a
        public boolean g(View view, int i, Bundle bundle) {
            ViewPager viewPager;
            int i2;
            if (super.g(view, i, bundle)) {
                return true;
            }
            if (i != 4096) {
                if (i != 8192 || !ViewPager.this.canScrollHorizontally(-1)) {
                    return false;
                }
                viewPager = ViewPager.this;
                i2 = viewPager.f1946g - 1;
            } else if (!ViewPager.this.canScrollHorizontally(1)) {
                return false;
            } else {
                viewPager = ViewPager.this;
                i2 = viewPager.f1946g + 1;
            }
            viewPager.setCurrentItem(i2);
            return true;
        }
    }

    /* loaded from: classes.dex */
    public interface h {
        void a(ViewPager viewPager, a.w.a.a aVar, a.w.a.a aVar2);
    }

    /* loaded from: classes.dex */
    public interface i {
        void a(int i, float f2, int i2);

        void b(int i);

        void c(int i);
    }

    /* loaded from: classes.dex */
    public class j extends DataSetObserver {
        public j() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            ViewPager.this.e();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            ViewPager.this.e();
        }
    }

    /* loaded from: classes.dex */
    public static class k extends a.j.a.a {
        public static final Parcelable.Creator<k> CREATOR = new a();

        /* renamed from: d  reason: collision with root package name */
        public int f1961d;

        /* renamed from: e  reason: collision with root package name */
        public Parcelable f1962e;

        /* renamed from: f  reason: collision with root package name */
        public ClassLoader f1963f;

        /* loaded from: classes.dex */
        public static class a implements Parcelable.ClassLoaderCreator<k> {
            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new k(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i) {
                return new k[i];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public k createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new k(parcel, classLoader);
            }
        }

        public k(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? k.class.getClassLoader() : classLoader;
            this.f1961d = parcel.readInt();
            this.f1962e = parcel.readParcelable(classLoader);
            this.f1963f = classLoader;
        }

        public k(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            StringBuilder i = b.a.a.a.a.i("FragmentPager.SavedState{");
            i.append(Integer.toHexString(System.identityHashCode(this)));
            i.append(" position=");
            i.append(this.f1961d);
            i.append("}");
            return i.toString();
        }

        @Override // a.j.a.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f980b, i);
            parcel.writeInt(this.f1961d);
            parcel.writeParcelable(this.f1962e, i);
        }
    }

    /* loaded from: classes.dex */
    public static class l implements Comparator<View> {
        @Override // java.util.Comparator
        public int compare(View view, View view2) {
            f fVar = (f) view.getLayoutParams();
            f fVar2 = (f) view2.getLayoutParams();
            boolean z = fVar.f1953a;
            return z != fVar2.f1953a ? z ? 1 : -1 : fVar.f1957e - fVar2.f1957e;
        }
    }

    public ViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context2 = getContext();
        this.k = new Scroller(context2, c0);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context2);
        float f2 = context2.getResources().getDisplayMetrics().density;
        this.C = viewConfiguration.getScaledPagingTouchSlop();
        this.J = (int) (400.0f * f2);
        this.K = viewConfiguration.getScaledMaximumFlingVelocity();
        this.N = new EdgeEffect(context2);
        this.O = new EdgeEffect(context2);
        this.L = (int) (25.0f * f2);
        this.M = (int) (2.0f * f2);
        this.A = (int) (f2 * 16.0f);
        m.v(this, new g());
        if (getImportantForAccessibility() == 0) {
            m.z(this, 1);
        }
        m.A(this, new a.w.a.b(this));
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.v != z) {
            this.v = z;
        }
    }

    public e a(int i2, int i3) {
        e eVar = new e();
        eVar.f1949b = i2;
        q qVar = (q) this.f1945f;
        if (qVar.f1068d == null) {
            a.l.a.k kVar = (a.l.a.k) qVar.f1066b;
            kVar.getClass();
            qVar.f1068d = new a.l.a.a(kVar);
        }
        long j2 = i2;
        Fragment a2 = qVar.f1066b.a(q.e(getId(), j2));
        if (a2 != null) {
            qVar.f1068d.b(new s.a(7, a2));
        } else {
            a2 = ((b.c.a.b.b) qVar).f2601g.get(i2);
            qVar.f1068d.d(getId(), a2, q.e(getId(), j2), 1);
        }
        if (a2 != qVar.f1069e) {
            a2.X(false);
            if (qVar.f1067c == 1) {
                qVar.f1068d.e(a2, d.b.STARTED);
            } else {
                a2.a0(false);
            }
        }
        eVar.f1948a = a2;
        this.f1945f.getClass();
        eVar.f1951d = 1.0f;
        if (i3 < 0 || i3 >= this.f1942c.size()) {
            this.f1942c.add(eVar);
        } else {
            this.f1942c.add(i3, eVar);
        }
        return eVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i2, int i3) {
        e h2;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i4 = 0; i4 < getChildCount(); i4++) {
                View childAt = getChildAt(i4);
                if (childAt.getVisibility() == 0 && (h2 = h(childAt)) != null && h2.f1949b == this.f1946g) {
                    childAt.addFocusables(arrayList, i2, i3);
                }
            }
        }
        if ((descendantFocusability == 262144 && size != arrayList.size()) || !isFocusable()) {
            return;
        }
        if ((i3 & 1) != 1 || !isInTouchMode() || isFocusableInTouchMode()) {
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList<View> arrayList) {
        e h2;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (h2 = h(childAt)) != null && h2.f1949b == this.f1946g) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        f fVar = (f) layoutParams;
        boolean z = fVar.f1953a | (view.getClass().getAnnotation(d.class) != null);
        fVar.f1953a = z;
        if (!this.u) {
            super.addView(view, i2, layoutParams);
        } else if (!z) {
            fVar.f1956d = true;
            addViewInLayout(view, i2, layoutParams);
        } else {
            throw new IllegalStateException("Cannot add pager decor view during layout");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean b(int r7) {
        /*
            r6 = this;
            android.view.View r0 = r6.findFocus()
            r1 = 1
            r2 = 0
            r3 = 0
            if (r0 != r6) goto L_0x000a
            goto L_0x0063
        L_0x000a:
            if (r0 == 0) goto L_0x0064
            android.view.ViewParent r4 = r0.getParent()
        L_0x0010:
            boolean r5 = r4 instanceof android.view.ViewGroup
            if (r5 == 0) goto L_0x001d
            if (r4 != r6) goto L_0x0018
            r4 = 1
            goto L_0x001e
        L_0x0018:
            android.view.ViewParent r4 = r4.getParent()
            goto L_0x0010
        L_0x001d:
            r4 = 0
        L_0x001e:
            if (r4 != 0) goto L_0x0064
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.Class r5 = r0.getClass()
            java.lang.String r5 = r5.getSimpleName()
            r4.append(r5)
            android.view.ViewParent r0 = r0.getParent()
        L_0x0034:
            boolean r5 = r0 instanceof android.view.ViewGroup
            if (r5 == 0) goto L_0x004d
            java.lang.String r5 = " => "
            r4.append(r5)
            java.lang.Class r5 = r0.getClass()
            java.lang.String r5 = r5.getSimpleName()
            r4.append(r5)
            android.view.ViewParent r0 = r0.getParent()
            goto L_0x0034
        L_0x004d:
            java.lang.String r0 = "arrowScroll tried to find focus based on non-child current focused view "
            java.lang.StringBuilder r0 = b.a.a.a.a.i(r0)
            java.lang.String r4 = r4.toString()
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            java.lang.String r4 = "ViewPager"
            android.util.Log.e(r4, r0)
        L_0x0063:
            r0 = r3
        L_0x0064:
            android.view.FocusFinder r3 = android.view.FocusFinder.getInstance()
            android.view.View r3 = r3.findNextFocus(r6, r0, r7)
            r4 = 66
            r5 = 17
            if (r3 == 0) goto L_0x00b0
            if (r3 == r0) goto L_0x00b0
            if (r7 != r5) goto L_0x008f
            android.graphics.Rect r1 = r6.f1944e
            android.graphics.Rect r1 = r6.g(r1, r3)
            int r1 = r1.left
            android.graphics.Rect r2 = r6.f1944e
            android.graphics.Rect r2 = r6.g(r2, r0)
            int r2 = r2.left
            if (r0 == 0) goto L_0x00aa
            if (r1 < r2) goto L_0x00aa
            boolean r0 = r6.m()
            goto L_0x00ae
        L_0x008f:
            if (r7 != r4) goto L_0x00c3
            android.graphics.Rect r1 = r6.f1944e
            android.graphics.Rect r1 = r6.g(r1, r3)
            int r1 = r1.left
            android.graphics.Rect r2 = r6.f1944e
            android.graphics.Rect r2 = r6.g(r2, r0)
            int r2 = r2.left
            if (r0 == 0) goto L_0x00aa
            if (r1 > r2) goto L_0x00aa
            boolean r0 = r6.n()
            goto L_0x00ae
        L_0x00aa:
            boolean r0 = r3.requestFocus()
        L_0x00ae:
            r2 = r0
            goto L_0x00c3
        L_0x00b0:
            if (r7 == r5) goto L_0x00bf
            if (r7 != r1) goto L_0x00b5
            goto L_0x00bf
        L_0x00b5:
            if (r7 == r4) goto L_0x00ba
            r0 = 2
            if (r7 != r0) goto L_0x00c3
        L_0x00ba:
            boolean r2 = r6.n()
            goto L_0x00c3
        L_0x00bf:
            boolean r2 = r6.m()
        L_0x00c3:
            if (r2 == 0) goto L_0x00cc
            int r7 = android.view.SoundEffectConstants.getContantForFocusDirection(r7)
            r6.playSoundEffect(r7)
        L_0x00cc:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.b(int):boolean");
    }

    public boolean c(View view, boolean z, int i2, int i3, int i4) {
        int i5;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i6 = i3 + scrollX;
                if (i6 >= childAt.getLeft() && i6 < childAt.getRight() && (i5 = i4 + scrollY) >= childAt.getTop() && i5 < childAt.getBottom() && c(childAt, true, i2, i6 - childAt.getLeft(), i5 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z && view.canScrollHorizontally(-i2);
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i2) {
        if (this.f1945f == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        return i2 < 0 ? scrollX > ((int) (((float) clientWidth) * this.r)) : i2 > 0 && scrollX < ((int) (((float) clientWidth) * this.s));
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof f) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        this.l = true;
        if (this.k.isFinished() || !this.k.computeScrollOffset()) {
            d(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.k.getCurrX();
        int currY = this.k.getCurrY();
        if (!(scrollX == currX && scrollY == currY)) {
            scrollTo(currX, currY);
            if (!o(currX)) {
                this.k.abortAnimation();
                scrollTo(0, currY);
            }
        }
        WeakHashMap<View, String> weakHashMap = m.f910a;
        postInvalidateOnAnimation();
    }

    public final void d(boolean z) {
        boolean z2 = this.W == 2;
        if (z2) {
            setScrollingCacheEnabled(false);
            if (!this.k.isFinished()) {
                this.k.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.k.getCurrX();
                int currY = this.k.getCurrY();
                if (!(scrollX == currX && scrollY == currY)) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        o(currX);
                    }
                }
            }
        }
        this.w = false;
        for (int i2 = 0; i2 < this.f1942c.size(); i2++) {
            e eVar = this.f1942c.get(i2);
            if (eVar.f1950c) {
                eVar.f1950c = false;
                z2 = true;
            }
        }
        if (!z2) {
            return;
        }
        if (z) {
            Runnable runnable = this.V;
            WeakHashMap<View, String> weakHashMap = m.f910a;
            postOnAnimation(runnable);
            return;
        }
        this.V.run();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchKeyEvent(android.view.KeyEvent r6) {
        /*
            r5 = this;
            boolean r0 = super.dispatchKeyEvent(r6)
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L_0x0059
            int r0 = r6.getAction()
            if (r0 != 0) goto L_0x0056
            int r0 = r6.getKeyCode()
            r3 = 21
            r4 = 2
            if (r0 == r3) goto L_0x0044
            r3 = 22
            if (r0 == r3) goto L_0x0036
            r3 = 61
            if (r0 == r3) goto L_0x0020
            goto L_0x0056
        L_0x0020:
            boolean r0 = r6.hasNoModifiers()
            if (r0 == 0) goto L_0x002b
            boolean r6 = r5.b(r4)
            goto L_0x0057
        L_0x002b:
            boolean r6 = r6.hasModifiers(r2)
            if (r6 == 0) goto L_0x0056
            boolean r6 = r5.b(r2)
            goto L_0x0057
        L_0x0036:
            boolean r6 = r6.hasModifiers(r4)
            if (r6 == 0) goto L_0x0041
            boolean r6 = r5.n()
            goto L_0x0057
        L_0x0041:
            r6 = 66
            goto L_0x0051
        L_0x0044:
            boolean r6 = r6.hasModifiers(r4)
            if (r6 == 0) goto L_0x004f
            boolean r6 = r5.m()
            goto L_0x0057
        L_0x004f:
            r6 = 17
        L_0x0051:
            boolean r6 = r5.b(r6)
            goto L_0x0057
        L_0x0056:
            r6 = 0
        L_0x0057:
            if (r6 == 0) goto L_0x005a
        L_0x0059:
            r1 = 1
        L_0x005a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        e h2;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (h2 = h(childAt)) != null && h2.f1949b == this.f1946g && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        a.w.a.a aVar;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean z = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (aVar = this.f1945f) != null && aVar.c() > 1)) {
            if (!this.N.isFinished()) {
                int save = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate(getPaddingTop() + (-height), this.r * width);
                this.N.setSize(height, width);
                z = false | this.N.draw(canvas);
                canvas.restoreToCount(save);
            }
            if (!this.O.isFinished()) {
                int save2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.s + 1.0f)) * width2);
                this.O.setSize(height2, width2);
                z |= this.O.draw(canvas);
                canvas.restoreToCount(save2);
            }
        } else {
            this.N.finish();
            this.O.finish();
        }
        if (z) {
            WeakHashMap<View, String> weakHashMap = m.f910a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.o;
        if (drawable != null && drawable.isStateful()) {
            drawable.setState(getDrawableState());
        }
    }

    public void e() {
        int c2 = this.f1945f.c();
        this.f1941b = c2;
        boolean z = this.f1942c.size() < (this.x * 2) + 1 && this.f1942c.size() < c2;
        int i2 = this.f1946g;
        for (int i3 = 0; i3 < this.f1942c.size(); i3++) {
            a.w.a.a aVar = this.f1945f;
            Object obj = this.f1942c.get(i3).f1948a;
            aVar.getClass();
        }
        Collections.sort(this.f1942c, b0);
        if (z) {
            int childCount = getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                f fVar = (f) getChildAt(i4).getLayoutParams();
                if (!fVar.f1953a) {
                    fVar.f1955c = 0.0f;
                }
            }
            v(i2, false, true, 0);
            requestLayout();
        }
    }

    public final void f(int i2) {
        i iVar = this.T;
        if (iVar != null) {
            iVar.c(i2);
        }
        List<i> list = this.S;
        if (list != null) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                i iVar2 = this.S.get(i3);
                if (iVar2 != null) {
                    iVar2.c(i2);
                }
            }
        }
    }

    public final Rect g(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left = viewGroup.getLeft() + rect.left;
            rect.right = viewGroup.getRight() + rect.right;
            rect.top = viewGroup.getTop() + rect.top;
            rect.bottom = viewGroup.getBottom() + rect.bottom;
            parent = viewGroup.getParent();
        }
        return rect;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new f();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new f(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public a.w.a.a getAdapter() {
        return this.f1945f;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i2, int i3) {
        throw null;
    }

    public int getCurrentItem() {
        return this.f1946g;
    }

    public int getOffscreenPageLimit() {
        return this.x;
    }

    public int getPageMargin() {
        return this.n;
    }

    public e h(View view) {
        for (int i2 = 0; i2 < this.f1942c.size(); i2++) {
            e eVar = this.f1942c.get(i2);
            a.w.a.a aVar = this.f1945f;
            Object obj = eVar.f1948a;
            ((q) aVar).getClass();
            if (((Fragment) obj).F == view) {
                return eVar;
            }
        }
        return null;
    }

    public final e i() {
        int i2;
        int clientWidth = getClientWidth();
        float f2 = 0.0f;
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f3 = clientWidth > 0 ? this.n / clientWidth : 0.0f;
        e eVar = null;
        float f4 = 0.0f;
        int i3 = -1;
        int i4 = 0;
        boolean z = true;
        while (i4 < this.f1942c.size()) {
            e eVar2 = this.f1942c.get(i4);
            if (!z && eVar2.f1949b != (i2 = i3 + 1)) {
                eVar2 = this.f1943d;
                eVar2.f1952e = f2 + f4 + f3;
                eVar2.f1949b = i2;
                this.f1945f.getClass();
                eVar2.f1951d = 1.0f;
                i4--;
            }
            f2 = eVar2.f1952e;
            float f5 = eVar2.f1951d + f2 + f3;
            if (!z && scrollX < f2) {
                return eVar;
            }
            if (scrollX < f5 || i4 == this.f1942c.size() - 1) {
                return eVar2;
            }
            i3 = eVar2.f1949b;
            f4 = eVar2.f1951d;
            i4++;
            eVar = eVar2;
            z = false;
        }
        return eVar;
    }

    public e j(int i2) {
        for (int i3 = 0; i3 < this.f1942c.size(); i3++) {
            e eVar = this.f1942c.get(i3);
            if (eVar.f1949b == i2) {
                return eVar;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void k(int r13, float r14, int r15) {
        /*
            r12 = this;
            int r0 = r12.R
            r1 = 0
            r2 = 1
            if (r0 <= 0) goto L_0x006b
            int r0 = r12.getScrollX()
            int r3 = r12.getPaddingLeft()
            int r4 = r12.getPaddingRight()
            int r5 = r12.getWidth()
            int r6 = r12.getChildCount()
            r7 = 0
        L_0x001b:
            if (r7 >= r6) goto L_0x006b
            android.view.View r8 = r12.getChildAt(r7)
            android.view.ViewGroup$LayoutParams r9 = r8.getLayoutParams()
            androidx.viewpager.widget.ViewPager$f r9 = (androidx.viewpager.widget.ViewPager.f) r9
            boolean r10 = r9.f1953a
            if (r10 != 0) goto L_0x002c
            goto L_0x0068
        L_0x002c:
            int r9 = r9.f1954b
            r9 = r9 & 7
            if (r9 == r2) goto L_0x004d
            r10 = 3
            if (r9 == r10) goto L_0x0047
            r10 = 5
            if (r9 == r10) goto L_0x003a
            r9 = r3
            goto L_0x005c
        L_0x003a:
            int r9 = r5 - r4
            int r10 = r8.getMeasuredWidth()
            int r9 = r9 - r10
            int r10 = r8.getMeasuredWidth()
            int r4 = r4 + r10
            goto L_0x0059
        L_0x0047:
            int r9 = r8.getWidth()
            int r9 = r9 + r3
            goto L_0x005c
        L_0x004d:
            int r9 = r8.getMeasuredWidth()
            int r9 = r5 - r9
            int r9 = r9 / 2
            int r9 = java.lang.Math.max(r9, r3)
        L_0x0059:
            r11 = r9
            r9 = r3
            r3 = r11
        L_0x005c:
            int r3 = r3 + r0
            int r10 = r8.getLeft()
            int r3 = r3 - r10
            if (r3 == 0) goto L_0x0067
            r8.offsetLeftAndRight(r3)
        L_0x0067:
            r3 = r9
        L_0x0068:
            int r7 = r7 + 1
            goto L_0x001b
        L_0x006b:
            androidx.viewpager.widget.ViewPager$i r0 = r12.T
            if (r0 == 0) goto L_0x0072
            r0.a(r13, r14, r15)
        L_0x0072:
            java.util.List<androidx.viewpager.widget.ViewPager$i> r0 = r12.S
            if (r0 == 0) goto L_0x008c
            int r0 = r0.size()
        L_0x007a:
            if (r1 >= r0) goto L_0x008c
            java.util.List<androidx.viewpager.widget.ViewPager$i> r3 = r12.S
            java.lang.Object r3 = r3.get(r1)
            androidx.viewpager.widget.ViewPager$i r3 = (androidx.viewpager.widget.ViewPager.i) r3
            if (r3 == 0) goto L_0x0089
            r3.a(r13, r14, r15)
        L_0x0089:
            int r1 = r1 + 1
            goto L_0x007a
        L_0x008c:
            r12.Q = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.k(int, float, int):void");
    }

    public final void l(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.H) {
            int i2 = actionIndex == 0 ? 1 : 0;
            this.D = motionEvent.getX(i2);
            this.H = motionEvent.getPointerId(i2);
            VelocityTracker velocityTracker = this.I;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public boolean m() {
        int i2 = this.f1946g;
        if (i2 <= 0) {
            return false;
        }
        this.w = false;
        v(i2 - 1, true, false, 0);
        return true;
    }

    public boolean n() {
        a.w.a.a aVar = this.f1945f;
        if (aVar == null || this.f1946g >= aVar.c() - 1) {
            return false;
        }
        this.w = false;
        v(this.f1946g + 1, true, false, 0);
        return true;
    }

    public final boolean o(int i2) {
        if (this.f1942c.size() != 0) {
            e i3 = i();
            int clientWidth = getClientWidth();
            int i4 = this.n;
            int i5 = clientWidth + i4;
            float f2 = clientWidth;
            int i6 = i3.f1949b;
            float f3 = ((i2 / f2) - i3.f1952e) / (i3.f1951d + (i4 / f2));
            this.Q = false;
            k(i6, f3, (int) (i5 * f3));
            if (this.Q) {
                return true;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        } else if (this.P) {
            return false;
        } else {
            this.Q = false;
            k(0, 0.0f, 0);
            if (this.Q) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.P = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.V);
        Scroller scroller = this.k;
        if (scroller != null && !scroller.isFinished()) {
            this.k.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int width;
        int i2;
        float f2;
        super.onDraw(canvas);
        if (this.n > 0 && this.o != null && this.f1942c.size() > 0 && this.f1945f != null) {
            int scrollX = getScrollX();
            float width2 = getWidth();
            float f3 = this.n / width2;
            int i3 = 0;
            e eVar = this.f1942c.get(0);
            float f4 = eVar.f1952e;
            int size = this.f1942c.size();
            int i4 = this.f1942c.get(size - 1).f1949b;
            for (int i5 = eVar.f1949b; i5 < i4; i5++) {
                while (true) {
                    i2 = eVar.f1949b;
                    if (i5 <= i2 || i3 >= size) {
                        break;
                    }
                    i3++;
                    eVar = this.f1942c.get(i3);
                }
                if (i5 == i2) {
                    float f5 = eVar.f1952e;
                    float f6 = eVar.f1951d;
                    f2 = (f5 + f6) * width2;
                    f4 = f5 + f6 + f3;
                } else {
                    this.f1945f.getClass();
                    f2 = (f4 + 1.0f) * width2;
                    f4 = 1.0f + f3 + f4;
                }
                if (this.n + f2 > scrollX) {
                    f3 = f3;
                    this.o.setBounds(Math.round(f2), this.p, Math.round(this.n + f2), this.q);
                    this.o.draw(canvas);
                } else {
                    f3 = f3;
                }
                if (f2 > scrollX + width) {
                    return;
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            t();
            return false;
        }
        if (action != 0) {
            if (this.y) {
                return true;
            }
            if (this.z) {
                return false;
            }
        }
        if (action == 0) {
            float x = motionEvent.getX();
            this.F = x;
            this.D = x;
            float y = motionEvent.getY();
            this.G = y;
            this.E = y;
            this.H = motionEvent.getPointerId(0);
            this.z = false;
            this.l = true;
            this.k.computeScrollOffset();
            if (this.W != 2 || Math.abs(this.k.getFinalX() - this.k.getCurrX()) <= this.M) {
                d(false);
                this.y = false;
            } else {
                this.k.abortAnimation();
                this.w = false;
                q(this.f1946g);
                this.y = true;
                s(true);
                setScrollState(1);
            }
        } else if (action == 2) {
            int i2 = this.H;
            if (i2 != -1) {
                int findPointerIndex = motionEvent.findPointerIndex(i2);
                float x2 = motionEvent.getX(findPointerIndex);
                float f2 = x2 - this.D;
                float abs = Math.abs(f2);
                float y2 = motionEvent.getY(findPointerIndex);
                float abs2 = Math.abs(y2 - this.G);
                if (f2 != 0.0f) {
                    float f3 = this.D;
                    if (!((f3 < ((float) this.B) && f2 > 0.0f) || (f3 > ((float) (getWidth() - this.B)) && f2 < 0.0f)) && c(this, false, (int) f2, (int) x2, (int) y2)) {
                        this.D = x2;
                        this.E = y2;
                        this.z = true;
                        return false;
                    }
                }
                int i3 = this.C;
                if (abs > i3 && abs * 0.5f > abs2) {
                    this.y = true;
                    s(true);
                    setScrollState(1);
                    this.D = f2 > 0.0f ? this.F + this.C : this.F - this.C;
                    this.E = y2;
                    setScrollingCacheEnabled(true);
                } else if (abs2 > i3) {
                    this.z = true;
                }
                if (this.y && p(x2)) {
                    WeakHashMap<View, String> weakHashMap = m.f910a;
                    postInvalidateOnAnimation();
                }
            }
        } else if (action == 6) {
            l(motionEvent);
        }
        if (this.I == null) {
            this.I = VelocityTracker.obtain();
        }
        this.I.addMovement(motionEvent);
        return this.y;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008e  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.onLayout(boolean, int, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a8  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r14, int r15) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i2, Rect rect) {
        int i3;
        int i4;
        e h2;
        int childCount = getChildCount();
        int i5 = -1;
        if ((i2 & 2) != 0) {
            i5 = childCount;
            i4 = 0;
            i3 = 1;
        } else {
            i4 = childCount - 1;
            i3 = -1;
        }
        while (i4 != i5) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() == 0 && (h2 = h(childAt)) != null && h2.f1949b == this.f1946g && childAt.requestFocus(i2, rect)) {
                return true;
            }
            i4 += i3;
        }
        return false;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof k)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        k kVar = (k) parcelable;
        super.onRestoreInstanceState(kVar.f980b);
        a.w.a.a aVar = this.f1945f;
        if (aVar != null) {
            q qVar = (q) aVar;
            v(kVar.f1961d, false, true, 0);
            return;
        }
        this.h = kVar.f1961d;
        this.i = kVar.f1962e;
        this.j = kVar.f1963f;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        k kVar = new k(super.onSaveInstanceState());
        kVar.f1961d = this.f1946g;
        a.w.a.a aVar = this.f1945f;
        if (aVar != null) {
            aVar.getClass();
            kVar.f1962e = null;
        }
        return kVar;
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (i2 != i4) {
            int i6 = this.n;
            r(i2, i4, i6, i6);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0198  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r10) {
        /*
            Method dump skipped, instructions count: 415
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final boolean p(float f2) {
        boolean z;
        boolean z2;
        float f3 = this.D - f2;
        this.D = f2;
        float scrollX = getScrollX() + f3;
        float clientWidth = getClientWidth();
        float f4 = this.r * clientWidth;
        float f5 = this.s * clientWidth;
        boolean z3 = false;
        e eVar = this.f1942c.get(0);
        ArrayList<e> arrayList = this.f1942c;
        e eVar2 = arrayList.get(arrayList.size() - 1);
        if (eVar.f1949b != 0) {
            f4 = eVar.f1952e * clientWidth;
            z = false;
        } else {
            z = true;
        }
        if (eVar2.f1949b != this.f1945f.c() - 1) {
            f5 = eVar2.f1952e * clientWidth;
            z2 = false;
        } else {
            z2 = true;
        }
        if (scrollX < f4) {
            if (z) {
                this.N.onPull(Math.abs(f4 - scrollX) / clientWidth);
                z3 = true;
            }
            scrollX = f4;
        } else if (scrollX > f5) {
            if (z2) {
                this.O.onPull(Math.abs(scrollX - f5) / clientWidth);
                z3 = true;
            }
            scrollX = f5;
        }
        int i2 = (int) scrollX;
        this.D = (scrollX - i2) + this.D;
        scrollTo(i2, getScrollY());
        o(i2);
        return z3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x005a, code lost:
        if (r8 == r9) goto L_0x0061;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b9, code lost:
        if (r8 >= 0) goto L_0x00d7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00c7, code lost:
        if (r8 >= 0) goto L_0x00d7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00d5, code lost:
        if (r8 >= 0) goto L_0x00d7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00d7, code lost:
        r4 = r17.f1942c.get(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00e0, code lost:
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0135, code lost:
        if (r11 < r17.f1942c.size()) goto L_0x015d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0149, code lost:
        if (r11 < r17.f1942c.size()) goto L_0x015d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x015b, code lost:
        if (r11 < r17.f1942c.size()) goto L_0x015d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x015d, code lost:
        r8 = r17.f1942c.get(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0166, code lost:
        r8 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void q(int r18) {
        /*
            Method dump skipped, instructions count: 960
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.q(int):void");
    }

    public final void r(int i2, int i3, int i4, int i5) {
        int min;
        if (i3 <= 0 || this.f1942c.isEmpty()) {
            e j2 = j(this.f1946g);
            min = (int) ((j2 != null ? Math.min(j2.f1952e, this.s) : 0.0f) * ((i2 - getPaddingLeft()) - getPaddingRight()));
            if (min != getScrollX()) {
                d(false);
            } else {
                return;
            }
        } else if (!this.k.isFinished()) {
            this.k.setFinalX(getCurrentItem() * getClientWidth());
            return;
        } else {
            min = (int) ((getScrollX() / (((i3 - getPaddingLeft()) - getPaddingRight()) + i5)) * (((i2 - getPaddingLeft()) - getPaddingRight()) + i4));
        }
        scrollTo(min, getScrollY());
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.u) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public final void s(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    public void setAdapter(a.w.a.a aVar) {
        a.w.a.a aVar2 = this.f1945f;
        if (aVar2 != null) {
            synchronized (aVar2) {
            }
            this.f1945f.d(this);
            for (int i2 = 0; i2 < this.f1942c.size(); i2++) {
                e eVar = this.f1942c.get(i2);
                this.f1945f.a(this, eVar.f1949b, eVar.f1948a);
            }
            this.f1945f.b(this);
            this.f1942c.clear();
            int i3 = 0;
            while (i3 < getChildCount()) {
                if (!((f) getChildAt(i3).getLayoutParams()).f1953a) {
                    removeViewAt(i3);
                    i3--;
                }
                i3++;
            }
            this.f1946g = 0;
            scrollTo(0, 0);
        }
        a.w.a.a aVar3 = this.f1945f;
        this.f1945f = aVar;
        this.f1941b = 0;
        if (aVar != null) {
            if (this.m == null) {
                this.m = new j();
            }
            synchronized (this.f1945f) {
            }
            this.w = false;
            boolean z = this.P;
            this.P = true;
            this.f1941b = this.f1945f.c();
            if (this.h >= 0) {
                ((q) this.f1945f).getClass();
                v(this.h, false, true, 0);
                this.h = -1;
                this.i = null;
                this.j = null;
            } else if (!z) {
                q(this.f1946g);
            } else {
                requestLayout();
            }
        }
        List<h> list = this.U;
        if (!(list == null || list.isEmpty())) {
            int size = this.U.size();
            for (int i4 = 0; i4 < size; i4++) {
                this.U.get(i4).a(this, aVar3, aVar);
            }
        }
    }

    public void setCurrentItem(int i2) {
        this.w = false;
        v(i2, !this.P, false, 0);
    }

    public void setOffscreenPageLimit(int i2) {
        if (i2 < 1) {
            Log.w("ViewPager", "Requested offscreen page limit " + i2 + " too small; defaulting to 1");
            i2 = 1;
        }
        if (i2 != this.x) {
            this.x = i2;
            q(this.f1946g);
        }
    }

    @Deprecated
    public void setOnPageChangeListener(i iVar) {
        this.T = iVar;
    }

    public void setPageMargin(int i2) {
        int i3 = this.n;
        this.n = i2;
        int width = getWidth();
        r(width, width, i2, i3);
        requestLayout();
    }

    public void setPageMarginDrawable(int i2) {
        setPageMarginDrawable(a.h.c.a.b(getContext(), i2));
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.o = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void setScrollState(int i2) {
        if (this.W != i2) {
            this.W = i2;
            i iVar = this.T;
            if (iVar != null) {
                iVar.b(i2);
            }
            List<i> list = this.S;
            if (list != null) {
                int size = list.size();
                for (int i3 = 0; i3 < size; i3++) {
                    i iVar2 = this.S.get(i3);
                    if (iVar2 != null) {
                        iVar2.b(i2);
                    }
                }
            }
        }
    }

    public final boolean t() {
        this.H = -1;
        this.y = false;
        this.z = false;
        VelocityTracker velocityTracker = this.I;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.I = null;
        }
        this.N.onRelease();
        this.O.onRelease();
        return this.N.isFinished() || this.O.isFinished();
    }

    public final void u(int i2, boolean z, int i3, boolean z2) {
        int i4;
        int i5;
        e j2 = j(i2);
        int max = j2 != null ? (int) (Math.max(this.r, Math.min(j2.f1952e, this.s)) * getClientWidth()) : 0;
        if (z) {
            if (getChildCount() == 0) {
                setScrollingCacheEnabled(false);
            } else {
                Scroller scroller = this.k;
                if (scroller != null && !scroller.isFinished()) {
                    i4 = this.l ? this.k.getCurrX() : this.k.getStartX();
                    this.k.abortAnimation();
                    setScrollingCacheEnabled(false);
                } else {
                    i4 = getScrollX();
                }
                int scrollY = getScrollY();
                int i6 = max - i4;
                int i7 = 0 - scrollY;
                if (i6 == 0 && i7 == 0) {
                    d(false);
                    q(this.f1946g);
                    setScrollState(0);
                } else {
                    setScrollingCacheEnabled(true);
                    setScrollState(2);
                    int clientWidth = getClientWidth();
                    int i8 = clientWidth / 2;
                    float f2 = clientWidth;
                    float f3 = i8;
                    float sin = (((float) Math.sin((Math.min(1.0f, (Math.abs(i6) * 1.0f) / f2) - 0.5f) * 0.47123894f)) * f3) + f3;
                    int abs = Math.abs(i3);
                    if (abs > 0) {
                        i5 = Math.round(Math.abs(sin / abs) * 1000.0f) * 4;
                    } else {
                        this.f1945f.getClass();
                        i5 = (int) (((Math.abs(i6) / ((f2 * 1.0f) + this.n)) + 1.0f) * 100.0f);
                    }
                    int min = Math.min(i5, 600);
                    this.l = false;
                    this.k.startScroll(i4, scrollY, i6, i7, min);
                    WeakHashMap<View, String> weakHashMap = m.f910a;
                    postInvalidateOnAnimation();
                }
            }
            if (z2) {
                f(i2);
                return;
            }
            return;
        }
        if (z2) {
            f(i2);
        }
        d(false);
        scrollTo(max, 0);
        o(max);
    }

    public void v(int i2, boolean z, boolean z2, int i3) {
        a.w.a.a aVar = this.f1945f;
        boolean z3 = false;
        if (aVar == null || aVar.c() <= 0) {
            setScrollingCacheEnabled(false);
        } else if (z2 || this.f1946g != i2 || this.f1942c.size() == 0) {
            if (i2 < 0) {
                i2 = 0;
            } else if (i2 >= this.f1945f.c()) {
                i2 = this.f1945f.c() - 1;
            }
            int i4 = this.x;
            int i5 = this.f1946g;
            if (i2 > i5 + i4 || i2 < i5 - i4) {
                for (int i6 = 0; i6 < this.f1942c.size(); i6++) {
                    this.f1942c.get(i6).f1950c = true;
                }
            }
            if (this.f1946g != i2) {
                z3 = true;
            }
            if (this.P) {
                this.f1946g = i2;
                if (z3) {
                    f(i2);
                }
                requestLayout();
                return;
            }
            q(i2);
            u(i2, z, i3, z3);
        } else {
            setScrollingCacheEnabled(false);
        }
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.o;
    }
}
