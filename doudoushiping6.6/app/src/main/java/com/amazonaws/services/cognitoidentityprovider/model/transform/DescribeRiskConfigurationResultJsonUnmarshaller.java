package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.DescribeRiskConfigurationResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
public class DescribeRiskConfigurationResultJsonUnmarshaller implements Unmarshaller<DescribeRiskConfigurationResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static DescribeRiskConfigurationResultJsonUnmarshaller f7985a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public DescribeRiskConfigurationResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        DescribeRiskConfigurationResult describeRiskConfigurationResult = new DescribeRiskConfigurationResult();
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        a.mo61801c();
        while (a.mo61798f()) {
            if (a.mo61797g().equals("RiskConfiguration")) {
                describeRiskConfigurationResult.setRiskConfiguration(RiskConfigurationTypeJsonUnmarshaller.m63952a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return describeRiskConfigurationResult;
    }

    /* renamed from: a */
    public static DescribeRiskConfigurationResultJsonUnmarshaller m64137a() {
        if (f7985a == null) {
            f7985a = new DescribeRiskConfigurationResultJsonUnmarshaller();
        }
        return f7985a;
    }
}
