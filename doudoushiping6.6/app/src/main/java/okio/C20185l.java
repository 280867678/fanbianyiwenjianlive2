package okio;

import com.amazonaws.services.p092s3.internal.Constants;
import io.fabric.sdk.android.services.common.CommonUtils;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.annotation.Nullable;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: okio.l */
/* loaded from: classes3.dex */
public final class C20185l extends AbstractC20180g {
    @Nullable

    /* renamed from: a */
    private final MessageDigest f62426a;
    @Nullable

    /* renamed from: b */
    private final Mac f62427b;

    /* renamed from: a */
    public static C20185l m7426a(AbstractC20203v vVar) {
        return new C20185l(vVar, "MD5");
    }

    /* renamed from: b */
    public static C20185l m7424b(AbstractC20203v vVar) {
        return new C20185l(vVar, CommonUtils.f55850a);
    }

    /* renamed from: c */
    public static C20185l m7422c(AbstractC20203v vVar) {
        return new C20185l(vVar, CommonUtils.f55851b);
    }

    /* renamed from: d */
    public static C20185l m7420d(AbstractC20203v vVar) {
        return new C20185l(vVar, "SHA-512");
    }

    /* renamed from: a */
    public static C20185l m7425a(AbstractC20203v vVar, ByteString byteString) {
        return new C20185l(vVar, byteString, Constants.f8359l);
    }

    /* renamed from: b */
    public static C20185l m7423b(AbstractC20203v vVar, ByteString byteString) {
        return new C20185l(vVar, byteString, "HmacSHA256");
    }

    /* renamed from: c */
    public static C20185l m7421c(AbstractC20203v vVar, ByteString byteString) {
        return new C20185l(vVar, byteString, "HmacSHA512");
    }

    private C20185l(AbstractC20203v vVar, String str) {
        super(vVar);
        try {
            this.f62426a = MessageDigest.getInstance(str);
            this.f62427b = null;
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }

    private C20185l(AbstractC20203v vVar, ByteString byteString, String str) {
        super(vVar);
        try {
            this.f62427b = Mac.getInstance(str);
            this.f62427b.init(new SecretKeySpec(byteString.toByteArray(), str));
            this.f62426a = null;
        } catch (InvalidKeyException e) {
            throw new IllegalArgumentException(e);
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }

    @Override // okio.AbstractC20180g, okio.AbstractC20203v
    public void write(C20173c cVar, long j) throws IOException {
        C20208z.m7300a(cVar.f62393c, 0L, j);
        C20201t tVar = cVar.f62392b;
        long j2 = 0;
        while (j2 < j) {
            int min = (int) Math.min(j - j2, tVar.f62464e - tVar.f62463d);
            MessageDigest messageDigest = this.f62426a;
            if (messageDigest != null) {
                messageDigest.update(tVar.f62462c, tVar.f62463d, min);
            } else {
                this.f62427b.update(tVar.f62462c, tVar.f62463d, min);
            }
            j2 += min;
            tVar = tVar.f62467h;
        }
        super.write(cVar, j);
    }

    /* renamed from: a */
    public final ByteString m7427a() {
        MessageDigest messageDigest = this.f62426a;
        return ByteString.m7513of(messageDigest != null ? messageDigest.digest() : this.f62427b.doFinal());
    }
}
