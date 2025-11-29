package com.tencent.smtt.utils;

import java.io.UnsupportedEncodingException;

/* loaded from: classes2.dex */
public class Base64 {

    /* renamed from: a */
    public static final /* synthetic */ boolean f33718a = !Base64.class.desiredAssertionStatus();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.smtt.utils.Base64$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC4866a {

        /* renamed from: a */
        public byte[] f33719a;

        /* renamed from: b */
        public int f33720b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.smtt.utils.Base64$b */
    /* loaded from: classes2.dex */
    public static class C4867b extends AbstractC4866a {

        /* renamed from: g */
        public static final /* synthetic */ boolean f33721g = !Base64.class.desiredAssertionStatus();

        /* renamed from: h */
        public static final byte[] f33722h = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

        /* renamed from: i */
        public static final byte[] f33723i = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

        /* renamed from: c */
        public int f33724c;

        /* renamed from: d */
        public final boolean f33725d;

        /* renamed from: e */
        public final boolean f33726e;

        /* renamed from: f */
        public final boolean f33727f;

        /* renamed from: j */
        public final byte[] f33728j;

        /* renamed from: k */
        public int f33729k;

        /* renamed from: l */
        public final byte[] f33730l;

        public C4867b(int i, byte[] bArr) {
            this.f33719a = bArr;
            boolean z = true;
            this.f33725d = (i & 1) == 0;
            this.f33726e = (i & 2) == 0;
            this.f33727f = (i & 4) == 0 ? false : z;
            this.f33730l = (i & 8) == 0 ? f33722h : f33723i;
            this.f33728j = new byte[2];
            this.f33724c = 0;
            this.f33729k = this.f33726e ? 19 : -1;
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
        public boolean m7667a(byte[] r18, int r19, int r20, boolean r21) {
            /*
                Method dump skipped, instructions count: 528
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.Base64.C4867b.m7667a(byte[], int, int, boolean):boolean");
        }
    }

    /* renamed from: a */
    public static byte[] m7669a(byte[] bArr, int i) {
        return m7668a(bArr, 0, bArr.length, i);
    }

    /* renamed from: a */
    public static byte[] m7668a(byte[] bArr, int i, int i2, int i3) {
        C4867b bVar = new C4867b(i3, null);
        int i4 = (i2 / 3) * 4;
        int i5 = 2;
        if (!bVar.f33725d) {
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
        if (bVar.f33726e && i2 > 0) {
            int i7 = ((i2 - 1) / 57) + 1;
            if (!bVar.f33727f) {
                i5 = 1;
            }
            i4 += i7 * i5;
        }
        bVar.f33719a = new byte[i4];
        bVar.m7667a(bArr, i, i2, true);
        if (f33718a || bVar.f33720b == i4) {
            return bVar.f33719a;
        }
        throw new AssertionError();
    }

    public static String encodeToString(byte[] bArr, int i) {
        try {
            return new String(m7669a(bArr, i), "US-ASCII");
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }
}
