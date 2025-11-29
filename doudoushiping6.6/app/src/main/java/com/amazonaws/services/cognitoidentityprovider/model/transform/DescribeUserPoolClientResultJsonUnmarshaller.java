package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.DescribeUserPoolClientResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
public class DescribeUserPoolClientResultJsonUnmarshaller implements Unmarshaller<DescribeUserPoolClientResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static DescribeUserPoolClientResultJsonUnmarshaller f7987a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public DescribeUserPoolClientResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        DescribeUserPoolClientResult describeUserPoolClientResult = new DescribeUserPoolClientResult();
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        a.mo61801c();
        while (a.mo61798f()) {
            if (a.mo61797g().equals("UserPoolClient")) {
                describeUserPoolClientResult.setUserPoolClient(UserPoolClientTypeJsonUnmarshaller.m63839a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return describeUserPoolClientResult;
    }

    /* renamed from: a */
    public static DescribeUserPoolClientResultJsonUnmarshaller m64131a() {
        if (f7987a == null) {
            f7987a = new DescribeUserPoolClientResultJsonUnmarshaller();
        }
        return f7987a;
    }
}
