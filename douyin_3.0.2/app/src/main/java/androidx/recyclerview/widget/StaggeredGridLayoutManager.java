package androidx.recyclerview.widget;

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
import androidx.core.view.p031a.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;

/* loaded from: classes.dex */
public class StaggeredGridLayoutManager extends RecyclerView.AbstractC0811g implements RecyclerView.AbstractC0826q.AbstractC0828b {

    /* renamed from: a */
    static final boolean f6254a = false;

    /* renamed from: b */
    public static final int f6255b = 0;

    /* renamed from: c */
    public static final int f6256c = 1;

    /* renamed from: d */
    public static final int f6257d = 0;
    @Deprecated

    /* renamed from: e */
    public static final int f6258e = 1;

    /* renamed from: f */
    public static final int f6259f = 2;

    /* renamed from: g */
    static final int f6260g = Integer.MIN_VALUE;

    /* renamed from: p */
    private static final String f6261p = "StaggeredGridLManager";

    /* renamed from: q */
    private static final float f6262q = 0.33333334f;

    /* renamed from: F */
    private BitSet f6264F;

    /* renamed from: H */
    private boolean f6266H;

    /* renamed from: I */
    private boolean f6267I;

    /* renamed from: J */
    private SavedState f6268J;

    /* renamed from: K */
    private int f6269K;

    /* renamed from: P */
    private int[] f6274P;

    /* renamed from: h */
    C0837b[] f6276h;
    @NonNull

    /* renamed from: i */
    OrientationHelper f6277i;
    @NonNull

    /* renamed from: j */
    OrientationHelper f6278j;

    /* renamed from: s */
    private int f6285s;

    /* renamed from: t */
    private int f6286t;

    /* renamed from: r */
    private int f6284r = -1;

    /* renamed from: k */
    boolean f6279k = false;

    /* renamed from: l */
    boolean f6280l = false;

    /* renamed from: m */
    int f6281m = -1;

    /* renamed from: n */
    int f6282n = Integer.MIN_VALUE;

    /* renamed from: o */
    LazySpanLookup f6283o = new LazySpanLookup();

    /* renamed from: G */
    private int f6265G = 2;

    /* renamed from: L */
    private final Rect f6270L = new Rect();

    /* renamed from: M */
    private final C0836a f6271M = new C0836a();

    /* renamed from: N */
    private boolean f6272N = false;

    /* renamed from: O */
    private boolean f6273O = true;

    /* renamed from: Q */
    private final Runnable f6275Q = new Runnable() { // from class: androidx.recyclerview.widget.StaggeredGridLayoutManager.1
        @Override // java.lang.Runnable
        public void run() {
            StaggeredGridLayoutManager.this.m32532b();
        }
    };
    @NonNull

    /* renamed from: E */
    private final LayoutState f6263E = new LayoutState();

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        RecyclerView.AbstractC0811g.C0815b a = m32799a(context, attributeSet, i, i2);
        m32531b(a.f6155a);
        m32558a(a.f6156b);
        m32534a(a.f6157c);
        m32486u();
    }

    public StaggeredGridLayoutManager(int i, int i2) {
        this.f6285s = i2;
        m32558a(i);
        m32486u();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: e */
    public boolean mo32511e() {
        return this.f6265G != 0;
    }

    /* renamed from: u */
    private void m32486u() {
        this.f6277i = OrientationHelper.m31982a(this, this.f6285s);
        this.f6278j = OrientationHelper.m31982a(this, 1 - this.f6285s);
    }

    /* renamed from: b */
    boolean m32532b() {
        int i;
        int i2;
        if (m32825G() == 0 || this.f6265G == 0 || !m32831A()) {
            return false;
        }
        if (this.f6280l) {
            i2 = m32493q();
            i = m32491r();
        } else {
            i2 = m32491r();
            i = m32493q();
        }
        if (i2 == 0 && m32520c() != null) {
            this.f6283o.m32473a();
            m32807Z();
            m32717y();
            return true;
        } else if (!this.f6272N) {
            return false;
        } else {
            int i3 = this.f6280l ? -1 : 1;
            int i4 = i + 1;
            LazySpanLookup.FullSpanItem a = this.f6283o.m32470a(i2, i4, i3, true);
            if (a == null) {
                this.f6272N = false;
                this.f6283o.m32472a(i4);
                return false;
            }
            LazySpanLookup.FullSpanItem a2 = this.f6283o.m32470a(i2, a.f6294a, i3 * (-1), true);
            if (a2 == null) {
                this.f6283o.m32472a(a.f6294a);
            } else {
                this.f6283o.m32472a(a2.f6294a + 1);
            }
            m32807Z();
            m32717y();
            return true;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: m */
    public void mo7746m(int i) {
        if (i == 0) {
            m32532b();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public void mo11901a(RecyclerView recyclerView, RecyclerView.C0822m mVar) {
        super.mo11901a(recyclerView, mVar);
        m32758b(this.f6275Q);
        for (int i = 0; i < this.f6284r; i++) {
            this.f6276h[i].m32431e();
        }
        recyclerView.requestLayout();
    }

    /* renamed from: c */
    View m32520c() {
        int i;
        int i2;
        boolean z;
        int G = m32825G() - 1;
        BitSet bitSet = new BitSet(this.f6284r);
        bitSet.set(0, this.f6284r, true);
        int i3 = -1;
        char c = (this.f6285s != 1 || !m32502l()) ? (char) 65535 : (char) 1;
        if (this.f6280l) {
            i = -1;
        } else {
            i = G + 1;
            G = 0;
        }
        if (G < i) {
            i3 = 1;
        }
        while (G != i) {
            View j = m32732j(G);
            LayoutParams layoutParams = (LayoutParams) j.getLayoutParams();
            if (bitSet.get(layoutParams.f6289b.f6320f)) {
                if (m32538a(layoutParams.f6289b)) {
                    return j;
                }
                bitSet.clear(layoutParams.f6289b.f6320f);
            }
            if (!layoutParams.f6290c && (i2 = G + i3) != i) {
                View j2 = m32732j(i2);
                if (this.f6280l) {
                    int b = this.f6277i.mo31975b(j);
                    int b2 = this.f6277i.mo31975b(j2);
                    if (b < b2) {
                        return j;
                    }
                    z = b == b2;
                } else {
                    int a = this.f6277i.mo31977a(j);
                    int a2 = this.f6277i.mo31977a(j2);
                    if (a > a2) {
                        return j;
                    }
                    z = a == a2;
                }
                if (!z) {
                    continue;
                } else {
                    if ((layoutParams.f6289b.f6320f - ((LayoutParams) j2.getLayoutParams()).f6289b.f6320f < 0) != (c < 0)) {
                        return j;
                    }
                }
            }
            G += i3;
        }
        return null;
    }

    /* renamed from: a */
    private boolean m32538a(C0837b bVar) {
        if (this.f6280l) {
            if (bVar.m32433d() < this.f6277i.mo31971e()) {
                return !bVar.m32434c(bVar.f6316b.get(bVar.f6316b.size() - 1)).f6290c;
            }
        } else if (bVar.m32440b() > this.f6277i.mo31973d()) {
            return !bVar.m32434c(bVar.f6316b.get(0)).f6290c;
        }
        return false;
    }

    /* renamed from: a */
    public void m32558a(int i) {
        mo32535a((String) null);
        if (i != this.f6284r) {
            m32504k();
            this.f6284r = i;
            this.f6264F = new BitSet(this.f6284r);
            this.f6276h = new C0837b[this.f6284r];
            for (int i2 = 0; i2 < this.f6284r; i2++) {
                this.f6276h[i2] = new C0837b(i2);
            }
            m32717y();
        }
    }

    /* renamed from: b */
    public void m32531b(int i) {
        if (i == 0 || i == 1) {
            mo32535a((String) null);
            if (i != this.f6285s) {
                this.f6285s = i;
                OrientationHelper wVar = this.f6277i;
                this.f6277i = this.f6278j;
                this.f6278j = wVar;
                m32717y();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("invalid orientation.");
    }

    /* renamed from: a */
    public void m32534a(boolean z) {
        mo32535a((String) null);
        SavedState savedState = this.f6268J;
        if (!(savedState == null || savedState.f6305h == z)) {
            this.f6268J.f6305h = z;
        }
        this.f6279k = z;
        m32717y();
    }

    /* renamed from: f */
    public int m32510f() {
        return this.f6265G;
    }

    /* renamed from: f */
    public void m32509f(int i) {
        mo32535a((String) null);
        if (i != this.f6265G) {
            if (i == 0 || i == 2) {
                this.f6265G = i;
                m32717y();
                return;
            }
            throw new IllegalArgumentException("invalid gap strategy. Must be GAP_HANDLING_NONE or GAP_HANDLING_MOVE_ITEMS_BETWEEN_SPANS");
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public void mo32535a(String str) {
        if (this.f6268J == null) {
            super.mo32535a(str);
        }
    }

    /* renamed from: j */
    public int m32506j() {
        return this.f6284r;
    }

    /* renamed from: k */
    public void m32504k() {
        this.f6283o.m32473a();
        m32717y();
    }

    /* renamed from: v */
    private void m32484v() {
        if (this.f6285s == 1 || !m32502l()) {
            this.f6280l = this.f6279k;
        } else {
            this.f6280l = !this.f6279k;
        }
    }

    /* renamed from: l */
    boolean m32502l() {
        return m32828D() == 1;
    }

    /* renamed from: m */
    public boolean m32500m() {
        return this.f6279k;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public void mo32553a(Rect rect, int i, int i2) {
        int i3;
        int i4;
        int L = m32820L() + m32818N();
        int M = m32819M() + m32817O();
        if (this.f6285s == 1) {
            i4 = m32806a(i2, rect.height() + M, m32809X());
            i3 = m32806a(i, (this.f6286t * this.f6284r) + L, m32810W());
        } else {
            i3 = m32806a(i, rect.width() + L, m32810W());
            i4 = m32806a(i2, (this.f6286t * this.f6284r) + M, m32809X());
        }
        mo28425g(i3, i4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: c */
    public void mo7748c(RecyclerView.C0822m mVar, RecyclerView.C0829r rVar) {
        m32543a(mVar, rVar, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:85:0x0161, code lost:
        if (m32532b() != false) goto L_0x0165;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m32543a(androidx.recyclerview.widget.RecyclerView.C0822m r9, androidx.recyclerview.widget.RecyclerView.C0829r r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 389
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.m32543a(androidx.recyclerview.widget.RecyclerView$m, androidx.recyclerview.widget.RecyclerView$r, boolean):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public void mo11902a(RecyclerView.C0829r rVar) {
        super.mo11902a(rVar);
        this.f6281m = -1;
        this.f6282n = Integer.MIN_VALUE;
        this.f6268J = null;
        this.f6271M.m32451a();
    }

    /* renamed from: w */
    private void m32482w() {
        if (this.f6278j.mo31965i() != 1073741824) {
            int G = m32825G();
            float f = 0.0f;
            for (int i = 0; i < G; i++) {
                View j = m32732j(i);
                float e = this.f6278j.mo31970e(j);
                if (e >= f) {
                    if (((LayoutParams) j.getLayoutParams()).m32476a()) {
                        e = (e * 1.0f) / this.f6284r;
                    }
                    f = Math.max(f, e);
                }
            }
            int i2 = this.f6286t;
            int round = Math.round(f * this.f6284r);
            if (this.f6278j.mo31965i() == Integer.MIN_VALUE) {
                round = Math.min(round, this.f6278j.mo31967g());
            }
            m32508g(round);
            if (this.f6286t != i2) {
                for (int i3 = 0; i3 < G; i3++) {
                    View j2 = m32732j(i3);
                    LayoutParams layoutParams = (LayoutParams) j2.getLayoutParams();
                    if (!layoutParams.f6290c) {
                        if (!m32502l() || this.f6285s != 1) {
                            int i4 = layoutParams.f6289b.f6320f * this.f6286t;
                            int i5 = layoutParams.f6289b.f6320f * i2;
                            if (this.f6285s == 1) {
                                j2.offsetLeftAndRight(i4 - i5);
                            } else {
                                j2.offsetTopAndBottom(i4 - i5);
                            }
                        } else {
                            j2.offsetLeftAndRight(((-((this.f6284r - 1) - layoutParams.f6289b.f6320f)) * this.f6286t) - ((-((this.f6284r - 1) - layoutParams.f6289b.f6320f)) * i2));
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private void m32539a(C0836a aVar) {
        if (this.f6268J.f6300c > 0) {
            if (this.f6268J.f6300c == this.f6284r) {
                for (int i = 0; i < this.f6284r; i++) {
                    this.f6276h[i].m32431e();
                    int i2 = this.f6268J.f6301d[i];
                    if (i2 != Integer.MIN_VALUE) {
                        if (this.f6268J.f6306i) {
                            i2 += this.f6277i.mo31971e();
                        } else {
                            i2 += this.f6277i.mo31973d();
                        }
                    }
                    this.f6276h[i].m32435c(i2);
                }
            } else {
                this.f6268J.m32455a();
                SavedState savedState = this.f6268J;
                savedState.f6298a = savedState.f6299b;
            }
        }
        this.f6267I = this.f6268J.f6307j;
        m32534a(this.f6268J.f6305h);
        m32484v();
        if (this.f6268J.f6298a != -1) {
            this.f6281m = this.f6268J.f6298a;
            aVar.f6310c = this.f6268J.f6306i;
        } else {
            aVar.f6310c = this.f6280l;
        }
        if (this.f6268J.f6302e > 1) {
            this.f6283o.f6292a = this.f6268J.f6303f;
            this.f6283o.f6293b = this.f6268J.f6304g;
        }
    }

    /* renamed from: a */
    void m32540a(RecyclerView.C0829r rVar, C0836a aVar) {
        if (!m32523b(rVar, aVar) && !m32516c(rVar, aVar)) {
            aVar.m32448b();
            aVar.f6308a = 0;
        }
    }

    /* renamed from: c */
    private boolean m32516c(RecyclerView.C0829r rVar, C0836a aVar) {
        int i;
        if (this.f6266H) {
            i = m32479x(rVar.m32613i());
        } else {
            i = m32481w(rVar.m32613i());
        }
        aVar.f6308a = i;
        aVar.f6309b = Integer.MIN_VALUE;
        return true;
    }

    /* renamed from: b */
    boolean m32523b(RecyclerView.C0829r rVar, C0836a aVar) {
        int i;
        int i2;
        boolean z = false;
        if (rVar.m32620c() || (i = this.f6281m) == -1) {
            return false;
        }
        if (i < 0 || i >= rVar.m32613i()) {
            this.f6281m = -1;
            this.f6282n = Integer.MIN_VALUE;
            return false;
        }
        SavedState savedState = this.f6268J;
        if (savedState == null || savedState.f6298a == -1 || this.f6268J.f6300c < 1) {
            View c = mo11873c(this.f6281m);
            if (c != null) {
                aVar.f6308a = this.f6280l ? m32493q() : m32491r();
                if (this.f6282n != Integer.MIN_VALUE) {
                    if (aVar.f6310c) {
                        aVar.f6309b = (this.f6277i.mo31971e() - this.f6282n) - this.f6277i.mo31975b(c);
                    } else {
                        aVar.f6309b = (this.f6277i.mo31973d() + this.f6282n) - this.f6277i.mo31977a(c);
                    }
                    return true;
                } else if (this.f6277i.mo31970e(c) > this.f6277i.mo31967g()) {
                    if (aVar.f6310c) {
                        i2 = this.f6277i.mo31971e();
                    } else {
                        i2 = this.f6277i.mo31973d();
                    }
                    aVar.f6309b = i2;
                    return true;
                } else {
                    int a = this.f6277i.mo31977a(c) - this.f6277i.mo31973d();
                    if (a < 0) {
                        aVar.f6309b = -a;
                        return true;
                    }
                    int e = this.f6277i.mo31971e() - this.f6277i.mo31975b(c);
                    if (e < 0) {
                        aVar.f6309b = e;
                        return true;
                    }
                    aVar.f6309b = Integer.MIN_VALUE;
                }
            } else {
                aVar.f6308a = this.f6281m;
                int i3 = this.f6282n;
                if (i3 == Integer.MIN_VALUE) {
                    if (m32483v(aVar.f6308a) == 1) {
                        z = true;
                    }
                    aVar.f6310c = z;
                    aVar.m32448b();
                } else {
                    aVar.m32450a(i3);
                }
                aVar.f6311d = true;
            }
        } else {
            aVar.f6309b = Integer.MIN_VALUE;
            aVar.f6308a = this.f6281m;
        }
        return true;
    }

    /* renamed from: g */
    void m32508g(int i) {
        this.f6286t = i / this.f6284r;
        this.f6269K = View.MeasureSpec.makeMeasureSpec(i, this.f6278j.mo31965i());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: d */
    public boolean mo28430d() {
        return this.f6268J == null;
    }

    /* renamed from: a */
    public int[] m32533a(int[] iArr) {
        if (iArr == null) {
            iArr = new int[this.f6284r];
        } else if (iArr.length < this.f6284r) {
            throw new IllegalArgumentException("Provided int[]'s size must be more than or equal to span count. Expected:" + this.f6284r + ", array size:" + iArr.length);
        }
        for (int i = 0; i < this.f6284r; i++) {
            iArr[i] = this.f6276h[i].m32426j();
        }
        return iArr;
    }

    /* renamed from: b */
    public int[] m32521b(int[] iArr) {
        if (iArr == null) {
            iArr = new int[this.f6284r];
        } else if (iArr.length < this.f6284r) {
            throw new IllegalArgumentException("Provided int[]'s size must be more than or equal to span count. Expected:" + this.f6284r + ", array size:" + iArr.length);
        }
        for (int i = 0; i < this.f6284r; i++) {
            iArr[i] = this.f6276h[i].m32424l();
        }
        return iArr;
    }

    /* renamed from: c */
    public int[] m32514c(int[] iArr) {
        if (iArr == null) {
            iArr = new int[this.f6284r];
        } else if (iArr.length < this.f6284r) {
            throw new IllegalArgumentException("Provided int[]'s size must be more than or equal to span count. Expected:" + this.f6284r + ", array size:" + iArr.length);
        }
        for (int i = 0; i < this.f6284r; i++) {
            iArr[i] = this.f6276h[i].m32423m();
        }
        return iArr;
    }

    /* renamed from: d */
    public int[] m32512d(int[] iArr) {
        if (iArr == null) {
            iArr = new int[this.f6284r];
        } else if (iArr.length < this.f6284r) {
            throw new IllegalArgumentException("Provided int[]'s size must be more than or equal to span count. Expected:" + this.f6284r + ", array size:" + iArr.length);
        }
        for (int i = 0; i < this.f6284r; i++) {
            iArr[i] = this.f6276h[i].m32421o();
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: c */
    public int mo11871c(RecyclerView.C0829r rVar) {
        return m32524b(rVar);
    }

    /* renamed from: b */
    private int m32524b(RecyclerView.C0829r rVar) {
        if (m32825G() == 0) {
            return 0;
        }
        return ScrollbarHelper.m31954a(rVar, this.f6277i, m32522b(!this.f6273O), m32515c(!this.f6273O), this, this.f6273O, this.f6280l);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: d */
    public int mo11866d(RecyclerView.C0829r rVar) {
        return m32524b(rVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: e */
    public int mo11862e(RecyclerView.C0829r rVar) {
        return m32507i(rVar);
    }

    /* renamed from: i */
    private int m32507i(RecyclerView.C0829r rVar) {
        if (m32825G() == 0) {
            return 0;
        }
        return ScrollbarHelper.m31955a(rVar, this.f6277i, m32522b(!this.f6273O), m32515c(!this.f6273O), this, this.f6273O);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: f */
    public int mo11860f(RecyclerView.C0829r rVar) {
        return m32507i(rVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: g */
    public int mo11858g(RecyclerView.C0829r rVar) {
        return m32505j(rVar);
    }

    /* renamed from: j */
    private int m32505j(RecyclerView.C0829r rVar) {
        if (m32825G() == 0) {
            return 0;
        }
        return ScrollbarHelper.m31953b(rVar, this.f6277i, m32522b(!this.f6273O), m32515c(!this.f6273O), this, this.f6273O);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: h */
    public int mo11856h(RecyclerView.C0829r rVar) {
        return m32505j(rVar);
    }

    /* renamed from: a */
    private void m32550a(View view, LayoutParams layoutParams, boolean z) {
        if (layoutParams.f6290c) {
            if (this.f6285s == 1) {
                m32552a(view, this.f6269K, m32805a(m32821K(), m32823I(), m32819M() + m32817O(), layoutParams.height, true), z);
            } else {
                m32552a(view, m32805a(m32822J(), m32824H(), m32820L() + m32818N(), layoutParams.width, true), this.f6269K, z);
            }
        } else if (this.f6285s == 1) {
            m32552a(view, m32805a(this.f6286t, m32824H(), 0, layoutParams.width, false), m32805a(m32821K(), m32823I(), m32819M() + m32817O(), layoutParams.height, true), z);
        } else {
            m32552a(view, m32805a(m32822J(), m32824H(), m32820L() + m32818N(), layoutParams.width, true), m32805a(this.f6286t, m32823I(), 0, layoutParams.height, false), z);
        }
    }

    /* renamed from: a */
    private void m32552a(View view, int i, int i2, boolean z) {
        boolean z2;
        m32765b(view, this.f6270L);
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int b = m32529b(i, layoutParams.leftMargin + this.f6270L.left, layoutParams.rightMargin + this.f6270L.right);
        int b2 = m32529b(i2, layoutParams.topMargin + this.f6270L.top, layoutParams.bottomMargin + this.f6270L.bottom);
        if (z) {
            z2 = m32794a(view, b, b2, layoutParams);
        } else {
            z2 = m32766b(view, b, b2, layoutParams);
        }
        if (z2) {
            view.measure(b, b2);
        }
    }

    /* renamed from: b */
    private int m32529b(int i, int i2, int i3) {
        if (i2 == 0 && i3 == 0) {
            return i;
        }
        int mode = View.MeasureSpec.getMode(i);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - i2) - i3), mode) : i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public void mo11908a(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.f6268J = (SavedState) parcelable;
            m32717y();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: g */
    public Parcelable mo11859g() {
        int i;
        SavedState savedState = this.f6268J;
        if (savedState != null) {
            return new SavedState(savedState);
        }
        SavedState savedState2 = new SavedState();
        savedState2.f6305h = this.f6279k;
        savedState2.f6306i = this.f6266H;
        savedState2.f6307j = this.f6267I;
        LazySpanLookup lazySpanLookup = this.f6283o;
        if (lazySpanLookup == null || lazySpanLookup.f6292a == null) {
            savedState2.f6302e = 0;
        } else {
            savedState2.f6303f = this.f6283o.f6292a;
            savedState2.f6302e = savedState2.f6303f.length;
            savedState2.f6304g = this.f6283o.f6293b;
        }
        if (m32825G() > 0) {
            savedState2.f6298a = this.f6266H ? m32493q() : m32491r();
            savedState2.f6299b = m32499n();
            int i2 = this.f6284r;
            savedState2.f6300c = i2;
            savedState2.f6301d = new int[i2];
            for (int i3 = 0; i3 < this.f6284r; i3++) {
                if (this.f6266H) {
                    i = this.f6276h[i3].m32439b(Integer.MIN_VALUE);
                    if (i != Integer.MIN_VALUE) {
                        i -= this.f6277i.mo31971e();
                    }
                } else {
                    i = this.f6276h[i3].m32446a(Integer.MIN_VALUE);
                    if (i != Integer.MIN_VALUE) {
                        i -= this.f6277i.mo31973d();
                    }
                }
                savedState2.f6301d[i3] = i;
            }
        } else {
            savedState2.f6298a = -1;
            savedState2.f6299b = -1;
            savedState2.f6300c = 0;
        }
        return savedState2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public void mo32544a(RecyclerView.C0822m mVar, RecyclerView.C0829r rVar, View view, AccessibilityNodeInfoCompat dVar) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof LayoutParams)) {
            super.m32789a(view, dVar);
            return;
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        if (this.f6285s == 0) {
            dVar.m35055c(AccessibilityNodeInfoCompat.C0476c.m34963a(layoutParams2.m32474b(), layoutParams2.f6290c ? this.f6284r : 1, -1, -1, layoutParams2.f6290c, false));
        } else {
            dVar.m35055c(AccessibilityNodeInfoCompat.C0476c.m34963a(-1, -1, layoutParams2.m32474b(), layoutParams2.f6290c ? this.f6284r : 1, layoutParams2.f6290c, false));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public void mo32548a(AccessibilityEvent accessibilityEvent) {
        super.mo32548a(accessibilityEvent);
        if (m32825G() > 0) {
            View b = m32522b(false);
            View c = m32515c(false);
            if (b != null && c != null) {
                int e = m32746e(b);
                int e2 = m32746e(c);
                if (e < e2) {
                    accessibilityEvent.setFromIndex(e);
                    accessibilityEvent.setToIndex(e2);
                    return;
                }
                accessibilityEvent.setFromIndex(e2);
                accessibilityEvent.setToIndex(e);
            }
        }
    }

    /* renamed from: n */
    int m32499n() {
        View c = this.f6280l ? m32515c(true) : m32522b(true);
        if (c == null) {
            return -1;
        }
        return m32746e(c);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public int mo32545a(RecyclerView.C0822m mVar, RecyclerView.C0829r rVar) {
        if (this.f6285s == 0) {
            return this.f6284r;
        }
        return super.mo32545a(mVar, rVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: b */
    public int mo32526b(RecyclerView.C0822m mVar, RecyclerView.C0829r rVar) {
        if (this.f6285s == 1) {
            return this.f6284r;
        }
        return super.mo32526b(mVar, rVar);
    }

    /* renamed from: b */
    View m32522b(boolean z) {
        int d = this.f6277i.mo31973d();
        int e = this.f6277i.mo31971e();
        int G = m32825G();
        View view = null;
        for (int i = 0; i < G; i++) {
            View j = m32732j(i);
            int a = this.f6277i.mo31977a(j);
            if (this.f6277i.mo31975b(j) > d && a < e) {
                if (a >= d || !z) {
                    return j;
                }
                if (view == null) {
                    view = j;
                }
            }
        }
        return view;
    }

    /* renamed from: c */
    View m32515c(boolean z) {
        int d = this.f6277i.mo31973d();
        int e = this.f6277i.mo31971e();
        View view = null;
        for (int G = m32825G() - 1; G >= 0; G--) {
            View j = m32732j(G);
            int a = this.f6277i.mo31977a(j);
            int b = this.f6277i.mo31975b(j);
            if (b > d && a < e) {
                if (b <= e || !z) {
                    return j;
                }
                if (view == null) {
                    view = j;
                }
            }
        }
        return view;
    }

    /* renamed from: b */
    private void m32525b(RecyclerView.C0822m mVar, RecyclerView.C0829r rVar, boolean z) {
        int e;
        int s = m32489s(Integer.MIN_VALUE);
        if (s != Integer.MIN_VALUE && (e = this.f6277i.mo31971e() - s) > 0) {
            int i = e - (-m32518c(-e, mVar, rVar));
            if (z && i > 0) {
                this.f6277i.mo31978a(i);
            }
        }
    }

    /* renamed from: c */
    private void m32517c(RecyclerView.C0822m mVar, RecyclerView.C0829r rVar, boolean z) {
        int d;
        int r = m32490r(Integer.MAX_VALUE);
        if (r != Integer.MAX_VALUE && (d = r - this.f6277i.mo31973d()) > 0) {
            int c = d - m32518c(d, mVar, rVar);
            if (z && c > 0) {
                this.f6277i.mo31978a(-c);
            }
        }
    }

    /* renamed from: b */
    private void m32528b(int i, RecyclerView.C0829r rVar) {
        int i2;
        int i3;
        int f;
        LayoutState pVar = this.f6263E;
        boolean z = false;
        pVar.f6739h = 0;
        pVar.f6740i = i;
        if (!m32829C() || (f = rVar.m32616f()) == -1) {
            i3 = 0;
            i2 = 0;
        } else {
            if (this.f6280l == (f < i)) {
                i3 = this.f6277i.mo31967g();
                i2 = 0;
            } else {
                i2 = this.f6277i.mo31967g();
                i3 = 0;
            }
        }
        if (m32830B()) {
            this.f6263E.f6743l = this.f6277i.mo31973d() - i2;
            this.f6263E.f6744m = this.f6277i.mo31971e() + i3;
        } else {
            this.f6263E.f6744m = this.f6277i.mo31969f() + i3;
            this.f6263E.f6743l = -i2;
        }
        LayoutState pVar2 = this.f6263E;
        pVar2.f6745n = false;
        pVar2.f6738g = true;
        if (this.f6277i.mo31965i() == 0 && this.f6277i.mo31969f() == 0) {
            z = true;
        }
        pVar2.f6746o = z;
    }

    /* renamed from: n */
    private void m32498n(int i) {
        LayoutState pVar = this.f6263E;
        pVar.f6742k = i;
        int i2 = 1;
        if (this.f6280l != (i == -1)) {
            i2 = -1;
        }
        pVar.f6741j = i2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: k */
    public void mo32503k(int i) {
        super.mo32503k(i);
        for (int i2 = 0; i2 < this.f6284r; i2++) {
            this.f6276h[i2].m32432d(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: l */
    public void mo32501l(int i) {
        super.mo32501l(i);
        for (int i2 = 0; i2 < this.f6284r; i2++) {
            this.f6276h[i2].m32432d(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: b */
    public void mo24137b(RecyclerView recyclerView, int i, int i2) {
        m32519c(i, i2, 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public void mo24149a(RecyclerView recyclerView, int i, int i2) {
        m32519c(i, i2, 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public void mo24151a(RecyclerView recyclerView) {
        this.f6283o.m32473a();
        m32717y();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public void mo24148a(RecyclerView recyclerView, int i, int i2, int i3) {
        m32519c(i, i2, 8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public void mo24147a(RecyclerView recyclerView, int i, int i2, Object obj) {
        m32519c(i, i2, 4);
    }

    /* renamed from: c */
    private void m32519c(int i, int i2, int i3) {
        int i4;
        int i5;
        int q = this.f6280l ? m32493q() : m32491r();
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
        this.f6283o.m32467b(i5);
        if (i3 != 8) {
            switch (i3) {
                case 1:
                    this.f6283o.m32466b(i, i2);
                    break;
                case 2:
                    this.f6283o.m32471a(i, i2);
                    break;
            }
        } else {
            this.f6283o.m32471a(i, 1);
            this.f6283o.m32466b(i2, 1);
        }
        if (i4 > q) {
            if (i5 <= (this.f6280l ? m32491r() : m32493q())) {
                m32717y();
            }
        }
    }

    /* renamed from: a */
    private int m32541a(RecyclerView.C0822m mVar, LayoutState pVar, RecyclerView.C0829r rVar) {
        int i;
        int i2;
        int i3;
        int i4;
        C0837b bVar;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z;
        int i10;
        int i11;
        C0837b bVar2;
        boolean z2 = false;
        this.f6264F.set(0, this.f6284r, true);
        if (this.f6263E.f6746o) {
            i = pVar.f6742k == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
        } else if (pVar.f6742k == 1) {
            i = pVar.f6744m + pVar.f6739h;
        } else {
            i = pVar.f6743l - pVar.f6739h;
        }
        m32530b(pVar.f6742k, i);
        if (this.f6280l) {
            i2 = this.f6277i.mo31971e();
        } else {
            i2 = this.f6277i.mo31973d();
        }
        boolean z3 = false;
        while (true) {
            if (pVar.m32035a(rVar)) {
                if (!this.f6263E.f6746o && this.f6264F.isEmpty()) {
                    i3 = 0;
                    break;
                }
                View a = pVar.m32036a(mVar);
                LayoutParams layoutParams = (LayoutParams) a.getLayoutParams();
                int h = layoutParams.m32849h();
                int c = this.f6283o.m32465c(h);
                boolean z4 = c == -1;
                if (z4) {
                    if (layoutParams.f6290c) {
                        C0837b[] bVarArr = this.f6276h;
                        char c2 = z2 ? 1 : 0;
                        char c3 = z2 ? 1 : 0;
                        bVar2 = bVarArr[c2];
                    } else {
                        bVar2 = m32536a(pVar);
                    }
                    this.f6283o.m32469a(h, bVar2);
                    bVar = bVar2;
                } else {
                    bVar = this.f6276h[c];
                }
                layoutParams.f6289b = bVar;
                if (pVar.f6742k == 1) {
                    m32756c(a);
                } else {
                    int i12 = z2 ? 1 : 0;
                    int i13 = z2 ? 1 : 0;
                    m32769b(a, i12);
                }
                m32550a(a, layoutParams, z2);
                if (pVar.f6742k == 1) {
                    if (layoutParams.f6290c) {
                        i11 = m32489s(i2);
                    } else {
                        i11 = bVar.m32439b(i2);
                    }
                    i5 = this.f6277i.mo31970e(a) + i11;
                    if (z4 && layoutParams.f6290c) {
                        LazySpanLookup.FullSpanItem o = m32496o(i11);
                        o.f6295b = -1;
                        o.f6294a = h;
                        this.f6283o.m32468a(o);
                    }
                    i6 = i11;
                } else {
                    if (layoutParams.f6290c) {
                        i10 = m32490r(i2);
                    } else {
                        i10 = bVar.m32446a(i2);
                    }
                    i6 = i10 - this.f6277i.mo31970e(a);
                    if (z4 && layoutParams.f6290c) {
                        LazySpanLookup.FullSpanItem p = m32494p(i10);
                        p.f6295b = 1;
                        p.f6294a = h;
                        this.f6283o.m32468a(p);
                    }
                    i5 = i10;
                }
                if (layoutParams.f6290c && pVar.f6741j == -1) {
                    if (z4) {
                        this.f6272N = true;
                    } else {
                        if (pVar.f6742k == 1) {
                            z = !m32497o();
                        } else {
                            z = !m32495p();
                        }
                        if (z) {
                            LazySpanLookup.FullSpanItem f = this.f6283o.m32460f(h);
                            if (f != null) {
                                f.f6297d = true;
                            }
                            this.f6272N = true;
                        }
                    }
                }
                m32551a(a, layoutParams, pVar);
                if (!m32502l() || this.f6285s != 1) {
                    if (layoutParams.f6290c) {
                        i9 = this.f6278j.mo31973d();
                    } else {
                        i9 = (bVar.f6320f * this.f6286t) + this.f6278j.mo31973d();
                    }
                    i7 = this.f6278j.mo31970e(a) + i9;
                    i8 = i9;
                } else {
                    int e = layoutParams.f6290c ? this.f6278j.mo31971e() : this.f6278j.mo31971e() - (((this.f6284r - 1) - bVar.f6320f) * this.f6286t);
                    i8 = e - this.f6278j.mo31970e(a);
                    i7 = e;
                }
                if (this.f6285s == 1) {
                    m32767b(a, i8, i6, i7, i5);
                } else {
                    m32767b(a, i6, i8, i5, i7);
                }
                if (layoutParams.f6290c) {
                    m32530b(this.f6263E.f6742k, i);
                } else {
                    m32537a(bVar, this.f6263E.f6742k, i);
                }
                m32542a(mVar, this.f6263E);
                if (this.f6263E.f6745n && a.hasFocusable()) {
                    if (layoutParams.f6290c) {
                        this.f6264F.clear();
                    } else {
                        this.f6264F.set(bVar.f6320f, false);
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
            m32542a(mVar, this.f6263E);
        }
        if (this.f6263E.f6742k == -1) {
            i4 = this.f6277i.mo31973d() - m32490r(this.f6277i.mo31973d());
        } else {
            i4 = m32489s(this.f6277i.mo31971e()) - this.f6277i.mo31971e();
        }
        return i4 > 0 ? Math.min(pVar.f6739h, i4) : i3;
    }

    /* renamed from: o */
    private LazySpanLookup.FullSpanItem m32496o(int i) {
        LazySpanLookup.FullSpanItem fullSpanItem = new LazySpanLookup.FullSpanItem();
        fullSpanItem.f6296c = new int[this.f6284r];
        for (int i2 = 0; i2 < this.f6284r; i2++) {
            fullSpanItem.f6296c[i2] = i - this.f6276h[i2].m32439b(i);
        }
        return fullSpanItem;
    }

    /* renamed from: p */
    private LazySpanLookup.FullSpanItem m32494p(int i) {
        LazySpanLookup.FullSpanItem fullSpanItem = new LazySpanLookup.FullSpanItem();
        fullSpanItem.f6296c = new int[this.f6284r];
        for (int i2 = 0; i2 < this.f6284r; i2++) {
            fullSpanItem.f6296c[i2] = this.f6276h[i2].m32446a(i) - i;
        }
        return fullSpanItem;
    }

    /* renamed from: a */
    private void m32551a(View view, LayoutParams layoutParams, LayoutState pVar) {
        if (pVar.f6742k == 1) {
            if (layoutParams.f6290c) {
                m32480w(view);
            } else {
                layoutParams.f6289b.m32437b(view);
            }
        } else if (layoutParams.f6290c) {
            m32478x(view);
        } else {
            layoutParams.f6289b.m32442a(view);
        }
    }

    /* renamed from: a */
    private void m32542a(RecyclerView.C0822m mVar, LayoutState pVar) {
        int i;
        int i2;
        if (pVar.f6738g && !pVar.f6746o) {
            if (pVar.f6739h == 0) {
                if (pVar.f6742k == -1) {
                    m32527b(mVar, pVar.f6744m);
                } else {
                    m32546a(mVar, pVar.f6743l);
                }
            } else if (pVar.f6742k == -1) {
                int q = pVar.f6743l - m32492q(pVar.f6743l);
                if (q < 0) {
                    i2 = pVar.f6744m;
                } else {
                    i2 = pVar.f6744m - Math.min(q, pVar.f6739h);
                }
                m32527b(mVar, i2);
            } else {
                int t = m32487t(pVar.f6744m) - pVar.f6744m;
                if (t < 0) {
                    i = pVar.f6743l;
                } else {
                    i = Math.min(t, pVar.f6739h) + pVar.f6743l;
                }
                m32546a(mVar, i);
            }
        }
    }

    /* renamed from: w */
    private void m32480w(View view) {
        for (int i = this.f6284r - 1; i >= 0; i--) {
            this.f6276h[i].m32437b(view);
        }
    }

    /* renamed from: x */
    private void m32478x(View view) {
        for (int i = this.f6284r - 1; i >= 0; i--) {
            this.f6276h[i].m32442a(view);
        }
    }

    /* renamed from: b */
    private void m32530b(int i, int i2) {
        for (int i3 = 0; i3 < this.f6284r; i3++) {
            if (!this.f6276h[i3].f6316b.isEmpty()) {
                m32537a(this.f6276h[i3], i, i2);
            }
        }
    }

    /* renamed from: a */
    private void m32537a(C0837b bVar, int i, int i2) {
        int i3 = bVar.m32427i();
        if (i == -1) {
            if (bVar.m32440b() + i3 <= i2) {
                this.f6264F.set(bVar.f6320f, false);
            }
        } else if (bVar.m32433d() - i3 >= i2) {
            this.f6264F.set(bVar.f6320f, false);
        }
    }

    /* renamed from: q */
    private int m32492q(int i) {
        int a = this.f6276h[0].m32446a(i);
        for (int i2 = 1; i2 < this.f6284r; i2++) {
            int a2 = this.f6276h[i2].m32446a(i);
            if (a2 > a) {
                a = a2;
            }
        }
        return a;
    }

    /* renamed from: r */
    private int m32490r(int i) {
        int a = this.f6276h[0].m32446a(i);
        for (int i2 = 1; i2 < this.f6284r; i2++) {
            int a2 = this.f6276h[i2].m32446a(i);
            if (a2 < a) {
                a = a2;
            }
        }
        return a;
    }

    /* renamed from: o */
    boolean m32497o() {
        int b = this.f6276h[0].m32439b(Integer.MIN_VALUE);
        for (int i = 1; i < this.f6284r; i++) {
            if (this.f6276h[i].m32439b(Integer.MIN_VALUE) != b) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: p */
    boolean m32495p() {
        int a = this.f6276h[0].m32446a(Integer.MIN_VALUE);
        for (int i = 1; i < this.f6284r; i++) {
            if (this.f6276h[i].m32446a(Integer.MIN_VALUE) != a) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: s */
    private int m32489s(int i) {
        int b = this.f6276h[0].m32439b(i);
        for (int i2 = 1; i2 < this.f6284r; i2++) {
            int b2 = this.f6276h[i2].m32439b(i);
            if (b2 > b) {
                b = b2;
            }
        }
        return b;
    }

    /* renamed from: t */
    private int m32487t(int i) {
        int b = this.f6276h[0].m32439b(i);
        for (int i2 = 1; i2 < this.f6284r; i2++) {
            int b2 = this.f6276h[i2].m32439b(i);
            if (b2 < b) {
                b = b2;
            }
        }
        return b;
    }

    /* renamed from: a */
    private void m32546a(RecyclerView.C0822m mVar, int i) {
        while (m32825G() > 0) {
            View j = m32732j(0);
            if (this.f6277i.mo31975b(j) <= i && this.f6277i.mo31974c(j) <= i) {
                LayoutParams layoutParams = (LayoutParams) j.getLayoutParams();
                if (layoutParams.f6290c) {
                    for (int i2 = 0; i2 < this.f6284r; i2++) {
                        if (this.f6276h[i2].f6316b.size() == 1) {
                            return;
                        }
                    }
                    for (int i3 = 0; i3 < this.f6284r; i3++) {
                        this.f6276h[i3].m32428h();
                    }
                } else if (layoutParams.f6289b.f6316b.size() != 1) {
                    layoutParams.f6289b.m32428h();
                } else {
                    return;
                }
                m32764b(j, mVar);
            } else {
                return;
            }
        }
    }

    /* renamed from: b */
    private void m32527b(RecyclerView.C0822m mVar, int i) {
        for (int G = m32825G() - 1; G >= 0; G--) {
            View j = m32732j(G);
            if (this.f6277i.mo31977a(j) >= i && this.f6277i.mo31972d(j) >= i) {
                LayoutParams layoutParams = (LayoutParams) j.getLayoutParams();
                if (layoutParams.f6290c) {
                    for (int i2 = 0; i2 < this.f6284r; i2++) {
                        if (this.f6276h[i2].f6316b.size() == 1) {
                            return;
                        }
                    }
                    for (int i3 = 0; i3 < this.f6284r; i3++) {
                        this.f6276h[i3].m32429g();
                    }
                } else if (layoutParams.f6289b.f6316b.size() != 1) {
                    layoutParams.f6289b.m32429g();
                } else {
                    return;
                }
                m32764b(j, mVar);
            } else {
                return;
            }
        }
    }

    /* renamed from: u */
    private boolean m32485u(int i) {
        if (this.f6285s == 0) {
            return (i == -1) != this.f6280l;
        }
        return ((i == -1) == this.f6280l) == m32502l();
    }

    /* renamed from: a */
    private C0837b m32536a(LayoutState pVar) {
        int i;
        int i2;
        int i3 = -1;
        if (m32485u(pVar.f6742k)) {
            i2 = this.f6284r - 1;
            i = -1;
        } else {
            i2 = 0;
            i3 = this.f6284r;
            i = 1;
        }
        C0837b bVar = null;
        if (pVar.f6742k == 1) {
            int i4 = Integer.MAX_VALUE;
            int d = this.f6277i.mo31973d();
            while (i2 != i3) {
                C0837b bVar2 = this.f6276h[i2];
                int b = bVar2.m32439b(d);
                if (b < i4) {
                    bVar = bVar2;
                    i4 = b;
                }
                i2 += i;
            }
            return bVar;
        }
        int i5 = Integer.MIN_VALUE;
        int e = this.f6277i.mo31971e();
        while (i2 != i3) {
            C0837b bVar3 = this.f6276h[i2];
            int a = bVar3.m32446a(e);
            if (a > i5) {
                bVar = bVar3;
                i5 = a;
            }
            i2 += i;
        }
        return bVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: i */
    public boolean mo7841i() {
        return this.f6285s == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: h */
    public boolean mo11857h() {
        return this.f6285s == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public int mo7754a(int i, RecyclerView.C0822m mVar, RecyclerView.C0829r rVar) {
        return m32518c(i, mVar, rVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: b */
    public int mo7750b(int i, RecyclerView.C0822m mVar, RecyclerView.C0829r rVar) {
        return m32518c(i, mVar, rVar);
    }

    /* renamed from: v */
    private int m32483v(int i) {
        if (m32825G() == 0) {
            return this.f6280l ? 1 : -1;
        }
        return (i < m32491r()) != this.f6280l ? -1 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0826q.AbstractC0828b
    /* renamed from: d */
    public PointF mo32513d(int i) {
        int v = m32483v(i);
        PointF pointF = new PointF();
        if (v == 0) {
            return null;
        }
        if (this.f6285s == 0) {
            pointF.x = v;
            pointF.y = 0.0f;
        } else {
            pointF.x = 0.0f;
            pointF.y = v;
        }
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public void mo11900a(RecyclerView recyclerView, RecyclerView.C0829r rVar, int i) {
        LinearSmoothScroller qVar = new LinearSmoothScroller(recyclerView.getContext());
        qVar.m32648c(i);
        m32779a(qVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: e */
    public void mo11864e(int i) {
        SavedState savedState = this.f6268J;
        if (!(savedState == null || savedState.f6298a == i)) {
            this.f6268J.m32454b();
        }
        this.f6281m = i;
        this.f6282n = Integer.MIN_VALUE;
        m32717y();
    }

    /* renamed from: a */
    public void m32557a(int i, int i2) {
        SavedState savedState = this.f6268J;
        if (savedState != null) {
            savedState.m32454b();
        }
        this.f6281m = i;
        this.f6282n = i2;
        m32717y();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: a */
    public void mo32556a(int i, int i2, RecyclerView.C0829r rVar, RecyclerView.AbstractC0811g.AbstractC0814a aVar) {
        int i3;
        if (this.f6285s != 0) {
            i = i2;
        }
        if (!(m32825G() == 0 || i == 0)) {
            m32555a(i, rVar);
            int[] iArr = this.f6274P;
            if (iArr == null || iArr.length < this.f6284r) {
                this.f6274P = new int[this.f6284r];
            }
            int i4 = 0;
            for (int i5 = 0; i5 < this.f6284r; i5++) {
                if (this.f6263E.f6741j == -1) {
                    i3 = this.f6263E.f6743l - this.f6276h[i5].m32446a(this.f6263E.f6743l);
                } else {
                    i3 = this.f6276h[i5].m32439b(this.f6263E.f6744m) - this.f6263E.f6744m;
                }
                if (i3 >= 0) {
                    this.f6274P[i4] = i3;
                    i4++;
                }
            }
            Arrays.sort(this.f6274P, 0, i4);
            for (int i6 = 0; i6 < i4 && this.f6263E.m32035a(rVar); i6++) {
                aVar.mo32113b(this.f6263E.f6740i, this.f6274P[i6]);
                this.f6263E.f6740i += this.f6263E.f6741j;
            }
        }
    }

    /* renamed from: a */
    void m32555a(int i, RecyclerView.C0829r rVar) {
        int i2;
        int i3;
        if (i > 0) {
            i3 = m32493q();
            i2 = 1;
        } else {
            i3 = m32491r();
            i2 = -1;
        }
        this.f6263E.f6738g = true;
        m32528b(i3, rVar);
        m32498n(i2);
        LayoutState pVar = this.f6263E;
        pVar.f6740i = i3 + pVar.f6741j;
        this.f6263E.f6739h = Math.abs(i);
    }

    /* renamed from: c */
    int m32518c(int i, RecyclerView.C0822m mVar, RecyclerView.C0829r rVar) {
        if (m32825G() == 0 || i == 0) {
            return 0;
        }
        m32555a(i, rVar);
        int a = m32541a(mVar, this.f6263E, rVar);
        if (this.f6263E.f6739h >= a) {
            i = i < 0 ? -a : a;
        }
        this.f6277i.mo31978a(-i);
        this.f6266H = this.f6280l;
        LayoutState pVar = this.f6263E;
        pVar.f6739h = 0;
        m32542a(mVar, pVar);
        return i;
    }

    /* renamed from: q */
    int m32493q() {
        int G = m32825G();
        if (G == 0) {
            return 0;
        }
        return m32746e(m32732j(G - 1));
    }

    /* renamed from: r */
    int m32491r() {
        if (m32825G() == 0) {
            return 0;
        }
        return m32746e(m32732j(0));
    }

    /* renamed from: w */
    private int m32481w(int i) {
        int G = m32825G();
        for (int i2 = 0; i2 < G; i2++) {
            int e = m32746e(m32732j(i2));
            if (e >= 0 && e < i) {
                return e;
            }
        }
        return 0;
    }

    /* renamed from: x */
    private int m32479x(int i) {
        for (int G = m32825G() - 1; G >= 0; G--) {
            int e = m32746e(m32732j(G));
            if (e >= 0 && e < i) {
                return e;
            }
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public RecyclerView.LayoutParams mo6856a() {
        if (this.f6285s == 0) {
            return new LayoutParams(-2, -1);
        }
        return new LayoutParams(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public RecyclerView.LayoutParams mo32554a(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public RecyclerView.LayoutParams mo32549a(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new LayoutParams(layoutParams);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public boolean mo32547a(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    /* renamed from: t */
    public int m32488t() {
        return this.f6285s;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    @Nullable
    /* renamed from: a */
    public View mo11906a(View view, int i, RecyclerView.C0822m mVar, RecyclerView.C0829r rVar) {
        View g;
        int i2;
        int i3;
        int i4;
        int i5;
        View a;
        if (m32825G() == 0 || (g = m32738g(view)) == null) {
            return null;
        }
        m32484v();
        int y = m32477y(i);
        if (y == Integer.MIN_VALUE) {
            return null;
        }
        LayoutParams layoutParams = (LayoutParams) g.getLayoutParams();
        boolean z = layoutParams.f6290c;
        C0837b bVar = layoutParams.f6289b;
        if (y == 1) {
            i2 = m32493q();
        } else {
            i2 = m32491r();
        }
        m32528b(i2, rVar);
        m32498n(y);
        LayoutState pVar = this.f6263E;
        pVar.f6740i = pVar.f6741j + i2;
        this.f6263E.f6739h = (int) (this.f6277i.mo31967g() * f6262q);
        LayoutState pVar2 = this.f6263E;
        pVar2.f6745n = true;
        pVar2.f6738g = false;
        m32541a(mVar, pVar2, rVar);
        this.f6266H = this.f6280l;
        if (!(z || (a = bVar.m32445a(i2, y)) == null || a == g)) {
            return a;
        }
        if (m32485u(y)) {
            for (int i6 = this.f6284r - 1; i6 >= 0; i6--) {
                View a2 = this.f6276h[i6].m32445a(i2, y);
                if (!(a2 == null || a2 == g)) {
                    return a2;
                }
            }
        } else {
            for (int i7 = 0; i7 < this.f6284r; i7++) {
                View a3 = this.f6276h[i7].m32445a(i2, y);
                if (!(a3 == null || a3 == g)) {
                    return a3;
                }
            }
        }
        boolean z2 = (this.f6279k ^ true) == (y == -1);
        if (!z) {
            if (z2) {
                i5 = bVar.m32425k();
            } else {
                i5 = bVar.m32422n();
            }
            View c = mo11873c(i5);
            if (!(c == null || c == g)) {
                return c;
            }
        }
        if (m32485u(y)) {
            for (int i8 = this.f6284r - 1; i8 >= 0; i8--) {
                if (i8 != bVar.f6320f) {
                    if (z2) {
                        i4 = this.f6276h[i8].m32425k();
                    } else {
                        i4 = this.f6276h[i8].m32422n();
                    }
                    View c2 = mo11873c(i4);
                    if (!(c2 == null || c2 == g)) {
                        return c2;
                    }
                }
            }
        } else {
            for (int i9 = 0; i9 < this.f6284r; i9++) {
                if (z2) {
                    i3 = this.f6276h[i9].m32425k();
                } else {
                    i3 = this.f6276h[i9].m32422n();
                }
                View c3 = mo11873c(i3);
                if (!(c3 == null || c3 == g)) {
                    return c3;
                }
            }
        }
        return null;
    }

    /* renamed from: y */
    private int m32477y(int i) {
        if (i == 17) {
            return this.f6285s == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i == 33) {
            return this.f6285s == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i == 66) {
            return this.f6285s == 0 ? 1 : Integer.MIN_VALUE;
        }
        if (i == 130) {
            return this.f6285s == 1 ? 1 : Integer.MIN_VALUE;
        }
        switch (i) {
            case 1:
                return (this.f6285s != 1 && m32502l()) ? 1 : -1;
            case 2:
                return (this.f6285s != 1 && m32502l()) ? -1 : 1;
            default:
                return Integer.MIN_VALUE;
        }
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends RecyclerView.LayoutParams {

        /* renamed from: a */
        public static final int f6288a = -1;

        /* renamed from: b */
        C0837b f6289b;

        /* renamed from: c */
        boolean f6290c;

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
        public void m32475a(boolean z) {
            this.f6290c = z;
        }

        /* renamed from: a */
        public boolean m32476a() {
            return this.f6290c;
        }

        /* renamed from: b */
        public final int m32474b() {
            C0837b bVar = this.f6289b;
            if (bVar == null) {
                return -1;
            }
            return bVar.f6320f;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$b */
    /* loaded from: classes.dex */
    public class C0837b {

        /* renamed from: a */
        static final int f6315a = Integer.MIN_VALUE;

        /* renamed from: b */
        ArrayList<View> f6316b = new ArrayList<>();

        /* renamed from: c */
        int f6317c = Integer.MIN_VALUE;

        /* renamed from: d */
        int f6318d = Integer.MIN_VALUE;

        /* renamed from: e */
        int f6319e = 0;

        /* renamed from: f */
        final int f6320f;

        C0837b(int i) {
            this.f6320f = i;
        }

        /* renamed from: a */
        int m32446a(int i) {
            int i2 = this.f6317c;
            if (i2 != Integer.MIN_VALUE) {
                return i2;
            }
            if (this.f6316b.size() == 0) {
                return i;
            }
            m32447a();
            return this.f6317c;
        }

        /* renamed from: a */
        void m32447a() {
            LazySpanLookup.FullSpanItem f;
            View view = this.f6316b.get(0);
            LayoutParams c = m32434c(view);
            this.f6317c = StaggeredGridLayoutManager.this.f6277i.mo31977a(view);
            if (c.f6290c && (f = StaggeredGridLayoutManager.this.f6283o.m32460f(c.m32849h())) != null && f.f6295b == -1) {
                this.f6317c -= f.m32458a(this.f6320f);
            }
        }

        /* renamed from: b */
        int m32440b() {
            int i = this.f6317c;
            if (i != Integer.MIN_VALUE) {
                return i;
            }
            m32447a();
            return this.f6317c;
        }

        /* renamed from: b */
        int m32439b(int i) {
            int i2 = this.f6318d;
            if (i2 != Integer.MIN_VALUE) {
                return i2;
            }
            if (this.f6316b.size() == 0) {
                return i;
            }
            m32436c();
            return this.f6318d;
        }

        /* renamed from: c */
        void m32436c() {
            LazySpanLookup.FullSpanItem f;
            ArrayList<View> arrayList = this.f6316b;
            View view = arrayList.get(arrayList.size() - 1);
            LayoutParams c = m32434c(view);
            this.f6318d = StaggeredGridLayoutManager.this.f6277i.mo31975b(view);
            if (c.f6290c && (f = StaggeredGridLayoutManager.this.f6283o.m32460f(c.m32849h())) != null && f.f6295b == 1) {
                this.f6318d += f.m32458a(this.f6320f);
            }
        }

        /* renamed from: d */
        int m32433d() {
            int i = this.f6318d;
            if (i != Integer.MIN_VALUE) {
                return i;
            }
            m32436c();
            return this.f6318d;
        }

        /* renamed from: a */
        void m32442a(View view) {
            LayoutParams c = m32434c(view);
            c.f6289b = this;
            this.f6316b.add(0, view);
            this.f6317c = Integer.MIN_VALUE;
            if (this.f6316b.size() == 1) {
                this.f6318d = Integer.MIN_VALUE;
            }
            if (c.m32852e() || c.m32851f()) {
                this.f6319e += StaggeredGridLayoutManager.this.f6277i.mo31970e(view);
            }
        }

        /* renamed from: b */
        void m32437b(View view) {
            LayoutParams c = m32434c(view);
            c.f6289b = this;
            this.f6316b.add(view);
            this.f6318d = Integer.MIN_VALUE;
            if (this.f6316b.size() == 1) {
                this.f6317c = Integer.MIN_VALUE;
            }
            if (c.m32852e() || c.m32851f()) {
                this.f6319e += StaggeredGridLayoutManager.this.f6277i.mo31970e(view);
            }
        }

        /* renamed from: a */
        void m32441a(boolean z, int i) {
            int i2;
            if (z) {
                i2 = m32439b(Integer.MIN_VALUE);
            } else {
                i2 = m32446a(Integer.MIN_VALUE);
            }
            m32431e();
            if (i2 != Integer.MIN_VALUE) {
                if (z && i2 < StaggeredGridLayoutManager.this.f6277i.mo31971e()) {
                    return;
                }
                if (z || i2 <= StaggeredGridLayoutManager.this.f6277i.mo31973d()) {
                    if (i != Integer.MIN_VALUE) {
                        i2 += i;
                    }
                    this.f6318d = i2;
                    this.f6317c = i2;
                }
            }
        }

        /* renamed from: e */
        void m32431e() {
            this.f6316b.clear();
            m32430f();
            this.f6319e = 0;
        }

        /* renamed from: f */
        void m32430f() {
            this.f6317c = Integer.MIN_VALUE;
            this.f6318d = Integer.MIN_VALUE;
        }

        /* renamed from: c */
        void m32435c(int i) {
            this.f6317c = i;
            this.f6318d = i;
        }

        /* renamed from: g */
        void m32429g() {
            int size = this.f6316b.size();
            View remove = this.f6316b.remove(size - 1);
            LayoutParams c = m32434c(remove);
            c.f6289b = null;
            if (c.m32852e() || c.m32851f()) {
                this.f6319e -= StaggeredGridLayoutManager.this.f6277i.mo31970e(remove);
            }
            if (size == 1) {
                this.f6317c = Integer.MIN_VALUE;
            }
            this.f6318d = Integer.MIN_VALUE;
        }

        /* renamed from: h */
        void m32428h() {
            View remove = this.f6316b.remove(0);
            LayoutParams c = m32434c(remove);
            c.f6289b = null;
            if (this.f6316b.size() == 0) {
                this.f6318d = Integer.MIN_VALUE;
            }
            if (c.m32852e() || c.m32851f()) {
                this.f6319e -= StaggeredGridLayoutManager.this.f6277i.mo31970e(remove);
            }
            this.f6317c = Integer.MIN_VALUE;
        }

        /* renamed from: i */
        public int m32427i() {
            return this.f6319e;
        }

        /* renamed from: c */
        LayoutParams m32434c(View view) {
            return (LayoutParams) view.getLayoutParams();
        }

        /* renamed from: d */
        void m32432d(int i) {
            int i2 = this.f6317c;
            if (i2 != Integer.MIN_VALUE) {
                this.f6317c = i2 + i;
            }
            int i3 = this.f6318d;
            if (i3 != Integer.MIN_VALUE) {
                this.f6318d = i3 + i;
            }
        }

        /* renamed from: j */
        public int m32426j() {
            if (StaggeredGridLayoutManager.this.f6279k) {
                return m32444a(this.f6316b.size() - 1, -1, false);
            }
            return m32444a(0, this.f6316b.size(), false);
        }

        /* renamed from: k */
        public int m32425k() {
            if (StaggeredGridLayoutManager.this.f6279k) {
                return m32438b(this.f6316b.size() - 1, -1, true);
            }
            return m32438b(0, this.f6316b.size(), true);
        }

        /* renamed from: l */
        public int m32424l() {
            if (StaggeredGridLayoutManager.this.f6279k) {
                return m32444a(this.f6316b.size() - 1, -1, true);
            }
            return m32444a(0, this.f6316b.size(), true);
        }

        /* renamed from: m */
        public int m32423m() {
            if (StaggeredGridLayoutManager.this.f6279k) {
                return m32444a(0, this.f6316b.size(), false);
            }
            return m32444a(this.f6316b.size() - 1, -1, false);
        }

        /* renamed from: n */
        public int m32422n() {
            if (StaggeredGridLayoutManager.this.f6279k) {
                return m32438b(0, this.f6316b.size(), true);
            }
            return m32438b(this.f6316b.size() - 1, -1, true);
        }

        /* renamed from: o */
        public int m32421o() {
            if (StaggeredGridLayoutManager.this.f6279k) {
                return m32444a(0, this.f6316b.size(), true);
            }
            return m32444a(this.f6316b.size() - 1, -1, true);
        }

        /* renamed from: a */
        int m32443a(int i, int i2, boolean z, boolean z2, boolean z3) {
            int d = StaggeredGridLayoutManager.this.f6277i.mo31973d();
            int e = StaggeredGridLayoutManager.this.f6277i.mo31971e();
            int i3 = i2 > i ? 1 : -1;
            while (i != i2) {
                View view = this.f6316b.get(i);
                int a = StaggeredGridLayoutManager.this.f6277i.mo31977a(view);
                int b = StaggeredGridLayoutManager.this.f6277i.mo31975b(view);
                boolean z4 = false;
                boolean z5 = !z3 ? a < e : a <= e;
                if (!z3 ? b > d : b >= d) {
                    z4 = true;
                }
                if (z5 && z4) {
                    if (!z || !z2) {
                        if (z2) {
                            return StaggeredGridLayoutManager.this.m32746e(view);
                        }
                        if (a < d || b > e) {
                            return StaggeredGridLayoutManager.this.m32746e(view);
                        }
                    } else if (a >= d && b <= e) {
                        return StaggeredGridLayoutManager.this.m32746e(view);
                    }
                }
                i += i3;
            }
            return -1;
        }

        /* renamed from: a */
        int m32444a(int i, int i2, boolean z) {
            return m32443a(i, i2, z, true, false);
        }

        /* renamed from: b */
        int m32438b(int i, int i2, boolean z) {
            return m32443a(i, i2, false, false, z);
        }

        /* renamed from: a */
        public View m32445a(int i, int i2) {
            View view = null;
            if (i2 != -1) {
                int size = this.f6316b.size() - 1;
                while (size >= 0) {
                    View view2 = this.f6316b.get(size);
                    if ((StaggeredGridLayoutManager.this.f6279k && StaggeredGridLayoutManager.this.m32746e(view2) >= i) || ((!StaggeredGridLayoutManager.this.f6279k && StaggeredGridLayoutManager.this.m32746e(view2) <= i) || !view2.hasFocusable())) {
                        break;
                    }
                    size--;
                    view = view2;
                }
            } else {
                int size2 = this.f6316b.size();
                int i3 = 0;
                while (i3 < size2) {
                    View view3 = this.f6316b.get(i3);
                    if ((StaggeredGridLayoutManager.this.f6279k && StaggeredGridLayoutManager.this.m32746e(view3) <= i) || ((!StaggeredGridLayoutManager.this.f6279k && StaggeredGridLayoutManager.this.m32746e(view3) >= i) || !view3.hasFocusable())) {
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
        private static final int f6291c = 10;

        /* renamed from: a */
        int[] f6292a;

        /* renamed from: b */
        List<FullSpanItem> f6293b;

        LazySpanLookup() {
        }

        /* renamed from: a */
        int m32472a(int i) {
            List<FullSpanItem> list = this.f6293b;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    if (this.f6293b.get(size).f6294a >= i) {
                        this.f6293b.remove(size);
                    }
                }
            }
            return m32467b(i);
        }

        /* renamed from: b */
        int m32467b(int i) {
            int[] iArr = this.f6292a;
            if (iArr == null || i >= iArr.length) {
                return -1;
            }
            int g = m32459g(i);
            if (g == -1) {
                int[] iArr2 = this.f6292a;
                Arrays.fill(iArr2, i, iArr2.length, -1);
                return this.f6292a.length;
            }
            int i2 = g + 1;
            Arrays.fill(this.f6292a, i, i2, -1);
            return i2;
        }

        /* renamed from: c */
        int m32465c(int i) {
            int[] iArr = this.f6292a;
            if (iArr == null || i >= iArr.length) {
                return -1;
            }
            return iArr[i];
        }

        /* renamed from: a */
        void m32469a(int i, C0837b bVar) {
            m32461e(i);
            this.f6292a[i] = bVar.f6320f;
        }

        /* renamed from: d */
        int m32463d(int i) {
            int length = this.f6292a.length;
            while (length <= i) {
                length *= 2;
            }
            return length;
        }

        /* renamed from: e */
        void m32461e(int i) {
            int[] iArr = this.f6292a;
            if (iArr == null) {
                this.f6292a = new int[Math.max(i, 10) + 1];
                Arrays.fill(this.f6292a, -1);
            } else if (i >= iArr.length) {
                this.f6292a = new int[m32463d(i)];
                System.arraycopy(iArr, 0, this.f6292a, 0, iArr.length);
                int[] iArr2 = this.f6292a;
                Arrays.fill(iArr2, iArr.length, iArr2.length, -1);
            }
        }

        /* renamed from: a */
        void m32473a() {
            int[] iArr = this.f6292a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f6293b = null;
        }

        /* renamed from: a */
        void m32471a(int i, int i2) {
            int[] iArr = this.f6292a;
            if (iArr != null && i < iArr.length) {
                int i3 = i + i2;
                m32461e(i3);
                int[] iArr2 = this.f6292a;
                System.arraycopy(iArr2, i3, iArr2, i, (iArr2.length - i) - i2);
                int[] iArr3 = this.f6292a;
                Arrays.fill(iArr3, iArr3.length - i2, iArr3.length, -1);
                m32464c(i, i2);
            }
        }

        /* renamed from: c */
        private void m32464c(int i, int i2) {
            List<FullSpanItem> list = this.f6293b;
            if (list != null) {
                int i3 = i + i2;
                for (int size = list.size() - 1; size >= 0; size--) {
                    FullSpanItem fullSpanItem = this.f6293b.get(size);
                    if (fullSpanItem.f6294a >= i) {
                        if (fullSpanItem.f6294a < i3) {
                            this.f6293b.remove(size);
                        } else {
                            fullSpanItem.f6294a -= i2;
                        }
                    }
                }
            }
        }

        /* renamed from: b */
        void m32466b(int i, int i2) {
            int[] iArr = this.f6292a;
            if (iArr != null && i < iArr.length) {
                int i3 = i + i2;
                m32461e(i3);
                int[] iArr2 = this.f6292a;
                System.arraycopy(iArr2, i, iArr2, i3, (iArr2.length - i) - i2);
                Arrays.fill(this.f6292a, i, i3, -1);
                m32462d(i, i2);
            }
        }

        /* renamed from: d */
        private void m32462d(int i, int i2) {
            List<FullSpanItem> list = this.f6293b;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    FullSpanItem fullSpanItem = this.f6293b.get(size);
                    if (fullSpanItem.f6294a >= i) {
                        fullSpanItem.f6294a += i2;
                    }
                }
            }
        }

        /* renamed from: g */
        private int m32459g(int i) {
            if (this.f6293b == null) {
                return -1;
            }
            FullSpanItem f = m32460f(i);
            if (f != null) {
                this.f6293b.remove(f);
            }
            int size = this.f6293b.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    i2 = -1;
                    break;
                } else if (this.f6293b.get(i2).f6294a >= i) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 == -1) {
                return -1;
            }
            this.f6293b.remove(i2);
            return this.f6293b.get(i2).f6294a;
        }

        /* renamed from: a */
        public void m32468a(FullSpanItem fullSpanItem) {
            if (this.f6293b == null) {
                this.f6293b = new ArrayList();
            }
            int size = this.f6293b.size();
            for (int i = 0; i < size; i++) {
                FullSpanItem fullSpanItem2 = this.f6293b.get(i);
                if (fullSpanItem2.f6294a == fullSpanItem.f6294a) {
                    this.f6293b.remove(i);
                }
                if (fullSpanItem2.f6294a >= fullSpanItem.f6294a) {
                    this.f6293b.add(i, fullSpanItem);
                    return;
                }
            }
            this.f6293b.add(fullSpanItem);
        }

        /* renamed from: f */
        public FullSpanItem m32460f(int i) {
            List<FullSpanItem> list = this.f6293b;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = this.f6293b.get(size);
                if (fullSpanItem.f6294a == i) {
                    return fullSpanItem;
                }
            }
            return null;
        }

        /* renamed from: a */
        public FullSpanItem m32470a(int i, int i2, int i3, boolean z) {
            List<FullSpanItem> list = this.f6293b;
            if (list == null) {
                return null;
            }
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                FullSpanItem fullSpanItem = this.f6293b.get(i4);
                if (fullSpanItem.f6294a >= i2) {
                    return null;
                }
                if (fullSpanItem.f6294a >= i && (i3 == 0 || fullSpanItem.f6295b == i3 || (z && fullSpanItem.f6297d))) {
                    return fullSpanItem;
                }
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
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
            int f6294a;

            /* renamed from: b */
            int f6295b;

            /* renamed from: c */
            int[] f6296c;

            /* renamed from: d */
            boolean f6297d;

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            FullSpanItem(Parcel parcel) {
                this.f6294a = parcel.readInt();
                this.f6295b = parcel.readInt();
                this.f6297d = parcel.readInt() != 1 ? false : true;
                int readInt = parcel.readInt();
                if (readInt > 0) {
                    this.f6296c = new int[readInt];
                    parcel.readIntArray(this.f6296c);
                }
            }

            FullSpanItem() {
            }

            /* renamed from: a */
            int m32458a(int i) {
                int[] iArr = this.f6296c;
                if (iArr == null) {
                    return 0;
                }
                return iArr[i];
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                parcel.writeInt(this.f6294a);
                parcel.writeInt(this.f6295b);
                parcel.writeInt(this.f6297d ? 1 : 0);
                int[] iArr = this.f6296c;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                    return;
                }
                parcel.writeInt(iArr.length);
                parcel.writeIntArray(this.f6296c);
            }

            public String toString() {
                return "FullSpanItem{mPosition=" + this.f6294a + ", mGapDir=" + this.f6295b + ", mHasUnwantedGapAfter=" + this.f6297d + ", mGapPerSpan=" + Arrays.toString(this.f6296c) + '}';
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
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
        int f6298a;

        /* renamed from: b */
        int f6299b;

        /* renamed from: c */
        int f6300c;

        /* renamed from: d */
        int[] f6301d;

        /* renamed from: e */
        int f6302e;

        /* renamed from: f */
        int[] f6303f;

        /* renamed from: g */
        List<LazySpanLookup.FullSpanItem> f6304g;

        /* renamed from: h */
        boolean f6305h;

        /* renamed from: i */
        boolean f6306i;

        /* renamed from: j */
        boolean f6307j;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public SavedState() {
        }

        SavedState(Parcel parcel) {
            this.f6298a = parcel.readInt();
            this.f6299b = parcel.readInt();
            this.f6300c = parcel.readInt();
            int i = this.f6300c;
            if (i > 0) {
                this.f6301d = new int[i];
                parcel.readIntArray(this.f6301d);
            }
            this.f6302e = parcel.readInt();
            int i2 = this.f6302e;
            if (i2 > 0) {
                this.f6303f = new int[i2];
                parcel.readIntArray(this.f6303f);
            }
            boolean z = false;
            this.f6305h = parcel.readInt() == 1;
            this.f6306i = parcel.readInt() == 1;
            this.f6307j = parcel.readInt() == 1 ? true : z;
            this.f6304g = parcel.readArrayList(LazySpanLookup.FullSpanItem.class.getClassLoader());
        }

        public SavedState(SavedState savedState) {
            this.f6300c = savedState.f6300c;
            this.f6298a = savedState.f6298a;
            this.f6299b = savedState.f6299b;
            this.f6301d = savedState.f6301d;
            this.f6302e = savedState.f6302e;
            this.f6303f = savedState.f6303f;
            this.f6305h = savedState.f6305h;
            this.f6306i = savedState.f6306i;
            this.f6307j = savedState.f6307j;
            this.f6304g = savedState.f6304g;
        }

        /* renamed from: a */
        void m32455a() {
            this.f6301d = null;
            this.f6300c = 0;
            this.f6302e = 0;
            this.f6303f = null;
            this.f6304g = null;
        }

        /* renamed from: b */
        void m32454b() {
            this.f6301d = null;
            this.f6300c = 0;
            this.f6298a = -1;
            this.f6299b = -1;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f6298a);
            parcel.writeInt(this.f6299b);
            parcel.writeInt(this.f6300c);
            if (this.f6300c > 0) {
                parcel.writeIntArray(this.f6301d);
            }
            parcel.writeInt(this.f6302e);
            if (this.f6302e > 0) {
                parcel.writeIntArray(this.f6303f);
            }
            parcel.writeInt(this.f6305h ? 1 : 0);
            parcel.writeInt(this.f6306i ? 1 : 0);
            parcel.writeInt(this.f6307j ? 1 : 0);
            parcel.writeList(this.f6304g);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$a */
    /* loaded from: classes.dex */
    public class C0836a {

        /* renamed from: a */
        int f6308a;

        /* renamed from: b */
        int f6309b;

        /* renamed from: c */
        boolean f6310c;

        /* renamed from: d */
        boolean f6311d;

        /* renamed from: e */
        boolean f6312e;

        /* renamed from: f */
        int[] f6313f;

        C0836a() {
            m32451a();
        }

        /* renamed from: a */
        void m32451a() {
            this.f6308a = -1;
            this.f6309b = Integer.MIN_VALUE;
            this.f6310c = false;
            this.f6311d = false;
            this.f6312e = false;
            int[] iArr = this.f6313f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }

        /* renamed from: a */
        void m32449a(C0837b[] bVarArr) {
            int length = bVarArr.length;
            int[] iArr = this.f6313f;
            if (iArr == null || iArr.length < length) {
                this.f6313f = new int[StaggeredGridLayoutManager.this.f6276h.length];
            }
            for (int i = 0; i < length; i++) {
                this.f6313f[i] = bVarArr[i].m32446a(Integer.MIN_VALUE);
            }
        }

        /* renamed from: b */
        void m32448b() {
            this.f6309b = this.f6310c ? StaggeredGridLayoutManager.this.f6277i.mo31971e() : StaggeredGridLayoutManager.this.f6277i.mo31973d();
        }

        /* renamed from: a */
        void m32450a(int i) {
            if (this.f6310c) {
                this.f6309b = StaggeredGridLayoutManager.this.f6277i.mo31971e() - i;
            } else {
                this.f6309b = StaggeredGridLayoutManager.this.f6277i.mo31973d() + i;
            }
        }
    }
}
