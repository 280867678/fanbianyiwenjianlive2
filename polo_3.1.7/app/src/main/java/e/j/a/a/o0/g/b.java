package e.j.a.a.o0.g;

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
import e.j.a.a.o0.c;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.o;
import e.j.a.a.w0.u;
import e.j.a.a.w0.v;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* compiled from: Id3Decoder.java */
/* loaded from: classes.dex */
public final class b implements e.j.a.a.o0.a {

    /* renamed from: b  reason: collision with root package name */
    public static final int f9803b = i0.b("ID3");
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    public final a f9804a;

    /* compiled from: Id3Decoder.java */
    /* loaded from: classes.dex */
    public interface a {
        boolean a(int i2, int i3, int i4, int i5, int i6);
    }

    /* compiled from: Id3Decoder.java */
    /* renamed from: e.j.a.a.o0.g.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0096b {

        /* renamed from: a  reason: collision with root package name */
        public final int f9805a;

        /* renamed from: b  reason: collision with root package name */
        public final boolean f9806b;

        /* renamed from: c  reason: collision with root package name */
        public final int f9807c;

        public C0096b(int i2, boolean z, int i3) {
            this.f9805a = i2;
            this.f9806b = z;
            this.f9807c = i3;
        }
    }

    static {
        e.j.a.a.o0.g.a aVar = e.j.a.a.o0.g.a.f9802a;
    }

    public b() {
        this(null);
    }

    public static int a(int i2) {
        return (i2 == 0 || i2 == 3) ? 1 : 2;
    }

    @Nullable
    public static TextInformationFrame b(v vVar, int i2, String str) throws UnsupportedEncodingException {
        if (i2 < 1) {
            return null;
        }
        int u = vVar.u();
        String b2 = b(u);
        int i3 = i2 - 1;
        byte[] bArr = new byte[i3];
        vVar.a(bArr, 0, i3);
        return new TextInformationFrame(str, null, new String(bArr, 0, b(bArr, 0, u), b2));
    }

    public static String b(int i2) {
        return i2 != 1 ? i2 != 2 ? i2 != 3 ? "ISO-8859-1" : "UTF-8" : "UTF-16BE" : "UTF-16";
    }

    public static /* synthetic */ boolean b(int i2, int i3, int i4, int i5, int i6) {
        return false;
    }

    public static UrlLinkFrame c(v vVar, int i2, String str) throws UnsupportedEncodingException {
        byte[] bArr = new byte[i2];
        vVar.a(bArr, 0, i2);
        return new UrlLinkFrame(str, null, new String(bArr, 0, b(bArr, 0), "ISO-8859-1"));
    }

    public static PrivFrame d(v vVar, int i2) throws UnsupportedEncodingException {
        byte[] bArr = new byte[i2];
        vVar.a(bArr, 0, i2);
        int b2 = b(bArr, 0);
        return new PrivFrame(new String(bArr, 0, b2, "ISO-8859-1"), a(bArr, b2 + 1, bArr.length));
    }

    @Nullable
    public static TextInformationFrame e(v vVar, int i2) throws UnsupportedEncodingException {
        if (i2 < 1) {
            return null;
        }
        int u = vVar.u();
        String b2 = b(u);
        int i3 = i2 - 1;
        byte[] bArr = new byte[i3];
        vVar.a(bArr, 0, i3);
        int b3 = b(bArr, 0, u);
        String str = new String(bArr, 0, b3, b2);
        int a2 = b3 + a(u);
        return new TextInformationFrame("TXXX", str, a(bArr, a2, b(bArr, a2, u), b2));
    }

    @Nullable
    public static UrlLinkFrame f(v vVar, int i2) throws UnsupportedEncodingException {
        if (i2 < 1) {
            return null;
        }
        int u = vVar.u();
        String b2 = b(u);
        int i3 = i2 - 1;
        byte[] bArr = new byte[i3];
        vVar.a(bArr, 0, i3);
        int b3 = b(bArr, 0, u);
        String str = new String(bArr, 0, b3, b2);
        int a2 = b3 + a(u);
        return new UrlLinkFrame("WXXX", str, a(bArr, a2, b(bArr, a2), "ISO-8859-1"));
    }

    public static int g(v vVar, int i2) {
        byte[] bArr = vVar.f10906a;
        int c2 = vVar.c();
        while (true) {
            int i3 = c2 + 1;
            if (i3 >= i2) {
                return i2;
            }
            if ((bArr[c2] & Constants.UNKNOWN) == 255 && bArr[i3] == 0) {
                System.arraycopy(bArr, c2 + 2, bArr, i3, (i2 - c2) - 2);
                i2--;
            }
            c2 = i3;
        }
    }

    @Override // e.j.a.a.o0.a
    @Nullable
    public Metadata a(c cVar) {
        ByteBuffer byteBuffer = cVar.f9096d;
        return a(byteBuffer.array(), byteBuffer.limit());
    }

    public b(@Nullable a aVar) {
        this.f9804a = aVar;
    }

    @Nullable
    public Metadata a(byte[] bArr, int i2) {
        ArrayList arrayList = new ArrayList();
        v vVar = new v(bArr, i2);
        C0096b a2 = a(vVar);
        if (a2 == null) {
            return null;
        }
        int c2 = vVar.c();
        int i3 = a2.f9805a == 2 ? 6 : 10;
        int i4 = a2.f9807c;
        if (a2.f9806b) {
            i4 = g(vVar, a2.f9807c);
        }
        vVar.d(c2 + i4);
        boolean z = false;
        if (!a(vVar, a2.f9805a, i3, false)) {
            if (a2.f9805a != 4 || !a(vVar, 4, i3, true)) {
                o.d("Id3Decoder", "Failed to validate ID3 tag with majorVersion=" + a2.f9805a);
                return null;
            }
            z = true;
        }
        while (vVar.a() >= i3) {
            Id3Frame a3 = a(a2.f9805a, vVar, z, i3, this.f9804a);
            if (a3 != null) {
                arrayList.add(a3);
            }
        }
        return new Metadata(arrayList);
    }

    public static MlltFrame c(v vVar, int i2) {
        int A = vVar.A();
        int x = vVar.x();
        int x2 = vVar.x();
        int u = vVar.u();
        int u2 = vVar.u();
        u uVar = new u();
        uVar.a(vVar);
        int i3 = ((i2 - 10) * 8) / (u + u2);
        int[] iArr = new int[i3];
        int[] iArr2 = new int[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            int a2 = uVar.a(u);
            int a3 = uVar.a(u2);
            iArr[i4] = a2;
            iArr2[i4] = a3;
        }
        return new MlltFrame(A, x, x2, iArr, iArr2);
    }

    public static GeobFrame b(v vVar, int i2) throws UnsupportedEncodingException {
        int u = vVar.u();
        String b2 = b(u);
        int i3 = i2 - 1;
        byte[] bArr = new byte[i3];
        vVar.a(bArr, 0, i3);
        int b3 = b(bArr, 0);
        String str = new String(bArr, 0, b3, "ISO-8859-1");
        int i4 = b3 + 1;
        int b4 = b(bArr, i4, u);
        String a2 = a(bArr, i4, b4, b2);
        int a3 = b4 + a(u);
        int b5 = b(bArr, a3, u);
        return new GeobFrame(str, a2, a(bArr, a3, b5, b2), a(bArr, b5 + a(u), bArr.length));
    }

    @Nullable
    public static C0096b a(v vVar) {
        if (vVar.a() < 10) {
            o.d("Id3Decoder", "Data too short to be an ID3 tag");
            return null;
        }
        int x = vVar.x();
        if (x != f9803b) {
            o.d("Id3Decoder", "Unexpected first three bytes of ID3 tag header: " + x);
            return null;
        }
        int u = vVar.u();
        boolean z = true;
        vVar.f(1);
        int u2 = vVar.u();
        int t = vVar.t();
        if (u == 2) {
            if ((u2 & 64) != 0) {
                o.d("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                return null;
            }
        } else if (u == 3) {
            if ((u2 & 64) != 0) {
                int i2 = vVar.i();
                vVar.f(i2);
                t -= i2 + 4;
            }
        } else if (u == 4) {
            if ((u2 & 64) != 0) {
                int t2 = vVar.t();
                vVar.f(t2 - 4);
                t -= t2;
            }
            if ((u2 & 16) != 0) {
                t -= 10;
            }
        } else {
            o.d("Id3Decoder", "Skipped ID3 tag with unsupported majorVersion=" + u);
            return null;
        }
        if (u >= 4 || (u2 & 128) == 0) {
            z = false;
        }
        return new C0096b(u, z, t);
    }

    public static ChapterTocFrame b(v vVar, int i2, int i3, boolean z, int i4, @Nullable a aVar) throws UnsupportedEncodingException {
        int c2 = vVar.c();
        int b2 = b(vVar.f10906a, c2);
        String str = new String(vVar.f10906a, c2, b2 - c2, "ISO-8859-1");
        vVar.e(b2 + 1);
        int u = vVar.u();
        boolean z2 = (u & 2) != 0;
        boolean z3 = (u & 1) != 0;
        int u2 = vVar.u();
        String[] strArr = new String[u2];
        for (int i5 = 0; i5 < u2; i5++) {
            int c3 = vVar.c();
            int b3 = b(vVar.f10906a, c3);
            strArr[i5] = new String(vVar.f10906a, c3, b3 - c3, "ISO-8859-1");
            vVar.e(b3 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i6 = c2 + i2;
        while (vVar.c() < i6) {
            Id3Frame a2 = a(i3, vVar, z, i4, aVar);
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
    public static boolean a(e.j.a.a.w0.v r18, int r19, int r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 185
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j.a.a.o0.g.b.a(e.j.a.a.w0.v, int, int, boolean):boolean");
    }

    public static int b(byte[] bArr, int i2, int i3) {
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

    public static int b(byte[] bArr, int i2) {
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
    @android.support.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.exoplayer2.metadata.id3.Id3Frame a(int r19, e.j.a.a.w0.v r20, boolean r21, int r22, @android.support.annotation.Nullable e.j.a.a.o0.g.b.a r23) {
        /*
            Method dump skipped, instructions count: 565
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j.a.a.o0.g.b.a(int, e.j.a.a.w0.v, boolean, int, e.j.a.a.o0.g.b$a):com.google.android.exoplayer2.metadata.id3.Id3Frame");
    }

    public static ApicFrame a(v vVar, int i2, int i3) throws UnsupportedEncodingException {
        int i4;
        String str;
        int u = vVar.u();
        String b2 = b(u);
        int i5 = i2 - 1;
        byte[] bArr = new byte[i5];
        vVar.a(bArr, 0, i5);
        if (i3 == 2) {
            str = "image/" + i0.j(new String(bArr, 0, 3, "ISO-8859-1"));
            if ("image/jpg".equals(str)) {
                str = "image/jpeg";
            }
            i4 = 2;
        } else {
            i4 = b(bArr, 0);
            String j = i0.j(new String(bArr, 0, i4, "ISO-8859-1"));
            if (j.indexOf(47) == -1) {
                str = "image/" + j;
            } else {
                str = j;
            }
        }
        int i6 = bArr[i4 + 1] & Constants.UNKNOWN;
        int i7 = i4 + 2;
        int b3 = b(bArr, i7, u);
        return new ApicFrame(str, new String(bArr, i7, b3 - i7, b2), i6, a(bArr, b3 + a(u), bArr.length));
    }

    @Nullable
    public static CommentFrame a(v vVar, int i2) throws UnsupportedEncodingException {
        if (i2 < 4) {
            return null;
        }
        int u = vVar.u();
        String b2 = b(u);
        byte[] bArr = new byte[3];
        vVar.a(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i3 = i2 - 4;
        byte[] bArr2 = new byte[i3];
        vVar.a(bArr2, 0, i3);
        int b3 = b(bArr2, 0, u);
        String str2 = new String(bArr2, 0, b3, b2);
        int a2 = b3 + a(u);
        return new CommentFrame(str, str2, a(bArr2, a2, b(bArr2, a2, u), b2));
    }

    public static ChapterFrame a(v vVar, int i2, int i3, boolean z, int i4, @Nullable a aVar) throws UnsupportedEncodingException {
        int c2 = vVar.c();
        int b2 = b(vVar.f10906a, c2);
        String str = new String(vVar.f10906a, c2, b2 - c2, "ISO-8859-1");
        vVar.e(b2 + 1);
        int i5 = vVar.i();
        int i6 = vVar.i();
        long w = vVar.w();
        long j = w == 4294967295L ? -1L : w;
        long w2 = vVar.w();
        long j2 = w2 == 4294967295L ? -1L : w2;
        ArrayList arrayList = new ArrayList();
        int i7 = c2 + i2;
        while (vVar.c() < i7) {
            Id3Frame a2 = a(i3, vVar, z, i4, aVar);
            if (a2 != null) {
                arrayList.add(a2);
            }
        }
        Id3Frame[] id3FrameArr = new Id3Frame[arrayList.size()];
        arrayList.toArray(id3FrameArr);
        return new ChapterFrame(str, i5, i6, j, j2, id3FrameArr);
    }

    public static BinaryFrame a(v vVar, int i2, String str) {
        byte[] bArr = new byte[i2];
        vVar.a(bArr, 0, i2);
        return new BinaryFrame(str, bArr);
    }

    public static String a(int i2, int i3, int i4, int i5, int i6) {
        return i2 == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6));
    }

    public static byte[] a(byte[] bArr, int i2, int i3) {
        if (i3 <= i2) {
            return i0.f10865f;
        }
        return Arrays.copyOfRange(bArr, i2, i3);
    }

    public static String a(byte[] bArr, int i2, int i3, String str) throws UnsupportedEncodingException {
        return (i3 <= i2 || i3 > bArr.length) ? "" : new String(bArr, i2, i3 - i2, str);
    }
}
