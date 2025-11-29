package com.huawei.hms.p329g;

import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.huawei.hms.g.bc */
/* loaded from: classes.dex */
public class C3361bc implements AbstractC3362bd {
    @Override // com.huawei.hms.p329g.AbstractC3362bd
    /* renamed from: a */
    public String mo8588a(String str, String str2) {
        C3385g.m8415b("HmacSHA256Crypt", "No HMAC_SHA256 decryption method");
        return "";
    }

    @Override // com.huawei.hms.p329g.AbstractC3362bd
    /* renamed from: a */
    public String mo8587a(String str, byte[] bArr) {
        String str2;
        String str3;
        if (bArr == null || bArr.length == 0) {
            C3385g.m8413c("HmacSHA256Crypt", "encrypt: content is empty or null");
            return "";
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes(Charset.forName("UTF-8")), "HmacSHA256");
        try {
            Mac instance = Mac.getInstance(secretKeySpec.getAlgorithm());
            instance.init(secretKeySpec);
            return AbstractC3360bb.m8589a(instance.doFinal(bArr));
        } catch (InvalidKeyException unused) {
            str3 = "HmacSHA256Crypt";
            str2 = "Exception has happened when digest2byte,From Invalid key!";
            C3385g.m8413c(str3, str2);
            return "";
        } catch (NoSuchAlgorithmException unused2) {
            str3 = "HmacSHA256Crypt";
            str2 = "When digest2byte executed Exception has happened!From Algorithm error !";
            C3385g.m8413c(str3, str2);
            return "";
        }
    }

    @Override // com.huawei.hms.p329g.AbstractC3362bd
    /* renamed from: b */
    public String mo8584b(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            C3385g.m8413c("HmacSHA256Crypt", "key or content is empty");
            return "";
        }
        try {
            return mo8587a(str, str2.getBytes("UTF-8"));
        } catch (UnsupportedEncodingException unused) {
            C3385g.m8415b("HmacSHA256Crypt", "Unsupported encoding exception,utf-8");
            return "";
        }
    }
}
