package okio;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.annotation.Nullable;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: HashingSink.java */
/* loaded from: classes2.dex */
public final class l extends g {
    @Nullable
    private final MessageDigest p0;
    @Nullable
    private final Mac q0;

    private l(w wVar, String str) {
        super(wVar);
        try {
            this.p0 = MessageDigest.getInstance(str);
            this.q0 = null;
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }

    public static l a(w wVar) {
        return new l(wVar, "MD5");
    }

    public static l b(w wVar) {
        return new l(wVar, "SHA-1");
    }

    public static l c(w wVar) {
        return new l(wVar, "SHA-256");
    }

    public static l d(w wVar) {
        return new l(wVar, "SHA-512");
    }

    public final ByteString g() {
        MessageDigest messageDigest = this.p0;
        return ByteString.of(messageDigest != null ? messageDigest.digest() : this.q0.doFinal());
    }

    public static l a(w wVar, ByteString byteString) {
        return new l(wVar, byteString, "HmacSHA1");
    }

    public static l b(w wVar, ByteString byteString) {
        return new l(wVar, byteString, "HmacSHA256");
    }

    public static l c(w wVar, ByteString byteString) {
        return new l(wVar, byteString, "HmacSHA512");
    }

    @Override // okio.g, okio.w
    public void b(c cVar, long j) throws IOException {
        a0.a(cVar.p0, 0L, j);
        t tVar = cVar.o0;
        long j2 = 0;
        while (j2 < j) {
            int min = (int) Math.min(j - j2, tVar.f10585c - tVar.f10584b);
            MessageDigest messageDigest = this.p0;
            if (messageDigest != null) {
                messageDigest.update(tVar.f10583a, tVar.f10584b, min);
            } else {
                this.q0.update(tVar.f10583a, tVar.f10584b, min);
            }
            j2 += min;
            tVar = tVar.f;
        }
        super.b(cVar, j);
    }

    private l(w wVar, ByteString byteString, String str) {
        super(wVar);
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
