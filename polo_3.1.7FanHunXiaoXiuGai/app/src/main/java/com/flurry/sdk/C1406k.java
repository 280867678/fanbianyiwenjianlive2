package com.flurry.sdk;

import android.annotation.SuppressLint;
import com.slzhibo.library.utils.litepal.util.cipher.AESCrypt;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;

/* renamed from: com.flurry.sdk.k */
/* loaded from: classes.dex */
public final class C1406k<ObjectType> {

    /* renamed from: a */
    public AbstractC1190ds<ObjectType> f3166a;

    /* renamed from: com.flurry.sdk.k$a */
    /* loaded from: classes.dex */
    public enum EnumC1407a {
        NONE(""),
        CRYPTO_ALGO_PADDING_7(AESCrypt.AES_MODE),
        CRYPTO_ALGO_PADDING_5("AES/CBC/PKCS5Padding");
        

        /* renamed from: d */
        public String f3171d;

        EnumC1407a(String str) {
            this.f3171d = str;
        }

        /* renamed from: a */
        public static EnumC1407a m19304a(int i) {
            EnumC1407a[] values;
            for (EnumC1407a aVar : values()) {
                if (aVar.ordinal() == i) {
                    return aVar;
                }
            }
            return NONE;
        }
    }

    public C1406k(AbstractC1190ds<ObjectType> dsVar) {
        this.f3166a = dsVar;
    }

    @SuppressLint({"TrulyRandom"})
    /* renamed from: a */
    public final byte[] m19306a(ObjectType objecttype, Key key, IvParameterSpec ivParameterSpec, EnumC1407a aVar) throws IOException {
        if (objecttype == null || key == null || aVar == null) {
            C1150cy.m19609a(5, "FlurryCrypto", "Cannot encrypt, invalid params.");
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.f3166a.mo19524a(byteArrayOutputStream, objecttype);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            Cipher instance = Cipher.getInstance(aVar.f3171d);
            instance.init(1, key, ivParameterSpec);
            return instance.doFinal(byteArray);
        } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e) {
            C1150cy.m19609a(5, "FlurryCrypto", "Error in encrypt " + e.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public final ObjectType m19305a(byte[] bArr, Key key, IvParameterSpec ivParameterSpec, EnumC1407a aVar) throws IOException {
        if (bArr == null || key == null || aVar == null) {
            C1150cy.m19609a(5, "FlurryCrypto", "Cannot decrypt, invalid params.");
            return null;
        }
        try {
            Cipher instance = Cipher.getInstance(aVar.f3171d);
            instance.init(2, key, ivParameterSpec);
            return this.f3166a.mo19525a(new ByteArrayInputStream(instance.doFinal(bArr)));
        } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e) {
            C1150cy.m19609a(5, "FlurryCrypto", "Error in decrypt " + e.getMessage());
            return null;
        }
    }
}
