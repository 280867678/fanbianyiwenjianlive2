package okio;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: okio.m */
/* loaded from: classes2.dex */
public final class HashingSource extends ForwardingSource {

    /* renamed from: a */
    private final MessageDigest f33961a;

    /* renamed from: b */
    private final Mac f33962b;

    /* renamed from: a */
    public static HashingSource m725a(AbstractC6539x xVar) {
        return new HashingSource(xVar, "MD5");
    }

    /* renamed from: b */
    public static HashingSource m723b(AbstractC6539x xVar) {
        return new HashingSource(xVar, "SHA-1");
    }

    /* renamed from: c */
    public static HashingSource m720c(AbstractC6539x xVar) {
        return new HashingSource(xVar, "SHA-256");
    }

    /* renamed from: a */
    public static HashingSource m724a(AbstractC6539x xVar, ByteString byteString) {
        return new HashingSource(xVar, byteString, "HmacSHA1");
    }

    /* renamed from: b */
    public static HashingSource m722b(AbstractC6539x xVar, ByteString byteString) {
        return new HashingSource(xVar, byteString, "HmacSHA256");
    }

    private HashingSource(AbstractC6539x xVar, String str) {
        super(xVar);
        try {
            this.f33961a = MessageDigest.getInstance(str);
            this.f33962b = null;
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }

    private HashingSource(AbstractC6539x xVar, ByteString byteString, String str) {
        super(xVar);
        try {
            this.f33962b = Mac.getInstance(str);
            this.f33962b.init(new SecretKeySpec(byteString.toByteArray(), str));
            this.f33961a = null;
        } catch (InvalidKeyException e) {
            throw new IllegalArgumentException(e);
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }

    @Override // okio.ForwardingSource, okio.AbstractC6539x
    /* renamed from: a */
    public long mo613a(C6525c cVar, long j) throws IOException {
        long a = super.mo613a(cVar, j);
        if (a != -1) {
            long j2 = cVar.f33925c - a;
            long j3 = cVar.f33925c;
            C6538t tVar = cVar.f33924b;
            while (j3 > j2) {
                tVar = tVar.f34001i;
                j3 -= tVar.f33997e - tVar.f33996d;
            }
            while (j3 < cVar.f33925c) {
                int i = (int) ((tVar.f33996d + j2) - j3);
                MessageDigest messageDigest = this.f33961a;
                if (messageDigest != null) {
                    messageDigest.update(tVar.f33995c, i, tVar.f33997e - i);
                } else {
                    this.f33962b.update(tVar.f33995c, i, tVar.f33997e - i);
                }
                j2 = (tVar.f33997e - tVar.f33996d) + j3;
                tVar = tVar.f34000h;
                j3 = j2;
            }
        }
        return a;
    }

    /* renamed from: c */
    public final ByteString m721c() {
        MessageDigest messageDigest = this.f33961a;
        return ByteString.m824of(messageDigest != null ? messageDigest.digest() : this.f33962b.doFinal());
    }
}
