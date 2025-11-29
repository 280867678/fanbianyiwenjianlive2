package com.amazonaws.cognito.clientcontext.util;

import android.util.Base64;
import android.util.Log;
import com.amazonaws.cognito.clientcontext.data.ConfigurationConstant;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

public class SignatureGenerator {
    private static final String ALGORITHM = "HmacSHA256";
    private static final String TAG = "HMAC_SHA256_Signature";

    public String getSignature(String str, String str2, String str3) {
        String str4 = ALGORITHM;
        try {
            Mac instance = Mac.getInstance(str4);
            instance.init(new SecretKeySpec(str2.getBytes(ConfigurationConstant.DEFAULT_CHARSET), str4));
            instance.update(str3.getBytes(ConfigurationConstant.DEFAULT_CHARSET));
            return Base64.encodeToString(instance.doFinal(str.getBytes(ConfigurationConstant.DEFAULT_CHARSET)), null);
        } catch (String str5) {
            logWarning(str5);
            return "";
        }
    }

    private void logWarning(Exception exception) {
        Log.w(TAG, "Exception while completing context data signature", exception);
    }
}
