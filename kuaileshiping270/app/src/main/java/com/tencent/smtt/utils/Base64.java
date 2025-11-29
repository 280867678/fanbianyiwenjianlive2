package com.tencent.smtt.utils;

import com.google.android.exoplayer2.C1080C;
import com.google.android.exoplayer2.text.cea.Cea608Decoder;
import com.google.android.exoplayer2.text.pgs.PgsDecoder;
import java.io.UnsupportedEncodingException;

/* loaded from: classes4.dex */
public class Base64 {

    /* renamed from: a */
    public static final /* synthetic */ boolean f1929a = !Base64.class.desiredAssertionStatus();

    /* renamed from: com.tencent.smtt.utils.Base64$a */
    /* loaded from: classes4.dex */
    public static abstract class AbstractC2663a {

        /* renamed from: a */
        public byte[] f1930a;

        /* renamed from: b */
        public int f1931b;
    }

    /* renamed from: com.tencent.smtt.utils.Base64$b */
    /* loaded from: classes4.dex */
    public static class C2664b extends AbstractC2663a {

        /* renamed from: c */
        public static final int[] f1932c = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

        /* renamed from: d */
        public static final int[] f1933d = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

        /* renamed from: e */
        public int f1934e;

        /* renamed from: f */
        public int f1935f;

        /* renamed from: g */
        public final int[] f1936g;

        public C2664b(int i, byte[] bArr) {
            this.f1930a = bArr;
            this.f1936g = (i & 8) == 0 ? f1932c : f1933d;
            this.f1934e = 0;
            this.f1935f = 0;
        }

        /* JADX WARN: Code restructure failed: missing block: B:63:0x00fe, code lost:
            if (r5 != 4) goto L66;
         */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean m274a(byte[] r17, int r18, int r19, boolean r20) {
            /*
                Method dump skipped, instructions count: 283
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.Base64.C2664b.m274a(byte[], int, int, boolean):boolean");
        }
    }

    /* renamed from: com.tencent.smtt.utils.Base64$c */
    /* loaded from: classes4.dex */
    public static class C2665c extends AbstractC2663a {

        /* renamed from: g */
        public static final /* synthetic */ boolean f1937g = !Base64.class.desiredAssertionStatus();

        /* renamed from: h */
        public static final byte[] f1938h = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, PgsDecoder.INFLATE_HEADER, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, Cea608Decoder.CTRL_RESUME_TEXT_DISPLAY, Cea608Decoder.CTRL_END_OF_CAPTION};

        /* renamed from: i */
        public static final byte[] f1939i = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, PgsDecoder.INFLATE_HEADER, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, Cea608Decoder.CTRL_CARRIAGE_RETURN, 95};

        /* renamed from: c */
        public int f1940c;

        /* renamed from: d */
        public final boolean f1941d;

        /* renamed from: e */
        public final boolean f1942e;

        /* renamed from: f */
        public final boolean f1943f;

        /* renamed from: j */
        public final byte[] f1944j;

        /* renamed from: k */
        public int f1945k;

        /* renamed from: l */
        public final byte[] f1946l;

        public C2665c(int i, byte[] bArr) {
            this.f1930a = bArr;
            boolean z = true;
            this.f1941d = (i & 1) == 0;
            this.f1942e = (i & 2) == 0;
            this.f1943f = (i & 4) == 0 ? false : z;
            this.f1946l = (i & 8) == 0 ? f1938h : f1939i;
            this.f1944j = new byte[2];
            this.f1940c = 0;
            this.f1945k = this.f1942e ? 19 : -1;
        }

        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:56)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:30)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:18)
            */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0094  */
        /* JADX WARN: Removed duplicated region for block: B:97:0x00e6 A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00dd -> B:21:0x008a). Please submit an issue!!! */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean m273a(byte[] r18, int r19, int r20, boolean r21) {
            /*
                Method dump skipped, instructions count: 518
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.Base64.C2665c.m273a(byte[], int, int, boolean):boolean");
        }
    }

    /* renamed from: a */
    public static byte[] m279a(String str, int i) {
        return m278a(str.getBytes(), i);
    }

    /* renamed from: a */
    public static byte[] m278a(byte[] bArr, int i) {
        return m277a(bArr, 0, bArr.length, i);
    }

    /* renamed from: a */
    public static byte[] m277a(byte[] bArr, int i, int i2, int i3) {
        C2664b bVar = new C2664b(i3, new byte[(i2 * 3) / 4]);
        if (bVar.m274a(bArr, i, i2, true)) {
            int i4 = bVar.f1931b;
            byte[] bArr2 = bVar.f1930a;
            if (i4 == bArr2.length) {
                return bArr2;
            }
            byte[] bArr3 = new byte[i4];
            System.arraycopy(bArr2, 0, bArr3, 0, i4);
            return bArr3;
        }
        throw new IllegalArgumentException("bad base-64");
    }

    /* renamed from: b */
    public static byte[] m276b(byte[] bArr, int i) {
        return m275b(bArr, 0, bArr.length, i);
    }

    /* renamed from: b */
    public static byte[] m275b(byte[] bArr, int i, int i2, int i3) {
        C2665c cVar = new C2665c(i3, null);
        int i4 = (i2 / 3) * 4;
        int i5 = 2;
        if (!cVar.f1941d) {
            int i6 = i2 % 3;
            if (i6 == 1) {
                i4 += 2;
            } else if (i6 == 2) {
                i4 += 3;
            }
        } else if (i2 % 3 > 0) {
            i4 += 4;
        }
        if (cVar.f1942e && i2 > 0) {
            int i7 = ((i2 - 1) / 57) + 1;
            if (!cVar.f1943f) {
                i5 = 1;
            }
            i4 += i7 * i5;
        }
        cVar.f1930a = new byte[i4];
        cVar.m273a(bArr, i, i2, true);
        if (f1929a || cVar.f1931b == i4) {
            return cVar.f1930a;
        }
        throw new AssertionError();
    }

    public static String encodeToString(byte[] bArr, int i) {
        try {
            return new String(m276b(bArr, i), C1080C.ASCII_NAME);
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }
}
