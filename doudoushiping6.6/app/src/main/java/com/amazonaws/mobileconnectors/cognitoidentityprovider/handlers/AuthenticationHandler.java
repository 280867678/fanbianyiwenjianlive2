package com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers;

import com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoDevice;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUserSession;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations.AuthenticationContinuation;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations.ChallengeContinuation;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations.MultiFactorAuthenticationContinuation;

/* loaded from: classes2.dex */
public interface AuthenticationHandler {
    /* renamed from: a */
    void mo65060a(CognitoUserSession cognitoUserSession, CognitoDevice cognitoDevice);

    /* renamed from: a */
    void mo65059a(AuthenticationContinuation authenticationContinuation, String str);

    /* renamed from: a */
    void mo65058a(ChallengeContinuation challengeContinuation);

    /* renamed from: a */
    void mo65057a(MultiFactorAuthenticationContinuation multiFactorAuthenticationContinuation);

    /* renamed from: a */
    void mo65056a(Exception exc);
}
