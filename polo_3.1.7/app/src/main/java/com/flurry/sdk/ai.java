package com.flurry.sdk;

import android.annotation.SuppressLint;
import android.os.Build;
import android.text.TextUtils;
import com.flurry.sdk.ah;
import com.flurry.sdk.k;
import com.slzhibo.library.utils.litepal.crud.LitePalSupport;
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

/* loaded from: classes.dex */
public final class ai {

    /* renamed from: b  reason: collision with root package name */
    public aj f1466b;

    /* renamed from: c  reason: collision with root package name */
    public int f1467c = 0;

    /* renamed from: a  reason: collision with root package name */
    public byte[] f1465a = null;

    /* renamed from: e  reason: collision with root package name */
    public l<ah> f1469e = null;

    /* renamed from: d  reason: collision with root package name */
    public final k<byte[]> f1468d = new k<>(new Cdo());

    public ai() {
        this.f1466b = null;
        this.f1466b = new aj();
    }

    public static File c() {
        return new File(dy.b().getPath() + File.separator + "installationNum");
    }

    public static SecretKey d() {
        bi a2 = bi.a();
        cy.a(3, "APIKeyProvider", "Getting legacy apikey: " + a2.f1644b);
        String str = a2.f1644b;
        String a3 = dx.a(b.a());
        try {
            return new SecretKeySpec(SecretKeyFactory.getInstance("PBEWithSHA256And256BitAES-CBC-BC").generateSecret(new PBEKeySpec(str.toCharArray(), ByteBuffer.allocate(8).putLong(!TextUtils.isEmpty(a3) ? dz.e(a3) : Long.MIN_VALUE).array(), 1000, 256)).getEncoded(), LitePalSupport.AES);
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e2) {
            cy.a(4, "InstallationIdProvider", "Error in generate secret key", e2);
            return null;
        }
    }

    @SuppressLint({"all"})
    public static byte[] e() {
        try {
            byte[] bArr = new byte[16];
            SecureRandom.getInstance("SHA1PRNG").nextBytes(bArr);
            return bArr;
        } catch (NoSuchAlgorithmException e2) {
            cy.a(4, "InstallationIdProvider", "Error in generating iv", e2);
            return null;
        }
    }

    public final void a() {
        if (this.f1469e == null) {
            this.f1469e = new l<>(c(), "installationNum", 1, new dv<ah>() { // from class: com.flurry.sdk.ai.1
                @Override // com.flurry.sdk.dv
                public final ds<ah> a(int i2) {
                    return new ah.a();
                }
            });
            byte[] a2 = a(d());
            if (a2 != null && Build.VERSION.SDK_INT >= 23) {
                dy.b(c());
                a(a2, k.a.CRYPTO_ALGO_PADDING_7);
            }
        }
    }

    public final Key b() {
        if (Build.VERSION.SDK_INT < 23) {
            return d();
        }
        return this.f1466b.a();
    }

    public final boolean a(byte[] bArr, k.a aVar) {
        ah ahVar;
        try {
            dy.b(c());
            byte[] e2 = e();
            byte[] a2 = this.f1468d.a((k<byte[]>) bArr, b(), new IvParameterSpec(e2), aVar);
            if (a2 != null) {
                ahVar = new ah(a2, e2, true, aVar.ordinal());
            } else {
                ahVar = new ah(bArr, new byte[0], false, aVar.ordinal());
            }
            this.f1469e.a(ahVar);
            return true;
        } catch (IOException e3) {
            cy.a(5, "InstallationIdProvider", "Error while generating UUID" + e3.getMessage(), e3);
            return false;
        }
    }

    public final byte[] a(Key key) {
        byte[] bArr = null;
        try {
            ah a2 = this.f1469e.a();
            if (a2 != null) {
                if (a2.f1459a) {
                    byte[] bArr2 = a2.f1460b;
                    byte[] bArr3 = a2.f1461c;
                    k.a a3 = k.a.a(a2.f1462d);
                    if (!(bArr2 == null || bArr3 == null)) {
                        bArr = this.f1468d.a(bArr3, key, new IvParameterSpec(bArr2), a3);
                    }
                } else {
                    bArr = a2.f1461c;
                }
            }
        } catch (IOException unused) {
            cy.a(5, "InstallationIdProvider", "Error while reading Android Install Id. Deleting file.");
        }
        return bArr;
    }
}
