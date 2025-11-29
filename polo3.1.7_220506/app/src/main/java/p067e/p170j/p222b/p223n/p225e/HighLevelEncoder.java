package p067e.p170j.p222b.p223n.p225e;

import com.flurry.android.Constants;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import p067e.p170j.p222b.p226o.BitArray;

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
    */
    public BitArray m5861a() {
        int i;
        Collection<State> singletonList = Collections.singletonList(State.f16664e);
        int i2 = 0;
        while (true) {
            byte[] bArr = this.f16661a;
            if (i2 >= bArr.length) {
                return ((State) Collections.min(singletonList, new C4672a(this))).m5850a(this.f16661a);
            }
            int i3 = i2 + 1;
            byte b = i3 < bArr.length ? bArr[i3] : (byte) 0;
            byte b2 = this.f16661a[i2];
            if (b2 == 13) {
                if (b == 10) {
                    i = 2;
                    if (i <= 0) {
                    }
                    i2++;
                }
                i = 0;
                if (i <= 0) {
                }
                i2++;
            } else if (b2 == 44) {
                if (b == 32) {
                    i = 4;
                    if (i <= 0) {
                    }
                    i2++;
                }
                i = 0;
                if (i <= 0) {
                }
                i2++;
            } else if (b2 != 46) {
                if (b2 == 58 && b == 32) {
                    i = 5;
                    if (i <= 0) {
                        singletonList = m5856a(singletonList, i2, i);
                        i2 = i3;
                    } else {
                        singletonList = m5857a(singletonList, i2);
                    }
                    i2++;
                }
                i = 0;
                if (i <= 0) {
                }
                i2++;
            } else {
                if (b == 32) {
                    i = 3;
                    if (i <= 0) {
                    }
                    i2++;
                }
                i = 0;
                if (i <= 0) {
                }
                i2++;
            }
        }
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
