package com.tencent.smtt.utils;

import com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.internal.MaterialProgressDrawable;
import java.io.UnsupportedEncodingException;

/* loaded from: classes2.dex */
public class Base64 {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ boolean f7228a = !Base64.class.desiredAssertionStatus();

    /* loaded from: classes2.dex */
    public static abstract class a {

        /* renamed from: a  reason: collision with root package name */
        public byte[] f7229a;

        /* renamed from: b  reason: collision with root package name */
        public int f7230b;
    }

    /* loaded from: classes2.dex */
    public static class b extends a {

        /* renamed from: g  reason: collision with root package name */
        public static final /* synthetic */ boolean f7231g = !Base64.class.desiredAssertionStatus();

        /* renamed from: h  reason: collision with root package name */
        public static final byte[] f7232h = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, MaterialProgressDrawable.CIRCLE_DIAMETER_LARGE, 57, 43, 47};

        /* renamed from: i  reason: collision with root package name */
        public static final byte[] f7233i = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, MaterialProgressDrawable.CIRCLE_DIAMETER_LARGE, 57, 45, 95};

        /* renamed from: c  reason: collision with root package name */
        public int f7234c;

        /* renamed from: d  reason: collision with root package name */
        public final boolean f7235d;

        /* renamed from: e  reason: collision with root package name */
        public final boolean f7236e;

        /* renamed from: f  reason: collision with root package name */
        public final boolean f7237f;
        public final byte[] j;
        public int k;
        public final byte[] l;

        public b(int i2, byte[] bArr) {
            this.f7229a = bArr;
            boolean z = true;
            this.f7235d = (i2 & 1) == 0;
            this.f7236e = (i2 & 2) == 0;
            this.f7237f = (i2 & 4) == 0 ? false : z;
            this.l = (i2 & 8) == 0 ? f7232h : f7233i;
            this.j = new byte[2];
            this.f7234c = 0;
            this.k = this.f7236e ? 19 : -1;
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
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean a(byte[] r18, int r19, int r20, boolean r21) {
            /*
                Method dump skipped, instructions count: 528
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.Base64.b.a(byte[], int, int, boolean):boolean");
        }
    }

    public static byte[] a(byte[] bArr, int i2) {
        return a(bArr, 0, bArr.length, i2);
    }

    public static byte[] a(byte[] bArr, int i2, int i3, int i4) {
        b bVar = new b(i4, null);
        int i5 = (i3 / 3) * 4;
        int i6 = 2;
        if (!bVar.f7235d) {
            int i7 = i3 % 3;
            if (i7 != 0) {
                if (i7 == 1) {
                    i5 += 2;
                } else if (i7 == 2) {
                    i5 += 3;
                }
            }
        } else if (i3 % 3 > 0) {
            i5 += 4;
        }
        if (bVar.f7236e && i3 > 0) {
            int i8 = ((i3 - 1) / 57) + 1;
            if (!bVar.f7237f) {
                i6 = 1;
            }
            i5 += i8 * i6;
        }
        bVar.f7229a = new byte[i5];
        bVar.a(bArr, i2, i3, true);
        if (f7228a || bVar.f7230b == i5) {
            return bVar.f7229a;
        }
        throw new AssertionError();
    }

    public static String encodeToString(byte[] bArr, int i2) {
        try {
            return new String(a(bArr, i2), "US-ASCII");
        } catch (UnsupportedEncodingException e2) {
            throw new AssertionError(e2);
        }
    }
}
