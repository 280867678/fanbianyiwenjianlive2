package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.LambdaConfigType;
import com.amazonaws.util.json.AwsJsonWriter;

/* loaded from: classes2.dex */
class LambdaConfigTypeJsonMarshaller {

    /* renamed from: a */
    private static LambdaConfigTypeJsonMarshaller f8024a;

    LambdaConfigTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m64041a(LambdaConfigType lambdaConfigType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (lambdaConfigType.getPreSignUp() != null) {
            String preSignUp = lambdaConfigType.getPreSignUp();
            awsJsonWriter.mo61786a("PreSignUp");
            awsJsonWriter.mo61781b(preSignUp);
        }
        if (lambdaConfigType.getCustomMessage() != null) {
            String customMessage = lambdaConfigType.getCustomMessage();
            awsJsonWriter.mo61786a("CustomMessage");
            awsJsonWriter.mo61781b(customMessage);
        }
        if (lambdaConfigType.getPostConfirmation() != null) {
            String postConfirmation = lambdaConfigType.getPostConfirmation();
            awsJsonWriter.mo61786a("PostConfirmation");
            awsJsonWriter.mo61781b(postConfirmation);
        }
        if (lambdaConfigType.getPreAuthentication() != null) {
            String preAuthentication = lambdaConfigType.getPreAuthentication();
            awsJsonWriter.mo61786a("PreAuthentication");
            awsJsonWriter.mo61781b(preAuthentication);
        }
        if (lambdaConfigType.getPostAuthentication() != null) {
            String postAuthentication = lambdaConfigType.getPostAuthentication();
            awsJsonWriter.mo61786a("PostAuthentication");
            awsJsonWriter.mo61781b(postAuthentication);
        }
        if (lambdaConfigType.getDefineAuthChallenge() != null) {
            String defineAuthChallenge = lambdaConfigType.getDefineAuthChallenge();
            awsJsonWriter.mo61786a("DefineAuthChallenge");
            awsJsonWriter.mo61781b(defineAuthChallenge);
        }
        if (lambdaConfigType.getCreateAuthChallenge() != null) {
            String createAuthChallenge = lambdaConfigType.getCreateAuthChallenge();
            awsJsonWriter.mo61786a("CreateAuthChallenge");
            awsJsonWriter.mo61781b(createAuthChallenge);
        }
        if (lambdaConfigType.getVerifyAuthChallengeResponse() != null) {
            String verifyAuthChallengeResponse = lambdaConfigType.getVerifyAuthChallengeResponse();
            awsJsonWriter.mo61786a("VerifyAuthChallengeResponse");
            awsJsonWriter.mo61781b(verifyAuthChallengeResponse);
        }
        if (lambdaConfigType.getPreTokenGeneration() != null) {
            String preTokenGeneration = lambdaConfigType.getPreTokenGeneration();
            awsJsonWriter.mo61786a("PreTokenGeneration");
            awsJsonWriter.mo61781b(preTokenGeneration);
        }
        if (lambdaConfigType.getUserMigration() != null) {
            String userMigration = lambdaConfigType.getUserMigration();
            awsJsonWriter.mo61786a("UserMigration");
            awsJsonWriter.mo61781b(userMigration);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static LambdaConfigTypeJsonMarshaller m64042a() {
        if (f8024a == null) {
            f8024a = new LambdaConfigTypeJsonMarshaller();
        }
        return f8024a;
    }
}
