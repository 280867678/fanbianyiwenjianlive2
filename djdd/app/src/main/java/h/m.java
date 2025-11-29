package h;

import com.duoduo.util.n;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.annotation.Nullable;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: HashingSink.java */
/* loaded from: classes.dex */
public final class m extends h {
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final MessageDigest f12505b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final Mac f12506c;

    private m(x xVar, String str) {
        super(xVar);
        try {
            this.f12505b = MessageDigest.getInstance(str);
            this.f12506c = null;
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }

    public static m a(x xVar) {
        return new m(xVar, n.MD5);
    }

    public static m b(x xVar) {
        return new m(xVar, n.SHA1);
    }

    public static m c(x xVar) {
        return new m(xVar, n.SHA256);
    }

    public static m d(x xVar) {
        return new m(xVar, n.SHA512);
    }

    public final f f() {
        MessageDigest messageDigest = this.f12505b;
        return f.e(messageDigest != null ? messageDigest.digest() : this.f12506c.doFinal());
    }

    public static m a(x xVar, f fVar) {
        return new m(xVar, fVar, n.HmacSHA1);
    }

    public static m b(x xVar, f fVar) {
        return new m(xVar, fVar, n.HmacSHA256);
    }

    public static m c(x xVar, f fVar) {
        return new m(xVar, fVar, n.HmacSHA512);
    }

    @Override // h.h, h.x
    public void b(c cVar, long j2) throws IOException {
        b0.a(cVar.f12468b, 0L, j2);
        u uVar = cVar.f12467a;
        long j3 = 0;
        while (j3 < j2) {
            int min = (int) Math.min(j2 - j3, uVar.f12543c - uVar.f12542b);
            MessageDigest messageDigest = this.f12505b;
            if (messageDigest != null) {
                messageDigest.update(uVar.f12541a, uVar.f12542b, min);
            } else {
                this.f12506c.update(uVar.f12541a, uVar.f12542b, min);
            }
            j3 += min;
            uVar = uVar.f12546f;
        }
        super.b(cVar, j2);
    }

    private m(x xVar, f fVar, String str) {
        super(xVar);
        try {
            this.f12506c = Mac.getInstance(str);
            this.f12506c.init(new SecretKeySpec(fVar.m(), str));
            this.f12505b = null;
        } catch (InvalidKeyException e2) {
            throw new IllegalArgumentException(e2);
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }
}
