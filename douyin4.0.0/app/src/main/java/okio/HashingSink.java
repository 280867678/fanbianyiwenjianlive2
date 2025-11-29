package okio;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.annotation.Nullable;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: okio.l */
/* loaded from: classes2.dex */
public final class HashingSink extends ForwardingSink {
    @Nullable

    /* renamed from: a */
    private final MessageDigest f37477a;
    @Nullable

    /* renamed from: b */
    private final Mac f37478b;

    /* renamed from: a */
    public static HashingSink m733a(Sink wVar) {
        return new HashingSink(wVar, "MD5");
    }

    /* renamed from: b */
    public static HashingSink m731b(Sink wVar) {
        return new HashingSink(wVar, "SHA-1");
    }

    /* renamed from: c */
    public static HashingSink m728c(Sink wVar) {
        return new HashingSink(wVar, "SHA-256");
    }

    /* renamed from: d */
    public static HashingSink m726d(Sink wVar) {
        return new HashingSink(wVar, "SHA-512");
    }

    /* renamed from: a */
    public static HashingSink m732a(Sink wVar, ByteString byteString) {
        return new HashingSink(wVar, byteString, "HmacSHA1");
    }

    /* renamed from: b */
    public static HashingSink m730b(Sink wVar, ByteString byteString) {
        return new HashingSink(wVar, byteString, "HmacSHA256");
    }

    /* renamed from: c */
    public static HashingSink m727c(Sink wVar, ByteString byteString) {
        return new HashingSink(wVar, byteString, "HmacSHA512");
    }

    private HashingSink(Sink wVar, String str) {
        super(wVar);
        try {
            this.f37477a = MessageDigest.getInstance(str);
            this.f37478b = null;
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }

    private HashingSink(Sink wVar, ByteString byteString, String str) {
        super(wVar);
        try {
            this.f37478b = Mac.getInstance(str);
            this.f37478b.init(new SecretKeySpec(byteString.toByteArray(), str));
            this.f37477a = null;
        } catch (InvalidKeyException e) {
            throw new IllegalArgumentException(e);
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }

    @Override // okio.ForwardingSink, okio.Sink
    /* renamed from: a_ */
    public void mo615a_(C7593c cVar, long j) throws IOException {
        C7591aa.m811a(cVar.f37443c, 0L, j);
        C7606t tVar = cVar.f37442b;
        long j2 = 0;
        while (j2 < j) {
            int min = (int) Math.min(j - j2, tVar.f37515e - tVar.f37514d);
            MessageDigest messageDigest = this.f37477a;
            if (messageDigest != null) {
                messageDigest.update(tVar.f37513c, tVar.f37514d, min);
            } else {
                this.f37478b.update(tVar.f37513c, tVar.f37514d, min);
            }
            j2 += min;
            tVar = tVar.f37518h;
        }
        super.mo615a_(cVar, j);
    }

    /* renamed from: c */
    public final ByteString m729c() {
        MessageDigest messageDigest = this.f37477a;
        return ByteString.m824of(messageDigest != null ? messageDigest.digest() : this.f37478b.doFinal());
    }
}
