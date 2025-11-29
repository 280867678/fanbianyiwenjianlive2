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
import com.umeng.analytics.pro.C6580o;
import java.util.List;

/* loaded from: classes.dex */
public class LinearLayoutManager extends RecyclerView.LayoutManager implements C0751h.AbstractC0756c, RecyclerView.AbstractC0703z.AbstractC0705b {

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
    AbstractC0764o f3398u;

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
        AbstractC0764o f3404a;

        /* renamed from: b */
        int f3405b;

        /* renamed from: c */
        int f3406c;

        /* renamed from: d */
        boolean f3407d;

        /* renamed from: e */
        boolean f3408e;

        C0660a() {
            m23817e();
        }

        /* renamed from: a */
        void m23821a() {
            this.f3406c = this.f3407d ? this.f3404a.mo23143i() : this.f3404a.mo23139m();
        }

        /* renamed from: b */
        public void m23820b(View view, int i) {
            this.f3406c = this.f3407d ? this.f3404a.mo23148d(view) + this.f3404a.m23150o() : this.f3404a.mo23145g(view);
            this.f3405b = i;
        }

        /* renamed from: c */
        public void m23819c(View view, int i) {
            int m23150o = this.f3404a.m23150o();
            if (m23150o >= 0) {
                m23820b(view, i);
                return;
            }
            this.f3405b = i;
            if (this.f3407d) {
                int mo23143i = (this.f3404a.mo23143i() - m23150o) - this.f3404a.mo23148d(view);
                this.f3406c = this.f3404a.mo23143i() - mo23143i;
                if (mo23143i <= 0) {
                    return;
                }
                int mo23147e = this.f3406c - this.f3404a.mo23147e(view);
                int mo23139m = this.f3404a.mo23139m();
                int min = mo23147e - (mo23139m + Math.min(this.f3404a.mo23145g(view) - mo23139m, 0));
                if (min >= 0) {
                    return;
                }
                this.f3406c += Math.min(mo23143i, -min);
                return;
            }
            int mo23145g = this.f3404a.mo23145g(view);
            int mo23139m2 = mo23145g - this.f3404a.mo23139m();
            this.f3406c = mo23145g;
            if (mo23139m2 <= 0) {
                return;
            }
            int mo23143i2 = (this.f3404a.mo23143i() - Math.min(0, (this.f3404a.mo23143i() - m23150o) - this.f3404a.mo23148d(view))) - (mo23145g + this.f3404a.mo23147e(view));
            if (mo23143i2 >= 0) {
                return;
            }
            this.f3406c -= Math.min(mo23139m2, -mo23143i2);
        }

        /* renamed from: d */
        boolean m23818d(View view, RecyclerView.C0669a0 c0669a0) {
            RecyclerView.C0691p c0691p = (RecyclerView.C0691p) view.getLayoutParams();
            return !c0691p.m23533D() && c0691p.m23531l() >= 0 && c0691p.m23531l() < c0669a0.m23576b();
        }

        /* renamed from: e */
        void m23817e() {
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
        void m23816a() {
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
        private View m23811e() {
            int size = this.f3424l.size();
            for (int i = 0; i < size; i++) {
                View view = this.f3424l.get(i).itemView;
                RecyclerView.C0691p c0691p = (RecyclerView.C0691p) view.getLayoutParams();
                if (!c0691p.m23533D() && this.f3416d == c0691p.m23531l()) {
                    m23814b(view);
                    return view;
                }
            }
            return null;
        }

        /* renamed from: a */
        public void m23815a() {
            m23814b(null);
        }

        /* renamed from: b */
        public void m23814b(View view) {
            View m23810f = m23810f(view);
            this.f3416d = m23810f == null ? -1 : ((RecyclerView.C0691p) m23810f.getLayoutParams()).m23531l();
        }

        /* renamed from: c */
        public boolean m23813c(RecyclerView.C0669a0 c0669a0) {
            int i = this.f3416d;
            return i >= 0 && i < c0669a0.m23576b();
        }

        /* renamed from: d */
        public View m23812d(RecyclerView.C0698v c0698v) {
            if (this.f3424l != null) {
                return m23811e();
            }
            View m23491o = c0698v.m23491o(this.f3416d);
            this.f3416d += this.f3417e;
            return m23491o;
        }

        /* renamed from: f */
        public View m23810f(View view) {
            int m23531l;
            int size = this.f3424l.size();
            View view2 = null;
            int i = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            for (int i2 = 0; i2 < size; i2++) {
                View view3 = this.f3424l.get(i2).itemView;
                RecyclerView.C0691p c0691p = (RecyclerView.C0691p) view3.getLayoutParams();
                if (view3 != view && !c0691p.m23533D() && (m23531l = (c0691p.m23531l() - this.f3416d) * this.f3417e) >= 0 && m23531l < i) {
                    view2 = view3;
                    if (m23531l == 0) {
                        break;
                    }
                    i = m23531l;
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
        void m23809C() {
            this.f3426a = -1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        /* renamed from: l */
        boolean m23808l() {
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
        m23860M2(i);
        m23859N2(z);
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
        RecyclerView.LayoutManager.Properties m23602p0 = RecyclerView.LayoutManager.m23602p0(context, attributeSet, i, i2);
        m23860M2(m23602p0.orientation);
        m23859N2(m23602p0.reverseLayout);
        mo23858O2(m23602p0.stackFromEnd);
    }

    /* renamed from: C2 */
    private void m23870C2(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, int i, int i2) {
        if (!c0669a0.m23571g() || m23638U() == 0 || c0669a0.m23573e() || !mo23425W1()) {
            return;
        }
        List<RecyclerView.AbstractC0675d0> m23495k = c0698v.m23495k();
        int size = m23495k.size();
        int m23605o0 = m23605o0(m23639T(0));
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            RecyclerView.AbstractC0675d0 abstractC0675d0 = m23495k.get(i5);
            if (!abstractC0675d0.isRemoved()) {
                char c = 1;
                if ((abstractC0675d0.getLayoutPosition() < m23605o0) != this.f3401x) {
                    c = 65535;
                }
                int mo23147e = this.f3398u.mo23147e(abstractC0675d0.itemView);
                if (c == 65535) {
                    i3 += mo23147e;
                } else {
                    i4 += mo23147e;
                }
            }
        }
        this.f3397t.f3424l = m23495k;
        if (i3 > 0) {
            m23851V2(m23605o0(m23825w2()), i);
            C0662c c0662c = this.f3397t;
            c0662c.f3420h = i3;
            c0662c.f3415c = 0;
            c0662c.m23815a();
            m23842f2(c0698v, this.f3397t, c0669a0, false);
        }
        if (i4 > 0) {
            m23853T2(m23605o0(m23826v2()), i2);
            C0662c c0662c2 = this.f3397t;
            c0662c2.f3420h = i4;
            c0662c2.f3415c = 0;
            c0662c2.m23815a();
            m23842f2(c0698v, this.f3397t, c0669a0, false);
        }
        this.f3397t.f3424l = null;
    }

    /* renamed from: E2 */
    private void m23868E2(RecyclerView.C0698v c0698v, C0662c c0662c) {
        if (!c0662c.f3413a || c0662c.f3425m) {
            return;
        }
        int i = c0662c.f3419g;
        int i2 = c0662c.f3421i;
        if (c0662c.f3418f == -1) {
            m23866G2(c0698v, i, i2);
        } else {
            m23865H2(c0698v, i, i2);
        }
    }

    /* renamed from: F2 */
    private void m23867F2(RecyclerView.C0698v c0698v, int i, int i2) {
        if (i == i2) {
            return;
        }
        if (i2 <= i) {
            while (i > i2) {
                m23582x1(i, c0698v);
                i--;
            }
            return;
        }
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            m23582x1(i3, c0698v);
        }
    }

    /* renamed from: G2 */
    private void m23866G2(RecyclerView.C0698v c0698v, int i, int i2) {
        int m23638U = m23638U();
        if (i < 0) {
            return;
        }
        int mo23144h = (this.f3398u.mo23144h() - i) + i2;
        if (this.f3401x) {
            for (int i3 = 0; i3 < m23638U; i3++) {
                View m23639T = m23639T(i3);
                if (this.f3398u.mo23145g(m23639T) < mo23144h || this.f3398u.mo23136q(m23639T) < mo23144h) {
                    m23867F2(c0698v, 0, i3);
                    return;
                }
            }
            return;
        }
        int i4 = m23638U - 1;
        for (int i5 = i4; i5 >= 0; i5--) {
            View m23639T2 = m23639T(i5);
            if (this.f3398u.mo23145g(m23639T2) < mo23144h || this.f3398u.mo23136q(m23639T2) < mo23144h) {
                m23867F2(c0698v, i4, i5);
                return;
            }
        }
    }

    /* renamed from: H2 */
    private void m23865H2(RecyclerView.C0698v c0698v, int i, int i2) {
        if (i < 0) {
            return;
        }
        int i3 = i - i2;
        int m23638U = m23638U();
        if (!this.f3401x) {
            for (int i4 = 0; i4 < m23638U; i4++) {
                View m23639T = m23639T(i4);
                if (this.f3398u.mo23148d(m23639T) > i3 || this.f3398u.mo23137p(m23639T) > i3) {
                    m23867F2(c0698v, 0, i4);
                    return;
                }
            }
            return;
        }
        int i5 = m23638U - 1;
        for (int i6 = i5; i6 >= 0; i6--) {
            View m23639T2 = m23639T(i6);
            if (this.f3398u.mo23148d(m23639T2) > i3 || this.f3398u.mo23137p(m23639T2) > i3) {
                m23867F2(c0698v, i5, i6);
                return;
            }
        }
    }

    /* renamed from: J2 */
    private void m23863J2() {
        this.f3401x = (this.f3396s == 1 || !m23822z2()) ? this.f3400w : !this.f3400w;
    }

    /* renamed from: P2 */
    private boolean m23857P2(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, C0660a c0660a) {
        View mo23829s2;
        boolean z = false;
        if (m23638U() == 0) {
            return false;
        }
        View m23619g0 = m23619g0();
        if (m23619g0 != null && c0660a.m23818d(m23619g0, c0669a0)) {
            c0660a.m23819c(m23619g0, m23605o0(m23619g0));
            return true;
        }
        boolean z2 = this.f3399v;
        boolean z3 = this.f3402y;
        if (z2 != z3 || (mo23829s2 = mo23829s2(c0698v, c0669a0, c0660a.f3407d, z3)) == null) {
            return false;
        }
        c0660a.m23820b(mo23829s2, m23605o0(mo23829s2));
        if (!c0669a0.m23573e() && mo23425W1()) {
            int mo23145g = this.f3398u.mo23145g(mo23829s2);
            int mo23148d = this.f3398u.mo23148d(mo23829s2);
            int mo23139m = this.f3398u.mo23139m();
            int mo23143i = this.f3398u.mo23143i();
            boolean z4 = mo23148d <= mo23139m && mo23145g < mo23139m;
            if (mo23145g >= mo23143i && mo23148d > mo23143i) {
                z = true;
            }
            if (z4 || z) {
                if (c0660a.f3407d) {
                    mo23139m = mo23143i;
                }
                c0660a.f3406c = mo23139m;
            }
        }
        return true;
    }

    /* renamed from: Q2 */
    private boolean m23856Q2(RecyclerView.C0669a0 c0669a0, C0660a c0660a) {
        int i;
        boolean z = false;
        if (!c0669a0.m23573e() && (i = this.f3388A) != -1) {
            if (i >= 0 && i < c0669a0.m23576b()) {
                c0660a.f3405b = this.f3388A;
                C0663d c0663d = this.f3391D;
                if (c0663d != null && c0663d.m23808l()) {
                    boolean z2 = this.f3391D.f3428c;
                    c0660a.f3407d = z2;
                    c0660a.f3406c = z2 ? this.f3398u.mo23143i() - this.f3391D.f3427b : this.f3398u.mo23139m() + this.f3391D.f3427b;
                    return true;
                } else if (this.f3389B != Integer.MIN_VALUE) {
                    boolean z3 = this.f3401x;
                    c0660a.f3407d = z3;
                    c0660a.f3406c = z3 ? this.f3398u.mo23143i() - this.f3389B : this.f3398u.mo23139m() + this.f3389B;
                    return true;
                } else {
                    View mo23649N = mo23649N(this.f3388A);
                    if (mo23649N == null) {
                        if (m23638U() > 0) {
                            if ((this.f3388A < m23605o0(m23639T(0))) == this.f3401x) {
                                z = true;
                            }
                            c0660a.f3407d = z;
                        }
                        c0660a.m23821a();
                    } else if (this.f3398u.mo23147e(mo23649N) > this.f3398u.mo23138n()) {
                        c0660a.m23821a();
                        return true;
                    } else if (this.f3398u.mo23145g(mo23649N) - this.f3398u.mo23139m() < 0) {
                        c0660a.f3406c = this.f3398u.mo23139m();
                        c0660a.f3407d = false;
                        return true;
                    } else if (this.f3398u.mo23143i() - this.f3398u.mo23148d(mo23649N) < 0) {
                        c0660a.f3406c = this.f3398u.mo23143i();
                        c0660a.f3407d = true;
                        return true;
                    } else {
                        c0660a.f3406c = c0660a.f3407d ? this.f3398u.mo23148d(mo23649N) + this.f3398u.m23150o() : this.f3398u.mo23145g(mo23649N);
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
    private void m23855R2(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, C0660a c0660a) {
        if (!m23856Q2(c0669a0, c0660a) && !m23857P2(c0698v, c0669a0, c0660a)) {
            c0660a.m23821a();
            c0660a.f3405b = this.f3402y ? c0669a0.m23576b() - 1 : 0;
        }
    }

    /* renamed from: S2 */
    private void m23854S2(int i, int i2, boolean z, RecyclerView.C0669a0 c0669a0) {
        int mo23139m;
        this.f3397t.f3425m = m23864I2();
        this.f3397t.f3418f = i;
        int[] iArr = this.f3395J;
        boolean z2 = false;
        iArr[0] = 0;
        int i3 = 1;
        iArr[1] = 0;
        mo9788X1(c0669a0, iArr);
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
            c0662c.f3420h = i4 + this.f3398u.mo23142j();
            View m23826v2 = m23826v2();
            C0662c c0662c2 = this.f3397t;
            if (this.f3401x) {
                i3 = -1;
            }
            c0662c2.f3417e = i3;
            int m23605o0 = m23605o0(m23826v2);
            C0662c c0662c3 = this.f3397t;
            c0662c2.f3416d = m23605o0 + c0662c3.f3417e;
            c0662c3.f3414b = this.f3398u.mo23148d(m23826v2);
            mo23139m = this.f3398u.mo23148d(m23826v2) - this.f3398u.mo23143i();
        } else {
            View m23825w2 = m23825w2();
            this.f3397t.f3420h += this.f3398u.mo23139m();
            C0662c c0662c4 = this.f3397t;
            if (!this.f3401x) {
                i3 = -1;
            }
            c0662c4.f3417e = i3;
            int m23605o02 = m23605o0(m23825w2);
            C0662c c0662c5 = this.f3397t;
            c0662c4.f3416d = m23605o02 + c0662c5.f3417e;
            c0662c5.f3414b = this.f3398u.mo23145g(m23825w2);
            mo23139m = (-this.f3398u.mo23145g(m23825w2)) + this.f3398u.mo23139m();
        }
        C0662c c0662c6 = this.f3397t;
        c0662c6.f3415c = i2;
        if (z) {
            c0662c6.f3415c = i2 - mo23139m;
        }
        c0662c6.f3419g = mo23139m;
    }

    /* renamed from: T2 */
    private void m23853T2(int i, int i2) {
        this.f3397t.f3415c = this.f3398u.mo23143i() - i2;
        C0662c c0662c = this.f3397t;
        c0662c.f3417e = this.f3401x ? -1 : 1;
        c0662c.f3416d = i;
        c0662c.f3418f = 1;
        c0662c.f3414b = i2;
        c0662c.f3419g = Integer.MIN_VALUE;
    }

    /* renamed from: U2 */
    private void m23852U2(C0660a c0660a) {
        m23853T2(c0660a.f3405b, c0660a.f3406c);
    }

    /* renamed from: V2 */
    private void m23851V2(int i, int i2) {
        this.f3397t.f3415c = i2 - this.f3398u.mo23139m();
        C0662c c0662c = this.f3397t;
        c0662c.f3416d = i;
        c0662c.f3417e = this.f3401x ? 1 : -1;
        c0662c.f3418f = -1;
        c0662c.f3414b = i2;
        c0662c.f3419g = Integer.MIN_VALUE;
    }

    /* renamed from: W2 */
    private void m23850W2(C0660a c0660a) {
        m23851V2(c0660a.f3405b, c0660a.f3406c);
    }

    /* renamed from: Z1 */
    private int m23848Z1(RecyclerView.C0669a0 c0669a0) {
        if (m23638U() == 0) {
            return 0;
        }
        m23843e2();
        return C0771r.m23121a(c0669a0, this.f3398u, m23838j2(!this.f3403z, true), m23839i2(!this.f3403z, true), this, this.f3403z);
    }

    /* renamed from: a2 */
    private int m23847a2(RecyclerView.C0669a0 c0669a0) {
        if (m23638U() == 0) {
            return 0;
        }
        m23843e2();
        return C0771r.m23120b(c0669a0, this.f3398u, m23838j2(!this.f3403z, true), m23839i2(!this.f3403z, true), this, this.f3403z, this.f3401x);
    }

    /* renamed from: b2 */
    private int m23846b2(RecyclerView.C0669a0 c0669a0) {
        if (m23638U() == 0) {
            return 0;
        }
        m23843e2();
        return C0771r.m23119c(c0669a0, this.f3398u, m23838j2(!this.f3403z, true), m23839i2(!this.f3403z, true), this, this.f3403z);
    }

    /* renamed from: h2 */
    private View m23840h2() {
        return m23833o2(0, m23638U());
    }

    /* renamed from: m2 */
    private View m23835m2() {
        return m23833o2(m23638U() - 1, -1);
    }

    /* renamed from: q2 */
    private View m23831q2() {
        return this.f3401x ? m23840h2() : m23835m2();
    }

    /* renamed from: r2 */
    private View m23830r2() {
        return this.f3401x ? m23835m2() : m23840h2();
    }

    /* renamed from: t2 */
    private int m23828t2(int i, RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, boolean z) {
        int mo23143i;
        int mo23143i2 = this.f3398u.mo23143i() - i;
        if (mo23143i2 > 0) {
            int i2 = -m23862K2(-mo23143i2, c0698v, c0669a0);
            int i3 = i + i2;
            if (!z || (mo23143i = this.f3398u.mo23143i() - i3) <= 0) {
                return i2;
            }
            this.f3398u.mo23135r(mo23143i);
            return mo23143i + i2;
        }
        return 0;
    }

    /* renamed from: u2 */
    private int m23827u2(int i, RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, boolean z) {
        int mo23139m;
        int mo23139m2 = i - this.f3398u.mo23139m();
        if (mo23139m2 > 0) {
            int i2 = -m23862K2(mo23139m2, c0698v, c0669a0);
            int i3 = i + i2;
            if (!z || (mo23139m = i3 - this.f3398u.mo23139m()) <= 0) {
                return i2;
            }
            this.f3398u.mo23135r(-mo23139m);
            return i2 - mo23139m;
        }
        return 0;
    }

    /* renamed from: v2 */
    private View m23826v2() {
        return m23639T(this.f3401x ? 0 : m23638U() - 1);
    }

    /* renamed from: w2 */
    private View m23825w2() {
        return m23639T(this.f3401x ? m23638U() - 1 : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: A */
    public void mo23676A(int i, RecyclerView.LayoutManager.AbstractC0667c abstractC0667c) {
        boolean z;
        int i2;
        C0663d c0663d = this.f3391D;
        int i3 = -1;
        if (c0663d == null || !c0663d.m23808l()) {
            m23863J2();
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
            abstractC0667c.mo23189a(i2, 0);
            i2 += i3;
        }
    }

    /* renamed from: A2 */
    public boolean m23872A2() {
        return this.f3403z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: B */
    public int mo10739B(RecyclerView.C0669a0 c0669a0) {
        return m23848Z1(c0669a0);
    }

    /* renamed from: B2 */
    void mo23871B2(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, C0662c c0662c, C0661b c0661b) {
        int i;
        int i2;
        int i3;
        int i4;
        int mo23146f;
        View m23812d = c0662c.m23812d(c0698v);
        if (m23812d == null) {
            c0661b.f3410b = true;
            return;
        }
        RecyclerView.C0691p c0691p = (RecyclerView.C0691p) m23812d.getLayoutParams();
        if (c0662c.f3424l == null) {
            if (this.f3401x == (c0662c.f3418f == -1)) {
                m23606o(m23812d);
            } else {
                m23603p(m23812d, 0);
            }
        } else {
            if (this.f3401x == (c0662c.f3418f == -1)) {
                m23610m(m23812d);
            } else {
                m23608n(m23812d, 0);
            }
        }
        m23658J0(m23812d, 0, 0);
        c0661b.f3409a = this.f3398u.mo23147e(m23812d);
        if (this.f3396s == 1) {
            if (m23822z2()) {
                mo23146f = m23587v0() - getPaddingRight();
                i4 = mo23146f - this.f3398u.mo23146f(m23812d);
            } else {
                i4 = getPaddingLeft();
                mo23146f = this.f3398u.mo23146f(m23812d) + i4;
            }
            int i5 = c0662c.f3418f;
            int i6 = c0662c.f3414b;
            if (i5 == -1) {
                i3 = i6;
                i2 = mo23146f;
                i = i6 - c0661b.f3409a;
            } else {
                i = i6;
                i2 = mo23146f;
                i3 = c0661b.f3409a + i6;
            }
        } else {
            int paddingTop = getPaddingTop();
            int mo23146f2 = this.f3398u.mo23146f(m23812d) + paddingTop;
            int i7 = c0662c.f3418f;
            int i8 = c0662c.f3414b;
            if (i7 == -1) {
                i2 = i8;
                i = paddingTop;
                i3 = mo23146f2;
                i4 = i8 - c0661b.f3409a;
            } else {
                i = paddingTop;
                i2 = c0661b.f3409a + i8;
                i3 = mo23146f2;
                i4 = i8;
            }
        }
        m23660I0(m23812d, i4, i, i2, i3);
        if (c0691p.m23533D() || c0691p.m23534C()) {
            c0661b.f3411c = true;
        }
        c0661b.f3412d = m23812d.hasFocusable();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: C */
    public int mo10737C(RecyclerView.C0669a0 c0669a0) {
        return m23847a2(c0669a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: D */
    public int mo10735D(RecyclerView.C0669a0 c0669a0) {
        return m23846b2(c0669a0);
    }

    /* renamed from: D2 */
    public void mo23869D2(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, C0660a c0660a, int i) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: E */
    public int mo10733E(RecyclerView.C0669a0 c0669a0) {
        return m23848Z1(c0669a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: F */
    public int mo10730F(RecyclerView.C0669a0 c0669a0) {
        return m23847a2(c0669a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: G */
    public int mo10728G(RecyclerView.C0669a0 c0669a0) {
        return m23846b2(c0669a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: G1 */
    public int mo5196G1(int i, RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        if (this.f3396s == 1) {
            return 0;
        }
        return m23862K2(i, c0698v, c0669a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: H1 */
    public void mo5319H1(int i) {
        this.f3388A = i;
        this.f3389B = Integer.MIN_VALUE;
        C0663d c0663d = this.f3391D;
        if (c0663d != null) {
            c0663d.m23809C();
        }
        m23669D1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: I1 */
    public int mo5195I1(int i, RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        if (this.f3396s == 0) {
            return 0;
        }
        return m23862K2(i, c0698v, c0669a0);
    }

    /* renamed from: I2 */
    boolean m23864I2() {
        return this.f3398u.mo23141k() == 0 && this.f3398u.mo23144h() == 0;
    }

    /* renamed from: K2 */
    int m23862K2(int i, RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        if (m23638U() == 0 || i == 0) {
            return 0;
        }
        m23843e2();
        this.f3397t.f3413a = true;
        int i2 = i > 0 ? 1 : -1;
        int abs = Math.abs(i);
        m23854S2(i2, abs, true, c0669a0);
        C0662c c0662c = this.f3397t;
        int m23842f2 = c0662c.f3419g + m23842f2(c0698v, c0662c, c0669a0, false);
        if (m23842f2 < 0) {
            return 0;
        }
        if (abs > m23842f2) {
            i = i2 * m23842f2;
        }
        this.f3398u.mo23135r(-i);
        this.f3397t.f3423k = i;
        return i;
    }

    /* renamed from: L2 */
    public void m23861L2(int i, int i2) {
        this.f3388A = i;
        this.f3389B = i2;
        C0663d c0663d = this.f3391D;
        if (c0663d != null) {
            c0663d.m23809C();
        }
        m23669D1();
    }

    /* renamed from: M2 */
    public void m23860M2(int i) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException("invalid orientation:" + i);
        }
        mo23393r(null);
        if (i == this.f3396s && this.f3398u != null) {
            return;
        }
        AbstractC0764o m23152b = AbstractC0764o.m23152b(this, i);
        this.f3398u = m23152b;
        this.f3392G.f3404a = m23152b;
        this.f3396s = i;
        m23669D1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: N */
    public View mo23649N(int i) {
        int m23638U = m23638U();
        if (m23638U == 0) {
            return null;
        }
        int m23605o0 = i - m23605o0(m23639T(0));
        if (m23605o0 >= 0 && m23605o0 < m23638U) {
            View m23639T = m23639T(m23605o0);
            if (m23605o0(m23639T) == i) {
                return m23639T;
            }
        }
        return super.mo23649N(i);
    }

    /* renamed from: N2 */
    public void m23859N2(boolean z) {
        mo23393r(null);
        if (z == this.f3400w) {
            return;
        }
        this.f3400w = z;
        m23669D1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: O */
    public RecyclerView.C0691p mo5276O() {
        return new RecyclerView.C0691p(-2, -2);
    }

    /* renamed from: O2 */
    public void mo23858O2(boolean z) {
        mo23393r(null);
        if (this.f3402y == z) {
            return;
        }
        this.f3402y = z;
        m23669D1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: R0 */
    public void mo10714R0(RecyclerView recyclerView, RecyclerView.C0698v c0698v) {
        super.mo10714R0(recyclerView, c0698v);
        if (this.f3390C) {
            m23588u1(c0698v);
            c0698v.m23503c();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: R1 */
    boolean mo23642R1() {
        return (m23617i0() == 1073741824 || m23585w0() == 1073741824 || !m23583x0()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: S0 */
    public View mo23431S0(View view, int i, RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        int m23845c2;
        m23863J2();
        if (m23638U() == 0 || (m23845c2 = m23845c2(i)) == Integer.MIN_VALUE) {
            return null;
        }
        m23843e2();
        m23854S2(m23845c2, (int) (this.f3398u.mo23138n() * 0.33333334f), false, c0669a0);
        C0662c c0662c = this.f3397t;
        c0662c.f3419g = Integer.MIN_VALUE;
        c0662c.f3413a = false;
        m23842f2(c0698v, c0662c, c0669a0, true);
        View m23830r2 = m23845c2 == -1 ? m23830r2() : m23831q2();
        View m23825w2 = m23845c2 == -1 ? m23825w2() : m23826v2();
        if (!m23825w2.hasFocusable()) {
            return m23830r2;
        }
        if (m23830r2 != null) {
            return m23825w2;
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: T0 */
    public void mo23429T0(AccessibilityEvent accessibilityEvent) {
        super.mo23429T0(accessibilityEvent);
        if (m23638U() > 0) {
            accessibilityEvent.setFromIndex(m23837k2());
            accessibilityEvent.setToIndex(m23834n2());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: T1 */
    public void mo5317T1(RecyclerView recyclerView, RecyclerView.C0669a0 c0669a0, int i) {
        C0760l c0760l = new C0760l(recyclerView.getContext());
        c0760l.m23461p(i);
        m23636U1(c0760l);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: W1 */
    public boolean mo23425W1() {
        return this.f3391D == null && this.f3399v == this.f3402y;
    }

    /* renamed from: X1 */
    public void mo9788X1(RecyclerView.C0669a0 c0669a0, int[] iArr) {
        int i;
        int m23824x2 = m23824x2(c0669a0);
        if (this.f3397t.f3418f == -1) {
            i = 0;
        } else {
            i = m23824x2;
            m23824x2 = 0;
        }
        iArr[0] = m23824x2;
        iArr[1] = i;
    }

    /* renamed from: Y1 */
    void mo23849Y1(RecyclerView.C0669a0 c0669a0, C0662c c0662c, RecyclerView.LayoutManager.AbstractC0667c abstractC0667c) {
        int i = c0662c.f3416d;
        if (i < 0 || i >= c0669a0.m23576b()) {
            return;
        }
        abstractC0667c.mo23189a(i, Math.max(0, c0662c.f3419g));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0703z.AbstractC0705b
    /* renamed from: a */
    public PointF mo10702a(int i) {
        if (m23638U() == 0) {
            return null;
        }
        boolean z = false;
        int i2 = 1;
        if (i < m23605o0(m23639T(0))) {
            z = true;
        }
        if (z != this.f3401x) {
            i2 = -1;
        }
        return this.f3396s == 0 ? new PointF(i2, 0.0f) : new PointF(0.0f, i2);
    }

    /* renamed from: c2 */
    public int m23845c2(int i) {
        return i != 1 ? i != 2 ? i != 17 ? i != 33 ? i != 66 ? (i == 130 && this.f3396s == 1) ? 1 : Integer.MIN_VALUE : this.f3396s == 0 ? 1 : Integer.MIN_VALUE : this.f3396s == 1 ? -1 : Integer.MIN_VALUE : this.f3396s == 0 ? -1 : Integer.MIN_VALUE : (this.f3396s != 1 && m23822z2()) ? -1 : 1 : (this.f3396s != 1 && m23822z2()) ? 1 : -1;
    }

    /* renamed from: d2 */
    C0662c m23844d2() {
        return new C0662c();
    }

    /* renamed from: e2 */
    public void m23843e2() {
        if (this.f3397t == null) {
            this.f3397t = m23844d2();
        }
    }

    /* renamed from: f2 */
    int m23842f2(RecyclerView.C0698v c0698v, C0662c c0662c, RecyclerView.C0669a0 c0669a0, boolean z) {
        int i = c0662c.f3415c;
        int i2 = c0662c.f3419g;
        if (i2 != Integer.MIN_VALUE) {
            if (i < 0) {
                c0662c.f3419g = i2 + i;
            }
            m23868E2(c0698v, c0662c);
        }
        int i3 = c0662c.f3415c + c0662c.f3420h;
        C0661b c0661b = this.f3393H;
        while (true) {
            if ((!c0662c.f3425m && i3 <= 0) || !c0662c.m23813c(c0669a0)) {
                break;
            }
            c0661b.m23816a();
            mo23871B2(c0698v, c0669a0, c0662c, c0661b);
            if (!c0661b.f3410b) {
                c0662c.f3414b += c0661b.f3409a * c0662c.f3418f;
                if (!c0661b.f3411c || c0662c.f3424l != null || !c0669a0.m23573e()) {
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
                    m23868E2(c0698v, c0662c);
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

    @Override // androidx.recyclerview.widget.C0751h.AbstractC0756c
    /* renamed from: g */
    public void mo23181g(View view, View view2, int i, int i2) {
        int mo23145g;
        mo23393r("Cannot drop a view during a scroll or layout calculation");
        m23843e2();
        m23863J2();
        int m23605o0 = m23605o0(view);
        int m23605o02 = m23605o0(view2);
        char c = m23605o0 < m23605o02 ? (char) 1 : (char) 65535;
        if (this.f3401x) {
            if (c == 1) {
                m23861L2(m23605o02, this.f3398u.mo23143i() - (this.f3398u.mo23145g(view2) + this.f3398u.mo23147e(view)));
                return;
            }
            mo23145g = this.f3398u.mo23143i() - this.f3398u.mo23148d(view2);
        } else if (c != 65535) {
            m23861L2(m23605o02, this.f3398u.mo23148d(view2) - this.f3398u.mo23147e(view));
            return;
        } else {
            mo23145g = this.f3398u.mo23145g(view2);
        }
        m23861L2(m23605o02, mo23145g);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: g1 */
    public void mo5188g1(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        int i;
        int i2;
        int i3;
        int i4;
        int m23828t2;
        int i5;
        View mo23649N;
        int mo23145g;
        int i6;
        int i7 = -1;
        if (!(this.f3391D == null && this.f3388A == -1) && c0669a0.m23576b() == 0) {
            m23588u1(c0698v);
            return;
        }
        C0663d c0663d = this.f3391D;
        if (c0663d != null && c0663d.m23808l()) {
            this.f3388A = this.f3391D.f3426a;
        }
        m23843e2();
        this.f3397t.f3413a = false;
        m23863J2();
        View m23619g0 = m23619g0();
        C0660a c0660a = this.f3392G;
        if (!c0660a.f3408e || this.f3388A != -1 || this.f3391D != null) {
            c0660a.m23817e();
            C0660a c0660a2 = this.f3392G;
            c0660a2.f3407d = this.f3401x ^ this.f3402y;
            m23855R2(c0698v, c0669a0, c0660a2);
            this.f3392G.f3408e = true;
        } else if (m23619g0 != null && (this.f3398u.mo23145g(m23619g0) >= this.f3398u.mo23143i() || this.f3398u.mo23148d(m23619g0) <= this.f3398u.mo23139m())) {
            this.f3392G.m23819c(m23619g0, m23605o0(m23619g0));
        }
        C0662c c0662c = this.f3397t;
        c0662c.f3418f = c0662c.f3423k >= 0 ? 1 : -1;
        int[] iArr = this.f3395J;
        iArr[0] = 0;
        iArr[1] = 0;
        mo9788X1(c0669a0, iArr);
        int max = Math.max(0, this.f3395J[0]) + this.f3398u.mo23139m();
        int max2 = Math.max(0, this.f3395J[1]) + this.f3398u.mo23142j();
        if (c0669a0.m23573e() && (i5 = this.f3388A) != -1 && this.f3389B != Integer.MIN_VALUE && (mo23649N = mo23649N(i5)) != null) {
            if (this.f3401x) {
                i6 = this.f3398u.mo23143i() - this.f3398u.mo23148d(mo23649N);
                mo23145g = this.f3389B;
            } else {
                mo23145g = this.f3398u.mo23145g(mo23649N) - this.f3398u.mo23139m();
                i6 = this.f3389B;
            }
            int i8 = i6 - mo23145g;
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
        mo23869D2(c0698v, c0669a0, c0660a3, i7);
        m23663H(c0698v);
        this.f3397t.f3425m = m23864I2();
        this.f3397t.f3422j = c0669a0.m23573e();
        this.f3397t.f3421i = 0;
        C0660a c0660a4 = this.f3392G;
        if (c0660a4.f3407d) {
            m23850W2(c0660a4);
            C0662c c0662c2 = this.f3397t;
            c0662c2.f3420h = max;
            m23842f2(c0698v, c0662c2, c0669a0, false);
            C0662c c0662c3 = this.f3397t;
            i2 = c0662c3.f3414b;
            int i9 = c0662c3.f3416d;
            int i10 = c0662c3.f3415c;
            if (i10 > 0) {
                max2 += i10;
            }
            m23852U2(this.f3392G);
            C0662c c0662c4 = this.f3397t;
            c0662c4.f3420h = max2;
            c0662c4.f3416d += c0662c4.f3417e;
            m23842f2(c0698v, c0662c4, c0669a0, false);
            C0662c c0662c5 = this.f3397t;
            i = c0662c5.f3414b;
            int i11 = c0662c5.f3415c;
            if (i11 > 0) {
                m23851V2(i9, i2);
                C0662c c0662c6 = this.f3397t;
                c0662c6.f3420h = i11;
                m23842f2(c0698v, c0662c6, c0669a0, false);
                i2 = this.f3397t.f3414b;
            }
        } else {
            m23852U2(c0660a4);
            C0662c c0662c7 = this.f3397t;
            c0662c7.f3420h = max2;
            m23842f2(c0698v, c0662c7, c0669a0, false);
            C0662c c0662c8 = this.f3397t;
            i = c0662c8.f3414b;
            int i12 = c0662c8.f3416d;
            int i13 = c0662c8.f3415c;
            if (i13 > 0) {
                max += i13;
            }
            m23850W2(this.f3392G);
            C0662c c0662c9 = this.f3397t;
            c0662c9.f3420h = max;
            c0662c9.f3416d += c0662c9.f3417e;
            m23842f2(c0698v, c0662c9, c0669a0, false);
            C0662c c0662c10 = this.f3397t;
            i2 = c0662c10.f3414b;
            int i14 = c0662c10.f3415c;
            if (i14 > 0) {
                m23853T2(i12, i);
                C0662c c0662c11 = this.f3397t;
                c0662c11.f3420h = i14;
                m23842f2(c0698v, c0662c11, c0669a0, false);
                i = this.f3397t.f3414b;
            }
        }
        if (m23638U() > 0) {
            if (this.f3401x ^ this.f3402y) {
                int m23828t22 = m23828t2(i, c0698v, c0669a0, true);
                i3 = i2 + m23828t22;
                i4 = i + m23828t22;
                m23828t2 = m23827u2(i3, c0698v, c0669a0, false);
            } else {
                int m23827u2 = m23827u2(i2, c0698v, c0669a0, true);
                i3 = i2 + m23827u2;
                i4 = i + m23827u2;
                m23828t2 = m23828t2(i4, c0698v, c0669a0, false);
            }
            i2 = i3 + m23828t2;
            i = i4 + m23828t2;
        }
        m23870C2(c0698v, c0669a0, i2, i);
        if (!c0669a0.m23573e()) {
            this.f3398u.m23149s();
        } else {
            this.f3392G.m23817e();
        }
        this.f3399v = this.f3402y;
    }

    /* renamed from: g2 */
    public int m23841g2() {
        View m23832p2 = m23832p2(0, m23638U(), true, false);
        if (m23832p2 == null) {
            return -1;
        }
        return m23605o0(m23832p2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: h1 */
    public void mo10689h1(RecyclerView.C0669a0 c0669a0) {
        super.mo10689h1(c0669a0);
        this.f3391D = null;
        this.f3388A = -1;
        this.f3389B = Integer.MIN_VALUE;
        this.f3392G.m23817e();
    }

    /* renamed from: i2 */
    public View m23839i2(boolean z, boolean z2) {
        int m23638U;
        int i;
        if (this.f3401x) {
            m23638U = 0;
            i = m23638U();
        } else {
            m23638U = m23638U() - 1;
            i = -1;
        }
        return m23832p2(m23638U, i, z, z2);
    }

    /* renamed from: j2 */
    public View m23838j2(boolean z, boolean z2) {
        int i;
        int m23638U;
        if (this.f3401x) {
            i = m23638U() - 1;
            m23638U = -1;
        } else {
            i = 0;
            m23638U = m23638U();
        }
        return m23832p2(i, m23638U, z, z2);
    }

    /* renamed from: k2 */
    public int m23837k2() {
        View m23832p2 = m23832p2(0, m23638U(), false, true);
        if (m23832p2 == null) {
            return -1;
        }
        return m23605o0(m23832p2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: l1 */
    public void mo10684l1(Parcelable parcelable) {
        if (parcelable instanceof C0663d) {
            C0663d c0663d = (C0663d) parcelable;
            this.f3391D = c0663d;
            if (this.f3388A != -1) {
                c0663d.m23809C();
            }
            m23669D1();
        }
    }

    /* renamed from: l2 */
    public int m23836l2() {
        View m23832p2 = m23832p2(m23638U() - 1, -1, true, false);
        if (m23832p2 == null) {
            return -1;
        }
        return m23605o0(m23832p2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: m1 */
    public Parcelable mo10682m1() {
        if (this.f3391D != null) {
            return new C0663d(this.f3391D);
        }
        C0663d c0663d = new C0663d();
        if (m23638U() > 0) {
            m23843e2();
            boolean z = this.f3399v ^ this.f3401x;
            c0663d.f3428c = z;
            if (z) {
                View m23826v2 = m23826v2();
                c0663d.f3427b = this.f3398u.mo23143i() - this.f3398u.mo23148d(m23826v2);
                c0663d.f3426a = m23605o0(m23826v2);
            } else {
                View m23825w2 = m23825w2();
                c0663d.f3426a = m23605o0(m23825w2);
                c0663d.f3427b = this.f3398u.mo23145g(m23825w2) - this.f3398u.mo23139m();
            }
        } else {
            c0663d.m23809C();
        }
        return c0663d;
    }

    /* renamed from: n2 */
    public int m23834n2() {
        View m23832p2 = m23832p2(m23638U() - 1, -1, false, true);
        if (m23832p2 == null) {
            return -1;
        }
        return m23605o0(m23832p2);
    }

    /* renamed from: o2 */
    View m23833o2(int i, int i2) {
        int i3;
        int i4;
        m23843e2();
        if ((i2 > i ? (char) 1 : i2 < i ? (char) 65535 : (char) 0) == 0) {
            return m23639T(i);
        }
        if (this.f3398u.mo23145g(m23639T(i)) < this.f3398u.mo23139m()) {
            i3 = 16644;
            i4 = 16388;
        } else {
            i3 = 4161;
            i4 = C6580o.C6582a.f26753a;
        }
        return (this.f3396s == 0 ? this.f3519e : this.f3520f).m23083a(i, i2, i3, i4);
    }

    /* renamed from: p2 */
    View m23832p2(int i, int i2, boolean z, boolean z2) {
        m23843e2();
        int i3 = 320;
        int i4 = z ? 24579 : 320;
        if (!z2) {
            i3 = 0;
        }
        return (this.f3396s == 0 ? this.f3519e : this.f3520f).m23083a(i, i2, i4, i3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: r */
    public void mo23393r(String str) {
        if (this.f3391D == null) {
            super.mo23393r(str);
        }
    }

    /* renamed from: s2 */
    View mo23829s2(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, boolean z, boolean z2) {
        int i;
        int i2;
        m23843e2();
        int m23638U = m23638U();
        int i3 = -1;
        if (z2) {
            i = m23638U() - 1;
            i2 = -1;
        } else {
            i3 = m23638U;
            i = 0;
            i2 = 1;
        }
        int m23576b = c0669a0.m23576b();
        int mo23139m = this.f3398u.mo23139m();
        int mo23143i = this.f3398u.mo23143i();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (i != i3) {
            View m23639T = m23639T(i);
            int m23605o0 = m23605o0(m23639T);
            int mo23145g = this.f3398u.mo23145g(m23639T);
            int mo23148d = this.f3398u.mo23148d(m23639T);
            if (m23605o0 >= 0 && m23605o0 < m23576b) {
                if (!((RecyclerView.C0691p) m23639T.getLayoutParams()).m23533D()) {
                    boolean z3 = mo23148d <= mo23139m && mo23145g < mo23139m;
                    boolean z4 = mo23145g >= mo23143i && mo23148d > mo23143i;
                    if (!z3 && !z4) {
                        return m23639T;
                    }
                    if (z) {
                        if (!z4) {
                            if (view != null) {
                            }
                            view = m23639T;
                        }
                        view2 = m23639T;
                    } else {
                        if (!z3) {
                            if (view != null) {
                            }
                            view = m23639T;
                        }
                        view2 = m23639T;
                    }
                } else if (view3 == null) {
                    view3 = m23639T;
                }
            }
            i += i2;
        }
        return view != null ? view : view2 != null ? view2 : view3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: v */
    public boolean mo5292v() {
        return this.f3396s == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: w */
    public boolean mo5270w() {
        return this.f3396s == 1;
    }

    @Deprecated
    /* renamed from: x2 */
    protected int m23824x2(RecyclerView.C0669a0 c0669a0) {
        if (c0669a0.m23574d()) {
            return this.f3398u.mo23138n();
        }
        return 0;
    }

    /* renamed from: y2 */
    public int m23823y2() {
        return this.f3396s;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: z */
    public void mo5186z(int i, int i2, RecyclerView.C0669a0 c0669a0, RecyclerView.LayoutManager.AbstractC0667c abstractC0667c) {
        if (this.f3396s != 0) {
            i = i2;
        }
        if (m23638U() == 0 || i == 0) {
            return;
        }
        m23843e2();
        m23854S2(i > 0 ? 1 : -1, Math.abs(i), true, c0669a0);
        mo23849Y1(c0669a0, this.f3397t, abstractC0667c);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: z0 */
    public boolean mo23384z0() {
        return true;
    }

    /* renamed from: z2 */
    public boolean m23822z2() {
        return m23613k0() == 1;
    }
}
