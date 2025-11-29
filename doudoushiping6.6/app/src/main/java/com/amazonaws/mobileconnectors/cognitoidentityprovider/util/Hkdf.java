package com.amazonaws.mobileconnectors.cognitoidentityprovider.util;

import com.amazonaws.util.StringUtils;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.SecretKey;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes2.dex */
public final class Hkdf {

    /* renamed from: a */
    private static final byte[] f7356a = new byte[0];

    /* renamed from: d */
    private static final int f7357d = 255;

    /* renamed from: b */
    private final String f7358b;

    /* renamed from: c */
    private SecretKey f7359c = null;

    /* renamed from: a */
    public static Hkdf m64992a(String str) throws NoSuchAlgorithmException {
        Mac.getInstance(str);
        return new Hkdf(str);
    }

    /* renamed from: a */
    public void m64989a(byte[] bArr) {
        m64986a(bArr, (byte[]) null);
    }

    /* renamed from: a */
    public void m64986a(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = bArr2 == null ? f7356a : (byte[]) bArr2.clone();
        byte[] bArr4 = f7356a;
        try {
            try {
                Mac mac = Mac.getInstance(this.f7358b);
                if (bArr3.length == 0) {
                    bArr3 = new byte[mac.getMacLength()];
                    Arrays.fill(bArr3, (byte) 0);
                }
                mac.init(new SecretKeySpec(bArr3, this.f7358b));
                bArr4 = mac.doFinal(bArr);
                SecretKeySpec secretKeySpec = new SecretKeySpec(bArr4, this.f7358b);
                Arrays.fill(bArr4, (byte) 0);
                m64990a(secretKeySpec);
            } catch (GeneralSecurityException e) {
                throw new RuntimeException("Unexpected exception", e);
            }
        } finally {
            Arrays.fill(bArr4, (byte) 0);
        }
    }

    /* renamed from: a */
    public void m64990a(SecretKey secretKey) throws InvalidKeyException {
        if (secretKey.getAlgorithm().equals(this.f7358b)) {
            this.f7359c = secretKey;
            return;
        }
        throw new InvalidKeyException("Algorithm for the provided key must match the algorithm for this Hkdf. Expected " + this.f7358b + " but found " + secretKey.getAlgorithm());
    }

    private Hkdf(String str) {
        if (str.startsWith("Hmac")) {
            this.f7358b = str;
            return;
        }
        throw new IllegalArgumentException("Invalid algorithm " + str + ". Hkdf may only be used with Hmac algorithms.");
    }

    /* renamed from: a */
    public byte[] m64991a(String str, int i) {
        return m64988a(str != null ? str.getBytes(StringUtils.f9201a) : null, i);
    }

    /* renamed from: a */
    public byte[] m64988a(byte[] bArr, int i) {
        byte[] bArr2 = new byte[i];
        try {
            m64987a(bArr, i, bArr2, 0);
            return bArr2;
        } catch (ShortBufferException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: a */
    public void m64987a(byte[] bArr, int i, byte[] bArr2, int i2) throws ShortBufferException {
        int i3;
        m64985b();
        if (i < 0) {
            throw new IllegalArgumentException("Length must be a non-negative value.");
        } else if (bArr2.length >= i2 + i) {
            Mac a = m64993a();
            if (i <= a.getMacLength() * 255) {
                byte[] bArr3 = f7356a;
                byte b = 1;
                for (int i4 = 0; i4 < i; i4 = i3) {
                    try {
                        a.update(bArr3);
                        a.update(bArr);
                        a.update(b);
                        bArr3 = a.doFinal();
                        i3 = i4;
                        int i5 = 0;
                        while (i5 < bArr3.length && i3 < i) {
                            bArr2[i3] = bArr3[i5];
                            i5++;
                            i3++;
                        }
                        b = (byte) (b + 1);
                    } finally {
                        Arrays.fill(bArr3, (byte) 0);
                    }
                }
                return;
            }
            throw new IllegalArgumentException("Requested keys may not be longer than 255 times the underlying HMAC length.");
        } else {
            throw new ShortBufferException();
        }
    }

    /* renamed from: a */
    private Mac m64993a() {
        try {
            Mac mac = Mac.getInstance(this.f7358b);
            mac.init(this.f7359c);
            return mac;
        } catch (InvalidKeyException e) {
            throw new RuntimeException(e);
        } catch (NoSuchAlgorithmException e2) {
            throw new RuntimeException(e2);
        }
    }

    /* renamed from: b */
    private void m64985b() {
        if (this.f7359c == null) {
            throw new IllegalStateException("Hkdf has not been initialized");
        }
    }
}
