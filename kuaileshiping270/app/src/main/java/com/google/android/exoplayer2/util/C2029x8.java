package com.google.android.exoplayer2.util;

import android.os.Build;
import android.text.TextUtils;
import com.google.android.exoplayer2.util.C1749pg;
import com.google.android.exoplayer2.util.C1993w8;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.google.android.exoplayer2.util.x8 */
/* loaded from: classes6.dex */
public final class C2029x8 {
    public C2066y8 OooO00o = null;
    public byte[] OooO0O0 = null;
    public C1785qg<C1993w8> OooO0Oo = null;
    public final C1749pg<byte[]> OooO0OO = new C1749pg<>(new C1390fb());

    /* renamed from: com.google.android.exoplayer2.util.x8$OooO00o */
    /* loaded from: classes6.dex */
    public class OooO00o implements AbstractC1635mb<C1993w8> {
        public OooO00o(C2029x8 x8Var) {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1635mb
        /* renamed from: a */
        public final AbstractC1529jb<C1993w8> mo944a(int i) {
            return new C1993w8.OooO00o();
        }
    }

    public static SecretKey OooO0o() {
        C2067y9 OooO00o2 = C2067y9.OooO00o();
        C1779qa.OooO0OO(3, "APIKeyProvider", "Getting legacy apikey: " + OooO00o2.OooO0O0);
        String str = OooO00o2.OooO0O0;
        if (str == null) {
            return null;
        }
        long j = Long.MIN_VALUE;
        String OooO00o3 = C1708ob.OooO00o(C1742p9.OooO00o());
        if (!TextUtils.isEmpty(OooO00o3)) {
            j = C1780qb.OooOO0(OooO00o3);
        }
        try {
            return new SecretKeySpec(SecretKeyFactory.getInstance("PBEWithSHA256And256BitAES-CBC-BC").generateSecret(new PBEKeySpec(str.toCharArray(), ByteBuffer.allocate(8).putLong(j).array(), 1000, 256)).getEncoded(), "AES");
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
            C1779qa.OooO0Oo(4, "InstallationIdProvider", "Error in generate secret key", e);
            return null;
        }
    }

    public static File OooO0o0() {
        return new File(C1744pb.OooO0Oo().getPath() + File.separator + "installationNum");
    }

    public final void OooO00o() {
        if (this.OooO0Oo == null) {
            this.OooO0Oo = new C1785qg<>(OooO0o0(), "installationNum", 1, new OooO00o(this));
            byte[] OooO0OO = OooO0OO(OooO0Oo());
            if (OooO0OO != null && Build.VERSION.SDK_INT >= 23) {
                C1744pb.OooO0o0(OooO0o0());
                OooO0O0(OooO0OO, C1749pg.OooO00o.CRYPTO_ALGO_PADDING_7);
            }
        }
    }

    public final boolean OooO0O0(byte[] bArr, C1749pg.OooO00o oooO00o) {
        C1993w8 w8Var;
        try {
            C1744pb.OooO0o0(OooO0o0());
            byte[] bArr2 = new byte[16];
            new SecureRandom().nextBytes(bArr2);
            byte[] OooO0O0 = this.OooO0OO.OooO0O0(bArr, OooO0Oo(), new IvParameterSpec(bArr2), oooO00o);
            if (OooO0O0 != null) {
                w8Var = new C1993w8(OooO0O0, bArr2, true, oooO00o.ordinal());
            } else {
                w8Var = new C1993w8(bArr, new byte[0], false, oooO00o.ordinal());
            }
            this.OooO0Oo.OooO0O0(w8Var);
            return true;
        } catch (IOException e) {
            C1779qa.OooO0Oo(5, "InstallationIdProvider", "Error while generating UUID" + e.getMessage(), e);
            return false;
        }
    }

    public final byte[] OooO0OO(Key key) {
        byte[] bArr = null;
        try {
            C1993w8 OooO00o2 = this.OooO0Oo.OooO00o();
            if (OooO00o2 != null) {
                if (OooO00o2.OooO00o) {
                    byte[] bArr2 = OooO00o2.OooO0O0;
                    byte[] bArr3 = OooO00o2.OooO0OO;
                    C1749pg.OooO00o OooO00o3 = C1749pg.OooO00o.OooO00o(OooO00o2.OooO0Oo);
                    if (!(bArr2 == null || bArr3 == null)) {
                        bArr = this.OooO0OO.OooO00o(bArr3, key, new IvParameterSpec(bArr2), OooO00o3);
                    }
                } else {
                    bArr = OooO00o2.OooO0OO;
                }
            }
        } catch (IOException unused) {
            C1779qa.OooO0OO(5, "InstallationIdProvider", "Error while reading Android Install Id. Deleting file.");
        }
        return bArr;
    }

    public final Key OooO0Oo() {
        if (Build.VERSION.SDK_INT < 23) {
            return OooO0o();
        }
        if (this.OooO00o == null) {
            this.OooO00o = new C2066y8();
        }
        return this.OooO00o.OooO00o();
    }
}
