package p067e.p170j.p222b.p244u.p246d;

import com.google.zxing.NotFoundException;
import java.util.ArrayList;
import java.util.List;
import p067e.p170j.p222b.ResultPointCallback;
import p067e.p170j.p222b.p226o.BitMatrix;

/* renamed from: e.j.b.u.d.b */
/* loaded from: classes.dex */
public final class AlignmentPatternFinder {

    /* renamed from: a */
    public final BitMatrix f17001a;

    /* renamed from: c */
    public final int f17003c;

    /* renamed from: d */
    public final int f17004d;

    /* renamed from: e */
    public final int f17005e;

    /* renamed from: f */
    public final int f17006f;

    /* renamed from: g */
    public final float f17007g;

    /* renamed from: i */
    public final ResultPointCallback f17009i;

    /* renamed from: b */
    public final List<AlignmentPattern> f17002b = new ArrayList(5);

    /* renamed from: h */
    public final int[] f17008h = new int[3];

    public AlignmentPatternFinder(BitMatrix bVar, int i, int i2, int i3, int i4, float f, ResultPointCallback lVar) {
        this.f17001a = bVar;
        this.f17003c = i;
        this.f17004d = i2;
        this.f17005e = i3;
        this.f17006f = i4;
        this.f17007g = f;
        this.f17009i = lVar;
    }

    /* renamed from: a */
    public AlignmentPattern m5225a() throws NotFoundException {
        AlignmentPattern a;
        AlignmentPattern a2;
        int i = this.f17003c;
        int i2 = this.f17006f;
        int i3 = this.f17005e + i;
        int i4 = this.f17004d + (i2 / 2);
        int[] iArr = new int[3];
        for (int i5 = 0; i5 < i2; i5++) {
            int i6 = ((i5 & 1) == 0 ? (i5 + 1) / 2 : -((i5 + 1) / 2)) + i4;
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            int i7 = i;
            while (i7 < i3 && !this.f17001a.m5816b(i7, i6)) {
                i7++;
            }
            int i8 = 0;
            while (i7 < i3) {
                if (!this.f17001a.m5816b(i7, i6)) {
                    if (i8 == 1) {
                        i8++;
                    }
                    iArr[i8] = iArr[i8] + 1;
                } else if (i8 == 1) {
                    iArr[1] = iArr[1] + 1;
                } else if (i8 != 2) {
                    i8++;
                    iArr[i8] = iArr[i8] + 1;
                } else if (m5223a(iArr) && (a2 = m5221a(iArr, i6, i7)) != null) {
                    return a2;
                } else {
                    iArr[0] = iArr[2];
                    iArr[1] = 1;
                    iArr[2] = 0;
                    i8 = 1;
                }
                i7++;
            }
            if (m5223a(iArr) && (a = m5221a(iArr, i6, i3)) != null) {
                return a;
            }
        }
        if (!this.f17002b.isEmpty()) {
            return this.f17002b.get(0);
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: a */
    public static float m5222a(int[] iArr, int i) {
        return (i - iArr[2]) - (iArr[1] / 2.0f);
    }

    /* renamed from: a */
    public final boolean m5223a(int[] iArr) {
        float f = this.f17007g;
        float f2 = f / 2.0f;
        for (int i = 0; i < 3; i++) {
            if (Math.abs(f - iArr[i]) >= f2) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0062, code lost:
        if (r2[1] <= r12) goto L_0x0065;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0065, code lost:
        if (r10 >= r1) goto L_0x0079;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006b, code lost:
        if (r0.m5816b(r11, r10) != false) goto L_0x0079;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006f, code lost:
        if (r2[2] > r12) goto L_0x0079;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0071, code lost:
        r2[2] = r2[2] + 1;
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x007b, code lost:
        if (r2[2] <= r12) goto L_0x007e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x007d, code lost:
        return Float.NaN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x008f, code lost:
        if ((java.lang.Math.abs(((r2[0] + r2[1]) + r2[2]) - r13) * 5) < (r13 * 2)) goto L_0x0092;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0091, code lost:
        return Float.NaN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0096, code lost:
        if (m5223a(r2) == false) goto L_0x009d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x009c, code lost:
        return m5222a(r2, r10);
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float m5224a(int i, int i2, int i3, int i4) {
        BitMatrix bVar = this.f17001a;
        int d = bVar.m5812d();
        int[] iArr = this.f17008h;
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        int i5 = i;
        while (i5 >= 0 && bVar.m5816b(i2, i5) && iArr[1] <= i3) {
            iArr[1] = iArr[1] + 1;
            i5--;
        }
        if (i5 >= 0 && iArr[1] <= i3) {
            while (i5 >= 0 && !bVar.m5816b(i2, i5) && iArr[0] <= i3) {
                iArr[0] = iArr[0] + 1;
                i5--;
            }
            if (iArr[0] > i3) {
                return Float.NaN;
            }
            int i6 = i + 1;
            while (i6 < d && bVar.m5816b(i2, i6) && iArr[1] <= i3) {
                iArr[1] = iArr[1] + 1;
                i6++;
            }
        }
        return Float.NaN;
    }

    /* renamed from: a */
    public final AlignmentPattern m5221a(int[] iArr, int i, int i2) {
        int i3 = iArr[0] + iArr[1] + iArr[2];
        float a = m5222a(iArr, i2);
        float a2 = m5224a(i, (int) a, iArr[1] * 2, i3);
        if (Float.isNaN(a2)) {
            return null;
        }
        float f = ((iArr[0] + iArr[1]) + iArr[2]) / 3.0f;
        for (AlignmentPattern aVar : this.f17002b) {
            if (aVar.m5227a(f, a2, a)) {
                return aVar.m5226b(a2, a, f);
            }
        }
        AlignmentPattern aVar2 = new AlignmentPattern(a, a2, f);
        this.f17002b.add(aVar2);
        ResultPointCallback lVar = this.f17009i;
        if (lVar == null) {
            return null;
        }
        lVar.m5903a(aVar2);
        return null;
    }
}
