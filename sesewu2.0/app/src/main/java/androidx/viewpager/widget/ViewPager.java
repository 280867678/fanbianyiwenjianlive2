package androidx.viewpager.widget;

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
import androidx.recyclerview.widget.RecyclerView;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p179f0.ContextCompat;
import tencent.p458o0.AccessibilityDelegateCompat;
import tencent.p458o0.OnApplyWindowInsetsListener;
import tencent.p458o0.ViewCompat;
import tencent.p458o0.WindowInsetsCompat;
import tencent.p489p0.AccessibilityNodeInfoCompat;
import tencent.p552r1.PagerAdapter;
import tencent.p583s1.outline;
import tencent.p613t0.AbsSavedState;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public class ViewPager extends ViewGroup {

    /* renamed from: k0 */
    public static final int[] f1228k0 = {16842931};

    /* renamed from: l0 */
    public static final Comparator<C0226f> f1229l0 = new C0221a();

    /* renamed from: m0 */
    public static final Interpolator f1230m0 = new animationInterpolatorC0222b();

    /* renamed from: n0 */
    public static final C0234m f1231n0 = new C0234m();

    /* renamed from: A */
    public int f1232A;

    /* renamed from: B */
    public int f1233B;

    /* renamed from: C */
    public float f1234C;

    /* renamed from: D */
    public float f1235D;

    /* renamed from: O */
    public float f1236O;

    /* renamed from: P */
    public float f1237P;

    /* renamed from: R */
    public VelocityTracker f1239R;

    /* renamed from: S */
    public int f1240S;

    /* renamed from: T */
    public int f1241T;

    /* renamed from: U */
    public int f1242U;

    /* renamed from: V */
    public int f1243V;

    /* renamed from: W */
    public EdgeEffect f1244W;

    /* renamed from: a */
    public int f1245a;

    /* renamed from: a0 */
    public EdgeEffect f1246a0;

    /* renamed from: c0 */
    public boolean f1250c0;

    /* renamed from: d0 */
    public int f1252d0;

    /* renamed from: e */
    public PagerAdapter f1253e;

    /* renamed from: e0 */
    public List<AbstractC0230j> f1254e0;

    /* renamed from: f */
    public int f1255f;

    /* renamed from: f0 */
    public AbstractC0230j f1256f0;

    /* renamed from: g0 */
    public AbstractC0230j f1258g0;

    /* renamed from: h0 */
    public List<AbstractC0229i> f1260h0;

    /* renamed from: j */
    private Scroller f1263j;

    /* renamed from: k */
    public boolean f1265k;

    /* renamed from: l */
    public C0231k f1266l;

    /* renamed from: m */
    public int f1267m;

    /* renamed from: n */
    public Drawable f1268n;

    /* renamed from: o */
    public int f1269o;

    /* renamed from: p */
    public int f1270p;

    /* renamed from: s */
    public int f1273s;

    /* renamed from: t */
    public boolean f1274t;

    /* renamed from: u */
    public boolean f1275u;

    /* renamed from: v */
    public boolean f1276v;

    /* renamed from: x */
    public boolean f1278x;

    /* renamed from: y */
    public boolean f1279y;

    /* renamed from: z */
    public int f1280z;

    /* renamed from: b */
    public final ArrayList<C0226f> f1247b = new ArrayList<>();

    /* renamed from: c */
    public final C0226f f1249c = new C0226f();

    /* renamed from: d */
    public final Rect f1251d = new Rect();

    /* renamed from: g */
    public int f1257g = -1;

    /* renamed from: h */
    public Parcelable f1259h = null;

    /* renamed from: i */
    public ClassLoader f1261i = null;

    /* renamed from: q */
    public float f1271q = -3.4028235E38f;

    /* renamed from: r */
    public float f1272r = Float.MAX_VALUE;

    /* renamed from: w */
    public int f1277w = 1;

    /* renamed from: Q */
    public int f1238Q = -1;

    /* renamed from: b0 */
    public boolean f1248b0 = true;

    /* renamed from: i0 */
    public final Runnable f1262i0 = new RunnableC0223c();

    /* renamed from: j0 */
    public int f1264j0 = 0;

    /* renamed from: androidx.viewpager.widget.ViewPager$a */
    /* loaded from: classes.dex */
    public static class C0221a implements Comparator<C0226f> {
        @Override // java.util.Comparator
        public int compare(C0226f fVar, C0226f fVar2) {
            return fVar.f1283b - fVar2.f1283b;
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$b  reason: invalid class name */
    /* loaded from: classes.dex */
    public static class animationInterpolatorC0222b implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$c */
    /* loaded from: classes.dex */
    public class RunnableC0223c implements Runnable {
        public RunnableC0223c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewPager.this.setScrollState(0);
            ViewPager viewPager = ViewPager.this;
            viewPager.m12101r(viewPager.f1255f);
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$d */
    /* loaded from: classes.dex */
    public class C0224d implements OnApplyWindowInsetsListener {

        /* renamed from: a */
        public final Rect f1281a = new Rect();

        public C0224d() {
        }

        @Override // tencent.p458o0.OnApplyWindowInsetsListener
        /* renamed from: a */
        public WindowInsetsCompat mo6541a(View view, WindowInsetsCompat b0Var) {
            WindowInsetsCompat k = ViewCompat.m6528k(view, b0Var);
            if (k.m6586g()) {
                return k;
            }
            Rect rect = this.f1281a;
            rect.left = k.m6590c();
            rect.top = k.m6588e();
            rect.right = k.m6589d();
            rect.bottom = k.m6591b();
            int childCount = ViewPager.this.getChildCount();
            for (int i = 0; i < childCount; i++) {
                WindowInsetsCompat c = ViewCompat.m6536c(ViewPager.this.getChildAt(i), k);
                rect.left = Math.min(c.m6590c(), rect.left);
                rect.top = Math.min(c.m6588e(), rect.top);
                rect.right = Math.min(c.m6589d(), rect.right);
                rect.bottom = Math.min(c.m6591b(), rect.bottom);
            }
            return k.m6585h(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    /* renamed from: androidx.viewpager.widget.ViewPager$e */
    /* loaded from: classes.dex */
    public @interface AbstractC0225e {
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$f */
    /* loaded from: classes.dex */
    public static class C0226f {

        /* renamed from: a */
        public Object f1282a;

        /* renamed from: b */
        public int f1283b;

        /* renamed from: c */
        public boolean f1284c;

        /* renamed from: d */
        public float f1285d;

        /* renamed from: e */
        public float f1286e;
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$h */
    /* loaded from: classes.dex */
    public class C0228h extends AccessibilityDelegateCompat {
        public C0228h() {
        }

        @Override // tencent.p458o0.AccessibilityDelegateCompat
        /* renamed from: c */
        public void mo3216c(View view, AccessibilityEvent accessibilityEvent) {
            PagerAdapter aVar;
            this.f15228a.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(ViewPager.class.getName());
            PagerAdapter aVar2 = ViewPager.this.f1253e;
            boolean z = true;
            if (aVar2 == null || aVar2.mo4449b() <= 1) {
                z = false;
            }
            accessibilityEvent.setScrollable(z);
            if (accessibilityEvent.getEventType() == 4096 && (aVar = ViewPager.this.f1253e) != null) {
                accessibilityEvent.setItemCount(aVar.mo4449b());
                accessibilityEvent.setFromIndex(ViewPager.this.f1255f);
                accessibilityEvent.setToIndex(ViewPager.this.f1255f);
            }
        }

        @Override // tencent.p458o0.AccessibilityDelegateCompat
        /* renamed from: d */
        public void mo557d(View view, AccessibilityNodeInfoCompat bVar) {
            this.f15228a.onInitializeAccessibilityNodeInfo(view, bVar.f16854a);
            bVar.f16854a.setClassName(ViewPager.class.getName());
            PagerAdapter aVar = ViewPager.this.f1253e;
            bVar.f16854a.setScrollable(aVar != null && aVar.mo4449b() > 1);
            if (ViewPager.this.canScrollHorizontally(1)) {
                bVar.f16854a.addAction(RecyclerView.AbstractC0155d0.FLAG_APPEARED_IN_PRE_LAYOUT);
            }
            if (ViewPager.this.canScrollHorizontally(-1)) {
                bVar.f16854a.addAction(RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST);
            }
        }

        @Override // tencent.p458o0.AccessibilityDelegateCompat
        /* renamed from: g */
        public boolean mo6604g(View view, int i, Bundle bundle) {
            if (super.mo6604g(view, i, bundle)) {
                return true;
            }
            if (i != 4096) {
                if (i != 8192 || !ViewPager.this.canScrollHorizontally(-1)) {
                    return false;
                }
                ViewPager viewPager = ViewPager.this;
                viewPager.setCurrentItem(viewPager.f1255f - 1);
                return true;
            } else if (!ViewPager.this.canScrollHorizontally(1)) {
                return false;
            } else {
                ViewPager viewPager2 = ViewPager.this;
                viewPager2.setCurrentItem(viewPager2.f1255f + 1);
                return true;
            }
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$i */
    /* loaded from: classes.dex */
    public interface AbstractC0229i {
        /* renamed from: a */
        void mo11706a(ViewPager viewPager, PagerAdapter aVar, PagerAdapter aVar2);
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$j */
    /* loaded from: classes.dex */
    public interface AbstractC0230j {
        void onPageScrollStateChanged(int i);

        void onPageScrolled(int i, float f, int i2);

        void onPageSelected(int i);
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$k */
    /* loaded from: classes.dex */
    public class C0231k extends DataSetObserver {
        public C0231k() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            ViewPager.this.m12114e();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            ViewPager.this.m12114e();
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$l */
    /* loaded from: classes.dex */
    public static class C0232l extends AbsSavedState {
        public static final Parcelable.Creator<C0232l> CREATOR = new C0233a();

        /* renamed from: c */
        public int f1293c;

        /* renamed from: d */
        public Parcelable f1294d;

        /* renamed from: e */
        public ClassLoader f1295e;

        /* renamed from: androidx.viewpager.widget.ViewPager$l$a */
        /* loaded from: classes.dex */
        public static class C0233a implements Parcelable.ClassLoaderCreator<C0232l> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public C0232l createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C0232l(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i) {
                return new C0232l[i];
            }

            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new C0232l(parcel, null);
            }
        }

        public C0232l(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            StringBuilder T = outline.m3646T("FragmentPager.SavedState{");
            T.append(Integer.toHexString(System.identityHashCode(this)));
            T.append(" position=");
            return outline.m3656J(T, this.f1293c, "}");
        }

        @Override // tencent.p613t0.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f20428a, i);
            parcel.writeInt(this.f1293c);
            parcel.writeParcelable(this.f1294d, i);
        }

        public C0232l(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? C0232l.class.getClassLoader() : classLoader;
            this.f1293c = parcel.readInt();
            this.f1294d = parcel.readParcelable(classLoader);
            this.f1295e = classLoader;
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$m */
    /* loaded from: classes.dex */
    public static class C0234m implements Comparator<View> {
        @Override // java.util.Comparator
        public int compare(View view, View view2) {
            C0227g gVar = (C0227g) view.getLayoutParams();
            C0227g gVar2 = (C0227g) view2.getLayoutParams();
            boolean z = gVar.f1287a;
            if (z != gVar2.f1287a) {
                return z ? 1 : -1;
            }
            return gVar.f1291e - gVar2.f1291e;
        }
    }

    public ViewPager(Context context) {
        super(context);
        m12108k();
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.f1275u != z) {
            this.f1275u = z;
        }
    }

    /* renamed from: a */
    public C0226f m12118a(int i, int i2) {
        C0226f fVar = new C0226f();
        fVar.f1283b = i;
        fVar.f1282a = this.f1253e.mo4447d(this, i);
        Objects.requireNonNull(this.f1253e);
        fVar.f1285d = 1.0f;
        if (i2 < 0 || i2 >= this.f1247b.size()) {
            this.f1247b.add(fVar);
        } else {
            this.f1247b.add(i2, fVar);
        }
        return fVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        C0226f h;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == 0 && (h = m12111h(childAt)) != null && h.f1283b == this.f1255f) {
                    childAt.addFocusables(arrayList, i, i2);
                }
            }
        }
        if ((descendantFocusability == 262144 && size != arrayList.size()) || !isFocusable()) {
            return;
        }
        if ((i2 & 1) != 1 || !isInTouchMode() || isFocusableInTouchMode()) {
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList<View> arrayList) {
        C0226f h;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (h = m12111h(childAt)) != null && h.f1283b == this.f1255f) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        C0227g gVar = (C0227g) layoutParams;
        boolean z = gVar.f1287a | (view.getClass().getAnnotation(AbstractC0225e.class) != null);
        gVar.f1287a = z;
        if (!this.f1274t) {
            super.addView(view, i, layoutParams);
        } else if (!z) {
            gVar.f1290d = true;
            addViewInLayout(view, i, layoutParams);
        } else {
            throw new IllegalStateException("Cannot add pager decor view during layout");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00ca  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m12117b(int r7) {
        /*
            r6 = this;
            android.view.View r0 = r6.findFocus()
            r1 = 1
            r2 = 0
            r3 = 0
            if (r0 != r6) goto La
            goto L63
        La:
            if (r0 == 0) goto L64
            android.view.ViewParent r4 = r0.getParent()
        L10:
            boolean r5 = r4 instanceof android.view.ViewGroup
            if (r5 == 0) goto L1d
            if (r4 != r6) goto L18
            r4 = r1
            goto L1e
        L18:
            android.view.ViewParent r4 = r4.getParent()
            goto L10
        L1d:
            r4 = r2
        L1e:
            if (r4 != 0) goto L64
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.Class r5 = r0.getClass()
            java.lang.String r5 = r5.getSimpleName()
            r4.append(r5)
            android.view.ViewParent r0 = r0.getParent()
        L34:
            boolean r5 = r0 instanceof android.view.ViewGroup
            if (r5 == 0) goto L4d
            java.lang.String r5 = " => "
            r4.append(r5)
            java.lang.Class r5 = r0.getClass()
            java.lang.String r5 = r5.getSimpleName()
            r4.append(r5)
            android.view.ViewParent r0 = r0.getParent()
            goto L34
        L4d:
            java.lang.String r0 = "arrowScroll tried to find focus based on non-child current focused view "
            java.lang.StringBuilder r0 = tencent.p583s1.outline.m3646T(r0)
            java.lang.String r4 = r4.toString()
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            java.lang.String r4 = "ViewPager"
            android.util.Log.e(r4, r0)
        L63:
            r0 = r3
        L64:
            android.view.FocusFinder r3 = android.view.FocusFinder.getInstance()
            android.view.View r3 = r3.findNextFocus(r6, r0, r7)
            r4 = 66
            r5 = 17
            if (r3 == 0) goto Lb5
            if (r3 == r0) goto Lb5
            if (r7 != r5) goto L95
            android.graphics.Rect r1 = r6.f1251d
            android.graphics.Rect r1 = r6.m12112g(r1, r3)
            int r1 = r1.left
            android.graphics.Rect r2 = r6.f1251d
            android.graphics.Rect r2 = r6.m12112g(r2, r0)
            int r2 = r2.left
            if (r0 == 0) goto L8f
            if (r1 < r2) goto L8f
            boolean r0 = r6.m12105n()
            goto L93
        L8f:
            boolean r0 = r3.requestFocus()
        L93:
            r2 = r0
            goto Lc8
        L95:
            if (r7 != r4) goto Lc8
            android.graphics.Rect r1 = r6.f1251d
            android.graphics.Rect r1 = r6.m12112g(r1, r3)
            int r1 = r1.left
            android.graphics.Rect r2 = r6.f1251d
            android.graphics.Rect r2 = r6.m12112g(r2, r0)
            int r2 = r2.left
            if (r0 == 0) goto Lb0
            if (r1 > r2) goto Lb0
            boolean r0 = r6.m12104o()
            goto L93
        Lb0:
            boolean r0 = r3.requestFocus()
            goto L93
        Lb5:
            if (r7 == r5) goto Lc4
            if (r7 != r1) goto Lba
            goto Lc4
        Lba:
            if (r7 == r4) goto Lbf
            r0 = 2
            if (r7 != r0) goto Lc8
        Lbf:
            boolean r2 = r6.m12104o()
            goto Lc8
        Lc4:
            boolean r2 = r6.m12105n()
        Lc8:
            if (r2 == 0) goto Ld1
            int r7 = android.view.SoundEffectConstants.getContantForFocusDirection(r7)
            r6.playSoundEffect(r7)
        Ld1:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.m12117b(int):boolean");
    }

    /* renamed from: c */
    public boolean m12116c(View view, boolean z, int i, int i2, int i3) {
        int i4;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i5 = i2 + scrollX;
                if (i5 >= childAt.getLeft() && i5 < childAt.getRight() && (i4 = i3 + scrollY) >= childAt.getTop() && i4 < childAt.getBottom() && m12116c(childAt, true, i, i5 - childAt.getLeft(), i4 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z && view.canScrollHorizontally(-i);
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        if (this.f1253e == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        return i < 0 ? scrollX > ((int) (((float) clientWidth) * this.f1271q)) : i > 0 && scrollX < ((int) (((float) clientWidth) * this.f1272r));
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C0227g) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        this.f1265k = true;
        if (this.f1263j.isFinished() || !this.f1263j.computeScrollOffset()) {
            m12115d(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.f1263j.getCurrX();
        int currY = this.f1263j.getCurrY();
        if (!(scrollX == currX && scrollY == currY)) {
            scrollTo(currX, currY);
            if (!m12103p(currX)) {
                this.f1263j.abortAnimation();
                scrollTo(0, currY);
            }
        }
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        postInvalidateOnAnimation();
    }

    /* renamed from: d */
    public final void m12115d(boolean z) {
        boolean z2 = this.f1264j0 == 2;
        if (z2) {
            setScrollingCacheEnabled(false);
            if (!this.f1263j.isFinished()) {
                this.f1263j.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.f1263j.getCurrX();
                int currY = this.f1263j.getCurrY();
                if (!(scrollX == currX && scrollY == currY)) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        m12103p(currX);
                    }
                }
            }
        }
        this.f1276v = false;
        for (int i = 0; i < this.f1247b.size(); i++) {
            C0226f fVar = this.f1247b.get(i);
            if (fVar.f1284c) {
                fVar.f1284c = false;
                z2 = true;
            }
        }
        if (!z2) {
            return;
        }
        if (z) {
            Runnable runnable = this.f1262i0;
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            postOnAnimation(runnable);
            return;
        }
        this.f1262i0.run();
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
            if (r0 != 0) goto L5d
            int r0 = r6.getAction()
            if (r0 != 0) goto L5a
            int r0 = r6.getKeyCode()
            r3 = 21
            r4 = 2
            if (r0 == r3) goto L48
            r3 = 22
            if (r0 == r3) goto L36
            r3 = 61
            if (r0 == r3) goto L20
            goto L5a
        L20:
            boolean r0 = r6.hasNoModifiers()
            if (r0 == 0) goto L2b
            boolean r6 = r5.m12117b(r4)
            goto L5b
        L2b:
            boolean r6 = r6.hasModifiers(r2)
            if (r6 == 0) goto L5a
            boolean r6 = r5.m12117b(r2)
            goto L5b
        L36:
            boolean r6 = r6.hasModifiers(r4)
            if (r6 == 0) goto L41
            boolean r6 = r5.m12104o()
            goto L5b
        L41:
            r6 = 66
            boolean r6 = r5.m12117b(r6)
            goto L5b
        L48:
            boolean r6 = r6.hasModifiers(r4)
            if (r6 == 0) goto L53
            boolean r6 = r5.m12105n()
            goto L5b
        L53:
            r6 = 17
            boolean r6 = r5.m12117b(r6)
            goto L5b
        L5a:
            r6 = r1
        L5b:
            if (r6 == 0) goto L5e
        L5d:
            r1 = r2
        L5e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        C0226f h;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (h = m12111h(childAt)) != null && h.f1283b == this.f1255f && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        PagerAdapter aVar;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean z = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (aVar = this.f1253e) != null && aVar.mo4449b() > 1)) {
            if (!this.f1244W.isFinished()) {
                int save = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate(getPaddingTop() + (-height), this.f1271q * width);
                this.f1244W.setSize(height, width);
                z = false | this.f1244W.draw(canvas);
                canvas.restoreToCount(save);
            }
            if (!this.f1246a0.isFinished()) {
                int save2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.f1272r + 1.0f)) * width2);
                this.f1246a0.setSize(height2, width2);
                z |= this.f1246a0.draw(canvas);
                canvas.restoreToCount(save2);
            }
        } else {
            this.f1244W.finish();
            this.f1246a0.finish();
        }
        if (z) {
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f1268n;
        if (drawable != null && drawable.isStateful()) {
            drawable.setState(getDrawableState());
        }
    }

    /* renamed from: e */
    public void m12114e() {
        int b = this.f1253e.mo4449b();
        this.f1245a = b;
        boolean z = this.f1247b.size() < (this.f1277w * 2) + 1 && this.f1247b.size() < b;
        int i = this.f1255f;
        int i2 = 0;
        boolean z2 = false;
        while (i2 < this.f1247b.size()) {
            C0226f fVar = this.f1247b.get(i2);
            int c = this.f1253e.mo4448c(fVar.f1282a);
            if (c != -1) {
                if (c == -2) {
                    this.f1247b.remove(i2);
                    i2--;
                    if (!z2) {
                        Objects.requireNonNull(this.f1253e);
                        z2 = true;
                    }
                    this.f1253e.mo4450a(this, fVar.f1283b, fVar.f1282a);
                    int i3 = this.f1255f;
                    if (i3 == fVar.f1283b) {
                        i = Math.max(0, Math.min(i3, b - 1));
                    }
                } else {
                    int i4 = fVar.f1283b;
                    if (i4 != c) {
                        if (i4 == this.f1255f) {
                            i = c;
                        }
                        fVar.f1283b = c;
                    }
                }
                z = true;
            }
            i2++;
        }
        if (z2) {
            Objects.requireNonNull(this.f1253e);
        }
        Collections.sort(this.f1247b, f1229l0);
        if (z) {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                C0227g gVar = (C0227g) getChildAt(i5).getLayoutParams();
                if (!gVar.f1287a) {
                    gVar.f1289c = 0.0f;
                }
            }
            m12096w(i, false, true, 0);
            requestLayout();
        }
    }

    /* renamed from: f */
    public final void m12113f(int i) {
        AbstractC0230j jVar = this.f1256f0;
        if (jVar != null) {
            jVar.onPageSelected(i);
        }
        List<AbstractC0230j> list = this.f1254e0;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                AbstractC0230j jVar2 = this.f1254e0.get(i2);
                if (jVar2 != null) {
                    jVar2.onPageSelected(i);
                }
            }
        }
        AbstractC0230j jVar3 = this.f1258g0;
        if (jVar3 != null) {
            jVar3.onPageSelected(i);
        }
    }

    /* renamed from: g */
    public final Rect m12112g(Rect rect, View view) {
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
        return new C0227g();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public PagerAdapter getAdapter() {
        return this.f1253e;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        throw null;
    }

    public int getCurrentItem() {
        return this.f1255f;
    }

    public int getOffscreenPageLimit() {
        return this.f1277w;
    }

    public int getPageMargin() {
        return this.f1267m;
    }

    /* renamed from: h */
    public C0226f m12111h(View view) {
        for (int i = 0; i < this.f1247b.size(); i++) {
            C0226f fVar = this.f1247b.get(i);
            if (this.f1253e.mo4446e(view, fVar.f1282a)) {
                return fVar;
            }
        }
        return null;
    }

    /* renamed from: i */
    public final C0226f m12110i() {
        int i;
        int clientWidth = getClientWidth();
        float f = 0.0f;
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f2 = clientWidth > 0 ? this.f1267m / clientWidth : 0.0f;
        C0226f fVar = null;
        int i2 = -1;
        int i3 = 0;
        boolean z = true;
        float f3 = 0.0f;
        while (i3 < this.f1247b.size()) {
            C0226f fVar2 = this.f1247b.get(i3);
            if (!z && fVar2.f1283b != (i = i2 + 1)) {
                fVar2 = this.f1249c;
                fVar2.f1286e = f + f3 + f2;
                fVar2.f1283b = i;
                Objects.requireNonNull(this.f1253e);
                fVar2.f1285d = 1.0f;
                i3--;
            }
            f = fVar2.f1286e;
            float f4 = fVar2.f1285d + f + f2;
            if (!z && scrollX < f) {
                return fVar;
            }
            if (scrollX < f4 || i3 == this.f1247b.size() - 1) {
                return fVar2;
            }
            i2 = fVar2.f1283b;
            f3 = fVar2.f1285d;
            i3++;
            z = false;
            fVar = fVar2;
        }
        return fVar;
    }

    /* renamed from: j */
    public C0226f m12109j(int i) {
        for (int i2 = 0; i2 < this.f1247b.size(); i2++) {
            C0226f fVar = this.f1247b.get(i2);
            if (fVar.f1283b == i) {
                return fVar;
            }
        }
        return null;
    }

    /* renamed from: k */
    public void m12108k() {
        setWillNotDraw(false);
        setDescendantFocusability(NeuQuant.alpharadbias);
        setFocusable(true);
        Context context = getContext();
        this.f1263j = new Scroller(context, f1230m0);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f = context.getResources().getDisplayMetrics().density;
        this.f1233B = viewConfiguration.getScaledPagingTouchSlop();
        this.f1240S = (int) (400.0f * f);
        this.f1241T = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f1244W = new EdgeEffect(context);
        this.f1246a0 = new EdgeEffect(context);
        this.f1242U = (int) (25.0f * f);
        this.f1243V = (int) (2.0f * f);
        this.f1280z = (int) (f * 16.0f);
        ViewCompat.m6522q(this, new C0228h());
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        ViewCompat.m6521r(this, new C0224d());
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0064  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m12107l(int r13, float r14, int r15) {
        /*
            r12 = this;
            int r0 = r12.f1252d0
            r1 = 0
            r2 = 1
            if (r0 <= 0) goto L6b
            int r0 = r12.getScrollX()
            int r3 = r12.getPaddingLeft()
            int r4 = r12.getPaddingRight()
            int r5 = r12.getWidth()
            int r6 = r12.getChildCount()
            r7 = r1
        L1b:
            if (r7 >= r6) goto L6b
            android.view.View r8 = r12.getChildAt(r7)
            android.view.ViewGroup$LayoutParams r9 = r8.getLayoutParams()
            androidx.viewpager.widget.ViewPager$g r9 = (androidx.viewpager.widget.ViewPager.C0227g) r9
            boolean r10 = r9.f1287a
            if (r10 != 0) goto L2c
            goto L68
        L2c:
            int r9 = r9.f1288b
            r9 = r9 & 7
            if (r9 == r2) goto L4d
            r10 = 3
            if (r9 == r10) goto L47
            r10 = 5
            if (r9 == r10) goto L3a
            r9 = r3
            goto L5c
        L3a:
            int r9 = r5 - r4
            int r10 = r8.getMeasuredWidth()
            int r9 = r9 - r10
            int r10 = r8.getMeasuredWidth()
            int r4 = r4 + r10
            goto L59
        L47:
            int r9 = r8.getWidth()
            int r9 = r9 + r3
            goto L5c
        L4d:
            int r9 = r8.getMeasuredWidth()
            int r9 = r5 - r9
            int r9 = r9 / 2
            int r9 = java.lang.Math.max(r9, r3)
        L59:
            r11 = r9
            r9 = r3
            r3 = r11
        L5c:
            int r3 = r3 + r0
            int r10 = r8.getLeft()
            int r3 = r3 - r10
            if (r3 == 0) goto L67
            r8.offsetLeftAndRight(r3)
        L67:
            r3 = r9
        L68:
            int r7 = r7 + 1
            goto L1b
        L6b:
            androidx.viewpager.widget.ViewPager$j r0 = r12.f1256f0
            if (r0 == 0) goto L72
            r0.onPageScrolled(r13, r14, r15)
        L72:
            java.util.List<androidx.viewpager.widget.ViewPager$j> r0 = r12.f1254e0
            if (r0 == 0) goto L8c
            int r0 = r0.size()
        L7a:
            if (r1 >= r0) goto L8c
            java.util.List<androidx.viewpager.widget.ViewPager$j> r3 = r12.f1254e0
            java.lang.Object r3 = r3.get(r1)
            androidx.viewpager.widget.ViewPager$j r3 = (androidx.viewpager.widget.ViewPager.AbstractC0230j) r3
            if (r3 == 0) goto L89
            r3.onPageScrolled(r13, r14, r15)
        L89:
            int r1 = r1 + 1
            goto L7a
        L8c:
            androidx.viewpager.widget.ViewPager$j r0 = r12.f1258g0
            if (r0 == 0) goto L93
            r0.onPageScrolled(r13, r14, r15)
        L93:
            r12.f1250c0 = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.m12107l(int, float, int):void");
    }

    /* renamed from: m */
    public final void m12106m(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f1238Q) {
            int i = actionIndex == 0 ? 1 : 0;
            this.f1234C = motionEvent.getX(i);
            this.f1238Q = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.f1239R;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    /* renamed from: n */
    public boolean m12105n() {
        int i = this.f1255f;
        if (i <= 0) {
            return false;
        }
        this.f1276v = false;
        m12096w(i - 1, true, false, 0);
        return true;
    }

    /* renamed from: o */
    public boolean m12104o() {
        PagerAdapter aVar = this.f1253e;
        if (aVar == null || this.f1255f >= aVar.mo4449b() - 1) {
            return false;
        }
        this.f1276v = false;
        m12096w(this.f1255f + 1, true, false, 0);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f1248b0 = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.f1262i0);
        Scroller scroller = this.f1263j;
        if (scroller != null && !scroller.isFinished()) {
            this.f1263j.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int width;
        int i;
        float f;
        float f2;
        super.onDraw(canvas);
        if (this.f1267m > 0 && this.f1268n != null && this.f1247b.size() > 0 && this.f1253e != null) {
            int scrollX = getScrollX();
            float width2 = getWidth();
            float f3 = this.f1267m / width2;
            int i2 = 0;
            C0226f fVar = this.f1247b.get(0);
            float f4 = fVar.f1286e;
            int size = this.f1247b.size();
            int i3 = fVar.f1283b;
            int i4 = this.f1247b.get(size - 1).f1283b;
            while (i3 < i4) {
                while (true) {
                    i = fVar.f1283b;
                    if (i3 <= i || i2 >= size) {
                        break;
                    }
                    i2++;
                    fVar = this.f1247b.get(i2);
                }
                if (i3 == i) {
                    float f5 = fVar.f1286e;
                    float f6 = fVar.f1285d;
                    f = (f5 + f6) * width2;
                    f4 = f5 + f6 + f3;
                } else {
                    Objects.requireNonNull(this.f1253e);
                    f = (f4 + 1.0f) * width2;
                    f4 = 1.0f + f3 + f4;
                }
                if (this.f1267m + f > scrollX) {
                    f2 = f3;
                    this.f1268n.setBounds(Math.round(f), this.f1269o, Math.round(this.f1267m + f), this.f1270p);
                    this.f1268n.draw(canvas);
                } else {
                    f2 = f3;
                }
                if (f <= scrollX + width) {
                    i3++;
                    f3 = f2;
                } else {
                    return;
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & NeuQuant.maxnetpos;
        if (action == 3 || action == 1) {
            m12098u();
            return false;
        }
        if (action != 0) {
            if (this.f1278x) {
                return true;
            }
            if (this.f1279y) {
                return false;
            }
        }
        if (action == 0) {
            float x = motionEvent.getX();
            this.f1236O = x;
            this.f1234C = x;
            float y = motionEvent.getY();
            this.f1237P = y;
            this.f1235D = y;
            this.f1238Q = motionEvent.getPointerId(0);
            this.f1279y = false;
            this.f1265k = true;
            this.f1263j.computeScrollOffset();
            if (this.f1264j0 != 2 || Math.abs(this.f1263j.getFinalX() - this.f1263j.getCurrX()) <= this.f1243V) {
                m12115d(false);
                this.f1278x = false;
            } else {
                this.f1263j.abortAnimation();
                this.f1276v = false;
                m12101r(this.f1255f);
                this.f1278x = true;
                m12099t(true);
                setScrollState(1);
            }
        } else if (action == 2) {
            int i = this.f1238Q;
            if (i != -1) {
                int findPointerIndex = motionEvent.findPointerIndex(i);
                float x2 = motionEvent.getX(findPointerIndex);
                float f = x2 - this.f1234C;
                float abs = Math.abs(f);
                float y2 = motionEvent.getY(findPointerIndex);
                float abs2 = Math.abs(y2 - this.f1237P);
                int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i2 != 0) {
                    float f2 = this.f1234C;
                    if (!((f2 < ((float) this.f1232A) && i2 > 0) || (f2 > ((float) (getWidth() - this.f1232A)) && f < 0.0f)) && m12116c(this, false, (int) f, (int) x2, (int) y2)) {
                        this.f1234C = x2;
                        this.f1235D = y2;
                        this.f1279y = true;
                        return false;
                    }
                }
                int i3 = this.f1233B;
                if (abs > i3 && abs * 0.5f > abs2) {
                    this.f1278x = true;
                    m12099t(true);
                    setScrollState(1);
                    float f3 = this.f1236O;
                    float f4 = this.f1233B;
                    this.f1234C = i2 > 0 ? f3 + f4 : f3 - f4;
                    this.f1235D = y2;
                    setScrollingCacheEnabled(true);
                } else if (abs2 > i3) {
                    this.f1279y = true;
                }
                if (this.f1278x && m12102q(x2)) {
                    AtomicInteger atomicInteger = ViewCompat.f15283a;
                    postInvalidateOnAnimation();
                }
            }
        } else if (action == 6) {
            m12106m(motionEvent);
        }
        if (this.f1239R == null) {
            this.f1239R = VelocityTracker.obtain();
        }
        this.f1239R.addMovement(motionEvent);
        return this.f1278x;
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
            Method dump skipped, instructions count: 284
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.onLayout(boolean, int, int, int, int):void");
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        C0227g gVar;
        C0227g gVar2;
        int i3;
        setMeasuredDimension(ViewGroup.getDefaultSize(0, i), ViewGroup.getDefaultSize(0, i2));
        int measuredWidth = getMeasuredWidth();
        this.f1232A = Math.min(measuredWidth / 10, this.f1280z);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i4 = 0;
        while (true) {
            boolean z = true;
            int i5 = 1073741824;
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            if (!(childAt.getVisibility() == 8 || (gVar2 = (C0227g) childAt.getLayoutParams()) == null || !gVar2.f1287a)) {
                int i6 = gVar2.f1288b;
                int i7 = i6 & 7;
                int i8 = i6 & UMErrorCode.E_UM_BE_DEFLATE_FAILED;
                boolean z2 = i8 == 48 || i8 == 80;
                if (!(i7 == 3 || i7 == 5)) {
                    z = false;
                }
                int i9 = Integer.MIN_VALUE;
                if (z2) {
                    i3 = Integer.MIN_VALUE;
                    i9 = 1073741824;
                } else {
                    i3 = z ? 1073741824 : Integer.MIN_VALUE;
                }
                int i10 = ((ViewGroup.LayoutParams) gVar2).width;
                if (i10 != -2) {
                    if (i10 == -1) {
                        i10 = paddingLeft;
                    }
                    i9 = 1073741824;
                } else {
                    i10 = paddingLeft;
                }
                int i11 = ((ViewGroup.LayoutParams) gVar2).height;
                if (i11 == -2) {
                    i11 = measuredHeight;
                    i5 = i3;
                } else if (i11 == -1) {
                    i11 = measuredHeight;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i10, i9), View.MeasureSpec.makeMeasureSpec(i11, i5));
                if (z2) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i4++;
        }
        View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.f1273s = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.f1274t = true;
        m12101r(this.f1255f);
        this.f1274t = false;
        int childCount2 = getChildCount();
        for (int i12 = 0; i12 < childCount2; i12++) {
            View childAt2 = getChildAt(i12);
            if (childAt2.getVisibility() != 8 && ((gVar = (C0227g) childAt2.getLayoutParams()) == null || !gVar.f1287a)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * gVar.f1289c), 1073741824), this.f1273s);
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        int i3;
        C0226f h;
        int childCount = getChildCount();
        int i4 = -1;
        if ((i & 2) != 0) {
            i4 = childCount;
            i3 = 0;
            i2 = 1;
        } else {
            i3 = childCount - 1;
            i2 = -1;
        }
        while (i3 != i4) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() == 0 && (h = m12111h(childAt)) != null && h.f1283b == this.f1255f && childAt.requestFocus(i, rect)) {
                return true;
            }
            i3 += i2;
        }
        return false;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0232l)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0232l lVar = (C0232l) parcelable;
        super.onRestoreInstanceState(lVar.f20428a);
        if (this.f1253e != null) {
            m12096w(lVar.f1293c, false, true, 0);
            return;
        }
        this.f1257g = lVar.f1293c;
        this.f1259h = lVar.f1294d;
        this.f1261i = lVar.f1295e;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        C0232l lVar = new C0232l(super.onSaveInstanceState());
        lVar.f1293c = this.f1255f;
        PagerAdapter aVar = this.f1253e;
        if (aVar != null) {
            Objects.requireNonNull(aVar);
            lVar.f1294d = null;
        }
        return lVar;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            int i5 = this.f1267m;
            m12100s(i, i3, i5, i5);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        PagerAdapter aVar;
        ArrayList<C0226f> arrayList;
        boolean z = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (aVar = this.f1253e) == null || aVar.mo4449b() == 0) {
            return false;
        }
        if (this.f1239R == null) {
            this.f1239R = VelocityTracker.obtain();
        }
        this.f1239R.addMovement(motionEvent);
        int action = motionEvent.getAction() & NeuQuant.maxnetpos;
        if (action == 0) {
            this.f1263j.abortAnimation();
            this.f1276v = false;
            m12101r(this.f1255f);
            float x = motionEvent.getX();
            this.f1236O = x;
            this.f1234C = x;
            float y = motionEvent.getY();
            this.f1237P = y;
            this.f1235D = y;
            this.f1238Q = motionEvent.getPointerId(0);
        } else if (action != 1) {
            if (action == 2) {
                if (!this.f1278x) {
                    int findPointerIndex = motionEvent.findPointerIndex(this.f1238Q);
                    if (findPointerIndex == -1) {
                        z = m12098u();
                    } else {
                        float x2 = motionEvent.getX(findPointerIndex);
                        float abs = Math.abs(x2 - this.f1234C);
                        float y2 = motionEvent.getY(findPointerIndex);
                        float abs2 = Math.abs(y2 - this.f1235D);
                        if (abs > this.f1233B && abs > abs2) {
                            this.f1278x = true;
                            m12099t(true);
                            float f = this.f1236O;
                            this.f1234C = x2 - f > 0.0f ? f + this.f1233B : f - this.f1233B;
                            this.f1235D = y2;
                            setScrollState(1);
                            setScrollingCacheEnabled(true);
                            ViewParent parent = getParent();
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                        }
                    }
                }
                if (this.f1278x) {
                    z = false | m12102q(motionEvent.getX(motionEvent.findPointerIndex(this.f1238Q)));
                }
            } else if (action != 3) {
                if (action == 5) {
                    int actionIndex = motionEvent.getActionIndex();
                    this.f1234C = motionEvent.getX(actionIndex);
                    this.f1238Q = motionEvent.getPointerId(actionIndex);
                } else if (action == 6) {
                    m12106m(motionEvent);
                    this.f1234C = motionEvent.getX(motionEvent.findPointerIndex(this.f1238Q));
                }
            } else if (this.f1278x) {
                m12097v(this.f1255f, true, 0, false);
                z = m12098u();
            }
        } else if (this.f1278x) {
            VelocityTracker velocityTracker = this.f1239R;
            velocityTracker.computeCurrentVelocity(IjkMediaCodecInfo.RANK_MAX, this.f1241T);
            int xVelocity = (int) velocityTracker.getXVelocity(this.f1238Q);
            this.f1276v = true;
            int clientWidth = getClientWidth();
            int scrollX = getScrollX();
            C0226f i = m12110i();
            float f2 = clientWidth;
            int i2 = i.f1283b;
            float f3 = ((scrollX / f2) - i.f1286e) / (i.f1285d + (this.f1267m / f2));
            if (Math.abs((int) (motionEvent.getX(motionEvent.findPointerIndex(this.f1238Q)) - this.f1236O)) <= this.f1242U || Math.abs(xVelocity) <= this.f1240S) {
                i2 += (int) (f3 + (i2 >= this.f1255f ? 0.4f : 0.6f));
            } else if (xVelocity <= 0) {
                i2++;
            }
            if (this.f1247b.size() > 0) {
                i2 = Math.max(this.f1247b.get(0).f1283b, Math.min(i2, this.f1247b.get(arrayList.size() - 1).f1283b));
            }
            m12096w(i2, true, true, xVelocity);
            z = m12098u();
        }
        if (z) {
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            postInvalidateOnAnimation();
        }
        return true;
    }

    /* renamed from: p */
    public final boolean m12103p(int i) {
        if (this.f1247b.size() != 0) {
            C0226f i2 = m12110i();
            int clientWidth = getClientWidth();
            int i3 = this.f1267m;
            int i4 = clientWidth + i3;
            float f = clientWidth;
            int i5 = i2.f1283b;
            float f2 = ((i / f) - i2.f1286e) / (i2.f1285d + (i3 / f));
            this.f1250c0 = false;
            m12107l(i5, f2, (int) (i4 * f2));
            if (this.f1250c0) {
                return true;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        } else if (this.f1248b0) {
            return false;
        } else {
            this.f1250c0 = false;
            m12107l(0, 0.0f, 0);
            if (this.f1250c0) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
    }

    /* renamed from: q */
    public final boolean m12102q(float f) {
        boolean z;
        boolean z2;
        float f2 = this.f1234C - f;
        this.f1234C = f;
        float scrollX = getScrollX() + f2;
        float clientWidth = getClientWidth();
        float f3 = this.f1271q * clientWidth;
        float f4 = this.f1272r * clientWidth;
        boolean z3 = false;
        C0226f fVar = this.f1247b.get(0);
        ArrayList<C0226f> arrayList = this.f1247b;
        C0226f fVar2 = arrayList.get(arrayList.size() - 1);
        if (fVar.f1283b != 0) {
            f3 = fVar.f1286e * clientWidth;
            z = false;
        } else {
            z = true;
        }
        if (fVar2.f1283b != this.f1253e.mo4449b() - 1) {
            f4 = fVar2.f1286e * clientWidth;
            z2 = false;
        } else {
            z2 = true;
        }
        if (scrollX < f3) {
            if (z) {
                this.f1244W.onPull(Math.abs(f3 - scrollX) / clientWidth);
                z3 = true;
            }
            scrollX = f3;
        } else if (scrollX > f4) {
            if (z2) {
                this.f1246a0.onPull(Math.abs(scrollX - f4) / clientWidth);
                z3 = true;
            }
            scrollX = f4;
        }
        int i = (int) scrollX;
        this.f1234C = (scrollX - i) + this.f1234C;
        scrollTo(i, getScrollY());
        m12103p(i);
        return z3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0055, code lost:
        if (r5 == r6) goto L24;
     */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m12101r(int r15) {
        /*
            Method dump skipped, instructions count: 908
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.m12101r(int):void");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.f1274t) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    /* renamed from: s */
    public final void m12100s(int i, int i2, int i3, int i4) {
        if (i2 <= 0 || this.f1247b.isEmpty()) {
            C0226f j = m12109j(this.f1255f);
            int min = (int) ((j != null ? Math.min(j.f1286e, this.f1272r) : 0.0f) * ((i - getPaddingLeft()) - getPaddingRight()));
            if (min != getScrollX()) {
                m12115d(false);
                scrollTo(min, getScrollY());
            }
        } else if (!this.f1263j.isFinished()) {
            this.f1263j.setFinalX(getCurrentItem() * getClientWidth());
        } else {
            scrollTo((int) ((getScrollX() / (((i2 - getPaddingLeft()) - getPaddingRight()) + i4)) * (((i - getPaddingLeft()) - getPaddingRight()) + i3)), getScrollY());
        }
    }

    public void setAdapter(PagerAdapter aVar) {
        PagerAdapter aVar2 = this.f1253e;
        if (aVar2 != null) {
            synchronized (aVar2) {
            }
            Objects.requireNonNull(this.f1253e);
            for (int i = 0; i < this.f1247b.size(); i++) {
                C0226f fVar = this.f1247b.get(i);
                this.f1253e.mo4450a(this, fVar.f1283b, fVar.f1282a);
            }
            Objects.requireNonNull(this.f1253e);
            this.f1247b.clear();
            int i2 = 0;
            while (i2 < getChildCount()) {
                if (!((C0227g) getChildAt(i2).getLayoutParams()).f1287a) {
                    removeViewAt(i2);
                    i2--;
                }
                i2++;
            }
            this.f1255f = 0;
            scrollTo(0, 0);
        }
        PagerAdapter aVar3 = this.f1253e;
        this.f1253e = aVar;
        this.f1245a = 0;
        if (aVar != null) {
            if (this.f1266l == null) {
                this.f1266l = new C0231k();
            }
            synchronized (this.f1253e) {
            }
            this.f1276v = false;
            boolean z = this.f1248b0;
            this.f1248b0 = true;
            this.f1245a = this.f1253e.mo4449b();
            if (this.f1257g >= 0) {
                Objects.requireNonNull(this.f1253e);
                m12096w(this.f1257g, false, true, 0);
                this.f1257g = -1;
                this.f1259h = null;
                this.f1261i = null;
            } else if (!z) {
                m12101r(this.f1255f);
            } else {
                requestLayout();
            }
        }
        List<AbstractC0229i> list = this.f1260h0;
        if (!(list == null || list.isEmpty())) {
            int size = this.f1260h0.size();
            for (int i3 = 0; i3 < size; i3++) {
                this.f1260h0.get(i3).mo11706a(this, aVar3, aVar);
            }
        }
    }

    public void setCurrentItem(int i) {
        this.f1276v = false;
        m12096w(i, !this.f1248b0, false, 0);
    }

    public void setOffscreenPageLimit(int i) {
        if (i < 1) {
            Log.w("ViewPager", "Requested offscreen page limit " + i + " too small; defaulting to 1");
            i = 1;
        }
        if (i != this.f1277w) {
            this.f1277w = i;
            m12101r(this.f1255f);
        }
    }

    @Deprecated
    public void setOnPageChangeListener(AbstractC0230j jVar) {
        this.f1256f0 = jVar;
    }

    public void setPageMargin(int i) {
        int i2 = this.f1267m;
        this.f1267m = i;
        int width = getWidth();
        m12100s(width, width, i, i2);
        requestLayout();
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.f1268n = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void setScrollState(int i) {
        if (this.f1264j0 != i) {
            this.f1264j0 = i;
            AbstractC0230j jVar = this.f1256f0;
            if (jVar != null) {
                jVar.onPageScrollStateChanged(i);
            }
            List<AbstractC0230j> list = this.f1254e0;
            if (list != null) {
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    AbstractC0230j jVar2 = this.f1254e0.get(i2);
                    if (jVar2 != null) {
                        jVar2.onPageScrollStateChanged(i);
                    }
                }
            }
            AbstractC0230j jVar3 = this.f1258g0;
            if (jVar3 != null) {
                jVar3.onPageScrollStateChanged(i);
            }
        }
    }

    /* renamed from: t */
    public final void m12099t(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    /* renamed from: u */
    public final boolean m12098u() {
        this.f1238Q = -1;
        this.f1278x = false;
        this.f1279y = false;
        VelocityTracker velocityTracker = this.f1239R;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f1239R = null;
        }
        this.f1244W.onRelease();
        this.f1246a0.onRelease();
        return this.f1244W.isFinished() || this.f1246a0.isFinished();
    }

    /* renamed from: v */
    public final void m12097v(int i, boolean z, int i2, boolean z2) {
        int i3;
        int i4;
        C0226f j = m12109j(i);
        int max = j != null ? (int) (Math.max(this.f1271q, Math.min(j.f1286e, this.f1272r)) * getClientWidth()) : 0;
        if (z) {
            if (getChildCount() == 0) {
                setScrollingCacheEnabled(false);
            } else {
                Scroller scroller = this.f1263j;
                if (scroller != null && !scroller.isFinished()) {
                    i3 = this.f1265k ? this.f1263j.getCurrX() : this.f1263j.getStartX();
                    this.f1263j.abortAnimation();
                    setScrollingCacheEnabled(false);
                } else {
                    i3 = getScrollX();
                }
                int i5 = i3;
                int scrollY = getScrollY();
                int i6 = max - i5;
                int i7 = 0 - scrollY;
                if (i6 == 0 && i7 == 0) {
                    m12115d(false);
                    m12101r(this.f1255f);
                    setScrollState(0);
                } else {
                    setScrollingCacheEnabled(true);
                    setScrollState(2);
                    int clientWidth = getClientWidth();
                    int i8 = clientWidth / 2;
                    float f = clientWidth;
                    float f2 = i8;
                    float sin = (((float) Math.sin((Math.min(1.0f, (Math.abs(i6) * 1.0f) / f) - 0.5f) * 0.47123894f)) * f2) + f2;
                    int abs = Math.abs(i2);
                    if (abs > 0) {
                        i4 = Math.round(Math.abs(sin / abs) * 1000.0f) * 4;
                    } else {
                        Objects.requireNonNull(this.f1253e);
                        i4 = (int) (((Math.abs(i6) / ((f * 1.0f) + this.f1267m)) + 1.0f) * 100.0f);
                    }
                    int min = Math.min(i4, 600);
                    this.f1265k = false;
                    this.f1263j.startScroll(i5, scrollY, i6, i7, min);
                    AtomicInteger atomicInteger = ViewCompat.f15283a;
                    postInvalidateOnAnimation();
                }
            }
            if (z2) {
                m12113f(i);
                return;
            }
            return;
        }
        if (z2) {
            m12113f(i);
        }
        m12115d(false);
        scrollTo(max, 0);
        m12103p(max);
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f1268n;
    }

    /* renamed from: w */
    public void m12096w(int i, boolean z, boolean z2, int i2) {
        PagerAdapter aVar = this.f1253e;
        boolean z3 = false;
        if (aVar == null || aVar.mo4449b() <= 0) {
            setScrollingCacheEnabled(false);
        } else if (z2 || this.f1255f != i || this.f1247b.size() == 0) {
            if (i < 0) {
                i = 0;
            } else if (i >= this.f1253e.mo4449b()) {
                i = this.f1253e.mo4449b() - 1;
            }
            int i3 = this.f1277w;
            int i4 = this.f1255f;
            if (i > i4 + i3 || i < i4 - i3) {
                for (int i5 = 0; i5 < this.f1247b.size(); i5++) {
                    this.f1247b.get(i5).f1284c = true;
                }
            }
            if (this.f1255f != i) {
                z3 = true;
            }
            if (this.f1248b0) {
                this.f1255f = i;
                if (z3) {
                    m12113f(i);
                }
                requestLayout();
                return;
            }
            m12101r(i);
            m12097v(i, z, i2, z3);
        } else {
            setScrollingCacheEnabled(false);
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$g */
    /* loaded from: classes.dex */
    public static class C0227g extends ViewGroup.LayoutParams {

        /* renamed from: a */
        public boolean f1287a;

        /* renamed from: b */
        public int f1288b;

        /* renamed from: c */
        public float f1289c = 0.0f;

        /* renamed from: d */
        public boolean f1290d;

        /* renamed from: e */
        public int f1291e;

        /* renamed from: f */
        public int f1292f;

        public C0227g() {
            super(-1, -1);
        }

        public C0227g(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ViewPager.f1228k0);
            this.f1288b = obtainStyledAttributes.getInteger(0, 48);
            obtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0227g(getContext(), attributeSet);
    }

    public void setPageMarginDrawable(int i) {
        Context context = getContext();
        Object obj = ContextCompat.f8603a;
        setPageMarginDrawable(context.getDrawable(i));
    }

    public ViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m12108k();
    }
}
