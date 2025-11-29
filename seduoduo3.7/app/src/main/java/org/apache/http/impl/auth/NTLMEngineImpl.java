package org.apache.http.impl.auth;

import java.nio.charset.Charset;
import java.security.Key;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.util.Arrays;
import java.util.Locale;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.apache.commons.codec.binary.Base64;
import org.apache.http.Consts;

/* loaded from: classes3.dex */
public final class NTLMEngineImpl implements NTLMEngine {

    /* renamed from: a */
    public static final Charset f43107a = Charset.forName("UnicodeLittleUnmarked");

    /* renamed from: b */
    public static final Charset f43108b = Consts.f42555b;

    /* renamed from: c */
    public static final SecureRandom f43109c;

    /* renamed from: d */
    public static final byte[] f43110d;

    /* renamed from: e */
    public static final byte[] f43111e;

    /* renamed from: f */
    public static final byte[] f43112f;

    /* renamed from: g */
    public static final byte[] f43113g;

    /* renamed from: h */
    public static final byte[] f43114h;

    /* renamed from: i */
    public static final byte[] f43115i;

    /* renamed from: j */
    public static final String f43116j;

    /* loaded from: classes3.dex */
    static class Handle {
    }

    /* loaded from: classes3.dex */
    enum Mode {
        CLIENT,
        SERVER
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static class NTLMMessage {

        /* renamed from: a */
        public byte[] f43157a;

        /* renamed from: b */
        public int f43158b;

        public NTLMMessage() {
            this.f43157a = null;
            this.f43158b = 0;
        }

        /* renamed from: a */
        public void m1556a(byte[] bArr, int i) throws NTLMEngineException {
            byte[] bArr2 = this.f43157a;
            if (bArr2.length >= bArr.length + i) {
                System.arraycopy(bArr2, i, bArr, 0, bArr.length);
                return;
            }
            throw new NTLMEngineException("NTLM: Message too short");
        }

        /* renamed from: b */
        public void m1554b(int i) {
            m1560a((byte) (i & 255));
            m1560a((byte) ((i >> 8) & 255));
        }

        /* renamed from: c */
        public int m1553c() {
            return this.f43158b;
        }

        /* renamed from: d */
        public int m1550d(int i) throws NTLMEngineException {
            return NTLMEngineImpl.m1594f(this.f43157a, i);
        }

        /* renamed from: c */
        public byte[] m1552c(int i) throws NTLMEngineException {
            return NTLMEngineImpl.m1597e(this.f43157a, i);
        }

        /* renamed from: d */
        public String m1551d() {
            return new String(Base64.m2407f(m1555b()), Consts.f42555b);
        }

        /* renamed from: b */
        public byte[] m1555b() {
            if (this.f43157a == null) {
                mo1544a();
            }
            byte[] bArr = this.f43157a;
            int length = bArr.length;
            int i = this.f43158b;
            if (length > i) {
                byte[] bArr2 = new byte[i];
                System.arraycopy(bArr, 0, bArr2, 0, i);
                this.f43157a = bArr2;
            }
            return this.f43157a;
        }

        public NTLMMessage(byte[] bArr, int i) throws NTLMEngineException {
            this.f43157a = null;
            this.f43158b = 0;
            this.f43157a = bArr;
            if (this.f43157a.length >= NTLMEngineImpl.f43110d.length) {
                for (int i2 = 0; i2 < NTLMEngineImpl.f43110d.length; i2++) {
                    if (this.f43157a[i2] != NTLMEngineImpl.f43110d[i2]) {
                        throw new NTLMEngineException("NTLM message expected - instead got unrecognized bytes");
                    }
                }
                int d = m1550d(NTLMEngineImpl.f43110d.length);
                if (d == i) {
                    this.f43158b = this.f43157a.length;
                    return;
                }
                throw new NTLMEngineException("NTLM type " + Integer.toString(i) + " message expected - instead got type " + Integer.toString(d));
            }
            throw new NTLMEngineException("NTLM message decoding error - packet too short");
        }

        /* renamed from: a */
        public void m1558a(int i, int i2) {
            this.f43157a = new byte[i];
            this.f43158b = 0;
            m1557a(NTLMEngineImpl.f43110d);
            m1559a(i2);
        }

        /* renamed from: a */
        public void m1560a(byte b) {
            byte[] bArr = this.f43157a;
            int i = this.f43158b;
            bArr[i] = b;
            this.f43158b = i + 1;
        }

        /* renamed from: a */
        public void m1557a(byte[] bArr) {
            if (bArr != null) {
                for (byte b : bArr) {
                    byte[] bArr2 = this.f43157a;
                    int i = this.f43158b;
                    bArr2[i] = b;
                    this.f43158b = i + 1;
                }
            }
        }

        /* renamed from: a */
        public void m1559a(int i) {
            m1560a((byte) (i & 255));
            m1560a((byte) ((i >> 8) & 255));
            m1560a((byte) ((i >> 16) & 255));
            m1560a((byte) ((i >> 24) & 255));
        }

        /* renamed from: a */
        public void mo1544a() {
            throw new RuntimeException("Message builder not implemented for " + getClass().getName());
        }
    }

    /* loaded from: classes3.dex */
    static class Type1Message extends NTLMMessage {

        /* renamed from: c */
        public final byte[] f43159c = null;

        /* renamed from: d */
        public final byte[] f43160d = null;

        /* renamed from: e */
        public final int f43161e = m1549e();

        @Override // org.apache.http.impl.auth.NTLMEngineImpl.NTLMMessage
        /* renamed from: a */
        public void mo1544a() {
            byte[] bArr = this.f43160d;
            int i = 0;
            int length = bArr != null ? bArr.length : 0;
            byte[] bArr2 = this.f43159c;
            if (bArr2 != null) {
                i = bArr2.length;
            }
            m1558a(i + 40 + length, 1);
            m1559a(this.f43161e);
            m1554b(length);
            m1554b(length);
            m1559a(i + 32 + 8);
            m1554b(i);
            m1554b(i);
            m1559a(40);
            m1554b(261);
            m1559a(2600);
            m1554b(3840);
            byte[] bArr3 = this.f43159c;
            if (bArr3 != null) {
                m1557a(bArr3);
            }
            byte[] bArr4 = this.f43160d;
            if (bArr4 != null) {
                m1557a(bArr4);
            }
        }

        /* renamed from: e */
        public final int m1549e() {
            return -1576500735;
        }
    }

    /* loaded from: classes3.dex */
    static class Type2Message extends NTLMMessage {

        /* renamed from: c */
        public final byte[] f43162c;

        /* renamed from: d */
        public String f43163d;

        /* renamed from: e */
        public byte[] f43164e;

        /* renamed from: f */
        public final int f43165f;

        public Type2Message(String str) throws NTLMEngineException {
            this(Base64.m2408e(str.getBytes(NTLMEngineImpl.f43108b)));
        }

        /* renamed from: e */
        public byte[] m1548e() {
            return this.f43162c;
        }

        /* renamed from: f */
        public int m1547f() {
            return this.f43165f;
        }

        /* renamed from: g */
        public String m1546g() {
            return this.f43163d;
        }

        /* renamed from: h */
        public byte[] m1545h() {
            return this.f43164e;
        }

        public Type2Message(byte[] bArr) throws NTLMEngineException {
            super(bArr, 2);
            this.f43162c = new byte[8];
            m1556a(this.f43162c, 24);
            this.f43165f = m1550d(20);
            this.f43163d = null;
            if (m1553c() >= 20) {
                byte[] c = m1552c(12);
                if (c.length != 0) {
                    this.f43163d = new String(c, NTLMEngineImpl.m1624b(this.f43165f));
                }
            }
            this.f43164e = null;
            if (m1553c() >= 48) {
                byte[] c2 = m1552c(40);
                if (c2.length != 0) {
                    this.f43164e = c2;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static class Type3Message extends NTLMMessage {

        /* renamed from: c */
        public final byte[] f43166c;

        /* renamed from: d */
        public final byte[] f43167d;

        /* renamed from: e */
        public final int f43168e;

        /* renamed from: f */
        public final byte[] f43169f;

        /* renamed from: g */
        public final byte[] f43170g;

        /* renamed from: h */
        public final byte[] f43171h;

        /* renamed from: i */
        public byte[] f43172i;

        /* renamed from: j */
        public byte[] f43173j;

        /* renamed from: k */
        public final byte[] f43174k;

        /* renamed from: l */
        public final byte[] f43175l;

        /* renamed from: m */
        public final boolean f43176m;

        public Type3Message(String str, String str2, String str3, String str4, byte[] bArr, int i, String str5, byte[] bArr2) throws NTLMEngineException {
            this(str, str2, str3, str4, bArr, i, str5, bArr2, null, null, null);
        }

        @Override // org.apache.http.impl.auth.NTLMEngineImpl.NTLMMessage
        /* renamed from: a */
        public void mo1544a() {
            int length = this.f43173j.length;
            int length2 = this.f43172i.length;
            byte[] bArr = this.f43169f;
            int length3 = bArr != null ? bArr.length : 0;
            byte[] bArr2 = this.f43170g;
            int length4 = bArr2 != null ? bArr2.length : 0;
            int length5 = this.f43171h.length;
            byte[] bArr3 = this.f43174k;
            int length6 = bArr3 != null ? bArr3.length : 0;
            int i = (this.f43176m ? 16 : 0) + 72;
            int i2 = i + length2;
            int i3 = i2 + length;
            int i4 = i3 + length3;
            int i5 = i4 + length5;
            int i6 = i5 + length4;
            m1558a(i6 + length6, 3);
            m1554b(length2);
            m1554b(length2);
            m1559a(i);
            m1554b(length);
            m1554b(length);
            m1559a(i2);
            m1554b(length3);
            m1554b(length3);
            m1559a(i3);
            m1554b(length5);
            m1554b(length5);
            m1559a(i4);
            m1554b(length4);
            m1554b(length4);
            m1559a(i5);
            m1554b(length6);
            m1554b(length6);
            m1559a(i6);
            m1559a(this.f43168e);
            m1554b(261);
            m1559a(2600);
            m1554b(3840);
            int i7 = -1;
            if (this.f43176m) {
                i7 = this.f43158b;
                this.f43158b = i7 + 16;
            }
            m1557a(this.f43172i);
            m1557a(this.f43173j);
            m1557a(this.f43169f);
            m1557a(this.f43171h);
            m1557a(this.f43170g);
            byte[] bArr4 = this.f43174k;
            if (bArr4 != null) {
                m1557a(bArr4);
            }
            if (this.f43176m) {
                HMACMD5 hmacmd5 = new HMACMD5(this.f43175l);
                hmacmd5.m1567a(this.f43166c);
                hmacmd5.m1567a(this.f43167d);
                hmacmd5.m1567a(this.f43157a);
                byte[] a = hmacmd5.m1568a();
                System.arraycopy(a, 0, this.f43157a, i7, a.length);
            }
        }

        public Type3Message(String str, String str2, String str3, String str4, byte[] bArr, int i, String str5, byte[] bArr2, Certificate certificate, byte[] bArr3, byte[] bArr4) throws NTLMEngineException {
            this(NTLMEngineImpl.f43109c, System.currentTimeMillis(), str, str2, str3, str4, bArr, i, str5, bArr2, certificate, bArr3, bArr4);
        }

        public Type3Message(Random random, long j, String str, String str2, String str3, String str4, byte[] bArr, int i, String str5, byte[] bArr2, Certificate certificate, byte[] bArr3, byte[] bArr4) throws NTLMEngineException {
            byte[] bArr5;
            byte[] bArr6;
            if (random != null) {
                this.f43168e = i;
                this.f43166c = bArr3;
                this.f43167d = bArr4;
                String f = NTLMEngineImpl.m1595f(str2);
                String e = NTLMEngineImpl.m1598e(str);
                if (certificate != null) {
                    byte[] a = m1543a(bArr2, certificate);
                    this.f43176m = true;
                    bArr5 = a;
                } else {
                    this.f43176m = false;
                    bArr5 = bArr2;
                }
                CipherGen cipherGen = new CipherGen(random, j, e, str3, str4, bArr, str5, bArr5);
                try {
                    if ((8388608 & i) != 0 && bArr2 != null && str5 != null) {
                        this.f43173j = cipherGen.m1572q();
                        this.f43172i = cipherGen.m1581h();
                        if ((i & 128) != 0) {
                            bArr6 = cipherGen.m1580i();
                        } else {
                            bArr6 = cipherGen.m1571r();
                        }
                    } else if ((524288 & i) != 0) {
                        this.f43173j = cipherGen.m1579j();
                        this.f43172i = cipherGen.m1586c();
                        if ((i & 128) != 0) {
                            bArr6 = cipherGen.m1580i();
                        } else {
                            bArr6 = cipherGen.m1578k();
                        }
                    } else {
                        this.f43173j = cipherGen.m1576m();
                        this.f43172i = cipherGen.m1584e();
                        if ((i & 128) != 0) {
                            bArr6 = cipherGen.m1580i();
                        } else {
                            bArr6 = cipherGen.m1575n();
                        }
                    }
                } catch (NTLMEngineException unused) {
                    this.f43173j = new byte[0];
                    this.f43172i = cipherGen.m1584e();
                    if ((i & 128) != 0) {
                        bArr6 = cipherGen.m1580i();
                    } else {
                        bArr6 = cipherGen.m1583f();
                    }
                }
                byte[] bArr7 = null;
                if ((i & 16) != 0) {
                    if ((1073741824 & i) != 0) {
                        this.f43175l = cipherGen.m1570s();
                        this.f43174k = NTLMEngineImpl.m1627a(this.f43175l, bArr6);
                    } else {
                        this.f43174k = bArr6;
                        this.f43175l = this.f43174k;
                    }
                } else if (!this.f43176m) {
                    this.f43174k = null;
                    this.f43175l = null;
                } else {
                    throw new NTLMEngineException("Cannot sign/seal: no exported session key");
                }
                Charset b = NTLMEngineImpl.m1624b(i);
                this.f43170g = f != null ? f.getBytes(b) : null;
                this.f43169f = e != null ? e.toUpperCase(Locale.ROOT).getBytes(b) : bArr7;
                this.f43171h = str3.getBytes(b);
                return;
            }
            throw new NTLMEngineException("Random generator not available");
        }

        /* renamed from: a */
        public final byte[] m1543a(byte[] bArr, Certificate certificate) throws NTLMEngineException {
            byte[] bArr2 = new byte[bArr.length + 8 + 20];
            int length = bArr.length - 4;
            System.arraycopy(bArr, 0, bArr2, 0, length);
            NTLMEngineImpl.m1617b(bArr2, 6, length);
            NTLMEngineImpl.m1617b(bArr2, 4, length + 2);
            NTLMEngineImpl.m1628a(bArr2, 2, length + 4);
            NTLMEngineImpl.m1617b(bArr2, 10, length + 8);
            NTLMEngineImpl.m1617b(bArr2, 16, length + 10);
            try {
                byte[] digest = MessageDigest.getInstance("SHA-256").digest(certificate.getEncoded());
                byte[] bArr3 = new byte[NTLMEngineImpl.f43115i.length + 20 + digest.length];
                NTLMEngineImpl.m1628a(bArr3, 53, 16);
                System.arraycopy(NTLMEngineImpl.f43115i, 0, bArr3, 20, NTLMEngineImpl.f43115i.length);
                System.arraycopy(digest, 0, bArr3, NTLMEngineImpl.f43115i.length + 20, digest.length);
                System.arraycopy(NTLMEngineImpl.m1599e().digest(bArr3), 0, bArr2, length + 12, 16);
                return bArr2;
            } catch (NoSuchAlgorithmException e) {
                throw new NTLMEngineException(e.getMessage(), e);
            } catch (CertificateEncodingException e2) {
                throw new NTLMEngineException(e2.getMessage(), e2);
            }
        }
    }

    static {
        SecureRandom secureRandom;
        try {
            secureRandom = SecureRandom.getInstance("SHA1PRNG");
        } catch (Exception unused) {
            secureRandom = null;
        }
        f43109c = secureRandom;
        f43110d = m1593g("NTLMSSP");
        f43111e = m1593g("session key to server-to-client signing key magic constant");
        f43112f = m1593g("session key to client-to-server signing key magic constant");
        f43113g = m1593g("session key to server-to-client sealing key magic constant");
        f43114h = m1593g("session key to client-to-server sealing key magic constant");
        f43115i = "tls-server-end-point:".getBytes(Consts.f42555b);
        f43116j = new Type1Message().m1551d();
    }

    /* renamed from: a */
    public static int m1638a(int i, int i2) {
        return (i >>> (32 - i2)) | (i << i2);
    }

    /* renamed from: a */
    public static int m1637a(int i, int i2, int i3) {
        return ((~i) & i3) | (i2 & i);
    }

    /* renamed from: b */
    public static int m1623b(int i, int i2, int i3) {
        return (i & i3) | (i & i2) | (i2 & i3);
    }

    /* renamed from: c */
    public static int m1613c(int i, int i2, int i3) {
        return (i ^ i2) ^ i3;
    }

    /* renamed from: e */
    public static byte[] m1597e(byte[] bArr, int i) {
        int g = m1592g(bArr, i);
        int f = m1594f(bArr, i + 4);
        if (bArr.length < f + g) {
            return new byte[g];
        }
        byte[] bArr2 = new byte[g];
        System.arraycopy(bArr, f, bArr2, 0, g);
        return bArr2;
    }

    /* renamed from: f */
    public static int m1594f(byte[] bArr, int i) {
        if (bArr.length < i + 4) {
            return 0;
        }
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    /* renamed from: g */
    public static byte[] m1593g(String str) {
        byte[] bytes = str.getBytes(Consts.f42555b);
        byte[] bArr = new byte[bytes.length + 1];
        System.arraycopy(bytes, 0, bArr, 0, bytes.length);
        bArr[bytes.length] = 0;
        return bArr;
    }

    /* renamed from: h */
    public static byte[] m1591h(String str) throws NTLMEngineException {
        try {
            byte[] bytes = str.toUpperCase(Locale.ROOT).getBytes(Consts.f42555b);
            byte[] bArr = new byte[14];
            System.arraycopy(bytes, 0, bArr, 0, Math.min(bytes.length, 14));
            Key d = m1602d(bArr, 0);
            Key d2 = m1602d(bArr, 7);
            byte[] bytes2 = "KGS!@#$%".getBytes(Consts.f42555b);
            Cipher cipher = Cipher.getInstance("DES/ECB/NoPadding");
            cipher.init(1, d);
            byte[] doFinal = cipher.doFinal(bytes2);
            cipher.init(1, d2);
            byte[] doFinal2 = cipher.doFinal(bytes2);
            byte[] bArr2 = new byte[16];
            System.arraycopy(doFinal, 0, bArr2, 0, 8);
            System.arraycopy(doFinal2, 0, bArr2, 8, 8);
            return bArr2;
        } catch (Exception e) {
            throw new NTLMEngineException(e.getMessage(), e);
        }
    }

    /* renamed from: i */
    public static byte[] m1590i(String str) throws NTLMEngineException {
        Charset charset = f43107a;
        if (charset != null) {
            byte[] bytes = str.getBytes(charset);
            MD4 md4 = new MD4();
            md4.m1565a(bytes);
            return md4.m1566a();
        }
        throw new NTLMEngineException("Unicode not supported");
    }

    /* renamed from: j */
    public static String m1589j(String str) {
        if (str == null) {
            return null;
        }
        int indexOf = str.indexOf(46);
        return indexOf != -1 ? str.substring(0, indexOf) : str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static class HMACMD5 {

        /* renamed from: c */
        public final MessageDigest f43147c = NTLMEngineImpl.m1599e();

        /* renamed from: a */
        public final byte[] f43145a = new byte[64];

        /* renamed from: b */
        public final byte[] f43146b = new byte[64];

        public HMACMD5(byte[] bArr) {
            int length = bArr.length;
            if (length > 64) {
                this.f43147c.update(bArr);
                bArr = this.f43147c.digest();
                length = bArr.length;
            }
            int i = 0;
            while (i < length) {
                this.f43145a[i] = (byte) (54 ^ bArr[i]);
                this.f43146b[i] = (byte) (92 ^ bArr[i]);
                i++;
            }
            while (i < 64) {
                this.f43145a[i] = 54;
                this.f43146b[i] = 92;
                i++;
            }
            this.f43147c.reset();
            this.f43147c.update(this.f43145a);
        }

        /* renamed from: a */
        public byte[] m1568a() {
            byte[] digest = this.f43147c.digest();
            this.f43147c.update(this.f43146b);
            return this.f43147c.digest(digest);
        }

        /* renamed from: a */
        public void m1567a(byte[] bArr) {
            this.f43147c.update(bArr);
        }
    }

    /* renamed from: d */
    public static byte[] m1603d(Random random) {
        byte[] bArr = new byte[16];
        synchronized (random) {
            random.nextBytes(bArr);
        }
        return bArr;
    }

    /* renamed from: f */
    public static String m1595f(String str) {
        return m1589j(str);
    }

    /* renamed from: c */
    public static byte[] m1610c(Random random) {
        byte[] bArr = new byte[8];
        synchronized (random) {
            random.nextBytes(bArr);
        }
        return bArr;
    }

    /* renamed from: g */
    public static int m1592g(byte[] bArr, int i) {
        if (bArr.length < i + 2) {
            return 0;
        }
        return ((bArr[i + 1] & 255) << 8) | (bArr[i] & 255);
    }

    /* renamed from: d */
    public static byte[] m1604d(String str, String str2, byte[] bArr) throws NTLMEngineException {
        if (f43107a != null) {
            HMACMD5 hmacmd5 = new HMACMD5(bArr);
            hmacmd5.m1567a(str2.toUpperCase(Locale.ROOT).getBytes(f43107a));
            if (str != null) {
                hmacmd5.m1567a(str.getBytes(f43107a));
            }
            return hmacmd5.m1568a();
        }
        throw new NTLMEngineException("Unicode not supported");
    }

    /* renamed from: e */
    public static byte[] m1596e(byte[] bArr, byte[] bArr2, byte[] bArr3) throws NTLMEngineException {
        try {
            MessageDigest e = m1599e();
            e.update(bArr2);
            e.update(bArr3);
            byte[] digest = e.digest();
            byte[] bArr4 = new byte[8];
            System.arraycopy(digest, 0, bArr4, 0, 8);
            return m1601d(bArr, bArr4);
        } catch (Exception e2) {
            if (e2 instanceof NTLMEngineException) {
                throw ((NTLMEngineException) e2);
            }
            throw new NTLMEngineException(e2.getMessage(), e2);
        }
    }

    /* renamed from: a */
    public static String m1633a(String str, String str2, String str3, String str4, byte[] bArr, int i, String str5, byte[] bArr2) throws NTLMEngineException {
        return new Type3Message(str4, str3, str, str2, bArr, i, str5, bArr2).m1551d();
    }

    /* renamed from: b */
    public static String m1621b(String str, String str2) {
        return f43116j;
    }

    /* renamed from: c */
    public static byte[] m1608c(byte[] bArr, byte[] bArr2) throws NTLMEngineException {
        HMACMD5 hmacmd5 = new HMACMD5(bArr2);
        hmacmd5.m1567a(bArr);
        return hmacmd5.m1568a();
    }

    /* renamed from: a */
    public static byte[] m1627a(byte[] bArr, byte[] bArr2) throws NTLMEngineException {
        try {
            Cipher cipher = Cipher.getInstance("RC4");
            cipher.init(1, new SecretKeySpec(bArr2, "RC4"));
            return cipher.doFinal(bArr);
        } catch (Exception e) {
            throw new NTLMEngineException(e.getMessage(), e);
        }
    }

    /* renamed from: b */
    public static Charset m1624b(int i) throws NTLMEngineException {
        if ((i & 1) == 0) {
            return f43108b;
        }
        Charset charset = f43107a;
        if (charset != null) {
            return charset;
        }
        throw new NTLMEngineException("Unicode not supported");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static class MD4 {

        /* renamed from: a */
        public int f43148a = 1732584193;

        /* renamed from: b */
        public int f43149b = -271733879;

        /* renamed from: c */
        public int f43150c = -1732584194;

        /* renamed from: d */
        public int f43151d = 271733878;

        /* renamed from: e */
        public long f43152e = 0;

        /* renamed from: f */
        public final byte[] f43153f = new byte[64];

        /* renamed from: a */
        public void m1565a(byte[] bArr) {
            byte[] bArr2;
            int i = (int) (this.f43152e & 63);
            int i2 = 0;
            while (true) {
                int length = (bArr.length - i2) + i;
                bArr2 = this.f43153f;
                if (length < bArr2.length) {
                    break;
                }
                int length2 = bArr2.length - i;
                System.arraycopy(bArr, i2, bArr2, i, length2);
                this.f43152e += length2;
                i2 += length2;
                m1563b();
                i = 0;
            }
            if (i2 < bArr.length) {
                int length3 = bArr.length - i2;
                System.arraycopy(bArr, i2, bArr2, i, length3);
                this.f43152e += length3;
            }
        }

        /* renamed from: b */
        public void m1563b() {
            int[] iArr = new int[16];
            for (int i = 0; i < 16; i++) {
                byte[] bArr = this.f43153f;
                int i2 = i * 4;
                iArr[i] = (bArr[i2] & 255) + ((bArr[i2 + 1] & 255) << 8) + ((bArr[i2 + 2] & 255) << 16) + ((bArr[i2 + 3] & 255) << 24);
            }
            int i3 = this.f43148a;
            int i4 = this.f43149b;
            int i5 = this.f43150c;
            int i6 = this.f43151d;
            m1564a(iArr);
            m1562b(iArr);
            m1561c(iArr);
            this.f43148a += i3;
            this.f43149b += i4;
            this.f43150c += i5;
            this.f43151d += i6;
        }

        /* renamed from: c */
        public void m1561c(int[] iArr) {
            this.f43148a = NTLMEngineImpl.m1638a(this.f43148a + NTLMEngineImpl.m1613c(this.f43149b, this.f43150c, this.f43151d) + iArr[0] + 1859775393, 3);
            this.f43151d = NTLMEngineImpl.m1638a(this.f43151d + NTLMEngineImpl.m1613c(this.f43148a, this.f43149b, this.f43150c) + iArr[8] + 1859775393, 9);
            this.f43150c = NTLMEngineImpl.m1638a(this.f43150c + NTLMEngineImpl.m1613c(this.f43151d, this.f43148a, this.f43149b) + iArr[4] + 1859775393, 11);
            this.f43149b = NTLMEngineImpl.m1638a(this.f43149b + NTLMEngineImpl.m1613c(this.f43150c, this.f43151d, this.f43148a) + iArr[12] + 1859775393, 15);
            this.f43148a = NTLMEngineImpl.m1638a(this.f43148a + NTLMEngineImpl.m1613c(this.f43149b, this.f43150c, this.f43151d) + iArr[2] + 1859775393, 3);
            this.f43151d = NTLMEngineImpl.m1638a(this.f43151d + NTLMEngineImpl.m1613c(this.f43148a, this.f43149b, this.f43150c) + iArr[10] + 1859775393, 9);
            this.f43150c = NTLMEngineImpl.m1638a(this.f43150c + NTLMEngineImpl.m1613c(this.f43151d, this.f43148a, this.f43149b) + iArr[6] + 1859775393, 11);
            this.f43149b = NTLMEngineImpl.m1638a(this.f43149b + NTLMEngineImpl.m1613c(this.f43150c, this.f43151d, this.f43148a) + iArr[14] + 1859775393, 15);
            this.f43148a = NTLMEngineImpl.m1638a(this.f43148a + NTLMEngineImpl.m1613c(this.f43149b, this.f43150c, this.f43151d) + iArr[1] + 1859775393, 3);
            this.f43151d = NTLMEngineImpl.m1638a(this.f43151d + NTLMEngineImpl.m1613c(this.f43148a, this.f43149b, this.f43150c) + iArr[9] + 1859775393, 9);
            this.f43150c = NTLMEngineImpl.m1638a(this.f43150c + NTLMEngineImpl.m1613c(this.f43151d, this.f43148a, this.f43149b) + iArr[5] + 1859775393, 11);
            this.f43149b = NTLMEngineImpl.m1638a(this.f43149b + NTLMEngineImpl.m1613c(this.f43150c, this.f43151d, this.f43148a) + iArr[13] + 1859775393, 15);
            this.f43148a = NTLMEngineImpl.m1638a(this.f43148a + NTLMEngineImpl.m1613c(this.f43149b, this.f43150c, this.f43151d) + iArr[3] + 1859775393, 3);
            this.f43151d = NTLMEngineImpl.m1638a(this.f43151d + NTLMEngineImpl.m1613c(this.f43148a, this.f43149b, this.f43150c) + iArr[11] + 1859775393, 9);
            this.f43150c = NTLMEngineImpl.m1638a(this.f43150c + NTLMEngineImpl.m1613c(this.f43151d, this.f43148a, this.f43149b) + iArr[7] + 1859775393, 11);
            this.f43149b = NTLMEngineImpl.m1638a(this.f43149b + NTLMEngineImpl.m1613c(this.f43150c, this.f43151d, this.f43148a) + iArr[15] + 1859775393, 15);
        }

        /* renamed from: a */
        public byte[] m1566a() {
            int i = (int) (this.f43152e & 63);
            int i2 = i < 56 ? 56 - i : 120 - i;
            byte[] bArr = new byte[i2 + 8];
            bArr[0] = Byte.MIN_VALUE;
            for (int i3 = 0; i3 < 8; i3++) {
                bArr[i2 + i3] = (byte) ((this.f43152e * 8) >>> (i3 * 8));
            }
            m1565a(bArr);
            byte[] bArr2 = new byte[16];
            NTLMEngineImpl.m1628a(bArr2, this.f43148a, 0);
            NTLMEngineImpl.m1628a(bArr2, this.f43149b, 4);
            NTLMEngineImpl.m1628a(bArr2, this.f43150c, 8);
            NTLMEngineImpl.m1628a(bArr2, this.f43151d, 12);
            return bArr2;
        }

        /* renamed from: b */
        public void m1562b(int[] iArr) {
            this.f43148a = NTLMEngineImpl.m1638a(this.f43148a + NTLMEngineImpl.m1623b(this.f43149b, this.f43150c, this.f43151d) + iArr[0] + 1518500249, 3);
            this.f43151d = NTLMEngineImpl.m1638a(this.f43151d + NTLMEngineImpl.m1623b(this.f43148a, this.f43149b, this.f43150c) + iArr[4] + 1518500249, 5);
            this.f43150c = NTLMEngineImpl.m1638a(this.f43150c + NTLMEngineImpl.m1623b(this.f43151d, this.f43148a, this.f43149b) + iArr[8] + 1518500249, 9);
            this.f43149b = NTLMEngineImpl.m1638a(this.f43149b + NTLMEngineImpl.m1623b(this.f43150c, this.f43151d, this.f43148a) + iArr[12] + 1518500249, 13);
            this.f43148a = NTLMEngineImpl.m1638a(this.f43148a + NTLMEngineImpl.m1623b(this.f43149b, this.f43150c, this.f43151d) + iArr[1] + 1518500249, 3);
            this.f43151d = NTLMEngineImpl.m1638a(this.f43151d + NTLMEngineImpl.m1623b(this.f43148a, this.f43149b, this.f43150c) + iArr[5] + 1518500249, 5);
            this.f43150c = NTLMEngineImpl.m1638a(this.f43150c + NTLMEngineImpl.m1623b(this.f43151d, this.f43148a, this.f43149b) + iArr[9] + 1518500249, 9);
            this.f43149b = NTLMEngineImpl.m1638a(this.f43149b + NTLMEngineImpl.m1623b(this.f43150c, this.f43151d, this.f43148a) + iArr[13] + 1518500249, 13);
            this.f43148a = NTLMEngineImpl.m1638a(this.f43148a + NTLMEngineImpl.m1623b(this.f43149b, this.f43150c, this.f43151d) + iArr[2] + 1518500249, 3);
            this.f43151d = NTLMEngineImpl.m1638a(this.f43151d + NTLMEngineImpl.m1623b(this.f43148a, this.f43149b, this.f43150c) + iArr[6] + 1518500249, 5);
            this.f43150c = NTLMEngineImpl.m1638a(this.f43150c + NTLMEngineImpl.m1623b(this.f43151d, this.f43148a, this.f43149b) + iArr[10] + 1518500249, 9);
            this.f43149b = NTLMEngineImpl.m1638a(this.f43149b + NTLMEngineImpl.m1623b(this.f43150c, this.f43151d, this.f43148a) + iArr[14] + 1518500249, 13);
            this.f43148a = NTLMEngineImpl.m1638a(this.f43148a + NTLMEngineImpl.m1623b(this.f43149b, this.f43150c, this.f43151d) + iArr[3] + 1518500249, 3);
            this.f43151d = NTLMEngineImpl.m1638a(this.f43151d + NTLMEngineImpl.m1623b(this.f43148a, this.f43149b, this.f43150c) + iArr[7] + 1518500249, 5);
            this.f43150c = NTLMEngineImpl.m1638a(this.f43150c + NTLMEngineImpl.m1623b(this.f43151d, this.f43148a, this.f43149b) + iArr[11] + 1518500249, 9);
            this.f43149b = NTLMEngineImpl.m1638a(this.f43149b + NTLMEngineImpl.m1623b(this.f43150c, this.f43151d, this.f43148a) + iArr[15] + 1518500249, 13);
        }

        /* renamed from: a */
        public void m1564a(int[] iArr) {
            this.f43148a = NTLMEngineImpl.m1638a(this.f43148a + NTLMEngineImpl.m1637a(this.f43149b, this.f43150c, this.f43151d) + iArr[0], 3);
            this.f43151d = NTLMEngineImpl.m1638a(this.f43151d + NTLMEngineImpl.m1637a(this.f43148a, this.f43149b, this.f43150c) + iArr[1], 7);
            this.f43150c = NTLMEngineImpl.m1638a(this.f43150c + NTLMEngineImpl.m1637a(this.f43151d, this.f43148a, this.f43149b) + iArr[2], 11);
            this.f43149b = NTLMEngineImpl.m1638a(this.f43149b + NTLMEngineImpl.m1637a(this.f43150c, this.f43151d, this.f43148a) + iArr[3], 19);
            this.f43148a = NTLMEngineImpl.m1638a(this.f43148a + NTLMEngineImpl.m1637a(this.f43149b, this.f43150c, this.f43151d) + iArr[4], 3);
            this.f43151d = NTLMEngineImpl.m1638a(this.f43151d + NTLMEngineImpl.m1637a(this.f43148a, this.f43149b, this.f43150c) + iArr[5], 7);
            this.f43150c = NTLMEngineImpl.m1638a(this.f43150c + NTLMEngineImpl.m1637a(this.f43151d, this.f43148a, this.f43149b) + iArr[6], 11);
            this.f43149b = NTLMEngineImpl.m1638a(this.f43149b + NTLMEngineImpl.m1637a(this.f43150c, this.f43151d, this.f43148a) + iArr[7], 19);
            this.f43148a = NTLMEngineImpl.m1638a(this.f43148a + NTLMEngineImpl.m1637a(this.f43149b, this.f43150c, this.f43151d) + iArr[8], 3);
            this.f43151d = NTLMEngineImpl.m1638a(this.f43151d + NTLMEngineImpl.m1637a(this.f43148a, this.f43149b, this.f43150c) + iArr[9], 7);
            this.f43150c = NTLMEngineImpl.m1638a(this.f43150c + NTLMEngineImpl.m1637a(this.f43151d, this.f43148a, this.f43149b) + iArr[10], 11);
            this.f43149b = NTLMEngineImpl.m1638a(this.f43149b + NTLMEngineImpl.m1637a(this.f43150c, this.f43151d, this.f43148a) + iArr[11], 19);
            this.f43148a = NTLMEngineImpl.m1638a(this.f43148a + NTLMEngineImpl.m1637a(this.f43149b, this.f43150c, this.f43151d) + iArr[12], 3);
            this.f43151d = NTLMEngineImpl.m1638a(this.f43151d + NTLMEngineImpl.m1637a(this.f43148a, this.f43149b, this.f43150c) + iArr[13], 7);
            this.f43150c = NTLMEngineImpl.m1638a(this.f43150c + NTLMEngineImpl.m1637a(this.f43151d, this.f43148a, this.f43149b) + iArr[14], 11);
            this.f43149b = NTLMEngineImpl.m1638a(this.f43149b + NTLMEngineImpl.m1637a(this.f43150c, this.f43151d, this.f43148a) + iArr[15], 19);
        }
    }

    /* renamed from: c */
    public static byte[] m1611c(String str, String str2, byte[] bArr) throws NTLMEngineException {
        if (f43107a != null) {
            HMACMD5 hmacmd5 = new HMACMD5(bArr);
            hmacmd5.m1567a(str2.toUpperCase(Locale.ROOT).getBytes(f43107a));
            if (str != null) {
                hmacmd5.m1567a(str.toUpperCase(Locale.ROOT).getBytes(f43107a));
            }
            return hmacmd5.m1568a();
        }
        throw new NTLMEngineException("Unicode not supported");
    }

    /* renamed from: b */
    public static void m1617b(byte[] bArr, int i, int i2) {
        bArr[i2] = (byte) (i & 255);
        bArr[i2 + 1] = (byte) ((i >> 8) & 255);
    }

    /* renamed from: a */
    public static void m1630a(byte[] bArr) {
        for (int i = 0; i < bArr.length; i++) {
            byte b = bArr[i];
            if ((((b >>> 1) ^ ((((((b >>> 7) ^ (b >>> 6)) ^ (b >>> 5)) ^ (b >>> 4)) ^ (b >>> 3)) ^ (b >>> 2))) & 1) == 0) {
                bArr[i] = (byte) (bArr[i] | 1);
            } else {
                bArr[i] = (byte) (bArr[i] & (-2));
            }
        }
    }

    /* renamed from: d */
    public static byte[] m1601d(byte[] bArr, byte[] bArr2) throws NTLMEngineException {
        try {
            byte[] bArr3 = new byte[21];
            System.arraycopy(bArr, 0, bArr3, 0, 16);
            Key d = m1602d(bArr3, 0);
            Key d2 = m1602d(bArr3, 7);
            Key d3 = m1602d(bArr3, 14);
            Cipher cipher = Cipher.getInstance("DES/ECB/NoPadding");
            cipher.init(1, d);
            byte[] doFinal = cipher.doFinal(bArr2);
            cipher.init(1, d2);
            byte[] doFinal2 = cipher.doFinal(bArr2);
            cipher.init(1, d3);
            byte[] doFinal3 = cipher.doFinal(bArr2);
            byte[] bArr4 = new byte[24];
            System.arraycopy(doFinal, 0, bArr4, 0, 8);
            System.arraycopy(doFinal2, 0, bArr4, 8, 8);
            System.arraycopy(doFinal3, 0, bArr4, 16, 8);
            return bArr4;
        } catch (Exception e) {
            throw new NTLMEngineException(e.getMessage(), e);
        }
    }

    /* renamed from: a */
    public static void m1628a(byte[] bArr, int i, int i2) {
        bArr[i2] = (byte) (i & 255);
        bArr[i2 + 1] = (byte) ((i >> 8) & 255);
        bArr[i2 + 2] = (byte) ((i >> 16) & 255);
        bArr[i2 + 3] = (byte) ((i >> 24) & 255);
    }

    /* renamed from: c */
    public static byte[] m1607c(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        byte[] bArr4 = {1, 1, 0, 0};
        byte[] bArr5 = {0, 0, 0, 0};
        byte[] bArr6 = {0, 0, 0, 0};
        byte[] bArr7 = {0, 0, 0, 0};
        byte[] bArr8 = new byte[bArr4.length + bArr5.length + bArr3.length + 8 + bArr6.length + bArr2.length + bArr7.length];
        System.arraycopy(bArr4, 0, bArr8, 0, bArr4.length);
        int length = bArr4.length + 0;
        System.arraycopy(bArr5, 0, bArr8, length, bArr5.length);
        int length2 = length + bArr5.length;
        System.arraycopy(bArr3, 0, bArr8, length2, bArr3.length);
        int length3 = length2 + bArr3.length;
        System.arraycopy(bArr, 0, bArr8, length3, 8);
        int i = length3 + 8;
        System.arraycopy(bArr6, 0, bArr8, i, bArr6.length);
        int length4 = i + bArr6.length;
        System.arraycopy(bArr2, 0, bArr8, length4, bArr2.length);
        System.arraycopy(bArr7, 0, bArr8, length4 + bArr2.length, bArr7.length);
        int length5 = bArr7.length;
        return bArr8;
    }

    /* renamed from: e */
    public static String m1598e(String str) {
        return m1589j(str);
    }

    /* renamed from: e */
    public static MessageDigest m1599e() {
        try {
            return MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("MD5 message digest doesn't seem to exist - fatal error: " + e.getMessage(), e);
        }
    }

    @Override // org.apache.http.impl.auth.NTLMEngine
    /* renamed from: a */
    public String mo1635a(String str, String str2) throws NTLMEngineException {
        return m1621b(str2, str);
    }

    @Override // org.apache.http.impl.auth.NTLMEngine
    /* renamed from: a */
    public String mo1634a(String str, String str2, String str3, String str4, String str5) throws NTLMEngineException {
        Type2Message type2Message = new Type2Message(str5);
        return m1633a(str, str2, str4, str3, type2Message.m1548e(), type2Message.m1547f(), type2Message.m1546g(), type2Message.m1545h());
    }

    /* loaded from: classes3.dex */
    protected static class CipherGen {

        /* renamed from: A */
        public byte[] f43117A;

        /* renamed from: B */
        public byte[] f43118B;

        /* renamed from: a */
        public final Random f43119a;

        /* renamed from: b */
        public final long f43120b;

        /* renamed from: c */
        public final String f43121c;

        /* renamed from: d */
        public final String f43122d;

        /* renamed from: e */
        public final String f43123e;

        /* renamed from: f */
        public final byte[] f43124f;

        /* renamed from: g */
        public final String f43125g;

        /* renamed from: h */
        public final byte[] f43126h;

        /* renamed from: i */
        public byte[] f43127i;

        /* renamed from: j */
        public byte[] f43128j;

        /* renamed from: k */
        public byte[] f43129k;

        /* renamed from: l */
        public byte[] f43130l;

        /* renamed from: m */
        public byte[] f43131m;

        /* renamed from: n */
        public byte[] f43132n;

        /* renamed from: o */
        public byte[] f43133o;

        /* renamed from: p */
        public byte[] f43134p;

        /* renamed from: q */
        public byte[] f43135q;

        /* renamed from: r */
        public byte[] f43136r;

        /* renamed from: s */
        public byte[] f43137s;

        /* renamed from: t */
        public byte[] f43138t;

        /* renamed from: u */
        public byte[] f43139u;

        /* renamed from: v */
        public byte[] f43140v;

        /* renamed from: w */
        public byte[] f43141w;

        /* renamed from: x */
        public byte[] f43142x;

        /* renamed from: y */
        public byte[] f43143y;

        /* renamed from: z */
        public byte[] f43144z;

        public CipherGen(Random random, long j, String str, String str2, String str3, byte[] bArr, String str4, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6) {
            this.f43131m = null;
            this.f43132n = null;
            this.f43133o = null;
            this.f43134p = null;
            this.f43135q = null;
            this.f43136r = null;
            this.f43137s = null;
            this.f43138t = null;
            this.f43139u = null;
            this.f43140v = null;
            this.f43141w = null;
            this.f43142x = null;
            this.f43143y = null;
            this.f43144z = null;
            this.f43117A = null;
            this.f43118B = null;
            this.f43119a = random;
            this.f43120b = j;
            this.f43121c = str;
            this.f43125g = str4;
            this.f43122d = str2;
            this.f43123e = str3;
            this.f43124f = bArr;
            this.f43126h = bArr2;
            this.f43127i = bArr3;
            this.f43128j = bArr4;
            this.f43129k = bArr5;
            this.f43130l = bArr6;
        }

        /* renamed from: a */
        public byte[] m1588a() throws NTLMEngineException {
            if (this.f43127i == null) {
                this.f43127i = NTLMEngineImpl.m1610c(this.f43119a);
            }
            return this.f43127i;
        }

        /* renamed from: b */
        public byte[] m1587b() throws NTLMEngineException {
            if (this.f43128j == null) {
                this.f43128j = NTLMEngineImpl.m1610c(this.f43119a);
            }
            return this.f43128j;
        }

        /* renamed from: c */
        public byte[] m1586c() throws NTLMEngineException {
            if (this.f43141w == null) {
                byte[] a = m1588a();
                this.f43141w = new byte[24];
                System.arraycopy(a, 0, this.f43141w, 0, a.length);
                byte[] bArr = this.f43141w;
                Arrays.fill(bArr, a.length, bArr.length, (byte) 0);
            }
            return this.f43141w;
        }

        /* renamed from: d */
        public byte[] m1585d() throws NTLMEngineException {
            if (this.f43131m == null) {
                this.f43131m = NTLMEngineImpl.m1591h(this.f43123e);
            }
            return this.f43131m;
        }

        /* renamed from: e */
        public byte[] m1584e() throws NTLMEngineException {
            if (this.f43132n == null) {
                this.f43132n = NTLMEngineImpl.m1601d(m1585d(), this.f43124f);
            }
            return this.f43132n;
        }

        /* renamed from: f */
        public byte[] m1583f() throws NTLMEngineException {
            if (this.f43142x == null) {
                this.f43142x = new byte[16];
                System.arraycopy(m1585d(), 0, this.f43142x, 0, 8);
                Arrays.fill(this.f43142x, 8, 16, (byte) 0);
            }
            return this.f43142x;
        }

        /* renamed from: g */
        public byte[] m1582g() throws NTLMEngineException {
            if (this.f43136r == null) {
                this.f43136r = NTLMEngineImpl.m1611c(this.f43121c, this.f43122d, m1577l());
            }
            return this.f43136r;
        }

        /* renamed from: h */
        public byte[] m1581h() throws NTLMEngineException {
            if (this.f43137s == null) {
                this.f43137s = NTLMEngineImpl.m1600d(m1582g(), this.f43124f, m1588a());
            }
            return this.f43137s;
        }

        /* renamed from: i */
        public byte[] m1580i() throws NTLMEngineException {
            if (this.f43118B == null) {
                try {
                    byte[] bArr = new byte[14];
                    System.arraycopy(m1585d(), 0, bArr, 0, 8);
                    Arrays.fill(bArr, 8, bArr.length, (byte) -67);
                    Key d = NTLMEngineImpl.m1602d(bArr, 0);
                    Key d2 = NTLMEngineImpl.m1602d(bArr, 7);
                    byte[] bArr2 = new byte[8];
                    System.arraycopy(m1584e(), 0, bArr2, 0, bArr2.length);
                    Cipher cipher = Cipher.getInstance("DES/ECB/NoPadding");
                    cipher.init(1, d);
                    byte[] doFinal = cipher.doFinal(bArr2);
                    Cipher cipher2 = Cipher.getInstance("DES/ECB/NoPadding");
                    cipher2.init(1, d2);
                    byte[] doFinal2 = cipher2.doFinal(bArr2);
                    this.f43118B = new byte[16];
                    System.arraycopy(doFinal, 0, this.f43118B, 0, doFinal.length);
                    System.arraycopy(doFinal2, 0, this.f43118B, doFinal.length, doFinal2.length);
                } catch (Exception e) {
                    throw new NTLMEngineException(e.getMessage(), e);
                }
            }
            return this.f43118B;
        }

        /* renamed from: j */
        public byte[] m1579j() throws NTLMEngineException {
            if (this.f43140v == null) {
                this.f43140v = NTLMEngineImpl.m1596e(m1577l(), this.f43124f, m1588a());
            }
            return this.f43140v;
        }

        /* renamed from: k */
        public byte[] m1578k() throws NTLMEngineException {
            if (this.f43117A == null) {
                byte[] c = m1586c();
                byte[] bArr = this.f43124f;
                byte[] bArr2 = new byte[bArr.length + c.length];
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                System.arraycopy(c, 0, bArr2, this.f43124f.length, c.length);
                this.f43117A = NTLMEngineImpl.m1608c(bArr2, m1575n());
            }
            return this.f43117A;
        }

        /* renamed from: l */
        public byte[] m1577l() throws NTLMEngineException {
            if (this.f43133o == null) {
                this.f43133o = NTLMEngineImpl.m1590i(this.f43123e);
            }
            return this.f43133o;
        }

        /* renamed from: m */
        public byte[] m1576m() throws NTLMEngineException {
            if (this.f43134p == null) {
                this.f43134p = NTLMEngineImpl.m1601d(m1577l(), this.f43124f);
            }
            return this.f43134p;
        }

        /* renamed from: n */
        public byte[] m1575n() throws NTLMEngineException {
            if (this.f43143y == null) {
                MD4 md4 = new MD4();
                md4.m1565a(m1577l());
                this.f43143y = md4.m1566a();
            }
            return this.f43143y;
        }

        /* renamed from: o */
        public byte[] m1574o() throws NTLMEngineException {
            if (this.f43138t == null) {
                this.f43138t = NTLMEngineImpl.m1607c(m1587b(), this.f43126h, m1569t());
            }
            return this.f43138t;
        }

        /* renamed from: p */
        public byte[] m1573p() throws NTLMEngineException {
            if (this.f43135q == null) {
                this.f43135q = NTLMEngineImpl.m1604d(this.f43121c, this.f43122d, m1577l());
            }
            return this.f43135q;
        }

        /* renamed from: q */
        public byte[] m1572q() throws NTLMEngineException {
            if (this.f43139u == null) {
                this.f43139u = NTLMEngineImpl.m1600d(m1573p(), this.f43124f, m1574o());
            }
            return this.f43139u;
        }

        /* renamed from: r */
        public byte[] m1571r() throws NTLMEngineException {
            if (this.f43144z == null) {
                byte[] p = m1573p();
                byte[] bArr = new byte[16];
                System.arraycopy(m1572q(), 0, bArr, 0, 16);
                this.f43144z = NTLMEngineImpl.m1608c(bArr, p);
            }
            return this.f43144z;
        }

        /* renamed from: s */
        public byte[] m1570s() throws NTLMEngineException {
            if (this.f43129k == null) {
                this.f43129k = NTLMEngineImpl.m1603d(this.f43119a);
            }
            return this.f43129k;
        }

        /* renamed from: t */
        public byte[] m1569t() {
            if (this.f43130l == null) {
                long j = (this.f43120b + 11644473600000L) * 10000;
                this.f43130l = new byte[8];
                for (int i = 0; i < 8; i++) {
                    this.f43130l[i] = (byte) j;
                    j >>>= 8;
                }
            }
            return this.f43130l;
        }

        public CipherGen(Random random, long j, String str, String str2, String str3, byte[] bArr, String str4, byte[] bArr2) {
            this(random, j, str, str2, str3, bArr, str4, bArr2, null, null, null, null);
        }
    }

    /* renamed from: d */
    public static byte[] m1600d(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        HMACMD5 hmacmd5 = new HMACMD5(bArr);
        hmacmd5.m1567a(bArr2);
        hmacmd5.m1567a(bArr3);
        byte[] a = hmacmd5.m1568a();
        byte[] bArr4 = new byte[a.length + bArr3.length];
        System.arraycopy(a, 0, bArr4, 0, a.length);
        System.arraycopy(bArr3, 0, bArr4, a.length, bArr3.length);
        return bArr4;
    }

    /* renamed from: d */
    public static Key m1602d(byte[] bArr, int i) {
        byte[] bArr2 = new byte[7];
        System.arraycopy(bArr, i, bArr2, 0, 7);
        byte[] bArr3 = {bArr2[0], (byte) ((bArr2[0] << 7) | ((bArr2[1] & 255) >>> 1)), (byte) ((bArr2[1] << 6) | ((bArr2[2] & 255) >>> 2)), (byte) ((bArr2[2] << 5) | ((bArr2[3] & 255) >>> 3)), (byte) ((bArr2[3] << 4) | ((bArr2[4] & 255) >>> 4)), (byte) ((bArr2[4] << 3) | ((bArr2[5] & 255) >>> 5)), (byte) ((bArr2[5] << 2) | ((bArr2[6] & 255) >>> 6)), (byte) (bArr2[6] << 1)};
        m1630a(bArr3);
        return new SecretKeySpec(bArr3, "DES");
    }
}
