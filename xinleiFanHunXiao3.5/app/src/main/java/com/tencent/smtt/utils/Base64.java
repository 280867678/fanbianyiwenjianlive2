package com.tencent.smtt.utils;

import com.facebook.stetho.dumpapp.Framer;
import java.io.UnsupportedEncodingException;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* loaded from: classes9.dex */
public class Base64 {

    /* renamed from: a */
    static final /* synthetic */ boolean f3951a = !Base64.class.desiredAssertionStatus();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.smtt.utils.Base64$a */
    /* loaded from: classes9.dex */
    public static abstract class AbstractC8617a {

        /* renamed from: a */
        public byte[] f3952a;

        /* renamed from: b */
        public int f3953b;

        AbstractC8617a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.smtt.utils.Base64$b */
    /* loaded from: classes9.dex */
    public static class C8618b extends AbstractC8617a {

        /* renamed from: g */
        static final /* synthetic */ boolean f3954g = !Base64.class.desiredAssertionStatus();

        /* renamed from: h */
        private static final byte[] f3955h = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, TarConstants.LF_GNUTYPE_LONGLINK, TarConstants.LF_GNUTYPE_LONGNAME, 77, 78, 79, 80, 81, 82, TarConstants.LF_GNUTYPE_SPARSE, 84, 85, 86, 87, TarConstants.LF_PAX_EXTENDED_HEADER_UC, 89, 90, 97, 98, 99, 100, 101, 102, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, TarConstants.LF_NORMAL, 49, 50, TarConstants.LF_CHR, TarConstants.LF_BLK, TarConstants.LF_DIR, TarConstants.LF_FIFO, TarConstants.LF_CONTIG, 56, 57, 43, 47};

        /* renamed from: i */
        private static final byte[] f3956i = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, TarConstants.LF_GNUTYPE_LONGLINK, TarConstants.LF_GNUTYPE_LONGNAME, 77, 78, 79, 80, 81, 82, TarConstants.LF_GNUTYPE_SPARSE, 84, 85, 86, 87, TarConstants.LF_PAX_EXTENDED_HEADER_UC, 89, 90, 97, 98, 99, 100, 101, 102, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, TarConstants.LF_NORMAL, 49, 50, TarConstants.LF_CHR, TarConstants.LF_BLK, TarConstants.LF_DIR, TarConstants.LF_FIFO, TarConstants.LF_CONTIG, 56, 57, Framer.STDIN_FRAME_PREFIX, Framer.STDIN_REQUEST_FRAME_PREFIX};

        /* renamed from: c */
        int f3957c;

        /* renamed from: d */
        public final boolean f3958d;

        /* renamed from: e */
        public final boolean f3959e;

        /* renamed from: f */
        public final boolean f3960f;

        /* renamed from: j */
        private final byte[] f3961j;

        /* renamed from: k */
        private int f3962k;

        /* renamed from: l */
        private final byte[] f3963l;

        public C8618b(int i, byte[] bArr) {
            this.f3952a = bArr;
            boolean z = true;
            this.f3958d = (i & 1) == 0;
            this.f3959e = (i & 2) == 0;
            this.f3960f = (i & 4) == 0 ? false : z;
            this.f3963l = (i & 8) == 0 ? f3955h : f3956i;
            this.f3961j = new byte[2];
            this.f3957c = 0;
            this.f3962k = this.f3959e ? 19 : -1;
        }

        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:56)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:30)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:18)
            */
        /* JADX WARN: Removed duplicated region for block: B:101:0x00e9 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0097  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00e1 -> B:22:0x008d). Please submit an issue!!! */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean m449a(byte[] r18, int r19, int r20, boolean r21) {
            /*
                Method dump skipped, instructions count: 528
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.Base64.C8618b.m449a(byte[], int, int, boolean):boolean");
        }
    }

    private Base64() {
    }

    /* renamed from: a */
    public static byte[] m451a(byte[] bArr, int i) {
        return m450a(bArr, 0, bArr.length, i);
    }

    /* renamed from: a */
    public static byte[] m450a(byte[] bArr, int i, int i2, int i3) {
        C8618b bVar = new C8618b(i3, null);
        int i4 = (i2 / 3) * 4;
        int i5 = 2;
        if (!bVar.f3958d) {
            int i6 = i2 % 3;
            if (i6 != 0) {
                if (i6 == 1) {
                    i4 += 2;
                } else if (i6 == 2) {
                    i4 += 3;
                }
            }
        } else if (i2 % 3 > 0) {
            i4 += 4;
        }
        if (bVar.f3959e && i2 > 0) {
            int i7 = ((i2 - 1) / 57) + 1;
            if (!bVar.f3960f) {
                i5 = 1;
            }
            i4 += i7 * i5;
        }
        bVar.f3952a = new byte[i4];
        bVar.m449a(bArr, i, i2, true);
        if (f3951a || bVar.f3953b == i4) {
            return bVar.f3952a;
        }
        throw new AssertionError();
    }

    public static String encodeToString(byte[] bArr, int i) {
        try {
            return new String(m451a(bArr, i), "US-ASCII");
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }
}
