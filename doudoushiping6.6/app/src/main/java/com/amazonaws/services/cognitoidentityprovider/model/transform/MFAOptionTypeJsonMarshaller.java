package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.MFAOptionType;
import com.amazonaws.util.json.AwsJsonWriter;

/* loaded from: classes2.dex */
class MFAOptionTypeJsonMarshaller {

    /* renamed from: a */
    private static MFAOptionTypeJsonMarshaller f8036a;

    MFAOptionTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m64007a(MFAOptionType mFAOptionType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (mFAOptionType.getDeliveryMedium() != null) {
            String deliveryMedium = mFAOptionType.getDeliveryMedium();
            awsJsonWriter.mo61786a("DeliveryMedium");
            awsJsonWriter.mo61781b(deliveryMedium);
        }
        if (mFAOptionType.getAttributeName() != null) {
            String attributeName = mFAOptionType.getAttributeName();
            awsJsonWriter.mo61786a("AttributeName");
            awsJsonWriter.mo61781b(attributeName);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static MFAOptionTypeJsonMarshaller m64008a() {
        if (f8036a == null) {
            f8036a = new MFAOptionTypeJsonMarshaller();
        }
        return f8036a;
    }
}
