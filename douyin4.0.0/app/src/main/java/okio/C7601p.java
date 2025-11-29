package okio;

import java.util.AbstractList;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: Options.java */
/* renamed from: okio.p */
/* loaded from: classes2.dex */
public final class C7601p extends AbstractList<ByteString> implements RandomAccess {

    /* renamed from: a */
    final ByteString[] f37491a;

    /* renamed from: b */
    final int[] f37492b;

    private C7601p(ByteString[] byteStringArr, int[] iArr) {
        this.f37491a = byteStringArr;
        this.f37492b = iArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00bc, code lost:
        continue;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static okio.C7601p m696a(okio.ByteString... r10) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.C7601p.m696a(okio.ByteString[]):okio.p");
    }

    /* renamed from: a */
    private static void m698a(long j, C7593c cVar, int i, List<ByteString> list, int i2, int i3, List<Integer> list2) {
        int i4;
        int i5;
        int i6;
        if (i2 < i3) {
            for (int i7 = i2; i7 < i3; i7++) {
                if (list.get(i7).size() < i) {
                    throw new AssertionError();
                }
            }
            ByteString byteString = list.get(i2);
            ByteString byteString2 = list.get(i3 - 1);
            int i8 = -1;
            if (i == byteString.size()) {
                i8 = list2.get(i2).intValue();
                int i9 = i2 + 1;
                byteString = list.get(i9);
                i4 = i9;
            } else {
                i4 = i2;
            }
            if (byteString.getByte(i) != byteString2.getByte(i)) {
                int i10 = 1;
                for (int i11 = i4 + 1; i11 < i3; i11++) {
                    if (list.get(i11 - 1).getByte(i) != list.get(i11).getByte(i)) {
                        i10++;
                    }
                }
                long a = j + m697a(cVar) + 2 + (i10 * 2);
                cVar.mo680j(i10);
                cVar.mo680j(i8);
                for (int i12 = i4; i12 < i3; i12++) {
                    byte b = list.get(i12).getByte(i);
                    if (i12 == i4 || b != list.get(i12 - 1).getByte(i)) {
                        cVar.mo680j(b & 255);
                    }
                }
                C7593c cVar2 = new C7593c();
                int i13 = i4;
                while (i13 < i3) {
                    byte b2 = list.get(i13).getByte(i);
                    int i14 = i13 + 1;
                    int i15 = i14;
                    while (true) {
                        if (i15 >= i3) {
                            i6 = i3;
                            break;
                        } else if (b2 != list.get(i15).getByte(i)) {
                            i6 = i15;
                            break;
                        } else {
                            i15++;
                        }
                    }
                    if (i14 == i6 && i + 1 == list.get(i13).size()) {
                        cVar.mo680j(list2.get(i13).intValue());
                        i13 = i6;
                        cVar2 = cVar2;
                    } else {
                        cVar.mo680j((int) ((m697a(cVar2) + a) * (-1)));
                        i13 = i6;
                        cVar2 = cVar2;
                        m698a(a, cVar2, i + 1, list, i13, i6, list2);
                    }
                }
                cVar.mo615a_(cVar2, cVar2.m777b());
                return;
            }
            int min = Math.min(byteString.size(), byteString2.size());
            int i16 = 0;
            for (int i17 = i; i17 < min && byteString.getByte(i17) == byteString2.getByte(i17); i17++) {
                i16++;
            }
            long a2 = 1 + j + m697a(cVar) + 2 + i16;
            cVar.mo680j(-i16);
            cVar.mo680j(i8);
            int i18 = i;
            while (true) {
                i5 = i + i16;
                if (i18 >= i5) {
                    break;
                }
                cVar.mo680j(byteString.getByte(i18) & 255);
                i18++;
            }
            if (i4 + 1 != i3) {
                C7593c cVar3 = new C7593c();
                cVar.mo680j((int) ((m697a(cVar3) + a2) * (-1)));
                m698a(a2, cVar3, i5, list, i4, i3, list2);
                cVar.mo615a_(cVar3, cVar3.m777b());
            } else if (i5 == list.get(i4).size()) {
                cVar.mo680j(list2.get(i4).intValue());
            } else {
                throw new AssertionError();
            }
        } else {
            throw new AssertionError();
        }
    }

    /* renamed from: a */
    public ByteString get(int i) {
        return this.f37491a[i];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f37491a.length;
    }

    /* renamed from: a */
    private static int m697a(C7593c cVar) {
        return (int) (cVar.m777b() / 4);
    }
}
