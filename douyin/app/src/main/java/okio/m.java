package okio;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: HashingSource.java */
/* loaded from: classes2.dex */
public final class m extends h {
    private final MessageDigest p0;
    private final Mac q0;

    private m(x xVar, String str) {
        super(xVar);
        try {
            this.p0 = MessageDigest.getInstance(str);
            this.q0 = null;
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }

    public static m a(x xVar) {
        return new m(xVar, "MD5");
    }

    public static m b(x xVar) {
        return new m(xVar, "SHA-1");
    }

    public static m c(x xVar) {
        return new m(xVar, "SHA-256");
    }

    public final ByteString d() {
        MessageDigest messageDigest = this.p0;
        return ByteString.of(messageDigest != null ? messageDigest.digest() : this.q0.doFinal());
    }

    public static m a(x xVar, ByteString byteString) {
        return new m(xVar, byteString, "HmacSHA1");
    }

    public static m b(x xVar, ByteString byteString) {
        return new m(xVar, byteString, "HmacSHA256");
    }

    @Override // okio.h, okio.x
    public long c(c cVar, long j) throws IOException {
        long c2 = super.c(cVar, j);
        if (c2 != -1) {
            long j2 = cVar.p0;
            long j3 = j2 - c2;
            t tVar = cVar.o0;
            while (j2 > j3) {
                tVar = tVar.g;
                j2 -= tVar.f10585c - tVar.f10584b;
            }
            while (j2 < cVar.p0) {
                int i = (int) ((tVar.f10584b + j3) - j2);
                MessageDigest messageDigest = this.p0;
                if (messageDigest != null) {
                    messageDigest.update(tVar.f10583a, i, tVar.f10585c - i);
                } else {
                    this.q0.update(tVar.f10583a, i, tVar.f10585c - i);
                }
                j3 = (tVar.f10585c - tVar.f10584b) + j2;
                tVar = tVar.f;
                j2 = j3;
            }
        }
        return c2;
    }

    private m(x xVar, ByteString byteString, String str) {
        super(xVar);
        try {
            this.q0 = Mac.getInstance(str);
            this.q0.init(new SecretKeySpec(byteString.toByteArray(), str));
            this.p0 = null;
        } catch (InvalidKeyException e) {
            throw new IllegalArgumentException(e);
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }
}
