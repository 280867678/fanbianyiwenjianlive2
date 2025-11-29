package p067e.p170j.p171a.p172a.p190o0.p192g;

import android.support.annotation.Nullable;
import com.flurry.android.Constants;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.metadata.id3.BinaryFrame;
import com.google.android.exoplayer2.metadata.id3.ChapterFrame;
import com.google.android.exoplayer2.metadata.id3.ChapterTocFrame;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.GeobFrame;
import com.google.android.exoplayer2.metadata.id3.Id3Frame;
import com.google.android.exoplayer2.metadata.id3.MlltFrame;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.google.android.exoplayer2.metadata.id3.UrlLinkFrame;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import p067e.p170j.p171a.p172a.p190o0.MetadataDecoder;
import p067e.p170j.p171a.p172a.p190o0.MetadataInputBuffer;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.C4646o;
import p067e.p170j.p171a.p172a.p219w0.ParsableBitArray;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.o0.g.b */
/* loaded from: classes.dex */
public final class Id3Decoder implements MetadataDecoder {

    /* renamed from: b */
    public static final int f14834b = C4643i0.m6238b("ID3");
    @Nullable

    /* renamed from: a */
    public final AbstractC4478a f14835a;

    /* compiled from: Id3Decoder.java */
    /* renamed from: e.j.a.a.o0.g.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC4478a {
        /* renamed from: a */
        boolean mo7726a(int i, int i2, int i3, int i4, int i5);
    }

    /* compiled from: Id3Decoder.java */
    /* renamed from: e.j.a.a.o0.g.b$b */
    /* loaded from: classes.dex */
    public static final class C4479b {

        /* renamed from: a */
        public final int f14836a;

        /* renamed from: b */
        public final boolean f14837b;

        /* renamed from: c */
        public final int f14838c;

        public C4479b(int i, boolean z, int i2) {
            this.f14836a = i;
            this.f14837b = z;
            this.f14838c = i2;
        }
    }

    static {
        C4477a aVar = C4477a.f14833a;
    }

    public Id3Decoder() {
        this(null);
    }

    /* renamed from: a */
    public static int m7751a(int i) {
        return (i == 0 || i == 3) ? 1 : 2;
    }

    @Nullable
    /* renamed from: b */
    public static TextInformationFrame m7735b(ParsableByteArray vVar, int i, String str) throws UnsupportedEncodingException {
        if (i < 1) {
            return null;
        }
        int u = vVar.m6098u();
        String b = m7739b(u);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        vVar.m6123a(bArr, 0, i2);
        return new TextInformationFrame(str, null, new String(bArr, 0, m7733b(bArr, 0, u), b));
    }

    /* renamed from: b */
    public static String m7739b(int i) {
        return i != 1 ? i != 2 ? i != 3 ? "ISO-8859-1" : "UTF-8" : "UTF-16BE" : "UTF-16";
    }

    /* renamed from: b */
    public static /* synthetic */ boolean m7738b(int i, int i2, int i3, int i4, int i5) {
        return false;
    }

    /* renamed from: c */
    public static UrlLinkFrame m7731c(ParsableByteArray vVar, int i, String str) throws UnsupportedEncodingException {
        byte[] bArr = new byte[i];
        vVar.m6123a(bArr, 0, i);
        return new UrlLinkFrame(str, null, new String(bArr, 0, m7734b(bArr, 0), "ISO-8859-1"));
    }

    /* renamed from: d */
    public static PrivFrame m7730d(ParsableByteArray vVar, int i) throws UnsupportedEncodingException {
        byte[] bArr = new byte[i];
        vVar.m6123a(bArr, 0, i);
        int b = m7734b(bArr, 0);
        return new PrivFrame(new String(bArr, 0, b, "ISO-8859-1"), m7741a(bArr, b + 1, bArr.length));
    }

    @Nullable
    /* renamed from: e */
    public static TextInformationFrame m7729e(ParsableByteArray vVar, int i) throws UnsupportedEncodingException {
        if (i < 1) {
            return null;
        }
        int u = vVar.m6098u();
        String b = m7739b(u);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        vVar.m6123a(bArr, 0, i2);
        int b2 = m7733b(bArr, 0, u);
        String str = new String(bArr, 0, b2, b);
        int a = b2 + m7751a(u);
        return new TextInformationFrame("TXXX", str, m7740a(bArr, a, m7733b(bArr, a, u), b));
    }

    @Nullable
    /* renamed from: f */
    public static UrlLinkFrame m7728f(ParsableByteArray vVar, int i) throws UnsupportedEncodingException {
        if (i < 1) {
            return null;
        }
        int u = vVar.m6098u();
        String b = m7739b(u);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        vVar.m6123a(bArr, 0, i2);
        int b2 = m7733b(bArr, 0, u);
        String str = new String(bArr, 0, b2, b);
        int a = b2 + m7751a(u);
        return new UrlLinkFrame("WXXX", str, m7740a(bArr, a, m7734b(bArr, a), "ISO-8859-1"));
    }

    /* renamed from: g */
    public static int m7727g(ParsableByteArray vVar, int i) {
        byte[] bArr = vVar.f16474a;
        int c = vVar.m6120c();
        while (true) {
            int i2 = c + 1;
            if (i2 >= i) {
                return i;
            }
            if ((bArr[c] & Constants.UNKNOWN) == 255 && bArr[i2] == 0) {
                System.arraycopy(bArr, c + 2, bArr, i2, (i - c) - 2);
                i--;
            }
            c = i2;
        }
    }

    @Override // p067e.p170j.p171a.p172a.p190o0.MetadataDecoder
    @Nullable
    /* renamed from: a */
    public Metadata mo7722a(MetadataInputBuffer cVar) {
        ByteBuffer byteBuffer = cVar.f13668d;
        return m7742a(byteBuffer.array(), byteBuffer.limit());
    }

    public Id3Decoder(@Nullable AbstractC4478a aVar) {
        this.f14835a = aVar;
    }

    @Nullable
    /* renamed from: a */
    public Metadata m7742a(byte[] bArr, int i) {
        ArrayList arrayList = new ArrayList();
        ParsableByteArray vVar = new ParsableByteArray(bArr, i);
        C4479b a = m7748a(vVar);
        if (a == null) {
            return null;
        }
        int c = vVar.m6120c();
        int i2 = a.f14836a == 2 ? 6 : 10;
        int i3 = a.f14838c;
        if (a.f14837b) {
            i3 = m7727g(vVar, a.f14838c);
        }
        vVar.m6117d(c + i3);
        boolean z = false;
        if (!m7745a(vVar, a.f14836a, i2, false)) {
            if (a.f14836a != 4 || !m7745a(vVar, 4, i2, true)) {
                C4646o.m6182d("Id3Decoder", "Failed to validate ID3 tag with majorVersion=" + a.f14836a);
                return null;
            }
            z = true;
        }
        while (vVar.m6129a() >= i2) {
            Id3Frame a2 = m7749a(a.f14836a, vVar, z, i2, this.f14835a);
            if (a2 != null) {
                arrayList.add(a2);
            }
        }
        return new Metadata(arrayList);
    }

    /* renamed from: c */
    public static MlltFrame m7732c(ParsableByteArray vVar, int i) {
        int A = vVar.m6132A();
        int x = vVar.m6095x();
        int x2 = vVar.m6095x();
        int u = vVar.m6098u();
        int u2 = vVar.m6098u();
        ParsableBitArray uVar = new ParsableBitArray();
        uVar.m6146a(vVar);
        int i2 = ((i - 10) * 8) / (u + u2);
        int[] iArr = new int[i2];
        int[] iArr2 = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int a = uVar.m6148a(u);
            int a2 = uVar.m6148a(u2);
            iArr[i3] = a;
            iArr2[i3] = a2;
        }
        return new MlltFrame(A, x, x2, iArr, iArr2);
    }

    /* renamed from: b */
    public static GeobFrame m7737b(ParsableByteArray vVar, int i) throws UnsupportedEncodingException {
        int u = vVar.m6098u();
        String b = m7739b(u);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        vVar.m6123a(bArr, 0, i2);
        int b2 = m7734b(bArr, 0);
        String str = new String(bArr, 0, b2, "ISO-8859-1");
        int i3 = b2 + 1;
        int b3 = m7733b(bArr, i3, u);
        String a = m7740a(bArr, i3, b3, b);
        int a2 = b3 + m7751a(u);
        int b4 = m7733b(bArr, a2, u);
        return new GeobFrame(str, a, m7740a(bArr, a2, b4, b), m7741a(bArr, b4 + m7751a(u), bArr.length));
    }

    @Nullable
    /* renamed from: a */
    public static C4479b m7748a(ParsableByteArray vVar) {
        if (vVar.m6129a() < 10) {
            C4646o.m6182d("Id3Decoder", "Data too short to be an ID3 tag");
            return null;
        }
        int x = vVar.m6095x();
        if (x != f14834b) {
            C4646o.m6182d("Id3Decoder", "Unexpected first three bytes of ID3 tag header: " + x);
            return null;
        }
        int u = vVar.m6098u();
        boolean z = true;
        vVar.m6113f(1);
        int u2 = vVar.m6098u();
        int t = vVar.m6099t();
        if (u == 2) {
            if ((u2 & 64) != 0) {
                C4646o.m6182d("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                return null;
            }
        } else if (u == 3) {
            if ((u2 & 64) != 0) {
                int i = vVar.m6110i();
                vVar.m6113f(i);
                t -= i + 4;
            }
        } else if (u == 4) {
            if ((u2 & 64) != 0) {
                int t2 = vVar.m6099t();
                vVar.m6113f(t2 - 4);
                t -= t2;
            }
            if ((u2 & 16) != 0) {
                t -= 10;
            }
        } else {
            C4646o.m6182d("Id3Decoder", "Skipped ID3 tag with unsupported majorVersion=" + u);
            return null;
        }
        if (u >= 4 || (u2 & 128) == 0) {
            z = false;
        }
        return new C4479b(u, z, t);
    }

    /* renamed from: b */
    public static ChapterTocFrame m7736b(ParsableByteArray vVar, int i, int i2, boolean z, int i3, @Nullable AbstractC4478a aVar) throws UnsupportedEncodingException {
        int c = vVar.m6120c();
        int b = m7734b(vVar.f16474a, c);
        String str = new String(vVar.f16474a, c, b - c, "ISO-8859-1");
        vVar.m6115e(b + 1);
        int u = vVar.m6098u();
        boolean z2 = (u & 2) != 0;
        boolean z3 = (u & 1) != 0;
        int u2 = vVar.m6098u();
        String[] strArr = new String[u2];
        for (int i4 = 0; i4 < u2; i4++) {
            int c2 = vVar.m6120c();
            int b2 = m7734b(vVar.f16474a, c2);
            strArr[i4] = new String(vVar.f16474a, c2, b2 - c2, "ISO-8859-1");
            vVar.m6115e(b2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i5 = c + i;
        while (vVar.m6120c() < i5) {
            Id3Frame a = m7749a(i2, vVar, z, i3, aVar);
            if (a != null) {
                arrayList.add(a);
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
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m7745a(p067e.p170j.p171a.p172a.p219w0.ParsableByteArray r18, int r19, int r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 185
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p067e.p170j.p171a.p172a.p190o0.p192g.Id3Decoder.m7745a(e.j.a.a.w0.v, int, int, boolean):boolean");
    }

    /* renamed from: b */
    public static int m7733b(byte[] bArr, int i, int i2) {
        int b = m7734b(bArr, i);
        if (i2 == 0 || i2 == 3) {
            return b;
        }
        while (b < bArr.length - 1) {
            if (b % 2 == 0 && bArr[b + 1] == 0) {
                return b;
            }
            b = m7734b(bArr, b + 1);
        }
        return bArr.length;
    }

    /* renamed from: b */
    public static int m7734b(byte[] bArr, int i) {
        while (i < bArr.length) {
            if (bArr[i] == 0) {
                return i;
            }
            i++;
        }
        return bArr.length;
    }

    /* JADX WARN: Code restructure failed: missing block: B:132:0x0193, code lost:
        if (r13 == 67) goto L_0x0195;
     */
    @android.support.annotation.Nullable
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.exoplayer2.metadata.id3.Id3Frame m7749a(int r19, p067e.p170j.p171a.p172a.p219w0.ParsableByteArray r20, boolean r21, int r22, @android.support.annotation.Nullable p067e.p170j.p171a.p172a.p190o0.p192g.Id3Decoder.AbstractC4478a r23) {
        /*
            Method dump skipped, instructions count: 565
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p067e.p170j.p171a.p172a.p190o0.p192g.Id3Decoder.m7749a(int, e.j.a.a.w0.v, boolean, int, e.j.a.a.o0.g.b$a):com.google.android.exoplayer2.metadata.id3.Id3Frame");
    }

    /* renamed from: a */
    public static ApicFrame m7746a(ParsableByteArray vVar, int i, int i2) throws UnsupportedEncodingException {
        int i3;
        String str;
        int u = vVar.m6098u();
        String b = m7739b(u);
        int i4 = i - 1;
        byte[] bArr = new byte[i4];
        vVar.m6123a(bArr, 0, i4);
        if (i2 == 2) {
            str = "image/" + C4643i0.m6219j(new String(bArr, 0, 3, "ISO-8859-1"));
            if ("image/jpg".equals(str)) {
                str = "image/jpeg";
            }
            i3 = 2;
        } else {
            i3 = m7734b(bArr, 0);
            String j = C4643i0.m6219j(new String(bArr, 0, i3, "ISO-8859-1"));
            if (j.indexOf(47) == -1) {
                str = "image/" + j;
            } else {
                str = j;
            }
        }
        int i5 = bArr[i3 + 1] & Constants.UNKNOWN;
        int i6 = i3 + 2;
        int b2 = m7733b(bArr, i6, u);
        return new ApicFrame(str, new String(bArr, i6, b2 - i6, b), i5, m7741a(bArr, b2 + m7751a(u), bArr.length));
    }

    @Nullable
    /* renamed from: a */
    public static CommentFrame m7747a(ParsableByteArray vVar, int i) throws UnsupportedEncodingException {
        if (i < 4) {
            return null;
        }
        int u = vVar.m6098u();
        String b = m7739b(u);
        byte[] bArr = new byte[3];
        vVar.m6123a(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i2 = i - 4;
        byte[] bArr2 = new byte[i2];
        vVar.m6123a(bArr2, 0, i2);
        int b2 = m7733b(bArr2, 0, u);
        String str2 = new String(bArr2, 0, b2, b);
        int a = b2 + m7751a(u);
        return new CommentFrame(str, str2, m7740a(bArr2, a, m7733b(bArr2, a, u), b));
    }

    /* renamed from: a */
    public static ChapterFrame m7744a(ParsableByteArray vVar, int i, int i2, boolean z, int i3, @Nullable AbstractC4478a aVar) throws UnsupportedEncodingException {
        int c = vVar.m6120c();
        int b = m7734b(vVar.f16474a, c);
        String str = new String(vVar.f16474a, c, b - c, "ISO-8859-1");
        vVar.m6115e(b + 1);
        int i4 = vVar.m6110i();
        int i5 = vVar.m6110i();
        long w = vVar.m6096w();
        long j = w == 4294967295L ? -1L : w;
        long w2 = vVar.m6096w();
        long j2 = w2 == 4294967295L ? -1L : w2;
        ArrayList arrayList = new ArrayList();
        int i6 = c + i;
        while (vVar.m6120c() < i6) {
            Id3Frame a = m7749a(i2, vVar, z, i3, aVar);
            if (a != null) {
                arrayList.add(a);
            }
        }
        Id3Frame[] id3FrameArr = new Id3Frame[arrayList.size()];
        arrayList.toArray(id3FrameArr);
        return new ChapterFrame(str, i4, i5, j, j2, id3FrameArr);
    }

    /* renamed from: a */
    public static BinaryFrame m7743a(ParsableByteArray vVar, int i, String str) {
        byte[] bArr = new byte[i];
        vVar.m6123a(bArr, 0, i);
        return new BinaryFrame(str, bArr);
    }

    /* renamed from: a */
    public static String m7750a(int i, int i2, int i3, int i4, int i5) {
        return i == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
    }

    /* renamed from: a */
    public static byte[] m7741a(byte[] bArr, int i, int i2) {
        if (i2 <= i) {
            return C4643i0.f16428f;
        }
        return Arrays.copyOfRange(bArr, i, i2);
    }

    /* renamed from: a */
    public static String m7740a(byte[] bArr, int i, int i2, String str) throws UnsupportedEncodingException {
        return (i2 <= i || i2 > bArr.length) ? "" : new String(bArr, i, i2 - i, str);
    }
}
