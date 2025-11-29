package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.DescribeUserPoolResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
public class DescribeUserPoolResultJsonUnmarshaller implements Unmarshaller<DescribeUserPoolResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static DescribeUserPoolResultJsonUnmarshaller f7989a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public DescribeUserPoolResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        DescribeUserPoolResult describeUserPoolResult = new DescribeUserPoolResult();
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        a.mo61801c();
        while (a.mo61798f()) {
            if (a.mo61797g().equals("UserPool")) {
                describeUserPoolResult.setUserPool(UserPoolTypeJsonUnmarshaller.m63827a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return describeUserPoolResult;
    }

    /* renamed from: a */
    public static DescribeUserPoolResultJsonUnmarshaller m64125a() {
        if (f7989a == null) {
            f7989a = new DescribeUserPoolResultJsonUnmarshaller();
        }
        return f7989a;
    }
}
