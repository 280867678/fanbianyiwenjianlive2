package com.amazonaws.mobileconnectors.cognitoidentityprovider.util;

import com.amazonaws.util.StringUtils;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.SecretKey;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.SecretKeySpec;

public final class Hkdf {
    private static final byte[] EMPTY_ARRAY = new byte[0];
    private static final int MAX_KEY_SIZE = 255;
    private final String algorithm;
    private SecretKey prk = null;

    public static Hkdf getInstance(String str) throws NoSuchAlgorithmException {
        Mac.getInstance(str);
        return new Hkdf(str);
    }

    public void init(byte[] bArr) {
        init(bArr, null);
    }

    public void init(byte[] bArr, byte[] bArr2) {
        bArr2 = bArr2 == null ? EMPTY_ARRAY : (byte[]) bArr2.clone();
        byte[] bArr3 = EMPTY_ARRAY;
        try {
            Mac instance = Mac.getInstance(this.algorithm);
            if (bArr2.length == 0) {
                bArr2 = new byte[instance.getMacLength()];
                Arrays.fill(bArr2, (byte) 0);
            }
            instance.init(new SecretKeySpec(bArr2, this.algorithm));
            bArr3 = instance.doFinal(bArr);
            bArr = new SecretKeySpec(bArr3, this.algorithm);
            Arrays.fill(bArr3, (byte) 0);
            unsafeInitWithoutKeyExtraction(bArr);
            Arrays.fill(bArr3, (byte) 0);
        } catch (byte[] bArr4) {
            throw new RuntimeException("Unexpected exception", bArr4);
        } catch (Throwable th) {
            Arrays.fill(bArr3, (byte) 0);
        }
    }

    public void unsafeInitWithoutKeyExtraction(SecretKey secretKey) throws InvalidKeyException {
        if (secretKey.getAlgorithm().equals(this.algorithm)) {
            this.prk = secretKey;
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Algorithm for the provided key must match the algorithm for this Hkdf. Expected ");
        stringBuilder.append(this.algorithm);
        stringBuilder.append(" but found ");
        stringBuilder.append(secretKey.getAlgorithm());
        throw new InvalidKeyException(stringBuilder.toString());
    }

    private Hkdf(String str) {
        if (str.startsWith("Hmac")) {
            this.algorithm = str;
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Invalid algorithm ");
        stringBuilder.append(str);
        stringBuilder.append(". Hkdf may only be used with Hmac algorithms.");
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    public byte[] deriveKey(String str, int i) {
        return deriveKey(str != null ? str.getBytes(StringUtils.UTF8) : null, i);
    }

    public byte[] deriveKey(byte[] bArr, int i) {
        byte[] bArr2 = new byte[i];
        try {
            deriveKey(bArr, i, bArr2, 0);
            return bArr2;
        } catch (byte[] bArr3) {
            throw new RuntimeException(bArr3);
        }
    }

    public void deriveKey(byte[] bArr, int i, byte[] bArr2, int i2) throws ShortBufferException {
        assertInitialized();
        if (i < 0) {
            throw new IllegalArgumentException("Length must be a non-negative value.");
        } else if (bArr2.length >= i2 + i) {
            i2 = createMac();
            if (i <= i2.getMacLength() * 255) {
                byte[] bArr3 = EMPTY_ARRAY;
                int i3 = 0;
                byte b = (byte) 1;
                while (i3 < i) {
                    try {
                        i2.update(bArr3);
                        i2.update(bArr);
                        i2.update(b);
                        bArr3 = i2.doFinal();
                        int i4 = i3;
                        i3 = 0;
                        while (i3 < bArr3.length && i4 < i) {
                            bArr2[i4] = bArr3[i3];
                            i3++;
                            i4++;
                        }
                        b = (byte) (b + 1);
                        i3 = i4;
                    } catch (Throwable th) {
                        Arrays.fill(bArr3, (byte) 0);
                    }
                }
                Arrays.fill(bArr3, (byte) 0);
                return;
            }
            throw new IllegalArgumentException("Requested keys may not be longer than 255 times the underlying HMAC length.");
        } else {
            throw new ShortBufferException();
        }
    }

    private Mac createMac() {
        try {
            Mac instance = Mac.getInstance(this.algorithm);
            instance.init(this.prk);
            return instance;
        } catch (Throwable e) {
            throw new RuntimeException(e);
        } catch (Throwable e2) {
            throw new RuntimeException(e2);
        }
    }

    private void assertInitialized() {
        if (this.prk == null) {
            throw new IllegalStateException("Hkdf has not been initialized");
        }
    }
}
