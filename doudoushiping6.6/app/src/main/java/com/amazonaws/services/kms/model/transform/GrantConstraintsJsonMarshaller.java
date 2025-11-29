package com.amazonaws.services.kms.model.transform;

import com.amazonaws.services.kms.model.GrantConstraints;
import com.amazonaws.util.json.AwsJsonWriter;
import java.util.Map;

/* loaded from: classes2.dex */
class GrantConstraintsJsonMarshaller {

    /* renamed from: a */
    private static GrantConstraintsJsonMarshaller f8183a;

    GrantConstraintsJsonMarshaller() {
    }

    /* renamed from: a */
    public void m63673a(GrantConstraints grantConstraints, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (grantConstraints.getEncryptionContextSubset() != null) {
            Map<String, String> encryptionContextSubset = grantConstraints.getEncryptionContextSubset();
            awsJsonWriter.mo61786a("EncryptionContextSubset");
            awsJsonWriter.mo61780c();
            for (Map.Entry<String, String> entry : encryptionContextSubset.entrySet()) {
                String value = entry.getValue();
                if (value != null) {
                    awsJsonWriter.mo61786a(entry.getKey());
                    awsJsonWriter.mo61781b(value);
                }
            }
            awsJsonWriter.mo61779d();
        }
        if (grantConstraints.getEncryptionContextEquals() != null) {
            Map<String, String> encryptionContextEquals = grantConstraints.getEncryptionContextEquals();
            awsJsonWriter.mo61786a("EncryptionContextEquals");
            awsJsonWriter.mo61780c();
            for (Map.Entry<String, String> entry2 : encryptionContextEquals.entrySet()) {
                String value2 = entry2.getValue();
                if (value2 != null) {
                    awsJsonWriter.mo61786a(entry2.getKey());
                    awsJsonWriter.mo61781b(value2);
                }
            }
            awsJsonWriter.mo61779d();
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static GrantConstraintsJsonMarshaller m63674a() {
        if (f8183a == null) {
            f8183a = new GrantConstraintsJsonMarshaller();
        }
        return f8183a;
    }
}
