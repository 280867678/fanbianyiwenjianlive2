package com.amazonaws.mobileconnectors.cognitoidentityprovider.tokens;

import com.amazonaws.mobileconnectors.cognitoidentityprovider.exceptions.CognitoInternalErrorException;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.util.CognitoJWTParser;
import java.util.Date;

/* loaded from: classes2.dex */
public class CognitoAccessToken extends CognitoUserToken {

    /* renamed from: a */
    private static final int f7274a = 1000;

    public CognitoAccessToken(String str) {
        super(str);
    }

    /* renamed from: a */
    public String m65037a() {
        return super.mo65030a_();
    }

    /* renamed from: b */
    public Date m65036b() {
        try {
            String a = CognitoJWTParser.m65000a(super.mo65030a_(), "exp");
            if (a == null) {
                return null;
            }
            return new Date(Long.parseLong(a) * 1000);
        } catch (Exception e) {
            throw new CognitoInternalErrorException(e.getMessage());
        }
    }

    /* renamed from: c */
    public String m65035c() throws Exception {
        return CognitoJWTParser.m65000a(super.mo65030a_(), "username");
    }
}
