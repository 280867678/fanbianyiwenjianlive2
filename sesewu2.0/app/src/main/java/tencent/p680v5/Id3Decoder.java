package tencent.p680v5;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import tencent.p525q5.Metadata;
import tencent.p525q5.MetadataInputBuffer;
import tencent.p525q5.SimpleMetadataDecoder;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p774y6.C6958m0;
import tencent.p774y6.ParsableBitArray;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.v5.h */
/* loaded from: classes.dex */
public final class Id3Decoder extends SimpleMetadataDecoder {

    /* renamed from: b */
    public static final /* synthetic */ int f22314b = 0;

    /* renamed from: a */
    public final AbstractC5799a f22315a;

    /* compiled from: Id3Decoder.java */
    /* renamed from: tencent.v5.h$a */
    /* loaded from: classes.dex */
    public interface AbstractC5799a {
        /* renamed from: a */
        boolean mo2533a(int i, int i2, int i3, int i4, int i5);
    }

    /* compiled from: Id3Decoder.java */
    /* renamed from: tencent.v5.h$b */
    /* loaded from: classes.dex */
    public static final class C5800b {

        /* renamed from: a */
        public final int f22316a;

        /* renamed from: b */
        public final boolean f22317b;

        /* renamed from: c */
        public final int f22318c;

        public C5800b(int i, boolean z, int i2) {
            this.f22316a = i;
            this.f22317b = z;
            this.f22318c = i2;
        }
    }

    public Id3Decoder() {
        this.f22315a = null;
    }

    /* renamed from: c */
    public static byte[] m2556c(byte[] bArr, int i, int i2) {
        if (i2 <= i) {
            return C6958m0.f26350f;
        }
        return Arrays.copyOfRange(bArr, i, i2);
    }

    /* renamed from: e */
    public static ApicFrame m2554e(ParsableByteArray b0Var, int i, int i2) {
        int i3;
        String str;
        int t = b0Var.m711t();
        String t2 = m2539t(t);
        int i4 = i - 1;
        byte[] bArr = new byte[i4];
        System.arraycopy(b0Var.f26283a, b0Var.f26284b, bArr, 0, i4);
        b0Var.f26284b += i4;
        if (i2 == 2) {
            String valueOf = String.valueOf(AnimatorSetCompat.m2309w0(new String(bArr, 0, 3, "ISO-8859-1")));
            str = valueOf.length() != 0 ? "image/".concat(valueOf) : new String("image/");
            if ("image/jpg".equals(str)) {
                str = "image/jpeg";
            }
            i3 = 2;
        } else {
            i3 = m2536w(bArr, 0);
            String w0 = AnimatorSetCompat.m2309w0(new String(bArr, 0, i3, "ISO-8859-1"));
            if (w0.indexOf(47) == -1) {
                str = w0.length() != 0 ? "image/".concat(w0) : new String("image/");
            } else {
                str = w0;
            }
        }
        int i5 = i3 + 2;
        int v = m2537v(bArr, i5, t);
        return new ApicFrame(str, new String(bArr, i5, v - i5, t2), bArr[i3 + 1] & 255, m2556c(bArr, m2540s(t) + v, i4));
    }

    /* renamed from: f */
    public static BinaryFrame m2553f(ParsableByteArray b0Var, int i, String str) {
        byte[] bArr = new byte[i];
        System.arraycopy(b0Var.f26283a, b0Var.f26284b, bArr, 0, i);
        b0Var.f26284b += i;
        return new BinaryFrame(str, bArr);
    }

    /* renamed from: g */
    public static ChapterFrame m2552g(ParsableByteArray b0Var, int i, int i2, boolean z, int i3, AbstractC5799a aVar) {
        int i4 = b0Var.f26284b;
        int w = m2536w(b0Var.f26283a, i4);
        String str = new String(b0Var.f26283a, i4, w - i4, "ISO-8859-1");
        b0Var.m732E(w + 1);
        int f = b0Var.m725f();
        int f2 = b0Var.m725f();
        long u = b0Var.m710u();
        long j = u == 4294967295L ? -1L : u;
        long u2 = b0Var.m710u();
        long j2 = u2 == 4294967295L ? -1L : u2;
        ArrayList arrayList = new ArrayList();
        int i5 = i4 + i;
        while (b0Var.f26284b < i5) {
            Id3Frame j3 = m2549j(i2, b0Var, z, i3, aVar);
            if (j3 != null) {
                arrayList.add(j3);
            }
        }
        return new ChapterFrame(str, f, f2, j, j2, (Id3Frame[]) arrayList.toArray(new Id3Frame[0]));
    }

    /* renamed from: h */
    public static ChapterTocFrame m2551h(ParsableByteArray b0Var, int i, int i2, boolean z, int i3, AbstractC5799a aVar) {
        int i4 = b0Var.f26284b;
        int w = m2536w(b0Var.f26283a, i4);
        String str = new String(b0Var.f26283a, i4, w - i4, "ISO-8859-1");
        b0Var.m732E(w + 1);
        int t = b0Var.m711t();
        boolean z2 = (t & 2) != 0;
        boolean z3 = (t & 1) != 0;
        int t2 = b0Var.m711t();
        String[] strArr = new String[t2];
        for (int i5 = 0; i5 < t2; i5++) {
            int i6 = b0Var.f26284b;
            int w2 = m2536w(b0Var.f26283a, i6);
            strArr[i5] = new String(b0Var.f26283a, i6, w2 - i6, "ISO-8859-1");
            b0Var.m732E(w2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i7 = i4 + i;
        while (b0Var.f26284b < i7) {
            Id3Frame j = m2549j(i2, b0Var, z, i3, aVar);
            if (j != null) {
                arrayList.add(j);
            }
        }
        return new ChapterTocFrame(str, z2, z3, strArr, (Id3Frame[]) arrayList.toArray(new Id3Frame[0]));
    }

    /* renamed from: i */
    public static CommentFrame m2550i(ParsableByteArray b0Var, int i) {
        if (i < 4) {
            return null;
        }
        int t = b0Var.m711t();
        String t2 = m2539t(t);
        byte[] bArr = new byte[3];
        System.arraycopy(b0Var.f26283a, b0Var.f26284b, bArr, 0, 3);
        b0Var.f26284b += 3;
        String str = new String(bArr, 0, 3);
        int i2 = i - 4;
        byte[] bArr2 = new byte[i2];
        System.arraycopy(b0Var.f26283a, b0Var.f26284b, bArr2, 0, i2);
        b0Var.f26284b += i2;
        int v = m2537v(bArr2, 0, t);
        String str2 = new String(bArr2, 0, v, t2);
        int s = m2540s(t) + v;
        return new CommentFrame(str, str2, m2545n(bArr2, s, m2537v(bArr2, s, t), t2));
    }

    /* JADX WARN: Code restructure failed: missing block: B:130:0x0188, code lost:
        if (r13 == 67) goto L131;
     */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static tencent.p680v5.Id3Frame m2549j(int r19, tencent.p774y6.ParsableByteArray r20, boolean r21, int r22, tencent.p680v5.Id3Decoder.AbstractC5799a r23) {
        /*
            Method dump skipped, instructions count: 560
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p680v5.Id3Decoder.m2549j(int, tencent.y6.b0, boolean, int, tencent.v5.h$a):tencent.v5.i");
    }

    /* renamed from: k */
    public static GeobFrame m2548k(ParsableByteArray b0Var, int i) {
        int t = b0Var.m711t();
        String t2 = m2539t(t);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        System.arraycopy(b0Var.f26283a, b0Var.f26284b, bArr, 0, i2);
        b0Var.f26284b += i2;
        int w = m2536w(bArr, 0);
        String str = new String(bArr, 0, w, "ISO-8859-1");
        int i3 = w + 1;
        int v = m2537v(bArr, i3, t);
        String n = m2545n(bArr, i3, v, t2);
        int s = m2540s(t) + v;
        int v2 = m2537v(bArr, s, t);
        return new GeobFrame(str, n, m2545n(bArr, s, v2, t2), m2556c(bArr, m2540s(t) + v2, i2));
    }

    /* renamed from: l */
    public static MlltFrame m2547l(ParsableByteArray b0Var, int i) {
        int y = b0Var.m706y();
        int v = b0Var.m709v();
        int v2 = b0Var.m709v();
        int t = b0Var.m711t();
        int t2 = b0Var.m711t();
        ParsableBitArray a0Var = new ParsableBitArray();
        a0Var.m741k(b0Var.f26283a, b0Var.f26285c);
        a0Var.m740l(b0Var.f26284b * 8);
        int i2 = ((i - 10) * 8) / (t + t2);
        int[] iArr = new int[i2];
        int[] iArr2 = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int g = a0Var.m745g(t);
            int g2 = a0Var.m745g(t2);
            iArr[i3] = g;
            iArr2[i3] = g2;
        }
        return new MlltFrame(y, v, v2, iArr, iArr2);
    }

    /* renamed from: m */
    public static PrivFrame m2546m(ParsableByteArray b0Var, int i) {
        byte[] bArr = new byte[i];
        System.arraycopy(b0Var.f26283a, b0Var.f26284b, bArr, 0, i);
        b0Var.f26284b += i;
        int w = m2536w(bArr, 0);
        return new PrivFrame(new String(bArr, 0, w, "ISO-8859-1"), m2556c(bArr, w + 1, i));
    }

    /* renamed from: n */
    public static String m2545n(byte[] bArr, int i, int i2, String str) {
        return (i2 <= i || i2 > bArr.length) ? "" : new String(bArr, i, i2 - i, str);
    }

    /* renamed from: o */
    public static TextInformationFrame m2544o(ParsableByteArray b0Var, int i, String str) {
        if (i < 1) {
            return null;
        }
        int t = b0Var.m711t();
        String t2 = m2539t(t);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        System.arraycopy(b0Var.f26283a, b0Var.f26284b, bArr, 0, i2);
        b0Var.f26284b += i2;
        return new TextInformationFrame(str, null, new String(bArr, 0, m2537v(bArr, 0, t), t2));
    }

    /* renamed from: p */
    public static TextInformationFrame m2543p(ParsableByteArray b0Var, int i) {
        if (i < 1) {
            return null;
        }
        int t = b0Var.m711t();
        String t2 = m2539t(t);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        System.arraycopy(b0Var.f26283a, b0Var.f26284b, bArr, 0, i2);
        b0Var.f26284b += i2;
        int v = m2537v(bArr, 0, t);
        String str = new String(bArr, 0, v, t2);
        int s = m2540s(t) + v;
        return new TextInformationFrame("TXXX", str, m2545n(bArr, s, m2537v(bArr, s, t), t2));
    }

    /* renamed from: q */
    public static UrlLinkFrame m2542q(ParsableByteArray b0Var, int i, String str) {
        byte[] bArr = new byte[i];
        System.arraycopy(b0Var.f26283a, b0Var.f26284b, bArr, 0, i);
        b0Var.f26284b += i;
        return new UrlLinkFrame(str, null, new String(bArr, 0, m2536w(bArr, 0), "ISO-8859-1"));
    }

    /* renamed from: r */
    public static UrlLinkFrame m2541r(ParsableByteArray b0Var, int i) {
        if (i < 1) {
            return null;
        }
        int t = b0Var.m711t();
        String t2 = m2539t(t);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        System.arraycopy(b0Var.f26283a, b0Var.f26284b, bArr, 0, i2);
        b0Var.f26284b += i2;
        int v = m2537v(bArr, 0, t);
        String str = new String(bArr, 0, v, t2);
        int s = m2540s(t) + v;
        return new UrlLinkFrame("WXXX", str, m2545n(bArr, s, m2536w(bArr, s), "ISO-8859-1"));
    }

    /* renamed from: s */
    public static int m2540s(int i) {
        return (i == 0 || i == 3) ? 1 : 2;
    }

    /* renamed from: t */
    public static String m2539t(int i) {
        return i != 1 ? i != 2 ? i != 3 ? "ISO-8859-1" : "UTF-8" : "UTF-16BE" : "UTF-16";
    }

    /* renamed from: u */
    public static String m2538u(int i, int i2, int i3, int i4, int i5) {
        return i == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
    }

    /* renamed from: v */
    public static int m2537v(byte[] bArr, int i, int i2) {
        int w = m2536w(bArr, i);
        if (i2 == 0 || i2 == 3) {
            return w;
        }
        while (w < bArr.length - 1) {
            if (w % 2 == 0 && bArr[w + 1] == 0) {
                return w;
            }
            w = m2536w(bArr, w + 1);
        }
        return bArr.length;
    }

    /* renamed from: w */
    public static int m2536w(byte[] bArr, int i) {
        while (i < bArr.length) {
            if (bArr[i] == 0) {
                return i;
            }
            i++;
        }
        return bArr.length;
    }

    /* renamed from: x */
    public static int m2535x(ParsableByteArray b0Var, int i) {
        byte[] bArr = b0Var.f26283a;
        int i2 = b0Var.f26284b;
        int i3 = i2;
        while (true) {
            int i4 = i3 + 1;
            if (i4 >= i2 + i) {
                return i;
            }
            if ((bArr[i3] & 255) == 255 && bArr[i4] == 0) {
                System.arraycopy(bArr, i3 + 2, bArr, i4, (i - (i3 - i2)) - 2);
                i--;
            }
            i3 = i4;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0074, code lost:
        if ((r10 & 1) != 0) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0082, code lost:
        if ((r10 & androidx.recyclerview.widget.RecyclerView.AbstractC0155d0.FLAG_IGNORE) != 0) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0085, code lost:
        r4 = false;
     */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m2534y(tencent.p774y6.ParsableByteArray r18, int r19, int r20, boolean r21) {
        /*
            r1 = r18
            r0 = r19
            int r2 = r1.f26284b
        L6:
            int r3 = r18.m730a()     // Catch: java.lang.Throwable -> Lad
            r4 = 1
            r5 = r20
            if (r3 < r5) goto La9
            r3 = 3
            r6 = 0
            if (r0 < r3) goto L20
            int r7 = r18.m725f()     // Catch: java.lang.Throwable -> Lad
            long r8 = r18.m710u()     // Catch: java.lang.Throwable -> Lad
            int r10 = r18.m706y()     // Catch: java.lang.Throwable -> Lad
            goto L2a
        L20:
            int r7 = r18.m709v()     // Catch: java.lang.Throwable -> Lad
            int r8 = r18.m709v()     // Catch: java.lang.Throwable -> Lad
            long r8 = (long) r8
            r10 = r6
        L2a:
            r11 = 0
            if (r7 != 0) goto L38
            int r7 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r7 != 0) goto L38
            if (r10 != 0) goto L38
            r1.m732E(r2)
            return r4
        L38:
            r7 = 4
            if (r0 != r7) goto L69
            if (r21 != 0) goto L69
            r13 = 8421504(0x808080, double:4.160776E-317)
            long r13 = r13 & r8
            int r11 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r11 == 0) goto L49
            r1.m732E(r2)
            return r6
        L49:
            r11 = 255(0xff, double:1.26E-321)
            long r13 = r8 & r11
            r15 = 8
            long r15 = r8 >> r15
            long r15 = r15 & r11
            r17 = 7
            long r15 = r15 << r17
            long r13 = r13 | r15
            r15 = 16
            long r15 = r8 >> r15
            long r15 = r15 & r11
            r17 = 14
            long r15 = r15 << r17
            long r13 = r13 | r15
            r15 = 24
            long r8 = r8 >> r15
            long r8 = r8 & r11
            r11 = 21
            long r8 = r8 << r11
            long r8 = r8 | r13
        L69:
            if (r0 != r7) goto L77
            r3 = r10 & 64
            if (r3 == 0) goto L71
            r3 = r4
            goto L72
        L71:
            r3 = r6
        L72:
            r7 = r10 & 1
            if (r7 == 0) goto L85
            goto L89
        L77:
            if (r0 != r3) goto L87
            r3 = r10 & 32
            if (r3 == 0) goto L7f
            r3 = r4
            goto L80
        L7f:
            r3 = r6
        L80:
            r7 = r10 & 128(0x80, float:1.794E-43)
            if (r7 == 0) goto L85
            goto L89
        L85:
            r4 = r6
            goto L89
        L87:
            r3 = r6
            r4 = r3
        L89:
            if (r4 == 0) goto L8d
            int r3 = r3 + 4
        L8d:
            long r3 = (long) r3
            int r3 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r3 >= 0) goto L96
            r1.m732E(r2)
            return r6
        L96:
            int r3 = r18.m730a()     // Catch: java.lang.Throwable -> Lad
            long r3 = (long) r3
            int r3 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r3 >= 0) goto La3
            r1.m732E(r2)
            return r6
        La3:
            int r3 = (int) r8
            r1.m731F(r3)     // Catch: java.lang.Throwable -> Lad
            goto L6
        La9:
            r1.m732E(r2)
            return r4
        Lad:
            r0 = move-exception
            r1.m732E(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p680v5.Id3Decoder.m2534y(tencent.y6.b0, int, int, boolean):boolean");
    }

    @Override // tencent.p525q5.SimpleMetadataDecoder
    /* renamed from: b */
    public Metadata mo1349b(MetadataInputBuffer dVar, ByteBuffer byteBuffer) {
        return m2555d(byteBuffer.array(), byteBuffer.limit());
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00c1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c2  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public tencent.p525q5.Metadata m2555d(byte[] r13, int r14) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p680v5.Id3Decoder.m2555d(byte[], int):tencent.q5.a");
    }

    public Id3Decoder(AbstractC5799a aVar) {
        this.f22315a = aVar;
    }
}
