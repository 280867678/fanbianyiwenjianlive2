package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.C0751h;
import androidx.recyclerview.widget.RecyclerView;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.umeng.analytics.pro.C6922o;
import java.util.List;

/* loaded from: classes.dex */
public class LinearLayoutManager extends RecyclerView.LayoutManager implements C0751h.AbstractC0763i, RecyclerView.AbstractC0703z.AbstractC0705b {

    /* renamed from: A */
    int f3388A;

    /* renamed from: B */
    int f3389B;

    /* renamed from: C */
    private boolean f3390C;

    /* renamed from: D */
    C0663d f3391D;

    /* renamed from: G */
    final C0660a f3392G;

    /* renamed from: H */
    private final C0661b f3393H;

    /* renamed from: I */
    private int f3394I;

    /* renamed from: J */
    private int[] f3395J;

    /* renamed from: s */
    int f3396s;

    /* renamed from: t */
    private C0662c f3397t;

    /* renamed from: u */
    AbstractC0771o f3398u;

    /* renamed from: v */
    private boolean f3399v;

    /* renamed from: w */
    private boolean f3400w;

    /* renamed from: x */
    boolean f3401x;

    /* renamed from: y */
    private boolean f3402y;

    /* renamed from: z */
    private boolean f3403z;

    /* renamed from: androidx.recyclerview.widget.LinearLayoutManager$a */
    /* loaded from: classes.dex */
    public static class C0660a {

        /* renamed from: a */
        AbstractC0771o f3404a;

        /* renamed from: b */
        int f3405b;

        /* renamed from: c */
        int f3406c;

        /* renamed from: d */
        boolean f3407d;

        /* renamed from: e */
        boolean f3408e;

        C0660a() {
            m24852e();
        }

        /* renamed from: a */
        void m24856a() {
            this.f3406c = this.f3407d ? this.f3404a.mo24145i() : this.f3404a.mo24141m();
        }

        /* renamed from: b */
        public void m24855b(View view, int i) {
            this.f3406c = this.f3407d ? this.f3404a.mo24150d(view) + this.f3404a.m24152o() : this.f3404a.mo24147g(view);
            this.f3405b = i;
        }

        /* renamed from: c */
        public void m24854c(View view, int i) {
            int m24152o = this.f3404a.m24152o();
            if (m24152o >= 0) {
                m24855b(view, i);
                return;
            }
            this.f3405b = i;
            if (this.f3407d) {
                int mo24145i = (this.f3404a.mo24145i() - m24152o) - this.f3404a.mo24150d(view);
                this.f3406c = this.f3404a.mo24145i() - mo24145i;
                if (mo24145i <= 0) {
                    return;
                }
                int mo24149e = this.f3406c - this.f3404a.mo24149e(view);
                int mo24141m = this.f3404a.mo24141m();
                int min = mo24149e - (mo24141m + Math.min(this.f3404a.mo24147g(view) - mo24141m, 0));
                if (min >= 0) {
                    return;
                }
                this.f3406c += Math.min(mo24145i, -min);
                return;
            }
            int mo24147g = this.f3404a.mo24147g(view);
            int mo24141m2 = mo24147g - this.f3404a.mo24141m();
            this.f3406c = mo24147g;
            if (mo24141m2 <= 0) {
                return;
            }
            int mo24145i2 = (this.f3404a.mo24145i() - Math.min(0, (this.f3404a.mo24145i() - m24152o) - this.f3404a.mo24150d(view))) - (mo24147g + this.f3404a.mo24149e(view));
            if (mo24145i2 >= 0) {
                return;
            }
            this.f3406c -= Math.min(mo24141m2, -mo24145i2);
        }

        /* renamed from: d */
        boolean m24853d(View view, RecyclerView.C0669a0 c0669a0) {
            RecyclerView.C0691p c0691p = (RecyclerView.C0691p) view.getLayoutParams();
            return !c0691p.m24567D() && c0691p.m24565n() >= 0 && c0691p.m24565n() < c0669a0.m24610b();
        }

        /* renamed from: e */
        void m24852e() {
            this.f3405b = -1;
            this.f3406c = Integer.MIN_VALUE;
            this.f3407d = false;
            this.f3408e = false;
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.f3405b + ", mCoordinate=" + this.f3406c + ", mLayoutFromEnd=" + this.f3407d + ", mValid=" + this.f3408e + '}';
        }
    }

    /* renamed from: androidx.recyclerview.widget.LinearLayoutManager$b */
    /* loaded from: classes.dex */
    public static class C0661b {

        /* renamed from: a */
        public int f3409a;

        /* renamed from: b */
        public boolean f3410b;

        /* renamed from: c */
        public boolean f3411c;

        /* renamed from: d */
        public boolean f3412d;

        protected C0661b() {
        }

        /* renamed from: a */
        void m24851a() {
            this.f3409a = 0;
            this.f3410b = false;
            this.f3411c = false;
            this.f3412d = false;
        }
    }

    /* renamed from: androidx.recyclerview.widget.LinearLayoutManager$c */
    /* loaded from: classes.dex */
    public static class C0662c {

        /* renamed from: b */
        int f3414b;

        /* renamed from: c */
        int f3415c;

        /* renamed from: d */
        int f3416d;

        /* renamed from: e */
        int f3417e;

        /* renamed from: f */
        int f3418f;

        /* renamed from: g */
        int f3419g;

        /* renamed from: k */
        int f3423k;

        /* renamed from: m */
        boolean f3425m;

        /* renamed from: a */
        boolean f3413a = true;

        /* renamed from: h */
        int f3420h = 0;

        /* renamed from: i */
        int f3421i = 0;

        /* renamed from: j */
        boolean f3422j = false;

        /* renamed from: l */
        List<RecyclerView.AbstractC0675d0> f3424l = null;

        C0662c() {
        }

        /* renamed from: e */
        private View m24846e() {
            int size = this.f3424l.size();
            for (int i = 0; i < size; i++) {
                View view = this.f3424l.get(i).itemView;
                RecyclerView.C0691p c0691p = (RecyclerView.C0691p) view.getLayoutParams();
                if (!c0691p.m24567D() && this.f3416d == c0691p.m24565n()) {
                    m24849b(view);
                    return view;
                }
            }
            return null;
        }

        /* renamed from: a */
        public void m24850a() {
            m24849b(null);
        }

        /* renamed from: b */
        public void m24849b(View view) {
            View m24845f = m24845f(view);
            this.f3416d = m24845f == null ? -1 : ((RecyclerView.C0691p) m24845f.getLayoutParams()).m24565n();
        }

        /* renamed from: c */
        public boolean m24848c(RecyclerView.C0669a0 c0669a0) {
            int i = this.f3416d;
            return i >= 0 && i < c0669a0.m24610b();
        }

        /* renamed from: d */
        public View m24847d(RecyclerView.C0698v c0698v) {
            if (this.f3424l != null) {
                return m24846e();
            }
            View m24525o = c0698v.m24525o(this.f3416d);
            this.f3416d += this.f3417e;
            return m24525o;
        }

        /* renamed from: f */
        public View m24845f(View view) {
            int m24565n;
            int size = this.f3424l.size();
            View view2 = null;
            int i = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            for (int i2 = 0; i2 < size; i2++) {
                View view3 = this.f3424l.get(i2).itemView;
                RecyclerView.C0691p c0691p = (RecyclerView.C0691p) view3.getLayoutParams();
                if (view3 != view && !c0691p.m24567D() && (m24565n = (c0691p.m24565n() - this.f3416d) * this.f3417e) >= 0 && m24565n < i) {
                    view2 = view3;
                    if (m24565n == 0) {
                        break;
                    }
                    i = m24565n;
                }
            }
            return view2;
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    /* renamed from: androidx.recyclerview.widget.LinearLayoutManager$d */
    /* loaded from: classes.dex */
    public static class C0663d implements Parcelable {
        public static final Parcelable.Creator<C0663d> CREATOR = new C0664a();

        /* renamed from: a */
        int f3426a;

        /* renamed from: b */
        int f3427b;

        /* renamed from: c */
        boolean f3428c;

        /* renamed from: androidx.recyclerview.widget.LinearLayoutManager$d$a */
        /* loaded from: classes.dex */
        class C0664a implements Parcelable.Creator<C0663d> {
            C0664a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C0663d createFromParcel(Parcel parcel) {
                return new C0663d(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public C0663d[] newArray(int i) {
                return new C0663d[i];
            }
        }

        public C0663d() {
        }

        C0663d(Parcel parcel) {
            this.f3426a = parcel.readInt();
            this.f3427b = parcel.readInt();
            this.f3428c = parcel.readInt() != 1 ? false : true;
        }

        public C0663d(C0663d c0663d) {
            this.f3426a = c0663d.f3426a;
            this.f3427b = c0663d.f3427b;
            this.f3428c = c0663d.f3428c;
        }

        /* renamed from: C */
        void m24844C() {
            this.f3426a = -1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        /* renamed from: n */
        boolean m24843n() {
            return this.f3426a >= 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f3426a);
            parcel.writeInt(this.f3427b);
            parcel.writeInt(this.f3428c ? 1 : 0);
        }
    }

    public LinearLayoutManager(Context context) {
        this(context, 1, false);
    }

    public LinearLayoutManager(Context context, int i, boolean z) {
        this.f3396s = 1;
        this.f3400w = false;
        this.f3401x = false;
        this.f3402y = false;
        this.f3403z = true;
        this.f3388A = -1;
        this.f3389B = Integer.MIN_VALUE;
        this.f3391D = null;
        this.f3392G = new C0660a();
        this.f3393H = new C0661b();
        this.f3394I = 2;
        this.f3395J = new int[2];
        m24895M2(i);
        m24894N2(z);
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.f3396s = 1;
        this.f3400w = false;
        this.f3401x = false;
        this.f3402y = false;
        this.f3403z = true;
        this.f3388A = -1;
        this.f3389B = Integer.MIN_VALUE;
        this.f3391D = null;
        this.f3392G = new C0660a();
        this.f3393H = new C0661b();
        this.f3394I = 2;
        this.f3395J = new int[2];
        RecyclerView.LayoutManager.Properties m24636p0 = RecyclerView.LayoutManager.m24636p0(context, attributeSet, i, i2);
        m24895M2(m24636p0.orientation);
        m24894N2(m24636p0.reverseLayout);
        mo24893O2(m24636p0.stackFromEnd);
    }

    /* renamed from: C2 */
    private void m24905C2(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, int i, int i2) {
        if (!c0669a0.m24605g() || m24672U() == 0 || c0669a0.m24607e() || !mo24459W1()) {
            return;
        }
        List<RecyclerView.AbstractC0675d0> m24529k = c0698v.m24529k();
        int size = m24529k.size();
        int m24639o0 = m24639o0(m24673T(0));
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            RecyclerView.AbstractC0675d0 abstractC0675d0 = m24529k.get(i5);
            if (!abstractC0675d0.isRemoved()) {
                char c = 1;
                if ((abstractC0675d0.getLayoutPosition() < m24639o0) != this.f3401x) {
                    c = 65535;
                }
                int mo24149e = this.f3398u.mo24149e(abstractC0675d0.itemView);
                if (c == 65535) {
                    i3 += mo24149e;
                } else {
                    i4 += mo24149e;
                }
            }
        }
        this.f3397t.f3424l = m24529k;
        if (i3 > 0) {
            m24886V2(m24639o0(m24860w2()), i);
            C0662c c0662c = this.f3397t;
            c0662c.f3420h = i3;
            c0662c.f3415c = 0;
            c0662c.m24850a();
            m24877f2(c0698v, this.f3397t, c0669a0, false);
        }
        if (i4 > 0) {
            m24888T2(m24639o0(m24861v2()), i2);
            C0662c c0662c2 = this.f3397t;
            c0662c2.f3420h = i4;
            c0662c2.f3415c = 0;
            c0662c2.m24850a();
            m24877f2(c0698v, this.f3397t, c0669a0, false);
        }
        this.f3397t.f3424l = null;
    }

    /* renamed from: E2 */
    private void m24903E2(RecyclerView.C0698v c0698v, C0662c c0662c) {
        if (!c0662c.f3413a || c0662c.f3425m) {
            return;
        }
        int i = c0662c.f3419g;
        int i2 = c0662c.f3421i;
        if (c0662c.f3418f == -1) {
            m24901G2(c0698v, i, i2);
        } else {
            m24900H2(c0698v, i, i2);
        }
    }

    /* renamed from: F2 */
    private void m24902F2(RecyclerView.C0698v c0698v, int i, int i2) {
        if (i == i2) {
            return;
        }
        if (i2 <= i) {
            while (i > i2) {
                m24616x1(i, c0698v);
                i--;
            }
            return;
        }
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            m24616x1(i3, c0698v);
        }
    }

    /* renamed from: G2 */
    private void m24901G2(RecyclerView.C0698v c0698v, int i, int i2) {
        int m24672U = m24672U();
        if (i < 0) {
            return;
        }
        int mo24146h = (this.f3398u.mo24146h() - i) + i2;
        if (this.f3401x) {
            for (int i3 = 0; i3 < m24672U; i3++) {
                View m24673T = m24673T(i3);
                if (this.f3398u.mo24147g(m24673T) < mo24146h || this.f3398u.mo24138q(m24673T) < mo24146h) {
                    m24902F2(c0698v, 0, i3);
                    return;
                }
            }
            return;
        }
        int i4 = m24672U - 1;
        for (int i5 = i4; i5 >= 0; i5--) {
            View m24673T2 = m24673T(i5);
            if (this.f3398u.mo24147g(m24673T2) < mo24146h || this.f3398u.mo24138q(m24673T2) < mo24146h) {
                m24902F2(c0698v, i4, i5);
                return;
            }
        }
    }

    /* renamed from: H2 */
    private void m24900H2(RecyclerView.C0698v c0698v, int i, int i2) {
        if (i < 0) {
            return;
        }
        int i3 = i - i2;
        int m24672U = m24672U();
        if (!this.f3401x) {
            for (int i4 = 0; i4 < m24672U; i4++) {
                View m24673T = m24673T(i4);
                if (this.f3398u.mo24150d(m24673T) > i3 || this.f3398u.mo24139p(m24673T) > i3) {
                    m24902F2(c0698v, 0, i4);
                    return;
                }
            }
            return;
        }
        int i5 = m24672U - 1;
        for (int i6 = i5; i6 >= 0; i6--) {
            View m24673T2 = m24673T(i6);
            if (this.f3398u.mo24150d(m24673T2) > i3 || this.f3398u.mo24139p(m24673T2) > i3) {
                m24902F2(c0698v, i5, i6);
                return;
            }
        }
    }

    /* renamed from: J2 */
    private void m24898J2() {
        this.f3401x = (this.f3396s == 1 || !m24857z2()) ? this.f3400w : !this.f3400w;
    }

    /* renamed from: P2 */
    private boolean m24892P2(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, C0660a c0660a) {
        View mo24864s2;
        boolean z = false;
        if (m24672U() == 0) {
            return false;
        }
        View m24653g0 = m24653g0();
        if (m24653g0 != null && c0660a.m24853d(m24653g0, c0669a0)) {
            c0660a.m24854c(m24653g0, m24639o0(m24653g0));
            return true;
        }
        boolean z2 = this.f3399v;
        boolean z3 = this.f3402y;
        if (z2 != z3 || (mo24864s2 = mo24864s2(c0698v, c0669a0, c0660a.f3407d, z3)) == null) {
            return false;
        }
        c0660a.m24855b(mo24864s2, m24639o0(mo24864s2));
        if (!c0669a0.m24607e() && mo24459W1()) {
            int mo24147g = this.f3398u.mo24147g(mo24864s2);
            int mo24150d = this.f3398u.mo24150d(mo24864s2);
            int mo24141m = this.f3398u.mo24141m();
            int mo24145i = this.f3398u.mo24145i();
            boolean z4 = mo24150d <= mo24141m && mo24147g < mo24141m;
            if (mo24147g >= mo24145i && mo24150d > mo24145i) {
                z = true;
            }
            if (z4 || z) {
                if (c0660a.f3407d) {
                    mo24141m = mo24145i;
                }
                c0660a.f3406c = mo24141m;
            }
        }
        return true;
    }

    /* renamed from: Q2 */
    private boolean m24891Q2(RecyclerView.C0669a0 c0669a0, C0660a c0660a) {
        int i;
        boolean z = false;
        if (!c0669a0.m24607e() && (i = this.f3388A) != -1) {
            if (i >= 0 && i < c0669a0.m24610b()) {
                c0660a.f3405b = this.f3388A;
                C0663d c0663d = this.f3391D;
                if (c0663d != null && c0663d.m24843n()) {
                    boolean z2 = this.f3391D.f3428c;
                    c0660a.f3407d = z2;
                    c0660a.f3406c = z2 ? this.f3398u.mo24145i() - this.f3391D.f3427b : this.f3398u.mo24141m() + this.f3391D.f3427b;
                    return true;
                } else if (this.f3389B != Integer.MIN_VALUE) {
                    boolean z3 = this.f3401x;
                    c0660a.f3407d = z3;
                    c0660a.f3406c = z3 ? this.f3398u.mo24145i() - this.f3389B : this.f3398u.mo24141m() + this.f3389B;
                    return true;
                } else {
                    View mo24683N = mo24683N(this.f3388A);
                    if (mo24683N == null) {
                        if (m24672U() > 0) {
                            if ((this.f3388A < m24639o0(m24673T(0))) == this.f3401x) {
                                z = true;
                            }
                            c0660a.f3407d = z;
                        }
                        c0660a.m24856a();
                    } else if (this.f3398u.mo24149e(mo24683N) > this.f3398u.mo24140n()) {
                        c0660a.m24856a();
                        return true;
                    } else if (this.f3398u.mo24147g(mo24683N) - this.f3398u.mo24141m() < 0) {
                        c0660a.f3406c = this.f3398u.mo24141m();
                        c0660a.f3407d = false;
                        return true;
                    } else if (this.f3398u.mo24145i() - this.f3398u.mo24150d(mo24683N) < 0) {
                        c0660a.f3406c = this.f3398u.mo24145i();
                        c0660a.f3407d = true;
                        return true;
                    } else {
                        c0660a.f3406c = c0660a.f3407d ? this.f3398u.mo24150d(mo24683N) + this.f3398u.m24152o() : this.f3398u.mo24147g(mo24683N);
                    }
                    return true;
                }
            }
            this.f3388A = -1;
            this.f3389B = Integer.MIN_VALUE;
        }
        return false;
    }

    /* renamed from: R2 */
    private void m24890R2(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, C0660a c0660a) {
        if (!m24891Q2(c0669a0, c0660a) && !m24892P2(c0698v, c0669a0, c0660a)) {
            c0660a.m24856a();
            c0660a.f3405b = this.f3402y ? c0669a0.m24610b() - 1 : 0;
        }
    }

    /* renamed from: S2 */
    private void m24889S2(int i, int i2, boolean z, RecyclerView.C0669a0 c0669a0) {
        int mo24141m;
        this.f3397t.f3425m = m24899I2();
        this.f3397t.f3418f = i;
        int[] iArr = this.f3395J;
        boolean z2 = false;
        iArr[0] = 0;
        int i3 = 1;
        iArr[1] = 0;
        mo10698X1(c0669a0, iArr);
        int max = Math.max(0, this.f3395J[0]);
        int max2 = Math.max(0, this.f3395J[1]);
        if (i == 1) {
            z2 = true;
        }
        C0662c c0662c = this.f3397t;
        int i4 = z2 ? max2 : max;
        c0662c.f3420h = i4;
        if (!z2) {
            max = max2;
        }
        c0662c.f3421i = max;
        if (z2) {
            c0662c.f3420h = i4 + this.f3398u.mo24144j();
            View m24861v2 = m24861v2();
            C0662c c0662c2 = this.f3397t;
            if (this.f3401x) {
                i3 = -1;
            }
            c0662c2.f3417e = i3;
            int m24639o0 = m24639o0(m24861v2);
            C0662c c0662c3 = this.f3397t;
            c0662c2.f3416d = m24639o0 + c0662c3.f3417e;
            c0662c3.f3414b = this.f3398u.mo24150d(m24861v2);
            mo24141m = this.f3398u.mo24150d(m24861v2) - this.f3398u.mo24145i();
        } else {
            View m24860w2 = m24860w2();
            this.f3397t.f3420h += this.f3398u.mo24141m();
            C0662c c0662c4 = this.f3397t;
            if (!this.f3401x) {
                i3 = -1;
            }
            c0662c4.f3417e = i3;
            int m24639o02 = m24639o0(m24860w2);
            C0662c c0662c5 = this.f3397t;
            c0662c4.f3416d = m24639o02 + c0662c5.f3417e;
            c0662c5.f3414b = this.f3398u.mo24147g(m24860w2);
            mo24141m = (-this.f3398u.mo24147g(m24860w2)) + this.f3398u.mo24141m();
        }
        C0662c c0662c6 = this.f3397t;
        c0662c6.f3415c = i2;
        if (z) {
            c0662c6.f3415c = i2 - mo24141m;
        }
        c0662c6.f3419g = mo24141m;
    }

    /* renamed from: T2 */
    private void m24888T2(int i, int i2) {
        this.f3397t.f3415c = this.f3398u.mo24145i() - i2;
        C0662c c0662c = this.f3397t;
        c0662c.f3417e = this.f3401x ? -1 : 1;
        c0662c.f3416d = i;
        c0662c.f3418f = 1;
        c0662c.f3414b = i2;
        c0662c.f3419g = Integer.MIN_VALUE;
    }

    /* renamed from: U2 */
    private void m24887U2(C0660a c0660a) {
        m24888T2(c0660a.f3405b, c0660a.f3406c);
    }

    /* renamed from: V2 */
    private void m24886V2(int i, int i2) {
        this.f3397t.f3415c = i2 - this.f3398u.mo24141m();
        C0662c c0662c = this.f3397t;
        c0662c.f3416d = i;
        c0662c.f3417e = this.f3401x ? 1 : -1;
        c0662c.f3418f = -1;
        c0662c.f3414b = i2;
        c0662c.f3419g = Integer.MIN_VALUE;
    }

    /* renamed from: W2 */
    private void m24885W2(C0660a c0660a) {
        m24886V2(c0660a.f3405b, c0660a.f3406c);
    }

    /* renamed from: Z1 */
    private int m24883Z1(RecyclerView.C0669a0 c0669a0) {
        if (m24672U() == 0) {
            return 0;
        }
        m24878e2();
        return C0778r.m24123a(c0669a0, this.f3398u, m24873j2(!this.f3403z, true), m24874i2(!this.f3403z, true), this, this.f3403z);
    }

    /* renamed from: a2 */
    private int m24882a2(RecyclerView.C0669a0 c0669a0) {
        if (m24672U() == 0) {
            return 0;
        }
        m24878e2();
        return C0778r.m24122b(c0669a0, this.f3398u, m24873j2(!this.f3403z, true), m24874i2(!this.f3403z, true), this, this.f3403z, this.f3401x);
    }

    /* renamed from: b2 */
    private int m24881b2(RecyclerView.C0669a0 c0669a0) {
        if (m24672U() == 0) {
            return 0;
        }
        m24878e2();
        return C0778r.m24121c(c0669a0, this.f3398u, m24873j2(!this.f3403z, true), m24874i2(!this.f3403z, true), this, this.f3403z);
    }

    /* renamed from: h2 */
    private View m24875h2() {
        return m24868o2(0, m24672U());
    }

    /* renamed from: m2 */
    private View m24870m2() {
        return m24868o2(m24672U() - 1, -1);
    }

    /* renamed from: q2 */
    private View m24866q2() {
        return this.f3401x ? m24875h2() : m24870m2();
    }

    /* renamed from: r2 */
    private View m24865r2() {
        return this.f3401x ? m24870m2() : m24875h2();
    }

    /* renamed from: t2 */
    private int m24863t2(int i, RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, boolean z) {
        int mo24145i;
        int mo24145i2 = this.f3398u.mo24145i() - i;
        if (mo24145i2 > 0) {
            int i2 = -m24897K2(-mo24145i2, c0698v, c0669a0);
            int i3 = i + i2;
            if (!z || (mo24145i = this.f3398u.mo24145i() - i3) <= 0) {
                return i2;
            }
            this.f3398u.mo24137r(mo24145i);
            return mo24145i + i2;
        }
        return 0;
    }

    /* renamed from: u2 */
    private int m24862u2(int i, RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, boolean z) {
        int mo24141m;
        int mo24141m2 = i - this.f3398u.mo24141m();
        if (mo24141m2 > 0) {
            int i2 = -m24897K2(mo24141m2, c0698v, c0669a0);
            int i3 = i + i2;
            if (!z || (mo24141m = i3 - this.f3398u.mo24141m()) <= 0) {
                return i2;
            }
            this.f3398u.mo24137r(-mo24141m);
            return i2 - mo24141m;
        }
        return 0;
    }

    /* renamed from: v2 */
    private View m24861v2() {
        return m24673T(this.f3401x ? 0 : m24672U() - 1);
    }

    /* renamed from: w2 */
    private View m24860w2() {
        return m24673T(this.f3401x ? m24672U() - 1 : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: A */
    public void mo24710A(int i, RecyclerView.LayoutManager.AbstractC0667c abstractC0667c) {
        boolean z;
        int i2;
        C0663d c0663d = this.f3391D;
        int i3 = -1;
        if (c0663d == null || !c0663d.m24843n()) {
            m24898J2();
            z = this.f3401x;
            i2 = this.f3388A;
            if (i2 == -1) {
                i2 = z ? i - 1 : 0;
            }
        } else {
            C0663d c0663d2 = this.f3391D;
            z = c0663d2.f3428c;
            i2 = c0663d2.f3426a;
        }
        if (!z) {
            i3 = 1;
        }
        for (int i4 = 0; i4 < this.f3394I && i2 >= 0 && i2 < i; i4++) {
            abstractC0667c.mo24223a(i2, 0);
            i2 += i3;
        }
    }

    /* renamed from: A2 */
    public boolean m24907A2() {
        return this.f3403z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: B */
    public int mo11649B(RecyclerView.C0669a0 c0669a0) {
        return m24883Z1(c0669a0);
    }

    /* renamed from: B2 */
    void mo24906B2(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, C0662c c0662c, C0661b c0661b) {
        int i;
        int i2;
        int i3;
        int i4;
        int mo24148f;
        View m24847d = c0662c.m24847d(c0698v);
        if (m24847d == null) {
            c0661b.f3410b = true;
            return;
        }
        RecyclerView.C0691p c0691p = (RecyclerView.C0691p) m24847d.getLayoutParams();
        if (c0662c.f3424l == null) {
            if (this.f3401x == (c0662c.f3418f == -1)) {
                m24640o(m24847d);
            } else {
                m24637p(m24847d, 0);
            }
        } else {
            if (this.f3401x == (c0662c.f3418f == -1)) {
                m24644m(m24847d);
            } else {
                m24642n(m24847d, 0);
            }
        }
        m24692J0(m24847d, 0, 0);
        c0661b.f3409a = this.f3398u.mo24149e(m24847d);
        if (this.f3396s == 1) {
            if (m24857z2()) {
                mo24148f = m24621v0() - getPaddingRight();
                i4 = mo24148f - this.f3398u.mo24148f(m24847d);
            } else {
                i4 = getPaddingLeft();
                mo24148f = this.f3398u.mo24148f(m24847d) + i4;
            }
            int i5 = c0662c.f3418f;
            int i6 = c0662c.f3414b;
            if (i5 == -1) {
                i3 = i6;
                i2 = mo24148f;
                i = i6 - c0661b.f3409a;
            } else {
                i = i6;
                i2 = mo24148f;
                i3 = c0661b.f3409a + i6;
            }
        } else {
            int paddingTop = getPaddingTop();
            int mo24148f2 = this.f3398u.mo24148f(m24847d) + paddingTop;
            int i7 = c0662c.f3418f;
            int i8 = c0662c.f3414b;
            if (i7 == -1) {
                i2 = i8;
                i = paddingTop;
                i3 = mo24148f2;
                i4 = i8 - c0661b.f3409a;
            } else {
                i = paddingTop;
                i2 = c0661b.f3409a + i8;
                i3 = mo24148f2;
                i4 = i8;
            }
        }
        m24694I0(m24847d, i4, i, i2, i3);
        if (c0691p.m24567D() || c0691p.m24568C()) {
            c0661b.f3411c = true;
        }
        c0661b.f3412d = m24847d.hasFocusable();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: C */
    public int mo11647C(RecyclerView.C0669a0 c0669a0) {
        return m24882a2(c0669a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: D */
    public int mo11645D(RecyclerView.C0669a0 c0669a0) {
        return m24881b2(c0669a0);
    }

    /* renamed from: D2 */
    public void mo24904D2(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, C0660a c0660a, int i) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: E */
    public int mo11643E(RecyclerView.C0669a0 c0669a0) {
        return m24883Z1(c0669a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: F */
    public int mo11640F(RecyclerView.C0669a0 c0669a0) {
        return m24882a2(c0669a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: G */
    public int mo11638G(RecyclerView.C0669a0 c0669a0) {
        return m24881b2(c0669a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: G1 */
    public int mo5325G1(int i, RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        if (this.f3396s == 1) {
            return 0;
        }
        return m24897K2(i, c0698v, c0669a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: H1 */
    public void mo5450H1(int i) {
        this.f3388A = i;
        this.f3389B = Integer.MIN_VALUE;
        C0663d c0663d = this.f3391D;
        if (c0663d != null) {
            c0663d.m24844C();
        }
        m24703D1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: I1 */
    public int mo5324I1(int i, RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        if (this.f3396s == 0) {
            return 0;
        }
        return m24897K2(i, c0698v, c0669a0);
    }

    /* renamed from: I2 */
    boolean m24899I2() {
        return this.f3398u.mo24143k() == 0 && this.f3398u.mo24146h() == 0;
    }

    /* renamed from: K2 */
    int m24897K2(int i, RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        if (m24672U() == 0 || i == 0) {
            return 0;
        }
        m24878e2();
        this.f3397t.f3413a = true;
        int i2 = i > 0 ? 1 : -1;
        int abs = Math.abs(i);
        m24889S2(i2, abs, true, c0669a0);
        C0662c c0662c = this.f3397t;
        int m24877f2 = c0662c.f3419g + m24877f2(c0698v, c0662c, c0669a0, false);
        if (m24877f2 < 0) {
            return 0;
        }
        if (abs > m24877f2) {
            i = i2 * m24877f2;
        }
        this.f3398u.mo24137r(-i);
        this.f3397t.f3423k = i;
        return i;
    }

    /* renamed from: L2 */
    public void m24896L2(int i, int i2) {
        this.f3388A = i;
        this.f3389B = i2;
        C0663d c0663d = this.f3391D;
        if (c0663d != null) {
            c0663d.m24844C();
        }
        m24703D1();
    }

    /* renamed from: M2 */
    public void m24895M2(int i) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException("invalid orientation:" + i);
        }
        mo24427r(null);
        if (i == this.f3396s && this.f3398u != null) {
            return;
        }
        AbstractC0771o m24154b = AbstractC0771o.m24154b(this, i);
        this.f3398u = m24154b;
        this.f3392G.f3404a = m24154b;
        this.f3396s = i;
        m24703D1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: N */
    public View mo24683N(int i) {
        int m24672U = m24672U();
        if (m24672U == 0) {
            return null;
        }
        int m24639o0 = i - m24639o0(m24673T(0));
        if (m24639o0 >= 0 && m24639o0 < m24672U) {
            View m24673T = m24673T(m24639o0);
            if (m24639o0(m24673T) == i) {
                return m24673T;
            }
        }
        return super.mo24683N(i);
    }

    /* renamed from: N2 */
    public void m24894N2(boolean z) {
        mo24427r(null);
        if (z == this.f3400w) {
            return;
        }
        this.f3400w = z;
        m24703D1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: O */
    public RecyclerView.C0691p mo5406O() {
        return new RecyclerView.C0691p(-2, -2);
    }

    /* renamed from: O2 */
    public void mo24893O2(boolean z) {
        mo24427r(null);
        if (this.f3402y == z) {
            return;
        }
        this.f3402y = z;
        m24703D1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: R0 */
    public void mo11624R0(RecyclerView recyclerView, RecyclerView.C0698v c0698v) {
        super.mo11624R0(recyclerView, c0698v);
        if (this.f3390C) {
            m24622u1(c0698v);
            c0698v.m24537c();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: R1 */
    boolean mo24676R1() {
        return (m24651i0() == 1073741824 || m24619w0() == 1073741824 || !m24617x0()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: S0 */
    public View mo24465S0(View view, int i, RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        int m24880c2;
        m24898J2();
        if (m24672U() == 0 || (m24880c2 = m24880c2(i)) == Integer.MIN_VALUE) {
            return null;
        }
        m24878e2();
        m24889S2(m24880c2, (int) (this.f3398u.mo24140n() * 0.33333334f), false, c0669a0);
        C0662c c0662c = this.f3397t;
        c0662c.f3419g = Integer.MIN_VALUE;
        c0662c.f3413a = false;
        m24877f2(c0698v, c0662c, c0669a0, true);
        View m24865r2 = m24880c2 == -1 ? m24865r2() : m24866q2();
        View m24860w2 = m24880c2 == -1 ? m24860w2() : m24861v2();
        if (!m24860w2.hasFocusable()) {
            return m24865r2;
        }
        if (m24865r2 != null) {
            return m24860w2;
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: T0 */
    public void mo24463T0(AccessibilityEvent accessibilityEvent) {
        super.mo24463T0(accessibilityEvent);
        if (m24672U() > 0) {
            accessibilityEvent.setFromIndex(m24872k2());
            accessibilityEvent.setToIndex(m24869n2());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: T1 */
    public void mo5448T1(RecyclerView recyclerView, RecyclerView.C0669a0 c0669a0, int i) {
        C0767l c0767l = new C0767l(recyclerView.getContext());
        c0767l.m24495p(i);
        m24670U1(c0767l);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: W1 */
    public boolean mo24459W1() {
        return this.f3391D == null && this.f3399v == this.f3402y;
    }

    /* renamed from: X1 */
    public void mo10698X1(RecyclerView.C0669a0 c0669a0, int[] iArr) {
        int i;
        int m24859x2 = m24859x2(c0669a0);
        if (this.f3397t.f3418f == -1) {
            i = 0;
        } else {
            i = m24859x2;
            m24859x2 = 0;
        }
        iArr[0] = m24859x2;
        iArr[1] = i;
    }

    /* renamed from: Y1 */
    void mo24884Y1(RecyclerView.C0669a0 c0669a0, C0662c c0662c, RecyclerView.LayoutManager.AbstractC0667c abstractC0667c) {
        int i = c0662c.f3416d;
        if (i < 0 || i >= c0669a0.m24610b()) {
            return;
        }
        abstractC0667c.mo24223a(i, Math.max(0, c0662c.f3419g));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0703z.AbstractC0705b
    /* renamed from: a */
    public PointF mo11612a(int i) {
        if (m24672U() == 0) {
            return null;
        }
        boolean z = false;
        int i2 = 1;
        if (i < m24639o0(m24673T(0))) {
            z = true;
        }
        if (z != this.f3401x) {
            i2 = -1;
        }
        return this.f3396s == 0 ? new PointF(i2, 0.0f) : new PointF(0.0f, i2);
    }

    /* renamed from: c2 */
    public int m24880c2(int i) {
        return i != 1 ? i != 2 ? i != 17 ? i != 33 ? i != 66 ? (i == 130 && this.f3396s == 1) ? 1 : Integer.MIN_VALUE : this.f3396s == 0 ? 1 : Integer.MIN_VALUE : this.f3396s == 1 ? -1 : Integer.MIN_VALUE : this.f3396s == 0 ? -1 : Integer.MIN_VALUE : (this.f3396s != 1 && m24857z2()) ? -1 : 1 : (this.f3396s != 1 && m24857z2()) ? 1 : -1;
    }

    /* renamed from: d2 */
    C0662c m24879d2() {
        return new C0662c();
    }

    /* renamed from: e2 */
    public void m24878e2() {
        if (this.f3397t == null) {
            this.f3397t = m24879d2();
        }
    }

    /* renamed from: f2 */
    int m24877f2(RecyclerView.C0698v c0698v, C0662c c0662c, RecyclerView.C0669a0 c0669a0, boolean z) {
        int i = c0662c.f3415c;
        int i2 = c0662c.f3419g;
        if (i2 != Integer.MIN_VALUE) {
            if (i < 0) {
                c0662c.f3419g = i2 + i;
            }
            m24903E2(c0698v, c0662c);
        }
        int i3 = c0662c.f3415c + c0662c.f3420h;
        C0661b c0661b = this.f3393H;
        while (true) {
            if ((!c0662c.f3425m && i3 <= 0) || !c0662c.m24848c(c0669a0)) {
                break;
            }
            c0661b.m24851a();
            mo24906B2(c0698v, c0669a0, c0662c, c0661b);
            if (!c0661b.f3410b) {
                c0662c.f3414b += c0661b.f3409a * c0662c.f3418f;
                if (!c0661b.f3411c || c0662c.f3424l != null || !c0669a0.m24607e()) {
                    int i4 = c0662c.f3415c;
                    int i5 = c0661b.f3409a;
                    c0662c.f3415c = i4 - i5;
                    i3 -= i5;
                }
                int i6 = c0662c.f3419g;
                if (i6 != Integer.MIN_VALUE) {
                    int i7 = i6 + c0661b.f3409a;
                    c0662c.f3419g = i7;
                    int i8 = c0662c.f3415c;
                    if (i8 < 0) {
                        c0662c.f3419g = i7 + i8;
                    }
                    m24903E2(c0698v, c0662c);
                }
                if (z && c0661b.f3412d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i - c0662c.f3415c;
    }

    @Override // androidx.recyclerview.widget.C0751h.AbstractC0763i
    /* renamed from: g */
    public void mo24183g(View view, View view2, int i, int i2) {
        int mo24147g;
        mo24427r("Cannot drop a view during a scroll or layout calculation");
        m24878e2();
        m24898J2();
        int m24639o0 = m24639o0(view);
        int m24639o02 = m24639o0(view2);
        char c = m24639o0 < m24639o02 ? (char) 1 : (char) 65535;
        if (this.f3401x) {
            if (c == 1) {
                m24896L2(m24639o02, this.f3398u.mo24145i() - (this.f3398u.mo24147g(view2) + this.f3398u.mo24149e(view)));
                return;
            }
            mo24147g = this.f3398u.mo24145i() - this.f3398u.mo24150d(view2);
        } else if (c != 65535) {
            m24896L2(m24639o02, this.f3398u.mo24150d(view2) - this.f3398u.mo24149e(view));
            return;
        } else {
            mo24147g = this.f3398u.mo24147g(view2);
        }
        m24896L2(m24639o02, mo24147g);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: g1 */
    public void mo5317g1(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        int i;
        int i2;
        int i3;
        int i4;
        int m24863t2;
        int i5;
        View mo24683N;
        int mo24147g;
        int i6;
        int i7 = -1;
        if (!(this.f3391D == null && this.f3388A == -1) && c0669a0.m24610b() == 0) {
            m24622u1(c0698v);
            return;
        }
        C0663d c0663d = this.f3391D;
        if (c0663d != null && c0663d.m24843n()) {
            this.f3388A = this.f3391D.f3426a;
        }
        m24878e2();
        this.f3397t.f3413a = false;
        m24898J2();
        View m24653g0 = m24653g0();
        C0660a c0660a = this.f3392G;
        if (!c0660a.f3408e || this.f3388A != -1 || this.f3391D != null) {
            c0660a.m24852e();
            C0660a c0660a2 = this.f3392G;
            c0660a2.f3407d = this.f3401x ^ this.f3402y;
            m24890R2(c0698v, c0669a0, c0660a2);
            this.f3392G.f3408e = true;
        } else if (m24653g0 != null && (this.f3398u.mo24147g(m24653g0) >= this.f3398u.mo24145i() || this.f3398u.mo24150d(m24653g0) <= this.f3398u.mo24141m())) {
            this.f3392G.m24854c(m24653g0, m24639o0(m24653g0));
        }
        C0662c c0662c = this.f3397t;
        c0662c.f3418f = c0662c.f3423k >= 0 ? 1 : -1;
        int[] iArr = this.f3395J;
        iArr[0] = 0;
        iArr[1] = 0;
        mo10698X1(c0669a0, iArr);
        int max = Math.max(0, this.f3395J[0]) + this.f3398u.mo24141m();
        int max2 = Math.max(0, this.f3395J[1]) + this.f3398u.mo24144j();
        if (c0669a0.m24607e() && (i5 = this.f3388A) != -1 && this.f3389B != Integer.MIN_VALUE && (mo24683N = mo24683N(i5)) != null) {
            if (this.f3401x) {
                i6 = this.f3398u.mo24145i() - this.f3398u.mo24150d(mo24683N);
                mo24147g = this.f3389B;
            } else {
                mo24147g = this.f3398u.mo24147g(mo24683N) - this.f3398u.mo24141m();
                i6 = this.f3389B;
            }
            int i8 = i6 - mo24147g;
            if (i8 > 0) {
                max += i8;
            } else {
                max2 -= i8;
            }
        }
        C0660a c0660a3 = this.f3392G;
        if (!c0660a3.f3407d ? !this.f3401x : this.f3401x) {
            i7 = 1;
        }
        mo24904D2(c0698v, c0669a0, c0660a3, i7);
        m24697H(c0698v);
        this.f3397t.f3425m = m24899I2();
        this.f3397t.f3422j = c0669a0.m24607e();
        this.f3397t.f3421i = 0;
        C0660a c0660a4 = this.f3392G;
        if (c0660a4.f3407d) {
            m24885W2(c0660a4);
            C0662c c0662c2 = this.f3397t;
            c0662c2.f3420h = max;
            m24877f2(c0698v, c0662c2, c0669a0, false);
            C0662c c0662c3 = this.f3397t;
            i2 = c0662c3.f3414b;
            int i9 = c0662c3.f3416d;
            int i10 = c0662c3.f3415c;
            if (i10 > 0) {
                max2 += i10;
            }
            m24887U2(this.f3392G);
            C0662c c0662c4 = this.f3397t;
            c0662c4.f3420h = max2;
            c0662c4.f3416d += c0662c4.f3417e;
            m24877f2(c0698v, c0662c4, c0669a0, false);
            C0662c c0662c5 = this.f3397t;
            i = c0662c5.f3414b;
            int i11 = c0662c5.f3415c;
            if (i11 > 0) {
                m24886V2(i9, i2);
                C0662c c0662c6 = this.f3397t;
                c0662c6.f3420h = i11;
                m24877f2(c0698v, c0662c6, c0669a0, false);
                i2 = this.f3397t.f3414b;
            }
        } else {
            m24887U2(c0660a4);
            C0662c c0662c7 = this.f3397t;
            c0662c7.f3420h = max2;
            m24877f2(c0698v, c0662c7, c0669a0, false);
            C0662c c0662c8 = this.f3397t;
            i = c0662c8.f3414b;
            int i12 = c0662c8.f3416d;
            int i13 = c0662c8.f3415c;
            if (i13 > 0) {
                max += i13;
            }
            m24885W2(this.f3392G);
            C0662c c0662c9 = this.f3397t;
            c0662c9.f3420h = max;
            c0662c9.f3416d += c0662c9.f3417e;
            m24877f2(c0698v, c0662c9, c0669a0, false);
            C0662c c0662c10 = this.f3397t;
            i2 = c0662c10.f3414b;
            int i14 = c0662c10.f3415c;
            if (i14 > 0) {
                m24888T2(i12, i);
                C0662c c0662c11 = this.f3397t;
                c0662c11.f3420h = i14;
                m24877f2(c0698v, c0662c11, c0669a0, false);
                i = this.f3397t.f3414b;
            }
        }
        if (m24672U() > 0) {
            if (this.f3401x ^ this.f3402y) {
                int m24863t22 = m24863t2(i, c0698v, c0669a0, true);
                i3 = i2 + m24863t22;
                i4 = i + m24863t22;
                m24863t2 = m24862u2(i3, c0698v, c0669a0, false);
            } else {
                int m24862u2 = m24862u2(i2, c0698v, c0669a0, true);
                i3 = i2 + m24862u2;
                i4 = i + m24862u2;
                m24863t2 = m24863t2(i4, c0698v, c0669a0, false);
            }
            i2 = i3 + m24863t2;
            i = i4 + m24863t2;
        }
        m24905C2(c0698v, c0669a0, i2, i);
        if (!c0669a0.m24607e()) {
            this.f3398u.m24151s();
        } else {
            this.f3392G.m24852e();
        }
        this.f3399v = this.f3402y;
    }

    /* renamed from: g2 */
    public int m24876g2() {
        View m24867p2 = m24867p2(0, m24672U(), true, false);
        if (m24867p2 == null) {
            return -1;
        }
        return m24639o0(m24867p2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: h1 */
    public void mo11599h1(RecyclerView.C0669a0 c0669a0) {
        super.mo11599h1(c0669a0);
        this.f3391D = null;
        this.f3388A = -1;
        this.f3389B = Integer.MIN_VALUE;
        this.f3392G.m24852e();
    }

    /* renamed from: i2 */
    public View m24874i2(boolean z, boolean z2) {
        int m24672U;
        int i;
        if (this.f3401x) {
            m24672U = 0;
            i = m24672U();
        } else {
            m24672U = m24672U() - 1;
            i = -1;
        }
        return m24867p2(m24672U, i, z, z2);
    }

    /* renamed from: j2 */
    public View m24873j2(boolean z, boolean z2) {
        int i;
        int m24672U;
        if (this.f3401x) {
            i = m24672U() - 1;
            m24672U = -1;
        } else {
            i = 0;
            m24672U = m24672U();
        }
        return m24867p2(i, m24672U, z, z2);
    }

    /* renamed from: k2 */
    public int m24872k2() {
        View m24867p2 = m24867p2(0, m24672U(), false, true);
        if (m24867p2 == null) {
            return -1;
        }
        return m24639o0(m24867p2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: l1 */
    public void mo11594l1(Parcelable parcelable) {
        if (parcelable instanceof C0663d) {
            C0663d c0663d = (C0663d) parcelable;
            this.f3391D = c0663d;
            if (this.f3388A != -1) {
                c0663d.m24844C();
            }
            m24703D1();
        }
    }

    /* renamed from: l2 */
    public int m24871l2() {
        View m24867p2 = m24867p2(m24672U() - 1, -1, true, false);
        if (m24867p2 == null) {
            return -1;
        }
        return m24639o0(m24867p2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: m1 */
    public Parcelable mo11592m1() {
        if (this.f3391D != null) {
            return new C0663d(this.f3391D);
        }
        C0663d c0663d = new C0663d();
        if (m24672U() > 0) {
            m24878e2();
            boolean z = this.f3399v ^ this.f3401x;
            c0663d.f3428c = z;
            if (z) {
                View m24861v2 = m24861v2();
                c0663d.f3427b = this.f3398u.mo24145i() - this.f3398u.mo24150d(m24861v2);
                c0663d.f3426a = m24639o0(m24861v2);
            } else {
                View m24860w2 = m24860w2();
                c0663d.f3426a = m24639o0(m24860w2);
                c0663d.f3427b = this.f3398u.mo24147g(m24860w2) - this.f3398u.mo24141m();
            }
        } else {
            c0663d.m24844C();
        }
        return c0663d;
    }

    /* renamed from: n2 */
    public int m24869n2() {
        View m24867p2 = m24867p2(m24672U() - 1, -1, false, true);
        if (m24867p2 == null) {
            return -1;
        }
        return m24639o0(m24867p2);
    }

    /* renamed from: o2 */
    View m24868o2(int i, int i2) {
        int i3;
        int i4;
        m24878e2();
        if ((i2 > i ? (char) 1 : i2 < i ? (char) 65535 : (char) 0) == 0) {
            return m24673T(i);
        }
        if (this.f3398u.mo24147g(m24673T(i)) < this.f3398u.mo24141m()) {
            i3 = 16644;
            i4 = 16388;
        } else {
            i3 = 4161;
            i4 = C6922o.C6924a.f27511a;
        }
        return (this.f3396s == 0 ? this.f3519e : this.f3520f).m24085a(i, i2, i3, i4);
    }

    /* renamed from: p2 */
    View m24867p2(int i, int i2, boolean z, boolean z2) {
        m24878e2();
        int i3 = 320;
        int i4 = z ? 24579 : 320;
        if (!z2) {
            i3 = 0;
        }
        return (this.f3396s == 0 ? this.f3519e : this.f3520f).m24085a(i, i2, i4, i3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: r */
    public void mo24427r(String str) {
        if (this.f3391D == null) {
            super.mo24427r(str);
        }
    }

    /* renamed from: s2 */
    View mo24864s2(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, boolean z, boolean z2) {
        int i;
        int i2;
        m24878e2();
        int m24672U = m24672U();
        int i3 = -1;
        if (z2) {
            i = m24672U() - 1;
            i2 = -1;
        } else {
            i3 = m24672U;
            i = 0;
            i2 = 1;
        }
        int m24610b = c0669a0.m24610b();
        int mo24141m = this.f3398u.mo24141m();
        int mo24145i = this.f3398u.mo24145i();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (i != i3) {
            View m24673T = m24673T(i);
            int m24639o0 = m24639o0(m24673T);
            int mo24147g = this.f3398u.mo24147g(m24673T);
            int mo24150d = this.f3398u.mo24150d(m24673T);
            if (m24639o0 >= 0 && m24639o0 < m24610b) {
                if (!((RecyclerView.C0691p) m24673T.getLayoutParams()).m24567D()) {
                    boolean z3 = mo24150d <= mo24141m && mo24147g < mo24141m;
                    boolean z4 = mo24147g >= mo24145i && mo24150d > mo24145i;
                    if (!z3 && !z4) {
                        return m24673T;
                    }
                    if (z) {
                        if (!z4) {
                            if (view != null) {
                            }
                            view = m24673T;
                        }
                        view2 = m24673T;
                    } else {
                        if (!z3) {
                            if (view != null) {
                            }
                            view = m24673T;
                        }
                        view2 = m24673T;
                    }
                } else if (view3 == null) {
                    view3 = m24673T;
                }
            }
            i += i2;
        }
        return view != null ? view : view2 != null ? view2 : view3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: v */
    public boolean mo5423v() {
        return this.f3396s == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: w */
    public boolean mo5400w() {
        return this.f3396s == 1;
    }

    @Deprecated
    /* renamed from: x2 */
    protected int m24859x2(RecyclerView.C0669a0 c0669a0) {
        if (c0669a0.m24608d()) {
            return this.f3398u.mo24140n();
        }
        return 0;
    }

    /* renamed from: y2 */
    public int m24858y2() {
        return this.f3396s;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: z */
    public void mo5315z(int i, int i2, RecyclerView.C0669a0 c0669a0, RecyclerView.LayoutManager.AbstractC0667c abstractC0667c) {
        if (this.f3396s != 0) {
            i = i2;
        }
        if (m24672U() == 0 || i == 0) {
            return;
        }
        m24878e2();
        m24889S2(i > 0 ? 1 : -1, Math.abs(i), true, c0669a0);
        mo24884Y1(c0669a0, this.f3397t, abstractC0667c);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: z0 */
    public boolean mo24418z0() {
        return true;
    }

    /* renamed from: z2 */
    public boolean m24857z2() {
        return m24647k0() == 1;
    }
}
