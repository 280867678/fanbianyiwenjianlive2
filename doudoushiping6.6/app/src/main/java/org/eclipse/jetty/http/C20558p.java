package org.eclipse.jetty.http;

import java.io.UnsupportedEncodingException;
import java.net.URI;
import org.eclipse.jetty.util.C20975u;
import org.eclipse.jetty.util.C20976v;
import org.eclipse.jetty.util.C20979y;
import org.eclipse.jetty.util.MultiMap;
import org.eclipse.jetty.util.UrlEncoded;

/* renamed from: org.eclipse.jetty.http.p */
/* loaded from: classes.dex */
public class C20558p {

    /* renamed from: p */
    private static final byte[] f63726p = new byte[0];

    /* renamed from: q */
    private static final int f63727q = 0;

    /* renamed from: r */
    private static final int f63728r = 1;

    /* renamed from: s */
    private static final int f63729s = 2;

    /* renamed from: t */
    private static final int f63730t = 4;

    /* renamed from: u */
    private static final int f63731u = 5;

    /* renamed from: v */
    private static final int f63732v = 6;

    /* renamed from: w */
    private static final int f63733w = 7;

    /* renamed from: x */
    private static final int f63734x = 8;

    /* renamed from: y */
    private static final int f63735y = 9;

    /* renamed from: z */
    private static final int f63736z = 10;

    /* renamed from: a */
    boolean f63737a;

    /* renamed from: b */
    byte[] f63738b;

    /* renamed from: c */
    String f63739c;

    /* renamed from: d */
    int f63740d;

    /* renamed from: e */
    int f63741e;

    /* renamed from: f */
    int f63742f;

    /* renamed from: g */
    int f63743g;

    /* renamed from: h */
    int f63744h;

    /* renamed from: i */
    int f63745i;

    /* renamed from: j */
    int f63746j;

    /* renamed from: k */
    int f63747k;

    /* renamed from: l */
    int f63748l;

    /* renamed from: m */
    int f63749m;

    /* renamed from: n */
    boolean f63750n;

    /* renamed from: o */
    final C20979y f63751o;

    public C20558p() {
        this.f63737a = false;
        this.f63738b = f63726p;
        this.f63750n = false;
        this.f63751o = new C20979y(64);
    }

    public C20558p(boolean z) {
        this.f63737a = false;
        this.f63738b = f63726p;
        this.f63750n = false;
        this.f63751o = new C20979y(64);
        this.f63737a = z;
    }

    public C20558p(String str) {
        this.f63737a = false;
        this.f63738b = f63726p;
        this.f63750n = false;
        this.f63751o = new C20979y(64);
        this.f63739c = str;
        try {
            byte[] bytes = str.getBytes("UTF-8");
            m5622a(bytes, 0, bytes.length);
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    public C20558p(byte[] bArr, int i, int i2) {
        this.f63737a = false;
        this.f63738b = f63726p;
        this.f63750n = false;
        this.f63751o = new C20979y(64);
        m5616c(bArr, i, i2);
    }

    public C20558p(URI uri) {
        this.f63737a = false;
        this.f63738b = f63726p;
        this.f63750n = false;
        this.f63751o = new C20979y(64);
        m5626a(uri.toASCIIString());
    }

    /* renamed from: a */
    public void m5626a(String str) {
        byte[] bytes = str.getBytes();
        m5616c(bytes, 0, bytes.length);
        this.f63739c = str;
    }

    /* renamed from: a */
    public void m5622a(byte[] bArr, int i, int i2) {
        this.f63739c = null;
        m5616c(bArr, i, i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x006d, code lost:
        r8 = r7.f63743g;
        r10 = r7.f63745i;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0071, code lost:
        if (r8 >= r10) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0073, code lost:
        r7.f63744h = org.eclipse.jetty.util.C20976v.m2935a(r7.f63738b, r8 + 1, (r10 - r8) - 1, 10);
        r7.f63745i = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0084, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x008d, code lost:
        throw new java.lang.IllegalArgumentException("No port");
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m5619b(byte[] r8, int r9, int r10) {
        /*
            r7 = this;
            r0 = 0
            r7.f63739c = r0
            r0 = 0
            r7.f63750n = r0
            r7.f63738b = r8
            int r8 = r9 + r10
            r7.f63749m = r8
            r7.f63740d = r9
            r7.f63741e = r9
            r7.f63742f = r9
            int r0 = r7.f63749m
            r7.f63743g = r0
            r1 = -1
            r7.f63744h = r1
            r7.f63745i = r0
            r7.f63746j = r0
            r7.f63747k = r0
            r7.f63748l = r0
            r0 = 4
            r1 = r9
            r2 = 4
        L24:
            if (r1 >= r8) goto L6d
            byte[] r3 = r7.f63738b
            r3 = r3[r1]
            r3 = r3 & 255(0xff, float:3.57E-43)
            char r3 = (char) r3
            int r4 = r1 + 1
            r5 = 5
            if (r2 == r0) goto L60
            if (r2 == r5) goto L36
        L34:
            r1 = r4
            goto L24
        L36:
            r1 = 47
            if (r3 == r1) goto L41
            r1 = 93
            if (r3 == r1) goto L3f
            goto L34
        L3f:
            r2 = 4
            goto L34
        L41:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "No closing ']' for "
            r0.append(r1)
            byte[] r1 = r7.f63738b
            java.lang.String r2 = org.eclipse.jetty.util.C20977w.f65414f
            java.lang.String r9 = org.eclipse.jetty.util.C20975u.m2963a(r1, r9, r10, r2)
            r0.append(r9)
            java.lang.String r9 = r0.toString()
            r8.<init>(r9)
            throw r8
        L60:
            r6 = 58
            if (r3 == r6) goto L6b
            r1 = 91
            if (r3 == r1) goto L69
            goto L34
        L69:
            r2 = 5
            goto L34
        L6b:
            r7.f63743g = r1
        L6d:
            int r8 = r7.f63743g
            int r10 = r7.f63745i
            if (r8 >= r10) goto L85
            byte[] r0 = r7.f63738b
            int r1 = r8 + 1
            int r10 = r10 - r8
            int r10 = r10 + (-1)
            r8 = 10
            int r8 = org.eclipse.jetty.util.C20976v.m2935a(r0, r1, r10, r8)
            r7.f63744h = r8
            r7.f63745i = r9
            return
        L85:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "No port"
            r8.<init>(r9)
            goto L8e
        L8d:
            throw r8
        L8e:
            goto L8d
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.http.C20558p.m5619b(byte[], int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0144  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m5616c(byte[] r17, int r18, int r19) {
        /*
            Method dump skipped, instructions count: 484
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.http.C20558p.m5616c(byte[], int, int):void");
    }

    /* renamed from: a */
    private String m5627a(int i, int i2) {
        this.f63751o.mo2917b();
        this.f63751o.m3609a(this.f63738b, i, i2);
        return this.f63751o.toString();
    }

    /* renamed from: a */
    public String mo5628a() {
        int i = this.f63740d;
        int i2 = this.f63741e;
        if (i == i2) {
            return null;
        }
        int i3 = i2 - i;
        if (i3 == 5) {
            byte[] bArr = this.f63738b;
            if (bArr[i] == 104 && bArr[i + 1] == 116 && bArr[i + 2] == 116 && bArr[i + 3] == 112) {
                return "http";
            }
        }
        if (i3 == 6) {
            byte[] bArr2 = this.f63738b;
            int i4 = this.f63740d;
            if (bArr2[i4] == 104 && bArr2[i4 + 1] == 116 && bArr2[i4 + 2] == 116 && bArr2[i4 + 3] == 112 && bArr2[i4 + 4] == 115) {
                return "https";
            }
        }
        int i5 = this.f63740d;
        return m5627a(i5, (this.f63741e - i5) - 1);
    }

    /* renamed from: b */
    public String mo5621b() {
        int i = this.f63741e;
        int i2 = this.f63745i;
        if (i == i2) {
            return null;
        }
        return m5627a(i, i2 - i);
    }

    /* renamed from: c */
    public String mo5618c() {
        int i = this.f63742f;
        int i2 = this.f63743g;
        if (i == i2) {
            return null;
        }
        return m5627a(i, i2 - i);
    }

    /* renamed from: d */
    public int mo5615d() {
        return this.f63744h;
    }

    /* renamed from: e */
    public String mo5614e() {
        int i = this.f63745i;
        int i2 = this.f63746j;
        if (i == i2) {
            return null;
        }
        return m5627a(i, i2 - i);
    }

    /* renamed from: f */
    public String mo5613f() {
        int i = this.f63745i;
        int i2 = this.f63746j;
        if (i == i2) {
            return null;
        }
        int i3 = i2 - i;
        boolean z = false;
        while (i < this.f63746j) {
            byte b = this.f63738b[i];
            if (b == 37) {
                if (!z) {
                    this.f63751o.mo2917b();
                    C20979y yVar = this.f63751o;
                    byte[] bArr = this.f63738b;
                    int i4 = this.f63745i;
                    yVar.m3609a(bArr, i4, i - i4);
                    z = true;
                }
                int i5 = i + 2;
                int i6 = this.f63746j;
                if (i5 < i6) {
                    byte[] bArr2 = this.f63738b;
                    int i7 = i + 1;
                    if (bArr2[i7] == 117) {
                        i += 5;
                        if (i < i6) {
                            try {
                                this.f63751o.m2916f().append(new String(Character.toChars(C20976v.m2935a(bArr2, i5, 4, 16))));
                            } catch (Exception e) {
                                throw new RuntimeException(e);
                            }
                        } else {
                            throw new IllegalArgumentException("Bad %u encoding: " + this);
                        }
                    } else {
                        this.f63751o.m3610a((byte) (C20976v.m2935a(bArr2, i7, 2, 16) & 255));
                        i = i5;
                    }
                } else {
                    throw new IllegalArgumentException("Bad % encoding: " + this);
                }
            } else if (z) {
                this.f63751o.m3610a(b);
            }
            i++;
        }
        if (!z) {
            return m5627a(this.f63745i, i3);
        }
        return this.f63751o.toString();
    }

    /* renamed from: b */
    public String m5620b(String str) {
        int i = this.f63745i;
        int i2 = this.f63746j;
        byte[] bArr = null;
        if (i == i2) {
            return null;
        }
        int i3 = i2 - i;
        int i4 = 0;
        while (true) {
            int i5 = this.f63746j;
            if (i < i5) {
                byte[] bArr2 = this.f63738b;
                byte b = bArr2[i];
                if (b == 37) {
                    if (bArr == null) {
                        bArr = new byte[i3];
                        System.arraycopy(bArr2, this.f63745i, bArr, 0, i4);
                    }
                    int i6 = i + 2;
                    int i7 = this.f63746j;
                    if (i6 < i7) {
                        byte[] bArr3 = this.f63738b;
                        int i8 = i + 1;
                        if (bArr3[i8] == 117) {
                            i += 5;
                            if (i < i7) {
                                try {
                                    byte[] bytes = new String(Character.toChars(C20976v.m2935a(bArr3, i6, 4, 16))).getBytes(str);
                                    System.arraycopy(bytes, 0, bArr, i4, bytes.length);
                                    i4 += bytes.length;
                                } catch (Exception e) {
                                    throw new RuntimeException(e);
                                }
                            } else {
                                throw new IllegalArgumentException("Bad %u encoding: " + this);
                            }
                        } else {
                            i4++;
                            bArr[i4] = (byte) (C20976v.m2935a(bArr3, i8, 2, 16) & 255);
                            i = i6;
                        }
                    } else {
                        throw new IllegalArgumentException("Bad % encoding: " + this);
                    }
                } else if (bArr == null) {
                    i4++;
                } else {
                    i4++;
                    bArr[i4] = b;
                }
                i++;
            } else if (bArr != null) {
                return C20975u.m2963a(bArr, 0, i4, str);
            } else {
                byte[] bArr4 = this.f63738b;
                int i9 = this.f63745i;
                return C20975u.m2963a(bArr4, i9, i5 - i9, str);
            }
        }
    }

    /* renamed from: g */
    public String mo5612g() {
        int i = this.f63745i;
        int i2 = this.f63747k;
        if (i == i2) {
            return null;
        }
        return m5627a(i, i2 - i);
    }

    /* renamed from: h */
    public String mo5611h() {
        int i = this.f63745i;
        int i2 = this.f63749m;
        if (i == i2) {
            return null;
        }
        return m5627a(i, i2 - i);
    }

    /* renamed from: i */
    public String mo5610i() {
        int i = this.f63746j;
        int i2 = this.f63747k;
        if (i == i2) {
            return null;
        }
        return m5627a(i + 1, (i2 - i) - 1);
    }

    /* renamed from: j */
    public String mo5609j() {
        int i = this.f63747k;
        int i2 = this.f63748l;
        if (i == i2) {
            return null;
        }
        return m5627a(i + 1, (i2 - i) - 1);
    }

    /* renamed from: c */
    public String m5617c(String str) {
        int i = this.f63747k;
        int i2 = this.f63748l;
        if (i == i2) {
            return null;
        }
        return C20975u.m2963a(this.f63738b, i + 1, (i2 - i) - 1, str);
    }

    /* renamed from: k */
    public boolean mo5608k() {
        return this.f63748l > this.f63747k;
    }

    /* renamed from: l */
    public String mo5607l() {
        int i = this.f63748l;
        int i2 = this.f63749m;
        if (i == i2) {
            return null;
        }
        return m5627a(i + 1, (i2 - i) - 1);
    }

    /* renamed from: a */
    public void mo5625a(MultiMap multiMap) {
        if (this.f63747k != this.f63748l) {
            this.f63751o.mo2917b();
            byte[] bArr = this.f63738b;
            int i = this.f63747k;
            UrlEncoded.decodeUtf8To(bArr, i + 1, (this.f63748l - i) - 1, multiMap, this.f63751o);
        }
    }

    /* renamed from: a */
    public void mo5624a(MultiMap multiMap, String str) throws UnsupportedEncodingException {
        if (this.f63747k != this.f63748l) {
            if (str == null || C20975u.m2957d(str)) {
                byte[] bArr = this.f63738b;
                int i = this.f63747k;
                UrlEncoded.decodeUtf8To(bArr, i + 1, (this.f63748l - i) - 1, multiMap);
                return;
            }
            byte[] bArr2 = this.f63738b;
            int i2 = this.f63747k;
            UrlEncoded.decodeTo(C20975u.m2963a(bArr2, i2 + 1, (this.f63748l - i2) - 1, str), multiMap, str);
        }
    }

    /* renamed from: m */
    public void m5606m() {
        this.f63749m = 0;
        this.f63748l = 0;
        this.f63747k = 0;
        this.f63746j = 0;
        this.f63745i = 0;
        this.f63743g = 0;
        this.f63742f = 0;
        this.f63741e = 0;
        this.f63740d = 0;
        this.f63738b = f63726p;
        this.f63739c = "";
        this.f63750n = false;
    }

    public String toString() {
        if (this.f63739c == null) {
            int i = this.f63740d;
            this.f63739c = m5627a(i, this.f63749m - i);
        }
        return this.f63739c;
    }

    /* renamed from: a */
    public void m5623a(C20979y yVar) {
        byte[] bArr = this.f63738b;
        int i = this.f63740d;
        yVar.m3609a(bArr, i, this.f63749m - i);
    }
}
