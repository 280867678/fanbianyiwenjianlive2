package okio;

import com.amazonaws.services.p092s3.internal.Constants;
import io.fabric.sdk.android.services.common.CommonUtils;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: okio.m */
/* loaded from: classes.dex */
public final class C20186m extends AbstractC20181h {

    /* renamed from: a */
    private final MessageDigest f62428a;

    /* renamed from: b */
    private final Mac f62429b;

    /* renamed from: a */
    public static C20186m m7419a(AbstractC20204w wVar) {
        return new C20186m(wVar, "MD5");
    }

    /* renamed from: b */
    public static C20186m m7416b(AbstractC20204w wVar) {
        return new C20186m(wVar, CommonUtils.f55850a);
    }

    /* renamed from: c */
    public static C20186m m7414c(AbstractC20204w wVar) {
        return new C20186m(wVar, CommonUtils.f55851b);
    }

    /* renamed from: a */
    public static C20186m m7418a(AbstractC20204w wVar, ByteString byteString) {
        return new C20186m(wVar, byteString, Constants.f8359l);
    }

    /* renamed from: b */
    public static C20186m m7415b(AbstractC20204w wVar, ByteString byteString) {
        return new C20186m(wVar, byteString, "HmacSHA256");
    }

    private C20186m(AbstractC20204w wVar, String str) {
        super(wVar);
        try {
            this.f62428a = MessageDigest.getInstance(str);
            this.f62429b = null;
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }

    private C20186m(AbstractC20204w wVar, ByteString byteString, String str) {
        super(wVar);
        try {
            this.f62429b = Mac.getInstance(str);
            this.f62429b.init(new SecretKeySpec(byteString.toByteArray(), str));
            this.f62428a = null;
        } catch (InvalidKeyException e) {
            throw new IllegalArgumentException(e);
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }

    @Override // okio.AbstractC20181h, okio.AbstractC20204w
    /* renamed from: b */
    public long mo345b(C20173c cVar, long j) throws IOException {
        long b = super.mo345b(cVar, j);
        if (b != -1) {
            long j2 = cVar.f62393c - b;
            long j3 = cVar.f62393c;
            C20201t tVar = cVar.f62392b;
            while (j3 > j2) {
                tVar = tVar.f62468i;
                j3 -= tVar.f62464e - tVar.f62463d;
            }
            while (j3 < cVar.f62393c) {
                int i = (int) ((tVar.f62463d + j2) - j3);
                MessageDigest messageDigest = this.f62428a;
                if (messageDigest != null) {
                    messageDigest.update(tVar.f62462c, i, tVar.f62464e - i);
                } else {
                    this.f62429b.update(tVar.f62462c, i, tVar.f62464e - i);
                }
                j2 = (tVar.f62464e - tVar.f62463d) + j3;
                tVar = tVar.f62467h;
                j3 = j2;
            }
        }
        return b;
    }

    /* renamed from: b */
    public final ByteString m7417b() {
        MessageDigest messageDigest = this.f62428a;
        return ByteString.m7513of(messageDigest != null ? messageDigest.digest() : this.f62429b.doFinal());
    }
}
