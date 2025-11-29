package com.fasterxml.jackson.core.p168io;

import com.fasterxml.jackson.core.util.C4830a;
import com.fasterxml.jackson.core.util.C4831b;
import com.fasterxml.jackson.core.util.C4832c;
import com.fasterxml.jackson.core.util.C4837h;

/* renamed from: com.fasterxml.jackson.core.io.d */
/* loaded from: classes4.dex */
public final class C4817d {

    /* renamed from: d */
    private static final char[] f14380d = C4814a.m54121h();

    /* renamed from: e */
    private static final byte[] f14381e = C4814a.m54120i();

    /* renamed from: f */
    private static final int f14382f = 55296;

    /* renamed from: g */
    private static final int f14383g = 56319;

    /* renamed from: h */
    private static final int f14384h = 56320;

    /* renamed from: i */
    private static final int f14385i = 57343;

    /* renamed from: a */
    protected C4837h f14386a;

    /* renamed from: b */
    protected C4832c f14387b;

    /* renamed from: c */
    protected final char[] f14388c = new char[6];

    public C4817d() {
        char[] cArr = this.f14388c;
        cArr[0] = '\\';
        cArr[2] = '0';
        cArr[3] = '0';
    }

    @Deprecated
    /* renamed from: a */
    public static C4817d m54093a() {
        return C4831b.m54019c();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0029, code lost:
        r1 = r1 + 1;
        r1 = r12.charAt(r1);
        r9 = r2[r1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0031, code lost:
        if (r9 >= 0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0033, code lost:
        r1 = m54089a(r1, r11.f14388c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003a, code lost:
        r1 = m54086b(r9, r11.f14388c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0040, code lost:
        r9 = r7 + r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0043, code lost:
        if (r9 <= r6.length) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0045, code lost:
        r9 = r6.length - r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0047, code lost:
        if (r9 <= 0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0049, code lost:
        java.lang.System.arraycopy(r11.f14388c, 0, r6, r7, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004e, code lost:
        r6 = r0.m53897p();
        r1 = r1 - r9;
        java.lang.System.arraycopy(r11.f14388c, r9, r6, 0, r1);
        r7 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005a, code lost:
        java.lang.System.arraycopy(r11.f14388c, 0, r6, r7, r1);
        r7 = r9;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public char[] m54087a(java.lang.String r12) {
        /*
            r11 = this;
            com.fasterxml.jackson.core.util.h r0 = r11.f14386a
            if (r0 != 0) goto Lc
            com.fasterxml.jackson.core.util.h r0 = new com.fasterxml.jackson.core.util.h
            r1 = 0
            r0.<init>(r1)
            r11.f14386a = r0
        Lc:
            char[] r1 = r0.m53899n()
            int[] r2 = com.fasterxml.jackson.core.p168io.C4814a.m54122g()
            int r3 = r2.length
            int r4 = r12.length()
            r5 = 0
            r6 = r1
            r1 = 0
            r7 = 0
        L1d:
            if (r1 >= r4) goto L76
        L1f:
            char r8 = r12.charAt(r1)
            if (r8 >= r3) goto L62
            r9 = r2[r8]
            if (r9 == 0) goto L62
            int r8 = r1 + 1
            char r1 = r12.charAt(r1)
            r9 = r2[r1]
            if (r9 >= 0) goto L3a
            char[] r9 = r11.f14388c
            int r1 = r11.m54089a(r1, r9)
            goto L40
        L3a:
            char[] r1 = r11.f14388c
            int r1 = r11.m54086b(r9, r1)
        L40:
            int r9 = r7 + r1
            int r10 = r6.length
            if (r9 <= r10) goto L5a
            int r9 = r6.length
            int r9 = r9 - r7
            if (r9 <= 0) goto L4e
            char[] r10 = r11.f14388c
            java.lang.System.arraycopy(r10, r5, r6, r7, r9)
        L4e:
            char[] r6 = r0.m53897p()
            int r1 = r1 - r9
            char[] r7 = r11.f14388c
            java.lang.System.arraycopy(r7, r9, r6, r5, r1)
            r7 = r1
            goto L60
        L5a:
            char[] r10 = r11.f14388c
            java.lang.System.arraycopy(r10, r5, r6, r7, r1)
            r7 = r9
        L60:
            r1 = r8
            goto L1d
        L62:
            int r9 = r6.length
            if (r7 < r9) goto L6a
            char[] r6 = r0.m53897p()
            r7 = 0
        L6a:
            int r9 = r7 + 1
            r6[r7] = r8
            int r1 = r1 + 1
            if (r1 < r4) goto L74
            r7 = r9
            goto L76
        L74:
            r7 = r9
            goto L1f
        L76:
            r0.m53928a(r7)
            char[] r12 = r0.m53904i()
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.p168io.C4817d.m54087a(java.lang.String):char[]");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0021, code lost:
        r4 = m54089a(r4, r7.f14388c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0028, code lost:
        r4 = m54086b(r6, r7.f14388c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002e, code lost:
        r9.append(r7.f14388c, 0, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
        r4 = r4 + 1;
        r4 = r8.charAt(r4);
        r6 = r0[r4];
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
        if (r6 >= 0) goto L11;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m54088a(java.lang.CharSequence r8, java.lang.StringBuilder r9) {
        /*
            r7 = this;
            int[] r0 = com.fasterxml.jackson.core.p168io.C4814a.m54122g()
            int r1 = r0.length
            int r2 = r8.length()
            r3 = 0
            r4 = 0
        Lb:
            if (r4 >= r2) goto L3c
        Ld:
            char r5 = r8.charAt(r4)
            if (r5 >= r1) goto L35
            r6 = r0[r5]
            if (r6 == 0) goto L35
            int r5 = r4 + 1
            char r4 = r8.charAt(r4)
            r6 = r0[r4]
            if (r6 >= 0) goto L28
            char[] r6 = r7.f14388c
            int r4 = r7.m54089a(r4, r6)
            goto L2e
        L28:
            char[] r4 = r7.f14388c
            int r4 = r7.m54086b(r6, r4)
        L2e:
            char[] r6 = r7.f14388c
            r9.append(r6, r3, r4)
            r4 = r5
            goto Lb
        L35:
            r9.append(r5)
            int r4 = r4 + 1
            if (r4 < r2) goto Ld
        L3c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.p168io.C4817d.m54088a(java.lang.CharSequence, java.lang.StringBuilder):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0042, code lost:
        if (r5 < r4.length) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0044, code lost:
        r4 = r0.m54007f();
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0049, code lost:
        r7 = r2 + 1;
        r2 = r11.charAt(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004f, code lost:
        if (r2 > 127) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0051, code lost:
        r5 = m54090a(r2, r6[r2], r0, r5);
        r4 = r0.m54005g();
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005f, code lost:
        if (r2 > 2047) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0061, code lost:
        r5 = r5 + 1;
        r4[r5] = (byte) ((r2 >> 6) | 192);
        r2 = (r2 & '?') | 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0074, code lost:
        if (r2 < 55296) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0079, code lost:
        if (r2 <= 57343) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007f, code lost:
        if (r2 <= 56319) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0081, code lost:
        m54092a(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0084, code lost:
        if (r7 < r1) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0086, code lost:
        m54092a(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0089, code lost:
        r7 = r7 + 1;
        r2 = m54091a(r2, r11.charAt(r7));
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0096, code lost:
        if (r2 <= 1114111) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0098, code lost:
        m54092a(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x009b, code lost:
        r7 = r5 + 1;
        r4[r5] = (byte) ((r2 >> 18) | 240);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a5, code lost:
        if (r7 < r4.length) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a7, code lost:
        r4 = r0.m54007f();
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00ac, code lost:
        r5 = r7 + 1;
        r4[r7] = (byte) (((r2 >> 12) & 63) | 128);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b8, code lost:
        if (r5 < r4.length) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ba, code lost:
        r4 = r0.m54007f();
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00bf, code lost:
        r5 = r5 + 1;
        r4[r5] = (byte) (((r2 >> 6) & 63) | 128);
        r2 = (r2 & 63) | 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00d1, code lost:
        r6 = r5 + 1;
        r4[r5] = (byte) ((r2 >> '\f') | 224);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00db, code lost:
        if (r6 < r4.length) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00dd, code lost:
        r4 = r0.m54007f();
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00e2, code lost:
        r5 = r6 + 1;
        r4[r6] = (byte) (((r2 >> 6) & 63) | 128);
        r2 = (r2 & '?') | 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00f2, code lost:
        if (r5 < r4.length) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00f4, code lost:
        r4 = r0.m54007f();
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00f9, code lost:
        r5 = r5 + 1;
        r4[r5] = (byte) r2;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public byte[] m54085b(java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.p168io.C4817d.m54085b(java.lang.String):byte[]");
    }

    /* renamed from: c */
    public byte[] m54084c(String str) {
        int i;
        char c;
        C4832c cVar = this.f14387b;
        if (cVar == null) {
            cVar = new C4832c((C4830a) null);
            this.f14387b = cVar;
        }
        int length = str.length();
        byte[] e = cVar.m54009e();
        int length2 = e.length;
        byte[] bArr = e;
        int i2 = 0;
        int i3 = 0;
        loop0: while (true) {
            if (i2 >= length) {
                break;
            }
            int i4 = i2 + 1;
            char c2 = str.charAt(i2);
            while (c2 <= 127) {
                if (i3 >= length2) {
                    byte[] f = cVar.m54007f();
                    i3 = 0;
                    bArr = f;
                    length2 = f.length;
                }
                int i5 = i3 + 1;
                bArr[i3] = (byte) c2;
                if (i4 >= length) {
                    i3 = i5;
                    break loop0;
                }
                i4++;
                c2 = str.charAt(i4);
                i3 = i5;
            }
            if (i3 >= length2) {
                bArr = cVar.m54007f();
                length2 = bArr.length;
                i3 = 0;
            }
            if (c2 < 2048) {
                i = i3 + 1;
                bArr[i3] = (byte) ((c2 >> 6) | 192);
                c = c2;
            } else if (c2 < 55296 || c2 > 57343) {
                int i6 = i3 + 1;
                bArr[i3] = (byte) ((c2 >> '\f') | 224);
                if (i6 >= length2) {
                    bArr = cVar.m54007f();
                    length2 = bArr.length;
                    i6 = 0;
                }
                i = i6 + 1;
                bArr[i6] = (byte) (((c2 >> 6) & 63) | 128);
                c = c2;
            } else {
                if (c2 > 56319) {
                    m54092a(c2);
                }
                if (i4 >= length) {
                    m54092a(c2);
                }
                i4++;
                int a = m54091a(c2, str.charAt(i4));
                if (a > 1114111) {
                    m54092a(a);
                }
                int i7 = i3 + 1;
                bArr[i3] = (byte) ((a >> 18) | 240);
                if (i7 >= length2) {
                    bArr = cVar.m54007f();
                    length2 = bArr.length;
                    i7 = 0;
                }
                int i8 = i7 + 1;
                bArr[i7] = (byte) (((a >> 12) & 63) | 128);
                if (i8 >= length2) {
                    byte[] f2 = cVar.m54007f();
                    i8 = 0;
                    bArr = f2;
                    length2 = f2.length;
                }
                i = i8 + 1;
                bArr[i8] = (byte) (((a >> 6) & 63) | 128);
                c = a;
            }
            if (i >= length2) {
                byte[] f3 = cVar.m54007f();
                i = 0;
                bArr = f3;
                length2 = f3.length;
            }
            i3 = i + 1;
            bArr[i] = (byte) ((c & '?') | 128);
            i2 = i4;
        }
        return this.f14387b.m54008e(i3);
    }

    /* renamed from: a */
    private int m54089a(int i, char[] cArr) {
        cArr[1] = 'u';
        char[] cArr2 = f14380d;
        cArr[4] = cArr2[i >> 4];
        cArr[5] = cArr2[i & 15];
        return 6;
    }

    /* renamed from: b */
    private int m54086b(int i, char[] cArr) {
        cArr[1] = (char) i;
        return 2;
    }

    /* renamed from: a */
    private int m54090a(int i, int i2, C4832c cVar, int i3) {
        cVar.m54006f(i3);
        cVar.m54016a(92);
        if (i2 < 0) {
            cVar.m54016a(117);
            if (i > 255) {
                int i4 = i >> 8;
                cVar.m54016a(f14381e[i4 >> 4]);
                cVar.m54016a(f14381e[i4 & 15]);
                i &= 255;
            } else {
                cVar.m54016a(48);
                cVar.m54016a(48);
            }
            cVar.m54016a(f14381e[i >> 4]);
            cVar.m54016a(f14381e[i & 15]);
        } else {
            cVar.m54016a((byte) i2);
        }
        return cVar.m54004h();
    }

    /* renamed from: a */
    private static int m54091a(int i, int i2) {
        if (i2 >= 56320 && i2 <= 57343) {
            return ((i - 55296) << 10) + 65536 + (i2 - 56320);
        }
        throw new IllegalArgumentException("Broken surrogate pair: first char 0x" + Integer.toHexString(i) + ", second 0x" + Integer.toHexString(i2) + "; illegal combination");
    }

    /* renamed from: a */
    private static void m54092a(int i) {
        throw new IllegalArgumentException(C4823j.m54037c(i));
    }
}
