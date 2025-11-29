package com;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: ۢۢۢۖۢۖۖۖۢۖۖۖۖۢۖۖۢۖۖۖۖۖۖۖۖۢۢۢۖۖ */
/* renamed from: com.lo */
/* loaded from: classes6.dex */
public final class C8071lo {

    /* renamed from: e */
    public static final byte[] f26254e = {42};

    /* renamed from: f */
    public static final String[] f26255f = new String[0];

    /* renamed from: g */
    public static final String[] f26256g = {"*"};

    /* renamed from: h */
    public static final C8071lo f26257h = new C8071lo();

    /* renamed from: a */
    public final AtomicBoolean f26258a = new AtomicBoolean(false);

    /* renamed from: b */
    public final CountDownLatch f26259b = new CountDownLatch(1);

    /* renamed from: c */
    public byte[] f26260c;

    /* renamed from: d */
    public byte[] f26261d;

    /* renamed from: a */
    public static String m43512a(byte[] bArr, byte[][] bArr2, int i) {
        int i2;
        boolean z;
        int i3;
        int i4;
        int length = bArr.length;
        int i5 = 0;
        while (i5 < length) {
            int i6 = (i5 + length) / 2;
            while (i6 > -1 && bArr[i6] != 10) {
                i6--;
            }
            int i7 = i6 + 1;
            int i8 = 1;
            while (true) {
                i2 = i7 + i8;
                if (bArr[i2] == 10) {
                    break;
                }
                i8++;
            }
            int i9 = i2 - i7;
            int i10 = i;
            boolean z2 = false;
            int i11 = 0;
            int i12 = 0;
            while (true) {
                if (z2) {
                    i3 = 46;
                    z = false;
                } else {
                    i3 = bArr2[i10][i11] & 255;
                    z = z2;
                }
                i4 = i3 - (bArr[i7 + i12] & 255);
                if (i4 == 0) {
                    i12++;
                    i11++;
                    if (i12 == i9) {
                        break;
                    } else if (bArr2[i10].length != i11) {
                        z2 = z;
                    } else if (i10 == bArr2.length - 1) {
                        break;
                    } else {
                        i10++;
                        z2 = true;
                        i11 = -1;
                    }
                } else {
                    break;
                }
            }
            if (i4 >= 0) {
                if (i4 <= 0) {
                    int i13 = i9 - i12;
                    int length2 = bArr2[i10].length - i11;
                    while (true) {
                        i10++;
                        if (i10 >= bArr2.length) {
                            break;
                        }
                        length2 += bArr2[i10].length;
                    }
                    if (length2 >= i13) {
                        if (length2 <= i13) {
                            return new String(bArr, i7, i9, C8600oh.f27722d);
                        }
                    }
                }
                i5 = i2 + 1;
            }
            length = i7 - 1;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0049 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m43513a() {
        /*
            r6 = this;
            java.lang.Class<com.lo> r0 = com.C8071lo.class
            java.lang.ClassLoader r0 = r0.getClassLoader()
            java.lang.String r1 = "publicsuffixes.gz"
            java.io.InputStream r0 = r0.getResourceAsStream(r1)
            r1 = 0
            if (r0 == 0) goto L47
            com.dT r2 = new com.dT
            com.ak r0 = com.C5200ge.m52357a(r0)
            r2.<init>(r0)
            com.is r0 = new com.is
            r0.<init>(r2)
            int r2 = r0.readInt()     // Catch: java.lang.Throwable -> L34 java.io.IOException -> L36
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> L34 java.io.IOException -> L36
            r0.m44062a(r2)     // Catch: java.lang.Throwable -> L34 java.io.IOException -> L36
            int r3 = r0.readInt()     // Catch: java.lang.Throwable -> L34 java.io.IOException -> L36
            byte[] r3 = new byte[r3]     // Catch: java.lang.Throwable -> L34 java.io.IOException -> L36
            r0.m44062a(r3)     // Catch: java.lang.Throwable -> L34 java.io.IOException -> L36
            com.C8600oh.m42080a(r0)
            r1 = r2
            goto L48
        L34:
            r1 = move-exception
            goto L43
        L36:
            r2 = move-exception
            com.hx r3 = com.C7631hx.f25459a     // Catch: java.lang.Throwable -> L34
            r4 = 5
            java.lang.String r5 = "Failed to read public suffix list"
            r3.mo44268a(r4, r5, r2)     // Catch: java.lang.Throwable -> L34
            com.C8600oh.m42080a(r0)
            goto L47
        L43:
            com.C8600oh.m42080a(r0)
            throw r1
        L47:
            r3 = r1
        L48:
            monitor-enter(r6)
            r6.f26260c = r1     // Catch: java.lang.Throwable -> L54
            r6.f26261d = r3     // Catch: java.lang.Throwable -> L54
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L54
            java.util.concurrent.CountDownLatch r0 = r6.f26259b
            r0.countDown()
            return
        L54:
            r0 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L54
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.C8071lo.m43513a():void");
    }

    /* renamed from: a */
    public final String[] m43511a(String[] strArr) {
        String str;
        String str2;
        String str3;
        int i = 0;
        if (this.f26258a.get() || !this.f26258a.compareAndSet(false, true)) {
            try {
                this.f26259b.await();
            } catch (InterruptedException unused) {
            }
        } else {
            m43513a();
        }
        synchronized (this) {
            if (this.f26260c == null) {
                throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.");
            }
        }
        int length = strArr.length;
        byte[][] bArr = new byte[length];
        for (int i2 = 0; i2 < strArr.length; i2++) {
            bArr[i2] = strArr[i2].getBytes(C8600oh.f27722d);
        }
        int i3 = 0;
        while (true) {
            str = null;
            if (i3 >= length) {
                str2 = null;
                break;
            }
            str2 = m43512a(this.f26260c, bArr, i3);
            if (str2 != null) {
                break;
            }
            i3++;
        }
        if (length > 1) {
            byte[][] bArr2 = (byte[][]) bArr.clone();
            for (int i4 = 0; i4 < bArr2.length - 1; i4++) {
                bArr2[i4] = f26254e;
                str3 = m43512a(this.f26260c, bArr2, i4);
                if (str3 != null) {
                    break;
                }
            }
        }
        str3 = null;
        if (str3 != null) {
            while (true) {
                if (i >= length - 1) {
                    break;
                }
                String a = m43512a(this.f26261d, bArr, i);
                if (a != null) {
                    str = a;
                    break;
                }
                i++;
            }
        }
        if (str != null) {
            return ("!" + str).split("\\.");
        } else if (str2 == null && str3 == null) {
            return f26256g;
        } else {
            String[] split = str2 != null ? str2.split("\\.") : f26255f;
            String[] split2 = str3 != null ? str3.split("\\.") : f26255f;
            return split.length > split2.length ? split : split2;
        }
    }
}
