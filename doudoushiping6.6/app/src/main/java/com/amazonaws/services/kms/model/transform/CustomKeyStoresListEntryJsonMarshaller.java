package com.amazonaws.services.kms.model.transform;

import com.amazonaws.services.kms.model.CustomKeyStoresListEntry;
import com.amazonaws.util.json.AwsJsonWriter;
import java.util.Date;

/* loaded from: classes2.dex */
class CustomKeyStoresListEntryJsonMarshaller {

    /* renamed from: a */
    private static CustomKeyStoresListEntryJsonMarshaller f8166a;

    CustomKeyStoresListEntryJsonMarshaller() {
    }

    /* renamed from: a */
    public void m63728a(CustomKeyStoresListEntry customKeyStoresListEntry, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (customKeyStoresListEntry.getCustomKeyStoreId() != null) {
            String customKeyStoreId = customKeyStoresListEntry.getCustomKeyStoreId();
            awsJsonWriter.mo61786a("CustomKeyStoreId");
            awsJsonWriter.mo61781b(customKeyStoreId);
        }
        if (customKeyStoresListEntry.getCustomKeyStoreName() != null) {
            String customKeyStoreName = customKeyStoresListEntry.getCustomKeyStoreName();
            awsJsonWriter.mo61786a("CustomKeyStoreName");
            awsJsonWriter.mo61781b(customKeyStoreName);
        }
        if (customKeyStoresListEntry.getCloudHsmClusterId() != null) {
            String cloudHsmClusterId = customKeyStoresListEntry.getCloudHsmClusterId();
            awsJsonWriter.mo61786a("CloudHsmClusterId");
            awsJsonWriter.mo61781b(cloudHsmClusterId);
        }
        if (customKeyStoresListEntry.getTrustAnchorCertificate() != null) {
            String trustAnchorCertificate = customKeyStoresListEntry.getTrustAnchorCertificate();
            awsJsonWriter.mo61786a("TrustAnchorCertificate");
            awsJsonWriter.mo61781b(trustAnchorCertificate);
        }
        if (customKeyStoresListEntry.getConnectionState() != null) {
            String connectionState = customKeyStoresListEntry.getConnectionState();
            awsJsonWriter.mo61786a("ConnectionState");
            awsJsonWriter.mo61781b(connectionState);
        }
        if (customKeyStoresListEntry.getConnectionErrorCode() != null) {
            String connectionErrorCode = customKeyStoresListEntry.getConnectionErrorCode();
            awsJsonWriter.mo61786a("ConnectionErrorCode");
            awsJsonWriter.mo61781b(connectionErrorCode);
        }
        if (customKeyStoresListEntry.getCreationDate() != null) {
            Date creationDate = customKeyStoresListEntry.getCreationDate();
            awsJsonWriter.mo61786a("CreationDate");
            awsJsonWriter.mo61784a(creationDate);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static CustomKeyStoresListEntryJsonMarshaller m63729a() {
        if (f8166a == null) {
            f8166a = new CustomKeyStoresListEntryJsonMarshaller();
        }
        return f8166a;
    }
}
