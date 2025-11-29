package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.PasswordPolicyType;
import com.amazonaws.util.json.AwsJsonWriter;

/* loaded from: classes2.dex */
class PasswordPolicyTypeJsonMarshaller {

    /* renamed from: a */
    private static PasswordPolicyTypeJsonMarshaller f8048a;

    PasswordPolicyTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m63983a(PasswordPolicyType passwordPolicyType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (passwordPolicyType.getMinimumLength() != null) {
            Integer minimumLength = passwordPolicyType.getMinimumLength();
            awsJsonWriter.mo61786a("MinimumLength");
            awsJsonWriter.mo61787a(minimumLength);
        }
        if (passwordPolicyType.getRequireUppercase() != null) {
            Boolean requireUppercase = passwordPolicyType.getRequireUppercase();
            awsJsonWriter.mo61786a("RequireUppercase");
            awsJsonWriter.mo61783a(requireUppercase.booleanValue());
        }
        if (passwordPolicyType.getRequireLowercase() != null) {
            Boolean requireLowercase = passwordPolicyType.getRequireLowercase();
            awsJsonWriter.mo61786a("RequireLowercase");
            awsJsonWriter.mo61783a(requireLowercase.booleanValue());
        }
        if (passwordPolicyType.getRequireNumbers() != null) {
            Boolean requireNumbers = passwordPolicyType.getRequireNumbers();
            awsJsonWriter.mo61786a("RequireNumbers");
            awsJsonWriter.mo61783a(requireNumbers.booleanValue());
        }
        if (passwordPolicyType.getRequireSymbols() != null) {
            Boolean requireSymbols = passwordPolicyType.getRequireSymbols();
            awsJsonWriter.mo61786a("RequireSymbols");
            awsJsonWriter.mo61783a(requireSymbols.booleanValue());
        }
        if (passwordPolicyType.getTemporaryPasswordValidityDays() != null) {
            Integer temporaryPasswordValidityDays = passwordPolicyType.getTemporaryPasswordValidityDays();
            awsJsonWriter.mo61786a("TemporaryPasswordValidityDays");
            awsJsonWriter.mo61787a(temporaryPasswordValidityDays);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static PasswordPolicyTypeJsonMarshaller m63984a() {
        if (f8048a == null) {
            f8048a = new PasswordPolicyTypeJsonMarshaller();
        }
        return f8048a;
    }
}
