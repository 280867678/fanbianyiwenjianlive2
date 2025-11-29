package com.google.android.exoplayer2.metadata.id3;

import android.util.Log;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.q;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* compiled from: Id3Decoder.java */
/* loaded from: classes.dex */
public final class a implements com.google.android.exoplayer2.metadata.a {

    /* renamed from: c  reason: collision with root package name */
    private static final String f4965c = "Id3Decoder";
    public static final int e = 10;
    private static final int f = 128;
    private static final int g = 64;
    private static final int h = 32;
    private static final int i = 8;
    private static final int j = 4;
    private static final int k = 64;
    private static final int l = 2;
    private static final int m = 1;
    private static final int n = 0;
    private static final int o = 1;
    private static final int p = 2;
    private static final int q = 3;

    /* renamed from: a  reason: collision with root package name */
    private final b f4967a;

    /* renamed from: b  reason: collision with root package name */
    public static final b f4964b = new C0191a();

    /* renamed from: d  reason: collision with root package name */
    public static final int f4966d = b0.d("ID3");

    /* compiled from: Id3Decoder.java */
    /* renamed from: com.google.android.exoplayer2.metadata.id3.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static class C0191a implements b {
        C0191a() {
        }

        @Override // com.google.android.exoplayer2.metadata.id3.a.b
        public boolean a(int i, int i2, int i3, int i4, int i5) {
            return false;
        }
    }

    /* compiled from: Id3Decoder.java */
    /* loaded from: classes.dex */
    public interface b {
        boolean a(int i, int i2, int i3, int i4, int i5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Id3Decoder.java */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        private final int f4968a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f4969b;

        /* renamed from: c  reason: collision with root package name */
        private final int f4970c;

        public c(int i, boolean z, int i2) {
            this.f4968a = i;
            this.f4969b = z;
            this.f4970c = i2;
        }
    }

    public a() {
        this(null);
    }

    private static int a(int i2) {
        return (i2 == 0 || i2 == 3) ? 1 : 2;
    }

    private static TextInformationFrame b(q qVar, int i2, String str) throws UnsupportedEncodingException {
        if (i2 < 1) {
            return null;
        }
        int x = qVar.x();
        String b2 = b(x);
        int i3 = i2 - 1;
        byte[] bArr = new byte[i3];
        qVar.a(bArr, 0, i3);
        return new TextInformationFrame(str, null, new String(bArr, 0, b(bArr, 0, x), b2));
    }

    private static String b(int i2) {
        return i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? "ISO-8859-1" : "UTF-8" : "UTF-16BE" : C.k : "ISO-8859-1";
    }

    private static UrlLinkFrame c(q qVar, int i2, String str) throws UnsupportedEncodingException {
        byte[] bArr = new byte[i2];
        qVar.a(bArr, 0, i2);
        return new UrlLinkFrame(str, null, new String(bArr, 0, b(bArr, 0), "ISO-8859-1"));
    }

    private static TextInformationFrame d(q qVar, int i2) throws UnsupportedEncodingException {
        if (i2 < 1) {
            return null;
        }
        int x = qVar.x();
        String b2 = b(x);
        int i3 = i2 - 1;
        byte[] bArr = new byte[i3];
        qVar.a(bArr, 0, i3);
        int b3 = b(bArr, 0, x);
        String str = new String(bArr, 0, b3, b2);
        int a2 = b3 + a(x);
        return new TextInformationFrame("TXXX", str, a(bArr, a2, b(bArr, a2, x), b2));
    }

    private static UrlLinkFrame e(q qVar, int i2) throws UnsupportedEncodingException {
        if (i2 < 1) {
            return null;
        }
        int x = qVar.x();
        String b2 = b(x);
        int i3 = i2 - 1;
        byte[] bArr = new byte[i3];
        qVar.a(bArr, 0, i3);
        int b3 = b(bArr, 0, x);
        String str = new String(bArr, 0, b3, b2);
        int a2 = b3 + a(x);
        return new UrlLinkFrame("WXXX", str, a(bArr, a2, b(bArr, a2), "ISO-8859-1"));
    }

    private static int f(q qVar, int i2) {
        byte[] bArr = qVar.f5683a;
        int c2 = qVar.c();
        while (true) {
            int i3 = c2 + 1;
            if (i3 >= i2) {
                return i2;
            }
            if ((bArr[c2] & 255) == 255 && bArr[i3] == 0) {
                System.arraycopy(bArr, c2 + 2, bArr, i3, (i2 - c2) - 2);
                i2--;
            }
            c2 = i3;
        }
    }

    @Override // com.google.android.exoplayer2.metadata.a
    public Metadata a(com.google.android.exoplayer2.metadata.c cVar) {
        ByteBuffer byteBuffer = cVar.q0;
        return a(byteBuffer.array(), byteBuffer.limit());
    }

    public a(b bVar) {
        this.f4967a = bVar;
    }

    public Metadata a(byte[] bArr, int i2) {
        ArrayList arrayList = new ArrayList();
        q qVar = new q(bArr, i2);
        c a2 = a(qVar);
        if (a2 == null) {
            return null;
        }
        int c2 = qVar.c();
        int i3 = a2.f4968a == 2 ? 6 : 10;
        int i4 = a2.f4970c;
        if (a2.f4969b) {
            i4 = f(qVar, a2.f4970c);
        }
        qVar.d(c2 + i4);
        boolean z = false;
        if (!a(qVar, a2.f4968a, i3, false)) {
            if (a2.f4968a != 4 || !a(qVar, 4, i3, true)) {
                Log.w(f4965c, "Failed to validate ID3 tag with majorVersion=" + a2.f4968a);
                return null;
            }
            z = true;
        }
        while (qVar.a() >= i3) {
            Id3Frame a3 = a(a2.f4968a, qVar, z, i3, this.f4967a);
            if (a3 != null) {
                arrayList.add(a3);
            }
        }
        return new Metadata(arrayList);
    }

    private static PrivFrame c(q qVar, int i2) throws UnsupportedEncodingException {
        byte[] bArr = new byte[i2];
        qVar.a(bArr, 0, i2);
        int b2 = b(bArr, 0);
        return new PrivFrame(new String(bArr, 0, b2, "ISO-8859-1"), a(bArr, b2 + 1, bArr.length));
    }

    private static GeobFrame b(q qVar, int i2) throws UnsupportedEncodingException {
        int x = qVar.x();
        String b2 = b(x);
        int i3 = i2 - 1;
        byte[] bArr = new byte[i3];
        qVar.a(bArr, 0, i3);
        int b3 = b(bArr, 0);
        String str = new String(bArr, 0, b3, "ISO-8859-1");
        int i4 = b3 + 1;
        int b4 = b(bArr, i4, x);
        String a2 = a(bArr, i4, b4, b2);
        int a3 = b4 + a(x);
        int b5 = b(bArr, a3, x);
        return new GeobFrame(str, a2, a(bArr, a3, b5, b2), a(bArr, b5 + a(x), bArr.length));
    }

    private static c a(q qVar) {
        if (qVar.a() < 10) {
            Log.w(f4965c, "Data too short to be an ID3 tag");
            return null;
        }
        int A = qVar.A();
        if (A != f4966d) {
            Log.w(f4965c, "Unexpected first three bytes of ID3 tag header: " + A);
            return null;
        }
        int x = qVar.x();
        boolean z = true;
        qVar.f(1);
        int x2 = qVar.x();
        int w = qVar.w();
        if (x == 2) {
            if ((x2 & 64) != 0) {
                Log.w(f4965c, "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                return null;
            }
        } else if (x == 3) {
            if ((x2 & 64) != 0) {
                int i2 = qVar.i();
                qVar.f(i2);
                w -= i2 + 4;
            }
        } else if (x == 4) {
            if ((x2 & 64) != 0) {
                int w2 = qVar.w();
                qVar.f(w2 - 4);
                w -= w2;
            }
            if ((x2 & 16) != 0) {
                w -= 10;
            }
        } else {
            Log.w(f4965c, "Skipped ID3 tag with unsupported majorVersion=" + x);
            return null;
        }
        if (x >= 4 || (x2 & 128) == 0) {
            z = false;
        }
        return new c(x, z, w);
    }

    private static ChapterTocFrame b(q qVar, int i2, int i3, boolean z, int i4, b bVar) throws UnsupportedEncodingException {
        int c2 = qVar.c();
        int b2 = b(qVar.f5683a, c2);
        String str = new String(qVar.f5683a, c2, b2 - c2, "ISO-8859-1");
        qVar.e(b2 + 1);
        int x = qVar.x();
        boolean z2 = (x & 2) != 0;
        boolean z3 = (x & 1) != 0;
        int x2 = qVar.x();
        String[] strArr = new String[x2];
        for (int i5 = 0; i5 < x2; i5++) {
            int c3 = qVar.c();
            int b3 = b(qVar.f5683a, c3);
            strArr[i5] = new String(qVar.f5683a, c3, b3 - c3, "ISO-8859-1");
            qVar.e(b3 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i6 = c2 + i2;
        while (qVar.c() < i6) {
            Id3Frame a2 = a(i3, qVar, z, i4, bVar);
            if (a2 != null) {
                arrayList.add(a2);
            }
        }
        Id3Frame[] id3FrameArr = new Id3Frame[arrayList.size()];
        arrayList.toArray(id3FrameArr);
        return new ChapterTocFrame(str, z2, z3, strArr, id3FrameArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0076, code lost:
        if ((r10 & 1) != 0) goto L_0x0078;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0078, code lost:
        r7 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0085, code lost:
        if ((r10 & 128) != 0) goto L_0x0078;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean a(com.google.android.exoplayer2.util.q r18, int r19, int r20, boolean r21) {
        /*
            r1 = r18
            r0 = r19
            int r2 = r18.c()
        L_0x0008:
            int r3 = r18.a()     // Catch: all -> 0x00b2
            r4 = 1
            r5 = r20
            if (r3 < r5) goto L_0x00ae
            r3 = 3
            r6 = 0
            if (r0 < r3) goto L_0x0022
            int r7 = r18.i()     // Catch: all -> 0x00b2
            long r8 = r18.z()     // Catch: all -> 0x00b2
            int r10 = r18.D()     // Catch: all -> 0x00b2
            goto L_0x002c
        L_0x0022:
            int r7 = r18.A()     // Catch: all -> 0x00b2
            int r8 = r18.A()     // Catch: all -> 0x00b2
            long r8 = (long) r8
            r10 = 0
        L_0x002c:
            r11 = 0
            if (r7 != 0) goto L_0x003a
            int r7 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r7 != 0) goto L_0x003a
            if (r10 != 0) goto L_0x003a
            r1.e(r2)
            return r4
        L_0x003a:
            r7 = 4
            if (r0 != r7) goto L_0x006b
            if (r21 != 0) goto L_0x006b
            r13 = 8421504(0x808080, double:4.160776E-317)
            long r13 = r13 & r8
            int r15 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r15 == 0) goto L_0x004b
            r1.e(r2)
            return r6
        L_0x004b:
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
        L_0x006b:
            if (r0 != r7) goto L_0x007a
            r3 = r10 & 64
            if (r3 == 0) goto L_0x0073
            r3 = 1
            goto L_0x0074
        L_0x0073:
            r3 = 0
        L_0x0074:
            r7 = r10 & 1
            if (r7 == 0) goto L_0x0089
        L_0x0078:
            r7 = 1
            goto L_0x008a
        L_0x007a:
            if (r0 != r3) goto L_0x0088
            r3 = r10 & 32
            if (r3 == 0) goto L_0x0082
            r3 = 1
            goto L_0x0083
        L_0x0082:
            r3 = 0
        L_0x0083:
            r7 = r10 & 128(0x80, float:1.794E-43)
            if (r7 == 0) goto L_0x0089
            goto L_0x0078
        L_0x0088:
            r3 = 0
        L_0x0089:
            r7 = 0
        L_0x008a:
            if (r3 == 0) goto L_0x008d
            goto L_0x008e
        L_0x008d:
            r4 = 0
        L_0x008e:
            if (r7 == 0) goto L_0x0092
            int r4 = r4 + 4
        L_0x0092:
            long r3 = (long) r4
            int r7 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r7 >= 0) goto L_0x009b
            r1.e(r2)
            return r6
        L_0x009b:
            int r3 = r18.a()     // Catch: all -> 0x00b2
            long r3 = (long) r3
            int r7 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r7 >= 0) goto L_0x00a8
            r1.e(r2)
            return r6
        L_0x00a8:
            int r3 = (int) r8
            r1.f(r3)     // Catch: all -> 0x00b2
            goto L_0x0008
        L_0x00ae:
            r1.e(r2)
            return r4
        L_0x00b2:
            r0 = move-exception
            r1.e(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.metadata.id3.a.a(com.google.android.exoplayer2.util.q, int, int, boolean):boolean");
    }

    private static int b(byte[] bArr, int i2, int i3) {
        int b2 = b(bArr, i2);
        if (i3 == 0 || i3 == 3) {
            return b2;
        }
        while (b2 < bArr.length - 1) {
            if (b2 % 2 == 0 && bArr[b2 + 1] == 0) {
                return b2;
            }
            b2 = b(bArr, b2 + 1);
        }
        return bArr.length;
    }

    private static int b(byte[] bArr, int i2) {
        while (i2 < bArr.length) {
            if (bArr[i2] == 0) {
                return i2;
            }
            i2++;
        }
        return bArr.length;
    }

    /* JADX WARN: Code restructure failed: missing block: B:132:0x0193, code lost:
        if (r13 == 67) goto L_0x0195;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.google.android.exoplayer2.metadata.id3.Id3Frame a(int r19, com.google.android.exoplayer2.util.q r20, boolean r21, int r22, com.google.android.exoplayer2.metadata.id3.a.b r23) {
        /*
            Method dump skipped, instructions count: 549
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.metadata.id3.a.a(int, com.google.android.exoplayer2.util.q, boolean, int, com.google.android.exoplayer2.metadata.id3.a$b):com.google.android.exoplayer2.metadata.id3.Id3Frame");
    }

    private static ApicFrame a(q qVar, int i2, int i3) throws UnsupportedEncodingException {
        int i4;
        String str;
        int x = qVar.x();
        String b2 = b(x);
        int i5 = i2 - 1;
        byte[] bArr = new byte[i5];
        qVar.a(bArr, 0, i5);
        if (i3 == 2) {
            str = "image/" + b0.k(new String(bArr, 0, 3, "ISO-8859-1"));
            if ("image/jpg".equals(str)) {
                str = "image/jpeg";
            }
            i4 = 2;
        } else {
            i4 = b(bArr, 0);
            String k2 = b0.k(new String(bArr, 0, i4, "ISO-8859-1"));
            if (k2.indexOf(47) == -1) {
                str = "image/" + k2;
            } else {
                str = k2;
            }
        }
        int i6 = i4 + 2;
        int b3 = b(bArr, i6, x);
        return new ApicFrame(str, new String(bArr, i6, b3 - i6, b2), bArr[i4 + 1] & 255, a(bArr, b3 + a(x), bArr.length));
    }

    private static CommentFrame a(q qVar, int i2) throws UnsupportedEncodingException {
        if (i2 < 4) {
            return null;
        }
        int x = qVar.x();
        String b2 = b(x);
        byte[] bArr = new byte[3];
        qVar.a(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i3 = i2 - 4;
        byte[] bArr2 = new byte[i3];
        qVar.a(bArr2, 0, i3);
        int b3 = b(bArr2, 0, x);
        String str2 = new String(bArr2, 0, b3, b2);
        int a2 = b3 + a(x);
        return new CommentFrame(str, str2, a(bArr2, a2, b(bArr2, a2, x), b2));
    }

    private static ChapterFrame a(q qVar, int i2, int i3, boolean z, int i4, b bVar) throws UnsupportedEncodingException {
        int c2 = qVar.c();
        int b2 = b(qVar.f5683a, c2);
        String str = new String(qVar.f5683a, c2, b2 - c2, "ISO-8859-1");
        qVar.e(b2 + 1);
        int i5 = qVar.i();
        int i6 = qVar.i();
        long z2 = qVar.z();
        long j2 = z2 == 4294967295L ? -1L : z2;
        long z3 = qVar.z();
        long j3 = z3 == 4294967295L ? -1L : z3;
        ArrayList arrayList = new ArrayList();
        int i7 = c2 + i2;
        while (qVar.c() < i7) {
            Id3Frame a2 = a(i3, qVar, z, i4, bVar);
            if (a2 != null) {
                arrayList.add(a2);
            }
        }
        Id3Frame[] id3FrameArr = new Id3Frame[arrayList.size()];
        arrayList.toArray(id3FrameArr);
        return new ChapterFrame(str, i5, i6, j2, j3, id3FrameArr);
    }

    private static BinaryFrame a(q qVar, int i2, String str) {
        byte[] bArr = new byte[i2];
        qVar.a(bArr, 0, i2);
        return new BinaryFrame(str, bArr);
    }

    private static String a(int i2, int i3, int i4, int i5, int i6) {
        return i2 == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6));
    }

    private static byte[] a(byte[] bArr, int i2, int i3) {
        return i3 <= i2 ? new byte[0] : Arrays.copyOfRange(bArr, i2, i3);
    }

    private static String a(byte[] bArr, int i2, int i3, String str) throws UnsupportedEncodingException {
        return (i3 <= i2 || i3 > bArr.length) ? "" : new String(bArr, i2, i3 - i2, str);
    }
}
