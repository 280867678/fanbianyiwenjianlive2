package p067e.p304t.p305a.p316h.p328f.p352k.p384p;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.VisibleForTesting;
import android.support.p001v4.view.MarginLayoutParamsCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import com.alibaba.fastjson.util.AntiCollisionHashMap;
import com.slzhibo.library.p018ui.view.widget.flexbox.FlexItem;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* renamed from: e.t.a.h.f.k.p.c */
/* loaded from: classes2.dex */
public class FlexboxHelper {

    /* renamed from: a */
    public final FlexContainer f19606a;

    /* renamed from: b */
    public boolean[] f19607b;
    @Nullable

    /* renamed from: c */
    public int[] f19608c;
    @Nullable

    /* renamed from: d */
    public long[] f19609d;
    @Nullable

    /* renamed from: e */
    public long[] f19610e;

    /* compiled from: FlexboxHelper.java */
    /* renamed from: e.t.a.h.f.k.p.c$b */
    /* loaded from: classes2.dex */
    public static class C5889b {

        /* renamed from: a */
        public List<FlexLine> f19611a;

        /* renamed from: b */
        public int f19612b;

        /* renamed from: a */
        public void m2151a() {
            this.f19611a = null;
            this.f19612b = 0;
        }
    }

    /* compiled from: FlexboxHelper.java */
    /* renamed from: e.t.a.h.f.k.p.c$c */
    /* loaded from: classes2.dex */
    public static class C5890c implements Comparable<C5890c> {

        /* renamed from: b */
        public int f19613b;

        /* renamed from: c */
        public int f19614c;

        public C5890c() {
        }

        /* renamed from: a */
        public int compareTo(@NonNull C5890c cVar) {
            int i = this.f19614c;
            int i2 = cVar.f19614c;
            return i != i2 ? i - i2 : this.f19613b - cVar.f19613b;
        }

        public String toString() {
            return "Order{order=" + this.f19614c + ", index=" + this.f19613b + '}';
        }
    }

    public FlexboxHelper(FlexContainer aVar) {
        this.f19606a = aVar;
    }

    /* renamed from: a */
    public int m2193a(long j) {
        return (int) (j >> 32);
    }

    /* renamed from: a */
    public int[] m2188a(View view, int i, ViewGroup.LayoutParams layoutParams, SparseIntArray sparseIntArray) {
        int flexItemCount = this.f19606a.getFlexItemCount();
        List<C5890c> a = m2201a(flexItemCount);
        C5890c cVar = new C5890c();
        if (view == null || !(layoutParams instanceof FlexItem)) {
            cVar.f19614c = 1;
        } else {
            cVar.f19614c = ((FlexItem) layoutParams).getOrder();
        }
        if (i == -1 || i == flexItemCount) {
            cVar.f19613b = flexItemCount;
        } else if (i < this.f19606a.getFlexItemCount()) {
            cVar.f19613b = i;
            while (i < flexItemCount) {
                a.get(i).f19613b++;
                i++;
            }
        } else {
            cVar.f19613b = flexItemCount;
        }
        a.add(cVar);
        return m2194a(flexItemCount + 1, a, sparseIntArray);
    }

    /* renamed from: b */
    public int m2171b(long j) {
        return (int) j;
    }

    @VisibleForTesting
    /* renamed from: b */
    public long m2175b(int i, int i2) {
        return (i & 4294967295L) | (i2 << 32);
    }

    /* renamed from: b */
    public boolean m2170b(SparseIntArray sparseIntArray) {
        int flexItemCount = this.f19606a.getFlexItemCount();
        if (sparseIntArray.size() != flexItemCount) {
            return true;
        }
        for (int i = 0; i < flexItemCount; i++) {
            View b = this.f19606a.mo2208b(i);
            if (!(b == null || ((FlexItem) b.getLayoutParams()).getOrder() == sparseIntArray.get(i))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    public void m2161c(C5889b bVar, int i, int i2, int i3, int i4, @Nullable List<FlexLine> list) {
        m2182a(bVar, i2, i, i3, i4, -1, list);
    }

    /* renamed from: d */
    public void m2157d(C5889b bVar, int i, int i2, int i3, int i4, List<FlexLine> list) {
        m2182a(bVar, i2, i, i3, 0, i4, list);
    }

    /* renamed from: e */
    public final int m2154e(FlexItem flexItem, boolean z) {
        if (z) {
            return flexItem.getHeight();
        }
        return flexItem.getWidth();
    }

    /* renamed from: f */
    public final int m2152f(FlexItem flexItem, boolean z) {
        if (z) {
            return flexItem.getWidth();
        }
        return flexItem.getHeight();
    }

    /* renamed from: c */
    public final int m2160c(boolean z) {
        if (z) {
            return this.f19606a.getPaddingTop();
        }
        return this.f19606a.getPaddingStart();
    }

    /* renamed from: d */
    public final int m2156d(boolean z) {
        if (z) {
            return this.f19606a.getPaddingStart();
        }
        return this.f19606a.getPaddingTop();
    }

    /* renamed from: e */
    public void m2155e(int i) {
        long[] jArr = this.f19610e;
        if (jArr == null) {
            if (i < 10) {
                i = 10;
            }
            this.f19610e = new long[i];
        } else if (jArr.length < i) {
            int length = jArr.length * 2;
            if (length >= i) {
                i = length;
            }
            this.f19610e = Arrays.copyOf(this.f19610e, i);
        }
    }

    /* renamed from: f */
    public void m2153f(int i) {
        View a;
        if (i < this.f19606a.getFlexItemCount()) {
            int flexDirection = this.f19606a.getFlexDirection();
            if (this.f19606a.getAlignItems() == 4) {
                int[] iArr = this.f19608c;
                List<FlexLine> flexLinesInternal = this.f19606a.getFlexLinesInternal();
                int size = flexLinesInternal.size();
                for (int i2 = iArr != null ? iArr[i] : 0; i2 < size; i2++) {
                    FlexLine bVar = flexLinesInternal.get(i2);
                    int i3 = bVar.f19597h;
                    for (int i4 = 0; i4 < i3; i4++) {
                        int i5 = bVar.f19604o + i4;
                        if (!(i4 >= this.f19606a.getFlexItemCount() || (a = this.f19606a.mo2215a(i5)) == null || a.getVisibility() == 8)) {
                            FlexItem flexItem = (FlexItem) a.getLayoutParams();
                            if (flexItem.mo13974a() == -1 || flexItem.mo13974a() == 4) {
                                if (flexDirection == 0 || flexDirection == 1) {
                                    m2169b(a, bVar.f19596g, i5);
                                } else if (flexDirection == 2 || flexDirection == 3) {
                                    m2190a(a, bVar.f19596g, i5);
                                } else {
                                    throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
                                }
                            }
                        }
                    }
                }
                return;
            }
            for (FlexLine bVar2 : this.f19606a.getFlexLinesInternal()) {
                for (Integer num : bVar2.f19603n) {
                    View a2 = this.f19606a.mo2215a(num.intValue());
                    if (flexDirection == 0 || flexDirection == 1) {
                        m2169b(a2, bVar2.f19596g, num.intValue());
                    } else if (flexDirection == 2 || flexDirection == 3) {
                        m2190a(a2, bVar2.f19596g, num.intValue());
                    } else {
                        throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
                    }
                }
            }
        }
    }

    /* renamed from: c */
    public final int m2162c(FlexItem flexItem, boolean z) {
        if (z) {
            return flexItem.mo13969f();
        }
        return flexItem.mo13970e();
    }

    /* renamed from: d */
    public final int m2158d(FlexItem flexItem, boolean z) {
        if (z) {
            return flexItem.mo13970e();
        }
        return flexItem.mo13969f();
    }

    /* renamed from: b */
    public void m2165b(C5889b bVar, int i, int i2, int i3, int i4, List<FlexLine> list) {
        m2182a(bVar, i, i2, i3, 0, i4, list);
    }

    /* renamed from: c */
    public void m2163c(int i) {
        int[] iArr = this.f19608c;
        if (iArr == null) {
            if (i < 10) {
                i = 10;
            }
            this.f19608c = new int[i];
        } else if (iArr.length < i) {
            int length = iArr.length * 2;
            if (length >= i) {
                i = length;
            }
            this.f19608c = Arrays.copyOf(this.f19608c, i);
        }
    }

    /* renamed from: d */
    public void m2159d(int i) {
        long[] jArr = this.f19609d;
        if (jArr == null) {
            if (i < 10) {
                i = 10;
            }
            this.f19609d = new long[i];
        } else if (jArr.length < i) {
            int length = jArr.length * 2;
            if (length >= i) {
                i = length;
            }
            this.f19609d = Arrays.copyOf(this.f19609d, i);
        }
    }

    /* renamed from: b */
    public void m2166b(C5889b bVar, int i, int i2) {
        m2182a(bVar, i2, i, Integer.MAX_VALUE, 0, -1, (List<FlexLine>) null);
    }

    /* renamed from: b */
    public final int m2164b(boolean z) {
        if (z) {
            return this.f19606a.getPaddingEnd();
        }
        return this.f19606a.getPaddingBottom();
    }

    /* renamed from: b */
    public final int m2168b(View view, boolean z) {
        if (z) {
            return view.getMeasuredWidth();
        }
        return view.getMeasuredHeight();
    }

    /* renamed from: b */
    public final int m2167b(FlexItem flexItem, boolean z) {
        if (z) {
            return flexItem.mo13966i();
        }
        return flexItem.mo13971d();
    }

    /* renamed from: b */
    public void m2174b(int i, int i2, int i3) {
        int i4;
        int i5;
        int i6;
        m2176b(this.f19606a.getFlexItemCount());
        if (i3 < this.f19606a.getFlexItemCount()) {
            int flexDirection = this.f19606a.getFlexDirection();
            int flexDirection2 = this.f19606a.getFlexDirection();
            if (flexDirection2 == 0 || flexDirection2 == 1) {
                int mode = View.MeasureSpec.getMode(i);
                i5 = View.MeasureSpec.getSize(i);
                if (mode != 1073741824) {
                    i5 = this.f19606a.getLargestMainSize();
                }
                i6 = this.f19606a.getPaddingLeft();
                i4 = this.f19606a.getPaddingRight();
            } else if (flexDirection2 == 2 || flexDirection2 == 3) {
                int mode2 = View.MeasureSpec.getMode(i2);
                i5 = View.MeasureSpec.getSize(i2);
                if (mode2 != 1073741824) {
                    i5 = this.f19606a.getLargestMainSize();
                }
                i6 = this.f19606a.getPaddingTop();
                i4 = this.f19606a.getPaddingBottom();
            } else {
                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
            }
            int i7 = i6 + i4;
            int i8 = 0;
            int[] iArr = this.f19608c;
            if (iArr != null) {
                i8 = iArr[i3];
            }
            List<FlexLine> flexLinesInternal = this.f19606a.getFlexLinesInternal();
            int size = flexLinesInternal.size();
            while (i8 < size) {
                FlexLine bVar = flexLinesInternal.get(i8);
                if (bVar.f19594e < i5) {
                    m2196a(i, i2, bVar, i5, i7, false);
                } else {
                    m2173b(i, i2, bVar, i5, i7, false);
                }
                i8++;
            }
        }
    }

    /* renamed from: a */
    public int[] m2192a(SparseIntArray sparseIntArray) {
        int flexItemCount = this.f19606a.getFlexItemCount();
        return m2194a(flexItemCount, m2201a(flexItemCount), sparseIntArray);
    }

    @NonNull
    /* renamed from: a */
    public final List<C5890c> m2201a(int i) {
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            C5890c cVar = new C5890c();
            cVar.f19614c = ((FlexItem) this.f19606a.mo2208b(i2).getLayoutParams()).getOrder();
            cVar.f19613b = i2;
            arrayList.add(cVar);
        }
        return arrayList;
    }

    /* renamed from: a */
    public final int[] m2194a(int i, List<C5890c> list, SparseIntArray sparseIntArray) {
        Collections.sort(list);
        sparseIntArray.clear();
        int[] iArr = new int[i];
        int i2 = 0;
        for (C5890c cVar : list) {
            int i3 = cVar.f19613b;
            iArr[i2] = i3;
            sparseIntArray.append(i3, cVar.f19614c);
            i2++;
        }
        return iArr;
    }

    /* renamed from: a */
    public void m2183a(C5889b bVar, int i, int i2) {
        m2182a(bVar, i, i2, Integer.MAX_VALUE, 0, -1, (List<FlexLine>) null);
    }

    /* renamed from: a */
    public void m2181a(C5889b bVar, int i, int i2, int i3, int i4, @Nullable List<FlexLine> list) {
        m2182a(bVar, i, i2, i3, i4, -1, list);
    }

    /* renamed from: a */
    public void m2182a(C5889b bVar, int i, int i2, int i3, int i4, int i5, @Nullable List<FlexLine> list) {
        int i6;
        C5889b bVar2;
        int i7;
        View view;
        int i8;
        int i9;
        int i10;
        int i11;
        FlexLine bVar3;
        int i12 = i;
        int i13 = i2;
        int i14 = i5;
        boolean a = this.f19606a.mo2216a();
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        ArrayList arrayList = list == null ? new ArrayList() : list;
        bVar.f19611a = arrayList;
        boolean z = i14 == -1;
        int d = m2156d(a);
        int b = m2164b(a);
        int c = m2160c(a);
        int a2 = m2177a(a);
        FlexLine bVar4 = new FlexLine();
        int i15 = i4;
        bVar4.f19604o = i15;
        int i16 = b + d;
        bVar4.f19594e = i16;
        int flexItemCount = this.f19606a.getFlexItemCount();
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        int i20 = Integer.MIN_VALUE;
        while (true) {
            if (i15 >= flexItemCount) {
                i6 = i18;
                bVar2 = bVar;
                break;
            }
            View a3 = this.f19606a.mo2215a(i15);
            if (a3 == null) {
                if (m2197a(i15, flexItemCount, bVar4)) {
                    m2178a(arrayList, bVar4, i15, i17);
                }
            } else if (a3.getVisibility() == 8) {
                bVar4.f19598i++;
                bVar4.f19597h++;
                if (m2197a(i15, flexItemCount, bVar4)) {
                    m2178a(arrayList, bVar4, i15, i17);
                }
            } else {
                FlexItem flexItem = (FlexItem) a3.getLayoutParams();
                if (flexItem.mo13974a() == 4) {
                    bVar4.f19603n.add(Integer.valueOf(i15));
                }
                int f = m2152f(flexItem, a);
                if (flexItem.mo13967h() != -1.0f && mode == 1073741824) {
                    f = Math.round(size * flexItem.mo13967h());
                }
                if (a) {
                    int a4 = this.f19606a.mo2214a(i12, i16 + m2158d(flexItem, true) + m2167b(flexItem, true), f);
                    size = size;
                    mode = mode;
                    int b2 = this.f19606a.mo2207b(i13, c + a2 + m2162c(flexItem, true) + m2184a(flexItem, true) + i17, m2154e(flexItem, true));
                    a3.measure(a4, b2);
                    m2198a(i15, a4, b2, a3);
                    i7 = a4;
                } else {
                    size = size;
                    mode = mode;
                    int a5 = this.f19606a.mo2214a(i13, c + a2 + m2162c(flexItem, false) + m2184a(flexItem, false) + i17, m2154e(flexItem, false));
                    int b3 = this.f19606a.mo2207b(i12, m2158d(flexItem, false) + i16 + m2167b(flexItem, false), f);
                    a3.measure(a5, b3);
                    m2198a(i15, a5, b3, a3);
                    i7 = b3;
                }
                this.f19606a.mo2213a(i15, a3);
                m2191a(a3, i15);
                i18 = View.combineMeasuredStates(i18, a3.getMeasuredState());
                int i21 = i17;
                arrayList = arrayList;
                if (m2189a(a3, mode, size, bVar4.f19594e, m2167b(flexItem, a) + m2168b(a3, a) + m2158d(flexItem, a), flexItem, i15, i19, arrayList.size())) {
                    if (bVar4.m2203c() > 0) {
                        if (i15 > 0) {
                            i11 = i15 - 1;
                            bVar3 = bVar4;
                        } else {
                            bVar3 = bVar4;
                            i11 = 0;
                        }
                        m2178a(arrayList, bVar3, i11, i21);
                        i10 = bVar3.f19596g + i21;
                    } else {
                        i10 = i21;
                    }
                    if (!a) {
                        i13 = i2;
                        view = a3;
                        i15 = i15;
                        if (flexItem.getWidth() == -1) {
                            FlexContainer aVar = this.f19606a;
                            view.measure(aVar.mo2214a(i13, aVar.getPaddingLeft() + this.f19606a.getPaddingRight() + flexItem.mo13970e() + flexItem.mo13966i() + i10, flexItem.getWidth()), i7);
                            m2191a(view, i15);
                        }
                    } else if (flexItem.getHeight() == -1) {
                        FlexContainer aVar2 = this.f19606a;
                        i13 = i2;
                        i15 = i15;
                        view = a3;
                        view.measure(i7, aVar2.mo2207b(i13, aVar2.getPaddingTop() + this.f19606a.getPaddingBottom() + flexItem.mo13969f() + flexItem.mo13971d() + i10, flexItem.getHeight()));
                        m2191a(view, i15);
                    } else {
                        i13 = i2;
                        view = a3;
                        i15 = i15;
                    }
                    bVar4 = new FlexLine();
                    bVar4.f19597h = 1;
                    i16 = i16;
                    bVar4.f19594e = i16;
                    bVar4.f19604o = i15;
                    i21 = i10;
                    i9 = 0;
                    i8 = Integer.MIN_VALUE;
                } else {
                    i13 = i2;
                    view = a3;
                    i15 = i15;
                    bVar4 = bVar4;
                    i16 = i16;
                    bVar4.f19597h++;
                    i9 = i19 + 1;
                    i8 = i20;
                }
                int[] iArr = this.f19608c;
                if (iArr != null) {
                    iArr[i15] = arrayList.size();
                }
                bVar4.f19594e += m2168b(view, a) + m2158d(flexItem, a) + m2167b(flexItem, a);
                bVar4.f19599j += flexItem.mo13968g();
                bVar4.f19600k += flexItem.mo13973b();
                this.f19606a.mo2210a(view, i15, i9, bVar4);
                int max = Math.max(i8, m2185a(view, a) + m2162c(flexItem, a) + m2184a(flexItem, a) + this.f19606a.mo2212a(view));
                bVar4.f19596g = Math.max(bVar4.f19596g, max);
                if (a) {
                    if (this.f19606a.getFlexWrap() != 2) {
                        bVar4.f19601l = Math.max(bVar4.f19601l, view.getBaseline() + flexItem.mo13969f());
                    } else {
                        bVar4.f19601l = Math.max(bVar4.f19601l, (view.getMeasuredHeight() - view.getBaseline()) + flexItem.mo13971d());
                    }
                }
                flexItemCount = flexItemCount;
                if (m2197a(i15, flexItemCount, bVar4)) {
                    m2178a(arrayList, bVar4, i15, i21);
                    i21 += bVar4.f19596g;
                }
                i14 = i5;
                if (i14 != -1 && arrayList.size() > 0) {
                    if (arrayList.get(arrayList.size() - 1).f19605p >= i14 && i15 >= i14 && !z) {
                        i21 = -bVar4.m2206a();
                        z = true;
                        if (i21 <= i3 && z) {
                            bVar2 = bVar;
                            i6 = i18;
                            break;
                        }
                        i19 = i9;
                        i20 = max;
                        i17 = i21;
                        i15++;
                        i12 = i;
                    }
                }
                if (i21 <= i3) {
                }
                i19 = i9;
                i20 = max;
                i17 = i21;
                i15++;
                i12 = i;
            }
            size = size;
            mode = mode;
            i13 = i13;
            arrayList = arrayList;
            i16 = i16;
            flexItemCount = flexItemCount;
            i15++;
            i12 = i;
        }
        bVar2.f19612b = i6;
    }

    /* renamed from: b */
    public final void m2176b(int i) {
        boolean[] zArr = this.f19607b;
        if (zArr == null) {
            if (i < 10) {
                i = 10;
            }
            this.f19607b = new boolean[i];
        } else if (zArr.length < i) {
            int length = zArr.length * 2;
            if (length >= i) {
                i = length;
            }
            this.f19607b = new boolean[i];
        } else {
            Arrays.fill(zArr, false);
        }
    }

    /* renamed from: b */
    public final void m2173b(int i, int i2, FlexLine bVar, int i3, int i4, boolean z) {
        int i5;
        int i6;
        int i7;
        int i8 = bVar.f19594e;
        float f = bVar.f19600k;
        float f2 = 0.0f;
        if (f > 0.0f && i3 <= i8) {
            float f3 = (i8 - i3) / f;
            bVar.f19594e = i4 + bVar.f19595f;
            if (!z) {
                bVar.f19596g = Integer.MIN_VALUE;
            }
            int i9 = 0;
            boolean z2 = false;
            float f4 = 0.0f;
            int i10 = 0;
            while (i9 < bVar.f19597h) {
                int i11 = bVar.f19604o + i9;
                View a = this.f19606a.mo2215a(i11);
                if (a == null || a.getVisibility() == 8) {
                    i8 = i8;
                    i5 = i9;
                } else {
                    FlexItem flexItem = (FlexItem) a.getLayoutParams();
                    int flexDirection = this.f19606a.getFlexDirection();
                    if (flexDirection == 0 || flexDirection == 1) {
                        i8 = i8;
                        int measuredWidth = a.getMeasuredWidth();
                        long[] jArr = this.f19610e;
                        if (jArr != null) {
                            measuredWidth = m2171b(jArr[i11]);
                        }
                        int measuredHeight = a.getMeasuredHeight();
                        long[] jArr2 = this.f19610e;
                        if (jArr2 != null) {
                            measuredHeight = m2193a(jArr2[i11]);
                        }
                        if (this.f19607b[i11] || flexItem.mo13973b() <= 0.0f) {
                            i5 = i9;
                            i7 = measuredWidth;
                        } else {
                            float b = measuredWidth - (flexItem.mo13973b() * f3);
                            i5 = i9;
                            if (i5 == bVar.f19597h - 1) {
                                b += f4;
                                f4 = 0.0f;
                            }
                            int round = Math.round(b);
                            if (round < flexItem.mo13972c()) {
                                round = flexItem.mo13972c();
                                this.f19607b[i11] = true;
                                bVar.f19600k -= flexItem.mo13973b();
                                z2 = true;
                            } else {
                                f4 += b - round;
                                double d = f4;
                                if (d > 1.0d) {
                                    round++;
                                    f4 -= 1.0f;
                                } else if (d < -1.0d) {
                                    round--;
                                    f4 += 1.0f;
                                }
                            }
                            int a2 = m2195a(i2, flexItem, bVar.f19602m);
                            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(round, AntiCollisionHashMap.MAXIMUM_CAPACITY);
                            a.measure(makeMeasureSpec, a2);
                            i7 = a.getMeasuredWidth();
                            measuredHeight = a.getMeasuredHeight();
                            m2198a(i11, makeMeasureSpec, a2, a);
                            this.f19606a.mo2213a(i11, a);
                        }
                        i6 = Math.max(i10, measuredHeight + flexItem.mo13969f() + flexItem.mo13971d() + this.f19606a.mo2212a(a));
                        bVar.f19594e += i7 + flexItem.mo13970e() + flexItem.mo13966i();
                    } else {
                        int measuredHeight2 = a.getMeasuredHeight();
                        long[] jArr3 = this.f19610e;
                        if (jArr3 != null) {
                            measuredHeight2 = m2193a(jArr3[i11]);
                        }
                        int measuredWidth2 = a.getMeasuredWidth();
                        long[] jArr4 = this.f19610e;
                        if (jArr4 != null) {
                            measuredWidth2 = m2171b(jArr4[i11]);
                        }
                        if (this.f19607b[i11] || flexItem.mo13973b() <= f2) {
                            i8 = i8;
                            i5 = i9;
                        } else {
                            float b2 = measuredHeight2 - (flexItem.mo13973b() * f3);
                            if (i9 == bVar.f19597h - 1) {
                                b2 += f4;
                                f4 = 0.0f;
                            }
                            int round2 = Math.round(b2);
                            if (round2 < flexItem.mo13965j()) {
                                round2 = flexItem.mo13965j();
                                this.f19607b[i11] = true;
                                bVar.f19600k -= flexItem.mo13973b();
                                i8 = i8;
                                i5 = i9;
                                z2 = true;
                            } else {
                                f4 += b2 - round2;
                                i8 = i8;
                                i5 = i9;
                                double d2 = f4;
                                if (d2 > 1.0d) {
                                    round2++;
                                    f4 -= 1.0f;
                                } else if (d2 < -1.0d) {
                                    round2--;
                                    f4 += 1.0f;
                                }
                            }
                            int b3 = m2172b(i, flexItem, bVar.f19602m);
                            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(round2, AntiCollisionHashMap.MAXIMUM_CAPACITY);
                            a.measure(b3, makeMeasureSpec2);
                            measuredWidth2 = a.getMeasuredWidth();
                            int measuredHeight3 = a.getMeasuredHeight();
                            m2198a(i11, b3, makeMeasureSpec2, a);
                            this.f19606a.mo2213a(i11, a);
                            measuredHeight2 = measuredHeight3;
                        }
                        i6 = Math.max(i10, measuredWidth2 + flexItem.mo13970e() + flexItem.mo13966i() + this.f19606a.mo2212a(a));
                        bVar.f19594e += measuredHeight2 + flexItem.mo13969f() + flexItem.mo13971d();
                    }
                    bVar.f19596g = Math.max(bVar.f19596g, i6);
                    i10 = i6;
                }
                i9 = i5 + 1;
                f2 = 0.0f;
            }
            if (z2 && i8 != bVar.f19594e) {
                m2173b(i, i2, bVar, i3, i4, true);
            }
        }
    }

    /* renamed from: b */
    public final int m2172b(int i, FlexItem flexItem, int i2) {
        FlexContainer aVar = this.f19606a;
        int a = aVar.mo2214a(i, aVar.getPaddingLeft() + this.f19606a.getPaddingRight() + flexItem.mo13970e() + flexItem.mo13966i() + i2, flexItem.getWidth());
        int size = View.MeasureSpec.getSize(a);
        if (size > flexItem.mo13962m()) {
            return View.MeasureSpec.makeMeasureSpec(flexItem.mo13962m(), View.MeasureSpec.getMode(a));
        }
        return size < flexItem.mo13972c() ? View.MeasureSpec.makeMeasureSpec(flexItem.mo13972c(), View.MeasureSpec.getMode(a)) : a;
    }

    /* renamed from: b */
    public final void m2169b(View view, int i, int i2) {
        int i3;
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int min = Math.min(Math.max(((i - flexItem.mo13969f()) - flexItem.mo13971d()) - this.f19606a.mo2212a(view), flexItem.mo13965j()), flexItem.mo13963l());
        long[] jArr = this.f19610e;
        if (jArr != null) {
            i3 = m2171b(jArr[i2]);
        } else {
            i3 = view.getMeasuredWidth();
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, AntiCollisionHashMap.MAXIMUM_CAPACITY);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min, AntiCollisionHashMap.MAXIMUM_CAPACITY);
        view.measure(makeMeasureSpec, makeMeasureSpec2);
        m2198a(i2, makeMeasureSpec, makeMeasureSpec2, view);
        this.f19606a.mo2213a(i2, view);
    }

    /* renamed from: a */
    public final int m2177a(boolean z) {
        if (z) {
            return this.f19606a.getPaddingBottom();
        }
        return this.f19606a.getPaddingEnd();
    }

    /* renamed from: a */
    public final int m2185a(View view, boolean z) {
        if (z) {
            return view.getMeasuredHeight();
        }
        return view.getMeasuredWidth();
    }

    /* renamed from: a */
    public final int m2184a(FlexItem flexItem, boolean z) {
        if (z) {
            return flexItem.mo13971d();
        }
        return flexItem.mo13966i();
    }

    /* renamed from: a */
    public final boolean m2189a(View view, int i, int i2, int i3, int i4, FlexItem flexItem, int i5, int i6, int i7) {
        if (this.f19606a.getFlexWrap() == 0) {
            return false;
        }
        if (flexItem.mo13964k()) {
            return true;
        }
        if (i == 0) {
            return false;
        }
        int maxLine = this.f19606a.getMaxLine();
        if (maxLine != -1 && maxLine <= i7 + 1) {
            return false;
        }
        int a = this.f19606a.mo2211a(view, i5, i6);
        if (a > 0) {
            i4 += a;
        }
        return i2 < i3 + i4;
    }

    /* renamed from: a */
    public final boolean m2197a(int i, int i2, FlexLine bVar) {
        return i == i2 - 1 && bVar.m2203c() != 0;
    }

    /* renamed from: a */
    public final void m2178a(List<FlexLine> list, FlexLine bVar, int i, int i2) {
        bVar.f19602m = i2;
        this.f19606a.mo2209a(bVar);
        bVar.f19605p = i;
        list.add(bVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m2191a(android.view.View r7, int r8) {
        /*
            r6 = this;
            android.view.ViewGroup$LayoutParams r0 = r7.getLayoutParams()
            com.slzhibo.library.ui.view.widget.flexbox.FlexItem r0 = (com.slzhibo.library.p018ui.view.widget.flexbox.FlexItem) r0
            int r1 = r7.getMeasuredWidth()
            int r2 = r7.getMeasuredHeight()
            int r3 = r0.mo13972c()
            r4 = 1
            if (r1 >= r3) goto L_0x001b
            int r1 = r0.mo13972c()
        L_0x0019:
            r3 = 1
            goto L_0x0027
        L_0x001b:
            int r3 = r0.mo13962m()
            if (r1 <= r3) goto L_0x0026
            int r1 = r0.mo13962m()
            goto L_0x0019
        L_0x0026:
            r3 = 0
        L_0x0027:
            int r5 = r0.mo13965j()
            if (r2 >= r5) goto L_0x0032
            int r2 = r0.mo13965j()
            goto L_0x003e
        L_0x0032:
            int r5 = r0.mo13963l()
            if (r2 <= r5) goto L_0x003d
            int r2 = r0.mo13963l()
            goto L_0x003e
        L_0x003d:
            r4 = r3
        L_0x003e:
            if (r4 == 0) goto L_0x0055
            r0 = 1073741824(0x40000000, float:2.0)
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r0)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r0)
            r7.measure(r1, r0)
            r6.m2198a(r8, r1, r0, r7)
            e.t.a.h.f.k.p.a r0 = r6.f19606a
            r0.mo2213a(r8, r7)
        L_0x0055:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p067e.p304t.p305a.p316h.p328f.p352k.p384p.FlexboxHelper.m2191a(android.view.View, int):void");
    }

    /* renamed from: a */
    public void m2200a(int i, int i2) {
        m2174b(i, i2, 0);
    }

    /* renamed from: a */
    public final void m2196a(int i, int i2, FlexLine bVar, int i3, int i4, boolean z) {
        int i5;
        int i6;
        int i7;
        double d;
        double d2;
        float f = bVar.f19599j;
        float f2 = 0.0f;
        if (f > 0.0f && i3 >= (i5 = bVar.f19594e)) {
            float f3 = (i3 - i5) / f;
            bVar.f19594e = i4 + bVar.f19595f;
            if (!z) {
                bVar.f19596g = Integer.MIN_VALUE;
            }
            int i8 = 0;
            boolean z2 = false;
            float f4 = 0.0f;
            int i9 = 0;
            while (i8 < bVar.f19597h) {
                int i10 = bVar.f19604o + i8;
                View a = this.f19606a.mo2215a(i10);
                if (a == null || a.getVisibility() == 8) {
                    i5 = i5;
                } else {
                    FlexItem flexItem = (FlexItem) a.getLayoutParams();
                    int flexDirection = this.f19606a.getFlexDirection();
                    if (flexDirection == 0 || flexDirection == 1) {
                        int measuredWidth = a.getMeasuredWidth();
                        long[] jArr = this.f19610e;
                        if (jArr != null) {
                            measuredWidth = m2171b(jArr[i10]);
                        }
                        int measuredHeight = a.getMeasuredHeight();
                        long[] jArr2 = this.f19610e;
                        i5 = i5;
                        if (jArr2 != null) {
                            measuredHeight = m2193a(jArr2[i10]);
                        }
                        if (this.f19607b[i10] || flexItem.mo13968g() <= 0.0f) {
                            i7 = measuredWidth;
                        } else {
                            float g = measuredWidth + (flexItem.mo13968g() * f3);
                            if (i8 == bVar.f19597h - 1) {
                                g += f4;
                                f4 = 0.0f;
                            }
                            int round = Math.round(g);
                            if (round > flexItem.mo13962m()) {
                                round = flexItem.mo13962m();
                                this.f19607b[i10] = true;
                                bVar.f19599j -= flexItem.mo13968g();
                                z2 = true;
                            } else {
                                f4 += g - round;
                                double d3 = f4;
                                if (d3 > 1.0d) {
                                    round++;
                                    Double.isNaN(d3);
                                    d = d3 - 1.0d;
                                } else if (d3 < -1.0d) {
                                    round--;
                                    Double.isNaN(d3);
                                    d = d3 + 1.0d;
                                }
                                f4 = (float) d;
                            }
                            int a2 = m2195a(i2, flexItem, bVar.f19602m);
                            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(round, AntiCollisionHashMap.MAXIMUM_CAPACITY);
                            a.measure(makeMeasureSpec, a2);
                            i7 = a.getMeasuredWidth();
                            measuredHeight = a.getMeasuredHeight();
                            m2198a(i10, makeMeasureSpec, a2, a);
                            this.f19606a.mo2213a(i10, a);
                        }
                        i6 = Math.max(i9, measuredHeight + flexItem.mo13969f() + flexItem.mo13971d() + this.f19606a.mo2212a(a));
                        bVar.f19594e += i7 + flexItem.mo13970e() + flexItem.mo13966i();
                    } else {
                        int measuredHeight2 = a.getMeasuredHeight();
                        long[] jArr3 = this.f19610e;
                        if (jArr3 != null) {
                            measuredHeight2 = m2193a(jArr3[i10]);
                        }
                        int measuredWidth2 = a.getMeasuredWidth();
                        long[] jArr4 = this.f19610e;
                        if (jArr4 != null) {
                            measuredWidth2 = m2171b(jArr4[i10]);
                        }
                        if (this.f19607b[i10] || flexItem.mo13968g() <= f2) {
                            i5 = i5;
                        } else {
                            float g2 = measuredHeight2 + (flexItem.mo13968g() * f3);
                            if (i8 == bVar.f19597h - 1) {
                                g2 += f4;
                                f4 = 0.0f;
                            }
                            int round2 = Math.round(g2);
                            if (round2 > flexItem.mo13963l()) {
                                round2 = flexItem.mo13963l();
                                this.f19607b[i10] = true;
                                bVar.f19599j -= flexItem.mo13968g();
                                i5 = i5;
                                z2 = true;
                            } else {
                                f4 += g2 - round2;
                                i5 = i5;
                                double d4 = f4;
                                if (d4 > 1.0d) {
                                    round2++;
                                    Double.isNaN(d4);
                                    d2 = d4 - 1.0d;
                                } else if (d4 < -1.0d) {
                                    round2--;
                                    Double.isNaN(d4);
                                    d2 = d4 + 1.0d;
                                }
                                f4 = (float) d2;
                            }
                            int b = m2172b(i, flexItem, bVar.f19602m);
                            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(round2, AntiCollisionHashMap.MAXIMUM_CAPACITY);
                            a.measure(b, makeMeasureSpec2);
                            measuredWidth2 = a.getMeasuredWidth();
                            int measuredHeight3 = a.getMeasuredHeight();
                            m2198a(i10, b, makeMeasureSpec2, a);
                            this.f19606a.mo2213a(i10, a);
                            measuredHeight2 = measuredHeight3;
                        }
                        i6 = Math.max(i9, measuredWidth2 + flexItem.mo13970e() + flexItem.mo13966i() + this.f19606a.mo2212a(a));
                        bVar.f19594e += measuredHeight2 + flexItem.mo13969f() + flexItem.mo13971d();
                    }
                    bVar.f19596g = Math.max(bVar.f19596g, i6);
                    i9 = i6;
                }
                i8++;
                f2 = 0.0f;
            }
            if (z2 && i5 != bVar.f19594e) {
                m2196a(i, i2, bVar, i3, i4, true);
            }
        }
    }

    /* renamed from: a */
    public final int m2195a(int i, FlexItem flexItem, int i2) {
        FlexContainer aVar = this.f19606a;
        int b = aVar.mo2207b(i, aVar.getPaddingTop() + this.f19606a.getPaddingBottom() + flexItem.mo13969f() + flexItem.mo13971d() + i2, flexItem.getHeight());
        int size = View.MeasureSpec.getSize(b);
        if (size > flexItem.mo13963l()) {
            return View.MeasureSpec.makeMeasureSpec(flexItem.mo13963l(), View.MeasureSpec.getMode(b));
        }
        return size < flexItem.mo13965j() ? View.MeasureSpec.makeMeasureSpec(flexItem.mo13965j(), View.MeasureSpec.getMode(b)) : b;
    }

    /* renamed from: a */
    public void m2199a(int i, int i2, int i3) {
        int i4;
        int i5;
        int flexDirection = this.f19606a.getFlexDirection();
        if (flexDirection == 0 || flexDirection == 1) {
            i5 = View.MeasureSpec.getMode(i2);
            i4 = View.MeasureSpec.getSize(i2);
        } else if (flexDirection == 2 || flexDirection == 3) {
            int mode = View.MeasureSpec.getMode(i);
            i4 = View.MeasureSpec.getSize(i);
            i5 = mode;
        } else {
            throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
        }
        List<FlexLine> flexLinesInternal = this.f19606a.getFlexLinesInternal();
        if (i5 == 1073741824) {
            int sumOfCrossSize = this.f19606a.getSumOfCrossSize() + i3;
            int i6 = 0;
            if (flexLinesInternal.size() == 1) {
                flexLinesInternal.get(0).f19596g = i4 - i3;
            } else if (flexLinesInternal.size() >= 2) {
                int alignContent = this.f19606a.getAlignContent();
                if (alignContent == 1) {
                    int i7 = i4 - sumOfCrossSize;
                    FlexLine bVar = new FlexLine();
                    bVar.f19596g = i7;
                    flexLinesInternal.add(0, bVar);
                } else if (alignContent == 2) {
                    this.f19606a.setFlexLines(m2179a(flexLinesInternal, i4, sumOfCrossSize));
                } else if (alignContent != 3) {
                    if (alignContent != 4) {
                        if (alignContent == 5 && sumOfCrossSize < i4) {
                            float size = (i4 - sumOfCrossSize) / flexLinesInternal.size();
                            int size2 = flexLinesInternal.size();
                            float f = 0.0f;
                            while (i6 < size2) {
                                FlexLine bVar2 = flexLinesInternal.get(i6);
                                float f2 = bVar2.f19596g + size;
                                if (i6 == flexLinesInternal.size() - 1) {
                                    f2 += f;
                                    f = 0.0f;
                                }
                                int round = Math.round(f2);
                                f += f2 - round;
                                if (f > 1.0f) {
                                    round++;
                                    f -= 1.0f;
                                } else if (f < -1.0f) {
                                    round--;
                                    f += 1.0f;
                                }
                                bVar2.f19596g = round;
                                i6++;
                            }
                        }
                    } else if (sumOfCrossSize >= i4) {
                        this.f19606a.setFlexLines(m2179a(flexLinesInternal, i4, sumOfCrossSize));
                    } else {
                        int size3 = (i4 - sumOfCrossSize) / (flexLinesInternal.size() * 2);
                        ArrayList arrayList = new ArrayList();
                        FlexLine bVar3 = new FlexLine();
                        bVar3.f19596g = size3;
                        for (FlexLine bVar4 : flexLinesInternal) {
                            arrayList.add(bVar3);
                            arrayList.add(bVar4);
                            arrayList.add(bVar3);
                        }
                        this.f19606a.setFlexLines(arrayList);
                    }
                } else if (sumOfCrossSize < i4) {
                    float size4 = (i4 - sumOfCrossSize) / (flexLinesInternal.size() - 1);
                    ArrayList arrayList2 = new ArrayList();
                    int size5 = flexLinesInternal.size();
                    float f3 = 0.0f;
                    while (i6 < size5) {
                        arrayList2.add(flexLinesInternal.get(i6));
                        if (i6 != flexLinesInternal.size() - 1) {
                            FlexLine bVar5 = new FlexLine();
                            if (i6 == flexLinesInternal.size() - 2) {
                                bVar5.f19596g = Math.round(f3 + size4);
                                f3 = 0.0f;
                            } else {
                                bVar5.f19596g = Math.round(size4);
                            }
                            int i8 = bVar5.f19596g;
                            f3 += size4 - i8;
                            if (f3 > 1.0f) {
                                bVar5.f19596g = i8 + 1;
                                f3 -= 1.0f;
                            } else if (f3 < -1.0f) {
                                bVar5.f19596g = i8 - 1;
                                f3 += 1.0f;
                            }
                            arrayList2.add(bVar5);
                        }
                        i6++;
                    }
                    this.f19606a.setFlexLines(arrayList2);
                }
            }
        }
    }

    /* renamed from: a */
    public final List<FlexLine> m2179a(List<FlexLine> list, int i, int i2) {
        ArrayList arrayList = new ArrayList();
        FlexLine bVar = new FlexLine();
        bVar.f19596g = (i - i2) / 2;
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (i3 == 0) {
                arrayList.add(bVar);
            }
            arrayList.add(list.get(i3));
            if (i3 == list.size() - 1) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public void m2202a() {
        m2153f(0);
    }

    /* renamed from: a */
    public final void m2190a(View view, int i, int i2) {
        int i3;
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int min = Math.min(Math.max(((i - flexItem.mo13970e()) - flexItem.mo13966i()) - this.f19606a.mo2212a(view), flexItem.mo13972c()), flexItem.mo13962m());
        long[] jArr = this.f19610e;
        if (jArr != null) {
            i3 = m2193a(jArr[i2]);
        } else {
            i3 = view.getMeasuredHeight();
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, AntiCollisionHashMap.MAXIMUM_CAPACITY);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min, AntiCollisionHashMap.MAXIMUM_CAPACITY);
        view.measure(makeMeasureSpec2, makeMeasureSpec);
        m2198a(i2, makeMeasureSpec2, makeMeasureSpec, view);
        this.f19606a.mo2213a(i2, view);
    }

    /* renamed from: a */
    public void m2187a(View view, FlexLine bVar, int i, int i2, int i3, int i4) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int alignItems = this.f19606a.getAlignItems();
        if (flexItem.mo13974a() != -1) {
            alignItems = flexItem.mo13974a();
        }
        int i5 = bVar.f19596g;
        if (alignItems != 0) {
            if (alignItems != 1) {
                if (alignItems == 2) {
                    int measuredHeight = (((i5 - view.getMeasuredHeight()) + flexItem.mo13969f()) - flexItem.mo13971d()) / 2;
                    if (this.f19606a.getFlexWrap() != 2) {
                        int i6 = i2 + measuredHeight;
                        view.layout(i, i6, i3, view.getMeasuredHeight() + i6);
                        return;
                    }
                    int i7 = i2 - measuredHeight;
                    view.layout(i, i7, i3, view.getMeasuredHeight() + i7);
                    return;
                } else if (alignItems != 3) {
                    if (alignItems != 4) {
                        return;
                    }
                } else if (this.f19606a.getFlexWrap() != 2) {
                    int max = Math.max(bVar.f19601l - view.getBaseline(), flexItem.mo13969f());
                    view.layout(i, i2 + max, i3, i4 + max);
                    return;
                } else {
                    int max2 = Math.max((bVar.f19601l - view.getMeasuredHeight()) + view.getBaseline(), flexItem.mo13971d());
                    view.layout(i, i2 - max2, i3, i4 - max2);
                    return;
                }
            } else if (this.f19606a.getFlexWrap() != 2) {
                int i8 = i2 + i5;
                view.layout(i, (i8 - view.getMeasuredHeight()) - flexItem.mo13971d(), i3, i8 - flexItem.mo13971d());
                return;
            } else {
                view.layout(i, (i2 - i5) + view.getMeasuredHeight() + flexItem.mo13969f(), i3, (i4 - i5) + view.getMeasuredHeight() + flexItem.mo13969f());
                return;
            }
        }
        if (this.f19606a.getFlexWrap() != 2) {
            view.layout(i, i2 + flexItem.mo13969f(), i3, i4 + flexItem.mo13969f());
        } else {
            view.layout(i, i2 - flexItem.mo13971d(), i3, i4 - flexItem.mo13971d());
        }
    }

    /* renamed from: a */
    public void m2186a(View view, FlexLine bVar, boolean z, int i, int i2, int i3, int i4) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int alignItems = this.f19606a.getAlignItems();
        if (flexItem.mo13974a() != -1) {
            alignItems = flexItem.mo13974a();
        }
        int i5 = bVar.f19596g;
        if (alignItems != 0) {
            if (alignItems != 1) {
                if (alignItems == 2) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                    int measuredWidth = (((i5 - view.getMeasuredWidth()) + MarginLayoutParamsCompat.getMarginStart(marginLayoutParams)) - MarginLayoutParamsCompat.getMarginEnd(marginLayoutParams)) / 2;
                    if (!z) {
                        view.layout(i + measuredWidth, i2, i3 + measuredWidth, i4);
                        return;
                    } else {
                        view.layout(i - measuredWidth, i2, i3 - measuredWidth, i4);
                        return;
                    }
                } else if (!(alignItems == 3 || alignItems == 4)) {
                    return;
                }
            } else if (!z) {
                view.layout(((i + i5) - view.getMeasuredWidth()) - flexItem.mo13966i(), i2, ((i3 + i5) - view.getMeasuredWidth()) - flexItem.mo13966i(), i4);
                return;
            } else {
                view.layout((i - i5) + view.getMeasuredWidth() + flexItem.mo13970e(), i2, (i3 - i5) + view.getMeasuredWidth() + flexItem.mo13970e(), i4);
                return;
            }
        }
        if (!z) {
            view.layout(i + flexItem.mo13970e(), i2, i3 + flexItem.mo13970e(), i4);
        } else {
            view.layout(i - flexItem.mo13966i(), i2, i3 - flexItem.mo13966i(), i4);
        }
    }

    /* renamed from: a */
    public final void m2198a(int i, int i2, int i3, View view) {
        long[] jArr = this.f19609d;
        if (jArr != null) {
            jArr[i] = m2175b(i2, i3);
        }
        long[] jArr2 = this.f19610e;
        if (jArr2 != null) {
            jArr2[i] = m2175b(view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    /* renamed from: a */
    public void m2180a(List<FlexLine> list, int i) {
        int i2 = this.f19608c[i];
        if (i2 == -1) {
            i2 = 0;
        }
        for (int size = list.size() - 1; size >= i2; size--) {
            list.remove(size);
        }
        int[] iArr = this.f19608c;
        int length = iArr.length - 1;
        if (i > length) {
            Arrays.fill(iArr, -1);
        } else {
            Arrays.fill(iArr, i, length, -1);
        }
        long[] jArr = this.f19609d;
        int length2 = jArr.length - 1;
        if (i > length2) {
            Arrays.fill(jArr, 0L);
        } else {
            Arrays.fill(jArr, i, length2, 0L);
        }
    }
}
