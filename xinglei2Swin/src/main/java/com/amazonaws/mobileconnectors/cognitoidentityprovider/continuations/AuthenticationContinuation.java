package com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations;

import android.content.Context;
import android.os.Handler;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.AuthenticationHandler;

public class AuthenticationContinuation implements CognitoIdentityProviderContinuation<String> {
    public static final boolean RUN_IN_BACKGROUND = true;
    public static final boolean RUN_IN_CURRENT = false;
    private AuthenticationDetails authenticationDetails = null;
    private final AuthenticationHandler callback;
    private final Context context;
    private final boolean runInBackground;
    private final CognitoUser user;

    public String getParameters() {
        return "AuthenticationDetails";
    }

    public AuthenticationContinuation(CognitoUser cognitoUser, Context context, boolean z, AuthenticationHandler authenticationHandler) {
        this.user = cognitoUser;
        this.context = context;
        this.runInBackground = z;
        this.callback = authenticationHandler;
    }

    public void continueTask() {
        if (this.runInBackground) {
            new Thread(new Runnable() {
                public void run() {
                    Runnable initiateUserAuthentication;
                    Handler handler = new Handler(AuthenticationContinuation.this.context.getMainLooper());
                    try {
                        initiateUserAuthentication = AuthenticationContinuation.this.user.initiateUserAuthentication(AuthenticationContinuation.this.authenticationDetails, AuthenticationContinuation.this.callback, true);
                    } catch (final Exception e) {
                        initiateUserAuthentication = new Runnable() {
                            public void run() {
                                AuthenticationContinuation.this.callback.onFailure(e);
                            }
                        };
                    }
                    handler.post(initiateUserAuthentication);
                }
            }).start();
            return;
        }
        Runnable initiateUserAuthentication;
        try {
            initiateUserAuthentication = this.user.initiateUserAuthentication(this.authenticationDetails, this.callback, false);
        } catch (final Exception e) {
            initiateUserAuthentication = new Runnable() {
                public void run() {
                    AuthenticationContinuation.this.callback.onFailure(e);
                }
            };
        }
        initiateUserAuthentication.run();
    }

    public void setAuthenticationDetails(AuthenticationDetails authenticationDetails) {
        this.authenticationDetails = authenticationDetails;
    }
}
