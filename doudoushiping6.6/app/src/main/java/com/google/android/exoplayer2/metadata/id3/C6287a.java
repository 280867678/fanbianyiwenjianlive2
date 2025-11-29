package com.google.android.exoplayer2.metadata.id3;

import android.util.Log;
import com.google.android.exoplayer2.metadata.AbstractC6267a;
import com.google.android.exoplayer2.metadata.C6270c;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6836r;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import org.eclipse.jetty.util.C20975u;
import org.fourthline.cling.support.model.dlna.DLNAProfiles;

/* renamed from: com.google.android.exoplayer2.metadata.id3.a */
/* loaded from: classes4.dex */
public final class C6287a implements AbstractC6267a {

    /* renamed from: a */
    public static final AbstractC6289a f19612a = new AbstractC6289a() { // from class: com.google.android.exoplayer2.metadata.id3.a.1
        @Override // com.google.android.exoplayer2.metadata.id3.C6287a.AbstractC6289a
        /* renamed from: a */
        public boolean mo49882a(int i, int i2, int i3, int i4, int i5) {
            return false;
        }
    };

    /* renamed from: b */
    public static final int f19613b = C6812ad.m47729h("ID3");

    /* renamed from: c */
    public static final int f19614c = 10;

    /* renamed from: d */
    private static final String f19615d = "Id3Decoder";

    /* renamed from: e */
    private static final int f19616e = 128;

    /* renamed from: f */
    private static final int f19617f = 64;

    /* renamed from: g */
    private static final int f19618g = 32;

    /* renamed from: h */
    private static final int f19619h = 8;

    /* renamed from: i */
    private static final int f19620i = 4;

    /* renamed from: j */
    private static final int f19621j = 64;

    /* renamed from: k */
    private static final int f19622k = 2;

    /* renamed from: l */
    private static final int f19623l = 1;

    /* renamed from: m */
    private static final int f19624m = 0;

    /* renamed from: n */
    private static final int f19625n = 1;

    /* renamed from: o */
    private static final int f19626o = 2;

    /* renamed from: p */
    private static final int f19627p = 3;

    /* renamed from: q */
    private final AbstractC6289a f19628q;

    /* renamed from: com.google.android.exoplayer2.metadata.id3.a$a */
    /* loaded from: classes4.dex */
    public interface AbstractC6289a {
        /* renamed from: a */
        boolean mo49882a(int i, int i2, int i3, int i4, int i5);
    }

    /* renamed from: a */
    private static String m49905a(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? C20975u.f65395d : "UTF-8" : "UTF-16BE" : "UTF-16" : C20975u.f65395d;
    }

    /* renamed from: b */
    private static int m49893b(int i) {
        return (i == 0 || i == 3) ? 1 : 2;
    }

    public C6287a() {
        this(null);
    }

    public C6287a(AbstractC6289a aVar) {
        this.f19628q = aVar;
    }

    @Override // com.google.android.exoplayer2.metadata.AbstractC6267a
    /* renamed from: a */
    public Metadata mo49851a(C6270c cVar) {
        ByteBuffer byteBuffer = cVar.f17825e;
        return m49896a(byteBuffer.array(), byteBuffer.limit());
    }

    /* renamed from: a */
    public Metadata m49896a(byte[] bArr, int i) {
        ArrayList arrayList = new ArrayList();
        C6836r rVar = new C6836r(bArr, i);
        C6290b a = m49902a(rVar);
        if (a == null) {
            return null;
        }
        int d = rVar.m47595d();
        int i2 = a.f19629a == 2 ? 6 : 10;
        int i3 = a.f19631c;
        if (a.f19630b) {
            i3 = m49883f(rVar, a.f19631c);
        }
        rVar.m47598b(d + i3);
        boolean z = false;
        if (!m49899a(rVar, a.f19629a, i2, false)) {
            if (a.f19629a != 4 || !m49899a(rVar, 4, i2, true)) {
                Log.w(f19615d, "Failed to validate ID3 tag with majorVersion=" + a.f19629a);
                return null;
            }
            z = true;
        }
        while (rVar.m47599b() >= i2) {
            Id3Frame a2 = m49903a(a.f19629a, rVar, z, i2, this.f19628q);
            if (a2 != null) {
                arrayList.add(a2);
            }
        }
        return new Metadata(arrayList);
    }

    /* renamed from: a */
    private static C6290b m49902a(C6836r rVar) {
        if (rVar.m47599b() < 10) {
            Log.w(f19615d, "Data too short to be an ID3 tag");
            return null;
        }
        int m = rVar.m47583m();
        if (m != f19613b) {
            Log.w(f19615d, "Unexpected first three bytes of ID3 tag header: " + m);
            return null;
        }
        int h = rVar.m47588h();
        boolean z = true;
        rVar.m47594d(1);
        int h2 = rVar.m47588h();
        int x = rVar.m47572x();
        if (h == 2) {
            if ((h2 & 64) != 0) {
                Log.w(f19615d, "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                return null;
            }
        } else if (h == 3) {
            if ((h2 & 64) != 0) {
                int s = rVar.m47577s();
                rVar.m47594d(s);
                x -= s + 4;
            }
        } else if (h == 4) {
            if ((h2 & 64) != 0) {
                int x2 = rVar.m47572x();
                rVar.m47594d(x2 - 4);
                x -= x2;
            }
            if ((h2 & 16) != 0) {
                x -= 10;
            }
        } else {
            Log.w(f19615d, "Skipped ID3 tag with unsupported majorVersion=" + h);
            return null;
        }
        if (h >= 4 || (h2 & 128) == 0) {
            z = false;
        }
        return new C6290b(h, z, x);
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
    private static boolean m49899a(com.google.android.exoplayer2.util.C6836r r18, int r19, int r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 185
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.metadata.id3.C6287a.m49899a(com.google.android.exoplayer2.util.r, int, int, boolean):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:132:0x0193, code lost:
        if (r13 == 67) goto L133;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.google.android.exoplayer2.metadata.id3.Id3Frame m49903a(int r19, com.google.android.exoplayer2.util.C6836r r20, boolean r21, int r22, com.google.android.exoplayer2.metadata.id3.C6287a.AbstractC6289a r23) {
        /*
            Method dump skipped, instructions count: 549
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.metadata.id3.C6287a.m49903a(int, com.google.android.exoplayer2.util.r, boolean, int, com.google.android.exoplayer2.metadata.id3.a$a):com.google.android.exoplayer2.metadata.id3.Id3Frame");
    }

    /* renamed from: a */
    private static TextInformationFrame m49901a(C6836r rVar, int i) throws UnsupportedEncodingException {
        if (i < 1) {
            return null;
        }
        int h = rVar.m47588h();
        String a = m49905a(h);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        rVar.m47600a(bArr, 0, i2);
        int a2 = m49895a(bArr, 0, h);
        String str = new String(bArr, 0, a2, a);
        int b = a2 + m49893b(h);
        return new TextInformationFrame("TXXX", str, m49894a(bArr, b, m49895a(bArr, b, h), a));
    }

    /* renamed from: a */
    private static TextInformationFrame m49897a(C6836r rVar, int i, String str) throws UnsupportedEncodingException {
        if (i < 1) {
            return null;
        }
        int h = rVar.m47588h();
        String a = m49905a(h);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        rVar.m47600a(bArr, 0, i2);
        return new TextInformationFrame(str, null, new String(bArr, 0, m49895a(bArr, 0, h), a));
    }

    /* renamed from: b */
    private static UrlLinkFrame m49892b(C6836r rVar, int i) throws UnsupportedEncodingException {
        if (i < 1) {
            return null;
        }
        int h = rVar.m47588h();
        String a = m49905a(h);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        rVar.m47600a(bArr, 0, i2);
        int a2 = m49895a(bArr, 0, h);
        String str = new String(bArr, 0, a2, a);
        int b = a2 + m49893b(h);
        return new UrlLinkFrame("WXXX", str, m49894a(bArr, b, m49889b(bArr, b), C20975u.f65395d));
    }

    /* renamed from: b */
    private static UrlLinkFrame m49890b(C6836r rVar, int i, String str) throws UnsupportedEncodingException {
        byte[] bArr = new byte[i];
        rVar.m47600a(bArr, 0, i);
        return new UrlLinkFrame(str, null, new String(bArr, 0, m49889b(bArr, 0), C20975u.f65395d));
    }

    /* renamed from: c */
    private static PrivFrame m49887c(C6836r rVar, int i) throws UnsupportedEncodingException {
        byte[] bArr = new byte[i];
        rVar.m47600a(bArr, 0, i);
        int b = m49889b(bArr, 0);
        return new PrivFrame(new String(bArr, 0, b, C20975u.f65395d), m49888b(bArr, b + 1, bArr.length));
    }

    /* renamed from: d */
    private static GeobFrame m49885d(C6836r rVar, int i) throws UnsupportedEncodingException {
        int h = rVar.m47588h();
        String a = m49905a(h);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        rVar.m47600a(bArr, 0, i2);
        int b = m49889b(bArr, 0);
        String str = new String(bArr, 0, b, C20975u.f65395d);
        int i3 = b + 1;
        int a2 = m49895a(bArr, i3, h);
        String a3 = m49894a(bArr, i3, a2, a);
        int b2 = a2 + m49893b(h);
        int a4 = m49895a(bArr, b2, h);
        return new GeobFrame(str, a3, m49894a(bArr, b2, a4, a), m49888b(bArr, a4 + m49893b(h), bArr.length));
    }

    /* renamed from: a */
    private static ApicFrame m49900a(C6836r rVar, int i, int i2) throws UnsupportedEncodingException {
        int i3;
        String str;
        int h = rVar.m47588h();
        String a = m49905a(h);
        int i4 = i - 1;
        byte[] bArr = new byte[i4];
        rVar.m47600a(bArr, 0, i4);
        if (i2 == 2) {
            str = "image/" + C6812ad.m47737d(new String(bArr, 0, 3, C20975u.f65395d));
            if ("image/jpg".equals(str)) {
                str = DLNAProfiles.DLNAMimeTypes.MIME_IMAGE_JPEG;
            }
            i3 = 2;
        } else {
            i3 = m49889b(bArr, 0);
            String d = C6812ad.m47737d(new String(bArr, 0, i3, C20975u.f65395d));
            if (d.indexOf(47) == -1) {
                str = "image/" + d;
            } else {
                str = d;
            }
        }
        int i5 = i3 + 2;
        int a2 = m49895a(bArr, i5, h);
        return new ApicFrame(str, new String(bArr, i5, a2 - i5, a), bArr[i3 + 1] & 255, m49888b(bArr, a2 + m49893b(h), bArr.length));
    }

    /* renamed from: e */
    private static CommentFrame m49884e(C6836r rVar, int i) throws UnsupportedEncodingException {
        if (i < 4) {
            return null;
        }
        int h = rVar.m47588h();
        String a = m49905a(h);
        byte[] bArr = new byte[3];
        rVar.m47600a(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i2 = i - 4;
        byte[] bArr2 = new byte[i2];
        rVar.m47600a(bArr2, 0, i2);
        int a2 = m49895a(bArr2, 0, h);
        String str2 = new String(bArr2, 0, a2, a);
        int b = a2 + m49893b(h);
        return new CommentFrame(str, str2, m49894a(bArr2, b, m49895a(bArr2, b, h), a));
    }

    /* renamed from: a */
    private static ChapterFrame m49898a(C6836r rVar, int i, int i2, boolean z, int i3, AbstractC6289a aVar) throws UnsupportedEncodingException {
        int d = rVar.m47595d();
        int b = m49889b(rVar.f22633a, d);
        String str = new String(rVar.f22633a, d, b - d, C20975u.f65395d);
        rVar.m47596c(b + 1);
        int s = rVar.m47577s();
        int s2 = rVar.m47577s();
        long q = rVar.m47579q();
        long j = q == 4294967295L ? -1L : q;
        long q2 = rVar.m47579q();
        long j2 = q2 == 4294967295L ? -1L : q2;
        ArrayList arrayList = new ArrayList();
        int i4 = d + i;
        while (rVar.m47595d() < i4) {
            Id3Frame a = m49903a(i2, rVar, z, i3, aVar);
            if (a != null) {
                arrayList.add(a);
            }
        }
        Id3Frame[] id3FrameArr = new Id3Frame[arrayList.size()];
        arrayList.toArray(id3FrameArr);
        return new ChapterFrame(str, s, s2, j, j2, id3FrameArr);
    }

    /* renamed from: b */
    private static ChapterTocFrame m49891b(C6836r rVar, int i, int i2, boolean z, int i3, AbstractC6289a aVar) throws UnsupportedEncodingException {
        int d = rVar.m47595d();
        int b = m49889b(rVar.f22633a, d);
        String str = new String(rVar.f22633a, d, b - d, C20975u.f65395d);
        rVar.m47596c(b + 1);
        int h = rVar.m47588h();
        boolean z2 = (h & 2) != 0;
        boolean z3 = (h & 1) != 0;
        int h2 = rVar.m47588h();
        String[] strArr = new String[h2];
        for (int i4 = 0; i4 < h2; i4++) {
            int d2 = rVar.m47595d();
            int b2 = m49889b(rVar.f22633a, d2);
            strArr[i4] = new String(rVar.f22633a, d2, b2 - d2, C20975u.f65395d);
            rVar.m47596c(b2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i5 = d + i;
        while (rVar.m47595d() < i5) {
            Id3Frame a = m49903a(i2, rVar, z, i3, aVar);
            if (a != null) {
                arrayList.add(a);
            }
        }
        Id3Frame[] id3FrameArr = new Id3Frame[arrayList.size()];
        arrayList.toArray(id3FrameArr);
        return new ChapterTocFrame(str, z2, z3, strArr, id3FrameArr);
    }

    /* renamed from: c */
    private static BinaryFrame m49886c(C6836r rVar, int i, String str) {
        byte[] bArr = new byte[i];
        rVar.m47600a(bArr, 0, i);
        return new BinaryFrame(str, bArr);
    }

    /* renamed from: f */
    private static int m49883f(C6836r rVar, int i) {
        byte[] bArr = rVar.f22633a;
        int d = rVar.m47595d();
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
    private static String m49904a(int i, int i2, int i3, int i4, int i5) {
        return i == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
    }

    /* renamed from: a */
    private static int m49895a(byte[] bArr, int i, int i2) {
        int b = m49889b(bArr, i);
        if (i2 == 0 || i2 == 3) {
            return b;
        }
        while (b < bArr.length - 1) {
            if (b % 2 == 0 && bArr[b + 1] == 0) {
                return b;
            }
            b = m49889b(bArr, b + 1);
        }
        return bArr.length;
    }

    /* renamed from: b */
    private static int m49889b(byte[] bArr, int i) {
        while (i < bArr.length) {
            if (bArr[i] == 0) {
                return i;
            }
            i++;
        }
        return bArr.length;
    }

    /* renamed from: b */
    private static byte[] m49888b(byte[] bArr, int i, int i2) {
        if (i2 <= i) {
            return new byte[0];
        }
        return Arrays.copyOfRange(bArr, i, i2);
    }

    /* renamed from: a */
    private static String m49894a(byte[] bArr, int i, int i2, String str) throws UnsupportedEncodingException {
        return (i2 <= i || i2 > bArr.length) ? "" : new String(bArr, i, i2 - i, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.metadata.id3.a$b */
    /* loaded from: classes4.dex */
    public static final class C6290b {

        /* renamed from: a */
        private final int f19629a;

        /* renamed from: b */
        private final boolean f19630b;

        /* renamed from: c */
        private final int f19631c;

        public C6290b(int i, boolean z, int i2) {
            this.f19629a = i;
            this.f19630b = z;
            this.f19631c = i2;
        }
    }
}
