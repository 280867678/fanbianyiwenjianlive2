package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.UICustomizationType;
import com.amazonaws.util.json.AwsJsonWriter;
import java.util.Date;

/* loaded from: classes2.dex */
class UICustomizationTypeJsonMarshaller {

    /* renamed from: a */
    private static UICustomizationTypeJsonMarshaller f8089a;

    UICustomizationTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m63890a(UICustomizationType uICustomizationType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (uICustomizationType.getUserPoolId() != null) {
            String userPoolId = uICustomizationType.getUserPoolId();
            awsJsonWriter.mo61786a("UserPoolId");
            awsJsonWriter.mo61781b(userPoolId);
        }
        if (uICustomizationType.getClientId() != null) {
            String clientId = uICustomizationType.getClientId();
            awsJsonWriter.mo61786a("ClientId");
            awsJsonWriter.mo61781b(clientId);
        }
        if (uICustomizationType.getImageUrl() != null) {
            String imageUrl = uICustomizationType.getImageUrl();
            awsJsonWriter.mo61786a("ImageUrl");
            awsJsonWriter.mo61781b(imageUrl);
        }
        if (uICustomizationType.getCSS() != null) {
            String css = uICustomizationType.getCSS();
            awsJsonWriter.mo61786a("CSS");
            awsJsonWriter.mo61781b(css);
        }
        if (uICustomizationType.getCSSVersion() != null) {
            String cSSVersion = uICustomizationType.getCSSVersion();
            awsJsonWriter.mo61786a("CSSVersion");
            awsJsonWriter.mo61781b(cSSVersion);
        }
        if (uICustomizationType.getLastModifiedDate() != null) {
            Date lastModifiedDate = uICustomizationType.getLastModifiedDate();
            awsJsonWriter.mo61786a("LastModifiedDate");
            awsJsonWriter.mo61784a(lastModifiedDate);
        }
        if (uICustomizationType.getCreationDate() != null) {
            Date creationDate = uICustomizationType.getCreationDate();
            awsJsonWriter.mo61786a("CreationDate");
            awsJsonWriter.mo61784a(creationDate);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static UICustomizationTypeJsonMarshaller m63891a() {
        if (f8089a == null) {
            f8089a = new UICustomizationTypeJsonMarshaller();
        }
        return f8089a;
    }
}
