package com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations;

import android.content.Context;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.exceptions.CognitoParameterInvalidException;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.AuthenticationHandler;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.util.CognitoServiceConstants;
import com.amazonaws.services.cognitoidentityprovider.model.RespondToAuthChallengeResult;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class NewPasswordContinuation extends ChallengeContinuation {

    /* renamed from: e */
    private List<String> f7258e;

    /* renamed from: f */
    private Map<String, String> f7259f;

    /* renamed from: g */
    private final AuthenticationHandler f7260g;

    public NewPasswordContinuation(CognitoUser cognitoUser, Context context, String str, String str2, String str3, RespondToAuthChallengeResult respondToAuthChallengeResult, boolean z, AuthenticationHandler authenticationHandler) {
        super(cognitoUser, context, str, str2, str3, respondToAuthChallengeResult, z, authenticationHandler);
        this.f7260g = authenticationHandler;
        m65071c(mo65061c().get(CognitoServiceConstants.f7314G));
        m65070d(mo65061c().get(CognitoServiceConstants.f7316I));
    }

    /* renamed from: f */
    public List<String> m65069f() {
        return this.f7258e;
    }

    /* renamed from: g */
    public Map<String, String> m65068g() {
        return this.f7259f;
    }

    /* renamed from: b */
    public void m65072b(String str, String str2) {
        m65092a("userAttributes." + str, str2);
    }

    /* renamed from: b */
    public void m65073b(String str) {
        if (str != null) {
            m65092a("NEW_PASSWORD", str);
        }
    }

    @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations.ChallengeContinuation, com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations.CognitoIdentityProviderContinuation
    /* renamed from: b */
    public void mo65062b() {
        List<String> list = this.f7258e;
        if (list != null && list.size() > 1) {
            for (String str : this.f7258e) {
                if (!this.f7220c.containsKey("userAttributes." + str)) {
                    throw new CognitoParameterInvalidException(String.format("Missing required attribute: %s", str));
                }
            }
        }
        if (!this.f7220c.containsKey("NEW_PASSWORD") || this.f7220c.get("NEW_PASSWORD") == null) {
            throw new CognitoParameterInvalidException("New password was not set");
        }
        super.mo65062b();
    }

    /* renamed from: c */
    private void m65071c(String str) {
        this.f7259f = new HashMap();
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    this.f7259f.put(next, jSONObject.getString(next));
                }
            } catch (Exception e) {
                this.f7260g.mo65056a(e);
            }
        }
    }

    /* renamed from: d */
    private void m65070d(String str) {
        this.f7258e = new ArrayList();
        if (str != null) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                for (int i = 0; i < jSONArray.length(); i++) {
                    this.f7258e.add(jSONArray.getString(i).split("userAttributes.", 2)[1]);
                }
            } catch (Exception e) {
                this.f7260g.mo65056a(e);
            }
        }
    }
}
