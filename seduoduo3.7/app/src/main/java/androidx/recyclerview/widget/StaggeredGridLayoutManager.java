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
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;

/* loaded from: classes.dex */
public class StaggeredGridLayoutManager extends RecyclerView.LayoutManager implements RecyclerView.SmoothScroller.ScrollVectorProvider {

    /* renamed from: B */
    public BitSet f5447B;

    /* renamed from: G */
    public boolean f5452G;

    /* renamed from: H */
    public boolean f5453H;

    /* renamed from: I */
    public SavedState f5454I;

    /* renamed from: J */
    public int f5455J;

    /* renamed from: O */
    public int[] f5460O;

    /* renamed from: t */
    public Span[] f5463t;
    @NonNull

    /* renamed from: u */
    public OrientationHelper f5464u;
    @NonNull

    /* renamed from: v */
    public OrientationHelper f5465v;

    /* renamed from: w */
    public int f5466w;

    /* renamed from: x */
    public int f5467x;

    /* renamed from: s */
    public int f5462s = -1;

    /* renamed from: z */
    public boolean f5469z = false;

    /* renamed from: A */
    public boolean f5446A = false;

    /* renamed from: C */
    public int f5448C = -1;

    /* renamed from: D */
    public int f5449D = Integer.MIN_VALUE;

    /* renamed from: E */
    public LazySpanLookup f5450E = new LazySpanLookup();

    /* renamed from: F */
    public int f5451F = 2;

    /* renamed from: K */
    public final Rect f5456K = new Rect();

    /* renamed from: L */
    public final AnchorInfo f5457L = new AnchorInfo();

    /* renamed from: M */
    public boolean f5458M = false;

    /* renamed from: N */
    public boolean f5459N = true;

    /* renamed from: P */
    public final Runnable f5461P = new Runnable() { // from class: androidx.recyclerview.widget.StaggeredGridLayoutManager.1
        @Override // java.lang.Runnable
        public void run() {
            StaggeredGridLayoutManager.this.m37139G();
        }
    };
    @NonNull

    /* renamed from: y */
    public final LayoutState f5468y = new LayoutState();

    /* loaded from: classes.dex */
    public static class LayoutParams extends RecyclerView.LayoutParams {

        /* renamed from: e */
        public Span f5476e;

        /* renamed from: f */
        public boolean f5477f;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        /* renamed from: a */
        public void m37042a(boolean z) {
            this.f5477f = z;
        }

        /* renamed from: e */
        public final int m37041e() {
            Span span = this.f5476e;
            if (span == null) {
                return -1;
            }
            return span.f5498e;
        }

        /* renamed from: f */
        public boolean m37040f() {
            return this.f5477f;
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
    }

    @SuppressLint({"BanParcelableUsage"})
    /* loaded from: classes.dex */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: androidx.recyclerview.widget.StaggeredGridLayoutManager.SavedState.1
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
        public int f5484a;

        /* renamed from: b */
        public int f5485b;

        /* renamed from: c */
        public int f5486c;

        /* renamed from: d */
        public int[] f5487d;

        /* renamed from: e */
        public int f5488e;

        /* renamed from: f */
        public int[] f5489f;

        /* renamed from: g */
        public List<LazySpanLookup.FullSpanItem> f5490g;

        /* renamed from: h */
        public boolean f5491h;

        /* renamed from: i */
        public boolean f5492i;

        /* renamed from: j */
        public boolean f5493j;

        public SavedState() {
        }

        /* renamed from: a */
        public void m37023a() {
            this.f5487d = null;
            this.f5486c = 0;
            this.f5484a = -1;
            this.f5485b = -1;
        }

        /* renamed from: b */
        public void m37022b() {
            this.f5487d = null;
            this.f5486c = 0;
            this.f5488e = 0;
            this.f5489f = null;
            this.f5490g = null;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f5484a);
            parcel.writeInt(this.f5485b);
            parcel.writeInt(this.f5486c);
            if (this.f5486c > 0) {
                parcel.writeIntArray(this.f5487d);
            }
            parcel.writeInt(this.f5488e);
            if (this.f5488e > 0) {
                parcel.writeIntArray(this.f5489f);
            }
            parcel.writeInt(this.f5491h ? 1 : 0);
            parcel.writeInt(this.f5492i ? 1 : 0);
            parcel.writeInt(this.f5493j ? 1 : 0);
            parcel.writeList(this.f5490g);
        }

        public SavedState(Parcel parcel) {
            this.f5484a = parcel.readInt();
            this.f5485b = parcel.readInt();
            this.f5486c = parcel.readInt();
            int i = this.f5486c;
            if (i > 0) {
                this.f5487d = new int[i];
                parcel.readIntArray(this.f5487d);
            }
            this.f5488e = parcel.readInt();
            int i2 = this.f5488e;
            if (i2 > 0) {
                this.f5489f = new int[i2];
                parcel.readIntArray(this.f5489f);
            }
            boolean z = false;
            this.f5491h = parcel.readInt() == 1;
            this.f5492i = parcel.readInt() == 1;
            this.f5493j = parcel.readInt() == 1 ? true : z;
            this.f5490g = parcel.readArrayList(LazySpanLookup.FullSpanItem.class.getClassLoader());
        }

        public SavedState(SavedState savedState) {
            this.f5486c = savedState.f5486c;
            this.f5484a = savedState.f5484a;
            this.f5485b = savedState.f5485b;
            this.f5487d = savedState.f5487d;
            this.f5488e = savedState.f5488e;
            this.f5489f = savedState.f5489f;
            this.f5491h = savedState.f5491h;
            this.f5492i = savedState.f5492i;
            this.f5493j = savedState.f5493j;
            this.f5490g = savedState.f5490g;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class Span {

        /* renamed from: a */
        public ArrayList<View> f5494a = new ArrayList<>();

        /* renamed from: b */
        public int f5495b = Integer.MIN_VALUE;

        /* renamed from: c */
        public int f5496c = Integer.MIN_VALUE;

        /* renamed from: d */
        public int f5497d = 0;

        /* renamed from: e */
        public final int f5498e;

        public Span(int i) {
            this.f5498e = i;
        }

        /* renamed from: a */
        public int m37020a(int i) {
            int i2 = this.f5496c;
            if (i2 != Integer.MIN_VALUE) {
                return i2;
            }
            if (this.f5494a.size() == 0) {
                return i;
            }
            m37021a();
            return this.f5496c;
        }

        /* renamed from: b */
        public int m37013b(int i) {
            int i2 = this.f5495b;
            if (i2 != Integer.MIN_VALUE) {
                return i2;
            }
            if (this.f5494a.size() == 0) {
                return i;
            }
            m37014b();
            return this.f5495b;
        }

        /* renamed from: c */
        public void m37008c(View view) {
            LayoutParams b = m37011b(view);
            b.f5476e = this;
            this.f5494a.add(0, view);
            this.f5495b = Integer.MIN_VALUE;
            if (this.f5494a.size() == 1) {
                this.f5496c = Integer.MIN_VALUE;
            }
            if (b.m37287c() || b.m37288b()) {
                this.f5497d += StaggeredGridLayoutManager.this.f5464u.mo37607b(view);
            }
        }

        /* renamed from: d */
        public void m37006d(int i) {
            this.f5495b = i;
            this.f5496c = i;
        }

        /* renamed from: e */
        public int m37005e() {
            if (StaggeredGridLayoutManager.this.f5469z) {
                return m37012b(0, this.f5494a.size(), true);
            }
            return m37012b(this.f5494a.size() - 1, -1, true);
        }

        /* renamed from: f */
        public int m37004f() {
            if (StaggeredGridLayoutManager.this.f5469z) {
                return m37018a(0, this.f5494a.size(), true);
            }
            return m37018a(this.f5494a.size() - 1, -1, true);
        }

        /* renamed from: g */
        public int m37003g() {
            return this.f5497d;
        }

        /* renamed from: h */
        public int m37002h() {
            int i = this.f5496c;
            if (i != Integer.MIN_VALUE) {
                return i;
            }
            m37021a();
            return this.f5496c;
        }

        /* renamed from: i */
        public int m37001i() {
            int i = this.f5495b;
            if (i != Integer.MIN_VALUE) {
                return i;
            }
            m37014b();
            return this.f5495b;
        }

        /* renamed from: j */
        public void m37000j() {
            this.f5495b = Integer.MIN_VALUE;
            this.f5496c = Integer.MIN_VALUE;
        }

        /* renamed from: k */
        public void m36999k() {
            int size = this.f5494a.size();
            View remove = this.f5494a.remove(size - 1);
            LayoutParams b = m37011b(remove);
            b.f5476e = null;
            if (b.m37287c() || b.m37288b()) {
                this.f5497d -= StaggeredGridLayoutManager.this.f5464u.mo37607b(remove);
            }
            if (size == 1) {
                this.f5495b = Integer.MIN_VALUE;
            }
            this.f5496c = Integer.MIN_VALUE;
        }

        /* renamed from: l */
        public void m36998l() {
            View remove = this.f5494a.remove(0);
            LayoutParams b = m37011b(remove);
            b.f5476e = null;
            if (this.f5494a.size() == 0) {
                this.f5496c = Integer.MIN_VALUE;
            }
            if (b.m37287c() || b.m37288b()) {
                this.f5497d -= StaggeredGridLayoutManager.this.f5464u.mo37607b(remove);
            }
            this.f5495b = Integer.MIN_VALUE;
        }

        /* renamed from: d */
        public int m37007d() {
            if (StaggeredGridLayoutManager.this.f5469z) {
                return m37018a(this.f5494a.size() - 1, -1, true);
            }
            return m37018a(0, this.f5494a.size(), true);
        }

        /* renamed from: a */
        public void m37021a() {
            LazySpanLookup.FullSpanItem c;
            ArrayList<View> arrayList = this.f5494a;
            View view = arrayList.get(arrayList.size() - 1);
            LayoutParams b = m37011b(view);
            this.f5496c = StaggeredGridLayoutManager.this.f5464u.mo37609a(view);
            if (b.f5477f && (c = StaggeredGridLayoutManager.this.f5450E.m37031c(b.m37289a())) != null && c.f5481b == 1) {
                this.f5496c += c.m37024a(this.f5498e);
            }
        }

        /* renamed from: b */
        public void m37014b() {
            LazySpanLookup.FullSpanItem c;
            View view = this.f5494a.get(0);
            LayoutParams b = m37011b(view);
            this.f5495b = StaggeredGridLayoutManager.this.f5464u.mo37603d(view);
            if (b.f5477f && (c = StaggeredGridLayoutManager.this.f5450E.m37031c(b.m37289a())) != null && c.f5481b == -1) {
                this.f5495b -= c.m37024a(this.f5498e);
            }
        }

        /* renamed from: c */
        public void m37010c() {
            this.f5494a.clear();
            m37000j();
            this.f5497d = 0;
        }

        /* renamed from: c */
        public void m37009c(int i) {
            int i2 = this.f5495b;
            if (i2 != Integer.MIN_VALUE) {
                this.f5495b = i2 + i;
            }
            int i3 = this.f5496c;
            if (i3 != Integer.MIN_VALUE) {
                this.f5496c = i3 + i;
            }
        }

        /* renamed from: a */
        public void m37016a(View view) {
            LayoutParams b = m37011b(view);
            b.f5476e = this;
            this.f5494a.add(view);
            this.f5496c = Integer.MIN_VALUE;
            if (this.f5494a.size() == 1) {
                this.f5495b = Integer.MIN_VALUE;
            }
            if (b.m37287c() || b.m37288b()) {
                this.f5497d += StaggeredGridLayoutManager.this.f5464u.mo37607b(view);
            }
        }

        /* renamed from: b */
        public LayoutParams m37011b(View view) {
            return (LayoutParams) view.getLayoutParams();
        }

        /* renamed from: b */
        public int m37012b(int i, int i2, boolean z) {
            return m37017a(i, i2, z, true, false);
        }

        /* renamed from: a */
        public void m37015a(boolean z, int i) {
            int i2;
            if (z) {
                i2 = m37020a(Integer.MIN_VALUE);
            } else {
                i2 = m37013b(Integer.MIN_VALUE);
            }
            m37010c();
            if (i2 != Integer.MIN_VALUE) {
                if (z && i2 < StaggeredGridLayoutManager.this.f5464u.mo37608b()) {
                    return;
                }
                if (z || i2 <= StaggeredGridLayoutManager.this.f5464u.mo37600f()) {
                    if (i != Integer.MIN_VALUE) {
                        i2 += i;
                    }
                    this.f5496c = i2;
                    this.f5495b = i2;
                }
            }
        }

        /* renamed from: a */
        public int m37017a(int i, int i2, boolean z, boolean z2, boolean z3) {
            int f = StaggeredGridLayoutManager.this.f5464u.mo37600f();
            int b = StaggeredGridLayoutManager.this.f5464u.mo37608b();
            int i3 = i2 > i ? 1 : -1;
            while (i != i2) {
                View view = this.f5494a.get(i);
                int d = StaggeredGridLayoutManager.this.f5464u.mo37603d(view);
                int a = StaggeredGridLayoutManager.this.f5464u.mo37609a(view);
                boolean z4 = false;
                boolean z5 = !z3 ? d < b : d <= b;
                if (!z3 ? a > f : a >= f) {
                    z4 = true;
                }
                if (z5 && z4) {
                    if (!z || !z2) {
                        if (z2) {
                            return StaggeredGridLayoutManager.this.m37306l(view);
                        }
                        if (d < f || a > b) {
                            return StaggeredGridLayoutManager.this.m37306l(view);
                        }
                    } else if (d >= f && a <= b) {
                        return StaggeredGridLayoutManager.this.m37306l(view);
                    }
                }
                i += i3;
            }
            return -1;
        }

        /* renamed from: a */
        public int m37018a(int i, int i2, boolean z) {
            return m37017a(i, i2, false, false, z);
        }

        /* renamed from: a */
        public View m37019a(int i, int i2) {
            View view = null;
            if (i2 != -1) {
                int size = this.f5494a.size() - 1;
                while (size >= 0) {
                    View view2 = this.f5494a.get(size);
                    StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager.f5469z && staggeredGridLayoutManager.m37306l(view2) >= i) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager2.f5469z && staggeredGridLayoutManager2.m37306l(view2) <= i) || !view2.hasFocusable()) {
                        break;
                    }
                    size--;
                    view = view2;
                }
            } else {
                int size2 = this.f5494a.size();
                int i3 = 0;
                while (i3 < size2) {
                    View view3 = this.f5494a.get(i3);
                    StaggeredGridLayoutManager staggeredGridLayoutManager3 = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager3.f5469z && staggeredGridLayoutManager3.m37306l(view3) <= i) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager4 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager4.f5469z && staggeredGridLayoutManager4.m37306l(view3) >= i) || !view3.hasFocusable()) {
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
        RecyclerView.LayoutManager.Properties a = RecyclerView.LayoutManager.m37379a(context, attributeSet, i, i2);
        m37050v(a.f5373a);
        m37049w(a.f5374b);
        m37080c(a.f5375c);
        m37138H();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: D */
    public boolean mo37142D() {
        return this.f5454I == null;
    }

    /* renamed from: E */
    public boolean m37141E() {
        int a = this.f5463t[0].m37020a(Integer.MIN_VALUE);
        for (int i = 1; i < this.f5462s; i++) {
            if (this.f5463t[i].m37020a(Integer.MIN_VALUE) != a) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: F */
    public boolean m37140F() {
        int b = this.f5463t[0].m37013b(Integer.MIN_VALUE);
        for (int i = 1; i < this.f5462s; i++) {
            if (this.f5463t[i].m37013b(Integer.MIN_VALUE) != b) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: G */
    public boolean m37139G() {
        int i;
        int i2;
        if (m37324e() == 0 || this.f5451F == 0 || !m37294u()) {
            return false;
        }
        if (this.f5446A) {
            i2 = m37135K();
            i = m37136J();
        } else {
            i2 = m37136J();
            i = m37135K();
        }
        if (i2 == 0 && m37133M() != null) {
            this.f5450E.m37039a();
            m37389A();
            m37291z();
            return true;
        } else if (!this.f5458M) {
            return false;
        } else {
            int i3 = this.f5446A ? -1 : 1;
            int i4 = i + 1;
            LazySpanLookup.FullSpanItem a = this.f5450E.m37036a(i2, i4, i3, true);
            if (a == null) {
                this.f5458M = false;
                this.f5450E.m37033b(i4);
                return false;
            }
            LazySpanLookup.FullSpanItem a2 = this.f5450E.m37036a(i2, a.f5480a, i3 * (-1), true);
            if (a2 == null) {
                this.f5450E.m37033b(a.f5480a);
            } else {
                this.f5450E.m37033b(a2.f5480a + 1);
            }
            m37389A();
            m37291z();
            return true;
        }
    }

    /* renamed from: H */
    public final void m37138H() {
        this.f5464u = OrientationHelper.m37615a(this, this.f5466w);
        this.f5465v = OrientationHelper.m37615a(this, 1 - this.f5466w);
    }

    /* renamed from: I */
    public int m37137I() {
        View a = this.f5446A ? m37099a(true) : m37088b(true);
        if (a == null) {
            return -1;
        }
        return m37306l(a);
    }

    /* renamed from: J */
    public int m37136J() {
        if (m37324e() == 0) {
            return 0;
        }
        return m37306l(m37330d(0));
    }

    /* renamed from: K */
    public int m37135K() {
        int e = m37324e();
        if (e == 0) {
            return 0;
        }
        return m37306l(m37330d(e - 1));
    }

    /* renamed from: L */
    public int m37134L() {
        return this.f5462s;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0074, code lost:
        if (r10 == r11) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0086, code lost:
        if (r10 == r11) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0088, code lost:
        r10 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x008a, code lost:
        r10 = false;
     */
    /* renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View m37133M() {
        /*
            r12 = this;
            int r0 = r12.m37324e()
            r1 = 1
            int r0 = r0 - r1
            java.util.BitSet r2 = new java.util.BitSet
            int r3 = r12.f5462s
            r2.<init>(r3)
            int r3 = r12.f5462s
            r4 = 0
            r2.set(r4, r3, r1)
            int r3 = r12.f5466w
            r5 = -1
            if (r3 != r1) goto L20
            boolean r3 = r12.m37131O()
            if (r3 == 0) goto L20
            r3 = 1
            goto L21
        L20:
            r3 = -1
        L21:
            boolean r6 = r12.f5446A
            if (r6 == 0) goto L27
            r6 = -1
            goto L2b
        L27:
            int r0 = r0 + 1
            r6 = r0
            r0 = 0
        L2b:
            if (r0 >= r6) goto L2e
            r5 = 1
        L2e:
            if (r0 == r6) goto Lab
            android.view.View r7 = r12.m37330d(r0)
            android.view.ViewGroup$LayoutParams r8 = r7.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams r8 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams) r8
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span r9 = r8.f5476e
            int r9 = r9.f5498e
            boolean r9 = r2.get(r9)
            if (r9 == 0) goto L54
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span r9 = r8.f5476e
            boolean r9 = r12.m37102a(r9)
            if (r9 == 0) goto L4d
            return r7
        L4d:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span r9 = r8.f5476e
            int r9 = r9.f5498e
            r2.clear(r9)
        L54:
            boolean r9 = r8.f5477f
            if (r9 == 0) goto L59
            goto La9
        L59:
            int r9 = r0 + r5
            if (r9 == r6) goto La9
            android.view.View r9 = r12.m37330d(r9)
            boolean r10 = r12.f5446A
            if (r10 == 0) goto L77
            androidx.recyclerview.widget.OrientationHelper r10 = r12.f5464u
            int r10 = r10.mo37609a(r7)
            androidx.recyclerview.widget.OrientationHelper r11 = r12.f5464u
            int r11 = r11.mo37609a(r9)
            if (r10 >= r11) goto L74
            return r7
        L74:
            if (r10 != r11) goto L8a
            goto L88
        L77:
            androidx.recyclerview.widget.OrientationHelper r10 = r12.f5464u
            int r10 = r10.mo37603d(r7)
            androidx.recyclerview.widget.OrientationHelper r11 = r12.f5464u
            int r11 = r11.mo37603d(r9)
            if (r10 <= r11) goto L86
            return r7
        L86:
            if (r10 != r11) goto L8a
        L88:
            r10 = 1
            goto L8b
        L8a:
            r10 = 0
        L8b:
            if (r10 == 0) goto La9
            android.view.ViewGroup$LayoutParams r9 = r9.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams r9 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams) r9
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span r8 = r8.f5476e
            int r8 = r8.f5498e
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span r9 = r9.f5476e
            int r9 = r9.f5498e
            int r8 = r8 - r9
            if (r8 >= 0) goto La0
            r8 = 1
            goto La1
        La0:
            r8 = 0
        La1:
            if (r3 >= 0) goto La5
            r9 = 1
            goto La6
        La5:
            r9 = 0
        La6:
            if (r8 == r9) goto La9
            return r7
        La9:
            int r0 = r0 + r5
            goto L2e
        Lab:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.m37133M():android.view.View");
    }

    /* renamed from: N */
    public void m37132N() {
        this.f5450E.m37039a();
        m37291z();
    }

    /* renamed from: O */
    public boolean m37131O() {
        return m37309k() == 1;
    }

    /* renamed from: P */
    public final void m37130P() {
        if (this.f5465v.mo37604d() != 1073741824) {
            int e = m37324e();
            float f = 0.0f;
            for (int i = 0; i < e; i++) {
                View d = m37330d(i);
                float b = this.f5465v.mo37607b(d);
                if (b >= f) {
                    if (((LayoutParams) d.getLayoutParams()).m37040f()) {
                        b = (b * 1.0f) / this.f5462s;
                    }
                    f = Math.max(f, b);
                }
            }
            int i2 = this.f5467x;
            int round = Math.round(f * this.f5462s);
            if (this.f5465v.mo37604d() == Integer.MIN_VALUE) {
                round = Math.min(round, this.f5465v.mo37598g());
            }
            m37048x(round);
            if (this.f5467x != i2) {
                for (int i3 = 0; i3 < e; i3++) {
                    View d2 = m37330d(i3);
                    LayoutParams layoutParams = (LayoutParams) d2.getLayoutParams();
                    if (!layoutParams.f5477f) {
                        if (!m37131O() || this.f5466w != 1) {
                            int i4 = layoutParams.f5476e.f5498e;
                            int i5 = this.f5467x * i4;
                            int i6 = i4 * i2;
                            if (this.f5466w == 1) {
                                d2.offsetLeftAndRight(i5 - i6);
                            } else {
                                d2.offsetTopAndBottom(i5 - i6);
                            }
                        } else {
                            int i7 = this.f5462s;
                            int i8 = layoutParams.f5476e.f5498e;
                            d2.offsetLeftAndRight(((-((i7 - 1) - i8)) * this.f5467x) - ((-((i7 - 1) - i8)) * i2));
                        }
                    }
                }
            }
        }
    }

    /* renamed from: Q */
    public final void m37129Q() {
        if (this.f5466w == 1 || !m37131O()) {
            this.f5446A = this.f5469z;
        } else {
            this.f5446A = !this.f5469z;
        }
    }

    /* renamed from: a */
    public final boolean m37102a(Span span) {
        if (this.f5446A) {
            if (span.m37002h() < this.f5464u.mo37608b()) {
                ArrayList<View> arrayList = span.f5494a;
                return !span.m37011b(arrayList.get(arrayList.size() - 1)).f5477f;
            }
        } else if (span.m37001i() > this.f5464u.mo37600f()) {
            return !span.m37011b(span.f5494a.get(0)).f5477f;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: b */
    public void mo37089b(RecyclerView recyclerView, RecyclerView.Recycler recycler) {
        super.mo37089b(recyclerView, recycler);
        m37350a(this.f5461P);
        for (int i = 0; i < this.f5462s; i++) {
            this.f5463t[i].m37010c();
        }
        recyclerView.requestLayout();
    }

    /* renamed from: c */
    public void m37080c(boolean z) {
        mo37100a((String) null);
        SavedState savedState = this.f5454I;
        if (!(savedState == null || savedState.f5491h == z)) {
            savedState.f5491h = z;
        }
        this.f5469z = z;
        m37291z();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: d */
    public int mo37078d(RecyclerView.State state) {
        return m37069h(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: e */
    public void mo31595e(RecyclerView.Recycler recycler, RecyclerView.State state) {
        m37084c(recycler, state, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: f */
    public int mo37072f(RecyclerView.State state) {
        return m37065j(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: g */
    public void mo37071g(int i) {
        if (i == 0) {
            m37139G();
        }
    }

    /* renamed from: h */
    public final int m37069h(RecyclerView.State state) {
        if (m37324e() == 0) {
            return 0;
        }
        return ScrollbarHelper.m37183a(state, this.f5464u, m37088b(!this.f5459N), m37099a(!this.f5459N), this, this.f5459N);
    }

    /* renamed from: i */
    public final int m37067i(RecyclerView.State state) {
        if (m37324e() == 0) {
            return 0;
        }
        return ScrollbarHelper.m37182a(state, this.f5464u, m37088b(!this.f5459N), m37099a(!this.f5459N), this, this.f5459N, this.f5446A);
    }

    /* renamed from: j */
    public final int m37065j(RecyclerView.State state) {
        if (m37324e() == 0) {
            return 0;
        }
        return ScrollbarHelper.m37181b(state, this.f5464u, m37088b(!this.f5459N), m37099a(!this.f5459N), this, this.f5459N);
    }

    /* renamed from: k */
    public final int m37064k(int i) {
        return i != 1 ? i != 2 ? i != 17 ? i != 33 ? i != 66 ? (i == 130 && this.f5466w == 1) ? 1 : Integer.MIN_VALUE : this.f5466w == 0 ? 1 : Integer.MIN_VALUE : this.f5466w == 1 ? -1 : Integer.MIN_VALUE : this.f5466w == 0 ? -1 : Integer.MIN_VALUE : (this.f5466w != 1 && m37131O()) ? -1 : 1 : (this.f5466w != 1 && m37131O()) ? 1 : -1;
    }

    /* renamed from: l */
    public final LazySpanLookup.FullSpanItem m37063l(int i) {
        LazySpanLookup.FullSpanItem fullSpanItem = new LazySpanLookup.FullSpanItem();
        fullSpanItem.f5482c = new int[this.f5462s];
        for (int i2 = 0; i2 < this.f5462s; i2++) {
            fullSpanItem.f5482c[i2] = i - this.f5463t[i2].m37020a(i);
        }
        return fullSpanItem;
    }

    /* renamed from: m */
    public final LazySpanLookup.FullSpanItem m37062m(int i) {
        LazySpanLookup.FullSpanItem fullSpanItem = new LazySpanLookup.FullSpanItem();
        fullSpanItem.f5482c = new int[this.f5462s];
        for (int i2 = 0; i2 < this.f5462s; i2++) {
            fullSpanItem.f5482c[i2] = this.f5463t[i2].m37013b(i) - i;
        }
        return fullSpanItem;
    }

    /* renamed from: n */
    public final int m37061n(int i) {
        int e = m37324e();
        for (int i2 = 0; i2 < e; i2++) {
            int l = m37306l(m37330d(i2));
            if (l >= 0 && l < i) {
                return l;
            }
        }
        return 0;
    }

    /* renamed from: o */
    public final int m37060o(int i) {
        for (int e = m37324e() - 1; e >= 0; e--) {
            int l = m37306l(m37330d(e));
            if (l >= 0 && l < i) {
                return l;
            }
        }
        return 0;
    }

    /* renamed from: p */
    public final void m37058p(View view) {
        for (int i = this.f5462s - 1; i >= 0; i--) {
            this.f5463t[i].m37016a(view);
        }
    }

    /* renamed from: q */
    public final void m37056q(View view) {
        for (int i = this.f5462s - 1; i >= 0; i--) {
            this.f5463t[i].m37008c(view);
        }
    }

    /* renamed from: r */
    public final int m37055r(int i) {
        int a = this.f5463t[0].m37020a(i);
        for (int i2 = 1; i2 < this.f5462s; i2++) {
            int a2 = this.f5463t[i2].m37020a(i);
            if (a2 < a) {
                a = a2;
            }
        }
        return a;
    }

    /* renamed from: s */
    public final int m37054s(int i) {
        int b = this.f5463t[0].m37013b(i);
        for (int i2 = 1; i2 < this.f5462s; i2++) {
            int b2 = this.f5463t[i2].m37013b(i);
            if (b2 < b) {
                b = b2;
            }
        }
        return b;
    }

    /* renamed from: t */
    public final boolean m37053t(int i) {
        if (this.f5466w == 0) {
            return (i == -1) != this.f5446A;
        }
        return ((i == -1) == this.f5446A) == m37131O();
    }

    /* renamed from: u */
    public final void m37052u(int i) {
        LayoutState layoutState = this.f5468y;
        layoutState.f5178e = i;
        int i2 = 1;
        if (this.f5446A != (i == -1)) {
            i2 = -1;
        }
        layoutState.f5177d = i2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: v */
    public boolean mo37051v() {
        return this.f5451F != 0;
    }

    /* renamed from: w */
    public void m37049w(int i) {
        mo37100a((String) null);
        if (i != this.f5462s) {
            m37132N();
            this.f5462s = i;
            this.f5447B = new BitSet(this.f5462s);
            this.f5463t = new Span[this.f5462s];
            for (int i2 = 0; i2 < this.f5462s; i2++) {
                this.f5463t[i2] = new Span(i2);
            }
            m37291z();
        }
    }

    /* renamed from: x */
    public void m37048x(int i) {
        this.f5467x = i / this.f5462s;
        this.f5455J = View.MeasureSpec.makeMeasureSpec(i, this.f5465v.mo37604d());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: y */
    public Parcelable mo37047y() {
        int i;
        int i2;
        int[] iArr;
        SavedState savedState = this.f5454I;
        if (savedState != null) {
            return new SavedState(savedState);
        }
        SavedState savedState2 = new SavedState();
        savedState2.f5491h = this.f5469z;
        savedState2.f5492i = this.f5452G;
        savedState2.f5493j = this.f5453H;
        LazySpanLookup lazySpanLookup = this.f5450E;
        if (lazySpanLookup == null || (iArr = lazySpanLookup.f5478a) == null) {
            savedState2.f5488e = 0;
        } else {
            savedState2.f5489f = iArr;
            savedState2.f5488e = savedState2.f5489f.length;
            savedState2.f5490g = lazySpanLookup.f5479b;
        }
        if (m37324e() > 0) {
            savedState2.f5484a = this.f5452G ? m37135K() : m37136J();
            savedState2.f5485b = m37137I();
            int i3 = this.f5462s;
            savedState2.f5486c = i3;
            savedState2.f5487d = new int[i3];
            for (int i4 = 0; i4 < this.f5462s; i4++) {
                if (this.f5452G) {
                    i = this.f5463t[i4].m37020a(Integer.MIN_VALUE);
                    if (i != Integer.MIN_VALUE) {
                        i2 = this.f5464u.mo37608b();
                        i -= i2;
                        savedState2.f5487d[i4] = i;
                    } else {
                        savedState2.f5487d[i4] = i;
                    }
                } else {
                    i = this.f5463t[i4].m37013b(Integer.MIN_VALUE);
                    if (i != Integer.MIN_VALUE) {
                        i2 = this.f5464u.mo37600f();
                        i -= i2;
                        savedState2.f5487d[i4] = i;
                    } else {
                        savedState2.f5487d[i4] = i;
                    }
                }
            }
        } else {
            savedState2.f5484a = -1;
            savedState2.f5485b = -1;
            savedState2.f5486c = 0;
        }
        return savedState2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class LazySpanLookup {

        /* renamed from: a */
        public int[] f5478a;

        /* renamed from: b */
        public List<FullSpanItem> f5479b;

        /* renamed from: a */
        public void m37035a(int i, Span span) {
            m37038a(i);
            this.f5478a[i] = span.f5498e;
        }

        /* renamed from: b */
        public int m37033b(int i) {
            List<FullSpanItem> list = this.f5479b;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    if (this.f5479b.get(size).f5480a >= i) {
                        this.f5479b.remove(size);
                    }
                }
            }
            return m37027e(i);
        }

        /* renamed from: c */
        public final void m37030c(int i, int i2) {
            List<FullSpanItem> list = this.f5479b;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    FullSpanItem fullSpanItem = this.f5479b.get(size);
                    int i3 = fullSpanItem.f5480a;
                    if (i3 >= i) {
                        fullSpanItem.f5480a = i3 + i2;
                    }
                }
            }
        }

        /* renamed from: d */
        public int m37029d(int i) {
            int[] iArr = this.f5478a;
            if (iArr == null || i >= iArr.length) {
                return -1;
            }
            return iArr[i];
        }

        /* renamed from: e */
        public int m37027e(int i) {
            int[] iArr = this.f5478a;
            if (iArr == null || i >= iArr.length) {
                return -1;
            }
            int f = m37026f(i);
            if (f == -1) {
                int[] iArr2 = this.f5478a;
                Arrays.fill(iArr2, i, iArr2.length, -1);
                return this.f5478a.length;
            }
            int i2 = f + 1;
            Arrays.fill(this.f5478a, i, i2, -1);
            return i2;
        }

        /* renamed from: f */
        public final int m37026f(int i) {
            if (this.f5479b == null) {
                return -1;
            }
            FullSpanItem c = m37031c(i);
            if (c != null) {
                this.f5479b.remove(c);
            }
            int size = this.f5479b.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    i2 = -1;
                    break;
                } else if (this.f5479b.get(i2).f5480a >= i) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 == -1) {
                return -1;
            }
            this.f5479b.remove(i2);
            return this.f5479b.get(i2).f5480a;
        }

        /* renamed from: g */
        public int m37025g(int i) {
            int length = this.f5478a.length;
            while (length <= i) {
                length *= 2;
            }
            return length;
        }

        /* renamed from: a */
        public void m37038a(int i) {
            int[] iArr = this.f5478a;
            if (iArr == null) {
                this.f5478a = new int[Math.max(i, 10) + 1];
                Arrays.fill(this.f5478a, -1);
            } else if (i >= iArr.length) {
                this.f5478a = new int[m37025g(i)];
                System.arraycopy(iArr, 0, this.f5478a, 0, iArr.length);
                int[] iArr2 = this.f5478a;
                Arrays.fill(iArr2, iArr.length, iArr2.length, -1);
            }
        }

        /* renamed from: d */
        public final void m37028d(int i, int i2) {
            List<FullSpanItem> list = this.f5479b;
            if (list != null) {
                int i3 = i + i2;
                for (int size = list.size() - 1; size >= 0; size--) {
                    FullSpanItem fullSpanItem = this.f5479b.get(size);
                    int i4 = fullSpanItem.f5480a;
                    if (i4 >= i) {
                        if (i4 < i3) {
                            this.f5479b.remove(size);
                        } else {
                            fullSpanItem.f5480a = i4 - i2;
                        }
                    }
                }
            }
        }

        /* renamed from: c */
        public FullSpanItem m37031c(int i) {
            List<FullSpanItem> list = this.f5479b;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = this.f5479b.get(size);
                if (fullSpanItem.f5480a == i) {
                    return fullSpanItem;
                }
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @SuppressLint({"BanParcelableUsage"})
        /* loaded from: classes.dex */
        public static class FullSpanItem implements Parcelable {
            public static final Parcelable.Creator<FullSpanItem> CREATOR = new Parcelable.Creator<FullSpanItem>() { // from class: androidx.recyclerview.widget.StaggeredGridLayoutManager.LazySpanLookup.FullSpanItem.1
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
            };

            /* renamed from: a */
            public int f5480a;

            /* renamed from: b */
            public int f5481b;

            /* renamed from: c */
            public int[] f5482c;

            /* renamed from: d */
            public boolean f5483d;

            public FullSpanItem(Parcel parcel) {
                this.f5480a = parcel.readInt();
                this.f5481b = parcel.readInt();
                this.f5483d = parcel.readInt() != 1 ? false : true;
                int readInt = parcel.readInt();
                if (readInt > 0) {
                    this.f5482c = new int[readInt];
                    parcel.readIntArray(this.f5482c);
                }
            }

            /* renamed from: a */
            public int m37024a(int i) {
                int[] iArr = this.f5482c;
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
                return "FullSpanItem{mPosition=" + this.f5480a + ", mGapDir=" + this.f5481b + ", mHasUnwantedGapAfter=" + this.f5483d + ", mGapPerSpan=" + Arrays.toString(this.f5482c) + '}';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                parcel.writeInt(this.f5480a);
                parcel.writeInt(this.f5481b);
                parcel.writeInt(this.f5483d ? 1 : 0);
                int[] iArr = this.f5482c;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                    return;
                }
                parcel.writeInt(iArr.length);
                parcel.writeIntArray(this.f5482c);
            }

            public FullSpanItem() {
            }
        }

        /* renamed from: b */
        public void m37032b(int i, int i2) {
            int[] iArr = this.f5478a;
            if (iArr != null && i < iArr.length) {
                int i3 = i + i2;
                m37038a(i3);
                int[] iArr2 = this.f5478a;
                System.arraycopy(iArr2, i3, iArr2, i, (iArr2.length - i) - i2);
                int[] iArr3 = this.f5478a;
                Arrays.fill(iArr3, iArr3.length - i2, iArr3.length, -1);
                m37028d(i, i2);
            }
        }

        /* renamed from: a */
        public void m37039a() {
            int[] iArr = this.f5478a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f5479b = null;
        }

        /* renamed from: a */
        public void m37037a(int i, int i2) {
            int[] iArr = this.f5478a;
            if (iArr != null && i < iArr.length) {
                int i3 = i + i2;
                m37038a(i3);
                int[] iArr2 = this.f5478a;
                System.arraycopy(iArr2, i, iArr2, i3, (iArr2.length - i) - i2);
                Arrays.fill(this.f5478a, i, i3, -1);
                m37030c(i, i2);
            }
        }

        /* renamed from: a */
        public void m37034a(FullSpanItem fullSpanItem) {
            if (this.f5479b == null) {
                this.f5479b = new ArrayList();
            }
            int size = this.f5479b.size();
            for (int i = 0; i < size; i++) {
                FullSpanItem fullSpanItem2 = this.f5479b.get(i);
                if (fullSpanItem2.f5480a == fullSpanItem.f5480a) {
                    this.f5479b.remove(i);
                }
                if (fullSpanItem2.f5480a >= fullSpanItem.f5480a) {
                    this.f5479b.add(i, fullSpanItem);
                    return;
                }
            }
            this.f5479b.add(fullSpanItem);
        }

        /* renamed from: a */
        public FullSpanItem m37036a(int i, int i2, int i3, boolean z) {
            List<FullSpanItem> list = this.f5479b;
            if (list == null) {
                return null;
            }
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                FullSpanItem fullSpanItem = this.f5479b.get(i4);
                int i5 = fullSpanItem.f5480a;
                if (i5 >= i2) {
                    return null;
                }
                if (i5 >= i && (i3 == 0 || fullSpanItem.f5481b == i3 || (z && fullSpanItem.f5483d))) {
                    return fullSpanItem;
                }
            }
            return null;
        }
    }

    /* renamed from: d */
    public final int m37079d(int i, int i2, int i3) {
        if (i2 == 0 && i3 == 0) {
            return i;
        }
        int mode = View.MeasureSpec.getMode(i);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - i2) - i3), mode) : i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: e */
    public int mo37074e(RecyclerView.State state) {
        return m37067i(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: f */
    public void mo37073f(int i) {
        super.mo37073f(i);
        for (int i2 = 0; i2 < this.f5462s; i2++) {
            this.f5463t[i2].m37009c(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: g */
    public void mo37070g(RecyclerView.State state) {
        super.mo37070g(state);
        this.f5448C = -1;
        this.f5449D = Integer.MIN_VALUE;
        this.f5454I = null;
        this.f5457L.m37043b();
    }

    /* renamed from: v */
    public void m37050v(int i) {
        if (i == 0 || i == 1) {
            mo37100a((String) null);
            if (i != this.f5466w) {
                this.f5466w = i;
                OrientationHelper orientationHelper = this.f5464u;
                this.f5464u = this.f5465v;
                this.f5465v = orientationHelper;
                m37291z();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("invalid orientation.");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: e */
    public void mo37076e(int i) {
        super.mo37076e(i);
        for (int i2 = 0; i2 < this.f5462s; i2++) {
            this.f5463t[i2].m37009c(i);
        }
    }

    /* renamed from: p */
    public final int m37059p(int i) {
        int a = this.f5463t[0].m37020a(i);
        for (int i2 = 1; i2 < this.f5462s; i2++) {
            int a2 = this.f5463t[i2].m37020a(i);
            if (a2 > a) {
                a = a2;
            }
        }
        return a;
    }

    /* renamed from: q */
    public final int m37057q(int i) {
        int b = this.f5463t[0].m37013b(i);
        for (int i2 = 1; i2 < this.f5462s; i2++) {
            int b2 = this.f5463t[i2].m37013b(i);
            if (b2 > b) {
                b = b2;
            }
        }
        return b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class AnchorInfo {

        /* renamed from: a */
        public int f5470a;

        /* renamed from: b */
        public int f5471b;

        /* renamed from: c */
        public boolean f5472c;

        /* renamed from: d */
        public boolean f5473d;

        /* renamed from: e */
        public boolean f5474e;

        /* renamed from: f */
        public int[] f5475f;

        public AnchorInfo() {
            m37043b();
        }

        /* renamed from: a */
        public void m37044a(Span[] spanArr) {
            int length = spanArr.length;
            int[] iArr = this.f5475f;
            if (iArr == null || iArr.length < length) {
                this.f5475f = new int[StaggeredGridLayoutManager.this.f5463t.length];
            }
            for (int i = 0; i < length; i++) {
                this.f5475f[i] = spanArr[i].m37013b(Integer.MIN_VALUE);
            }
        }

        /* renamed from: b */
        public void m37043b() {
            this.f5470a = -1;
            this.f5471b = Integer.MIN_VALUE;
            this.f5472c = false;
            this.f5473d = false;
            this.f5474e = false;
            int[] iArr = this.f5475f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }

        /* renamed from: a */
        public void m37046a() {
            this.f5471b = this.f5472c ? StaggeredGridLayoutManager.this.f5464u.mo37608b() : StaggeredGridLayoutManager.this.f5464u.mo37600f();
        }

        /* renamed from: a */
        public void m37045a(int i) {
            if (this.f5472c) {
                this.f5471b = StaggeredGridLayoutManager.this.f5464u.mo37608b() - i;
            } else {
                this.f5471b = StaggeredGridLayoutManager.this.f5464u.mo37600f() + i;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: d */
    public void mo37077d(RecyclerView recyclerView) {
        this.f5450E.m37039a();
        m37291z();
    }

    /* renamed from: b */
    public boolean m37091b(RecyclerView.State state, AnchorInfo anchorInfo) {
        int i;
        int i2;
        boolean z = false;
        if (!state.m37201d() && (i = this.f5448C) != -1) {
            if (i < 0 || i >= state.m37206a()) {
                this.f5448C = -1;
                this.f5449D = Integer.MIN_VALUE;
            } else {
                SavedState savedState = this.f5454I;
                if (savedState == null || savedState.f5484a == -1 || savedState.f5486c < 1) {
                    View c = mo37339c(this.f5448C);
                    if (c != null) {
                        anchorInfo.f5470a = this.f5446A ? m37135K() : m37136J();
                        if (this.f5449D != Integer.MIN_VALUE) {
                            if (anchorInfo.f5472c) {
                                anchorInfo.f5471b = (this.f5464u.mo37608b() - this.f5449D) - this.f5464u.mo37609a(c);
                            } else {
                                anchorInfo.f5471b = (this.f5464u.mo37600f() + this.f5449D) - this.f5464u.mo37603d(c);
                            }
                            return true;
                        } else if (this.f5464u.mo37607b(c) > this.f5464u.mo37598g()) {
                            if (anchorInfo.f5472c) {
                                i2 = this.f5464u.mo37608b();
                            } else {
                                i2 = this.f5464u.mo37600f();
                            }
                            anchorInfo.f5471b = i2;
                            return true;
                        } else {
                            int d = this.f5464u.mo37603d(c) - this.f5464u.mo37600f();
                            if (d < 0) {
                                anchorInfo.f5471b = -d;
                                return true;
                            }
                            int b = this.f5464u.mo37608b() - this.f5464u.mo37609a(c);
                            if (b < 0) {
                                anchorInfo.f5471b = b;
                                return true;
                            }
                            anchorInfo.f5471b = Integer.MIN_VALUE;
                        }
                    } else {
                        anchorInfo.f5470a = this.f5448C;
                        int i3 = this.f5449D;
                        if (i3 == Integer.MIN_VALUE) {
                            if (m37066j(anchorInfo.f5470a) == 1) {
                                z = true;
                            }
                            anchorInfo.f5472c = z;
                            anchorInfo.m37046a();
                        } else {
                            anchorInfo.m37045a(i3);
                        }
                        anchorInfo.f5473d = true;
                    }
                } else {
                    anchorInfo.f5471b = Integer.MIN_VALUE;
                    anchorInfo.f5470a = this.f5448C;
                }
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:85:0x0157, code lost:
        if (m37139G() != false) goto L87;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m37084c(androidx.recyclerview.widget.RecyclerView.Recycler r9, androidx.recyclerview.widget.RecyclerView.State r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 379
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.m37084c(androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State, boolean):void");
    }

    /* renamed from: e */
    public final void m37075e(int i, int i2) {
        for (int i3 = 0; i3 < this.f5462s; i3++) {
            if (!this.f5463t[i3].f5494a.isEmpty()) {
                m37101a(this.f5463t[i3], i, i2);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: i */
    public void mo37068i(int i) {
        SavedState savedState = this.f5454I;
        if (!(savedState == null || savedState.f5484a == i)) {
            savedState.m37023a();
        }
        this.f5448C = i;
        this.f5449D = Integer.MIN_VALUE;
        m37291z();
    }

    /* renamed from: j */
    public final int m37066j(int i) {
        if (m37324e() == 0) {
            return this.f5446A ? 1 : -1;
        }
        return (i < m37136J()) != this.f5446A ? -1 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: a */
    public void mo37100a(String str) {
        if (this.f5454I == null) {
            super.mo37100a(str);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: a */
    public void mo37123a(Rect rect, int i, int i2) {
        int i3;
        int i4;
        int o = m37301o() + m37299p();
        int q = m37298q() + m37303n();
        if (this.f5466w == 1) {
            i4 = RecyclerView.LayoutManager.m37385a(i2, rect.height() + q, m37307l());
            i3 = RecyclerView.LayoutManager.m37385a(i, (this.f5467x * this.f5462s) + o, m37305m());
        } else {
            i3 = RecyclerView.LayoutManager.m37385a(i, rect.width() + o, m37305m());
            i4 = RecyclerView.LayoutManager.m37385a(i2, (this.f5467x * this.f5462s) + q, m37307l());
        }
        m37338c(i3, i4);
    }

    public StaggeredGridLayoutManager(int i, int i2) {
        this.f5466w = i2;
        m37049w(i);
        m37138H();
    }

    /* renamed from: a */
    public final void m37103a(AnchorInfo anchorInfo) {
        int i;
        SavedState savedState = this.f5454I;
        int i2 = savedState.f5486c;
        if (i2 > 0) {
            if (i2 == this.f5462s) {
                for (int i3 = 0; i3 < this.f5462s; i3++) {
                    this.f5463t[i3].m37010c();
                    SavedState savedState2 = this.f5454I;
                    int i4 = savedState2.f5487d[i3];
                    if (i4 != Integer.MIN_VALUE) {
                        if (savedState2.f5492i) {
                            i = this.f5464u.mo37608b();
                        } else {
                            i = this.f5464u.mo37600f();
                        }
                        i4 += i;
                    }
                    this.f5463t[i3].m37006d(i4);
                }
            } else {
                savedState.m37022b();
                SavedState savedState3 = this.f5454I;
                savedState3.f5484a = savedState3.f5485b;
            }
        }
        SavedState savedState4 = this.f5454I;
        this.f5453H = savedState4.f5493j;
        m37080c(savedState4.f5491h);
        m37129Q();
        SavedState savedState5 = this.f5454I;
        int i5 = savedState5.f5484a;
        if (i5 != -1) {
            this.f5448C = i5;
            anchorInfo.f5472c = savedState5.f5492i;
        } else {
            anchorInfo.f5472c = this.f5446A;
        }
        SavedState savedState6 = this.f5454I;
        if (savedState6.f5488e > 1) {
            LazySpanLookup lazySpanLookup = this.f5450E;
            lazySpanLookup.f5478a = savedState6.f5489f;
            lazySpanLookup.f5479b = savedState6.f5490g;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: b */
    public int mo37092b(RecyclerView.State state) {
        return m37067i(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: b */
    public int mo37094b(RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (this.f5466w == 0) {
            return this.f5462s;
        }
        return super.mo37094b(recycler, state);
    }

    /* renamed from: b */
    public View m37088b(boolean z) {
        int f = this.f5464u.mo37600f();
        int b = this.f5464u.mo37608b();
        int e = m37324e();
        View view = null;
        for (int i = 0; i < e; i++) {
            View d = m37330d(i);
            int d2 = this.f5464u.mo37603d(d);
            if (this.f5464u.mo37609a(d) > f && d2 < b) {
                if (d2 >= f || !z) {
                    return d;
                }
                if (view == null) {
                    view = d;
                }
            }
        }
        return view;
    }

    /* renamed from: a */
    public final boolean m37106a(RecyclerView.State state, AnchorInfo anchorInfo) {
        int i;
        if (this.f5452G) {
            i = m37060o(state.m37206a());
        } else {
            i = m37061n(state.m37206a());
        }
        anchorInfo.f5470a = i;
        anchorInfo.f5471b = Integer.MIN_VALUE;
        return true;
    }

    /* renamed from: a */
    public int[] m37098a(int[] iArr) {
        if (iArr == null) {
            iArr = new int[this.f5462s];
        } else if (iArr.length < this.f5462s) {
            throw new IllegalArgumentException("Provided int[]'s size must be more than or equal to span count. Expected:" + this.f5462s + ", array size:" + iArr.length);
        }
        for (int i = 0; i < this.f5462s; i++) {
            iArr[i] = this.f5463t[i].m37005e();
        }
        return iArr;
    }

    /* renamed from: b */
    public final void m37093b(RecyclerView.Recycler recycler, RecyclerView.State state, boolean z) {
        int f;
        int s = m37054s(Integer.MAX_VALUE);
        if (s != Integer.MAX_VALUE && (f = s - this.f5464u.mo37600f()) > 0) {
            int c = f - m37085c(f, recycler, state);
            if (z && c > 0) {
                this.f5464u.mo37610a(-c);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004d  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m37096b(int r5, androidx.recyclerview.widget.RecyclerView.State r6) {
        /*
            r4 = this;
            androidx.recyclerview.widget.LayoutState r0 = r4.f5468y
            r1 = 0
            r0.f5175b = r1
            r0.f5176c = r5
            boolean r0 = r4.m37292x()
            r2 = 1
            if (r0 == 0) goto L2e
            int r6 = r6.m37203b()
            r0 = -1
            if (r6 == r0) goto L2e
            boolean r0 = r4.f5446A
            if (r6 >= r5) goto L1b
            r5 = 1
            goto L1c
        L1b:
            r5 = 0
        L1c:
            if (r0 != r5) goto L25
            androidx.recyclerview.widget.OrientationHelper r5 = r4.f5464u
            int r5 = r5.mo37598g()
            goto L2f
        L25:
            androidx.recyclerview.widget.OrientationHelper r5 = r4.f5464u
            int r5 = r5.mo37598g()
            r6 = r5
            r5 = 0
            goto L30
        L2e:
            r5 = 0
        L2f:
            r6 = 0
        L30:
            boolean r0 = r4.m37321f()
            if (r0 == 0) goto L4d
            androidx.recyclerview.widget.LayoutState r0 = r4.f5468y
            androidx.recyclerview.widget.OrientationHelper r3 = r4.f5464u
            int r3 = r3.mo37600f()
            int r3 = r3 - r6
            r0.f5179f = r3
            androidx.recyclerview.widget.LayoutState r6 = r4.f5468y
            androidx.recyclerview.widget.OrientationHelper r0 = r4.f5464u
            int r0 = r0.mo37608b()
            int r0 = r0 + r5
            r6.f5180g = r0
            goto L5d
        L4d:
            androidx.recyclerview.widget.LayoutState r0 = r4.f5468y
            androidx.recyclerview.widget.OrientationHelper r3 = r4.f5464u
            int r3 = r3.mo37611a()
            int r3 = r3 + r5
            r0.f5180g = r3
            androidx.recyclerview.widget.LayoutState r5 = r4.f5468y
            int r6 = -r6
            r5.f5179f = r6
        L5d:
            androidx.recyclerview.widget.LayoutState r5 = r4.f5468y
            r5.f5181h = r1
            r5.f5174a = r2
            androidx.recyclerview.widget.OrientationHelper r6 = r4.f5464u
            int r6 = r6.mo37604d()
            if (r6 != 0) goto L74
            androidx.recyclerview.widget.OrientationHelper r6 = r4.f5464u
            int r6 = r6.mo37611a()
            if (r6 != 0) goto L74
            r1 = 1
        L74:
            r5.f5182i = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.m37096b(int, androidx.recyclerview.widget.RecyclerView$State):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: a */
    public int mo37107a(RecyclerView.State state) {
        return m37069h(state);
    }

    /* renamed from: a */
    public final void m37118a(View view, LayoutParams layoutParams, boolean z) {
        if (layoutParams.f5477f) {
            if (this.f5466w == 1) {
                m37121a(view, this.f5455J, RecyclerView.LayoutManager.m37384a(m37316h(), m37313i(), m37298q() + m37303n(), ((ViewGroup.MarginLayoutParams) layoutParams).height, true), z);
            } else {
                m37121a(view, RecyclerView.LayoutManager.m37384a(m37297r(), m37296s(), m37301o() + m37299p(), ((ViewGroup.MarginLayoutParams) layoutParams).width, true), this.f5455J, z);
            }
        } else if (this.f5466w == 1) {
            m37121a(view, RecyclerView.LayoutManager.m37384a(this.f5467x, m37296s(), 0, ((ViewGroup.MarginLayoutParams) layoutParams).width, false), RecyclerView.LayoutManager.m37384a(m37316h(), m37313i(), m37298q() + m37303n(), ((ViewGroup.MarginLayoutParams) layoutParams).height, true), z);
        } else {
            m37121a(view, RecyclerView.LayoutManager.m37384a(m37297r(), m37296s(), m37301o() + m37299p(), ((ViewGroup.MarginLayoutParams) layoutParams).width, true), RecyclerView.LayoutManager.m37384a(this.f5467x, m37313i(), 0, ((ViewGroup.MarginLayoutParams) layoutParams).height, false), z);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: b */
    public void mo37090b(RecyclerView recyclerView, int i, int i2) {
        m37086c(i, i2, 1);
    }

    /* renamed from: b */
    public final void m37095b(RecyclerView.Recycler recycler, int i) {
        while (m37324e() > 0) {
            View d = m37330d(0);
            if (this.f5464u.mo37609a(d) <= i && this.f5464u.mo37601e(d) <= i) {
                LayoutParams layoutParams = (LayoutParams) d.getLayoutParams();
                if (layoutParams.f5477f) {
                    for (int i2 = 0; i2 < this.f5462s; i2++) {
                        if (this.f5463t[i2].f5494a.size() == 1) {
                            return;
                        }
                    }
                    for (int i3 = 0; i3 < this.f5462s; i3++) {
                        this.f5463t[i3].m36998l();
                    }
                } else if (layoutParams.f5476e.f5494a.size() != 1) {
                    layoutParams.f5476e.m36998l();
                } else {
                    return;
                }
                m37368a(d, recycler);
            } else {
                return;
            }
        }
    }

    /* renamed from: c */
    public void m37082c(RecyclerView.State state, AnchorInfo anchorInfo) {
        if (!m37091b(state, anchorInfo) && !m37106a(state, anchorInfo)) {
            anchorInfo.m37046a();
            anchorInfo.f5470a = 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: c */
    public int mo37083c(RecyclerView.State state) {
        return m37065j(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: c */
    public void mo37081c(RecyclerView recyclerView, int i, int i2) {
        m37086c(i, i2, 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0045 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0046  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m37086c(int r7, int r8, int r9) {
        /*
            r6 = this;
            boolean r0 = r6.f5446A
            if (r0 == 0) goto L9
            int r0 = r6.m37135K()
            goto Ld
        L9:
            int r0 = r6.m37136J()
        Ld:
            r1 = 8
            if (r9 != r1) goto L1b
            if (r7 >= r8) goto L16
            int r2 = r8 + 1
            goto L1d
        L16:
            int r2 = r7 + 1
            r3 = r2
            r2 = r8
            goto L1f
        L1b:
            int r2 = r7 + r8
        L1d:
            r3 = r2
            r2 = r7
        L1f:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r4 = r6.f5450E
            r4.m37027e(r2)
            r4 = 1
            if (r9 == r4) goto L3e
            r5 = 2
            if (r9 == r5) goto L38
            if (r9 == r1) goto L2d
            goto L43
        L2d:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r9 = r6.f5450E
            r9.m37032b(r7, r4)
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r7 = r6.f5450E
            r7.m37037a(r8, r4)
            goto L43
        L38:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r9 = r6.f5450E
            r9.m37032b(r7, r8)
            goto L43
        L3e:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r9 = r6.f5450E
            r9.m37037a(r7, r8)
        L43:
            if (r3 > r0) goto L46
            return
        L46:
            boolean r7 = r6.f5446A
            if (r7 == 0) goto L4f
            int r7 = r6.m37136J()
            goto L53
        L4f:
            int r7 = r6.m37135K()
        L53:
            if (r2 > r7) goto L58
            r6.m37291z()
        L58:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.m37086c(int, int, int):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: b */
    public boolean mo37097b() {
        return this.f5466w == 1;
    }

    /* renamed from: a */
    public final void m37121a(View view, int i, int i2, boolean z) {
        boolean z2;
        m37370a(view, this.f5456K);
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
        Rect rect = this.f5456K;
        int d = m37079d(i, i3 + rect.left, ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + rect.right);
        int i4 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
        Rect rect2 = this.f5456K;
        int d2 = m37079d(i2, i4 + rect2.top, ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + rect2.bottom);
        if (z) {
            z2 = m37344b(view, d, d2, layoutParams);
        } else {
            z2 = m37374a(view, d, d2, layoutParams);
        }
        if (z2) {
            view.measure(d, d2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: b */
    public int mo31596b(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        return m37085c(i, recycler, state);
    }

    /* renamed from: c */
    public int m37085c(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (m37324e() == 0 || i == 0) {
            return 0;
        }
        m37125a(i, state);
        int a = m37111a(recycler, this.f5468y, state);
        if (this.f5468y.f5175b >= a) {
            i = i < 0 ? -a : a;
        }
        this.f5464u.mo37610a(-i);
        this.f5452G = this.f5446A;
        LayoutState layoutState = this.f5468y;
        layoutState.f5175b = 0;
        m37112a(recycler, layoutState);
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: a */
    public void mo37122a(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.f5454I = (SavedState) parcelable;
            m37291z();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: c */
    public RecyclerView.LayoutParams mo37087c() {
        if (this.f5466w == 0) {
            return new LayoutParams(-2, -1);
        }
        return new LayoutParams(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: a */
    public void mo37109a(RecyclerView.Recycler recycler, RecyclerView.State state, View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof LayoutParams)) {
            super.m37369a(view, accessibilityNodeInfoCompat);
            return;
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        if (this.f5466w == 0) {
            accessibilityNodeInfoCompat.m39408b(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.m39342a(layoutParams2.m37041e(), layoutParams2.f5477f ? this.f5462s : 1, -1, -1, false, false));
        } else {
            accessibilityNodeInfoCompat.m39408b(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.m39342a(-1, -1, layoutParams2.m37041e(), layoutParams2.f5477f ? this.f5462s : 1, false, false));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: a */
    public void mo37116a(AccessibilityEvent accessibilityEvent) {
        super.mo37116a(accessibilityEvent);
        if (m37324e() > 0) {
            View b = m37088b(false);
            View a = m37099a(false);
            if (b != null && a != null) {
                int l = m37306l(b);
                int l2 = m37306l(a);
                if (l < l2) {
                    accessibilityEvent.setFromIndex(l);
                    accessibilityEvent.setToIndex(l2);
                    return;
                }
                accessibilityEvent.setFromIndex(l2);
                accessibilityEvent.setToIndex(l);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: a */
    public int mo37110a(RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (this.f5466w == 1) {
            return this.f5462s;
        }
        return super.mo37110a(recycler, state);
    }

    /* renamed from: a */
    public View m37099a(boolean z) {
        int f = this.f5464u.mo37600f();
        int b = this.f5464u.mo37608b();
        View view = null;
        for (int e = m37324e() - 1; e >= 0; e--) {
            View d = m37330d(e);
            int d2 = this.f5464u.mo37603d(d);
            int a = this.f5464u.mo37609a(d);
            if (a > f && d2 < b) {
                if (a <= b || !z) {
                    return d;
                }
                if (view == null) {
                    view = d;
                }
            }
        }
        return view;
    }

    /* renamed from: a */
    public final void m37108a(RecyclerView.Recycler recycler, RecyclerView.State state, boolean z) {
        int b;
        int p = m37059p(Integer.MIN_VALUE);
        if (p != Integer.MIN_VALUE && (b = this.f5464u.mo37608b() - p) > 0) {
            int i = b - (-m37085c(-b, recycler, state));
            if (z && i > 0) {
                this.f5464u.mo37610a(i);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: a */
    public void mo37105a(RecyclerView recyclerView, int i, int i2, int i3) {
        m37086c(i, i2, 8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: a */
    public void mo37104a(RecyclerView recyclerView, int i, int i2, Object obj) {
        m37086c(i, i2, 4);
    }

    /* renamed from: a */
    public final int m37111a(RecyclerView.Recycler recycler, LayoutState layoutState, RecyclerView.State state) {
        int i;
        int i2;
        int i3;
        Span span;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z;
        int i9;
        int i10;
        int i11;
        boolean z2 = false;
        this.f5447B.set(0, this.f5462s, true);
        if (this.f5468y.f5182i) {
            i = layoutState.f5178e == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
        } else {
            if (layoutState.f5178e == 1) {
                i11 = layoutState.f5180g + layoutState.f5175b;
            } else {
                i11 = layoutState.f5179f - layoutState.f5175b;
            }
            i = i11;
        }
        m37075e(layoutState.f5178e, i);
        if (this.f5446A) {
            i2 = this.f5464u.mo37608b();
        } else {
            i2 = this.f5464u.mo37600f();
        }
        int i12 = i2;
        boolean z3 = false;
        while (layoutState.m37724a(state) && (this.f5468y.f5182i || !this.f5447B.isEmpty())) {
            View a = layoutState.m37725a(recycler);
            LayoutParams layoutParams = (LayoutParams) a.getLayoutParams();
            int a2 = layoutParams.m37289a();
            int d = this.f5450E.m37029d(a2);
            boolean z4 = d == -1;
            if (z4) {
                if (layoutParams.f5477f) {
                    Span[] spanArr = this.f5463t;
                    char c = z2 ? 1 : 0;
                    char c2 = z2 ? 1 : 0;
                    span = spanArr[c];
                } else {
                    span = m37115a(layoutState);
                }
                this.f5450E.m37035a(a2, span);
            } else {
                span = this.f5463t[d];
            }
            Span span2 = span;
            layoutParams.f5476e = span2;
            if (layoutState.f5178e == 1) {
                m37346b(a);
            } else {
                int i13 = z2 ? 1 : 0;
                int i14 = z2 ? 1 : 0;
                m37345b(a, i13);
            }
            m37118a(a, layoutParams, z2);
            if (layoutState.f5178e == 1) {
                if (layoutParams.f5477f) {
                    i10 = m37059p(i12);
                } else {
                    i10 = span2.m37020a(i12);
                }
                i4 = this.f5464u.mo37607b(a) + i10;
                if (z4 && layoutParams.f5477f) {
                    LazySpanLookup.FullSpanItem l = m37063l(i10);
                    l.f5481b = -1;
                    l.f5480a = a2;
                    this.f5450E.m37034a(l);
                }
                i5 = i10;
            } else {
                if (layoutParams.f5477f) {
                    i9 = m37054s(i12);
                } else {
                    i9 = span2.m37013b(i12);
                }
                i5 = i9 - this.f5464u.mo37607b(a);
                if (z4 && layoutParams.f5477f) {
                    LazySpanLookup.FullSpanItem m = m37062m(i9);
                    m.f5481b = 1;
                    m.f5480a = a2;
                    this.f5450E.m37034a(m);
                }
                i4 = i9;
            }
            if (layoutParams.f5477f && layoutState.f5177d == -1) {
                if (z4) {
                    this.f5458M = true;
                } else {
                    if (layoutState.f5178e == 1) {
                        z = m37141E();
                    } else {
                        z = m37140F();
                    }
                    if (!z) {
                        LazySpanLookup.FullSpanItem c3 = this.f5450E.m37031c(a2);
                        if (c3 != null) {
                            c3.f5483d = true;
                        }
                        this.f5458M = true;
                    }
                }
            }
            m37119a(a, layoutParams, layoutState);
            if (!m37131O() || this.f5466w != 1) {
                if (layoutParams.f5477f) {
                    i8 = this.f5465v.mo37600f();
                } else {
                    i8 = (span2.f5498e * this.f5467x) + this.f5465v.mo37600f();
                }
                i6 = this.f5465v.mo37607b(a) + i8;
                i7 = i8;
            } else {
                int b = layoutParams.f5477f ? this.f5465v.mo37608b() : this.f5465v.mo37608b() - (((this.f5462s - 1) - span2.f5498e) * this.f5467x);
                i7 = b - this.f5465v.mo37607b(a);
                i6 = b;
            }
            if (this.f5466w == 1) {
                m37375a(a, i7, i5, i6, i4);
            } else {
                m37375a(a, i5, i7, i4, i6);
            }
            if (layoutParams.f5477f) {
                m37075e(this.f5468y.f5178e, i);
            } else {
                m37101a(span2, this.f5468y.f5178e, i);
            }
            m37112a(recycler, this.f5468y);
            if (this.f5468y.f5181h && a.hasFocusable()) {
                if (layoutParams.f5477f) {
                    this.f5447B.clear();
                } else {
                    this.f5447B.set(span2.f5498e, false);
                    z3 = true;
                    z2 = false;
                }
            }
            z3 = true;
            z2 = false;
        }
        if (!z3) {
            m37112a(recycler, this.f5468y);
        }
        if (this.f5468y.f5178e == -1) {
            i3 = this.f5464u.mo37600f() - m37054s(this.f5464u.mo37600f());
        } else {
            i3 = m37059p(this.f5464u.mo37608b()) - this.f5464u.mo37608b();
        }
        if (i3 > 0) {
            return Math.min(layoutState.f5175b, i3);
        }
        return 0;
    }

    /* renamed from: a */
    public final void m37119a(View view, LayoutParams layoutParams, LayoutState layoutState) {
        if (layoutState.f5178e == 1) {
            if (layoutParams.f5477f) {
                m37058p(view);
            } else {
                layoutParams.f5476e.m37016a(view);
            }
        } else if (layoutParams.f5477f) {
            m37056q(view);
        } else {
            layoutParams.f5476e.m37008c(view);
        }
    }

    /* renamed from: a */
    public final void m37112a(RecyclerView.Recycler recycler, LayoutState layoutState) {
        int i;
        int i2;
        if (layoutState.f5174a && !layoutState.f5182i) {
            if (layoutState.f5175b == 0) {
                if (layoutState.f5178e == -1) {
                    m37113a(recycler, layoutState.f5180g);
                } else {
                    m37095b(recycler, layoutState.f5179f);
                }
            } else if (layoutState.f5178e == -1) {
                int i3 = layoutState.f5179f;
                int q = i3 - m37057q(i3);
                if (q < 0) {
                    i2 = layoutState.f5180g;
                } else {
                    i2 = layoutState.f5180g - Math.min(q, layoutState.f5175b);
                }
                m37113a(recycler, i2);
            } else {
                int r = m37055r(layoutState.f5180g) - layoutState.f5180g;
                if (r < 0) {
                    i = layoutState.f5179f;
                } else {
                    i = Math.min(r, layoutState.f5175b) + layoutState.f5179f;
                }
                m37095b(recycler, i);
            }
        }
    }

    /* renamed from: a */
    public final void m37101a(Span span, int i, int i2) {
        int g = span.m37003g();
        if (i == -1) {
            if (span.m37001i() + g <= i2) {
                this.f5447B.set(span.f5498e, false);
            }
        } else if (span.m37002h() - g >= i2) {
            this.f5447B.set(span.f5498e, false);
        }
    }

    /* renamed from: a */
    public final void m37113a(RecyclerView.Recycler recycler, int i) {
        for (int e = m37324e() - 1; e >= 0; e--) {
            View d = m37330d(e);
            if (this.f5464u.mo37603d(d) >= i && this.f5464u.mo37599f(d) >= i) {
                LayoutParams layoutParams = (LayoutParams) d.getLayoutParams();
                if (layoutParams.f5477f) {
                    for (int i2 = 0; i2 < this.f5462s; i2++) {
                        if (this.f5463t[i2].f5494a.size() == 1) {
                            return;
                        }
                    }
                    for (int i3 = 0; i3 < this.f5462s; i3++) {
                        this.f5463t[i3].m36999k();
                    }
                } else if (layoutParams.f5476e.f5494a.size() != 1) {
                    layoutParams.f5476e.m36999k();
                } else {
                    return;
                }
                m37368a(d, recycler);
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    public final Span m37115a(LayoutState layoutState) {
        int i;
        int i2;
        int i3 = -1;
        if (m37053t(layoutState.f5178e)) {
            i2 = this.f5462s - 1;
            i = -1;
        } else {
            i2 = 0;
            i3 = this.f5462s;
            i = 1;
        }
        Span span = null;
        if (layoutState.f5178e == 1) {
            int i4 = Integer.MAX_VALUE;
            int f = this.f5464u.mo37600f();
            while (i2 != i3) {
                Span span2 = this.f5463t[i2];
                int a = span2.m37020a(f);
                if (a < i4) {
                    span = span2;
                    i4 = a;
                }
                i2 += i;
            }
            return span;
        }
        int i5 = Integer.MIN_VALUE;
        int b = this.f5464u.mo37608b();
        while (i2 != i3) {
            Span span3 = this.f5463t[i2];
            int b2 = span3.m37013b(b);
            if (b2 > i5) {
                span = span3;
                i5 = b2;
            }
            i2 += i;
        }
        return span;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: a */
    public boolean mo37128a() {
        return this.f5466w == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: a */
    public int mo31597a(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        return m37085c(i, recycler, state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller.ScrollVectorProvider
    /* renamed from: a */
    public PointF mo37127a(int i) {
        int j = m37066j(i);
        PointF pointF = new PointF();
        if (j == 0) {
            return null;
        }
        if (this.f5466w == 0) {
            pointF.x = j;
            pointF.y = 0.0f;
        } else {
            pointF.x = 0.0f;
            pointF.y = j;
        }
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: a */
    public void mo20905a(RecyclerView recyclerView, RecyclerView.State state, int i) {
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(recyclerView.getContext());
        linearSmoothScroller.m37217c(i);
        m37341b(linearSmoothScroller);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: a */
    public void mo37126a(int i, int i2, RecyclerView.State state, RecyclerView.LayoutManager.LayoutPrefetchRegistry layoutPrefetchRegistry) {
        int i3;
        int i4;
        if (this.f5466w != 0) {
            i = i2;
        }
        if (!(m37324e() == 0 || i == 0)) {
            m37125a(i, state);
            int[] iArr = this.f5460O;
            if (iArr == null || iArr.length < this.f5462s) {
                this.f5460O = new int[this.f5462s];
            }
            int i5 = 0;
            for (int i6 = 0; i6 < this.f5462s; i6++) {
                LayoutState layoutState = this.f5468y;
                if (layoutState.f5177d == -1) {
                    i4 = layoutState.f5179f;
                    i3 = this.f5463t[i6].m37013b(i4);
                } else {
                    i4 = this.f5463t[i6].m37020a(layoutState.f5180g);
                    i3 = this.f5468y.f5180g;
                }
                int i7 = i4 - i3;
                if (i7 >= 0) {
                    this.f5460O[i5] = i7;
                    i5++;
                }
            }
            Arrays.sort(this.f5460O, 0, i5);
            for (int i8 = 0; i8 < i5 && this.f5468y.m37724a(state); i8++) {
                layoutPrefetchRegistry.mo37290a(this.f5468y.f5176c, this.f5460O[i8]);
                LayoutState layoutState2 = this.f5468y;
                layoutState2.f5176c += layoutState2.f5177d;
            }
        }
    }

    /* renamed from: a */
    public void m37125a(int i, RecyclerView.State state) {
        int i2;
        int i3;
        if (i > 0) {
            i3 = m37135K();
            i2 = 1;
        } else {
            i3 = m37136J();
            i2 = -1;
        }
        this.f5468y.f5174a = true;
        m37096b(i3, state);
        m37052u(i2);
        LayoutState layoutState = this.f5468y;
        layoutState.f5176c = i3 + layoutState.f5177d;
        layoutState.f5175b = Math.abs(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: a */
    public RecyclerView.LayoutParams mo37124a(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: a */
    public RecyclerView.LayoutParams mo37117a(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new LayoutParams(layoutParams);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: a */
    public boolean mo37114a(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @Nullable
    /* renamed from: a */
    public View mo37120a(View view, int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        View c;
        int i2;
        int i3;
        int i4;
        int i5;
        View a;
        if (m37324e() == 0 || (c = m37337c(view)) == null) {
            return null;
        }
        m37129Q();
        int k = m37064k(i);
        if (k == Integer.MIN_VALUE) {
            return null;
        }
        LayoutParams layoutParams = (LayoutParams) c.getLayoutParams();
        boolean z = layoutParams.f5477f;
        Span span = layoutParams.f5476e;
        if (k == 1) {
            i2 = m37135K();
        } else {
            i2 = m37136J();
        }
        m37096b(i2, state);
        m37052u(k);
        LayoutState layoutState = this.f5468y;
        layoutState.f5176c = layoutState.f5177d + i2;
        layoutState.f5175b = (int) (this.f5464u.mo37598g() * 0.33333334f);
        LayoutState layoutState2 = this.f5468y;
        layoutState2.f5181h = true;
        layoutState2.f5174a = false;
        m37111a(recycler, layoutState2, state);
        this.f5452G = this.f5446A;
        if (!(z || (a = span.m37019a(i2, k)) == null || a == c)) {
            return a;
        }
        if (m37053t(k)) {
            for (int i6 = this.f5462s - 1; i6 >= 0; i6--) {
                View a2 = this.f5463t[i6].m37019a(i2, k);
                if (!(a2 == null || a2 == c)) {
                    return a2;
                }
            }
        } else {
            for (int i7 = 0; i7 < this.f5462s; i7++) {
                View a3 = this.f5463t[i7].m37019a(i2, k);
                if (!(a3 == null || a3 == c)) {
                    return a3;
                }
            }
        }
        boolean z2 = (this.f5469z ^ true) == (k == -1);
        if (!z) {
            if (z2) {
                i5 = span.m37007d();
            } else {
                i5 = span.m37004f();
            }
            View c2 = mo37339c(i5);
            if (!(c2 == null || c2 == c)) {
                return c2;
            }
        }
        if (m37053t(k)) {
            for (int i8 = this.f5462s - 1; i8 >= 0; i8--) {
                if (i8 != span.f5498e) {
                    if (z2) {
                        i4 = this.f5463t[i8].m37007d();
                    } else {
                        i4 = this.f5463t[i8].m37004f();
                    }
                    View c3 = mo37339c(i4);
                    if (!(c3 == null || c3 == c)) {
                        return c3;
                    }
                }
            }
        } else {
            for (int i9 = 0; i9 < this.f5462s; i9++) {
                if (z2) {
                    i3 = this.f5463t[i9].m37007d();
                } else {
                    i3 = this.f5463t[i9].m37004f();
                }
                View c4 = mo37339c(i3);
                if (!(c4 == null || c4 == c)) {
                    return c4;
                }
            }
        }
        return null;
    }
}
