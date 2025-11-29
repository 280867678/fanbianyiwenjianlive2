package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.UpdateUserPoolDomainResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
public class UpdateUserPoolDomainResultJsonUnmarshaller implements Unmarshaller<UpdateUserPoolDomainResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static UpdateUserPoolDomainResultJsonUnmarshaller f8099a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public UpdateUserPoolDomainResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        UpdateUserPoolDomainResult updateUserPoolDomainResult = new UpdateUserPoolDomainResult();
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        a.mo61801c();
        while (a.mo61798f()) {
            if (a.mo61797g().equals("CloudFrontDomain")) {
                updateUserPoolDomainResult.setCloudFrontDomain(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.m62058a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return updateUserPoolDomainResult;
    }

    /* renamed from: a */
    public static UpdateUserPoolDomainResultJsonUnmarshaller m63862a() {
        if (f8099a == null) {
            f8099a = new UpdateUserPoolDomainResultJsonUnmarshaller();
        }
        return f8099a;
    }
}
