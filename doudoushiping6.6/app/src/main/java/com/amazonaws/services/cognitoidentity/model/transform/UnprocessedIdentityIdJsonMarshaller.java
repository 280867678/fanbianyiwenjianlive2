package com.amazonaws.services.cognitoidentity.model.transform;

import com.amazonaws.services.cognitoidentity.model.UnprocessedIdentityId;
import com.amazonaws.util.json.AwsJsonWriter;

/* loaded from: classes2.dex */
class UnprocessedIdentityIdJsonMarshaller {

    /* renamed from: a */
    private static UnprocessedIdentityIdJsonMarshaller f7839a;

    UnprocessedIdentityIdJsonMarshaller() {
    }

    /* renamed from: a */
    public void m64445a(UnprocessedIdentityId unprocessedIdentityId, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (unprocessedIdentityId.getIdentityId() != null) {
            String identityId = unprocessedIdentityId.getIdentityId();
            awsJsonWriter.mo61786a("IdentityId");
            awsJsonWriter.mo61781b(identityId);
        }
        if (unprocessedIdentityId.getErrorCode() != null) {
            String errorCode = unprocessedIdentityId.getErrorCode();
            awsJsonWriter.mo61786a("ErrorCode");
            awsJsonWriter.mo61781b(errorCode);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static UnprocessedIdentityIdJsonMarshaller m64446a() {
        if (f7839a == null) {
            f7839a = new UnprocessedIdentityIdJsonMarshaller();
        }
        return f7839a;
    }
}
