package com.amazonaws.mobile.client.results;

import com.amazonaws.mobileconnectors.cognitoidentityprovider.util.CognitoJWTParser;
import java.util.Date;

/* loaded from: classes2.dex */
public class Token {

    /* renamed from: a */
    public static final int f6874a = 1000;

    /* renamed from: b */
    private final String f6875b;

    public Token(String str) {
        this.f6875b = str;
    }

    /* renamed from: a */
    public String m65322a() {
        return this.f6875b;
    }

    /* renamed from: b */
    public Date m65320b() {
        return m65321a("exp");
    }

    /* renamed from: c */
    public Date m65318c() {
        return m65321a("nbf");
    }

    /* renamed from: d */
    public Date m65317d() {
        return m65321a("iat");
    }

    /* renamed from: a */
    Date m65321a(String str) {
        try {
            String a = CognitoJWTParser.m65000a(this.f6875b, str);
            if (a == null) {
                return null;
            }
            return new Date(Long.parseLong(a) * 1000);
        } catch (Exception e) {
            throw new RuntimeException("Failed to get claim from token", e);
        }
    }

    /* renamed from: b */
    public String m65319b(String str) {
        return CognitoJWTParser.m65000a(this.f6875b, str);
    }
}
