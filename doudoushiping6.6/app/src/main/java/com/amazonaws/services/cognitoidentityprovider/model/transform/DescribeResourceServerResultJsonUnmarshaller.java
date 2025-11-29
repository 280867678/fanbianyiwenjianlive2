package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.DescribeResourceServerResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
public class DescribeResourceServerResultJsonUnmarshaller implements Unmarshaller<DescribeResourceServerResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static DescribeResourceServerResultJsonUnmarshaller f7984a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public DescribeResourceServerResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        DescribeResourceServerResult describeResourceServerResult = new DescribeResourceServerResult();
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        a.mo61801c();
        while (a.mo61798f()) {
            if (a.mo61797g().equals("ResourceServer")) {
                describeResourceServerResult.setResourceServer(ResourceServerTypeJsonUnmarshaller.m63959a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return describeResourceServerResult;
    }

    /* renamed from: a */
    public static DescribeResourceServerResultJsonUnmarshaller m64140a() {
        if (f7984a == null) {
            f7984a = new DescribeResourceServerResultJsonUnmarshaller();
        }
        return f7984a;
    }
}
