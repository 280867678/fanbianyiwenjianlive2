package tencent.p313ja;

import android.content.SharedPreferences;
import android.util.Base64;
import android.util.Log;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import com.umeng.commonsdk.proguard.TType;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;

/* renamed from: tencent.ja.b */
/* loaded from: classes.dex */
public class IidStore {

    /* renamed from: c */
    public static final String[] f11748c = {"*", "FCM", "GCM", ""};

    /* renamed from: a */
    public final SharedPreferences f11749a;

    /* renamed from: b */
    public final String f11750b;

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0046, code lost:
        if (r0.isEmpty() != false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public IidStore(tencent.p188f9.FirebaseApp r4) {
        /*
            r3 = this;
            r3.<init>()
            r4.m8608a()
            android.content.Context r0 = r4.f9151a
            java.lang.String r1 = "com.google.android.gms.appid"
            r2 = 0
            android.content.SharedPreferences r0 = r0.getSharedPreferences(r1, r2)
            r3.f11749a = r0
            r4.m8608a()
            tencent.f9.j r0 = r4.f9153c
            java.lang.String r0 = r0.f9168e
            if (r0 == 0) goto L1b
            goto L49
        L1b:
            r4.m8608a()
            tencent.f9.j r4 = r4.f9153c
            java.lang.String r0 = r4.f9165b
            java.lang.String r4 = "1:"
            boolean r4 = r0.startsWith(r4)
            if (r4 != 0) goto L33
            java.lang.String r4 = "2:"
            boolean r4 = r0.startsWith(r4)
            if (r4 != 0) goto L33
            goto L49
        L33:
            java.lang.String r4 = ":"
            java.lang.String[] r4 = r0.split(r4)
            int r0 = r4.length
            r1 = 4
            r2 = 0
            if (r0 == r1) goto L3f
            goto L48
        L3f:
            r0 = 1
            r0 = r4[r0]
            boolean r4 = r0.isEmpty()
            if (r4 == 0) goto L49
        L48:
            r0 = r2
        L49:
            r3.f11750b = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p313ja.IidStore.<init>(tencent.f9.h):void");
    }

    /* renamed from: a */
    public final String m7739a() {
        PublicKey publicKey;
        synchronized (this.f11749a) {
            String str = null;
            String string = this.f11749a.getString("|S||P|", null);
            if (string == null) {
                return null;
            }
            try {
                publicKey = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(string, 8)));
            } catch (IllegalArgumentException | NoSuchAlgorithmException | InvalidKeySpecException e) {
                Log.w("ContentValues", "Invalid key stored " + e);
                publicKey = null;
            }
            if (publicKey == null) {
                return null;
            }
            try {
                byte[] digest = MessageDigest.getInstance("SHA1").digest(publicKey.getEncoded());
                digest[0] = (byte) (((digest[0] & TType.f4285m) + UMErrorCode.E_UM_BE_DEFLATE_FAILED) & NeuQuant.maxnetpos);
                str = Base64.encodeToString(digest, 0, 8, 11);
            } catch (NoSuchAlgorithmException unused) {
                Log.w("ContentValues", "Unexpected error, device missing required algorithms");
            }
            return str;
        }
    }
}
