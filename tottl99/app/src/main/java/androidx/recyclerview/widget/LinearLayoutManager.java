package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.C0734h;
import androidx.recyclerview.widget.RecyclerView;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.umeng.analytics.pro.C6553o;
import java.util.List;

/* loaded from: classes.dex */
public class LinearLayoutManager extends RecyclerView.LayoutManager implements C0734h.AbstractC0739c, RecyclerView.AbstractC0686z.AbstractC0688b {

    /* renamed from: A */
    int f3387A;

    /* renamed from: B */
    int f3388B;

    /* renamed from: C */
    private boolean f3389C;

    /* renamed from: D */
    C0646d f3390D;

    /* renamed from: G */
    final C0643a f3391G;

    /* renamed from: H */
    private final C0644b f3392H;

    /* renamed from: I */
    private int f3393I;

    /* renamed from: J */
    private int[] f3394J;

    /* renamed from: s */
    int f3395s;

    /* renamed from: t */
    private C0645c f3396t;

    /* renamed from: u */
    AbstractC0747o f3397u;

    /* renamed from: v */
    private boolean f3398v;

    /* renamed from: w */
    private boolean f3399w;

    /* renamed from: x */
    boolean f3400x;

    /* renamed from: y */
    private boolean f3401y;

    /* renamed from: z */
    private boolean f3402z;

    /* renamed from: androidx.recyclerview.widget.LinearLayoutManager$a */
    /* loaded from: classes.dex */
    public static class C0643a {

        /* renamed from: a */
        AbstractC0747o f3403a;

        /* renamed from: b */
        int f3404b;

        /* renamed from: c */
        int f3405c;

        /* renamed from: d */
        boolean f3406d;

        /* renamed from: e */
        boolean f3407e;

        C0643a() {
            mo3732e();
        }

        /* renamed from: a */
        void mo3728a() {
            this.f3405c = this.f3406d ? this.f3403a.mo4537i() : this.f3403a.mo4541m();
        }

        /* renamed from: b */
        public void mo3729b(View view, int i) {
            this.f3405c = this.f3406d ? this.f3403a.mo4532d(view) + this.f3403a.mo4543o() : this.f3403a.mo4535g(view);
            this.f3404b = i;
        }

        /* renamed from: c */
        public void mo3730c(View view, int i) {
            int mo4543o = this.f3403a.mo4543o();
            if (mo4543o >= 0) {
                mo3729b(view, i);
                return;
            }
            this.f3404b = i;
            if (this.f3406d) {
                int mo4537i = (this.f3403a.mo4537i() - mo4543o) - this.f3403a.mo4532d(view);
                this.f3405c = this.f3403a.mo4537i() - mo4537i;
                if (mo4537i <= 0) {
                    return;
                }
                int mo4533e = this.f3405c - this.f3403a.mo4533e(view);
                int mo4541m = this.f3403a.mo4541m();
                int min = mo4533e - (mo4541m + Math.min(this.f3403a.mo4535g(view) - mo4541m, 0));
                if (min >= 0) {
                    return;
                }
                this.f3405c += Math.min(mo4537i, -min);
                return;
            }
            int mo4535g = this.f3403a.mo4535g(view);
            int mo4541m2 = mo4535g - this.f3403a.mo4541m();
            this.f3405c = mo4535g;
            if (mo4541m2 <= 0) {
                return;
            }
            int mo4537i2 = (this.f3403a.mo4537i() - Math.min(0, (this.f3403a.mo4537i() - mo4543o) - this.f3403a.mo4532d(view))) - (mo4535g + this.f3403a.mo4533e(view));
            if (mo4537i2 >= 0) {
                return;
            }
            this.f3405c -= Math.min(mo4541m2, -mo4537i2);
        }

        /* renamed from: d */
        boolean mo3731d(View view, RecyclerView.C0652a0 c0652a0) {
            RecyclerView.C0674p c0674p = (RecyclerView.C0674p) view.getLayoutParams();
            return !c0674p.mo4190D() && c0674p.mo4192l() >= 0 && c0674p.mo4192l() < c0652a0.mo4027b();
        }

        /* renamed from: e */
        void mo3732e() {
            this.f3404b = -1;
            this.f3405c = Integer.MIN_VALUE;
            this.f3406d = false;
            this.f3407e = false;
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.f3404b + ", mCoordinate=" + this.f3405c + ", mLayoutFromEnd=" + this.f3406d + ", mValid=" + this.f3407e + '}';
        }
    }

    /* renamed from: androidx.recyclerview.widget.LinearLayoutManager$b */
    /* loaded from: classes.dex */
    public static class C0644b {

        /* renamed from: a */
        public int f3408a;

        /* renamed from: b */
        public boolean f3409b;

        /* renamed from: c */
        public boolean f3410c;

        /* renamed from: d */
        public boolean f3411d;

        protected C0644b() {
        }

        /* renamed from: a */
        void mo3734a() {
            this.f3408a = 0;
            this.f3409b = false;
            this.f3410c = false;
            this.f3411d = false;
        }
    }

    /* renamed from: androidx.recyclerview.widget.LinearLayoutManager$c */
    /* loaded from: classes.dex */
    public static class C0645c {

        /* renamed from: b */
        int f3413b;

        /* renamed from: c */
        int f3414c;

        /* renamed from: d */
        int f3415d;

        /* renamed from: e */
        int f3416e;

        /* renamed from: f */
        int f3417f;

        /* renamed from: g */
        int f3418g;

        /* renamed from: k */
        int f3422k;

        /* renamed from: m */
        boolean f3424m;

        /* renamed from: a */
        boolean f3412a = true;

        /* renamed from: h */
        int f3419h = 0;

        /* renamed from: i */
        int f3420i = 0;

        /* renamed from: j */
        boolean f3421j = false;

        /* renamed from: l */
        List<RecyclerView.AbstractC0658d0> f3423l = null;

        C0645c() {
        }

        /* renamed from: e */
        private View m3494e() {
            int size = this.f3423l.size();
            for (int i = 0; i < size; i++) {
                View view = this.f3423l.get(i).itemView;
                RecyclerView.C0674p c0674p = (RecyclerView.C0674p) view.getLayoutParams();
                if (!c0674p.mo4190D() && this.f3415d == c0674p.mo4192l()) {
                    mo3736b(view);
                    return view;
                }
            }
            return null;
        }

        /* renamed from: a */
        public void mo3735a() {
            mo3736b(null);
        }

        /* renamed from: b */
        public void mo3736b(View view) {
            View mo3739f = mo3739f(view);
            this.f3415d = mo3739f == null ? -1 : ((RecyclerView.C0674p) mo3739f.getLayoutParams()).mo4192l();
        }

        /* renamed from: c */
        public boolean mo3737c(RecyclerView.C0652a0 c0652a0) {
            int i = this.f3415d;
            return i >= 0 && i < c0652a0.mo4027b();
        }

        /* renamed from: d */
        public View mo3738d(RecyclerView.C0681v c0681v) {
            if (this.f3423l != null) {
                return m3494e();
            }
            View mo4237o = c0681v.mo4237o(this.f3415d);
            this.f3415d += this.f3416e;
            return mo4237o;
        }

        /* renamed from: f */
        public View mo3739f(View view) {
            int mo4192l;
            int size = this.f3423l.size();
            View view2 = null;
            int i = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            for (int i2 = 0; i2 < size; i2++) {
                View view3 = this.f3423l.get(i2).itemView;
                RecyclerView.C0674p c0674p = (RecyclerView.C0674p) view3.getLayoutParams();
                if (view3 != view && !c0674p.mo4190D() && (mo4192l = (c0674p.mo4192l() - this.f3415d) * this.f3416e) >= 0 && mo4192l < i) {
                    view2 = view3;
                    if (mo4192l == 0) {
                        break;
                    }
                    i = mo4192l;
                }
            }
            return view2;
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    /* renamed from: androidx.recyclerview.widget.LinearLayoutManager$d */
    /* loaded from: classes.dex */
    public static class C0646d implements Parcelable {
        public static final Parcelable.Creator<C0646d> CREATOR = new C0647a();

        /* renamed from: a */
        int f3425a;

        /* renamed from: b */
        int f3426b;

        /* renamed from: c */
        boolean f3427c;

        /* renamed from: androidx.recyclerview.widget.LinearLayoutManager$d$a */
        /* loaded from: classes.dex */
        class C0647a implements Parcelable.Creator<C0646d> {
            C0647a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C0646d createFromParcel(Parcel parcel) {
                return new C0646d(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public C0646d[] newArray(int i) {
                return new C0646d[i];
            }
        }

        public C0646d() {
        }

        C0646d(Parcel parcel) {
            this.f3425a = parcel.readInt();
            this.f3426b = parcel.readInt();
            this.f3427c = parcel.readInt() != 1 ? false : true;
        }

        public C0646d(C0646d c0646d) {
            this.f3425a = c0646d.f3425a;
            this.f3426b = c0646d.f3426b;
            this.f3427c = c0646d.f3427c;
        }

        /* renamed from: C */
        void mo3740C() {
            this.f3425a = -1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        /* renamed from: l */
        boolean mo3742l() {
            return this.f3425a >= 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f3425a);
            parcel.writeInt(this.f3426b);
            parcel.writeInt(this.f3427c ? 1 : 0);
        }
    }

    public LinearLayoutManager(Context context) {
        this(context, 1, false);
    }

    public LinearLayoutManager(Context context, int i, boolean z) {
        this.f3395s = 1;
        this.f3399w = false;
        this.f3400x = false;
        this.f3401y = false;
        this.f3402z = true;
        this.f3387A = -1;
        this.f3388B = Integer.MIN_VALUE;
        this.f3390D = null;
        this.f3391G = new C0643a();
        this.f3392H = new C0644b();
        this.f3393I = 2;
        this.f3394J = new int[2];
        mo3696M2(i);
        mo3698N2(z);
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.f3395s = 1;
        this.f3399w = false;
        this.f3400x = false;
        this.f3401y = false;
        this.f3402z = true;
        this.f3387A = -1;
        this.f3388B = Integer.MIN_VALUE;
        this.f3390D = null;
        this.f3391G = new C0643a();
        this.f3392H = new C0644b();
        this.f3393I = 2;
        this.f3394J = new int[2];
        RecyclerView.LayoutManager.Properties m3640p0 = RecyclerView.LayoutManager.m3640p0(context, attributeSet, i, i2);
        mo3696M2(m3640p0.orientation);
        mo3698N2(m3640p0.reverseLayout);
        mo3652O2(m3640p0.stackFromEnd);
    }

    /* renamed from: C2 */
    private void m3407C2(RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0, int i, int i2) {
        if (!c0652a0.mo4032g() || mo3956U() == 0 || c0652a0.mo4030e() || !mo3656W1()) {
            return;
        }
        List<RecyclerView.AbstractC0658d0> mo4233k = c0681v.mo4233k();
        int size = mo4233k.size();
        int mo3994o0 = mo3994o0(mo3955T(0));
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            RecyclerView.AbstractC0658d0 abstractC0658d0 = mo4233k.get(i5);
            if (!abstractC0658d0.isRemoved()) {
                char c = 1;
                if ((abstractC0658d0.getLayoutPosition() < mo3994o0) != this.f3400x) {
                    c = 65535;
                }
                int mo4533e = this.f3397u.mo4533e(abstractC0658d0.itemView);
                if (c == 65535) {
                    i3 += mo4533e;
                } else {
                    i4 += mo4533e;
                }
            }
        }
        this.f3396t.f3423l = mo4233k;
        if (i3 > 0) {
            m3419V2(mo3994o0(m3431w2()), i);
            C0645c c0645c = this.f3396t;
            c0645c.f3419h = i3;
            c0645c.f3414c = 0;
            c0645c.mo3735a();
            mo3708f2(c0681v, this.f3396t, c0652a0, false);
        }
        if (i4 > 0) {
            m3417T2(mo3994o0(m3430v2()), i2);
            C0645c c0645c2 = this.f3396t;
            c0645c2.f3419h = i4;
            c0645c2.f3414c = 0;
            c0645c2.mo3735a();
            mo3708f2(c0681v, this.f3396t, c0652a0, false);
        }
        this.f3396t.f3423l = null;
    }

    /* renamed from: E2 */
    private void m3408E2(RecyclerView.C0681v c0681v, C0645c c0645c) {
        if (!c0645c.f3412a || c0645c.f3424m) {
            return;
        }
        int i = c0645c.f3418g;
        int i2 = c0645c.f3420i;
        if (c0645c.f3417f == -1) {
            m3410G2(c0681v, i, i2);
        } else {
            m3411H2(c0681v, i, i2);
        }
    }

    /* renamed from: F2 */
    private void m3409F2(RecyclerView.C0681v c0681v, int i, int i2) {
        if (i == i2) {
            return;
        }
        if (i2 <= i) {
            while (i > i2) {
                mo4015x1(i, c0681v);
                i--;
            }
            return;
        }
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            mo4015x1(i3, c0681v);
        }
    }

    /* renamed from: G2 */
    private void m3410G2(RecyclerView.C0681v c0681v, int i, int i2) {
        int mo3956U = mo3956U();
        if (i < 0) {
            return;
        }
        int mo4536h = (this.f3397u.mo4536h() - i) + i2;
        if (this.f3400x) {
            for (int i3 = 0; i3 < mo3956U; i3++) {
                View mo3955T = mo3955T(i3);
                if (this.f3397u.mo4535g(mo3955T) < mo4536h || this.f3397u.mo4545q(mo3955T) < mo4536h) {
                    m3409F2(c0681v, 0, i3);
                    return;
                }
            }
            return;
        }
        int i4 = mo3956U - 1;
        for (int i5 = i4; i5 >= 0; i5--) {
            View mo3955T2 = mo3955T(i5);
            if (this.f3397u.mo4535g(mo3955T2) < mo4536h || this.f3397u.mo4545q(mo3955T2) < mo4536h) {
                m3409F2(c0681v, i4, i5);
                return;
            }
        }
    }

    /* renamed from: H2 */
    private void m3411H2(RecyclerView.C0681v c0681v, int i, int i2) {
        if (i < 0) {
            return;
        }
        int i3 = i - i2;
        int mo3956U = mo3956U();
        if (!this.f3400x) {
            for (int i4 = 0; i4 < mo3956U; i4++) {
                View mo3955T = mo3955T(i4);
                if (this.f3397u.mo4532d(mo3955T) > i3 || this.f3397u.mo4544p(mo3955T) > i3) {
                    m3409F2(c0681v, 0, i4);
                    return;
                }
            }
            return;
        }
        int i5 = mo3956U - 1;
        for (int i6 = i5; i6 >= 0; i6--) {
            View mo3955T2 = mo3955T(i6);
            if (this.f3397u.mo4532d(mo3955T2) > i3 || this.f3397u.mo4544p(mo3955T2) > i3) {
                m3409F2(c0681v, i5, i6);
                return;
            }
        }
    }

    /* renamed from: J2 */
    private void m3412J2() {
        this.f3400x = (this.f3395s == 1 || !mo3727z2()) ? this.f3399w : !this.f3399w;
    }

    /* renamed from: P2 */
    private boolean m3413P2(RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0, C0643a c0643a) {
        View mo3673s2;
        boolean z = false;
        if (mo3956U() == 0) {
            return false;
        }
        View mo3973g0 = mo3973g0();
        if (mo3973g0 != null && c0643a.mo3731d(mo3973g0, c0652a0)) {
            c0643a.mo3730c(mo3973g0, mo3994o0(mo3973g0));
            return true;
        }
        boolean z2 = this.f3398v;
        boolean z3 = this.f3401y;
        if (z2 != z3 || (mo3673s2 = mo3673s2(c0681v, c0652a0, c0643a.f3406d, z3)) == null) {
            return false;
        }
        c0643a.mo3729b(mo3673s2, mo3994o0(mo3673s2));
        if (!c0652a0.mo4030e() && mo3656W1()) {
            int mo4535g = this.f3397u.mo4535g(mo3673s2);
            int mo4532d = this.f3397u.mo4532d(mo3673s2);
            int mo4541m = this.f3397u.mo4541m();
            int mo4537i = this.f3397u.mo4537i();
            boolean z4 = mo4532d <= mo4541m && mo4535g < mo4541m;
            if (mo4535g >= mo4537i && mo4532d > mo4537i) {
                z = true;
            }
            if (z4 || z) {
                if (c0643a.f3406d) {
                    mo4541m = mo4537i;
                }
                c0643a.f3405c = mo4541m;
            }
        }
        return true;
    }

    /* renamed from: Q2 */
    private boolean m3414Q2(RecyclerView.C0652a0 c0652a0, C0643a c0643a) {
        int i;
        boolean z = false;
        if (!c0652a0.mo4030e() && (i = this.f3387A) != -1) {
            if (i >= 0 && i < c0652a0.mo4027b()) {
                c0643a.f3404b = this.f3387A;
                C0646d c0646d = this.f3390D;
                if (c0646d != null && c0646d.mo3742l()) {
                    boolean z2 = this.f3390D.f3427c;
                    c0643a.f3406d = z2;
                    c0643a.f3405c = z2 ? this.f3397u.mo4537i() - this.f3390D.f3426b : this.f3397u.mo4541m() + this.f3390D.f3426b;
                    return true;
                } else if (this.f3388B != Integer.MIN_VALUE) {
                    boolean z3 = this.f3400x;
                    c0643a.f3406d = z3;
                    c0643a.f3405c = z3 ? this.f3397u.mo4537i() - this.f3388B : this.f3397u.mo4541m() + this.f3388B;
                    return true;
                } else {
                    View mo3697N = mo3697N(this.f3387A);
                    if (mo3697N == null) {
                        if (mo3956U() > 0) {
                            if ((this.f3387A < mo3994o0(mo3955T(0))) == this.f3400x) {
                                z = true;
                            }
                            c0643a.f3406d = z;
                        }
                        c0643a.mo3728a();
                    } else if (this.f3397u.mo4533e(mo3697N) > this.f3397u.mo4542n()) {
                        c0643a.mo3728a();
                        return true;
                    } else if (this.f3397u.mo4535g(mo3697N) - this.f3397u.mo4541m() < 0) {
                        c0643a.f3405c = this.f3397u.mo4541m();
                        c0643a.f3406d = false;
                        return true;
                    } else if (this.f3397u.mo4537i() - this.f3397u.mo4532d(mo3697N) < 0) {
                        c0643a.f3405c = this.f3397u.mo4537i();
                        c0643a.f3406d = true;
                        return true;
                    } else {
                        c0643a.f3405c = c0643a.f3406d ? this.f3397u.mo4532d(mo3697N) + this.f3397u.mo4543o() : this.f3397u.mo4535g(mo3697N);
                    }
                    return true;
                }
            }
            this.f3387A = -1;
            this.f3388B = Integer.MIN_VALUE;
        }
        return false;
    }

    /* renamed from: R2 */
    private void m3415R2(RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0, C0643a c0643a) {
        if (!m3414Q2(c0652a0, c0643a) && !m3413P2(c0681v, c0652a0, c0643a)) {
            c0643a.mo3728a();
            c0643a.f3404b = this.f3401y ? c0652a0.mo4027b() - 1 : 0;
        }
    }

    /* renamed from: S2 */
    private void m3416S2(int i, int i2, boolean z, RecyclerView.C0652a0 c0652a0) {
        int mo4541m;
        this.f3396t.f3424m = mo3693I2();
        this.f3396t.f3417f = i;
        int[] iArr = this.f3394J;
        boolean z2 = false;
        iArr[0] = 0;
        int i3 = 1;
        iArr[1] = 0;
        mo3703X1(c0652a0, iArr);
        int max = Math.max(0, this.f3394J[0]);
        int max2 = Math.max(0, this.f3394J[1]);
        if (i == 1) {
            z2 = true;
        }
        C0645c c0645c = this.f3396t;
        int i4 = z2 ? max2 : max;
        c0645c.f3419h = i4;
        if (!z2) {
            max = max2;
        }
        c0645c.f3420i = max;
        if (z2) {
            c0645c.f3419h = i4 + this.f3397u.mo4538j();
            View m3430v2 = m3430v2();
            C0645c c0645c2 = this.f3396t;
            if (this.f3400x) {
                i3 = -1;
            }
            c0645c2.f3416e = i3;
            int mo3994o0 = mo3994o0(m3430v2);
            C0645c c0645c3 = this.f3396t;
            c0645c2.f3415d = mo3994o0 + c0645c3.f3416e;
            c0645c3.f3413b = this.f3397u.mo4532d(m3430v2);
            mo4541m = this.f3397u.mo4532d(m3430v2) - this.f3397u.mo4537i();
        } else {
            View m3431w2 = m3431w2();
            this.f3396t.f3419h += this.f3397u.mo4541m();
            C0645c c0645c4 = this.f3396t;
            if (!this.f3400x) {
                i3 = -1;
            }
            c0645c4.f3416e = i3;
            int mo3994o02 = mo3994o0(m3431w2);
            C0645c c0645c5 = this.f3396t;
            c0645c4.f3415d = mo3994o02 + c0645c5.f3416e;
            c0645c5.f3413b = this.f3397u.mo4535g(m3431w2);
            mo4541m = (-this.f3397u.mo4535g(m3431w2)) + this.f3397u.mo4541m();
        }
        C0645c c0645c6 = this.f3396t;
        c0645c6.f3414c = i2;
        if (z) {
            c0645c6.f3414c = i2 - mo4541m;
        }
        c0645c6.f3418g = mo4541m;
    }

    /* renamed from: T2 */
    private void m3417T2(int i, int i2) {
        this.f3396t.f3414c = this.f3397u.mo4537i() - i2;
        C0645c c0645c = this.f3396t;
        c0645c.f3416e = this.f3400x ? -1 : 1;
        c0645c.f3415d = i;
        c0645c.f3417f = 1;
        c0645c.f3413b = i2;
        c0645c.f3418g = Integer.MIN_VALUE;
    }

    /* renamed from: U2 */
    private void m3418U2(C0643a c0643a) {
        m3417T2(c0643a.f3404b, c0643a.f3405c);
    }

    /* renamed from: V2 */
    private void m3419V2(int i, int i2) {
        this.f3396t.f3414c = i2 - this.f3397u.mo4541m();
        C0645c c0645c = this.f3396t;
        c0645c.f3415d = i;
        c0645c.f3416e = this.f3400x ? 1 : -1;
        c0645c.f3417f = -1;
        c0645c.f3413b = i2;
        c0645c.f3418g = Integer.MIN_VALUE;
    }

    /* renamed from: W2 */
    private void m3420W2(C0643a c0643a) {
        m3419V2(c0643a.f3404b, c0643a.f3405c);
    }

    /* renamed from: Z1 */
    private int m3421Z1(RecyclerView.C0652a0 c0652a0) {
        if (mo3956U() == 0) {
            return 0;
        }
        mo3707e2();
        return C0754r.m4388a(c0652a0, this.f3397u, mo3712j2(!this.f3402z, true), mo3711i2(!this.f3402z, true), this, this.f3402z);
    }

    /* renamed from: a2 */
    private int m3422a2(RecyclerView.C0652a0 c0652a0) {
        if (mo3956U() == 0) {
            return 0;
        }
        mo3707e2();
        return C0754r.m4389b(c0652a0, this.f3397u, mo3712j2(!this.f3402z, true), mo3711i2(!this.f3402z, true), this, this.f3402z, this.f3400x);
    }

    /* renamed from: b2 */
    private int m3423b2(RecyclerView.C0652a0 c0652a0) {
        if (mo3956U() == 0) {
            return 0;
        }
        mo3707e2();
        return C0754r.m4390c(c0652a0, this.f3397u, mo3712j2(!this.f3402z, true), mo3711i2(!this.f3402z, true), this, this.f3402z);
    }

    /* renamed from: h2 */
    private View m3424h2() {
        return mo3718o2(0, mo3956U());
    }

    /* renamed from: m2 */
    private View m3425m2() {
        return mo3718o2(mo3956U() - 1, -1);
    }

    /* renamed from: q2 */
    private View m3426q2() {
        return this.f3400x ? m3424h2() : m3425m2();
    }

    /* renamed from: r2 */
    private View m3427r2() {
        return this.f3400x ? m3425m2() : m3424h2();
    }

    /* renamed from: t2 */
    private int m3428t2(int i, RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0, boolean z) {
        int mo4537i;
        int mo4537i2 = this.f3397u.mo4537i() - i;
        if (mo4537i2 > 0) {
            int i2 = -mo3694K2(-mo4537i2, c0681v, c0652a0);
            int i3 = i + i2;
            if (!z || (mo4537i = this.f3397u.mo4537i() - i3) <= 0) {
                return i2;
            }
            this.f3397u.mo4546r(mo4537i);
            return mo4537i + i2;
        }
        return 0;
    }

    /* renamed from: u2 */
    private int m3429u2(int i, RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0, boolean z) {
        int mo4541m;
        int mo4541m2 = i - this.f3397u.mo4541m();
        if (mo4541m2 > 0) {
            int i2 = -mo3694K2(mo4541m2, c0681v, c0652a0);
            int i3 = i + i2;
            if (!z || (mo4541m = i3 - this.f3397u.mo4541m()) <= 0) {
                return i2;
            }
            this.f3397u.mo4546r(-mo4541m);
            return i2 - mo4541m;
        }
        return 0;
    }

    /* renamed from: v2 */
    private View m3430v2() {
        return mo3955T(this.f3400x ? 0 : mo3956U() - 1);
    }

    /* renamed from: w2 */
    private View m3431w2() {
        return mo3955T(this.f3400x ? mo3956U() - 1 : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: A */
    public void mo3688A(int i, RecyclerView.LayoutManager.AbstractC0650c abstractC0650c) {
        boolean z;
        int i2;
        C0646d c0646d = this.f3390D;
        int i3 = -1;
        if (c0646d == null || !c0646d.mo3742l()) {
            m3412J2();
            z = this.f3400x;
            i2 = this.f3387A;
            if (i2 == -1) {
                i2 = z ? i - 1 : 0;
            }
        } else {
            C0646d c0646d2 = this.f3390D;
            z = c0646d2.f3427c;
            i2 = c0646d2.f3425a;
        }
        if (!z) {
            i3 = 1;
        }
        for (int i4 = 0; i4 < this.f3393I && i2 >= 0 && i2 < i; i4++) {
            abstractC0650c.mo4024a(i2, 0);
            i2 += i3;
        }
    }

    /* renamed from: A2 */
    public boolean mo3689A2() {
        return this.f3402z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: B */
    public int mo3690B(RecyclerView.C0652a0 c0652a0) {
        return m3421Z1(c0652a0);
    }

    /* renamed from: B2 */
    void mo3642B2(RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0, C0645c c0645c, C0644b c0644b) {
        int i;
        int i2;
        int i3;
        int i4;
        int mo4534f;
        View mo3738d = c0645c.mo3738d(c0681v);
        if (mo3738d == null) {
            c0644b.f3409b = true;
            return;
        }
        RecyclerView.C0674p c0674p = (RecyclerView.C0674p) mo3738d.getLayoutParams();
        if (c0645c.f3423l == null) {
            if (this.f3400x == (c0645c.f3417f == -1)) {
                mo3993o(mo3738d);
            } else {
                mo3996p(mo3738d, 0);
            }
        } else {
            if (this.f3400x == (c0645c.f3417f == -1)) {
                mo3988m(mo3738d);
            } else {
                mo3990n(mo3738d, 0);
            }
        }
        mo3934J0(mo3738d, 0, 0);
        c0644b.f3408a = this.f3397u.mo4533e(mo3738d);
        if (this.f3395s == 1) {
            if (mo3727z2()) {
                mo4534f = mo4010v0() - getPaddingRight();
                i4 = mo4534f - this.f3397u.mo4534f(mo3738d);
            } else {
                i4 = getPaddingLeft();
                mo4534f = this.f3397u.mo4534f(mo3738d) + i4;
            }
            int i5 = c0645c.f3417f;
            int i6 = c0645c.f3413b;
            if (i5 == -1) {
                i3 = i6;
                i2 = mo4534f;
                i = i6 - c0644b.f3408a;
            } else {
                i = i6;
                i2 = mo4534f;
                i3 = c0644b.f3408a + i6;
            }
        } else {
            int paddingTop = getPaddingTop();
            int mo4534f2 = this.f3397u.mo4534f(mo3738d) + paddingTop;
            int i7 = c0645c.f3417f;
            int i8 = c0645c.f3413b;
            if (i7 == -1) {
                i2 = i8;
                i = paddingTop;
                i3 = mo4534f2;
                i4 = i8 - c0644b.f3408a;
            } else {
                i = paddingTop;
                i2 = c0644b.f3408a + i8;
                i3 = mo4534f2;
                i4 = i8;
            }
        }
        mo3933I0(mo3738d, i4, i, i2, i3);
        if (c0674p.mo4190D() || c0674p.mo4189C()) {
            c0644b.f3410c = true;
        }
        c0644b.f3411d = mo3738d.hasFocusable();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: C */
    public int mo3643C(RecyclerView.C0652a0 c0652a0) {
        return m3422a2(c0652a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: D */
    public int mo3644D(RecyclerView.C0652a0 c0652a0) {
        return m3423b2(c0652a0);
    }

    /* renamed from: D2 */
    public void mo3645D2(RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0, C0643a c0643a, int i) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: E */
    public int mo3691E(RecyclerView.C0652a0 c0652a0) {
        return m3421Z1(c0652a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: F */
    public int mo3646F(RecyclerView.C0652a0 c0652a0) {
        return m3422a2(c0652a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: G */
    public int mo3647G(RecyclerView.C0652a0 c0652a0) {
        return m3423b2(c0652a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: G1 */
    public int mo3648G1(int i, RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0) {
        if (this.f3395s == 1) {
            return 0;
        }
        return mo3694K2(i, c0681v, c0652a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: H1 */
    public void mo3692H1(int i) {
        this.f3387A = i;
        this.f3388B = Integer.MIN_VALUE;
        C0646d c0646d = this.f3390D;
        if (c0646d != null) {
            c0646d.mo3740C();
        }
        mo3926D1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: I1 */
    public int mo3649I1(int i, RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0) {
        if (this.f3395s == 0) {
            return 0;
        }
        return mo3694K2(i, c0681v, c0652a0);
    }

    /* renamed from: I2 */
    boolean mo3693I2() {
        return this.f3397u.mo4539k() == 0 && this.f3397u.mo4536h() == 0;
    }

    /* renamed from: K2 */
    int mo3694K2(int i, RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0) {
        if (mo3956U() == 0 || i == 0) {
            return 0;
        }
        mo3707e2();
        this.f3396t.f3412a = true;
        int i2 = i > 0 ? 1 : -1;
        int abs = Math.abs(i);
        m3416S2(i2, abs, true, c0652a0);
        C0645c c0645c = this.f3396t;
        int mo3708f2 = c0645c.f3418g + mo3708f2(c0681v, c0645c, c0652a0, false);
        if (mo3708f2 < 0) {
            return 0;
        }
        if (abs > mo3708f2) {
            i = i2 * mo3708f2;
        }
        this.f3397u.mo4546r(-i);
        this.f3396t.f3422k = i;
        return i;
    }

    /* renamed from: L2 */
    public void mo3695L2(int i, int i2) {
        this.f3387A = i;
        this.f3388B = i2;
        C0646d c0646d = this.f3390D;
        if (c0646d != null) {
            c0646d.mo3740C();
        }
        mo3926D1();
    }

    /* renamed from: M2 */
    public void mo3696M2(int i) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException("invalid orientation:" + i);
        }
        mo3720r(null);
        if (i == this.f3395s && this.f3397u != null) {
            return;
        }
        AbstractC0747o m4312b = AbstractC0747o.m4312b(this, i);
        this.f3397u = m4312b;
        this.f3391G.f3403a = m4312b;
        this.f3395s = i;
        mo3926D1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: N */
    public View mo3697N(int i) {
        int mo3956U = mo3956U();
        if (mo3956U == 0) {
            return null;
        }
        int mo3994o0 = i - mo3994o0(mo3955T(0));
        if (mo3994o0 >= 0 && mo3994o0 < mo3956U) {
            View mo3955T = mo3955T(mo3994o0);
            if (mo3994o0(mo3955T) == i) {
                return mo3955T;
            }
        }
        return super.mo3697N(i);
    }

    /* renamed from: N2 */
    public void mo3698N2(boolean z) {
        mo3720r(null);
        if (z == this.f3399w) {
            return;
        }
        this.f3399w = z;
        mo3926D1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: O */
    public RecyclerView.C0674p mo3651O() {
        return new RecyclerView.C0674p(-2, -2);
    }

    /* renamed from: O2 */
    public void mo3652O2(boolean z) {
        mo3720r(null);
        if (this.f3401y == z) {
            return;
        }
        this.f3401y = z;
        mo3926D1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: R0 */
    public void mo3699R0(RecyclerView recyclerView, RecyclerView.C0681v c0681v) {
        super.mo3699R0(recyclerView, c0681v);
        if (this.f3389C) {
            mo4009u1(c0681v);
            c0681v.mo4225c();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: R1 */
    boolean mo3700R1() {
        return (mo3981i0() == 1073741824 || mo4012w0() == 1073741824 || !mo4014x0()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: S0 */
    public View mo3655S0(View view, int i, RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0) {
        int mo3705c2;
        m3412J2();
        if (mo3956U() == 0 || (mo3705c2 = mo3705c2(i)) == Integer.MIN_VALUE) {
            return null;
        }
        mo3707e2();
        m3416S2(mo3705c2, (int) (this.f3397u.mo4542n() * 0.33333334f), false, c0652a0);
        C0645c c0645c = this.f3396t;
        c0645c.f3418g = Integer.MIN_VALUE;
        c0645c.f3412a = false;
        mo3708f2(c0681v, c0645c, c0652a0, true);
        View m3427r2 = mo3705c2 == -1 ? m3427r2() : m3426q2();
        View m3431w2 = mo3705c2 == -1 ? m3431w2() : m3430v2();
        if (!m3431w2.hasFocusable()) {
            return m3427r2;
        }
        if (m3427r2 != null) {
            return m3431w2;
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: T0 */
    public void mo3701T0(AccessibilityEvent accessibilityEvent) {
        super.mo3701T0(accessibilityEvent);
        if (mo3956U() > 0) {
            accessibilityEvent.setFromIndex(mo3713k2());
            accessibilityEvent.setToIndex(mo3717n2());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: T1 */
    public void mo3702T1(RecyclerView recyclerView, RecyclerView.C0652a0 c0652a0, int i) {
        C0743l c0743l = new C0743l(recyclerView.getContext());
        c0743l.mo4271p(i);
        mo3958U1(c0743l);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: W1 */
    public boolean mo3656W1() {
        return this.f3390D == null && this.f3398v == this.f3401y;
    }

    /* renamed from: X1 */
    public void mo3703X1(RecyclerView.C0652a0 c0652a0, int[] iArr) {
        int i;
        int mo3723x2 = mo3723x2(c0652a0);
        if (this.f3396t.f3417f == -1) {
            i = 0;
        } else {
            i = mo3723x2;
            mo3723x2 = 0;
        }
        iArr[0] = mo3723x2;
        iArr[1] = i;
    }

    /* renamed from: Y1 */
    void mo3659Y1(RecyclerView.C0652a0 c0652a0, C0645c c0645c, RecyclerView.LayoutManager.AbstractC0650c abstractC0650c) {
        int i = c0645c.f3415d;
        if (i < 0 || i >= c0652a0.mo4027b()) {
            return;
        }
        abstractC0650c.mo4024a(i, Math.max(0, c0645c.f3418g));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0686z.AbstractC0688b
    /* renamed from: a */
    public PointF mo3704a(int i) {
        if (mo3956U() == 0) {
            return null;
        }
        boolean z = false;
        int i2 = 1;
        if (i < mo3994o0(mo3955T(0))) {
            z = true;
        }
        if (z != this.f3400x) {
            i2 = -1;
        }
        return this.f3395s == 0 ? new PointF(i2, 0.0f) : new PointF(0.0f, i2);
    }

    /* renamed from: c2 */
    public int mo3705c2(int i) {
        return i != 1 ? i != 2 ? i != 17 ? i != 33 ? i != 66 ? (i == 130 && this.f3395s == 1) ? 1 : Integer.MIN_VALUE : this.f3395s == 0 ? 1 : Integer.MIN_VALUE : this.f3395s == 1 ? -1 : Integer.MIN_VALUE : this.f3395s == 0 ? -1 : Integer.MIN_VALUE : (this.f3395s != 1 && mo3727z2()) ? -1 : 1 : (this.f3395s != 1 && mo3727z2()) ? 1 : -1;
    }

    /* renamed from: d2 */
    C0645c mo3706d2() {
        return new C0645c();
    }

    /* renamed from: e2 */
    public void mo3707e2() {
        if (this.f3396t == null) {
            this.f3396t = mo3706d2();
        }
    }

    /* renamed from: f2 */
    int mo3708f2(RecyclerView.C0681v c0681v, C0645c c0645c, RecyclerView.C0652a0 c0652a0, boolean z) {
        int i = c0645c.f3414c;
        int i2 = c0645c.f3418g;
        if (i2 != Integer.MIN_VALUE) {
            if (i < 0) {
                c0645c.f3418g = i2 + i;
            }
            m3408E2(c0681v, c0645c);
        }
        int i3 = c0645c.f3414c + c0645c.f3419h;
        C0644b c0644b = this.f3392H;
        while (true) {
            if ((!c0645c.f3424m && i3 <= 0) || !c0645c.mo3737c(c0652a0)) {
                break;
            }
            c0644b.mo3734a();
            mo3642B2(c0681v, c0652a0, c0645c, c0644b);
            if (!c0644b.f3409b) {
                c0645c.f3413b += c0644b.f3408a * c0645c.f3417f;
                if (!c0644b.f3410c || c0645c.f3423l != null || !c0652a0.mo4030e()) {
                    int i4 = c0645c.f3414c;
                    int i5 = c0644b.f3408a;
                    c0645c.f3414c = i4 - i5;
                    i3 -= i5;
                }
                int i6 = c0645c.f3418g;
                if (i6 != Integer.MIN_VALUE) {
                    int i7 = i6 + c0644b.f3408a;
                    c0645c.f3418g = i7;
                    int i8 = c0645c.f3414c;
                    if (i8 < 0) {
                        c0645c.f3418g = i7 + i8;
                    }
                    m3408E2(c0681v, c0645c);
                }
                if (z && c0644b.f3411d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i - c0645c.f3414c;
    }

    @Override // androidx.recyclerview.widget.C0734h.AbstractC0739c
    /* renamed from: g */
    public void mo3709g(View view, View view2, int i, int i2) {
        int mo4535g;
        mo3720r("Cannot drop a view during a scroll or layout calculation");
        mo3707e2();
        m3412J2();
        int mo3994o0 = mo3994o0(view);
        int mo3994o02 = mo3994o0(view2);
        char c = mo3994o0 < mo3994o02 ? (char) 1 : (char) 65535;
        if (this.f3400x) {
            if (c == 1) {
                mo3695L2(mo3994o02, this.f3397u.mo4537i() - (this.f3397u.mo4535g(view2) + this.f3397u.mo4533e(view)));
                return;
            }
            mo4535g = this.f3397u.mo4537i() - this.f3397u.mo4532d(view2);
        } else if (c != 65535) {
            mo3695L2(mo3994o02, this.f3397u.mo4532d(view2) - this.f3397u.mo4533e(view));
            return;
        } else {
            mo4535g = this.f3397u.mo4535g(view2);
        }
        mo3695L2(mo3994o02, mo4535g);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: g1 */
    public void mo3665g1(RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0) {
        int i;
        int i2;
        int i3;
        int i4;
        int m3428t2;
        int i5;
        View mo3697N;
        int mo4535g;
        int i6;
        int i7 = -1;
        if (!(this.f3390D == null && this.f3387A == -1) && c0652a0.mo4027b() == 0) {
            mo4009u1(c0681v);
            return;
        }
        C0646d c0646d = this.f3390D;
        if (c0646d != null && c0646d.mo3742l()) {
            this.f3387A = this.f3390D.f3425a;
        }
        mo3707e2();
        this.f3396t.f3412a = false;
        m3412J2();
        View mo3973g0 = mo3973g0();
        C0643a c0643a = this.f3391G;
        if (!c0643a.f3407e || this.f3387A != -1 || this.f3390D != null) {
            c0643a.mo3732e();
            C0643a c0643a2 = this.f3391G;
            c0643a2.f3406d = this.f3400x ^ this.f3401y;
            m3415R2(c0681v, c0652a0, c0643a2);
            this.f3391G.f3407e = true;
        } else if (mo3973g0 != null && (this.f3397u.mo4535g(mo3973g0) >= this.f3397u.mo4537i() || this.f3397u.mo4532d(mo3973g0) <= this.f3397u.mo4541m())) {
            this.f3391G.mo3730c(mo3973g0, mo3994o0(mo3973g0));
        }
        C0645c c0645c = this.f3396t;
        c0645c.f3417f = c0645c.f3422k >= 0 ? 1 : -1;
        int[] iArr = this.f3394J;
        iArr[0] = 0;
        iArr[1] = 0;
        mo3703X1(c0652a0, iArr);
        int max = Math.max(0, this.f3394J[0]) + this.f3397u.mo4541m();
        int max2 = Math.max(0, this.f3394J[1]) + this.f3397u.mo4538j();
        if (c0652a0.mo4030e() && (i5 = this.f3387A) != -1 && this.f3388B != Integer.MIN_VALUE && (mo3697N = mo3697N(i5)) != null) {
            if (this.f3400x) {
                i6 = this.f3397u.mo4537i() - this.f3397u.mo4532d(mo3697N);
                mo4535g = this.f3388B;
            } else {
                mo4535g = this.f3397u.mo4535g(mo3697N) - this.f3397u.mo4541m();
                i6 = this.f3388B;
            }
            int i8 = i6 - mo4535g;
            if (i8 > 0) {
                max += i8;
            } else {
                max2 -= i8;
            }
        }
        C0643a c0643a3 = this.f3391G;
        if (!c0643a3.f3406d ? !this.f3400x : this.f3400x) {
            i7 = 1;
        }
        mo3645D2(c0681v, c0652a0, c0643a3, i7);
        mo3930H(c0681v);
        this.f3396t.f3424m = mo3693I2();
        this.f3396t.f3421j = c0652a0.mo4030e();
        this.f3396t.f3420i = 0;
        C0643a c0643a4 = this.f3391G;
        if (c0643a4.f3406d) {
            m3420W2(c0643a4);
            C0645c c0645c2 = this.f3396t;
            c0645c2.f3419h = max;
            mo3708f2(c0681v, c0645c2, c0652a0, false);
            C0645c c0645c3 = this.f3396t;
            i2 = c0645c3.f3413b;
            int i9 = c0645c3.f3415d;
            int i10 = c0645c3.f3414c;
            if (i10 > 0) {
                max2 += i10;
            }
            m3418U2(this.f3391G);
            C0645c c0645c4 = this.f3396t;
            c0645c4.f3419h = max2;
            c0645c4.f3415d += c0645c4.f3416e;
            mo3708f2(c0681v, c0645c4, c0652a0, false);
            C0645c c0645c5 = this.f3396t;
            i = c0645c5.f3413b;
            int i11 = c0645c5.f3414c;
            if (i11 > 0) {
                m3419V2(i9, i2);
                C0645c c0645c6 = this.f3396t;
                c0645c6.f3419h = i11;
                mo3708f2(c0681v, c0645c6, c0652a0, false);
                i2 = this.f3396t.f3413b;
            }
        } else {
            m3418U2(c0643a4);
            C0645c c0645c7 = this.f3396t;
            c0645c7.f3419h = max2;
            mo3708f2(c0681v, c0645c7, c0652a0, false);
            C0645c c0645c8 = this.f3396t;
            i = c0645c8.f3413b;
            int i12 = c0645c8.f3415d;
            int i13 = c0645c8.f3414c;
            if (i13 > 0) {
                max += i13;
            }
            m3420W2(this.f3391G);
            C0645c c0645c9 = this.f3396t;
            c0645c9.f3419h = max;
            c0645c9.f3415d += c0645c9.f3416e;
            mo3708f2(c0681v, c0645c9, c0652a0, false);
            C0645c c0645c10 = this.f3396t;
            i2 = c0645c10.f3413b;
            int i14 = c0645c10.f3414c;
            if (i14 > 0) {
                m3417T2(i12, i);
                C0645c c0645c11 = this.f3396t;
                c0645c11.f3419h = i14;
                mo3708f2(c0681v, c0645c11, c0652a0, false);
                i = this.f3396t.f3413b;
            }
        }
        if (mo3956U() > 0) {
            if (this.f3400x ^ this.f3401y) {
                int m3428t22 = m3428t2(i, c0681v, c0652a0, true);
                i3 = i2 + m3428t22;
                i4 = i + m3428t22;
                m3428t2 = m3429u2(i3, c0681v, c0652a0, false);
            } else {
                int m3429u2 = m3429u2(i2, c0681v, c0652a0, true);
                i3 = i2 + m3429u2;
                i4 = i + m3429u2;
                m3428t2 = m3428t2(i4, c0681v, c0652a0, false);
            }
            i2 = i3 + m3428t2;
            i = i4 + m3428t2;
        }
        m3407C2(c0681v, c0652a0, i2, i);
        if (!c0652a0.mo4030e()) {
            this.f3397u.mo4547s();
        } else {
            this.f3391G.mo3732e();
        }
        this.f3398v = this.f3401y;
    }

    /* renamed from: g2 */
    public int mo3710g2() {
        View mo3719p2 = mo3719p2(0, mo3956U(), true, false);
        if (mo3719p2 == null) {
            return -1;
        }
        return mo3994o0(mo3719p2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: h1 */
    public void mo3667h1(RecyclerView.C0652a0 c0652a0) {
        super.mo3667h1(c0652a0);
        this.f3390D = null;
        this.f3387A = -1;
        this.f3388B = Integer.MIN_VALUE;
        this.f3391G.mo3732e();
    }

    /* renamed from: i2 */
    public View mo3711i2(boolean z, boolean z2) {
        int mo3956U;
        int i;
        if (this.f3400x) {
            mo3956U = 0;
            i = mo3956U();
        } else {
            mo3956U = mo3956U() - 1;
            i = -1;
        }
        return mo3719p2(mo3956U, i, z, z2);
    }

    /* renamed from: j2 */
    public View mo3712j2(boolean z, boolean z2) {
        int i;
        int mo3956U;
        if (this.f3400x) {
            i = mo3956U() - 1;
            mo3956U = -1;
        } else {
            i = 0;
            mo3956U = mo3956U();
        }
        return mo3719p2(i, mo3956U, z, z2);
    }

    /* renamed from: k2 */
    public int mo3713k2() {
        View mo3719p2 = mo3719p2(0, mo3956U(), false, true);
        if (mo3719p2 == null) {
            return -1;
        }
        return mo3994o0(mo3719p2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: l1 */
    public void mo3714l1(Parcelable parcelable) {
        if (parcelable instanceof C0646d) {
            C0646d c0646d = (C0646d) parcelable;
            this.f3390D = c0646d;
            if (this.f3387A != -1) {
                c0646d.mo3740C();
            }
            mo3926D1();
        }
    }

    /* renamed from: l2 */
    public int mo3715l2() {
        View mo3719p2 = mo3719p2(mo3956U() - 1, -1, true, false);
        if (mo3719p2 == null) {
            return -1;
        }
        return mo3994o0(mo3719p2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: m1 */
    public Parcelable mo3716m1() {
        if (this.f3390D != null) {
            return new C0646d(this.f3390D);
        }
        C0646d c0646d = new C0646d();
        if (mo3956U() > 0) {
            mo3707e2();
            boolean z = this.f3398v ^ this.f3400x;
            c0646d.f3427c = z;
            if (z) {
                View m3430v2 = m3430v2();
                c0646d.f3426b = this.f3397u.mo4537i() - this.f3397u.mo4532d(m3430v2);
                c0646d.f3425a = mo3994o0(m3430v2);
            } else {
                View m3431w2 = m3431w2();
                c0646d.f3425a = mo3994o0(m3431w2);
                c0646d.f3426b = this.f3397u.mo4535g(m3431w2) - this.f3397u.mo4541m();
            }
        } else {
            c0646d.mo3740C();
        }
        return c0646d;
    }

    /* renamed from: n2 */
    public int mo3717n2() {
        View mo3719p2 = mo3719p2(mo3956U() - 1, -1, false, true);
        if (mo3719p2 == null) {
            return -1;
        }
        return mo3994o0(mo3719p2);
    }

    /* renamed from: o2 */
    View mo3718o2(int i, int i2) {
        int i3;
        int i4;
        mo3707e2();
        if ((i2 > i ? (char) 1 : i2 < i ? (char) 65535 : (char) 0) == 0) {
            return mo3955T(i);
        }
        if (this.f3397u.mo4535g(mo3955T(i)) < this.f3397u.mo4541m()) {
            i3 = 16644;
            i4 = 16388;
        } else {
            i3 = 4161;
            i4 = C6553o.C6555a.f24592a;
        }
        return (this.f3395s == 0 ? this.f3518e : this.f3519f).mo4579a(i, i2, i3, i4);
    }

    /* renamed from: p2 */
    View mo3719p2(int i, int i2, boolean z, boolean z2) {
        mo3707e2();
        int i3 = 320;
        int i4 = z ? 24579 : 320;
        if (!z2) {
            i3 = 0;
        }
        return (this.f3395s == 0 ? this.f3518e : this.f3519f).mo4579a(i, i2, i4, i3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: r */
    public void mo3720r(String str) {
        if (this.f3390D == null) {
            super.mo3720r(str);
        }
    }

    /* renamed from: s2 */
    View mo3673s2(RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0, boolean z, boolean z2) {
        int i;
        int i2;
        mo3707e2();
        int mo3956U = mo3956U();
        int i3 = -1;
        if (z2) {
            i = mo3956U() - 1;
            i2 = -1;
        } else {
            i3 = mo3956U;
            i = 0;
            i2 = 1;
        }
        int mo4027b = c0652a0.mo4027b();
        int mo4541m = this.f3397u.mo4541m();
        int mo4537i = this.f3397u.mo4537i();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (i != i3) {
            View mo3955T = mo3955T(i);
            int mo3994o0 = mo3994o0(mo3955T);
            int mo4535g = this.f3397u.mo4535g(mo3955T);
            int mo4532d = this.f3397u.mo4532d(mo3955T);
            if (mo3994o0 >= 0 && mo3994o0 < mo4027b) {
                if (!((RecyclerView.C0674p) mo3955T.getLayoutParams()).mo4190D()) {
                    boolean z3 = mo4532d <= mo4541m && mo4535g < mo4541m;
                    boolean z4 = mo4535g >= mo4537i && mo4532d > mo4537i;
                    if (!z3 && !z4) {
                        return mo3955T;
                    }
                    if (z) {
                        if (!z4) {
                            if (view != null) {
                            }
                            view = mo3955T;
                        }
                        view2 = mo3955T;
                    } else {
                        if (!z3) {
                            if (view != null) {
                            }
                            view = mo3955T;
                        }
                        view2 = mo3955T;
                    }
                } else if (view3 == null) {
                    view3 = mo3955T;
                }
            }
            i += i2;
        }
        return view != null ? view : view2 != null ? view2 : view3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: v */
    public boolean mo3721v() {
        return this.f3395s == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: w */
    public boolean mo3722w() {
        return this.f3395s == 1;
    }

    @Deprecated
    /* renamed from: x2 */
    protected int mo3723x2(RecyclerView.C0652a0 c0652a0) {
        if (c0652a0.mo4029d()) {
            return this.f3397u.mo4542n();
        }
        return 0;
    }

    /* renamed from: y2 */
    public int mo3724y2() {
        return this.f3395s;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: z */
    public void mo3725z(int i, int i2, RecyclerView.C0652a0 c0652a0, RecyclerView.LayoutManager.AbstractC0650c abstractC0650c) {
        if (this.f3395s != 0) {
            i = i2;
        }
        if (mo3956U() == 0 || i == 0) {
            return;
        }
        mo3707e2();
        m3416S2(i > 0 ? 1 : -1, Math.abs(i), true, c0652a0);
        mo3659Y1(c0652a0, this.f3396t, abstractC0650c);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: z0 */
    public boolean mo3726z0() {
        return true;
    }

    /* renamed from: z2 */
    public boolean mo3727z2() {
        return mo3985k0() == 1;
    }
}
