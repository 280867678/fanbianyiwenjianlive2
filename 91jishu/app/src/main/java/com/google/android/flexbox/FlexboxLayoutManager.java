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
import androidx.recyclerview.widget.AbstractC0764o;
import androidx.recyclerview.widget.C0760l;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.flexbox.C4650d;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class FlexboxLayoutManager extends RecyclerView.LayoutManager implements AbstractC4647a, RecyclerView.AbstractC0703z.AbstractC0705b {

    /* renamed from: s */
    private static final Rect f17856s = new Rect();

    /* renamed from: A */
    private List<C4649c> f17857A;

    /* renamed from: B */
    private final C4650d f17858B;

    /* renamed from: C */
    private RecyclerView.C0698v f17859C;

    /* renamed from: D */
    private RecyclerView.C0669a0 f17860D;

    /* renamed from: G */
    private C4644d f17861G;

    /* renamed from: H */
    private C4641b f17862H;

    /* renamed from: I */
    private AbstractC0764o f17863I;

    /* renamed from: J */
    private AbstractC0764o f17864J;

    /* renamed from: K */
    private C4645e f17865K;

    /* renamed from: L */
    private int f17866L;

    /* renamed from: M */
    private int f17867M;

    /* renamed from: N */
    private int f17868N;

    /* renamed from: O */
    private int f17869O;

    /* renamed from: P */
    private boolean f17870P;

    /* renamed from: Q */
    private SparseArray<View> f17871Q;

    /* renamed from: R */
    private final Context f17872R;

    /* renamed from: S */
    private View f17873S;

    /* renamed from: T */
    private int f17874T;

    /* renamed from: U */
    private C4650d.C4652b f17875U;

    /* renamed from: t */
    private int f17876t;

    /* renamed from: u */
    private int f17877u;

    /* renamed from: v */
    private int f17878v;

    /* renamed from: w */
    private int f17879w;

    /* renamed from: x */
    private int f17880x;

    /* renamed from: y */
    private boolean f17881y;

    /* renamed from: z */
    private boolean f17882z;

    /* renamed from: com.google.android.flexbox.FlexboxLayoutManager$b */
    /* loaded from: classes.dex */
    public class C4641b {

        /* renamed from: a */
        private int f17883a;

        /* renamed from: b */
        private int f17884b;

        /* renamed from: c */
        private int f17885c;

        /* renamed from: d */
        private int f17886d;

        /* renamed from: e */
        private boolean f17887e;

        /* renamed from: f */
        private boolean f17888f;

        /* renamed from: g */
        private boolean f17889g;

        private C4641b() {
            FlexboxLayoutManager.this = r1;
            this.f17886d = 0;
        }

        /* renamed from: q */
        public void m10650q() {
            int mo23139m;
            if (FlexboxLayoutManager.this.mo10604k() || !FlexboxLayoutManager.this.f17881y) {
                if (!this.f17887e) {
                    mo23139m = FlexboxLayoutManager.this.f17863I.mo23139m();
                }
                mo23139m = FlexboxLayoutManager.this.f17863I.mo23143i();
            } else {
                if (!this.f17887e) {
                    mo23139m = FlexboxLayoutManager.this.m23587v0() - FlexboxLayoutManager.this.f17863I.mo23139m();
                }
                mo23139m = FlexboxLayoutManager.this.f17863I.mo23143i();
            }
            this.f17885c = mo23139m;
        }

        /* renamed from: r */
        public void m10649r(View view) {
            int mo23145g;
            int mo23148d;
            AbstractC0764o abstractC0764o = FlexboxLayoutManager.this.f17877u == 0 ? FlexboxLayoutManager.this.f17864J : FlexboxLayoutManager.this.f17863I;
            if (FlexboxLayoutManager.this.mo10604k() || !FlexboxLayoutManager.this.f17881y) {
                if (this.f17887e) {
                    mo23148d = abstractC0764o.mo23148d(view);
                    this.f17885c = mo23148d + abstractC0764o.m23150o();
                } else {
                    mo23145g = abstractC0764o.mo23145g(view);
                    this.f17885c = mo23145g;
                }
            } else if (this.f17887e) {
                mo23148d = abstractC0764o.mo23145g(view);
                this.f17885c = mo23148d + abstractC0764o.m23150o();
            } else {
                mo23145g = abstractC0764o.mo23148d(view);
                this.f17885c = mo23145g;
            }
            this.f17883a = FlexboxLayoutManager.this.m23605o0(view);
            int i = 0;
            this.f17889g = false;
            int[] iArr = FlexboxLayoutManager.this.f17858B.f17932c;
            int i2 = this.f17883a;
            if (i2 == -1) {
                i2 = 0;
            }
            int i3 = iArr[i2];
            if (i3 != -1) {
                i = i3;
            }
            this.f17884b = i;
            if (FlexboxLayoutManager.this.f17857A.size() > this.f17884b) {
                this.f17883a = ((C4649c) FlexboxLayoutManager.this.f17857A.get(this.f17884b)).f17926o;
            }
        }

        /* renamed from: s */
        public void m10648s() {
            this.f17883a = -1;
            this.f17884b = -1;
            this.f17885c = Integer.MIN_VALUE;
            boolean z = false;
            this.f17888f = false;
            this.f17889g = false;
            if (!FlexboxLayoutManager.this.mo10604k() ? !(FlexboxLayoutManager.this.f17877u != 0 ? FlexboxLayoutManager.this.f17877u != 2 : FlexboxLayoutManager.this.f17876t != 3) : !(FlexboxLayoutManager.this.f17877u != 0 ? FlexboxLayoutManager.this.f17877u != 2 : FlexboxLayoutManager.this.f17876t != 1)) {
                z = true;
            }
            this.f17887e = z;
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.f17883a + ", mFlexLinePosition=" + this.f17884b + ", mCoordinate=" + this.f17885c + ", mPerpendicularCoordinate=" + this.f17886d + ", mLayoutFromEnd=" + this.f17887e + ", mValid=" + this.f17888f + ", mAssignedFromSavedState=" + this.f17889g + '}';
        }
    }

    /* renamed from: com.google.android.flexbox.FlexboxLayoutManager$c */
    /* loaded from: classes.dex */
    public static class C4642c extends RecyclerView.C0691p implements AbstractC4648b {
        public static final Parcelable.Creator<C4642c> CREATOR = new C4643a();

        /* renamed from: e */
        private float f17891e;

        /* renamed from: f */
        private float f17892f;

        /* renamed from: g */
        private int f17893g;

        /* renamed from: h */
        private float f17894h;

        /* renamed from: i */
        private int f17895i;

        /* renamed from: j */
        private int f17896j;

        /* renamed from: k */
        private int f17897k;

        /* renamed from: l */
        private int f17898l;

        /* renamed from: m */
        private boolean f17899m;

        /* renamed from: com.google.android.flexbox.FlexboxLayoutManager$c$a */
        /* loaded from: classes.dex */
        static class C4643a implements Parcelable.Creator<C4642c> {
            C4643a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C4642c createFromParcel(Parcel parcel) {
                return new C4642c(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public C4642c[] newArray(int i) {
                return new C4642c[i];
            }
        }

        public C4642c(int i, int i2) {
            super(i, i2);
            this.f17891e = 0.0f;
            this.f17892f = 1.0f;
            this.f17893g = -1;
            this.f17894h = -1.0f;
            this.f17897k = 16777215;
            this.f17898l = 16777215;
        }

        public C4642c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f17891e = 0.0f;
            this.f17892f = 1.0f;
            this.f17893g = -1;
            this.f17894h = -1.0f;
            this.f17897k = 16777215;
            this.f17898l = 16777215;
        }

        protected C4642c(Parcel parcel) {
            super(-2, -2);
            this.f17891e = 0.0f;
            this.f17892f = 1.0f;
            this.f17893g = -1;
            this.f17894h = -1.0f;
            this.f17897k = 16777215;
            this.f17898l = 16777215;
            this.f17891e = parcel.readFloat();
            this.f17892f = parcel.readFloat();
            this.f17893g = parcel.readInt();
            this.f17894h = parcel.readFloat();
            this.f17895i = parcel.readInt();
            this.f17896j = parcel.readInt();
            this.f17897k = parcel.readInt();
            this.f17898l = parcel.readInt();
            this.f17899m = parcel.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }

        @Override // com.google.android.flexbox.AbstractC4648b
        /* renamed from: B */
        public int mo10602B() {
            return this.f17897k;
        }

        @Override // com.google.android.flexbox.AbstractC4648b
        /* renamed from: a */
        public int mo10601a() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // com.google.android.flexbox.AbstractC4648b
        /* renamed from: d */
        public int mo10600d() {
            return this.f17893g;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.google.android.flexbox.AbstractC4648b
        /* renamed from: e */
        public float mo10599e() {
            return this.f17892f;
        }

        @Override // com.google.android.flexbox.AbstractC4648b
        /* renamed from: g */
        public int mo10598g() {
            return this.f17895i;
        }

        @Override // com.google.android.flexbox.AbstractC4648b
        public int getHeight() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // com.google.android.flexbox.AbstractC4648b
        public int getOrder() {
            return 1;
        }

        @Override // com.google.android.flexbox.AbstractC4648b
        /* renamed from: h */
        public void mo10597h(int i) {
            this.f17895i = i;
        }

        @Override // com.google.android.flexbox.AbstractC4648b
        /* renamed from: i */
        public int mo10596i() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // com.google.android.flexbox.AbstractC4648b
        /* renamed from: j */
        public int mo10595j() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // com.google.android.flexbox.AbstractC4648b
        /* renamed from: m */
        public int mo10594m() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.google.android.flexbox.AbstractC4648b
        /* renamed from: n */
        public void mo10593n(int i) {
            this.f17896j = i;
        }

        @Override // com.google.android.flexbox.AbstractC4648b
        /* renamed from: o */
        public float mo10592o() {
            return this.f17891e;
        }

        @Override // com.google.android.flexbox.AbstractC4648b
        /* renamed from: r */
        public float mo10591r() {
            return this.f17894h;
        }

        @Override // com.google.android.flexbox.AbstractC4648b
        /* renamed from: u */
        public int mo10590u() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // com.google.android.flexbox.AbstractC4648b
        /* renamed from: w */
        public int mo10589w() {
            return this.f17896j;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeFloat(this.f17891e);
            parcel.writeFloat(this.f17892f);
            parcel.writeInt(this.f17893g);
            parcel.writeFloat(this.f17894h);
            parcel.writeInt(this.f17895i);
            parcel.writeInt(this.f17896j);
            parcel.writeInt(this.f17897k);
            parcel.writeInt(this.f17898l);
            parcel.writeByte(this.f17899m ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        @Override // com.google.android.flexbox.AbstractC4648b
        /* renamed from: x */
        public boolean mo10588x() {
            return this.f17899m;
        }

        @Override // com.google.android.flexbox.AbstractC4648b
        /* renamed from: y */
        public int mo10587y() {
            return this.f17898l;
        }
    }

    /* renamed from: com.google.android.flexbox.FlexboxLayoutManager$d */
    /* loaded from: classes.dex */
    public static class C4644d {

        /* renamed from: a */
        private int f17900a;

        /* renamed from: b */
        private boolean f17901b;

        /* renamed from: c */
        private int f17902c;

        /* renamed from: d */
        private int f17903d;

        /* renamed from: e */
        private int f17904e;

        /* renamed from: f */
        private int f17905f;

        /* renamed from: g */
        private int f17906g;

        /* renamed from: h */
        private int f17907h;

        /* renamed from: i */
        private int f17908i;

        /* renamed from: j */
        private boolean f17909j;

        private C4644d() {
            this.f17907h = 1;
            this.f17908i = 1;
        }

        /* renamed from: i */
        static /* synthetic */ int m10637i(C4644d c4644d) {
            int i = c4644d.f17902c;
            c4644d.f17902c = i + 1;
            return i;
        }

        /* renamed from: j */
        static /* synthetic */ int m10636j(C4644d c4644d) {
            int i = c4644d.f17902c;
            c4644d.f17902c = i - 1;
            return i;
        }

        /* renamed from: w */
        public boolean m10623w(RecyclerView.C0669a0 c0669a0, List<C4649c> list) {
            int i;
            int i2 = this.f17903d;
            return i2 >= 0 && i2 < c0669a0.m23576b() && (i = this.f17902c) >= 0 && i < list.size();
        }

        public String toString() {
            return "LayoutState{mAvailable=" + this.f17900a + ", mFlexLinePosition=" + this.f17902c + ", mPosition=" + this.f17903d + ", mOffset=" + this.f17904e + ", mScrollingOffset=" + this.f17905f + ", mLastScrollDelta=" + this.f17906g + ", mItemDirection=" + this.f17907h + ", mLayoutDirection=" + this.f17908i + '}';
        }
    }

    /* renamed from: com.google.android.flexbox.FlexboxLayoutManager$e */
    /* loaded from: classes.dex */
    public static class C4645e implements Parcelable {
        public static final Parcelable.Creator<C4645e> CREATOR = new C4646a();

        /* renamed from: a */
        private int f17910a;

        /* renamed from: b */
        private int f17911b;

        /* renamed from: com.google.android.flexbox.FlexboxLayoutManager$e$a */
        /* loaded from: classes.dex */
        static class C4646a implements Parcelable.Creator<C4645e> {
            C4646a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C4645e createFromParcel(Parcel parcel) {
                return new C4645e(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public C4645e[] newArray(int i) {
                return new C4645e[i];
            }
        }

        C4645e() {
        }

        private C4645e(Parcel parcel) {
            this.f17910a = parcel.readInt();
            this.f17911b = parcel.readInt();
        }

        private C4645e(C4645e c4645e) {
            this.f17910a = c4645e.f17910a;
            this.f17911b = c4645e.f17911b;
        }

        /* renamed from: H */
        public boolean m10617H(int i) {
            int i2 = this.f17910a;
            return i2 >= 0 && i2 < i;
        }

        /* renamed from: I */
        public void m10616I() {
            this.f17910a = -1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "SavedState{mAnchorPosition=" + this.f17910a + ", mAnchorOffset=" + this.f17911b + '}';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f17910a);
            parcel.writeInt(this.f17911b);
        }
    }

    public FlexboxLayoutManager(Context context) {
        this(context, 0, 1);
    }

    public FlexboxLayoutManager(Context context, int i, int i2) {
        this.f17880x = -1;
        this.f17857A = new ArrayList();
        this.f17858B = new C4650d(this);
        this.f17862H = new C4641b();
        this.f17866L = -1;
        this.f17867M = Integer.MIN_VALUE;
        this.f17868N = Integer.MIN_VALUE;
        this.f17869O = Integer.MIN_VALUE;
        this.f17871Q = new SparseArray<>();
        this.f17874T = -1;
        this.f17875U = new C4650d.C4652b();
        m10717P2(i);
        m10715Q2(i2);
        m10719O2(4);
        m23657J1(true);
        this.f17872R = context;
    }

    public FlexboxLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        int i3;
        this.f17880x = -1;
        this.f17857A = new ArrayList();
        this.f17858B = new C4650d(this);
        this.f17862H = new C4641b();
        this.f17866L = -1;
        this.f17867M = Integer.MIN_VALUE;
        this.f17868N = Integer.MIN_VALUE;
        this.f17869O = Integer.MIN_VALUE;
        this.f17871Q = new SparseArray<>();
        this.f17874T = -1;
        this.f17875U = new C4650d.C4652b();
        RecyclerView.LayoutManager.Properties m23602p0 = RecyclerView.LayoutManager.m23602p0(context, attributeSet, i, i2);
        int i4 = m23602p0.orientation;
        if (i4 != 0) {
            if (i4 == 1) {
                i3 = m23602p0.reverseLayout ? 3 : 2;
                m10717P2(i3);
            }
        } else if (m23602p0.reverseLayout) {
            m10717P2(1);
        } else {
            i3 = 0;
            m10717P2(i3);
        }
        m10715Q2(1);
        m10719O2(4);
        m23657J1(true);
        this.f17872R = context;
    }

    /* renamed from: A2 */
    private int m10740A2(View view) {
        return m23621e0(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.C0691p) view.getLayoutParams())).rightMargin;
    }

    /* renamed from: B2 */
    private int m10738B2(View view) {
        return m23620f0(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.C0691p) view.getLayoutParams())).topMargin;
    }

    /* renamed from: C2 */
    private int m10736C2(int i, RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        if (m23638U() == 0 || i == 0) {
            return 0;
        }
        m10683l2();
        int i2 = 1;
        this.f17861G.f17909j = true;
        boolean z = !mo10604k() && this.f17881y;
        if (!z ? i <= 0 : i >= 0) {
            i2 = -1;
        }
        int abs = Math.abs(i);
        m10708W2(i2, abs);
        int m10681m2 = this.f17861G.f17905f + m10681m2(c0698v, c0669a0, this.f17861G);
        if (m10681m2 < 0) {
            return 0;
        }
        if (z) {
            if (abs > m10681m2) {
                i = (-i2) * m10681m2;
            }
        } else if (abs > m10681m2) {
            i = i2 * m10681m2;
        }
        this.f17863I.mo23135r(-i);
        this.f17861G.f17906g = i;
        return i;
    }

    /* renamed from: D2 */
    private int m10734D2(int i) {
        int i2;
        boolean z = false;
        if (m23638U() == 0 || i == 0) {
            return 0;
        }
        m10683l2();
        boolean mo10604k = mo10604k();
        View view = this.f17873S;
        int width = mo10604k ? view.getWidth() : view.getHeight();
        int m23587v0 = mo10604k ? m23587v0() : m23618h0();
        if (m23613k0() == 1) {
            z = true;
        }
        if (z) {
            int abs = Math.abs(i);
            if (i < 0) {
                i2 = Math.min((m23587v0 + this.f17862H.f17886d) - width, abs);
                return -i2;
            } else if (this.f17862H.f17886d + i <= 0) {
                return i;
            }
        } else if (i > 0) {
            return Math.min((m23587v0 - this.f17862H.f17886d) - width, i);
        } else {
            if (this.f17862H.f17886d + i >= 0) {
                return i;
            }
        }
        i2 = this.f17862H.f17886d;
        return -i2;
    }

    /* renamed from: E0 */
    private static boolean m10732E0(int i, int i2, int i3) {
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
    private boolean m10731E2(View view, boolean z) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int m23587v0 = m23587v0() - getPaddingRight();
        int m23618h0 = m23618h0() - getPaddingBottom();
        int m10667z2 = m10667z2(view);
        int m10738B2 = m10738B2(view);
        int m10740A2 = m10740A2(view);
        int m10669x2 = m10669x2(view);
        return z ? (paddingLeft <= m10667z2 && m23587v0 >= m10740A2) && (paddingTop <= m10738B2 && m23618h0 >= m10669x2) : (m10667z2 >= m23587v0 || m10740A2 >= paddingLeft) && (m10738B2 >= m23618h0 || m10669x2 >= paddingTop);
    }

    /* renamed from: F2 */
    private int m10729F2(C4649c c4649c, C4644d c4644d) {
        return mo10604k() ? m10727G2(c4649c, c4644d) : m10726H2(c4649c, c4644d);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00ce  */
    /* renamed from: G2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int m10727G2(C4649c c4649c, C4644d c4644d) {
        float f;
        float f2;
        float f3;
        int m10585b;
        int i;
        C4642c c4642c;
        C4650d c4650d;
        int round;
        int round2;
        int measuredHeight;
        View view;
        C4649c c4649c2;
        int i2;
        int i3;
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int m23587v0 = m23587v0();
        int i4 = c4644d.f17904e;
        if (c4644d.f17908i == -1) {
            i4 -= c4649c.f17918g;
        }
        int i5 = i4;
        int i6 = c4644d.f17903d;
        int i7 = this.f17878v;
        int i8 = 1;
        if (i7 != 0) {
            if (i7 == 1) {
                int i9 = c4649c.f17916e;
                f3 = 0.0f;
                f2 = i9 - paddingLeft;
                f = (m23587v0 - i9) + paddingRight;
            } else if (i7 == 2) {
                int i10 = c4649c.f17916e;
                f = paddingLeft + ((m23587v0 - i10) / 2.0f);
                f2 = (m23587v0 - paddingRight) - ((m23587v0 - i10) / 2.0f);
            } else if (i7 == 3) {
                f = paddingLeft;
                f3 = (m23587v0 - c4649c.f17916e) / (c4649c.f17919h != 1 ? i2 - 1 : 1.0f);
                f2 = m23587v0 - paddingRight;
            } else if (i7 == 4) {
                int i11 = c4649c.f17919h;
                f3 = i11 != 0 ? (m23587v0 - c4649c.f17916e) / i11 : 0.0f;
                float f4 = f3 / 2.0f;
                f = paddingLeft + f4;
                f2 = (m23587v0 - paddingRight) - f4;
            } else if (i7 != 5) {
                throw new IllegalStateException("Invalid justifyContent is set: " + this.f17878v);
            } else {
                f3 = c4649c.f17919h != 0 ? (m23587v0 - c4649c.f17916e) / (i3 + 1) : 0.0f;
                f = paddingLeft + f3;
                f2 = (m23587v0 - paddingRight) - f3;
            }
            float f5 = f - this.f17862H.f17886d;
            float f6 = f2 - this.f17862H.f17886d;
            float max = Math.max(f3, 0.0f);
            int i12 = 0;
            m10585b = c4649c.m10585b();
            i = i6;
            while (i < i6 + m10585b) {
                View mo10607h = mo10607h(i);
                if (mo10607h != null) {
                    if (c4644d.f17908i == i8) {
                        m23590u(mo10607h, f17856s);
                        m23606o(mo10607h);
                    } else {
                        m23590u(mo10607h, f17856s);
                        m23603p(mo10607h, i12);
                        i12++;
                    }
                    int i13 = i12;
                    C4650d c4650d2 = this.f17858B;
                    long j = c4650d2.f17933d[i];
                    int m10532y = c4650d2.m10532y(j);
                    int m10533x = this.f17858B.m10533x(j);
                    C4642c c4642c2 = (C4642c) mo10607h.getLayoutParams();
                    if (m10716Q1(mo10607h, m10532y, m10533x, c4642c2)) {
                        mo10607h.measure(m10532y, m10533x);
                    }
                    float m23611l0 = f5 + ((ViewGroup.MarginLayoutParams) c4642c2).leftMargin + m23611l0(mo10607h);
                    float m23599q0 = f6 - (((ViewGroup.MarginLayoutParams) c4642c2).rightMargin + m23599q0(mo10607h));
                    int m23592t0 = i5 + m23592t0(mo10607h);
                    if (this.f17881y) {
                        c4650d = this.f17858B;
                        round = Math.round(m23599q0) - mo10607h.getMeasuredWidth();
                        round2 = Math.round(m23599q0);
                        view = mo10607h;
                        c4649c2 = c4649c;
                        c4642c = c4642c2;
                        measuredHeight = m23592t0 + mo10607h.getMeasuredHeight();
                    } else {
                        c4642c = c4642c2;
                        c4650d = this.f17858B;
                        round = Math.round(m23611l0);
                        round2 = Math.round(m23611l0) + mo10607h.getMeasuredWidth();
                        measuredHeight = m23592t0 + mo10607h.getMeasuredHeight();
                        view = mo10607h;
                        c4649c2 = c4649c;
                    }
                    c4650d.m10566Q(view, c4649c2, round, m23592t0, round2, measuredHeight);
                    i12 = i13;
                    f5 = m23611l0 + mo10607h.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c4642c).rightMargin + m23599q0(mo10607h) + max;
                    f6 = m23599q0 - (((mo10607h.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c4642c).leftMargin) + m23611l0(mo10607h)) + max);
                }
                i++;
                i8 = 1;
            }
            c4644d.f17902c += this.f17861G.f17908i;
            return c4649c.m10586a();
        }
        f = paddingLeft;
        f2 = m23587v0 - paddingRight;
        f3 = 0.0f;
        float f52 = f - this.f17862H.f17886d;
        float f62 = f2 - this.f17862H.f17886d;
        float max2 = Math.max(f3, 0.0f);
        int i122 = 0;
        m10585b = c4649c.m10585b();
        i = i6;
        while (i < i6 + m10585b) {
        }
        c4644d.f17902c += this.f17861G.f17908i;
        return c4649c.m10586a();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00d4  */
    /* renamed from: H2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int m10726H2(C4649c c4649c, C4644d c4644d) {
        float f;
        float f2;
        float f3;
        int m10585b;
        int i;
        float f4;
        C4642c c4642c;
        View view;
        int i2;
        C4650d c4650d;
        int round;
        int measuredWidth;
        int round2;
        View view2;
        C4649c c4649c2;
        int i3;
        int i4;
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int m23618h0 = m23618h0();
        int i5 = c4644d.f17904e;
        int i6 = c4644d.f17904e;
        if (c4644d.f17908i == -1) {
            int i7 = c4649c.f17918g;
            i5 -= i7;
            i6 += i7;
        }
        int i8 = i5;
        int i9 = i6;
        int i10 = c4644d.f17903d;
        int i11 = this.f17878v;
        if (i11 != 0) {
            if (i11 == 1) {
                int i12 = c4649c.f17916e;
                f3 = 0.0f;
                f2 = i12 - paddingTop;
                f = (m23618h0 - i12) + paddingBottom;
            } else if (i11 == 2) {
                int i13 = c4649c.f17916e;
                f = paddingTop + ((m23618h0 - i13) / 2.0f);
                f2 = (m23618h0 - paddingBottom) - ((m23618h0 - i13) / 2.0f);
            } else if (i11 == 3) {
                f = paddingTop;
                f3 = (m23618h0 - c4649c.f17916e) / (c4649c.f17919h != 1 ? i3 - 1 : 1.0f);
                f2 = m23618h0 - paddingBottom;
            } else if (i11 == 4) {
                int i14 = c4649c.f17919h;
                f3 = i14 != 0 ? (m23618h0 - c4649c.f17916e) / i14 : 0.0f;
                float f5 = f3 / 2.0f;
                f = paddingTop + f5;
                f2 = (m23618h0 - paddingBottom) - f5;
            } else if (i11 != 5) {
                throw new IllegalStateException("Invalid justifyContent is set: " + this.f17878v);
            } else {
                f3 = c4649c.f17919h != 0 ? (m23618h0 - c4649c.f17916e) / (i4 + 1) : 0.0f;
                f = paddingTop + f3;
                f2 = (m23618h0 - paddingBottom) - f3;
            }
            float f6 = f - this.f17862H.f17886d;
            float f7 = f2 - this.f17862H.f17886d;
            float max = Math.max(f3, 0.0f);
            int i15 = 0;
            m10585b = c4649c.m10585b();
            i = i10;
            while (i < i10 + m10585b) {
                View mo10607h = mo10607h(i);
                if (mo10607h == null) {
                    i2 = i;
                    f4 = max;
                } else {
                    C4650d c4650d2 = this.f17858B;
                    f4 = max;
                    long j = c4650d2.f17933d[i];
                    int m10532y = c4650d2.m10532y(j);
                    int m10533x = this.f17858B.m10533x(j);
                    if (m10716Q1(mo10607h, m10532y, m10533x, (C4642c) mo10607h.getLayoutParams())) {
                        mo10607h.measure(m10532y, m10533x);
                    }
                    float m23592t0 = f6 + ((ViewGroup.MarginLayoutParams) c4642c).topMargin + m23592t0(mo10607h);
                    float m23641S = f7 - (((ViewGroup.MarginLayoutParams) c4642c).rightMargin + m23641S(mo10607h));
                    if (c4644d.f17908i == 1) {
                        m23590u(mo10607h, f17856s);
                        m23606o(mo10607h);
                    } else {
                        m23590u(mo10607h, f17856s);
                        m23603p(mo10607h, i15);
                        i15++;
                    }
                    int i16 = i15;
                    int m23611l0 = i8 + m23611l0(mo10607h);
                    int m23599q0 = i9 - m23599q0(mo10607h);
                    boolean z = this.f17881y;
                    if (!z) {
                        view = mo10607h;
                        i2 = i;
                        if (this.f17882z) {
                            c4650d = this.f17858B;
                            round = Math.round(m23641S) - view.getMeasuredHeight();
                            measuredWidth = m23611l0 + view.getMeasuredWidth();
                            round2 = Math.round(m23641S);
                        } else {
                            c4650d = this.f17858B;
                            round = Math.round(m23592t0);
                            measuredWidth = m23611l0 + view.getMeasuredWidth();
                            round2 = Math.round(m23592t0) + view.getMeasuredHeight();
                        }
                        view2 = view;
                        c4649c2 = c4649c;
                    } else if (this.f17882z) {
                        c4650d = this.f17858B;
                        m23611l0 = m23599q0 - mo10607h.getMeasuredWidth();
                        view2 = mo10607h;
                        c4649c2 = c4649c;
                        round = Math.round(m23641S) - mo10607h.getMeasuredHeight();
                        view = mo10607h;
                        measuredWidth = m23599q0;
                        i2 = i;
                        round2 = Math.round(m23641S);
                    } else {
                        view = mo10607h;
                        i2 = i;
                        c4650d = this.f17858B;
                        m23611l0 = m23599q0 - view.getMeasuredWidth();
                        round = Math.round(m23592t0);
                        round2 = Math.round(m23592t0) + view.getMeasuredHeight();
                        view2 = view;
                        c4649c2 = c4649c;
                        measuredWidth = m23599q0;
                    }
                    c4650d.m10565R(view2, c4649c2, z, m23611l0, round, measuredWidth, round2);
                    View view3 = view;
                    f6 = m23592t0 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c4642c).topMargin + m23641S(view3) + f4;
                    i15 = i16;
                    f7 = m23641S - (((view3.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c4642c).bottomMargin) + m23592t0(view3)) + f4);
                }
                i = i2 + 1;
                max = f4;
            }
            c4644d.f17902c += this.f17861G.f17908i;
            return c4649c.m10586a();
        }
        f = paddingTop;
        f2 = m23618h0 - paddingBottom;
        f3 = 0.0f;
        float f62 = f - this.f17862H.f17886d;
        float f72 = f2 - this.f17862H.f17886d;
        float max2 = Math.max(f3, 0.0f);
        int i152 = 0;
        m10585b = c4649c.m10585b();
        i = i10;
        while (i < i10 + m10585b) {
        }
        c4644d.f17902c += this.f17861G.f17908i;
        return c4649c.m10586a();
    }

    /* renamed from: I2 */
    private void m10725I2(RecyclerView.C0698v c0698v, C4644d c4644d) {
        if (!c4644d.f17909j) {
            return;
        }
        if (c4644d.f17908i == -1) {
            m10723K2(c0698v, c4644d);
        } else {
            m10722L2(c0698v, c4644d);
        }
    }

    /* renamed from: J2 */
    private void m10724J2(RecyclerView.C0698v c0698v, int i, int i2) {
        while (i2 >= i) {
            m23582x1(i2, c0698v);
            i2--;
        }
    }

    /* renamed from: K2 */
    private void m10723K2(RecyclerView.C0698v c0698v, C4644d c4644d) {
        if (c4644d.f17905f < 0) {
            return;
        }
        this.f17863I.mo23144h();
        int unused = c4644d.f17905f;
        int m23638U = m23638U();
        if (m23638U == 0) {
            return;
        }
        int i = m23638U - 1;
        int i2 = this.f17858B.f17932c[m23605o0(m23639T(i))];
        if (i2 == -1) {
            return;
        }
        C4649c c4649c = this.f17857A.get(i2);
        int i3 = i;
        while (true) {
            if (i3 < 0) {
                break;
            }
            View m23639T = m23639T(i3);
            if (!m10693e2(m23639T, c4644d.f17905f)) {
                break;
            }
            if (c4649c.f17926o == m23605o0(m23639T)) {
                if (i2 <= 0) {
                    m23638U = i3;
                    break;
                }
                i2 += c4644d.f17908i;
                c4649c = this.f17857A.get(i2);
                m23638U = i3;
            }
            i3--;
        }
        m10724J2(c0698v, m23638U, i);
    }

    /* renamed from: L2 */
    private void m10722L2(RecyclerView.C0698v c0698v, C4644d c4644d) {
        int m23638U;
        if (c4644d.f17905f >= 0 && (m23638U = m23638U()) != 0) {
            int i = this.f17858B.f17932c[m23605o0(m23639T(0))];
            int i2 = -1;
            if (i == -1) {
                return;
            }
            C4649c c4649c = this.f17857A.get(i);
            int i3 = 0;
            while (true) {
                if (i3 >= m23638U) {
                    break;
                }
                View m23639T = m23639T(i3);
                if (!m10691f2(m23639T, c4644d.f17905f)) {
                    break;
                }
                if (c4649c.f17927p == m23605o0(m23639T)) {
                    if (i >= this.f17857A.size() - 1) {
                        i2 = i3;
                        break;
                    }
                    i += c4644d.f17908i;
                    c4649c = this.f17857A.get(i);
                    i2 = i3;
                }
                i3++;
            }
            m10724J2(c0698v, 0, i2);
        }
    }

    /* renamed from: M2 */
    private void m10721M2() {
        int m23617i0 = mo10604k() ? m23617i0() : m23585w0();
        this.f17861G.f17901b = m23617i0 == 0 || m23617i0 == Integer.MIN_VALUE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x003f, code lost:
        if (r6.f17877u == 2) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0041, code lost:
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x004c, code lost:
        if (r6.f17877u == 2) goto L28;
     */
    /* renamed from: N2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m10720N2() {
        int m23613k0 = m23613k0();
        int i = this.f17876t;
        boolean z = false;
        if (i == 0) {
            this.f17881y = m23613k0 == 1;
        } else if (i == 1) {
            this.f17881y = m23613k0 != 1;
        } else if (i == 2) {
            boolean z2 = m23613k0 == 1;
            this.f17881y = z2;
            if (this.f17877u == 2) {
                this.f17881y = !z2;
            }
        } else if (i == 3) {
            if (m23613k0 == 1) {
                z = true;
            }
            this.f17881y = z;
            if (this.f17877u == 2) {
                this.f17881y = !z;
            }
            this.f17882z = true;
            return;
        } else {
            this.f17881y = false;
        }
        this.f17882z = z;
    }

    /* renamed from: Q1 */
    private boolean m10716Q1(View view, int i, int i2, RecyclerView.C0691p c0691p) {
        return view.isLayoutRequested() || !m23670D0() || !m10732E0(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) c0691p).width) || !m10732E0(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) c0691p).height);
    }

    /* renamed from: R2 */
    private boolean m10713R2(RecyclerView.C0669a0 c0669a0, C4641b c4641b) {
        boolean z = false;
        if (m23638U() == 0) {
            return false;
        }
        View m10677q2 = c4641b.f17887e ? m10677q2(c0669a0.m23576b()) : m10680n2(c0669a0.m23576b());
        if (m10677q2 == null) {
            return false;
        }
        c4641b.m10649r(m10677q2);
        if (!c0669a0.m23573e() && mo23425W1()) {
            if (this.f17863I.mo23145g(m10677q2) >= this.f17863I.mo23143i() || this.f17863I.mo23148d(m10677q2) < this.f17863I.mo23139m()) {
                z = true;
            }
            if (z) {
                c4641b.f17885c = c4641b.f17887e ? this.f17863I.mo23143i() : this.f17863I.mo23139m();
            }
        }
        return true;
    }

    /* renamed from: S2 */
    private boolean m10712S2(RecyclerView.C0669a0 c0669a0, C4641b c4641b, C4645e c4645e) {
        int i;
        boolean z = false;
        if (!c0669a0.m23573e() && (i = this.f17866L) != -1) {
            if (i >= 0 && i < c0669a0.m23576b()) {
                c4641b.f17883a = this.f17866L;
                c4641b.f17884b = this.f17858B.f17932c[c4641b.f17883a];
                C4645e c4645e2 = this.f17865K;
                if (c4645e2 != null && c4645e2.m10617H(c0669a0.m23576b())) {
                    c4641b.f17885c = this.f17863I.mo23139m() + c4645e.f17911b;
                    c4641b.f17889g = true;
                    c4641b.f17884b = -1;
                    return true;
                } else if (this.f17867M != Integer.MIN_VALUE) {
                    c4641b.f17885c = (mo10604k() || !this.f17881y) ? this.f17863I.mo23139m() + this.f17867M : this.f17867M - this.f17863I.mo23142j();
                    return true;
                } else {
                    View mo23649N = mo23649N(this.f17866L);
                    if (mo23649N == null) {
                        if (m23638U() > 0) {
                            if (this.f17866L < m23605o0(m23639T(0))) {
                                z = true;
                            }
                            c4641b.f17887e = z;
                        }
                        c4641b.m10650q();
                    } else if (this.f17863I.mo23147e(mo23649N) > this.f17863I.mo23138n()) {
                        c4641b.m10650q();
                        return true;
                    } else if (this.f17863I.mo23145g(mo23649N) - this.f17863I.mo23139m() < 0) {
                        c4641b.f17885c = this.f17863I.mo23139m();
                        c4641b.f17887e = false;
                        return true;
                    } else if (this.f17863I.mo23143i() - this.f17863I.mo23148d(mo23649N) < 0) {
                        c4641b.f17885c = this.f17863I.mo23143i();
                        c4641b.f17887e = true;
                        return true;
                    } else {
                        c4641b.f17885c = c4641b.f17887e ? this.f17863I.mo23148d(mo23649N) + this.f17863I.m23150o() : this.f17863I.mo23145g(mo23649N);
                    }
                    return true;
                }
            }
            this.f17866L = -1;
            this.f17867M = Integer.MIN_VALUE;
        }
        return false;
    }

    /* renamed from: T2 */
    private void m10711T2(RecyclerView.C0669a0 c0669a0, C4641b c4641b) {
        if (!m10712S2(c0669a0, c4641b, this.f17865K) && !m10713R2(c0669a0, c4641b)) {
            c4641b.m10650q();
            c4641b.f17883a = 0;
            c4641b.f17884b = 0;
        }
    }

    /* renamed from: U2 */
    private void m10710U2(int i) {
        if (i >= m10675s2()) {
            return;
        }
        int m23638U = m23638U();
        this.f17858B.m10537t(m23638U);
        this.f17858B.m10536u(m23638U);
        this.f17858B.m10538s(m23638U);
        if (i >= this.f17858B.f17932c.length) {
            return;
        }
        this.f17874T = i;
        View m10668y2 = m10668y2();
        if (m10668y2 == null) {
            return;
        }
        this.f17866L = m23605o0(m10668y2);
        this.f17867M = (mo10604k() || !this.f17881y) ? this.f17863I.mo23145g(m10668y2) - this.f17863I.mo23139m() : this.f17863I.mo23148d(m10668y2) + this.f17863I.mo23142j();
    }

    /* renamed from: V2 */
    private void m10709V2(int i) {
        int i2;
        C4650d c4650d;
        C4650d.C4652b c4652b;
        int i3;
        List<C4649c> list;
        int i4;
        int i5;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(m23587v0(), m23585w0());
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(m23618h0(), m23617i0());
        int m23587v0 = m23587v0();
        int m23618h0 = m23618h0();
        boolean z = true;
        if (mo10604k()) {
            int i6 = this.f17868N;
            if (i6 == Integer.MIN_VALUE || i6 == m23587v0) {
                z = false;
            }
            if (this.f17861G.f17901b) {
                i2 = this.f17872R.getResources().getDisplayMetrics().heightPixels;
            }
            i2 = this.f17861G.f17900a;
        } else {
            int i7 = this.f17869O;
            if (i7 == Integer.MIN_VALUE || i7 == m23618h0) {
                z = false;
            }
            if (this.f17861G.f17901b) {
                i2 = this.f17872R.getResources().getDisplayMetrics().widthPixels;
            }
            i2 = this.f17861G.f17900a;
        }
        int i8 = i2;
        this.f17868N = m23587v0;
        this.f17869O = m23618h0;
        int i9 = this.f17874T;
        if (i9 == -1 && (this.f17866L != -1 || z)) {
            if (this.f17862H.f17887e) {
                return;
            }
            this.f17857A.clear();
            this.f17875U.m10530a();
            boolean mo10604k = mo10604k();
            C4650d c4650d2 = this.f17858B;
            C4650d.C4652b c4652b2 = this.f17875U;
            if (mo10604k) {
                c4650d2.m10552e(c4652b2, makeMeasureSpec, makeMeasureSpec2, i8, this.f17862H.f17883a, this.f17857A);
            } else {
                c4650d2.m10549h(c4652b2, makeMeasureSpec, makeMeasureSpec2, i8, this.f17862H.f17883a, this.f17857A);
            }
            this.f17857A = this.f17875U.f17935a;
            this.f17858B.m10541p(makeMeasureSpec, makeMeasureSpec2);
            this.f17858B.m10559X();
            C4641b c4641b = this.f17862H;
            c4641b.f17884b = this.f17858B.f17932c[c4641b.f17883a];
            this.f17861G.f17902c = this.f17862H.f17884b;
            return;
        }
        int min = i9 != -1 ? Math.min(i9, this.f17862H.f17883a) : this.f17862H.f17883a;
        this.f17875U.m10530a();
        if (mo10604k()) {
            if (this.f17857A.size() <= 0) {
                this.f17858B.m10538s(i);
                this.f17858B.m10553d(this.f17875U, makeMeasureSpec, makeMeasureSpec2, i8, 0, this.f17857A);
                this.f17857A = this.f17875U.f17935a;
                this.f17858B.m10540q(makeMeasureSpec, makeMeasureSpec2, min);
                this.f17858B.m10558Y(min);
            }
            this.f17858B.m10547j(this.f17857A, min);
            c4650d = this.f17858B;
            c4652b = this.f17875U;
            i3 = this.f17862H.f17883a;
            list = this.f17857A;
            i4 = makeMeasureSpec;
            i5 = makeMeasureSpec2;
            c4650d.m10555b(c4652b, i4, i5, i8, min, i3, list);
            this.f17857A = this.f17875U.f17935a;
            this.f17858B.m10540q(makeMeasureSpec, makeMeasureSpec2, min);
            this.f17858B.m10558Y(min);
        } else if (this.f17857A.size() <= 0) {
            this.f17858B.m10538s(i);
            this.f17858B.m10550g(this.f17875U, makeMeasureSpec, makeMeasureSpec2, i8, 0, this.f17857A);
            this.f17857A = this.f17875U.f17935a;
            this.f17858B.m10540q(makeMeasureSpec, makeMeasureSpec2, min);
            this.f17858B.m10558Y(min);
        } else {
            this.f17858B.m10547j(this.f17857A, min);
            c4650d = this.f17858B;
            c4652b = this.f17875U;
            i3 = this.f17862H.f17883a;
            list = this.f17857A;
            i4 = makeMeasureSpec2;
            i5 = makeMeasureSpec;
            c4650d.m10555b(c4652b, i4, i5, i8, min, i3, list);
            this.f17857A = this.f17875U.f17935a;
            this.f17858B.m10540q(makeMeasureSpec, makeMeasureSpec2, min);
            this.f17858B.m10558Y(min);
        }
    }

    /* renamed from: W2 */
    private void m10708W2(int i, int i2) {
        this.f17861G.f17908i = i;
        boolean mo10604k = mo10604k();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(m23587v0(), m23585w0());
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(m23618h0(), m23617i0());
        int i3 = 0;
        boolean z = !mo10604k && this.f17881y;
        if (i == 1) {
            View m23639T = m23639T(m23638U() - 1);
            this.f17861G.f17904e = this.f17863I.mo23148d(m23639T);
            int m23605o0 = m23605o0(m23639T);
            View m10676r2 = m10676r2(m23639T, this.f17857A.get(this.f17858B.f17932c[m23605o0]));
            this.f17861G.f17907h = 1;
            C4644d c4644d = this.f17861G;
            c4644d.f17903d = m23605o0 + c4644d.f17907h;
            if (this.f17858B.f17932c.length <= this.f17861G.f17903d) {
                this.f17861G.f17902c = -1;
            } else {
                C4644d c4644d2 = this.f17861G;
                c4644d2.f17902c = this.f17858B.f17932c[c4644d2.f17903d];
            }
            if (z) {
                this.f17861G.f17904e = this.f17863I.mo23145g(m10676r2);
                this.f17861G.f17905f = (-this.f17863I.mo23145g(m10676r2)) + this.f17863I.mo23139m();
                C4644d c4644d3 = this.f17861G;
                if (c4644d3.f17905f >= 0) {
                    i3 = this.f17861G.f17905f;
                }
                c4644d3.f17905f = i3;
            } else {
                this.f17861G.f17904e = this.f17863I.mo23148d(m10676r2);
                this.f17861G.f17905f = this.f17863I.mo23148d(m10676r2) - this.f17863I.mo23143i();
            }
            if ((this.f17861G.f17902c == -1 || this.f17861G.f17902c > this.f17857A.size() - 1) && this.f17861G.f17903d <= getFlexItemCount()) {
                int i4 = i2 - this.f17861G.f17905f;
                this.f17875U.m10530a();
                if (i4 > 0) {
                    C4650d c4650d = this.f17858B;
                    C4650d.C4652b c4652b = this.f17875U;
                    int i5 = this.f17861G.f17903d;
                    List<C4649c> list = this.f17857A;
                    if (mo10604k) {
                        c4650d.m10553d(c4652b, makeMeasureSpec, makeMeasureSpec2, i4, i5, list);
                    } else {
                        c4650d.m10550g(c4652b, makeMeasureSpec, makeMeasureSpec2, i4, i5, list);
                    }
                    this.f17858B.m10540q(makeMeasureSpec, makeMeasureSpec2, this.f17861G.f17903d);
                    this.f17858B.m10558Y(this.f17861G.f17903d);
                }
            }
        } else {
            View m23639T2 = m23639T(0);
            this.f17861G.f17904e = this.f17863I.mo23145g(m23639T2);
            int m23605o02 = m23605o0(m23639T2);
            View m10679o2 = m10679o2(m23639T2, this.f17857A.get(this.f17858B.f17932c[m23605o02]));
            this.f17861G.f17907h = 1;
            int i6 = this.f17858B.f17932c[m23605o02];
            if (i6 == -1) {
                i6 = 0;
            }
            if (i6 > 0) {
                this.f17861G.f17903d = m23605o02 - this.f17857A.get(i6 - 1).m10585b();
            } else {
                this.f17861G.f17903d = -1;
            }
            this.f17861G.f17902c = i6 > 0 ? i6 - 1 : 0;
            C4644d c4644d4 = this.f17861G;
            AbstractC0764o abstractC0764o = this.f17863I;
            if (z) {
                c4644d4.f17904e = abstractC0764o.mo23148d(m10679o2);
                this.f17861G.f17905f = this.f17863I.mo23148d(m10679o2) - this.f17863I.mo23143i();
                C4644d c4644d5 = this.f17861G;
                if (c4644d5.f17905f >= 0) {
                    i3 = this.f17861G.f17905f;
                }
                c4644d5.f17905f = i3;
            } else {
                c4644d4.f17904e = abstractC0764o.mo23145g(m10679o2);
                this.f17861G.f17905f = (-this.f17863I.mo23145g(m10679o2)) + this.f17863I.mo23139m();
            }
        }
        C4644d c4644d6 = this.f17861G;
        c4644d6.f17900a = i2 - c4644d6.f17905f;
    }

    /* renamed from: X2 */
    private void m10706X2(C4641b c4641b, boolean z, boolean z2) {
        C4644d c4644d;
        int mo23143i;
        int i;
        if (z2) {
            m10721M2();
        } else {
            this.f17861G.f17901b = false;
        }
        if (mo10604k() || !this.f17881y) {
            c4644d = this.f17861G;
            mo23143i = this.f17863I.mo23143i();
            i = c4641b.f17885c;
        } else {
            c4644d = this.f17861G;
            mo23143i = c4641b.f17885c;
            i = getPaddingRight();
        }
        c4644d.f17900a = mo23143i - i;
        this.f17861G.f17903d = c4641b.f17883a;
        this.f17861G.f17907h = 1;
        this.f17861G.f17908i = 1;
        this.f17861G.f17904e = c4641b.f17885c;
        this.f17861G.f17905f = Integer.MIN_VALUE;
        this.f17861G.f17902c = c4641b.f17884b;
        if (!z || this.f17857A.size() <= 1 || c4641b.f17884b < 0 || c4641b.f17884b >= this.f17857A.size() - 1) {
            return;
        }
        C4644d.m10637i(this.f17861G);
        this.f17861G.f17903d += this.f17857A.get(c4641b.f17884b).m10585b();
    }

    /* renamed from: Y2 */
    private void m10704Y2(C4641b c4641b, boolean z, boolean z2) {
        C4644d c4644d;
        int i;
        if (z2) {
            m10721M2();
        } else {
            this.f17861G.f17901b = false;
        }
        if (mo10604k() || !this.f17881y) {
            c4644d = this.f17861G;
            i = c4641b.f17885c;
        } else {
            c4644d = this.f17861G;
            i = this.f17873S.getWidth() - c4641b.f17885c;
        }
        c4644d.f17900a = i - this.f17863I.mo23139m();
        this.f17861G.f17903d = c4641b.f17883a;
        this.f17861G.f17907h = 1;
        this.f17861G.f17908i = -1;
        this.f17861G.f17904e = c4641b.f17885c;
        this.f17861G.f17905f = Integer.MIN_VALUE;
        this.f17861G.f17902c = c4641b.f17884b;
        if (!z || c4641b.f17884b <= 0 || this.f17857A.size() <= c4641b.f17884b) {
            return;
        }
        C4644d.m10636j(this.f17861G);
        this.f17861G.f17903d -= this.f17857A.get(c4641b.f17884b).m10585b();
    }

    /* renamed from: e2 */
    private boolean m10693e2(View view, int i) {
        return (mo10604k() || !this.f17881y) ? this.f17863I.mo23145g(view) >= this.f17863I.mo23144h() - i : this.f17863I.mo23148d(view) <= i;
    }

    /* renamed from: f2 */
    private boolean m10691f2(View view, int i) {
        return (mo10604k() || !this.f17881y) ? this.f17863I.mo23148d(view) <= i : this.f17863I.mo23144h() - this.f17863I.mo23145g(view) <= i;
    }

    /* renamed from: g2 */
    private void m10690g2() {
        this.f17857A.clear();
        this.f17862H.m10648s();
        this.f17862H.f17886d = 0;
    }

    /* renamed from: h2 */
    private int m10688h2(RecyclerView.C0669a0 c0669a0) {
        if (m23638U() == 0) {
            return 0;
        }
        int m23576b = c0669a0.m23576b();
        m10683l2();
        View m10680n2 = m10680n2(m23576b);
        View m10677q2 = m10677q2(m23576b);
        if (c0669a0.m23576b() == 0 || m10680n2 == null || m10677q2 == null) {
            return 0;
        }
        return Math.min(this.f17863I.mo23138n(), this.f17863I.mo23148d(m10677q2) - this.f17863I.mo23145g(m10680n2));
    }

    /* renamed from: i2 */
    private int m10687i2(RecyclerView.C0669a0 c0669a0) {
        if (m23638U() == 0) {
            return 0;
        }
        int m23576b = c0669a0.m23576b();
        View m10680n2 = m10680n2(m23576b);
        View m10677q2 = m10677q2(m23576b);
        if (c0669a0.m23576b() != 0 && m10680n2 != null && m10677q2 != null) {
            int m23605o0 = m23605o0(m10680n2);
            int m23605o02 = m23605o0(m10677q2);
            int abs = Math.abs(this.f17863I.mo23148d(m10677q2) - this.f17863I.mo23145g(m10680n2));
            int[] iArr = this.f17858B.f17932c;
            int i = iArr[m23605o0];
            if (i != 0 && i != -1) {
                return Math.round((i * (abs / ((iArr[m23605o02] - i) + 1))) + (this.f17863I.mo23139m() - this.f17863I.mo23145g(m10680n2)));
            }
        }
        return 0;
    }

    /* renamed from: j2 */
    private int m10686j2(RecyclerView.C0669a0 c0669a0) {
        if (m23638U() == 0) {
            return 0;
        }
        int m23576b = c0669a0.m23576b();
        View m10680n2 = m10680n2(m23576b);
        View m10677q2 = m10677q2(m23576b);
        if (c0669a0.m23576b() == 0 || m10680n2 == null || m10677q2 == null) {
            return 0;
        }
        int m10678p2 = m10678p2();
        return (int) ((Math.abs(this.f17863I.mo23148d(m10677q2) - this.f17863I.mo23145g(m10680n2)) / ((m10675s2() - m10678p2) + 1)) * c0669a0.m23576b());
    }

    /* renamed from: k2 */
    private void m10685k2() {
        if (this.f17861G == null) {
            this.f17861G = new C4644d();
        }
    }

    /* renamed from: l2 */
    private void m10683l2() {
        AbstractC0764o m23151c;
        if (this.f17863I != null) {
            return;
        }
        if (!mo10604k() ? this.f17877u != 0 : this.f17877u == 0) {
            this.f17863I = AbstractC0764o.m23153a(this);
            m23151c = AbstractC0764o.m23151c(this);
        } else {
            this.f17863I = AbstractC0764o.m23151c(this);
            m23151c = AbstractC0764o.m23153a(this);
        }
        this.f17864J = m23151c;
    }

    /* renamed from: m2 */
    private int m10681m2(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, C4644d c4644d) {
        if (c4644d.f17905f != Integer.MIN_VALUE) {
            if (c4644d.f17900a < 0) {
                c4644d.f17905f += c4644d.f17900a;
            }
            m10725I2(c0698v, c4644d);
        }
        int i = c4644d.f17900a;
        int i2 = c4644d.f17900a;
        int i3 = 0;
        boolean mo10604k = mo10604k();
        while (true) {
            if ((i2 > 0 || this.f17861G.f17901b) && c4644d.m10623w(c0669a0, this.f17857A)) {
                C4649c c4649c = this.f17857A.get(c4644d.f17902c);
                c4644d.f17903d = c4649c.f17926o;
                i3 += m10729F2(c4649c, c4644d);
                c4644d.f17904e = (mo10604k || !this.f17881y) ? c4644d.f17904e + (c4649c.m10586a() * c4644d.f17908i) : c4644d.f17904e - (c4649c.m10586a() * c4644d.f17908i);
                i2 -= c4649c.m10586a();
            }
        }
        c4644d.f17900a -= i3;
        if (c4644d.f17905f != Integer.MIN_VALUE) {
            c4644d.f17905f += i3;
            if (c4644d.f17900a < 0) {
                c4644d.f17905f += c4644d.f17900a;
            }
            m10725I2(c0698v, c4644d);
        }
        return i - c4644d.f17900a;
    }

    /* renamed from: n2 */
    private View m10680n2(int i) {
        View m10673u2 = m10673u2(0, m23638U(), i);
        if (m10673u2 == null) {
            return null;
        }
        int i2 = this.f17858B.f17932c[m23605o0(m10673u2)];
        if (i2 != -1) {
            return m10679o2(m10673u2, this.f17857A.get(i2));
        }
        return null;
    }

    /* renamed from: o2 */
    private View m10679o2(View view, C4649c c4649c) {
        boolean mo10604k = mo10604k();
        int i = c4649c.f17919h;
        for (int i2 = 1; i2 < i; i2++) {
            View m23639T = m23639T(i2);
            if (m23639T != null && m23639T.getVisibility() != 8) {
                if (!this.f17881y || mo10604k) {
                    if (this.f17863I.mo23145g(view) <= this.f17863I.mo23145g(m23639T)) {
                    }
                    view = m23639T;
                } else {
                    if (this.f17863I.mo23148d(view) >= this.f17863I.mo23148d(m23639T)) {
                    }
                    view = m23639T;
                }
            }
        }
        return view;
    }

    /* renamed from: q2 */
    private View m10677q2(int i) {
        View m10673u2 = m10673u2(m23638U() - 1, -1, i);
        if (m10673u2 == null) {
            return null;
        }
        return m10676r2(m10673u2, this.f17857A.get(this.f17858B.f17932c[m23605o0(m10673u2)]));
    }

    /* renamed from: r2 */
    private View m10676r2(View view, C4649c c4649c) {
        boolean mo10604k = mo10604k();
        int m23638U = (m23638U() - c4649c.f17919h) - 1;
        for (int m23638U2 = m23638U() - 2; m23638U2 > m23638U; m23638U2--) {
            View m23639T = m23639T(m23638U2);
            if (m23639T != null && m23639T.getVisibility() != 8) {
                if (!this.f17881y || mo10604k) {
                    if (this.f17863I.mo23148d(view) >= this.f17863I.mo23148d(m23639T)) {
                    }
                    view = m23639T;
                } else {
                    if (this.f17863I.mo23145g(view) <= this.f17863I.mo23145g(m23639T)) {
                    }
                    view = m23639T;
                }
            }
        }
        return view;
    }

    /* renamed from: t2 */
    private View m10674t2(int i, int i2, boolean z) {
        int i3 = i2 > i ? 1 : -1;
        while (i != i2) {
            View m23639T = m23639T(i);
            if (m10731E2(m23639T, z)) {
                return m23639T;
            }
            i += i3;
        }
        return null;
    }

    /* renamed from: u2 */
    private View m10673u2(int i, int i2, int i3) {
        m10683l2();
        m10685k2();
        int mo23139m = this.f17863I.mo23139m();
        int mo23143i = this.f17863I.mo23143i();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View m23639T = m23639T(i);
            int m23605o0 = m23605o0(m23639T);
            if (m23605o0 >= 0 && m23605o0 < i3) {
                if (((RecyclerView.C0691p) m23639T.getLayoutParams()).m23533D()) {
                    if (view2 == null) {
                        view2 = m23639T;
                    }
                } else if (this.f17863I.mo23145g(m23639T) >= mo23139m && this.f17863I.mo23148d(m23639T) <= mo23143i) {
                    return m23639T;
                } else {
                    if (view == null) {
                        view = m23639T;
                    }
                }
            }
            i += i4;
        }
        return view != null ? view : view2;
    }

    /* renamed from: v2 */
    private int m10672v2(int i, RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, boolean z) {
        int i2;
        int mo23143i;
        if (!mo10604k() && this.f17881y) {
            int mo23139m = i - this.f17863I.mo23139m();
            if (mo23139m <= 0) {
                return 0;
            }
            i2 = m10736C2(mo23139m, c0698v, c0669a0);
        } else {
            int mo23143i2 = this.f17863I.mo23143i() - i;
            if (mo23143i2 <= 0) {
                return 0;
            }
            i2 = -m10736C2(-mo23143i2, c0698v, c0669a0);
        }
        int i3 = i + i2;
        if (!z || (mo23143i = this.f17863I.mo23143i() - i3) <= 0) {
            return i2;
        }
        this.f17863I.mo23135r(mo23143i);
        return mo23143i + i2;
    }

    /* renamed from: w2 */
    private int m10671w2(int i, RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, boolean z) {
        int i2;
        int mo23139m;
        if (mo10604k() || !this.f17881y) {
            int mo23139m2 = i - this.f17863I.mo23139m();
            if (mo23139m2 <= 0) {
                return 0;
            }
            i2 = -m10736C2(mo23139m2, c0698v, c0669a0);
        } else {
            int mo23143i = this.f17863I.mo23143i() - i;
            if (mo23143i <= 0) {
                return 0;
            }
            i2 = m10736C2(-mo23143i, c0698v, c0669a0);
        }
        int i3 = i + i2;
        if (!z || (mo23139m = i3 - this.f17863I.mo23139m()) <= 0) {
            return i2;
        }
        this.f17863I.mo23135r(-mo23139m);
        return i2 - mo23139m;
    }

    /* renamed from: x2 */
    private int m10669x2(View view) {
        return m23627Z(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.C0691p) view.getLayoutParams())).bottomMargin;
    }

    /* renamed from: y2 */
    private View m10668y2() {
        return m23639T(0);
    }

    /* renamed from: z2 */
    private int m10667z2(View view) {
        return m23624b0(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.C0691p) view.getLayoutParams())).leftMargin;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: B */
    public int mo10739B(RecyclerView.C0669a0 c0669a0) {
        return m10688h2(c0669a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: C */
    public int mo10737C(RecyclerView.C0669a0 c0669a0) {
        return m10687i2(c0669a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: D */
    public int mo10735D(RecyclerView.C0669a0 c0669a0) {
        return m10686j2(c0669a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: E */
    public int mo10733E(RecyclerView.C0669a0 c0669a0) {
        return m10688h2(c0669a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: F */
    public int mo10730F(RecyclerView.C0669a0 c0669a0) {
        return m10687i2(c0669a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: G */
    public int mo10728G(RecyclerView.C0669a0 c0669a0) {
        return m10686j2(c0669a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: G1 */
    public int mo5196G1(int i, RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        if (!mo10604k() || (this.f17877u == 0 && mo10604k())) {
            int m10736C2 = m10736C2(i, c0698v, c0669a0);
            this.f17871Q.clear();
            return m10736C2;
        }
        int m10734D2 = m10734D2(i);
        this.f17862H.f17886d += m10734D2;
        this.f17864J.mo23135r(-m10734D2);
        return m10734D2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: H1 */
    public void mo5319H1(int i) {
        this.f17866L = i;
        this.f17867M = Integer.MIN_VALUE;
        C4645e c4645e = this.f17865K;
        if (c4645e != null) {
            c4645e.m10616I();
        }
        m23669D1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: I1 */
    public int mo5195I1(int i, RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        if (mo10604k() || (this.f17877u == 0 && !mo10604k())) {
            int m10736C2 = m10736C2(i, c0698v, c0669a0);
            this.f17871Q.clear();
            return m10736C2;
        }
        int m10734D2 = m10734D2(i);
        this.f17862H.f17886d += m10734D2;
        this.f17864J.mo23135r(-m10734D2);
        return m10734D2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: N0 */
    public void mo5318N0(RecyclerView.AbstractC0679h abstractC0679h, RecyclerView.AbstractC0679h abstractC0679h2) {
        m23591t1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: O */
    public RecyclerView.C0691p mo5276O() {
        return new C4642c(-2, -2);
    }

    /* renamed from: O2 */
    public void m10719O2(int i) {
        int i2 = this.f17879w;
        if (i2 != i) {
            if (i2 == 4 || i == 4) {
                m23591t1();
                m10690g2();
            }
            this.f17879w = i;
            m23669D1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: P */
    public RecyclerView.C0691p mo10718P(Context context, AttributeSet attributeSet) {
        return new C4642c(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: P0 */
    public void mo5194P0(RecyclerView recyclerView) {
        super.mo5194P0(recyclerView);
        this.f17873S = (View) recyclerView.getParent();
    }

    /* renamed from: P2 */
    public void m10717P2(int i) {
        if (this.f17876t != i) {
            m23591t1();
            this.f17876t = i;
            this.f17863I = null;
            this.f17864J = null;
            m10690g2();
            m23669D1();
        }
    }

    /* renamed from: Q2 */
    public void m10715Q2(int i) {
        if (i != 2) {
            int i2 = this.f17877u;
            if (i2 == i) {
                return;
            }
            if (i2 == 0 || i == 0) {
                m23591t1();
                m10690g2();
            }
            this.f17877u = i;
            this.f17863I = null;
            this.f17864J = null;
            m23669D1();
            return;
        }
        throw new UnsupportedOperationException("wrap_reverse is not supported in FlexboxLayoutManager");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: R0 */
    public void mo10714R0(RecyclerView recyclerView, RecyclerView.C0698v c0698v) {
        super.mo10714R0(recyclerView, c0698v);
        if (this.f17870P) {
            m23588u1(c0698v);
            c0698v.m23503c();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: T1 */
    public void mo5317T1(RecyclerView recyclerView, RecyclerView.C0669a0 c0669a0, int i) {
        C0760l c0760l = new C0760l(recyclerView.getContext());
        c0760l.m23461p(i);
        m23636U1(c0760l);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0703z.AbstractC0705b
    /* renamed from: a */
    public PointF mo10702a(int i) {
        if (m23638U() == 0) {
            return null;
        }
        int i2 = i < m23605o0(m23639T(0)) ? -1 : 1;
        return mo10604k() ? new PointF(0.0f, i2) : new PointF(i2, 0.0f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: a1 */
    public void mo10701a1(RecyclerView recyclerView, int i, int i2) {
        super.mo10701a1(recyclerView, i, i2);
        m10710U2(i);
    }

    @Override // com.google.android.flexbox.AbstractC4647a
    /* renamed from: b */
    public void mo10612b(View view, int i, int i2, C4649c c4649c) {
        int m23592t0;
        int m23641S;
        m23590u(view, f17856s);
        if (mo10604k()) {
            m23592t0 = m23611l0(view);
            m23641S = m23599q0(view);
        } else {
            m23592t0 = m23592t0(view);
            m23641S = m23641S(view);
        }
        int i3 = m23592t0 + m23641S;
        c4649c.f17916e += i3;
        c4649c.f17917f += i3;
    }

    @Override // com.google.android.flexbox.AbstractC4647a
    /* renamed from: c */
    public void mo10611c(C4649c c4649c) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: c1 */
    public void mo10698c1(RecyclerView recyclerView, int i, int i2, int i3) {
        super.mo10698c1(recyclerView, i, i2, i3);
        m10710U2(Math.min(i, i2));
    }

    @Override // com.google.android.flexbox.AbstractC4647a
    /* renamed from: d */
    public View mo10610d(int i) {
        return mo10607h(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: d1 */
    public void mo10696d1(RecyclerView recyclerView, int i, int i2) {
        super.mo10696d1(recyclerView, i, i2);
        m10710U2(i);
    }

    @Override // com.google.android.flexbox.AbstractC4647a
    /* renamed from: e */
    public int mo10609e(int i, int i2, int i3) {
        return RecyclerView.LayoutManager.m23635V(m23587v0(), m23585w0(), i2, i3, mo5292v());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: e1 */
    public void mo10694e1(RecyclerView recyclerView, int i, int i2) {
        super.mo10694e1(recyclerView, i, i2);
        m10710U2(i);
    }

    @Override // com.google.android.flexbox.AbstractC4647a
    /* renamed from: f */
    public void mo10608f(int i, View view) {
        this.f17871Q.put(i, view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: f1 */
    public void mo10692f1(RecyclerView recyclerView, int i, int i2, Object obj) {
        super.mo10692f1(recyclerView, i, i2, obj);
        m10710U2(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: g1 */
    public void mo5188g1(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        int i;
        int i2;
        this.f17859C = c0698v;
        this.f17860D = c0669a0;
        int m23576b = c0669a0.m23576b();
        if (m23576b != 0 || !c0669a0.m23573e()) {
            m10720N2();
            m10683l2();
            m10685k2();
            this.f17858B.m10537t(m23576b);
            this.f17858B.m10536u(m23576b);
            this.f17858B.m10538s(m23576b);
            this.f17861G.f17909j = false;
            C4645e c4645e = this.f17865K;
            if (c4645e != null && c4645e.m10617H(m23576b)) {
                this.f17866L = this.f17865K.f17910a;
            }
            if (!this.f17862H.f17888f || this.f17866L != -1 || this.f17865K != null) {
                this.f17862H.m10648s();
                m10711T2(c0669a0, this.f17862H);
                this.f17862H.f17888f = true;
            }
            m23663H(c0698v);
            if (this.f17862H.f17887e) {
                m10704Y2(this.f17862H, false, true);
            } else {
                m10706X2(this.f17862H, false, true);
            }
            m10709V2(m23576b);
            if (this.f17862H.f17887e) {
                m10681m2(c0698v, c0669a0, this.f17861G);
                i2 = this.f17861G.f17904e;
                m10706X2(this.f17862H, true, false);
                m10681m2(c0698v, c0669a0, this.f17861G);
                i = this.f17861G.f17904e;
            } else {
                m10681m2(c0698v, c0669a0, this.f17861G);
                i = this.f17861G.f17904e;
                m10704Y2(this.f17862H, true, false);
                m10681m2(c0698v, c0669a0, this.f17861G);
                i2 = this.f17861G.f17904e;
            }
            if (m23638U() <= 0) {
                return;
            }
            if (this.f17862H.f17887e) {
                m10671w2(i2 + m10672v2(i, c0698v, c0669a0, true), c0698v, c0669a0, false);
            } else {
                m10672v2(i + m10671w2(i2, c0698v, c0669a0, true), c0698v, c0669a0, false);
            }
        }
    }

    @Override // com.google.android.flexbox.AbstractC4647a
    public int getAlignContent() {
        return 5;
    }

    @Override // com.google.android.flexbox.AbstractC4647a
    public int getAlignItems() {
        return this.f17879w;
    }

    @Override // com.google.android.flexbox.AbstractC4647a
    public int getFlexDirection() {
        return this.f17876t;
    }

    @Override // com.google.android.flexbox.AbstractC4647a
    public int getFlexItemCount() {
        return this.f17860D.m23576b();
    }

    @Override // com.google.android.flexbox.AbstractC4647a
    public List<C4649c> getFlexLinesInternal() {
        return this.f17857A;
    }

    @Override // com.google.android.flexbox.AbstractC4647a
    public int getFlexWrap() {
        return this.f17877u;
    }

    @Override // com.google.android.flexbox.AbstractC4647a
    public int getLargestMainSize() {
        if (this.f17857A.size() == 0) {
            return 0;
        }
        int i = Integer.MIN_VALUE;
        int size = this.f17857A.size();
        for (int i2 = 0; i2 < size; i2++) {
            i = Math.max(i, this.f17857A.get(i2).f17916e);
        }
        return i;
    }

    @Override // com.google.android.flexbox.AbstractC4647a
    public int getMaxLine() {
        return this.f17880x;
    }

    @Override // com.google.android.flexbox.AbstractC4647a
    public int getSumOfCrossSize() {
        int size = this.f17857A.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += this.f17857A.get(i2).f17918g;
        }
        return i;
    }

    @Override // com.google.android.flexbox.AbstractC4647a
    /* renamed from: h */
    public View mo10607h(int i) {
        View view = this.f17871Q.get(i);
        return view != null ? view : this.f17859C.m23491o(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: h1 */
    public void mo10689h1(RecyclerView.C0669a0 c0669a0) {
        super.mo10689h1(c0669a0);
        this.f17865K = null;
        this.f17866L = -1;
        this.f17867M = Integer.MIN_VALUE;
        this.f17874T = -1;
        this.f17862H.m10648s();
        this.f17871Q.clear();
    }

    @Override // com.google.android.flexbox.AbstractC4647a
    /* renamed from: i */
    public int mo10606i(View view, int i, int i2) {
        int m23592t0;
        int m23641S;
        if (mo10604k()) {
            m23592t0 = m23611l0(view);
            m23641S = m23599q0(view);
        } else {
            m23592t0 = m23592t0(view);
            m23641S = m23641S(view);
        }
        return m23592t0 + m23641S;
    }

    @Override // com.google.android.flexbox.AbstractC4647a
    /* renamed from: j */
    public int mo10605j(int i, int i2, int i3) {
        return RecyclerView.LayoutManager.m23635V(m23618h0(), m23617i0(), i2, i3, mo5270w());
    }

    @Override // com.google.android.flexbox.AbstractC4647a
    /* renamed from: k */
    public boolean mo10604k() {
        int i = this.f17876t;
        return i == 0 || i == 1;
    }

    @Override // com.google.android.flexbox.AbstractC4647a
    /* renamed from: l */
    public int mo10603l(View view) {
        int m23611l0;
        int m23599q0;
        if (mo10604k()) {
            m23611l0 = m23592t0(view);
            m23599q0 = m23641S(view);
        } else {
            m23611l0 = m23611l0(view);
            m23599q0 = m23599q0(view);
        }
        return m23611l0 + m23599q0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: l1 */
    public void mo10684l1(Parcelable parcelable) {
        if (parcelable instanceof C4645e) {
            this.f17865K = (C4645e) parcelable;
            m23669D1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: m1 */
    public Parcelable mo10682m1() {
        if (this.f17865K != null) {
            return new C4645e(this.f17865K);
        }
        C4645e c4645e = new C4645e();
        if (m23638U() > 0) {
            View m10668y2 = m10668y2();
            c4645e.f17910a = m23605o0(m10668y2);
            c4645e.f17911b = this.f17863I.mo23145g(m10668y2) - this.f17863I.mo23139m();
        } else {
            c4645e.m10616I();
        }
        return c4645e;
    }

    /* renamed from: p2 */
    public int m10678p2() {
        View m10674t2 = m10674t2(0, m23638U(), false);
        if (m10674t2 == null) {
            return -1;
        }
        return m23605o0(m10674t2);
    }

    /* renamed from: s2 */
    public int m10675s2() {
        View m10674t2 = m10674t2(m23638U() - 1, -1, false);
        if (m10674t2 == null) {
            return -1;
        }
        return m23605o0(m10674t2);
    }

    @Override // com.google.android.flexbox.AbstractC4647a
    public void setFlexLines(List<C4649c> list) {
        this.f17857A = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: v */
    public boolean mo5292v() {
        if (this.f17877u == 0) {
            return mo10604k();
        }
        if (mo10604k()) {
            int m23587v0 = m23587v0();
            View view = this.f17873S;
            if (m23587v0 <= (view != null ? view.getWidth() : 0)) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: w */
    public boolean mo5270w() {
        if (this.f17877u == 0) {
            return !mo10604k();
        }
        if (mo10604k()) {
            return true;
        }
        int m23618h0 = m23618h0();
        View view = this.f17873S;
        return m23618h0 > (view != null ? view.getHeight() : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: x */
    public boolean mo10670x(RecyclerView.C0691p c0691p) {
        return c0691p instanceof C4642c;
    }
}
