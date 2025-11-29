package com.google.android.exoplayer2.util;

import android.annotation.SuppressLint;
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

/* renamed from: com.google.android.exoplayer2.util.pg */
/* loaded from: classes6.dex */
public final class C1749pg<ObjectType> {
    public AbstractC1529jb<ObjectType> OooO00o;

    /* renamed from: com.google.android.exoplayer2.util.pg$OooO00o */
    /* loaded from: classes6.dex */
    public enum OooO00o {
        NONE(""),
        CRYPTO_ALGO_PADDING_7("AES/CBC/PKCS7Padding"),
        CRYPTO_ALGO_PADDING_5("AES/CBC/PKCS5Padding");
        
        public String OooO0Oo;

        OooO00o(String str) {
            this.OooO0Oo = str;
        }

        public static OooO00o OooO00o(int i) {
            OooO00o[] values;
            for (OooO00o oooO00o : values()) {
                if (oooO00o.ordinal() == i) {
                    return oooO00o;
                }
            }
            return NONE;
        }
    }

    public C1749pg(AbstractC1529jb<ObjectType> jbVar) {
        this.OooO00o = jbVar;
    }

    public final ObjectType OooO00o(byte[] bArr, Key key, IvParameterSpec ivParameterSpec, OooO00o oooO00o) throws IOException {
        if (bArr == null || key == null || oooO00o == null) {
            C1779qa.OooO0OO(5, "FlurryCrypto", "Cannot decrypt, invalid params.");
            return null;
        }
        try {
            Cipher cipher = Cipher.getInstance(oooO00o.OooO0Oo);
            cipher.init(2, key, ivParameterSpec);
            return this.OooO00o.OooO00o(new ByteArrayInputStream(cipher.doFinal(bArr)));
        } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e) {
            C1779qa.OooO0OO(5, "FlurryCrypto", "Error in decrypt " + e.getMessage());
            return null;
        }
    }

    @SuppressLint({"TrulyRandom"})
    public final byte[] OooO0O0(ObjectType objecttype, Key key, IvParameterSpec ivParameterSpec, OooO00o oooO00o) throws IOException {
        if (objecttype == null || key == null || oooO00o == null) {
            C1779qa.OooO0OO(5, "FlurryCrypto", "Cannot encrypt, invalid params.");
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.OooO00o.OooO0O0(byteArrayOutputStream, objecttype);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            Cipher cipher = Cipher.getInstance(oooO00o.OooO0Oo);
            cipher.init(1, key, ivParameterSpec);
            return cipher.doFinal(byteArray);
        } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e) {
            C1779qa.OooO0OO(5, "FlurryCrypto", "Error in encrypt " + e.getMessage());
            return null;
        }
    }
}
