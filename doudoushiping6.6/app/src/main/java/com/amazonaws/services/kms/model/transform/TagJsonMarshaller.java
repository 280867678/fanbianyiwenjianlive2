package com.amazonaws.services.kms.model.transform;

import com.amazonaws.services.kms.model.Tag;
import com.amazonaws.util.json.AwsJsonWriter;

/* loaded from: classes2.dex */
class TagJsonMarshaller {

    /* renamed from: a */
    private static TagJsonMarshaller f8201a;

    TagJsonMarshaller() {
    }

    /* renamed from: a */
    public void m63624a(Tag tag, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (tag.getTagKey() != null) {
            String tagKey = tag.getTagKey();
            awsJsonWriter.mo61786a("TagKey");
            awsJsonWriter.mo61781b(tagKey);
        }
        if (tag.getTagValue() != null) {
            String tagValue = tag.getTagValue();
            awsJsonWriter.mo61786a("TagValue");
            awsJsonWriter.mo61781b(tagValue);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static TagJsonMarshaller m63625a() {
        if (f8201a == null) {
            f8201a = new TagJsonMarshaller();
        }
        return f8201a;
    }
}
