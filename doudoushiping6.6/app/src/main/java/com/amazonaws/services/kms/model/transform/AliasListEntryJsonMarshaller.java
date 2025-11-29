package com.amazonaws.services.kms.model.transform;

import com.amazonaws.services.kms.model.AliasListEntry;
import com.amazonaws.util.json.AwsJsonWriter;

/* loaded from: classes2.dex */
class AliasListEntryJsonMarshaller {

    /* renamed from: a */
    private static AliasListEntryJsonMarshaller f8159a;

    AliasListEntryJsonMarshaller() {
    }

    /* renamed from: a */
    public void m63748a(AliasListEntry aliasListEntry, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (aliasListEntry.getAliasName() != null) {
            String aliasName = aliasListEntry.getAliasName();
            awsJsonWriter.mo61786a("AliasName");
            awsJsonWriter.mo61781b(aliasName);
        }
        if (aliasListEntry.getAliasArn() != null) {
            String aliasArn = aliasListEntry.getAliasArn();
            awsJsonWriter.mo61786a("AliasArn");
            awsJsonWriter.mo61781b(aliasArn);
        }
        if (aliasListEntry.getTargetKeyId() != null) {
            String targetKeyId = aliasListEntry.getTargetKeyId();
            awsJsonWriter.mo61786a("TargetKeyId");
            awsJsonWriter.mo61781b(targetKeyId);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static AliasListEntryJsonMarshaller m63749a() {
        if (f8159a == null) {
            f8159a = new AliasListEntryJsonMarshaller();
        }
        return f8159a;
    }
}
