package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.RiskExceptionConfigurationType;
import com.amazonaws.util.json.AwsJsonWriter;
import java.util.List;

/* loaded from: classes2.dex */
class RiskExceptionConfigurationTypeJsonMarshaller {

    /* renamed from: a */
    private static RiskExceptionConfigurationTypeJsonMarshaller f8064a;

    RiskExceptionConfigurationTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m63949a(RiskExceptionConfigurationType riskExceptionConfigurationType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (riskExceptionConfigurationType.getBlockedIPRangeList() != null) {
            List<String> blockedIPRangeList = riskExceptionConfigurationType.getBlockedIPRangeList();
            awsJsonWriter.mo61786a("BlockedIPRangeList");
            awsJsonWriter.mo61790a();
            for (String str : blockedIPRangeList) {
                if (str != null) {
                    awsJsonWriter.mo61781b(str);
                }
            }
            awsJsonWriter.mo61782b();
        }
        if (riskExceptionConfigurationType.getSkippedIPRangeList() != null) {
            List<String> skippedIPRangeList = riskExceptionConfigurationType.getSkippedIPRangeList();
            awsJsonWriter.mo61786a("SkippedIPRangeList");
            awsJsonWriter.mo61790a();
            for (String str2 : skippedIPRangeList) {
                if (str2 != null) {
                    awsJsonWriter.mo61781b(str2);
                }
            }
            awsJsonWriter.mo61782b();
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static RiskExceptionConfigurationTypeJsonMarshaller m63950a() {
        if (f8064a == null) {
            f8064a = new RiskExceptionConfigurationTypeJsonMarshaller();
        }
        return f8064a;
    }
}
