package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;

/* loaded from: classes.dex */
public class StaggeredGridLayoutManager extends RecyclerView.AbstractC0938f implements RecyclerView.AbstractC0953p.AbstractC0955b {

    /* renamed from: a */
    static final boolean f7520a = false;

    /* renamed from: b */
    public static final int f7521b = 0;

    /* renamed from: c */
    public static final int f7522c = 1;

    /* renamed from: d */
    public static final int f7523d = 0;
    @Deprecated

    /* renamed from: e */
    public static final int f7524e = 1;

    /* renamed from: f */
    public static final int f7525f = 2;

    /* renamed from: g */
    static final int f7526g = Integer.MIN_VALUE;

    /* renamed from: p */
    private static final String f7527p = "StaggeredGridLManager";

    /* renamed from: q */
    private static final float f7528q = 0.33333334f;

    /* renamed from: A */
    private int f7529A;

    /* renamed from: F */
    private int[] f7534F;

    /* renamed from: h */
    C0964b[] f7536h;
    @NonNull

    /* renamed from: i */
    OrientationHelper f7537i;
    @NonNull

    /* renamed from: j */
    OrientationHelper f7538j;

    /* renamed from: s */
    private int f7545s;

    /* renamed from: t */
    private int f7546t;

    /* renamed from: v */
    private BitSet f7548v;

    /* renamed from: x */
    private boolean f7550x;

    /* renamed from: y */
    private boolean f7551y;

    /* renamed from: z */
    private SavedState f7552z;

    /* renamed from: r */
    private int f7544r = -1;

    /* renamed from: k */
    boolean f7539k = false;

    /* renamed from: l */
    boolean f7540l = false;

    /* renamed from: m */
    int f7541m = -1;

    /* renamed from: n */
    int f7542n = Integer.MIN_VALUE;

    /* renamed from: o */
    LazySpanLookup f7543o = new LazySpanLookup();

    /* renamed from: w */
    private int f7549w = 2;

    /* renamed from: B */
    private final Rect f7530B = new Rect();

    /* renamed from: C */
    private final C0963a f7531C = new C0963a();

    /* renamed from: D */
    private boolean f7532D = false;

    /* renamed from: E */
    private boolean f7533E = true;

    /* renamed from: G */
    private final Runnable f7535G = new Runnable() { // from class: androidx.recyclerview.widget.StaggeredGridLayoutManager.1
        @Override // java.lang.Runnable
        public void run() {
            StaggeredGridLayoutManager.this.m36618a();
        }
    };
    @NonNull

    /* renamed from: u */
    private final LayoutState f7547u = new LayoutState();

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        RecyclerView.AbstractC0938f.C0942b properties = getProperties(context, attributeSet, i, i2);
        m36595b(properties.f7463a);
        m36617a(properties.f7464b);
        m36598a(properties.f7465c);
        m36556n();
    }

    public StaggeredGridLayoutManager(int i, int i2) {
        this.f7545s = i2;
        m36617a(i);
        m36556n();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public boolean isAutoMeasureEnabled() {
        return this.f7549w != 0;
    }

    /* renamed from: n */
    private void m36556n() {
        this.f7537i = OrientationHelper.m36018a(this, this.f7545s);
        this.f7538j = OrientationHelper.m36018a(this, 1 - this.f7545s);
    }

    /* renamed from: a */
    boolean m36618a() {
        int i;
        int i2;
        if (getChildCount() == 0 || this.f7549w == 0 || !isAttachedToWindow()) {
            return false;
        }
        if (this.f7540l) {
            i2 = m36562k();
            i = m36560l();
        } else {
            i2 = m36560l();
            i = m36562k();
        }
        if (i2 == 0 && m36596b() != null) {
            this.f7543o.m36547a();
            requestSimpleAnimationsInNextLayout();
            requestLayout();
            return true;
        } else if (!this.f7532D) {
            return false;
        } else {
            int i3 = this.f7540l ? -1 : 1;
            int i4 = i + 1;
            LazySpanLookup.FullSpanItem a = this.f7543o.m36544a(i2, i4, i3, true);
            if (a == null) {
                this.f7532D = false;
                this.f7543o.m36546a(i4);
                return false;
            }
            LazySpanLookup.FullSpanItem a2 = this.f7543o.m36544a(i2, a.f7560a, i3 * (-1), true);
            if (a2 == null) {
                this.f7543o.m36546a(a.f7560a);
            } else {
                this.f7543o.m36546a(a2.f7560a + 1);
            }
            requestSimpleAnimationsInNextLayout();
            requestLayout();
            return true;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void onScrollStateChanged(int i) {
        if (i == 0) {
            m36618a();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.C0949l lVar) {
        super.onDetachedFromWindow(recyclerView, lVar);
        removeCallbacks(this.f7535G);
        for (int i = 0; i < this.f7544r; i++) {
            this.f7536h[i].m36505e();
        }
        recyclerView.requestLayout();
    }

    /* renamed from: b */
    View m36596b() {
        int i;
        int i2;
        boolean z;
        int childCount = getChildCount() - 1;
        BitSet bitSet = new BitSet(this.f7544r);
        bitSet.set(0, this.f7544r, true);
        int i3 = -1;
        char c = (this.f7545s != 1 || !m36572f()) ? (char) 65535 : (char) 1;
        if (this.f7540l) {
            i = -1;
        } else {
            i = childCount + 1;
            childCount = 0;
        }
        if (childCount < i) {
            i3 = 1;
        }
        while (childCount != i) {
            View childAt = getChildAt(childCount);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (bitSet.get(layoutParams.f7555b.f7586f)) {
                if (m36601a(layoutParams.f7555b)) {
                    return childAt;
                }
                bitSet.clear(layoutParams.f7555b.f7586f);
            }
            if (!layoutParams.f7556c && (i2 = childCount + i3) != i) {
                View childAt2 = getChildAt(i2);
                if (this.f7540l) {
                    int b = this.f7537i.mo36011b(childAt);
                    int b2 = this.f7537i.mo36011b(childAt2);
                    if (b < b2) {
                        return childAt;
                    }
                    z = b == b2;
                } else {
                    int a = this.f7537i.mo36013a(childAt);
                    int a2 = this.f7537i.mo36013a(childAt2);
                    if (a > a2) {
                        return childAt;
                    }
                    z = a == a2;
                }
                if (!z) {
                    continue;
                } else {
                    if ((layoutParams.f7555b.f7586f - ((LayoutParams) childAt2.getLayoutParams()).f7555b.f7586f < 0) != (c < 0)) {
                        return childAt;
                    }
                }
            }
            childCount += i3;
        }
        return null;
    }

    /* renamed from: a */
    private boolean m36601a(C0964b bVar) {
        if (this.f7540l) {
            if (bVar.m36507d() < this.f7537i.mo36007e()) {
                return !bVar.m36508c(bVar.f7582b.get(bVar.f7582b.size() - 1)).f7556c;
            }
        } else if (bVar.m36514b() > this.f7537i.mo36009d()) {
            return !bVar.m36508c(bVar.f7582b.get(0)).f7556c;
        }
        return false;
    }

    /* renamed from: a */
    public void m36617a(int i) {
        assertNotInLayoutOrScroll(null);
        if (i != this.f7544r) {
            m36574e();
            this.f7544r = i;
            this.f7548v = new BitSet(this.f7544r);
            this.f7536h = new C0964b[this.f7544r];
            for (int i2 = 0; i2 < this.f7544r; i2++) {
                this.f7536h[i2] = new C0964b(i2);
            }
            requestLayout();
        }
    }

    /* renamed from: b */
    public void m36595b(int i) {
        if (i == 0 || i == 1) {
            assertNotInLayoutOrScroll(null);
            if (i != this.f7545s) {
                this.f7545s = i;
                OrientationHelper yVar = this.f7537i;
                this.f7537i = this.f7538j;
                this.f7538j = yVar;
                requestLayout();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("invalid orientation.");
    }

    /* renamed from: a */
    public void m36598a(boolean z) {
        assertNotInLayoutOrScroll(null);
        SavedState savedState = this.f7552z;
        if (!(savedState == null || savedState.f7571h == z)) {
            this.f7552z.f7571h = z;
        }
        this.f7539k = z;
        requestLayout();
    }

    /* renamed from: c */
    public int m36584c() {
        return this.f7549w;
    }

    /* renamed from: c */
    public void m36583c(int i) {
        assertNotInLayoutOrScroll(null);
        if (i != this.f7549w) {
            if (i == 0 || i == 2) {
                this.f7549w = i;
                requestLayout();
                return;
            }
            throw new IllegalArgumentException("invalid gap strategy. Must be GAP_HANDLING_NONE or GAP_HANDLING_MOVE_ITEMS_BETWEEN_SPANS");
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void assertNotInLayoutOrScroll(String str) {
        if (this.f7552z == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    /* renamed from: d */
    public int m36577d() {
        return this.f7544r;
    }

    /* renamed from: e */
    public void m36574e() {
        this.f7543o.m36547a();
        requestLayout();
    }

    /* renamed from: o */
    private void m36554o() {
        if (this.f7545s == 1 || !m36572f()) {
            this.f7540l = this.f7539k;
        } else {
            this.f7540l = !this.f7539k;
        }
    }

    /* renamed from: f */
    boolean m36572f() {
        return getLayoutDirection() == 1;
    }

    /* renamed from: g */
    public boolean m36570g() {
        return this.f7539k;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void setMeasuredDimension(Rect rect, int i, int i2) {
        int i3;
        int i4;
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.f7545s == 1) {
            i4 = chooseSize(i2, rect.height() + paddingTop, getMinimumHeight());
            i3 = chooseSize(i, (this.f7546t * this.f7544r) + paddingLeft, getMinimumWidth());
        } else {
            i3 = chooseSize(i, rect.width() + paddingLeft, getMinimumWidth());
            i4 = chooseSize(i2, (this.f7546t * this.f7544r) + paddingTop, getMinimumHeight());
        }
        setMeasuredDimension(i3, i4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void onLayoutChildren(RecyclerView.C0949l lVar, RecyclerView.C0956q qVar) {
        m36607a(lVar, qVar, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void onAdapterChanged(@Nullable RecyclerView.Adapter adapter, @Nullable RecyclerView.Adapter adapter2) {
        this.f7543o.m36547a();
        for (int i = 0; i < this.f7544r; i++) {
            this.f7536h[i].m36505e();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:85:0x0161, code lost:
        if (m36618a() != false) goto L_0x0165;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m36607a(androidx.recyclerview.widget.RecyclerView.C0949l r9, androidx.recyclerview.widget.RecyclerView.C0956q r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 389
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.m36607a(androidx.recyclerview.widget.RecyclerView$l, androidx.recyclerview.widget.RecyclerView$q, boolean):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void onLayoutCompleted(RecyclerView.C0956q qVar) {
        super.onLayoutCompleted(qVar);
        this.f7541m = -1;
        this.f7542n = Integer.MIN_VALUE;
        this.f7552z = null;
        this.f7531C.m36525a();
    }

    /* renamed from: p */
    private void m36552p() {
        if (this.f7538j.mo36001i() != 1073741824) {
            int childCount = getChildCount();
            float f = 0.0f;
            for (int i = 0; i < childCount; i++) {
                View childAt = getChildAt(i);
                float e = this.f7538j.mo36006e(childAt);
                if (e >= f) {
                    if (((LayoutParams) childAt.getLayoutParams()).m36550a()) {
                        e = (e * 1.0f) / this.f7544r;
                    }
                    f = Math.max(f, e);
                }
            }
            int i2 = this.f7546t;
            int round = Math.round(f * this.f7544r);
            if (this.f7538j.mo36001i() == Integer.MIN_VALUE) {
                round = Math.min(round, this.f7538j.mo36003g());
            }
            m36576d(round);
            if (this.f7546t != i2) {
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt2 = getChildAt(i3);
                    LayoutParams layoutParams = (LayoutParams) childAt2.getLayoutParams();
                    if (!layoutParams.f7556c) {
                        if (!m36572f() || this.f7545s != 1) {
                            int i4 = layoutParams.f7555b.f7586f * this.f7546t;
                            int i5 = layoutParams.f7555b.f7586f * i2;
                            if (this.f7545s == 1) {
                                childAt2.offsetLeftAndRight(i4 - i5);
                            } else {
                                childAt2.offsetTopAndBottom(i4 - i5);
                            }
                        } else {
                            childAt2.offsetLeftAndRight(((-((this.f7544r - 1) - layoutParams.f7555b.f7586f)) * this.f7546t) - ((-((this.f7544r - 1) - layoutParams.f7555b.f7586f)) * i2));
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private void m36602a(C0963a aVar) {
        if (this.f7552z.f7566c > 0) {
            if (this.f7552z.f7566c == this.f7544r) {
                for (int i = 0; i < this.f7544r; i++) {
                    this.f7536h[i].m36505e();
                    int i2 = this.f7552z.f7567d[i];
                    if (i2 != Integer.MIN_VALUE) {
                        if (this.f7552z.f7572i) {
                            i2 += this.f7537i.mo36007e();
                        } else {
                            i2 += this.f7537i.mo36009d();
                        }
                    }
                    this.f7536h[i].m36509c(i2);
                }
            } else {
                this.f7552z.m36529a();
                SavedState savedState = this.f7552z;
                savedState.f7564a = savedState.f7565b;
            }
        }
        this.f7551y = this.f7552z.f7573j;
        m36598a(this.f7552z.f7571h);
        m36554o();
        if (this.f7552z.f7564a != -1) {
            this.f7541m = this.f7552z.f7564a;
            aVar.f7576c = this.f7552z.f7572i;
        } else {
            aVar.f7576c = this.f7540l;
        }
        if (this.f7552z.f7568e > 1) {
            this.f7543o.f7558a = this.f7552z.f7569f;
            this.f7543o.f7559b = this.f7552z.f7570g;
        }
    }

    /* renamed from: a */
    void m36603a(RecyclerView.C0956q qVar, C0963a aVar) {
        if (!m36587b(qVar, aVar) && !m36580c(qVar, aVar)) {
            aVar.m36522b();
            aVar.f7574a = 0;
        }
    }

    /* renamed from: c */
    private boolean m36580c(RecyclerView.C0956q qVar, C0963a aVar) {
        int i;
        if (this.f7550x) {
            i = m36553o(qVar.m36629h());
        } else {
            i = m36555n(qVar.m36629h());
        }
        aVar.f7574a = i;
        aVar.f7575b = Integer.MIN_VALUE;
        return true;
    }

    /* renamed from: b */
    boolean m36587b(RecyclerView.C0956q qVar, C0963a aVar) {
        int i;
        int i2;
        boolean z = false;
        if (qVar.m36637b() || (i = this.f7541m) == -1) {
            return false;
        }
        if (i < 0 || i >= qVar.m36629h()) {
            this.f7541m = -1;
            this.f7542n = Integer.MIN_VALUE;
            return false;
        }
        SavedState savedState = this.f7552z;
        if (savedState == null || savedState.f7564a == -1 || this.f7552z.f7566c < 1) {
            View findViewByPosition = findViewByPosition(this.f7541m);
            if (findViewByPosition != null) {
                aVar.f7574a = this.f7540l ? m36562k() : m36560l();
                if (this.f7542n != Integer.MIN_VALUE) {
                    if (aVar.f7576c) {
                        aVar.f7575b = (this.f7537i.mo36007e() - this.f7542n) - this.f7537i.mo36011b(findViewByPosition);
                    } else {
                        aVar.f7575b = (this.f7537i.mo36009d() + this.f7542n) - this.f7537i.mo36013a(findViewByPosition);
                    }
                    return true;
                } else if (this.f7537i.mo36006e(findViewByPosition) > this.f7537i.mo36003g()) {
                    if (aVar.f7576c) {
                        i2 = this.f7537i.mo36007e();
                    } else {
                        i2 = this.f7537i.mo36009d();
                    }
                    aVar.f7575b = i2;
                    return true;
                } else {
                    int a = this.f7537i.mo36013a(findViewByPosition) - this.f7537i.mo36009d();
                    if (a < 0) {
                        aVar.f7575b = -a;
                        return true;
                    }
                    int e = this.f7537i.mo36007e() - this.f7537i.mo36011b(findViewByPosition);
                    if (e < 0) {
                        aVar.f7575b = e;
                        return true;
                    }
                    aVar.f7575b = Integer.MIN_VALUE;
                }
            } else {
                aVar.f7574a = this.f7541m;
                int i3 = this.f7542n;
                if (i3 == Integer.MIN_VALUE) {
                    if (m36557m(aVar.f7574a) == 1) {
                        z = true;
                    }
                    aVar.f7576c = z;
                    aVar.m36522b();
                } else {
                    aVar.m36524a(i3);
                }
                aVar.f7577d = true;
            }
        } else {
            aVar.f7575b = Integer.MIN_VALUE;
            aVar.f7574a = this.f7541m;
        }
        return true;
    }

    /* renamed from: d */
    void m36576d(int i) {
        this.f7546t = i / this.f7544r;
        this.f7529A = View.MeasureSpec.makeMeasureSpec(i, this.f7538j.mo36001i());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public boolean supportsPredictiveItemAnimations() {
        return this.f7552z == null;
    }

    /* renamed from: a */
    public int[] m36597a(int[] iArr) {
        if (iArr == null) {
            iArr = new int[this.f7544r];
        } else if (iArr.length < this.f7544r) {
            throw new IllegalArgumentException("Provided int[]'s size must be more than or equal to span count. Expected:" + this.f7544r + ", array size:" + iArr.length);
        }
        for (int i = 0; i < this.f7544r; i++) {
            iArr[i] = this.f7536h[i].m36500j();
        }
        return iArr;
    }

    /* renamed from: b */
    public int[] m36585b(int[] iArr) {
        if (iArr == null) {
            iArr = new int[this.f7544r];
        } else if (iArr.length < this.f7544r) {
            throw new IllegalArgumentException("Provided int[]'s size must be more than or equal to span count. Expected:" + this.f7544r + ", array size:" + iArr.length);
        }
        for (int i = 0; i < this.f7544r; i++) {
            iArr[i] = this.f7536h[i].m36498l();
        }
        return iArr;
    }

    /* renamed from: c */
    public int[] m36578c(int[] iArr) {
        if (iArr == null) {
            iArr = new int[this.f7544r];
        } else if (iArr.length < this.f7544r) {
            throw new IllegalArgumentException("Provided int[]'s size must be more than or equal to span count. Expected:" + this.f7544r + ", array size:" + iArr.length);
        }
        for (int i = 0; i < this.f7544r; i++) {
            iArr[i] = this.f7536h[i].m36497m();
        }
        return iArr;
    }

    /* renamed from: d */
    public int[] m36575d(int[] iArr) {
        if (iArr == null) {
            iArr = new int[this.f7544r];
        } else if (iArr.length < this.f7544r) {
            throw new IllegalArgumentException("Provided int[]'s size must be more than or equal to span count. Expected:" + this.f7544r + ", array size:" + iArr.length);
        }
        for (int i = 0; i < this.f7544r; i++) {
            iArr[i] = this.f7536h[i].m36495o();
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public int computeHorizontalScrollOffset(RecyclerView.C0956q qVar) {
        return m36604a(qVar);
    }

    /* renamed from: a */
    private int m36604a(RecyclerView.C0956q qVar) {
        if (getChildCount() == 0) {
            return 0;
        }
        return ScrollbarHelper.m36443a(qVar, this.f7537i, m36586b(!this.f7533E), m36579c(!this.f7533E), this, this.f7533E, this.f7540l);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public int computeVerticalScrollOffset(RecyclerView.C0956q qVar) {
        return m36604a(qVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public int computeHorizontalScrollExtent(RecyclerView.C0956q qVar) {
        return m36588b(qVar);
    }

    /* renamed from: b */
    private int m36588b(RecyclerView.C0956q qVar) {
        if (getChildCount() == 0) {
            return 0;
        }
        return ScrollbarHelper.m36444a(qVar, this.f7537i, m36586b(!this.f7533E), m36579c(!this.f7533E), this, this.f7533E);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public int computeVerticalScrollExtent(RecyclerView.C0956q qVar) {
        return m36588b(qVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public int computeHorizontalScrollRange(RecyclerView.C0956q qVar) {
        return m36581c(qVar);
    }

    /* renamed from: c */
    private int m36581c(RecyclerView.C0956q qVar) {
        if (getChildCount() == 0) {
            return 0;
        }
        return ScrollbarHelper.m36442b(qVar, this.f7537i, m36586b(!this.f7533E), m36579c(!this.f7533E), this, this.f7533E);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public int computeVerticalScrollRange(RecyclerView.C0956q qVar) {
        return m36581c(qVar);
    }

    /* renamed from: a */
    private void m36609a(View view, LayoutParams layoutParams, boolean z) {
        if (layoutParams.f7556c) {
            if (this.f7545s == 1) {
                m36611a(view, this.f7529A, getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom(), layoutParams.height, true), z);
            } else {
                m36611a(view, getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight(), layoutParams.width, true), this.f7529A, z);
            }
        } else if (this.f7545s == 1) {
            m36611a(view, getChildMeasureSpec(this.f7546t, getWidthMode(), 0, layoutParams.width, false), getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom(), layoutParams.height, true), z);
        } else {
            m36611a(view, getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight(), layoutParams.width, true), getChildMeasureSpec(this.f7546t, getHeightMode(), 0, layoutParams.height, false), z);
        }
    }

    /* renamed from: a */
    private void m36611a(View view, int i, int i2, boolean z) {
        boolean z2;
        calculateItemDecorationsForChild(view, this.f7530B);
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int a = m36615a(i, layoutParams.leftMargin + this.f7530B.left, layoutParams.rightMargin + this.f7530B.right);
        int a2 = m36615a(i2, layoutParams.topMargin + this.f7530B.top, layoutParams.bottomMargin + this.f7530B.bottom);
        if (z) {
            z2 = shouldReMeasureChild(view, a, a2, layoutParams);
        } else {
            z2 = shouldMeasureChild(view, a, a2, layoutParams);
        }
        if (z2) {
            view.measure(a, a2);
        }
    }

    /* renamed from: a */
    private int m36615a(int i, int i2, int i3) {
        if (i2 == 0 && i3 == 0) {
            return i;
        }
        int mode = View.MeasureSpec.getMode(i);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - i2) - i3), mode) : i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.f7552z = (SavedState) parcelable;
            if (this.f7541m != -1) {
                this.f7552z.m36528b();
                this.f7552z.m36529a();
            }
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public Parcelable onSaveInstanceState() {
        int i;
        SavedState savedState = this.f7552z;
        if (savedState != null) {
            return new SavedState(savedState);
        }
        SavedState savedState2 = new SavedState();
        savedState2.f7571h = this.f7539k;
        savedState2.f7572i = this.f7550x;
        savedState2.f7573j = this.f7551y;
        LazySpanLookup lazySpanLookup = this.f7543o;
        if (lazySpanLookup == null || lazySpanLookup.f7558a == null) {
            savedState2.f7568e = 0;
        } else {
            savedState2.f7569f = this.f7543o.f7558a;
            savedState2.f7568e = savedState2.f7569f.length;
            savedState2.f7570g = this.f7543o.f7559b;
        }
        if (getChildCount() > 0) {
            savedState2.f7564a = this.f7550x ? m36562k() : m36560l();
            savedState2.f7565b = m36568h();
            int i2 = this.f7544r;
            savedState2.f7566c = i2;
            savedState2.f7567d = new int[i2];
            for (int i3 = 0; i3 < this.f7544r; i3++) {
                if (this.f7550x) {
                    i = this.f7536h[i3].m36513b(Integer.MIN_VALUE);
                    if (i != Integer.MIN_VALUE) {
                        i -= this.f7537i.mo36007e();
                    }
                } else {
                    i = this.f7536h[i3].m36520a(Integer.MIN_VALUE);
                    if (i != Integer.MIN_VALUE) {
                        i -= this.f7537i.mo36009d();
                    }
                }
                savedState2.f7567d[i3] = i;
            }
        } else {
            savedState2.f7564a = -1;
            savedState2.f7565b = -1;
            savedState2.f7566c = 0;
        }
        return savedState2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            View b = m36586b(false);
            View c = m36579c(false);
            if (b != null && c != null) {
                int position = getPosition(b);
                int position2 = getPosition(c);
                if (position < position2) {
                    accessibilityEvent.setFromIndex(position);
                    accessibilityEvent.setToIndex(position2);
                    return;
                }
                accessibilityEvent.setFromIndex(position2);
                accessibilityEvent.setToIndex(position);
            }
        }
    }

    /* renamed from: h */
    int m36568h() {
        View c = this.f7540l ? m36579c(true) : m36586b(true);
        if (c == null) {
            return -1;
        }
        return getPosition(c);
    }

    /* renamed from: b */
    View m36586b(boolean z) {
        int d = this.f7537i.mo36009d();
        int e = this.f7537i.mo36007e();
        int childCount = getChildCount();
        View view = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int a = this.f7537i.mo36013a(childAt);
            if (this.f7537i.mo36011b(childAt) > d && a < e) {
                if (a >= d || !z) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    /* renamed from: c */
    View m36579c(boolean z) {
        int d = this.f7537i.mo36009d();
        int e = this.f7537i.mo36007e();
        View view = null;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            int a = this.f7537i.mo36013a(childAt);
            int b = this.f7537i.mo36011b(childAt);
            if (b > d && a < e) {
                if (b <= e || !z) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    /* renamed from: b */
    private void m36589b(RecyclerView.C0949l lVar, RecyclerView.C0956q qVar, boolean z) {
        int e;
        int j = m36563j(Integer.MIN_VALUE);
        if (j != Integer.MIN_VALUE && (e = this.f7537i.mo36007e() - j) > 0) {
            int i = e - (-m36614a(-e, lVar, qVar));
            if (z && i > 0) {
                this.f7537i.mo36014a(i);
            }
        }
    }

    /* renamed from: c */
    private void m36582c(RecyclerView.C0949l lVar, RecyclerView.C0956q qVar, boolean z) {
        int d;
        int i = m36565i(Integer.MAX_VALUE);
        if (i != Integer.MAX_VALUE && (d = i - this.f7537i.mo36009d()) > 0) {
            int a = d - m36614a(d, lVar, qVar);
            if (z && a > 0) {
                this.f7537i.mo36014a(-a);
            }
        }
    }

    /* renamed from: b */
    private void m36592b(int i, RecyclerView.C0956q qVar) {
        int i2;
        int i3;
        int e;
        LayoutState pVar = this.f7547u;
        boolean z = false;
        pVar.f8027g = 0;
        pVar.f8028h = i;
        if (!isSmoothScrolling() || (e = qVar.m36632e()) == -1) {
            i3 = 0;
            i2 = 0;
        } else {
            if (this.f7540l == (e < i)) {
                i3 = this.f7537i.mo36003g();
                i2 = 0;
            } else {
                i2 = this.f7537i.mo36003g();
                i3 = 0;
            }
        }
        if (getClipToPadding()) {
            this.f7547u.f8031k = this.f7537i.mo36009d() - i2;
            this.f7547u.f8032l = this.f7537i.mo36007e() + i3;
        } else {
            this.f7547u.f8032l = this.f7537i.mo36005f() + i3;
            this.f7547u.f8031k = -i2;
        }
        LayoutState pVar2 = this.f7547u;
        pVar2.f8033m = false;
        pVar2.f8026f = true;
        if (this.f7537i.mo36001i() == 0 && this.f7537i.mo36005f() == 0) {
            z = true;
        }
        pVar2.f8034n = z;
    }

    /* renamed from: e */
    private void m36573e(int i) {
        LayoutState pVar = this.f7547u;
        pVar.f8030j = i;
        int i2 = 1;
        if (this.f7540l != (i == -1)) {
            i2 = -1;
        }
        pVar.f8029i = i2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void offsetChildrenHorizontal(int i) {
        super.offsetChildrenHorizontal(i);
        for (int i2 = 0; i2 < this.f7544r; i2++) {
            this.f7536h[i2].m36506d(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void offsetChildrenVertical(int i) {
        super.offsetChildrenVertical(i);
        for (int i2 = 0; i2 < this.f7544r; i2++) {
            this.f7536h[i2].m36506d(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void onItemsRemoved(RecyclerView recyclerView, int i, int i2) {
        m36593b(i, i2, 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void onItemsAdded(RecyclerView recyclerView, int i, int i2) {
        m36593b(i, i2, 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void onItemsChanged(RecyclerView recyclerView) {
        this.f7543o.m36547a();
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void onItemsMoved(RecyclerView recyclerView, int i, int i2, int i3) {
        m36593b(i, i2, 8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void onItemsUpdated(RecyclerView recyclerView, int i, int i2, Object obj) {
        m36593b(i, i2, 4);
    }

    /* renamed from: b */
    private void m36593b(int i, int i2, int i3) {
        int i4;
        int i5;
        int k = this.f7540l ? m36562k() : m36560l();
        if (i3 != 8) {
            i4 = i + i2;
            i5 = i;
        } else if (i < i2) {
            i4 = i2 + 1;
            i5 = i;
        } else {
            i4 = i + 1;
            i5 = i2;
        }
        this.f7543o.m36541b(i5);
        if (i3 != 8) {
            switch (i3) {
                case 1:
                    this.f7543o.m36540b(i, i2);
                    break;
                case 2:
                    this.f7543o.m36545a(i, i2);
                    break;
            }
        } else {
            this.f7543o.m36545a(i, 1);
            this.f7543o.m36540b(i2, 1);
        }
        if (i4 > k) {
            if (i5 <= (this.f7540l ? m36560l() : m36562k())) {
                requestLayout();
            }
        }
    }

    /* renamed from: a */
    private int m36605a(RecyclerView.C0949l lVar, LayoutState pVar, RecyclerView.C0956q qVar) {
        int i;
        int i2;
        int i3;
        int i4;
        C0964b bVar;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z;
        int i9;
        int i10;
        C0964b bVar2;
        boolean z2 = false;
        this.f7548v.set(0, this.f7544r, true);
        if (this.f7547u.f8034n) {
            i = pVar.f8030j == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
        } else if (pVar.f8030j == 1) {
            i = pVar.f8032l + pVar.f8027g;
        } else {
            i = pVar.f8031k - pVar.f8027g;
        }
        m36594b(pVar.f8030j, i);
        if (this.f7540l) {
            i2 = this.f7537i.mo36007e();
        } else {
            i2 = this.f7537i.mo36009d();
        }
        boolean z3 = false;
        while (true) {
            if (pVar.m36103a(qVar)) {
                if (!this.f7547u.f8034n && this.f7548v.isEmpty()) {
                    i3 = 0;
                    break;
                }
                View a = pVar.m36104a(lVar);
                LayoutParams layoutParams = (LayoutParams) a.getLayoutParams();
                int h = layoutParams.m36728h();
                int c = this.f7543o.m36539c(h);
                boolean z4 = c == -1;
                if (z4) {
                    if (layoutParams.f7556c) {
                        C0964b[] bVarArr = this.f7536h;
                        char c2 = z2 ? 1 : 0;
                        char c3 = z2 ? 1 : 0;
                        bVar2 = bVarArr[c2];
                    } else {
                        bVar2 = m36599a(pVar);
                    }
                    this.f7543o.m36543a(h, bVar2);
                    bVar = bVar2;
                } else {
                    bVar = this.f7536h[c];
                }
                layoutParams.f7555b = bVar;
                if (pVar.f8030j == 1) {
                    addView(a);
                } else {
                    int i11 = z2 ? 1 : 0;
                    int i12 = z2 ? 1 : 0;
                    addView(a, i11);
                }
                m36609a(a, layoutParams, z2);
                if (pVar.f8030j == 1) {
                    if (layoutParams.f7556c) {
                        i10 = m36563j(i2);
                    } else {
                        i10 = bVar.m36513b(i2);
                    }
                    i5 = this.f7537i.mo36006e(a) + i10;
                    if (z4 && layoutParams.f7556c) {
                        LazySpanLookup.FullSpanItem f = m36571f(i10);
                        f.f7561b = -1;
                        f.f7560a = h;
                        this.f7543o.m36542a(f);
                    }
                    i6 = i10;
                } else {
                    if (layoutParams.f7556c) {
                        i9 = m36565i(i2);
                    } else {
                        i9 = bVar.m36520a(i2);
                    }
                    i6 = i9 - this.f7537i.mo36006e(a);
                    if (z4 && layoutParams.f7556c) {
                        LazySpanLookup.FullSpanItem g = m36569g(i9);
                        g.f7561b = 1;
                        g.f7560a = h;
                        this.f7543o.m36542a(g);
                    }
                    i5 = i9;
                }
                if (layoutParams.f7556c && pVar.f8029i == -1) {
                    if (z4) {
                        this.f7532D = true;
                    } else {
                        if (pVar.f8030j == 1) {
                            z = !m36566i();
                        } else {
                            z = !m36564j();
                        }
                        if (z) {
                            LazySpanLookup.FullSpanItem f2 = this.f7543o.m36534f(h);
                            if (f2 != null) {
                                f2.f7563d = true;
                            }
                            this.f7532D = true;
                        }
                    }
                }
                m36610a(a, layoutParams, pVar);
                if (!m36572f() || this.f7545s != 1) {
                    int d = layoutParams.f7556c ? this.f7538j.mo36009d() : (bVar.f7586f * this.f7546t) + this.f7538j.mo36009d();
                    i7 = this.f7538j.mo36006e(a) + d;
                    i8 = d;
                } else {
                    int e = layoutParams.f7556c ? this.f7538j.mo36007e() : this.f7538j.mo36007e() - (((this.f7544r - 1) - bVar.f7586f) * this.f7546t);
                    i8 = e - this.f7538j.mo36006e(a);
                    i7 = e;
                }
                if (this.f7545s == 1) {
                    layoutDecoratedWithMargins(a, i8, i6, i7, i5);
                } else {
                    layoutDecoratedWithMargins(a, i6, i8, i5, i7);
                }
                if (layoutParams.f7556c) {
                    m36594b(this.f7547u.f8030j, i);
                } else {
                    m36600a(bVar, this.f7547u.f8030j, i);
                }
                m36606a(lVar, this.f7547u);
                if (this.f7547u.f8033m && a.hasFocusable()) {
                    if (layoutParams.f7556c) {
                        this.f7548v.clear();
                    } else {
                        this.f7548v.set(bVar.f7586f, false);
                    }
                }
                z3 = true;
                z2 = false;
            } else {
                i3 = 0;
                break;
            }
        }
        if (!z3) {
            m36606a(lVar, this.f7547u);
        }
        if (this.f7547u.f8030j == -1) {
            i4 = this.f7537i.mo36009d() - m36565i(this.f7537i.mo36009d());
        } else {
            i4 = m36563j(this.f7537i.mo36007e()) - this.f7537i.mo36007e();
        }
        return i4 > 0 ? Math.min(pVar.f8027g, i4) : i3;
    }

    /* renamed from: f */
    private LazySpanLookup.FullSpanItem m36571f(int i) {
        LazySpanLookup.FullSpanItem fullSpanItem = new LazySpanLookup.FullSpanItem();
        fullSpanItem.f7562c = new int[this.f7544r];
        for (int i2 = 0; i2 < this.f7544r; i2++) {
            fullSpanItem.f7562c[i2] = i - this.f7536h[i2].m36513b(i);
        }
        return fullSpanItem;
    }

    /* renamed from: g */
    private LazySpanLookup.FullSpanItem m36569g(int i) {
        LazySpanLookup.FullSpanItem fullSpanItem = new LazySpanLookup.FullSpanItem();
        fullSpanItem.f7562c = new int[this.f7544r];
        for (int i2 = 0; i2 < this.f7544r; i2++) {
            fullSpanItem.f7562c[i2] = this.f7536h[i2].m36520a(i) - i;
        }
        return fullSpanItem;
    }

    /* renamed from: a */
    private void m36610a(View view, LayoutParams layoutParams, LayoutState pVar) {
        if (pVar.f8030j == 1) {
            if (layoutParams.f7556c) {
                m36612a(view);
            } else {
                layoutParams.f7555b.m36511b(view);
            }
        } else if (layoutParams.f7556c) {
            m36591b(view);
        } else {
            layoutParams.f7555b.m36516a(view);
        }
    }

    /* renamed from: a */
    private void m36606a(RecyclerView.C0949l lVar, LayoutState pVar) {
        int i;
        int i2;
        if (pVar.f8026f && !pVar.f8034n) {
            if (pVar.f8027g == 0) {
                if (pVar.f8030j == -1) {
                    m36590b(lVar, pVar.f8032l);
                } else {
                    m36608a(lVar, pVar.f8031k);
                }
            } else if (pVar.f8030j == -1) {
                int h = pVar.f8031k - m36567h(pVar.f8031k);
                if (h < 0) {
                    i2 = pVar.f8032l;
                } else {
                    i2 = pVar.f8032l - Math.min(h, pVar.f8027g);
                }
                m36590b(lVar, i2);
            } else {
                int k = m36561k(pVar.f8032l) - pVar.f8032l;
                if (k < 0) {
                    i = pVar.f8031k;
                } else {
                    i = Math.min(k, pVar.f8027g) + pVar.f8031k;
                }
                m36608a(lVar, i);
            }
        }
    }

    /* renamed from: a */
    private void m36612a(View view) {
        for (int i = this.f7544r - 1; i >= 0; i--) {
            this.f7536h[i].m36511b(view);
        }
    }

    /* renamed from: b */
    private void m36591b(View view) {
        for (int i = this.f7544r - 1; i >= 0; i--) {
            this.f7536h[i].m36516a(view);
        }
    }

    /* renamed from: b */
    private void m36594b(int i, int i2) {
        for (int i3 = 0; i3 < this.f7544r; i3++) {
            if (!this.f7536h[i3].f7582b.isEmpty()) {
                m36600a(this.f7536h[i3], i, i2);
            }
        }
    }

    /* renamed from: a */
    private void m36600a(C0964b bVar, int i, int i2) {
        int i3 = bVar.m36501i();
        if (i == -1) {
            if (bVar.m36514b() + i3 <= i2) {
                this.f7548v.set(bVar.f7586f, false);
            }
        } else if (bVar.m36507d() - i3 >= i2) {
            this.f7548v.set(bVar.f7586f, false);
        }
    }

    /* renamed from: h */
    private int m36567h(int i) {
        int a = this.f7536h[0].m36520a(i);
        for (int i2 = 1; i2 < this.f7544r; i2++) {
            int a2 = this.f7536h[i2].m36520a(i);
            if (a2 > a) {
                a = a2;
            }
        }
        return a;
    }

    /* renamed from: i */
    private int m36565i(int i) {
        int a = this.f7536h[0].m36520a(i);
        for (int i2 = 1; i2 < this.f7544r; i2++) {
            int a2 = this.f7536h[i2].m36520a(i);
            if (a2 < a) {
                a = a2;
            }
        }
        return a;
    }

    /* renamed from: i */
    boolean m36566i() {
        int b = this.f7536h[0].m36513b(Integer.MIN_VALUE);
        for (int i = 1; i < this.f7544r; i++) {
            if (this.f7536h[i].m36513b(Integer.MIN_VALUE) != b) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: j */
    boolean m36564j() {
        int a = this.f7536h[0].m36520a(Integer.MIN_VALUE);
        for (int i = 1; i < this.f7544r; i++) {
            if (this.f7536h[i].m36520a(Integer.MIN_VALUE) != a) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: j */
    private int m36563j(int i) {
        int b = this.f7536h[0].m36513b(i);
        for (int i2 = 1; i2 < this.f7544r; i2++) {
            int b2 = this.f7536h[i2].m36513b(i);
            if (b2 > b) {
                b = b2;
            }
        }
        return b;
    }

    /* renamed from: k */
    private int m36561k(int i) {
        int b = this.f7536h[0].m36513b(i);
        for (int i2 = 1; i2 < this.f7544r; i2++) {
            int b2 = this.f7536h[i2].m36513b(i);
            if (b2 < b) {
                b = b2;
            }
        }
        return b;
    }

    /* renamed from: a */
    private void m36608a(RecyclerView.C0949l lVar, int i) {
        while (getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (this.f7537i.mo36011b(childAt) <= i && this.f7537i.mo36010c(childAt) <= i) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.f7556c) {
                    for (int i2 = 0; i2 < this.f7544r; i2++) {
                        if (this.f7536h[i2].f7582b.size() == 1) {
                            return;
                        }
                    }
                    for (int i3 = 0; i3 < this.f7544r; i3++) {
                        this.f7536h[i3].m36502h();
                    }
                } else if (layoutParams.f7555b.f7582b.size() != 1) {
                    layoutParams.f7555b.m36502h();
                } else {
                    return;
                }
                removeAndRecycleView(childAt, lVar);
            } else {
                return;
            }
        }
    }

    /* renamed from: b */
    private void m36590b(RecyclerView.C0949l lVar, int i) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (this.f7537i.mo36013a(childAt) >= i && this.f7537i.mo36008d(childAt) >= i) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.f7556c) {
                    for (int i2 = 0; i2 < this.f7544r; i2++) {
                        if (this.f7536h[i2].f7582b.size() == 1) {
                            return;
                        }
                    }
                    for (int i3 = 0; i3 < this.f7544r; i3++) {
                        this.f7536h[i3].m36503g();
                    }
                } else if (layoutParams.f7555b.f7582b.size() != 1) {
                    layoutParams.f7555b.m36503g();
                } else {
                    return;
                }
                removeAndRecycleView(childAt, lVar);
            } else {
                return;
            }
        }
    }

    /* renamed from: l */
    private boolean m36559l(int i) {
        if (this.f7545s == 0) {
            return (i == -1) != this.f7540l;
        }
        return ((i == -1) == this.f7540l) == m36572f();
    }

    /* renamed from: a */
    private C0964b m36599a(LayoutState pVar) {
        int i;
        int i2;
        int i3 = -1;
        if (m36559l(pVar.f8030j)) {
            i2 = this.f7544r - 1;
            i = -1;
        } else {
            i2 = 0;
            i3 = this.f7544r;
            i = 1;
        }
        C0964b bVar = null;
        if (pVar.f8030j == 1) {
            int i4 = Integer.MAX_VALUE;
            int d = this.f7537i.mo36009d();
            while (i2 != i3) {
                C0964b bVar2 = this.f7536h[i2];
                int b = bVar2.m36513b(d);
                if (b < i4) {
                    bVar = bVar2;
                    i4 = b;
                }
                i2 += i;
            }
            return bVar;
        }
        int i5 = Integer.MIN_VALUE;
        int e = this.f7537i.mo36007e();
        while (i2 != i3) {
            C0964b bVar3 = this.f7536h[i2];
            int a = bVar3.m36520a(e);
            if (a > i5) {
                bVar = bVar3;
                i5 = a;
            }
            i2 += i;
        }
        return bVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public boolean canScrollVertically() {
        return this.f7545s == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public boolean canScrollHorizontally() {
        return this.f7545s == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public int scrollHorizontallyBy(int i, RecyclerView.C0949l lVar, RecyclerView.C0956q qVar) {
        return m36614a(i, lVar, qVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public int scrollVerticallyBy(int i, RecyclerView.C0949l lVar, RecyclerView.C0956q qVar) {
        return m36614a(i, lVar, qVar);
    }

    /* renamed from: m */
    private int m36557m(int i) {
        if (getChildCount() == 0) {
            return this.f7540l ? 1 : -1;
        }
        return (i < m36560l()) != this.f7540l ? -1 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0953p.AbstractC0955b
    public PointF computeScrollVectorForPosition(int i) {
        int m = m36557m(i);
        PointF pointF = new PointF();
        if (m == 0) {
            return null;
        }
        if (this.f7545s == 0) {
            pointF.x = m;
            pointF.y = 0.0f;
        } else {
            pointF.x = 0.0f;
            pointF.y = m;
        }
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.C0956q qVar, int i) {
        LinearSmoothScroller qVar2 = new LinearSmoothScroller(recyclerView.getContext());
        qVar2.setTargetPosition(i);
        startSmoothScroll(qVar2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void scrollToPosition(int i) {
        SavedState savedState = this.f7552z;
        if (!(savedState == null || savedState.f7564a == i)) {
            this.f7552z.m36528b();
        }
        this.f7541m = i;
        this.f7542n = Integer.MIN_VALUE;
        requestLayout();
    }

    /* renamed from: a */
    public void m36616a(int i, int i2) {
        SavedState savedState = this.f7552z;
        if (savedState != null) {
            savedState.m36528b();
        }
        this.f7541m = i;
        this.f7542n = i2;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void collectAdjacentPrefetchPositions(int i, int i2, RecyclerView.C0956q qVar, RecyclerView.AbstractC0938f.AbstractC0941a aVar) {
        int i3;
        if (this.f7545s != 0) {
            i = i2;
        }
        if (!(getChildCount() == 0 || i == 0)) {
            m36613a(i, qVar);
            int[] iArr = this.f7534F;
            if (iArr == null || iArr.length < this.f7544r) {
                this.f7534F = new int[this.f7544r];
            }
            int i4 = 0;
            for (int i5 = 0; i5 < this.f7544r; i5++) {
                if (this.f7547u.f8029i == -1) {
                    i3 = this.f7547u.f8031k - this.f7536h[i5].m36520a(this.f7547u.f8031k);
                } else {
                    i3 = this.f7536h[i5].m36513b(this.f7547u.f8032l) - this.f7547u.f8032l;
                }
                if (i3 >= 0) {
                    this.f7534F[i4] = i3;
                    i4++;
                }
            }
            Arrays.sort(this.f7534F, 0, i4);
            for (int i6 = 0; i6 < i4 && this.f7547u.m36103a(qVar); i6++) {
                aVar.mo36168b(this.f7547u.f8028h, this.f7534F[i6]);
                this.f7547u.f8028h += this.f7547u.f8029i;
            }
        }
    }

    /* renamed from: a */
    void m36613a(int i, RecyclerView.C0956q qVar) {
        int i2;
        int i3;
        if (i > 0) {
            i3 = m36562k();
            i2 = 1;
        } else {
            i3 = m36560l();
            i2 = -1;
        }
        this.f7547u.f8026f = true;
        m36592b(i3, qVar);
        m36573e(i2);
        LayoutState pVar = this.f7547u;
        pVar.f8028h = i3 + pVar.f8029i;
        this.f7547u.f8027g = Math.abs(i);
    }

    /* renamed from: a */
    int m36614a(int i, RecyclerView.C0949l lVar, RecyclerView.C0956q qVar) {
        if (getChildCount() == 0 || i == 0) {
            return 0;
        }
        m36613a(i, qVar);
        int a = m36605a(lVar, this.f7547u, qVar);
        if (this.f7547u.f8027g >= a) {
            i = i < 0 ? -a : a;
        }
        this.f7537i.mo36014a(-i);
        this.f7550x = this.f7540l;
        LayoutState pVar = this.f7547u;
        pVar.f8027g = 0;
        m36606a(lVar, pVar);
        return i;
    }

    /* renamed from: k */
    int m36562k() {
        int childCount = getChildCount();
        if (childCount == 0) {
            return 0;
        }
        return getPosition(getChildAt(childCount - 1));
    }

    /* renamed from: l */
    int m36560l() {
        if (getChildCount() == 0) {
            return 0;
        }
        return getPosition(getChildAt(0));
    }

    /* renamed from: n */
    private int m36555n(int i) {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            int position = getPosition(getChildAt(i2));
            if (position >= 0 && position < i) {
                return position;
            }
        }
        return 0;
    }

    /* renamed from: o */
    private int m36553o(int i) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            int position = getPosition(getChildAt(childCount));
            if (position >= 0 && position < i) {
                return position;
            }
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        if (this.f7545s == 0) {
            return new LayoutParams(-2, -1);
        }
        return new LayoutParams(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public RecyclerView.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public RecyclerView.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new LayoutParams(layoutParams);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public boolean checkLayoutParams(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    /* renamed from: m */
    public int m36558m() {
        return this.f7545s;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    @Nullable
    public View onFocusSearchFailed(View view, int i, RecyclerView.C0949l lVar, RecyclerView.C0956q qVar) {
        View findContainingItemView;
        int i2;
        int i3;
        int i4;
        int i5;
        View a;
        if (getChildCount() == 0 || (findContainingItemView = findContainingItemView(view)) == null) {
            return null;
        }
        m36554o();
        int p = m36551p(i);
        if (p == Integer.MIN_VALUE) {
            return null;
        }
        LayoutParams layoutParams = (LayoutParams) findContainingItemView.getLayoutParams();
        boolean z = layoutParams.f7556c;
        C0964b bVar = layoutParams.f7555b;
        if (p == 1) {
            i2 = m36562k();
        } else {
            i2 = m36560l();
        }
        m36592b(i2, qVar);
        m36573e(p);
        LayoutState pVar = this.f7547u;
        pVar.f8028h = pVar.f8029i + i2;
        this.f7547u.f8027g = (int) (this.f7537i.mo36003g() * f7528q);
        LayoutState pVar2 = this.f7547u;
        pVar2.f8033m = true;
        pVar2.f8026f = false;
        m36605a(lVar, pVar2, qVar);
        this.f7550x = this.f7540l;
        if (!(z || (a = bVar.m36519a(i2, p)) == null || a == findContainingItemView)) {
            return a;
        }
        if (m36559l(p)) {
            for (int i6 = this.f7544r - 1; i6 >= 0; i6--) {
                View a2 = this.f7536h[i6].m36519a(i2, p);
                if (!(a2 == null || a2 == findContainingItemView)) {
                    return a2;
                }
            }
        } else {
            for (int i7 = 0; i7 < this.f7544r; i7++) {
                View a3 = this.f7536h[i7].m36519a(i2, p);
                if (!(a3 == null || a3 == findContainingItemView)) {
                    return a3;
                }
            }
        }
        boolean z2 = (this.f7539k ^ true) == (p == -1);
        if (!z) {
            if (z2) {
                i5 = bVar.m36499k();
            } else {
                i5 = bVar.m36496n();
            }
            View findViewByPosition = findViewByPosition(i5);
            if (!(findViewByPosition == null || findViewByPosition == findContainingItemView)) {
                return findViewByPosition;
            }
        }
        if (m36559l(p)) {
            for (int i8 = this.f7544r - 1; i8 >= 0; i8--) {
                if (i8 != bVar.f7586f) {
                    if (z2) {
                        i4 = this.f7536h[i8].m36499k();
                    } else {
                        i4 = this.f7536h[i8].m36496n();
                    }
                    View findViewByPosition2 = findViewByPosition(i4);
                    if (!(findViewByPosition2 == null || findViewByPosition2 == findContainingItemView)) {
                        return findViewByPosition2;
                    }
                }
            }
        } else {
            for (int i9 = 0; i9 < this.f7544r; i9++) {
                if (z2) {
                    i3 = this.f7536h[i9].m36499k();
                } else {
                    i3 = this.f7536h[i9].m36496n();
                }
                View findViewByPosition3 = findViewByPosition(i3);
                if (!(findViewByPosition3 == null || findViewByPosition3 == findContainingItemView)) {
                    return findViewByPosition3;
                }
            }
        }
        return null;
    }

    /* renamed from: p */
    private int m36551p(int i) {
        if (i == 17) {
            return this.f7545s == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i == 33) {
            return this.f7545s == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i == 66) {
            return this.f7545s == 0 ? 1 : Integer.MIN_VALUE;
        }
        if (i == 130) {
            return this.f7545s == 1 ? 1 : Integer.MIN_VALUE;
        }
        switch (i) {
            case 1:
                return (this.f7545s != 1 && m36572f()) ? 1 : -1;
            case 2:
                return (this.f7545s != 1 && m36572f()) ? -1 : 1;
            default:
                return Integer.MIN_VALUE;
        }
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends RecyclerView.LayoutParams {

        /* renamed from: a */
        public static final int f7554a = -1;

        /* renamed from: b */
        C0964b f7555b;

        /* renamed from: c */
        boolean f7556c;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public LayoutParams(RecyclerView.LayoutParams layoutParams) {
            super(layoutParams);
        }

        /* renamed from: a */
        public void m36549a(boolean z) {
            this.f7556c = z;
        }

        /* renamed from: a */
        public boolean m36550a() {
            return this.f7556c;
        }

        /* renamed from: b */
        public final int m36548b() {
            C0964b bVar = this.f7555b;
            if (bVar == null) {
                return -1;
            }
            return bVar.f7586f;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$b */
    /* loaded from: classes.dex */
    public class C0964b {

        /* renamed from: a */
        static final int f7581a = Integer.MIN_VALUE;

        /* renamed from: b */
        ArrayList<View> f7582b = new ArrayList<>();

        /* renamed from: c */
        int f7583c = Integer.MIN_VALUE;

        /* renamed from: d */
        int f7584d = Integer.MIN_VALUE;

        /* renamed from: e */
        int f7585e = 0;

        /* renamed from: f */
        final int f7586f;

        C0964b(int i) {
            this.f7586f = i;
        }

        /* renamed from: a */
        int m36520a(int i) {
            int i2 = this.f7583c;
            if (i2 != Integer.MIN_VALUE) {
                return i2;
            }
            if (this.f7582b.size() == 0) {
                return i;
            }
            m36521a();
            return this.f7583c;
        }

        /* renamed from: a */
        void m36521a() {
            LazySpanLookup.FullSpanItem f;
            View view = this.f7582b.get(0);
            LayoutParams c = m36508c(view);
            this.f7583c = StaggeredGridLayoutManager.this.f7537i.mo36013a(view);
            if (c.f7556c && (f = StaggeredGridLayoutManager.this.f7543o.m36534f(c.m36728h())) != null && f.f7561b == -1) {
                this.f7583c -= f.m36532a(this.f7586f);
            }
        }

        /* renamed from: b */
        int m36514b() {
            int i = this.f7583c;
            if (i != Integer.MIN_VALUE) {
                return i;
            }
            m36521a();
            return this.f7583c;
        }

        /* renamed from: b */
        int m36513b(int i) {
            int i2 = this.f7584d;
            if (i2 != Integer.MIN_VALUE) {
                return i2;
            }
            if (this.f7582b.size() == 0) {
                return i;
            }
            m36510c();
            return this.f7584d;
        }

        /* renamed from: c */
        void m36510c() {
            LazySpanLookup.FullSpanItem f;
            ArrayList<View> arrayList = this.f7582b;
            View view = arrayList.get(arrayList.size() - 1);
            LayoutParams c = m36508c(view);
            this.f7584d = StaggeredGridLayoutManager.this.f7537i.mo36011b(view);
            if (c.f7556c && (f = StaggeredGridLayoutManager.this.f7543o.m36534f(c.m36728h())) != null && f.f7561b == 1) {
                this.f7584d += f.m36532a(this.f7586f);
            }
        }

        /* renamed from: d */
        int m36507d() {
            int i = this.f7584d;
            if (i != Integer.MIN_VALUE) {
                return i;
            }
            m36510c();
            return this.f7584d;
        }

        /* renamed from: a */
        void m36516a(View view) {
            LayoutParams c = m36508c(view);
            c.f7555b = this;
            this.f7582b.add(0, view);
            this.f7583c = Integer.MIN_VALUE;
            if (this.f7582b.size() == 1) {
                this.f7584d = Integer.MIN_VALUE;
            }
            if (c.m36731e() || c.m36730f()) {
                this.f7585e += StaggeredGridLayoutManager.this.f7537i.mo36006e(view);
            }
        }

        /* renamed from: b */
        void m36511b(View view) {
            LayoutParams c = m36508c(view);
            c.f7555b = this;
            this.f7582b.add(view);
            this.f7584d = Integer.MIN_VALUE;
            if (this.f7582b.size() == 1) {
                this.f7583c = Integer.MIN_VALUE;
            }
            if (c.m36731e() || c.m36730f()) {
                this.f7585e += StaggeredGridLayoutManager.this.f7537i.mo36006e(view);
            }
        }

        /* renamed from: a */
        void m36515a(boolean z, int i) {
            int i2;
            if (z) {
                i2 = m36513b(Integer.MIN_VALUE);
            } else {
                i2 = m36520a(Integer.MIN_VALUE);
            }
            m36505e();
            if (i2 != Integer.MIN_VALUE) {
                if (z && i2 < StaggeredGridLayoutManager.this.f7537i.mo36007e()) {
                    return;
                }
                if (z || i2 <= StaggeredGridLayoutManager.this.f7537i.mo36009d()) {
                    if (i != Integer.MIN_VALUE) {
                        i2 += i;
                    }
                    this.f7584d = i2;
                    this.f7583c = i2;
                }
            }
        }

        /* renamed from: e */
        void m36505e() {
            this.f7582b.clear();
            m36504f();
            this.f7585e = 0;
        }

        /* renamed from: f */
        void m36504f() {
            this.f7583c = Integer.MIN_VALUE;
            this.f7584d = Integer.MIN_VALUE;
        }

        /* renamed from: c */
        void m36509c(int i) {
            this.f7583c = i;
            this.f7584d = i;
        }

        /* renamed from: g */
        void m36503g() {
            int size = this.f7582b.size();
            View remove = this.f7582b.remove(size - 1);
            LayoutParams c = m36508c(remove);
            c.f7555b = null;
            if (c.m36731e() || c.m36730f()) {
                this.f7585e -= StaggeredGridLayoutManager.this.f7537i.mo36006e(remove);
            }
            if (size == 1) {
                this.f7583c = Integer.MIN_VALUE;
            }
            this.f7584d = Integer.MIN_VALUE;
        }

        /* renamed from: h */
        void m36502h() {
            View remove = this.f7582b.remove(0);
            LayoutParams c = m36508c(remove);
            c.f7555b = null;
            if (this.f7582b.size() == 0) {
                this.f7584d = Integer.MIN_VALUE;
            }
            if (c.m36731e() || c.m36730f()) {
                this.f7585e -= StaggeredGridLayoutManager.this.f7537i.mo36006e(remove);
            }
            this.f7583c = Integer.MIN_VALUE;
        }

        /* renamed from: i */
        public int m36501i() {
            return this.f7585e;
        }

        /* renamed from: c */
        LayoutParams m36508c(View view) {
            return (LayoutParams) view.getLayoutParams();
        }

        /* renamed from: d */
        void m36506d(int i) {
            int i2 = this.f7583c;
            if (i2 != Integer.MIN_VALUE) {
                this.f7583c = i2 + i;
            }
            int i3 = this.f7584d;
            if (i3 != Integer.MIN_VALUE) {
                this.f7584d = i3 + i;
            }
        }

        /* renamed from: j */
        public int m36500j() {
            if (StaggeredGridLayoutManager.this.f7539k) {
                return m36518a(this.f7582b.size() - 1, -1, false);
            }
            return m36518a(0, this.f7582b.size(), false);
        }

        /* renamed from: k */
        public int m36499k() {
            if (StaggeredGridLayoutManager.this.f7539k) {
                return m36512b(this.f7582b.size() - 1, -1, true);
            }
            return m36512b(0, this.f7582b.size(), true);
        }

        /* renamed from: l */
        public int m36498l() {
            if (StaggeredGridLayoutManager.this.f7539k) {
                return m36518a(this.f7582b.size() - 1, -1, true);
            }
            return m36518a(0, this.f7582b.size(), true);
        }

        /* renamed from: m */
        public int m36497m() {
            if (StaggeredGridLayoutManager.this.f7539k) {
                return m36518a(0, this.f7582b.size(), false);
            }
            return m36518a(this.f7582b.size() - 1, -1, false);
        }

        /* renamed from: n */
        public int m36496n() {
            if (StaggeredGridLayoutManager.this.f7539k) {
                return m36512b(0, this.f7582b.size(), true);
            }
            return m36512b(this.f7582b.size() - 1, -1, true);
        }

        /* renamed from: o */
        public int m36495o() {
            if (StaggeredGridLayoutManager.this.f7539k) {
                return m36518a(0, this.f7582b.size(), true);
            }
            return m36518a(this.f7582b.size() - 1, -1, true);
        }

        /* renamed from: a */
        int m36517a(int i, int i2, boolean z, boolean z2, boolean z3) {
            int d = StaggeredGridLayoutManager.this.f7537i.mo36009d();
            int e = StaggeredGridLayoutManager.this.f7537i.mo36007e();
            int i3 = i2 > i ? 1 : -1;
            while (i != i2) {
                View view = this.f7582b.get(i);
                int a = StaggeredGridLayoutManager.this.f7537i.mo36013a(view);
                int b = StaggeredGridLayoutManager.this.f7537i.mo36011b(view);
                boolean z4 = false;
                boolean z5 = z3 ? a <= e : a < e;
                if (z3) {
                    if (b >= d) {
                        z4 = true;
                    }
                } else if (b > d) {
                    z4 = true;
                }
                if (z5 && z4) {
                    if (!z || !z2) {
                        if (z2) {
                            return StaggeredGridLayoutManager.this.getPosition(view);
                        }
                        if (a < d || b > e) {
                            return StaggeredGridLayoutManager.this.getPosition(view);
                        }
                    } else if (a >= d && b <= e) {
                        return StaggeredGridLayoutManager.this.getPosition(view);
                    }
                }
                i += i3;
            }
            return -1;
        }

        /* renamed from: a */
        int m36518a(int i, int i2, boolean z) {
            return m36517a(i, i2, z, true, false);
        }

        /* renamed from: b */
        int m36512b(int i, int i2, boolean z) {
            return m36517a(i, i2, false, false, z);
        }

        /* renamed from: a */
        public View m36519a(int i, int i2) {
            View view = null;
            if (i2 != -1) {
                int size = this.f7582b.size() - 1;
                while (size >= 0) {
                    View view2 = this.f7582b.get(size);
                    if ((StaggeredGridLayoutManager.this.f7539k && StaggeredGridLayoutManager.this.getPosition(view2) >= i) || ((!StaggeredGridLayoutManager.this.f7539k && StaggeredGridLayoutManager.this.getPosition(view2) <= i) || !view2.hasFocusable())) {
                        break;
                    }
                    size--;
                    view = view2;
                }
            } else {
                int size2 = this.f7582b.size();
                int i3 = 0;
                while (i3 < size2) {
                    View view3 = this.f7582b.get(i3);
                    if ((StaggeredGridLayoutManager.this.f7539k && StaggeredGridLayoutManager.this.getPosition(view3) <= i) || ((!StaggeredGridLayoutManager.this.f7539k && StaggeredGridLayoutManager.this.getPosition(view3) >= i) || !view3.hasFocusable())) {
                        break;
                    }
                    i3++;
                    view = view3;
                }
            }
            return view;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class LazySpanLookup {

        /* renamed from: c */
        private static final int f7557c = 10;

        /* renamed from: a */
        int[] f7558a;

        /* renamed from: b */
        List<FullSpanItem> f7559b;

        LazySpanLookup() {
        }

        /* renamed from: a */
        int m36546a(int i) {
            List<FullSpanItem> list = this.f7559b;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    if (this.f7559b.get(size).f7560a >= i) {
                        this.f7559b.remove(size);
                    }
                }
            }
            return m36541b(i);
        }

        /* renamed from: b */
        int m36541b(int i) {
            int[] iArr = this.f7558a;
            if (iArr == null || i >= iArr.length) {
                return -1;
            }
            int g = m36533g(i);
            if (g == -1) {
                int[] iArr2 = this.f7558a;
                Arrays.fill(iArr2, i, iArr2.length, -1);
                return this.f7558a.length;
            }
            int i2 = g + 1;
            Arrays.fill(this.f7558a, i, i2, -1);
            return i2;
        }

        /* renamed from: c */
        int m36539c(int i) {
            int[] iArr = this.f7558a;
            if (iArr == null || i >= iArr.length) {
                return -1;
            }
            return iArr[i];
        }

        /* renamed from: a */
        void m36543a(int i, C0964b bVar) {
            m36535e(i);
            this.f7558a[i] = bVar.f7586f;
        }

        /* renamed from: d */
        int m36537d(int i) {
            int length = this.f7558a.length;
            while (length <= i) {
                length *= 2;
            }
            return length;
        }

        /* renamed from: e */
        void m36535e(int i) {
            int[] iArr = this.f7558a;
            if (iArr == null) {
                this.f7558a = new int[Math.max(i, 10) + 1];
                Arrays.fill(this.f7558a, -1);
            } else if (i >= iArr.length) {
                this.f7558a = new int[m36537d(i)];
                System.arraycopy(iArr, 0, this.f7558a, 0, iArr.length);
                int[] iArr2 = this.f7558a;
                Arrays.fill(iArr2, iArr.length, iArr2.length, -1);
            }
        }

        /* renamed from: a */
        void m36547a() {
            int[] iArr = this.f7558a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f7559b = null;
        }

        /* renamed from: a */
        void m36545a(int i, int i2) {
            int[] iArr = this.f7558a;
            if (iArr != null && i < iArr.length) {
                int i3 = i + i2;
                m36535e(i3);
                int[] iArr2 = this.f7558a;
                System.arraycopy(iArr2, i3, iArr2, i, (iArr2.length - i) - i2);
                int[] iArr3 = this.f7558a;
                Arrays.fill(iArr3, iArr3.length - i2, iArr3.length, -1);
                m36538c(i, i2);
            }
        }

        /* renamed from: c */
        private void m36538c(int i, int i2) {
            List<FullSpanItem> list = this.f7559b;
            if (list != null) {
                int i3 = i + i2;
                for (int size = list.size() - 1; size >= 0; size--) {
                    FullSpanItem fullSpanItem = this.f7559b.get(size);
                    if (fullSpanItem.f7560a >= i) {
                        if (fullSpanItem.f7560a < i3) {
                            this.f7559b.remove(size);
                        } else {
                            fullSpanItem.f7560a -= i2;
                        }
                    }
                }
            }
        }

        /* renamed from: b */
        void m36540b(int i, int i2) {
            int[] iArr = this.f7558a;
            if (iArr != null && i < iArr.length) {
                int i3 = i + i2;
                m36535e(i3);
                int[] iArr2 = this.f7558a;
                System.arraycopy(iArr2, i, iArr2, i3, (iArr2.length - i) - i2);
                Arrays.fill(this.f7558a, i, i3, -1);
                m36536d(i, i2);
            }
        }

        /* renamed from: d */
        private void m36536d(int i, int i2) {
            List<FullSpanItem> list = this.f7559b;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    FullSpanItem fullSpanItem = this.f7559b.get(size);
                    if (fullSpanItem.f7560a >= i) {
                        fullSpanItem.f7560a += i2;
                    }
                }
            }
        }

        /* renamed from: g */
        private int m36533g(int i) {
            if (this.f7559b == null) {
                return -1;
            }
            FullSpanItem f = m36534f(i);
            if (f != null) {
                this.f7559b.remove(f);
            }
            int size = this.f7559b.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    i2 = -1;
                    break;
                } else if (this.f7559b.get(i2).f7560a >= i) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 == -1) {
                return -1;
            }
            this.f7559b.remove(i2);
            return this.f7559b.get(i2).f7560a;
        }

        /* renamed from: a */
        public void m36542a(FullSpanItem fullSpanItem) {
            if (this.f7559b == null) {
                this.f7559b = new ArrayList();
            }
            int size = this.f7559b.size();
            for (int i = 0; i < size; i++) {
                FullSpanItem fullSpanItem2 = this.f7559b.get(i);
                if (fullSpanItem2.f7560a == fullSpanItem.f7560a) {
                    this.f7559b.remove(i);
                }
                if (fullSpanItem2.f7560a >= fullSpanItem.f7560a) {
                    this.f7559b.add(i, fullSpanItem);
                    return;
                }
            }
            this.f7559b.add(fullSpanItem);
        }

        /* renamed from: f */
        public FullSpanItem m36534f(int i) {
            List<FullSpanItem> list = this.f7559b;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = this.f7559b.get(size);
                if (fullSpanItem.f7560a == i) {
                    return fullSpanItem;
                }
            }
            return null;
        }

        /* renamed from: a */
        public FullSpanItem m36544a(int i, int i2, int i3, boolean z) {
            List<FullSpanItem> list = this.f7559b;
            if (list == null) {
                return null;
            }
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                FullSpanItem fullSpanItem = this.f7559b.get(i4);
                if (fullSpanItem.f7560a >= i2) {
                    return null;
                }
                if (fullSpanItem.f7560a >= i && (i3 == 0 || fullSpanItem.f7561b == i3 || (z && fullSpanItem.f7563d))) {
                    return fullSpanItem;
                }
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @SuppressLint({"BanParcelableUsage"})
        /* loaded from: classes.dex */
        public static class FullSpanItem implements Parcelable {
            public static final Parcelable.Creator<FullSpanItem> CREATOR = new Parcelable.Creator<FullSpanItem>() { // from class: androidx.recyclerview.widget.StaggeredGridLayoutManager.LazySpanLookup.FullSpanItem.1
                /* renamed from: a */
                public FullSpanItem createFromParcel(Parcel parcel) {
                    return new FullSpanItem(parcel);
                }

                /* renamed from: a */
                public FullSpanItem[] newArray(int i) {
                    return new FullSpanItem[i];
                }
            };

            /* renamed from: a */
            int f7560a;

            /* renamed from: b */
            int f7561b;

            /* renamed from: c */
            int[] f7562c;

            /* renamed from: d */
            boolean f7563d;

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            FullSpanItem(Parcel parcel) {
                this.f7560a = parcel.readInt();
                this.f7561b = parcel.readInt();
                this.f7563d = parcel.readInt() != 1 ? false : true;
                int readInt = parcel.readInt();
                if (readInt > 0) {
                    this.f7562c = new int[readInt];
                    parcel.readIntArray(this.f7562c);
                }
            }

            FullSpanItem() {
            }

            /* renamed from: a */
            int m36532a(int i) {
                int[] iArr = this.f7562c;
                if (iArr == null) {
                    return 0;
                }
                return iArr[i];
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                parcel.writeInt(this.f7560a);
                parcel.writeInt(this.f7561b);
                parcel.writeInt(this.f7563d ? 1 : 0);
                int[] iArr = this.f7562c;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                    return;
                }
                parcel.writeInt(iArr.length);
                parcel.writeIntArray(this.f7562c);
            }

            public String toString() {
                return "FullSpanItem{mPosition=" + this.f7560a + ", mGapDir=" + this.f7561b + ", mHasUnwantedGapAfter=" + this.f7563d + ", mGapPerSpan=" + Arrays.toString(this.f7562c) + '}';
            }
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* loaded from: classes.dex */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: androidx.recyclerview.widget.StaggeredGridLayoutManager.SavedState.1
            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            /* renamed from: a */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };

        /* renamed from: a */
        int f7564a;

        /* renamed from: b */
        int f7565b;

        /* renamed from: c */
        int f7566c;

        /* renamed from: d */
        int[] f7567d;

        /* renamed from: e */
        int f7568e;

        /* renamed from: f */
        int[] f7569f;

        /* renamed from: g */
        List<LazySpanLookup.FullSpanItem> f7570g;

        /* renamed from: h */
        boolean f7571h;

        /* renamed from: i */
        boolean f7572i;

        /* renamed from: j */
        boolean f7573j;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public SavedState() {
        }

        SavedState(Parcel parcel) {
            this.f7564a = parcel.readInt();
            this.f7565b = parcel.readInt();
            this.f7566c = parcel.readInt();
            int i = this.f7566c;
            if (i > 0) {
                this.f7567d = new int[i];
                parcel.readIntArray(this.f7567d);
            }
            this.f7568e = parcel.readInt();
            int i2 = this.f7568e;
            if (i2 > 0) {
                this.f7569f = new int[i2];
                parcel.readIntArray(this.f7569f);
            }
            boolean z = false;
            this.f7571h = parcel.readInt() == 1;
            this.f7572i = parcel.readInt() == 1;
            this.f7573j = parcel.readInt() == 1 ? true : z;
            this.f7570g = parcel.readArrayList(LazySpanLookup.FullSpanItem.class.getClassLoader());
        }

        public SavedState(SavedState savedState) {
            this.f7566c = savedState.f7566c;
            this.f7564a = savedState.f7564a;
            this.f7565b = savedState.f7565b;
            this.f7567d = savedState.f7567d;
            this.f7568e = savedState.f7568e;
            this.f7569f = savedState.f7569f;
            this.f7571h = savedState.f7571h;
            this.f7572i = savedState.f7572i;
            this.f7573j = savedState.f7573j;
            this.f7570g = savedState.f7570g;
        }

        /* renamed from: a */
        void m36529a() {
            this.f7567d = null;
            this.f7566c = 0;
            this.f7568e = 0;
            this.f7569f = null;
            this.f7570g = null;
        }

        /* renamed from: b */
        void m36528b() {
            this.f7567d = null;
            this.f7566c = 0;
            this.f7564a = -1;
            this.f7565b = -1;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f7564a);
            parcel.writeInt(this.f7565b);
            parcel.writeInt(this.f7566c);
            if (this.f7566c > 0) {
                parcel.writeIntArray(this.f7567d);
            }
            parcel.writeInt(this.f7568e);
            if (this.f7568e > 0) {
                parcel.writeIntArray(this.f7569f);
            }
            parcel.writeInt(this.f7571h ? 1 : 0);
            parcel.writeInt(this.f7572i ? 1 : 0);
            parcel.writeInt(this.f7573j ? 1 : 0);
            parcel.writeList(this.f7570g);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$a */
    /* loaded from: classes.dex */
    public class C0963a {

        /* renamed from: a */
        int f7574a;

        /* renamed from: b */
        int f7575b;

        /* renamed from: c */
        boolean f7576c;

        /* renamed from: d */
        boolean f7577d;

        /* renamed from: e */
        boolean f7578e;

        /* renamed from: f */
        int[] f7579f;

        C0963a() {
            m36525a();
        }

        /* renamed from: a */
        void m36525a() {
            this.f7574a = -1;
            this.f7575b = Integer.MIN_VALUE;
            this.f7576c = false;
            this.f7577d = false;
            this.f7578e = false;
            int[] iArr = this.f7579f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }

        /* renamed from: a */
        void m36523a(C0964b[] bVarArr) {
            int length = bVarArr.length;
            int[] iArr = this.f7579f;
            if (iArr == null || iArr.length < length) {
                this.f7579f = new int[StaggeredGridLayoutManager.this.f7536h.length];
            }
            for (int i = 0; i < length; i++) {
                this.f7579f[i] = bVarArr[i].m36520a(Integer.MIN_VALUE);
            }
        }

        /* renamed from: b */
        void m36522b() {
            this.f7575b = this.f7576c ? StaggeredGridLayoutManager.this.f7537i.mo36007e() : StaggeredGridLayoutManager.this.f7537i.mo36009d();
        }

        /* renamed from: a */
        void m36524a(int i) {
            if (this.f7576c) {
                this.f7575b = StaggeredGridLayoutManager.this.f7537i.mo36007e() - i;
            } else {
                this.f7575b = StaggeredGridLayoutManager.this.f7537i.mo36009d() + i;
            }
        }
    }
}
