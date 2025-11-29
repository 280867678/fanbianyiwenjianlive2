package android.support.p036v7.widget;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.p025v4.view.p034a.AccessibilityNodeInfoCompat;
import android.support.p036v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import com.zhihu.matisse.filter.Filter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;

/* renamed from: android.support.v7.widget.StaggeredGridLayoutManager */
/* loaded from: classes.dex */
public class StaggeredGridLayoutManager extends RecyclerView.AbstractC0658i implements RecyclerView.AbstractC0675t.AbstractC0677b {

    /* renamed from: a */
    C0708e[] f3655a;

    /* renamed from: b */
    OrientationHelper f3656b;

    /* renamed from: c */
    OrientationHelper f3657c;

    /* renamed from: j */
    private int f3664j;

    /* renamed from: k */
    private int f3665k;

    /* renamed from: m */
    private BitSet f3667m;

    /* renamed from: o */
    private boolean f3669o;

    /* renamed from: p */
    private boolean f3670p;

    /* renamed from: q */
    private C0706d f3671q;

    /* renamed from: r */
    private int f3672r;

    /* renamed from: w */
    private int[] f3677w;

    /* renamed from: i */
    private int f3663i = -1;

    /* renamed from: d */
    boolean f3658d = false;

    /* renamed from: e */
    boolean f3659e = false;

    /* renamed from: f */
    int f3660f = -1;

    /* renamed from: g */
    int f3661g = Integer.MIN_VALUE;

    /* renamed from: h */
    C0703c f3662h = new C0703c();

    /* renamed from: n */
    private int f3668n = 2;

    /* renamed from: s */
    private final Rect f3673s = new Rect();

    /* renamed from: t */
    private final C0701a f3674t = new C0701a();

    /* renamed from: u */
    private boolean f3675u = false;

    /* renamed from: v */
    private boolean f3676v = true;

    /* renamed from: x */
    private final Runnable f3678x = new Runnable() { // from class: android.support.v7.widget.StaggeredGridLayoutManager.1
        @Override // java.lang.Runnable
        public void run() {
            StaggeredGridLayoutManager.this.m22585a();
        }
    };

    /* renamed from: l */
    private final LayoutState f3666l = new LayoutState();

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        RecyclerView.AbstractC0658i.C0662b properties = getProperties(context, attributeSet, i, i2);
        m22563b(properties.f3515a);
        m22584a(properties.f3516b);
        m22565a(properties.f3517c);
        m22536j();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public boolean isAutoMeasureEnabled() {
        return this.f3668n != 0;
    }

    /* renamed from: j */
    private void m22536j() {
        this.f3656b = OrientationHelper.m22152a(this, this.f3664j);
        this.f3657c = OrientationHelper.m22152a(this, 1 - this.f3664j);
    }

    /* renamed from: a */
    boolean m22585a() {
        int i;
        int i2;
        if (getChildCount() == 0 || this.f3668n == 0 || !isAttachedToWindow()) {
            return false;
        }
        if (this.f3659e) {
            i2 = m22540h();
            i = m22538i();
        } else {
            i2 = m22538i();
            i = m22540h();
        }
        if (i2 == 0 && m22564b() != null) {
            this.f3662h.m22521a();
            requestSimpleAnimationsInNextLayout();
            requestLayout();
            return true;
        } else if (!this.f3675u) {
            return false;
        } else {
            int i3 = this.f3659e ? -1 : 1;
            int i4 = i + 1;
            C0703c.C0704a a = this.f3662h.m22518a(i2, i4, i3, true);
            if (a == null) {
                this.f3675u = false;
                this.f3662h.m22520a(i4);
                return false;
            }
            C0703c.C0704a a2 = this.f3662h.m22518a(i2, a.f3691a, i3 * (-1), true);
            if (a2 == null) {
                this.f3662h.m22520a(a.f3691a);
            } else {
                this.f3662h.m22520a(a2.f3691a + 1);
            }
            requestSimpleAnimationsInNextLayout();
            requestLayout();
            return true;
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void onScrollStateChanged(int i) {
        if (i == 0) {
            m22585a();
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.C0670p pVar) {
        super.onDetachedFromWindow(recyclerView, pVar);
        removeCallbacks(this.f3678x);
        for (int i = 0; i < this.f3663i; i++) {
            this.f3655a[i].m22484e();
        }
        recyclerView.requestLayout();
    }

    /* renamed from: b */
    View m22564b() {
        int i;
        int i2;
        boolean z;
        int childCount = getChildCount() - 1;
        BitSet bitSet = new BitSet(this.f3663i);
        bitSet.set(0, this.f3663i, true);
        int i3 = -1;
        char c = (this.f3664j != 1 || !m22548d()) ? (char) 65535 : (char) 1;
        if (this.f3659e) {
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
            C0702b bVar = (C0702b) childAt.getLayoutParams();
            if (bitSet.get(bVar.f3687a.f3709e)) {
                if (m22572a(bVar.f3687a)) {
                    return childAt;
                }
                bitSet.clear(bVar.f3687a.f3709e);
            }
            if (!bVar.f3688b && (i2 = childCount + i3) != i) {
                View childAt2 = getChildAt(i2);
                if (this.f3659e) {
                    int b = this.f3656b.mo22147b(childAt);
                    int b2 = this.f3656b.mo22147b(childAt2);
                    if (b < b2) {
                        return childAt;
                    }
                    z = b == b2;
                } else {
                    int a = this.f3656b.mo22148a(childAt);
                    int a2 = this.f3656b.mo22148a(childAt2);
                    if (a > a2) {
                        return childAt;
                    }
                    z = a == a2;
                }
                if (!z) {
                    continue;
                } else {
                    if ((bVar.f3687a.f3709e - ((C0702b) childAt2.getLayoutParams()).f3687a.f3709e < 0) != (c < 0)) {
                        return childAt;
                    }
                }
            }
            childCount += i3;
        }
        return null;
    }

    /* renamed from: a */
    private boolean m22572a(C0708e eVar) {
        if (this.f3659e) {
            if (eVar.m22486d() < this.f3656b.mo22144d()) {
                return !eVar.m22487c(eVar.f3705a.get(eVar.f3705a.size() - 1)).f3688b;
            }
        } else if (eVar.m22492b() > this.f3656b.mo22146c()) {
            return !eVar.m22487c(eVar.f3705a.get(0)).f3688b;
        }
        return false;
    }

    /* renamed from: a */
    public void m22584a(int i) {
        assertNotInLayoutOrScroll(null);
        if (i != this.f3663i) {
            m22554c();
            this.f3663i = i;
            this.f3667m = new BitSet(this.f3663i);
            this.f3655a = new C0708e[this.f3663i];
            for (int i2 = 0; i2 < this.f3663i; i2++) {
                this.f3655a[i2] = new C0708e(i2);
            }
            requestLayout();
        }
    }

    /* renamed from: b */
    public void m22563b(int i) {
        if (i == 0 || i == 1) {
            assertNotInLayoutOrScroll(null);
            if (i != this.f3664j) {
                this.f3664j = i;
                OrientationHelper azVar = this.f3656b;
                this.f3656b = this.f3657c;
                this.f3657c = azVar;
                requestLayout();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("invalid orientation.");
    }

    /* renamed from: a */
    public void m22565a(boolean z) {
        assertNotInLayoutOrScroll(null);
        C0706d dVar = this.f3671q;
        if (!(dVar == null || dVar.f3702h == z)) {
            this.f3671q.f3702h = z;
        }
        this.f3658d = z;
        requestLayout();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void assertNotInLayoutOrScroll(String str) {
        if (this.f3671q == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    /* renamed from: c */
    public void m22554c() {
        this.f3662h.m22521a();
        requestLayout();
    }

    /* renamed from: k */
    private void m22534k() {
        if (this.f3664j == 1 || !m22548d()) {
            this.f3659e = this.f3658d;
        } else {
            this.f3659e = !this.f3658d;
        }
    }

    /* renamed from: d */
    boolean m22548d() {
        return getLayoutDirection() == 1;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void setMeasuredDimension(Rect rect, int i, int i2) {
        int i3;
        int i4;
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.f3664j == 1) {
            i4 = chooseSize(i2, rect.height() + paddingTop, getMinimumHeight());
            i3 = chooseSize(i, (this.f3665k * this.f3663i) + paddingLeft, getMinimumWidth());
        } else {
            i3 = chooseSize(i, rect.width() + paddingLeft, getMinimumWidth());
            i4 = chooseSize(i2, (this.f3665k * this.f3663i) + paddingTop, getMinimumHeight());
        }
        setMeasuredDimension(i3, i4);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void onLayoutChildren(RecyclerView.C0670p pVar, RecyclerView.C0678u uVar) {
        m22578a(pVar, uVar, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:85:0x0161, code lost:
        if (m22585a() != false) goto L_0x0165;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m22578a(android.support.p036v7.widget.RecyclerView.C0670p r9, android.support.p036v7.widget.RecyclerView.C0678u r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 389
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.p036v7.widget.StaggeredGridLayoutManager.m22578a(android.support.v7.widget.RecyclerView$p, android.support.v7.widget.RecyclerView$u, boolean):void");
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void onLayoutCompleted(RecyclerView.C0678u uVar) {
        super.onLayoutCompleted(uVar);
        this.f3660f = -1;
        this.f3661g = Integer.MIN_VALUE;
        this.f3671q = null;
        this.f3674t.m22527a();
    }

    /* renamed from: l */
    private void m22532l() {
        if (this.f3657c.mo22137h() != 1073741824) {
            int childCount = getChildCount();
            float f = 0.0f;
            for (int i = 0; i < childCount; i++) {
                View childAt = getChildAt(i);
                float e = this.f3657c.mo22141e(childAt);
                if (e >= f) {
                    if (((C0702b) childAt.getLayoutParams()).m22523a()) {
                        e = (e * 1.0f) / this.f3663i;
                    }
                    f = Math.max(f, e);
                }
            }
            int i2 = this.f3665k;
            int round = Math.round(f * this.f3663i);
            if (this.f3657c.mo22137h() == Integer.MIN_VALUE) {
                round = Math.min(round, this.f3657c.mo22140f());
            }
            m22553c(round);
            if (this.f3665k != i2) {
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt2 = getChildAt(i3);
                    C0702b bVar = (C0702b) childAt2.getLayoutParams();
                    if (!bVar.f3688b) {
                        if (!m22548d() || this.f3664j != 1) {
                            int i4 = bVar.f3687a.f3709e * this.f3665k;
                            int i5 = bVar.f3687a.f3709e * i2;
                            if (this.f3664j == 1) {
                                childAt2.offsetLeftAndRight(i4 - i5);
                            } else {
                                childAt2.offsetTopAndBottom(i4 - i5);
                            }
                        } else {
                            childAt2.offsetLeftAndRight(((-((this.f3663i - 1) - bVar.f3687a.f3709e)) * this.f3665k) - ((-((this.f3663i - 1) - bVar.f3687a.f3709e)) * i2));
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private void m22573a(C0701a aVar) {
        if (this.f3671q.f3697c > 0) {
            if (this.f3671q.f3697c == this.f3663i) {
                for (int i = 0; i < this.f3663i; i++) {
                    this.f3655a[i].m22484e();
                    int i2 = this.f3671q.f3698d[i];
                    if (i2 != Integer.MIN_VALUE) {
                        if (this.f3671q.f3703i) {
                            i2 += this.f3656b.mo22144d();
                        } else {
                            i2 += this.f3656b.mo22146c();
                        }
                    }
                    this.f3655a[i].m22488c(i2);
                }
            } else {
                this.f3671q.m22503a();
                C0706d dVar = this.f3671q;
                dVar.f3695a = dVar.f3696b;
            }
        }
        this.f3670p = this.f3671q.f3704j;
        m22565a(this.f3671q.f3702h);
        m22534k();
        if (this.f3671q.f3695a != -1) {
            this.f3660f = this.f3671q.f3695a;
            aVar.f3682c = this.f3671q.f3703i;
        } else {
            aVar.f3682c = this.f3659e;
        }
        if (this.f3671q.f3699e > 1) {
            this.f3662h.f3689a = this.f3671q.f3700f;
            this.f3662h.f3690b = this.f3671q.f3701g;
        }
    }

    /* renamed from: a */
    void m22574a(RecyclerView.C0678u uVar, C0701a aVar) {
        if (!m22557b(uVar, aVar) && !m22550c(uVar, aVar)) {
            aVar.m22524b();
            aVar.f3680a = 0;
        }
    }

    /* renamed from: c */
    private boolean m22550c(RecyclerView.C0678u uVar, C0701a aVar) {
        int i;
        if (this.f3669o) {
            i = m22529n(uVar.m22652e());
        } else {
            i = m22530m(uVar.m22652e());
        }
        aVar.f3680a = i;
        aVar.f3681b = Integer.MIN_VALUE;
        return true;
    }

    /* renamed from: b */
    boolean m22557b(RecyclerView.C0678u uVar, C0701a aVar) {
        int i;
        int i2;
        boolean z = false;
        if (uVar.m22658a() || (i = this.f3660f) == -1) {
            return false;
        }
        if (i < 0 || i >= uVar.m22652e()) {
            this.f3660f = -1;
            this.f3661g = Integer.MIN_VALUE;
            return false;
        }
        C0706d dVar = this.f3671q;
        if (dVar == null || dVar.f3695a == -1 || this.f3671q.f3697c < 1) {
            View findViewByPosition = findViewByPosition(this.f3660f);
            if (findViewByPosition != null) {
                aVar.f3680a = this.f3659e ? m22540h() : m22538i();
                if (this.f3661g != Integer.MIN_VALUE) {
                    if (aVar.f3682c) {
                        aVar.f3681b = (this.f3656b.mo22144d() - this.f3661g) - this.f3656b.mo22147b(findViewByPosition);
                    } else {
                        aVar.f3681b = (this.f3656b.mo22146c() + this.f3661g) - this.f3656b.mo22148a(findViewByPosition);
                    }
                    return true;
                } else if (this.f3656b.mo22141e(findViewByPosition) > this.f3656b.mo22140f()) {
                    if (aVar.f3682c) {
                        i2 = this.f3656b.mo22144d();
                    } else {
                        i2 = this.f3656b.mo22146c();
                    }
                    aVar.f3681b = i2;
                    return true;
                } else {
                    int a = this.f3656b.mo22148a(findViewByPosition) - this.f3656b.mo22146c();
                    if (a < 0) {
                        aVar.f3681b = -a;
                        return true;
                    }
                    int d = this.f3656b.mo22144d() - this.f3656b.mo22147b(findViewByPosition);
                    if (d < 0) {
                        aVar.f3681b = d;
                        return true;
                    }
                    aVar.f3681b = Integer.MIN_VALUE;
                }
            } else {
                aVar.f3680a = this.f3660f;
                int i3 = this.f3661g;
                if (i3 == Integer.MIN_VALUE) {
                    if (m22531l(aVar.f3680a) == 1) {
                        z = true;
                    }
                    aVar.f3682c = z;
                    aVar.m22524b();
                } else {
                    aVar.m22526a(i3);
                }
                aVar.f3683d = true;
            }
        } else {
            aVar.f3681b = Integer.MIN_VALUE;
            aVar.f3680a = this.f3660f;
        }
        return true;
    }

    /* renamed from: c */
    void m22553c(int i) {
        this.f3665k = i / this.f3663i;
        this.f3672r = View.MeasureSpec.makeMeasureSpec(i, this.f3657c.mo22137h());
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public boolean supportsPredictiveItemAnimations() {
        return this.f3671q == null;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public int computeHorizontalScrollOffset(RecyclerView.C0678u uVar) {
        return m22575a(uVar);
    }

    /* renamed from: a */
    private int m22575a(RecyclerView.C0678u uVar) {
        if (getChildCount() == 0) {
            return 0;
        }
        return ScrollbarHelper.m22089a(uVar, this.f3656b, m22555b(!this.f3676v), m22549c(!this.f3676v), this, this.f3676v, this.f3659e);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public int computeVerticalScrollOffset(RecyclerView.C0678u uVar) {
        return m22575a(uVar);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public int computeHorizontalScrollExtent(RecyclerView.C0678u uVar) {
        return m22558b(uVar);
    }

    /* renamed from: b */
    private int m22558b(RecyclerView.C0678u uVar) {
        if (getChildCount() == 0) {
            return 0;
        }
        return ScrollbarHelper.m22090a(uVar, this.f3656b, m22555b(!this.f3676v), m22549c(!this.f3676v), this, this.f3676v);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public int computeVerticalScrollExtent(RecyclerView.C0678u uVar) {
        return m22558b(uVar);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public int computeHorizontalScrollRange(RecyclerView.C0678u uVar) {
        return m22551c(uVar);
    }

    /* renamed from: c */
    private int m22551c(RecyclerView.C0678u uVar) {
        if (getChildCount() == 0) {
            return 0;
        }
        return ScrollbarHelper.m22088b(uVar, this.f3656b, m22555b(!this.f3676v), m22549c(!this.f3676v), this, this.f3676v);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public int computeVerticalScrollRange(RecyclerView.C0678u uVar) {
        return m22551c(uVar);
    }

    /* renamed from: a */
    private void m22566a(View view, C0702b bVar, boolean z) {
        if (bVar.f3688b) {
            if (this.f3664j == 1) {
                m22568a(view, this.f3672r, getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom(), bVar.height, true), z);
            } else {
                m22568a(view, getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight(), bVar.width, true), this.f3672r, z);
            }
        } else if (this.f3664j == 1) {
            m22568a(view, getChildMeasureSpec(this.f3665k, getWidthMode(), 0, bVar.width, false), getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom(), bVar.height, true), z);
        } else {
            m22568a(view, getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight(), bVar.width, true), getChildMeasureSpec(this.f3665k, getHeightMode(), 0, bVar.height, false), z);
        }
    }

    /* renamed from: a */
    private void m22568a(View view, int i, int i2, boolean z) {
        boolean z2;
        calculateItemDecorationsForChild(view, this.f3673s);
        C0702b bVar = (C0702b) view.getLayoutParams();
        int a = m22582a(i, bVar.leftMargin + this.f3673s.left, bVar.rightMargin + this.f3673s.right);
        int a2 = m22582a(i2, bVar.topMargin + this.f3673s.top, bVar.bottomMargin + this.f3673s.bottom);
        if (z) {
            z2 = shouldReMeasureChild(view, a, a2, bVar);
        } else {
            z2 = shouldMeasureChild(view, a, a2, bVar);
        }
        if (z2) {
            view.measure(a, a2);
        }
    }

    /* renamed from: a */
    private int m22582a(int i, int i2, int i3) {
        if (i2 == 0 && i3 == 0) {
            return i;
        }
        int mode = View.MeasureSpec.getMode(i);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - i2) - i3), mode) : i;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof C0706d) {
            this.f3671q = (C0706d) parcelable;
            requestLayout();
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public Parcelable onSaveInstanceState() {
        int i;
        C0706d dVar = this.f3671q;
        if (dVar != null) {
            return new C0706d(dVar);
        }
        C0706d dVar2 = new C0706d();
        dVar2.f3702h = this.f3658d;
        dVar2.f3703i = this.f3669o;
        dVar2.f3704j = this.f3670p;
        C0703c cVar = this.f3662h;
        if (cVar == null || cVar.f3689a == null) {
            dVar2.f3699e = 0;
        } else {
            dVar2.f3700f = this.f3662h.f3689a;
            dVar2.f3699e = dVar2.f3700f.length;
            dVar2.f3701g = this.f3662h.f3690b;
        }
        if (getChildCount() > 0) {
            dVar2.f3695a = this.f3669o ? m22540h() : m22538i();
            dVar2.f3696b = m22546e();
            int i2 = this.f3663i;
            dVar2.f3697c = i2;
            dVar2.f3698d = new int[i2];
            for (int i3 = 0; i3 < this.f3663i; i3++) {
                if (this.f3669o) {
                    i = this.f3655a[i3].m22491b(Integer.MIN_VALUE);
                    if (i != Integer.MIN_VALUE) {
                        i -= this.f3656b.mo22144d();
                    }
                } else {
                    i = this.f3655a[i3].m22498a(Integer.MIN_VALUE);
                    if (i != Integer.MIN_VALUE) {
                        i -= this.f3656b.mo22146c();
                    }
                }
                dVar2.f3698d[i3] = i;
            }
        } else {
            dVar2.f3695a = -1;
            dVar2.f3696b = -1;
            dVar2.f3697c = 0;
        }
        return dVar2;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void onInitializeAccessibilityNodeInfoForItem(RecyclerView.C0670p pVar, RecyclerView.C0678u uVar, View view, AccessibilityNodeInfoCompat cVar) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof C0702b)) {
            super.onInitializeAccessibilityNodeInfoForItem(view, cVar);
            return;
        }
        C0702b bVar = (C0702b) layoutParams;
        if (this.f3664j == 0) {
            cVar.m23804b(AccessibilityNodeInfoCompat.C0479b.m23784a(bVar.m22522b(), bVar.f3688b ? this.f3663i : 1, -1, -1, bVar.f3688b, false));
        } else {
            cVar.m23804b(AccessibilityNodeInfoCompat.C0479b.m23784a(-1, -1, bVar.m22522b(), bVar.f3688b ? this.f3663i : 1, bVar.f3688b, false));
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            View b = m22555b(false);
            View c = m22549c(false);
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

    /* renamed from: e */
    int m22546e() {
        View c = this.f3659e ? m22549c(true) : m22555b(true);
        if (c == null) {
            return -1;
        }
        return getPosition(c);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public int getRowCountForAccessibility(RecyclerView.C0670p pVar, RecyclerView.C0678u uVar) {
        if (this.f3664j == 0) {
            return this.f3663i;
        }
        return super.getRowCountForAccessibility(pVar, uVar);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public int getColumnCountForAccessibility(RecyclerView.C0670p pVar, RecyclerView.C0678u uVar) {
        if (this.f3664j == 1) {
            return this.f3663i;
        }
        return super.getColumnCountForAccessibility(pVar, uVar);
    }

    /* renamed from: b */
    View m22555b(boolean z) {
        int c = this.f3656b.mo22146c();
        int d = this.f3656b.mo22144d();
        int childCount = getChildCount();
        View view = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int a = this.f3656b.mo22148a(childAt);
            if (this.f3656b.mo22147b(childAt) > c && a < d) {
                if (a >= c || !z) {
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
    View m22549c(boolean z) {
        int c = this.f3656b.mo22146c();
        int d = this.f3656b.mo22144d();
        View view = null;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            int a = this.f3656b.mo22148a(childAt);
            int b = this.f3656b.mo22147b(childAt);
            if (b > c && a < d) {
                if (b <= d || !z) {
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
    private void m22559b(RecyclerView.C0670p pVar, RecyclerView.C0678u uVar, boolean z) {
        int d;
        int i = m22537i(Integer.MIN_VALUE);
        if (i != Integer.MIN_VALUE && (d = this.f3656b.mo22144d() - i) > 0) {
            int i2 = d - (-m22581a(-d, pVar, uVar));
            if (z && i2 > 0) {
                this.f3656b.mo22149a(i2);
            }
        }
    }

    /* renamed from: c */
    private void m22552c(RecyclerView.C0670p pVar, RecyclerView.C0678u uVar, boolean z) {
        int c;
        int h = m22539h(Filter.MAX);
        if (h != Integer.MAX_VALUE && (c = h - this.f3656b.mo22146c()) > 0) {
            int a = c - m22581a(c, pVar, uVar);
            if (z && a > 0) {
                this.f3656b.mo22149a(-a);
            }
        }
    }

    /* renamed from: b */
    private void m22561b(int i, RecyclerView.C0678u uVar) {
        int i2;
        int i3;
        int c;
        LayoutState arVar = this.f3666l;
        boolean z = false;
        arVar.f3933b = 0;
        arVar.f3934c = i;
        if (!isSmoothScrolling() || (c = uVar.m22654c()) == -1) {
            i3 = 0;
            i2 = 0;
        } else {
            if (this.f3659e == (c < i)) {
                i3 = this.f3656b.mo22140f();
                i2 = 0;
            } else {
                i2 = this.f3656b.mo22140f();
                i3 = 0;
            }
        }
        if (getClipToPadding()) {
            this.f3666l.f3937f = this.f3656b.mo22146c() - i2;
            this.f3666l.f3938g = this.f3656b.mo22144d() + i3;
        } else {
            this.f3666l.f3938g = this.f3656b.mo22142e() + i3;
            this.f3666l.f3937f = -i2;
        }
        LayoutState arVar2 = this.f3666l;
        arVar2.f3939h = false;
        arVar2.f3932a = true;
        if (this.f3656b.mo22137h() == 0 && this.f3656b.mo22142e() == 0) {
            z = true;
        }
        arVar2.f3940i = z;
    }

    /* renamed from: d */
    private void m22547d(int i) {
        LayoutState arVar = this.f3666l;
        arVar.f3936e = i;
        int i2 = 1;
        if (this.f3659e != (i == -1)) {
            i2 = -1;
        }
        arVar.f3935d = i2;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void offsetChildrenHorizontal(int i) {
        super.offsetChildrenHorizontal(i);
        for (int i2 = 0; i2 < this.f3663i; i2++) {
            this.f3655a[i2].m22485d(i);
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void offsetChildrenVertical(int i) {
        super.offsetChildrenVertical(i);
        for (int i2 = 0; i2 < this.f3663i; i2++) {
            this.f3655a[i2].m22485d(i);
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void onItemsRemoved(RecyclerView recyclerView, int i, int i2) {
        m22562b(i, i2, 2);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void onItemsAdded(RecyclerView recyclerView, int i, int i2) {
        m22562b(i, i2, 1);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void onItemsChanged(RecyclerView recyclerView) {
        this.f3662h.m22521a();
        requestLayout();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void onItemsMoved(RecyclerView recyclerView, int i, int i2, int i3) {
        m22562b(i, i2, 8);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void onItemsUpdated(RecyclerView recyclerView, int i, int i2, Object obj) {
        m22562b(i, i2, 4);
    }

    /* renamed from: b */
    private void m22562b(int i, int i2, int i3) {
        int i4;
        int i5;
        int h = this.f3659e ? m22540h() : m22538i();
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
        this.f3662h.m22515b(i5);
        if (i3 != 8) {
            switch (i3) {
                case 1:
                    this.f3662h.m22514b(i, i2);
                    break;
                case 2:
                    this.f3662h.m22519a(i, i2);
                    break;
            }
        } else {
            this.f3662h.m22519a(i, 1);
            this.f3662h.m22514b(i2, 1);
        }
        if (i4 > h) {
            if (i5 <= (this.f3659e ? m22538i() : m22540h())) {
                requestLayout();
            }
        }
    }

    /* renamed from: a */
    private int m22576a(RecyclerView.C0670p pVar, LayoutState arVar, RecyclerView.C0678u uVar) {
        int i;
        int i2;
        int i3;
        int i4;
        C0708e eVar;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z;
        int i10;
        int i11;
        C0708e eVar2;
        boolean z2 = false;
        this.f3667m.set(0, this.f3663i, true);
        if (this.f3666l.f3940i) {
            i = arVar.f3936e == 1 ? Filter.MAX : Integer.MIN_VALUE;
        } else if (arVar.f3936e == 1) {
            i = arVar.f3938g + arVar.f3933b;
        } else {
            i = arVar.f3937f - arVar.f3933b;
        }
        m22583a(arVar.f3936e, i);
        if (this.f3659e) {
            i2 = this.f3656b.mo22144d();
        } else {
            i2 = this.f3656b.mo22146c();
        }
        boolean z3 = false;
        while (true) {
            if (arVar.m22242a(uVar)) {
                if (!this.f3666l.f3940i && this.f3667m.isEmpty()) {
                    i3 = 0;
                    break;
                }
                View a = arVar.m22243a(pVar);
                C0702b bVar = (C0702b) a.getLayoutParams();
                int f = bVar.m22738f();
                int c = this.f3662h.m22513c(f);
                boolean z4 = c == -1;
                if (z4) {
                    if (bVar.f3688b) {
                        C0708e[] eVarArr = this.f3655a;
                        char c2 = z2 ? 1 : 0;
                        char c3 = z2 ? 1 : 0;
                        eVar2 = eVarArr[c2];
                    } else {
                        eVar2 = m22570a(arVar);
                    }
                    this.f3662h.m22517a(f, eVar2);
                    eVar = eVar2;
                } else {
                    eVar = this.f3655a[c];
                }
                bVar.f3687a = eVar;
                if (arVar.f3936e == 1) {
                    addView(a);
                } else {
                    int i12 = z2 ? 1 : 0;
                    int i13 = z2 ? 1 : 0;
                    addView(a, i12);
                }
                m22566a(a, bVar, z2);
                if (arVar.f3936e == 1) {
                    if (bVar.f3688b) {
                        i11 = m22537i(i2);
                    } else {
                        i11 = eVar.m22491b(i2);
                    }
                    i5 = this.f3656b.mo22141e(a) + i11;
                    if (z4 && bVar.f3688b) {
                        C0703c.C0704a e = m22545e(i11);
                        e.f3692b = -1;
                        e.f3691a = f;
                        this.f3662h.m22516a(e);
                    }
                    i6 = i11;
                } else {
                    if (bVar.f3688b) {
                        i10 = m22539h(i2);
                    } else {
                        i10 = eVar.m22498a(i2);
                    }
                    i6 = i10 - this.f3656b.mo22141e(a);
                    if (z4 && bVar.f3688b) {
                        C0703c.C0704a f2 = m22543f(i10);
                        f2.f3692b = 1;
                        f2.f3691a = f;
                        this.f3662h.m22516a(f2);
                    }
                    i5 = i10;
                }
                if (bVar.f3688b && arVar.f3935d == -1) {
                    if (z4) {
                        this.f3675u = true;
                    } else {
                        if (arVar.f3936e == 1) {
                            z = !m22544f();
                        } else {
                            z = !m22542g();
                        }
                        if (z) {
                            C0703c.C0704a f3 = this.f3662h.m22508f(f);
                            if (f3 != null) {
                                f3.f3694d = true;
                            }
                            this.f3675u = true;
                        }
                    }
                }
                m22567a(a, bVar, arVar);
                if (!m22548d() || this.f3664j != 1) {
                    if (bVar.f3688b) {
                        i9 = this.f3657c.mo22146c();
                    } else {
                        i9 = (eVar.f3709e * this.f3665k) + this.f3657c.mo22146c();
                    }
                    i7 = this.f3657c.mo22141e(a) + i9;
                    i8 = i9;
                } else {
                    int d = bVar.f3688b ? this.f3657c.mo22144d() : this.f3657c.mo22144d() - (((this.f3663i - 1) - eVar.f3709e) * this.f3665k);
                    i8 = d - this.f3657c.mo22141e(a);
                    i7 = d;
                }
                if (this.f3664j == 1) {
                    layoutDecoratedWithMargins(a, i8, i6, i7, i5);
                } else {
                    layoutDecoratedWithMargins(a, i6, i8, i5, i7);
                }
                if (bVar.f3688b) {
                    m22583a(this.f3666l.f3936e, i);
                } else {
                    m22571a(eVar, this.f3666l.f3936e, i);
                }
                m22577a(pVar, this.f3666l);
                if (this.f3666l.f3939h && a.hasFocusable()) {
                    if (bVar.f3688b) {
                        this.f3667m.clear();
                    } else {
                        this.f3667m.set(eVar.f3709e, false);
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
            m22577a(pVar, this.f3666l);
        }
        if (this.f3666l.f3936e == -1) {
            i4 = this.f3656b.mo22146c() - m22539h(this.f3656b.mo22146c());
        } else {
            i4 = m22537i(this.f3656b.mo22144d()) - this.f3656b.mo22144d();
        }
        return i4 > 0 ? Math.min(arVar.f3933b, i4) : i3;
    }

    /* renamed from: e */
    private C0703c.C0704a m22545e(int i) {
        C0703c.C0704a aVar = new C0703c.C0704a();
        aVar.f3693c = new int[this.f3663i];
        for (int i2 = 0; i2 < this.f3663i; i2++) {
            aVar.f3693c[i2] = i - this.f3655a[i2].m22491b(i);
        }
        return aVar;
    }

    /* renamed from: f */
    private C0703c.C0704a m22543f(int i) {
        C0703c.C0704a aVar = new C0703c.C0704a();
        aVar.f3693c = new int[this.f3663i];
        for (int i2 = 0; i2 < this.f3663i; i2++) {
            aVar.f3693c[i2] = this.f3655a[i2].m22498a(i) - i;
        }
        return aVar;
    }

    /* renamed from: a */
    private void m22567a(View view, C0702b bVar, LayoutState arVar) {
        if (arVar.f3936e == 1) {
            if (bVar.f3688b) {
                m22569a(view);
            } else {
                bVar.f3687a.m22490b(view);
            }
        } else if (bVar.f3688b) {
            m22556b(view);
        } else {
            bVar.f3687a.m22494a(view);
        }
    }

    /* renamed from: a */
    private void m22577a(RecyclerView.C0670p pVar, LayoutState arVar) {
        int i;
        int i2;
        if (arVar.f3932a && !arVar.f3940i) {
            if (arVar.f3933b == 0) {
                if (arVar.f3936e == -1) {
                    m22560b(pVar, arVar.f3938g);
                } else {
                    m22579a(pVar, arVar.f3937f);
                }
            } else if (arVar.f3936e == -1) {
                int g = arVar.f3937f - m22541g(arVar.f3937f);
                if (g < 0) {
                    i2 = arVar.f3938g;
                } else {
                    i2 = arVar.f3938g - Math.min(g, arVar.f3933b);
                }
                m22560b(pVar, i2);
            } else {
                int j = m22535j(arVar.f3938g) - arVar.f3938g;
                if (j < 0) {
                    i = arVar.f3937f;
                } else {
                    i = Math.min(j, arVar.f3933b) + arVar.f3937f;
                }
                m22579a(pVar, i);
            }
        }
    }

    /* renamed from: a */
    private void m22569a(View view) {
        for (int i = this.f3663i - 1; i >= 0; i--) {
            this.f3655a[i].m22490b(view);
        }
    }

    /* renamed from: b */
    private void m22556b(View view) {
        for (int i = this.f3663i - 1; i >= 0; i--) {
            this.f3655a[i].m22494a(view);
        }
    }

    /* renamed from: a */
    private void m22583a(int i, int i2) {
        for (int i3 = 0; i3 < this.f3663i; i3++) {
            if (!this.f3655a[i3].f3705a.isEmpty()) {
                m22571a(this.f3655a[i3], i, i2);
            }
        }
    }

    /* renamed from: a */
    private void m22571a(C0708e eVar, int i, int i2) {
        int i3 = eVar.m22480i();
        if (i == -1) {
            if (eVar.m22492b() + i3 <= i2) {
                this.f3667m.set(eVar.f3709e, false);
            }
        } else if (eVar.m22486d() - i3 >= i2) {
            this.f3667m.set(eVar.f3709e, false);
        }
    }

    /* renamed from: g */
    private int m22541g(int i) {
        int a = this.f3655a[0].m22498a(i);
        for (int i2 = 1; i2 < this.f3663i; i2++) {
            int a2 = this.f3655a[i2].m22498a(i);
            if (a2 > a) {
                a = a2;
            }
        }
        return a;
    }

    /* renamed from: h */
    private int m22539h(int i) {
        int a = this.f3655a[0].m22498a(i);
        for (int i2 = 1; i2 < this.f3663i; i2++) {
            int a2 = this.f3655a[i2].m22498a(i);
            if (a2 < a) {
                a = a2;
            }
        }
        return a;
    }

    /* renamed from: f */
    boolean m22544f() {
        int b = this.f3655a[0].m22491b(Integer.MIN_VALUE);
        for (int i = 1; i < this.f3663i; i++) {
            if (this.f3655a[i].m22491b(Integer.MIN_VALUE) != b) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: g */
    boolean m22542g() {
        int a = this.f3655a[0].m22498a(Integer.MIN_VALUE);
        for (int i = 1; i < this.f3663i; i++) {
            if (this.f3655a[i].m22498a(Integer.MIN_VALUE) != a) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: i */
    private int m22537i(int i) {
        int b = this.f3655a[0].m22491b(i);
        for (int i2 = 1; i2 < this.f3663i; i2++) {
            int b2 = this.f3655a[i2].m22491b(i);
            if (b2 > b) {
                b = b2;
            }
        }
        return b;
    }

    /* renamed from: j */
    private int m22535j(int i) {
        int b = this.f3655a[0].m22491b(i);
        for (int i2 = 1; i2 < this.f3663i; i2++) {
            int b2 = this.f3655a[i2].m22491b(i);
            if (b2 < b) {
                b = b2;
            }
        }
        return b;
    }

    /* renamed from: a */
    private void m22579a(RecyclerView.C0670p pVar, int i) {
        while (getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (this.f3656b.mo22147b(childAt) <= i && this.f3656b.mo22145c(childAt) <= i) {
                C0702b bVar = (C0702b) childAt.getLayoutParams();
                if (bVar.f3688b) {
                    for (int i2 = 0; i2 < this.f3663i; i2++) {
                        if (this.f3655a[i2].f3705a.size() == 1) {
                            return;
                        }
                    }
                    for (int i3 = 0; i3 < this.f3663i; i3++) {
                        this.f3655a[i3].m22481h();
                    }
                } else if (bVar.f3687a.f3705a.size() != 1) {
                    bVar.f3687a.m22481h();
                } else {
                    return;
                }
                removeAndRecycleView(childAt, pVar);
            } else {
                return;
            }
        }
    }

    /* renamed from: b */
    private void m22560b(RecyclerView.C0670p pVar, int i) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (this.f3656b.mo22148a(childAt) >= i && this.f3656b.mo22143d(childAt) >= i) {
                C0702b bVar = (C0702b) childAt.getLayoutParams();
                if (bVar.f3688b) {
                    for (int i2 = 0; i2 < this.f3663i; i2++) {
                        if (this.f3655a[i2].f3705a.size() == 1) {
                            return;
                        }
                    }
                    for (int i3 = 0; i3 < this.f3663i; i3++) {
                        this.f3655a[i3].m22482g();
                    }
                } else if (bVar.f3687a.f3705a.size() != 1) {
                    bVar.f3687a.m22482g();
                } else {
                    return;
                }
                removeAndRecycleView(childAt, pVar);
            } else {
                return;
            }
        }
    }

    /* renamed from: k */
    private boolean m22533k(int i) {
        if (this.f3664j == 0) {
            return (i == -1) != this.f3659e;
        }
        return ((i == -1) == this.f3659e) == m22548d();
    }

    /* renamed from: a */
    private C0708e m22570a(LayoutState arVar) {
        int i;
        int i2;
        int i3 = -1;
        if (m22533k(arVar.f3936e)) {
            i2 = this.f3663i - 1;
            i = -1;
        } else {
            i2 = 0;
            i3 = this.f3663i;
            i = 1;
        }
        C0708e eVar = null;
        if (arVar.f3936e == 1) {
            int i4 = Filter.MAX;
            int c = this.f3656b.mo22146c();
            while (i2 != i3) {
                C0708e eVar2 = this.f3655a[i2];
                int b = eVar2.m22491b(c);
                if (b < i4) {
                    eVar = eVar2;
                    i4 = b;
                }
                i2 += i;
            }
            return eVar;
        }
        int i5 = Integer.MIN_VALUE;
        int d = this.f3656b.mo22144d();
        while (i2 != i3) {
            C0708e eVar3 = this.f3655a[i2];
            int a = eVar3.m22498a(d);
            if (a > i5) {
                eVar = eVar3;
                i5 = a;
            }
            i2 += i;
        }
        return eVar;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public boolean canScrollVertically() {
        return this.f3664j == 1;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public boolean canScrollHorizontally() {
        return this.f3664j == 0;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public int scrollHorizontallyBy(int i, RecyclerView.C0670p pVar, RecyclerView.C0678u uVar) {
        return m22581a(i, pVar, uVar);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public int scrollVerticallyBy(int i, RecyclerView.C0670p pVar, RecyclerView.C0678u uVar) {
        return m22581a(i, pVar, uVar);
    }

    /* renamed from: l */
    private int m22531l(int i) {
        if (getChildCount() == 0) {
            return this.f3659e ? 1 : -1;
        }
        return (i < m22538i()) != this.f3659e ? -1 : 1;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0675t.AbstractC0677b
    public PointF computeScrollVectorForPosition(int i) {
        int l = m22531l(i);
        PointF pointF = new PointF();
        if (l == 0) {
            return null;
        }
        if (this.f3664j == 0) {
            pointF.x = l;
            pointF.y = 0.0f;
        } else {
            pointF.x = 0.0f;
            pointF.y = l;
        }
        return pointF;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.C0678u uVar, int i) {
        LinearSmoothScroller atVar = new LinearSmoothScroller(recyclerView.getContext());
        atVar.m22671c(i);
        startSmoothScroll(atVar);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void scrollToPosition(int i) {
        C0706d dVar = this.f3671q;
        if (!(dVar == null || dVar.f3695a == i)) {
            this.f3671q.m22502b();
        }
        this.f3660f = i;
        this.f3661g = Integer.MIN_VALUE;
        requestLayout();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void collectAdjacentPrefetchPositions(int i, int i2, RecyclerView.C0678u uVar, RecyclerView.AbstractC0658i.AbstractC0661a aVar) {
        int i3;
        if (this.f3664j != 0) {
            i = i2;
        }
        if (!(getChildCount() == 0 || i == 0)) {
            m22580a(i, uVar);
            int[] iArr = this.f3677w;
            if (iArr == null || iArr.length < this.f3663i) {
                this.f3677w = new int[this.f3663i];
            }
            int i4 = 0;
            for (int i5 = 0; i5 < this.f3663i; i5++) {
                if (this.f3666l.f3935d == -1) {
                    i3 = this.f3666l.f3937f - this.f3655a[i5].m22498a(this.f3666l.f3937f);
                } else {
                    i3 = this.f3655a[i5].m22491b(this.f3666l.f3938g) - this.f3666l.f3938g;
                }
                if (i3 >= 0) {
                    this.f3677w[i4] = i3;
                    i4++;
                }
            }
            Arrays.sort(this.f3677w, 0, i4);
            for (int i6 = 0; i6 < i4 && this.f3666l.m22242a(uVar); i6++) {
                aVar.mo22245b(this.f3666l.f3934c, this.f3677w[i6]);
                this.f3666l.f3934c += this.f3666l.f3935d;
            }
        }
    }

    /* renamed from: a */
    void m22580a(int i, RecyclerView.C0678u uVar) {
        int i2;
        int i3;
        if (i > 0) {
            i3 = m22540h();
            i2 = 1;
        } else {
            i3 = m22538i();
            i2 = -1;
        }
        this.f3666l.f3932a = true;
        m22561b(i3, uVar);
        m22547d(i2);
        LayoutState arVar = this.f3666l;
        arVar.f3934c = i3 + arVar.f3935d;
        this.f3666l.f3933b = Math.abs(i);
    }

    /* renamed from: a */
    int m22581a(int i, RecyclerView.C0670p pVar, RecyclerView.C0678u uVar) {
        if (getChildCount() == 0 || i == 0) {
            return 0;
        }
        m22580a(i, uVar);
        int a = m22576a(pVar, this.f3666l, uVar);
        if (this.f3666l.f3933b >= a) {
            i = i < 0 ? -a : a;
        }
        this.f3656b.mo22149a(-i);
        this.f3669o = this.f3659e;
        LayoutState arVar = this.f3666l;
        arVar.f3933b = 0;
        m22577a(pVar, arVar);
        return i;
    }

    /* renamed from: h */
    int m22540h() {
        int childCount = getChildCount();
        if (childCount == 0) {
            return 0;
        }
        return getPosition(getChildAt(childCount - 1));
    }

    /* renamed from: i */
    int m22538i() {
        if (getChildCount() == 0) {
            return 0;
        }
        return getPosition(getChildAt(0));
    }

    /* renamed from: m */
    private int m22530m(int i) {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            int position = getPosition(getChildAt(i2));
            if (position >= 0 && position < i) {
                return position;
            }
        }
        return 0;
    }

    /* renamed from: n */
    private int m22529n(int i) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            int position = getPosition(getChildAt(childCount));
            if (position >= 0 && position < i) {
                return position;
            }
        }
        return 0;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public RecyclerView.C0663j generateDefaultLayoutParams() {
        if (this.f3664j == 0) {
            return new C0702b(-2, -1);
        }
        return new C0702b(-1, -2);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public RecyclerView.C0663j generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new C0702b(context, attributeSet);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public RecyclerView.C0663j generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new C0702b((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new C0702b(layoutParams);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public boolean checkLayoutParams(RecyclerView.C0663j jVar) {
        return jVar instanceof C0702b;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public View onFocusSearchFailed(View view, int i, RecyclerView.C0670p pVar, RecyclerView.C0678u uVar) {
        View findContainingItemView;
        int i2;
        int i3;
        int i4;
        int i5;
        View a;
        if (getChildCount() == 0 || (findContainingItemView = findContainingItemView(view)) == null) {
            return null;
        }
        m22534k();
        int o = m22528o(i);
        if (o == Integer.MIN_VALUE) {
            return null;
        }
        C0702b bVar = (C0702b) findContainingItemView.getLayoutParams();
        boolean z = bVar.f3688b;
        C0708e eVar = bVar.f3687a;
        if (o == 1) {
            i2 = m22540h();
        } else {
            i2 = m22538i();
        }
        m22561b(i2, uVar);
        m22547d(o);
        LayoutState arVar = this.f3666l;
        arVar.f3934c = arVar.f3935d + i2;
        this.f3666l.f3933b = (int) (this.f3656b.mo22140f() * 0.33333334f);
        LayoutState arVar2 = this.f3666l;
        arVar2.f3939h = true;
        arVar2.f3932a = false;
        m22576a(pVar, arVar2, uVar);
        this.f3669o = this.f3659e;
        if (!(z || (a = eVar.m22497a(i2, o)) == null || a == findContainingItemView)) {
            return a;
        }
        if (m22533k(o)) {
            for (int i6 = this.f3663i - 1; i6 >= 0; i6--) {
                View a2 = this.f3655a[i6].m22497a(i2, o);
                if (!(a2 == null || a2 == findContainingItemView)) {
                    return a2;
                }
            }
        } else {
            for (int i7 = 0; i7 < this.f3663i; i7++) {
                View a3 = this.f3655a[i7].m22497a(i2, o);
                if (!(a3 == null || a3 == findContainingItemView)) {
                    return a3;
                }
            }
        }
        boolean z2 = (this.f3658d ^ true) == (o == -1);
        if (!z) {
            if (z2) {
                i5 = eVar.m22479j();
            } else {
                i5 = eVar.m22478k();
            }
            View findViewByPosition = findViewByPosition(i5);
            if (!(findViewByPosition == null || findViewByPosition == findContainingItemView)) {
                return findViewByPosition;
            }
        }
        if (m22533k(o)) {
            for (int i8 = this.f3663i - 1; i8 >= 0; i8--) {
                if (i8 != eVar.f3709e) {
                    if (z2) {
                        i4 = this.f3655a[i8].m22479j();
                    } else {
                        i4 = this.f3655a[i8].m22478k();
                    }
                    View findViewByPosition2 = findViewByPosition(i4);
                    if (!(findViewByPosition2 == null || findViewByPosition2 == findContainingItemView)) {
                        return findViewByPosition2;
                    }
                }
            }
        } else {
            for (int i9 = 0; i9 < this.f3663i; i9++) {
                if (z2) {
                    i3 = this.f3655a[i9].m22479j();
                } else {
                    i3 = this.f3655a[i9].m22478k();
                }
                View findViewByPosition3 = findViewByPosition(i3);
                if (!(findViewByPosition3 == null || findViewByPosition3 == findContainingItemView)) {
                    return findViewByPosition3;
                }
            }
        }
        return null;
    }

    /* renamed from: o */
    private int m22528o(int i) {
        if (i == 17) {
            return this.f3664j == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i == 33) {
            return this.f3664j == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i == 66) {
            return this.f3664j == 0 ? 1 : Integer.MIN_VALUE;
        }
        if (i == 130) {
            return this.f3664j == 1 ? 1 : Integer.MIN_VALUE;
        }
        switch (i) {
            case 1:
                return (this.f3664j != 1 && m22548d()) ? 1 : -1;
            case 2:
                return (this.f3664j != 1 && m22548d()) ? -1 : 1;
            default:
                return Integer.MIN_VALUE;
        }
    }

    /* renamed from: android.support.v7.widget.StaggeredGridLayoutManager$b */
    /* loaded from: classes.dex */
    public static class C0702b extends RecyclerView.C0663j {

        /* renamed from: a */
        C0708e f3687a;

        /* renamed from: b */
        boolean f3688b;

        public C0702b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public C0702b(int i, int i2) {
            super(i, i2);
        }

        public C0702b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public C0702b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        /* renamed from: a */
        public boolean m22523a() {
            return this.f3688b;
        }

        /* renamed from: b */
        public final int m22522b() {
            C0708e eVar = this.f3687a;
            if (eVar == null) {
                return -1;
            }
            return eVar.f3709e;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: android.support.v7.widget.StaggeredGridLayoutManager$e */
    /* loaded from: classes.dex */
    public class C0708e {

        /* renamed from: a */
        ArrayList<View> f3705a = new ArrayList<>();

        /* renamed from: b */
        int f3706b = Integer.MIN_VALUE;

        /* renamed from: c */
        int f3707c = Integer.MIN_VALUE;

        /* renamed from: d */
        int f3708d = 0;

        /* renamed from: e */
        final int f3709e;

        C0708e(int i) {
            this.f3709e = i;
        }

        /* renamed from: a */
        int m22498a(int i) {
            int i2 = this.f3706b;
            if (i2 != Integer.MIN_VALUE) {
                return i2;
            }
            if (this.f3705a.size() == 0) {
                return i;
            }
            m22499a();
            return this.f3706b;
        }

        /* renamed from: a */
        void m22499a() {
            C0703c.C0704a f;
            View view = this.f3705a.get(0);
            C0702b c = m22487c(view);
            this.f3706b = StaggeredGridLayoutManager.this.f3656b.mo22148a(view);
            if (c.f3688b && (f = StaggeredGridLayoutManager.this.f3662h.m22508f(c.m22738f())) != null && f.f3692b == -1) {
                this.f3706b -= f.m22506a(this.f3709e);
            }
        }

        /* renamed from: b */
        int m22492b() {
            int i = this.f3706b;
            if (i != Integer.MIN_VALUE) {
                return i;
            }
            m22499a();
            return this.f3706b;
        }

        /* renamed from: b */
        int m22491b(int i) {
            int i2 = this.f3707c;
            if (i2 != Integer.MIN_VALUE) {
                return i2;
            }
            if (this.f3705a.size() == 0) {
                return i;
            }
            m22489c();
            return this.f3707c;
        }

        /* renamed from: c */
        void m22489c() {
            C0703c.C0704a f;
            ArrayList<View> arrayList = this.f3705a;
            View view = arrayList.get(arrayList.size() - 1);
            C0702b c = m22487c(view);
            this.f3707c = StaggeredGridLayoutManager.this.f3656b.mo22147b(view);
            if (c.f3688b && (f = StaggeredGridLayoutManager.this.f3662h.m22508f(c.m22738f())) != null && f.f3692b == 1) {
                this.f3707c += f.m22506a(this.f3709e);
            }
        }

        /* renamed from: d */
        int m22486d() {
            int i = this.f3707c;
            if (i != Integer.MIN_VALUE) {
                return i;
            }
            m22489c();
            return this.f3707c;
        }

        /* renamed from: a */
        void m22494a(View view) {
            C0702b c = m22487c(view);
            c.f3687a = this;
            this.f3705a.add(0, view);
            this.f3706b = Integer.MIN_VALUE;
            if (this.f3705a.size() == 1) {
                this.f3707c = Integer.MIN_VALUE;
            }
            if (c.m22740d() || c.m22739e()) {
                this.f3708d += StaggeredGridLayoutManager.this.f3656b.mo22141e(view);
            }
        }

        /* renamed from: b */
        void m22490b(View view) {
            C0702b c = m22487c(view);
            c.f3687a = this;
            this.f3705a.add(view);
            this.f3707c = Integer.MIN_VALUE;
            if (this.f3705a.size() == 1) {
                this.f3706b = Integer.MIN_VALUE;
            }
            if (c.m22740d() || c.m22739e()) {
                this.f3708d += StaggeredGridLayoutManager.this.f3656b.mo22141e(view);
            }
        }

        /* renamed from: a */
        void m22493a(boolean z, int i) {
            int i2;
            if (z) {
                i2 = m22491b(Integer.MIN_VALUE);
            } else {
                i2 = m22498a(Integer.MIN_VALUE);
            }
            m22484e();
            if (i2 != Integer.MIN_VALUE) {
                if (z && i2 < StaggeredGridLayoutManager.this.f3656b.mo22144d()) {
                    return;
                }
                if (z || i2 <= StaggeredGridLayoutManager.this.f3656b.mo22146c()) {
                    if (i != Integer.MIN_VALUE) {
                        i2 += i;
                    }
                    this.f3707c = i2;
                    this.f3706b = i2;
                }
            }
        }

        /* renamed from: e */
        void m22484e() {
            this.f3705a.clear();
            m22483f();
            this.f3708d = 0;
        }

        /* renamed from: f */
        void m22483f() {
            this.f3706b = Integer.MIN_VALUE;
            this.f3707c = Integer.MIN_VALUE;
        }

        /* renamed from: c */
        void m22488c(int i) {
            this.f3706b = i;
            this.f3707c = i;
        }

        /* renamed from: g */
        void m22482g() {
            int size = this.f3705a.size();
            View remove = this.f3705a.remove(size - 1);
            C0702b c = m22487c(remove);
            c.f3687a = null;
            if (c.m22740d() || c.m22739e()) {
                this.f3708d -= StaggeredGridLayoutManager.this.f3656b.mo22141e(remove);
            }
            if (size == 1) {
                this.f3706b = Integer.MIN_VALUE;
            }
            this.f3707c = Integer.MIN_VALUE;
        }

        /* renamed from: h */
        void m22481h() {
            View remove = this.f3705a.remove(0);
            C0702b c = m22487c(remove);
            c.f3687a = null;
            if (this.f3705a.size() == 0) {
                this.f3707c = Integer.MIN_VALUE;
            }
            if (c.m22740d() || c.m22739e()) {
                this.f3708d -= StaggeredGridLayoutManager.this.f3656b.mo22141e(remove);
            }
            this.f3706b = Integer.MIN_VALUE;
        }

        /* renamed from: i */
        public int m22480i() {
            return this.f3708d;
        }

        /* renamed from: c */
        C0702b m22487c(View view) {
            return (C0702b) view.getLayoutParams();
        }

        /* renamed from: d */
        void m22485d(int i) {
            int i2 = this.f3706b;
            if (i2 != Integer.MIN_VALUE) {
                this.f3706b = i2 + i;
            }
            int i3 = this.f3707c;
            if (i3 != Integer.MIN_VALUE) {
                this.f3707c = i3 + i;
            }
        }

        /* renamed from: j */
        public int m22479j() {
            if (StaggeredGridLayoutManager.this.f3658d) {
                return m22496a(this.f3705a.size() - 1, -1, true);
            }
            return m22496a(0, this.f3705a.size(), true);
        }

        /* renamed from: k */
        public int m22478k() {
            if (StaggeredGridLayoutManager.this.f3658d) {
                return m22496a(0, this.f3705a.size(), true);
            }
            return m22496a(this.f3705a.size() - 1, -1, true);
        }

        /* renamed from: a */
        int m22495a(int i, int i2, boolean z, boolean z2, boolean z3) {
            int c = StaggeredGridLayoutManager.this.f3656b.mo22146c();
            int d = StaggeredGridLayoutManager.this.f3656b.mo22144d();
            int i3 = i2 > i ? 1 : -1;
            while (i != i2) {
                View view = this.f3705a.get(i);
                int a = StaggeredGridLayoutManager.this.f3656b.mo22148a(view);
                int b = StaggeredGridLayoutManager.this.f3656b.mo22147b(view);
                boolean z4 = false;
                boolean z5 = !z3 ? a < d : a <= d;
                if (!z3 ? b > c : b >= c) {
                    z4 = true;
                }
                if (z5 && z4) {
                    if (!z || !z2) {
                        if (z2) {
                            return StaggeredGridLayoutManager.this.getPosition(view);
                        }
                        if (a < c || b > d) {
                            return StaggeredGridLayoutManager.this.getPosition(view);
                        }
                    } else if (a >= c && b <= d) {
                        return StaggeredGridLayoutManager.this.getPosition(view);
                    }
                }
                i += i3;
            }
            return -1;
        }

        /* renamed from: a */
        int m22496a(int i, int i2, boolean z) {
            return m22495a(i, i2, false, false, z);
        }

        /* renamed from: a */
        public View m22497a(int i, int i2) {
            View view = null;
            if (i2 != -1) {
                int size = this.f3705a.size() - 1;
                while (size >= 0) {
                    View view2 = this.f3705a.get(size);
                    if ((StaggeredGridLayoutManager.this.f3658d && StaggeredGridLayoutManager.this.getPosition(view2) >= i) || ((!StaggeredGridLayoutManager.this.f3658d && StaggeredGridLayoutManager.this.getPosition(view2) <= i) || !view2.hasFocusable())) {
                        break;
                    }
                    size--;
                    view = view2;
                }
            } else {
                int size2 = this.f3705a.size();
                int i3 = 0;
                while (i3 < size2) {
                    View view3 = this.f3705a.get(i3);
                    if ((StaggeredGridLayoutManager.this.f3658d && StaggeredGridLayoutManager.this.getPosition(view3) <= i) || ((!StaggeredGridLayoutManager.this.f3658d && StaggeredGridLayoutManager.this.getPosition(view3) >= i) || !view3.hasFocusable())) {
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
    /* renamed from: android.support.v7.widget.StaggeredGridLayoutManager$c */
    /* loaded from: classes.dex */
    public static class C0703c {

        /* renamed from: a */
        int[] f3689a;

        /* renamed from: b */
        List<C0704a> f3690b;

        C0703c() {
        }

        /* renamed from: a */
        int m22520a(int i) {
            List<C0704a> list = this.f3690b;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    if (this.f3690b.get(size).f3691a >= i) {
                        this.f3690b.remove(size);
                    }
                }
            }
            return m22515b(i);
        }

        /* renamed from: b */
        int m22515b(int i) {
            int[] iArr = this.f3689a;
            if (iArr == null || i >= iArr.length) {
                return -1;
            }
            int g = m22507g(i);
            if (g == -1) {
                int[] iArr2 = this.f3689a;
                Arrays.fill(iArr2, i, iArr2.length, -1);
                return this.f3689a.length;
            }
            int i2 = g + 1;
            Arrays.fill(this.f3689a, i, i2, -1);
            return i2;
        }

        /* renamed from: c */
        int m22513c(int i) {
            int[] iArr = this.f3689a;
            if (iArr == null || i >= iArr.length) {
                return -1;
            }
            return iArr[i];
        }

        /* renamed from: a */
        void m22517a(int i, C0708e eVar) {
            m22509e(i);
            this.f3689a[i] = eVar.f3709e;
        }

        /* renamed from: d */
        int m22511d(int i) {
            int length = this.f3689a.length;
            while (length <= i) {
                length *= 2;
            }
            return length;
        }

        /* renamed from: e */
        void m22509e(int i) {
            int[] iArr = this.f3689a;
            if (iArr == null) {
                this.f3689a = new int[Math.max(i, 10) + 1];
                Arrays.fill(this.f3689a, -1);
            } else if (i >= iArr.length) {
                this.f3689a = new int[m22511d(i)];
                System.arraycopy(iArr, 0, this.f3689a, 0, iArr.length);
                int[] iArr2 = this.f3689a;
                Arrays.fill(iArr2, iArr.length, iArr2.length, -1);
            }
        }

        /* renamed from: a */
        void m22521a() {
            int[] iArr = this.f3689a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f3690b = null;
        }

        /* renamed from: a */
        void m22519a(int i, int i2) {
            int[] iArr = this.f3689a;
            if (iArr != null && i < iArr.length) {
                int i3 = i + i2;
                m22509e(i3);
                int[] iArr2 = this.f3689a;
                System.arraycopy(iArr2, i3, iArr2, i, (iArr2.length - i) - i2);
                int[] iArr3 = this.f3689a;
                Arrays.fill(iArr3, iArr3.length - i2, iArr3.length, -1);
                m22512c(i, i2);
            }
        }

        /* renamed from: c */
        private void m22512c(int i, int i2) {
            List<C0704a> list = this.f3690b;
            if (list != null) {
                int i3 = i + i2;
                for (int size = list.size() - 1; size >= 0; size--) {
                    C0704a aVar = this.f3690b.get(size);
                    if (aVar.f3691a >= i) {
                        if (aVar.f3691a < i3) {
                            this.f3690b.remove(size);
                        } else {
                            aVar.f3691a -= i2;
                        }
                    }
                }
            }
        }

        /* renamed from: b */
        void m22514b(int i, int i2) {
            int[] iArr = this.f3689a;
            if (iArr != null && i < iArr.length) {
                int i3 = i + i2;
                m22509e(i3);
                int[] iArr2 = this.f3689a;
                System.arraycopy(iArr2, i, iArr2, i3, (iArr2.length - i) - i2);
                Arrays.fill(this.f3689a, i, i3, -1);
                m22510d(i, i2);
            }
        }

        /* renamed from: d */
        private void m22510d(int i, int i2) {
            List<C0704a> list = this.f3690b;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    C0704a aVar = this.f3690b.get(size);
                    if (aVar.f3691a >= i) {
                        aVar.f3691a += i2;
                    }
                }
            }
        }

        /* renamed from: g */
        private int m22507g(int i) {
            if (this.f3690b == null) {
                return -1;
            }
            C0704a f = m22508f(i);
            if (f != null) {
                this.f3690b.remove(f);
            }
            int size = this.f3690b.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    i2 = -1;
                    break;
                } else if (this.f3690b.get(i2).f3691a >= i) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 == -1) {
                return -1;
            }
            this.f3690b.remove(i2);
            return this.f3690b.get(i2).f3691a;
        }

        /* renamed from: a */
        public void m22516a(C0704a aVar) {
            if (this.f3690b == null) {
                this.f3690b = new ArrayList();
            }
            int size = this.f3690b.size();
            for (int i = 0; i < size; i++) {
                C0704a aVar2 = this.f3690b.get(i);
                if (aVar2.f3691a == aVar.f3691a) {
                    this.f3690b.remove(i);
                }
                if (aVar2.f3691a >= aVar.f3691a) {
                    this.f3690b.add(i, aVar);
                    return;
                }
            }
            this.f3690b.add(aVar);
        }

        /* renamed from: f */
        public C0704a m22508f(int i) {
            List<C0704a> list = this.f3690b;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                C0704a aVar = this.f3690b.get(size);
                if (aVar.f3691a == i) {
                    return aVar;
                }
            }
            return null;
        }

        /* renamed from: a */
        public C0704a m22518a(int i, int i2, int i3, boolean z) {
            List<C0704a> list = this.f3690b;
            if (list == null) {
                return null;
            }
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                C0704a aVar = this.f3690b.get(i4);
                if (aVar.f3691a >= i2) {
                    return null;
                }
                if (aVar.f3691a >= i && (i3 == 0 || aVar.f3692b == i3 || (z && aVar.f3694d))) {
                    return aVar;
                }
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: android.support.v7.widget.StaggeredGridLayoutManager$c$a */
        /* loaded from: classes.dex */
        public static class C0704a implements Parcelable {
            public static final Parcelable.Creator<C0704a> CREATOR = new Parcelable.Creator<C0704a>() { // from class: android.support.v7.widget.StaggeredGridLayoutManager.c.a.1
                /* renamed from: a */
                public C0704a createFromParcel(Parcel parcel) {
                    return new C0704a(parcel);
                }

                /* renamed from: a */
                public C0704a[] newArray(int i) {
                    return new C0704a[i];
                }
            };

            /* renamed from: a */
            int f3691a;

            /* renamed from: b */
            int f3692b;

            /* renamed from: c */
            int[] f3693c;

            /* renamed from: d */
            boolean f3694d;

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            C0704a(Parcel parcel) {
                this.f3691a = parcel.readInt();
                this.f3692b = parcel.readInt();
                this.f3694d = parcel.readInt() != 1 ? false : true;
                int readInt = parcel.readInt();
                if (readInt > 0) {
                    this.f3693c = new int[readInt];
                    parcel.readIntArray(this.f3693c);
                }
            }

            C0704a() {
            }

            /* renamed from: a */
            int m22506a(int i) {
                int[] iArr = this.f3693c;
                if (iArr == null) {
                    return 0;
                }
                return iArr[i];
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                parcel.writeInt(this.f3691a);
                parcel.writeInt(this.f3692b);
                parcel.writeInt(this.f3694d ? 1 : 0);
                int[] iArr = this.f3693c;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                    return;
                }
                parcel.writeInt(iArr.length);
                parcel.writeIntArray(this.f3693c);
            }

            public String toString() {
                return "FullSpanItem{mPosition=" + this.f3691a + ", mGapDir=" + this.f3692b + ", mHasUnwantedGapAfter=" + this.f3694d + ", mGapPerSpan=" + Arrays.toString(this.f3693c) + '}';
            }
        }
    }

    /* renamed from: android.support.v7.widget.StaggeredGridLayoutManager$d */
    /* loaded from: classes.dex */
    public static class C0706d implements Parcelable {
        public static final Parcelable.Creator<C0706d> CREATOR = new Parcelable.Creator<C0706d>() { // from class: android.support.v7.widget.StaggeredGridLayoutManager.d.1
            /* renamed from: a */
            public C0706d createFromParcel(Parcel parcel) {
                return new C0706d(parcel);
            }

            /* renamed from: a */
            public C0706d[] newArray(int i) {
                return new C0706d[i];
            }
        };

        /* renamed from: a */
        int f3695a;

        /* renamed from: b */
        int f3696b;

        /* renamed from: c */
        int f3697c;

        /* renamed from: d */
        int[] f3698d;

        /* renamed from: e */
        int f3699e;

        /* renamed from: f */
        int[] f3700f;

        /* renamed from: g */
        List<C0703c.C0704a> f3701g;

        /* renamed from: h */
        boolean f3702h;

        /* renamed from: i */
        boolean f3703i;

        /* renamed from: j */
        boolean f3704j;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public C0706d() {
        }

        C0706d(Parcel parcel) {
            this.f3695a = parcel.readInt();
            this.f3696b = parcel.readInt();
            this.f3697c = parcel.readInt();
            int i = this.f3697c;
            if (i > 0) {
                this.f3698d = new int[i];
                parcel.readIntArray(this.f3698d);
            }
            this.f3699e = parcel.readInt();
            int i2 = this.f3699e;
            if (i2 > 0) {
                this.f3700f = new int[i2];
                parcel.readIntArray(this.f3700f);
            }
            boolean z = false;
            this.f3702h = parcel.readInt() == 1;
            this.f3703i = parcel.readInt() == 1;
            this.f3704j = parcel.readInt() == 1 ? true : z;
            this.f3701g = parcel.readArrayList(C0703c.C0704a.class.getClassLoader());
        }

        public C0706d(C0706d dVar) {
            this.f3697c = dVar.f3697c;
            this.f3695a = dVar.f3695a;
            this.f3696b = dVar.f3696b;
            this.f3698d = dVar.f3698d;
            this.f3699e = dVar.f3699e;
            this.f3700f = dVar.f3700f;
            this.f3702h = dVar.f3702h;
            this.f3703i = dVar.f3703i;
            this.f3704j = dVar.f3704j;
            this.f3701g = dVar.f3701g;
        }

        /* renamed from: a */
        void m22503a() {
            this.f3698d = null;
            this.f3697c = 0;
            this.f3699e = 0;
            this.f3700f = null;
            this.f3701g = null;
        }

        /* renamed from: b */
        void m22502b() {
            this.f3698d = null;
            this.f3697c = 0;
            this.f3695a = -1;
            this.f3696b = -1;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f3695a);
            parcel.writeInt(this.f3696b);
            parcel.writeInt(this.f3697c);
            if (this.f3697c > 0) {
                parcel.writeIntArray(this.f3698d);
            }
            parcel.writeInt(this.f3699e);
            if (this.f3699e > 0) {
                parcel.writeIntArray(this.f3700f);
            }
            parcel.writeInt(this.f3702h ? 1 : 0);
            parcel.writeInt(this.f3703i ? 1 : 0);
            parcel.writeInt(this.f3704j ? 1 : 0);
            parcel.writeList(this.f3701g);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: android.support.v7.widget.StaggeredGridLayoutManager$a */
    /* loaded from: classes.dex */
    public class C0701a {

        /* renamed from: a */
        int f3680a;

        /* renamed from: b */
        int f3681b;

        /* renamed from: c */
        boolean f3682c;

        /* renamed from: d */
        boolean f3683d;

        /* renamed from: e */
        boolean f3684e;

        /* renamed from: f */
        int[] f3685f;

        C0701a() {
            m22527a();
        }

        /* renamed from: a */
        void m22527a() {
            this.f3680a = -1;
            this.f3681b = Integer.MIN_VALUE;
            this.f3682c = false;
            this.f3683d = false;
            this.f3684e = false;
            int[] iArr = this.f3685f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }

        /* renamed from: a */
        void m22525a(C0708e[] eVarArr) {
            int length = eVarArr.length;
            int[] iArr = this.f3685f;
            if (iArr == null || iArr.length < length) {
                this.f3685f = new int[StaggeredGridLayoutManager.this.f3655a.length];
            }
            for (int i = 0; i < length; i++) {
                this.f3685f[i] = eVarArr[i].m22498a(Integer.MIN_VALUE);
            }
        }

        /* renamed from: b */
        void m22524b() {
            this.f3681b = this.f3682c ? StaggeredGridLayoutManager.this.f3656b.mo22144d() : StaggeredGridLayoutManager.this.f3656b.mo22146c();
        }

        /* renamed from: a */
        void m22526a(int i) {
            if (this.f3682c) {
                this.f3681b = StaggeredGridLayoutManager.this.f3656b.mo22144d() - i;
            } else {
                this.f3681b = StaggeredGridLayoutManager.this.f3656b.mo22146c() + i;
            }
        }
    }
}
