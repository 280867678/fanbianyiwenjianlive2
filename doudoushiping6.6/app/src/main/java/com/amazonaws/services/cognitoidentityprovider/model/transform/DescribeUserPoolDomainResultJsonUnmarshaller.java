package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.DescribeUserPoolDomainResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
public class DescribeUserPoolDomainResultJsonUnmarshaller implements Unmarshaller<DescribeUserPoolDomainResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static DescribeUserPoolDomainResultJsonUnmarshaller f7988a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public DescribeUserPoolDomainResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        DescribeUserPoolDomainResult describeUserPoolDomainResult = new DescribeUserPoolDomainResult();
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        a.mo61801c();
        while (a.mo61798f()) {
            if (a.mo61797g().equals("DomainDescription")) {
                describeUserPoolDomainResult.setDomainDescription(DomainDescriptionTypeJsonUnmarshaller.m64109a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return describeUserPoolDomainResult;
    }

    /* renamed from: a */
    public static DescribeUserPoolDomainResultJsonUnmarshaller m64128a() {
        if (f7988a == null) {
            f7988a = new DescribeUserPoolDomainResultJsonUnmarshaller();
        }
        return f7988a;
    }
}
