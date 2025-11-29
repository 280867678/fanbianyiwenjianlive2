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
    private final MessageDigest f37479a;

    /* renamed from: b */
    private final Mac f37480b;

    /* renamed from: a */
    public static HashingSource m725a(AbstractC7607x xVar) {
        return new HashingSource(xVar, "MD5");
    }

    /* renamed from: b */
    public static HashingSource m723b(AbstractC7607x xVar) {
        return new HashingSource(xVar, "SHA-1");
    }

    /* renamed from: c */
    public static HashingSource m720c(AbstractC7607x xVar) {
        return new HashingSource(xVar, "SHA-256");
    }

    /* renamed from: a */
    public static HashingSource m724a(AbstractC7607x xVar, ByteString byteString) {
        return new HashingSource(xVar, byteString, "HmacSHA1");
    }

    /* renamed from: b */
    public static HashingSource m722b(AbstractC7607x xVar, ByteString byteString) {
        return new HashingSource(xVar, byteString, "HmacSHA256");
    }

    private HashingSource(AbstractC7607x xVar, String str) {
        super(xVar);
        try {
            this.f37479a = MessageDigest.getInstance(str);
            this.f37480b = null;
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }

    private HashingSource(AbstractC7607x xVar, ByteString byteString, String str) {
        super(xVar);
        try {
            this.f37480b = Mac.getInstance(str);
            this.f37480b.init(new SecretKeySpec(byteString.toByteArray(), str));
            this.f37479a = null;
        } catch (InvalidKeyException e) {
            throw new IllegalArgumentException(e);
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }

    @Override // okio.ForwardingSource, okio.AbstractC7607x
    /* renamed from: a */
    public long mo613a(C7593c cVar, long j) throws IOException {
        long a = super.mo613a(cVar, j);
        if (a != -1) {
            long j2 = cVar.f37443c - a;
            long j3 = cVar.f37443c;
            C7606t tVar = cVar.f37442b;
            while (j3 > j2) {
                tVar = tVar.f37519i;
                j3 -= tVar.f37515e - tVar.f37514d;
            }
            while (j3 < cVar.f37443c) {
                int i = (int) ((tVar.f37514d + j2) - j3);
                MessageDigest messageDigest = this.f37479a;
                if (messageDigest != null) {
                    messageDigest.update(tVar.f37513c, i, tVar.f37515e - i);
                } else {
                    this.f37480b.update(tVar.f37513c, i, tVar.f37515e - i);
                }
                j2 = (tVar.f37515e - tVar.f37514d) + j3;
                tVar = tVar.f37518h;
                j3 = j2;
            }
        }
        return a;
    }

    /* renamed from: c */
    public final ByteString m721c() {
        MessageDigest messageDigest = this.f37479a;
        return ByteString.m824of(messageDigest != null ? messageDigest.digest() : this.f37480b.doFinal());
    }
}
