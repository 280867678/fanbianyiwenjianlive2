package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.DeleteUserPoolDomainResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

/* loaded from: classes2.dex */
public class DeleteUserPoolDomainResultJsonUnmarshaller implements Unmarshaller<DeleteUserPoolDomainResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static DeleteUserPoolDomainResultJsonUnmarshaller f7982a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public DeleteUserPoolDomainResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        return new DeleteUserPoolDomainResult();
    }

    /* renamed from: a */
    public static DeleteUserPoolDomainResultJsonUnmarshaller m64148a() {
        if (f7982a == null) {
            f7982a = new DeleteUserPoolDomainResultJsonUnmarshaller();
        }
        return f7982a;
    }
}
