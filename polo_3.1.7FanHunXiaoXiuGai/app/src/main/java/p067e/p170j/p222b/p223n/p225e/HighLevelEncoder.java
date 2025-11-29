package p067e.p170j.p222b.p223n.p225e;

import com.flurry.android.Constants;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;

/* renamed from: e.j.b.n.e.d */
/* loaded from: classes.dex */
public final class HighLevelEncoder {

    /* renamed from: b */
    public static final String[] f16657b = {"UPPER", "LOWER", "DIGIT", "MIXED", "PUNCT"};

    /* renamed from: c */
    public static final int[][] f16658c = {new int[]{0, 327708, 327710, 327709, 656318}, new int[]{590318, 0, 327710, 327709, 656318}, new int[]{262158, 590300, 0, 590301, 932798}, new int[]{327709, 327708, 656318, 0, 327710}, new int[]{327711, 656380, 656382, 656381, 0}};

    /* renamed from: d */
    public static final int[][] f16659d;

    /* renamed from: e */
    public static final int[][] f16660e;

    /* renamed from: a */
    public final byte[] f16661a;

    /* compiled from: HighLevelEncoder.java */
    /* renamed from: e.j.b.n.e.d$a */
    /* loaded from: classes.dex */
    public class C4672a implements Comparator<State> {
        public C4672a(HighLevelEncoder dVar) {
        }

        /* renamed from: a */
        public int compare(State fVar, State fVar2) {
            return fVar.m5849b() - fVar2.m5849b();
        }
    }

    static {
        int[][] iArr = (int[][]) Array.newInstance(int.class, 5, 256);
        f16659d = iArr;
        iArr[0][32] = 1;
        for (int i = 65; i <= 90; i++) {
            f16659d[0][i] = (i - 65) + 2;
        }
        f16659d[1][32] = 1;
        for (int i2 = 97; i2 <= 122; i2++) {
            f16659d[1][i2] = (i2 - 97) + 2;
        }
        f16659d[2][32] = 1;
        for (int i3 = 48; i3 <= 57; i3++) {
            f16659d[2][i3] = (i3 - 48) + 2;
        }
        int[][] iArr2 = f16659d;
        iArr2[2][44] = 12;
        iArr2[2][46] = 13;
        int[] iArr3 = {0, 32, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 27, 28, 29, 30, 31, 64, 92, 94, 95, 96, 124, 126, 127};
        for (int i4 = 0; i4 < 28; i4++) {
            f16659d[3][iArr3[i4]] = i4;
        }
        int[] iArr4 = {0, 13, 0, 0, 0, 0, 33, 39, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 58, 59, 60, 61, 62, 63, 91, 93, 123, 125};
        for (int i5 = 0; i5 < 31; i5++) {
            if (iArr4[i5] > 0) {
                f16659d[4][iArr4[i5]] = i5;
            }
        }
        int[][] iArr5 = (int[][]) Array.newInstance(int.class, 6, 6);
        f16660e = iArr5;
        for (int[] iArr6 : iArr5) {
            Arrays.fill(iArr6, -1);
        }
        int[][] iArr7 = f16660e;
        iArr7[0][4] = 0;
        iArr7[1][4] = 0;
        iArr7[1][0] = 28;
        iArr7[3][4] = 0;
        iArr7[2][4] = 0;
        iArr7[2][0] = 15;
    }

    public HighLevelEncoder(byte[] bArr) {
        this.f16661a = bArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0049  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public p067e.p170j.p222b.p226o.BitArray m5861a() {
        /*
            r8 = this;
            e.j.b.n.e.f r0 = p067e.p170j.p222b.p223n.p225e.State.f16664e
            java.util.List r0 = java.util.Collections.singletonList(r0)
            r1 = 0
            r2 = r0
            r0 = 0
        L_0x0009:
            byte[] r3 = r8.f16661a
            int r4 = r3.length
            if (r0 >= r4) goto L_0x0050
            int r4 = r0 + 1
            int r5 = r3.length
            if (r4 >= r5) goto L_0x0016
            r3 = r3[r4]
            goto L_0x0017
        L_0x0016:
            r3 = 0
        L_0x0017:
            byte[] r5 = r8.f16661a
            r5 = r5[r0]
            r6 = 13
            if (r5 == r6) goto L_0x003b
            r6 = 44
            r7 = 32
            if (r5 == r6) goto L_0x0037
            r6 = 46
            if (r5 == r6) goto L_0x0033
            r6 = 58
            if (r5 == r6) goto L_0x002f
        L_0x002d:
            r3 = 0
            goto L_0x0040
        L_0x002f:
            if (r3 != r7) goto L_0x002d
            r3 = 5
            goto L_0x0040
        L_0x0033:
            if (r3 != r7) goto L_0x002d
            r3 = 3
            goto L_0x0040
        L_0x0037:
            if (r3 != r7) goto L_0x002d
            r3 = 4
            goto L_0x0040
        L_0x003b:
            r5 = 10
            if (r3 != r5) goto L_0x002d
            r3 = 2
        L_0x0040:
            if (r3 <= 0) goto L_0x0049
            java.util.Collection r0 = m5856a(r2, r0, r3)
            r2 = r0
            r0 = r4
            goto L_0x004d
        L_0x0049:
            java.util.Collection r2 = r8.m5857a(r2, r0)
        L_0x004d:
            int r0 = r0 + 1
            goto L_0x0009
        L_0x0050:
            e.j.b.n.e.d$a r0 = new e.j.b.n.e.d$a
            r0.<init>(r8)
            java.lang.Object r0 = java.util.Collections.min(r2, r0)
            e.j.b.n.e.f r0 = (p067e.p170j.p222b.p223n.p225e.State) r0
            byte[] r1 = r8.f16661a
            e.j.b.o.a r0 = r0.m5850a(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p067e.p170j.p222b.p223n.p225e.HighLevelEncoder.m5861a():e.j.b.o.a");
    }

    /* renamed from: a */
    public final Collection<State> m5857a(Iterable<State> iterable, int i) {
        LinkedList linkedList = new LinkedList();
        for (State fVar : iterable) {
            m5859a(fVar, i, linkedList);
        }
        return m5858a(linkedList);
    }

    /* renamed from: a */
    public final void m5859a(State fVar, int i, Collection<State> collection) {
        char c = (char) (this.f16661a[i] & Constants.UNKNOWN);
        boolean z = f16659d[fVar.m5846c()][c] > 0;
        State fVar2 = null;
        for (int i2 = 0; i2 <= 4; i2++) {
            int i3 = f16659d[i2][c];
            if (i3 > 0) {
                if (fVar2 == null) {
                    fVar2 = fVar.m5848b(i);
                }
                if (!z || i2 == fVar.m5846c() || i2 == 2) {
                    collection.add(fVar2.m5852a(i2, i3));
                }
                if (!z && f16660e[fVar.m5846c()][i2] >= 0) {
                    collection.add(fVar2.m5847b(i2, i3));
                }
            }
        }
        if (fVar.m5854a() > 0 || f16659d[fVar.m5846c()][c] == 0) {
            collection.add(fVar.m5853a(i));
        }
    }

    /* renamed from: a */
    public static Collection<State> m5856a(Iterable<State> iterable, int i, int i2) {
        LinkedList linkedList = new LinkedList();
        for (State fVar : iterable) {
            m5860a(fVar, i, i2, linkedList);
        }
        return m5858a(linkedList);
    }

    /* renamed from: a */
    public static void m5860a(State fVar, int i, int i2, Collection<State> collection) {
        State b = fVar.m5848b(i);
        collection.add(b.m5852a(4, i2));
        if (fVar.m5846c() != 4) {
            collection.add(b.m5847b(4, i2));
        }
        if (i2 == 3 || i2 == 4) {
            collection.add(b.m5852a(2, 16 - i2).m5852a(2, 1));
        }
        if (fVar.m5854a() > 0) {
            collection.add(fVar.m5853a(i).m5853a(i + 1));
        }
    }

    /* renamed from: a */
    public static Collection<State> m5858a(Iterable<State> iterable) {
        LinkedList linkedList = new LinkedList();
        for (State fVar : iterable) {
            boolean z = true;
            Iterator it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                State fVar2 = (State) it.next();
                if (fVar2.m5851a(fVar)) {
                    z = false;
                    break;
                } else if (fVar.m5851a(fVar2)) {
                    it.remove();
                }
            }
            if (z) {
                linkedList.add(fVar);
            }
        }
        return linkedList;
    }
}
