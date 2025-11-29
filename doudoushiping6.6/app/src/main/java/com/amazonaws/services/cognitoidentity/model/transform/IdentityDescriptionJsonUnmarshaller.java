package com.amazonaws.services.cognitoidentity.model.transform;

import com.amazonaws.services.cognitoidentity.model.IdentityDescription;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.ListUnmarshaller;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
class IdentityDescriptionJsonUnmarshaller implements Unmarshaller<IdentityDescription, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static IdentityDescriptionJsonUnmarshaller f7824a;

    IdentityDescriptionJsonUnmarshaller() {
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public IdentityDescription mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        if (!a.mo61799e()) {
            a.mo61794j();
            return null;
        }
        IdentityDescription identityDescription = new IdentityDescription();
        a.mo61801c();
        while (a.mo61798f()) {
            String g = a.mo61797g();
            if (g.equals("IdentityId")) {
                identityDescription.setIdentityId(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.m62058a().mo62018a(jsonUnmarshallerContext));
            } else if (g.equals("Logins")) {
                identityDescription.setLogins(new ListUnmarshaller(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.m62058a()).mo62018a(jsonUnmarshallerContext));
            } else if (g.equals("CreationDate")) {
                identityDescription.setCreationDate(SimpleTypeJsonUnmarshallers.DateJsonUnmarshaller.m62068a().mo62018a(jsonUnmarshallerContext));
            } else if (g.equals("LastModifiedDate")) {
                identityDescription.setLastModifiedDate(SimpleTypeJsonUnmarshallers.DateJsonUnmarshaller.m62068a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return identityDescription;
    }

    /* renamed from: a */
    public static IdentityDescriptionJsonUnmarshaller m64485a() {
        if (f7824a == null) {
            f7824a = new IdentityDescriptionJsonUnmarshaller();
        }
        return f7824a;
    }
}
