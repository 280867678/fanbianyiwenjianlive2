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
import p006b.p028g.p038l.p039f0.C1098c;

/* loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {

    /* renamed from: M */
    int[] f3378M;

    /* renamed from: N */
    View[] f3379N;

    /* renamed from: S */
    private boolean f3384S;

    /* renamed from: K */
    boolean f3376K = false;

    /* renamed from: L */
    int f3377L = -1;

    /* renamed from: O */
    final SparseIntArray f3380O = new SparseIntArray();

    /* renamed from: P */
    final SparseIntArray f3381P = new SparseIntArray();

    /* renamed from: Q */
    AbstractC0642c f3382Q = new C0640a();

    /* renamed from: R */
    final Rect f3383R = new Rect();

    /* renamed from: androidx.recyclerview.widget.GridLayoutManager$a */
    /* loaded from: classes.dex */
    public static final class C0640a extends AbstractC0642c {
        @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC0642c
        public int getSpanIndex(int i, int i2) {
            return i % i2;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC0642c
        public int getSpanSize(int i) {
            return 1;
        }
    }

    /* renamed from: androidx.recyclerview.widget.GridLayoutManager$b */
    /* loaded from: classes.dex */
    public static class C0641b extends RecyclerView.C0674p {

        /* renamed from: e */
        int f3385e = -1;

        /* renamed from: f */
        int f3386f = 0;

        public C0641b(int i, int i2) {
            super(i, i2);
        }

        public C0641b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public C0641b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public C0641b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        /* renamed from: F */
        public int mo3677F() {
            return this.f3385e;
        }

        /* renamed from: G */
        public int mo3678G() {
            return this.f3386f;
        }
    }

    /* renamed from: androidx.recyclerview.widget.GridLayoutManager$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0642c {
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
        mo3670p3(i);
    }

    public GridLayoutManager(Context context, int i, int i2, boolean z) {
        super(context, i2, z);
        mo3670p3(i);
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        mo3670p3(RecyclerView.LayoutManager.m3640p0(context, attributeSet, i, i2).spanCount);
    }

    /* renamed from: X2 */
    private void m3356X2(RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0, int i, boolean z) {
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
            View view = this.f3379N[i2];
            C0641b c0641b = (C0641b) view.getLayoutParams();
            int m3367k3 = m3367k3(c0681v, c0652a0, mo3994o0(view));
            c0641b.f3386f = m3367k3;
            c0641b.f3385e = i4;
            i4 += m3367k3;
            i2 += i3;
        }
    }

    /* renamed from: Y2 */
    private void m3357Y2() {
        int mo3956U = mo3956U();
        for (int i = 0; i < mo3956U; i++) {
            C0641b c0641b = (C0641b) mo3955T(i).getLayoutParams();
            int mo4192l = c0641b.mo4192l();
            this.f3380O.put(mo4192l, c0641b.mo3678G());
            this.f3381P.put(mo4192l, c0641b.mo3677F());
        }
    }

    /* renamed from: Z2 */
    private void m3358Z2(int i) {
        this.f3378M = m3359a3(this.f3378M, this.f3377L, i);
    }

    /* renamed from: a3 */
    static int[] m3359a3(int[] iArr, int i, int i2) {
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
    private void m3360b3() {
        this.f3380O.clear();
        this.f3381P.clear();
    }

    /* renamed from: c3 */
    private int m3361c3(RecyclerView.C0652a0 c0652a0) {
        if (mo3956U() != 0 && c0652a0.mo4027b() != 0) {
            mo3707e2();
            boolean mo3689A2 = mo3689A2();
            View mo3712j2 = mo3712j2(!mo3689A2, true);
            View mo3711i2 = mo3711i2(!mo3689A2, true);
            if (mo3712j2 != null && mo3711i2 != null) {
                int cachedSpanGroupIndex = this.f3382Q.getCachedSpanGroupIndex(mo3994o0(mo3712j2), this.f3377L);
                int cachedSpanGroupIndex2 = this.f3382Q.getCachedSpanGroupIndex(mo3994o0(mo3711i2), this.f3377L);
                int min = Math.min(cachedSpanGroupIndex, cachedSpanGroupIndex2);
                int max = this.f3400x ? Math.max(0, ((this.f3382Q.getCachedSpanGroupIndex(c0652a0.mo4027b() - 1, this.f3377L) + 1) - Math.max(cachedSpanGroupIndex, cachedSpanGroupIndex2)) - 1) : Math.max(0, min);
                if (!mo3689A2) {
                    return max;
                }
                return Math.round((max * (Math.abs(this.f3397u.mo4532d(mo3711i2) - this.f3397u.mo4535g(mo3712j2)) / ((this.f3382Q.getCachedSpanGroupIndex(mo3994o0(mo3711i2), this.f3377L) - this.f3382Q.getCachedSpanGroupIndex(mo3994o0(mo3712j2), this.f3377L)) + 1))) + (this.f3397u.mo4541m() - this.f3397u.mo4535g(mo3712j2)));
            }
        }
        return 0;
    }

    /* renamed from: d3 */
    private int m3362d3(RecyclerView.C0652a0 c0652a0) {
        if (mo3956U() != 0 && c0652a0.mo4027b() != 0) {
            mo3707e2();
            View mo3712j2 = mo3712j2(!mo3689A2(), true);
            View mo3711i2 = mo3711i2(!mo3689A2(), true);
            if (mo3712j2 != null && mo3711i2 != null) {
                if (!mo3689A2()) {
                    return this.f3382Q.getCachedSpanGroupIndex(c0652a0.mo4027b() - 1, this.f3377L) + 1;
                }
                int mo4532d = this.f3397u.mo4532d(mo3711i2) - this.f3397u.mo4535g(mo3712j2);
                int cachedSpanGroupIndex = this.f3382Q.getCachedSpanGroupIndex(mo3994o0(mo3712j2), this.f3377L);
                return (int) ((mo4532d / ((this.f3382Q.getCachedSpanGroupIndex(mo3994o0(mo3711i2), this.f3377L) - cachedSpanGroupIndex) + 1)) * (this.f3382Q.getCachedSpanGroupIndex(c0652a0.mo4027b() - 1, this.f3377L) + 1));
            }
        }
        return 0;
    }

    /* renamed from: e3 */
    private void m3363e3(RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0, LinearLayoutManager.C0643a c0643a, int i) {
        boolean z = i == 1;
        int m3366j3 = m3366j3(c0681v, c0652a0, c0643a.f3404b);
        if (z) {
            while (m3366j3 > 0) {
                int i2 = c0643a.f3404b;
                if (i2 <= 0) {
                    return;
                }
                int i3 = i2 - 1;
                c0643a.f3404b = i3;
                m3366j3 = m3366j3(c0681v, c0652a0, i3);
            }
            return;
        }
        int mo4027b = c0652a0.mo4027b() - 1;
        int i4 = c0643a.f3404b;
        while (i4 < mo4027b) {
            int i5 = i4 + 1;
            int m3366j32 = m3366j3(c0681v, c0652a0, i5);
            if (m3366j32 <= m3366j3) {
                break;
            }
            i4 = i5;
            m3366j3 = m3366j32;
        }
        c0643a.f3404b = i4;
    }

    /* renamed from: f3 */
    private void m3364f3() {
        View[] viewArr = this.f3379N;
        if (viewArr == null || viewArr.length != this.f3377L) {
            this.f3379N = new View[this.f3377L];
        }
    }

    /* renamed from: i3 */
    private int m3365i3(RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0, int i) {
        if (!c0652a0.mo4030e()) {
            return this.f3382Q.getCachedSpanGroupIndex(i, this.f3377L);
        }
        int mo4228f = c0681v.mo4228f(i);
        if (mo4228f != -1) {
            return this.f3382Q.getCachedSpanGroupIndex(mo4228f, this.f3377L);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i);
        return 0;
    }

    /* renamed from: j3 */
    private int m3366j3(RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0, int i) {
        if (!c0652a0.mo4030e()) {
            return this.f3382Q.getCachedSpanIndex(i, this.f3377L);
        }
        int i2 = this.f3381P.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int mo4228f = c0681v.mo4228f(i);
        if (mo4228f != -1) {
            return this.f3382Q.getCachedSpanIndex(mo4228f, this.f3377L);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 0;
    }

    /* renamed from: k3 */
    private int m3367k3(RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0, int i) {
        if (!c0652a0.mo4030e()) {
            return this.f3382Q.getSpanSize(i);
        }
        int i2 = this.f3380O.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int mo4228f = c0681v.mo4228f(i);
        if (mo4228f != -1) {
            return this.f3382Q.getSpanSize(mo4228f);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 1;
    }

    /* renamed from: m3 */
    private void m3368m3(float f, int i) {
        m3358Z2(Math.max(Math.round(f * this.f3377L), i));
    }

    /* renamed from: n3 */
    private void m3369n3(View view, int i, boolean z) {
        int i2;
        int i3;
        C0641b c0641b = (C0641b) view.getLayoutParams();
        Rect rect = c0641b.f3576b;
        int i4 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) c0641b).topMargin + ((ViewGroup.MarginLayoutParams) c0641b).bottomMargin;
        int i5 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) c0641b).leftMargin + ((ViewGroup.MarginLayoutParams) c0641b).rightMargin;
        int mo3666g3 = mo3666g3(c0641b.f3385e, c0641b.f3386f);
        if (this.f3395s == 1) {
            i3 = RecyclerView.LayoutManager.m3638V(mo3666g3, i, i5, ((ViewGroup.MarginLayoutParams) c0641b).width, false);
            i2 = RecyclerView.LayoutManager.m3638V(this.f3397u.mo4542n(), mo3981i0(), i4, ((ViewGroup.MarginLayoutParams) c0641b).height, true);
        } else {
            int m3638V = RecyclerView.LayoutManager.m3638V(mo3666g3, i, i4, ((ViewGroup.MarginLayoutParams) c0641b).height, false);
            int m3638V2 = RecyclerView.LayoutManager.m3638V(this.f3397u.mo4542n(), mo4012w0(), i5, ((ViewGroup.MarginLayoutParams) c0641b).width, true);
            i2 = m3638V;
            i3 = m3638V2;
        }
        m3370o3(view, i3, i2, z);
    }

    /* renamed from: o3 */
    private void m3370o3(View view, int i, int i2, boolean z) {
        RecyclerView.C0674p c0674p = (RecyclerView.C0674p) view.getLayoutParams();
        if (z ? mo3954S1(view, i, i2, c0674p) : mo3951Q1(view, i, i2, c0674p)) {
            view.measure(i, i2);
        }
    }

    /* renamed from: r3 */
    private void m3371r3() {
        int mo3980h0;
        int paddingTop;
        if (mo3724y2() == 1) {
            mo3980h0 = mo4010v0() - getPaddingRight();
            paddingTop = getPaddingLeft();
        } else {
            mo3980h0 = mo3980h0() - getPaddingBottom();
            paddingTop = getPaddingTop();
        }
        m3358Z2(mo3980h0 - paddingTop);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x009f, code lost:
        r21.f3409b = true;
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
    void mo3642B2(RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0, LinearLayoutManager.C0645c c0645c, LinearLayoutManager.C0644b c0644b) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int mo4534f;
        int m3638V;
        int i8;
        View mo3738d;
        int mo4540l = this.f3397u.mo4540l();
        ?? r5 = 0;
        boolean z = mo4540l != 1073741824;
        int i9 = mo3956U() > 0 ? this.f3378M[this.f3377L] : 0;
        if (z) {
            m3371r3();
        }
        boolean z2 = c0645c.f3416e == 1;
        int i10 = this.f3377L;
        if (!z2) {
            i10 = m3366j3(c0681v, c0652a0, c0645c.f3415d) + m3367k3(c0681v, c0652a0, c0645c.f3415d);
        }
        int i11 = 0;
        while (i11 < this.f3377L && c0645c.mo3737c(c0652a0) && i10 > 0) {
            int i12 = c0645c.f3415d;
            int m3367k3 = m3367k3(c0681v, c0652a0, i12);
            if (m3367k3 > this.f3377L) {
                throw new IllegalArgumentException("Item at position " + i12 + " requires " + m3367k3 + " spans but GridLayoutManager has only " + this.f3377L + " spans.");
            }
            i10 -= m3367k3;
            if (i10 < 0 || (mo3738d = c0645c.mo3738d(c0681v)) == null) {
                break;
            }
            this.f3379N[i11] = mo3738d;
            i11++;
        }
        float f = 0.0f;
        m3356X2(c0681v, c0652a0, i11, z2);
        int i13 = 0;
        int i14 = 0;
        while (i13 < i11) {
            View view = this.f3379N[i13];
            if (c0645c.f3423l == null) {
                if (z2) {
                    mo3993o(view);
                } else {
                    mo3996p(view, r5);
                }
            } else if (z2) {
                mo3988m(view);
            } else {
                int i15 = r5 == true ? 1 : 0;
                int i16 = r5 == true ? 1 : 0;
                mo3990n(view, i15);
            }
            mo4007u(view, this.f3383R);
            m3369n3(view, mo4540l, r5);
            int mo4533e = this.f3397u.mo4533e(view);
            if (mo4533e > i14) {
                i14 = mo4533e;
            }
            float mo4534f2 = (this.f3397u.mo4534f(view) * 1.0f) / ((C0641b) view.getLayoutParams()).f3386f;
            if (mo4534f2 > f) {
                f = mo4534f2;
            }
            i13++;
            r5 = 0;
        }
        if (z) {
            m3368m3(f, i9);
            i14 = 0;
            for (int i17 = 0; i17 < i11; i17++) {
                View view2 = this.f3379N[i17];
                m3369n3(view2, 1073741824, true);
                int mo4533e2 = this.f3397u.mo4533e(view2);
                if (mo4533e2 > i14) {
                    i14 = mo4533e2;
                }
            }
        }
        for (int i18 = 0; i18 < i11; i18++) {
            View view3 = this.f3379N[i18];
            if (this.f3397u.mo4533e(view3) != i14) {
                C0641b c0641b = (C0641b) view3.getLayoutParams();
                Rect rect = c0641b.f3576b;
                int i19 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) c0641b).topMargin + ((ViewGroup.MarginLayoutParams) c0641b).bottomMargin;
                int i20 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) c0641b).leftMargin + ((ViewGroup.MarginLayoutParams) c0641b).rightMargin;
                int mo3666g3 = mo3666g3(c0641b.f3385e, c0641b.f3386f);
                if (this.f3395s == 1) {
                    i8 = RecyclerView.LayoutManager.m3638V(mo3666g3, 1073741824, i20, ((ViewGroup.MarginLayoutParams) c0641b).width, false);
                    m3638V = View.MeasureSpec.makeMeasureSpec(i14 - i19, 1073741824);
                } else {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i14 - i20, 1073741824);
                    m3638V = RecyclerView.LayoutManager.m3638V(mo3666g3, 1073741824, i19, ((ViewGroup.MarginLayoutParams) c0641b).height, false);
                    i8 = makeMeasureSpec;
                }
                m3370o3(view3, i8, m3638V, true);
            }
        }
        int i21 = 0;
        c0644b.f3408a = i14;
        if (this.f3395s == 1) {
            if (c0645c.f3417f == -1) {
                i3 = c0645c.f3413b;
                i4 = i3 - i14;
            } else {
                int i22 = c0645c.f3413b;
                i4 = i22;
                i3 = i14 + i22;
            }
            i = 0;
            i2 = 0;
        } else if (c0645c.f3417f == -1) {
            int i23 = c0645c.f3413b;
            i2 = i23 - i14;
            i4 = 0;
            i = i23;
            i3 = 0;
        } else {
            int i24 = c0645c.f3413b;
            i = i14 + i24;
            i2 = i24;
            i3 = 0;
            i4 = 0;
        }
        while (i21 < i11) {
            View view4 = this.f3379N[i21];
            C0641b c0641b2 = (C0641b) view4.getLayoutParams();
            if (this.f3395s == 1) {
                if (mo3727z2()) {
                    int paddingLeft = getPaddingLeft() + this.f3378M[this.f3377L - c0641b2.f3385e];
                    mo4534f = i3;
                    i6 = paddingLeft;
                    i7 = paddingLeft - this.f3397u.mo4534f(view4);
                } else {
                    int paddingLeft2 = getPaddingLeft() + this.f3378M[c0641b2.f3385e];
                    mo4534f = i3;
                    i7 = paddingLeft2;
                    i6 = this.f3397u.mo4534f(view4) + paddingLeft2;
                }
                i5 = i4;
            } else {
                int paddingTop = getPaddingTop() + this.f3378M[c0641b2.f3385e];
                i5 = paddingTop;
                i6 = i;
                i7 = i2;
                mo4534f = this.f3397u.mo4534f(view4) + paddingTop;
            }
            mo3933I0(view4, i7, i5, i6, mo4534f);
            if (c0641b2.mo4190D() || c0641b2.mo4189C()) {
                c0644b.f3410c = true;
            }
            c0644b.f3411d |= view4.hasFocusable();
            i21++;
            i3 = mo4534f;
            i = i6;
            i2 = i7;
            i4 = i5;
        }
        Arrays.fill(this.f3379N, (Object) null);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: C */
    public int mo3643C(RecyclerView.C0652a0 c0652a0) {
        return this.f3384S ? m3361c3(c0652a0) : super.mo3643C(c0652a0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: D */
    public int mo3644D(RecyclerView.C0652a0 c0652a0) {
        return this.f3384S ? m3362d3(c0652a0) : super.mo3644D(c0652a0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: D2 */
    public void mo3645D2(RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0, LinearLayoutManager.C0643a c0643a, int i) {
        super.mo3645D2(c0681v, c0652a0, c0643a, i);
        m3371r3();
        if (c0652a0.mo4027b() > 0 && !c0652a0.mo4030e()) {
            m3363e3(c0681v, c0652a0, c0643a, i);
        }
        m3364f3();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: F */
    public int mo3646F(RecyclerView.C0652a0 c0652a0) {
        return this.f3384S ? m3361c3(c0652a0) : super.mo3646F(c0652a0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: G */
    public int mo3647G(RecyclerView.C0652a0 c0652a0) {
        return this.f3384S ? m3362d3(c0652a0) : super.mo3647G(c0652a0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: G1 */
    public int mo3648G1(int i, RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0) {
        m3371r3();
        m3364f3();
        return super.mo3648G1(i, c0681v, c0652a0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: I1 */
    public int mo3649I1(int i, RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0) {
        m3371r3();
        m3364f3();
        return super.mo3649I1(i, c0681v, c0652a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: N1 */
    public void mo3650N1(Rect rect, int i, int i2) {
        int m3642y;
        int m3642y2;
        if (this.f3378M == null) {
            super.mo3650N1(rect, i, i2);
        }
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.f3395s == 1) {
            m3642y2 = RecyclerView.LayoutManager.m3642y(i2, rect.height() + paddingTop, mo3989m0());
            int[] iArr = this.f3378M;
            m3642y = RecyclerView.LayoutManager.m3642y(i, iArr[iArr.length - 1] + paddingLeft, mo3991n0());
        } else {
            m3642y = RecyclerView.LayoutManager.m3642y(i, rect.width() + paddingLeft, mo3991n0());
            int[] iArr2 = this.f3378M;
            m3642y2 = RecyclerView.LayoutManager.m3642y(i2, iArr2[iArr2.length - 1] + paddingTop, mo3989m0());
        }
        mo3944M1(m3642y, m3642y2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: O */
    public RecyclerView.C0674p mo3651O() {
        return this.f3395s == 0 ? new C0641b(-2, -1) : new C0641b(-1, -2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: O2 */
    public void mo3652O2(boolean z) {
        if (!z) {
            super.mo3652O2(false);
            return;
        }
        throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: P */
    public RecyclerView.C0674p mo3653P(Context context, AttributeSet attributeSet) {
        return new C0641b(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: Q */
    public RecyclerView.C0674p mo3654Q(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0641b((ViewGroup.MarginLayoutParams) layoutParams) : new C0641b(layoutParams);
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
    public View mo3655S0(View view, int i, RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0) {
        int mo3956U;
        int i2;
        int i3;
        View view2;
        View view3;
        int i4;
        int i5;
        boolean z;
        int i6;
        int i7;
        RecyclerView.C0681v c0681v2 = c0681v;
        RecyclerView.C0652a0 c0652a02 = c0652a0;
        View mo3942M = mo3942M(view);
        View view4 = null;
        if (mo3942M == null) {
            return null;
        }
        C0641b c0641b = (C0641b) mo3942M.getLayoutParams();
        int i8 = c0641b.f3385e;
        int i9 = c0641b.f3386f + i8;
        if (super.mo3655S0(view, i, c0681v, c0652a0) == null) {
            return null;
        }
        if ((mo3705c2(i) == 1) != this.f3400x) {
            i2 = mo3956U() - 1;
            mo3956U = -1;
            i3 = -1;
        } else {
            mo3956U = mo3956U();
            i2 = 0;
            i3 = 1;
        }
        boolean z2 = this.f3395s == 1 && mo3727z2();
        int m3365i3 = m3365i3(c0681v2, c0652a02, i2);
        int i10 = i2;
        int i11 = 0;
        int i12 = -1;
        int i13 = -1;
        int i14 = 0;
        View view5 = null;
        while (i10 != mo3956U) {
            int m3365i32 = m3365i3(c0681v2, c0652a02, i10);
            View mo3955T = mo3955T(i10);
            if (mo3955T == mo3942M) {
                break;
            }
            if (!mo3955T.hasFocusable() || m3365i32 == m3365i3) {
                C0641b c0641b2 = (C0641b) mo3955T.getLayoutParams();
                int i15 = c0641b2.f3385e;
                view2 = mo3942M;
                int i16 = c0641b2.f3386f + i15;
                if (mo3955T.hasFocusable() && i15 == i8 && i16 == i9) {
                    return mo3955T;
                }
                if ((!mo3955T.hasFocusable() || view4 != null) && (mo3955T.hasFocusable() || view5 != null)) {
                    view3 = view5;
                    int min = Math.min(i16, i9) - Math.max(i15, i8);
                    if (mo3955T.hasFocusable()) {
                        if (min <= i11) {
                            if (min == i11) {
                            }
                        }
                    } else if (view4 == null) {
                        i4 = i11;
                        i5 = mo3956U;
                        z = true;
                        if (mo3929G0(mo3955T, false, true)) {
                            i6 = i14;
                            if (min > i6) {
                                i7 = i13;
                                if (z) {
                                    if (mo3955T.hasFocusable()) {
                                        i12 = c0641b2.f3385e;
                                        i13 = i7;
                                        i14 = i6;
                                        view5 = view3;
                                        view4 = mo3955T;
                                        i11 = Math.min(i16, i9) - Math.max(i15, i8);
                                    } else {
                                        int i17 = c0641b2.f3385e;
                                        i14 = Math.min(i16, i9) - Math.max(i15, i8);
                                        i13 = i17;
                                        i11 = i4;
                                        view5 = mo3955T;
                                    }
                                    i10 += i3;
                                    c0681v2 = c0681v;
                                    c0652a02 = c0652a0;
                                    mo3942M = view2;
                                    mo3956U = i5;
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
                    i5 = mo3956U;
                    i7 = i13;
                    i6 = i14;
                    z = false;
                    if (z) {
                    }
                } else {
                    view3 = view5;
                }
                i4 = i11;
                i5 = mo3956U;
                i7 = i13;
                i6 = i14;
                z = true;
                if (z) {
                }
            } else if (view4 != null) {
                break;
            } else {
                view2 = mo3942M;
                view3 = view5;
                i4 = i11;
                i5 = mo3956U;
                i7 = i13;
                i6 = i14;
            }
            i13 = i7;
            i14 = i6;
            i11 = i4;
            view5 = view3;
            i10 += i3;
            c0681v2 = c0681v;
            c0652a02 = c0652a0;
            mo3942M = view2;
            mo3956U = i5;
        }
        return view4 != null ? view4 : view5;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: W1 */
    public boolean mo3656W1() {
        return this.f3390D == null && !this.f3376K;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: Y */
    public int mo3657Y(RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0) {
        if (this.f3395s == 1) {
            return this.f3377L;
        }
        if (c0652a0.mo4027b() >= 1) {
            return m3365i3(c0681v, c0652a0, c0652a0.mo4027b() - 1) + 1;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: Y0 */
    public void mo3658Y0(RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0, View view, C1098c c1098c) {
        int i;
        int mo3677F;
        int mo3678G;
        boolean z;
        boolean z2;
        int i2;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof C0641b)) {
            super.mo3963X0(view, c1098c);
            return;
        }
        C0641b c0641b = (C0641b) layoutParams;
        int m3365i3 = m3365i3(c0681v, c0652a0, c0641b.mo4192l());
        if (this.f3395s == 0) {
            i2 = c0641b.mo3677F();
            i = c0641b.mo3678G();
            mo3678G = 1;
            z = false;
            z2 = false;
            mo3677F = m3365i3;
        } else {
            i = 1;
            mo3677F = c0641b.mo3677F();
            mo3678G = c0641b.mo3678G();
            z = false;
            z2 = false;
            i2 = m3365i3;
        }
        c1098c.mo6024f0(C1098c.C1101c.m6181a(i2, i, mo3677F, mo3678G, z, z2));
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: Y1 */
    void mo3659Y1(RecyclerView.C0652a0 c0652a0, LinearLayoutManager.C0645c c0645c, RecyclerView.LayoutManager.AbstractC0650c abstractC0650c) {
        int i = this.f3377L;
        for (int i2 = 0; i2 < this.f3377L && c0645c.mo3737c(c0652a0) && i > 0; i2++) {
            int i3 = c0645c.f3415d;
            abstractC0650c.mo4024a(i3, Math.max(0, c0645c.f3418g));
            i -= this.f3382Q.getSpanSize(i3);
            c0645c.f3415d += c0645c.f3416e;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: a1 */
    public void mo3660a1(RecyclerView recyclerView, int i, int i2) {
        this.f3382Q.invalidateSpanIndexCache();
        this.f3382Q.invalidateSpanGroupIndexCache();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: b1 */
    public void mo3661b1(RecyclerView recyclerView) {
        this.f3382Q.invalidateSpanIndexCache();
        this.f3382Q.invalidateSpanGroupIndexCache();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: c1 */
    public void mo3662c1(RecyclerView recyclerView, int i, int i2, int i3) {
        this.f3382Q.invalidateSpanIndexCache();
        this.f3382Q.invalidateSpanGroupIndexCache();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: d1 */
    public void mo3663d1(RecyclerView recyclerView, int i, int i2) {
        this.f3382Q.invalidateSpanIndexCache();
        this.f3382Q.invalidateSpanGroupIndexCache();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: f1 */
    public void mo3664f1(RecyclerView recyclerView, int i, int i2, Object obj) {
        this.f3382Q.invalidateSpanIndexCache();
        this.f3382Q.invalidateSpanGroupIndexCache();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: g1 */
    public void mo3665g1(RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0) {
        if (c0652a0.mo4030e()) {
            m3357Y2();
        }
        super.mo3665g1(c0681v, c0652a0);
        m3360b3();
    }

    /* renamed from: g3 */
    int mo3666g3(int i, int i2) {
        if (this.f3395s != 1 || !mo3727z2()) {
            int[] iArr = this.f3378M;
            return iArr[i2 + i] - iArr[i];
        }
        int[] iArr2 = this.f3378M;
        int i3 = this.f3377L;
        return iArr2[i3 - i] - iArr2[(i3 - i) - i2];
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: h1 */
    public void mo3667h1(RecyclerView.C0652a0 c0652a0) {
        super.mo3667h1(c0652a0);
        this.f3376K = false;
    }

    /* renamed from: h3 */
    public int mo3668h3() {
        return this.f3377L;
    }

    /* renamed from: l3 */
    public AbstractC0642c mo3669l3() {
        return this.f3382Q;
    }

    /* renamed from: p3 */
    public void mo3670p3(int i) {
        if (i == this.f3377L) {
            return;
        }
        this.f3376K = true;
        if (i >= 1) {
            this.f3377L = i;
            this.f3382Q.invalidateSpanIndexCache();
            mo3926D1();
            return;
        }
        throw new IllegalArgumentException("Span count should be at least 1. Provided " + i);
    }

    /* renamed from: q3 */
    public void mo3671q3(AbstractC0642c abstractC0642c) {
        this.f3382Q = abstractC0642c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: r0 */
    public int mo3672r0(RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0) {
        if (this.f3395s == 0) {
            return this.f3377L;
        }
        if (c0652a0.mo4027b() >= 1) {
            return m3365i3(c0681v, c0652a0, c0652a0.mo4027b() - 1) + 1;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: s2 */
    View mo3673s2(RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0, boolean z, boolean z2) {
        int i;
        int mo3956U = mo3956U();
        int i2 = -1;
        int i3 = 1;
        if (z2) {
            i = mo3956U() - 1;
            i3 = -1;
        } else {
            i2 = mo3956U;
            i = 0;
        }
        int mo4027b = c0652a0.mo4027b();
        mo3707e2();
        int mo4541m = this.f3397u.mo4541m();
        int mo4537i = this.f3397u.mo4537i();
        View view = null;
        View view2 = null;
        while (i != i2) {
            View mo3955T = mo3955T(i);
            int mo3994o0 = mo3994o0(mo3955T);
            if (mo3994o0 >= 0 && mo3994o0 < mo4027b && m3366j3(c0681v, c0652a0, mo3994o0) == 0) {
                if (((RecyclerView.C0674p) mo3955T.getLayoutParams()).mo4190D()) {
                    if (view2 == null) {
                        view2 = mo3955T;
                    }
                } else if (this.f3397u.mo4535g(mo3955T) < mo4537i && this.f3397u.mo4532d(mo3955T) >= mo4541m) {
                    return mo3955T;
                } else {
                    if (view == null) {
                        view = mo3955T;
                    }
                }
            }
            i += i3;
        }
        return view != null ? view : view2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: x */
    public boolean mo3674x(RecyclerView.C0674p c0674p) {
        return c0674p instanceof C0641b;
    }
}
