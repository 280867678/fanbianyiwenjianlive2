package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.RecoveryOptionType;
import com.amazonaws.util.json.AwsJsonWriter;

/* loaded from: classes2.dex */
class RecoveryOptionTypeJsonMarshaller {

    /* renamed from: a */
    private static RecoveryOptionTypeJsonMarshaller f8054a;

    RecoveryOptionTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m63971a(RecoveryOptionType recoveryOptionType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (recoveryOptionType.getPriority() != null) {
            Integer priority = recoveryOptionType.getPriority();
            awsJsonWriter.mo61786a("Priority");
            awsJsonWriter.mo61787a(priority);
        }
        if (recoveryOptionType.getName() != null) {
            String name = recoveryOptionType.getName();
            awsJsonWriter.mo61786a("Name");
            awsJsonWriter.mo61781b(name);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static RecoveryOptionTypeJsonMarshaller m63972a() {
        if (f8054a == null) {
            f8054a = new RecoveryOptionTypeJsonMarshaller();
        }
        return f8054a;
    }
}
