package com.google.android.exoplayer2.metadata.id3;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.MetadataInputBuffer;
import com.google.android.exoplayer2.metadata.SimpleMetadataDecoder;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Ascii;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import p013c.p017b.p018a.p019a.p035g.p036a.C0904a;

/* loaded from: classes.dex */
public final class Id3Decoder extends SimpleMetadataDecoder {

    /* renamed from: a */
    public static final FramePredicate f16267a = C0904a.f6792a;
    @Nullable

    /* renamed from: b */
    public final FramePredicate f16268b;

    /* loaded from: classes.dex */
    public interface FramePredicate {
        /* renamed from: a */
        boolean mo28461a(int i, int i2, int i3, int i4, int i5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class Id3Header {

        /* renamed from: a */
        public final int f16269a;

        /* renamed from: b */
        public final boolean f16270b;

        /* renamed from: c */
        public final int f16271c;

        public Id3Header(int i, boolean z, int i2) {
            this.f16269a = i;
            this.f16270b = z;
            this.f16271c = i2;
        }
    }

    public Id3Decoder() {
        this(null);
    }

    /* renamed from: a */
    public static int m28486a(int i) {
        return (i == 0 || i == 3) ? 1 : 2;
    }

    @Nullable
    /* renamed from: b */
    public static TextInformationFrame m28470b(ParsableByteArray parsableByteArray, int i, String str) throws UnsupportedEncodingException {
        if (i < 1) {
            return null;
        }
        int w = parsableByteArray.m25481w();
        String b = m28474b(w);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        parsableByteArray.m25509a(bArr, 0, i2);
        return new TextInformationFrame(str, null, new String(bArr, 0, m28468b(bArr, 0, w), b));
    }

    /* renamed from: b */
    public static String m28474b(int i) {
        return i != 1 ? i != 2 ? i != 3 ? "ISO-8859-1" : "UTF-8" : "UTF-16BE" : "UTF-16";
    }

    /* renamed from: b */
    public static /* synthetic */ boolean m28473b(int i, int i2, int i3, int i4, int i5) {
        return false;
    }

    /* renamed from: c */
    public static UrlLinkFrame m28466c(ParsableByteArray parsableByteArray, int i, String str) throws UnsupportedEncodingException {
        byte[] bArr = new byte[i];
        parsableByteArray.m25509a(bArr, 0, i);
        return new UrlLinkFrame(str, null, new String(bArr, 0, m28469b(bArr, 0), "ISO-8859-1"));
    }

    /* renamed from: d */
    public static PrivFrame m28465d(ParsableByteArray parsableByteArray, int i) throws UnsupportedEncodingException {
        byte[] bArr = new byte[i];
        parsableByteArray.m25509a(bArr, 0, i);
        int b = m28469b(bArr, 0);
        return new PrivFrame(new String(bArr, 0, b, "ISO-8859-1"), m28476a(bArr, b + 1, bArr.length));
    }

    @Nullable
    /* renamed from: e */
    public static TextInformationFrame m28464e(ParsableByteArray parsableByteArray, int i) throws UnsupportedEncodingException {
        if (i < 1) {
            return null;
        }
        int w = parsableByteArray.m25481w();
        String b = m28474b(w);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        parsableByteArray.m25509a(bArr, 0, i2);
        int b2 = m28468b(bArr, 0, w);
        String str = new String(bArr, 0, b2, b);
        int a = b2 + m28486a(w);
        return new TextInformationFrame("TXXX", str, m28475a(bArr, a, m28468b(bArr, a, w), b));
    }

    @Nullable
    /* renamed from: f */
    public static UrlLinkFrame m28463f(ParsableByteArray parsableByteArray, int i) throws UnsupportedEncodingException {
        if (i < 1) {
            return null;
        }
        int w = parsableByteArray.m25481w();
        String b = m28474b(w);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        parsableByteArray.m25509a(bArr, 0, i2);
        int b2 = m28468b(bArr, 0, w);
        String str = new String(bArr, 0, b2, b);
        int a = b2 + m28486a(w);
        return new UrlLinkFrame("WXXX", str, m28475a(bArr, a, m28469b(bArr, a), "ISO-8859-1"));
    }

    /* renamed from: g */
    public static int m28462g(ParsableByteArray parsableByteArray, int i) {
        byte[] c = parsableByteArray.m25506c();
        int d = parsableByteArray.m25504d();
        int i2 = i;
        int i3 = d;
        while (true) {
            int i4 = i3 + 1;
            if (i4 >= d + i2) {
                return i2;
            }
            if ((c[i3] & 255) == 255 && c[i4] == 0) {
                System.arraycopy(c, i3 + 2, c, i4, (i2 - (i3 - d)) - 2);
                i2--;
            }
            i3 = i4;
        }
    }

    @Override // com.google.android.exoplayer2.metadata.SimpleMetadataDecoder
    @Nullable
    /* renamed from: a */
    public Metadata mo28454a(MetadataInputBuffer metadataInputBuffer, ByteBuffer byteBuffer) {
        return m28477a(byteBuffer.array(), byteBuffer.limit());
    }

    public Id3Decoder(@Nullable FramePredicate framePredicate) {
        this.f16268b = framePredicate;
    }

    @Nullable
    /* renamed from: a */
    public Metadata m28477a(byte[] bArr, int i) {
        ArrayList arrayList = new ArrayList();
        ParsableByteArray parsableByteArray = new ParsableByteArray(bArr, i);
        Id3Header a = m28483a(parsableByteArray);
        if (a == null) {
            return null;
        }
        int d = parsableByteArray.m25504d();
        int i2 = a.f16269a == 2 ? 6 : 10;
        int i3 = a.f16271c;
        if (a.f16270b) {
            i3 = m28462g(parsableByteArray, a.f16271c);
        }
        parsableByteArray.m25501e(d + i3);
        boolean z = false;
        if (!m28480a(parsableByteArray, a.f16269a, i2, false)) {
            if (a.f16269a != 4 || !m28480a(parsableByteArray, 4, i2, true)) {
                int i4 = a.f16269a;
                StringBuilder sb = new StringBuilder(56);
                sb.append("Failed to validate ID3 tag with majorVersion=");
                sb.append(i4);
                Log.m25592d("Id3Decoder", sb.toString());
                return null;
            }
            z = true;
        }
        while (parsableByteArray.m25516a() >= i2) {
            Id3Frame a2 = m28484a(a.f16269a, parsableByteArray, z, i2, this.f16268b);
            if (a2 != null) {
                arrayList.add(a2);
            }
        }
        return new Metadata(arrayList);
    }

    /* renamed from: c */
    public static MlltFrame m28467c(ParsableByteArray parsableByteArray, int i) {
        int C = parsableByteArray.m25518C();
        int z = parsableByteArray.m25478z();
        int z2 = parsableByteArray.m25478z();
        int w = parsableByteArray.m25481w();
        int w2 = parsableByteArray.m25481w();
        ParsableBitArray parsableBitArray = new ParsableBitArray();
        parsableBitArray.m25535a(parsableByteArray);
        int i2 = ((i - 10) * 8) / (w + w2);
        int[] iArr = new int[i2];
        int[] iArr2 = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int a = parsableBitArray.m25538a(w);
            int a2 = parsableBitArray.m25538a(w2);
            iArr[i3] = a;
            iArr2[i3] = a2;
        }
        return new MlltFrame(C, z, z2, iArr, iArr2);
    }

    /* renamed from: b */
    public static GeobFrame m28472b(ParsableByteArray parsableByteArray, int i) throws UnsupportedEncodingException {
        int w = parsableByteArray.m25481w();
        String b = m28474b(w);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        parsableByteArray.m25509a(bArr, 0, i2);
        int b2 = m28469b(bArr, 0);
        String str = new String(bArr, 0, b2, "ISO-8859-1");
        int i3 = b2 + 1;
        int b3 = m28468b(bArr, i3, w);
        String a = m28475a(bArr, i3, b3, b);
        int a2 = b3 + m28486a(w);
        int b4 = m28468b(bArr, a2, w);
        return new GeobFrame(str, a, m28475a(bArr, a2, b4, b), m28476a(bArr, b4 + m28486a(w), bArr.length));
    }

    @Nullable
    /* renamed from: a */
    public static Id3Header m28483a(ParsableByteArray parsableByteArray) {
        if (parsableByteArray.m25516a() < 10) {
            Log.m25592d("Id3Decoder", "Data too short to be an ID3 tag");
            return null;
        }
        int z = parsableByteArray.m25478z();
        boolean z2 = false;
        if (z != 4801587) {
            String valueOf = String.valueOf(String.format("%06X", Integer.valueOf(z)));
            Log.m25592d("Id3Decoder", valueOf.length() != 0 ? "Unexpected first three bytes of ID3 tag header: 0x".concat(valueOf) : new String("Unexpected first three bytes of ID3 tag header: 0x"));
            return null;
        }
        int w = parsableByteArray.m25481w();
        parsableByteArray.m25497g(1);
        int w2 = parsableByteArray.m25481w();
        int v = parsableByteArray.m25482v();
        if (w == 2) {
            if ((w2 & 64) != 0) {
                Log.m25592d("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                return null;
            }
        } else if (w == 3) {
            if ((w2 & 64) != 0) {
                int j = parsableByteArray.m25494j();
                parsableByteArray.m25497g(j);
                v -= j + 4;
            }
        } else if (w == 4) {
            if ((w2 & 64) != 0) {
                int v2 = parsableByteArray.m25482v();
                parsableByteArray.m25497g(v2 - 4);
                v -= v2;
            }
            if ((w2 & 16) != 0) {
                v -= 10;
            }
        } else {
            StringBuilder sb = new StringBuilder(57);
            sb.append("Skipped ID3 tag with unsupported majorVersion=");
            sb.append(w);
            Log.m25592d("Id3Decoder", sb.toString());
            return null;
        }
        if (w < 4 && (w2 & 128) != 0) {
            z2 = true;
        }
        return new Id3Header(w, z2, v);
    }

    /* renamed from: b */
    public static ChapterTocFrame m28471b(ParsableByteArray parsableByteArray, int i, int i2, boolean z, int i3, @Nullable FramePredicate framePredicate) throws UnsupportedEncodingException {
        int d = parsableByteArray.m25504d();
        int b = m28469b(parsableByteArray.m25506c(), d);
        String str = new String(parsableByteArray.m25506c(), d, b - d, "ISO-8859-1");
        parsableByteArray.m25499f(b + 1);
        int w = parsableByteArray.m25481w();
        boolean z2 = (w & 2) != 0;
        boolean z3 = (w & 1) != 0;
        int w2 = parsableByteArray.m25481w();
        String[] strArr = new String[w2];
        for (int i4 = 0; i4 < w2; i4++) {
            int d2 = parsableByteArray.m25504d();
            int b2 = m28469b(parsableByteArray.m25506c(), d2);
            strArr[i4] = new String(parsableByteArray.m25506c(), d2, b2 - d2, "ISO-8859-1");
            parsableByteArray.m25499f(b2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i5 = d + i;
        while (parsableByteArray.m25504d() < i5) {
            Id3Frame a = m28484a(i2, parsableByteArray, z, i3, framePredicate);
            if (a != null) {
                arrayList.add(a);
            }
        }
        return new ChapterTocFrame(str, z2, z3, strArr, (Id3Frame[]) arrayList.toArray(new Id3Frame[0]));
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0076, code lost:
        if ((r10 & 1) != 0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0078, code lost:
        r7 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0085, code lost:
        if ((r10 & 128) != 0) goto L32;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m28480a(com.google.android.exoplayer2.util.ParsableByteArray r18, int r19, int r20, boolean r21) {
        /*
            r1 = r18
            r0 = r19
            int r2 = r18.m25504d()
        L8:
            int r3 = r18.m25516a()     // Catch: java.lang.Throwable -> Lb2
            r4 = 1
            r5 = r20
            if (r3 < r5) goto Lae
            r3 = 3
            r6 = 0
            if (r0 < r3) goto L22
            int r7 = r18.m25494j()     // Catch: java.lang.Throwable -> Lb2
            long r8 = r18.m25479y()     // Catch: java.lang.Throwable -> Lb2
            int r10 = r18.m25518C()     // Catch: java.lang.Throwable -> Lb2
            goto L2c
        L22:
            int r7 = r18.m25478z()     // Catch: java.lang.Throwable -> Lb2
            int r8 = r18.m25478z()     // Catch: java.lang.Throwable -> Lb2
            long r8 = (long) r8
            r10 = 0
        L2c:
            r11 = 0
            if (r7 != 0) goto L3a
            int r7 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r7 != 0) goto L3a
            if (r10 != 0) goto L3a
            r1.m25499f(r2)
            return r4
        L3a:
            r7 = 4
            if (r0 != r7) goto L6b
            if (r21 != 0) goto L6b
            r13 = 8421504(0x808080, double:4.160776E-317)
            long r13 = r13 & r8
            int r15 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r15 == 0) goto L4b
            r1.m25499f(r2)
            return r6
        L4b:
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
        L6b:
            if (r0 != r7) goto L7a
            r3 = r10 & 64
            if (r3 == 0) goto L73
            r3 = 1
            goto L74
        L73:
            r3 = 0
        L74:
            r7 = r10 & 1
            if (r7 == 0) goto L89
        L78:
            r7 = 1
            goto L8a
        L7a:
            if (r0 != r3) goto L88
            r3 = r10 & 32
            if (r3 == 0) goto L82
            r3 = 1
            goto L83
        L82:
            r3 = 0
        L83:
            r7 = r10 & 128(0x80, float:1.794E-43)
            if (r7 == 0) goto L89
            goto L78
        L88:
            r3 = 0
        L89:
            r7 = 0
        L8a:
            if (r3 == 0) goto L8d
            goto L8e
        L8d:
            r4 = 0
        L8e:
            if (r7 == 0) goto L92
            int r4 = r4 + 4
        L92:
            long r3 = (long) r4
            int r7 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r7 >= 0) goto L9b
            r1.m25499f(r2)
            return r6
        L9b:
            int r3 = r18.m25516a()     // Catch: java.lang.Throwable -> Lb2
            long r3 = (long) r3
            int r7 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r7 >= 0) goto La8
            r1.m25499f(r2)
            return r6
        La8:
            int r3 = (int) r8
            r1.m25497g(r3)     // Catch: java.lang.Throwable -> Lb2
            goto L8
        Lae:
            r1.m25499f(r2)
            return r4
        Lb2:
            r0 = move-exception
            r1.m25499f(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.metadata.id3.Id3Decoder.m28480a(com.google.android.exoplayer2.util.ParsableByteArray, int, int, boolean):boolean");
    }

    /* renamed from: b */
    public static int m28468b(byte[] bArr, int i, int i2) {
        int b = m28469b(bArr, i);
        if (i2 == 0 || i2 == 3) {
            return b;
        }
        while (b < bArr.length - 1) {
            if (b % 2 == 0 && bArr[b + 1] == 0) {
                return b;
            }
            b = m28469b(bArr, b + 1);
        }
        return bArr.length;
    }

    /* renamed from: b */
    public static int m28469b(byte[] bArr, int i) {
        while (i < bArr.length) {
            if (bArr[i] == 0) {
                return i;
            }
            i++;
        }
        return bArr.length;
    }

    /* JADX WARN: Code restructure failed: missing block: B:132:0x0193, code lost:
        if (r13 == 67) goto L133;
     */
    @androidx.annotation.Nullable
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.exoplayer2.metadata.id3.Id3Frame m28484a(int r19, com.google.android.exoplayer2.util.ParsableByteArray r20, boolean r21, int r22, @androidx.annotation.Nullable com.google.android.exoplayer2.metadata.id3.Id3Decoder.FramePredicate r23) {
        /*
            Method dump skipped, instructions count: 575
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.metadata.id3.Id3Decoder.m28484a(int, com.google.android.exoplayer2.util.ParsableByteArray, boolean, int, com.google.android.exoplayer2.metadata.id3.Id3Decoder$FramePredicate):com.google.android.exoplayer2.metadata.id3.Id3Frame");
    }

    /* renamed from: a */
    public static ApicFrame m28481a(ParsableByteArray parsableByteArray, int i, int i2) throws UnsupportedEncodingException {
        int i3;
        String str;
        int w = parsableByteArray.m25481w();
        String b = m28474b(w);
        int i4 = i - 1;
        byte[] bArr = new byte[i4];
        parsableByteArray.m25509a(bArr, 0, i4);
        if (i2 == 2) {
            String valueOf = String.valueOf(Ascii.m19140a(new String(bArr, 0, 3, "ISO-8859-1")));
            str = valueOf.length() != 0 ? "image/".concat(valueOf) : new String("image/");
            if ("image/jpg".equals(str)) {
                str = "image/jpeg";
            }
            i3 = 2;
        } else {
            i3 = m28469b(bArr, 0);
            String a = Ascii.m19140a(new String(bArr, 0, i3, "ISO-8859-1"));
            if (a.indexOf(47) == -1) {
                String valueOf2 = String.valueOf(a);
                if (valueOf2.length() != 0) {
                    str = "image/".concat(valueOf2);
                } else {
                    a = new String("image/");
                }
            }
            str = a;
        }
        int i5 = i3 + 2;
        int b2 = m28468b(bArr, i5, w);
        return new ApicFrame(str, new String(bArr, i5, b2 - i5, b), bArr[i3 + 1] & 255, m28476a(bArr, b2 + m28486a(w), bArr.length));
    }

    @Nullable
    /* renamed from: a */
    public static CommentFrame m28482a(ParsableByteArray parsableByteArray, int i) throws UnsupportedEncodingException {
        if (i < 4) {
            return null;
        }
        int w = parsableByteArray.m25481w();
        String b = m28474b(w);
        byte[] bArr = new byte[3];
        parsableByteArray.m25509a(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i2 = i - 4;
        byte[] bArr2 = new byte[i2];
        parsableByteArray.m25509a(bArr2, 0, i2);
        int b2 = m28468b(bArr2, 0, w);
        String str2 = new String(bArr2, 0, b2, b);
        int a = b2 + m28486a(w);
        return new CommentFrame(str, str2, m28475a(bArr2, a, m28468b(bArr2, a, w), b));
    }

    /* renamed from: a */
    public static ChapterFrame m28479a(ParsableByteArray parsableByteArray, int i, int i2, boolean z, int i3, @Nullable FramePredicate framePredicate) throws UnsupportedEncodingException {
        int d = parsableByteArray.m25504d();
        int b = m28469b(parsableByteArray.m25506c(), d);
        String str = new String(parsableByteArray.m25506c(), d, b - d, "ISO-8859-1");
        parsableByteArray.m25499f(b + 1);
        int j = parsableByteArray.m25494j();
        int j2 = parsableByteArray.m25494j();
        long y = parsableByteArray.m25479y();
        long j3 = y == 4294967295L ? -1L : y;
        long y2 = parsableByteArray.m25479y();
        long j4 = y2 == 4294967295L ? -1L : y2;
        ArrayList arrayList = new ArrayList();
        int i4 = d + i;
        while (parsableByteArray.m25504d() < i4) {
            Id3Frame a = m28484a(i2, parsableByteArray, z, i3, framePredicate);
            if (a != null) {
                arrayList.add(a);
            }
        }
        return new ChapterFrame(str, j, j2, j3, j4, (Id3Frame[]) arrayList.toArray(new Id3Frame[0]));
    }

    /* renamed from: a */
    public static BinaryFrame m28478a(ParsableByteArray parsableByteArray, int i, String str) {
        byte[] bArr = new byte[i];
        parsableByteArray.m25509a(bArr, 0, i);
        return new BinaryFrame(str, bArr);
    }

    /* renamed from: a */
    public static String m28485a(int i, int i2, int i3, int i4, int i5) {
        return i == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
    }

    /* renamed from: a */
    public static byte[] m28476a(byte[] bArr, int i, int i2) {
        if (i2 <= i) {
            return Util.f19582f;
        }
        return Arrays.copyOfRange(bArr, i, i2);
    }

    /* renamed from: a */
    public static String m28475a(byte[] bArr, int i, int i2, String str) throws UnsupportedEncodingException {
        return (i2 <= i || i2 > bArr.length) ? "" : new String(bArr, i, i2 - i, str);
    }
}
