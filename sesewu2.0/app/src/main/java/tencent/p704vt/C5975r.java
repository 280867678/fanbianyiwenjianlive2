package tencent.p704vt;

import java.util.AbstractList;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: Options.java */
/* renamed from: tencent.vt.r */
/* loaded from: classes.dex */
public final class C5975r extends AbstractList<ByteString> implements RandomAccess {

    /* renamed from: c */
    public static final /* synthetic */ int f22814c = 0;

    /* renamed from: a */
    public final ByteString[] f22815a;

    /* renamed from: b */
    public final int[] f22816b;

    public C5975r(ByteString[] iVarArr, int[] iArr) {
        this.f22815a = iVarArr;
        this.f22816b = iArr;
    }

    /* renamed from: f */
    public static void m2091f(long j, C5969f fVar, int i, List<ByteString> list, int i2, int i3, List<Integer> list2) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        C5969f fVar2;
        if (i2 < i3) {
            for (int i9 = i2; i9 < i3; i9++) {
                if (list.get(i9).mo2051o() < i) {
                    throw new AssertionError();
                }
            }
            ByteString iVar = list.get(i2);
            ByteString iVar2 = list.get(i3 - 1);
            if (i == iVar.mo2051o()) {
                i5 = list2.get(i2).intValue();
                int i10 = i2 + 1;
                iVar = list.get(i10);
                i4 = i10;
            } else {
                i5 = -1;
                i4 = i2;
            }
            long j2 = 4;
            if (iVar.mo2055j(i) != iVar2.mo2055j(i)) {
                int i11 = 1;
                for (int i12 = i4 + 1; i12 < i3; i12++) {
                    if (list.get(i12 - 1).mo2055j(i) != list.get(i12).mo2055j(i)) {
                        i11++;
                    }
                }
                long j3 = j + ((int) (fVar.f22791b / 4)) + 2 + (i11 * 2);
                fVar.m2136B0(i11);
                fVar.m2136B0(i5);
                for (int i13 = i4; i13 < i3; i13++) {
                    byte j4 = list.get(i13).mo2055j(i);
                    if (i13 == i4 || j4 != list.get(i13 - 1).mo2055j(i)) {
                        fVar.m2136B0(j4 & 255);
                    }
                }
                C5969f fVar3 = new C5969f();
                int i14 = i4;
                while (i14 < i3) {
                    byte j5 = list.get(i14).mo2055j(i);
                    int i15 = i14 + 1;
                    int i16 = i15;
                    while (true) {
                        if (i16 >= i3) {
                            i7 = i3;
                            break;
                        } else if (j5 != list.get(i16).mo2055j(i)) {
                            i7 = i16;
                            break;
                        } else {
                            i16++;
                        }
                    }
                    if (i15 == i7 && i + 1 == list.get(i14).mo2051o()) {
                        fVar.m2136B0(list2.get(i14).intValue());
                        i8 = i7;
                        fVar2 = fVar3;
                    } else {
                        fVar.m2136B0((int) ((((int) (fVar3.f22791b / j2)) + j3) * (-1)));
                        i8 = i7;
                        fVar2 = fVar3;
                        m2091f(j3, fVar3, i + 1, list, i14, i7, list2);
                    }
                    fVar3 = fVar2;
                    i14 = i8;
                    j2 = 4;
                }
                C5969f fVar4 = fVar3;
                fVar.mo2042i(fVar4, fVar4.f22791b);
                return;
            }
            int i17 = 0;
            int min = Math.min(iVar.mo2051o(), iVar2.mo2051o());
            for (int i18 = i; i18 < min && iVar.mo2055j(i18) == iVar2.mo2055j(i18); i18++) {
                i17++;
            }
            long j6 = 1 + j + ((int) (fVar.f22791b / 4)) + 2 + i17;
            fVar.m2136B0(-i17);
            fVar.m2136B0(i5);
            int i19 = i;
            while (true) {
                i6 = i + i17;
                if (i19 >= i6) {
                    break;
                }
                fVar.m2136B0(iVar.mo2055j(i19) & 255);
                i19++;
            }
            if (i4 + 1 != i3) {
                C5969f fVar5 = new C5969f();
                fVar.m2136B0((int) ((((int) (fVar5.f22791b / 4)) + j6) * (-1)));
                m2091f(j6, fVar5, i6, list, i4, i3, list2);
                fVar.mo2042i(fVar5, fVar5.f22791b);
            } else if (i6 == list.get(i4).mo2051o()) {
                fVar.m2136B0(list2.get(i4).intValue());
            } else {
                throw new AssertionError();
            }
        } else {
            throw new AssertionError();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i) {
        return this.f22815a[i];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f22815a.length;
    }
}
