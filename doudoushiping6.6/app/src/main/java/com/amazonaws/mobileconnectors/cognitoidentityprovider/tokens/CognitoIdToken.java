package com.amazonaws.mobileconnectors.cognitoidentityprovider.tokens;

import com.amazonaws.mobileconnectors.cognitoidentityprovider.exceptions.CognitoInternalErrorException;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.util.CognitoJWTParser;
import java.util.Date;

/* loaded from: classes2.dex */
public class CognitoIdToken extends CognitoUserToken {

    /* renamed from: a */
    private static final int f7275a = 1000;

    public CognitoIdToken(String str) {
        super(str);
    }

    /* renamed from: a */
    public String m65034a() {
        return super.mo65030a_();
    }

    /* renamed from: b */
    public Date m65033b() {
        try {
            String a = CognitoJWTParser.m65000a(super.mo65030a_(), "exp");
            if (a == null) {
                return null;
            }
            return new Date(Long.parseLong(a) * 1000);
        } catch (Exception e) {
            throw new CognitoInternalErrorException(e.getMessage(), e);
        }
    }

    /* renamed from: c */
    public Date m65032c() {
        try {
            String a = CognitoJWTParser.m65000a(super.mo65030a_(), "nbf");
            if (a == null) {
                return null;
            }
            return new Date(Long.parseLong(a) * 1000);
        } catch (Exception e) {
            throw new CognitoInternalErrorException(e.getMessage(), e);
        }
    }

    /* renamed from: d */
    public Date m65031d() {
        try {
            String a = CognitoJWTParser.m65000a(super.mo65030a_(), "iat");
            if (a == null) {
                return null;
            }
            return new Date(Long.parseLong(a) * 1000);
        } catch (Exception e) {
            throw new CognitoInternalErrorException(e.getMessage(), e);
        }
    }
}
