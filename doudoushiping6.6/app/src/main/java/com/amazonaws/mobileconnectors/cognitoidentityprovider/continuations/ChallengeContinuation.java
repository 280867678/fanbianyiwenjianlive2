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

/* loaded from: classes2.dex */
public class ChallengeContinuation implements CognitoIdentityProviderContinuation<Map<String, String>> {

    /* renamed from: a */
    public static final boolean f7218a = true;

    /* renamed from: b */
    public static final boolean f7219b = false;

    /* renamed from: c */
    protected Map<String, String> f7220c = new HashMap();

    /* renamed from: d */
    protected Map<String, String> f7221d;

    /* renamed from: e */
    private final RespondToAuthChallengeResult f7222e;

    /* renamed from: f */
    private final Context f7223f;

    /* renamed from: g */
    private final String f7224g;

    /* renamed from: h */
    private final String f7225h;

    /* renamed from: i */
    private final CognitoUser f7226i;

    /* renamed from: j */
    private final String f7227j;

    /* renamed from: k */
    private final AuthenticationHandler f7228k;

    /* renamed from: l */
    private final boolean f7229l;

    public ChallengeContinuation(CognitoUser cognitoUser, Context context, String str, String str2, String str3, RespondToAuthChallengeResult respondToAuthChallengeResult, boolean z, AuthenticationHandler authenticationHandler) {
        this.f7222e = respondToAuthChallengeResult;
        this.f7223f = context;
        this.f7224g = str2;
        this.f7225h = str3;
        this.f7226i = cognitoUser;
        this.f7227j = str;
        this.f7228k = authenticationHandler;
        this.f7229l = z;
    }

    /* renamed from: a */
    public Map<String, String> m65095a() {
        return this.f7221d;
    }

    /* renamed from: a */
    public void m65091a(Map<String, String> map) {
        this.f7221d = Collections.unmodifiableMap(map);
    }

    /* renamed from: d */
    public Map<String, String> mo65061c() {
        return this.f7222e.getChallengeParameters();
    }

    /* renamed from: e */
    public String m65087e() {
        return this.f7222e.getChallengeName();
    }

    /* renamed from: a */
    public void m65092a(String str, String str2) {
        this.f7220c.put(str, str2);
    }

    @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations.CognitoIdentityProviderContinuation
    /* renamed from: b */
    public void mo65062b() {
        Runnable runnable;
        final RespondToAuthChallengeRequest respondToAuthChallengeRequest = new RespondToAuthChallengeRequest();
        this.f7220c.put("USERNAME", this.f7227j);
        this.f7220c.put("SECRET_HASH", this.f7225h);
        respondToAuthChallengeRequest.setChallengeName(this.f7222e.getChallengeName());
        respondToAuthChallengeRequest.setSession(this.f7222e.getSession());
        respondToAuthChallengeRequest.setClientId(this.f7224g);
        respondToAuthChallengeRequest.setChallengeResponses(this.f7220c);
        Map<String, String> map = this.f7221d;
        if (map != null) {
            respondToAuthChallengeRequest.setClientMetadata(map);
        }
        if (this.f7229l) {
            new Thread(new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations.ChallengeContinuation.1
                @Override // java.lang.Runnable
                public void run() {
                    Runnable runnable2;
                    Handler handler = new Handler(ChallengeContinuation.this.f7223f.getMainLooper());
                    try {
                        runnable2 = ChallengeContinuation.this.f7226i.m65229a(respondToAuthChallengeRequest, ChallengeContinuation.this.f7228k, true);
                    } catch (Exception e) {
                        runnable2 = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations.ChallengeContinuation.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                ChallengeContinuation.this.f7228k.mo65056a(e);
                            }
                        };
                    }
                    handler.post(runnable2);
                }
            }).start();
            return;
        }
        try {
            runnable = this.f7226i.m65229a(respondToAuthChallengeRequest, this.f7228k, false);
        } catch (Exception e) {
            runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations.ChallengeContinuation.2
                @Override // java.lang.Runnable
                public void run() {
                    ChallengeContinuation.this.f7228k.mo65056a(e);
                }
            };
        }
        runnable.run();
    }

    /* renamed from: a */
    public void m65093a(String str) {
        this.f7222e.setSession(str);
    }
}
