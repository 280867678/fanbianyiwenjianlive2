package f;

import d.g.b;
import d.j.b.c;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class p extends b<h> implements RandomAccess {

    /* renamed from: d  reason: collision with root package name */
    public static final a f3457d = new a(null);

    /* renamed from: b  reason: collision with root package name */
    public final h[] f3458b;

    /* renamed from: c  reason: collision with root package name */
    public final int[] f3459c;

    /* loaded from: classes.dex */
    public static final class a {
        public a(c cVar) {
        }

        public final void a(long j, e eVar, int i, List<? extends h> list, int i2, int i3, List<Integer> list2) {
            int i4;
            int i5;
            int i6;
            int i7 = i;
            if (i2 < i3) {
                for (int i8 = i2; i8 < i3; i8++) {
                    if (!(((h) list.get(i8)).c() >= i7)) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                }
                h hVar = (h) list.get(i2);
                h hVar2 = (h) list.get(i3 - 1);
                if (i7 == hVar.c()) {
                    i5 = list2.get(i2).intValue();
                    int i9 = i2 + 1;
                    hVar = (h) list.get(i9);
                    i4 = i9;
                } else {
                    i4 = i2;
                    i5 = -1;
                }
                if (hVar.f(i7) != hVar2.f(i7)) {
                    int i10 = 1;
                    for (int i11 = i4 + 1; i11 < i3; i11++) {
                        if (((h) list.get(i11 - 1)).f(i7) != ((h) list.get(i11)).f(i7)) {
                            i10++;
                        }
                    }
                    long b2 = b(eVar) + j + 2 + (i10 * 2);
                    eVar.P(i10);
                    eVar.P(i5);
                    for (int i12 = i4; i12 < i3; i12++) {
                        byte f2 = ((h) list.get(i12)).f(i7);
                        if (i12 == i4 || f2 != ((h) list.get(i12 - 1)).f(i7)) {
                            eVar.P(f2 & 255);
                        }
                    }
                    e eVar2 = new e();
                    while (i4 < i3) {
                        byte f3 = ((h) list.get(i4)).f(i7);
                        int i13 = i4 + 1;
                        int i14 = i13;
                        while (true) {
                            if (i14 >= i3) {
                                i6 = i3;
                                break;
                            } else if (f3 != ((h) list.get(i14)).f(i7)) {
                                i6 = i14;
                                break;
                            } else {
                                i14++;
                            }
                        }
                        if (i13 == i6 && i7 + 1 == ((h) list.get(i4)).c()) {
                            eVar.P(list2.get(i4).intValue());
                            i4 = i6;
                            eVar2 = eVar2;
                        } else {
                            eVar.P(((int) (b(eVar2) + b2)) * (-1));
                            i4 = i6;
                            eVar2 = eVar2;
                            a(b2, eVar2, i7 + 1, list, i4, i6, list2);
                        }
                    }
                    eVar.M(eVar2);
                    return;
                }
                int min = Math.min(hVar.c(), hVar2.c());
                int i15 = 0;
                for (int i16 = i7; i16 < min && hVar.f(i16) == hVar2.f(i16); i16++) {
                    i15++;
                }
                long b3 = b(eVar) + j + 2 + i15 + 1;
                eVar.P(-i15);
                eVar.P(i5);
                int i17 = i7 + i15;
                while (i7 < i17) {
                    eVar.P(hVar.f(i7) & 255);
                    i7++;
                }
                if (i4 + 1 == i3) {
                    if (i17 == ((h) list.get(i4)).c()) {
                        eVar.P(list2.get(i4).intValue());
                        return;
                    }
                    throw new IllegalStateException("Check failed.".toString());
                }
                e eVar3 = new e();
                eVar.P(((int) (b(eVar3) + b3)) * (-1));
                a(b3, eVar3, i17, list, i4, i3, list2);
                eVar.M(eVar3);
                return;
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        }

        public final long b(e eVar) {
            return eVar.f3436c / 4;
        }
    }

    public p(h[] hVarArr, int[] iArr, c cVar) {
        this.f3458b = hVarArr;
        this.f3459c = iArr;
    }

    @Override // d.g.a
    public int a() {
        return this.f3458b.length;
    }

    @Override // d.g.a, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof h) {
            return super.contains((h) obj);
        }
        return false;
    }

    @Override // d.g.b, java.util.List
    public Object get(int i) {
        return this.f3458b[i];
    }

    @Override // d.g.b, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof h) {
            return super.indexOf((h) obj);
        }
        return -1;
    }

    @Override // d.g.b, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof h) {
            return super.lastIndexOf((h) obj);
        }
        return -1;
    }
}
