package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.PasswordPolicyType;
import com.amazonaws.util.json.AwsJsonWriter;

class PasswordPolicyTypeJsonMarshaller {
    private static PasswordPolicyTypeJsonMarshaller instance;

    PasswordPolicyTypeJsonMarshaller() {
    }

    public void marshall(PasswordPolicyType passwordPolicyType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.beginObject();
        if (passwordPolicyType.getMinimumLength() != null) {
            Number minimumLength = passwordPolicyType.getMinimumLength();
            awsJsonWriter.name("MinimumLength");
            awsJsonWriter.value(minimumLength);
        }
        if (passwordPolicyType.getRequireUppercase() != null) {
            Boolean requireUppercase = passwordPolicyType.getRequireUppercase();
            awsJsonWriter.name("RequireUppercase");
            awsJsonWriter.value(requireUppercase.booleanValue());
        }
        if (passwordPolicyType.getRequireLowercase() != null) {
            requireUppercase = passwordPolicyType.getRequireLowercase();
            awsJsonWriter.name("RequireLowercase");
            awsJsonWriter.value(requireUppercase.booleanValue());
        }
        if (passwordPolicyType.getRequireNumbers() != null) {
            requireUppercase = passwordPolicyType.getRequireNumbers();
            awsJsonWriter.name("RequireNumbers");
            awsJsonWriter.value(requireUppercase.booleanValue());
        }
        if (passwordPolicyType.getRequireSymbols() != null) {
            requireUppercase = passwordPolicyType.getRequireSymbols();
            awsJsonWriter.name("RequireSymbols");
            awsJsonWriter.value(requireUppercase.booleanValue());
        }
        if (passwordPolicyType.getTemporaryPasswordValidityDays() != null) {
            passwordPolicyType = passwordPolicyType.getTemporaryPasswordValidityDays();
            awsJsonWriter.name("TemporaryPasswordValidityDays");
            awsJsonWriter.value(passwordPolicyType);
        }
        awsJsonWriter.endObject();
    }

    public static PasswordPolicyTypeJsonMarshaller getInstance() {
        if (instance == null) {
            instance = new PasswordPolicyTypeJsonMarshaller();
        }
        return instance;
    }
}
