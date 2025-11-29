package com.amazonaws.services.p092s3.model.transform;

import com.amazonaws.services.p092s3.internal.XmlWriter;
import com.amazonaws.services.p092s3.model.ObjectTagging;
import com.amazonaws.services.p092s3.model.Tag;

/* renamed from: com.amazonaws.services.s3.model.transform.ObjectTaggingXmlFactory */
/* loaded from: classes2.dex */
public class ObjectTaggingXmlFactory {
    /* renamed from: a */
    public byte[] m62291a(ObjectTagging objectTagging) {
        XmlWriter xmlWriter = new XmlWriter();
        xmlWriter.m63234a("Tagging").m63234a("TagSet");
        for (Tag tag : objectTagging.getTagSet()) {
            xmlWriter.m63234a("Tag");
            xmlWriter.m63234a("Key").m63228b(tag.getKey()).m63235a();
            xmlWriter.m63234a("Value").m63228b(tag.getValue()).m63235a();
            xmlWriter.m63235a();
        }
        xmlWriter.m63235a();
        xmlWriter.m63235a();
        return xmlWriter.m63229b();
    }
}
