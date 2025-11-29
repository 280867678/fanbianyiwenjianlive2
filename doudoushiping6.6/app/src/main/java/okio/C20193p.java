package okio;

import java.util.AbstractList;
import java.util.List;
import java.util.RandomAccess;

/* renamed from: okio.p */
/* loaded from: classes3.dex */
public final class C20193p extends AbstractList<ByteString> implements RandomAccess {

    /* renamed from: a */
    final ByteString[] f62440a;

    /* renamed from: b */
    final int[] f62441b;

    private C20193p(ByteString[] byteStringArr, int[] iArr) {
        this.f62440a = byteStringArr;
        this.f62441b = iArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00bc, code lost:
        continue;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static okio.C20193p m7390a(okio.ByteString... r10) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.C20193p.m7390a(okio.ByteString[]):okio.p");
    }

    /* renamed from: a */
    private static void m7392a(long j, C20173c cVar, int i, List<ByteString> list, int i2, int i3, List<Integer> list2) {
        int i4;
        int i5;
        C20173c cVar2;
        int i6;
        int i7 = i2;
        if (i7 < i3) {
            for (int i8 = i7; i8 < i3; i8++) {
                if (list.get(i8).size() < i) {
                    throw new AssertionError();
                }
            }
            ByteString byteString = list.get(i2);
            ByteString byteString2 = list.get(i3 - 1);
            int i9 = -1;
            if (i == byteString.size()) {
                i9 = list2.get(i7).intValue();
                i7++;
                byteString = list.get(i7);
            }
            int i10 = i7;
            if (byteString.getByte(i) != byteString2.getByte(i)) {
                int i11 = 1;
                for (int i12 = i10 + 1; i12 < i3; i12++) {
                    if (list.get(i12 - 1).getByte(i) != list.get(i12).getByte(i)) {
                        i11++;
                    }
                }
                long a = j + m7391a(cVar) + 2 + (i11 * 2);
                cVar.mo7374j(i11);
                cVar.mo7374j(i9);
                for (int i13 = i10; i13 < i3; i13++) {
                    byte b = list.get(i13).getByte(i);
                    if (i13 == i10 || b != list.get(i13 - 1).getByte(i)) {
                        cVar.mo7374j(b & 255);
                    }
                }
                C20173c cVar3 = new C20173c();
                int i14 = i10;
                while (i14 < i3) {
                    byte b2 = list.get(i14).getByte(i);
                    int i15 = i14 + 1;
                    int i16 = i15;
                    while (true) {
                        if (i16 >= i3) {
                            i5 = i3;
                            break;
                        } else if (b2 != list.get(i16).getByte(i)) {
                            i5 = i16;
                            break;
                        } else {
                            i16++;
                        }
                    }
                    if (i15 == i5 && i + 1 == list.get(i14).size()) {
                        cVar.mo7374j(list2.get(i14).intValue());
                        i6 = i5;
                        cVar2 = cVar3;
                    } else {
                        cVar.mo7374j((int) ((m7391a(cVar3) + a) * (-1)));
                        i6 = i5;
                        cVar2 = cVar3;
                        m7392a(a, cVar3, i + 1, list, i14, i5, list2);
                    }
                    cVar3 = cVar2;
                    i14 = i6;
                }
                C20173c cVar4 = cVar3;
                cVar.write(cVar4, cVar4.m7488a());
                return;
            }
            int min = Math.min(byteString.size(), byteString2.size());
            int i17 = 0;
            for (int i18 = i; i18 < min && byteString.getByte(i18) == byteString2.getByte(i18); i18++) {
                i17++;
            }
            long a2 = 1 + j + m7391a(cVar) + 2 + i17;
            cVar.mo7374j(-i17);
            cVar.mo7374j(i9);
            int i19 = i;
            while (true) {
                i4 = i + i17;
                if (i19 >= i4) {
                    break;
                }
                cVar.mo7374j(byteString.getByte(i19) & 255);
                i19++;
            }
            if (i10 + 1 != i3) {
                C20173c cVar5 = new C20173c();
                cVar.mo7374j((int) ((m7391a(cVar5) + a2) * (-1)));
                m7392a(a2, cVar5, i4, list, i10, i3, list2);
                cVar.write(cVar5, cVar5.m7488a());
            } else if (i4 == list.get(i10).size()) {
                cVar.mo7374j(list2.get(i10).intValue());
            } else {
                throw new AssertionError();
            }
        } else {
            throw new AssertionError();
        }
    }

    /* renamed from: a */
    public ByteString get(int i) {
        return this.f62440a[i];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f62440a.length;
    }

    /* renamed from: a */
    private static int m7391a(C20173c cVar) {
        return (int) (cVar.m7488a() / 4);
    }
}
