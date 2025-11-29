package f;

import d.g.e;
import d.j.b.c;
import d.j.b.d;
import f.a0.b;
import java.io.Serializable;
import java.security.MessageDigest;
import java.util.Arrays;

/* loaded from: classes.dex */
public class h implements Serializable, Comparable<h> {

    /* renamed from: b  reason: collision with root package name */
    public transient int f3439b;

    /* renamed from: c  reason: collision with root package name */
    public transient String f3440c;

    /* renamed from: d  reason: collision with root package name */
    public final byte[] f3441d;

    /* renamed from: f  reason: collision with root package name */
    public static final a f3438f = new a(null);

    /* renamed from: e  reason: collision with root package name */
    public static final h f3437e = new h(new byte[0]);

    /* loaded from: classes.dex */
    public static final class a {
        public a(c cVar) {
        }

        public static h c(a aVar, byte[] bArr, int i, int i2, int i3) {
            if ((i3 & 1) != 0) {
                i = 0;
            }
            if ((i3 & 2) != 0) {
                i2 = bArr.length;
            }
            d.d(bArr, "$this$toByteString");
            b.b.a.a.a.i(bArr.length, i, i2);
            return new h(e.d(bArr, i, i2 + i));
        }

        public final h a(String str) {
            d.d(str, "$this$decodeHex");
            if (str.length() % 2 == 0) {
                int length = str.length() / 2;
                byte[] bArr = new byte[length];
                for (int i = 0; i < length; i++) {
                    int i2 = i * 2;
                    bArr[i] = (byte) (b.a(str.charAt(i2 + 1)) + (b.a(str.charAt(i2)) << 4));
                }
                return new h(bArr);
            }
            throw new IllegalArgumentException(b.a.a.a.a.e("Unexpected hex string: ", str).toString());
        }

        public final h b(String str) {
            d.d(str, "$this$encodeUtf8");
            d.d(str, "$this$asUtf8ToByteArray");
            byte[] bytes = str.getBytes(d.m.a.f2928a);
            d.c(bytes, "(this as java.lang.String).getBytes(charset)");
            h hVar = new h(bytes);
            hVar.f3440c = str;
            return hVar;
        }
    }

    public h(byte[] bArr) {
        d.d(bArr, "data");
        this.f3441d = bArr;
    }

    public String a() {
        byte[] bArr = this.f3441d;
        byte[] bArr2 = f.a.f3425a;
        byte[] bArr3 = f.a.f3425a;
        d.d(bArr, "$this$encodeBase64");
        d.d(bArr3, "map");
        byte[] bArr4 = new byte[((bArr.length + 2) / 3) * 4];
        int length = bArr.length - (bArr.length % 3);
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = i + 1;
            byte b2 = bArr[i];
            int i4 = i3 + 1;
            byte b3 = bArr[i3];
            i = i4 + 1;
            byte b4 = bArr[i4];
            int i5 = i2 + 1;
            bArr4[i2] = bArr3[(b2 & 255) >> 2];
            int i6 = i5 + 1;
            bArr4[i5] = bArr3[((b2 & 3) << 4) | ((b3 & 255) >> 4)];
            int i7 = i6 + 1;
            bArr4[i6] = bArr3[((b3 & 15) << 2) | ((b4 & 255) >> 6)];
            i2 = i7 + 1;
            bArr4[i7] = bArr3[b4 & 63];
        }
        int length2 = bArr.length - length;
        if (length2 == 1) {
            byte b5 = bArr[i];
            int i8 = i2 + 1;
            bArr4[i2] = bArr3[(b5 & 255) >> 2];
            int i9 = i8 + 1;
            bArr4[i8] = bArr3[(b5 & 3) << 4];
            byte b6 = (byte) 61;
            bArr4[i9] = b6;
            bArr4[i9 + 1] = b6;
        } else if (length2 == 2) {
            int i10 = i + 1;
            byte b7 = bArr[i];
            byte b8 = bArr[i10];
            int i11 = i2 + 1;
            bArr4[i2] = bArr3[(b7 & 255) >> 2];
            int i12 = i11 + 1;
            bArr4[i11] = bArr3[((b7 & 3) << 4) | ((b8 & 255) >> 4)];
            bArr4[i12] = bArr3[(b8 & 15) << 2];
            bArr4[i12 + 1] = (byte) 61;
        }
        d.d(bArr4, "$this$toUtf8String");
        return new String(bArr4, d.m.a.f2928a);
    }

    public h b(String str) {
        d.d(str, "algorithm");
        d.d(this, "$this$commonDigest");
        d.d(str, "algorithm");
        d.d(str, "algorithm");
        MessageDigest instance = MessageDigest.getInstance(str);
        byte[] bArr = this.f3441d;
        int c2 = c();
        d.d(bArr, "input");
        instance.update(bArr, 0, c2);
        return new h(instance.digest());
    }

    public int c() {
        return this.f3441d.length;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0030 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0032 A[ORIG_RETURN, RETURN] */
    @Override // java.lang.Comparable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int compareTo(f.h r8) {
        /*
            r7 = this;
            f.h r8 = (f.h) r8
            java.lang.String r0 = "other"
            d.j.b.d.d(r8, r0)
            int r0 = r7.c()
            int r1 = r8.c()
            int r2 = java.lang.Math.min(r0, r1)
            r3 = 0
            r4 = 0
        L_0x0015:
            if (r4 >= r2) goto L_0x002b
            byte r5 = r7.f(r4)
            r5 = r5 & 255(0xff, float:3.57E-43)
            byte r6 = r8.f(r4)
            r6 = r6 & 255(0xff, float:3.57E-43)
            if (r5 != r6) goto L_0x0028
            int r4 = r4 + 1
            goto L_0x0015
        L_0x0028:
            if (r5 >= r6) goto L_0x0032
            goto L_0x0030
        L_0x002b:
            if (r0 != r1) goto L_0x002e
            goto L_0x0033
        L_0x002e:
            if (r0 >= r1) goto L_0x0032
        L_0x0030:
            r3 = -1
            goto L_0x0033
        L_0x0032:
            r3 = 1
        L_0x0033:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: f.h.compareTo(java.lang.Object):int");
    }

    public String d() {
        byte[] bArr = this.f3441d;
        char[] cArr = new char[bArr.length * 2];
        int i = 0;
        for (byte b2 : bArr) {
            int i2 = i + 1;
            char[] cArr2 = b.f3427a;
            cArr[i] = cArr2[(b2 >> 4) & 15];
            i = i2 + 1;
            cArr[i2] = cArr2[b2 & 15];
        }
        return new String(cArr);
    }

    public byte[] e() {
        return this.f3441d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            int c2 = hVar.c();
            byte[] bArr = this.f3441d;
            if (c2 == bArr.length && hVar.h(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    public byte f(int i) {
        return this.f3441d[i];
    }

    public boolean g(int i, h hVar, int i2, int i3) {
        d.d(hVar, "other");
        return hVar.h(i2, this.f3441d, i, i3);
    }

    public boolean h(int i, byte[] bArr, int i2, int i3) {
        d.d(bArr, "other");
        if (i >= 0) {
            byte[] bArr2 = this.f3441d;
            if (i <= bArr2.length - i3 && i2 >= 0 && i2 <= bArr.length - i3 && b.b.a.a.a.e(bArr2, i, bArr, i2, i3)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i = this.f3439b;
        if (i != 0) {
            return i;
        }
        int hashCode = Arrays.hashCode(this.f3441d);
        this.f3439b = hashCode;
        return hashCode;
    }

    public h i() {
        byte b2;
        int i = 0;
        while (true) {
            byte[] bArr = this.f3441d;
            if (i >= bArr.length) {
                return this;
            }
            byte b3 = bArr[i];
            byte b4 = (byte) 65;
            if (b3 < b4 || b3 > (b2 = (byte) 90)) {
                i++;
            } else {
                byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
                d.c(copyOf, "java.util.Arrays.copyOf(this, size)");
                copyOf[i] = (byte) (b3 + 32);
                for (int i2 = i + 1; i2 < copyOf.length; i2++) {
                    byte b5 = copyOf[i2];
                    if (b5 >= b4 && b5 <= b2) {
                        copyOf[i2] = (byte) (b5 + 32);
                    }
                }
                return new h(copyOf);
            }
        }
    }

    public String j() {
        String str = this.f3440c;
        if (str != null) {
            return str;
        }
        byte[] e2 = e();
        d.d(e2, "$this$toUtf8String");
        String str2 = new String(e2, d.m.a.f2928a);
        this.f3440c = str2;
        return str2;
    }

    public void k(e eVar, int i, int i2) {
        d.d(eVar, "buffer");
        d.d(this, "$this$commonWrite");
        d.d(eVar, "buffer");
        eVar.L(this.f3441d, i, i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0117, code lost:
        if (r4 == 64) goto L_0x01ef;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0120, code lost:
        if (r4 == 64) goto L_0x01ef;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x015e, code lost:
        if (r4 == 64) goto L_0x01ef;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0171, code lost:
        if (r4 == 64) goto L_0x01ef;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0182, code lost:
        if (r4 == 64) goto L_0x01ef;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0191, code lost:
        if (r4 == 64) goto L_0x01ef;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x01a7, code lost:
        if (r4 == 64) goto L_0x01ef;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x01af, code lost:
        if (r4 == 64) goto L_0x01ef;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x01b6, code lost:
        if (r4 == 64) goto L_0x01ef;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x01eb, code lost:
        if (r4 == 64) goto L_0x01ef;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x01ee, code lost:
        r5 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0089, code lost:
        if (r4 == 64) goto L_0x01ef;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x009a, code lost:
        if (r4 == 64) goto L_0x01ef;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00a5, code lost:
        if (r4 == 64) goto L_0x01ef;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x00e3, code lost:
        if (r4 == 64) goto L_0x01ef;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x00f6, code lost:
        if (r4 == 64) goto L_0x01ef;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0105, code lost:
        if (r4 == 64) goto L_0x01ef;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 695
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f.h.toString():java.lang.String");
    }
}
