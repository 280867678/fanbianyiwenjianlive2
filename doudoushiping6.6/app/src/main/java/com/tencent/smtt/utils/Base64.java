package com.tencent.smtt.utils;

import com.google.android.exoplayer2.C6011c;
import java.io.UnsupportedEncodingException;

/* loaded from: classes5.dex */
public class Base64 {

    /* renamed from: a */
    static final /* synthetic */ boolean f46408a = !Base64.class.desiredAssertionStatus();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.smtt.utils.Base64$a */
    /* loaded from: classes5.dex */
    public static abstract class AbstractC13255a {

        /* renamed from: a */
        public byte[] f46409a;

        /* renamed from: b */
        public int f46410b;

        AbstractC13255a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.smtt.utils.Base64$b */
    /* loaded from: classes5.dex */
    public static class C13256b extends AbstractC13255a {

        /* renamed from: g */
        static final /* synthetic */ boolean f46411g = !Base64.class.desiredAssertionStatus();

        /* renamed from: h */
        private static final byte[] f46412h = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

        /* renamed from: i */
        private static final byte[] f46413i = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

        /* renamed from: c */
        int f46414c;

        /* renamed from: d */
        public final boolean f46415d;

        /* renamed from: e */
        public final boolean f46416e;

        /* renamed from: f */
        public final boolean f46417f;

        /* renamed from: j */
        private final byte[] f46418j;

        /* renamed from: k */
        private int f46419k;

        /* renamed from: l */
        private final byte[] f46420l;

        public C13256b(int i, byte[] bArr) {
            this.f46409a = bArr;
            boolean z = true;
            this.f46415d = (i & 1) == 0;
            this.f46416e = (i & 2) == 0;
            this.f46417f = (i & 4) == 0 ? false : z;
            this.f46420l = (i & 8) == 0 ? f46412h : f46413i;
            this.f46418j = new byte[2];
            this.f46414c = 0;
            this.f46419k = this.f46416e ? 19 : -1;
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
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean m26650a(byte[] r18, int r19, int r20, boolean r21) {
            /*
                Method dump skipped, instructions count: 528
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.Base64.C13256b.m26650a(byte[], int, int, boolean):boolean");
        }
    }

    private Base64() {
    }

    /* renamed from: a */
    public static byte[] m26652a(byte[] bArr, int i) {
        return m26651a(bArr, 0, bArr.length, i);
    }

    /* renamed from: a */
    public static byte[] m26651a(byte[] bArr, int i, int i2, int i3) {
        C13256b bVar = new C13256b(i3, null);
        int i4 = (i2 / 3) * 4;
        int i5 = 2;
        if (!bVar.f46415d) {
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
        if (bVar.f46416e && i2 > 0) {
            int i7 = ((i2 - 1) / 57) + 1;
            if (!bVar.f46417f) {
                i5 = 1;
            }
            i4 += i7 * i5;
        }
        bVar.f46409a = new byte[i4];
        bVar.m26650a(bArr, i, i2, true);
        if (f46408a || bVar.f46410b == i4) {
            return bVar.f46409a;
        }
        throw new AssertionError();
    }

    public static String encodeToString(byte[] bArr, int i) {
        try {
            return new String(m26652a(bArr, i), C6011c.f17781i);
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }
}
