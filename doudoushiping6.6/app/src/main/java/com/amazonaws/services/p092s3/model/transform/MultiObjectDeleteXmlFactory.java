package com.amazonaws.services.p092s3.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.services.p092s3.internal.XmlWriter;
import com.amazonaws.services.p092s3.model.DeleteObjectsRequest;

/* renamed from: com.amazonaws.services.s3.model.transform.MultiObjectDeleteXmlFactory */
/* loaded from: classes2.dex */
public class MultiObjectDeleteXmlFactory {
    /* renamed from: a */
    public byte[] m62293a(DeleteObjectsRequest deleteObjectsRequest) throws AmazonClientException {
        XmlWriter xmlWriter = new XmlWriter();
        xmlWriter.m63234a("Delete");
        if (deleteObjectsRequest.m62908c()) {
            xmlWriter.m63234a("Quiet").m63228b("true").m63235a();
        }
        for (DeleteObjectsRequest.KeyVersion keyVersion : deleteObjectsRequest.m62906d()) {
            m62294a(xmlWriter, keyVersion);
        }
        xmlWriter.m63235a();
        return xmlWriter.m63229b();
    }

    /* renamed from: a */
    private void m62294a(XmlWriter xmlWriter, DeleteObjectsRequest.KeyVersion keyVersion) {
        xmlWriter.m63234a("Object");
        xmlWriter.m63234a("Key").m63228b(keyVersion.getKey()).m63235a();
        if (keyVersion.getVersion() != null) {
            xmlWriter.m63234a("VersionId").m63228b(keyVersion.getVersion()).m63235a();
        }
        xmlWriter.m63235a();
    }
}
