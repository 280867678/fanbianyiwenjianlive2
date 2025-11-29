package com.amazonaws.services.kms.model.transform;

import com.amazonaws.services.kms.model.KeyListEntry;
import com.amazonaws.util.json.AwsJsonWriter;

/* loaded from: classes2.dex */
class KeyListEntryJsonMarshaller {

    /* renamed from: a */
    private static KeyListEntryJsonMarshaller f8188a;

    KeyListEntryJsonMarshaller() {
    }

    /* renamed from: a */
    public void m63662a(KeyListEntry keyListEntry, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (keyListEntry.getKeyId() != null) {
            String keyId = keyListEntry.getKeyId();
            awsJsonWriter.mo61786a("KeyId");
            awsJsonWriter.mo61781b(keyId);
        }
        if (keyListEntry.getKeyArn() != null) {
            String keyArn = keyListEntry.getKeyArn();
            awsJsonWriter.mo61786a("KeyArn");
            awsJsonWriter.mo61781b(keyArn);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static KeyListEntryJsonMarshaller m63663a() {
        if (f8188a == null) {
            f8188a = new KeyListEntryJsonMarshaller();
        }
        return f8188a;
    }
}
