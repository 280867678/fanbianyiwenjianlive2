package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.p004v4.media.session.MediaSessionCompat;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* loaded from: classes.dex */
public class LinearLayoutManager extends RecyclerView.LayoutManager implements ItemTouchHelper.ViewDropHandler, RecyclerView.SmoothScroller.ScrollVectorProvider {

    /* renamed from: A */
    public int f5183A;

    /* renamed from: B */
    public int f5184B;

    /* renamed from: C */
    public boolean f5185C;

    /* renamed from: D */
    public SavedState f5186D;

    /* renamed from: E */
    public final AnchorInfo f5187E;

    /* renamed from: F */
    public final LayoutChunkResult f5188F;

    /* renamed from: G */
    public int f5189G;

    /* renamed from: H */
    public int[] f5190H;

    /* renamed from: s */
    public int f5191s;

    /* renamed from: t */
    public LayoutState f5192t;

    /* renamed from: u */
    public OrientationHelper f5193u;

    /* renamed from: v */
    public boolean f5194v;

    /* renamed from: w */
    public boolean f5195w;

    /* renamed from: x */
    public boolean f5196x;

    /* renamed from: y */
    public boolean f5197y;

    /* renamed from: z */
    public boolean f5198z;

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static class LayoutChunkResult {

        /* renamed from: a */
        public int f5204a;

        /* renamed from: b */
        public boolean f5205b;

        /* renamed from: c */
        public boolean f5206c;

        /* renamed from: d */
        public boolean f5207d;

        /* renamed from: a */
        public void m37662a() {
            this.f5204a = 0;
            this.f5205b = false;
            this.f5206c = false;
            this.f5207d = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class LayoutState {

        /* renamed from: b */
        public int f5209b;

        /* renamed from: c */
        public int f5210c;

        /* renamed from: d */
        public int f5211d;

        /* renamed from: e */
        public int f5212e;

        /* renamed from: f */
        public int f5213f;

        /* renamed from: g */
        public int f5214g;

        /* renamed from: k */
        public int f5218k;

        /* renamed from: m */
        public boolean f5220m;

        /* renamed from: a */
        public boolean f5208a = true;

        /* renamed from: h */
        public int f5215h = 0;

        /* renamed from: i */
        public int f5216i = 0;

        /* renamed from: j */
        public boolean f5217j = false;

        /* renamed from: l */
        public List<RecyclerView.ViewHolder> f5219l = null;

        /* renamed from: a */
        public boolean m37658a(RecyclerView.State state) {
            int i = this.f5211d;
            return i >= 0 && i < state.m37206a();
        }

        /* renamed from: b */
        public final View m37657b() {
            int size = this.f5219l.size();
            for (int i = 0; i < size; i++) {
                View view = this.f5219l.get(i).itemView;
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                if (!layoutParams.m37287c() && this.f5211d == layoutParams.m37289a()) {
                    m37660a(view);
                    return view;
                }
            }
            return null;
        }

        /* renamed from: a */
        public View m37659a(RecyclerView.Recycler recycler) {
            if (this.f5219l != null) {
                return m37657b();
            }
            View d = recycler.m37246d(this.f5211d);
            this.f5211d += this.f5212e;
            return d;
        }

        /* renamed from: a */
        public void m37661a() {
            m37660a((View) null);
        }

        /* renamed from: a */
        public void m37660a(View view) {
            View b = m37656b(view);
            if (b == null) {
                this.f5211d = -1;
            } else {
                this.f5211d = ((RecyclerView.LayoutParams) b.getLayoutParams()).m37289a();
            }
        }

        /* renamed from: b */
        public View m37656b(View view) {
            int a;
            int size = this.f5219l.size();
            View view2 = null;
            int i = Integer.MAX_VALUE;
            for (int i2 = 0; i2 < size; i2++) {
                View view3 = this.f5219l.get(i2).itemView;
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view3.getLayoutParams();
                if (view3 != view && !layoutParams.m37287c() && (a = (layoutParams.m37289a() - this.f5211d) * this.f5212e) >= 0 && a < i) {
                    if (a == 0) {
                        return view3;
                    }
                    view2 = view3;
                    i = a;
                }
            }
            return view2;
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    /* loaded from: classes.dex */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: androidx.recyclerview.widget.LinearLayoutManager.SavedState.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };

        /* renamed from: a */
        public int f5221a;

        /* renamed from: b */
        public int f5222b;

        /* renamed from: c */
        public boolean f5223c;

        public SavedState() {
        }

        /* renamed from: a */
        public boolean m37655a() {
            return this.f5221a >= 0;
        }

        /* renamed from: b */
        public void m37654b() {
            this.f5221a = -1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f5221a);
            parcel.writeInt(this.f5222b);
            parcel.writeInt(this.f5223c ? 1 : 0);
        }

        public SavedState(Parcel parcel) {
            this.f5221a = parcel.readInt();
            this.f5222b = parcel.readInt();
            this.f5223c = parcel.readInt() != 1 ? false : true;
        }

        public SavedState(SavedState savedState) {
            this.f5221a = savedState.f5221a;
            this.f5222b = savedState.f5222b;
            this.f5223c = savedState.f5223c;
        }
    }

    public LinearLayoutManager(Context context) {
        this(context, 1, false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: B */
    public boolean mo37388B() {
        return (m37313i() == 1073741824 || m37296s() == 1073741824 || !m37295t()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: D */
    public boolean mo37142D() {
        return this.f5186D == null && this.f5194v == this.f5197y;
    }

    /* renamed from: E */
    public LayoutState m37723E() {
        return new LayoutState();
    }

    /* renamed from: F */
    public void m37722F() {
        if (this.f5192t == null) {
            this.f5192t = m37723E();
        }
    }

    /* renamed from: G */
    public int m37721G() {
        View a = m37705a(0, m37324e(), true, false);
        if (a == null) {
            return -1;
        }
        return m37306l(a);
    }

    /* renamed from: H */
    public final View m37720H() {
        return m37681e(0, m37324e());
    }

    /* renamed from: I */
    public int m37719I() {
        View a = m37705a(0, m37324e(), false, true);
        if (a == null) {
            return -1;
        }
        return m37306l(a);
    }

    /* renamed from: J */
    public int m37718J() {
        View a = m37705a(m37324e() - 1, -1, true, false);
        if (a == null) {
            return -1;
        }
        return m37306l(a);
    }

    /* renamed from: K */
    public final View m37717K() {
        return m37681e(m37324e() - 1, -1);
    }

    /* renamed from: L */
    public int m37716L() {
        View a = m37705a(m37324e() - 1, -1, false, true);
        if (a == null) {
            return -1;
        }
        return m37306l(a);
    }

    /* renamed from: M */
    public final View m37715M() {
        return this.f5196x ? m37720H() : m37717K();
    }

    /* renamed from: N */
    public final View m37714N() {
        return this.f5196x ? m37717K() : m37720H();
    }

    /* renamed from: O */
    public final View m37713O() {
        return m37330d(this.f5196x ? 0 : m37324e() - 1);
    }

    /* renamed from: P */
    public final View m37712P() {
        return m37330d(this.f5196x ? m37324e() - 1 : 0);
    }

    /* renamed from: Q */
    public int m37711Q() {
        return this.f5191s;
    }

    /* renamed from: R */
    public boolean m37710R() {
        return m37309k() == 1;
    }

    /* renamed from: S */
    public boolean m37709S() {
        return this.f5198z;
    }

    /* renamed from: T */
    public boolean m37708T() {
        return this.f5193u.mo37604d() == 0 && this.f5193u.mo37611a() == 0;
    }

    /* renamed from: U */
    public final void m37707U() {
        if (this.f5191s == 1 || !m37710R()) {
            this.f5196x = this.f5195w;
        } else {
            this.f5196x = !this.f5195w;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: a */
    public void mo37116a(AccessibilityEvent accessibilityEvent) {
        super.mo37116a(accessibilityEvent);
        if (m37324e() > 0) {
            accessibilityEvent.setFromIndex(m37719I());
            accessibilityEvent.setToIndex(m37716L());
        }
    }

    /* renamed from: a */
    public void mo37696a(RecyclerView.Recycler recycler, RecyclerView.State state, AnchorInfo anchorInfo, int i) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: b */
    public void mo37089b(RecyclerView recyclerView, RecyclerView.Recycler recycler) {
        super.mo37089b(recyclerView, recycler);
        if (this.f5185C) {
            m37342b(recycler);
            recycler.m37273a();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: c */
    public RecyclerView.LayoutParams mo37087c() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: d */
    public int mo37078d(RecyclerView.State state) {
        return m37674h(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: e */
    public void mo31595e(RecyclerView.Recycler recycler, RecyclerView.State state) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        View c;
        int i7;
        int i8;
        int i9 = -1;
        if (!(this.f5186D == null && this.f5183A == -1) && state.m37206a() == 0) {
            m37342b(recycler);
            return;
        }
        SavedState savedState = this.f5186D;
        if (savedState != null && savedState.m37655a()) {
            this.f5183A = this.f5186D.f5221a;
        }
        m37722F();
        this.f5192t.f5208a = false;
        m37707U();
        View g = m37318g();
        if (!this.f5187E.f5203e || this.f5183A != -1 || this.f5186D != null) {
            this.f5187E.m37664b();
            AnchorInfo anchorInfo = this.f5187E;
            anchorInfo.f5202d = this.f5196x ^ this.f5197y;
            m37686b(recycler, state, anchorInfo);
            this.f5187E.f5203e = true;
        } else if (g != null && (this.f5193u.mo37603d(g) >= this.f5193u.mo37608b() || this.f5193u.mo37609a(g) <= this.f5193u.mo37600f())) {
            this.f5187E.m37663b(g, m37306l(g));
        }
        LayoutState layoutState = this.f5192t;
        layoutState.f5213f = layoutState.f5218k >= 0 ? 1 : -1;
        int[] iArr = this.f5190H;
        iArr[0] = 0;
        iArr[1] = 0;
        mo20990a(state, iArr);
        int max = Math.max(0, this.f5190H[0]) + this.f5193u.mo37600f();
        int max2 = Math.max(0, this.f5190H[1]) + this.f5193u.mo37606c();
        if (!(!state.m37201d() || (i6 = this.f5183A) == -1 || this.f5184B == Integer.MIN_VALUE || (c = mo37339c(i6)) == null)) {
            if (this.f5196x) {
                i7 = this.f5193u.mo37608b() - this.f5193u.mo37609a(c);
                i8 = this.f5184B;
            } else {
                i8 = this.f5193u.mo37603d(c) - this.f5193u.mo37600f();
                i7 = this.f5184B;
            }
            int i10 = i7 - i8;
            if (i10 > 0) {
                max += i10;
            } else {
                max2 -= i10;
            }
        }
        if (!this.f5187E.f5202d ? !this.f5196x : this.f5196x) {
            i9 = 1;
        }
        mo37696a(recycler, state, this.f5187E, i9);
        m37363a(recycler);
        this.f5192t.f5220m = m37708T();
        this.f5192t.f5217j = state.m37201d();
        this.f5192t.f5216i = 0;
        AnchorInfo anchorInfo2 = this.f5187E;
        if (anchorInfo2.f5202d) {
            m37689b(anchorInfo2);
            LayoutState layoutState2 = this.f5192t;
            layoutState2.f5215h = max;
            m37699a(recycler, layoutState2, state, false);
            LayoutState layoutState3 = this.f5192t;
            i2 = layoutState3.f5209b;
            int i11 = layoutState3.f5211d;
            int i12 = layoutState3.f5210c;
            if (i12 > 0) {
                max2 += i12;
            }
            m37702a(this.f5187E);
            LayoutState layoutState4 = this.f5192t;
            layoutState4.f5215h = max2;
            layoutState4.f5211d += layoutState4.f5212e;
            m37699a(recycler, layoutState4, state, false);
            LayoutState layoutState5 = this.f5192t;
            i = layoutState5.f5209b;
            int i13 = layoutState5.f5210c;
            if (i13 > 0) {
                m37676h(i11, i2);
                LayoutState layoutState6 = this.f5192t;
                layoutState6.f5215h = i13;
                m37699a(recycler, layoutState6, state, false);
                i2 = this.f5192t.f5209b;
            }
        } else {
            m37702a(anchorInfo2);
            LayoutState layoutState7 = this.f5192t;
            layoutState7.f5215h = max2;
            m37699a(recycler, layoutState7, state, false);
            LayoutState layoutState8 = this.f5192t;
            i = layoutState8.f5209b;
            int i14 = layoutState8.f5211d;
            int i15 = layoutState8.f5210c;
            if (i15 > 0) {
                max += i15;
            }
            m37689b(this.f5187E);
            LayoutState layoutState9 = this.f5192t;
            layoutState9.f5215h = max;
            layoutState9.f5211d += layoutState9.f5212e;
            m37699a(recycler, layoutState9, state, false);
            LayoutState layoutState10 = this.f5192t;
            i2 = layoutState10.f5209b;
            int i16 = layoutState10.f5210c;
            if (i16 > 0) {
                m37678g(i14, i);
                LayoutState layoutState11 = this.f5192t;
                layoutState11.f5215h = i16;
                m37699a(recycler, layoutState11, state, false);
                i = this.f5192t.f5209b;
            }
        }
        if (m37324e() > 0) {
            if (this.f5196x ^ this.f5197y) {
                int a = m37704a(i, recycler, state, true);
                i4 = i2 + a;
                i3 = i + a;
                i5 = m37690b(i4, recycler, state, false);
            } else {
                int b = m37690b(i2, recycler, state, true);
                i4 = i2 + b;
                i3 = i + b;
                i5 = m37704a(i3, recycler, state, false);
            }
            i2 = i4 + i5;
            i = i3 + i5;
        }
        m37687b(recycler, state, i2, i);
        if (!state.m37201d()) {
            this.f5193u.m37612i();
        } else {
            this.f5187E.m37664b();
        }
        this.f5194v = this.f5197y;
    }

    /* renamed from: f */
    public void m37680f(int i, int i2) {
        this.f5183A = i;
        this.f5184B = i2;
        SavedState savedState = this.f5186D;
        if (savedState != null) {
            savedState.m37654b();
        }
        m37291z();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: g */
    public void mo37070g(RecyclerView.State state) {
        super.mo37070g(state);
        this.f5186D = null;
        this.f5183A = -1;
        this.f5184B = Integer.MIN_VALUE;
        this.f5187E.m37664b();
    }

    /* renamed from: h */
    public final void m37676h(int i, int i2) {
        this.f5192t.f5210c = i2 - this.f5193u.mo37600f();
        LayoutState layoutState = this.f5192t;
        layoutState.f5211d = i;
        layoutState.f5212e = this.f5196x ? 1 : -1;
        LayoutState layoutState2 = this.f5192t;
        layoutState2.f5213f = -1;
        layoutState2.f5209b = i2;
        layoutState2.f5214g = Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: i */
    public void mo37068i(int i) {
        this.f5183A = i;
        this.f5184B = Integer.MIN_VALUE;
        SavedState savedState = this.f5186D;
        if (savedState != null) {
            savedState.m37654b();
        }
        m37291z();
    }

    /* renamed from: j */
    public final int m37670j(RecyclerView.State state) {
        if (m37324e() == 0) {
            return 0;
        }
        m37722F();
        return ScrollbarHelper.m37181b(state, this.f5193u, m37684b(!this.f5198z, true), m37691a(!this.f5198z, true), this, this.f5198z);
    }

    /* renamed from: k */
    public void m37669k(int i) {
        if (i == 0 || i == 1) {
            mo37100a((String) null);
            if (i != this.f5191s || this.f5193u == null) {
                this.f5193u = OrientationHelper.m37615a(this, i);
                this.f5187E.f5199a = this.f5193u;
                this.f5191s = i;
                m37291z();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("invalid orientation:" + i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: v */
    public boolean mo37051v() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: y */
    public Parcelable mo37047y() {
        SavedState savedState = this.f5186D;
        if (savedState != null) {
            return new SavedState(savedState);
        }
        SavedState savedState2 = new SavedState();
        if (m37324e() > 0) {
            m37722F();
            boolean z = this.f5194v ^ this.f5196x;
            savedState2.f5223c = z;
            if (z) {
                View O = m37713O();
                savedState2.f5222b = this.f5193u.mo37608b() - this.f5193u.mo37609a(O);
                savedState2.f5221a = m37306l(O);
            } else {
                View P = m37712P();
                savedState2.f5221a = m37306l(P);
                savedState2.f5222b = this.f5193u.mo37603d(P) - this.f5193u.mo37600f();
            }
        } else {
            savedState2.m37654b();
        }
        return savedState2;
    }

    public LinearLayoutManager(Context context, int i, boolean z) {
        this.f5191s = 1;
        this.f5195w = false;
        this.f5196x = false;
        this.f5197y = false;
        this.f5198z = true;
        this.f5183A = -1;
        this.f5184B = Integer.MIN_VALUE;
        this.f5186D = null;
        this.f5187E = new AnchorInfo();
        this.f5188F = new LayoutChunkResult();
        this.f5189G = 2;
        this.f5190H = new int[2];
        m37669k(i);
        m37692a(z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: c */
    public View mo37339c(int i) {
        int e = m37324e();
        if (e == 0) {
            return null;
        }
        int l = i - m37306l(m37330d(0));
        if (l >= 0 && l < e) {
            View d = m37330d(l);
            if (m37306l(d) == i) {
                return d;
            }
        }
        return super.mo37339c(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class AnchorInfo {

        /* renamed from: a */
        public OrientationHelper f5199a;

        /* renamed from: b */
        public int f5200b;

        /* renamed from: c */
        public int f5201c;

        /* renamed from: d */
        public boolean f5202d;

        /* renamed from: e */
        public boolean f5203e;

        public AnchorInfo() {
            m37664b();
        }

        /* renamed from: a */
        public void m37667a() {
            int i;
            if (this.f5202d) {
                i = this.f5199a.mo37608b();
            } else {
                i = this.f5199a.mo37600f();
            }
            this.f5201c = i;
        }

        /* renamed from: b */
        public void m37664b() {
            this.f5200b = -1;
            this.f5201c = Integer.MIN_VALUE;
            this.f5202d = false;
            this.f5203e = false;
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.f5200b + ", mCoordinate=" + this.f5201c + ", mLayoutFromEnd=" + this.f5202d + ", mValid=" + this.f5203e + '}';
        }

        /* renamed from: a */
        public boolean m37665a(View view, RecyclerView.State state) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            return !layoutParams.m37287c() && layoutParams.m37289a() >= 0 && layoutParams.m37289a() < state.m37206a();
        }

        /* renamed from: b */
        public void m37663b(View view, int i) {
            int h = this.f5199a.m37613h();
            if (h >= 0) {
                m37666a(view, i);
                return;
            }
            this.f5200b = i;
            if (this.f5202d) {
                int b = (this.f5199a.mo37608b() - h) - this.f5199a.mo37609a(view);
                this.f5201c = this.f5199a.mo37608b() - b;
                if (b > 0) {
                    int b2 = this.f5201c - this.f5199a.mo37607b(view);
                    int f = this.f5199a.mo37600f();
                    int min = b2 - (f + Math.min(this.f5199a.mo37603d(view) - f, 0));
                    if (min < 0) {
                        this.f5201c += Math.min(b, -min);
                        return;
                    }
                    return;
                }
                return;
            }
            int d = this.f5199a.mo37603d(view);
            int f2 = d - this.f5199a.mo37600f();
            this.f5201c = d;
            if (f2 > 0) {
                int b3 = (this.f5199a.mo37608b() - Math.min(0, (this.f5199a.mo37608b() - h) - this.f5199a.mo37609a(view))) - (d + this.f5199a.mo37607b(view));
                if (b3 < 0) {
                    this.f5201c -= Math.min(f2, -b3);
                }
            }
        }

        /* renamed from: a */
        public void m37666a(View view, int i) {
            if (this.f5202d) {
                this.f5201c = this.f5199a.mo37609a(view) + this.f5199a.m37613h();
            } else {
                this.f5201c = this.f5199a.mo37603d(view);
            }
            this.f5200b = i;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: a */
    public void mo37122a(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.f5186D = (SavedState) parcelable;
            m37291z();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: b */
    public boolean mo37097b() {
        return this.f5191s == 1;
    }

    /* renamed from: b */
    public void mo37685b(boolean z) {
        mo37100a((String) null);
        if (this.f5197y != z) {
            this.f5197y = z;
            m37291z();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: f */
    public int mo37072f(RecyclerView.State state) {
        return m37670j(state);
    }

    /* renamed from: g */
    public final void m37678g(int i, int i2) {
        this.f5192t.f5210c = this.f5193u.mo37608b() - i2;
        this.f5192t.f5212e = this.f5196x ? -1 : 1;
        LayoutState layoutState = this.f5192t;
        layoutState.f5211d = i;
        layoutState.f5213f = 1;
        layoutState.f5209b = i2;
        layoutState.f5214g = Integer.MIN_VALUE;
    }

    /* renamed from: i */
    public final int m37672i(RecyclerView.State state) {
        if (m37324e() == 0) {
            return 0;
        }
        m37722F();
        return ScrollbarHelper.m37182a(state, this.f5193u, m37684b(!this.f5198z, true), m37691a(!this.f5198z, true), this, this.f5198z, this.f5196x);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: c */
    public int mo37083c(RecyclerView.State state) {
        return m37670j(state);
    }

    /* renamed from: f */
    public final View m37679f(RecyclerView.Recycler recycler, RecyclerView.State state) {
        return mo37698a(recycler, state, 0, m37324e(), state.m37206a());
    }

    /* renamed from: h */
    public final int m37674h(RecyclerView.State state) {
        if (m37324e() == 0) {
            return 0;
        }
        m37722F();
        return ScrollbarHelper.m37183a(state, this.f5193u, m37684b(!this.f5198z, true), m37691a(!this.f5198z, true), this, this.f5198z);
    }

    /* renamed from: j */
    public int m37671j(int i) {
        return i != 1 ? i != 2 ? i != 17 ? i != 33 ? i != 66 ? (i == 130 && this.f5191s == 1) ? 1 : Integer.MIN_VALUE : this.f5191s == 0 ? 1 : Integer.MIN_VALUE : this.f5191s == 1 ? -1 : Integer.MIN_VALUE : this.f5191s == 0 ? -1 : Integer.MIN_VALUE : (this.f5191s != 1 && m37710R()) ? -1 : 1 : (this.f5191s != 1 && m37710R()) ? 1 : -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: a */
    public boolean mo37128a() {
        return this.f5191s == 0;
    }

    /* renamed from: c */
    public int m37683c(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (m37324e() == 0 || i == 0) {
            return 0;
        }
        m37722F();
        this.f5192t.f5208a = true;
        int i2 = i > 0 ? 1 : -1;
        int abs = Math.abs(i);
        m37706a(i2, abs, true, state);
        LayoutState layoutState = this.f5192t;
        int a = layoutState.f5214g + m37699a(recycler, layoutState, state, false);
        if (a < 0) {
            return 0;
        }
        if (abs > a) {
            i = i2 * a;
        }
        this.f5193u.mo37610a(-i);
        this.f5192t.f5218k = i;
        return i;
    }

    @Deprecated
    /* renamed from: k */
    public int m37668k(RecyclerView.State state) {
        if (state.m37202c()) {
            return this.f5193u.mo37598g();
        }
        return 0;
    }

    /* renamed from: a */
    public void m37692a(boolean z) {
        mo37100a((String) null);
        if (z != this.f5195w) {
            this.f5195w = z;
            m37291z();
        }
    }

    /* renamed from: b */
    public final void m37687b(RecyclerView.Recycler recycler, RecyclerView.State state, int i, int i2) {
        if (state.m37200e() && m37324e() != 0 && !state.m37201d() && mo37142D()) {
            List<RecyclerView.ViewHolder> f = recycler.m37241f();
            int size = f.size();
            int l = m37306l(m37330d(0));
            int i3 = 0;
            int i4 = 0;
            for (int i5 = 0; i5 < size; i5++) {
                RecyclerView.ViewHolder viewHolder = f.get(i5);
                if (!viewHolder.isRemoved()) {
                    char c = 1;
                    if ((viewHolder.getLayoutPosition() < l) != this.f5196x) {
                        c = 65535;
                    }
                    if (c == 65535) {
                        i3 += this.f5193u.mo37607b(viewHolder.itemView);
                    } else {
                        i4 += this.f5193u.mo37607b(viewHolder.itemView);
                    }
                }
            }
            this.f5192t.f5219l = f;
            if (i3 > 0) {
                m37676h(m37306l(m37712P()), i);
                LayoutState layoutState = this.f5192t;
                layoutState.f5215h = i3;
                layoutState.f5210c = 0;
                layoutState.m37661a();
                m37699a(recycler, this.f5192t, state, false);
            }
            if (i4 > 0) {
                m37678g(m37306l(m37713O()), i2);
                LayoutState layoutState2 = this.f5192t;
                layoutState2.f5215h = i4;
                layoutState2.f5210c = 0;
                layoutState2.m37661a();
                m37699a(recycler, this.f5192t, state, false);
            }
            this.f5192t.f5219l = null;
        }
    }

    /* renamed from: g */
    public final View m37677g(RecyclerView.Recycler recycler, RecyclerView.State state) {
        return mo37698a(recycler, state, m37324e() - 1, -1, state.m37206a());
    }

    /* renamed from: i */
    public final View m37673i(RecyclerView.Recycler recycler, RecyclerView.State state) {
        return this.f5196x ? m37677g(recycler, state) : m37679f(recycler, state);
    }

    /* renamed from: a */
    public void mo20990a(@NonNull RecyclerView.State state, @NonNull int[] iArr) {
        int i;
        int k = m37668k(state);
        if (this.f5192t.f5213f == -1) {
            i = 0;
        } else {
            i = k;
            k = 0;
        }
        iArr[0] = k;
        iArr[1] = i;
    }

    /* renamed from: h */
    public final View m37675h(RecyclerView.Recycler recycler, RecyclerView.State state) {
        return this.f5196x ? m37679f(recycler, state) : m37677g(recycler, state);
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.f5191s = 1;
        this.f5195w = false;
        this.f5196x = false;
        this.f5197y = false;
        this.f5198z = true;
        this.f5183A = -1;
        this.f5184B = Integer.MIN_VALUE;
        this.f5186D = null;
        this.f5187E = new AnchorInfo();
        this.f5188F = new LayoutChunkResult();
        this.f5189G = 2;
        this.f5190H = new int[2];
        RecyclerView.LayoutManager.Properties a = RecyclerView.LayoutManager.m37379a(context, attributeSet, i, i2);
        m37669k(a.f5373a);
        m37692a(a.f5375c);
        mo37685b(a.f5376d);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: a */
    public void mo20905a(RecyclerView recyclerView, RecyclerView.State state, int i) {
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(recyclerView.getContext());
        linearSmoothScroller.m37217c(i);
        m37341b(linearSmoothScroller);
    }

    /* renamed from: c */
    public final void m37682c(RecyclerView.Recycler recycler, int i, int i2) {
        if (i >= 0) {
            int i3 = i - i2;
            int e = m37324e();
            if (this.f5196x) {
                int i4 = e - 1;
                for (int i5 = i4; i5 >= 0; i5--) {
                    View d = m37330d(i5);
                    if (this.f5193u.mo37609a(d) > i3 || this.f5193u.mo37601e(d) > i3) {
                        m37701a(recycler, i4, i5);
                        return;
                    }
                }
                return;
            }
            for (int i6 = 0; i6 < e; i6++) {
                View d2 = m37330d(i6);
                if (this.f5193u.mo37609a(d2) > i3 || this.f5193u.mo37601e(d2) > i3) {
                    m37701a(recycler, 0, i6);
                    return;
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller.ScrollVectorProvider
    /* renamed from: a */
    public PointF mo37127a(int i) {
        if (m37324e() == 0) {
            return null;
        }
        boolean z = false;
        int i2 = 1;
        if (i < m37306l(m37330d(0))) {
            z = true;
        }
        if (z != this.f5196x) {
            i2 = -1;
        }
        if (this.f5191s == 0) {
            return new PointF(i2, 0.0f);
        }
        return new PointF(0.0f, i2);
    }

    /* renamed from: a */
    public final boolean m37697a(RecyclerView.Recycler recycler, RecyclerView.State state, AnchorInfo anchorInfo) {
        View view;
        int i;
        boolean z = false;
        if (m37324e() == 0) {
            return false;
        }
        View g = m37318g();
        if (g != null && anchorInfo.m37665a(g, state)) {
            anchorInfo.m37663b(g, m37306l(g));
            return true;
        } else if (this.f5194v != this.f5197y) {
            return false;
        } else {
            if (anchorInfo.f5202d) {
                view = m37675h(recycler, state);
            } else {
                view = m37673i(recycler, state);
            }
            if (view == null) {
                return false;
            }
            anchorInfo.m37666a(view, m37306l(view));
            if (!state.m37201d() && mo37142D()) {
                if (this.f5193u.mo37603d(view) >= this.f5193u.mo37608b() || this.f5193u.mo37609a(view) < this.f5193u.mo37600f()) {
                    z = true;
                }
                if (z) {
                    if (anchorInfo.f5202d) {
                        i = this.f5193u.mo37608b();
                    } else {
                        i = this.f5193u.mo37600f();
                    }
                    anchorInfo.f5201c = i;
                }
            }
            return true;
        }
    }

    /* renamed from: b */
    public final void m37686b(RecyclerView.Recycler recycler, RecyclerView.State state, AnchorInfo anchorInfo) {
        if (!m37694a(state, anchorInfo) && !m37697a(recycler, state, anchorInfo)) {
            anchorInfo.m37667a();
            anchorInfo.f5200b = this.f5197y ? state.m37206a() - 1 : 0;
        }
    }

    /* renamed from: b */
    public final int m37690b(int i, RecyclerView.Recycler recycler, RecyclerView.State state, boolean z) {
        int f;
        int f2 = i - this.f5193u.mo37600f();
        if (f2 <= 0) {
            return 0;
        }
        int i2 = -m37683c(f2, recycler, state);
        int i3 = i + i2;
        if (!z || (f = i3 - this.f5193u.mo37600f()) <= 0) {
            return i2;
        }
        this.f5193u.mo37610a(-f);
        return i2 - f;
    }

    /* renamed from: b */
    public final void m37689b(AnchorInfo anchorInfo) {
        m37676h(anchorInfo.f5200b, anchorInfo.f5201c);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: b */
    public int mo31596b(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (this.f5191s == 0) {
            return 0;
        }
        return m37683c(i, recycler, state);
    }

    /* renamed from: a */
    public final boolean m37694a(RecyclerView.State state, AnchorInfo anchorInfo) {
        int i;
        int i2;
        boolean z = false;
        if (!state.m37201d() && (i = this.f5183A) != -1) {
            if (i < 0 || i >= state.m37206a()) {
                this.f5183A = -1;
                this.f5184B = Integer.MIN_VALUE;
            } else {
                anchorInfo.f5200b = this.f5183A;
                SavedState savedState = this.f5186D;
                if (savedState != null && savedState.m37655a()) {
                    anchorInfo.f5202d = this.f5186D.f5223c;
                    if (anchorInfo.f5202d) {
                        anchorInfo.f5201c = this.f5193u.mo37608b() - this.f5186D.f5222b;
                    } else {
                        anchorInfo.f5201c = this.f5193u.mo37600f() + this.f5186D.f5222b;
                    }
                    return true;
                } else if (this.f5184B == Integer.MIN_VALUE) {
                    View c = mo37339c(this.f5183A);
                    if (c == null) {
                        if (m37324e() > 0) {
                            if ((this.f5183A < m37306l(m37330d(0))) == this.f5196x) {
                                z = true;
                            }
                            anchorInfo.f5202d = z;
                        }
                        anchorInfo.m37667a();
                    } else if (this.f5193u.mo37607b(c) > this.f5193u.mo37598g()) {
                        anchorInfo.m37667a();
                        return true;
                    } else if (this.f5193u.mo37603d(c) - this.f5193u.mo37600f() < 0) {
                        anchorInfo.f5201c = this.f5193u.mo37600f();
                        anchorInfo.f5202d = false;
                        return true;
                    } else if (this.f5193u.mo37608b() - this.f5193u.mo37609a(c) < 0) {
                        anchorInfo.f5201c = this.f5193u.mo37608b();
                        anchorInfo.f5202d = true;
                        return true;
                    } else {
                        if (anchorInfo.f5202d) {
                            i2 = this.f5193u.mo37609a(c) + this.f5193u.m37613h();
                        } else {
                            i2 = this.f5193u.mo37603d(c);
                        }
                        anchorInfo.f5201c = i2;
                    }
                    return true;
                } else {
                    boolean z2 = this.f5196x;
                    anchorInfo.f5202d = z2;
                    if (z2) {
                        anchorInfo.f5201c = this.f5193u.mo37608b() - this.f5184B;
                    } else {
                        anchorInfo.f5201c = this.f5193u.mo37600f() + this.f5184B;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: b */
    public int mo37092b(RecyclerView.State state) {
        return m37672i(state);
    }

    /* renamed from: b */
    public final void m37688b(RecyclerView.Recycler recycler, int i, int i2) {
        int e = m37324e();
        if (i >= 0) {
            int a = (this.f5193u.mo37611a() - i) + i2;
            if (this.f5196x) {
                for (int i3 = 0; i3 < e; i3++) {
                    View d = m37330d(i3);
                    if (this.f5193u.mo37603d(d) < a || this.f5193u.mo37599f(d) < a) {
                        m37701a(recycler, 0, i3);
                        return;
                    }
                }
                return;
            }
            int i4 = e - 1;
            for (int i5 = i4; i5 >= 0; i5--) {
                View d2 = m37330d(i5);
                if (this.f5193u.mo37603d(d2) < a || this.f5193u.mo37599f(d2) < a) {
                    m37701a(recycler, i4, i5);
                    return;
                }
            }
        }
    }

    /* renamed from: b */
    public View m37684b(boolean z, boolean z2) {
        if (this.f5196x) {
            return m37705a(m37324e() - 1, -1, z, z2);
        }
        return m37705a(0, m37324e(), z, z2);
    }

    /* renamed from: a */
    public final int m37704a(int i, RecyclerView.Recycler recycler, RecyclerView.State state, boolean z) {
        int b;
        int b2 = this.f5193u.mo37608b() - i;
        if (b2 <= 0) {
            return 0;
        }
        int i2 = -m37683c(-b2, recycler, state);
        int i3 = i + i2;
        if (!z || (b = this.f5193u.mo37608b() - i3) <= 0) {
            return i2;
        }
        this.f5193u.mo37610a(b);
        return b + i2;
    }

    /* renamed from: a */
    public final void m37702a(AnchorInfo anchorInfo) {
        m37678g(anchorInfo.f5200b, anchorInfo.f5201c);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: a */
    public int mo31597a(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (this.f5191s == 1) {
            return 0;
        }
        return m37683c(i, recycler, state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: a */
    public int mo37107a(RecyclerView.State state) {
        return m37674h(state);
    }

    /* renamed from: a */
    public final void m37706a(int i, int i2, boolean z, RecyclerView.State state) {
        int i3;
        this.f5192t.f5220m = m37708T();
        this.f5192t.f5213f = i;
        int[] iArr = this.f5190H;
        boolean z2 = false;
        iArr[0] = 0;
        iArr[1] = 0;
        mo20990a(state, iArr);
        int max = Math.max(0, this.f5190H[0]);
        int max2 = Math.max(0, this.f5190H[1]);
        if (i == 1) {
            z2 = true;
        }
        this.f5192t.f5215h = z2 ? max2 : max;
        LayoutState layoutState = this.f5192t;
        if (!z2) {
            max = max2;
        }
        layoutState.f5216i = max;
        int i4 = -1;
        if (z2) {
            this.f5192t.f5215h += this.f5193u.mo37606c();
            View O = m37713O();
            LayoutState layoutState2 = this.f5192t;
            if (!this.f5196x) {
                i4 = 1;
            }
            layoutState2.f5212e = i4;
            LayoutState layoutState3 = this.f5192t;
            int l = m37306l(O);
            LayoutState layoutState4 = this.f5192t;
            layoutState3.f5211d = l + layoutState4.f5212e;
            layoutState4.f5209b = this.f5193u.mo37609a(O);
            i3 = this.f5193u.mo37609a(O) - this.f5193u.mo37608b();
        } else {
            View P = m37712P();
            this.f5192t.f5215h += this.f5193u.mo37600f();
            LayoutState layoutState5 = this.f5192t;
            if (this.f5196x) {
                i4 = 1;
            }
            layoutState5.f5212e = i4;
            LayoutState layoutState6 = this.f5192t;
            int l2 = m37306l(P);
            LayoutState layoutState7 = this.f5192t;
            layoutState6.f5211d = l2 + layoutState7.f5212e;
            layoutState7.f5209b = this.f5193u.mo37603d(P);
            i3 = (-this.f5193u.mo37603d(P)) + this.f5193u.mo37600f();
        }
        LayoutState layoutState8 = this.f5192t;
        layoutState8.f5210c = i2;
        if (z) {
            layoutState8.f5210c -= i3;
        }
        this.f5192t.f5214g = i3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: e */
    public int mo37074e(RecyclerView.State state) {
        return m37672i(state);
    }

    /* renamed from: e */
    public View m37681e(int i, int i2) {
        int i3;
        int i4;
        m37722F();
        if ((i2 > i ? (char) 1 : i2 < i ? (char) 65535 : (char) 0) == 0) {
            return m37330d(i);
        }
        if (this.f5193u.mo37603d(m37330d(i)) < this.f5193u.mo37600f()) {
            i4 = 16644;
            i3 = 16388;
        } else {
            i4 = 4161;
            i3 = 4097;
        }
        if (this.f5191s == 0) {
            return this.f5359e.m36985a(i, i2, i4, i3);
        }
        return this.f5360f.m36985a(i, i2, i4, i3);
    }

    /* renamed from: a */
    public void mo37693a(RecyclerView.State state, LayoutState layoutState, RecyclerView.LayoutManager.LayoutPrefetchRegistry layoutPrefetchRegistry) {
        int i = layoutState.f5211d;
        if (i >= 0 && i < state.m37206a()) {
            layoutPrefetchRegistry.mo37290a(i, Math.max(0, layoutState.f5214g));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: a */
    public void mo37381a(int i, RecyclerView.LayoutManager.LayoutPrefetchRegistry layoutPrefetchRegistry) {
        boolean z;
        int i2;
        SavedState savedState = this.f5186D;
        int i3 = -1;
        if (savedState == null || !savedState.m37655a()) {
            m37707U();
            z = this.f5196x;
            i2 = this.f5183A;
            if (i2 == -1) {
                i2 = z ? i - 1 : 0;
            }
        } else {
            SavedState savedState2 = this.f5186D;
            z = savedState2.f5223c;
            i2 = savedState2.f5221a;
        }
        if (!z) {
            i3 = 1;
        }
        int i4 = i2;
        for (int i5 = 0; i5 < this.f5189G && i4 >= 0 && i4 < i; i5++) {
            layoutPrefetchRegistry.mo37290a(i4, 0);
            i4 += i3;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: a */
    public void mo37126a(int i, int i2, RecyclerView.State state, RecyclerView.LayoutManager.LayoutPrefetchRegistry layoutPrefetchRegistry) {
        if (this.f5191s != 0) {
            i = i2;
        }
        if (m37324e() != 0 && i != 0) {
            m37722F();
            m37706a(i > 0 ? 1 : -1, Math.abs(i), true, state);
            mo37693a(state, this.f5192t, layoutPrefetchRegistry);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: a */
    public void mo37100a(String str) {
        if (this.f5186D == null) {
            super.mo37100a(str);
        }
    }

    /* renamed from: a */
    public final void m37701a(RecyclerView.Recycler recycler, int i, int i2) {
        if (i != i2) {
            if (i2 > i) {
                for (int i3 = i2 - 1; i3 >= i; i3--) {
                    m37380a(i3, recycler);
                }
                return;
            }
            while (i > i2) {
                m37380a(i, recycler);
                i--;
            }
        }
    }

    /* renamed from: a */
    public final void m37700a(RecyclerView.Recycler recycler, LayoutState layoutState) {
        if (layoutState.f5208a && !layoutState.f5220m) {
            int i = layoutState.f5214g;
            int i2 = layoutState.f5216i;
            if (layoutState.f5213f == -1) {
                m37688b(recycler, i, i2);
            } else {
                m37682c(recycler, i, i2);
            }
        }
    }

    /* renamed from: a */
    public int m37699a(RecyclerView.Recycler recycler, LayoutState layoutState, RecyclerView.State state, boolean z) {
        int i = layoutState.f5210c;
        int i2 = layoutState.f5214g;
        if (i2 != Integer.MIN_VALUE) {
            if (i < 0) {
                layoutState.f5214g = i2 + i;
            }
            m37700a(recycler, layoutState);
        }
        int i3 = layoutState.f5210c + layoutState.f5215h;
        LayoutChunkResult layoutChunkResult = this.f5188F;
        while (true) {
            if ((!layoutState.f5220m && i3 <= 0) || !layoutState.m37658a(state)) {
                break;
            }
            layoutChunkResult.m37662a();
            mo37695a(recycler, state, layoutState, layoutChunkResult);
            if (!layoutChunkResult.f5205b) {
                layoutState.f5209b += layoutChunkResult.f5204a * layoutState.f5213f;
                if (!layoutChunkResult.f5206c || layoutState.f5219l != null || !state.m37201d()) {
                    int i4 = layoutState.f5210c;
                    int i5 = layoutChunkResult.f5204a;
                    layoutState.f5210c = i4 - i5;
                    i3 -= i5;
                }
                int i6 = layoutState.f5214g;
                if (i6 != Integer.MIN_VALUE) {
                    layoutState.f5214g = i6 + layoutChunkResult.f5204a;
                    int i7 = layoutState.f5210c;
                    if (i7 < 0) {
                        layoutState.f5214g += i7;
                    }
                    m37700a(recycler, layoutState);
                }
                if (z && layoutChunkResult.f5207d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i - layoutState.f5210c;
    }

    /* renamed from: a */
    public void mo37695a(RecyclerView.Recycler recycler, RecyclerView.State state, LayoutState layoutState, LayoutChunkResult layoutChunkResult) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        View a = layoutState.m37659a(recycler);
        if (a == null) {
            layoutChunkResult.f5205b = true;
            return;
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) a.getLayoutParams();
        if (layoutState.f5219l == null) {
            if (this.f5196x == (layoutState.f5213f == -1)) {
                m37346b(a);
            } else {
                m37345b(a, 0);
            }
        } else {
            if (this.f5196x == (layoutState.f5213f == -1)) {
                m37378a(a);
            } else {
                m37377a(a, 0);
            }
        }
        m37376a(a, 0, 0);
        layoutChunkResult.f5204a = this.f5193u.mo37607b(a);
        if (this.f5191s == 1) {
            if (m37710R()) {
                i5 = m37297r() - m37299p();
                i4 = i5 - this.f5193u.mo37605c(a);
            } else {
                i4 = m37301o();
                i5 = this.f5193u.mo37605c(a) + i4;
            }
            if (layoutState.f5213f == -1) {
                int i6 = layoutState.f5209b;
                i3 = i6 - layoutChunkResult.f5204a;
                i = i6;
                i2 = i5;
            } else {
                int i7 = layoutState.f5209b;
                i = layoutChunkResult.f5204a + i7;
                i3 = i7;
                i2 = i5;
            }
        } else {
            int q = m37298q();
            int c = this.f5193u.mo37605c(a) + q;
            if (layoutState.f5213f == -1) {
                int i8 = layoutState.f5209b;
                i4 = i8 - layoutChunkResult.f5204a;
                i2 = i8;
                i3 = q;
                i = c;
            } else {
                int i9 = layoutState.f5209b;
                i2 = layoutChunkResult.f5204a + i9;
                i3 = q;
                i = c;
                i4 = i9;
            }
        }
        m37375a(a, i4, i3, i2, i);
        if (layoutParams.m37287c() || layoutParams.m37288b()) {
            layoutChunkResult.f5206c = true;
        }
        layoutChunkResult.f5207d = a.hasFocusable();
    }

    /* renamed from: a */
    public View m37691a(boolean z, boolean z2) {
        if (this.f5196x) {
            return m37705a(0, m37324e(), z, z2);
        }
        return m37705a(m37324e() - 1, -1, z, z2);
    }

    /* renamed from: a */
    public View mo37698a(RecyclerView.Recycler recycler, RecyclerView.State state, int i, int i2, int i3) {
        m37722F();
        int f = this.f5193u.mo37600f();
        int b = this.f5193u.mo37608b();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View d = m37330d(i);
            int l = m37306l(d);
            if (l >= 0 && l < i3) {
                if (((RecyclerView.LayoutParams) d.getLayoutParams()).m37287c()) {
                    if (view2 == null) {
                        view2 = d;
                    }
                } else if (this.f5193u.mo37603d(d) < b && this.f5193u.mo37609a(d) >= f) {
                    return d;
                } else {
                    if (view == null) {
                        view = d;
                    }
                }
            }
            i += i4;
        }
        return view != null ? view : view2;
    }

    /* renamed from: a */
    public View m37705a(int i, int i2, boolean z, boolean z2) {
        m37722F();
        int i3 = MediaSessionCompat.MAX_BITMAP_SIZE_IN_DP;
        int i4 = z ? 24579 : MediaSessionCompat.MAX_BITMAP_SIZE_IN_DP;
        if (!z2) {
            i3 = 0;
        }
        if (this.f5191s == 0) {
            return this.f5359e.m36985a(i, i2, i4, i3);
        }
        return this.f5360f.m36985a(i, i2, i4, i3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: a */
    public View mo37120a(View view, int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        int j;
        View view2;
        View view3;
        m37707U();
        if (m37324e() == 0 || (j = m37671j(i)) == Integer.MIN_VALUE) {
            return null;
        }
        m37722F();
        m37706a(j, (int) (this.f5193u.mo37598g() * 0.33333334f), false, state);
        LayoutState layoutState = this.f5192t;
        layoutState.f5214g = Integer.MIN_VALUE;
        layoutState.f5208a = false;
        m37699a(recycler, layoutState, state, true);
        if (j == -1) {
            view2 = m37714N();
        } else {
            view2 = m37715M();
        }
        if (j == -1) {
            view3 = m37712P();
        } else {
            view3 = m37713O();
        }
        if (!view3.hasFocusable()) {
            return view2;
        }
        if (view2 == null) {
            return null;
        }
        return view3;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.ViewDropHandler
    /* renamed from: a */
    public void mo37703a(@NonNull View view, @NonNull View view2, int i, int i2) {
        mo37100a("Cannot drop a view during a scroll or layout calculation");
        m37722F();
        m37707U();
        int l = m37306l(view);
        int l2 = m37306l(view2);
        char c = l < l2 ? (char) 1 : (char) 65535;
        if (this.f5196x) {
            if (c == 1) {
                m37680f(l2, this.f5193u.mo37608b() - (this.f5193u.mo37603d(view2) + this.f5193u.mo37607b(view)));
            } else {
                m37680f(l2, this.f5193u.mo37608b() - this.f5193u.mo37609a(view2));
            }
        } else if (c == 65535) {
            m37680f(l2, this.f5193u.mo37603d(view2));
        } else {
            m37680f(l2, this.f5193u.mo37609a(view2) - this.f5193u.mo37607b(view));
        }
    }
}
