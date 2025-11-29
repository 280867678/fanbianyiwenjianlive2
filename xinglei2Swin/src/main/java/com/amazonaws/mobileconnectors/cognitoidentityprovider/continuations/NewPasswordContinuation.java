package com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations;

import android.content.Context;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.exceptions.CognitoParameterInvalidException;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.AuthenticationHandler;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.util.CognitoServiceConstants;
import com.amazonaws.services.cognitoidentityprovider.model.RespondToAuthChallengeResult;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

public class NewPasswordContinuation extends ChallengeContinuation {
    private final AuthenticationHandler callback;
    private Map<String, String> currentUserAttributes;
    private List<String> requiredAttributes;

    public NewPasswordContinuation(CognitoUser cognitoUser, Context context, String str, String str2, String str3, RespondToAuthChallengeResult respondToAuthChallengeResult, boolean z, AuthenticationHandler authenticationHandler) {
        super(cognitoUser, context, str, str2, str3, respondToAuthChallengeResult, z, authenticationHandler);
        this.callback = authenticationHandler;
        parseUserAttributes((String) getParameters().get(CognitoServiceConstants.CHLG_PARAM_USER_ATTRIBUTE));
        parseRequiredAttributes((String) getParameters().get(CognitoServiceConstants.CHLG_PARAM_REQUIRED_ATTRIBUTE));
    }

    public List<String> getRequiredAttributes() {
        return this.requiredAttributes;
    }

    public Map<String, String> getCurrentUserAttributes() {
        return this.currentUserAttributes;
    }

    public void setUserAttribute(String str, String str2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("userAttributes.");
        stringBuilder.append(str);
        setChallengeResponse(stringBuilder.toString(), str2);
    }

    public void setPassword(String str) {
        if (str != null) {
            setChallengeResponse("NEW_PASSWORD", str);
        }
    }

    public void continueTask() {
        List list = this.requiredAttributes;
        if (list != null && list.size() > 1) {
            for (String str : this.requiredAttributes) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("userAttributes.");
                stringBuilder.append(str);
                if (!this.challengeResponses.containsKey(stringBuilder.toString())) {
                    throw new CognitoParameterInvalidException(String.format("Missing required attribute: %s", new Object[]{str}));
                }
            }
        }
        String str2 = "NEW_PASSWORD";
        if (!this.challengeResponses.containsKey(str2) || this.challengeResponses.get(str2) == null) {
            throw new CognitoParameterInvalidException("New password was not set");
        }
        super.continueTask();
    }

    private void parseUserAttributes(String str) {
        this.currentUserAttributes = new HashMap();
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                str = jSONObject.keys();
                while (str.hasNext()) {
                    String str2 = (String) str.next();
                    this.currentUserAttributes.put(str2, jSONObject.getString(str2));
                }
            } catch (String str3) {
                this.callback.onFailure(str3);
            }
        }
    }

    private void parseRequiredAttributes(String str) {
        this.requiredAttributes = new ArrayList();
        if (str != null) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                for (str = null; str < jSONArray.length(); str++) {
                    this.requiredAttributes.add(jSONArray.getString(str).split("userAttributes.", 2)[1]);
                }
            } catch (String str2) {
                this.callback.onFailure(str2);
            }
        }
    }
}
