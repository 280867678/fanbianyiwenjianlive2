package com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations;

import android.content.Context;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.exceptions.CognitoParameterInvalidException;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.AuthenticationHandler;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.util.CognitoServiceConstants;
import com.amazonaws.services.cognitoidentityprovider.model.RespondToAuthChallengeResult;
import com.xiaomi.mipush.sdk.C16737c;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* loaded from: classes2.dex */
public class ChooseMfaContinuation extends ChallengeContinuation {

    /* renamed from: e */
    private List<String> f7236e = m65085c(mo65061c().get(CognitoServiceConstants.f7311D));

    public ChooseMfaContinuation(CognitoUser cognitoUser, Context context, String str, String str2, String str3, RespondToAuthChallengeResult respondToAuthChallengeResult, boolean z, AuthenticationHandler authenticationHandler) {
        super(cognitoUser, context, str, str2, str3, respondToAuthChallengeResult, z, authenticationHandler);
    }

    /* renamed from: f */
    public List<String> m65084f() {
        if (this.f7236e == null) {
            this.f7236e = m65085c(mo65061c().get(CognitoServiceConstants.f7311D));
        }
        return this.f7236e;
    }

    /* renamed from: b */
    public void m65086b(String str) {
        List<String> f = m65084f();
        if (str == null || !f.contains(str)) {
            throw new CognitoParameterInvalidException(String.format(Locale.US, "invalid MFA option: %s", str));
        }
        m65092a(CognitoServiceConstants.f7325R, str);
    }

    @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations.ChallengeContinuation, com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations.CognitoIdentityProviderContinuation
    /* renamed from: b */
    public void mo65062b() {
        if (this.f7220c.containsKey(CognitoServiceConstants.f7325R)) {
            super.mo65062b();
            return;
        }
        throw new CognitoParameterInvalidException("MFA option is not set");
    }

    /* renamed from: c */
    private List<String> m65085c(String str) {
        return Arrays.asList(str.replace("[", "").replace("]", "").replace("\"", "").split(C16737c.f52602r));
    }
}
