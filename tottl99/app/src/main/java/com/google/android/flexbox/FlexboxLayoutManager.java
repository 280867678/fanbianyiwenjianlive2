package com.google.android.flexbox;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.AbstractC0747o;
import androidx.recyclerview.widget.C0743l;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.flexbox.C4628d;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class FlexboxLayoutManager extends RecyclerView.LayoutManager implements AbstractC4625a, RecyclerView.AbstractC0686z.AbstractC0688b {

    /* renamed from: s */
    private static final Rect f17843s = new Rect();

    /* renamed from: A */
    private List<C4627c> f17844A;

    /* renamed from: B */
    private final C4628d f17845B;

    /* renamed from: C */
    private RecyclerView.C0681v f17846C;

    /* renamed from: D */
    private RecyclerView.C0652a0 f17847D;

    /* renamed from: G */
    private C4622d f17848G;

    /* renamed from: H */
    private C4619b f17849H;

    /* renamed from: I */
    private AbstractC0747o f17850I;

    /* renamed from: J */
    private AbstractC0747o f17851J;

    /* renamed from: K */
    private C4623e f17852K;

    /* renamed from: L */
    private int f17853L;

    /* renamed from: M */
    private int f17854M;

    /* renamed from: N */
    private int f17855N;

    /* renamed from: O */
    private int f17856O;

    /* renamed from: P */
    private boolean f17857P;

    /* renamed from: Q */
    private SparseArray<View> f17858Q;

    /* renamed from: R */
    private final Context f17859R;

    /* renamed from: S */
    private View f17860S;

    /* renamed from: T */
    private int f17861T;

    /* renamed from: U */
    private C4628d.C4630b f17862U;

    /* renamed from: t */
    private int f17863t;

    /* renamed from: u */
    private int f17864u;

    /* renamed from: v */
    private int f17865v;

    /* renamed from: w */
    private int f17866w;

    /* renamed from: x */
    private int f17867x;

    /* renamed from: y */
    private boolean f17868y;

    /* renamed from: z */
    private boolean f17869z;

    /* renamed from: com.google.android.flexbox.FlexboxLayoutManager$b */
    /* loaded from: classes.dex */
    public class C4619b {

        /* renamed from: a */
        private int f17870a;

        /* renamed from: b */
        private int f17871b;

        /* renamed from: c */
        private int f17872c;

        /* renamed from: d */
        private int f17873d;

        /* renamed from: e */
        private boolean f17874e;

        /* renamed from: f */
        private boolean f17875f;

        /* renamed from: g */
        private boolean f17876g;

        private C4619b() {
            FlexboxLayoutManager.this = r1;
            this.f17873d = 0;
        }

        /* renamed from: q */
        public void m20178q() {
            int mo4541m;
            if (FlexboxLayoutManager.this.mo16016k() || !FlexboxLayoutManager.this.f17868y) {
                if (!this.f17874e) {
                    mo4541m = FlexboxLayoutManager.this.f17850I.mo4541m();
                }
                mo4541m = FlexboxLayoutManager.this.f17850I.mo4537i();
            } else {
                if (!this.f17874e) {
                    mo4541m = FlexboxLayoutManager.this.mo4010v0() - FlexboxLayoutManager.this.f17850I.mo4541m();
                }
                mo4541m = FlexboxLayoutManager.this.f17850I.mo4537i();
            }
            this.f17872c = mo4541m;
        }

        /* renamed from: r */
        public void m20179r(View view) {
            int mo4535g;
            int mo4532d;
            AbstractC0747o abstractC0747o = FlexboxLayoutManager.this.f17864u == 0 ? FlexboxLayoutManager.this.f17851J : FlexboxLayoutManager.this.f17850I;
            if (FlexboxLayoutManager.this.mo16016k() || !FlexboxLayoutManager.this.f17868y) {
                if (this.f17874e) {
                    mo4532d = abstractC0747o.mo4532d(view);
                    this.f17872c = mo4532d + abstractC0747o.mo4543o();
                } else {
                    mo4535g = abstractC0747o.mo4535g(view);
                    this.f17872c = mo4535g;
                }
            } else if (this.f17874e) {
                mo4532d = abstractC0747o.mo4535g(view);
                this.f17872c = mo4532d + abstractC0747o.mo4543o();
            } else {
                mo4535g = abstractC0747o.mo4532d(view);
                this.f17872c = mo4535g;
            }
            this.f17870a = FlexboxLayoutManager.this.mo3994o0(view);
            int i = 0;
            this.f17876g = false;
            int[] iArr = FlexboxLayoutManager.this.f17845B.f17919c;
            int i2 = this.f17870a;
            if (i2 == -1) {
                i2 = 0;
            }
            int i3 = iArr[i2];
            if (i3 != -1) {
                i = i3;
            }
            this.f17871b = i;
            if (FlexboxLayoutManager.this.f17844A.size() > this.f17871b) {
                this.f17870a = ((C4627c) FlexboxLayoutManager.this.f17844A.get(this.f17871b)).f17913o;
            }
        }

        /* renamed from: s */
        public void m20180s() {
            this.f17870a = -1;
            this.f17871b = -1;
            this.f17872c = Integer.MIN_VALUE;
            boolean z = false;
            this.f17875f = false;
            this.f17876g = false;
            if (!FlexboxLayoutManager.this.mo16016k() ? !(FlexboxLayoutManager.this.f17864u != 0 ? FlexboxLayoutManager.this.f17864u != 2 : FlexboxLayoutManager.this.f17863t != 3) : !(FlexboxLayoutManager.this.f17864u != 0 ? FlexboxLayoutManager.this.f17864u != 2 : FlexboxLayoutManager.this.f17863t != 1)) {
                z = true;
            }
            this.f17874e = z;
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.f17870a + ", mFlexLinePosition=" + this.f17871b + ", mCoordinate=" + this.f17872c + ", mPerpendicularCoordinate=" + this.f17873d + ", mLayoutFromEnd=" + this.f17874e + ", mValid=" + this.f17875f + ", mAssignedFromSavedState=" + this.f17876g + '}';
        }
    }

    /* renamed from: com.google.android.flexbox.FlexboxLayoutManager$c */
    /* loaded from: classes.dex */
    public static class C4620c extends RecyclerView.C0674p implements AbstractC4626b {
        public static final Parcelable.Creator<C4620c> CREATOR = new C4621a();

        /* renamed from: e */
        private float f17878e;

        /* renamed from: f */
        private float f17879f;

        /* renamed from: g */
        private int f17880g;

        /* renamed from: h */
        private float f17881h;

        /* renamed from: i */
        private int f17882i;

        /* renamed from: j */
        private int f17883j;

        /* renamed from: k */
        private int f17884k;

        /* renamed from: l */
        private int f17885l;

        /* renamed from: m */
        private boolean f17886m;

        /* renamed from: com.google.android.flexbox.FlexboxLayoutManager$c$a */
        /* loaded from: classes.dex */
        static class C4621a implements Parcelable.Creator<C4620c> {
            C4621a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C4620c createFromParcel(Parcel parcel) {
                return new C4620c(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public C4620c[] newArray(int i) {
                return new C4620c[i];
            }
        }

        public C4620c(int i, int i2) {
            super(i, i2);
            this.f17878e = 0.0f;
            this.f17879f = 1.0f;
            this.f17880g = -1;
            this.f17881h = -1.0f;
            this.f17884k = 16777215;
            this.f17885l = 16777215;
        }

        public C4620c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f17878e = 0.0f;
            this.f17879f = 1.0f;
            this.f17880g = -1;
            this.f17881h = -1.0f;
            this.f17884k = 16777215;
            this.f17885l = 16777215;
        }

        protected C4620c(Parcel parcel) {
            super(-2, -2);
            this.f17878e = 0.0f;
            this.f17879f = 1.0f;
            this.f17880g = -1;
            this.f17881h = -1.0f;
            this.f17884k = 16777215;
            this.f17885l = 16777215;
            this.f17878e = parcel.readFloat();
            this.f17879f = parcel.readFloat();
            this.f17880g = parcel.readInt();
            this.f17881h = parcel.readFloat();
            this.f17882i = parcel.readInt();
            this.f17883j = parcel.readInt();
            this.f17884k = parcel.readInt();
            this.f17885l = parcel.readInt();
            this.f17886m = parcel.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }

        @Override // com.google.android.flexbox.AbstractC4626b
        /* renamed from: B */
        public int mo16036B() {
            return this.f17884k;
        }

        @Override // com.google.android.flexbox.AbstractC4626b
        /* renamed from: a */
        public int mo16037a() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // com.google.android.flexbox.AbstractC4626b
        /* renamed from: d */
        public int mo16038d() {
            return this.f17880g;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.google.android.flexbox.AbstractC4626b
        /* renamed from: e */
        public float mo16040e() {
            return this.f17879f;
        }

        @Override // com.google.android.flexbox.AbstractC4626b
        /* renamed from: g */
        public int mo16041g() {
            return this.f17882i;
        }

        @Override // com.google.android.flexbox.AbstractC4626b
        public int getHeight() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // com.google.android.flexbox.AbstractC4626b
        public int getOrder() {
            return 1;
        }

        @Override // com.google.android.flexbox.AbstractC4626b
        /* renamed from: h */
        public void mo16044h(int i) {
            this.f17882i = i;
        }

        @Override // com.google.android.flexbox.AbstractC4626b
        /* renamed from: i */
        public int mo16045i() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // com.google.android.flexbox.AbstractC4626b
        /* renamed from: j */
        public int mo16046j() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // com.google.android.flexbox.AbstractC4626b
        /* renamed from: m */
        public int mo16047m() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.google.android.flexbox.AbstractC4626b
        /* renamed from: n */
        public void mo16048n(int i) {
            this.f17883j = i;
        }

        @Override // com.google.android.flexbox.AbstractC4626b
        /* renamed from: o */
        public float mo16049o() {
            return this.f17878e;
        }

        @Override // com.google.android.flexbox.AbstractC4626b
        /* renamed from: r */
        public float mo16050r() {
            return this.f17881h;
        }

        @Override // com.google.android.flexbox.AbstractC4626b
        /* renamed from: u */
        public int mo16051u() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // com.google.android.flexbox.AbstractC4626b
        /* renamed from: w */
        public int mo16052w() {
            return this.f17883j;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeFloat(this.f17878e);
            parcel.writeFloat(this.f17879f);
            parcel.writeInt(this.f17880g);
            parcel.writeFloat(this.f17881h);
            parcel.writeInt(this.f17882i);
            parcel.writeInt(this.f17883j);
            parcel.writeInt(this.f17884k);
            parcel.writeInt(this.f17885l);
            parcel.writeByte(this.f17886m ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        @Override // com.google.android.flexbox.AbstractC4626b
        /* renamed from: x */
        public boolean mo16054x() {
            return this.f17886m;
        }

        @Override // com.google.android.flexbox.AbstractC4626b
        /* renamed from: y */
        public int mo16055y() {
            return this.f17885l;
        }
    }

    /* renamed from: com.google.android.flexbox.FlexboxLayoutManager$d */
    /* loaded from: classes.dex */
    public static class C4622d {

        /* renamed from: a */
        private int f17887a;

        /* renamed from: b */
        private boolean f17888b;

        /* renamed from: c */
        private int f17889c;

        /* renamed from: d */
        private int f17890d;

        /* renamed from: e */
        private int f17891e;

        /* renamed from: f */
        private int f17892f;

        /* renamed from: g */
        private int f17893g;

        /* renamed from: h */
        private int f17894h;

        /* renamed from: i */
        private int f17895i;

        /* renamed from: j */
        private boolean f17896j;

        private C4622d() {
            this.f17894h = 1;
            this.f17895i = 1;
        }

        /* renamed from: i */
        static /* synthetic */ int m20207i(C4622d c4622d) {
            int i = c4622d.f17889c;
            c4622d.f17889c = i + 1;
            return i;
        }

        /* renamed from: j */
        static /* synthetic */ int m20208j(C4622d c4622d) {
            int i = c4622d.f17889c;
            c4622d.f17889c = i - 1;
            return i;
        }

        /* renamed from: w */
        public boolean m20221w(RecyclerView.C0652a0 c0652a0, List<C4627c> list) {
            int i;
            int i2 = this.f17890d;
            return i2 >= 0 && i2 < c0652a0.mo4027b() && (i = this.f17889c) >= 0 && i < list.size();
        }

        public String toString() {
            return "LayoutState{mAvailable=" + this.f17887a + ", mFlexLinePosition=" + this.f17889c + ", mPosition=" + this.f17890d + ", mOffset=" + this.f17891e + ", mScrollingOffset=" + this.f17892f + ", mLastScrollDelta=" + this.f17893g + ", mItemDirection=" + this.f17894h + ", mLayoutDirection=" + this.f17895i + '}';
        }
    }

    /* renamed from: com.google.android.flexbox.FlexboxLayoutManager$e */
    /* loaded from: classes.dex */
    public static class C4623e implements Parcelable {
        public static final Parcelable.Creator<C4623e> CREATOR = new C4624a();

        /* renamed from: a */
        private int f17897a;

        /* renamed from: b */
        private int f17898b;

        /* renamed from: com.google.android.flexbox.FlexboxLayoutManager$e$a */
        /* loaded from: classes.dex */
        static class C4624a implements Parcelable.Creator<C4623e> {
            C4624a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C4623e createFromParcel(Parcel parcel) {
                return new C4623e(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public C4623e[] newArray(int i) {
                return new C4623e[i];
            }
        }

        C4623e() {
        }

        private C4623e(Parcel parcel) {
            this.f17897a = parcel.readInt();
            this.f17898b = parcel.readInt();
        }

        private C4623e(C4623e c4623e) {
            this.f17897a = c4623e.f17897a;
            this.f17898b = c4623e.f17898b;
        }

        /* renamed from: H */
        public boolean m20227H(int i) {
            int i2 = this.f17897a;
            return i2 >= 0 && i2 < i;
        }

        /* renamed from: I */
        public void m20228I() {
            this.f17897a = -1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "SavedState{mAnchorPosition=" + this.f17897a + ", mAnchorOffset=" + this.f17898b + '}';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f17897a);
            parcel.writeInt(this.f17898b);
        }
    }

    public FlexboxLayoutManager(Context context) {
        this(context, 0, 1);
    }

    public FlexboxLayoutManager(Context context, int i, int i2) {
        this.f17867x = -1;
        this.f17844A = new ArrayList();
        this.f17845B = new C4628d(this);
        this.f17849H = new C4619b();
        this.f17853L = -1;
        this.f17854M = Integer.MIN_VALUE;
        this.f17855N = Integer.MIN_VALUE;
        this.f17856O = Integer.MIN_VALUE;
        this.f17858Q = new SparseArray<>();
        this.f17861T = -1;
        this.f17862U = new C4628d.C4630b();
        mo16061P2(i);
        mo16062Q2(i2);
        mo16060O2(4);
        mo3935J1(true);
        this.f17859R = context;
    }

    public FlexboxLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        int i3;
        this.f17867x = -1;
        this.f17844A = new ArrayList();
        this.f17845B = new C4628d(this);
        this.f17849H = new C4619b();
        this.f17853L = -1;
        this.f17854M = Integer.MIN_VALUE;
        this.f17855N = Integer.MIN_VALUE;
        this.f17856O = Integer.MIN_VALUE;
        this.f17858Q = new SparseArray<>();
        this.f17861T = -1;
        this.f17862U = new C4628d.C4630b();
        RecyclerView.LayoutManager.Properties m3640p0 = RecyclerView.LayoutManager.m3640p0(context, attributeSet, i, i2);
        int i4 = m3640p0.orientation;
        if (i4 != 0) {
            if (i4 == 1) {
                i3 = m3640p0.reverseLayout ? 3 : 2;
                mo16061P2(i3);
            }
        } else if (m3640p0.reverseLayout) {
            mo16061P2(1);
        } else {
            i3 = 0;
            mo16061P2(i3);
        }
        mo16062Q2(1);
        mo16060O2(4);
        mo3935J1(true);
        this.f17859R = context;
    }

    /* renamed from: A2 */
    private int m20068A2(View view) {
        return mo3970e0(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.C0674p) view.getLayoutParams())).rightMargin;
    }

    /* renamed from: B2 */
    private int m20069B2(View view) {
        return mo3972f0(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.C0674p) view.getLayoutParams())).topMargin;
    }

    /* renamed from: C2 */
    private int m20070C2(int i, RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0) {
        if (mo3956U() == 0 || i == 0) {
            return 0;
        }
        m20106l2();
        int i2 = 1;
        this.f17848G.f17896j = true;
        boolean z = !mo16016k() && this.f17868y;
        if (!z ? i <= 0 : i >= 0) {
            i2 = -1;
        }
        int abs = Math.abs(i);
        m20089W2(i2, abs);
        int m20107m2 = this.f17848G.f17892f + m20107m2(c0681v, c0652a0, this.f17848G);
        if (m20107m2 < 0) {
            return 0;
        }
        if (z) {
            if (abs > m20107m2) {
                i = (-i2) * m20107m2;
            }
        } else if (abs > m20107m2) {
            i = i2 * m20107m2;
        }
        this.f17850I.mo4546r(-i);
        this.f17848G.f17893g = i;
        return i;
    }

    /* renamed from: D2 */
    private int m20071D2(int i) {
        int i2;
        boolean z = false;
        if (mo3956U() == 0 || i == 0) {
            return 0;
        }
        m20106l2();
        boolean mo16016k = mo16016k();
        View view = this.f17860S;
        int width = mo16016k ? view.getWidth() : view.getHeight();
        int mo4010v0 = mo16016k ? mo4010v0() : mo3980h0();
        if (mo3985k0() == 1) {
            z = true;
        }
        if (z) {
            int abs = Math.abs(i);
            if (i < 0) {
                i2 = Math.min((mo4010v0 + this.f17849H.f17873d) - width, abs);
                return -i2;
            } else if (this.f17849H.f17873d + i <= 0) {
                return i;
            }
        } else if (i > 0) {
            return Math.min((mo4010v0 - this.f17849H.f17873d) - width, i);
        } else {
            if (this.f17849H.f17873d + i >= 0) {
                return i;
            }
        }
        i2 = this.f17849H.f17873d;
        return -i2;
    }

    /* renamed from: E0 */
    private static boolean m20072E0(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (i3 <= 0 || i == i3) {
            if (mode == Integer.MIN_VALUE) {
                return size >= i;
            } else if (mode == 0) {
                return true;
            } else {
                return mode == 1073741824 && size == i;
            }
        }
        return false;
    }

    /* renamed from: E2 */
    private boolean m20073E2(View view, boolean z) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int mo4010v0 = mo4010v0() - getPaddingRight();
        int mo3980h0 = mo3980h0() - getPaddingBottom();
        int m20118z2 = m20118z2(view);
        int m20069B2 = m20069B2(view);
        int m20068A2 = m20068A2(view);
        int m20116x2 = m20116x2(view);
        return z ? (paddingLeft <= m20118z2 && mo4010v0 >= m20068A2) && (paddingTop <= m20069B2 && mo3980h0 >= m20116x2) : (m20118z2 >= mo4010v0 || m20068A2 >= paddingLeft) && (m20069B2 >= mo3980h0 || m20116x2 >= paddingTop);
    }

    /* renamed from: F2 */
    private int m20074F2(C4627c c4627c, C4622d c4622d) {
        return mo16016k() ? m20075G2(c4627c, c4622d) : m20076H2(c4627c, c4622d);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00ce  */
    /* renamed from: G2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int m20075G2(C4627c c4627c, C4622d c4622d) {
        float f;
        float f2;
        float f3;
        int mo16087b;
        int i;
        C4620c c4620c;
        C4628d c4628d;
        int round;
        int round2;
        int measuredHeight;
        View view;
        C4627c c4627c2;
        int i2;
        int i3;
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int mo4010v0 = mo4010v0();
        int i4 = c4622d.f17891e;
        if (c4622d.f17895i == -1) {
            i4 -= c4627c.f17905g;
        }
        int i5 = i4;
        int i6 = c4622d.f17890d;
        int i7 = this.f17865v;
        int i8 = 1;
        if (i7 != 0) {
            if (i7 == 1) {
                int i9 = c4627c.f17903e;
                f3 = 0.0f;
                f2 = i9 - paddingLeft;
                f = (mo4010v0 - i9) + paddingRight;
            } else if (i7 == 2) {
                int i10 = c4627c.f17903e;
                f = paddingLeft + ((mo4010v0 - i10) / 2.0f);
                f2 = (mo4010v0 - paddingRight) - ((mo4010v0 - i10) / 2.0f);
            } else if (i7 == 3) {
                f = paddingLeft;
                f3 = (mo4010v0 - c4627c.f17903e) / (c4627c.f17906h != 1 ? i2 - 1 : 1.0f);
                f2 = mo4010v0 - paddingRight;
            } else if (i7 == 4) {
                int i11 = c4627c.f17906h;
                f3 = i11 != 0 ? (mo4010v0 - c4627c.f17903e) / i11 : 0.0f;
                float f4 = f3 / 2.0f;
                f = paddingLeft + f4;
                f2 = (mo4010v0 - paddingRight) - f4;
            } else if (i7 != 5) {
                throw new IllegalStateException("Invalid justifyContent is set: " + this.f17865v);
            } else {
                f3 = c4627c.f17906h != 0 ? (mo4010v0 - c4627c.f17903e) / (i3 + 1) : 0.0f;
                f = paddingLeft + f3;
                f2 = (mo4010v0 - paddingRight) - f3;
            }
            float f5 = f - this.f17849H.f17873d;
            float f6 = f2 - this.f17849H.f17873d;
            float max = Math.max(f3, 0.0f);
            int i12 = 0;
            mo16087b = c4627c.mo16087b();
            i = i6;
            while (i < i6 + mo16087b) {
                View mo16013h = mo16013h(i);
                if (mo16013h != null) {
                    if (c4622d.f17895i == i8) {
                        mo4007u(mo16013h, f17843s);
                        mo3993o(mo16013h);
                    } else {
                        mo4007u(mo16013h, f17843s);
                        mo3996p(mo16013h, i12);
                        i12++;
                    }
                    int i13 = i12;
                    C4628d c4628d2 = this.f17845B;
                    long j = c4628d2.f17920d[i];
                    int mo16113y = c4628d2.mo16113y(j);
                    int mo16112x = this.f17845B.mo16112x(j);
                    C4620c c4620c2 = (C4620c) mo16013h.getLayoutParams();
                    if (m20083Q1(mo16013h, mo16113y, mo16112x, c4620c2)) {
                        mo16013h.measure(mo16113y, mo16112x);
                    }
                    float mo3987l0 = f5 + ((ViewGroup.MarginLayoutParams) c4620c2).leftMargin + mo3987l0(mo16013h);
                    float mo3998q0 = f6 - (((ViewGroup.MarginLayoutParams) c4620c2).rightMargin + mo3998q0(mo16013h));
                    int mo4005t0 = i5 + mo4005t0(mo16013h);
                    if (this.f17868y) {
                        c4628d = this.f17845B;
                        round = Math.round(mo3998q0) - mo16013h.getMeasuredWidth();
                        round2 = Math.round(mo3998q0);
                        view = mo16013h;
                        c4627c2 = c4627c;
                        c4620c = c4620c2;
                        measuredHeight = mo4005t0 + mo16013h.getMeasuredHeight();
                    } else {
                        c4620c = c4620c2;
                        c4628d = this.f17845B;
                        round = Math.round(mo3987l0);
                        round2 = Math.round(mo3987l0) + mo16013h.getMeasuredWidth();
                        measuredHeight = mo4005t0 + mo16013h.getMeasuredHeight();
                        view = mo16013h;
                        c4627c2 = c4627c;
                    }
                    c4628d.mo16091Q(view, c4627c2, round, mo4005t0, round2, measuredHeight);
                    i12 = i13;
                    f5 = mo3987l0 + mo16013h.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c4620c).rightMargin + mo3998q0(mo16013h) + max;
                    f6 = mo3998q0 - (((mo16013h.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c4620c).leftMargin) + mo3987l0(mo16013h)) + max);
                }
                i++;
                i8 = 1;
            }
            c4622d.f17889c += this.f17848G.f17895i;
            return c4627c.mo16086a();
        }
        f = paddingLeft;
        f2 = mo4010v0 - paddingRight;
        f3 = 0.0f;
        float f52 = f - this.f17849H.f17873d;
        float f62 = f2 - this.f17849H.f17873d;
        float max2 = Math.max(f3, 0.0f);
        int i122 = 0;
        mo16087b = c4627c.mo16087b();
        i = i6;
        while (i < i6 + mo16087b) {
        }
        c4622d.f17889c += this.f17848G.f17895i;
        return c4627c.mo16086a();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00d4  */
    /* renamed from: H2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int m20076H2(C4627c c4627c, C4622d c4622d) {
        float f;
        float f2;
        float f3;
        int mo16087b;
        int i;
        float f4;
        C4620c c4620c;
        View view;
        int i2;
        C4628d c4628d;
        int round;
        int measuredWidth;
        int round2;
        View view2;
        C4627c c4627c2;
        int i3;
        int i4;
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int mo3980h0 = mo3980h0();
        int i5 = c4622d.f17891e;
        int i6 = c4622d.f17891e;
        if (c4622d.f17895i == -1) {
            int i7 = c4627c.f17905g;
            i5 -= i7;
            i6 += i7;
        }
        int i8 = i5;
        int i9 = i6;
        int i10 = c4622d.f17890d;
        int i11 = this.f17865v;
        if (i11 != 0) {
            if (i11 == 1) {
                int i12 = c4627c.f17903e;
                f3 = 0.0f;
                f2 = i12 - paddingTop;
                f = (mo3980h0 - i12) + paddingBottom;
            } else if (i11 == 2) {
                int i13 = c4627c.f17903e;
                f = paddingTop + ((mo3980h0 - i13) / 2.0f);
                f2 = (mo3980h0 - paddingBottom) - ((mo3980h0 - i13) / 2.0f);
            } else if (i11 == 3) {
                f = paddingTop;
                f3 = (mo3980h0 - c4627c.f17903e) / (c4627c.f17906h != 1 ? i3 - 1 : 1.0f);
                f2 = mo3980h0 - paddingBottom;
            } else if (i11 == 4) {
                int i14 = c4627c.f17906h;
                f3 = i14 != 0 ? (mo3980h0 - c4627c.f17903e) / i14 : 0.0f;
                float f5 = f3 / 2.0f;
                f = paddingTop + f5;
                f2 = (mo3980h0 - paddingBottom) - f5;
            } else if (i11 != 5) {
                throw new IllegalStateException("Invalid justifyContent is set: " + this.f17865v);
            } else {
                f3 = c4627c.f17906h != 0 ? (mo3980h0 - c4627c.f17903e) / (i4 + 1) : 0.0f;
                f = paddingTop + f3;
                f2 = (mo3980h0 - paddingBottom) - f3;
            }
            float f6 = f - this.f17849H.f17873d;
            float f7 = f2 - this.f17849H.f17873d;
            float max = Math.max(f3, 0.0f);
            int i15 = 0;
            mo16087b = c4627c.mo16087b();
            i = i10;
            while (i < i10 + mo16087b) {
                View mo16013h = mo16013h(i);
                if (mo16013h == null) {
                    i2 = i;
                    f4 = max;
                } else {
                    C4628d c4628d2 = this.f17845B;
                    f4 = max;
                    long j = c4628d2.f17920d[i];
                    int mo16113y = c4628d2.mo16113y(j);
                    int mo16112x = this.f17845B.mo16112x(j);
                    if (m20083Q1(mo16013h, mo16113y, mo16112x, (C4620c) mo16013h.getLayoutParams())) {
                        mo16013h.measure(mo16113y, mo16112x);
                    }
                    float mo4005t0 = f6 + ((ViewGroup.MarginLayoutParams) c4620c).topMargin + mo4005t0(mo16013h);
                    float mo3953S = f7 - (((ViewGroup.MarginLayoutParams) c4620c).rightMargin + mo3953S(mo16013h));
                    if (c4622d.f17895i == 1) {
                        mo4007u(mo16013h, f17843s);
                        mo3993o(mo16013h);
                    } else {
                        mo4007u(mo16013h, f17843s);
                        mo3996p(mo16013h, i15);
                        i15++;
                    }
                    int i16 = i15;
                    int mo3987l0 = i8 + mo3987l0(mo16013h);
                    int mo3998q0 = i9 - mo3998q0(mo16013h);
                    boolean z = this.f17868y;
                    if (!z) {
                        view = mo16013h;
                        i2 = i;
                        if (this.f17869z) {
                            c4628d = this.f17845B;
                            round = Math.round(mo3953S) - view.getMeasuredHeight();
                            measuredWidth = mo3987l0 + view.getMeasuredWidth();
                            round2 = Math.round(mo3953S);
                        } else {
                            c4628d = this.f17845B;
                            round = Math.round(mo4005t0);
                            measuredWidth = mo3987l0 + view.getMeasuredWidth();
                            round2 = Math.round(mo4005t0) + view.getMeasuredHeight();
                        }
                        view2 = view;
                        c4627c2 = c4627c;
                    } else if (this.f17869z) {
                        c4628d = this.f17845B;
                        mo3987l0 = mo3998q0 - mo16013h.getMeasuredWidth();
                        view2 = mo16013h;
                        c4627c2 = c4627c;
                        round = Math.round(mo3953S) - mo16013h.getMeasuredHeight();
                        view = mo16013h;
                        measuredWidth = mo3998q0;
                        i2 = i;
                        round2 = Math.round(mo3953S);
                    } else {
                        view = mo16013h;
                        i2 = i;
                        c4628d = this.f17845B;
                        mo3987l0 = mo3998q0 - view.getMeasuredWidth();
                        round = Math.round(mo4005t0);
                        round2 = Math.round(mo4005t0) + view.getMeasuredHeight();
                        view2 = view;
                        c4627c2 = c4627c;
                        measuredWidth = mo3998q0;
                    }
                    c4628d.mo16092R(view2, c4627c2, z, mo3987l0, round, measuredWidth, round2);
                    View view3 = view;
                    f6 = mo4005t0 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c4620c).topMargin + mo3953S(view3) + f4;
                    i15 = i16;
                    f7 = mo3953S - (((view3.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c4620c).bottomMargin) + mo4005t0(view3)) + f4);
                }
                i = i2 + 1;
                max = f4;
            }
            c4622d.f17889c += this.f17848G.f17895i;
            return c4627c.mo16086a();
        }
        f = paddingTop;
        f2 = mo3980h0 - paddingBottom;
        f3 = 0.0f;
        float f62 = f - this.f17849H.f17873d;
        float f72 = f2 - this.f17849H.f17873d;
        float max2 = Math.max(f3, 0.0f);
        int i152 = 0;
        mo16087b = c4627c.mo16087b();
        i = i10;
        while (i < i10 + mo16087b) {
        }
        c4622d.f17889c += this.f17848G.f17895i;
        return c4627c.mo16086a();
    }

    /* renamed from: I2 */
    private void m20077I2(RecyclerView.C0681v c0681v, C4622d c4622d) {
        if (!c4622d.f17896j) {
            return;
        }
        if (c4622d.f17895i == -1) {
            m20079K2(c0681v, c4622d);
        } else {
            m20080L2(c0681v, c4622d);
        }
    }

    /* renamed from: J2 */
    private void m20078J2(RecyclerView.C0681v c0681v, int i, int i2) {
        while (i2 >= i) {
            mo4015x1(i2, c0681v);
            i2--;
        }
    }

    /* renamed from: K2 */
    private void m20079K2(RecyclerView.C0681v c0681v, C4622d c4622d) {
        if (c4622d.f17892f < 0) {
            return;
        }
        this.f17850I.mo4536h();
        int unused = c4622d.f17892f;
        int mo3956U = mo3956U();
        if (mo3956U == 0) {
            return;
        }
        int i = mo3956U - 1;
        int i2 = this.f17845B.f17919c[mo3994o0(mo3955T(i))];
        if (i2 == -1) {
            return;
        }
        C4627c c4627c = this.f17844A.get(i2);
        int i3 = i;
        while (true) {
            if (i3 < 0) {
                break;
            }
            View mo3955T = mo3955T(i3);
            if (!m20099e2(mo3955T, c4622d.f17892f)) {
                break;
            }
            if (c4627c.f17913o == mo3994o0(mo3955T)) {
                if (i2 <= 0) {
                    mo3956U = i3;
                    break;
                }
                i2 += c4622d.f17895i;
                c4627c = this.f17844A.get(i2);
                mo3956U = i3;
            }
            i3--;
        }
        m20078J2(c0681v, mo3956U, i);
    }

    /* renamed from: L2 */
    private void m20080L2(RecyclerView.C0681v c0681v, C4622d c4622d) {
        int mo3956U;
        if (c4622d.f17892f >= 0 && (mo3956U = mo3956U()) != 0) {
            int i = this.f17845B.f17919c[mo3994o0(mo3955T(0))];
            int i2 = -1;
            if (i == -1) {
                return;
            }
            C4627c c4627c = this.f17844A.get(i);
            int i3 = 0;
            while (true) {
                if (i3 >= mo3956U) {
                    break;
                }
                View mo3955T = mo3955T(i3);
                if (!m20100f2(mo3955T, c4622d.f17892f)) {
                    break;
                }
                if (c4627c.f17914p == mo3994o0(mo3955T)) {
                    if (i >= this.f17844A.size() - 1) {
                        i2 = i3;
                        break;
                    }
                    i += c4622d.f17895i;
                    c4627c = this.f17844A.get(i);
                    i2 = i3;
                }
                i3++;
            }
            m20078J2(c0681v, 0, i2);
        }
    }

    /* renamed from: M2 */
    private void m20081M2() {
        int mo3981i0 = mo16016k() ? mo3981i0() : mo4012w0();
        this.f17848G.f17888b = mo3981i0 == 0 || mo3981i0 == Integer.MIN_VALUE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x003f, code lost:
        if (r6.f17864u == 2) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0041, code lost:
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x004c, code lost:
        if (r6.f17864u == 2) goto L28;
     */
    /* renamed from: N2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m20082N2() {
        int mo3985k0 = mo3985k0();
        int i = this.f17863t;
        boolean z = false;
        if (i == 0) {
            this.f17868y = mo3985k0 == 1;
        } else if (i == 1) {
            this.f17868y = mo3985k0 != 1;
        } else if (i == 2) {
            boolean z2 = mo3985k0 == 1;
            this.f17868y = z2;
            if (this.f17864u == 2) {
                this.f17868y = !z2;
            }
        } else if (i == 3) {
            if (mo3985k0 == 1) {
                z = true;
            }
            this.f17868y = z;
            if (this.f17864u == 2) {
                this.f17868y = !z;
            }
            this.f17869z = true;
            return;
        } else {
            this.f17868y = false;
        }
        this.f17869z = z;
    }

    /* renamed from: Q1 */
    private boolean m20083Q1(View view, int i, int i2, RecyclerView.C0674p c0674p) {
        return view.isLayoutRequested() || !mo3925D0() || !m20072E0(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) c0674p).width) || !m20072E0(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) c0674p).height);
    }

    /* renamed from: R2 */
    private boolean m20084R2(RecyclerView.C0652a0 c0652a0, C4619b c4619b) {
        boolean z = false;
        if (mo3956U() == 0) {
            return false;
        }
        View m20110q2 = c4619b.f17874e ? m20110q2(c0652a0.mo4027b()) : m20108n2(c0652a0.mo4027b());
        if (m20110q2 == null) {
            return false;
        }
        c4619b.m20179r(m20110q2);
        if (!c0652a0.mo4030e() && mo3656W1()) {
            if (this.f17850I.mo4535g(m20110q2) >= this.f17850I.mo4537i() || this.f17850I.mo4532d(m20110q2) < this.f17850I.mo4541m()) {
                z = true;
            }
            if (z) {
                c4619b.f17872c = c4619b.f17874e ? this.f17850I.mo4537i() : this.f17850I.mo4541m();
            }
        }
        return true;
    }

    /* renamed from: S2 */
    private boolean m20085S2(RecyclerView.C0652a0 c0652a0, C4619b c4619b, C4623e c4623e) {
        int i;
        boolean z = false;
        if (!c0652a0.mo4030e() && (i = this.f17853L) != -1) {
            if (i >= 0 && i < c0652a0.mo4027b()) {
                c4619b.f17870a = this.f17853L;
                c4619b.f17871b = this.f17845B.f17919c[c4619b.f17870a];
                C4623e c4623e2 = this.f17852K;
                if (c4623e2 != null && c4623e2.m20227H(c0652a0.mo4027b())) {
                    c4619b.f17872c = this.f17850I.mo4541m() + c4623e.f17898b;
                    c4619b.f17876g = true;
                    c4619b.f17871b = -1;
                    return true;
                } else if (this.f17854M != Integer.MIN_VALUE) {
                    c4619b.f17872c = (mo16016k() || !this.f17868y) ? this.f17850I.mo4541m() + this.f17854M : this.f17854M - this.f17850I.mo4538j();
                    return true;
                } else {
                    View mo3697N = mo3697N(this.f17853L);
                    if (mo3697N == null) {
                        if (mo3956U() > 0) {
                            if (this.f17853L < mo3994o0(mo3955T(0))) {
                                z = true;
                            }
                            c4619b.f17874e = z;
                        }
                        c4619b.m20178q();
                    } else if (this.f17850I.mo4533e(mo3697N) > this.f17850I.mo4542n()) {
                        c4619b.m20178q();
                        return true;
                    } else if (this.f17850I.mo4535g(mo3697N) - this.f17850I.mo4541m() < 0) {
                        c4619b.f17872c = this.f17850I.mo4541m();
                        c4619b.f17874e = false;
                        return true;
                    } else if (this.f17850I.mo4537i() - this.f17850I.mo4532d(mo3697N) < 0) {
                        c4619b.f17872c = this.f17850I.mo4537i();
                        c4619b.f17874e = true;
                        return true;
                    } else {
                        c4619b.f17872c = c4619b.f17874e ? this.f17850I.mo4532d(mo3697N) + this.f17850I.mo4543o() : this.f17850I.mo4535g(mo3697N);
                    }
                    return true;
                }
            }
            this.f17853L = -1;
            this.f17854M = Integer.MIN_VALUE;
        }
        return false;
    }

    /* renamed from: T2 */
    private void m20086T2(RecyclerView.C0652a0 c0652a0, C4619b c4619b) {
        if (!m20085S2(c0652a0, c4619b, this.f17852K) && !m20084R2(c0652a0, c4619b)) {
            c4619b.m20178q();
            c4619b.f17870a = 0;
            c4619b.f17871b = 0;
        }
    }

    /* renamed from: U2 */
    private void m20087U2(int i) {
        if (i >= mo16064s2()) {
            return;
        }
        int mo3956U = mo3956U();
        this.f17845B.mo16110t(mo3956U);
        this.f17845B.mo16111u(mo3956U);
        this.f17845B.mo16109s(mo3956U);
        if (i >= this.f17845B.f17919c.length) {
            return;
        }
        this.f17861T = i;
        View m20117y2 = m20117y2();
        if (m20117y2 == null) {
            return;
        }
        this.f17853L = mo3994o0(m20117y2);
        this.f17854M = (mo16016k() || !this.f17868y) ? this.f17850I.mo4535g(m20117y2) - this.f17850I.mo4541m() : this.f17850I.mo4532d(m20117y2) + this.f17850I.mo4538j();
    }

    /* renamed from: V2 */
    private void m20088V2(int i) {
        int i2;
        C4628d c4628d;
        C4628d.C4630b c4630b;
        int i3;
        List<C4627c> list;
        int i4;
        int i5;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(mo4010v0(), mo4012w0());
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(mo3980h0(), mo3981i0());
        int mo4010v0 = mo4010v0();
        int mo3980h0 = mo3980h0();
        boolean z = true;
        if (mo16016k()) {
            int i6 = this.f17855N;
            if (i6 == Integer.MIN_VALUE || i6 == mo4010v0) {
                z = false;
            }
            if (this.f17848G.f17888b) {
                i2 = this.f17859R.getResources().getDisplayMetrics().heightPixels;
            }
            i2 = this.f17848G.f17887a;
        } else {
            int i7 = this.f17856O;
            if (i7 == Integer.MIN_VALUE || i7 == mo3980h0) {
                z = false;
            }
            if (this.f17848G.f17888b) {
                i2 = this.f17859R.getResources().getDisplayMetrics().widthPixels;
            }
            i2 = this.f17848G.f17887a;
        }
        int i8 = i2;
        this.f17855N = mo4010v0;
        this.f17856O = mo3980h0;
        int i9 = this.f17861T;
        if (i9 == -1 && (this.f17853L != -1 || z)) {
            if (this.f17849H.f17874e) {
                return;
            }
            this.f17844A.clear();
            this.f17862U.mo16114a();
            boolean mo16016k = mo16016k();
            C4628d c4628d2 = this.f17845B;
            C4628d.C4630b c4630b2 = this.f17862U;
            if (mo16016k) {
                c4628d2.mo16099e(c4630b2, makeMeasureSpec, makeMeasureSpec2, i8, this.f17849H.f17870a, this.f17844A);
            } else {
                c4628d2.mo16102h(c4630b2, makeMeasureSpec, makeMeasureSpec2, i8, this.f17849H.f17870a, this.f17844A);
            }
            this.f17844A = this.f17862U.f17922a;
            this.f17845B.mo16107p(makeMeasureSpec, makeMeasureSpec2);
            this.f17845B.mo16094X();
            C4619b c4619b = this.f17849H;
            c4619b.f17871b = this.f17845B.f17919c[c4619b.f17870a];
            this.f17848G.f17889c = this.f17849H.f17871b;
            return;
        }
        int min = i9 != -1 ? Math.min(i9, this.f17849H.f17870a) : this.f17849H.f17870a;
        this.f17862U.mo16114a();
        if (mo16016k()) {
            if (this.f17844A.size() <= 0) {
                this.f17845B.mo16109s(i);
                this.f17845B.mo16098d(this.f17862U, makeMeasureSpec, makeMeasureSpec2, i8, 0, this.f17844A);
                this.f17844A = this.f17862U.f17922a;
                this.f17845B.mo16108q(makeMeasureSpec, makeMeasureSpec2, min);
                this.f17845B.mo16095Y(min);
            }
            this.f17845B.mo16103j(this.f17844A, min);
            c4628d = this.f17845B;
            c4630b = this.f17862U;
            i3 = this.f17849H.f17870a;
            list = this.f17844A;
            i4 = makeMeasureSpec;
            i5 = makeMeasureSpec2;
            c4628d.mo16096b(c4630b, i4, i5, i8, min, i3, list);
            this.f17844A = this.f17862U.f17922a;
            this.f17845B.mo16108q(makeMeasureSpec, makeMeasureSpec2, min);
            this.f17845B.mo16095Y(min);
        } else if (this.f17844A.size() <= 0) {
            this.f17845B.mo16109s(i);
            this.f17845B.mo16101g(this.f17862U, makeMeasureSpec, makeMeasureSpec2, i8, 0, this.f17844A);
            this.f17844A = this.f17862U.f17922a;
            this.f17845B.mo16108q(makeMeasureSpec, makeMeasureSpec2, min);
            this.f17845B.mo16095Y(min);
        } else {
            this.f17845B.mo16103j(this.f17844A, min);
            c4628d = this.f17845B;
            c4630b = this.f17862U;
            i3 = this.f17849H.f17870a;
            list = this.f17844A;
            i4 = makeMeasureSpec2;
            i5 = makeMeasureSpec;
            c4628d.mo16096b(c4630b, i4, i5, i8, min, i3, list);
            this.f17844A = this.f17862U.f17922a;
            this.f17845B.mo16108q(makeMeasureSpec, makeMeasureSpec2, min);
            this.f17845B.mo16095Y(min);
        }
    }

    /* renamed from: W2 */
    private void m20089W2(int i, int i2) {
        this.f17848G.f17895i = i;
        boolean mo16016k = mo16016k();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(mo4010v0(), mo4012w0());
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(mo3980h0(), mo3981i0());
        int i3 = 0;
        boolean z = !mo16016k && this.f17868y;
        if (i == 1) {
            View mo3955T = mo3955T(mo3956U() - 1);
            this.f17848G.f17891e = this.f17850I.mo4532d(mo3955T);
            int mo3994o0 = mo3994o0(mo3955T);
            View m20111r2 = m20111r2(mo3955T, this.f17844A.get(this.f17845B.f17919c[mo3994o0]));
            this.f17848G.f17894h = 1;
            C4622d c4622d = this.f17848G;
            c4622d.f17890d = mo3994o0 + c4622d.f17894h;
            if (this.f17845B.f17919c.length <= this.f17848G.f17890d) {
                this.f17848G.f17889c = -1;
            } else {
                C4622d c4622d2 = this.f17848G;
                c4622d2.f17889c = this.f17845B.f17919c[c4622d2.f17890d];
            }
            if (z) {
                this.f17848G.f17891e = this.f17850I.mo4535g(m20111r2);
                this.f17848G.f17892f = (-this.f17850I.mo4535g(m20111r2)) + this.f17850I.mo4541m();
                C4622d c4622d3 = this.f17848G;
                if (c4622d3.f17892f >= 0) {
                    i3 = this.f17848G.f17892f;
                }
                c4622d3.f17892f = i3;
            } else {
                this.f17848G.f17891e = this.f17850I.mo4532d(m20111r2);
                this.f17848G.f17892f = this.f17850I.mo4532d(m20111r2) - this.f17850I.mo4537i();
            }
            if ((this.f17848G.f17889c == -1 || this.f17848G.f17889c > this.f17844A.size() - 1) && this.f17848G.f17890d <= getFlexItemCount()) {
                int i4 = i2 - this.f17848G.f17892f;
                this.f17862U.mo16114a();
                if (i4 > 0) {
                    C4628d c4628d = this.f17845B;
                    C4628d.C4630b c4630b = this.f17862U;
                    int i5 = this.f17848G.f17890d;
                    List<C4627c> list = this.f17844A;
                    if (mo16016k) {
                        c4628d.mo16098d(c4630b, makeMeasureSpec, makeMeasureSpec2, i4, i5, list);
                    } else {
                        c4628d.mo16101g(c4630b, makeMeasureSpec, makeMeasureSpec2, i4, i5, list);
                    }
                    this.f17845B.mo16108q(makeMeasureSpec, makeMeasureSpec2, this.f17848G.f17890d);
                    this.f17845B.mo16095Y(this.f17848G.f17890d);
                }
            }
        } else {
            View mo3955T2 = mo3955T(0);
            this.f17848G.f17891e = this.f17850I.mo4535g(mo3955T2);
            int mo3994o02 = mo3994o0(mo3955T2);
            View m20109o2 = m20109o2(mo3955T2, this.f17844A.get(this.f17845B.f17919c[mo3994o02]));
            this.f17848G.f17894h = 1;
            int i6 = this.f17845B.f17919c[mo3994o02];
            if (i6 == -1) {
                i6 = 0;
            }
            if (i6 > 0) {
                this.f17848G.f17890d = mo3994o02 - this.f17844A.get(i6 - 1).mo16087b();
            } else {
                this.f17848G.f17890d = -1;
            }
            this.f17848G.f17889c = i6 > 0 ? i6 - 1 : 0;
            C4622d c4622d4 = this.f17848G;
            AbstractC0747o abstractC0747o = this.f17850I;
            if (z) {
                c4622d4.f17891e = abstractC0747o.mo4532d(m20109o2);
                this.f17848G.f17892f = this.f17850I.mo4532d(m20109o2) - this.f17850I.mo4537i();
                C4622d c4622d5 = this.f17848G;
                if (c4622d5.f17892f >= 0) {
                    i3 = this.f17848G.f17892f;
                }
                c4622d5.f17892f = i3;
            } else {
                c4622d4.f17891e = abstractC0747o.mo4535g(m20109o2);
                this.f17848G.f17892f = (-this.f17850I.mo4535g(m20109o2)) + this.f17850I.mo4541m();
            }
        }
        C4622d c4622d6 = this.f17848G;
        c4622d6.f17887a = i2 - c4622d6.f17892f;
    }

    /* renamed from: X2 */
    private void m20091X2(C4619b c4619b, boolean z, boolean z2) {
        C4622d c4622d;
        int mo4537i;
        int i;
        if (z2) {
            m20081M2();
        } else {
            this.f17848G.f17888b = false;
        }
        if (mo16016k() || !this.f17868y) {
            c4622d = this.f17848G;
            mo4537i = this.f17850I.mo4537i();
            i = c4619b.f17872c;
        } else {
            c4622d = this.f17848G;
            mo4537i = c4619b.f17872c;
            i = getPaddingRight();
        }
        c4622d.f17887a = mo4537i - i;
        this.f17848G.f17890d = c4619b.f17870a;
        this.f17848G.f17894h = 1;
        this.f17848G.f17895i = 1;
        this.f17848G.f17891e = c4619b.f17872c;
        this.f17848G.f17892f = Integer.MIN_VALUE;
        this.f17848G.f17889c = c4619b.f17871b;
        if (!z || this.f17844A.size() <= 1 || c4619b.f17871b < 0 || c4619b.f17871b >= this.f17844A.size() - 1) {
            return;
        }
        C4622d.m20207i(this.f17848G);
        this.f17848G.f17890d += this.f17844A.get(c4619b.f17871b).mo16087b();
    }

    /* renamed from: Y2 */
    private void m20093Y2(C4619b c4619b, boolean z, boolean z2) {
        C4622d c4622d;
        int i;
        if (z2) {
            m20081M2();
        } else {
            this.f17848G.f17888b = false;
        }
        if (mo16016k() || !this.f17868y) {
            c4622d = this.f17848G;
            i = c4619b.f17872c;
        } else {
            c4622d = this.f17848G;
            i = this.f17860S.getWidth() - c4619b.f17872c;
        }
        c4622d.f17887a = i - this.f17850I.mo4541m();
        this.f17848G.f17890d = c4619b.f17870a;
        this.f17848G.f17894h = 1;
        this.f17848G.f17895i = -1;
        this.f17848G.f17891e = c4619b.f17872c;
        this.f17848G.f17892f = Integer.MIN_VALUE;
        this.f17848G.f17889c = c4619b.f17871b;
        if (!z || c4619b.f17871b <= 0 || this.f17844A.size() <= c4619b.f17871b) {
            return;
        }
        C4622d.m20208j(this.f17848G);
        this.f17848G.f17890d -= this.f17844A.get(c4619b.f17871b).mo16087b();
    }

    /* renamed from: e2 */
    private boolean m20099e2(View view, int i) {
        return (mo16016k() || !this.f17868y) ? this.f17850I.mo4535g(view) >= this.f17850I.mo4536h() - i : this.f17850I.mo4532d(view) <= i;
    }

    /* renamed from: f2 */
    private boolean m20100f2(View view, int i) {
        return (mo16016k() || !this.f17868y) ? this.f17850I.mo4532d(view) <= i : this.f17850I.mo4536h() - this.f17850I.mo4535g(view) <= i;
    }

    /* renamed from: g2 */
    private void m20101g2() {
        this.f17844A.clear();
        this.f17849H.m20180s();
        this.f17849H.f17873d = 0;
    }

    /* renamed from: h2 */
    private int m20102h2(RecyclerView.C0652a0 c0652a0) {
        if (mo3956U() == 0) {
            return 0;
        }
        int mo4027b = c0652a0.mo4027b();
        m20106l2();
        View m20108n2 = m20108n2(mo4027b);
        View m20110q2 = m20110q2(mo4027b);
        if (c0652a0.mo4027b() == 0 || m20108n2 == null || m20110q2 == null) {
            return 0;
        }
        return Math.min(this.f17850I.mo4542n(), this.f17850I.mo4532d(m20110q2) - this.f17850I.mo4535g(m20108n2));
    }

    /* renamed from: i2 */
    private int m20103i2(RecyclerView.C0652a0 c0652a0) {
        if (mo3956U() == 0) {
            return 0;
        }
        int mo4027b = c0652a0.mo4027b();
        View m20108n2 = m20108n2(mo4027b);
        View m20110q2 = m20110q2(mo4027b);
        if (c0652a0.mo4027b() != 0 && m20108n2 != null && m20110q2 != null) {
            int mo3994o0 = mo3994o0(m20108n2);
            int mo3994o02 = mo3994o0(m20110q2);
            int abs = Math.abs(this.f17850I.mo4532d(m20110q2) - this.f17850I.mo4535g(m20108n2));
            int[] iArr = this.f17845B.f17919c;
            int i = iArr[mo3994o0];
            if (i != 0 && i != -1) {
                return Math.round((i * (abs / ((iArr[mo3994o02] - i) + 1))) + (this.f17850I.mo4541m() - this.f17850I.mo4535g(m20108n2)));
            }
        }
        return 0;
    }

    /* renamed from: j2 */
    private int m20104j2(RecyclerView.C0652a0 c0652a0) {
        if (mo3956U() == 0) {
            return 0;
        }
        int mo4027b = c0652a0.mo4027b();
        View m20108n2 = m20108n2(mo4027b);
        View m20110q2 = m20110q2(mo4027b);
        if (c0652a0.mo4027b() == 0 || m20108n2 == null || m20110q2 == null) {
            return 0;
        }
        int mo16063p2 = mo16063p2();
        return (int) ((Math.abs(this.f17850I.mo4532d(m20110q2) - this.f17850I.mo4535g(m20108n2)) / ((mo16064s2() - mo16063p2) + 1)) * c0652a0.mo4027b());
    }

    /* renamed from: k2 */
    private void m20105k2() {
        if (this.f17848G == null) {
            this.f17848G = new C4622d();
        }
    }

    /* renamed from: l2 */
    private void m20106l2() {
        AbstractC0747o m4313c;
        if (this.f17850I != null) {
            return;
        }
        if (!mo16016k() ? this.f17864u != 0 : this.f17864u == 0) {
            this.f17850I = AbstractC0747o.m4311a(this);
            m4313c = AbstractC0747o.m4313c(this);
        } else {
            this.f17850I = AbstractC0747o.m4313c(this);
            m4313c = AbstractC0747o.m4311a(this);
        }
        this.f17851J = m4313c;
    }

    /* renamed from: m2 */
    private int m20107m2(RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0, C4622d c4622d) {
        if (c4622d.f17892f != Integer.MIN_VALUE) {
            if (c4622d.f17887a < 0) {
                c4622d.f17892f += c4622d.f17887a;
            }
            m20077I2(c0681v, c4622d);
        }
        int i = c4622d.f17887a;
        int i2 = c4622d.f17887a;
        int i3 = 0;
        boolean mo16016k = mo16016k();
        while (true) {
            if ((i2 > 0 || this.f17848G.f17888b) && c4622d.m20221w(c0652a0, this.f17844A)) {
                C4627c c4627c = this.f17844A.get(c4622d.f17889c);
                c4622d.f17890d = c4627c.f17913o;
                i3 += m20074F2(c4627c, c4622d);
                c4622d.f17891e = (mo16016k || !this.f17868y) ? c4622d.f17891e + (c4627c.mo16086a() * c4622d.f17895i) : c4622d.f17891e - (c4627c.mo16086a() * c4622d.f17895i);
                i2 -= c4627c.mo16086a();
            }
        }
        c4622d.f17887a -= i3;
        if (c4622d.f17892f != Integer.MIN_VALUE) {
            c4622d.f17892f += i3;
            if (c4622d.f17887a < 0) {
                c4622d.f17892f += c4622d.f17887a;
            }
            m20077I2(c0681v, c4622d);
        }
        return i - c4622d.f17887a;
    }

    /* renamed from: n2 */
    private View m20108n2(int i) {
        View m20113u2 = m20113u2(0, mo3956U(), i);
        if (m20113u2 == null) {
            return null;
        }
        int i2 = this.f17845B.f17919c[mo3994o0(m20113u2)];
        if (i2 != -1) {
            return m20109o2(m20113u2, this.f17844A.get(i2));
        }
        return null;
    }

    /* renamed from: o2 */
    private View m20109o2(View view, C4627c c4627c) {
        boolean mo16016k = mo16016k();
        int i = c4627c.f17906h;
        for (int i2 = 1; i2 < i; i2++) {
            View mo3955T = mo3955T(i2);
            if (mo3955T != null && mo3955T.getVisibility() != 8) {
                if (!this.f17868y || mo16016k) {
                    if (this.f17850I.mo4535g(view) <= this.f17850I.mo4535g(mo3955T)) {
                    }
                    view = mo3955T;
                } else {
                    if (this.f17850I.mo4532d(view) >= this.f17850I.mo4532d(mo3955T)) {
                    }
                    view = mo3955T;
                }
            }
        }
        return view;
    }

    /* renamed from: q2 */
    private View m20110q2(int i) {
        View m20113u2 = m20113u2(mo3956U() - 1, -1, i);
        if (m20113u2 == null) {
            return null;
        }
        return m20111r2(m20113u2, this.f17844A.get(this.f17845B.f17919c[mo3994o0(m20113u2)]));
    }

    /* renamed from: r2 */
    private View m20111r2(View view, C4627c c4627c) {
        boolean mo16016k = mo16016k();
        int mo3956U = (mo3956U() - c4627c.f17906h) - 1;
        for (int mo3956U2 = mo3956U() - 2; mo3956U2 > mo3956U; mo3956U2--) {
            View mo3955T = mo3955T(mo3956U2);
            if (mo3955T != null && mo3955T.getVisibility() != 8) {
                if (!this.f17868y || mo16016k) {
                    if (this.f17850I.mo4532d(view) >= this.f17850I.mo4532d(mo3955T)) {
                    }
                    view = mo3955T;
                } else {
                    if (this.f17850I.mo4535g(view) <= this.f17850I.mo4535g(mo3955T)) {
                    }
                    view = mo3955T;
                }
            }
        }
        return view;
    }

    /* renamed from: t2 */
    private View m20112t2(int i, int i2, boolean z) {
        int i3 = i2 > i ? 1 : -1;
        while (i != i2) {
            View mo3955T = mo3955T(i);
            if (m20073E2(mo3955T, z)) {
                return mo3955T;
            }
            i += i3;
        }
        return null;
    }

    /* renamed from: u2 */
    private View m20113u2(int i, int i2, int i3) {
        m20106l2();
        m20105k2();
        int mo4541m = this.f17850I.mo4541m();
        int mo4537i = this.f17850I.mo4537i();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View mo3955T = mo3955T(i);
            int mo3994o0 = mo3994o0(mo3955T);
            if (mo3994o0 >= 0 && mo3994o0 < i3) {
                if (((RecyclerView.C0674p) mo3955T.getLayoutParams()).mo4190D()) {
                    if (view2 == null) {
                        view2 = mo3955T;
                    }
                } else if (this.f17850I.mo4535g(mo3955T) >= mo4541m && this.f17850I.mo4532d(mo3955T) <= mo4537i) {
                    return mo3955T;
                } else {
                    if (view == null) {
                        view = mo3955T;
                    }
                }
            }
            i += i4;
        }
        return view != null ? view : view2;
    }

    /* renamed from: v2 */
    private int m20114v2(int i, RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0, boolean z) {
        int i2;
        int mo4537i;
        if (!mo16016k() && this.f17868y) {
            int mo4541m = i - this.f17850I.mo4541m();
            if (mo4541m <= 0) {
                return 0;
            }
            i2 = m20070C2(mo4541m, c0681v, c0652a0);
        } else {
            int mo4537i2 = this.f17850I.mo4537i() - i;
            if (mo4537i2 <= 0) {
                return 0;
            }
            i2 = -m20070C2(-mo4537i2, c0681v, c0652a0);
        }
        int i3 = i + i2;
        if (!z || (mo4537i = this.f17850I.mo4537i() - i3) <= 0) {
            return i2;
        }
        this.f17850I.mo4546r(mo4537i);
        return mo4537i + i2;
    }

    /* renamed from: w2 */
    private int m20115w2(int i, RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0, boolean z) {
        int i2;
        int mo4541m;
        if (mo16016k() || !this.f17868y) {
            int mo4541m2 = i - this.f17850I.mo4541m();
            if (mo4541m2 <= 0) {
                return 0;
            }
            i2 = -m20070C2(mo4541m2, c0681v, c0652a0);
        } else {
            int mo4537i = this.f17850I.mo4537i() - i;
            if (mo4537i <= 0) {
                return 0;
            }
            i2 = m20070C2(-mo4537i, c0681v, c0652a0);
        }
        int i3 = i + i2;
        if (!z || (mo4541m = i3 - this.f17850I.mo4541m()) <= 0) {
            return i2;
        }
        this.f17850I.mo4546r(-mo4541m);
        return i2 - mo4541m;
    }

    /* renamed from: x2 */
    private int m20116x2(View view) {
        return mo3964Z(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.C0674p) view.getLayoutParams())).bottomMargin;
    }

    /* renamed from: y2 */
    private View m20117y2() {
        return mo3955T(0);
    }

    /* renamed from: z2 */
    private int m20118z2(View view) {
        return mo3967b0(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.C0674p) view.getLayoutParams())).leftMargin;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: B */
    public int mo3690B(RecyclerView.C0652a0 c0652a0) {
        return m20102h2(c0652a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: C */
    public int mo3643C(RecyclerView.C0652a0 c0652a0) {
        return m20103i2(c0652a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: D */
    public int mo3644D(RecyclerView.C0652a0 c0652a0) {
        return m20104j2(c0652a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: E */
    public int mo3691E(RecyclerView.C0652a0 c0652a0) {
        return m20102h2(c0652a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: F */
    public int mo3646F(RecyclerView.C0652a0 c0652a0) {
        return m20103i2(c0652a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: G */
    public int mo3647G(RecyclerView.C0652a0 c0652a0) {
        return m20104j2(c0652a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: G1 */
    public int mo3648G1(int i, RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0) {
        if (!mo16016k() || (this.f17864u == 0 && mo16016k())) {
            int m20070C2 = m20070C2(i, c0681v, c0652a0);
            this.f17858Q.clear();
            return m20070C2;
        }
        int m20071D2 = m20071D2(i);
        this.f17849H.f17873d += m20071D2;
        this.f17851J.mo4546r(-m20071D2);
        return m20071D2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: H1 */
    public void mo3692H1(int i) {
        this.f17853L = i;
        this.f17854M = Integer.MIN_VALUE;
        C4623e c4623e = this.f17852K;
        if (c4623e != null) {
            c4623e.m20228I();
        }
        mo3926D1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: I1 */
    public int mo3649I1(int i, RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0) {
        if (mo16016k() || (this.f17864u == 0 && !mo16016k())) {
            int m20070C2 = m20070C2(i, c0681v, c0652a0);
            this.f17858Q.clear();
            return m20070C2;
        }
        int m20071D2 = m20071D2(i);
        this.f17849H.f17873d += m20071D2;
        this.f17851J.mo4546r(-m20071D2);
        return m20071D2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: N0 */
    public void mo3945N0(RecyclerView.AbstractC0662h abstractC0662h, RecyclerView.AbstractC0662h abstractC0662h2) {
        mo4006t1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: O */
    public RecyclerView.C0674p mo3651O() {
        return new C4620c(-2, -2);
    }

    /* renamed from: O2 */
    public void mo16060O2(int i) {
        int i2 = this.f17866w;
        if (i2 != i) {
            if (i2 == 4 || i == 4) {
                mo4006t1();
                m20101g2();
            }
            this.f17866w = i;
            mo3926D1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: P */
    public RecyclerView.C0674p mo3653P(Context context, AttributeSet attributeSet) {
        return new C4620c(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: P0 */
    public void mo3948P0(RecyclerView recyclerView) {
        super.mo3948P0(recyclerView);
        this.f17860S = (View) recyclerView.getParent();
    }

    /* renamed from: P2 */
    public void mo16061P2(int i) {
        if (this.f17863t != i) {
            mo4006t1();
            this.f17863t = i;
            this.f17850I = null;
            this.f17851J = null;
            m20101g2();
            mo3926D1();
        }
    }

    /* renamed from: Q2 */
    public void mo16062Q2(int i) {
        if (i != 2) {
            int i2 = this.f17864u;
            if (i2 == i) {
                return;
            }
            if (i2 == 0 || i == 0) {
                mo4006t1();
                m20101g2();
            }
            this.f17864u = i;
            this.f17850I = null;
            this.f17851J = null;
            mo3926D1();
            return;
        }
        throw new UnsupportedOperationException("wrap_reverse is not supported in FlexboxLayoutManager");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: R0 */
    public void mo3699R0(RecyclerView recyclerView, RecyclerView.C0681v c0681v) {
        super.mo3699R0(recyclerView, c0681v);
        if (this.f17857P) {
            mo4009u1(c0681v);
            c0681v.mo4225c();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: T1 */
    public void mo3702T1(RecyclerView recyclerView, RecyclerView.C0652a0 c0652a0, int i) {
        C0743l c0743l = new C0743l(recyclerView.getContext());
        c0743l.mo4271p(i);
        mo3958U1(c0743l);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0686z.AbstractC0688b
    /* renamed from: a */
    public PointF mo3704a(int i) {
        if (mo3956U() == 0) {
            return null;
        }
        int i2 = i < mo3994o0(mo3955T(0)) ? -1 : 1;
        return mo16016k() ? new PointF(0.0f, i2) : new PointF(i2, 0.0f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: a1 */
    public void mo3660a1(RecyclerView recyclerView, int i, int i2) {
        super.mo3660a1(recyclerView, i, i2);
        m20087U2(i);
    }

    @Override // com.google.android.flexbox.AbstractC4625a
    /* renamed from: b */
    public void mo15990b(View view, int i, int i2, C4627c c4627c) {
        int mo4005t0;
        int mo3953S;
        mo4007u(view, f17843s);
        if (mo16016k()) {
            mo4005t0 = mo3987l0(view);
            mo3953S = mo3998q0(view);
        } else {
            mo4005t0 = mo4005t0(view);
            mo3953S = mo3953S(view);
        }
        int i3 = mo4005t0 + mo3953S;
        c4627c.f17903e += i3;
        c4627c.f17904f += i3;
    }

    @Override // com.google.android.flexbox.AbstractC4625a
    /* renamed from: c */
    public void mo15991c(C4627c c4627c) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: c1 */
    public void mo3662c1(RecyclerView recyclerView, int i, int i2, int i3) {
        super.mo3662c1(recyclerView, i, i2, i3);
        m20087U2(Math.min(i, i2));
    }

    @Override // com.google.android.flexbox.AbstractC4625a
    /* renamed from: d */
    public View mo15993d(int i) {
        return mo16013h(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: d1 */
    public void mo3663d1(RecyclerView recyclerView, int i, int i2) {
        super.mo3663d1(recyclerView, i, i2);
        m20087U2(i);
    }

    @Override // com.google.android.flexbox.AbstractC4625a
    /* renamed from: e */
    public int mo15994e(int i, int i2, int i3) {
        return RecyclerView.LayoutManager.m3638V(mo4010v0(), mo4012w0(), i2, i3, mo3721v());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: e1 */
    public void mo3971e1(RecyclerView recyclerView, int i, int i2) {
        super.mo3971e1(recyclerView, i, i2);
        m20087U2(i);
    }

    @Override // com.google.android.flexbox.AbstractC4625a
    /* renamed from: f */
    public void mo15995f(int i, View view) {
        this.f17858Q.put(i, view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: f1 */
    public void mo3664f1(RecyclerView recyclerView, int i, int i2, Object obj) {
        super.mo3664f1(recyclerView, i, i2, obj);
        m20087U2(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: g1 */
    public void mo3665g1(RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0) {
        int i;
        int i2;
        this.f17846C = c0681v;
        this.f17847D = c0652a0;
        int mo4027b = c0652a0.mo4027b();
        if (mo4027b != 0 || !c0652a0.mo4030e()) {
            m20082N2();
            m20106l2();
            m20105k2();
            this.f17845B.mo16110t(mo4027b);
            this.f17845B.mo16111u(mo4027b);
            this.f17845B.mo16109s(mo4027b);
            this.f17848G.f17896j = false;
            C4623e c4623e = this.f17852K;
            if (c4623e != null && c4623e.m20227H(mo4027b)) {
                this.f17853L = this.f17852K.f17897a;
            }
            if (!this.f17849H.f17875f || this.f17853L != -1 || this.f17852K != null) {
                this.f17849H.m20180s();
                m20086T2(c0652a0, this.f17849H);
                this.f17849H.f17875f = true;
            }
            mo3930H(c0681v);
            if (this.f17849H.f17874e) {
                m20093Y2(this.f17849H, false, true);
            } else {
                m20091X2(this.f17849H, false, true);
            }
            m20088V2(mo4027b);
            if (this.f17849H.f17874e) {
                m20107m2(c0681v, c0652a0, this.f17848G);
                i2 = this.f17848G.f17891e;
                m20091X2(this.f17849H, true, false);
                m20107m2(c0681v, c0652a0, this.f17848G);
                i = this.f17848G.f17891e;
            } else {
                m20107m2(c0681v, c0652a0, this.f17848G);
                i = this.f17848G.f17891e;
                m20093Y2(this.f17849H, true, false);
                m20107m2(c0681v, c0652a0, this.f17848G);
                i2 = this.f17848G.f17891e;
            }
            if (mo3956U() <= 0) {
                return;
            }
            if (this.f17849H.f17874e) {
                m20115w2(i2 + m20114v2(i, c0681v, c0652a0, true), c0681v, c0652a0, false);
            } else {
                m20114v2(i + m20115w2(i2, c0681v, c0652a0, true), c0681v, c0652a0, false);
            }
        }
    }

    @Override // com.google.android.flexbox.AbstractC4625a
    public int getAlignContent() {
        return 5;
    }

    @Override // com.google.android.flexbox.AbstractC4625a
    public int getAlignItems() {
        return this.f17866w;
    }

    @Override // com.google.android.flexbox.AbstractC4625a
    public int getFlexDirection() {
        return this.f17863t;
    }

    @Override // com.google.android.flexbox.AbstractC4625a
    public int getFlexItemCount() {
        return this.f17847D.mo4027b();
    }

    @Override // com.google.android.flexbox.AbstractC4625a
    public List<C4627c> getFlexLinesInternal() {
        return this.f17844A;
    }

    @Override // com.google.android.flexbox.AbstractC4625a
    public int getFlexWrap() {
        return this.f17864u;
    }

    @Override // com.google.android.flexbox.AbstractC4625a
    public int getLargestMainSize() {
        if (this.f17844A.size() == 0) {
            return 0;
        }
        int i = Integer.MIN_VALUE;
        int size = this.f17844A.size();
        for (int i2 = 0; i2 < size; i2++) {
            i = Math.max(i, this.f17844A.get(i2).f17903e);
        }
        return i;
    }

    @Override // com.google.android.flexbox.AbstractC4625a
    public int getMaxLine() {
        return this.f17867x;
    }

    @Override // com.google.android.flexbox.AbstractC4625a
    public int getSumOfCrossSize() {
        int size = this.f17844A.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += this.f17844A.get(i2).f17905g;
        }
        return i;
    }

    @Override // com.google.android.flexbox.AbstractC4625a
    /* renamed from: h */
    public View mo16013h(int i) {
        View view = this.f17858Q.get(i);
        return view != null ? view : this.f17846C.mo4237o(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: h1 */
    public void mo3667h1(RecyclerView.C0652a0 c0652a0) {
        super.mo3667h1(c0652a0);
        this.f17852K = null;
        this.f17853L = -1;
        this.f17854M = Integer.MIN_VALUE;
        this.f17861T = -1;
        this.f17849H.m20180s();
        this.f17858Q.clear();
    }

    @Override // com.google.android.flexbox.AbstractC4625a
    /* renamed from: i */
    public int mo16014i(View view, int i, int i2) {
        int mo4005t0;
        int mo3953S;
        if (mo16016k()) {
            mo4005t0 = mo3987l0(view);
            mo3953S = mo3998q0(view);
        } else {
            mo4005t0 = mo4005t0(view);
            mo3953S = mo3953S(view);
        }
        return mo4005t0 + mo3953S;
    }

    @Override // com.google.android.flexbox.AbstractC4625a
    /* renamed from: j */
    public int mo16015j(int i, int i2, int i3) {
        return RecyclerView.LayoutManager.m3638V(mo3980h0(), mo3981i0(), i2, i3, mo3722w());
    }

    @Override // com.google.android.flexbox.AbstractC4625a
    /* renamed from: k */
    public boolean mo16016k() {
        int i = this.f17863t;
        return i == 0 || i == 1;
    }

    @Override // com.google.android.flexbox.AbstractC4625a
    /* renamed from: l */
    public int mo16017l(View view) {
        int mo3987l0;
        int mo3998q0;
        if (mo16016k()) {
            mo3987l0 = mo4005t0(view);
            mo3998q0 = mo3953S(view);
        } else {
            mo3987l0 = mo3987l0(view);
            mo3998q0 = mo3998q0(view);
        }
        return mo3987l0 + mo3998q0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: l1 */
    public void mo3714l1(Parcelable parcelable) {
        if (parcelable instanceof C4623e) {
            this.f17852K = (C4623e) parcelable;
            mo3926D1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: m1 */
    public Parcelable mo3716m1() {
        if (this.f17852K != null) {
            return new C4623e(this.f17852K);
        }
        C4623e c4623e = new C4623e();
        if (mo3956U() > 0) {
            View m20117y2 = m20117y2();
            c4623e.f17897a = mo3994o0(m20117y2);
            c4623e.f17898b = this.f17850I.mo4535g(m20117y2) - this.f17850I.mo4541m();
        } else {
            c4623e.m20228I();
        }
        return c4623e;
    }

    /* renamed from: p2 */
    public int mo16063p2() {
        View m20112t2 = m20112t2(0, mo3956U(), false);
        if (m20112t2 == null) {
            return -1;
        }
        return mo3994o0(m20112t2);
    }

    /* renamed from: s2 */
    public int mo16064s2() {
        View m20112t2 = m20112t2(mo3956U() - 1, -1, false);
        if (m20112t2 == null) {
            return -1;
        }
        return mo3994o0(m20112t2);
    }

    @Override // com.google.android.flexbox.AbstractC4625a
    public void setFlexLines(List<C4627c> list) {
        this.f17844A = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: v */
    public boolean mo3721v() {
        if (this.f17864u == 0) {
            return mo16016k();
        }
        if (mo16016k()) {
            int mo4010v0 = mo4010v0();
            View view = this.f17860S;
            if (mo4010v0 <= (view != null ? view.getWidth() : 0)) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: w */
    public boolean mo3722w() {
        if (this.f17864u == 0) {
            return !mo16016k();
        }
        if (mo16016k()) {
            return true;
        }
        int mo3980h0 = mo3980h0();
        View view = this.f17860S;
        return mo3980h0 > (view != null ? view.getHeight() : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: x */
    public boolean mo3674x(RecyclerView.C0674p c0674p) {
        return c0674p instanceof C4620c;
    }
}
