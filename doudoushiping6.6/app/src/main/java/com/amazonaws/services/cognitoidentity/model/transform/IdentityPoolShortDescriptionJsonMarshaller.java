package com.amazonaws.services.cognitoidentity.model.transform;

import com.amazonaws.services.cognitoidentity.model.IdentityPoolShortDescription;
import com.amazonaws.util.json.AwsJsonWriter;

/* loaded from: classes2.dex */
class IdentityPoolShortDescriptionJsonMarshaller {

    /* renamed from: a */
    private static IdentityPoolShortDescriptionJsonMarshaller f7825a;

    IdentityPoolShortDescriptionJsonMarshaller() {
    }

    /* renamed from: a */
    public void m64482a(IdentityPoolShortDescription identityPoolShortDescription, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (identityPoolShortDescription.getIdentityPoolId() != null) {
            String identityPoolId = identityPoolShortDescription.getIdentityPoolId();
            awsJsonWriter.mo61786a("IdentityPoolId");
            awsJsonWriter.mo61781b(identityPoolId);
        }
        if (identityPoolShortDescription.getIdentityPoolName() != null) {
            String identityPoolName = identityPoolShortDescription.getIdentityPoolName();
            awsJsonWriter.mo61786a("IdentityPoolName");
            awsJsonWriter.mo61781b(identityPoolName);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static IdentityPoolShortDescriptionJsonMarshaller m64483a() {
        if (f7825a == null) {
            f7825a = new IdentityPoolShortDescriptionJsonMarshaller();
        }
        return f7825a;
    }
}
