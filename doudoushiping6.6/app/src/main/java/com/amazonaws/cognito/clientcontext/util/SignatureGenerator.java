package com.amazonaws.cognito.clientcontext.util;

import android.util.Base64;
import android.util.Log;
import com.amazonaws.cognito.clientcontext.data.ConfigurationConstant;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes2.dex */
public class SignatureGenerator {

    /* renamed from: a */
    private static final String f6208a = "HMAC_SHA256_Signature";

    /* renamed from: b */
    private static final String f6209b = "HmacSHA256";

    /* renamed from: a */
    public String m66040a(String str, String str2, String str3) {
        try {
            Mac mac = Mac.getInstance(f6209b);
            mac.init(new SecretKeySpec(str2.getBytes(ConfigurationConstant.f6160a), f6209b));
            mac.update(str3.getBytes(ConfigurationConstant.f6160a));
            return Base64.encodeToString(mac.doFinal(str.getBytes(ConfigurationConstant.f6160a)), 0);
        } catch (Exception e) {
            m66041a(e);
            return "";
        }
    }

    /* renamed from: a */
    private void m66041a(Exception exc) {
        Log.w(f6208a, "Exception while completing context data signature", exc);
    }
}
