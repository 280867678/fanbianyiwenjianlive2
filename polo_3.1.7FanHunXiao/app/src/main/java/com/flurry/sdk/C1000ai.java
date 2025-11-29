package com.flurry.sdk;

import android.annotation.SuppressLint;
import android.os.Build;
import android.text.TextUtils;
import com.flurry.sdk.C0996ah;
import com.flurry.sdk.C1406k;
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

/* renamed from: com.flurry.sdk.ai */
/* loaded from: classes.dex */
public final class C1000ai {

    /* renamed from: b */
    public C1002aj f2225b;

    /* renamed from: c */
    public int f2226c = 0;

    /* renamed from: a */
    public byte[] f2224a = null;

    /* renamed from: e */
    public C1408l<C0996ah> f2228e = null;

    /* renamed from: d */
    public final C1406k<byte[]> f2227d = new C1406k<>(new C1184do());

    public C1000ai() {
        this.f2225b = null;
        this.f2225b = new C1002aj();
    }

    /* renamed from: c */
    public static File m19871c() {
        return new File(C1198dy.m19516b().getPath() + File.separator + "installationNum");
    }

    /* renamed from: d */
    public static SecretKey m19870d() {
        C1063bi a = C1063bi.m19795a();
        C1150cy.m19609a(3, "APIKeyProvider", "Getting legacy apikey: " + a.f2416b);
        String str = a.f2416b;
        String a2 = C1197dx.m19522a(C1038b.m19815a());
        try {
            return new SecretKeySpec(SecretKeyFactory.getInstance("PBEWithSHA256And256BitAES-CBC-BC").generateSecret(new PBEKeySpec(str.toCharArray(), ByteBuffer.allocate(8).putLong(!TextUtils.isEmpty(a2) ? C1200dz.m19502e(a2) : Long.MIN_VALUE).array(), 1000, 256)).getEncoded(), LitePalSupport.AES);
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
            C1150cy.m19608a(4, "InstallationIdProvider", "Error in generate secret key", e);
            return null;
        }
    }

    @SuppressLint({"all"})
    /* renamed from: e */
    public static byte[] m19869e() {
        try {
            byte[] bArr = new byte[16];
            SecureRandom.getInstance("SHA1PRNG").nextBytes(bArr);
            return bArr;
        } catch (NoSuchAlgorithmException e) {
            C1150cy.m19608a(4, "InstallationIdProvider", "Error in generating iv", e);
            return null;
        }
    }

    /* renamed from: a */
    public final void m19875a() {
        if (this.f2228e == null) {
            this.f2228e = new C1408l<>(m19871c(), "installationNum", 1, new AbstractC1195dv<C0996ah>() { // from class: com.flurry.sdk.ai.1
                @Override // com.flurry.sdk.AbstractC1195dv
                /* renamed from: a */
                public final AbstractC1190ds<C0996ah> mo19523a(int i) {
                    return new C0996ah.C0997a();
                }
            });
            byte[] a = m19874a(m19870d());
            if (a != null && Build.VERSION.SDK_INT >= 23) {
                C1198dy.m19515b(m19871c());
                m19873a(a, C1406k.EnumC1407a.CRYPTO_ALGO_PADDING_7);
            }
        }
    }

    /* renamed from: b */
    public final Key m19872b() {
        if (Build.VERSION.SDK_INT < 23) {
            return m19870d();
        }
        return this.f2225b.m19868a();
    }

    /* renamed from: a */
    public final boolean m19873a(byte[] bArr, C1406k.EnumC1407a aVar) {
        C0996ah ahVar;
        try {
            C1198dy.m19515b(m19871c());
            byte[] e = m19869e();
            byte[] a = this.f2227d.m19306a((C1406k<byte[]>) bArr, m19872b(), new IvParameterSpec(e), aVar);
            if (a != null) {
                ahVar = new C0996ah(a, e, true, aVar.ordinal());
            } else {
                ahVar = new C0996ah(bArr, new byte[0], false, aVar.ordinal());
            }
            this.f2228e.m19302a(ahVar);
            return true;
        } catch (IOException e2) {
            C1150cy.m19608a(5, "InstallationIdProvider", "Error while generating UUID" + e2.getMessage(), e2);
            return false;
        }
    }

    /* renamed from: a */
    public final byte[] m19874a(Key key) {
        byte[] bArr = null;
        try {
            C0996ah a = this.f2228e.m19303a();
            if (a != null) {
                if (a.f2218a) {
                    byte[] bArr2 = a.f2219b;
                    byte[] bArr3 = a.f2220c;
                    C1406k.EnumC1407a a2 = C1406k.EnumC1407a.m19304a(a.f2221d);
                    if (!(bArr2 == null || bArr3 == null)) {
                        bArr = this.f2227d.m19305a(bArr3, key, new IvParameterSpec(bArr2), a2);
                    }
                } else {
                    bArr = a.f2220c;
                }
            }
        } catch (IOException unused) {
            C1150cy.m19609a(5, "InstallationIdProvider", "Error while reading Android Install Id. Deleting file.");
        }
        return bArr;
    }
}
