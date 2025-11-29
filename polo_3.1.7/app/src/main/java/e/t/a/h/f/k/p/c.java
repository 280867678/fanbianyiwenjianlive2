package e.t.a.h.f.k.p;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.VisibleForTesting;
import android.support.v4.view.MarginLayoutParamsCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import com.alibaba.fastjson.util.AntiCollisionHashMap;
import com.slzhibo.library.ui.view.widget.flexbox.FlexItem;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: FlexboxHelper.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public final e.t.a.h.f.k.p.a f13539a;

    /* renamed from: b  reason: collision with root package name */
    public boolean[] f13540b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    public int[] f13541c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    public long[] f13542d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    public long[] f13543e;

    /* compiled from: FlexboxHelper.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public List<e.t.a.h.f.k.p.b> f13544a;

        /* renamed from: b  reason: collision with root package name */
        public int f13545b;

        public void a() {
            this.f13544a = null;
            this.f13545b = 0;
        }
    }

    /* compiled from: FlexboxHelper.java */
    /* renamed from: e.t.a.h.f.k.p.c$c  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0154c implements Comparable<C0154c> {

        /* renamed from: b  reason: collision with root package name */
        public int f13546b;

        /* renamed from: c  reason: collision with root package name */
        public int f13547c;

        public C0154c() {
        }

        /* renamed from: a */
        public int compareTo(@NonNull C0154c cVar) {
            int i2 = this.f13547c;
            int i3 = cVar.f13547c;
            return i2 != i3 ? i2 - i3 : this.f13546b - cVar.f13546b;
        }

        public String toString() {
            return "Order{order=" + this.f13547c + ", index=" + this.f13546b + '}';
        }
    }

    public c(e.t.a.h.f.k.p.a aVar) {
        this.f13539a = aVar;
    }

    public int a(long j) {
        return (int) (j >> 32);
    }

    public int[] a(View view, int i2, ViewGroup.LayoutParams layoutParams, SparseIntArray sparseIntArray) {
        int flexItemCount = this.f13539a.getFlexItemCount();
        List<C0154c> a2 = a(flexItemCount);
        C0154c cVar = new C0154c();
        if (view == null || !(layoutParams instanceof FlexItem)) {
            cVar.f13547c = 1;
        } else {
            cVar.f13547c = ((FlexItem) layoutParams).getOrder();
        }
        if (i2 == -1 || i2 == flexItemCount) {
            cVar.f13546b = flexItemCount;
        } else if (i2 < this.f13539a.getFlexItemCount()) {
            cVar.f13546b = i2;
            while (i2 < flexItemCount) {
                a2.get(i2).f13546b++;
                i2++;
            }
        } else {
            cVar.f13546b = flexItemCount;
        }
        a2.add(cVar);
        return a(flexItemCount + 1, a2, sparseIntArray);
    }

    public int b(long j) {
        return (int) j;
    }

    @VisibleForTesting
    public long b(int i2, int i3) {
        return (i2 & 4294967295L) | (i3 << 32);
    }

    public boolean b(SparseIntArray sparseIntArray) {
        int flexItemCount = this.f13539a.getFlexItemCount();
        if (sparseIntArray.size() != flexItemCount) {
            return true;
        }
        for (int i2 = 0; i2 < flexItemCount; i2++) {
            View b2 = this.f13539a.b(i2);
            if (!(b2 == null || ((FlexItem) b2.getLayoutParams()).getOrder() == sparseIntArray.get(i2))) {
                return true;
            }
        }
        return false;
    }

    public void c(b bVar, int i2, int i3, int i4, int i5, @Nullable List<e.t.a.h.f.k.p.b> list) {
        a(bVar, i3, i2, i4, i5, -1, list);
    }

    public void d(b bVar, int i2, int i3, int i4, int i5, List<e.t.a.h.f.k.p.b> list) {
        a(bVar, i3, i2, i4, 0, i5, list);
    }

    public final int e(FlexItem flexItem, boolean z) {
        if (z) {
            return flexItem.getHeight();
        }
        return flexItem.getWidth();
    }

    public final int f(FlexItem flexItem, boolean z) {
        if (z) {
            return flexItem.getWidth();
        }
        return flexItem.getHeight();
    }

    public final int c(boolean z) {
        if (z) {
            return this.f13539a.getPaddingTop();
        }
        return this.f13539a.getPaddingStart();
    }

    public final int d(boolean z) {
        if (z) {
            return this.f13539a.getPaddingStart();
        }
        return this.f13539a.getPaddingTop();
    }

    public void e(int i2) {
        long[] jArr = this.f13543e;
        if (jArr == null) {
            if (i2 < 10) {
                i2 = 10;
            }
            this.f13543e = new long[i2];
        } else if (jArr.length < i2) {
            int length = jArr.length * 2;
            if (length >= i2) {
                i2 = length;
            }
            this.f13543e = Arrays.copyOf(this.f13543e, i2);
        }
    }

    public void f(int i2) {
        View a2;
        if (i2 < this.f13539a.getFlexItemCount()) {
            int flexDirection = this.f13539a.getFlexDirection();
            if (this.f13539a.getAlignItems() == 4) {
                int[] iArr = this.f13541c;
                List<e.t.a.h.f.k.p.b> flexLinesInternal = this.f13539a.getFlexLinesInternal();
                int size = flexLinesInternal.size();
                for (int i3 = iArr != null ? iArr[i2] : 0; i3 < size; i3++) {
                    e.t.a.h.f.k.p.b bVar = flexLinesInternal.get(i3);
                    int i4 = bVar.f13537h;
                    for (int i5 = 0; i5 < i4; i5++) {
                        int i6 = bVar.o + i5;
                        if (!(i5 >= this.f13539a.getFlexItemCount() || (a2 = this.f13539a.a(i6)) == null || a2.getVisibility() == 8)) {
                            FlexItem flexItem = (FlexItem) a2.getLayoutParams();
                            if (flexItem.a() == -1 || flexItem.a() == 4) {
                                if (flexDirection == 0 || flexDirection == 1) {
                                    b(a2, bVar.f13536g, i6);
                                } else if (flexDirection == 2 || flexDirection == 3) {
                                    a(a2, bVar.f13536g, i6);
                                } else {
                                    throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
                                }
                            }
                        }
                    }
                }
                return;
            }
            for (e.t.a.h.f.k.p.b bVar2 : this.f13539a.getFlexLinesInternal()) {
                for (Integer num : bVar2.n) {
                    View a3 = this.f13539a.a(num.intValue());
                    if (flexDirection == 0 || flexDirection == 1) {
                        b(a3, bVar2.f13536g, num.intValue());
                    } else if (flexDirection == 2 || flexDirection == 3) {
                        a(a3, bVar2.f13536g, num.intValue());
                    } else {
                        throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
                    }
                }
            }
        }
    }

    public final int c(FlexItem flexItem, boolean z) {
        if (z) {
            return flexItem.f();
        }
        return flexItem.e();
    }

    public final int d(FlexItem flexItem, boolean z) {
        if (z) {
            return flexItem.e();
        }
        return flexItem.f();
    }

    public void b(b bVar, int i2, int i3, int i4, int i5, List<e.t.a.h.f.k.p.b> list) {
        a(bVar, i2, i3, i4, 0, i5, list);
    }

    public void c(int i2) {
        int[] iArr = this.f13541c;
        if (iArr == null) {
            if (i2 < 10) {
                i2 = 10;
            }
            this.f13541c = new int[i2];
        } else if (iArr.length < i2) {
            int length = iArr.length * 2;
            if (length >= i2) {
                i2 = length;
            }
            this.f13541c = Arrays.copyOf(this.f13541c, i2);
        }
    }

    public void d(int i2) {
        long[] jArr = this.f13542d;
        if (jArr == null) {
            if (i2 < 10) {
                i2 = 10;
            }
            this.f13542d = new long[i2];
        } else if (jArr.length < i2) {
            int length = jArr.length * 2;
            if (length >= i2) {
                i2 = length;
            }
            this.f13542d = Arrays.copyOf(this.f13542d, i2);
        }
    }

    public void b(b bVar, int i2, int i3) {
        a(bVar, i3, i2, Integer.MAX_VALUE, 0, -1, (List<e.t.a.h.f.k.p.b>) null);
    }

    public final int b(boolean z) {
        if (z) {
            return this.f13539a.getPaddingEnd();
        }
        return this.f13539a.getPaddingBottom();
    }

    public final int b(View view, boolean z) {
        if (z) {
            return view.getMeasuredWidth();
        }
        return view.getMeasuredHeight();
    }

    public final int b(FlexItem flexItem, boolean z) {
        if (z) {
            return flexItem.i();
        }
        return flexItem.d();
    }

    public void b(int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        b(this.f13539a.getFlexItemCount());
        if (i4 < this.f13539a.getFlexItemCount()) {
            int flexDirection = this.f13539a.getFlexDirection();
            int flexDirection2 = this.f13539a.getFlexDirection();
            if (flexDirection2 == 0 || flexDirection2 == 1) {
                int mode = View.MeasureSpec.getMode(i2);
                i6 = View.MeasureSpec.getSize(i2);
                if (mode != 1073741824) {
                    i6 = this.f13539a.getLargestMainSize();
                }
                i7 = this.f13539a.getPaddingLeft();
                i5 = this.f13539a.getPaddingRight();
            } else if (flexDirection2 == 2 || flexDirection2 == 3) {
                int mode2 = View.MeasureSpec.getMode(i3);
                i6 = View.MeasureSpec.getSize(i3);
                if (mode2 != 1073741824) {
                    i6 = this.f13539a.getLargestMainSize();
                }
                i7 = this.f13539a.getPaddingTop();
                i5 = this.f13539a.getPaddingBottom();
            } else {
                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
            }
            int i8 = i7 + i5;
            int i9 = 0;
            int[] iArr = this.f13541c;
            if (iArr != null) {
                i9 = iArr[i4];
            }
            List<e.t.a.h.f.k.p.b> flexLinesInternal = this.f13539a.getFlexLinesInternal();
            int size = flexLinesInternal.size();
            while (i9 < size) {
                e.t.a.h.f.k.p.b bVar = flexLinesInternal.get(i9);
                if (bVar.f13534e < i6) {
                    a(i2, i3, bVar, i6, i8, false);
                } else {
                    b(i2, i3, bVar, i6, i8, false);
                }
                i9++;
            }
        }
    }

    public int[] a(SparseIntArray sparseIntArray) {
        int flexItemCount = this.f13539a.getFlexItemCount();
        return a(flexItemCount, a(flexItemCount), sparseIntArray);
    }

    @NonNull
    public final List<C0154c> a(int i2) {
        ArrayList arrayList = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            C0154c cVar = new C0154c();
            cVar.f13547c = ((FlexItem) this.f13539a.b(i3).getLayoutParams()).getOrder();
            cVar.f13546b = i3;
            arrayList.add(cVar);
        }
        return arrayList;
    }

    public final int[] a(int i2, List<C0154c> list, SparseIntArray sparseIntArray) {
        Collections.sort(list);
        sparseIntArray.clear();
        int[] iArr = new int[i2];
        int i3 = 0;
        for (C0154c cVar : list) {
            int i4 = cVar.f13546b;
            iArr[i3] = i4;
            sparseIntArray.append(i4, cVar.f13547c);
            i3++;
        }
        return iArr;
    }

    public void a(b bVar, int i2, int i3) {
        a(bVar, i2, i3, Integer.MAX_VALUE, 0, -1, (List<e.t.a.h.f.k.p.b>) null);
    }

    public void a(b bVar, int i2, int i3, int i4, int i5, @Nullable List<e.t.a.h.f.k.p.b> list) {
        a(bVar, i2, i3, i4, i5, -1, list);
    }

    public void a(b bVar, int i2, int i3, int i4, int i5, int i6, @Nullable List<e.t.a.h.f.k.p.b> list) {
        int i7;
        b bVar2;
        int i8;
        View view;
        int i9;
        int i10;
        int i11;
        int i12;
        e.t.a.h.f.k.p.b bVar3;
        int i13 = i2;
        int i14 = i3;
        int i15 = i6;
        boolean a2 = this.f13539a.a();
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        ArrayList arrayList = list == null ? new ArrayList() : list;
        bVar.f13544a = arrayList;
        boolean z = i15 == -1;
        int d2 = d(a2);
        int b2 = b(a2);
        int c2 = c(a2);
        int a3 = a(a2);
        e.t.a.h.f.k.p.b bVar4 = new e.t.a.h.f.k.p.b();
        int i16 = i5;
        bVar4.o = i16;
        int i17 = b2 + d2;
        bVar4.f13534e = i17;
        int flexItemCount = this.f13539a.getFlexItemCount();
        int i18 = 0;
        int i19 = 0;
        int i20 = 0;
        int i21 = Integer.MIN_VALUE;
        while (true) {
            if (i16 >= flexItemCount) {
                i7 = i19;
                bVar2 = bVar;
                break;
            }
            View a4 = this.f13539a.a(i16);
            if (a4 == null) {
                if (a(i16, flexItemCount, bVar4)) {
                    a(arrayList, bVar4, i16, i18);
                }
            } else if (a4.getVisibility() == 8) {
                bVar4.f13538i++;
                bVar4.f13537h++;
                if (a(i16, flexItemCount, bVar4)) {
                    a(arrayList, bVar4, i16, i18);
                }
            } else {
                FlexItem flexItem = (FlexItem) a4.getLayoutParams();
                if (flexItem.a() == 4) {
                    bVar4.n.add(Integer.valueOf(i16));
                }
                int f2 = f(flexItem, a2);
                if (flexItem.h() != -1.0f && mode == 1073741824) {
                    f2 = Math.round(size * flexItem.h());
                }
                if (a2) {
                    int a5 = this.f13539a.a(i13, i17 + d(flexItem, true) + b(flexItem, true), f2);
                    size = size;
                    mode = mode;
                    int b3 = this.f13539a.b(i14, c2 + a3 + c(flexItem, true) + a(flexItem, true) + i18, e(flexItem, true));
                    a4.measure(a5, b3);
                    a(i16, a5, b3, a4);
                    i8 = a5;
                } else {
                    size = size;
                    mode = mode;
                    int a6 = this.f13539a.a(i14, c2 + a3 + c(flexItem, false) + a(flexItem, false) + i18, e(flexItem, false));
                    int b4 = this.f13539a.b(i13, d(flexItem, false) + i17 + b(flexItem, false), f2);
                    a4.measure(a6, b4);
                    a(i16, a6, b4, a4);
                    i8 = b4;
                }
                this.f13539a.a(i16, a4);
                a(a4, i16);
                i19 = View.combineMeasuredStates(i19, a4.getMeasuredState());
                int i22 = i18;
                arrayList = arrayList;
                if (a(a4, mode, size, bVar4.f13534e, b(flexItem, a2) + b(a4, a2) + d(flexItem, a2), flexItem, i16, i20, arrayList.size())) {
                    if (bVar4.c() > 0) {
                        if (i16 > 0) {
                            i12 = i16 - 1;
                            bVar3 = bVar4;
                        } else {
                            bVar3 = bVar4;
                            i12 = 0;
                        }
                        a(arrayList, bVar3, i12, i22);
                        i11 = bVar3.f13536g + i22;
                    } else {
                        i11 = i22;
                    }
                    if (!a2) {
                        i14 = i3;
                        view = a4;
                        i16 = i16;
                        if (flexItem.getWidth() == -1) {
                            e.t.a.h.f.k.p.a aVar = this.f13539a;
                            view.measure(aVar.a(i14, aVar.getPaddingLeft() + this.f13539a.getPaddingRight() + flexItem.e() + flexItem.i() + i11, flexItem.getWidth()), i8);
                            a(view, i16);
                        }
                    } else if (flexItem.getHeight() == -1) {
                        e.t.a.h.f.k.p.a aVar2 = this.f13539a;
                        i14 = i3;
                        i16 = i16;
                        view = a4;
                        view.measure(i8, aVar2.b(i14, aVar2.getPaddingTop() + this.f13539a.getPaddingBottom() + flexItem.f() + flexItem.d() + i11, flexItem.getHeight()));
                        a(view, i16);
                    } else {
                        i14 = i3;
                        view = a4;
                        i16 = i16;
                    }
                    bVar4 = new e.t.a.h.f.k.p.b();
                    bVar4.f13537h = 1;
                    i17 = i17;
                    bVar4.f13534e = i17;
                    bVar4.o = i16;
                    i22 = i11;
                    i10 = 0;
                    i9 = Integer.MIN_VALUE;
                } else {
                    i14 = i3;
                    view = a4;
                    i16 = i16;
                    bVar4 = bVar4;
                    i17 = i17;
                    bVar4.f13537h++;
                    i10 = i20 + 1;
                    i9 = i21;
                }
                int[] iArr = this.f13541c;
                if (iArr != null) {
                    iArr[i16] = arrayList.size();
                }
                bVar4.f13534e += b(view, a2) + d(flexItem, a2) + b(flexItem, a2);
                bVar4.j += flexItem.g();
                bVar4.k += flexItem.b();
                this.f13539a.a(view, i16, i10, bVar4);
                int max = Math.max(i9, a(view, a2) + c(flexItem, a2) + a(flexItem, a2) + this.f13539a.a(view));
                bVar4.f13536g = Math.max(bVar4.f13536g, max);
                if (a2) {
                    if (this.f13539a.getFlexWrap() != 2) {
                        bVar4.l = Math.max(bVar4.l, view.getBaseline() + flexItem.f());
                    } else {
                        bVar4.l = Math.max(bVar4.l, (view.getMeasuredHeight() - view.getBaseline()) + flexItem.d());
                    }
                }
                flexItemCount = flexItemCount;
                if (a(i16, flexItemCount, bVar4)) {
                    a(arrayList, bVar4, i16, i22);
                    i22 += bVar4.f13536g;
                }
                i15 = i6;
                if (i15 != -1 && arrayList.size() > 0) {
                    if (arrayList.get(arrayList.size() - 1).p >= i15 && i16 >= i15 && !z) {
                        i22 = -bVar4.a();
                        z = true;
                        if (i22 <= i4 && z) {
                            bVar2 = bVar;
                            i7 = i19;
                            break;
                        }
                        i20 = i10;
                        i21 = max;
                        i18 = i22;
                        i16++;
                        i13 = i2;
                    }
                }
                if (i22 <= i4) {
                }
                i20 = i10;
                i21 = max;
                i18 = i22;
                i16++;
                i13 = i2;
            }
            size = size;
            mode = mode;
            i14 = i14;
            arrayList = arrayList;
            i17 = i17;
            flexItemCount = flexItemCount;
            i16++;
            i13 = i2;
        }
        bVar2.f13545b = i7;
    }

    public final void b(int i2) {
        boolean[] zArr = this.f13540b;
        if (zArr == null) {
            if (i2 < 10) {
                i2 = 10;
            }
            this.f13540b = new boolean[i2];
        } else if (zArr.length < i2) {
            int length = zArr.length * 2;
            if (length >= i2) {
                i2 = length;
            }
            this.f13540b = new boolean[i2];
        } else {
            Arrays.fill(zArr, false);
        }
    }

    public final void b(int i2, int i3, e.t.a.h.f.k.p.b bVar, int i4, int i5, boolean z) {
        int i6;
        int i7;
        int i8;
        int i9 = bVar.f13534e;
        float f2 = bVar.k;
        float f3 = 0.0f;
        if (f2 > 0.0f && i4 <= i9) {
            float f4 = (i9 - i4) / f2;
            bVar.f13534e = i5 + bVar.f13535f;
            if (!z) {
                bVar.f13536g = Integer.MIN_VALUE;
            }
            int i10 = 0;
            boolean z2 = false;
            float f5 = 0.0f;
            int i11 = 0;
            while (i10 < bVar.f13537h) {
                int i12 = bVar.o + i10;
                View a2 = this.f13539a.a(i12);
                if (a2 == null || a2.getVisibility() == 8) {
                    i9 = i9;
                    i6 = i10;
                } else {
                    FlexItem flexItem = (FlexItem) a2.getLayoutParams();
                    int flexDirection = this.f13539a.getFlexDirection();
                    if (flexDirection == 0 || flexDirection == 1) {
                        i9 = i9;
                        int measuredWidth = a2.getMeasuredWidth();
                        long[] jArr = this.f13543e;
                        if (jArr != null) {
                            measuredWidth = b(jArr[i12]);
                        }
                        int measuredHeight = a2.getMeasuredHeight();
                        long[] jArr2 = this.f13543e;
                        if (jArr2 != null) {
                            measuredHeight = a(jArr2[i12]);
                        }
                        if (this.f13540b[i12] || flexItem.b() <= 0.0f) {
                            i6 = i10;
                            i8 = measuredWidth;
                        } else {
                            float b2 = measuredWidth - (flexItem.b() * f4);
                            i6 = i10;
                            if (i6 == bVar.f13537h - 1) {
                                b2 += f5;
                                f5 = 0.0f;
                            }
                            int round = Math.round(b2);
                            if (round < flexItem.c()) {
                                round = flexItem.c();
                                this.f13540b[i12] = true;
                                bVar.k -= flexItem.b();
                                z2 = true;
                            } else {
                                f5 += b2 - round;
                                double d2 = f5;
                                if (d2 > 1.0d) {
                                    round++;
                                    f5 -= 1.0f;
                                } else if (d2 < -1.0d) {
                                    round--;
                                    f5 += 1.0f;
                                }
                            }
                            int a3 = a(i3, flexItem, bVar.m);
                            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(round, AntiCollisionHashMap.MAXIMUM_CAPACITY);
                            a2.measure(makeMeasureSpec, a3);
                            i8 = a2.getMeasuredWidth();
                            measuredHeight = a2.getMeasuredHeight();
                            a(i12, makeMeasureSpec, a3, a2);
                            this.f13539a.a(i12, a2);
                        }
                        i7 = Math.max(i11, measuredHeight + flexItem.f() + flexItem.d() + this.f13539a.a(a2));
                        bVar.f13534e += i8 + flexItem.e() + flexItem.i();
                    } else {
                        int measuredHeight2 = a2.getMeasuredHeight();
                        long[] jArr3 = this.f13543e;
                        if (jArr3 != null) {
                            measuredHeight2 = a(jArr3[i12]);
                        }
                        int measuredWidth2 = a2.getMeasuredWidth();
                        long[] jArr4 = this.f13543e;
                        if (jArr4 != null) {
                            measuredWidth2 = b(jArr4[i12]);
                        }
                        if (this.f13540b[i12] || flexItem.b() <= f3) {
                            i9 = i9;
                            i6 = i10;
                        } else {
                            float b3 = measuredHeight2 - (flexItem.b() * f4);
                            if (i10 == bVar.f13537h - 1) {
                                b3 += f5;
                                f5 = 0.0f;
                            }
                            int round2 = Math.round(b3);
                            if (round2 < flexItem.j()) {
                                round2 = flexItem.j();
                                this.f13540b[i12] = true;
                                bVar.k -= flexItem.b();
                                i9 = i9;
                                i6 = i10;
                                z2 = true;
                            } else {
                                f5 += b3 - round2;
                                i9 = i9;
                                i6 = i10;
                                double d3 = f5;
                                if (d3 > 1.0d) {
                                    round2++;
                                    f5 -= 1.0f;
                                } else if (d3 < -1.0d) {
                                    round2--;
                                    f5 += 1.0f;
                                }
                            }
                            int b4 = b(i2, flexItem, bVar.m);
                            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(round2, AntiCollisionHashMap.MAXIMUM_CAPACITY);
                            a2.measure(b4, makeMeasureSpec2);
                            measuredWidth2 = a2.getMeasuredWidth();
                            int measuredHeight3 = a2.getMeasuredHeight();
                            a(i12, b4, makeMeasureSpec2, a2);
                            this.f13539a.a(i12, a2);
                            measuredHeight2 = measuredHeight3;
                        }
                        i7 = Math.max(i11, measuredWidth2 + flexItem.e() + flexItem.i() + this.f13539a.a(a2));
                        bVar.f13534e += measuredHeight2 + flexItem.f() + flexItem.d();
                    }
                    bVar.f13536g = Math.max(bVar.f13536g, i7);
                    i11 = i7;
                }
                i10 = i6 + 1;
                f3 = 0.0f;
            }
            if (z2 && i9 != bVar.f13534e) {
                b(i2, i3, bVar, i4, i5, true);
            }
        }
    }

    public final int b(int i2, FlexItem flexItem, int i3) {
        e.t.a.h.f.k.p.a aVar = this.f13539a;
        int a2 = aVar.a(i2, aVar.getPaddingLeft() + this.f13539a.getPaddingRight() + flexItem.e() + flexItem.i() + i3, flexItem.getWidth());
        int size = View.MeasureSpec.getSize(a2);
        if (size > flexItem.m()) {
            return View.MeasureSpec.makeMeasureSpec(flexItem.m(), View.MeasureSpec.getMode(a2));
        }
        return size < flexItem.c() ? View.MeasureSpec.makeMeasureSpec(flexItem.c(), View.MeasureSpec.getMode(a2)) : a2;
    }

    public final void b(View view, int i2, int i3) {
        int i4;
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int min = Math.min(Math.max(((i2 - flexItem.f()) - flexItem.d()) - this.f13539a.a(view), flexItem.j()), flexItem.l());
        long[] jArr = this.f13543e;
        if (jArr != null) {
            i4 = b(jArr[i3]);
        } else {
            i4 = view.getMeasuredWidth();
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i4, AntiCollisionHashMap.MAXIMUM_CAPACITY);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min, AntiCollisionHashMap.MAXIMUM_CAPACITY);
        view.measure(makeMeasureSpec, makeMeasureSpec2);
        a(i3, makeMeasureSpec, makeMeasureSpec2, view);
        this.f13539a.a(i3, view);
    }

    public final int a(boolean z) {
        if (z) {
            return this.f13539a.getPaddingBottom();
        }
        return this.f13539a.getPaddingEnd();
    }

    public final int a(View view, boolean z) {
        if (z) {
            return view.getMeasuredHeight();
        }
        return view.getMeasuredWidth();
    }

    public final int a(FlexItem flexItem, boolean z) {
        if (z) {
            return flexItem.d();
        }
        return flexItem.i();
    }

    public final boolean a(View view, int i2, int i3, int i4, int i5, FlexItem flexItem, int i6, int i7, int i8) {
        if (this.f13539a.getFlexWrap() == 0) {
            return false;
        }
        if (flexItem.k()) {
            return true;
        }
        if (i2 == 0) {
            return false;
        }
        int maxLine = this.f13539a.getMaxLine();
        if (maxLine != -1 && maxLine <= i8 + 1) {
            return false;
        }
        int a2 = this.f13539a.a(view, i6, i7);
        if (a2 > 0) {
            i5 += a2;
        }
        return i3 < i4 + i5;
    }

    public final boolean a(int i2, int i3, e.t.a.h.f.k.p.b bVar) {
        return i2 == i3 - 1 && bVar.c() != 0;
    }

    public final void a(List<e.t.a.h.f.k.p.b> list, e.t.a.h.f.k.p.b bVar, int i2, int i3) {
        bVar.m = i3;
        this.f13539a.a(bVar);
        bVar.p = i2;
        list.add(bVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(android.view.View r7, int r8) {
        /*
            r6 = this;
            android.view.ViewGroup$LayoutParams r0 = r7.getLayoutParams()
            com.slzhibo.library.ui.view.widget.flexbox.FlexItem r0 = (com.slzhibo.library.ui.view.widget.flexbox.FlexItem) r0
            int r1 = r7.getMeasuredWidth()
            int r2 = r7.getMeasuredHeight()
            int r3 = r0.c()
            r4 = 1
            if (r1 >= r3) goto L_0x001b
            int r1 = r0.c()
        L_0x0019:
            r3 = 1
            goto L_0x0027
        L_0x001b:
            int r3 = r0.m()
            if (r1 <= r3) goto L_0x0026
            int r1 = r0.m()
            goto L_0x0019
        L_0x0026:
            r3 = 0
        L_0x0027:
            int r5 = r0.j()
            if (r2 >= r5) goto L_0x0032
            int r2 = r0.j()
            goto L_0x003e
        L_0x0032:
            int r5 = r0.l()
            if (r2 <= r5) goto L_0x003d
            int r2 = r0.l()
            goto L_0x003e
        L_0x003d:
            r4 = r3
        L_0x003e:
            if (r4 == 0) goto L_0x0055
            r0 = 1073741824(0x40000000, float:2.0)
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r0)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r0)
            r7.measure(r1, r0)
            r6.a(r8, r1, r0, r7)
            e.t.a.h.f.k.p.a r0 = r6.f13539a
            r0.a(r8, r7)
        L_0x0055:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e.t.a.h.f.k.p.c.a(android.view.View, int):void");
    }

    public void a(int i2, int i3) {
        b(i2, i3, 0);
    }

    public final void a(int i2, int i3, e.t.a.h.f.k.p.b bVar, int i4, int i5, boolean z) {
        int i6;
        int i7;
        int i8;
        double d2;
        double d3;
        float f2 = bVar.j;
        float f3 = 0.0f;
        if (f2 > 0.0f && i4 >= (i6 = bVar.f13534e)) {
            float f4 = (i4 - i6) / f2;
            bVar.f13534e = i5 + bVar.f13535f;
            if (!z) {
                bVar.f13536g = Integer.MIN_VALUE;
            }
            int i9 = 0;
            boolean z2 = false;
            float f5 = 0.0f;
            int i10 = 0;
            while (i9 < bVar.f13537h) {
                int i11 = bVar.o + i9;
                View a2 = this.f13539a.a(i11);
                if (a2 == null || a2.getVisibility() == 8) {
                    i6 = i6;
                } else {
                    FlexItem flexItem = (FlexItem) a2.getLayoutParams();
                    int flexDirection = this.f13539a.getFlexDirection();
                    if (flexDirection == 0 || flexDirection == 1) {
                        int measuredWidth = a2.getMeasuredWidth();
                        long[] jArr = this.f13543e;
                        if (jArr != null) {
                            measuredWidth = b(jArr[i11]);
                        }
                        int measuredHeight = a2.getMeasuredHeight();
                        long[] jArr2 = this.f13543e;
                        i6 = i6;
                        if (jArr2 != null) {
                            measuredHeight = a(jArr2[i11]);
                        }
                        if (this.f13540b[i11] || flexItem.g() <= 0.0f) {
                            i8 = measuredWidth;
                        } else {
                            float g2 = measuredWidth + (flexItem.g() * f4);
                            if (i9 == bVar.f13537h - 1) {
                                g2 += f5;
                                f5 = 0.0f;
                            }
                            int round = Math.round(g2);
                            if (round > flexItem.m()) {
                                round = flexItem.m();
                                this.f13540b[i11] = true;
                                bVar.j -= flexItem.g();
                                z2 = true;
                            } else {
                                f5 += g2 - round;
                                double d4 = f5;
                                if (d4 > 1.0d) {
                                    round++;
                                    Double.isNaN(d4);
                                    d2 = d4 - 1.0d;
                                } else if (d4 < -1.0d) {
                                    round--;
                                    Double.isNaN(d4);
                                    d2 = d4 + 1.0d;
                                }
                                f5 = (float) d2;
                            }
                            int a3 = a(i3, flexItem, bVar.m);
                            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(round, AntiCollisionHashMap.MAXIMUM_CAPACITY);
                            a2.measure(makeMeasureSpec, a3);
                            i8 = a2.getMeasuredWidth();
                            measuredHeight = a2.getMeasuredHeight();
                            a(i11, makeMeasureSpec, a3, a2);
                            this.f13539a.a(i11, a2);
                        }
                        i7 = Math.max(i10, measuredHeight + flexItem.f() + flexItem.d() + this.f13539a.a(a2));
                        bVar.f13534e += i8 + flexItem.e() + flexItem.i();
                    } else {
                        int measuredHeight2 = a2.getMeasuredHeight();
                        long[] jArr3 = this.f13543e;
                        if (jArr3 != null) {
                            measuredHeight2 = a(jArr3[i11]);
                        }
                        int measuredWidth2 = a2.getMeasuredWidth();
                        long[] jArr4 = this.f13543e;
                        if (jArr4 != null) {
                            measuredWidth2 = b(jArr4[i11]);
                        }
                        if (this.f13540b[i11] || flexItem.g() <= f3) {
                            i6 = i6;
                        } else {
                            float g3 = measuredHeight2 + (flexItem.g() * f4);
                            if (i9 == bVar.f13537h - 1) {
                                g3 += f5;
                                f5 = 0.0f;
                            }
                            int round2 = Math.round(g3);
                            if (round2 > flexItem.l()) {
                                round2 = flexItem.l();
                                this.f13540b[i11] = true;
                                bVar.j -= flexItem.g();
                                i6 = i6;
                                z2 = true;
                            } else {
                                f5 += g3 - round2;
                                i6 = i6;
                                double d5 = f5;
                                if (d5 > 1.0d) {
                                    round2++;
                                    Double.isNaN(d5);
                                    d3 = d5 - 1.0d;
                                } else if (d5 < -1.0d) {
                                    round2--;
                                    Double.isNaN(d5);
                                    d3 = d5 + 1.0d;
                                }
                                f5 = (float) d3;
                            }
                            int b2 = b(i2, flexItem, bVar.m);
                            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(round2, AntiCollisionHashMap.MAXIMUM_CAPACITY);
                            a2.measure(b2, makeMeasureSpec2);
                            measuredWidth2 = a2.getMeasuredWidth();
                            int measuredHeight3 = a2.getMeasuredHeight();
                            a(i11, b2, makeMeasureSpec2, a2);
                            this.f13539a.a(i11, a2);
                            measuredHeight2 = measuredHeight3;
                        }
                        i7 = Math.max(i10, measuredWidth2 + flexItem.e() + flexItem.i() + this.f13539a.a(a2));
                        bVar.f13534e += measuredHeight2 + flexItem.f() + flexItem.d();
                    }
                    bVar.f13536g = Math.max(bVar.f13536g, i7);
                    i10 = i7;
                }
                i9++;
                f3 = 0.0f;
            }
            if (z2 && i6 != bVar.f13534e) {
                a(i2, i3, bVar, i4, i5, true);
            }
        }
    }

    public final int a(int i2, FlexItem flexItem, int i3) {
        e.t.a.h.f.k.p.a aVar = this.f13539a;
        int b2 = aVar.b(i2, aVar.getPaddingTop() + this.f13539a.getPaddingBottom() + flexItem.f() + flexItem.d() + i3, flexItem.getHeight());
        int size = View.MeasureSpec.getSize(b2);
        if (size > flexItem.l()) {
            return View.MeasureSpec.makeMeasureSpec(flexItem.l(), View.MeasureSpec.getMode(b2));
        }
        return size < flexItem.j() ? View.MeasureSpec.makeMeasureSpec(flexItem.j(), View.MeasureSpec.getMode(b2)) : b2;
    }

    public void a(int i2, int i3, int i4) {
        int i5;
        int i6;
        int flexDirection = this.f13539a.getFlexDirection();
        if (flexDirection == 0 || flexDirection == 1) {
            i6 = View.MeasureSpec.getMode(i3);
            i5 = View.MeasureSpec.getSize(i3);
        } else if (flexDirection == 2 || flexDirection == 3) {
            int mode = View.MeasureSpec.getMode(i2);
            i5 = View.MeasureSpec.getSize(i2);
            i6 = mode;
        } else {
            throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
        }
        List<e.t.a.h.f.k.p.b> flexLinesInternal = this.f13539a.getFlexLinesInternal();
        if (i6 == 1073741824) {
            int sumOfCrossSize = this.f13539a.getSumOfCrossSize() + i4;
            int i7 = 0;
            if (flexLinesInternal.size() == 1) {
                flexLinesInternal.get(0).f13536g = i5 - i4;
            } else if (flexLinesInternal.size() >= 2) {
                int alignContent = this.f13539a.getAlignContent();
                if (alignContent == 1) {
                    int i8 = i5 - sumOfCrossSize;
                    e.t.a.h.f.k.p.b bVar = new e.t.a.h.f.k.p.b();
                    bVar.f13536g = i8;
                    flexLinesInternal.add(0, bVar);
                } else if (alignContent == 2) {
                    this.f13539a.setFlexLines(a(flexLinesInternal, i5, sumOfCrossSize));
                } else if (alignContent != 3) {
                    if (alignContent != 4) {
                        if (alignContent == 5 && sumOfCrossSize < i5) {
                            float size = (i5 - sumOfCrossSize) / flexLinesInternal.size();
                            int size2 = flexLinesInternal.size();
                            float f2 = 0.0f;
                            while (i7 < size2) {
                                e.t.a.h.f.k.p.b bVar2 = flexLinesInternal.get(i7);
                                float f3 = bVar2.f13536g + size;
                                if (i7 == flexLinesInternal.size() - 1) {
                                    f3 += f2;
                                    f2 = 0.0f;
                                }
                                int round = Math.round(f3);
                                f2 += f3 - round;
                                if (f2 > 1.0f) {
                                    round++;
                                    f2 -= 1.0f;
                                } else if (f2 < -1.0f) {
                                    round--;
                                    f2 += 1.0f;
                                }
                                bVar2.f13536g = round;
                                i7++;
                            }
                        }
                    } else if (sumOfCrossSize >= i5) {
                        this.f13539a.setFlexLines(a(flexLinesInternal, i5, sumOfCrossSize));
                    } else {
                        int size3 = (i5 - sumOfCrossSize) / (flexLinesInternal.size() * 2);
                        ArrayList arrayList = new ArrayList();
                        e.t.a.h.f.k.p.b bVar3 = new e.t.a.h.f.k.p.b();
                        bVar3.f13536g = size3;
                        for (e.t.a.h.f.k.p.b bVar4 : flexLinesInternal) {
                            arrayList.add(bVar3);
                            arrayList.add(bVar4);
                            arrayList.add(bVar3);
                        }
                        this.f13539a.setFlexLines(arrayList);
                    }
                } else if (sumOfCrossSize < i5) {
                    float size4 = (i5 - sumOfCrossSize) / (flexLinesInternal.size() - 1);
                    ArrayList arrayList2 = new ArrayList();
                    int size5 = flexLinesInternal.size();
                    float f4 = 0.0f;
                    while (i7 < size5) {
                        arrayList2.add(flexLinesInternal.get(i7));
                        if (i7 != flexLinesInternal.size() - 1) {
                            e.t.a.h.f.k.p.b bVar5 = new e.t.a.h.f.k.p.b();
                            if (i7 == flexLinesInternal.size() - 2) {
                                bVar5.f13536g = Math.round(f4 + size4);
                                f4 = 0.0f;
                            } else {
                                bVar5.f13536g = Math.round(size4);
                            }
                            int i9 = bVar5.f13536g;
                            f4 += size4 - i9;
                            if (f4 > 1.0f) {
                                bVar5.f13536g = i9 + 1;
                                f4 -= 1.0f;
                            } else if (f4 < -1.0f) {
                                bVar5.f13536g = i9 - 1;
                                f4 += 1.0f;
                            }
                            arrayList2.add(bVar5);
                        }
                        i7++;
                    }
                    this.f13539a.setFlexLines(arrayList2);
                }
            }
        }
    }

    public final List<e.t.a.h.f.k.p.b> a(List<e.t.a.h.f.k.p.b> list, int i2, int i3) {
        ArrayList arrayList = new ArrayList();
        e.t.a.h.f.k.p.b bVar = new e.t.a.h.f.k.p.b();
        bVar.f13536g = (i2 - i3) / 2;
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (i4 == 0) {
                arrayList.add(bVar);
            }
            arrayList.add(list.get(i4));
            if (i4 == list.size() - 1) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    public void a() {
        f(0);
    }

    public final void a(View view, int i2, int i3) {
        int i4;
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int min = Math.min(Math.max(((i2 - flexItem.e()) - flexItem.i()) - this.f13539a.a(view), flexItem.c()), flexItem.m());
        long[] jArr = this.f13543e;
        if (jArr != null) {
            i4 = a(jArr[i3]);
        } else {
            i4 = view.getMeasuredHeight();
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i4, AntiCollisionHashMap.MAXIMUM_CAPACITY);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min, AntiCollisionHashMap.MAXIMUM_CAPACITY);
        view.measure(makeMeasureSpec2, makeMeasureSpec);
        a(i3, makeMeasureSpec2, makeMeasureSpec, view);
        this.f13539a.a(i3, view);
    }

    public void a(View view, e.t.a.h.f.k.p.b bVar, int i2, int i3, int i4, int i5) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int alignItems = this.f13539a.getAlignItems();
        if (flexItem.a() != -1) {
            alignItems = flexItem.a();
        }
        int i6 = bVar.f13536g;
        if (alignItems != 0) {
            if (alignItems != 1) {
                if (alignItems == 2) {
                    int measuredHeight = (((i6 - view.getMeasuredHeight()) + flexItem.f()) - flexItem.d()) / 2;
                    if (this.f13539a.getFlexWrap() != 2) {
                        int i7 = i3 + measuredHeight;
                        view.layout(i2, i7, i4, view.getMeasuredHeight() + i7);
                        return;
                    }
                    int i8 = i3 - measuredHeight;
                    view.layout(i2, i8, i4, view.getMeasuredHeight() + i8);
                    return;
                } else if (alignItems != 3) {
                    if (alignItems != 4) {
                        return;
                    }
                } else if (this.f13539a.getFlexWrap() != 2) {
                    int max = Math.max(bVar.l - view.getBaseline(), flexItem.f());
                    view.layout(i2, i3 + max, i4, i5 + max);
                    return;
                } else {
                    int max2 = Math.max((bVar.l - view.getMeasuredHeight()) + view.getBaseline(), flexItem.d());
                    view.layout(i2, i3 - max2, i4, i5 - max2);
                    return;
                }
            } else if (this.f13539a.getFlexWrap() != 2) {
                int i9 = i3 + i6;
                view.layout(i2, (i9 - view.getMeasuredHeight()) - flexItem.d(), i4, i9 - flexItem.d());
                return;
            } else {
                view.layout(i2, (i3 - i6) + view.getMeasuredHeight() + flexItem.f(), i4, (i5 - i6) + view.getMeasuredHeight() + flexItem.f());
                return;
            }
        }
        if (this.f13539a.getFlexWrap() != 2) {
            view.layout(i2, i3 + flexItem.f(), i4, i5 + flexItem.f());
        } else {
            view.layout(i2, i3 - flexItem.d(), i4, i5 - flexItem.d());
        }
    }

    public void a(View view, e.t.a.h.f.k.p.b bVar, boolean z, int i2, int i3, int i4, int i5) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int alignItems = this.f13539a.getAlignItems();
        if (flexItem.a() != -1) {
            alignItems = flexItem.a();
        }
        int i6 = bVar.f13536g;
        if (alignItems != 0) {
            if (alignItems != 1) {
                if (alignItems == 2) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                    int measuredWidth = (((i6 - view.getMeasuredWidth()) + MarginLayoutParamsCompat.getMarginStart(marginLayoutParams)) - MarginLayoutParamsCompat.getMarginEnd(marginLayoutParams)) / 2;
                    if (!z) {
                        view.layout(i2 + measuredWidth, i3, i4 + measuredWidth, i5);
                        return;
                    } else {
                        view.layout(i2 - measuredWidth, i3, i4 - measuredWidth, i5);
                        return;
                    }
                } else if (!(alignItems == 3 || alignItems == 4)) {
                    return;
                }
            } else if (!z) {
                view.layout(((i2 + i6) - view.getMeasuredWidth()) - flexItem.i(), i3, ((i4 + i6) - view.getMeasuredWidth()) - flexItem.i(), i5);
                return;
            } else {
                view.layout((i2 - i6) + view.getMeasuredWidth() + flexItem.e(), i3, (i4 - i6) + view.getMeasuredWidth() + flexItem.e(), i5);
                return;
            }
        }
        if (!z) {
            view.layout(i2 + flexItem.e(), i3, i4 + flexItem.e(), i5);
        } else {
            view.layout(i2 - flexItem.i(), i3, i4 - flexItem.i(), i5);
        }
    }

    public final void a(int i2, int i3, int i4, View view) {
        long[] jArr = this.f13542d;
        if (jArr != null) {
            jArr[i2] = b(i3, i4);
        }
        long[] jArr2 = this.f13543e;
        if (jArr2 != null) {
            jArr2[i2] = b(view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    public void a(List<e.t.a.h.f.k.p.b> list, int i2) {
        int i3 = this.f13541c[i2];
        if (i3 == -1) {
            i3 = 0;
        }
        for (int size = list.size() - 1; size >= i3; size--) {
            list.remove(size);
        }
        int[] iArr = this.f13541c;
        int length = iArr.length - 1;
        if (i2 > length) {
            Arrays.fill(iArr, -1);
        } else {
            Arrays.fill(iArr, i2, length, -1);
        }
        long[] jArr = this.f13542d;
        int length2 = jArr.length - 1;
        if (i2 > length2) {
            Arrays.fill(jArr, 0L);
        } else {
            Arrays.fill(jArr, i2, length2, 0L);
        }
    }
}
