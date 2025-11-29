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
import androidx.recyclerview.widget.AbstractC0771o;
import androidx.recyclerview.widget.C0767l;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.flexbox.C4723d;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class FlexboxLayoutManager extends RecyclerView.LayoutManager implements AbstractC4720a, RecyclerView.AbstractC0703z.AbstractC0705b {

    /* renamed from: s */
    private static final Rect f18029s = new Rect();

    /* renamed from: A */
    private List<C4722c> f18030A;

    /* renamed from: B */
    private final C4723d f18031B;

    /* renamed from: C */
    private RecyclerView.C0698v f18032C;

    /* renamed from: D */
    private RecyclerView.C0669a0 f18033D;

    /* renamed from: G */
    private C4717d f18034G;

    /* renamed from: H */
    private C4714b f18035H;

    /* renamed from: I */
    private AbstractC0771o f18036I;

    /* renamed from: J */
    private AbstractC0771o f18037J;

    /* renamed from: K */
    private C4718e f18038K;

    /* renamed from: L */
    private int f18039L;

    /* renamed from: M */
    private int f18040M;

    /* renamed from: N */
    private int f18041N;

    /* renamed from: O */
    private int f18042O;

    /* renamed from: P */
    private boolean f18043P;

    /* renamed from: Q */
    private SparseArray<View> f18044Q;

    /* renamed from: R */
    private final Context f18045R;

    /* renamed from: S */
    private View f18046S;

    /* renamed from: T */
    private int f18047T;

    /* renamed from: U */
    private C4723d.C4725b f18048U;

    /* renamed from: t */
    private int f18049t;

    /* renamed from: u */
    private int f18050u;

    /* renamed from: v */
    private int f18051v;

    /* renamed from: w */
    private int f18052w;

    /* renamed from: x */
    private int f18053x;

    /* renamed from: y */
    private boolean f18054y;

    /* renamed from: z */
    private boolean f18055z;

    /* renamed from: com.google.android.flexbox.FlexboxLayoutManager$b */
    /* loaded from: classes.dex */
    public class C4714b {

        /* renamed from: a */
        private int f18056a;

        /* renamed from: b */
        private int f18057b;

        /* renamed from: c */
        private int f18058c;

        /* renamed from: d */
        private int f18059d;

        /* renamed from: e */
        private boolean f18060e;

        /* renamed from: f */
        private boolean f18061f;

        /* renamed from: g */
        private boolean f18062g;

        private C4714b() {
            FlexboxLayoutManager.this = r1;
            this.f18059d = 0;
        }

        /* renamed from: q */
        public void m11560q() {
            int mo24141m;
            if (FlexboxLayoutManager.this.mo11514k() || !FlexboxLayoutManager.this.f18054y) {
                if (!this.f18060e) {
                    mo24141m = FlexboxLayoutManager.this.f18036I.mo24141m();
                }
                mo24141m = FlexboxLayoutManager.this.f18036I.mo24145i();
            } else {
                if (!this.f18060e) {
                    mo24141m = FlexboxLayoutManager.this.m24621v0() - FlexboxLayoutManager.this.f18036I.mo24141m();
                }
                mo24141m = FlexboxLayoutManager.this.f18036I.mo24145i();
            }
            this.f18058c = mo24141m;
        }

        /* renamed from: r */
        public void m11559r(View view) {
            int mo24147g;
            int mo24150d;
            AbstractC0771o abstractC0771o = FlexboxLayoutManager.this.f18050u == 0 ? FlexboxLayoutManager.this.f18037J : FlexboxLayoutManager.this.f18036I;
            if (FlexboxLayoutManager.this.mo11514k() || !FlexboxLayoutManager.this.f18054y) {
                if (this.f18060e) {
                    mo24150d = abstractC0771o.mo24150d(view);
                    this.f18058c = mo24150d + abstractC0771o.m24152o();
                } else {
                    mo24147g = abstractC0771o.mo24147g(view);
                    this.f18058c = mo24147g;
                }
            } else if (this.f18060e) {
                mo24150d = abstractC0771o.mo24147g(view);
                this.f18058c = mo24150d + abstractC0771o.m24152o();
            } else {
                mo24147g = abstractC0771o.mo24150d(view);
                this.f18058c = mo24147g;
            }
            this.f18056a = FlexboxLayoutManager.this.m24639o0(view);
            int i = 0;
            this.f18062g = false;
            int[] iArr = FlexboxLayoutManager.this.f18031B.f18105c;
            int i2 = this.f18056a;
            if (i2 == -1) {
                i2 = 0;
            }
            int i3 = iArr[i2];
            if (i3 != -1) {
                i = i3;
            }
            this.f18057b = i;
            if (FlexboxLayoutManager.this.f18030A.size() > this.f18057b) {
                this.f18056a = ((C4722c) FlexboxLayoutManager.this.f18030A.get(this.f18057b)).f18099o;
            }
        }

        /* renamed from: s */
        public void m11558s() {
            this.f18056a = -1;
            this.f18057b = -1;
            this.f18058c = Integer.MIN_VALUE;
            boolean z = false;
            this.f18061f = false;
            this.f18062g = false;
            if (!FlexboxLayoutManager.this.mo11514k() ? !(FlexboxLayoutManager.this.f18050u != 0 ? FlexboxLayoutManager.this.f18050u != 2 : FlexboxLayoutManager.this.f18049t != 3) : !(FlexboxLayoutManager.this.f18050u != 0 ? FlexboxLayoutManager.this.f18050u != 2 : FlexboxLayoutManager.this.f18049t != 1)) {
                z = true;
            }
            this.f18060e = z;
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.f18056a + ", mFlexLinePosition=" + this.f18057b + ", mCoordinate=" + this.f18058c + ", mPerpendicularCoordinate=" + this.f18059d + ", mLayoutFromEnd=" + this.f18060e + ", mValid=" + this.f18061f + ", mAssignedFromSavedState=" + this.f18062g + '}';
        }
    }

    /* renamed from: com.google.android.flexbox.FlexboxLayoutManager$c */
    /* loaded from: classes.dex */
    public static class C4715c extends RecyclerView.C0691p implements AbstractC4721b {
        public static final Parcelable.Creator<C4715c> CREATOR = new C4716a();

        /* renamed from: e */
        private float f18064e;

        /* renamed from: f */
        private float f18065f;

        /* renamed from: g */
        private int f18066g;

        /* renamed from: h */
        private float f18067h;

        /* renamed from: i */
        private int f18068i;

        /* renamed from: j */
        private int f18069j;

        /* renamed from: k */
        private int f18070k;

        /* renamed from: l */
        private int f18071l;

        /* renamed from: m */
        private boolean f18072m;

        /* renamed from: com.google.android.flexbox.FlexboxLayoutManager$c$a */
        /* loaded from: classes.dex */
        static class C4716a implements Parcelable.Creator<C4715c> {
            C4716a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C4715c createFromParcel(Parcel parcel) {
                return new C4715c(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public C4715c[] newArray(int i) {
                return new C4715c[i];
            }
        }

        public C4715c(int i, int i2) {
            super(i, i2);
            this.f18064e = 0.0f;
            this.f18065f = 1.0f;
            this.f18066g = -1;
            this.f18067h = -1.0f;
            this.f18070k = 16777215;
            this.f18071l = 16777215;
        }

        public C4715c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f18064e = 0.0f;
            this.f18065f = 1.0f;
            this.f18066g = -1;
            this.f18067h = -1.0f;
            this.f18070k = 16777215;
            this.f18071l = 16777215;
        }

        protected C4715c(Parcel parcel) {
            super(-2, -2);
            this.f18064e = 0.0f;
            this.f18065f = 1.0f;
            this.f18066g = -1;
            this.f18067h = -1.0f;
            this.f18070k = 16777215;
            this.f18071l = 16777215;
            this.f18064e = parcel.readFloat();
            this.f18065f = parcel.readFloat();
            this.f18066g = parcel.readInt();
            this.f18067h = parcel.readFloat();
            this.f18068i = parcel.readInt();
            this.f18069j = parcel.readInt();
            this.f18070k = parcel.readInt();
            this.f18071l = parcel.readInt();
            this.f18072m = parcel.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }

        @Override // com.google.android.flexbox.AbstractC4721b
        /* renamed from: B */
        public int mo11512B() {
            return this.f18070k;
        }

        @Override // com.google.android.flexbox.AbstractC4721b
        /* renamed from: a */
        public int mo11511a() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // com.google.android.flexbox.AbstractC4721b
        /* renamed from: d */
        public int mo11510d() {
            return this.f18066g;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.google.android.flexbox.AbstractC4721b
        /* renamed from: e */
        public float mo11509e() {
            return this.f18065f;
        }

        @Override // com.google.android.flexbox.AbstractC4721b
        /* renamed from: g */
        public int mo11508g() {
            return this.f18068i;
        }

        @Override // com.google.android.flexbox.AbstractC4721b
        public int getHeight() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // com.google.android.flexbox.AbstractC4721b
        public int getOrder() {
            return 1;
        }

        @Override // com.google.android.flexbox.AbstractC4721b
        /* renamed from: h */
        public void mo11507h(int i) {
            this.f18068i = i;
        }

        @Override // com.google.android.flexbox.AbstractC4721b
        /* renamed from: i */
        public int mo11506i() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // com.google.android.flexbox.AbstractC4721b
        /* renamed from: j */
        public int mo11505j() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // com.google.android.flexbox.AbstractC4721b
        /* renamed from: l */
        public int mo11504l() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.google.android.flexbox.AbstractC4721b
        /* renamed from: m */
        public void mo11503m(int i) {
            this.f18069j = i;
        }

        @Override // com.google.android.flexbox.AbstractC4721b
        /* renamed from: o */
        public float mo11502o() {
            return this.f18064e;
        }

        @Override // com.google.android.flexbox.AbstractC4721b
        /* renamed from: r */
        public float mo11501r() {
            return this.f18067h;
        }

        @Override // com.google.android.flexbox.AbstractC4721b
        /* renamed from: u */
        public int mo11500u() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // com.google.android.flexbox.AbstractC4721b
        /* renamed from: w */
        public int mo11499w() {
            return this.f18069j;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeFloat(this.f18064e);
            parcel.writeFloat(this.f18065f);
            parcel.writeInt(this.f18066g);
            parcel.writeFloat(this.f18067h);
            parcel.writeInt(this.f18068i);
            parcel.writeInt(this.f18069j);
            parcel.writeInt(this.f18070k);
            parcel.writeInt(this.f18071l);
            parcel.writeByte(this.f18072m ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        @Override // com.google.android.flexbox.AbstractC4721b
        /* renamed from: x */
        public boolean mo11498x() {
            return this.f18072m;
        }

        @Override // com.google.android.flexbox.AbstractC4721b
        /* renamed from: y */
        public int mo11497y() {
            return this.f18071l;
        }
    }

    /* renamed from: com.google.android.flexbox.FlexboxLayoutManager$d */
    /* loaded from: classes.dex */
    public static class C4717d {

        /* renamed from: a */
        private int f18073a;

        /* renamed from: b */
        private boolean f18074b;

        /* renamed from: c */
        private int f18075c;

        /* renamed from: d */
        private int f18076d;

        /* renamed from: e */
        private int f18077e;

        /* renamed from: f */
        private int f18078f;

        /* renamed from: g */
        private int f18079g;

        /* renamed from: h */
        private int f18080h;

        /* renamed from: i */
        private int f18081i;

        /* renamed from: j */
        private boolean f18082j;

        private C4717d() {
            this.f18080h = 1;
            this.f18081i = 1;
        }

        /* renamed from: i */
        static /* synthetic */ int m11547i(C4717d c4717d) {
            int i = c4717d.f18075c;
            c4717d.f18075c = i + 1;
            return i;
        }

        /* renamed from: j */
        static /* synthetic */ int m11546j(C4717d c4717d) {
            int i = c4717d.f18075c;
            c4717d.f18075c = i - 1;
            return i;
        }

        /* renamed from: w */
        public boolean m11533w(RecyclerView.C0669a0 c0669a0, List<C4722c> list) {
            int i;
            int i2 = this.f18076d;
            return i2 >= 0 && i2 < c0669a0.m24610b() && (i = this.f18075c) >= 0 && i < list.size();
        }

        public String toString() {
            return "LayoutState{mAvailable=" + this.f18073a + ", mFlexLinePosition=" + this.f18075c + ", mPosition=" + this.f18076d + ", mOffset=" + this.f18077e + ", mScrollingOffset=" + this.f18078f + ", mLastScrollDelta=" + this.f18079g + ", mItemDirection=" + this.f18080h + ", mLayoutDirection=" + this.f18081i + '}';
        }
    }

    /* renamed from: com.google.android.flexbox.FlexboxLayoutManager$e */
    /* loaded from: classes.dex */
    public static class C4718e implements Parcelable {
        public static final Parcelable.Creator<C4718e> CREATOR = new C4719a();

        /* renamed from: a */
        private int f18083a;

        /* renamed from: b */
        private int f18084b;

        /* renamed from: com.google.android.flexbox.FlexboxLayoutManager$e$a */
        /* loaded from: classes.dex */
        static class C4719a implements Parcelable.Creator<C4718e> {
            C4719a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C4718e createFromParcel(Parcel parcel) {
                return new C4718e(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public C4718e[] newArray(int i) {
                return new C4718e[i];
            }
        }

        C4718e() {
        }

        private C4718e(Parcel parcel) {
            this.f18083a = parcel.readInt();
            this.f18084b = parcel.readInt();
        }

        private C4718e(C4718e c4718e) {
            this.f18083a = c4718e.f18083a;
            this.f18084b = c4718e.f18084b;
        }

        /* renamed from: H */
        public boolean m11527H(int i) {
            int i2 = this.f18083a;
            return i2 >= 0 && i2 < i;
        }

        /* renamed from: I */
        public void m11526I() {
            this.f18083a = -1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "SavedState{mAnchorPosition=" + this.f18083a + ", mAnchorOffset=" + this.f18084b + '}';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f18083a);
            parcel.writeInt(this.f18084b);
        }
    }

    public FlexboxLayoutManager(Context context) {
        this(context, 0, 1);
    }

    public FlexboxLayoutManager(Context context, int i, int i2) {
        this.f18053x = -1;
        this.f18030A = new ArrayList();
        this.f18031B = new C4723d(this);
        this.f18035H = new C4714b();
        this.f18039L = -1;
        this.f18040M = Integer.MIN_VALUE;
        this.f18041N = Integer.MIN_VALUE;
        this.f18042O = Integer.MIN_VALUE;
        this.f18044Q = new SparseArray<>();
        this.f18047T = -1;
        this.f18048U = new C4723d.C4725b();
        m11627P2(i);
        m11625Q2(i2);
        m11629O2(4);
        m24691J1(true);
        this.f18045R = context;
    }

    public FlexboxLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        int i3;
        this.f18053x = -1;
        this.f18030A = new ArrayList();
        this.f18031B = new C4723d(this);
        this.f18035H = new C4714b();
        this.f18039L = -1;
        this.f18040M = Integer.MIN_VALUE;
        this.f18041N = Integer.MIN_VALUE;
        this.f18042O = Integer.MIN_VALUE;
        this.f18044Q = new SparseArray<>();
        this.f18047T = -1;
        this.f18048U = new C4723d.C4725b();
        RecyclerView.LayoutManager.Properties m24636p0 = RecyclerView.LayoutManager.m24636p0(context, attributeSet, i, i2);
        int i4 = m24636p0.orientation;
        if (i4 != 0) {
            if (i4 == 1) {
                i3 = m24636p0.reverseLayout ? 3 : 2;
                m11627P2(i3);
            }
        } else if (m24636p0.reverseLayout) {
            m11627P2(1);
        } else {
            i3 = 0;
            m11627P2(i3);
        }
        m11625Q2(1);
        m11629O2(4);
        m24691J1(true);
        this.f18045R = context;
    }

    /* renamed from: A2 */
    private int m11650A2(View view) {
        return m24655e0(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.C0691p) view.getLayoutParams())).rightMargin;
    }

    /* renamed from: B2 */
    private int m11648B2(View view) {
        return m24654f0(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.C0691p) view.getLayoutParams())).topMargin;
    }

    /* renamed from: C2 */
    private int m11646C2(int i, RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        if (m24672U() == 0 || i == 0) {
            return 0;
        }
        m11593l2();
        int i2 = 1;
        this.f18034G.f18082j = true;
        boolean z = !mo11514k() && this.f18054y;
        if (!z ? i <= 0 : i >= 0) {
            i2 = -1;
        }
        int abs = Math.abs(i);
        m11618W2(i2, abs);
        int m11591m2 = this.f18034G.f18078f + m11591m2(c0698v, c0669a0, this.f18034G);
        if (m11591m2 < 0) {
            return 0;
        }
        if (z) {
            if (abs > m11591m2) {
                i = (-i2) * m11591m2;
            }
        } else if (abs > m11591m2) {
            i = i2 * m11591m2;
        }
        this.f18036I.mo24137r(-i);
        this.f18034G.f18079g = i;
        return i;
    }

    /* renamed from: D2 */
    private int m11644D2(int i) {
        int i2;
        boolean z = false;
        if (m24672U() == 0 || i == 0) {
            return 0;
        }
        m11593l2();
        boolean mo11514k = mo11514k();
        View view = this.f18046S;
        int width = mo11514k ? view.getWidth() : view.getHeight();
        int m24621v0 = mo11514k ? m24621v0() : m24652h0();
        if (m24647k0() == 1) {
            z = true;
        }
        if (z) {
            int abs = Math.abs(i);
            if (i < 0) {
                i2 = Math.min((m24621v0 + this.f18035H.f18059d) - width, abs);
                return -i2;
            } else if (this.f18035H.f18059d + i <= 0) {
                return i;
            }
        } else if (i > 0) {
            return Math.min((m24621v0 - this.f18035H.f18059d) - width, i);
        } else {
            if (this.f18035H.f18059d + i >= 0) {
                return i;
            }
        }
        i2 = this.f18035H.f18059d;
        return -i2;
    }

    /* renamed from: E0 */
    private static boolean m11642E0(int i, int i2, int i3) {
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
    private boolean m11641E2(View view, boolean z) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int m24621v0 = m24621v0() - getPaddingRight();
        int m24652h0 = m24652h0() - getPaddingBottom();
        int m11577z2 = m11577z2(view);
        int m11648B2 = m11648B2(view);
        int m11650A2 = m11650A2(view);
        int m11579x2 = m11579x2(view);
        return z ? (paddingLeft <= m11577z2 && m24621v0 >= m11650A2) && (paddingTop <= m11648B2 && m24652h0 >= m11579x2) : (m11577z2 >= m24621v0 || m11650A2 >= paddingLeft) && (m11648B2 >= m24652h0 || m11579x2 >= paddingTop);
    }

    /* renamed from: F2 */
    private int m11639F2(C4722c c4722c, C4717d c4717d) {
        return mo11514k() ? m11637G2(c4722c, c4717d) : m11636H2(c4722c, c4717d);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00ce  */
    /* renamed from: G2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int m11637G2(C4722c c4722c, C4717d c4717d) {
        float f;
        float f2;
        float f3;
        int m11495b;
        int i;
        C4715c c4715c;
        C4723d c4723d;
        int round;
        int round2;
        int measuredHeight;
        View view;
        C4722c c4722c2;
        int i2;
        int i3;
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int m24621v0 = m24621v0();
        int i4 = c4717d.f18077e;
        if (c4717d.f18081i == -1) {
            i4 -= c4722c.f18091g;
        }
        int i5 = i4;
        int i6 = c4717d.f18076d;
        int i7 = this.f18051v;
        int i8 = 1;
        if (i7 != 0) {
            if (i7 == 1) {
                int i9 = c4722c.f18089e;
                f3 = 0.0f;
                f2 = i9 - paddingLeft;
                f = (m24621v0 - i9) + paddingRight;
            } else if (i7 == 2) {
                int i10 = c4722c.f18089e;
                f = paddingLeft + ((m24621v0 - i10) / 2.0f);
                f2 = (m24621v0 - paddingRight) - ((m24621v0 - i10) / 2.0f);
            } else if (i7 == 3) {
                f = paddingLeft;
                f3 = (m24621v0 - c4722c.f18089e) / (c4722c.f18092h != 1 ? i2 - 1 : 1.0f);
                f2 = m24621v0 - paddingRight;
            } else if (i7 == 4) {
                int i11 = c4722c.f18092h;
                f3 = i11 != 0 ? (m24621v0 - c4722c.f18089e) / i11 : 0.0f;
                float f4 = f3 / 2.0f;
                f = paddingLeft + f4;
                f2 = (m24621v0 - paddingRight) - f4;
            } else if (i7 != 5) {
                throw new IllegalStateException("Invalid justifyContent is set: " + this.f18051v);
            } else {
                f3 = c4722c.f18092h != 0 ? (m24621v0 - c4722c.f18089e) / (i3 + 1) : 0.0f;
                f = paddingLeft + f3;
                f2 = (m24621v0 - paddingRight) - f3;
            }
            float f5 = f - this.f18035H.f18059d;
            float f6 = f2 - this.f18035H.f18059d;
            float max = Math.max(f3, 0.0f);
            int i12 = 0;
            m11495b = c4722c.m11495b();
            i = i6;
            while (i < i6 + m11495b) {
                View mo11517h = mo11517h(i);
                if (mo11517h != null) {
                    if (c4717d.f18081i == i8) {
                        m24624u(mo11517h, f18029s);
                        m24640o(mo11517h);
                    } else {
                        m24624u(mo11517h, f18029s);
                        m24637p(mo11517h, i12);
                        i12++;
                    }
                    int i13 = i12;
                    C4723d c4723d2 = this.f18031B;
                    long j = c4723d2.f18106d[i];
                    int m11442y = c4723d2.m11442y(j);
                    int m11443x = this.f18031B.m11443x(j);
                    C4715c c4715c2 = (C4715c) mo11517h.getLayoutParams();
                    if (m11626Q1(mo11517h, m11442y, m11443x, c4715c2)) {
                        mo11517h.measure(m11442y, m11443x);
                    }
                    float m24645l0 = f5 + ((ViewGroup.MarginLayoutParams) c4715c2).leftMargin + m24645l0(mo11517h);
                    float m24633q0 = f6 - (((ViewGroup.MarginLayoutParams) c4715c2).rightMargin + m24633q0(mo11517h));
                    int m24626t0 = i5 + m24626t0(mo11517h);
                    if (this.f18054y) {
                        c4723d = this.f18031B;
                        round = Math.round(m24633q0) - mo11517h.getMeasuredWidth();
                        round2 = Math.round(m24633q0);
                        view = mo11517h;
                        c4722c2 = c4722c;
                        c4715c = c4715c2;
                        measuredHeight = m24626t0 + mo11517h.getMeasuredHeight();
                    } else {
                        c4715c = c4715c2;
                        c4723d = this.f18031B;
                        round = Math.round(m24645l0);
                        round2 = Math.round(m24645l0) + mo11517h.getMeasuredWidth();
                        measuredHeight = m24626t0 + mo11517h.getMeasuredHeight();
                        view = mo11517h;
                        c4722c2 = c4722c;
                    }
                    c4723d.m11476Q(view, c4722c2, round, m24626t0, round2, measuredHeight);
                    i12 = i13;
                    f5 = m24645l0 + mo11517h.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c4715c).rightMargin + m24633q0(mo11517h) + max;
                    f6 = m24633q0 - (((mo11517h.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c4715c).leftMargin) + m24645l0(mo11517h)) + max);
                }
                i++;
                i8 = 1;
            }
            c4717d.f18075c += this.f18034G.f18081i;
            return c4722c.m11496a();
        }
        f = paddingLeft;
        f2 = m24621v0 - paddingRight;
        f3 = 0.0f;
        float f52 = f - this.f18035H.f18059d;
        float f62 = f2 - this.f18035H.f18059d;
        float max2 = Math.max(f3, 0.0f);
        int i122 = 0;
        m11495b = c4722c.m11495b();
        i = i6;
        while (i < i6 + m11495b) {
        }
        c4717d.f18075c += this.f18034G.f18081i;
        return c4722c.m11496a();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00d4  */
    /* renamed from: H2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int m11636H2(C4722c c4722c, C4717d c4717d) {
        float f;
        float f2;
        float f3;
        int m11495b;
        int i;
        float f4;
        C4715c c4715c;
        View view;
        int i2;
        C4723d c4723d;
        int round;
        int measuredWidth;
        int round2;
        View view2;
        C4722c c4722c2;
        int i3;
        int i4;
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int m24652h0 = m24652h0();
        int i5 = c4717d.f18077e;
        int i6 = c4717d.f18077e;
        if (c4717d.f18081i == -1) {
            int i7 = c4722c.f18091g;
            i5 -= i7;
            i6 += i7;
        }
        int i8 = i5;
        int i9 = i6;
        int i10 = c4717d.f18076d;
        int i11 = this.f18051v;
        if (i11 != 0) {
            if (i11 == 1) {
                int i12 = c4722c.f18089e;
                f3 = 0.0f;
                f2 = i12 - paddingTop;
                f = (m24652h0 - i12) + paddingBottom;
            } else if (i11 == 2) {
                int i13 = c4722c.f18089e;
                f = paddingTop + ((m24652h0 - i13) / 2.0f);
                f2 = (m24652h0 - paddingBottom) - ((m24652h0 - i13) / 2.0f);
            } else if (i11 == 3) {
                f = paddingTop;
                f3 = (m24652h0 - c4722c.f18089e) / (c4722c.f18092h != 1 ? i3 - 1 : 1.0f);
                f2 = m24652h0 - paddingBottom;
            } else if (i11 == 4) {
                int i14 = c4722c.f18092h;
                f3 = i14 != 0 ? (m24652h0 - c4722c.f18089e) / i14 : 0.0f;
                float f5 = f3 / 2.0f;
                f = paddingTop + f5;
                f2 = (m24652h0 - paddingBottom) - f5;
            } else if (i11 != 5) {
                throw new IllegalStateException("Invalid justifyContent is set: " + this.f18051v);
            } else {
                f3 = c4722c.f18092h != 0 ? (m24652h0 - c4722c.f18089e) / (i4 + 1) : 0.0f;
                f = paddingTop + f3;
                f2 = (m24652h0 - paddingBottom) - f3;
            }
            float f6 = f - this.f18035H.f18059d;
            float f7 = f2 - this.f18035H.f18059d;
            float max = Math.max(f3, 0.0f);
            int i15 = 0;
            m11495b = c4722c.m11495b();
            i = i10;
            while (i < i10 + m11495b) {
                View mo11517h = mo11517h(i);
                if (mo11517h == null) {
                    i2 = i;
                    f4 = max;
                } else {
                    C4723d c4723d2 = this.f18031B;
                    f4 = max;
                    long j = c4723d2.f18106d[i];
                    int m11442y = c4723d2.m11442y(j);
                    int m11443x = this.f18031B.m11443x(j);
                    if (m11626Q1(mo11517h, m11442y, m11443x, (C4715c) mo11517h.getLayoutParams())) {
                        mo11517h.measure(m11442y, m11443x);
                    }
                    float m24626t0 = f6 + ((ViewGroup.MarginLayoutParams) c4715c).topMargin + m24626t0(mo11517h);
                    float m24675S = f7 - (((ViewGroup.MarginLayoutParams) c4715c).rightMargin + m24675S(mo11517h));
                    if (c4717d.f18081i == 1) {
                        m24624u(mo11517h, f18029s);
                        m24640o(mo11517h);
                    } else {
                        m24624u(mo11517h, f18029s);
                        m24637p(mo11517h, i15);
                        i15++;
                    }
                    int i16 = i15;
                    int m24645l0 = i8 + m24645l0(mo11517h);
                    int m24633q0 = i9 - m24633q0(mo11517h);
                    boolean z = this.f18054y;
                    if (!z) {
                        view = mo11517h;
                        i2 = i;
                        if (this.f18055z) {
                            c4723d = this.f18031B;
                            round = Math.round(m24675S) - view.getMeasuredHeight();
                            measuredWidth = m24645l0 + view.getMeasuredWidth();
                            round2 = Math.round(m24675S);
                        } else {
                            c4723d = this.f18031B;
                            round = Math.round(m24626t0);
                            measuredWidth = m24645l0 + view.getMeasuredWidth();
                            round2 = Math.round(m24626t0) + view.getMeasuredHeight();
                        }
                        view2 = view;
                        c4722c2 = c4722c;
                    } else if (this.f18055z) {
                        c4723d = this.f18031B;
                        m24645l0 = m24633q0 - mo11517h.getMeasuredWidth();
                        view2 = mo11517h;
                        c4722c2 = c4722c;
                        round = Math.round(m24675S) - mo11517h.getMeasuredHeight();
                        view = mo11517h;
                        measuredWidth = m24633q0;
                        i2 = i;
                        round2 = Math.round(m24675S);
                    } else {
                        view = mo11517h;
                        i2 = i;
                        c4723d = this.f18031B;
                        m24645l0 = m24633q0 - view.getMeasuredWidth();
                        round = Math.round(m24626t0);
                        round2 = Math.round(m24626t0) + view.getMeasuredHeight();
                        view2 = view;
                        c4722c2 = c4722c;
                        measuredWidth = m24633q0;
                    }
                    c4723d.m11475R(view2, c4722c2, z, m24645l0, round, measuredWidth, round2);
                    View view3 = view;
                    f6 = m24626t0 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c4715c).topMargin + m24675S(view3) + f4;
                    i15 = i16;
                    f7 = m24675S - (((view3.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c4715c).bottomMargin) + m24626t0(view3)) + f4);
                }
                i = i2 + 1;
                max = f4;
            }
            c4717d.f18075c += this.f18034G.f18081i;
            return c4722c.m11496a();
        }
        f = paddingTop;
        f2 = m24652h0 - paddingBottom;
        f3 = 0.0f;
        float f62 = f - this.f18035H.f18059d;
        float f72 = f2 - this.f18035H.f18059d;
        float max2 = Math.max(f3, 0.0f);
        int i152 = 0;
        m11495b = c4722c.m11495b();
        i = i10;
        while (i < i10 + m11495b) {
        }
        c4717d.f18075c += this.f18034G.f18081i;
        return c4722c.m11496a();
    }

    /* renamed from: I2 */
    private void m11635I2(RecyclerView.C0698v c0698v, C4717d c4717d) {
        if (!c4717d.f18082j) {
            return;
        }
        if (c4717d.f18081i == -1) {
            m11633K2(c0698v, c4717d);
        } else {
            m11632L2(c0698v, c4717d);
        }
    }

    /* renamed from: J2 */
    private void m11634J2(RecyclerView.C0698v c0698v, int i, int i2) {
        while (i2 >= i) {
            m24616x1(i2, c0698v);
            i2--;
        }
    }

    /* renamed from: K2 */
    private void m11633K2(RecyclerView.C0698v c0698v, C4717d c4717d) {
        if (c4717d.f18078f < 0) {
            return;
        }
        this.f18036I.mo24146h();
        int unused = c4717d.f18078f;
        int m24672U = m24672U();
        if (m24672U == 0) {
            return;
        }
        int i = m24672U - 1;
        int i2 = this.f18031B.f18105c[m24639o0(m24673T(i))];
        if (i2 == -1) {
            return;
        }
        C4722c c4722c = this.f18030A.get(i2);
        int i3 = i;
        while (true) {
            if (i3 < 0) {
                break;
            }
            View m24673T = m24673T(i3);
            if (!m11603e2(m24673T, c4717d.f18078f)) {
                break;
            }
            if (c4722c.f18099o == m24639o0(m24673T)) {
                if (i2 <= 0) {
                    m24672U = i3;
                    break;
                }
                i2 += c4717d.f18081i;
                c4722c = this.f18030A.get(i2);
                m24672U = i3;
            }
            i3--;
        }
        m11634J2(c0698v, m24672U, i);
    }

    /* renamed from: L2 */
    private void m11632L2(RecyclerView.C0698v c0698v, C4717d c4717d) {
        int m24672U;
        if (c4717d.f18078f >= 0 && (m24672U = m24672U()) != 0) {
            int i = this.f18031B.f18105c[m24639o0(m24673T(0))];
            int i2 = -1;
            if (i == -1) {
                return;
            }
            C4722c c4722c = this.f18030A.get(i);
            int i3 = 0;
            while (true) {
                if (i3 >= m24672U) {
                    break;
                }
                View m24673T = m24673T(i3);
                if (!m11601f2(m24673T, c4717d.f18078f)) {
                    break;
                }
                if (c4722c.f18100p == m24639o0(m24673T)) {
                    if (i >= this.f18030A.size() - 1) {
                        i2 = i3;
                        break;
                    }
                    i += c4717d.f18081i;
                    c4722c = this.f18030A.get(i);
                    i2 = i3;
                }
                i3++;
            }
            m11634J2(c0698v, 0, i2);
        }
    }

    /* renamed from: M2 */
    private void m11631M2() {
        int m24651i0 = mo11514k() ? m24651i0() : m24619w0();
        this.f18034G.f18074b = m24651i0 == 0 || m24651i0 == Integer.MIN_VALUE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x003f, code lost:
        if (r6.f18050u == 2) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0041, code lost:
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x004c, code lost:
        if (r6.f18050u == 2) goto L28;
     */
    /* renamed from: N2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m11630N2() {
        int m24647k0 = m24647k0();
        int i = this.f18049t;
        boolean z = false;
        if (i == 0) {
            this.f18054y = m24647k0 == 1;
        } else if (i == 1) {
            this.f18054y = m24647k0 != 1;
        } else if (i == 2) {
            boolean z2 = m24647k0 == 1;
            this.f18054y = z2;
            if (this.f18050u == 2) {
                this.f18054y = !z2;
            }
        } else if (i == 3) {
            if (m24647k0 == 1) {
                z = true;
            }
            this.f18054y = z;
            if (this.f18050u == 2) {
                this.f18054y = !z;
            }
            this.f18055z = true;
            return;
        } else {
            this.f18054y = false;
        }
        this.f18055z = z;
    }

    /* renamed from: Q1 */
    private boolean m11626Q1(View view, int i, int i2, RecyclerView.C0691p c0691p) {
        return view.isLayoutRequested() || !m24704D0() || !m11642E0(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) c0691p).width) || !m11642E0(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) c0691p).height);
    }

    /* renamed from: R2 */
    private boolean m11623R2(RecyclerView.C0669a0 c0669a0, C4714b c4714b) {
        boolean z = false;
        if (m24672U() == 0) {
            return false;
        }
        View m11587q2 = c4714b.f18060e ? m11587q2(c0669a0.m24610b()) : m11590n2(c0669a0.m24610b());
        if (m11587q2 == null) {
            return false;
        }
        c4714b.m11559r(m11587q2);
        if (!c0669a0.m24607e() && mo24459W1()) {
            if (this.f18036I.mo24147g(m11587q2) >= this.f18036I.mo24145i() || this.f18036I.mo24150d(m11587q2) < this.f18036I.mo24141m()) {
                z = true;
            }
            if (z) {
                c4714b.f18058c = c4714b.f18060e ? this.f18036I.mo24145i() : this.f18036I.mo24141m();
            }
        }
        return true;
    }

    /* renamed from: S2 */
    private boolean m11622S2(RecyclerView.C0669a0 c0669a0, C4714b c4714b, C4718e c4718e) {
        int i;
        boolean z = false;
        if (!c0669a0.m24607e() && (i = this.f18039L) != -1) {
            if (i >= 0 && i < c0669a0.m24610b()) {
                c4714b.f18056a = this.f18039L;
                c4714b.f18057b = this.f18031B.f18105c[c4714b.f18056a];
                C4718e c4718e2 = this.f18038K;
                if (c4718e2 != null && c4718e2.m11527H(c0669a0.m24610b())) {
                    c4714b.f18058c = this.f18036I.mo24141m() + c4718e.f18084b;
                    c4714b.f18062g = true;
                    c4714b.f18057b = -1;
                    return true;
                } else if (this.f18040M != Integer.MIN_VALUE) {
                    c4714b.f18058c = (mo11514k() || !this.f18054y) ? this.f18036I.mo24141m() + this.f18040M : this.f18040M - this.f18036I.mo24144j();
                    return true;
                } else {
                    View mo24683N = mo24683N(this.f18039L);
                    if (mo24683N == null) {
                        if (m24672U() > 0) {
                            if (this.f18039L < m24639o0(m24673T(0))) {
                                z = true;
                            }
                            c4714b.f18060e = z;
                        }
                        c4714b.m11560q();
                    } else if (this.f18036I.mo24149e(mo24683N) > this.f18036I.mo24140n()) {
                        c4714b.m11560q();
                        return true;
                    } else if (this.f18036I.mo24147g(mo24683N) - this.f18036I.mo24141m() < 0) {
                        c4714b.f18058c = this.f18036I.mo24141m();
                        c4714b.f18060e = false;
                        return true;
                    } else if (this.f18036I.mo24145i() - this.f18036I.mo24150d(mo24683N) < 0) {
                        c4714b.f18058c = this.f18036I.mo24145i();
                        c4714b.f18060e = true;
                        return true;
                    } else {
                        c4714b.f18058c = c4714b.f18060e ? this.f18036I.mo24150d(mo24683N) + this.f18036I.m24152o() : this.f18036I.mo24147g(mo24683N);
                    }
                    return true;
                }
            }
            this.f18039L = -1;
            this.f18040M = Integer.MIN_VALUE;
        }
        return false;
    }

    /* renamed from: T2 */
    private void m11621T2(RecyclerView.C0669a0 c0669a0, C4714b c4714b) {
        if (!m11622S2(c0669a0, c4714b, this.f18038K) && !m11623R2(c0669a0, c4714b)) {
            c4714b.m11560q();
            c4714b.f18056a = 0;
            c4714b.f18057b = 0;
        }
    }

    /* renamed from: U2 */
    private void m11620U2(int i) {
        if (i >= m11585s2()) {
            return;
        }
        int m24672U = m24672U();
        this.f18031B.m11447t(m24672U);
        this.f18031B.m11446u(m24672U);
        this.f18031B.m11448s(m24672U);
        if (i >= this.f18031B.f18105c.length) {
            return;
        }
        this.f18047T = i;
        View m11578y2 = m11578y2();
        if (m11578y2 == null) {
            return;
        }
        this.f18039L = m24639o0(m11578y2);
        this.f18040M = (mo11514k() || !this.f18054y) ? this.f18036I.mo24147g(m11578y2) - this.f18036I.mo24141m() : this.f18036I.mo24150d(m11578y2) + this.f18036I.mo24144j();
    }

    /* renamed from: V2 */
    private void m11619V2(int i) {
        int i2;
        C4723d c4723d;
        C4723d.C4725b c4725b;
        int i3;
        List<C4722c> list;
        int i4;
        int i5;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(m24621v0(), m24619w0());
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(m24652h0(), m24651i0());
        int m24621v0 = m24621v0();
        int m24652h0 = m24652h0();
        boolean z = true;
        if (mo11514k()) {
            int i6 = this.f18041N;
            if (i6 == Integer.MIN_VALUE || i6 == m24621v0) {
                z = false;
            }
            if (this.f18034G.f18074b) {
                i2 = this.f18045R.getResources().getDisplayMetrics().heightPixels;
            }
            i2 = this.f18034G.f18073a;
        } else {
            int i7 = this.f18042O;
            if (i7 == Integer.MIN_VALUE || i7 == m24652h0) {
                z = false;
            }
            if (this.f18034G.f18074b) {
                i2 = this.f18045R.getResources().getDisplayMetrics().widthPixels;
            }
            i2 = this.f18034G.f18073a;
        }
        int i8 = i2;
        this.f18041N = m24621v0;
        this.f18042O = m24652h0;
        int i9 = this.f18047T;
        if (i9 == -1 && (this.f18039L != -1 || z)) {
            if (this.f18035H.f18060e) {
                return;
            }
            this.f18030A.clear();
            this.f18048U.m11440a();
            boolean mo11514k = mo11514k();
            C4723d c4723d2 = this.f18031B;
            C4723d.C4725b c4725b2 = this.f18048U;
            if (mo11514k) {
                c4723d2.m11462e(c4725b2, makeMeasureSpec, makeMeasureSpec2, i8, this.f18035H.f18056a, this.f18030A);
            } else {
                c4723d2.m11459h(c4725b2, makeMeasureSpec, makeMeasureSpec2, i8, this.f18035H.f18056a, this.f18030A);
            }
            this.f18030A = this.f18048U.f18108a;
            this.f18031B.m11451p(makeMeasureSpec, makeMeasureSpec2);
            this.f18031B.m11469X();
            C4714b c4714b = this.f18035H;
            c4714b.f18057b = this.f18031B.f18105c[c4714b.f18056a];
            this.f18034G.f18075c = this.f18035H.f18057b;
            return;
        }
        int min = i9 != -1 ? Math.min(i9, this.f18035H.f18056a) : this.f18035H.f18056a;
        this.f18048U.m11440a();
        if (mo11514k()) {
            if (this.f18030A.size() <= 0) {
                this.f18031B.m11448s(i);
                this.f18031B.m11463d(this.f18048U, makeMeasureSpec, makeMeasureSpec2, i8, 0, this.f18030A);
                this.f18030A = this.f18048U.f18108a;
                this.f18031B.m11450q(makeMeasureSpec, makeMeasureSpec2, min);
                this.f18031B.m11468Y(min);
            }
            this.f18031B.m11457j(this.f18030A, min);
            c4723d = this.f18031B;
            c4725b = this.f18048U;
            i3 = this.f18035H.f18056a;
            list = this.f18030A;
            i4 = makeMeasureSpec;
            i5 = makeMeasureSpec2;
            c4723d.m11465b(c4725b, i4, i5, i8, min, i3, list);
            this.f18030A = this.f18048U.f18108a;
            this.f18031B.m11450q(makeMeasureSpec, makeMeasureSpec2, min);
            this.f18031B.m11468Y(min);
        } else if (this.f18030A.size() <= 0) {
            this.f18031B.m11448s(i);
            this.f18031B.m11460g(this.f18048U, makeMeasureSpec, makeMeasureSpec2, i8, 0, this.f18030A);
            this.f18030A = this.f18048U.f18108a;
            this.f18031B.m11450q(makeMeasureSpec, makeMeasureSpec2, min);
            this.f18031B.m11468Y(min);
        } else {
            this.f18031B.m11457j(this.f18030A, min);
            c4723d = this.f18031B;
            c4725b = this.f18048U;
            i3 = this.f18035H.f18056a;
            list = this.f18030A;
            i4 = makeMeasureSpec2;
            i5 = makeMeasureSpec;
            c4723d.m11465b(c4725b, i4, i5, i8, min, i3, list);
            this.f18030A = this.f18048U.f18108a;
            this.f18031B.m11450q(makeMeasureSpec, makeMeasureSpec2, min);
            this.f18031B.m11468Y(min);
        }
    }

    /* renamed from: W2 */
    private void m11618W2(int i, int i2) {
        this.f18034G.f18081i = i;
        boolean mo11514k = mo11514k();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(m24621v0(), m24619w0());
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(m24652h0(), m24651i0());
        int i3 = 0;
        boolean z = !mo11514k && this.f18054y;
        if (i == 1) {
            View m24673T = m24673T(m24672U() - 1);
            this.f18034G.f18077e = this.f18036I.mo24150d(m24673T);
            int m24639o0 = m24639o0(m24673T);
            View m11586r2 = m11586r2(m24673T, this.f18030A.get(this.f18031B.f18105c[m24639o0]));
            this.f18034G.f18080h = 1;
            C4717d c4717d = this.f18034G;
            c4717d.f18076d = m24639o0 + c4717d.f18080h;
            if (this.f18031B.f18105c.length <= this.f18034G.f18076d) {
                this.f18034G.f18075c = -1;
            } else {
                C4717d c4717d2 = this.f18034G;
                c4717d2.f18075c = this.f18031B.f18105c[c4717d2.f18076d];
            }
            if (z) {
                this.f18034G.f18077e = this.f18036I.mo24147g(m11586r2);
                this.f18034G.f18078f = (-this.f18036I.mo24147g(m11586r2)) + this.f18036I.mo24141m();
                C4717d c4717d3 = this.f18034G;
                if (c4717d3.f18078f >= 0) {
                    i3 = this.f18034G.f18078f;
                }
                c4717d3.f18078f = i3;
            } else {
                this.f18034G.f18077e = this.f18036I.mo24150d(m11586r2);
                this.f18034G.f18078f = this.f18036I.mo24150d(m11586r2) - this.f18036I.mo24145i();
            }
            if ((this.f18034G.f18075c == -1 || this.f18034G.f18075c > this.f18030A.size() - 1) && this.f18034G.f18076d <= getFlexItemCount()) {
                int i4 = i2 - this.f18034G.f18078f;
                this.f18048U.m11440a();
                if (i4 > 0) {
                    C4723d c4723d = this.f18031B;
                    C4723d.C4725b c4725b = this.f18048U;
                    int i5 = this.f18034G.f18076d;
                    List<C4722c> list = this.f18030A;
                    if (mo11514k) {
                        c4723d.m11463d(c4725b, makeMeasureSpec, makeMeasureSpec2, i4, i5, list);
                    } else {
                        c4723d.m11460g(c4725b, makeMeasureSpec, makeMeasureSpec2, i4, i5, list);
                    }
                    this.f18031B.m11450q(makeMeasureSpec, makeMeasureSpec2, this.f18034G.f18076d);
                    this.f18031B.m11468Y(this.f18034G.f18076d);
                }
            }
        } else {
            View m24673T2 = m24673T(0);
            this.f18034G.f18077e = this.f18036I.mo24147g(m24673T2);
            int m24639o02 = m24639o0(m24673T2);
            View m11589o2 = m11589o2(m24673T2, this.f18030A.get(this.f18031B.f18105c[m24639o02]));
            this.f18034G.f18080h = 1;
            int i6 = this.f18031B.f18105c[m24639o02];
            if (i6 == -1) {
                i6 = 0;
            }
            if (i6 > 0) {
                this.f18034G.f18076d = m24639o02 - this.f18030A.get(i6 - 1).m11495b();
            } else {
                this.f18034G.f18076d = -1;
            }
            this.f18034G.f18075c = i6 > 0 ? i6 - 1 : 0;
            C4717d c4717d4 = this.f18034G;
            AbstractC0771o abstractC0771o = this.f18036I;
            if (z) {
                c4717d4.f18077e = abstractC0771o.mo24150d(m11589o2);
                this.f18034G.f18078f = this.f18036I.mo24150d(m11589o2) - this.f18036I.mo24145i();
                C4717d c4717d5 = this.f18034G;
                if (c4717d5.f18078f >= 0) {
                    i3 = this.f18034G.f18078f;
                }
                c4717d5.f18078f = i3;
            } else {
                c4717d4.f18077e = abstractC0771o.mo24147g(m11589o2);
                this.f18034G.f18078f = (-this.f18036I.mo24147g(m11589o2)) + this.f18036I.mo24141m();
            }
        }
        C4717d c4717d6 = this.f18034G;
        c4717d6.f18073a = i2 - c4717d6.f18078f;
    }

    /* renamed from: X2 */
    private void m11616X2(C4714b c4714b, boolean z, boolean z2) {
        C4717d c4717d;
        int mo24145i;
        int i;
        if (z2) {
            m11631M2();
        } else {
            this.f18034G.f18074b = false;
        }
        if (mo11514k() || !this.f18054y) {
            c4717d = this.f18034G;
            mo24145i = this.f18036I.mo24145i();
            i = c4714b.f18058c;
        } else {
            c4717d = this.f18034G;
            mo24145i = c4714b.f18058c;
            i = getPaddingRight();
        }
        c4717d.f18073a = mo24145i - i;
        this.f18034G.f18076d = c4714b.f18056a;
        this.f18034G.f18080h = 1;
        this.f18034G.f18081i = 1;
        this.f18034G.f18077e = c4714b.f18058c;
        this.f18034G.f18078f = Integer.MIN_VALUE;
        this.f18034G.f18075c = c4714b.f18057b;
        if (!z || this.f18030A.size() <= 1 || c4714b.f18057b < 0 || c4714b.f18057b >= this.f18030A.size() - 1) {
            return;
        }
        C4717d.m11547i(this.f18034G);
        this.f18034G.f18076d += this.f18030A.get(c4714b.f18057b).m11495b();
    }

    /* renamed from: Y2 */
    private void m11614Y2(C4714b c4714b, boolean z, boolean z2) {
        C4717d c4717d;
        int i;
        if (z2) {
            m11631M2();
        } else {
            this.f18034G.f18074b = false;
        }
        if (mo11514k() || !this.f18054y) {
            c4717d = this.f18034G;
            i = c4714b.f18058c;
        } else {
            c4717d = this.f18034G;
            i = this.f18046S.getWidth() - c4714b.f18058c;
        }
        c4717d.f18073a = i - this.f18036I.mo24141m();
        this.f18034G.f18076d = c4714b.f18056a;
        this.f18034G.f18080h = 1;
        this.f18034G.f18081i = -1;
        this.f18034G.f18077e = c4714b.f18058c;
        this.f18034G.f18078f = Integer.MIN_VALUE;
        this.f18034G.f18075c = c4714b.f18057b;
        if (!z || c4714b.f18057b <= 0 || this.f18030A.size() <= c4714b.f18057b) {
            return;
        }
        C4717d.m11546j(this.f18034G);
        this.f18034G.f18076d -= this.f18030A.get(c4714b.f18057b).m11495b();
    }

    /* renamed from: e2 */
    private boolean m11603e2(View view, int i) {
        return (mo11514k() || !this.f18054y) ? this.f18036I.mo24147g(view) >= this.f18036I.mo24146h() - i : this.f18036I.mo24150d(view) <= i;
    }

    /* renamed from: f2 */
    private boolean m11601f2(View view, int i) {
        return (mo11514k() || !this.f18054y) ? this.f18036I.mo24150d(view) <= i : this.f18036I.mo24146h() - this.f18036I.mo24147g(view) <= i;
    }

    /* renamed from: g2 */
    private void m11600g2() {
        this.f18030A.clear();
        this.f18035H.m11558s();
        this.f18035H.f18059d = 0;
    }

    /* renamed from: h2 */
    private int m11598h2(RecyclerView.C0669a0 c0669a0) {
        if (m24672U() == 0) {
            return 0;
        }
        int m24610b = c0669a0.m24610b();
        m11593l2();
        View m11590n2 = m11590n2(m24610b);
        View m11587q2 = m11587q2(m24610b);
        if (c0669a0.m24610b() == 0 || m11590n2 == null || m11587q2 == null) {
            return 0;
        }
        return Math.min(this.f18036I.mo24140n(), this.f18036I.mo24150d(m11587q2) - this.f18036I.mo24147g(m11590n2));
    }

    /* renamed from: i2 */
    private int m11597i2(RecyclerView.C0669a0 c0669a0) {
        if (m24672U() == 0) {
            return 0;
        }
        int m24610b = c0669a0.m24610b();
        View m11590n2 = m11590n2(m24610b);
        View m11587q2 = m11587q2(m24610b);
        if (c0669a0.m24610b() != 0 && m11590n2 != null && m11587q2 != null) {
            int m24639o0 = m24639o0(m11590n2);
            int m24639o02 = m24639o0(m11587q2);
            int abs = Math.abs(this.f18036I.mo24150d(m11587q2) - this.f18036I.mo24147g(m11590n2));
            int[] iArr = this.f18031B.f18105c;
            int i = iArr[m24639o0];
            if (i != 0 && i != -1) {
                return Math.round((i * (abs / ((iArr[m24639o02] - i) + 1))) + (this.f18036I.mo24141m() - this.f18036I.mo24147g(m11590n2)));
            }
        }
        return 0;
    }

    /* renamed from: j2 */
    private int m11596j2(RecyclerView.C0669a0 c0669a0) {
        if (m24672U() == 0) {
            return 0;
        }
        int m24610b = c0669a0.m24610b();
        View m11590n2 = m11590n2(m24610b);
        View m11587q2 = m11587q2(m24610b);
        if (c0669a0.m24610b() == 0 || m11590n2 == null || m11587q2 == null) {
            return 0;
        }
        int m11588p2 = m11588p2();
        return (int) ((Math.abs(this.f18036I.mo24150d(m11587q2) - this.f18036I.mo24147g(m11590n2)) / ((m11585s2() - m11588p2) + 1)) * c0669a0.m24610b());
    }

    /* renamed from: k2 */
    private void m11595k2() {
        if (this.f18034G == null) {
            this.f18034G = new C4717d();
        }
    }

    /* renamed from: l2 */
    private void m11593l2() {
        AbstractC0771o m24153c;
        if (this.f18036I != null) {
            return;
        }
        if (!mo11514k() ? this.f18050u != 0 : this.f18050u == 0) {
            this.f18036I = AbstractC0771o.m24155a(this);
            m24153c = AbstractC0771o.m24153c(this);
        } else {
            this.f18036I = AbstractC0771o.m24153c(this);
            m24153c = AbstractC0771o.m24155a(this);
        }
        this.f18037J = m24153c;
    }

    /* renamed from: m2 */
    private int m11591m2(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, C4717d c4717d) {
        if (c4717d.f18078f != Integer.MIN_VALUE) {
            if (c4717d.f18073a < 0) {
                c4717d.f18078f += c4717d.f18073a;
            }
            m11635I2(c0698v, c4717d);
        }
        int i = c4717d.f18073a;
        int i2 = c4717d.f18073a;
        int i3 = 0;
        boolean mo11514k = mo11514k();
        while (true) {
            if ((i2 > 0 || this.f18034G.f18074b) && c4717d.m11533w(c0669a0, this.f18030A)) {
                C4722c c4722c = this.f18030A.get(c4717d.f18075c);
                c4717d.f18076d = c4722c.f18099o;
                i3 += m11639F2(c4722c, c4717d);
                c4717d.f18077e = (mo11514k || !this.f18054y) ? c4717d.f18077e + (c4722c.m11496a() * c4717d.f18081i) : c4717d.f18077e - (c4722c.m11496a() * c4717d.f18081i);
                i2 -= c4722c.m11496a();
            }
        }
        c4717d.f18073a -= i3;
        if (c4717d.f18078f != Integer.MIN_VALUE) {
            c4717d.f18078f += i3;
            if (c4717d.f18073a < 0) {
                c4717d.f18078f += c4717d.f18073a;
            }
            m11635I2(c0698v, c4717d);
        }
        return i - c4717d.f18073a;
    }

    /* renamed from: n2 */
    private View m11590n2(int i) {
        View m11583u2 = m11583u2(0, m24672U(), i);
        if (m11583u2 == null) {
            return null;
        }
        int i2 = this.f18031B.f18105c[m24639o0(m11583u2)];
        if (i2 != -1) {
            return m11589o2(m11583u2, this.f18030A.get(i2));
        }
        return null;
    }

    /* renamed from: o2 */
    private View m11589o2(View view, C4722c c4722c) {
        boolean mo11514k = mo11514k();
        int i = c4722c.f18092h;
        for (int i2 = 1; i2 < i; i2++) {
            View m24673T = m24673T(i2);
            if (m24673T != null && m24673T.getVisibility() != 8) {
                if (!this.f18054y || mo11514k) {
                    if (this.f18036I.mo24147g(view) <= this.f18036I.mo24147g(m24673T)) {
                    }
                    view = m24673T;
                } else {
                    if (this.f18036I.mo24150d(view) >= this.f18036I.mo24150d(m24673T)) {
                    }
                    view = m24673T;
                }
            }
        }
        return view;
    }

    /* renamed from: q2 */
    private View m11587q2(int i) {
        View m11583u2 = m11583u2(m24672U() - 1, -1, i);
        if (m11583u2 == null) {
            return null;
        }
        return m11586r2(m11583u2, this.f18030A.get(this.f18031B.f18105c[m24639o0(m11583u2)]));
    }

    /* renamed from: r2 */
    private View m11586r2(View view, C4722c c4722c) {
        boolean mo11514k = mo11514k();
        int m24672U = (m24672U() - c4722c.f18092h) - 1;
        for (int m24672U2 = m24672U() - 2; m24672U2 > m24672U; m24672U2--) {
            View m24673T = m24673T(m24672U2);
            if (m24673T != null && m24673T.getVisibility() != 8) {
                if (!this.f18054y || mo11514k) {
                    if (this.f18036I.mo24150d(view) >= this.f18036I.mo24150d(m24673T)) {
                    }
                    view = m24673T;
                } else {
                    if (this.f18036I.mo24147g(view) <= this.f18036I.mo24147g(m24673T)) {
                    }
                    view = m24673T;
                }
            }
        }
        return view;
    }

    /* renamed from: t2 */
    private View m11584t2(int i, int i2, boolean z) {
        int i3 = i2 > i ? 1 : -1;
        while (i != i2) {
            View m24673T = m24673T(i);
            if (m11641E2(m24673T, z)) {
                return m24673T;
            }
            i += i3;
        }
        return null;
    }

    /* renamed from: u2 */
    private View m11583u2(int i, int i2, int i3) {
        m11593l2();
        m11595k2();
        int mo24141m = this.f18036I.mo24141m();
        int mo24145i = this.f18036I.mo24145i();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View m24673T = m24673T(i);
            int m24639o0 = m24639o0(m24673T);
            if (m24639o0 >= 0 && m24639o0 < i3) {
                if (((RecyclerView.C0691p) m24673T.getLayoutParams()).m24567D()) {
                    if (view2 == null) {
                        view2 = m24673T;
                    }
                } else if (this.f18036I.mo24147g(m24673T) >= mo24141m && this.f18036I.mo24150d(m24673T) <= mo24145i) {
                    return m24673T;
                } else {
                    if (view == null) {
                        view = m24673T;
                    }
                }
            }
            i += i4;
        }
        return view != null ? view : view2;
    }

    /* renamed from: v2 */
    private int m11582v2(int i, RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, boolean z) {
        int i2;
        int mo24145i;
        if (!mo11514k() && this.f18054y) {
            int mo24141m = i - this.f18036I.mo24141m();
            if (mo24141m <= 0) {
                return 0;
            }
            i2 = m11646C2(mo24141m, c0698v, c0669a0);
        } else {
            int mo24145i2 = this.f18036I.mo24145i() - i;
            if (mo24145i2 <= 0) {
                return 0;
            }
            i2 = -m11646C2(-mo24145i2, c0698v, c0669a0);
        }
        int i3 = i + i2;
        if (!z || (mo24145i = this.f18036I.mo24145i() - i3) <= 0) {
            return i2;
        }
        this.f18036I.mo24137r(mo24145i);
        return mo24145i + i2;
    }

    /* renamed from: w2 */
    private int m11581w2(int i, RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, boolean z) {
        int i2;
        int mo24141m;
        if (mo11514k() || !this.f18054y) {
            int mo24141m2 = i - this.f18036I.mo24141m();
            if (mo24141m2 <= 0) {
                return 0;
            }
            i2 = -m11646C2(mo24141m2, c0698v, c0669a0);
        } else {
            int mo24145i = this.f18036I.mo24145i() - i;
            if (mo24145i <= 0) {
                return 0;
            }
            i2 = m11646C2(-mo24145i, c0698v, c0669a0);
        }
        int i3 = i + i2;
        if (!z || (mo24141m = i3 - this.f18036I.mo24141m()) <= 0) {
            return i2;
        }
        this.f18036I.mo24137r(-mo24141m);
        return i2 - mo24141m;
    }

    /* renamed from: x2 */
    private int m11579x2(View view) {
        return m24661Z(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.C0691p) view.getLayoutParams())).bottomMargin;
    }

    /* renamed from: y2 */
    private View m11578y2() {
        return m24673T(0);
    }

    /* renamed from: z2 */
    private int m11577z2(View view) {
        return m24658b0(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.C0691p) view.getLayoutParams())).leftMargin;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: B */
    public int mo11649B(RecyclerView.C0669a0 c0669a0) {
        return m11598h2(c0669a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: C */
    public int mo11647C(RecyclerView.C0669a0 c0669a0) {
        return m11597i2(c0669a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: D */
    public int mo11645D(RecyclerView.C0669a0 c0669a0) {
        return m11596j2(c0669a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: E */
    public int mo11643E(RecyclerView.C0669a0 c0669a0) {
        return m11598h2(c0669a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: F */
    public int mo11640F(RecyclerView.C0669a0 c0669a0) {
        return m11597i2(c0669a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: G */
    public int mo11638G(RecyclerView.C0669a0 c0669a0) {
        return m11596j2(c0669a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: G1 */
    public int mo5325G1(int i, RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        if (!mo11514k() || (this.f18050u == 0 && mo11514k())) {
            int m11646C2 = m11646C2(i, c0698v, c0669a0);
            this.f18044Q.clear();
            return m11646C2;
        }
        int m11644D2 = m11644D2(i);
        this.f18035H.f18059d += m11644D2;
        this.f18037J.mo24137r(-m11644D2);
        return m11644D2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: H1 */
    public void mo5450H1(int i) {
        this.f18039L = i;
        this.f18040M = Integer.MIN_VALUE;
        C4718e c4718e = this.f18038K;
        if (c4718e != null) {
            c4718e.m11526I();
        }
        m24703D1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: I1 */
    public int mo5324I1(int i, RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        if (mo11514k() || (this.f18050u == 0 && !mo11514k())) {
            int m11646C2 = m11646C2(i, c0698v, c0669a0);
            this.f18044Q.clear();
            return m11646C2;
        }
        int m11644D2 = m11644D2(i);
        this.f18035H.f18059d += m11644D2;
        this.f18037J.mo24137r(-m11644D2);
        return m11644D2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: N0 */
    public void mo5449N0(RecyclerView.AbstractC0679h abstractC0679h, RecyclerView.AbstractC0679h abstractC0679h2) {
        m24625t1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: O */
    public RecyclerView.C0691p mo5406O() {
        return new C4715c(-2, -2);
    }

    /* renamed from: O2 */
    public void m11629O2(int i) {
        int i2 = this.f18052w;
        if (i2 != i) {
            if (i2 == 4 || i == 4) {
                m24625t1();
                m11600g2();
            }
            this.f18052w = i;
            m24703D1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: P */
    public RecyclerView.C0691p mo11628P(Context context, AttributeSet attributeSet) {
        return new C4715c(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: P0 */
    public void mo5323P0(RecyclerView recyclerView) {
        super.mo5323P0(recyclerView);
        this.f18046S = (View) recyclerView.getParent();
    }

    /* renamed from: P2 */
    public void m11627P2(int i) {
        if (this.f18049t != i) {
            m24625t1();
            this.f18049t = i;
            this.f18036I = null;
            this.f18037J = null;
            m11600g2();
            m24703D1();
        }
    }

    /* renamed from: Q2 */
    public void m11625Q2(int i) {
        if (i != 2) {
            int i2 = this.f18050u;
            if (i2 == i) {
                return;
            }
            if (i2 == 0 || i == 0) {
                m24625t1();
                m11600g2();
            }
            this.f18050u = i;
            this.f18036I = null;
            this.f18037J = null;
            m24703D1();
            return;
        }
        throw new UnsupportedOperationException("wrap_reverse is not supported in FlexboxLayoutManager");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: R0 */
    public void mo11624R0(RecyclerView recyclerView, RecyclerView.C0698v c0698v) {
        super.mo11624R0(recyclerView, c0698v);
        if (this.f18043P) {
            m24622u1(c0698v);
            c0698v.m24537c();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: T1 */
    public void mo5448T1(RecyclerView recyclerView, RecyclerView.C0669a0 c0669a0, int i) {
        C0767l c0767l = new C0767l(recyclerView.getContext());
        c0767l.m24495p(i);
        m24670U1(c0767l);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0703z.AbstractC0705b
    /* renamed from: a */
    public PointF mo11612a(int i) {
        if (m24672U() == 0) {
            return null;
        }
        int i2 = i < m24639o0(m24673T(0)) ? -1 : 1;
        return mo11514k() ? new PointF(0.0f, i2) : new PointF(i2, 0.0f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: a1 */
    public void mo11611a1(RecyclerView recyclerView, int i, int i2) {
        super.mo11611a1(recyclerView, i, i2);
        m11620U2(i);
    }

    @Override // com.google.android.flexbox.AbstractC4720a
    /* renamed from: b */
    public void mo11522b(View view, int i, int i2, C4722c c4722c) {
        int m24626t0;
        int m24675S;
        m24624u(view, f18029s);
        if (mo11514k()) {
            m24626t0 = m24645l0(view);
            m24675S = m24633q0(view);
        } else {
            m24626t0 = m24626t0(view);
            m24675S = m24675S(view);
        }
        int i3 = m24626t0 + m24675S;
        c4722c.f18089e += i3;
        c4722c.f18090f += i3;
    }

    @Override // com.google.android.flexbox.AbstractC4720a
    /* renamed from: c */
    public void mo11521c(C4722c c4722c) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: c1 */
    public void mo11608c1(RecyclerView recyclerView, int i, int i2, int i3) {
        super.mo11608c1(recyclerView, i, i2, i3);
        m11620U2(Math.min(i, i2));
    }

    @Override // com.google.android.flexbox.AbstractC4720a
    /* renamed from: d */
    public View mo11520d(int i) {
        return mo11517h(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: d1 */
    public void mo11606d1(RecyclerView recyclerView, int i, int i2) {
        super.mo11606d1(recyclerView, i, i2);
        m11620U2(i);
    }

    @Override // com.google.android.flexbox.AbstractC4720a
    /* renamed from: e */
    public int mo11519e(int i, int i2, int i3) {
        return RecyclerView.LayoutManager.m24669V(m24621v0(), m24619w0(), i2, i3, mo5423v());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: e1 */
    public void mo11604e1(RecyclerView recyclerView, int i, int i2) {
        super.mo11604e1(recyclerView, i, i2);
        m11620U2(i);
    }

    @Override // com.google.android.flexbox.AbstractC4720a
    /* renamed from: f */
    public void mo11518f(int i, View view) {
        this.f18044Q.put(i, view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: f1 */
    public void mo11602f1(RecyclerView recyclerView, int i, int i2, Object obj) {
        super.mo11602f1(recyclerView, i, i2, obj);
        m11620U2(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: g1 */
    public void mo5317g1(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        int i;
        int i2;
        this.f18032C = c0698v;
        this.f18033D = c0669a0;
        int m24610b = c0669a0.m24610b();
        if (m24610b != 0 || !c0669a0.m24607e()) {
            m11630N2();
            m11593l2();
            m11595k2();
            this.f18031B.m11447t(m24610b);
            this.f18031B.m11446u(m24610b);
            this.f18031B.m11448s(m24610b);
            this.f18034G.f18082j = false;
            C4718e c4718e = this.f18038K;
            if (c4718e != null && c4718e.m11527H(m24610b)) {
                this.f18039L = this.f18038K.f18083a;
            }
            if (!this.f18035H.f18061f || this.f18039L != -1 || this.f18038K != null) {
                this.f18035H.m11558s();
                m11621T2(c0669a0, this.f18035H);
                this.f18035H.f18061f = true;
            }
            m24697H(c0698v);
            if (this.f18035H.f18060e) {
                m11614Y2(this.f18035H, false, true);
            } else {
                m11616X2(this.f18035H, false, true);
            }
            m11619V2(m24610b);
            if (this.f18035H.f18060e) {
                m11591m2(c0698v, c0669a0, this.f18034G);
                i2 = this.f18034G.f18077e;
                m11616X2(this.f18035H, true, false);
                m11591m2(c0698v, c0669a0, this.f18034G);
                i = this.f18034G.f18077e;
            } else {
                m11591m2(c0698v, c0669a0, this.f18034G);
                i = this.f18034G.f18077e;
                m11614Y2(this.f18035H, true, false);
                m11591m2(c0698v, c0669a0, this.f18034G);
                i2 = this.f18034G.f18077e;
            }
            if (m24672U() <= 0) {
                return;
            }
            if (this.f18035H.f18060e) {
                m11581w2(i2 + m11582v2(i, c0698v, c0669a0, true), c0698v, c0669a0, false);
            } else {
                m11582v2(i + m11581w2(i2, c0698v, c0669a0, true), c0698v, c0669a0, false);
            }
        }
    }

    @Override // com.google.android.flexbox.AbstractC4720a
    public int getAlignContent() {
        return 5;
    }

    @Override // com.google.android.flexbox.AbstractC4720a
    public int getAlignItems() {
        return this.f18052w;
    }

    @Override // com.google.android.flexbox.AbstractC4720a
    public int getFlexDirection() {
        return this.f18049t;
    }

    @Override // com.google.android.flexbox.AbstractC4720a
    public int getFlexItemCount() {
        return this.f18033D.m24610b();
    }

    @Override // com.google.android.flexbox.AbstractC4720a
    public List<C4722c> getFlexLinesInternal() {
        return this.f18030A;
    }

    @Override // com.google.android.flexbox.AbstractC4720a
    public int getFlexWrap() {
        return this.f18050u;
    }

    @Override // com.google.android.flexbox.AbstractC4720a
    public int getLargestMainSize() {
        if (this.f18030A.size() == 0) {
            return 0;
        }
        int i = Integer.MIN_VALUE;
        int size = this.f18030A.size();
        for (int i2 = 0; i2 < size; i2++) {
            i = Math.max(i, this.f18030A.get(i2).f18089e);
        }
        return i;
    }

    @Override // com.google.android.flexbox.AbstractC4720a
    public int getMaxLine() {
        return this.f18053x;
    }

    @Override // com.google.android.flexbox.AbstractC4720a
    public int getSumOfCrossSize() {
        int size = this.f18030A.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += this.f18030A.get(i2).f18091g;
        }
        return i;
    }

    @Override // com.google.android.flexbox.AbstractC4720a
    /* renamed from: h */
    public View mo11517h(int i) {
        View view = this.f18044Q.get(i);
        return view != null ? view : this.f18032C.m24525o(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: h1 */
    public void mo11599h1(RecyclerView.C0669a0 c0669a0) {
        super.mo11599h1(c0669a0);
        this.f18038K = null;
        this.f18039L = -1;
        this.f18040M = Integer.MIN_VALUE;
        this.f18047T = -1;
        this.f18035H.m11558s();
        this.f18044Q.clear();
    }

    @Override // com.google.android.flexbox.AbstractC4720a
    /* renamed from: i */
    public int mo11516i(View view, int i, int i2) {
        int m24626t0;
        int m24675S;
        if (mo11514k()) {
            m24626t0 = m24645l0(view);
            m24675S = m24633q0(view);
        } else {
            m24626t0 = m24626t0(view);
            m24675S = m24675S(view);
        }
        return m24626t0 + m24675S;
    }

    @Override // com.google.android.flexbox.AbstractC4720a
    /* renamed from: j */
    public int mo11515j(int i, int i2, int i3) {
        return RecyclerView.LayoutManager.m24669V(m24652h0(), m24651i0(), i2, i3, mo5400w());
    }

    @Override // com.google.android.flexbox.AbstractC4720a
    /* renamed from: k */
    public boolean mo11514k() {
        int i = this.f18049t;
        return i == 0 || i == 1;
    }

    @Override // com.google.android.flexbox.AbstractC4720a
    /* renamed from: l */
    public int mo11513l(View view) {
        int m24645l0;
        int m24633q0;
        if (mo11514k()) {
            m24645l0 = m24626t0(view);
            m24633q0 = m24675S(view);
        } else {
            m24645l0 = m24645l0(view);
            m24633q0 = m24633q0(view);
        }
        return m24645l0 + m24633q0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: l1 */
    public void mo11594l1(Parcelable parcelable) {
        if (parcelable instanceof C4718e) {
            this.f18038K = (C4718e) parcelable;
            m24703D1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: m1 */
    public Parcelable mo11592m1() {
        if (this.f18038K != null) {
            return new C4718e(this.f18038K);
        }
        C4718e c4718e = new C4718e();
        if (m24672U() > 0) {
            View m11578y2 = m11578y2();
            c4718e.f18083a = m24639o0(m11578y2);
            c4718e.f18084b = this.f18036I.mo24147g(m11578y2) - this.f18036I.mo24141m();
        } else {
            c4718e.m11526I();
        }
        return c4718e;
    }

    /* renamed from: p2 */
    public int m11588p2() {
        View m11584t2 = m11584t2(0, m24672U(), false);
        if (m11584t2 == null) {
            return -1;
        }
        return m24639o0(m11584t2);
    }

    /* renamed from: s2 */
    public int m11585s2() {
        View m11584t2 = m11584t2(m24672U() - 1, -1, false);
        if (m11584t2 == null) {
            return -1;
        }
        return m24639o0(m11584t2);
    }

    @Override // com.google.android.flexbox.AbstractC4720a
    public void setFlexLines(List<C4722c> list) {
        this.f18030A = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: v */
    public boolean mo5423v() {
        if (this.f18050u == 0) {
            return mo11514k();
        }
        if (mo11514k()) {
            int m24621v0 = m24621v0();
            View view = this.f18046S;
            if (m24621v0 <= (view != null ? view.getWidth() : 0)) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: w */
    public boolean mo5400w() {
        if (this.f18050u == 0) {
            return !mo11514k();
        }
        if (mo11514k()) {
            return true;
        }
        int m24652h0 = m24652h0();
        View view = this.f18046S;
        return m24652h0 > (view != null ? view.getHeight() : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: x */
    public boolean mo11580x(RecyclerView.C0691p c0691p) {
        return c0691p instanceof C4715c;
    }
}
