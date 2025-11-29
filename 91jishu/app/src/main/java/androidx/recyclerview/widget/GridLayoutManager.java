package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import p006b.p028g.p038l.p039f0.C1116c;

/* loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {

    /* renamed from: M */
    int[] f3379M;

    /* renamed from: N */
    View[] f3380N;

    /* renamed from: S */
    private boolean f3385S;

    /* renamed from: K */
    boolean f3377K = false;

    /* renamed from: L */
    int f3378L = -1;

    /* renamed from: O */
    final SparseIntArray f3381O = new SparseIntArray();

    /* renamed from: P */
    final SparseIntArray f3382P = new SparseIntArray();

    /* renamed from: Q */
    AbstractC0659c f3383Q = new C0657a();

    /* renamed from: R */
    final Rect f3384R = new Rect();

    /* renamed from: androidx.recyclerview.widget.GridLayoutManager$a */
    /* loaded from: classes.dex */
    public static final class C0657a extends AbstractC0659c {
        @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC0659c
        public int getSpanIndex(int i, int i2) {
            return i % i2;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC0659c
        public int getSpanSize(int i) {
            return 1;
        }
    }

    /* renamed from: androidx.recyclerview.widget.GridLayoutManager$b */
    /* loaded from: classes.dex */
    public static class C0658b extends RecyclerView.C0691p {

        /* renamed from: e */
        int f3386e = -1;

        /* renamed from: f */
        int f3387f = 0;

        public C0658b(int i, int i2) {
            super(i, i2);
        }

        public C0658b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public C0658b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public C0658b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        /* renamed from: F */
        public int m23874F() {
            return this.f3386e;
        }

        /* renamed from: G */
        public int m23873G() {
            return this.f3387f;
        }
    }

    /* renamed from: androidx.recyclerview.widget.GridLayoutManager$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0659c {
        final SparseIntArray mSpanIndexCache = new SparseIntArray();
        final SparseIntArray mSpanGroupIndexCache = new SparseIntArray();
        private boolean mCacheSpanIndices = false;
        private boolean mCacheSpanGroupIndices = false;

        static int findFirstKeyLessThan(SparseIntArray sparseIntArray, int i) {
            int size = sparseIntArray.size() - 1;
            int i2 = 0;
            while (i2 <= size) {
                int i3 = (i2 + size) >>> 1;
                if (sparseIntArray.keyAt(i3) < i) {
                    i2 = i3 + 1;
                } else {
                    size = i3 - 1;
                }
            }
            int i4 = i2 - 1;
            if (i4 < 0 || i4 >= sparseIntArray.size()) {
                return -1;
            }
            return sparseIntArray.keyAt(i4);
        }

        int getCachedSpanGroupIndex(int i, int i2) {
            if (!this.mCacheSpanGroupIndices) {
                return getSpanGroupIndex(i, i2);
            }
            int i3 = this.mSpanGroupIndexCache.get(i, -1);
            if (i3 != -1) {
                return i3;
            }
            int spanGroupIndex = getSpanGroupIndex(i, i2);
            this.mSpanGroupIndexCache.put(i, spanGroupIndex);
            return spanGroupIndex;
        }

        int getCachedSpanIndex(int i, int i2) {
            if (!this.mCacheSpanIndices) {
                return getSpanIndex(i, i2);
            }
            int i3 = this.mSpanIndexCache.get(i, -1);
            if (i3 != -1) {
                return i3;
            }
            int spanIndex = getSpanIndex(i, i2);
            this.mSpanIndexCache.put(i, spanIndex);
            return spanIndex;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0043  */
        /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public int getSpanGroupIndex(int i, int i2) {
            int i3;
            int i4;
            int i5;
            int findFirstKeyLessThan;
            if (this.mCacheSpanGroupIndices && (findFirstKeyLessThan = findFirstKeyLessThan(this.mSpanGroupIndexCache, i)) != -1) {
                i3 = this.mSpanGroupIndexCache.get(findFirstKeyLessThan);
                i4 = findFirstKeyLessThan + 1;
                i5 = getCachedSpanIndex(findFirstKeyLessThan, i2) + getSpanSize(findFirstKeyLessThan);
                if (i5 == i2) {
                    i3++;
                }
                int spanSize = getSpanSize(i);
                while (i4 < i) {
                    int spanSize2 = getSpanSize(i4);
                    i5 += spanSize2;
                    if (i5 == i2) {
                        i3++;
                        i5 = 0;
                    } else if (i5 > i2) {
                        i3++;
                        i5 = spanSize2;
                    }
                    i4++;
                }
                return i5 + spanSize <= i2 ? i3 + 1 : i3;
            }
            i3 = 0;
            i4 = 0;
            i5 = 0;
            int spanSize3 = getSpanSize(i);
            while (i4 < i) {
            }
            if (i5 + spanSize3 <= i2) {
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0024  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0033  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x002b -> B:10:0x0030). Please submit an issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x002d -> B:10:0x0030). Please submit an issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x002f -> B:10:0x0030). Please submit an issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public int getSpanIndex(int i, int i2) {
            int i3;
            int i4;
            int spanSize = getSpanSize(i);
            if (spanSize == i2) {
                return 0;
            }
            if (!this.mCacheSpanIndices || (i3 = findFirstKeyLessThan(this.mSpanIndexCache, i)) < 0) {
                i3 = 0;
                i4 = 0;
                if (i3 >= i) {
                    int spanSize2 = getSpanSize(i3);
                    i4 += spanSize2;
                    if (i4 == i2) {
                        i4 = 0;
                    } else if (i4 > i2) {
                        i4 = spanSize2;
                    }
                    i3++;
                    if (i3 >= i) {
                        if (spanSize + i4 > i2) {
                            return 0;
                        }
                        return i4;
                    }
                }
            } else {
                i4 = this.mSpanIndexCache.get(i3) + getSpanSize(i3);
                i3++;
                if (i3 >= i) {
                }
            }
        }

        public abstract int getSpanSize(int i);

        public void invalidateSpanGroupIndexCache() {
            this.mSpanGroupIndexCache.clear();
        }

        public void invalidateSpanIndexCache() {
            this.mSpanIndexCache.clear();
        }

        public boolean isSpanGroupIndexCacheEnabled() {
            return this.mCacheSpanGroupIndices;
        }

        public boolean isSpanIndexCacheEnabled() {
            return this.mCacheSpanIndices;
        }

        public void setSpanGroupIndexCacheEnabled(boolean z) {
            if (!z) {
                this.mSpanGroupIndexCache.clear();
            }
            this.mCacheSpanGroupIndices = z;
        }

        public void setSpanIndexCacheEnabled(boolean z) {
            if (!z) {
                this.mSpanGroupIndexCache.clear();
            }
            this.mCacheSpanIndices = z;
        }
    }

    public GridLayoutManager(Context context, int i) {
        super(context);
        m23877p3(i);
    }

    public GridLayoutManager(Context context, int i, int i2, boolean z) {
        super(context, i2, z);
        m23877p3(i);
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        m23877p3(RecyclerView.LayoutManager.m23602p0(context, attributeSet, i, i2).spanCount);
    }

    /* renamed from: X2 */
    private void m23895X2(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, int i, boolean z) {
        int i2;
        int i3;
        int i4 = 0;
        int i5 = -1;
        if (z) {
            i5 = i;
            i2 = 0;
            i3 = 1;
        } else {
            i2 = i - 1;
            i3 = -1;
        }
        while (i2 != i5) {
            View view = this.f3380N[i2];
            C0658b c0658b = (C0658b) view.getLayoutParams();
            int m23882k3 = m23882k3(c0698v, c0669a0, m23605o0(view));
            c0658b.f3387f = m23882k3;
            c0658b.f3386e = i4;
            i4 += m23882k3;
            i2 += i3;
        }
    }

    /* renamed from: Y2 */
    private void m23894Y2() {
        int m23638U = m23638U();
        for (int i = 0; i < m23638U; i++) {
            C0658b c0658b = (C0658b) m23639T(i).getLayoutParams();
            int m23531l = c0658b.m23531l();
            this.f3381O.put(m23531l, c0658b.m23873G());
            this.f3382P.put(m23531l, c0658b.m23874F());
        }
    }

    /* renamed from: Z2 */
    private void m23893Z2(int i) {
        this.f3379M = m23892a3(this.f3379M, this.f3378L, i);
    }

    /* renamed from: a3 */
    static int[] m23892a3(int[] iArr, int i, int i2) {
        int i3;
        if (iArr == null || iArr.length != i + 1 || iArr[iArr.length - 1] != i2) {
            iArr = new int[i + 1];
        }
        int i4 = 0;
        iArr[0] = 0;
        int i5 = i2 / i;
        int i6 = i2 % i;
        int i7 = 0;
        for (int i8 = 1; i8 <= i; i8++) {
            i4 += i6;
            if (i4 <= 0 || i - i4 >= i6) {
                i3 = i5;
            } else {
                i3 = i5 + 1;
                i4 -= i;
            }
            i7 += i3;
            iArr[i8] = i7;
        }
        return iArr;
    }

    /* renamed from: b3 */
    private void m23891b3() {
        this.f3381O.clear();
        this.f3382P.clear();
    }

    /* renamed from: c3 */
    private int m23890c3(RecyclerView.C0669a0 c0669a0) {
        if (m23638U() != 0 && c0669a0.m23576b() != 0) {
            m23843e2();
            boolean m23872A2 = m23872A2();
            View m23838j2 = m23838j2(!m23872A2, true);
            View m23839i2 = m23839i2(!m23872A2, true);
            if (m23838j2 != null && m23839i2 != null) {
                int cachedSpanGroupIndex = this.f3383Q.getCachedSpanGroupIndex(m23605o0(m23838j2), this.f3378L);
                int cachedSpanGroupIndex2 = this.f3383Q.getCachedSpanGroupIndex(m23605o0(m23839i2), this.f3378L);
                int min = Math.min(cachedSpanGroupIndex, cachedSpanGroupIndex2);
                int max = this.f3401x ? Math.max(0, ((this.f3383Q.getCachedSpanGroupIndex(c0669a0.m23576b() - 1, this.f3378L) + 1) - Math.max(cachedSpanGroupIndex, cachedSpanGroupIndex2)) - 1) : Math.max(0, min);
                if (!m23872A2) {
                    return max;
                }
                return Math.round((max * (Math.abs(this.f3398u.mo23148d(m23839i2) - this.f3398u.mo23145g(m23838j2)) / ((this.f3383Q.getCachedSpanGroupIndex(m23605o0(m23839i2), this.f3378L) - this.f3383Q.getCachedSpanGroupIndex(m23605o0(m23838j2), this.f3378L)) + 1))) + (this.f3398u.mo23139m() - this.f3398u.mo23145g(m23838j2)));
            }
        }
        return 0;
    }

    /* renamed from: d3 */
    private int m23889d3(RecyclerView.C0669a0 c0669a0) {
        if (m23638U() != 0 && c0669a0.m23576b() != 0) {
            m23843e2();
            View m23838j2 = m23838j2(!m23872A2(), true);
            View m23839i2 = m23839i2(!m23872A2(), true);
            if (m23838j2 != null && m23839i2 != null) {
                if (!m23872A2()) {
                    return this.f3383Q.getCachedSpanGroupIndex(c0669a0.m23576b() - 1, this.f3378L) + 1;
                }
                int mo23148d = this.f3398u.mo23148d(m23839i2) - this.f3398u.mo23145g(m23838j2);
                int cachedSpanGroupIndex = this.f3383Q.getCachedSpanGroupIndex(m23605o0(m23838j2), this.f3378L);
                return (int) ((mo23148d / ((this.f3383Q.getCachedSpanGroupIndex(m23605o0(m23839i2), this.f3378L) - cachedSpanGroupIndex) + 1)) * (this.f3383Q.getCachedSpanGroupIndex(c0669a0.m23576b() - 1, this.f3378L) + 1));
            }
        }
        return 0;
    }

    /* renamed from: e3 */
    private void m23888e3(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, LinearLayoutManager.C0660a c0660a, int i) {
        boolean z = i == 1;
        int m23883j3 = m23883j3(c0698v, c0669a0, c0660a.f3405b);
        if (z) {
            while (m23883j3 > 0) {
                int i2 = c0660a.f3405b;
                if (i2 <= 0) {
                    return;
                }
                int i3 = i2 - 1;
                c0660a.f3405b = i3;
                m23883j3 = m23883j3(c0698v, c0669a0, i3);
            }
            return;
        }
        int m23576b = c0669a0.m23576b() - 1;
        int i4 = c0660a.f3405b;
        while (i4 < m23576b) {
            int i5 = i4 + 1;
            int m23883j32 = m23883j3(c0698v, c0669a0, i5);
            if (m23883j32 <= m23883j3) {
                break;
            }
            i4 = i5;
            m23883j3 = m23883j32;
        }
        c0660a.f3405b = i4;
    }

    /* renamed from: f3 */
    private void m23887f3() {
        View[] viewArr = this.f3380N;
        if (viewArr == null || viewArr.length != this.f3378L) {
            this.f3380N = new View[this.f3378L];
        }
    }

    /* renamed from: i3 */
    private int m23884i3(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, int i) {
        if (!c0669a0.m23573e()) {
            return this.f3383Q.getCachedSpanGroupIndex(i, this.f3378L);
        }
        int m23500f = c0698v.m23500f(i);
        if (m23500f != -1) {
            return this.f3383Q.getCachedSpanGroupIndex(m23500f, this.f3378L);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i);
        return 0;
    }

    /* renamed from: j3 */
    private int m23883j3(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, int i) {
        if (!c0669a0.m23573e()) {
            return this.f3383Q.getCachedSpanIndex(i, this.f3378L);
        }
        int i2 = this.f3382P.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int m23500f = c0698v.m23500f(i);
        if (m23500f != -1) {
            return this.f3383Q.getCachedSpanIndex(m23500f, this.f3378L);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 0;
    }

    /* renamed from: k3 */
    private int m23882k3(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, int i) {
        if (!c0669a0.m23573e()) {
            return this.f3383Q.getSpanSize(i);
        }
        int i2 = this.f3381O.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int m23500f = c0698v.m23500f(i);
        if (m23500f != -1) {
            return this.f3383Q.getSpanSize(m23500f);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 1;
    }

    /* renamed from: m3 */
    private void m23880m3(float f, int i) {
        m23893Z2(Math.max(Math.round(f * this.f3378L), i));
    }

    /* renamed from: n3 */
    private void m23879n3(View view, int i, boolean z) {
        int i2;
        int i3;
        C0658b c0658b = (C0658b) view.getLayoutParams();
        Rect rect = c0658b.f3579b;
        int i4 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) c0658b).topMargin + ((ViewGroup.MarginLayoutParams) c0658b).bottomMargin;
        int i5 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) c0658b).leftMargin + ((ViewGroup.MarginLayoutParams) c0658b).rightMargin;
        int m23886g3 = m23886g3(c0658b.f3386e, c0658b.f3387f);
        if (this.f3396s == 1) {
            i3 = RecyclerView.LayoutManager.m23635V(m23886g3, i, i5, ((ViewGroup.MarginLayoutParams) c0658b).width, false);
            i2 = RecyclerView.LayoutManager.m23635V(this.f3398u.mo23138n(), m23617i0(), i4, ((ViewGroup.MarginLayoutParams) c0658b).height, true);
        } else {
            int m23635V = RecyclerView.LayoutManager.m23635V(m23886g3, i, i4, ((ViewGroup.MarginLayoutParams) c0658b).height, false);
            int m23635V2 = RecyclerView.LayoutManager.m23635V(this.f3398u.mo23138n(), m23585w0(), i5, ((ViewGroup.MarginLayoutParams) c0658b).width, true);
            i2 = m23635V;
            i3 = m23635V2;
        }
        m23878o3(view, i3, i2, z);
    }

    /* renamed from: o3 */
    private void m23878o3(View view, int i, int i2, boolean z) {
        RecyclerView.C0691p c0691p = (RecyclerView.C0691p) view.getLayoutParams();
        if (z ? m23640S1(view, i, i2, c0691p) : m23644Q1(view, i, i2, c0691p)) {
            view.measure(i, i2);
        }
    }

    /* renamed from: r3 */
    private void m23875r3() {
        int m23618h0;
        int paddingTop;
        if (m23823y2() == 1) {
            m23618h0 = m23587v0() - getPaddingRight();
            paddingTop = getPaddingLeft();
        } else {
            m23618h0 = m23618h0() - getPaddingBottom();
            paddingTop = getPaddingTop();
        }
        m23893Z2(m23618h0 - paddingTop);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x009f, code lost:
        r21.f3410b = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a1, code lost:
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v19 */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: B2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void mo23871B2(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, LinearLayoutManager.C0662c c0662c, LinearLayoutManager.C0661b c0661b) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int mo23146f;
        int m23635V;
        int i8;
        View m23812d;
        int mo23140l = this.f3398u.mo23140l();
        ?? r5 = 0;
        boolean z = mo23140l != 1073741824;
        int i9 = m23638U() > 0 ? this.f3379M[this.f3378L] : 0;
        if (z) {
            m23875r3();
        }
        boolean z2 = c0662c.f3417e == 1;
        int i10 = this.f3378L;
        if (!z2) {
            i10 = m23883j3(c0698v, c0669a0, c0662c.f3416d) + m23882k3(c0698v, c0669a0, c0662c.f3416d);
        }
        int i11 = 0;
        while (i11 < this.f3378L && c0662c.m23813c(c0669a0) && i10 > 0) {
            int i12 = c0662c.f3416d;
            int m23882k3 = m23882k3(c0698v, c0669a0, i12);
            if (m23882k3 > this.f3378L) {
                throw new IllegalArgumentException("Item at position " + i12 + " requires " + m23882k3 + " spans but GridLayoutManager has only " + this.f3378L + " spans.");
            }
            i10 -= m23882k3;
            if (i10 < 0 || (m23812d = c0662c.m23812d(c0698v)) == null) {
                break;
            }
            this.f3380N[i11] = m23812d;
            i11++;
        }
        float f = 0.0f;
        m23895X2(c0698v, c0669a0, i11, z2);
        int i13 = 0;
        int i14 = 0;
        while (i13 < i11) {
            View view = this.f3380N[i13];
            if (c0662c.f3424l == null) {
                if (z2) {
                    m23606o(view);
                } else {
                    m23603p(view, r5);
                }
            } else if (z2) {
                m23610m(view);
            } else {
                int i15 = r5 == true ? 1 : 0;
                int i16 = r5 == true ? 1 : 0;
                m23608n(view, i15);
            }
            m23590u(view, this.f3384R);
            m23879n3(view, mo23140l, r5);
            int mo23147e = this.f3398u.mo23147e(view);
            if (mo23147e > i14) {
                i14 = mo23147e;
            }
            float mo23146f2 = (this.f3398u.mo23146f(view) * 1.0f) / ((C0658b) view.getLayoutParams()).f3387f;
            if (mo23146f2 > f) {
                f = mo23146f2;
            }
            i13++;
            r5 = 0;
        }
        if (z) {
            m23880m3(f, i9);
            i14 = 0;
            for (int i17 = 0; i17 < i11; i17++) {
                View view2 = this.f3380N[i17];
                m23879n3(view2, 1073741824, true);
                int mo23147e2 = this.f3398u.mo23147e(view2);
                if (mo23147e2 > i14) {
                    i14 = mo23147e2;
                }
            }
        }
        for (int i18 = 0; i18 < i11; i18++) {
            View view3 = this.f3380N[i18];
            if (this.f3398u.mo23147e(view3) != i14) {
                C0658b c0658b = (C0658b) view3.getLayoutParams();
                Rect rect = c0658b.f3579b;
                int i19 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) c0658b).topMargin + ((ViewGroup.MarginLayoutParams) c0658b).bottomMargin;
                int i20 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) c0658b).leftMargin + ((ViewGroup.MarginLayoutParams) c0658b).rightMargin;
                int m23886g3 = m23886g3(c0658b.f3386e, c0658b.f3387f);
                if (this.f3396s == 1) {
                    i8 = RecyclerView.LayoutManager.m23635V(m23886g3, 1073741824, i20, ((ViewGroup.MarginLayoutParams) c0658b).width, false);
                    m23635V = View.MeasureSpec.makeMeasureSpec(i14 - i19, 1073741824);
                } else {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i14 - i20, 1073741824);
                    m23635V = RecyclerView.LayoutManager.m23635V(m23886g3, 1073741824, i19, ((ViewGroup.MarginLayoutParams) c0658b).height, false);
                    i8 = makeMeasureSpec;
                }
                m23878o3(view3, i8, m23635V, true);
            }
        }
        int i21 = 0;
        c0661b.f3409a = i14;
        if (this.f3396s == 1) {
            if (c0662c.f3418f == -1) {
                i3 = c0662c.f3414b;
                i4 = i3 - i14;
            } else {
                int i22 = c0662c.f3414b;
                i4 = i22;
                i3 = i14 + i22;
            }
            i = 0;
            i2 = 0;
        } else if (c0662c.f3418f == -1) {
            int i23 = c0662c.f3414b;
            i2 = i23 - i14;
            i4 = 0;
            i = i23;
            i3 = 0;
        } else {
            int i24 = c0662c.f3414b;
            i = i14 + i24;
            i2 = i24;
            i3 = 0;
            i4 = 0;
        }
        while (i21 < i11) {
            View view4 = this.f3380N[i21];
            C0658b c0658b2 = (C0658b) view4.getLayoutParams();
            if (this.f3396s == 1) {
                if (m23822z2()) {
                    int paddingLeft = getPaddingLeft() + this.f3379M[this.f3378L - c0658b2.f3386e];
                    mo23146f = i3;
                    i6 = paddingLeft;
                    i7 = paddingLeft - this.f3398u.mo23146f(view4);
                } else {
                    int paddingLeft2 = getPaddingLeft() + this.f3379M[c0658b2.f3386e];
                    mo23146f = i3;
                    i7 = paddingLeft2;
                    i6 = this.f3398u.mo23146f(view4) + paddingLeft2;
                }
                i5 = i4;
            } else {
                int paddingTop = getPaddingTop() + this.f3379M[c0658b2.f3386e];
                i5 = paddingTop;
                i6 = i;
                i7 = i2;
                mo23146f = this.f3398u.mo23146f(view4) + paddingTop;
            }
            m23660I0(view4, i7, i5, i6, mo23146f);
            if (c0658b2.m23533D() || c0658b2.m23534C()) {
                c0661b.f3411c = true;
            }
            c0661b.f3412d |= view4.hasFocusable();
            i21++;
            i3 = mo23146f;
            i = i6;
            i2 = i7;
            i4 = i5;
        }
        Arrays.fill(this.f3380N, (Object) null);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: C */
    public int mo10737C(RecyclerView.C0669a0 c0669a0) {
        return this.f3385S ? m23890c3(c0669a0) : super.mo10737C(c0669a0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: D */
    public int mo10735D(RecyclerView.C0669a0 c0669a0) {
        return this.f3385S ? m23889d3(c0669a0) : super.mo10735D(c0669a0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: D2 */
    public void mo23869D2(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, LinearLayoutManager.C0660a c0660a, int i) {
        super.mo23869D2(c0698v, c0669a0, c0660a, i);
        m23875r3();
        if (c0669a0.m23576b() > 0 && !c0669a0.m23573e()) {
            m23888e3(c0698v, c0669a0, c0660a, i);
        }
        m23887f3();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: F */
    public int mo10730F(RecyclerView.C0669a0 c0669a0) {
        return this.f3385S ? m23890c3(c0669a0) : super.mo10730F(c0669a0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: G */
    public int mo10728G(RecyclerView.C0669a0 c0669a0) {
        return this.f3385S ? m23889d3(c0669a0) : super.mo10728G(c0669a0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: G1 */
    public int mo5196G1(int i, RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        m23875r3();
        m23887f3();
        return super.mo5196G1(i, c0698v, c0669a0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: I1 */
    public int mo5195I1(int i, RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        m23875r3();
        m23887f3();
        return super.mo5195I1(i, c0698v, c0669a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: N1 */
    public void mo23438N1(Rect rect, int i, int i2) {
        int m23581y;
        int m23581y2;
        if (this.f3379M == null) {
            super.mo23438N1(rect, i, i2);
        }
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.f3396s == 1) {
            m23581y2 = RecyclerView.LayoutManager.m23581y(i2, rect.height() + paddingTop, m23609m0());
            int[] iArr = this.f3379M;
            m23581y = RecyclerView.LayoutManager.m23581y(i, iArr[iArr.length - 1] + paddingLeft, m23607n0());
        } else {
            m23581y = RecyclerView.LayoutManager.m23581y(i, rect.width() + paddingLeft, m23607n0());
            int[] iArr2 = this.f3379M;
            m23581y2 = RecyclerView.LayoutManager.m23581y(i2, iArr2[iArr2.length - 1] + paddingTop, m23609m0());
        }
        m23650M1(m23581y, m23581y2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: O */
    public RecyclerView.C0691p mo5276O() {
        return this.f3396s == 0 ? new C0658b(-2, -1) : new C0658b(-1, -2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: O2 */
    public void mo23858O2(boolean z) {
        if (!z) {
            super.mo23858O2(false);
            return;
        }
        throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: P */
    public RecyclerView.C0691p mo10718P(Context context, AttributeSet attributeSet) {
        return new C0658b(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: Q */
    public RecyclerView.C0691p mo23434Q(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0658b((ViewGroup.MarginLayoutParams) layoutParams) : new C0658b(layoutParams);
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x00d6, code lost:
        if (r13 == (r2 > r15)) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x00f6, code lost:
        if (r13 == r11) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0107  */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: S0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View mo23431S0(View view, int i, RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        int m23638U;
        int i2;
        int i3;
        View view2;
        View view3;
        int i4;
        int i5;
        boolean z;
        int i6;
        int i7;
        RecyclerView.C0698v c0698v2 = c0698v;
        RecyclerView.C0669a0 c0669a02 = c0669a0;
        View m23651M = m23651M(view);
        View view4 = null;
        if (m23651M == null) {
            return null;
        }
        C0658b c0658b = (C0658b) m23651M.getLayoutParams();
        int i8 = c0658b.f3386e;
        int i9 = c0658b.f3387f + i8;
        if (super.mo23431S0(view, i, c0698v, c0669a0) == null) {
            return null;
        }
        if ((m23845c2(i) == 1) != this.f3401x) {
            i2 = m23638U() - 1;
            m23638U = -1;
            i3 = -1;
        } else {
            m23638U = m23638U();
            i2 = 0;
            i3 = 1;
        }
        boolean z2 = this.f3396s == 1 && m23822z2();
        int m23884i3 = m23884i3(c0698v2, c0669a02, i2);
        int i10 = i2;
        int i11 = 0;
        int i12 = -1;
        int i13 = -1;
        int i14 = 0;
        View view5 = null;
        while (i10 != m23638U) {
            int m23884i32 = m23884i3(c0698v2, c0669a02, i10);
            View m23639T = m23639T(i10);
            if (m23639T == m23651M) {
                break;
            }
            if (!m23639T.hasFocusable() || m23884i32 == m23884i3) {
                C0658b c0658b2 = (C0658b) m23639T.getLayoutParams();
                int i15 = c0658b2.f3386e;
                view2 = m23651M;
                int i16 = c0658b2.f3387f + i15;
                if (m23639T.hasFocusable() && i15 == i8 && i16 == i9) {
                    return m23639T;
                }
                if ((!m23639T.hasFocusable() || view4 != null) && (m23639T.hasFocusable() || view5 != null)) {
                    view3 = view5;
                    int min = Math.min(i16, i9) - Math.max(i15, i8);
                    if (m23639T.hasFocusable()) {
                        if (min <= i11) {
                            if (min == i11) {
                            }
                        }
                    } else if (view4 == null) {
                        i4 = i11;
                        i5 = m23638U;
                        z = true;
                        if (m23664G0(m23639T, false, true)) {
                            i6 = i14;
                            if (min > i6) {
                                i7 = i13;
                                if (z) {
                                    if (m23639T.hasFocusable()) {
                                        i12 = c0658b2.f3386e;
                                        i13 = i7;
                                        i14 = i6;
                                        view5 = view3;
                                        view4 = m23639T;
                                        i11 = Math.min(i16, i9) - Math.max(i15, i8);
                                    } else {
                                        int i17 = c0658b2.f3386e;
                                        i14 = Math.min(i16, i9) - Math.max(i15, i8);
                                        i13 = i17;
                                        i11 = i4;
                                        view5 = m23639T;
                                    }
                                    i10 += i3;
                                    c0698v2 = c0698v;
                                    c0669a02 = c0669a0;
                                    m23651M = view2;
                                    m23638U = i5;
                                }
                            } else {
                                if (min == i6) {
                                    i7 = i13;
                                    if (i15 <= i7) {
                                        z = false;
                                    }
                                } else {
                                    i7 = i13;
                                }
                                z = false;
                                if (z) {
                                }
                            }
                        }
                        i7 = i13;
                        i6 = i14;
                        z = false;
                        if (z) {
                        }
                    }
                    i4 = i11;
                    i5 = m23638U;
                    i7 = i13;
                    i6 = i14;
                    z = false;
                    if (z) {
                    }
                } else {
                    view3 = view5;
                }
                i4 = i11;
                i5 = m23638U;
                i7 = i13;
                i6 = i14;
                z = true;
                if (z) {
                }
            } else if (view4 != null) {
                break;
            } else {
                view2 = m23651M;
                view3 = view5;
                i4 = i11;
                i5 = m23638U;
                i7 = i13;
                i6 = i14;
            }
            i13 = i7;
            i14 = i6;
            i11 = i4;
            view5 = view3;
            i10 += i3;
            c0698v2 = c0698v;
            c0669a02 = c0669a0;
            m23651M = view2;
            m23638U = i5;
        }
        return view4 != null ? view4 : view5;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: W1 */
    public boolean mo23425W1() {
        return this.f3391D == null && !this.f3377K;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: Y */
    public int mo23629Y(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        if (this.f3396s == 1) {
            return this.f3378L;
        }
        if (c0669a0.m23576b() >= 1) {
            return m23884i3(c0698v, c0669a0, c0669a0.m23576b() - 1) + 1;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: Y0 */
    public void mo23628Y0(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, View view, C1116c c1116c) {
        int i;
        int m23874F;
        int m23873G;
        boolean z;
        boolean z2;
        int i2;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof C0658b)) {
            super.m23630X0(view, c1116c);
            return;
        }
        C0658b c0658b = (C0658b) layoutParams;
        int m23884i3 = m23884i3(c0698v, c0669a0, c0658b.m23531l());
        if (this.f3396s == 0) {
            i2 = c0658b.m23874F();
            i = c0658b.m23873G();
            m23873G = 1;
            z = false;
            z2 = false;
            m23874F = m23884i3;
        } else {
            i = 1;
            m23874F = c0658b.m23874F();
            m23873G = c0658b.m23873G();
            z = false;
            z2 = false;
            i2 = m23884i3;
        }
        c1116c.m21709f0(C1116c.C1119c.m21662a(i2, i, m23874F, m23873G, z, z2));
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: Y1 */
    void mo23849Y1(RecyclerView.C0669a0 c0669a0, LinearLayoutManager.C0662c c0662c, RecyclerView.LayoutManager.AbstractC0667c abstractC0667c) {
        int i = this.f3378L;
        for (int i2 = 0; i2 < this.f3378L && c0662c.m23813c(c0669a0) && i > 0; i2++) {
            int i3 = c0662c.f3416d;
            abstractC0667c.mo23189a(i3, Math.max(0, c0662c.f3419g));
            i -= this.f3383Q.getSpanSize(i3);
            c0662c.f3416d += c0662c.f3417e;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: a1 */
    public void mo10701a1(RecyclerView recyclerView, int i, int i2) {
        this.f3383Q.invalidateSpanIndexCache();
        this.f3383Q.invalidateSpanGroupIndexCache();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: b1 */
    public void mo23415b1(RecyclerView recyclerView) {
        this.f3383Q.invalidateSpanIndexCache();
        this.f3383Q.invalidateSpanGroupIndexCache();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: c1 */
    public void mo10698c1(RecyclerView recyclerView, int i, int i2, int i3) {
        this.f3383Q.invalidateSpanIndexCache();
        this.f3383Q.invalidateSpanGroupIndexCache();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: d1 */
    public void mo10696d1(RecyclerView recyclerView, int i, int i2) {
        this.f3383Q.invalidateSpanIndexCache();
        this.f3383Q.invalidateSpanGroupIndexCache();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: f1 */
    public void mo10692f1(RecyclerView recyclerView, int i, int i2, Object obj) {
        this.f3383Q.invalidateSpanIndexCache();
        this.f3383Q.invalidateSpanGroupIndexCache();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: g1 */
    public void mo5188g1(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        if (c0669a0.m23573e()) {
            m23894Y2();
        }
        super.mo5188g1(c0698v, c0669a0);
        m23891b3();
    }

    /* renamed from: g3 */
    int m23886g3(int i, int i2) {
        if (this.f3396s != 1 || !m23822z2()) {
            int[] iArr = this.f3379M;
            return iArr[i2 + i] - iArr[i];
        }
        int[] iArr2 = this.f3379M;
        int i3 = this.f3378L;
        return iArr2[i3 - i] - iArr2[(i3 - i) - i2];
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: h1 */
    public void mo10689h1(RecyclerView.C0669a0 c0669a0) {
        super.mo10689h1(c0669a0);
        this.f3377K = false;
    }

    /* renamed from: h3 */
    public int m23885h3() {
        return this.f3378L;
    }

    /* renamed from: l3 */
    public AbstractC0659c m23881l3() {
        return this.f3383Q;
    }

    /* renamed from: p3 */
    public void m23877p3(int i) {
        if (i == this.f3378L) {
            return;
        }
        this.f3377K = true;
        if (i >= 1) {
            this.f3378L = i;
            this.f3383Q.invalidateSpanIndexCache();
            m23669D1();
            return;
        }
        throw new IllegalArgumentException("Span count should be at least 1. Provided " + i);
    }

    /* renamed from: q3 */
    public void m23876q3(AbstractC0659c abstractC0659c) {
        this.f3383Q = abstractC0659c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: r0 */
    public int mo23598r0(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        if (this.f3396s == 0) {
            return this.f3378L;
        }
        if (c0669a0.m23576b() >= 1) {
            return m23884i3(c0698v, c0669a0, c0669a0.m23576b() - 1) + 1;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: s2 */
    View mo23829s2(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, boolean z, boolean z2) {
        int i;
        int m23638U = m23638U();
        int i2 = -1;
        int i3 = 1;
        if (z2) {
            i = m23638U() - 1;
            i3 = -1;
        } else {
            i2 = m23638U;
            i = 0;
        }
        int m23576b = c0669a0.m23576b();
        m23843e2();
        int mo23139m = this.f3398u.mo23139m();
        int mo23143i = this.f3398u.mo23143i();
        View view = null;
        View view2 = null;
        while (i != i2) {
            View m23639T = m23639T(i);
            int m23605o0 = m23605o0(m23639T);
            if (m23605o0 >= 0 && m23605o0 < m23576b && m23883j3(c0698v, c0669a0, m23605o0) == 0) {
                if (((RecyclerView.C0691p) m23639T.getLayoutParams()).m23533D()) {
                    if (view2 == null) {
                        view2 = m23639T;
                    }
                } else if (this.f3398u.mo23145g(m23639T) < mo23143i && this.f3398u.mo23148d(m23639T) >= mo23139m) {
                    return m23639T;
                } else {
                    if (view == null) {
                        view = m23639T;
                    }
                }
            }
            i += i3;
        }
        return view != null ? view : view2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: x */
    public boolean mo10670x(RecyclerView.C0691p c0691p) {
        return c0691p instanceof C0658b;
    }
}
