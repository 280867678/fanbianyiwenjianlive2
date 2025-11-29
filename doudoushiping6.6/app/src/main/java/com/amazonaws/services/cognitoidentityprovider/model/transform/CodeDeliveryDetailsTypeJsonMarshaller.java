package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.CodeDeliveryDetailsType;
import com.amazonaws.util.json.AwsJsonWriter;

/* loaded from: classes2.dex */
class CodeDeliveryDetailsTypeJsonMarshaller {

    /* renamed from: a */
    private static CodeDeliveryDetailsTypeJsonMarshaller f7961a;

    CodeDeliveryDetailsTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m64205a(CodeDeliveryDetailsType codeDeliveryDetailsType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (codeDeliveryDetailsType.getDestination() != null) {
            String destination = codeDeliveryDetailsType.getDestination();
            awsJsonWriter.mo61786a("Destination");
            awsJsonWriter.mo61781b(destination);
        }
        if (codeDeliveryDetailsType.getDeliveryMedium() != null) {
            String deliveryMedium = codeDeliveryDetailsType.getDeliveryMedium();
            awsJsonWriter.mo61786a("DeliveryMedium");
            awsJsonWriter.mo61781b(deliveryMedium);
        }
        if (codeDeliveryDetailsType.getAttributeName() != null) {
            String attributeName = codeDeliveryDetailsType.getAttributeName();
            awsJsonWriter.mo61786a("AttributeName");
            awsJsonWriter.mo61781b(attributeName);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static CodeDeliveryDetailsTypeJsonMarshaller m64206a() {
        if (f7961a == null) {
            f7961a = new CodeDeliveryDetailsTypeJsonMarshaller();
        }
        return f7961a;
    }
}
