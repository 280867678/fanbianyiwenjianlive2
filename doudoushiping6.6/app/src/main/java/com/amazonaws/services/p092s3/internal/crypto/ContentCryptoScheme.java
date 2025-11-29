package com.amazonaws.services.p092s3.internal.crypto;

import com.amazonaws.AmazonClientException;
import io.fabric.sdk.android.services.p462b.AbstractC17582d;
import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Provider;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;

/* JADX INFO: Access modifiers changed from: package-private */
@Deprecated
/* renamed from: com.amazonaws.services.s3.internal.crypto.ContentCryptoScheme */
/* loaded from: classes2.dex */
public abstract class ContentCryptoScheme {

    /* renamed from: a */
    static final long f8489a = 4294967294L;

    /* renamed from: b */
    static final long f8490b = 68719476704L;

    /* renamed from: c */
    static final long f8491c = 4503599627370496L;

    /* renamed from: d */
    static final long f8492d = -1;

    /* renamed from: e */
    static final ContentCryptoScheme f8493e = new AesCbc();

    /* renamed from: f */
    static final ContentCryptoScheme f8494f = new AesGcm();

    /* renamed from: g */
    static final ContentCryptoScheme f8495g = new AesCtr();

    /* renamed from: h */
    private static final int f8496h = 32;

    /* renamed from: i */
    private static final int f8497i = 48;

    /* renamed from: j */
    private static final long f8498j = 1;

    /* renamed from: k */
    private static final int f8499k = 4;

    /* renamed from: l */
    private static final int f8500l = 8;

    /* renamed from: m */
    private static final int f8501m = 16;

    /* renamed from: n */
    private static final int f8502n = 12;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public CipherLite mo63164a(SecretKey secretKey, byte[] bArr, int i, Provider provider, long j) throws NoSuchAlgorithmException, NoSuchProviderException, NoSuchPaddingException, InvalidKeyException, InvalidAlgorithmParameterException {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public abstract String mo63170a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public byte[] mo63163a(byte[] bArr, long j) {
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public abstract String mo63162b();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public abstract int mo63160c();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public abstract int mo63159d();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public abstract int mo63158e();

    /* renamed from: f */
    abstract long mo63157f();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public int mo63156g() {
        return 0;
    }

    /* renamed from: h */
    String mo63155h() {
        return null;
    }

    public String toString() {
        return "cipherAlgo=" + mo63162b() + ", blockSizeInBytes=" + mo63159d() + ", ivLengthInBytes=" + mo63158e() + ", keyGenAlgo=" + mo63170a() + ", keyLengthInBits=" + mo63160c() + ", specificProvider=" + mo63155h() + ", tagLengthInBits=" + mo63156g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static byte[] m63161b(byte[] bArr, long j) {
        if (j == 0) {
            return bArr;
        }
        if (bArr == null || bArr.length != 16) {
            throw new IllegalArgumentException();
        } else if (j <= f8489a) {
            ByteBuffer allocate = ByteBuffer.allocate(8);
            for (int i = 12; i <= 15; i++) {
                allocate.put(i - 8, bArr[i]);
            }
            long j2 = allocate.getLong() + j;
            if (j2 <= f8489a) {
                allocate.rewind();
                byte[] array = allocate.putLong(j2).array();
                for (int i2 = 12; i2 <= 15; i2++) {
                    bArr[i2] = array[i2 - 8];
                }
                return bArr;
            }
            throw new IllegalStateException();
        } else {
            throw new IllegalStateException();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static ContentCryptoScheme m63169a(String str) {
        return m63168a(str, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static ContentCryptoScheme m63168a(String str, boolean z) {
        if (f8494f.mo63162b().equals(str)) {
            return z ? f8495g : f8494f;
        }
        if (str == null || f8493e.mo63162b().equals(str)) {
            return f8493e;
        }
        throw new UnsupportedOperationException("Unsupported content encryption scheme: " + str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public CipherLite m63165a(SecretKey secretKey, byte[] bArr, int i, Provider provider) {
        Cipher cipher;
        String h = mo63155h();
        try {
            if (provider != null) {
                cipher = Cipher.getInstance(mo63162b(), provider);
            } else if (h != null) {
                cipher = Cipher.getInstance(mo63162b(), h);
            } else {
                cipher = Cipher.getInstance(mo63162b());
            }
            cipher.init(i, secretKey, new IvParameterSpec(bArr));
            return mo63167a(cipher, secretKey, i);
        } catch (Exception e) {
            if (e instanceof RuntimeException) {
                throw ((RuntimeException) e);
            }
            throw new AmazonClientException("Unable to build cipher: " + e.getMessage() + "\nMake sure you have the JCE unlimited strength policy files installed and configured for your JVM", e);
        }
    }

    /* renamed from: a */
    protected CipherLite mo63167a(Cipher cipher, SecretKey secretKey, int i) {
        return new CipherLite(cipher, this, secretKey, i);
    }

    /* renamed from: a */
    CipherLite m63166a(SecretKey secretKey, byte[] bArr, int i) throws InvalidKeyException, NoSuchAlgorithmException, NoSuchProviderException, NoSuchPaddingException, InvalidAlgorithmParameterException {
        return m63165a(secretKey, bArr, i, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public final String m63154i() {
        return mo63170a() + AbstractC17582d.f55805a + mo63160c();
    }
}
