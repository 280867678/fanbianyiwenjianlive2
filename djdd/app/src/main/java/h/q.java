package h;

import com.duoduo.ui.widgets.KeyboardListenRelativeLayout;
import java.util.AbstractList;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: Options.java */
/* loaded from: classes.dex */
public final class q extends AbstractList<f> implements RandomAccess {

    /* renamed from: a  reason: collision with root package name */
    final f[] f12519a;

    /* renamed from: b  reason: collision with root package name */
    final int[] f12520b;

    private q(f[] fVarArr, int[] iArr) {
        this.f12519a = fVarArr;
        this.f12520b = iArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00bc, code lost:
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static h.q a(h.f... r10) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: h.q.a(h.f[]):h.q");
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f12519a.length;
    }

    @Override // java.util.AbstractList, java.util.List
    public f get(int i2) {
        return this.f12519a[i2];
    }

    private static void a(long j2, c cVar, int i2, List<f> list, int i3, int i4, List<Integer> list2) {
        int i5;
        int i6;
        int i7 = i3;
        if (i7 < i4) {
            for (int i8 = i7; i8 < i4; i8++) {
                if (list.get(i8).j() < i2) {
                    throw new AssertionError();
                }
            }
            f fVar = list.get(i3);
            f fVar2 = list.get(i4 - 1);
            int i9 = -1;
            if (i2 == fVar.j()) {
                i9 = list2.get(i7).intValue();
                i7++;
                fVar = list.get(i7);
            }
            if (fVar.a(i2) != fVar2.a(i2)) {
                int i10 = 1;
                for (int i11 = i7 + 1; i11 < i4; i11++) {
                    if (list.get(i11 - 1).a(i2) != list.get(i11).a(i2)) {
                        i10++;
                    }
                }
                long a2 = j2 + a(cVar) + 2 + (i10 * 2);
                cVar.writeInt(i10);
                cVar.writeInt(i9);
                for (int i12 = i7; i12 < i4; i12++) {
                    byte a3 = list.get(i12).a(i2);
                    if (i12 == i7 || a3 != list.get(i12 - 1).a(i2)) {
                        cVar.writeInt(a3 & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT);
                    }
                }
                c cVar2 = new c();
                int i13 = i7;
                while (i13 < i4) {
                    byte a4 = list.get(i13).a(i2);
                    int i14 = i13 + 1;
                    int i15 = i14;
                    while (true) {
                        if (i15 >= i4) {
                            i6 = i4;
                            break;
                        } else if (a4 != list.get(i15).a(i2)) {
                            i6 = i15;
                            break;
                        } else {
                            i15++;
                        }
                    }
                    if (i14 == i6 && i2 + 1 == list.get(i13).j()) {
                        cVar.writeInt(list2.get(i13).intValue());
                        i13 = i6;
                        cVar2 = cVar2;
                    } else {
                        cVar.writeInt((int) ((a(cVar2) + a2) * (-1)));
                        i13 = i6;
                        cVar2 = cVar2;
                        a(a2, cVar2, i2 + 1, list, i13, i6, list2);
                    }
                }
                cVar.b(cVar2, cVar2.A());
                return;
            }
            int min = Math.min(fVar.j(), fVar2.j());
            int i16 = 0;
            for (int i17 = i2; i17 < min && fVar.a(i17) == fVar2.a(i17); i17++) {
                i16++;
            }
            long a5 = 1 + j2 + a(cVar) + 2 + i16;
            cVar.writeInt(-i16);
            cVar.writeInt(i9);
            int i18 = i2;
            while (true) {
                i5 = i2 + i16;
                if (i18 >= i5) {
                    break;
                }
                cVar.writeInt(fVar.a(i18) & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT);
                i18++;
            }
            if (i7 + 1 != i4) {
                c cVar3 = new c();
                cVar.writeInt((int) ((a(cVar3) + a5) * (-1)));
                a(a5, cVar3, i5, list, i7, i4, list2);
                cVar.b(cVar3, cVar3.A());
            } else if (i5 == list.get(i7).j()) {
                cVar.writeInt(list2.get(i7).intValue());
            } else {
                throw new AssertionError();
            }
        } else {
            throw new AssertionError();
        }
    }

    private static int a(c cVar) {
        return (int) (cVar.A() / 4);
    }
}
