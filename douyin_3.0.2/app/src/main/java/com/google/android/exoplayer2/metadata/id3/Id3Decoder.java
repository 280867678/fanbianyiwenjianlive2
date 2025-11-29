package com.google.android.exoplayer2.metadata.id3;

import android.util.Log;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.MetadataDecoder;
import com.google.android.exoplayer2.metadata.MetadataInputBuffer;
import com.google.android.exoplayer2.util.C2493ab;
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
    public static final AbstractC2235a f15459a = new AbstractC2235a() { // from class: com.google.android.exoplayer2.metadata.id3.a.1
        @Override // com.google.android.exoplayer2.metadata.id3.Id3Decoder.AbstractC2235a
        /* renamed from: a */
        public boolean mo22481a(int i, int i2, int i3, int i4, int i5) {
            return false;
        }
    };

    /* renamed from: b */
    public static final int f15460b = C2493ab.m20321h("ID3");

    /* renamed from: c */
    public static final int f15461c = 10;

    /* renamed from: d */
    private static final String f15462d = "Id3Decoder";

    /* renamed from: e */
    private static final int f15463e = 128;

    /* renamed from: f */
    private static final int f15464f = 64;

    /* renamed from: g */
    private static final int f15465g = 32;

    /* renamed from: h */
    private static final int f15466h = 8;

    /* renamed from: i */
    private static final int f15467i = 4;

    /* renamed from: j */
    private static final int f15468j = 64;

    /* renamed from: k */
    private static final int f15469k = 2;

    /* renamed from: l */
    private static final int f15470l = 1;

    /* renamed from: m */
    private static final int f15471m = 0;

    /* renamed from: n */
    private static final int f15472n = 1;

    /* renamed from: o */
    private static final int f15473o = 2;

    /* renamed from: p */
    private static final int f15474p = 3;

    /* renamed from: q */
    private final AbstractC2235a f15475q;

    /* compiled from: Id3Decoder.java */
    /* renamed from: com.google.android.exoplayer2.metadata.id3.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC2235a {
        /* renamed from: a */
        boolean mo22481a(int i, int i2, int i3, int i4, int i5);
    }

    /* renamed from: a */
    private static String m22504a(int i) {
        switch (i) {
            case 0:
                return "ISO-8859-1";
            case 1:
                return C2061C.f13151k;
            case 2:
                return "UTF-16BE";
            case 3:
                return "UTF-8";
            default:
                return "ISO-8859-1";
        }
    }

    /* renamed from: b */
    private static int m22492b(int i) {
        return (i == 0 || i == 3) ? 1 : 2;
    }

    public Id3Decoder() {
        this(null);
    }

    public Id3Decoder(AbstractC2235a aVar) {
        this.f15475q = aVar;
    }

    @Override // com.google.android.exoplayer2.metadata.MetadataDecoder
    /* renamed from: a */
    public Metadata mo22450a(MetadataInputBuffer cVar) {
        ByteBuffer byteBuffer = cVar.f13669e;
        return m22495a(byteBuffer.array(), byteBuffer.limit());
    }

    /* renamed from: a */
    public Metadata m22495a(byte[] bArr, int i) {
        ArrayList arrayList = new ArrayList();
        ParsableByteArray qVar = new ParsableByteArray(bArr, i);
        C2236b a = m22501a(qVar);
        if (a == null) {
            return null;
        }
        int d = qVar.m20189d();
        int i2 = a.f15476a == 2 ? 6 : 10;
        int i3 = a.f15478c;
        if (a.f15477b) {
            i3 = m22482f(qVar, a.f15478c);
        }
        qVar.m20192b(d + i3);
        boolean z = false;
        if (!m22498a(qVar, a.f15476a, i2, false)) {
            if (a.f15476a != 4 || !m22498a(qVar, 4, i2, true)) {
                Log.w(f15462d, "Failed to validate ID3 tag with majorVersion=" + a.f15476a);
                return null;
            }
            z = true;
        }
        while (qVar.m20193b() >= i2) {
            Id3Frame a2 = m22502a(a.f15476a, qVar, z, i2, this.f15475q);
            if (a2 != null) {
                arrayList.add(a2);
            }
        }
        return new Metadata(arrayList);
    }

    /* renamed from: a */
    private static C2236b m22501a(ParsableByteArray qVar) {
        if (qVar.m20193b() < 10) {
            Log.w(f15462d, "Data too short to be an ID3 tag");
            return null;
        }
        int m = qVar.m20177m();
        if (m != f15460b) {
            Log.w(f15462d, "Unexpected first three bytes of ID3 tag header: " + m);
            return null;
        }
        int h = qVar.m20182h();
        boolean z = true;
        qVar.m20188d(1);
        int h2 = qVar.m20182h();
        int x = qVar.m20166x();
        if (h == 2) {
            if ((h2 & 64) != 0) {
                Log.w(f15462d, "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                return null;
            }
        } else if (h == 3) {
            if ((h2 & 64) != 0) {
                int s = qVar.m20171s();
                qVar.m20188d(s);
                x -= s + 4;
            }
        } else if (h == 4) {
            if ((h2 & 64) != 0) {
                int x2 = qVar.m20166x();
                qVar.m20188d(x2 - 4);
                x -= x2;
            }
            if ((h2 & 16) != 0) {
                x -= 10;
            }
        } else {
            Log.w(f15462d, "Skipped ID3 tag with unsupported majorVersion=" + h);
            return null;
        }
        if (h >= 4 || (h2 & 128) == 0) {
            z = false;
        }
        return new C2236b(h, z, x);
    }

    /* renamed from: a */
    private static boolean m22498a(ParsableByteArray qVar, int i, int i2, boolean z) {
        int i3;
        long j;
        int i4;
        boolean z2;
        boolean z3;
        int d = qVar.m20189d();
        while (true) {
            try {
                int i5 = 1;
                if (qVar.m20193b() < i2) {
                    return true;
                }
                if (i >= 3) {
                    i4 = qVar.m20171s();
                    j = qVar.m20173q();
                    i3 = qVar.m20181i();
                } else {
                    i4 = qVar.m20177m();
                    j = qVar.m20177m();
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
                if (qVar.m20193b() < j) {
                    return false;
                }
                qVar.m20188d((int) j);
            } finally {
                qVar.m20190c(d);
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
    private static com.google.android.exoplayer2.metadata.id3.Id3Frame m22502a(int r19, com.google.android.exoplayer2.util.ParsableByteArray r20, boolean r21, int r22, com.google.android.exoplayer2.metadata.id3.Id3Decoder.AbstractC2235a r23) {
        /*
            Method dump skipped, instructions count: 555
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.metadata.id3.Id3Decoder.m22502a(int, com.google.android.exoplayer2.util.q, boolean, int, com.google.android.exoplayer2.metadata.id3.a$a):com.google.android.exoplayer2.metadata.id3.Id3Frame");
    }

    /* renamed from: a */
    private static TextInformationFrame m22500a(ParsableByteArray qVar, int i) throws UnsupportedEncodingException {
        if (i < 1) {
            return null;
        }
        int h = qVar.m20182h();
        String a = m22504a(h);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        qVar.m20194a(bArr, 0, i2);
        int a2 = m22494a(bArr, 0, h);
        String str = new String(bArr, 0, a2, a);
        int b = a2 + m22492b(h);
        return new TextInformationFrame("TXXX", str, m22493a(bArr, b, m22494a(bArr, b, h), a));
    }

    /* renamed from: a */
    private static TextInformationFrame m22496a(ParsableByteArray qVar, int i, String str) throws UnsupportedEncodingException {
        if (i < 1) {
            return null;
        }
        int h = qVar.m20182h();
        String a = m22504a(h);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        qVar.m20194a(bArr, 0, i2);
        return new TextInformationFrame(str, null, new String(bArr, 0, m22494a(bArr, 0, h), a));
    }

    /* renamed from: b */
    private static UrlLinkFrame m22491b(ParsableByteArray qVar, int i) throws UnsupportedEncodingException {
        if (i < 1) {
            return null;
        }
        int h = qVar.m20182h();
        String a = m22504a(h);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        qVar.m20194a(bArr, 0, i2);
        int a2 = m22494a(bArr, 0, h);
        String str = new String(bArr, 0, a2, a);
        int b = a2 + m22492b(h);
        return new UrlLinkFrame("WXXX", str, m22493a(bArr, b, m22488b(bArr, b), "ISO-8859-1"));
    }

    /* renamed from: b */
    private static UrlLinkFrame m22489b(ParsableByteArray qVar, int i, String str) throws UnsupportedEncodingException {
        byte[] bArr = new byte[i];
        qVar.m20194a(bArr, 0, i);
        return new UrlLinkFrame(str, null, new String(bArr, 0, m22488b(bArr, 0), "ISO-8859-1"));
    }

    /* renamed from: c */
    private static PrivFrame m22486c(ParsableByteArray qVar, int i) throws UnsupportedEncodingException {
        byte[] bArr = new byte[i];
        qVar.m20194a(bArr, 0, i);
        int b = m22488b(bArr, 0);
        return new PrivFrame(new String(bArr, 0, b, "ISO-8859-1"), m22487b(bArr, b + 1, bArr.length));
    }

    /* renamed from: d */
    private static GeobFrame m22484d(ParsableByteArray qVar, int i) throws UnsupportedEncodingException {
        int h = qVar.m20182h();
        String a = m22504a(h);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        qVar.m20194a(bArr, 0, i2);
        int b = m22488b(bArr, 0);
        String str = new String(bArr, 0, b, "ISO-8859-1");
        int i3 = b + 1;
        int a2 = m22494a(bArr, i3, h);
        String a3 = m22493a(bArr, i3, a2, a);
        int b2 = a2 + m22492b(h);
        int a4 = m22494a(bArr, b2, h);
        return new GeobFrame(str, a3, m22493a(bArr, b2, a4, a), m22487b(bArr, a4 + m22492b(h), bArr.length));
    }

    /* renamed from: a */
    private static ApicFrame m22499a(ParsableByteArray qVar, int i, int i2) throws UnsupportedEncodingException {
        String str;
        int i3;
        int h = qVar.m20182h();
        String a = m22504a(h);
        int i4 = i - 1;
        byte[] bArr = new byte[i4];
        qVar.m20194a(bArr, 0, i4);
        if (i2 == 2) {
            String str2 = "image/" + C2493ab.m20329d(new String(bArr, 0, 3, "ISO-8859-1"));
            if ("image/jpg".equals(str2)) {
                str = "image/jpeg";
                i3 = 2;
            } else {
                str = str2;
                i3 = 2;
            }
        } else {
            i3 = m22488b(bArr, 0);
            str = C2493ab.m20329d(new String(bArr, 0, i3, "ISO-8859-1"));
            if (str.indexOf(47) == -1) {
                str = "image/" + str;
            }
        }
        int i5 = i3 + 2;
        int a2 = m22494a(bArr, i5, h);
        return new ApicFrame(str, new String(bArr, i5, a2 - i5, a), bArr[i3 + 1] & 255, m22487b(bArr, a2 + m22492b(h), bArr.length));
    }

    /* renamed from: e */
    private static CommentFrame m22483e(ParsableByteArray qVar, int i) throws UnsupportedEncodingException {
        if (i < 4) {
            return null;
        }
        int h = qVar.m20182h();
        String a = m22504a(h);
        byte[] bArr = new byte[3];
        qVar.m20194a(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i2 = i - 4;
        byte[] bArr2 = new byte[i2];
        qVar.m20194a(bArr2, 0, i2);
        int a2 = m22494a(bArr2, 0, h);
        String str2 = new String(bArr2, 0, a2, a);
        int b = a2 + m22492b(h);
        return new CommentFrame(str, str2, m22493a(bArr2, b, m22494a(bArr2, b, h), a));
    }

    /* renamed from: a */
    private static ChapterFrame m22497a(ParsableByteArray qVar, int i, int i2, boolean z, int i3, AbstractC2235a aVar) throws UnsupportedEncodingException {
        int d = qVar.m20189d();
        int b = m22488b(qVar.f18482a, d);
        String str = new String(qVar.f18482a, d, b - d, "ISO-8859-1");
        qVar.m20190c(b + 1);
        int s = qVar.m20171s();
        int s2 = qVar.m20171s();
        long q = qVar.m20173q();
        long j = q == 4294967295L ? -1L : q;
        long q2 = qVar.m20173q();
        long j2 = q2 == 4294967295L ? -1L : q2;
        ArrayList arrayList = new ArrayList();
        int i4 = d + i;
        while (qVar.m20189d() < i4) {
            Id3Frame a = m22502a(i2, qVar, z, i3, aVar);
            if (a != null) {
                arrayList.add(a);
            }
        }
        Id3Frame[] id3FrameArr = new Id3Frame[arrayList.size()];
        arrayList.toArray(id3FrameArr);
        return new ChapterFrame(str, s, s2, j, j2, id3FrameArr);
    }

    /* renamed from: b */
    private static ChapterTocFrame m22490b(ParsableByteArray qVar, int i, int i2, boolean z, int i3, AbstractC2235a aVar) throws UnsupportedEncodingException {
        int d = qVar.m20189d();
        int b = m22488b(qVar.f18482a, d);
        String str = new String(qVar.f18482a, d, b - d, "ISO-8859-1");
        qVar.m20190c(b + 1);
        int h = qVar.m20182h();
        boolean z2 = (h & 2) != 0;
        boolean z3 = (h & 1) != 0;
        int h2 = qVar.m20182h();
        String[] strArr = new String[h2];
        for (int i4 = 0; i4 < h2; i4++) {
            int d2 = qVar.m20189d();
            int b2 = m22488b(qVar.f18482a, d2);
            strArr[i4] = new String(qVar.f18482a, d2, b2 - d2, "ISO-8859-1");
            qVar.m20190c(b2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i5 = d + i;
        while (qVar.m20189d() < i5) {
            Id3Frame a = m22502a(i2, qVar, z, i3, aVar);
            if (a != null) {
                arrayList.add(a);
            }
        }
        Id3Frame[] id3FrameArr = new Id3Frame[arrayList.size()];
        arrayList.toArray(id3FrameArr);
        return new ChapterTocFrame(str, z2, z3, strArr, id3FrameArr);
    }

    /* renamed from: c */
    private static BinaryFrame m22485c(ParsableByteArray qVar, int i, String str) {
        byte[] bArr = new byte[i];
        qVar.m20194a(bArr, 0, i);
        return new BinaryFrame(str, bArr);
    }

    /* renamed from: f */
    private static int m22482f(ParsableByteArray qVar, int i) {
        byte[] bArr = qVar.f18482a;
        int d = qVar.m20189d();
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
    private static String m22503a(int i, int i2, int i3, int i4, int i5) {
        return i == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
    }

    /* renamed from: a */
    private static int m22494a(byte[] bArr, int i, int i2) {
        int b = m22488b(bArr, i);
        if (i2 == 0 || i2 == 3) {
            return b;
        }
        while (b < bArr.length - 1) {
            if (b % 2 == 0 && bArr[b + 1] == 0) {
                return b;
            }
            b = m22488b(bArr, b + 1);
        }
        return bArr.length;
    }

    /* renamed from: b */
    private static int m22488b(byte[] bArr, int i) {
        while (i < bArr.length) {
            if (bArr[i] == 0) {
                return i;
            }
            i++;
        }
        return bArr.length;
    }

    /* renamed from: b */
    private static byte[] m22487b(byte[] bArr, int i, int i2) {
        if (i2 <= i) {
            return new byte[0];
        }
        return Arrays.copyOfRange(bArr, i, i2);
    }

    /* renamed from: a */
    private static String m22493a(byte[] bArr, int i, int i2, String str) throws UnsupportedEncodingException {
        return (i2 <= i || i2 > bArr.length) ? "" : new String(bArr, i, i2 - i, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Id3Decoder.java */
    /* renamed from: com.google.android.exoplayer2.metadata.id3.a$b */
    /* loaded from: classes.dex */
    public static final class C2236b {

        /* renamed from: a */
        private final int f15476a;

        /* renamed from: b */
        private final boolean f15477b;

        /* renamed from: c */
        private final int f15478c;

        public C2236b(int i, boolean z, int i2) {
            this.f15476a = i;
            this.f15477b = z;
            this.f15478c = i2;
        }
    }
}
