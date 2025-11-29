package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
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
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;

/* loaded from: classes.dex */
public class StaggeredGridLayoutManager extends RecyclerView.m implements RecyclerView.w.b {
    public static final int A = 0;
    public static final int B = 1;
    public static final int C = 0;
    @Deprecated
    public static final int D = 1;
    public static final int E = 2;
    static final int F = Integer.MIN_VALUE;
    private static final float G = 0.33333334f;
    private static final String y = "StaggeredGridLManager";
    static final boolean z = false;

    /* renamed from: b  reason: collision with root package name */
    c[] f1589b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    y f1590c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    y f1591d;
    private int e;
    private int f;
    private BitSet j;
    private boolean o;
    private boolean p;
    private SavedState q;
    private int r;
    private int[] w;

    /* renamed from: a  reason: collision with root package name */
    private int f1588a = -1;
    boolean h = false;
    boolean i = false;
    int k = -1;
    int l = Integer.MIN_VALUE;
    LazySpanLookup m = new LazySpanLookup();
    private int n = 2;
    private final Rect s = new Rect();
    private final b t = new b();
    private boolean u = false;
    private boolean v = true;
    private final Runnable x = new a();
    @NonNull
    private final p g = new p();

    /* loaded from: classes.dex */
    public static class LayoutParams extends RecyclerView.LayoutParams {
        public static final int g = -1;
        c e;
        boolean f;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public void a(boolean z) {
            this.f = z;
        }

        public final int j() {
            c cVar = this.e;
            if (cVar == null) {
                return -1;
            }
            return cVar.e;
        }

        public boolean k() {
            return this.f;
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
    }

    @SuppressLint({"BanParcelableUsage"})
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* loaded from: classes.dex */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        int o0;
        int p0;
        int q0;
        int[] r0;
        int s0;
        int[] t0;
        List<LazySpanLookup.FullSpanItem> u0;
        boolean v0;
        boolean w0;
        boolean x0;

        /* loaded from: classes.dex */
        class a implements Parcelable.Creator<SavedState> {
            a() {
            }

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
        }

        public SavedState() {
        }

        void a() {
            this.r0 = null;
            this.q0 = 0;
            this.o0 = -1;
            this.p0 = -1;
        }

        void b() {
            this.r0 = null;
            this.q0 = 0;
            this.s0 = 0;
            this.t0 = null;
            this.u0 = null;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.o0);
            parcel.writeInt(this.p0);
            parcel.writeInt(this.q0);
            if (this.q0 > 0) {
                parcel.writeIntArray(this.r0);
            }
            parcel.writeInt(this.s0);
            if (this.s0 > 0) {
                parcel.writeIntArray(this.t0);
            }
            parcel.writeInt(this.v0 ? 1 : 0);
            parcel.writeInt(this.w0 ? 1 : 0);
            parcel.writeInt(this.x0 ? 1 : 0);
            parcel.writeList(this.u0);
        }

        SavedState(Parcel parcel) {
            this.o0 = parcel.readInt();
            this.p0 = parcel.readInt();
            this.q0 = parcel.readInt();
            int i = this.q0;
            if (i > 0) {
                this.r0 = new int[i];
                parcel.readIntArray(this.r0);
            }
            this.s0 = parcel.readInt();
            int i2 = this.s0;
            if (i2 > 0) {
                this.t0 = new int[i2];
                parcel.readIntArray(this.t0);
            }
            boolean z = false;
            this.v0 = parcel.readInt() == 1;
            this.w0 = parcel.readInt() == 1;
            this.x0 = parcel.readInt() == 1 ? true : z;
            this.u0 = parcel.readArrayList(LazySpanLookup.FullSpanItem.class.getClassLoader());
        }

        public SavedState(SavedState savedState) {
            this.q0 = savedState.q0;
            this.o0 = savedState.o0;
            this.p0 = savedState.p0;
            this.r0 = savedState.r0;
            this.s0 = savedState.s0;
            this.t0 = savedState.t0;
            this.v0 = savedState.v0;
            this.w0 = savedState.w0;
            this.x0 = savedState.x0;
            this.u0 = savedState.u0;
        }
    }

    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StaggeredGridLayoutManager.this.h();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c {
        static final int g = Integer.MIN_VALUE;

        /* renamed from: a  reason: collision with root package name */
        ArrayList<View> f1599a = new ArrayList<>();

        /* renamed from: b  reason: collision with root package name */
        int f1600b = Integer.MIN_VALUE;

        /* renamed from: c  reason: collision with root package name */
        int f1601c = Integer.MIN_VALUE;

        /* renamed from: d  reason: collision with root package name */
        int f1602d = 0;
        final int e;

        c(int i) {
            this.e = i;
        }

        int a(int i) {
            int i2 = this.f1601c;
            if (i2 != Integer.MIN_VALUE) {
                return i2;
            }
            if (this.f1599a.size() == 0) {
                return i;
            }
            a();
            return this.f1601c;
        }

        int b(int i) {
            int i2 = this.f1600b;
            if (i2 != Integer.MIN_VALUE) {
                return i2;
            }
            if (this.f1599a.size() == 0) {
                return i;
            }
            b();
            return this.f1600b;
        }

        void c(View view) {
            LayoutParams b2 = b(view);
            b2.e = this;
            this.f1599a.add(0, view);
            this.f1600b = Integer.MIN_VALUE;
            if (this.f1599a.size() == 1) {
                this.f1601c = Integer.MIN_VALUE;
            }
            if (b2.g() || b2.f()) {
                this.f1602d += StaggeredGridLayoutManager.this.f1590c.b(view);
            }
        }

        void d(int i) {
            this.f1600b = i;
            this.f1601c = i;
        }

        public int e() {
            if (StaggeredGridLayoutManager.this.h) {
                return a(this.f1599a.size() - 1, -1, true);
            }
            return a(0, this.f1599a.size(), true);
        }

        public int f() {
            if (StaggeredGridLayoutManager.this.h) {
                return b(this.f1599a.size() - 1, -1, false);
            }
            return b(0, this.f1599a.size(), false);
        }

        public int g() {
            if (StaggeredGridLayoutManager.this.h) {
                return b(0, this.f1599a.size(), true);
            }
            return b(this.f1599a.size() - 1, -1, true);
        }

        public int h() {
            if (StaggeredGridLayoutManager.this.h) {
                return a(0, this.f1599a.size(), true);
            }
            return a(this.f1599a.size() - 1, -1, true);
        }

        public int i() {
            if (StaggeredGridLayoutManager.this.h) {
                return b(0, this.f1599a.size(), false);
            }
            return b(this.f1599a.size() - 1, -1, false);
        }

        public int j() {
            return this.f1602d;
        }

        int k() {
            int i = this.f1601c;
            if (i != Integer.MIN_VALUE) {
                return i;
            }
            a();
            return this.f1601c;
        }

        int l() {
            int i = this.f1600b;
            if (i != Integer.MIN_VALUE) {
                return i;
            }
            b();
            return this.f1600b;
        }

        void m() {
            this.f1600b = Integer.MIN_VALUE;
            this.f1601c = Integer.MIN_VALUE;
        }

        void n() {
            int size = this.f1599a.size();
            View remove = this.f1599a.remove(size - 1);
            LayoutParams b2 = b(remove);
            b2.e = null;
            if (b2.g() || b2.f()) {
                this.f1602d -= StaggeredGridLayoutManager.this.f1590c.b(remove);
            }
            if (size == 1) {
                this.f1600b = Integer.MIN_VALUE;
            }
            this.f1601c = Integer.MIN_VALUE;
        }

        void o() {
            View remove = this.f1599a.remove(0);
            LayoutParams b2 = b(remove);
            b2.e = null;
            if (this.f1599a.size() == 0) {
                this.f1601c = Integer.MIN_VALUE;
            }
            if (b2.g() || b2.f()) {
                this.f1602d -= StaggeredGridLayoutManager.this.f1590c.b(remove);
            }
            this.f1600b = Integer.MIN_VALUE;
        }

        public int d() {
            if (StaggeredGridLayoutManager.this.h) {
                return b(this.f1599a.size() - 1, -1, true);
            }
            return b(0, this.f1599a.size(), true);
        }

        void a() {
            LazySpanLookup.FullSpanItem c2;
            ArrayList<View> arrayList = this.f1599a;
            View view = arrayList.get(arrayList.size() - 1);
            LayoutParams b2 = b(view);
            this.f1601c = StaggeredGridLayoutManager.this.f1590c.a(view);
            if (b2.f && (c2 = StaggeredGridLayoutManager.this.m.c(b2.d())) != null && c2.p0 == 1) {
                this.f1601c += c2.a(this.e);
            }
        }

        void b() {
            LazySpanLookup.FullSpanItem c2;
            View view = this.f1599a.get(0);
            LayoutParams b2 = b(view);
            this.f1600b = StaggeredGridLayoutManager.this.f1590c.d(view);
            if (b2.f && (c2 = StaggeredGridLayoutManager.this.m.c(b2.d())) != null && c2.p0 == -1) {
                this.f1600b -= c2.a(this.e);
            }
        }

        void c() {
            this.f1599a.clear();
            m();
            this.f1602d = 0;
        }

        void c(int i) {
            int i2 = this.f1600b;
            if (i2 != Integer.MIN_VALUE) {
                this.f1600b = i2 + i;
            }
            int i3 = this.f1601c;
            if (i3 != Integer.MIN_VALUE) {
                this.f1601c = i3 + i;
            }
        }

        void a(View view) {
            LayoutParams b2 = b(view);
            b2.e = this;
            this.f1599a.add(view);
            this.f1601c = Integer.MIN_VALUE;
            if (this.f1599a.size() == 1) {
                this.f1600b = Integer.MIN_VALUE;
            }
            if (b2.g() || b2.f()) {
                this.f1602d += StaggeredGridLayoutManager.this.f1590c.b(view);
            }
        }

        LayoutParams b(View view) {
            return (LayoutParams) view.getLayoutParams();
        }

        int b(int i, int i2, boolean z) {
            return a(i, i2, z, true, false);
        }

        void a(boolean z, int i) {
            int i2;
            if (z) {
                i2 = a(Integer.MIN_VALUE);
            } else {
                i2 = b(Integer.MIN_VALUE);
            }
            c();
            if (i2 != Integer.MIN_VALUE) {
                if (z && i2 < StaggeredGridLayoutManager.this.f1590c.b()) {
                    return;
                }
                if (z || i2 <= StaggeredGridLayoutManager.this.f1590c.g()) {
                    if (i != Integer.MIN_VALUE) {
                        i2 += i;
                    }
                    this.f1601c = i2;
                    this.f1600b = i2;
                }
            }
        }

        int a(int i, int i2, boolean z, boolean z2, boolean z3) {
            int g2 = StaggeredGridLayoutManager.this.f1590c.g();
            int b2 = StaggeredGridLayoutManager.this.f1590c.b();
            int i3 = i2 > i ? 1 : -1;
            while (i != i2) {
                View view = this.f1599a.get(i);
                int d2 = StaggeredGridLayoutManager.this.f1590c.d(view);
                int a2 = StaggeredGridLayoutManager.this.f1590c.a(view);
                boolean z4 = false;
                boolean z5 = !z3 ? d2 < b2 : d2 <= b2;
                if (!z3 ? a2 > g2 : a2 >= g2) {
                    z4 = true;
                }
                if (z5 && z4) {
                    if (!z || !z2) {
                        if (z2) {
                            return StaggeredGridLayoutManager.this.getPosition(view);
                        }
                        if (d2 < g2 || a2 > b2) {
                            return StaggeredGridLayoutManager.this.getPosition(view);
                        }
                    } else if (d2 >= g2 && a2 <= b2) {
                        return StaggeredGridLayoutManager.this.getPosition(view);
                    }
                }
                i += i3;
            }
            return -1;
        }

        int a(int i, int i2, boolean z) {
            return a(i, i2, false, false, z);
        }

        public View a(int i, int i2) {
            View view = null;
            if (i2 != -1) {
                int size = this.f1599a.size() - 1;
                while (size >= 0) {
                    View view2 = this.f1599a.get(size);
                    StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager.h && staggeredGridLayoutManager.getPosition(view2) >= i) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager2.h && staggeredGridLayoutManager2.getPosition(view2) <= i) || !view2.hasFocusable()) {
                        break;
                    }
                    size--;
                    view = view2;
                }
            } else {
                int size2 = this.f1599a.size();
                int i3 = 0;
                while (i3 < size2) {
                    View view3 = this.f1599a.get(i3);
                    StaggeredGridLayoutManager staggeredGridLayoutManager3 = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager3.h && staggeredGridLayoutManager3.getPosition(view3) <= i) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager4 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager4.h && staggeredGridLayoutManager4.getPosition(view3) >= i) || !view3.hasFocusable()) {
                        break;
                    }
                    i3++;
                    view = view3;
                }
            }
            return view;
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        RecyclerView.m.d properties = RecyclerView.m.getProperties(context, attributeSet, i, i2);
        setOrientation(properties.f1564a);
        b(properties.f1565b);
        setReverseLayout(properties.f1566c);
        p();
    }

    private boolean a(c cVar) {
        if (this.i) {
            if (cVar.k() < this.f1590c.b()) {
                ArrayList<View> arrayList = cVar.f1599a;
                return !cVar.b(arrayList.get(arrayList.size() - 1)).f;
            }
        } else if (cVar.l() > this.f1590c.g()) {
            return !cVar.b(cVar.f1599a.get(0)).f;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:85:0x0157, code lost:
        if (h() != false) goto L_0x015b;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void c(androidx.recyclerview.widget.RecyclerView.s r9, androidx.recyclerview.widget.RecyclerView.x r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 379
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.c(androidx.recyclerview.widget.RecyclerView$s, androidx.recyclerview.widget.RecyclerView$x, boolean):void");
    }

    private int computeScrollExtent(RecyclerView.x xVar) {
        if (getChildCount() == 0) {
            return 0;
        }
        return b0.a(xVar, this.f1590c, c(!this.v), b(!this.v), this, this.v);
    }

    private int computeScrollOffset(RecyclerView.x xVar) {
        if (getChildCount() == 0) {
            return 0;
        }
        return b0.a(xVar, this.f1590c, c(!this.v), b(!this.v), this, this.v, this.i);
    }

    private int computeScrollRange(RecyclerView.x xVar) {
        if (getChildCount() == 0) {
            return 0;
        }
        return b0.b(xVar, this.f1590c, c(!this.v), b(!this.v), this, this.v);
    }

    private int convertFocusDirectionToLayoutDirection(int i) {
        return i != 1 ? i != 2 ? i != 17 ? i != 33 ? i != 66 ? (i == 130 && this.e == 1) ? 1 : Integer.MIN_VALUE : this.e == 0 ? 1 : Integer.MIN_VALUE : this.e == 1 ? -1 : Integer.MIN_VALUE : this.e == 0 ? -1 : Integer.MIN_VALUE : (this.e != 1 && isLayoutRTL()) ? -1 : 1 : (this.e != 1 && isLayoutRTL()) ? 1 : -1;
    }

    private LazySpanLookup.FullSpanItem e(int i) {
        LazySpanLookup.FullSpanItem fullSpanItem = new LazySpanLookup.FullSpanItem();
        fullSpanItem.q0 = new int[this.f1588a];
        for (int i2 = 0; i2 < this.f1588a; i2++) {
            fullSpanItem.q0[i2] = i - this.f1589b[i2].a(i);
        }
        return fullSpanItem;
    }

    private LazySpanLookup.FullSpanItem f(int i) {
        LazySpanLookup.FullSpanItem fullSpanItem = new LazySpanLookup.FullSpanItem();
        fullSpanItem.q0 = new int[this.f1588a];
        for (int i2 = 0; i2 < this.f1588a; i2++) {
            fullSpanItem.q0[i2] = this.f1589b[i2].b(i) - i;
        }
        return fullSpanItem;
    }

    private int j(int i) {
        int b2 = this.f1589b[0].b(i);
        for (int i2 = 1; i2 < this.f1588a; i2++) {
            int b3 = this.f1589b[i2].b(i);
            if (b3 > b2) {
                b2 = b3;
            }
        }
        return b2;
    }

    private int l(int i) {
        int b2 = this.f1589b[0].b(i);
        for (int i2 = 1; i2 < this.f1588a; i2++) {
            int b3 = this.f1589b[i2].b(i);
            if (b3 < b2) {
                b2 = b3;
            }
        }
        return b2;
    }

    private void p() {
        this.f1590c = y.a(this, this.e);
        this.f1591d = y.a(this, 1 - this.e);
    }

    private void q() {
        if (this.f1591d.e() != 1073741824) {
            int childCount = getChildCount();
            float f = 0.0f;
            for (int i = 0; i < childCount; i++) {
                View childAt = getChildAt(i);
                float b2 = this.f1591d.b(childAt);
                if (b2 >= f) {
                    if (((LayoutParams) childAt.getLayoutParams()).k()) {
                        b2 = (b2 * 1.0f) / this.f1588a;
                    }
                    f = Math.max(f, b2);
                }
            }
            int i2 = this.f;
            int round = Math.round(f * this.f1588a);
            if (this.f1591d.e() == Integer.MIN_VALUE) {
                round = Math.min(round, this.f1591d.h());
            }
            c(round);
            if (this.f != i2) {
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt2 = getChildAt(i3);
                    LayoutParams layoutParams = (LayoutParams) childAt2.getLayoutParams();
                    if (!layoutParams.f) {
                        if (!isLayoutRTL() || this.e != 1) {
                            int i4 = layoutParams.e.e;
                            int i5 = this.f * i4;
                            int i6 = i4 * i2;
                            if (this.e == 1) {
                                childAt2.offsetLeftAndRight(i5 - i6);
                            } else {
                                childAt2.offsetTopAndBottom(i5 - i6);
                            }
                        } else {
                            int i7 = this.f1588a;
                            int i8 = layoutParams.e.e;
                            childAt2.offsetLeftAndRight(((-((i7 - 1) - i8)) * this.f) - ((-((i7 - 1) - i8)) * i2));
                        }
                    }
                }
            }
        }
    }

    private void resolveShouldLayoutReverse() {
        if (this.e == 1 || !isLayoutRTL()) {
            this.i = this.h;
        } else {
            this.i = !this.h;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void assertNotInLayoutOrScroll(String str) {
        if (this.q == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    public void b(int i) {
        assertNotInLayoutOrScroll(null);
        if (i != this.f1588a) {
            o();
            this.f1588a = i;
            this.j = new BitSet(this.f1588a);
            this.f1589b = new c[this.f1588a];
            for (int i2 = 0; i2 < this.f1588a; i2++) {
                this.f1589b[i2] = new c(i2);
            }
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean canScrollHorizontally() {
        return this.e == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean canScrollVertically() {
        return this.e == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean checkLayoutParams(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void collectAdjacentPrefetchPositions(int i, int i2, RecyclerView.x xVar, RecyclerView.m.c cVar) {
        int i3;
        int i4;
        if (this.e != 0) {
            i = i2;
        }
        if (!(getChildCount() == 0 || i == 0)) {
            a(i, xVar);
            int[] iArr = this.w;
            if (iArr == null || iArr.length < this.f1588a) {
                this.w = new int[this.f1588a];
            }
            int i5 = 0;
            for (int i6 = 0; i6 < this.f1588a; i6++) {
                p pVar = this.g;
                if (pVar.f1752d == -1) {
                    i4 = pVar.f;
                    i3 = this.f1589b[i6].b(i4);
                } else {
                    i4 = this.f1589b[i6].a(pVar.g);
                    i3 = this.g.g;
                }
                int i7 = i4 - i3;
                if (i7 >= 0) {
                    this.w[i5] = i7;
                    i5++;
                }
            }
            Arrays.sort(this.w, 0, i5);
            for (int i8 = 0; i8 < i5 && this.g.a(xVar); i8++) {
                cVar.a(this.g.f1751c, this.w[i8]);
                p pVar2 = this.g;
                pVar2.f1751c += pVar2.f1752d;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int computeHorizontalScrollExtent(RecyclerView.x xVar) {
        return computeScrollExtent(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int computeHorizontalScrollOffset(RecyclerView.x xVar) {
        return computeScrollOffset(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int computeHorizontalScrollRange(RecyclerView.x xVar) {
        return computeScrollRange(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.w.b
    public PointF computeScrollVectorForPosition(int i) {
        int d2 = d(i);
        PointF pointF = new PointF();
        if (d2 == 0) {
            return null;
        }
        if (this.e == 0) {
            pointF.x = d2;
            pointF.y = 0.0f;
        } else {
            pointF.x = 0.0f;
            pointF.y = d2;
        }
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int computeVerticalScrollExtent(RecyclerView.x xVar) {
        return computeScrollExtent(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int computeVerticalScrollOffset(RecyclerView.x xVar) {
        return computeScrollOffset(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int computeVerticalScrollRange(RecyclerView.x xVar) {
        return computeScrollRange(xVar);
    }

    public int[] d(int[] iArr) {
        if (iArr == null) {
            iArr = new int[this.f1588a];
        } else if (iArr.length < this.f1588a) {
            throw new IllegalArgumentException("Provided int[]'s size must be more than or equal to span count. Expected:" + this.f1588a + ", array size:" + iArr.length);
        }
        for (int i = 0; i < this.f1588a; i++) {
            iArr[i] = this.f1589b[i].i();
        }
        return iArr;
    }

    boolean g() {
        int b2 = this.f1589b[0].b(Integer.MIN_VALUE);
        for (int i = 1; i < this.f1588a; i++) {
            if (this.f1589b[i].b(Integer.MIN_VALUE) != b2) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        if (this.e == 0) {
            return new LayoutParams(-2, -1);
        }
        return new LayoutParams(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public RecyclerView.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    public int getOrientation() {
        return this.e;
    }

    public boolean getReverseLayout() {
        return this.h;
    }

    boolean h() {
        int i;
        int i2;
        if (getChildCount() == 0 || this.n == 0 || !isAttachedToWindow()) {
            return false;
        }
        if (this.i) {
            i2 = l();
            i = j();
        } else {
            i2 = j();
            i = l();
        }
        if (i2 == 0 && n() != null) {
            this.m.a();
            requestSimpleAnimationsInNextLayout();
            requestLayout();
            return true;
        } else if (!this.u) {
            return false;
        } else {
            int i3 = this.i ? -1 : 1;
            int i4 = i + 1;
            LazySpanLookup.FullSpanItem a2 = this.m.a(i2, i4, i3, true);
            if (a2 == null) {
                this.u = false;
                this.m.b(i4);
                return false;
            }
            LazySpanLookup.FullSpanItem a3 = this.m.a(i2, a2.o0, i3 * (-1), true);
            if (a3 == null) {
                this.m.b(a2.o0);
            } else {
                this.m.b(a3.o0 + 1);
            }
            requestSimpleAnimationsInNextLayout();
            requestLayout();
            return true;
        }
    }

    int i() {
        View b2 = this.i ? b(true) : c(true);
        if (b2 == null) {
            return -1;
        }
        return getPosition(b2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean isAutoMeasureEnabled() {
        return this.n != 0;
    }

    boolean isLayoutRTL() {
        return getLayoutDirection() == 1;
    }

    public int k() {
        return this.n;
    }

    public int m() {
        return this.f1588a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0074, code lost:
        if (r10 == r11) goto L_0x0088;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0086, code lost:
        if (r10 == r11) goto L_0x0088;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0088, code lost:
        r10 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x008a, code lost:
        r10 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    android.view.View n() {
        /*
            r12 = this;
            int r0 = r12.getChildCount()
            r1 = 1
            int r0 = r0 - r1
            java.util.BitSet r2 = new java.util.BitSet
            int r3 = r12.f1588a
            r2.<init>(r3)
            int r3 = r12.f1588a
            r4 = 0
            r2.set(r4, r3, r1)
            int r3 = r12.e
            r5 = -1
            if (r3 != r1) goto L_0x0020
            boolean r3 = r12.isLayoutRTL()
            if (r3 == 0) goto L_0x0020
            r3 = 1
            goto L_0x0021
        L_0x0020:
            r3 = -1
        L_0x0021:
            boolean r6 = r12.i
            if (r6 == 0) goto L_0x0027
            r6 = -1
            goto L_0x002b
        L_0x0027:
            int r0 = r0 + 1
            r6 = r0
            r0 = 0
        L_0x002b:
            if (r0 >= r6) goto L_0x002e
            r5 = 1
        L_0x002e:
            if (r0 == r6) goto L_0x00ab
            android.view.View r7 = r12.getChildAt(r0)
            android.view.ViewGroup$LayoutParams r8 = r7.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams r8 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams) r8
            androidx.recyclerview.widget.StaggeredGridLayoutManager$c r9 = r8.e
            int r9 = r9.e
            boolean r9 = r2.get(r9)
            if (r9 == 0) goto L_0x0054
            androidx.recyclerview.widget.StaggeredGridLayoutManager$c r9 = r8.e
            boolean r9 = r12.a(r9)
            if (r9 == 0) goto L_0x004d
            return r7
        L_0x004d:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$c r9 = r8.e
            int r9 = r9.e
            r2.clear(r9)
        L_0x0054:
            boolean r9 = r8.f
            if (r9 == 0) goto L_0x0059
            goto L_0x00a9
        L_0x0059:
            int r9 = r0 + r5
            if (r9 == r6) goto L_0x00a9
            android.view.View r9 = r12.getChildAt(r9)
            boolean r10 = r12.i
            if (r10 == 0) goto L_0x0077
            androidx.recyclerview.widget.y r10 = r12.f1590c
            int r10 = r10.a(r7)
            androidx.recyclerview.widget.y r11 = r12.f1590c
            int r11 = r11.a(r9)
            if (r10 >= r11) goto L_0x0074
            return r7
        L_0x0074:
            if (r10 != r11) goto L_0x008a
            goto L_0x0088
        L_0x0077:
            androidx.recyclerview.widget.y r10 = r12.f1590c
            int r10 = r10.d(r7)
            androidx.recyclerview.widget.y r11 = r12.f1590c
            int r11 = r11.d(r9)
            if (r10 <= r11) goto L_0x0086
            return r7
        L_0x0086:
            if (r10 != r11) goto L_0x008a
        L_0x0088:
            r10 = 1
            goto L_0x008b
        L_0x008a:
            r10 = 0
        L_0x008b:
            if (r10 == 0) goto L_0x00a9
            android.view.ViewGroup$LayoutParams r9 = r9.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams r9 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams) r9
            androidx.recyclerview.widget.StaggeredGridLayoutManager$c r8 = r8.e
            int r8 = r8.e
            androidx.recyclerview.widget.StaggeredGridLayoutManager$c r9 = r9.e
            int r9 = r9.e
            int r8 = r8 - r9
            if (r8 >= 0) goto L_0x00a0
            r8 = 1
            goto L_0x00a1
        L_0x00a0:
            r8 = 0
        L_0x00a1:
            if (r3 >= 0) goto L_0x00a5
            r9 = 1
            goto L_0x00a6
        L_0x00a5:
            r9 = 0
        L_0x00a6:
            if (r8 == r9) goto L_0x00a9
            return r7
        L_0x00a9:
            int r0 = r0 + r5
            goto L_0x002e
        L_0x00ab:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.n():android.view.View");
    }

    public void o() {
        this.m.a();
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void offsetChildrenHorizontal(int i) {
        super.offsetChildrenHorizontal(i);
        for (int i2 = 0; i2 < this.f1588a; i2++) {
            this.f1589b[i2].c(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void offsetChildrenVertical(int i) {
        super.offsetChildrenVertical(i);
        for (int i2 = 0; i2 < this.f1588a; i2++) {
            this.f1589b[i2].c(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onAdapterChanged(@Nullable RecyclerView.Adapter adapter, @Nullable RecyclerView.Adapter adapter2) {
        this.m.a();
        for (int i = 0; i < this.f1588a; i++) {
            this.f1589b[i].c();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.s sVar) {
        super.onDetachedFromWindow(recyclerView, sVar);
        removeCallbacks(this.x);
        for (int i = 0; i < this.f1588a; i++) {
            this.f1589b[i].c();
        }
        recyclerView.requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    @Nullable
    public View onFocusSearchFailed(View view, int i, RecyclerView.s sVar, RecyclerView.x xVar) {
        View findContainingItemView;
        int i2;
        int i3;
        int i4;
        int i5;
        View a2;
        if (getChildCount() == 0 || (findContainingItemView = findContainingItemView(view)) == null) {
            return null;
        }
        resolveShouldLayoutReverse();
        int convertFocusDirectionToLayoutDirection = convertFocusDirectionToLayoutDirection(i);
        if (convertFocusDirectionToLayoutDirection == Integer.MIN_VALUE) {
            return null;
        }
        LayoutParams layoutParams = (LayoutParams) findContainingItemView.getLayoutParams();
        boolean z2 = layoutParams.f;
        c cVar = layoutParams.e;
        if (convertFocusDirectionToLayoutDirection == 1) {
            i2 = l();
        } else {
            i2 = j();
        }
        b(i2, xVar);
        n(convertFocusDirectionToLayoutDirection);
        p pVar = this.g;
        pVar.f1751c = pVar.f1752d + i2;
        pVar.f1750b = (int) (this.f1590c.h() * G);
        p pVar2 = this.g;
        pVar2.h = true;
        pVar2.f1749a = false;
        a(sVar, pVar2, xVar);
        this.o = this.i;
        if (!(z2 || (a2 = cVar.a(i2, convertFocusDirectionToLayoutDirection)) == null || a2 == findContainingItemView)) {
            return a2;
        }
        if (m(convertFocusDirectionToLayoutDirection)) {
            for (int i6 = this.f1588a - 1; i6 >= 0; i6--) {
                View a3 = this.f1589b[i6].a(i2, convertFocusDirectionToLayoutDirection);
                if (!(a3 == null || a3 == findContainingItemView)) {
                    return a3;
                }
            }
        } else {
            for (int i7 = 0; i7 < this.f1588a; i7++) {
                View a4 = this.f1589b[i7].a(i2, convertFocusDirectionToLayoutDirection);
                if (!(a4 == null || a4 == findContainingItemView)) {
                    return a4;
                }
            }
        }
        boolean z3 = (this.h ^ true) == (convertFocusDirectionToLayoutDirection == -1);
        if (!z2) {
            if (z3) {
                i5 = cVar.e();
            } else {
                i5 = cVar.h();
            }
            View findViewByPosition = findViewByPosition(i5);
            if (!(findViewByPosition == null || findViewByPosition == findContainingItemView)) {
                return findViewByPosition;
            }
        }
        if (m(convertFocusDirectionToLayoutDirection)) {
            for (int i8 = this.f1588a - 1; i8 >= 0; i8--) {
                if (i8 != cVar.e) {
                    if (z3) {
                        i4 = this.f1589b[i8].e();
                    } else {
                        i4 = this.f1589b[i8].h();
                    }
                    View findViewByPosition2 = findViewByPosition(i4);
                    if (!(findViewByPosition2 == null || findViewByPosition2 == findContainingItemView)) {
                        return findViewByPosition2;
                    }
                }
            }
        } else {
            for (int i9 = 0; i9 < this.f1588a; i9++) {
                if (z3) {
                    i3 = this.f1589b[i9].e();
                } else {
                    i3 = this.f1589b[i9].h();
                }
                View findViewByPosition3 = findViewByPosition(i3);
                if (!(findViewByPosition3 == null || findViewByPosition3 == findContainingItemView)) {
                    return findViewByPosition3;
                }
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            View c2 = c(false);
            View b2 = b(false);
            if (c2 != null && b2 != null) {
                int position = getPosition(c2);
                int position2 = getPosition(b2);
                if (position < position2) {
                    accessibilityEvent.setFromIndex(position);
                    accessibilityEvent.setToIndex(position2);
                    return;
                }
                accessibilityEvent.setFromIndex(position2);
                accessibilityEvent.setToIndex(position);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onItemsAdded(RecyclerView recyclerView, int i, int i2) {
        a(i, i2, 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onItemsChanged(RecyclerView recyclerView) {
        this.m.a();
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onItemsMoved(RecyclerView recyclerView, int i, int i2, int i3) {
        a(i, i2, 8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onItemsRemoved(RecyclerView recyclerView, int i, int i2) {
        a(i, i2, 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onItemsUpdated(RecyclerView recyclerView, int i, int i2, Object obj) {
        a(i, i2, 4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onLayoutChildren(RecyclerView.s sVar, RecyclerView.x xVar) {
        c(sVar, xVar, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onLayoutCompleted(RecyclerView.x xVar) {
        super.onLayoutCompleted(xVar);
        this.k = -1;
        this.l = Integer.MIN_VALUE;
        this.q = null;
        this.t.b();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.q = (SavedState) parcelable;
            if (this.k != -1) {
                this.q.a();
                this.q.b();
            }
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public Parcelable onSaveInstanceState() {
        int i;
        int i2;
        int[] iArr;
        SavedState savedState = this.q;
        if (savedState != null) {
            return new SavedState(savedState);
        }
        SavedState savedState2 = new SavedState();
        savedState2.v0 = this.h;
        savedState2.w0 = this.o;
        savedState2.x0 = this.p;
        LazySpanLookup lazySpanLookup = this.m;
        if (lazySpanLookup == null || (iArr = lazySpanLookup.f1593a) == null) {
            savedState2.s0 = 0;
        } else {
            savedState2.t0 = iArr;
            savedState2.s0 = savedState2.t0.length;
            savedState2.u0 = lazySpanLookup.f1594b;
        }
        if (getChildCount() > 0) {
            savedState2.o0 = this.o ? l() : j();
            savedState2.p0 = i();
            int i3 = this.f1588a;
            savedState2.q0 = i3;
            savedState2.r0 = new int[i3];
            for (int i4 = 0; i4 < this.f1588a; i4++) {
                if (this.o) {
                    i = this.f1589b[i4].a(Integer.MIN_VALUE);
                    if (i != Integer.MIN_VALUE) {
                        i2 = this.f1590c.b();
                        i -= i2;
                        savedState2.r0[i4] = i;
                    } else {
                        savedState2.r0[i4] = i;
                    }
                } else {
                    i = this.f1589b[i4].b(Integer.MIN_VALUE);
                    if (i != Integer.MIN_VALUE) {
                        i2 = this.f1590c.g();
                        i -= i2;
                        savedState2.r0[i4] = i;
                    } else {
                        savedState2.r0[i4] = i;
                    }
                }
            }
        } else {
            savedState2.o0 = -1;
            savedState2.p0 = -1;
            savedState2.q0 = 0;
        }
        return savedState2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onScrollStateChanged(int i) {
        if (i == 0) {
            h();
        }
    }

    int scrollBy(int i, RecyclerView.s sVar, RecyclerView.x xVar) {
        if (getChildCount() == 0 || i == 0) {
            return 0;
        }
        a(i, xVar);
        int a2 = a(sVar, this.g, xVar);
        if (this.g.f1750b >= a2) {
            i = i < 0 ? -a2 : a2;
        }
        this.f1590c.a(-i);
        this.o = this.i;
        p pVar = this.g;
        pVar.f1750b = 0;
        a(sVar, pVar);
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int scrollHorizontallyBy(int i, RecyclerView.s sVar, RecyclerView.x xVar) {
        return scrollBy(i, sVar, xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void scrollToPosition(int i) {
        SavedState savedState = this.q;
        if (!(savedState == null || savedState.o0 == i)) {
            savedState.a();
        }
        this.k = i;
        this.l = Integer.MIN_VALUE;
        requestLayout();
    }

    public void scrollToPositionWithOffset(int i, int i2) {
        SavedState savedState = this.q;
        if (savedState != null) {
            savedState.a();
        }
        this.k = i;
        this.l = i2;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int scrollVerticallyBy(int i, RecyclerView.s sVar, RecyclerView.x xVar) {
        return scrollBy(i, sVar, xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void setMeasuredDimension(Rect rect, int i, int i2) {
        int i3;
        int i4;
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.e == 1) {
            i4 = RecyclerView.m.chooseSize(i2, rect.height() + paddingTop, getMinimumHeight());
            i3 = RecyclerView.m.chooseSize(i, (this.f * this.f1588a) + paddingLeft, getMinimumWidth());
        } else {
            i3 = RecyclerView.m.chooseSize(i, rect.width() + paddingLeft, getMinimumWidth());
            i4 = RecyclerView.m.chooseSize(i2, (this.f * this.f1588a) + paddingTop, getMinimumHeight());
        }
        setMeasuredDimension(i3, i4);
    }

    public void setOrientation(int i) {
        if (i == 0 || i == 1) {
            assertNotInLayoutOrScroll(null);
            if (i != this.e) {
                this.e = i;
                y yVar = this.f1590c;
                this.f1590c = this.f1591d;
                this.f1591d = yVar;
                requestLayout();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("invalid orientation.");
    }

    public void setReverseLayout(boolean z2) {
        assertNotInLayoutOrScroll(null);
        SavedState savedState = this.q;
        if (!(savedState == null || savedState.v0 == z2)) {
            savedState.v0 = z2;
        }
        this.h = z2;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.x xVar, int i) {
        q qVar = new q(recyclerView.getContext());
        qVar.setTargetPosition(i);
        startSmoothScroll(qVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean supportsPredictiveItemAnimations() {
        return this.q == null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class LazySpanLookup {

        /* renamed from: c  reason: collision with root package name */
        private static final int f1592c = 10;

        /* renamed from: a  reason: collision with root package name */
        int[] f1593a;

        /* renamed from: b  reason: collision with root package name */
        List<FullSpanItem> f1594b;

        LazySpanLookup() {
        }

        private void c(int i, int i2) {
            List<FullSpanItem> list = this.f1594b;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    FullSpanItem fullSpanItem = this.f1594b.get(size);
                    int i3 = fullSpanItem.o0;
                    if (i3 >= i) {
                        fullSpanItem.o0 = i3 + i2;
                    }
                }
            }
        }

        private int g(int i) {
            if (this.f1594b == null) {
                return -1;
            }
            FullSpanItem c2 = c(i);
            if (c2 != null) {
                this.f1594b.remove(c2);
            }
            int size = this.f1594b.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    i2 = -1;
                    break;
                } else if (this.f1594b.get(i2).o0 >= i) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 == -1) {
                return -1;
            }
            this.f1594b.remove(i2);
            return this.f1594b.get(i2).o0;
        }

        void a(int i, c cVar) {
            a(i);
            this.f1593a[i] = cVar.e;
        }

        int b(int i) {
            List<FullSpanItem> list = this.f1594b;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    if (this.f1594b.get(size).o0 >= i) {
                        this.f1594b.remove(size);
                    }
                }
            }
            return e(i);
        }

        int d(int i) {
            int[] iArr = this.f1593a;
            if (iArr == null || i >= iArr.length) {
                return -1;
            }
            return iArr[i];
        }

        int e(int i) {
            int[] iArr = this.f1593a;
            if (iArr == null || i >= iArr.length) {
                return -1;
            }
            int g = g(i);
            if (g == -1) {
                int[] iArr2 = this.f1593a;
                Arrays.fill(iArr2, i, iArr2.length, -1);
                return this.f1593a.length;
            }
            int i2 = g + 1;
            Arrays.fill(this.f1593a, i, i2, -1);
            return i2;
        }

        int f(int i) {
            int length = this.f1593a.length;
            while (length <= i) {
                length *= 2;
            }
            return length;
        }

        private void d(int i, int i2) {
            List<FullSpanItem> list = this.f1594b;
            if (list != null) {
                int i3 = i + i2;
                for (int size = list.size() - 1; size >= 0; size--) {
                    FullSpanItem fullSpanItem = this.f1594b.get(size);
                    int i4 = fullSpanItem.o0;
                    if (i4 >= i) {
                        if (i4 < i3) {
                            this.f1594b.remove(size);
                        } else {
                            fullSpanItem.o0 = i4 - i2;
                        }
                    }
                }
            }
        }

        void a(int i) {
            int[] iArr = this.f1593a;
            if (iArr == null) {
                this.f1593a = new int[Math.max(i, 10) + 1];
                Arrays.fill(this.f1593a, -1);
            } else if (i >= iArr.length) {
                this.f1593a = new int[f(i)];
                System.arraycopy(iArr, 0, this.f1593a, 0, iArr.length);
                int[] iArr2 = this.f1593a;
                Arrays.fill(iArr2, iArr.length, iArr2.length, -1);
            }
        }

        public FullSpanItem c(int i) {
            List<FullSpanItem> list = this.f1594b;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = this.f1594b.get(size);
                if (fullSpanItem.o0 == i) {
                    return fullSpanItem;
                }
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @SuppressLint({"BanParcelableUsage"})
        /* loaded from: classes.dex */
        public static class FullSpanItem implements Parcelable {
            public static final Parcelable.Creator<FullSpanItem> CREATOR = new a();
            int o0;
            int p0;
            int[] q0;
            boolean r0;

            /* loaded from: classes.dex */
            class a implements Parcelable.Creator<FullSpanItem> {
                a() {
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public FullSpanItem createFromParcel(Parcel parcel) {
                    return new FullSpanItem(parcel);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public FullSpanItem[] newArray(int i) {
                    return new FullSpanItem[i];
                }
            }

            FullSpanItem(Parcel parcel) {
                this.o0 = parcel.readInt();
                this.p0 = parcel.readInt();
                this.r0 = parcel.readInt() != 1 ? false : true;
                int readInt = parcel.readInt();
                if (readInt > 0) {
                    this.q0 = new int[readInt];
                    parcel.readIntArray(this.q0);
                }
            }

            int a(int i) {
                int[] iArr = this.q0;
                if (iArr == null) {
                    return 0;
                }
                return iArr[i];
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public String toString() {
                return "FullSpanItem{mPosition=" + this.o0 + ", mGapDir=" + this.p0 + ", mHasUnwantedGapAfter=" + this.r0 + ", mGapPerSpan=" + Arrays.toString(this.q0) + '}';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                parcel.writeInt(this.o0);
                parcel.writeInt(this.p0);
                parcel.writeInt(this.r0 ? 1 : 0);
                int[] iArr = this.q0;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                    return;
                }
                parcel.writeInt(iArr.length);
                parcel.writeIntArray(this.q0);
            }

            FullSpanItem() {
            }
        }

        void b(int i, int i2) {
            int[] iArr = this.f1593a;
            if (iArr != null && i < iArr.length) {
                int i3 = i + i2;
                a(i3);
                int[] iArr2 = this.f1593a;
                System.arraycopy(iArr2, i3, iArr2, i, (iArr2.length - i) - i2);
                int[] iArr3 = this.f1593a;
                Arrays.fill(iArr3, iArr3.length - i2, iArr3.length, -1);
                d(i, i2);
            }
        }

        void a() {
            int[] iArr = this.f1593a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f1594b = null;
        }

        void a(int i, int i2) {
            int[] iArr = this.f1593a;
            if (iArr != null && i < iArr.length) {
                int i3 = i + i2;
                a(i3);
                int[] iArr2 = this.f1593a;
                System.arraycopy(iArr2, i, iArr2, i3, (iArr2.length - i) - i2);
                Arrays.fill(this.f1593a, i, i3, -1);
                c(i, i2);
            }
        }

        public void a(FullSpanItem fullSpanItem) {
            if (this.f1594b == null) {
                this.f1594b = new ArrayList();
            }
            int size = this.f1594b.size();
            for (int i = 0; i < size; i++) {
                FullSpanItem fullSpanItem2 = this.f1594b.get(i);
                if (fullSpanItem2.o0 == fullSpanItem.o0) {
                    this.f1594b.remove(i);
                }
                if (fullSpanItem2.o0 >= fullSpanItem.o0) {
                    this.f1594b.add(i, fullSpanItem);
                    return;
                }
            }
            this.f1594b.add(fullSpanItem);
        }

        public FullSpanItem a(int i, int i2, int i3, boolean z) {
            List<FullSpanItem> list = this.f1594b;
            if (list == null) {
                return null;
            }
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                FullSpanItem fullSpanItem = this.f1594b.get(i4);
                int i5 = fullSpanItem.o0;
                if (i5 >= i2) {
                    return null;
                }
                if (i5 >= i && (i3 == 0 || fullSpanItem.p0 == i3 || (z && fullSpanItem.r0))) {
                    return fullSpanItem;
                }
            }
            return null;
        }
    }

    private int k(int i) {
        int a2 = this.f1589b[0].a(i);
        for (int i2 = 1; i2 < this.f1588a; i2++) {
            int a3 = this.f1589b[i2].a(i);
            if (a3 < a2) {
                a2 = a3;
            }
        }
        return a2;
    }

    private boolean m(int i) {
        if (this.e == 0) {
            return (i == -1) != this.i;
        }
        return ((i == -1) == this.i) == isLayoutRTL();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public RecyclerView.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new LayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b {

        /* renamed from: a  reason: collision with root package name */
        int f1595a;

        /* renamed from: b  reason: collision with root package name */
        int f1596b;

        /* renamed from: c  reason: collision with root package name */
        boolean f1597c;

        /* renamed from: d  reason: collision with root package name */
        boolean f1598d;
        boolean e;
        int[] f;

        b() {
            b();
        }

        void a(c[] cVarArr) {
            int length = cVarArr.length;
            int[] iArr = this.f;
            if (iArr == null || iArr.length < length) {
                this.f = new int[StaggeredGridLayoutManager.this.f1589b.length];
            }
            for (int i = 0; i < length; i++) {
                this.f[i] = cVarArr[i].b(Integer.MIN_VALUE);
            }
        }

        void b() {
            this.f1595a = -1;
            this.f1596b = Integer.MIN_VALUE;
            this.f1597c = false;
            this.f1598d = false;
            this.e = false;
            int[] iArr = this.f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }

        void a() {
            this.f1596b = this.f1597c ? StaggeredGridLayoutManager.this.f1590c.b() : StaggeredGridLayoutManager.this.f1590c.g();
        }

        void a(int i) {
            if (this.f1597c) {
                this.f1596b = StaggeredGridLayoutManager.this.f1590c.b() - i;
            } else {
                this.f1596b = StaggeredGridLayoutManager.this.f1590c.g() + i;
            }
        }
    }

    private int g(int i) {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            int position = getPosition(getChildAt(i2));
            if (position >= 0 && position < i) {
                return position;
            }
        }
        return 0;
    }

    private int i(int i) {
        int a2 = this.f1589b[0].a(i);
        for (int i2 = 1; i2 < this.f1588a; i2++) {
            int a3 = this.f1589b[i2].a(i);
            if (a3 > a2) {
                a2 = a3;
            }
        }
        return a2;
    }

    int j() {
        if (getChildCount() == 0) {
            return 0;
        }
        return getPosition(getChildAt(0));
    }

    int l() {
        int childCount = getChildCount();
        if (childCount == 0) {
            return 0;
        }
        return getPosition(getChildAt(childCount - 1));
    }

    boolean f() {
        int a2 = this.f1589b[0].a(Integer.MIN_VALUE);
        for (int i = 1; i < this.f1588a; i++) {
            if (this.f1589b[i].a(Integer.MIN_VALUE) != a2) {
                return false;
            }
        }
        return true;
    }

    private int d(int i) {
        if (getChildCount() == 0) {
            return this.i ? 1 : -1;
        }
        return (i < j()) != this.i ? -1 : 1;
    }

    public void a(int i) {
        assertNotInLayoutOrScroll(null);
        if (i != this.n) {
            if (i == 0 || i == 2) {
                this.n = i;
                requestLayout();
                return;
            }
            throw new IllegalArgumentException("invalid gap strategy. Must be GAP_HANDLING_NONE or GAP_HANDLING_MOVE_ITEMS_BETWEEN_SPANS");
        }
    }

    void b(RecyclerView.x xVar, b bVar) {
        if (!a(xVar, bVar) && !c(xVar, bVar)) {
            bVar.a();
            bVar.f1595a = 0;
        }
    }

    public int[] b(int[] iArr) {
        if (iArr == null) {
            iArr = new int[this.f1588a];
        } else if (iArr.length < this.f1588a) {
            throw new IllegalArgumentException("Provided int[]'s size must be more than or equal to span count. Expected:" + this.f1588a + ", array size:" + iArr.length);
        }
        for (int i = 0; i < this.f1588a; i++) {
            iArr[i] = this.f1589b[i].f();
        }
        return iArr;
    }

    private void a(b bVar) {
        int i;
        SavedState savedState = this.q;
        int i2 = savedState.q0;
        if (i2 > 0) {
            if (i2 == this.f1588a) {
                for (int i3 = 0; i3 < this.f1588a; i3++) {
                    this.f1589b[i3].c();
                    SavedState savedState2 = this.q;
                    int i4 = savedState2.r0[i3];
                    if (i4 != Integer.MIN_VALUE) {
                        if (savedState2.w0) {
                            i = this.f1590c.b();
                        } else {
                            i = this.f1590c.g();
                        }
                        i4 += i;
                    }
                    this.f1589b[i3].d(i4);
                }
            } else {
                savedState.b();
                SavedState savedState3 = this.q;
                savedState3.o0 = savedState3.p0;
            }
        }
        SavedState savedState4 = this.q;
        this.p = savedState4.x0;
        setReverseLayout(savedState4.v0);
        resolveShouldLayoutReverse();
        SavedState savedState5 = this.q;
        int i5 = savedState5.o0;
        if (i5 != -1) {
            this.k = i5;
            bVar.f1597c = savedState5.w0;
        } else {
            bVar.f1597c = this.i;
        }
        SavedState savedState6 = this.q;
        if (savedState6.s0 > 1) {
            LazySpanLookup lazySpanLookup = this.m;
            lazySpanLookup.f1593a = savedState6.t0;
            lazySpanLookup.f1594b = savedState6.u0;
        }
    }

    private int b(int i, int i2, int i3) {
        if (i2 == 0 && i3 == 0) {
            return i;
        }
        int mode = View.MeasureSpec.getMode(i);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - i2) - i3), mode) : i;
    }

    public StaggeredGridLayoutManager(int i, int i2) {
        this.e = i2;
        b(i);
        p();
    }

    private void n(int i) {
        p pVar = this.g;
        pVar.e = i;
        int i2 = 1;
        if (this.i != (i == -1)) {
            i2 = -1;
        }
        pVar.f1752d = i2;
    }

    View b(boolean z2) {
        int g = this.f1590c.g();
        int b2 = this.f1590c.b();
        View view = null;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            int d2 = this.f1590c.d(childAt);
            int a2 = this.f1590c.a(childAt);
            if (a2 > g && d2 < b2) {
                if (a2 <= b2 || !z2) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    private int h(int i) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            int position = getPosition(getChildAt(childCount));
            if (position >= 0 && position < i) {
                return position;
            }
        }
        return 0;
    }

    private void b(RecyclerView.s sVar, RecyclerView.x xVar, boolean z2) {
        int g;
        int l = l(Integer.MAX_VALUE);
        if (l != Integer.MAX_VALUE && (g = l - this.f1590c.g()) > 0) {
            int scrollBy = g - scrollBy(g, sVar, xVar);
            if (z2 && scrollBy > 0) {
                this.f1590c.a(-scrollBy);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void b(int r5, androidx.recyclerview.widget.RecyclerView.x r6) {
        /*
            r4 = this;
            androidx.recyclerview.widget.p r0 = r4.g
            r1 = 0
            r0.f1750b = r1
            r0.f1751c = r5
            boolean r0 = r4.isSmoothScrolling()
            r2 = 1
            if (r0 == 0) goto L_0x002e
            int r6 = r6.e()
            r0 = -1
            if (r6 == r0) goto L_0x002e
            boolean r0 = r4.i
            if (r6 >= r5) goto L_0x001b
            r5 = 1
            goto L_0x001c
        L_0x001b:
            r5 = 0
        L_0x001c:
            if (r0 != r5) goto L_0x0025
            androidx.recyclerview.widget.y r5 = r4.f1590c
            int r5 = r5.h()
            goto L_0x002f
        L_0x0025:
            androidx.recyclerview.widget.y r5 = r4.f1590c
            int r5 = r5.h()
            r6 = r5
            r5 = 0
            goto L_0x0030
        L_0x002e:
            r5 = 0
        L_0x002f:
            r6 = 0
        L_0x0030:
            boolean r0 = r4.getClipToPadding()
            if (r0 == 0) goto L_0x004d
            androidx.recyclerview.widget.p r0 = r4.g
            androidx.recyclerview.widget.y r3 = r4.f1590c
            int r3 = r3.g()
            int r3 = r3 - r6
            r0.f = r3
            androidx.recyclerview.widget.p r6 = r4.g
            androidx.recyclerview.widget.y r0 = r4.f1590c
            int r0 = r0.b()
            int r0 = r0 + r5
            r6.g = r0
            goto L_0x005d
        L_0x004d:
            androidx.recyclerview.widget.p r0 = r4.g
            androidx.recyclerview.widget.y r3 = r4.f1590c
            int r3 = r3.a()
            int r3 = r3 + r5
            r0.g = r3
            androidx.recyclerview.widget.p r5 = r4.g
            int r6 = -r6
            r5.f = r6
        L_0x005d:
            androidx.recyclerview.widget.p r5 = r4.g
            r5.h = r1
            r5.f1749a = r2
            androidx.recyclerview.widget.y r6 = r4.f1590c
            int r6 = r6.e()
            if (r6 != 0) goto L_0x0074
            androidx.recyclerview.widget.y r6 = r4.f1590c
            int r6 = r6.a()
            if (r6 != 0) goto L_0x0074
            r1 = 1
        L_0x0074:
            r5.i = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.b(int, androidx.recyclerview.widget.RecyclerView$x):void");
    }

    boolean a(RecyclerView.x xVar, b bVar) {
        int i;
        int i2;
        boolean z2 = false;
        if (!xVar.h() && (i = this.k) != -1) {
            if (i < 0 || i >= xVar.b()) {
                this.k = -1;
                this.l = Integer.MIN_VALUE;
            } else {
                SavedState savedState = this.q;
                if (savedState == null || savedState.o0 == -1 || savedState.q0 < 1) {
                    View findViewByPosition = findViewByPosition(this.k);
                    if (findViewByPosition != null) {
                        bVar.f1595a = this.i ? l() : j();
                        if (this.l != Integer.MIN_VALUE) {
                            if (bVar.f1597c) {
                                bVar.f1596b = (this.f1590c.b() - this.l) - this.f1590c.a(findViewByPosition);
                            } else {
                                bVar.f1596b = (this.f1590c.g() + this.l) - this.f1590c.d(findViewByPosition);
                            }
                            return true;
                        } else if (this.f1590c.b(findViewByPosition) > this.f1590c.h()) {
                            if (bVar.f1597c) {
                                i2 = this.f1590c.b();
                            } else {
                                i2 = this.f1590c.g();
                            }
                            bVar.f1596b = i2;
                            return true;
                        } else {
                            int d2 = this.f1590c.d(findViewByPosition) - this.f1590c.g();
                            if (d2 < 0) {
                                bVar.f1596b = -d2;
                                return true;
                            }
                            int b2 = this.f1590c.b() - this.f1590c.a(findViewByPosition);
                            if (b2 < 0) {
                                bVar.f1596b = b2;
                                return true;
                            }
                            bVar.f1596b = Integer.MIN_VALUE;
                        }
                    } else {
                        bVar.f1595a = this.k;
                        int i3 = this.l;
                        if (i3 == Integer.MIN_VALUE) {
                            if (d(bVar.f1595a) == 1) {
                                z2 = true;
                            }
                            bVar.f1597c = z2;
                            bVar.a();
                        } else {
                            bVar.a(i3);
                        }
                        bVar.f1598d = true;
                    }
                } else {
                    bVar.f1596b = Integer.MIN_VALUE;
                    bVar.f1595a = this.k;
                }
                return true;
            }
        }
        return false;
    }

    private void b(View view) {
        for (int i = this.f1588a - 1; i >= 0; i--) {
            this.f1589b[i].c(view);
        }
    }

    private void b(RecyclerView.s sVar, int i) {
        while (getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (this.f1590c.a(childAt) <= i && this.f1590c.e(childAt) <= i) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.f) {
                    for (int i2 = 0; i2 < this.f1588a; i2++) {
                        if (this.f1589b[i2].f1599a.size() == 1) {
                            return;
                        }
                    }
                    for (int i3 = 0; i3 < this.f1588a; i3++) {
                        this.f1589b[i3].o();
                    }
                } else if (layoutParams.e.f1599a.size() != 1) {
                    layoutParams.e.o();
                } else {
                    return;
                }
                removeAndRecycleView(childAt, sVar);
            } else {
                return;
            }
        }
    }

    private boolean c(RecyclerView.x xVar, b bVar) {
        int i;
        if (this.o) {
            i = h(xVar.b());
        } else {
            i = g(xVar.b());
        }
        bVar.f1595a = i;
        bVar.f1596b = Integer.MIN_VALUE;
        return true;
    }

    public int[] a(int[] iArr) {
        if (iArr == null) {
            iArr = new int[this.f1588a];
        } else if (iArr.length < this.f1588a) {
            throw new IllegalArgumentException("Provided int[]'s size must be more than or equal to span count. Expected:" + this.f1588a + ", array size:" + iArr.length);
        }
        for (int i = 0; i < this.f1588a; i++) {
            iArr[i] = this.f1589b[i].d();
        }
        return iArr;
    }

    void c(int i) {
        this.f = i / this.f1588a;
        this.r = View.MeasureSpec.makeMeasureSpec(i, this.f1591d.e());
    }

    private void a(View view, LayoutParams layoutParams, boolean z2) {
        if (layoutParams.f) {
            if (this.e == 1) {
                a(view, this.r, RecyclerView.m.getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom(), ((ViewGroup.MarginLayoutParams) layoutParams).height, true), z2);
            } else {
                a(view, RecyclerView.m.getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight(), ((ViewGroup.MarginLayoutParams) layoutParams).width, true), this.r, z2);
            }
        } else if (this.e == 1) {
            a(view, RecyclerView.m.getChildMeasureSpec(this.f, getWidthMode(), 0, ((ViewGroup.MarginLayoutParams) layoutParams).width, false), RecyclerView.m.getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom(), ((ViewGroup.MarginLayoutParams) layoutParams).height, true), z2);
        } else {
            a(view, RecyclerView.m.getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight(), ((ViewGroup.MarginLayoutParams) layoutParams).width, true), RecyclerView.m.getChildMeasureSpec(this.f, getHeightMode(), 0, ((ViewGroup.MarginLayoutParams) layoutParams).height, false), z2);
        }
    }

    public int[] c(int[] iArr) {
        if (iArr == null) {
            iArr = new int[this.f1588a];
        } else if (iArr.length < this.f1588a) {
            throw new IllegalArgumentException("Provided int[]'s size must be more than or equal to span count. Expected:" + this.f1588a + ", array size:" + iArr.length);
        }
        for (int i = 0; i < this.f1588a; i++) {
            iArr[i] = this.f1589b[i].g();
        }
        return iArr;
    }

    View c(boolean z2) {
        int g = this.f1590c.g();
        int b2 = this.f1590c.b();
        int childCount = getChildCount();
        View view = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int d2 = this.f1590c.d(childAt);
            if (this.f1590c.a(childAt) > g && d2 < b2) {
                if (d2 >= g || !z2) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    private void a(View view, int i, int i2, boolean z2) {
        boolean z3;
        calculateItemDecorationsForChild(view, this.s);
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
        Rect rect = this.s;
        int b2 = b(i, i3 + rect.left, ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + rect.right);
        int i4 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
        Rect rect2 = this.s;
        int b3 = b(i2, i4 + rect2.top, ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + rect2.bottom);
        if (z2) {
            z3 = shouldReMeasureChild(view, b2, b3, layoutParams);
        } else {
            z3 = shouldMeasureChild(view, b2, b3, layoutParams);
        }
        if (z3) {
            view.measure(b2, b3);
        }
    }

    private void a(RecyclerView.s sVar, RecyclerView.x xVar, boolean z2) {
        int b2;
        int i = i(Integer.MIN_VALUE);
        if (i != Integer.MIN_VALUE && (b2 = this.f1590c.b() - i) > 0) {
            int i2 = b2 - (-scrollBy(-b2, sVar, xVar));
            if (z2 && i2 > 0) {
                this.f1590c.a(i2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0045 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(int r7, int r8, int r9) {
        /*
            r6 = this;
            boolean r0 = r6.i
            if (r0 == 0) goto L_0x0009
            int r0 = r6.l()
            goto L_0x000d
        L_0x0009:
            int r0 = r6.j()
        L_0x000d:
            r1 = 8
            if (r9 != r1) goto L_0x001b
            if (r7 >= r8) goto L_0x0016
            int r2 = r8 + 1
            goto L_0x001d
        L_0x0016:
            int r2 = r7 + 1
            r3 = r2
            r2 = r8
            goto L_0x001f
        L_0x001b:
            int r2 = r7 + r8
        L_0x001d:
            r3 = r2
            r2 = r7
        L_0x001f:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r4 = r6.m
            r4.e(r2)
            r4 = 1
            if (r9 == r4) goto L_0x003e
            r5 = 2
            if (r9 == r5) goto L_0x0038
            if (r9 == r1) goto L_0x002d
            goto L_0x0043
        L_0x002d:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r9 = r6.m
            r9.b(r7, r4)
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r7 = r6.m
            r7.a(r8, r4)
            goto L_0x0043
        L_0x0038:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r9 = r6.m
            r9.b(r7, r8)
            goto L_0x0043
        L_0x003e:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r9 = r6.m
            r9.a(r7, r8)
        L_0x0043:
            if (r3 > r0) goto L_0x0046
            return
        L_0x0046:
            boolean r7 = r6.i
            if (r7 == 0) goto L_0x004f
            int r7 = r6.j()
            goto L_0x0053
        L_0x004f:
            int r7 = r6.l()
        L_0x0053:
            if (r2 > r7) goto L_0x0058
            r6.requestLayout()
        L_0x0058:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.a(int, int, int):void");
    }

    private int a(RecyclerView.s sVar, p pVar, RecyclerView.x xVar) {
        int i;
        int i2;
        int i3;
        c cVar;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z2;
        int i8;
        int i9;
        boolean z3 = false;
        this.j.set(0, this.f1588a, true);
        if (this.g.i) {
            i = pVar.e == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
        } else if (pVar.e == 1) {
            i = pVar.g + pVar.f1750b;
        } else {
            i = pVar.f - pVar.f1750b;
        }
        a(pVar.e, i);
        if (this.i) {
            i2 = this.f1590c.b();
        } else {
            i2 = this.f1590c.g();
        }
        boolean z4 = false;
        while (pVar.a(xVar) && (this.g.i || !this.j.isEmpty())) {
            View a2 = pVar.a(sVar);
            LayoutParams layoutParams = (LayoutParams) a2.getLayoutParams();
            int d2 = layoutParams.d();
            int d3 = this.m.d(d2);
            boolean z5 = d3 == -1;
            if (z5) {
                if (layoutParams.f) {
                    c[] cVarArr = this.f1589b;
                    char c2 = z3 ? 1 : 0;
                    char c3 = z3 ? 1 : 0;
                    cVar = cVarArr[c2];
                } else {
                    cVar = a(pVar);
                }
                this.m.a(d2, cVar);
            } else {
                cVar = this.f1589b[d3];
            }
            layoutParams.e = cVar;
            if (pVar.e == 1) {
                addView(a2);
            } else {
                int i10 = z3 ? 1 : 0;
                int i11 = z3 ? 1 : 0;
                addView(a2, i10);
            }
            a(a2, layoutParams, z3);
            if (pVar.e == 1) {
                if (layoutParams.f) {
                    i9 = i(i2);
                } else {
                    i9 = cVar.a(i2);
                }
                i4 = this.f1590c.b(a2) + i9;
                if (z5 && layoutParams.f) {
                    LazySpanLookup.FullSpanItem e = e(i9);
                    e.p0 = -1;
                    e.o0 = d2;
                    this.m.a(e);
                }
                i5 = i9;
            } else {
                if (layoutParams.f) {
                    i8 = l(i2);
                } else {
                    i8 = cVar.b(i2);
                }
                i5 = i8 - this.f1590c.b(a2);
                if (z5 && layoutParams.f) {
                    LazySpanLookup.FullSpanItem f = f(i8);
                    f.p0 = 1;
                    f.o0 = d2;
                    this.m.a(f);
                }
                i4 = i8;
            }
            if (layoutParams.f && pVar.f1752d == -1) {
                if (z5) {
                    this.u = true;
                } else {
                    if (pVar.e == 1) {
                        z2 = f();
                    } else {
                        z2 = g();
                    }
                    if (!z2) {
                        LazySpanLookup.FullSpanItem c4 = this.m.c(d2);
                        if (c4 != null) {
                            c4.r0 = true;
                        }
                        this.u = true;
                    }
                }
            }
            a(a2, layoutParams, pVar);
            if (!isLayoutRTL() || this.e != 1) {
                int g = layoutParams.f ? this.f1591d.g() : (cVar.e * this.f) + this.f1591d.g();
                i6 = this.f1591d.b(a2) + g;
                i7 = g;
            } else {
                int b2 = layoutParams.f ? this.f1591d.b() : this.f1591d.b() - (((this.f1588a - 1) - cVar.e) * this.f);
                i7 = b2 - this.f1591d.b(a2);
                i6 = b2;
            }
            if (this.e == 1) {
                layoutDecoratedWithMargins(a2, i7, i5, i6, i4);
            } else {
                layoutDecoratedWithMargins(a2, i5, i7, i4, i6);
            }
            if (layoutParams.f) {
                a(this.g.e, i);
            } else {
                a(cVar, this.g.e, i);
            }
            a(sVar, this.g);
            if (this.g.h && a2.hasFocusable()) {
                if (layoutParams.f) {
                    this.j.clear();
                } else {
                    this.j.set(cVar.e, false);
                    z4 = true;
                    z3 = false;
                }
            }
            z4 = true;
            z3 = false;
        }
        if (!z4) {
            a(sVar, this.g);
        }
        if (this.g.e == -1) {
            i3 = this.f1590c.g() - l(this.f1590c.g());
        } else {
            i3 = i(this.f1590c.b()) - this.f1590c.b();
        }
        if (i3 > 0) {
            return Math.min(pVar.f1750b, i3);
        }
        return 0;
    }

    private void a(View view, LayoutParams layoutParams, p pVar) {
        if (pVar.e == 1) {
            if (layoutParams.f) {
                a(view);
            } else {
                layoutParams.e.a(view);
            }
        } else if (layoutParams.f) {
            b(view);
        } else {
            layoutParams.e.c(view);
        }
    }

    private void a(RecyclerView.s sVar, p pVar) {
        int i;
        int i2;
        if (pVar.f1749a && !pVar.i) {
            if (pVar.f1750b == 0) {
                if (pVar.e == -1) {
                    a(sVar, pVar.g);
                } else {
                    b(sVar, pVar.f);
                }
            } else if (pVar.e == -1) {
                int i3 = pVar.f;
                int j = i3 - j(i3);
                if (j < 0) {
                    i2 = pVar.g;
                } else {
                    i2 = pVar.g - Math.min(j, pVar.f1750b);
                }
                a(sVar, i2);
            } else {
                int k = k(pVar.g) - pVar.g;
                if (k < 0) {
                    i = pVar.f;
                } else {
                    i = Math.min(k, pVar.f1750b) + pVar.f;
                }
                b(sVar, i);
            }
        }
    }

    private void a(View view) {
        for (int i = this.f1588a - 1; i >= 0; i--) {
            this.f1589b[i].a(view);
        }
    }

    private void a(int i, int i2) {
        for (int i3 = 0; i3 < this.f1588a; i3++) {
            if (!this.f1589b[i3].f1599a.isEmpty()) {
                a(this.f1589b[i3], i, i2);
            }
        }
    }

    private void a(c cVar, int i, int i2) {
        int j = cVar.j();
        if (i == -1) {
            if (cVar.l() + j <= i2) {
                this.j.set(cVar.e, false);
            }
        } else if (cVar.k() - j >= i2) {
            this.j.set(cVar.e, false);
        }
    }

    private void a(RecyclerView.s sVar, int i) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (this.f1590c.d(childAt) >= i && this.f1590c.f(childAt) >= i) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.f) {
                    for (int i2 = 0; i2 < this.f1588a; i2++) {
                        if (this.f1589b[i2].f1599a.size() == 1) {
                            return;
                        }
                    }
                    for (int i3 = 0; i3 < this.f1588a; i3++) {
                        this.f1589b[i3].n();
                    }
                } else if (layoutParams.e.f1599a.size() != 1) {
                    layoutParams.e.n();
                } else {
                    return;
                }
                removeAndRecycleView(childAt, sVar);
            } else {
                return;
            }
        }
    }

    private c a(p pVar) {
        int i;
        int i2;
        int i3 = -1;
        if (m(pVar.e)) {
            i2 = this.f1588a - 1;
            i = -1;
        } else {
            i2 = 0;
            i3 = this.f1588a;
            i = 1;
        }
        c cVar = null;
        if (pVar.e == 1) {
            int i4 = Integer.MAX_VALUE;
            int g = this.f1590c.g();
            while (i2 != i3) {
                c cVar2 = this.f1589b[i2];
                int a2 = cVar2.a(g);
                if (a2 < i4) {
                    cVar = cVar2;
                    i4 = a2;
                }
                i2 += i;
            }
            return cVar;
        }
        int i5 = Integer.MIN_VALUE;
        int b2 = this.f1590c.b();
        while (i2 != i3) {
            c cVar3 = this.f1589b[i2];
            int b3 = cVar3.b(b2);
            if (b3 > i5) {
                cVar = cVar3;
                i5 = b3;
            }
            i2 += i;
        }
        return cVar;
    }

    void a(int i, RecyclerView.x xVar) {
        int i2;
        int i3;
        if (i > 0) {
            i3 = l();
            i2 = 1;
        } else {
            i3 = j();
            i2 = -1;
        }
        this.g.f1749a = true;
        b(i3, xVar);
        n(i2);
        p pVar = this.g;
        pVar.f1751c = i3 + pVar.f1752d;
        pVar.f1750b = Math.abs(i);
    }
}
