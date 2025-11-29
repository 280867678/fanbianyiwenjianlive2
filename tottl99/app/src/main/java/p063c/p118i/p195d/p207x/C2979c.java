package p063c.p118i.p195d.p207x;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.taobao.sophix.PatchStatus;
import java.util.Arrays;
import java.util.Map;
import p063c.p118i.p195d.C2916d;
import p063c.p118i.p195d.C2919g;
import p063c.p118i.p195d.C2922j;
import p063c.p118i.p195d.C2927o;
import p063c.p118i.p195d.C2929q;
import p063c.p118i.p195d.EnumC2913a;
import p063c.p118i.p195d.EnumC2917e;
import p063c.p118i.p195d.p199u.C2939a;

/* renamed from: c.i.d.x.c */
/* loaded from: classes.dex */
public final class C2979c extends AbstractC2987k {

    /* renamed from: a */
    static final int[] f12609a = {52, 289, 97, 352, 49, 304, 112, 37, 292, 100, 265, 73, 328, 25, 280, 88, 13, 268, 76, 28, 259, 67, 322, 19, 274, 82, 7, 262, 70, 22, 385, 193, 448, 145, 400, 208, PatchStatus.CODE_LOAD_LIB_JSON, 388, 196, 168, 162, 138, 42};

    /* renamed from: b */
    private final boolean f12610b;

    /* renamed from: c */
    private final boolean f12611c;

    /* renamed from: d */
    private final StringBuilder f12612d;

    /* renamed from: e */
    private final int[] f12613e;

    public C2979c() {
        this(false);
    }

    public C2979c(boolean z) {
        this(z, false);
    }

    public C2979c(boolean z, boolean z2) {
        this.f12610b = z;
        this.f12611c = z2;
        this.f12612d = new StringBuilder(20);
        this.f12613e = new int[9];
    }

    /* renamed from: g */
    private static String m14206g(CharSequence charSequence) {
        int i;
        int length = charSequence.length();
        StringBuilder sb = new StringBuilder(length);
        int i2 = 0;
        while (i2 < length) {
            char charAt = charSequence.charAt(i2);
            if (charAt == '+' || charAt == '$' || charAt == '%' || charAt == '/') {
                i2++;
                char charAt2 = charSequence.charAt(i2);
                if (charAt != '$') {
                    if (charAt != '%') {
                        if (charAt != '+') {
                            if (charAt == '/') {
                                if (charAt2 >= 'A' && charAt2 <= 'O') {
                                    i = charAt2 - ' ';
                                } else if (charAt2 != 'Z') {
                                    throw C2919g.m13951a();
                                } else {
                                    charAt = ':';
                                }
                            }
                            charAt = 0;
                        } else if (charAt2 < 'A' || charAt2 > 'Z') {
                            throw C2919g.m13951a();
                        } else {
                            i = charAt2 + ' ';
                        }
                    } else if (charAt2 >= 'A' && charAt2 <= 'E') {
                        i = charAt2 - '&';
                    } else if (charAt2 >= 'F' && charAt2 <= 'J') {
                        i = charAt2 - 11;
                    } else if (charAt2 >= 'K' && charAt2 <= 'O') {
                        i = charAt2 + 16;
                    } else if (charAt2 < 'P' || charAt2 > 'T') {
                        if (charAt2 != 'U') {
                            if (charAt2 == 'V') {
                                charAt = '@';
                            } else if (charAt2 == 'W') {
                                charAt = '`';
                            } else if (charAt2 != 'X' && charAt2 != 'Y' && charAt2 != 'Z') {
                                throw C2919g.m13951a();
                            } else {
                                charAt = 127;
                            }
                        }
                        charAt = 0;
                    } else {
                        i = charAt2 + '+';
                    }
                } else if (charAt2 < 'A' || charAt2 > 'Z') {
                    throw C2919g.m13951a();
                } else {
                    i = charAt2 - '@';
                }
                charAt = (char) i;
            }
            sb.append(charAt);
            i2++;
        }
        return sb.toString();
    }

    /* renamed from: h */
    private static int[] m14207h(C2939a c2939a, int[] iArr) {
        int mo10177k = c2939a.mo10177k();
        int mo10175i = c2939a.mo10175i(0);
        int length = iArr.length;
        int i = mo10175i;
        boolean z = false;
        int i2 = 0;
        while (mo10175i < mo10177k) {
            if (c2939a.mo10172g(mo10175i) != z) {
                iArr[i2] = iArr[i2] + 1;
            } else {
                if (i2 != length - 1) {
                    i2++;
                } else if (m14209j(iArr) == 148 && c2939a.mo10179n(Math.max(0, i - ((mo10175i - i) / 2)), i, false)) {
                    return new int[]{i, mo10175i};
                } else {
                    i += iArr[0] + iArr[1];
                    int i3 = i2 - 1;
                    System.arraycopy(iArr, 2, iArr, 0, i3);
                    iArr[i3] = 0;
                    iArr[i2] = 0;
                    i2--;
                }
                iArr[i2] = 1;
                z = !z;
            }
            mo10175i++;
        }
        throw C2922j.m13963a();
    }

    /* renamed from: i */
    private static char m14208i(int i) {
        int i2 = 0;
        while (true) {
            int[] iArr = f12609a;
            if (i2 >= iArr.length) {
                if (i != 148) {
                    throw C2922j.m13963a();
                }
                return '*';
            } else if (iArr[i2] == i) {
                return "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".charAt(i2);
            } else {
                i2++;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x002f, code lost:
        if (r1 >= r0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0031, code lost:
        if (r4 <= 0) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0033, code lost:
        r2 = r10[r1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0035, code lost:
        if (r2 <= r3) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0037, code lost:
        r4 = r4 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x003b, code lost:
        if ((r2 << 1) < r6) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x003d, code lost:
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x003e, code lost:
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0041, code lost:
        return r5;
     */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static int m14209j(int[] iArr) {
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            for (int i4 : iArr) {
                if (i4 < i3 && i4 > i2) {
                    i3 = i4;
                }
            }
            int i5 = 0;
            int i6 = 0;
            int i7 = 0;
            for (int i8 = 0; i8 < length; i8++) {
                int i9 = iArr[i8];
                if (i9 > i3) {
                    i6 |= 1 << ((length - 1) - i8);
                    i5++;
                    i7 += i9;
                }
            }
            if (i5 == 3) {
                break;
            } else if (i5 <= 3) {
                return -1;
            } else {
                i2 = i3;
            }
        }
    }

    @Override // p063c.p118i.p195d.p207x.AbstractC2987k
    /* renamed from: b */
    public C2927o mo10279b(int i, C2939a c2939a, Map<EnumC2917e, ?> map) {
        int[] m14207h;
        int[] iArr = this.f12613e;
        Arrays.fill(iArr, 0);
        StringBuilder sb = this.f12612d;
        sb.setLength(0);
        int mo10175i = c2939a.mo10175i(m14207h(c2939a, iArr)[1]);
        int mo10177k = c2939a.mo10177k();
        while (true) {
            AbstractC2987k.m14238e(c2939a, mo10175i, iArr);
            int m14209j = m14209j(iArr);
            if (m14209j >= 0) {
                char m14208i = m14208i(m14209j);
                sb.append(m14208i);
                int i2 = mo10175i;
                for (int i3 : iArr) {
                    i2 += i3;
                }
                int mo10175i2 = c2939a.mo10175i(i2);
                if (m14208i == '*') {
                    sb.setLength(sb.length() - 1);
                    int i4 = 0;
                    for (int i5 : iArr) {
                        i4 += i5;
                    }
                    int i6 = (mo10175i2 - mo10175i) - i4;
                    if (mo10175i2 != mo10177k && (i6 << 1) < i4) {
                        throw C2922j.m13963a();
                    }
                    if (this.f12610b) {
                        int length = sb.length() - 1;
                        int i7 = 0;
                        for (int i8 = 0; i8 < length; i8++) {
                            i7 += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(this.f12612d.charAt(i8));
                        }
                        if (sb.charAt(length) != "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".charAt(i7 % 43)) {
                            throw C2916d.m13950a();
                        }
                        sb.setLength(length);
                    }
                    if (sb.length() == 0) {
                        throw C2922j.m13963a();
                    }
                    float f = i;
                    return new C2927o(this.f12611c ? m14206g(sb) : sb.toString(), null, new C2929q[]{new C2929q((m14207h[1] + m14207h[0]) / 2.0f, f), new C2929q(mo10175i + (i4 / 2.0f), f)}, EnumC2913a.CODE_39);
                }
                mo10175i = mo10175i2;
            } else {
                throw C2922j.m13963a();
            }
        }
    }
}
