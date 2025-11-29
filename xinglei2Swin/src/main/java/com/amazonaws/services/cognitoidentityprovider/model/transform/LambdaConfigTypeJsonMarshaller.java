package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.LambdaConfigType;
import com.amazonaws.util.json.AwsJsonWriter;

class LambdaConfigTypeJsonMarshaller {
    private static LambdaConfigTypeJsonMarshaller instance;

    LambdaConfigTypeJsonMarshaller() {
    }

    public void marshall(LambdaConfigType lambdaConfigType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.beginObject();
        if (lambdaConfigType.getPreSignUp() != null) {
            String preSignUp = lambdaConfigType.getPreSignUp();
            awsJsonWriter.name("PreSignUp");
            awsJsonWriter.value(preSignUp);
        }
        if (lambdaConfigType.getCustomMessage() != null) {
            preSignUp = lambdaConfigType.getCustomMessage();
            awsJsonWriter.name("CustomMessage");
            awsJsonWriter.value(preSignUp);
        }
        if (lambdaConfigType.getPostConfirmation() != null) {
            preSignUp = lambdaConfigType.getPostConfirmation();
            awsJsonWriter.name("PostConfirmation");
            awsJsonWriter.value(preSignUp);
        }
        if (lambdaConfigType.getPreAuthentication() != null) {
            preSignUp = lambdaConfigType.getPreAuthentication();
            awsJsonWriter.name("PreAuthentication");
            awsJsonWriter.value(preSignUp);
        }
        if (lambdaConfigType.getPostAuthentication() != null) {
            preSignUp = lambdaConfigType.getPostAuthentication();
            awsJsonWriter.name("PostAuthentication");
            awsJsonWriter.value(preSignUp);
        }
        if (lambdaConfigType.getDefineAuthChallenge() != null) {
            preSignUp = lambdaConfigType.getDefineAuthChallenge();
            awsJsonWriter.name("DefineAuthChallenge");
            awsJsonWriter.value(preSignUp);
        }
        if (lambdaConfigType.getCreateAuthChallenge() != null) {
            preSignUp = lambdaConfigType.getCreateAuthChallenge();
            awsJsonWriter.name("CreateAuthChallenge");
            awsJsonWriter.value(preSignUp);
        }
        if (lambdaConfigType.getVerifyAuthChallengeResponse() != null) {
            preSignUp = lambdaConfigType.getVerifyAuthChallengeResponse();
            awsJsonWriter.name("VerifyAuthChallengeResponse");
            awsJsonWriter.value(preSignUp);
        }
        if (lambdaConfigType.getPreTokenGeneration() != null) {
            preSignUp = lambdaConfigType.getPreTokenGeneration();
            awsJsonWriter.name("PreTokenGeneration");
            awsJsonWriter.value(preSignUp);
        }
        if (lambdaConfigType.getUserMigration() != null) {
            lambdaConfigType = lambdaConfigType.getUserMigration();
            awsJsonWriter.name("UserMigration");
            awsJsonWriter.value(lambdaConfigType);
        }
        awsJsonWriter.endObject();
    }

    public static LambdaConfigTypeJsonMarshaller getInstance() {
        if (instance == null) {
            instance = new LambdaConfigTypeJsonMarshaller();
        }
        return instance;
    }
}
