package h;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: HashingSource.java */
/* loaded from: classes.dex */
public final class n extends i {

    /* renamed from: b  reason: collision with root package name */
    private final MessageDigest f12507b;

    /* renamed from: c  reason: collision with root package name */
    private final Mac f12508c;

    private n(y yVar, String str) {
        super(yVar);
        try {
            this.f12507b = MessageDigest.getInstance(str);
            this.f12508c = null;
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }

    public static n a(y yVar) {
        return new n(yVar, com.duoduo.util.n.MD5);
    }

    public static n b(y yVar) {
        return new n(yVar, com.duoduo.util.n.SHA1);
    }

    public static n c(y yVar) {
        return new n(yVar, com.duoduo.util.n.SHA256);
    }

    public static n a(y yVar, f fVar) {
        return new n(yVar, fVar, com.duoduo.util.n.HmacSHA1);
    }

    public static n b(y yVar, f fVar) {
        return new n(yVar, fVar, com.duoduo.util.n.HmacSHA256);
    }

    @Override // h.i, h.y
    public long c(c cVar, long j2) throws IOException {
        long c2 = super.c(cVar, j2);
        if (c2 != -1) {
            long j3 = cVar.f12468b;
            long j4 = j3 - c2;
            u uVar = cVar.f12467a;
            while (j3 > j4) {
                uVar = uVar.f12547g;
                j3 -= uVar.f12543c - uVar.f12542b;
            }
            while (j3 < cVar.f12468b) {
                int i2 = (int) ((uVar.f12542b + j4) - j3);
                MessageDigest messageDigest = this.f12507b;
                if (messageDigest != null) {
                    messageDigest.update(uVar.f12541a, i2, uVar.f12543c - i2);
                } else {
                    this.f12508c.update(uVar.f12541a, i2, uVar.f12543c - i2);
                }
                j4 = (uVar.f12543c - uVar.f12542b) + j3;
                uVar = uVar.f12546f;
                j3 = j4;
            }
        }
        return c2;
    }

    private n(y yVar, f fVar, String str) {
        super(yVar);
        try {
            this.f12508c = Mac.getInstance(str);
            this.f12508c.init(new SecretKeySpec(fVar.m(), str));
            this.f12507b = null;
        } catch (InvalidKeyException e2) {
            throw new IllegalArgumentException(e2);
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }

    public final f c() {
        MessageDigest messageDigest = this.f12507b;
        return f.e(messageDigest != null ? messageDigest.digest() : this.f12508c.doFinal());
    }
}
