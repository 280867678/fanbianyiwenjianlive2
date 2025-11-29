package com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations;

import android.content.Context;
import android.os.Handler;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.AuthenticationHandler;
import com.amazonaws.services.cognitoidentityprovider.model.RespondToAuthChallengeRequest;
import com.amazonaws.services.cognitoidentityprovider.model.RespondToAuthChallengeResult;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class ChallengeContinuation implements CognitoIdentityProviderContinuation<Map<String, String>> {
    public static final boolean RUN_IN_BACKGROUND = true;
    public static final boolean RUN_IN_CURRENT = false;
    private final AuthenticationHandler callback;
    protected Map<String, String> challengeResponses = new HashMap();
    private final RespondToAuthChallengeResult challengeResult;
    private final String clientId;
    protected Map<String, String> clientMetaData;
    private final Context context;
    private final boolean runInBackground;
    private final String secretHash;
    private final CognitoUser user;
    private final String username;

    public ChallengeContinuation(CognitoUser cognitoUser, Context context, String str, String str2, String str3, RespondToAuthChallengeResult respondToAuthChallengeResult, boolean z, AuthenticationHandler authenticationHandler) {
        this.challengeResult = respondToAuthChallengeResult;
        this.context = context;
        this.clientId = str2;
        this.secretHash = str3;
        this.user = cognitoUser;
        this.username = str;
        this.callback = authenticationHandler;
        this.runInBackground = z;
    }

    public Map<String, String> getClientMetaData() {
        return this.clientMetaData;
    }

    public void setClientMetaData(Map<String, String> map) {
        this.clientMetaData = Collections.unmodifiableMap(map);
    }

    public Map<String, String> getParameters() {
        return this.challengeResult.getChallengeParameters();
    }

    public String getChallengeName() {
        return this.challengeResult.getChallengeName();
    }

    public void setChallengeResponse(String str, String str2) {
        this.challengeResponses.put(str, str2);
    }

    public void continueTask() {
        final RespondToAuthChallengeRequest respondToAuthChallengeRequest = new RespondToAuthChallengeRequest();
        this.challengeResponses.put("USERNAME", this.username);
        this.challengeResponses.put("SECRET_HASH", this.secretHash);
        respondToAuthChallengeRequest.setChallengeName(this.challengeResult.getChallengeName());
        respondToAuthChallengeRequest.setSession(this.challengeResult.getSession());
        respondToAuthChallengeRequest.setClientId(this.clientId);
        respondToAuthChallengeRequest.setChallengeResponses(this.challengeResponses);
        Map map = this.clientMetaData;
        if (map != null) {
            respondToAuthChallengeRequest.setClientMetadata(map);
        }
        if (this.runInBackground) {
            new Thread(new Runnable() {
                public void run() {
                    Runnable respondToChallenge;
                    Handler handler = new Handler(ChallengeContinuation.this.context.getMainLooper());
                    try {
                        respondToChallenge = ChallengeContinuation.this.user.respondToChallenge(respondToAuthChallengeRequest, ChallengeContinuation.this.callback, true);
                    } catch (final Exception e) {
                        respondToChallenge = new Runnable() {
                            public void run() {
                                ChallengeContinuation.this.callback.onFailure(e);
                            }
                        };
                    }
                    handler.post(respondToChallenge);
                }
            }).start();
            return;
        }
        Runnable respondToChallenge;
        try {
            respondToChallenge = this.user.respondToChallenge(respondToAuthChallengeRequest, this.callback, false);
        } catch (final Exception e) {
            respondToChallenge = new Runnable() {
                public void run() {
                    ChallengeContinuation.this.callback.onFailure(e);
                }
            };
        }
        respondToChallenge.run();
    }

    public void setResponseSessionCode(String str) {
        this.challengeResult.setSession(str);
    }
}
