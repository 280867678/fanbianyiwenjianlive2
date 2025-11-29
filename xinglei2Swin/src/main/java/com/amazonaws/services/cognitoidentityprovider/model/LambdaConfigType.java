package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;

public class LambdaConfigType implements Serializable {
    private String createAuthChallenge;
    private String customMessage;
    private String defineAuthChallenge;
    private String postAuthentication;
    private String postConfirmation;
    private String preAuthentication;
    private String preSignUp;
    private String preTokenGeneration;
    private String userMigration;
    private String verifyAuthChallengeResponse;

    public String getPreSignUp() {
        return this.preSignUp;
    }

    public void setPreSignUp(String str) {
        this.preSignUp = str;
    }

    public LambdaConfigType withPreSignUp(String str) {
        this.preSignUp = str;
        return this;
    }

    public String getCustomMessage() {
        return this.customMessage;
    }

    public void setCustomMessage(String str) {
        this.customMessage = str;
    }

    public LambdaConfigType withCustomMessage(String str) {
        this.customMessage = str;
        return this;
    }

    public String getPostConfirmation() {
        return this.postConfirmation;
    }

    public void setPostConfirmation(String str) {
        this.postConfirmation = str;
    }

    public LambdaConfigType withPostConfirmation(String str) {
        this.postConfirmation = str;
        return this;
    }

    public String getPreAuthentication() {
        return this.preAuthentication;
    }

    public void setPreAuthentication(String str) {
        this.preAuthentication = str;
    }

    public LambdaConfigType withPreAuthentication(String str) {
        this.preAuthentication = str;
        return this;
    }

    public String getPostAuthentication() {
        return this.postAuthentication;
    }

    public void setPostAuthentication(String str) {
        this.postAuthentication = str;
    }

    public LambdaConfigType withPostAuthentication(String str) {
        this.postAuthentication = str;
        return this;
    }

    public String getDefineAuthChallenge() {
        return this.defineAuthChallenge;
    }

    public void setDefineAuthChallenge(String str) {
        this.defineAuthChallenge = str;
    }

    public LambdaConfigType withDefineAuthChallenge(String str) {
        this.defineAuthChallenge = str;
        return this;
    }

    public String getCreateAuthChallenge() {
        return this.createAuthChallenge;
    }

    public void setCreateAuthChallenge(String str) {
        this.createAuthChallenge = str;
    }

    public LambdaConfigType withCreateAuthChallenge(String str) {
        this.createAuthChallenge = str;
        return this;
    }

    public String getVerifyAuthChallengeResponse() {
        return this.verifyAuthChallengeResponse;
    }

    public void setVerifyAuthChallengeResponse(String str) {
        this.verifyAuthChallengeResponse = str;
    }

    public LambdaConfigType withVerifyAuthChallengeResponse(String str) {
        this.verifyAuthChallengeResponse = str;
        return this;
    }

    public String getPreTokenGeneration() {
        return this.preTokenGeneration;
    }

    public void setPreTokenGeneration(String str) {
        this.preTokenGeneration = str;
    }

    public LambdaConfigType withPreTokenGeneration(String str) {
        this.preTokenGeneration = str;
        return this;
    }

    public String getUserMigration() {
        return this.userMigration;
    }

    public void setUserMigration(String str) {
        this.userMigration = str;
    }

    public LambdaConfigType withUserMigration(String str) {
        this.userMigration = str;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        String str = ",";
        if (getPreSignUp() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("PreSignUp: ");
            stringBuilder2.append(getPreSignUp());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getCustomMessage() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("CustomMessage: ");
            stringBuilder2.append(getCustomMessage());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getPostConfirmation() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("PostConfirmation: ");
            stringBuilder2.append(getPostConfirmation());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getPreAuthentication() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("PreAuthentication: ");
            stringBuilder2.append(getPreAuthentication());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getPostAuthentication() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("PostAuthentication: ");
            stringBuilder2.append(getPostAuthentication());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getDefineAuthChallenge() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("DefineAuthChallenge: ");
            stringBuilder2.append(getDefineAuthChallenge());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getCreateAuthChallenge() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("CreateAuthChallenge: ");
            stringBuilder2.append(getCreateAuthChallenge());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getVerifyAuthChallengeResponse() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("VerifyAuthChallengeResponse: ");
            stringBuilder2.append(getVerifyAuthChallengeResponse());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getPreTokenGeneration() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("PreTokenGeneration: ");
            stringBuilder2.append(getPreTokenGeneration());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getUserMigration() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("UserMigration: ");
            stringBuilder2.append(getUserMigration());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        int i;
        int i2 = 0;
        int hashCode = ((((((((((((((getPreSignUp() == null ? 0 : getPreSignUp().hashCode()) + 31) * 31) + (getCustomMessage() == null ? 0 : getCustomMessage().hashCode())) * 31) + (getPostConfirmation() == null ? 0 : getPostConfirmation().hashCode())) * 31) + (getPreAuthentication() == null ? 0 : getPreAuthentication().hashCode())) * 31) + (getPostAuthentication() == null ? 0 : getPostAuthentication().hashCode())) * 31) + (getDefineAuthChallenge() == null ? 0 : getDefineAuthChallenge().hashCode())) * 31) + (getCreateAuthChallenge() == null ? 0 : getCreateAuthChallenge().hashCode())) * 31;
        if (getVerifyAuthChallengeResponse() == null) {
            i = 0;
        } else {
            i = getVerifyAuthChallengeResponse().hashCode();
        }
        hashCode = (((hashCode + i) * 31) + (getPreTokenGeneration() == null ? 0 : getPreTokenGeneration().hashCode())) * 31;
        if (getUserMigration() != null) {
            i2 = getUserMigration().hashCode();
        }
        return hashCode + i2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof LambdaConfigType)) {
            return false;
        }
        LambdaConfigType lambdaConfigType = (LambdaConfigType) obj;
        if (((lambdaConfigType.getPreSignUp() == null ? 1 : 0) ^ (getPreSignUp() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (lambdaConfigType.getPreSignUp() != null && !lambdaConfigType.getPreSignUp().equals(getPreSignUp())) {
            return false;
        }
        if (((lambdaConfigType.getCustomMessage() == null ? 1 : 0) ^ (getCustomMessage() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (lambdaConfigType.getCustomMessage() != null && !lambdaConfigType.getCustomMessage().equals(getCustomMessage())) {
            return false;
        }
        if (((lambdaConfigType.getPostConfirmation() == null ? 1 : 0) ^ (getPostConfirmation() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (lambdaConfigType.getPostConfirmation() != null && !lambdaConfigType.getPostConfirmation().equals(getPostConfirmation())) {
            return false;
        }
        if (((lambdaConfigType.getPreAuthentication() == null ? 1 : 0) ^ (getPreAuthentication() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (lambdaConfigType.getPreAuthentication() != null && !lambdaConfigType.getPreAuthentication().equals(getPreAuthentication())) {
            return false;
        }
        if (((lambdaConfigType.getPostAuthentication() == null ? 1 : 0) ^ (getPostAuthentication() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (lambdaConfigType.getPostAuthentication() != null && !lambdaConfigType.getPostAuthentication().equals(getPostAuthentication())) {
            return false;
        }
        if (((lambdaConfigType.getDefineAuthChallenge() == null ? 1 : 0) ^ (getDefineAuthChallenge() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (lambdaConfigType.getDefineAuthChallenge() != null && !lambdaConfigType.getDefineAuthChallenge().equals(getDefineAuthChallenge())) {
            return false;
        }
        if (((lambdaConfigType.getCreateAuthChallenge() == null ? 1 : 0) ^ (getCreateAuthChallenge() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (lambdaConfigType.getCreateAuthChallenge() != null && !lambdaConfigType.getCreateAuthChallenge().equals(getCreateAuthChallenge())) {
            return false;
        }
        if (((lambdaConfigType.getVerifyAuthChallengeResponse() == null ? 1 : 0) ^ (getVerifyAuthChallengeResponse() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (lambdaConfigType.getVerifyAuthChallengeResponse() != null && !lambdaConfigType.getVerifyAuthChallengeResponse().equals(getVerifyAuthChallengeResponse())) {
            return false;
        }
        if (((lambdaConfigType.getPreTokenGeneration() == null ? 1 : 0) ^ (getPreTokenGeneration() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (lambdaConfigType.getPreTokenGeneration() != null && !lambdaConfigType.getPreTokenGeneration().equals(getPreTokenGeneration())) {
            return false;
        }
        if (((lambdaConfigType.getUserMigration() == null ? 1 : 0) ^ (getUserMigration() == null ? 1 : 0)) != 0) {
            return false;
        }
        return lambdaConfigType.getUserMigration() == null || lambdaConfigType.getUserMigration().equals(getUserMigration()) != null;
    }
}
