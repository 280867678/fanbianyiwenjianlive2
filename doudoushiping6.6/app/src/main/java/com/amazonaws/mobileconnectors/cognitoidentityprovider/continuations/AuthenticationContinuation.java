package com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations;

import android.content.Context;
import android.os.Handler;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.AuthenticationHandler;

/* loaded from: classes2.dex */
public class AuthenticationContinuation implements CognitoIdentityProviderContinuation<String> {

    /* renamed from: a */
    public static final boolean f7201a = true;

    /* renamed from: b */
    public static final boolean f7202b = false;

    /* renamed from: c */
    private final CognitoUser f7203c;

    /* renamed from: d */
    private final Context f7204d;

    /* renamed from: e */
    private final AuthenticationHandler f7205e;

    /* renamed from: f */
    private final boolean f7206f;

    /* renamed from: g */
    private AuthenticationDetails f7207g = null;

    /* renamed from: a */
    public String mo65061c() {
        return "AuthenticationDetails";
    }

    public AuthenticationContinuation(CognitoUser cognitoUser, Context context, boolean z, AuthenticationHandler authenticationHandler) {
        this.f7203c = cognitoUser;
        this.f7204d = context;
        this.f7206f = z;
        this.f7205e = authenticationHandler;
    }

    @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations.CognitoIdentityProviderContinuation
    /* renamed from: b */
    public void mo65062b() {
        Runnable runnable;
        if (this.f7206f) {
            new Thread(new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations.AuthenticationContinuation.1
                @Override // java.lang.Runnable
                public void run() {
                    Runnable runnable2;
                    Handler handler = new Handler(AuthenticationContinuation.this.f7204d.getMainLooper());
                    try {
                        runnable2 = AuthenticationContinuation.this.f7203c.m65240a(AuthenticationContinuation.this.f7207g, AuthenticationContinuation.this.f7205e, true);
                    } catch (Exception e) {
                        runnable2 = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations.AuthenticationContinuation.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                AuthenticationContinuation.this.f7205e.mo65056a(e);
                            }
                        };
                    }
                    handler.post(runnable2);
                }
            }).start();
            return;
        }
        try {
            runnable = this.f7203c.m65240a(this.f7207g, this.f7205e, false);
        } catch (Exception e) {
            runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations.AuthenticationContinuation.2
                @Override // java.lang.Runnable
                public void run() {
                    AuthenticationContinuation.this.f7205e.mo65056a(e);
                }
            };
        }
        runnable.run();
    }

    /* renamed from: a */
    public void m65111a(AuthenticationDetails authenticationDetails) {
        this.f7207g = authenticationDetails;
    }
}
