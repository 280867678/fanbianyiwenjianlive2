package com.amazonaws.services.kms.model.transform;

import com.amazonaws.services.kms.model.DescribeKeyResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
public class DescribeKeyResultJsonUnmarshaller implements Unmarshaller<DescribeKeyResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static DescribeKeyResultJsonUnmarshaller f8171a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public DescribeKeyResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        DescribeKeyResult describeKeyResult = new DescribeKeyResult();
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        a.mo61801c();
        while (a.mo61798f()) {
            if (a.mo61797g().equals("KeyMetadata")) {
                describeKeyResult.setKeyMetadata(KeyMetadataJsonUnmarshaller.m63657a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return describeKeyResult;
    }

    /* renamed from: a */
    public static DescribeKeyResultJsonUnmarshaller m63713a() {
        if (f8171a == null) {
            f8171a = new DescribeKeyResultJsonUnmarshaller();
        }
        return f8171a;
    }
}
