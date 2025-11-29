package com.amazonaws.mobileconnectors.cognitoidentityprovider;

import android.util.Log;
import com.amazonaws.SDKGlobalConfiguration;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.tokens.CognitoAccessToken;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.tokens.CognitoIdToken;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.tokens.CognitoRefreshToken;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.util.CognitoIdentityProviderClientConfig;
import java.util.Date;

/* loaded from: classes2.dex */
public class CognitoUserSession {

    /* renamed from: a */
    private static final int f7195a = 1000;

    /* renamed from: b */
    private static final String f7196b = "CognitoUserSession";

    /* renamed from: c */
    private final CognitoIdToken f7197c;

    /* renamed from: d */
    private final CognitoAccessToken f7198d;

    /* renamed from: e */
    private final CognitoRefreshToken f7199e;

    public CognitoUserSession(CognitoIdToken cognitoIdToken, CognitoAccessToken cognitoAccessToken, CognitoRefreshToken cognitoRefreshToken) {
        this.f7197c = cognitoIdToken;
        this.f7198d = cognitoAccessToken;
        this.f7199e = cognitoRefreshToken;
    }

    /* renamed from: a */
    public CognitoIdToken m65122a() {
        return this.f7197c;
    }

    /* renamed from: b */
    public CognitoAccessToken m65121b() {
        return this.f7198d;
    }

    /* renamed from: c */
    public CognitoRefreshToken m65120c() {
        return this.f7199e;
    }

    /* renamed from: d */
    public boolean m65119d() {
        Date date = new Date();
        try {
            if (this.f7197c == null) {
                Log.w(f7196b, "CognitoUserSession is not valid because idToken is null.");
                return false;
            } else if (this.f7198d == null) {
                Log.w(f7196b, "CognitoUserSession is not valid because accessToken is null.");
                return false;
            } else {
                return date.before(this.f7198d.m65036b()) & date.before(this.f7197c.m65033b());
            }
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: e */
    public boolean m65118e() {
        try {
            if (this.f7197c == null) {
                Log.w(f7196b, "CognitoUserSession is not valid because idToken is null.");
                return false;
            } else if (this.f7198d == null) {
                Log.w(f7196b, "CognitoUserSession is not valid because accessToken is null.");
                return false;
            } else {
                long currentTimeMillis = System.currentTimeMillis() - (SDKGlobalConfiguration.m66303a() * 1000);
                return this.f7197c.m65033b().getTime() - currentTimeMillis > CognitoIdentityProviderClientConfig.m65003a() && this.f7198d.m65036b().getTime() - currentTimeMillis > CognitoIdentityProviderClientConfig.m65003a();
            }
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: f */
    public String m65117f() {
        CognitoAccessToken cognitoAccessToken = this.f7198d;
        if (cognitoAccessToken != null) {
            try {
                return cognitoAccessToken.m65035c();
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
