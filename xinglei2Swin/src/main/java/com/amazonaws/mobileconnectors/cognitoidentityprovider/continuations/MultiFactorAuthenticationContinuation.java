package com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations;

import android.content.Context;
import android.os.Handler;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUserCodeDeliveryDetails;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.AuthenticationHandler;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.util.CognitoServiceConstants;
import com.amazonaws.services.cognitoidentityprovider.model.RespondToAuthChallengeResult;

public class MultiFactorAuthenticationContinuation implements CognitoIdentityProviderContinuation<CognitoUserCodeDeliveryDetails> {
    public static final boolean RUN_IN_BACKGROUND = true;
    public static final boolean RUN_IN_CURRENT = false;
    private final AuthenticationHandler callback;
    private final RespondToAuthChallengeResult challenge;
    private final Context context;
    private String mfaCode = null;
    private final boolean runInBackground;
    private final CognitoUser user;

    public MultiFactorAuthenticationContinuation(CognitoUser cognitoUser, Context context, RespondToAuthChallengeResult respondToAuthChallengeResult, boolean z, AuthenticationHandler authenticationHandler) {
        this.user = cognitoUser;
        this.context = context;
        this.callback = authenticationHandler;
        this.runInBackground = z;
        this.challenge = respondToAuthChallengeResult;
    }

    public CognitoUserCodeDeliveryDetails getParameters() {
        if (CognitoServiceConstants.CHLG_TYPE_SOFTWARE_TOKEN_MFA.equals(this.challenge.getChallengeName())) {
            return new CognitoUserCodeDeliveryDetails("Time-based One-time Password", (String) this.challenge.getChallengeParameters().get("FRIENDLY_DEVICE_NAME"), null);
        }
        if ("SMS_MFA".equals(this.challenge.getChallengeName())) {
            return new CognitoUserCodeDeliveryDetails((String) this.challenge.getChallengeParameters().get(CognitoServiceConstants.CHLG_PARAM_CODE_DEL_DESTINATION), (String) this.challenge.getChallengeParameters().get(CognitoServiceConstants.CHLG_PARAM_CODE_DEL_MEDIUM), null);
        }
        String str = "";
        return new CognitoUserCodeDeliveryDetails(str, str, str);
    }

    public void continueTask() {
        if (this.runInBackground) {
            new Thread(new Runnable() {
                public void run() {
                    Runnable respondToMfaChallenge;
                    Handler handler = new Handler(MultiFactorAuthenticationContinuation.this.context.getMainLooper());
                    try {
                        respondToMfaChallenge = MultiFactorAuthenticationContinuation.this.user.respondToMfaChallenge(MultiFactorAuthenticationContinuation.this.mfaCode, MultiFactorAuthenticationContinuation.this.challenge, MultiFactorAuthenticationContinuation.this.callback, true);
                    } catch (final Exception e) {
                        respondToMfaChallenge = new Runnable() {
                            public void run() {
                                MultiFactorAuthenticationContinuation.this.callback.onFailure(e);
                            }
                        };
                    }
                    handler.post(respondToMfaChallenge);
                }
            }).start();
            return;
        }
        Runnable respondToMfaChallenge;
        try {
            respondToMfaChallenge = this.user.respondToMfaChallenge(this.mfaCode, this.challenge, this.callback, false);
        } catch (final Exception e) {
            respondToMfaChallenge = new Runnable() {
                public void run() {
                    MultiFactorAuthenticationContinuation.this.callback.onFailure(e);
                }
            };
        }
        respondToMfaChallenge.run();
    }

    public void setMfaCode(String str) {
        this.mfaCode = str;
    }
}
