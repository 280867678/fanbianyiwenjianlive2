package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.LambdaConfigType;
import com.amazonaws.services.cognitoidentityprovider.model.UserPoolDescriptionType;
import com.amazonaws.util.json.AwsJsonWriter;
import java.util.Date;

/* loaded from: classes2.dex */
class UserPoolDescriptionTypeJsonMarshaller {

    /* renamed from: a */
    private static UserPoolDescriptionTypeJsonMarshaller f8111a;

    UserPoolDescriptionTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m63836a(UserPoolDescriptionType userPoolDescriptionType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (userPoolDescriptionType.getId() != null) {
            String id = userPoolDescriptionType.getId();
            awsJsonWriter.mo61786a("Id");
            awsJsonWriter.mo61781b(id);
        }
        if (userPoolDescriptionType.getName() != null) {
            String name = userPoolDescriptionType.getName();
            awsJsonWriter.mo61786a("Name");
            awsJsonWriter.mo61781b(name);
        }
        if (userPoolDescriptionType.getLambdaConfig() != null) {
            LambdaConfigType lambdaConfig = userPoolDescriptionType.getLambdaConfig();
            awsJsonWriter.mo61786a("LambdaConfig");
            LambdaConfigTypeJsonMarshaller.m64042a().m64041a(lambdaConfig, awsJsonWriter);
        }
        if (userPoolDescriptionType.getStatus() != null) {
            String status = userPoolDescriptionType.getStatus();
            awsJsonWriter.mo61786a("Status");
            awsJsonWriter.mo61781b(status);
        }
        if (userPoolDescriptionType.getLastModifiedDate() != null) {
            Date lastModifiedDate = userPoolDescriptionType.getLastModifiedDate();
            awsJsonWriter.mo61786a("LastModifiedDate");
            awsJsonWriter.mo61784a(lastModifiedDate);
        }
        if (userPoolDescriptionType.getCreationDate() != null) {
            Date creationDate = userPoolDescriptionType.getCreationDate();
            awsJsonWriter.mo61786a("CreationDate");
            awsJsonWriter.mo61784a(creationDate);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static UserPoolDescriptionTypeJsonMarshaller m63837a() {
        if (f8111a == null) {
            f8111a = new UserPoolDescriptionTypeJsonMarshaller();
        }
        return f8111a;
    }
}
