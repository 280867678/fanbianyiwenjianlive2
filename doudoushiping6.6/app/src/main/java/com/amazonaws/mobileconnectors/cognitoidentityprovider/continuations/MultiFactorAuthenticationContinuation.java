package com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations;

import android.content.Context;
import android.os.Handler;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUserCodeDeliveryDetails;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.AuthenticationHandler;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.util.CognitoServiceConstants;
import com.amazonaws.services.cognitoidentityprovider.model.RespondToAuthChallengeResult;

/* loaded from: classes2.dex */
public class MultiFactorAuthenticationContinuation implements CognitoIdentityProviderContinuation<CognitoUserCodeDeliveryDetails> {

    /* renamed from: a */
    public static final boolean f7245a = true;

    /* renamed from: b */
    public static final boolean f7246b = false;

    /* renamed from: c */
    private final CognitoUser f7247c;

    /* renamed from: d */
    private final Context f7248d;

    /* renamed from: e */
    private final RespondToAuthChallengeResult f7249e;

    /* renamed from: f */
    private final boolean f7250f;

    /* renamed from: g */
    private final AuthenticationHandler f7251g;

    /* renamed from: h */
    private String f7252h = null;

    public MultiFactorAuthenticationContinuation(CognitoUser cognitoUser, Context context, RespondToAuthChallengeResult respondToAuthChallengeResult, boolean z, AuthenticationHandler authenticationHandler) {
        this.f7247c = cognitoUser;
        this.f7248d = context;
        this.f7251g = authenticationHandler;
        this.f7250f = z;
        this.f7249e = respondToAuthChallengeResult;
    }

    /* renamed from: a */
    public CognitoUserCodeDeliveryDetails mo65061c() {
        if (CognitoServiceConstants.f7337h.equals(this.f7249e.getChallengeName())) {
            return new CognitoUserCodeDeliveryDetails("Time-based One-time Password", this.f7249e.getChallengeParameters().get("FRIENDLY_DEVICE_NAME"), null);
        }
        if ("SMS_MFA".equals(this.f7249e.getChallengeName())) {
            return new CognitoUserCodeDeliveryDetails(this.f7249e.getChallengeParameters().get(CognitoServiceConstants.f7310C), this.f7249e.getChallengeParameters().get(CognitoServiceConstants.f7309B), null);
        }
        return new CognitoUserCodeDeliveryDetails("", "", "");
    }

    @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations.CognitoIdentityProviderContinuation
    /* renamed from: b */
    public void mo65062b() {
        Runnable runnable;
        if (this.f7250f) {
            new Thread(new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations.MultiFactorAuthenticationContinuation.1
                @Override // java.lang.Runnable
                public void run() {
                    Runnable runnable2;
                    Handler handler = new Handler(MultiFactorAuthenticationContinuation.this.f7248d.getMainLooper());
                    try {
                        runnable2 = MultiFactorAuthenticationContinuation.this.f7247c.m65220a(MultiFactorAuthenticationContinuation.this.f7252h, MultiFactorAuthenticationContinuation.this.f7249e, MultiFactorAuthenticationContinuation.this.f7251g, true);
                    } catch (Exception e) {
                        runnable2 = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations.MultiFactorAuthenticationContinuation.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                MultiFactorAuthenticationContinuation.this.f7251g.mo65056a(e);
                            }
                        };
                    }
                    handler.post(runnable2);
                }
            }).start();
            return;
        }
        try {
            runnable = this.f7247c.m65220a(this.f7252h, this.f7249e, this.f7251g, false);
        } catch (Exception e) {
            runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations.MultiFactorAuthenticationContinuation.2
                @Override // java.lang.Runnable
                public void run() {
                    MultiFactorAuthenticationContinuation.this.f7251g.mo65056a(e);
                }
            };
        }
        runnable.run();
    }

    /* renamed from: a */
    public void m65078a(String str) {
        this.f7252h = str;
    }
}
