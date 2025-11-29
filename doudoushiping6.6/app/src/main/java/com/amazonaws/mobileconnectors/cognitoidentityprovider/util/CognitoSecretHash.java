package com.amazonaws.mobileconnectors.cognitoidentityprovider.util;

import com.amazonaws.mobileconnectors.cognitoidentityprovider.exceptions.CognitoInternalErrorException;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.exceptions.CognitoParameterInvalidException;
import com.amazonaws.util.Base64;
import com.amazonaws.util.StringUtils;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes2.dex */
public final class CognitoSecretHash {

    /* renamed from: a */
    private static final String f7307a = "HmacSHA256";

    /* renamed from: a */
    public static String m64994a(String str, String str2, String str3) {
        if (str == null) {
            throw new CognitoParameterInvalidException("user ID cannot be null");
        } else if (str2 == null) {
            throw new CognitoParameterInvalidException("client ID cannot be null");
        } else if (StringUtils.m61905a((CharSequence) str3)) {
            return null;
        } else {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str3.getBytes(StringUtils.f9201a), f7307a);
            try {
                Mac mac = Mac.getInstance(f7307a);
                mac.init(secretKeySpec);
                mac.update(str.getBytes(StringUtils.f9201a));
                return new String(Base64.encode(mac.doFinal(str2.getBytes(StringUtils.f9201a))));
            } catch (Exception unused) {
                throw new CognitoInternalErrorException("errors in HMAC calculation");
            }
        }
    }
}
