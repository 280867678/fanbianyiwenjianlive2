package com.google.android.exoplayer2.metadata.id3;

import android.util.Log;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.MetadataDecoder;
import com.google.android.exoplayer2.metadata.MetadataInputBuffer;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* renamed from: com.google.android.exoplayer2.metadata.id3.a */
/* loaded from: classes.dex */
public final class Id3Decoder implements MetadataDecoder {

    /* renamed from: a */
    public static final AbstractC2597a f17485a = new AbstractC2597a() { // from class: com.google.android.exoplayer2.metadata.id3.a.1
        @Override // com.google.android.exoplayer2.metadata.id3.Id3Decoder.AbstractC2597a
        /* renamed from: a */
        public boolean mo25066a(int i, int i2, int i3, int i4, int i5) {
            return false;
        }
    };

    /* renamed from: b */
    public static final int f17486b = C2855ab.m22906h("ID3");

    /* renamed from: c */
    public static final int f17487c = 10;

    /* renamed from: d */
    private static final String f17488d = "Id3Decoder";

    /* renamed from: e */
    private static final int f17489e = 128;

    /* renamed from: f */
    private static final int f17490f = 64;

    /* renamed from: g */
    private static final int f17491g = 32;

    /* renamed from: h */
    private static final int f17492h = 8;

    /* renamed from: i */
    private static final int f17493i = 4;

    /* renamed from: j */
    private static final int f17494j = 64;

    /* renamed from: k */
    private static final int f17495k = 2;

    /* renamed from: l */
    private static final int f17496l = 1;

    /* renamed from: m */
    private static final int f17497m = 0;

    /* renamed from: n */
    private static final int f17498n = 1;

    /* renamed from: o */
    private static final int f17499o = 2;

    /* renamed from: p */
    private static final int f17500p = 3;

    /* renamed from: q */
    private final AbstractC2597a f17501q;

    /* compiled from: Id3Decoder.java */
    /* renamed from: com.google.android.exoplayer2.metadata.id3.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC2597a {
        /* renamed from: a */
        boolean mo25066a(int i, int i2, int i3, int i4, int i5);
    }

    /* renamed from: a */
    private static String m25089a(int i) {
        switch (i) {
            case 0:
                return "ISO-8859-1";
            case 1:
                return C2423C.f15177k;
            case 2:
                return "UTF-16BE";
            case 3:
                return "UTF-8";
            default:
                return "ISO-8859-1";
        }
    }

    /* renamed from: b */
    private static int m25077b(int i) {
        return (i == 0 || i == 3) ? 1 : 2;
    }

    public Id3Decoder() {
        this(null);
    }

    public Id3Decoder(AbstractC2597a aVar) {
        this.f17501q = aVar;
    }

    @Override // com.google.android.exoplayer2.metadata.MetadataDecoder
    /* renamed from: a */
    public Metadata mo25035a(MetadataInputBuffer cVar) {
        ByteBuffer byteBuffer = cVar.f15695e;
        return m25080a(byteBuffer.array(), byteBuffer.limit());
    }

    /* renamed from: a */
    public Metadata m25080a(byte[] bArr, int i) {
        ArrayList arrayList = new ArrayList();
        ParsableByteArray qVar = new ParsableByteArray(bArr, i);
        C2598b a = m25086a(qVar);
        if (a == null) {
            return null;
        }
        int d = qVar.m22774d();
        int i2 = a.f17502a == 2 ? 6 : 10;
        int i3 = a.f17504c;
        if (a.f17503b) {
            i3 = m25067f(qVar, a.f17504c);
        }
        qVar.m22777b(d + i3);
        boolean z = false;
        if (!m25083a(qVar, a.f17502a, i2, false)) {
            if (a.f17502a != 4 || !m25083a(qVar, 4, i2, true)) {
                Log.w(f17488d, "Failed to validate ID3 tag with majorVersion=" + a.f17502a);
                return null;
            }
            z = true;
        }
        while (qVar.m22778b() >= i2) {
            Id3Frame a2 = m25087a(a.f17502a, qVar, z, i2, this.f17501q);
            if (a2 != null) {
                arrayList.add(a2);
            }
        }
        return new Metadata(arrayList);
    }

    /* renamed from: a */
    private static C2598b m25086a(ParsableByteArray qVar) {
        if (qVar.m22778b() < 10) {
            Log.w(f17488d, "Data too short to be an ID3 tag");
            return null;
        }
        int m = qVar.m22762m();
        if (m != f17486b) {
            Log.w(f17488d, "Unexpected first three bytes of ID3 tag header: " + m);
            return null;
        }
        int h = qVar.m22767h();
        boolean z = true;
        qVar.m22773d(1);
        int h2 = qVar.m22767h();
        int x = qVar.m22751x();
        if (h == 2) {
            if ((h2 & 64) != 0) {
                Log.w(f17488d, "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                return null;
            }
        } else if (h == 3) {
            if ((h2 & 64) != 0) {
                int s = qVar.m22756s();
                qVar.m22773d(s);
                x -= s + 4;
            }
        } else if (h == 4) {
            if ((h2 & 64) != 0) {
                int x2 = qVar.m22751x();
                qVar.m22773d(x2 - 4);
                x -= x2;
            }
            if ((h2 & 16) != 0) {
                x -= 10;
            }
        } else {
            Log.w(f17488d, "Skipped ID3 tag with unsupported majorVersion=" + h);
            return null;
        }
        if (h >= 4 || (h2 & 128) == 0) {
            z = false;
        }
        return new C2598b(h, z, x);
    }

    /* renamed from: a */
    private static boolean m25083a(ParsableByteArray qVar, int i, int i2, boolean z) {
        int i3;
        long j;
        int i4;
        boolean z2;
        boolean z3;
        int d = qVar.m22774d();
        while (true) {
            try {
                int i5 = 1;
                if (qVar.m22778b() < i2) {
                    return true;
                }
                if (i >= 3) {
                    i4 = qVar.m22756s();
                    j = qVar.m22758q();
                    i3 = qVar.m22766i();
                } else {
                    i4 = qVar.m22762m();
                    j = qVar.m22762m();
                    i3 = 0;
                }
                if (i4 == 0 && j == 0 && i3 == 0) {
                    return true;
                }
                if (i == 4 && !z) {
                    if ((8421504 & j) != 0) {
                        return false;
                    }
                    j = (((j >> 24) & 255) << 21) | (j & 255) | (((j >> 8) & 255) << 7) | (((j >> 16) & 255) << 14);
                }
                if (i == 4) {
                    z3 = (i3 & 64) != 0;
                    z2 = (i3 & 1) != 0;
                } else if (i == 3) {
                    z3 = (i3 & 32) != 0;
                    z2 = (i3 & 128) != 0;
                } else {
                    z3 = false;
                    z2 = false;
                }
                if (!z3) {
                    i5 = 0;
                }
                if (z2) {
                    i5 += 4;
                }
                if (j < i5) {
                    return false;
                }
                if (qVar.m22778b() < j) {
                    return false;
                }
                qVar.m22773d((int) j);
            } finally {
                qVar.m22775c(d);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:132:0x0193, code lost:
        if (r13 == 67) goto L_0x0195;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.google.android.exoplayer2.metadata.id3.Id3Frame m25087a(int r19, com.google.android.exoplayer2.util.ParsableByteArray r20, boolean r21, int r22, com.google.android.exoplayer2.metadata.id3.Id3Decoder.AbstractC2597a r23) {
        /*
            Method dump skipped, instructions count: 555
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.metadata.id3.Id3Decoder.m25087a(int, com.google.android.exoplayer2.util.q, boolean, int, com.google.android.exoplayer2.metadata.id3.a$a):com.google.android.exoplayer2.metadata.id3.Id3Frame");
    }

    /* renamed from: a */
    private static TextInformationFrame m25085a(ParsableByteArray qVar, int i) throws UnsupportedEncodingException {
        if (i < 1) {
            return null;
        }
        int h = qVar.m22767h();
        String a = m25089a(h);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        qVar.m22779a(bArr, 0, i2);
        int a2 = m25079a(bArr, 0, h);
        String str = new String(bArr, 0, a2, a);
        int b = a2 + m25077b(h);
        return new TextInformationFrame("TXXX", str, m25078a(bArr, b, m25079a(bArr, b, h), a));
    }

    /* renamed from: a */
    private static TextInformationFrame m25081a(ParsableByteArray qVar, int i, String str) throws UnsupportedEncodingException {
        if (i < 1) {
            return null;
        }
        int h = qVar.m22767h();
        String a = m25089a(h);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        qVar.m22779a(bArr, 0, i2);
        return new TextInformationFrame(str, null, new String(bArr, 0, m25079a(bArr, 0, h), a));
    }

    /* renamed from: b */
    private static UrlLinkFrame m25076b(ParsableByteArray qVar, int i) throws UnsupportedEncodingException {
        if (i < 1) {
            return null;
        }
        int h = qVar.m22767h();
        String a = m25089a(h);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        qVar.m22779a(bArr, 0, i2);
        int a2 = m25079a(bArr, 0, h);
        String str = new String(bArr, 0, a2, a);
        int b = a2 + m25077b(h);
        return new UrlLinkFrame("WXXX", str, m25078a(bArr, b, m25073b(bArr, b), "ISO-8859-1"));
    }

    /* renamed from: b */
    private static UrlLinkFrame m25074b(ParsableByteArray qVar, int i, String str) throws UnsupportedEncodingException {
        byte[] bArr = new byte[i];
        qVar.m22779a(bArr, 0, i);
        return new UrlLinkFrame(str, null, new String(bArr, 0, m25073b(bArr, 0), "ISO-8859-1"));
    }

    /* renamed from: c */
    private static PrivFrame m25071c(ParsableByteArray qVar, int i) throws UnsupportedEncodingException {
        byte[] bArr = new byte[i];
        qVar.m22779a(bArr, 0, i);
        int b = m25073b(bArr, 0);
        return new PrivFrame(new String(bArr, 0, b, "ISO-8859-1"), m25072b(bArr, b + 1, bArr.length));
    }

    /* renamed from: d */
    private static GeobFrame m25069d(ParsableByteArray qVar, int i) throws UnsupportedEncodingException {
        int h = qVar.m22767h();
        String a = m25089a(h);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        qVar.m22779a(bArr, 0, i2);
        int b = m25073b(bArr, 0);
        String str = new String(bArr, 0, b, "ISO-8859-1");
        int i3 = b + 1;
        int a2 = m25079a(bArr, i3, h);
        String a3 = m25078a(bArr, i3, a2, a);
        int b2 = a2 + m25077b(h);
        int a4 = m25079a(bArr, b2, h);
        return new GeobFrame(str, a3, m25078a(bArr, b2, a4, a), m25072b(bArr, a4 + m25077b(h), bArr.length));
    }

    /* renamed from: a */
    private static ApicFrame m25084a(ParsableByteArray qVar, int i, int i2) throws UnsupportedEncodingException {
        String str;
        int i3;
        int h = qVar.m22767h();
        String a = m25089a(h);
        int i4 = i - 1;
        byte[] bArr = new byte[i4];
        qVar.m22779a(bArr, 0, i4);
        if (i2 == 2) {
            String str2 = "image/" + C2855ab.m22914d(new String(bArr, 0, 3, "ISO-8859-1"));
            if ("image/jpg".equals(str2)) {
                str = "image/jpeg";
                i3 = 2;
            } else {
                str = str2;
                i3 = 2;
            }
        } else {
            i3 = m25073b(bArr, 0);
            str = C2855ab.m22914d(new String(bArr, 0, i3, "ISO-8859-1"));
            if (str.indexOf(47) == -1) {
                str = "image/" + str;
            }
        }
        int i5 = i3 + 2;
        int a2 = m25079a(bArr, i5, h);
        return new ApicFrame(str, new String(bArr, i5, a2 - i5, a), bArr[i3 + 1] & 255, m25072b(bArr, a2 + m25077b(h), bArr.length));
    }

    /* renamed from: e */
    private static CommentFrame m25068e(ParsableByteArray qVar, int i) throws UnsupportedEncodingException {
        if (i < 4) {
            return null;
        }
        int h = qVar.m22767h();
        String a = m25089a(h);
        byte[] bArr = new byte[3];
        qVar.m22779a(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i2 = i - 4;
        byte[] bArr2 = new byte[i2];
        qVar.m22779a(bArr2, 0, i2);
        int a2 = m25079a(bArr2, 0, h);
        String str2 = new String(bArr2, 0, a2, a);
        int b = a2 + m25077b(h);
        return new CommentFrame(str, str2, m25078a(bArr2, b, m25079a(bArr2, b, h), a));
    }

    /* renamed from: a */
    private static ChapterFrame m25082a(ParsableByteArray qVar, int i, int i2, boolean z, int i3, AbstractC2597a aVar) throws UnsupportedEncodingException {
        int d = qVar.m22774d();
        int b = m25073b(qVar.f20508a, d);
        String str = new String(qVar.f20508a, d, b - d, "ISO-8859-1");
        qVar.m22775c(b + 1);
        int s = qVar.m22756s();
        int s2 = qVar.m22756s();
        long q = qVar.m22758q();
        long j = q == 4294967295L ? -1L : q;
        long q2 = qVar.m22758q();
        long j2 = q2 == 4294967295L ? -1L : q2;
        ArrayList arrayList = new ArrayList();
        int i4 = d + i;
        while (qVar.m22774d() < i4) {
            Id3Frame a = m25087a(i2, qVar, z, i3, aVar);
            if (a != null) {
                arrayList.add(a);
            }
        }
        Id3Frame[] id3FrameArr = new Id3Frame[arrayList.size()];
        arrayList.toArray(id3FrameArr);
        return new ChapterFrame(str, s, s2, j, j2, id3FrameArr);
    }

    /* renamed from: b */
    private static ChapterTocFrame m25075b(ParsableByteArray qVar, int i, int i2, boolean z, int i3, AbstractC2597a aVar) throws UnsupportedEncodingException {
        int d = qVar.m22774d();
        int b = m25073b(qVar.f20508a, d);
        String str = new String(qVar.f20508a, d, b - d, "ISO-8859-1");
        qVar.m22775c(b + 1);
        int h = qVar.m22767h();
        boolean z2 = (h & 2) != 0;
        boolean z3 = (h & 1) != 0;
        int h2 = qVar.m22767h();
        String[] strArr = new String[h2];
        for (int i4 = 0; i4 < h2; i4++) {
            int d2 = qVar.m22774d();
            int b2 = m25073b(qVar.f20508a, d2);
            strArr[i4] = new String(qVar.f20508a, d2, b2 - d2, "ISO-8859-1");
            qVar.m22775c(b2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i5 = d + i;
        while (qVar.m22774d() < i5) {
            Id3Frame a = m25087a(i2, qVar, z, i3, aVar);
            if (a != null) {
                arrayList.add(a);
            }
        }
        Id3Frame[] id3FrameArr = new Id3Frame[arrayList.size()];
        arrayList.toArray(id3FrameArr);
        return new ChapterTocFrame(str, z2, z3, strArr, id3FrameArr);
    }

    /* renamed from: c */
    private static BinaryFrame m25070c(ParsableByteArray qVar, int i, String str) {
        byte[] bArr = new byte[i];
        qVar.m22779a(bArr, 0, i);
        return new BinaryFrame(str, bArr);
    }

    /* renamed from: f */
    private static int m25067f(ParsableByteArray qVar, int i) {
        byte[] bArr = qVar.f20508a;
        int d = qVar.m22774d();
        while (true) {
            int i2 = d + 1;
            if (i2 >= i) {
                return i;
            }
            if ((bArr[d] & 255) == 255 && bArr[i2] == 0) {
                System.arraycopy(bArr, d + 2, bArr, i2, (i - d) - 2);
                i--;
            }
            d = i2;
        }
    }

    /* renamed from: a */
    private static String m25088a(int i, int i2, int i3, int i4, int i5) {
        return i == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
    }

    /* renamed from: a */
    private static int m25079a(byte[] bArr, int i, int i2) {
        int b = m25073b(bArr, i);
        if (i2 == 0 || i2 == 3) {
            return b;
        }
        while (b < bArr.length - 1) {
            if (b % 2 == 0 && bArr[b + 1] == 0) {
                return b;
            }
            b = m25073b(bArr, b + 1);
        }
        return bArr.length;
    }

    /* renamed from: b */
    private static int m25073b(byte[] bArr, int i) {
        while (i < bArr.length) {
            if (bArr[i] == 0) {
                return i;
            }
            i++;
        }
        return bArr.length;
    }

    /* renamed from: b */
    private static byte[] m25072b(byte[] bArr, int i, int i2) {
        if (i2 <= i) {
            return new byte[0];
        }
        return Arrays.copyOfRange(bArr, i, i2);
    }

    /* renamed from: a */
    private static String m25078a(byte[] bArr, int i, int i2, String str) throws UnsupportedEncodingException {
        return (i2 <= i || i2 > bArr.length) ? "" : new String(bArr, i, i2 - i, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Id3Decoder.java */
    /* renamed from: com.google.android.exoplayer2.metadata.id3.a$b */
    /* loaded from: classes.dex */
    public static final class C2598b {

        /* renamed from: a */
        private final int f17502a;

        /* renamed from: b */
        private final boolean f17503b;

        /* renamed from: c */
        private final int f17504c;

        public C2598b(int i, boolean z, int i2) {
            this.f17502a = i;
            this.f17503b = z;
            this.f17504c = i2;
        }
    }
}
