package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.SetRiskConfigurationResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
public class SetRiskConfigurationResultJsonUnmarshaller implements Unmarshaller<SetRiskConfigurationResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static SetRiskConfigurationResultJsonUnmarshaller f8070a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public SetRiskConfigurationResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        SetRiskConfigurationResult setRiskConfigurationResult = new SetRiskConfigurationResult();
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        a.mo61801c();
        while (a.mo61798f()) {
            if (a.mo61797g().equals("RiskConfiguration")) {
                setRiskConfigurationResult.setRiskConfiguration(RiskConfigurationTypeJsonUnmarshaller.m63952a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return setRiskConfigurationResult;
    }

    /* renamed from: a */
    public static SetRiskConfigurationResultJsonUnmarshaller m63937a() {
        if (f8070a == null) {
            f8070a = new SetRiskConfigurationResultJsonUnmarshaller();
        }
        return f8070a;
    }
}
