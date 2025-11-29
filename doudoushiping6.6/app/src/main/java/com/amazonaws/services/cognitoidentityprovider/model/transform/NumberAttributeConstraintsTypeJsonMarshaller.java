package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.NumberAttributeConstraintsType;
import com.amazonaws.util.json.AwsJsonWriter;

/* loaded from: classes2.dex */
class NumberAttributeConstraintsTypeJsonMarshaller {

    /* renamed from: a */
    private static NumberAttributeConstraintsTypeJsonMarshaller f8046a;

    NumberAttributeConstraintsTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m63987a(NumberAttributeConstraintsType numberAttributeConstraintsType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (numberAttributeConstraintsType.getMinValue() != null) {
            String minValue = numberAttributeConstraintsType.getMinValue();
            awsJsonWriter.mo61786a("MinValue");
            awsJsonWriter.mo61781b(minValue);
        }
        if (numberAttributeConstraintsType.getMaxValue() != null) {
            String maxValue = numberAttributeConstraintsType.getMaxValue();
            awsJsonWriter.mo61786a("MaxValue");
            awsJsonWriter.mo61781b(maxValue);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static NumberAttributeConstraintsTypeJsonMarshaller m63988a() {
        if (f8046a == null) {
            f8046a = new NumberAttributeConstraintsTypeJsonMarshaller();
        }
        return f8046a;
    }
}
