package com.amazonaws.services.cognitoidentity.model.transform;

import com.amazonaws.services.cognitoidentity.model.IdentityDescription;
import com.amazonaws.util.json.AwsJsonWriter;
import java.util.Date;
import java.util.List;

/* loaded from: classes2.dex */
class IdentityDescriptionJsonMarshaller {

    /* renamed from: a */
    private static IdentityDescriptionJsonMarshaller f7823a;

    IdentityDescriptionJsonMarshaller() {
    }

    /* renamed from: a */
    public void m64486a(IdentityDescription identityDescription, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (identityDescription.getIdentityId() != null) {
            String identityId = identityDescription.getIdentityId();
            awsJsonWriter.mo61786a("IdentityId");
            awsJsonWriter.mo61781b(identityId);
        }
        if (identityDescription.getLogins() != null) {
            List<String> logins = identityDescription.getLogins();
            awsJsonWriter.mo61786a("Logins");
            awsJsonWriter.mo61790a();
            for (String str : logins) {
                if (str != null) {
                    awsJsonWriter.mo61781b(str);
                }
            }
            awsJsonWriter.mo61782b();
        }
        if (identityDescription.getCreationDate() != null) {
            Date creationDate = identityDescription.getCreationDate();
            awsJsonWriter.mo61786a("CreationDate");
            awsJsonWriter.mo61784a(creationDate);
        }
        if (identityDescription.getLastModifiedDate() != null) {
            Date lastModifiedDate = identityDescription.getLastModifiedDate();
            awsJsonWriter.mo61786a("LastModifiedDate");
            awsJsonWriter.mo61784a(lastModifiedDate);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static IdentityDescriptionJsonMarshaller m64487a() {
        if (f7823a == null) {
            f7823a = new IdentityDescriptionJsonMarshaller();
        }
        return f7823a;
    }
}
