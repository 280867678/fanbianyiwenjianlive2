package com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations;

import android.content.Context;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.exceptions.CognitoParameterInvalidException;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.AuthenticationHandler;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.util.CognitoServiceConstants;
import com.amazonaws.services.cognitoidentityprovider.model.RespondToAuthChallengeResult;
import com.amazonaws.util.StringUtils;
import com.xiaomi.mipush.sdk.C16737c;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes2.dex */
public class RegisterMfaContinuation extends ChallengeContinuation {

    /* renamed from: e */
    private List<String> f7261e = m65066c(mo65061c().get(CognitoServiceConstants.f7312E));

    public RegisterMfaContinuation(CognitoUser cognitoUser, Context context, String str, String str2, String str3, RespondToAuthChallengeResult respondToAuthChallengeResult, boolean z, AuthenticationHandler authenticationHandler) {
        super(cognitoUser, context, str, str2, str3, respondToAuthChallengeResult, z, authenticationHandler);
    }

    /* renamed from: f */
    public List<String> m65065f() {
        if (this.f7261e == null) {
            this.f7261e = m65066c(mo65061c().get(CognitoServiceConstants.f7312E));
        }
        return this.f7261e;
    }

    /* renamed from: b */
    public void m65067b(String str) {
        if (!StringUtils.m61905a((CharSequence) str)) {
            m65093a(str);
            return;
        }
        throw new CognitoParameterInvalidException("session token cannot be null");
    }

    @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations.ChallengeContinuation, com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations.CognitoIdentityProviderContinuation
    /* renamed from: b */
    public void mo65062b() {
        super.mo65062b();
    }

    /* renamed from: c */
    private List<String> m65066c(String str) {
        return Arrays.asList(str.replace("[", "").replace("]", "").replace("\"", "").split(C16737c.f52602r));
    }
}
