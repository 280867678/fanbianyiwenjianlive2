package com.google.android.flexbox;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0225au;
import android.support.p019v4.view.MarginLayoutParamsCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.flexbox.i */
/* loaded from: classes4.dex */
public class C6903i {

    /* renamed from: c */
    static final /* synthetic */ boolean f22981c = !C6903i.class.desiredAssertionStatus();

    /* renamed from: d */
    private static final int f22982d = 10;

    /* renamed from: e */
    private static final long f22983e = 4294967295L;
    @AbstractC0209ag

    /* renamed from: a */
    int[] f22984a;
    @AbstractC0209ag

    /* renamed from: b */
    long[] f22985b;

    /* renamed from: f */
    private final AbstractC6899e f22986f;

    /* renamed from: g */
    private boolean[] f22987g;
    @AbstractC0209ag

    /* renamed from: h */
    private long[] f22988h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m47144a(long j) {
        return (int) j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m47122b(long j) {
        return (int) (j >> 32);
    }

    @AbstractC0225au
    /* renamed from: b */
    long m47126b(int i, int i2) {
        return (i & f22983e) | (i2 << 32);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C6903i(AbstractC6899e eVar) {
        this.f22986f = eVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int[] m47139a(View view, int i, ViewGroup.LayoutParams layoutParams, SparseIntArray sparseIntArray) {
        int flexItemCount = this.f22986f.getFlexItemCount();
        List<C6906b> e = m47106e(flexItemCount);
        C6906b bVar = new C6906b();
        if (view == null || !(layoutParams instanceof FlexItem)) {
            bVar.f22992b = 1;
        } else {
            bVar.f22992b = ((FlexItem) layoutParams).mo47246c();
        }
        if (i == -1 || i == flexItemCount) {
            bVar.f22991a = flexItemCount;
        } else if (i < this.f22986f.getFlexItemCount()) {
            bVar.f22991a = i;
            while (i < flexItemCount) {
                e.get(i).f22991a++;
                i++;
            }
        } else {
            bVar.f22991a = flexItemCount;
        }
        e.add(bVar);
        return m47145a(flexItemCount + 1, e, sparseIntArray);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int[] m47143a(SparseIntArray sparseIntArray) {
        int flexItemCount = this.f22986f.getFlexItemCount();
        return m47145a(flexItemCount, m47106e(flexItemCount), sparseIntArray);
    }

    @AbstractC0208af
    /* renamed from: e */
    private List<C6906b> m47106e(int i) {
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            C6906b bVar = new C6906b();
            bVar.f22992b = ((FlexItem) this.f22986f.mo47170a(i2).getLayoutParams()).mo47246c();
            bVar.f22991a = i2;
            arrayList.add(bVar);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m47121b(SparseIntArray sparseIntArray) {
        int flexItemCount = this.f22986f.getFlexItemCount();
        if (sparseIntArray.size() != flexItemCount) {
            return true;
        }
        for (int i = 0; i < flexItemCount; i++) {
            View a = this.f22986f.mo47170a(i);
            if (!(a == null || ((FlexItem) a.getLayoutParams()).mo47246c() == sparseIntArray.get(i))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    private int[] m47145a(int i, List<C6906b> list, SparseIntArray sparseIntArray) {
        Collections.sort(list);
        sparseIntArray.clear();
        int[] iArr = new int[i];
        int i2 = 0;
        for (C6906b bVar : list) {
            iArr[i2] = bVar.f22991a;
            sparseIntArray.append(bVar.f22991a, bVar.f22992b);
            i2++;
        }
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m47134a(C6905a aVar, int i, int i2) {
        m47133a(aVar, i, i2, Integer.MAX_VALUE, 0, -1, (List<C6901g>) null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m47132a(C6905a aVar, int i, int i2, int i3, int i4, @AbstractC0209ag List<C6901g> list) {
        m47133a(aVar, i, i2, i3, i4, -1, list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m47116b(C6905a aVar, int i, int i2, int i3, int i4, List<C6901g> list) {
        m47133a(aVar, i, i2, i3, 0, i4, list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m47117b(C6905a aVar, int i, int i2) {
        m47133a(aVar, i2, i, Integer.MAX_VALUE, 0, -1, (List<C6901g>) null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m47112c(C6905a aVar, int i, int i2, int i3, int i4, @AbstractC0209ag List<C6901g> list) {
        m47133a(aVar, i2, i, i3, i4, -1, list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m47108d(C6905a aVar, int i, int i2, int i3, int i4, List<C6901g> list) {
        m47133a(aVar, i2, i, i3, 0, i4, list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m47133a(C6905a aVar, int i, int i2, int i3, int i4, int i5, @AbstractC0209ag List<C6901g> list) {
        int i6;
        C6905a aVar2;
        int i7;
        int i8;
        List<C6901g> list2;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        View view;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        C6901g gVar;
        int i19 = i;
        int i20 = i2;
        int i21 = i5;
        boolean a = this.f22986f.mo47171a();
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        ArrayList arrayList = list == null ? new ArrayList() : list;
        aVar.f22989a = arrayList;
        boolean z = i21 == -1;
        int a2 = m47128a(a);
        int b = m47115b(a);
        int c = m47111c(a);
        int d = m47107d(a);
        C6901g gVar2 = new C6901g();
        int i22 = i4;
        gVar2.f22976o = i22;
        int i23 = b + a2;
        gVar2.f22966e = i23;
        int flexItemCount = this.f22986f.getFlexItemCount();
        boolean z2 = z;
        int i24 = 0;
        int i25 = 0;
        int i26 = 0;
        int i27 = Integer.MIN_VALUE;
        while (true) {
            if (i22 >= flexItemCount) {
                i6 = i25;
                aVar2 = aVar;
                break;
            }
            View b2 = this.f22986f.mo47163b(i22);
            if (b2 == null) {
                if (m47148a(i22, flexItemCount, gVar2)) {
                    m47129a(arrayList, gVar2, i22, i24);
                }
            } else if (b2.getVisibility() == 8) {
                gVar2.f22970i++;
                gVar2.f22969h++;
                if (m47148a(i22, flexItemCount, gVar2)) {
                    m47129a(arrayList, gVar2, i22, i24);
                }
            } else {
                FlexItem flexItem = (FlexItem) b2.getLayoutParams();
                i12 = flexItemCount;
                if (flexItem.mo47239f() == 4) {
                    gVar2.f22975n.add(Integer.valueOf(i22));
                }
                int a3 = m47135a(flexItem, a);
                if (flexItem.mo47230l() != -1.0f && mode == 1073741824) {
                    a3 = Math.round(size * flexItem.mo47230l());
                }
                if (a) {
                    int a4 = this.f22986f.mo47169a(i19, i23 + m47113c(flexItem, true) + m47109d(flexItem, true), a3);
                    i8 = size;
                    i7 = mode;
                    int b3 = this.f22986f.mo47162b(i20, c + d + m47105e(flexItem, true) + m47103f(flexItem, true) + i24, m47118b(flexItem, true));
                    b2.measure(a4, b3);
                    m47149a(i22, a4, b3, b2);
                    i13 = a4;
                } else {
                    i8 = size;
                    i7 = mode;
                    int a5 = this.f22986f.mo47169a(i20, c + d + m47105e(flexItem, false) + m47103f(flexItem, false) + i24, m47118b(flexItem, false));
                    int b4 = this.f22986f.mo47162b(i19, m47113c(flexItem, false) + i23 + m47109d(flexItem, false), a3);
                    b2.measure(a5, b4);
                    m47149a(i22, a5, b4, b2);
                    i13 = b4;
                }
                this.f22986f.mo47168a(i22, b2);
                m47142a(b2, i22);
                i25 = View.combineMeasuredStates(i25, b2.getMeasuredState());
                int i28 = i24;
                int i29 = i23;
                C6901g gVar3 = gVar2;
                int i30 = i22;
                list2 = arrayList;
                int i31 = i13;
                if (m47140a(b2, i7, i8, gVar2.f22966e, m47109d(flexItem, a) + m47136a(b2, a) + m47113c(flexItem, a), flexItem, i30, i26, arrayList.size())) {
                    if (gVar3.m47157d() > 0) {
                        if (i30 > 0) {
                            i18 = i30 - 1;
                            gVar = gVar3;
                        } else {
                            gVar = gVar3;
                            i18 = 0;
                        }
                        m47129a(list2, gVar, i18, i28);
                        i17 = gVar.f22968g + i28;
                    } else {
                        i17 = i28;
                    }
                    if (!a) {
                        i11 = i2;
                        view = b2;
                        i22 = i30;
                        if (flexItem.mo47253a() == -1) {
                            AbstractC6899e eVar = this.f22986f;
                            view.measure(eVar.mo47169a(i11, eVar.getPaddingLeft() + this.f22986f.getPaddingRight() + flexItem.mo47229m() + flexItem.mo47227o() + i17, flexItem.mo47253a()), i31);
                            m47142a(view, i22);
                        }
                    } else if (flexItem.mo47249b() == -1) {
                        AbstractC6899e eVar2 = this.f22986f;
                        i11 = i2;
                        i22 = i30;
                        view = b2;
                        view.measure(i31, eVar2.mo47162b(i11, eVar2.getPaddingTop() + this.f22986f.getPaddingBottom() + flexItem.mo47228n() + flexItem.mo47226p() + i17, flexItem.mo47249b()));
                        m47142a(view, i22);
                    } else {
                        i11 = i2;
                        view = b2;
                        i22 = i30;
                    }
                    gVar2 = new C6901g();
                    gVar2.f22969h = 1;
                    i10 = i29;
                    gVar2.f22966e = i10;
                    gVar2.f22976o = i22;
                    i28 = i17;
                    i15 = 0;
                    i14 = Integer.MIN_VALUE;
                } else {
                    i11 = i2;
                    view = b2;
                    i22 = i30;
                    gVar2 = gVar3;
                    i10 = i29;
                    gVar2.f22969h++;
                    i15 = i26 + 1;
                    i14 = i27;
                }
                int[] iArr = this.f22984a;
                if (iArr != null) {
                    iArr[i22] = list2.size();
                }
                gVar2.f22966e += m47136a(view, a) + m47113c(flexItem, a) + m47109d(flexItem, a);
                gVar2.f22971j += flexItem.mo47243d();
                gVar2.f22972k += flexItem.mo47241e();
                this.f22986f.mo47165a(view, i22, i15, gVar2);
                int max = Math.max(i14, m47119b(view, a) + m47105e(flexItem, a) + m47103f(flexItem, a) + this.f22986f.mo47167a(view));
                gVar2.f22968g = Math.max(gVar2.f22968g, max);
                if (a) {
                    if (this.f22986f.getFlexWrap() != 2) {
                        gVar2.f22973l = Math.max(gVar2.f22973l, view.getBaseline() + flexItem.mo47228n());
                    } else {
                        gVar2.f22973l = Math.max(gVar2.f22973l, (view.getMeasuredHeight() - view.getBaseline()) + flexItem.mo47226p());
                    }
                }
                if (m47148a(i22, i12, gVar2)) {
                    m47129a(list2, gVar2, i22, i28);
                    i28 += gVar2.f22968g;
                }
                i9 = i5;
                if (i9 != -1 && list2.size() > 0) {
                    if (list2.get(list2.size() - 1).f22977p >= i9 && i22 >= i9 && !z2) {
                        i16 = -gVar2.m47159b();
                        z2 = true;
                        if (i16 <= i3 && z2) {
                            aVar2 = aVar;
                            i6 = i25;
                            break;
                        }
                        i26 = i15;
                        i27 = max;
                        i24 = i16;
                        i22++;
                        i19 = i;
                        flexItemCount = i12;
                        i20 = i11;
                        i23 = i10;
                        arrayList = list2;
                        mode = i7;
                        i21 = i9;
                        size = i8;
                    }
                }
                i16 = i28;
                if (i16 <= i3) {
                }
                i26 = i15;
                i27 = max;
                i24 = i16;
                i22++;
                i19 = i;
                flexItemCount = i12;
                i20 = i11;
                i23 = i10;
                arrayList = list2;
                mode = i7;
                i21 = i9;
                size = i8;
            }
            i8 = size;
            i7 = mode;
            i11 = i20;
            i9 = i21;
            list2 = arrayList;
            i10 = i23;
            i12 = flexItemCount;
            i22++;
            i19 = i;
            flexItemCount = i12;
            i20 = i11;
            i23 = i10;
            arrayList = list2;
            mode = i7;
            i21 = i9;
            size = i8;
        }
        aVar2.f22990b = i6;
    }

    /* renamed from: a */
    private int m47128a(boolean z) {
        if (z) {
            return this.f22986f.getPaddingStart();
        }
        return this.f22986f.getPaddingTop();
    }

    /* renamed from: b */
    private int m47115b(boolean z) {
        if (z) {
            return this.f22986f.getPaddingEnd();
        }
        return this.f22986f.getPaddingBottom();
    }

    /* renamed from: c */
    private int m47111c(boolean z) {
        if (z) {
            return this.f22986f.getPaddingTop();
        }
        return this.f22986f.getPaddingStart();
    }

    /* renamed from: d */
    private int m47107d(boolean z) {
        if (z) {
            return this.f22986f.getPaddingBottom();
        }
        return this.f22986f.getPaddingEnd();
    }

    /* renamed from: a */
    private int m47136a(View view, boolean z) {
        if (z) {
            return view.getMeasuredWidth();
        }
        return view.getMeasuredHeight();
    }

    /* renamed from: b */
    private int m47119b(View view, boolean z) {
        if (z) {
            return view.getMeasuredHeight();
        }
        return view.getMeasuredWidth();
    }

    /* renamed from: a */
    private int m47135a(FlexItem flexItem, boolean z) {
        if (z) {
            return flexItem.mo47253a();
        }
        return flexItem.mo47249b();
    }

    /* renamed from: b */
    private int m47118b(FlexItem flexItem, boolean z) {
        if (z) {
            return flexItem.mo47249b();
        }
        return flexItem.mo47253a();
    }

    /* renamed from: c */
    private int m47113c(FlexItem flexItem, boolean z) {
        if (z) {
            return flexItem.mo47229m();
        }
        return flexItem.mo47228n();
    }

    /* renamed from: d */
    private int m47109d(FlexItem flexItem, boolean z) {
        if (z) {
            return flexItem.mo47227o();
        }
        return flexItem.mo47226p();
    }

    /* renamed from: e */
    private int m47105e(FlexItem flexItem, boolean z) {
        if (z) {
            return flexItem.mo47228n();
        }
        return flexItem.mo47229m();
    }

    /* renamed from: f */
    private int m47103f(FlexItem flexItem, boolean z) {
        if (z) {
            return flexItem.mo47226p();
        }
        return flexItem.mo47227o();
    }

    /* renamed from: a */
    private boolean m47140a(View view, int i, int i2, int i3, int i4, FlexItem flexItem, int i5, int i6, int i7) {
        if (this.f22986f.getFlexWrap() == 0) {
            return false;
        }
        if (flexItem.mo47231k()) {
            return true;
        }
        if (i == 0) {
            return false;
        }
        int maxLine = this.f22986f.getMaxLine();
        if (maxLine != -1 && maxLine <= i7 + 1) {
            return false;
        }
        int a = this.f22986f.mo47166a(view, i5, i6);
        if (a > 0) {
            i4 += a;
        }
        return i2 < i3 + i4;
    }

    /* renamed from: a */
    private boolean m47148a(int i, int i2, C6901g gVar) {
        return i == i2 - 1 && gVar.m47157d() != 0;
    }

    /* renamed from: a */
    private void m47129a(List<C6901g> list, C6901g gVar, int i, int i2) {
        gVar.f22974m = i2;
        this.f22986f.mo47164a(gVar);
        gVar.f22977p = i;
        list.add(gVar);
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
    private void m47142a(android.view.View r7, int r8) {
        /*
            r6 = this;
            android.view.ViewGroup$LayoutParams r0 = r7.getLayoutParams()
            com.google.android.flexbox.FlexItem r0 = (com.google.android.flexbox.FlexItem) r0
            int r1 = r7.getMeasuredWidth()
            int r2 = r7.getMeasuredHeight()
            int r3 = r0.mo47237g()
            r4 = 1
            if (r1 >= r3) goto L1b
            int r1 = r0.mo47237g()
        L19:
            r3 = 1
            goto L27
        L1b:
            int r3 = r0.mo47233i()
            if (r1 <= r3) goto L26
            int r1 = r0.mo47233i()
            goto L19
        L26:
            r3 = 0
        L27:
            int r5 = r0.mo47235h()
            if (r2 >= r5) goto L32
            int r2 = r0.mo47235h()
            goto L3e
        L32:
            int r5 = r0.mo47232j()
            if (r2 <= r5) goto L3d
            int r2 = r0.mo47232j()
            goto L3e
        L3d:
            r4 = r3
        L3e:
            if (r4 == 0) goto L55
            r0 = 1073741824(0x40000000, float:2.0)
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r0)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r0)
            r7.measure(r1, r0)
            r6.m47149a(r8, r1, r0, r7)
            com.google.android.flexbox.e r0 = r6.f22986f
            r0.mo47168a(r8, r7)
        L55:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.C6903i.m47142a(android.view.View, int):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m47151a(int i, int i2) {
        m47150a(i, i2, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m47150a(int i, int i2, int i3) {
        int i4;
        int i5;
        int i6;
        m47104f(this.f22986f.getFlexItemCount());
        if (i3 < this.f22986f.getFlexItemCount()) {
            int flexDirection = this.f22986f.getFlexDirection();
            int flexDirection2 = this.f22986f.getFlexDirection();
            if (flexDirection2 == 0 || flexDirection2 == 1) {
                int mode = View.MeasureSpec.getMode(i);
                i5 = View.MeasureSpec.getSize(i);
                if (mode != 1073741824) {
                    i5 = this.f22986f.getLargestMainSize();
                }
                i6 = this.f22986f.getPaddingLeft();
                i4 = this.f22986f.getPaddingRight();
            } else if (flexDirection2 == 2 || flexDirection2 == 3) {
                int mode2 = View.MeasureSpec.getMode(i2);
                i5 = View.MeasureSpec.getSize(i2);
                if (mode2 != 1073741824) {
                    i5 = this.f22986f.getLargestMainSize();
                }
                i6 = this.f22986f.getPaddingTop();
                i4 = this.f22986f.getPaddingBottom();
            } else {
                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
            }
            int i7 = i6 + i4;
            int i8 = 0;
            int[] iArr = this.f22984a;
            if (iArr != null) {
                i8 = iArr[i3];
            }
            List<C6901g> flexLinesInternal = this.f22986f.getFlexLinesInternal();
            int size = flexLinesInternal.size();
            for (int i9 = i8; i9 < size; i9++) {
                C6901g gVar = flexLinesInternal.get(i9);
                if (gVar.f22966e < i5) {
                    m47147a(i, i2, gVar, i5, i7, false);
                } else {
                    m47124b(i, i2, gVar, i5, i7, false);
                }
            }
        }
    }

    /* renamed from: f */
    private void m47104f(int i) {
        boolean[] zArr = this.f22987g;
        if (zArr == null) {
            if (i < 10) {
                i = 10;
            }
            this.f22987g = new boolean[i];
        } else if (zArr.length < i) {
            int length = zArr.length * 2;
            if (length >= i) {
                i = length;
            }
            this.f22987g = new boolean[i];
        } else {
            Arrays.fill(zArr, false);
        }
    }

    /* renamed from: a */
    private void m47147a(int i, int i2, C6901g gVar, int i3, int i4, boolean z) {
        int i5;
        int i6;
        int i7;
        int i8;
        double d;
        int i9;
        double d2;
        float f = 0.0f;
        if (gVar.f22971j > 0.0f && i3 >= gVar.f22966e) {
            int i10 = gVar.f22966e;
            float f2 = (i3 - gVar.f22966e) / gVar.f22971j;
            gVar.f22966e = i4 + gVar.f22967f;
            if (!z) {
                gVar.f22968g = Integer.MIN_VALUE;
            }
            int i11 = 0;
            boolean z2 = false;
            float f3 = 0.0f;
            int i12 = 0;
            while (i11 < gVar.f22969h) {
                int i13 = gVar.f22976o + i11;
                View b = this.f22986f.mo47163b(i13);
                if (b == null || b.getVisibility() == 8) {
                    i5 = i10;
                } else {
                    FlexItem flexItem = (FlexItem) b.getLayoutParams();
                    int flexDirection = this.f22986f.getFlexDirection();
                    if (flexDirection == 0 || flexDirection == 1) {
                        int i14 = i10;
                        int measuredWidth = b.getMeasuredWidth();
                        long[] jArr = this.f22988h;
                        if (jArr != null) {
                            measuredWidth = m47144a(jArr[i13]);
                        }
                        int measuredHeight = b.getMeasuredHeight();
                        long[] jArr2 = this.f22988h;
                        if (jArr2 != null) {
                            i5 = i14;
                            measuredHeight = m47122b(jArr2[i13]);
                        } else {
                            i5 = i14;
                        }
                        if (this.f22987g[i13] || flexItem.mo47243d() <= 0.0f) {
                            i8 = measuredWidth;
                            i7 = measuredHeight;
                        } else {
                            float d3 = measuredWidth + (flexItem.mo47243d() * f2);
                            if (i11 == gVar.f22969h - 1) {
                                d3 += f3;
                                f3 = 0.0f;
                            }
                            int round = Math.round(d3);
                            if (round > flexItem.mo47233i()) {
                                round = flexItem.mo47233i();
                                this.f22987g[i13] = true;
                                gVar.f22971j -= flexItem.mo47243d();
                                z2 = true;
                            } else {
                                f3 += d3 - round;
                                double d4 = f3;
                                if (d4 > 1.0d) {
                                    round++;
                                    Double.isNaN(d4);
                                    d = d4 - 1.0d;
                                } else if (d4 < -1.0d) {
                                    round--;
                                    Double.isNaN(d4);
                                    d = d4 + 1.0d;
                                }
                                f3 = (float) d;
                            }
                            int b2 = m47123b(i2, flexItem, gVar.f22974m);
                            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(round, 1073741824);
                            b.measure(makeMeasureSpec, b2);
                            i8 = b.getMeasuredWidth();
                            i7 = b.getMeasuredHeight();
                            m47149a(i13, makeMeasureSpec, b2, b);
                            this.f22986f.mo47168a(i13, b);
                        }
                        i6 = Math.max(i12, i7 + flexItem.mo47228n() + flexItem.mo47226p() + this.f22986f.mo47167a(b));
                        gVar.f22966e += i8 + flexItem.mo47229m() + flexItem.mo47227o();
                    } else {
                        int measuredHeight2 = b.getMeasuredHeight();
                        long[] jArr3 = this.f22988h;
                        if (jArr3 != null) {
                            measuredHeight2 = m47122b(jArr3[i13]);
                        }
                        int measuredWidth2 = b.getMeasuredWidth();
                        long[] jArr4 = this.f22988h;
                        if (jArr4 != null) {
                            measuredWidth2 = m47144a(jArr4[i13]);
                        }
                        if (this.f22987g[i13] || flexItem.mo47243d() <= f) {
                            i9 = i10;
                        } else {
                            float d5 = measuredHeight2 + (flexItem.mo47243d() * f2);
                            if (i11 == gVar.f22969h - 1) {
                                d5 += f3;
                                f3 = 0.0f;
                            }
                            int round2 = Math.round(d5);
                            if (round2 > flexItem.mo47232j()) {
                                round2 = flexItem.mo47232j();
                                this.f22987g[i13] = true;
                                gVar.f22971j -= flexItem.mo47243d();
                                i9 = i10;
                                z2 = true;
                            } else {
                                f3 += d5 - round2;
                                i9 = i10;
                                double d6 = f3;
                                if (d6 > 1.0d) {
                                    round2++;
                                    Double.isNaN(d6);
                                    d2 = d6 - 1.0d;
                                } else if (d6 < -1.0d) {
                                    round2--;
                                    Double.isNaN(d6);
                                    d2 = d6 + 1.0d;
                                }
                                f3 = (float) d2;
                            }
                            int a = m47146a(i, flexItem, gVar.f22974m);
                            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(round2, 1073741824);
                            b.measure(a, makeMeasureSpec2);
                            measuredWidth2 = b.getMeasuredWidth();
                            int measuredHeight3 = b.getMeasuredHeight();
                            m47149a(i13, a, makeMeasureSpec2, b);
                            this.f22986f.mo47168a(i13, b);
                            measuredHeight2 = measuredHeight3;
                        }
                        i6 = Math.max(i12, measuredWidth2 + flexItem.mo47229m() + flexItem.mo47227o() + this.f22986f.mo47167a(b));
                        gVar.f22966e += measuredHeight2 + flexItem.mo47228n() + flexItem.mo47226p();
                        i5 = i9;
                    }
                    gVar.f22968g = Math.max(gVar.f22968g, i6);
                    i12 = i6;
                }
                i11++;
                i10 = i5;
                f = 0.0f;
            }
            int i15 = i10;
            if (z2 && i15 != gVar.f22966e) {
                m47147a(i, i2, gVar, i3, i4, true);
            }
        }
    }

    /* renamed from: b */
    private void m47124b(int i, int i2, C6901g gVar, int i3, int i4, boolean z) {
        int i5;
        int i6;
        int i7;
        int i8 = gVar.f22966e;
        float f = 0.0f;
        if (gVar.f22972k > 0.0f && i3 <= gVar.f22966e) {
            float f2 = (gVar.f22966e - i3) / gVar.f22972k;
            gVar.f22966e = i4 + gVar.f22967f;
            if (!z) {
                gVar.f22968g = Integer.MIN_VALUE;
            }
            int i9 = 0;
            boolean z2 = false;
            float f3 = 0.0f;
            int i10 = 0;
            while (i9 < gVar.f22969h) {
                int i11 = gVar.f22976o + i9;
                View b = this.f22986f.mo47163b(i11);
                if (b == null || b.getVisibility() == 8) {
                    i5 = i9;
                } else {
                    FlexItem flexItem = (FlexItem) b.getLayoutParams();
                    int flexDirection = this.f22986f.getFlexDirection();
                    if (flexDirection == 0 || flexDirection == 1) {
                        i5 = i9;
                        int measuredWidth = b.getMeasuredWidth();
                        long[] jArr = this.f22988h;
                        if (jArr != null) {
                            measuredWidth = m47144a(jArr[i11]);
                        }
                        int measuredHeight = b.getMeasuredHeight();
                        long[] jArr2 = this.f22988h;
                        if (jArr2 != null) {
                            measuredHeight = m47122b(jArr2[i11]);
                        }
                        if (this.f22987g[i11] || flexItem.mo47241e() <= 0.0f) {
                            i7 = measuredWidth;
                        } else {
                            float e = measuredWidth - (flexItem.mo47241e() * f2);
                            if (i5 == gVar.f22969h - 1) {
                                e += f3;
                                f3 = 0.0f;
                            }
                            int round = Math.round(e);
                            if (round < flexItem.mo47237g()) {
                                round = flexItem.mo47237g();
                                this.f22987g[i11] = true;
                                gVar.f22972k -= flexItem.mo47241e();
                                z2 = true;
                            } else {
                                f3 += e - round;
                                double d = f3;
                                if (d > 1.0d) {
                                    round++;
                                    f3 -= 1.0f;
                                } else if (d < -1.0d) {
                                    round--;
                                    f3 += 1.0f;
                                }
                            }
                            int b2 = m47123b(i2, flexItem, gVar.f22974m);
                            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(round, 1073741824);
                            b.measure(makeMeasureSpec, b2);
                            i7 = b.getMeasuredWidth();
                            int measuredHeight2 = b.getMeasuredHeight();
                            m47149a(i11, makeMeasureSpec, b2, b);
                            this.f22986f.mo47168a(i11, b);
                            measuredHeight = measuredHeight2;
                        }
                        i6 = Math.max(i10, measuredHeight + flexItem.mo47228n() + flexItem.mo47226p() + this.f22986f.mo47167a(b));
                        gVar.f22966e += i7 + flexItem.mo47229m() + flexItem.mo47227o();
                    } else {
                        int measuredHeight3 = b.getMeasuredHeight();
                        long[] jArr3 = this.f22988h;
                        if (jArr3 != null) {
                            measuredHeight3 = m47122b(jArr3[i11]);
                        }
                        int measuredWidth2 = b.getMeasuredWidth();
                        long[] jArr4 = this.f22988h;
                        if (jArr4 != null) {
                            measuredWidth2 = m47144a(jArr4[i11]);
                        }
                        if (this.f22987g[i11] || flexItem.mo47241e() <= f) {
                            i5 = i9;
                        } else {
                            float e2 = measuredHeight3 - (flexItem.mo47241e() * f2);
                            if (i9 == gVar.f22969h - 1) {
                                e2 += f3;
                                f3 = 0.0f;
                            }
                            int round2 = Math.round(e2);
                            if (round2 < flexItem.mo47235h()) {
                                round2 = flexItem.mo47235h();
                                this.f22987g[i11] = true;
                                gVar.f22972k -= flexItem.mo47241e();
                                i5 = i9;
                                z2 = true;
                            } else {
                                f3 += e2 - round2;
                                i5 = i9;
                                double d2 = f3;
                                if (d2 > 1.0d) {
                                    round2++;
                                    f3 -= 1.0f;
                                } else if (d2 < -1.0d) {
                                    round2--;
                                    f3 += 1.0f;
                                }
                            }
                            int a = m47146a(i, flexItem, gVar.f22974m);
                            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(round2, 1073741824);
                            b.measure(a, makeMeasureSpec2);
                            measuredWidth2 = b.getMeasuredWidth();
                            int measuredHeight4 = b.getMeasuredHeight();
                            m47149a(i11, a, makeMeasureSpec2, b);
                            this.f22986f.mo47168a(i11, b);
                            measuredHeight3 = measuredHeight4;
                        }
                        i6 = Math.max(i10, measuredWidth2 + flexItem.mo47229m() + flexItem.mo47227o() + this.f22986f.mo47167a(b));
                        gVar.f22966e += measuredHeight3 + flexItem.mo47228n() + flexItem.mo47226p();
                    }
                    gVar.f22968g = Math.max(gVar.f22968g, i6);
                    i10 = i6;
                }
                i9 = i5 + 1;
                f = 0.0f;
            }
            if (z2 && i8 != gVar.f22966e) {
                m47124b(i, i2, gVar, i3, i4, true);
            }
        }
    }

    /* renamed from: a */
    private int m47146a(int i, FlexItem flexItem, int i2) {
        AbstractC6899e eVar = this.f22986f;
        int a = eVar.mo47169a(i, eVar.getPaddingLeft() + this.f22986f.getPaddingRight() + flexItem.mo47229m() + flexItem.mo47227o() + i2, flexItem.mo47253a());
        int size = View.MeasureSpec.getSize(a);
        if (size > flexItem.mo47233i()) {
            return View.MeasureSpec.makeMeasureSpec(flexItem.mo47233i(), View.MeasureSpec.getMode(a));
        }
        return size < flexItem.mo47237g() ? View.MeasureSpec.makeMeasureSpec(flexItem.mo47237g(), View.MeasureSpec.getMode(a)) : a;
    }

    /* renamed from: b */
    private int m47123b(int i, FlexItem flexItem, int i2) {
        AbstractC6899e eVar = this.f22986f;
        int b = eVar.mo47162b(i, eVar.getPaddingTop() + this.f22986f.getPaddingBottom() + flexItem.mo47228n() + flexItem.mo47226p() + i2, flexItem.mo47249b());
        int size = View.MeasureSpec.getSize(b);
        if (size > flexItem.mo47232j()) {
            return View.MeasureSpec.makeMeasureSpec(flexItem.mo47232j(), View.MeasureSpec.getMode(b));
        }
        return size < flexItem.mo47235h() ? View.MeasureSpec.makeMeasureSpec(flexItem.mo47235h(), View.MeasureSpec.getMode(b)) : b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m47125b(int i, int i2, int i3) {
        int i4;
        int i5;
        int flexDirection = this.f22986f.getFlexDirection();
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
        List<C6901g> flexLinesInternal = this.f22986f.getFlexLinesInternal();
        if (i5 == 1073741824) {
            int sumOfCrossSize = this.f22986f.getSumOfCrossSize() + i3;
            int i6 = 0;
            if (flexLinesInternal.size() == 1) {
                flexLinesInternal.get(0).f22968g = i4 - i3;
            } else if (flexLinesInternal.size() >= 2) {
                int alignContent = this.f22986f.getAlignContent();
                if (alignContent == 1) {
                    int i7 = i4 - sumOfCrossSize;
                    C6901g gVar = new C6901g();
                    gVar.f22968g = i7;
                    flexLinesInternal.add(0, gVar);
                } else if (alignContent == 2) {
                    this.f22986f.setFlexLines(m47130a(flexLinesInternal, i4, sumOfCrossSize));
                } else if (alignContent != 3) {
                    if (alignContent != 4) {
                        if (alignContent == 5 && sumOfCrossSize < i4) {
                            float size = (i4 - sumOfCrossSize) / flexLinesInternal.size();
                            int size2 = flexLinesInternal.size();
                            float f = 0.0f;
                            while (i6 < size2) {
                                C6901g gVar2 = flexLinesInternal.get(i6);
                                float f2 = gVar2.f22968g + size;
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
                                gVar2.f22968g = round;
                                i6++;
                            }
                        }
                    } else if (sumOfCrossSize >= i4) {
                        this.f22986f.setFlexLines(m47130a(flexLinesInternal, i4, sumOfCrossSize));
                    } else {
                        int size3 = (i4 - sumOfCrossSize) / (flexLinesInternal.size() * 2);
                        ArrayList arrayList = new ArrayList();
                        C6901g gVar3 = new C6901g();
                        gVar3.f22968g = size3;
                        for (C6901g gVar4 : flexLinesInternal) {
                            arrayList.add(gVar3);
                            arrayList.add(gVar4);
                            arrayList.add(gVar3);
                        }
                        this.f22986f.setFlexLines(arrayList);
                    }
                } else if (sumOfCrossSize < i4) {
                    float size4 = (i4 - sumOfCrossSize) / (flexLinesInternal.size() - 1);
                    ArrayList arrayList2 = new ArrayList();
                    int size5 = flexLinesInternal.size();
                    float f3 = 0.0f;
                    while (i6 < size5) {
                        arrayList2.add(flexLinesInternal.get(i6));
                        if (i6 != flexLinesInternal.size() - 1) {
                            C6901g gVar5 = new C6901g();
                            if (i6 == flexLinesInternal.size() - 2) {
                                gVar5.f22968g = Math.round(f3 + size4);
                                f3 = 0.0f;
                            } else {
                                gVar5.f22968g = Math.round(size4);
                            }
                            f3 += size4 - gVar5.f22968g;
                            if (f3 > 1.0f) {
                                gVar5.f22968g++;
                                f3 -= 1.0f;
                            } else if (f3 < -1.0f) {
                                gVar5.f22968g--;
                                f3 += 1.0f;
                            }
                            arrayList2.add(gVar5);
                        }
                        i6++;
                    }
                    this.f22986f.setFlexLines(arrayList2);
                }
            }
        }
    }

    /* renamed from: a */
    private List<C6901g> m47130a(List<C6901g> list, int i, int i2) {
        ArrayList arrayList = new ArrayList();
        C6901g gVar = new C6901g();
        gVar.f22968g = (i - i2) / 2;
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (i3 == 0) {
                arrayList.add(gVar);
            }
            arrayList.add(list.get(i3));
            if (i3 == list.size() - 1) {
                arrayList.add(gVar);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m47153a() {
        m47152a(0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m47152a(int i) {
        View b;
        if (i < this.f22986f.getFlexItemCount()) {
            int flexDirection = this.f22986f.getFlexDirection();
            if (this.f22986f.getAlignItems() == 4) {
                int[] iArr = this.f22984a;
                List<C6901g> flexLinesInternal = this.f22986f.getFlexLinesInternal();
                int size = flexLinesInternal.size();
                for (int i2 = iArr != null ? iArr[i] : 0; i2 < size; i2++) {
                    C6901g gVar = flexLinesInternal.get(i2);
                    int i3 = gVar.f22969h;
                    for (int i4 = 0; i4 < i3; i4++) {
                        int i5 = gVar.f22976o + i4;
                        if (!(i4 >= this.f22986f.getFlexItemCount() || (b = this.f22986f.mo47163b(i5)) == null || b.getVisibility() == 8)) {
                            FlexItem flexItem = (FlexItem) b.getLayoutParams();
                            if (flexItem.mo47239f() == -1 || flexItem.mo47239f() == 4) {
                                if (flexDirection == 0 || flexDirection == 1) {
                                    m47141a(b, gVar.f22968g, i5);
                                } else if (flexDirection == 2 || flexDirection == 3) {
                                    m47120b(b, gVar.f22968g, i5);
                                } else {
                                    throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
                                }
                            }
                        }
                    }
                }
                return;
            }
            for (C6901g gVar2 : this.f22986f.getFlexLinesInternal()) {
                for (Integer num : gVar2.f22975n) {
                    View b2 = this.f22986f.mo47163b(num.intValue());
                    if (flexDirection == 0 || flexDirection == 1) {
                        m47141a(b2, gVar2.f22968g, num.intValue());
                    } else {
                        if (!(flexDirection == 2 || flexDirection == 3)) {
                            throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
                        }
                        m47120b(b2, gVar2.f22968g, num.intValue());
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private void m47141a(View view, int i, int i2) {
        int i3;
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int min = Math.min(Math.max(((i - flexItem.mo47228n()) - flexItem.mo47226p()) - this.f22986f.mo47167a(view), flexItem.mo47235h()), flexItem.mo47232j());
        long[] jArr = this.f22988h;
        if (jArr != null) {
            i3 = m47144a(jArr[i2]);
        } else {
            i3 = view.getMeasuredWidth();
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min, 1073741824);
        view.measure(makeMeasureSpec, makeMeasureSpec2);
        m47149a(i2, makeMeasureSpec, makeMeasureSpec2, view);
        this.f22986f.mo47168a(i2, view);
    }

    /* renamed from: b */
    private void m47120b(View view, int i, int i2) {
        int i3;
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int min = Math.min(Math.max(((i - flexItem.mo47229m()) - flexItem.mo47227o()) - this.f22986f.mo47167a(view), flexItem.mo47237g()), flexItem.mo47233i());
        long[] jArr = this.f22988h;
        if (jArr != null) {
            i3 = m47122b(jArr[i2]);
        } else {
            i3 = view.getMeasuredHeight();
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min, 1073741824);
        view.measure(makeMeasureSpec2, makeMeasureSpec);
        m47149a(i2, makeMeasureSpec2, makeMeasureSpec, view);
        this.f22986f.mo47168a(i2, view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m47138a(View view, C6901g gVar, int i, int i2, int i3, int i4) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int alignItems = this.f22986f.getAlignItems();
        if (flexItem.mo47239f() != -1) {
            alignItems = flexItem.mo47239f();
        }
        int i5 = gVar.f22968g;
        if (alignItems != 0) {
            if (alignItems != 1) {
                if (alignItems == 2) {
                    int measuredHeight = (((i5 - view.getMeasuredHeight()) + flexItem.mo47228n()) - flexItem.mo47226p()) / 2;
                    if (this.f22986f.getFlexWrap() != 2) {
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
                } else if (this.f22986f.getFlexWrap() != 2) {
                    int max = Math.max(gVar.f22973l - view.getBaseline(), flexItem.mo47228n());
                    view.layout(i, i2 + max, i3, i4 + max);
                    return;
                } else {
                    int max2 = Math.max((gVar.f22973l - view.getMeasuredHeight()) + view.getBaseline(), flexItem.mo47226p());
                    view.layout(i, i2 - max2, i3, i4 - max2);
                    return;
                }
            } else if (this.f22986f.getFlexWrap() != 2) {
                int i8 = i2 + i5;
                view.layout(i, (i8 - view.getMeasuredHeight()) - flexItem.mo47226p(), i3, i8 - flexItem.mo47226p());
                return;
            } else {
                view.layout(i, (i2 - i5) + view.getMeasuredHeight() + flexItem.mo47228n(), i3, (i4 - i5) + view.getMeasuredHeight() + flexItem.mo47228n());
                return;
            }
        }
        if (this.f22986f.getFlexWrap() != 2) {
            view.layout(i, i2 + flexItem.mo47228n(), i3, i4 + flexItem.mo47228n());
        } else {
            view.layout(i, i2 - flexItem.mo47226p(), i3, i4 - flexItem.mo47226p());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m47137a(View view, C6901g gVar, boolean z, int i, int i2, int i3, int i4) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int alignItems = this.f22986f.getAlignItems();
        if (flexItem.mo47239f() != -1) {
            alignItems = flexItem.mo47239f();
        }
        int i5 = gVar.f22968g;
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
                view.layout(((i + i5) - view.getMeasuredWidth()) - flexItem.mo47227o(), i2, ((i3 + i5) - view.getMeasuredWidth()) - flexItem.mo47227o(), i4);
                return;
            } else {
                view.layout((i - i5) + view.getMeasuredWidth() + flexItem.mo47229m(), i2, (i3 - i5) + view.getMeasuredWidth() + flexItem.mo47229m(), i4);
                return;
            }
        }
        if (!z) {
            view.layout(i + flexItem.mo47229m(), i2, i3 + flexItem.mo47229m(), i4);
        } else {
            view.layout(i - flexItem.mo47227o(), i2, i3 - flexItem.mo47227o(), i4);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m47127b(int i) {
        long[] jArr = this.f22988h;
        if (jArr == null) {
            if (i < 10) {
                i = 10;
            }
            this.f22988h = new long[i];
        } else if (jArr.length < i) {
            int length = jArr.length * 2;
            if (length >= i) {
                i = length;
            }
            this.f22988h = Arrays.copyOf(this.f22988h, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m47114c(int i) {
        long[] jArr = this.f22985b;
        if (jArr == null) {
            if (i < 10) {
                i = 10;
            }
            this.f22985b = new long[i];
        } else if (jArr.length < i) {
            int length = jArr.length * 2;
            if (length >= i) {
                i = length;
            }
            this.f22985b = Arrays.copyOf(this.f22985b, i);
        }
    }

    /* renamed from: a */
    private void m47149a(int i, int i2, int i3, View view) {
        long[] jArr = this.f22985b;
        if (jArr != null) {
            jArr[i] = m47126b(i2, i3);
        }
        long[] jArr2 = this.f22988h;
        if (jArr2 != null) {
            jArr2[i] = m47126b(view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m47110d(int i) {
        int[] iArr = this.f22984a;
        if (iArr == null) {
            if (i < 10) {
                i = 10;
            }
            this.f22984a = new int[i];
        } else if (iArr.length < i) {
            int length = iArr.length * 2;
            if (length >= i) {
                i = length;
            }
            this.f22984a = Arrays.copyOf(this.f22984a, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m47131a(List<C6901g> list, int i) {
        if (!f22981c && this.f22984a == null) {
            throw new AssertionError();
        } else if (f22981c || this.f22985b != null) {
            int i2 = this.f22984a[i];
            if (i2 == -1) {
                i2 = 0;
            }
            for (int size = list.size() - 1; size >= i2; size--) {
                list.remove(size);
            }
            int[] iArr = this.f22984a;
            int length = iArr.length - 1;
            if (i > length) {
                Arrays.fill(iArr, -1);
            } else {
                Arrays.fill(iArr, i, length, -1);
            }
            long[] jArr = this.f22985b;
            int length2 = jArr.length - 1;
            if (i > length2) {
                Arrays.fill(jArr, 0L);
            } else {
                Arrays.fill(jArr, i, length2, 0L);
            }
        } else {
            throw new AssertionError();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.flexbox.i$b */
    /* loaded from: classes4.dex */
    public static class C6906b implements Comparable<C6906b> {

        /* renamed from: a */
        int f22991a;

        /* renamed from: b */
        int f22992b;

        private C6906b() {
        }

        /* renamed from: a */
        public int compareTo(@AbstractC0208af C6906b bVar) {
            int i = this.f22992b;
            int i2 = bVar.f22992b;
            return i != i2 ? i - i2 : this.f22991a - bVar.f22991a;
        }

        public String toString() {
            return "Order{order=" + this.f22992b + ", index=" + this.f22991a + '}';
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.flexbox.i$a */
    /* loaded from: classes4.dex */
    public static class C6905a {

        /* renamed from: a */
        List<C6901g> f22989a;

        /* renamed from: b */
        int f22990b;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public void m47102a() {
            this.f22989a = null;
            this.f22990b = 0;
        }
    }
}
