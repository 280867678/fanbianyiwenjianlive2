package com.fasterxml.jackson.core.p165d;

import com.fasterxml.jackson.core.AbstractC4811g;
import com.fasterxml.jackson.core.JsonEncoding;
import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.format.AbstractC4809c;
import com.fasterxml.jackson.core.format.MatchStrength;
import com.fasterxml.jackson.core.p167e.C4796a;
import com.fasterxml.jackson.core.p167e.C4798b;
import com.fasterxml.jackson.core.p168io.C4816c;
import com.fasterxml.jackson.core.p168io.C4818e;
import com.fasterxml.jackson.core.p168io.C4822i;
import java.io.ByteArrayInputStream;
import java.io.CharConversionException;
import java.io.DataInput;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;

/* renamed from: com.fasterxml.jackson.core.d.a */
/* loaded from: classes3.dex */
public final class C4782a {

    /* renamed from: a */
    public static final byte f14067a = -17;

    /* renamed from: b */
    public static final byte f14068b = -69;

    /* renamed from: c */
    public static final byte f14069c = -65;

    /* renamed from: d */
    private final C4816c f14070d;

    /* renamed from: e */
    private final InputStream f14071e;

    /* renamed from: f */
    private final byte[] f14072f;

    /* renamed from: g */
    private int f14073g;

    /* renamed from: h */
    private int f14074h;

    /* renamed from: i */
    private final boolean f14075i;

    /* renamed from: j */
    private boolean f14076j;

    /* renamed from: k */
    private int f14077k;

    public C4782a(C4816c cVar, InputStream inputStream) {
        this.f14076j = true;
        this.f14070d = cVar;
        this.f14071e = inputStream;
        this.f14072f = cVar.m54100e();
        this.f14073g = 0;
        this.f14074h = 0;
        this.f14075i = true;
    }

    public C4782a(C4816c cVar, byte[] bArr, int i, int i2) {
        this.f14076j = true;
        this.f14070d = cVar;
        this.f14071e = null;
        this.f14072f = bArr;
        this.f14073g = i;
        this.f14074h = i + i2;
        this.f14075i = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x005c, code lost:
        if (m54635d((r1[r5 + 1] & 255) | ((r1[r5] & 255) << 8)) != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x003f, code lost:
        if (m54635d(r1 >>> 16) != false) goto L14;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.fasterxml.jackson.core.JsonEncoding m54647a() throws java.io.IOException {
        /*
            r8 = this;
            r0 = 4
            boolean r1 = r8.m54646a(r0)
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L42
            byte[] r1 = r8.f14072f
            int r5 = r8.f14073g
            r6 = r1[r5]
            int r6 = r6 << 24
            int r7 = r5 + 1
            r7 = r1[r7]
            r7 = r7 & 255(0xff, float:3.57E-43)
            int r7 = r7 << 16
            r6 = r6 | r7
            int r7 = r5 + 2
            r7 = r1[r7]
            r7 = r7 & 255(0xff, float:3.57E-43)
            int r7 = r7 << 8
            r6 = r6 | r7
            int r5 = r5 + 3
            r1 = r1[r5]
            r1 = r1 & 255(0xff, float:3.57E-43)
            r1 = r1 | r6
            boolean r5 = r8.m54638b(r1)
            if (r5 == 0) goto L32
            goto L5e
        L32:
            boolean r5 = r8.m54636c(r1)
            if (r5 == 0) goto L39
            goto L5e
        L39:
            int r1 = r1 >>> 16
            boolean r1 = r8.m54635d(r1)
            if (r1 == 0) goto L5f
            goto L5e
        L42:
            boolean r1 = r8.m54646a(r2)
            if (r1 == 0) goto L5f
            byte[] r1 = r8.f14072f
            int r5 = r8.f14073g
            r6 = r1[r5]
            r6 = r6 & 255(0xff, float:3.57E-43)
            int r6 = r6 << 8
            int r5 = r5 + r3
            r1 = r1[r5]
            r1 = r1 & 255(0xff, float:3.57E-43)
            r1 = r1 | r6
            boolean r1 = r8.m54635d(r1)
            if (r1 == 0) goto L5f
        L5e:
            r4 = 1
        L5f:
            if (r4 != 0) goto L64
            com.fasterxml.jackson.core.JsonEncoding r0 = com.fasterxml.jackson.core.JsonEncoding.UTF8
            goto L8a
        L64:
            int r1 = r8.f14077k
            if (r1 == r3) goto L88
            if (r1 == r2) goto L7e
            if (r1 != r0) goto L76
            boolean r0 = r8.f14076j
            if (r0 == 0) goto L73
            com.fasterxml.jackson.core.JsonEncoding r0 = com.fasterxml.jackson.core.JsonEncoding.UTF32_BE
            goto L8a
        L73:
            com.fasterxml.jackson.core.JsonEncoding r0 = com.fasterxml.jackson.core.JsonEncoding.UTF32_LE
            goto L8a
        L76:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "Internal error"
            r0.<init>(r1)
            throw r0
        L7e:
            boolean r0 = r8.f14076j
            if (r0 == 0) goto L85
            com.fasterxml.jackson.core.JsonEncoding r0 = com.fasterxml.jackson.core.JsonEncoding.UTF16_BE
            goto L8a
        L85:
            com.fasterxml.jackson.core.JsonEncoding r0 = com.fasterxml.jackson.core.JsonEncoding.UTF16_LE
            goto L8a
        L88:
            com.fasterxml.jackson.core.JsonEncoding r0 = com.fasterxml.jackson.core.JsonEncoding.UTF8
        L8a:
            com.fasterxml.jackson.core.io.c r1 = r8.f14070d
            r1.m54117a(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.p165d.C4782a.m54647a():com.fasterxml.jackson.core.JsonEncoding");
    }

    /* renamed from: a */
    public static int m54641a(DataInput dataInput) throws IOException {
        int readUnsignedByte = dataInput.readUnsignedByte();
        if (readUnsignedByte != 239) {
            return readUnsignedByte;
        }
        int readUnsignedByte2 = dataInput.readUnsignedByte();
        if (readUnsignedByte2 == 187) {
            int readUnsignedByte3 = dataInput.readUnsignedByte();
            if (readUnsignedByte3 == 191) {
                return dataInput.readUnsignedByte();
            }
            throw new IOException("Unexpected byte 0x" + Integer.toHexString(readUnsignedByte3) + " following 0xEF 0xBB; should get 0xBF as part of UTF-8 BOM");
        }
        throw new IOException("Unexpected byte 0x" + Integer.toHexString(readUnsignedByte2) + " following 0xEF; should get 0xBB as part of UTF-8 BOM");
    }

    /* renamed from: b */
    public Reader m54639b() throws IOException {
        JsonEncoding b = this.f14070d.m54111b();
        int bits = b.bits();
        if (bits == 8 || bits == 16) {
            InputStream inputStream = this.f14071e;
            if (inputStream == null) {
                inputStream = new ByteArrayInputStream(this.f14072f, this.f14073g, this.f14074h);
            } else {
                int i = this.f14073g;
                int i2 = this.f14074h;
                if (i < i2) {
                    inputStream = new C4818e(this.f14070d, inputStream, this.f14072f, i, i2);
                }
            }
            return new InputStreamReader(inputStream, b.getJavaName());
        } else if (bits == 32) {
            C4816c cVar = this.f14070d;
            return new C4822i(cVar, this.f14071e, this.f14072f, this.f14073g, this.f14074h, cVar.m54111b().isBigEndian());
        } else {
            throw new RuntimeException("Internal error");
        }
    }

    /* renamed from: a */
    public JsonParser m54645a(int i, AbstractC4811g gVar, C4796a aVar, C4798b bVar, int i2) throws IOException {
        if (m54647a() != JsonEncoding.UTF8 || !JsonFactory.Feature.CANONICALIZE_FIELD_NAMES.enabledIn(i2)) {
            return new C4790g(this.f14070d, i, m54639b(), gVar, bVar.m54172b(i2));
        }
        return new C4793j(this.f14070d, i, this.f14071e, gVar, aVar.m54217b(i2), this.f14072f, this.f14073g, this.f14074h, this.f14075i);
    }

    /* renamed from: a */
    public static MatchStrength m54644a(AbstractC4809c cVar) throws IOException {
        if (!cVar.mo54134a()) {
            return MatchStrength.INCONCLUSIVE;
        }
        byte b = cVar.mo54132b();
        if (b == -17) {
            if (!cVar.mo54134a()) {
                return MatchStrength.INCONCLUSIVE;
            }
            if (cVar.mo54132b() != -69) {
                return MatchStrength.NO_MATCH;
            }
            if (!cVar.mo54134a()) {
                return MatchStrength.INCONCLUSIVE;
            }
            if (cVar.mo54132b() != -65) {
                return MatchStrength.NO_MATCH;
            }
            if (!cVar.mo54134a()) {
                return MatchStrength.INCONCLUSIVE;
            }
            b = cVar.mo54132b();
        }
        int a = m54643a(cVar, b);
        if (a < 0) {
            return MatchStrength.INCONCLUSIVE;
        }
        if (a == 123) {
            int b2 = m54637b(cVar);
            if (b2 < 0) {
                return MatchStrength.INCONCLUSIVE;
            }
            if (b2 == 34 || b2 == 125) {
                return MatchStrength.SOLID_MATCH;
            }
            return MatchStrength.NO_MATCH;
        } else if (a == 91) {
            int b3 = m54637b(cVar);
            if (b3 < 0) {
                return MatchStrength.INCONCLUSIVE;
            }
            if (b3 == 93 || b3 == 91) {
                return MatchStrength.SOLID_MATCH;
            }
            return MatchStrength.SOLID_MATCH;
        } else {
            MatchStrength matchStrength = MatchStrength.WEAK_MATCH;
            if (a == 34) {
                return matchStrength;
            }
            if (a <= 57 && a >= 48) {
                return matchStrength;
            }
            if (a == 45) {
                int b4 = m54637b(cVar);
                if (b4 < 0) {
                    return MatchStrength.INCONCLUSIVE;
                }
                return (b4 > 57 || b4 < 48) ? MatchStrength.NO_MATCH : matchStrength;
            } else if (a == 110) {
                return m54642a(cVar, "ull", matchStrength);
            } else {
                if (a == 116) {
                    return m54642a(cVar, "rue", matchStrength);
                }
                if (a == 102) {
                    return m54642a(cVar, "alse", matchStrength);
                }
                return MatchStrength.NO_MATCH;
            }
        }
    }

    /* renamed from: a */
    private static MatchStrength m54642a(AbstractC4809c cVar, String str, MatchStrength matchStrength) throws IOException {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!cVar.mo54134a()) {
                return MatchStrength.INCONCLUSIVE;
            }
            if (cVar.mo54132b() != str.charAt(i)) {
                return MatchStrength.NO_MATCH;
            }
        }
        return matchStrength;
    }

    /* renamed from: b */
    private static int m54637b(AbstractC4809c cVar) throws IOException {
        if (!cVar.mo54134a()) {
            return -1;
        }
        return m54643a(cVar, cVar.mo54132b());
    }

    /* renamed from: a */
    private static int m54643a(AbstractC4809c cVar, byte b) throws IOException {
        while (true) {
            int i = b & 255;
            if (i != 32 && i != 13 && i != 10 && i != 9) {
                return i;
            }
            if (!cVar.mo54134a()) {
                return -1;
            }
            b = cVar.mo54132b();
        }
    }

    /* renamed from: b */
    private boolean m54638b(int i) throws IOException {
        if (i == -16842752) {
            m54640a("3412");
        } else if (i == -131072) {
            this.f14073g += 4;
            this.f14077k = 4;
            this.f14076j = false;
            return true;
        } else if (i == 65279) {
            this.f14076j = true;
            this.f14073g += 4;
            this.f14077k = 4;
            return true;
        } else if (i == 65534) {
            m54640a("2143");
        }
        int i2 = i >>> 16;
        if (i2 == 65279) {
            this.f14073g += 2;
            this.f14077k = 2;
            this.f14076j = true;
            return true;
        } else if (i2 == 65534) {
            this.f14073g += 2;
            this.f14077k = 2;
            this.f14076j = false;
            return true;
        } else if ((i >>> 8) != 15711167) {
            return false;
        } else {
            this.f14073g += 3;
            this.f14077k = 1;
            this.f14076j = true;
            return true;
        }
    }

    /* renamed from: c */
    private boolean m54636c(int i) throws IOException {
        if ((i >> 8) == 0) {
            this.f14076j = true;
        } else if ((16777215 & i) == 0) {
            this.f14076j = false;
        } else if (((-16711681) & i) == 0) {
            m54640a("3412");
        } else if ((i & (-65281)) != 0) {
            return false;
        } else {
            m54640a("2143");
        }
        this.f14077k = 4;
        return true;
    }

    /* renamed from: d */
    private boolean m54635d(int i) {
        if ((65280 & i) == 0) {
            this.f14076j = true;
        } else if ((i & 255) != 0) {
            return false;
        } else {
            this.f14076j = false;
        }
        this.f14077k = 2;
        return true;
    }

    /* renamed from: a */
    private void m54640a(String str) throws IOException {
        throw new CharConversionException("Unsupported UCS-4 endianness (" + str + ") detected");
    }

    /* renamed from: a */
    protected boolean m54646a(int i) throws IOException {
        int i2;
        int i3 = this.f14074h - this.f14073g;
        while (i3 < i) {
            InputStream inputStream = this.f14071e;
            if (inputStream == null) {
                i2 = -1;
            } else {
                byte[] bArr = this.f14072f;
                int i4 = this.f14074h;
                i2 = inputStream.read(bArr, i4, bArr.length - i4);
            }
            if (i2 < 1) {
                return false;
            }
            this.f14074h += i2;
            i3 += i2;
        }
        return true;
    }
}
