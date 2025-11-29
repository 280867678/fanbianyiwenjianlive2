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
import p006b.p028g.p038l.p039f0.C1124c;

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
        public int m24909F() {
            return this.f3386e;
        }

        /* renamed from: G */
        public int m24908G() {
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
        m24912p3(i);
    }

    public GridLayoutManager(Context context, int i, int i2, boolean z) {
        super(context, i2, z);
        m24912p3(i);
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        m24912p3(RecyclerView.LayoutManager.m24636p0(context, attributeSet, i, i2).spanCount);
    }

    /* renamed from: X2 */
    private void m24930X2(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, int i, boolean z) {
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
            int m24917k3 = m24917k3(c0698v, c0669a0, m24639o0(view));
            c0658b.f3387f = m24917k3;
            c0658b.f3386e = i4;
            i4 += m24917k3;
            i2 += i3;
        }
    }

    /* renamed from: Y2 */
    private void m24929Y2() {
        int m24672U = m24672U();
        for (int i = 0; i < m24672U; i++) {
            C0658b c0658b = (C0658b) m24673T(i).getLayoutParams();
            int m24565n = c0658b.m24565n();
            this.f3381O.put(m24565n, c0658b.m24908G());
            this.f3382P.put(m24565n, c0658b.m24909F());
        }
    }

    /* renamed from: Z2 */
    private void m24928Z2(int i) {
        this.f3379M = m24927a3(this.f3379M, this.f3378L, i);
    }

    /* renamed from: a3 */
    static int[] m24927a3(int[] iArr, int i, int i2) {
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
    private void m24926b3() {
        this.f3381O.clear();
        this.f3382P.clear();
    }

    /* renamed from: c3 */
    private int m24925c3(RecyclerView.C0669a0 c0669a0) {
        if (m24672U() != 0 && c0669a0.m24610b() != 0) {
            m24878e2();
            boolean m24907A2 = m24907A2();
            View m24873j2 = m24873j2(!m24907A2, true);
            View m24874i2 = m24874i2(!m24907A2, true);
            if (m24873j2 != null && m24874i2 != null) {
                int cachedSpanGroupIndex = this.f3383Q.getCachedSpanGroupIndex(m24639o0(m24873j2), this.f3378L);
                int cachedSpanGroupIndex2 = this.f3383Q.getCachedSpanGroupIndex(m24639o0(m24874i2), this.f3378L);
                int min = Math.min(cachedSpanGroupIndex, cachedSpanGroupIndex2);
                int max = this.f3401x ? Math.max(0, ((this.f3383Q.getCachedSpanGroupIndex(c0669a0.m24610b() - 1, this.f3378L) + 1) - Math.max(cachedSpanGroupIndex, cachedSpanGroupIndex2)) - 1) : Math.max(0, min);
                if (!m24907A2) {
                    return max;
                }
                return Math.round((max * (Math.abs(this.f3398u.mo24150d(m24874i2) - this.f3398u.mo24147g(m24873j2)) / ((this.f3383Q.getCachedSpanGroupIndex(m24639o0(m24874i2), this.f3378L) - this.f3383Q.getCachedSpanGroupIndex(m24639o0(m24873j2), this.f3378L)) + 1))) + (this.f3398u.mo24141m() - this.f3398u.mo24147g(m24873j2)));
            }
        }
        return 0;
    }

    /* renamed from: d3 */
    private int m24924d3(RecyclerView.C0669a0 c0669a0) {
        if (m24672U() != 0 && c0669a0.m24610b() != 0) {
            m24878e2();
            View m24873j2 = m24873j2(!m24907A2(), true);
            View m24874i2 = m24874i2(!m24907A2(), true);
            if (m24873j2 != null && m24874i2 != null) {
                if (!m24907A2()) {
                    return this.f3383Q.getCachedSpanGroupIndex(c0669a0.m24610b() - 1, this.f3378L) + 1;
                }
                int mo24150d = this.f3398u.mo24150d(m24874i2) - this.f3398u.mo24147g(m24873j2);
                int cachedSpanGroupIndex = this.f3383Q.getCachedSpanGroupIndex(m24639o0(m24873j2), this.f3378L);
                return (int) ((mo24150d / ((this.f3383Q.getCachedSpanGroupIndex(m24639o0(m24874i2), this.f3378L) - cachedSpanGroupIndex) + 1)) * (this.f3383Q.getCachedSpanGroupIndex(c0669a0.m24610b() - 1, this.f3378L) + 1));
            }
        }
        return 0;
    }

    /* renamed from: e3 */
    private void m24923e3(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, LinearLayoutManager.C0660a c0660a, int i) {
        boolean z = i == 1;
        int m24918j3 = m24918j3(c0698v, c0669a0, c0660a.f3405b);
        if (z) {
            while (m24918j3 > 0) {
                int i2 = c0660a.f3405b;
                if (i2 <= 0) {
                    return;
                }
                int i3 = i2 - 1;
                c0660a.f3405b = i3;
                m24918j3 = m24918j3(c0698v, c0669a0, i3);
            }
            return;
        }
        int m24610b = c0669a0.m24610b() - 1;
        int i4 = c0660a.f3405b;
        while (i4 < m24610b) {
            int i5 = i4 + 1;
            int m24918j32 = m24918j3(c0698v, c0669a0, i5);
            if (m24918j32 <= m24918j3) {
                break;
            }
            i4 = i5;
            m24918j3 = m24918j32;
        }
        c0660a.f3405b = i4;
    }

    /* renamed from: f3 */
    private void m24922f3() {
        View[] viewArr = this.f3380N;
        if (viewArr == null || viewArr.length != this.f3378L) {
            this.f3380N = new View[this.f3378L];
        }
    }

    /* renamed from: i3 */
    private int m24919i3(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, int i) {
        if (!c0669a0.m24607e()) {
            return this.f3383Q.getCachedSpanGroupIndex(i, this.f3378L);
        }
        int m24534f = c0698v.m24534f(i);
        if (m24534f != -1) {
            return this.f3383Q.getCachedSpanGroupIndex(m24534f, this.f3378L);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i);
        return 0;
    }

    /* renamed from: j3 */
    private int m24918j3(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, int i) {
        if (!c0669a0.m24607e()) {
            return this.f3383Q.getCachedSpanIndex(i, this.f3378L);
        }
        int i2 = this.f3382P.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int m24534f = c0698v.m24534f(i);
        if (m24534f != -1) {
            return this.f3383Q.getCachedSpanIndex(m24534f, this.f3378L);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 0;
    }

    /* renamed from: k3 */
    private int m24917k3(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, int i) {
        if (!c0669a0.m24607e()) {
            return this.f3383Q.getSpanSize(i);
        }
        int i2 = this.f3381O.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int m24534f = c0698v.m24534f(i);
        if (m24534f != -1) {
            return this.f3383Q.getSpanSize(m24534f);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 1;
    }

    /* renamed from: m3 */
    private void m24915m3(float f, int i) {
        m24928Z2(Math.max(Math.round(f * this.f3378L), i));
    }

    /* renamed from: n3 */
    private void m24914n3(View view, int i, boolean z) {
        int i2;
        int i3;
        C0658b c0658b = (C0658b) view.getLayoutParams();
        Rect rect = c0658b.f3579b;
        int i4 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) c0658b).topMargin + ((ViewGroup.MarginLayoutParams) c0658b).bottomMargin;
        int i5 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) c0658b).leftMargin + ((ViewGroup.MarginLayoutParams) c0658b).rightMargin;
        int m24921g3 = m24921g3(c0658b.f3386e, c0658b.f3387f);
        if (this.f3396s == 1) {
            i3 = RecyclerView.LayoutManager.m24669V(m24921g3, i, i5, ((ViewGroup.MarginLayoutParams) c0658b).width, false);
            i2 = RecyclerView.LayoutManager.m24669V(this.f3398u.mo24140n(), m24651i0(), i4, ((ViewGroup.MarginLayoutParams) c0658b).height, true);
        } else {
            int m24669V = RecyclerView.LayoutManager.m24669V(m24921g3, i, i4, ((ViewGroup.MarginLayoutParams) c0658b).height, false);
            int m24669V2 = RecyclerView.LayoutManager.m24669V(this.f3398u.mo24140n(), m24619w0(), i5, ((ViewGroup.MarginLayoutParams) c0658b).width, true);
            i2 = m24669V;
            i3 = m24669V2;
        }
        m24913o3(view, i3, i2, z);
    }

    /* renamed from: o3 */
    private void m24913o3(View view, int i, int i2, boolean z) {
        RecyclerView.C0691p c0691p = (RecyclerView.C0691p) view.getLayoutParams();
        if (z ? m24674S1(view, i, i2, c0691p) : m24678Q1(view, i, i2, c0691p)) {
            view.measure(i, i2);
        }
    }

    /* renamed from: r3 */
    private void m24910r3() {
        int m24652h0;
        int paddingTop;
        if (m24858y2() == 1) {
            m24652h0 = m24621v0() - getPaddingRight();
            paddingTop = getPaddingLeft();
        } else {
            m24652h0 = m24652h0() - getPaddingBottom();
            paddingTop = getPaddingTop();
        }
        m24928Z2(m24652h0 - paddingTop);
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
    void mo24906B2(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, LinearLayoutManager.C0662c c0662c, LinearLayoutManager.C0661b c0661b) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int mo24148f;
        int m24669V;
        int i8;
        View m24847d;
        int mo24142l = this.f3398u.mo24142l();
        ?? r5 = 0;
        boolean z = mo24142l != 1073741824;
        int i9 = m24672U() > 0 ? this.f3379M[this.f3378L] : 0;
        if (z) {
            m24910r3();
        }
        boolean z2 = c0662c.f3417e == 1;
        int i10 = this.f3378L;
        if (!z2) {
            i10 = m24918j3(c0698v, c0669a0, c0662c.f3416d) + m24917k3(c0698v, c0669a0, c0662c.f3416d);
        }
        int i11 = 0;
        while (i11 < this.f3378L && c0662c.m24848c(c0669a0) && i10 > 0) {
            int i12 = c0662c.f3416d;
            int m24917k3 = m24917k3(c0698v, c0669a0, i12);
            if (m24917k3 > this.f3378L) {
                throw new IllegalArgumentException("Item at position " + i12 + " requires " + m24917k3 + " spans but GridLayoutManager has only " + this.f3378L + " spans.");
            }
            i10 -= m24917k3;
            if (i10 < 0 || (m24847d = c0662c.m24847d(c0698v)) == null) {
                break;
            }
            this.f3380N[i11] = m24847d;
            i11++;
        }
        float f = 0.0f;
        m24930X2(c0698v, c0669a0, i11, z2);
        int i13 = 0;
        int i14 = 0;
        while (i13 < i11) {
            View view = this.f3380N[i13];
            if (c0662c.f3424l == null) {
                if (z2) {
                    m24640o(view);
                } else {
                    m24637p(view, r5);
                }
            } else if (z2) {
                m24644m(view);
            } else {
                int i15 = r5 == true ? 1 : 0;
                int i16 = r5 == true ? 1 : 0;
                m24642n(view, i15);
            }
            m24624u(view, this.f3384R);
            m24914n3(view, mo24142l, r5);
            int mo24149e = this.f3398u.mo24149e(view);
            if (mo24149e > i14) {
                i14 = mo24149e;
            }
            float mo24148f2 = (this.f3398u.mo24148f(view) * 1.0f) / ((C0658b) view.getLayoutParams()).f3387f;
            if (mo24148f2 > f) {
                f = mo24148f2;
            }
            i13++;
            r5 = 0;
        }
        if (z) {
            m24915m3(f, i9);
            i14 = 0;
            for (int i17 = 0; i17 < i11; i17++) {
                View view2 = this.f3380N[i17];
                m24914n3(view2, 1073741824, true);
                int mo24149e2 = this.f3398u.mo24149e(view2);
                if (mo24149e2 > i14) {
                    i14 = mo24149e2;
                }
            }
        }
        for (int i18 = 0; i18 < i11; i18++) {
            View view3 = this.f3380N[i18];
            if (this.f3398u.mo24149e(view3) != i14) {
                C0658b c0658b = (C0658b) view3.getLayoutParams();
                Rect rect = c0658b.f3579b;
                int i19 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) c0658b).topMargin + ((ViewGroup.MarginLayoutParams) c0658b).bottomMargin;
                int i20 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) c0658b).leftMargin + ((ViewGroup.MarginLayoutParams) c0658b).rightMargin;
                int m24921g3 = m24921g3(c0658b.f3386e, c0658b.f3387f);
                if (this.f3396s == 1) {
                    i8 = RecyclerView.LayoutManager.m24669V(m24921g3, 1073741824, i20, ((ViewGroup.MarginLayoutParams) c0658b).width, false);
                    m24669V = View.MeasureSpec.makeMeasureSpec(i14 - i19, 1073741824);
                } else {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i14 - i20, 1073741824);
                    m24669V = RecyclerView.LayoutManager.m24669V(m24921g3, 1073741824, i19, ((ViewGroup.MarginLayoutParams) c0658b).height, false);
                    i8 = makeMeasureSpec;
                }
                m24913o3(view3, i8, m24669V, true);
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
                if (m24857z2()) {
                    int paddingLeft = getPaddingLeft() + this.f3379M[this.f3378L - c0658b2.f3386e];
                    mo24148f = i3;
                    i6 = paddingLeft;
                    i7 = paddingLeft - this.f3398u.mo24148f(view4);
                } else {
                    int paddingLeft2 = getPaddingLeft() + this.f3379M[c0658b2.f3386e];
                    mo24148f = i3;
                    i7 = paddingLeft2;
                    i6 = this.f3398u.mo24148f(view4) + paddingLeft2;
                }
                i5 = i4;
            } else {
                int paddingTop = getPaddingTop() + this.f3379M[c0658b2.f3386e];
                i5 = paddingTop;
                i6 = i;
                i7 = i2;
                mo24148f = this.f3398u.mo24148f(view4) + paddingTop;
            }
            m24694I0(view4, i7, i5, i6, mo24148f);
            if (c0658b2.m24567D() || c0658b2.m24568C()) {
                c0661b.f3411c = true;
            }
            c0661b.f3412d |= view4.hasFocusable();
            i21++;
            i3 = mo24148f;
            i = i6;
            i2 = i7;
            i4 = i5;
        }
        Arrays.fill(this.f3380N, (Object) null);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: C */
    public int mo11647C(RecyclerView.C0669a0 c0669a0) {
        return this.f3385S ? m24925c3(c0669a0) : super.mo11647C(c0669a0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: D */
    public int mo11645D(RecyclerView.C0669a0 c0669a0) {
        return this.f3385S ? m24924d3(c0669a0) : super.mo11645D(c0669a0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: D2 */
    public void mo24904D2(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, LinearLayoutManager.C0660a c0660a, int i) {
        super.mo24904D2(c0698v, c0669a0, c0660a, i);
        m24910r3();
        if (c0669a0.m24610b() > 0 && !c0669a0.m24607e()) {
            m24923e3(c0698v, c0669a0, c0660a, i);
        }
        m24922f3();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: F */
    public int mo11640F(RecyclerView.C0669a0 c0669a0) {
        return this.f3385S ? m24925c3(c0669a0) : super.mo11640F(c0669a0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: G */
    public int mo11638G(RecyclerView.C0669a0 c0669a0) {
        return this.f3385S ? m24924d3(c0669a0) : super.mo11638G(c0669a0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: G1 */
    public int mo5325G1(int i, RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        m24910r3();
        m24922f3();
        return super.mo5325G1(i, c0698v, c0669a0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: I1 */
    public int mo5324I1(int i, RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        m24910r3();
        m24922f3();
        return super.mo5324I1(i, c0698v, c0669a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: N1 */
    public void mo24472N1(Rect rect, int i, int i2) {
        int m24615y;
        int m24615y2;
        if (this.f3379M == null) {
            super.mo24472N1(rect, i, i2);
        }
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.f3396s == 1) {
            m24615y2 = RecyclerView.LayoutManager.m24615y(i2, rect.height() + paddingTop, m24643m0());
            int[] iArr = this.f3379M;
            m24615y = RecyclerView.LayoutManager.m24615y(i, iArr[iArr.length - 1] + paddingLeft, m24641n0());
        } else {
            m24615y = RecyclerView.LayoutManager.m24615y(i, rect.width() + paddingLeft, m24641n0());
            int[] iArr2 = this.f3379M;
            m24615y2 = RecyclerView.LayoutManager.m24615y(i2, iArr2[iArr2.length - 1] + paddingTop, m24643m0());
        }
        m24684M1(m24615y, m24615y2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: O */
    public RecyclerView.C0691p mo5406O() {
        return this.f3396s == 0 ? new C0658b(-2, -1) : new C0658b(-1, -2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: O2 */
    public void mo24893O2(boolean z) {
        if (!z) {
            super.mo24893O2(false);
            return;
        }
        throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: P */
    public RecyclerView.C0691p mo11628P(Context context, AttributeSet attributeSet) {
        return new C0658b(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: Q */
    public RecyclerView.C0691p mo24468Q(ViewGroup.LayoutParams layoutParams) {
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
    public View mo24465S0(View view, int i, RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        int m24672U;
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
        View m24685M = m24685M(view);
        View view4 = null;
        if (m24685M == null) {
            return null;
        }
        C0658b c0658b = (C0658b) m24685M.getLayoutParams();
        int i8 = c0658b.f3386e;
        int i9 = c0658b.f3387f + i8;
        if (super.mo24465S0(view, i, c0698v, c0669a0) == null) {
            return null;
        }
        if ((m24880c2(i) == 1) != this.f3401x) {
            i2 = m24672U() - 1;
            m24672U = -1;
            i3 = -1;
        } else {
            m24672U = m24672U();
            i2 = 0;
            i3 = 1;
        }
        boolean z2 = this.f3396s == 1 && m24857z2();
        int m24919i3 = m24919i3(c0698v2, c0669a02, i2);
        int i10 = i2;
        int i11 = 0;
        int i12 = -1;
        int i13 = -1;
        int i14 = 0;
        View view5 = null;
        while (i10 != m24672U) {
            int m24919i32 = m24919i3(c0698v2, c0669a02, i10);
            View m24673T = m24673T(i10);
            if (m24673T == m24685M) {
                break;
            }
            if (!m24673T.hasFocusable() || m24919i32 == m24919i3) {
                C0658b c0658b2 = (C0658b) m24673T.getLayoutParams();
                int i15 = c0658b2.f3386e;
                view2 = m24685M;
                int i16 = c0658b2.f3387f + i15;
                if (m24673T.hasFocusable() && i15 == i8 && i16 == i9) {
                    return m24673T;
                }
                if ((!m24673T.hasFocusable() || view4 != null) && (m24673T.hasFocusable() || view5 != null)) {
                    view3 = view5;
                    int min = Math.min(i16, i9) - Math.max(i15, i8);
                    if (m24673T.hasFocusable()) {
                        if (min <= i11) {
                            if (min == i11) {
                            }
                        }
                    } else if (view4 == null) {
                        i4 = i11;
                        i5 = m24672U;
                        z = true;
                        if (m24698G0(m24673T, false, true)) {
                            i6 = i14;
                            if (min > i6) {
                                i7 = i13;
                                if (z) {
                                    if (m24673T.hasFocusable()) {
                                        i12 = c0658b2.f3386e;
                                        i13 = i7;
                                        i14 = i6;
                                        view5 = view3;
                                        view4 = m24673T;
                                        i11 = Math.min(i16, i9) - Math.max(i15, i8);
                                    } else {
                                        int i17 = c0658b2.f3386e;
                                        i14 = Math.min(i16, i9) - Math.max(i15, i8);
                                        i13 = i17;
                                        i11 = i4;
                                        view5 = m24673T;
                                    }
                                    i10 += i3;
                                    c0698v2 = c0698v;
                                    c0669a02 = c0669a0;
                                    m24685M = view2;
                                    m24672U = i5;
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
                    i5 = m24672U;
                    i7 = i13;
                    i6 = i14;
                    z = false;
                    if (z) {
                    }
                } else {
                    view3 = view5;
                }
                i4 = i11;
                i5 = m24672U;
                i7 = i13;
                i6 = i14;
                z = true;
                if (z) {
                }
            } else if (view4 != null) {
                break;
            } else {
                view2 = m24685M;
                view3 = view5;
                i4 = i11;
                i5 = m24672U;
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
            m24685M = view2;
            m24672U = i5;
        }
        return view4 != null ? view4 : view5;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: W1 */
    public boolean mo24459W1() {
        return this.f3391D == null && !this.f3377K;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: Y */
    public int mo24663Y(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        if (this.f3396s == 1) {
            return this.f3378L;
        }
        if (c0669a0.m24610b() >= 1) {
            return m24919i3(c0698v, c0669a0, c0669a0.m24610b() - 1) + 1;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: Y0 */
    public void mo24662Y0(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, View view, C1124c c1124c) {
        int i;
        int m24909F;
        int m24908G;
        boolean z;
        boolean z2;
        int i2;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof C0658b)) {
            super.m24664X0(view, c1124c);
            return;
        }
        C0658b c0658b = (C0658b) layoutParams;
        int m24919i3 = m24919i3(c0698v, c0669a0, c0658b.m24565n());
        if (this.f3396s == 0) {
            i2 = c0658b.m24909F();
            i = c0658b.m24908G();
            m24908G = 1;
            z = false;
            z2 = false;
            m24909F = m24919i3;
        } else {
            i = 1;
            m24909F = c0658b.m24909F();
            m24908G = c0658b.m24908G();
            z = false;
            z2 = false;
            i2 = m24919i3;
        }
        c1124c.m22754f0(C1124c.C1127c.m22707a(i2, i, m24909F, m24908G, z, z2));
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: Y1 */
    void mo24884Y1(RecyclerView.C0669a0 c0669a0, LinearLayoutManager.C0662c c0662c, RecyclerView.LayoutManager.AbstractC0667c abstractC0667c) {
        int i = this.f3378L;
        for (int i2 = 0; i2 < this.f3378L && c0662c.m24848c(c0669a0) && i > 0; i2++) {
            int i3 = c0662c.f3416d;
            abstractC0667c.mo24223a(i3, Math.max(0, c0662c.f3419g));
            i -= this.f3383Q.getSpanSize(i3);
            c0662c.f3416d += c0662c.f3417e;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: a1 */
    public void mo11611a1(RecyclerView recyclerView, int i, int i2) {
        this.f3383Q.invalidateSpanIndexCache();
        this.f3383Q.invalidateSpanGroupIndexCache();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: b1 */
    public void mo24449b1(RecyclerView recyclerView) {
        this.f3383Q.invalidateSpanIndexCache();
        this.f3383Q.invalidateSpanGroupIndexCache();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: c1 */
    public void mo11608c1(RecyclerView recyclerView, int i, int i2, int i3) {
        this.f3383Q.invalidateSpanIndexCache();
        this.f3383Q.invalidateSpanGroupIndexCache();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: d1 */
    public void mo11606d1(RecyclerView recyclerView, int i, int i2) {
        this.f3383Q.invalidateSpanIndexCache();
        this.f3383Q.invalidateSpanGroupIndexCache();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: f1 */
    public void mo11602f1(RecyclerView recyclerView, int i, int i2, Object obj) {
        this.f3383Q.invalidateSpanIndexCache();
        this.f3383Q.invalidateSpanGroupIndexCache();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: g1 */
    public void mo5317g1(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        if (c0669a0.m24607e()) {
            m24929Y2();
        }
        super.mo5317g1(c0698v, c0669a0);
        m24926b3();
    }

    /* renamed from: g3 */
    int m24921g3(int i, int i2) {
        if (this.f3396s != 1 || !m24857z2()) {
            int[] iArr = this.f3379M;
            return iArr[i2 + i] - iArr[i];
        }
        int[] iArr2 = this.f3379M;
        int i3 = this.f3378L;
        return iArr2[i3 - i] - iArr2[(i3 - i) - i2];
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: h1 */
    public void mo11599h1(RecyclerView.C0669a0 c0669a0) {
        super.mo11599h1(c0669a0);
        this.f3377K = false;
    }

    /* renamed from: h3 */
    public int m24920h3() {
        return this.f3378L;
    }

    /* renamed from: l3 */
    public AbstractC0659c m24916l3() {
        return this.f3383Q;
    }

    /* renamed from: p3 */
    public void m24912p3(int i) {
        if (i == this.f3378L) {
            return;
        }
        this.f3377K = true;
        if (i >= 1) {
            this.f3378L = i;
            this.f3383Q.invalidateSpanIndexCache();
            m24703D1();
            return;
        }
        throw new IllegalArgumentException("Span count should be at least 1. Provided " + i);
    }

    /* renamed from: q3 */
    public void m24911q3(AbstractC0659c abstractC0659c) {
        this.f3383Q = abstractC0659c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: r0 */
    public int mo24632r0(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        if (this.f3396s == 0) {
            return this.f3378L;
        }
        if (c0669a0.m24610b() >= 1) {
            return m24919i3(c0698v, c0669a0, c0669a0.m24610b() - 1) + 1;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: s2 */
    View mo24864s2(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, boolean z, boolean z2) {
        int i;
        int m24672U = m24672U();
        int i2 = -1;
        int i3 = 1;
        if (z2) {
            i = m24672U() - 1;
            i3 = -1;
        } else {
            i2 = m24672U;
            i = 0;
        }
        int m24610b = c0669a0.m24610b();
        m24878e2();
        int mo24141m = this.f3398u.mo24141m();
        int mo24145i = this.f3398u.mo24145i();
        View view = null;
        View view2 = null;
        while (i != i2) {
            View m24673T = m24673T(i);
            int m24639o0 = m24639o0(m24673T);
            if (m24639o0 >= 0 && m24639o0 < m24610b && m24918j3(c0698v, c0669a0, m24639o0) == 0) {
                if (((RecyclerView.C0691p) m24673T.getLayoutParams()).m24567D()) {
                    if (view2 == null) {
                        view2 = m24673T;
                    }
                } else if (this.f3398u.mo24147g(m24673T) < mo24145i && this.f3398u.mo24150d(m24673T) >= mo24141m) {
                    return m24673T;
                } else {
                    if (view == null) {
                        view = m24673T;
                    }
                }
            }
            i += i3;
        }
        return view != null ? view : view2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: x */
    public boolean mo11580x(RecyclerView.C0691p c0691p) {
        return c0691p instanceof C0658b;
    }
}
