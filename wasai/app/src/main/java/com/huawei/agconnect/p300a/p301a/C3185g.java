package com.huawei.agconnect.p300a.p301a;

import android.content.Context;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;

/* renamed from: com.huawei.agconnect.a.a.g */
/* loaded from: classes.dex */
class C3185g extends C3184f {

    /* renamed from: a */
    private final Map<String, String> f15255a = new HashMap();

    /* renamed from: b */
    private final Object f15256b = new Object();

    /* renamed from: c */
    private SecretKey f15257c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3185g(Context context, String str) {
        super(context, str);
        try {
            String a = m9465a("/AD91D45E3E72DB6989DDCB13287E75061FABCB933D886E6C6ABEF0939B577138");
            String a2 = m9465a("/B314B3BF013DF5AC4134E880AF3D2B7C9FFBE8F0305EAC1C898145E2BCF1F21C");
            String a3 = m9465a("/C767BD8FDF53E53D059BE95B09E2A71056F5F180AECC62836B287ACA5793421B");
            String a4 = m9465a("/DCB3E6D4C2CF80F30D89CDBC412C964DA8381BB84668769391FBCC3E329AD0FD");
            if (a != null && a2 != null && a3 != null && a4 != null) {
                this.f15257c = C3183e.m9468a(C3181c.m9475a(a), C3181c.m9475a(a2), C3181c.m9475a(a3), C3181c.m9475a(a4));
            }
        } catch (NoSuchAlgorithmException | InvalidKeySpecException unused) {
            Log.e("SecurityResourcesReader", "Exception when reading the 'K&I' for 'Config'.");
            this.f15257c = null;
        }
    }

    /* renamed from: a */
    private String m9465a(String str) {
        return super.mo9464a(str, (String) null);
    }

    /* renamed from: a */
    private static byte[] m9463a(SecretKey secretKey, byte[] bArr) throws GeneralSecurityException {
        if (secretKey == null || bArr == null) {
            throw new NullPointerException("key or cipherText must not be null.");
        }
        byte[] copyOfRange = Arrays.copyOfRange(bArr, 1, 17);
        Cipher instance = Cipher.getInstance("AES/CBC/PKCS5Padding");
        instance.init(2, secretKey, new IvParameterSpec(copyOfRange));
        return instance.doFinal(bArr, copyOfRange.length + 1, (bArr.length - copyOfRange.length) - 1);
    }

    @Override // com.huawei.agconnect.p300a.p301a.C3184f, com.huawei.agconnect.p300a.p301a.AbstractC3180b
    /* renamed from: a */
    public String mo9464a(String str, String str2) {
        if (this.f15257c == null) {
            Log.e("SecurityResourcesReader", "KEY is null return def directly");
            return str2;
        }
        synchronized (this.f15256b) {
            String str3 = this.f15255a.get(str);
            if (str3 != null) {
                return str3;
            }
            String a = m9465a(str);
            if (a == null) {
                return str2;
            }
            try {
                String str4 = new String(m9463a(this.f15257c, C3181c.m9475a(a)), "UTF-8");
                this.f15255a.put(str, str4);
                return str4;
            } catch (UnsupportedEncodingException | GeneralSecurityException unused) {
                Log.e("SecurityResourcesReader", "Exception when reading the 'V' for 'Config'.");
                return str2;
            }
        }
    }
}
