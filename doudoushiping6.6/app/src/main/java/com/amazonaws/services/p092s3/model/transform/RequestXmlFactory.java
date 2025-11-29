package com.amazonaws.services.p092s3.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.services.p092s3.internal.XmlWriter;
import com.amazonaws.services.p092s3.model.PartETag;
import com.amazonaws.services.p092s3.model.RestoreObjectRequest;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* renamed from: com.amazonaws.services.s3.model.transform.RequestXmlFactory */
/* loaded from: classes2.dex */
public class RequestXmlFactory {
    /* renamed from: a */
    public static byte[] m62285a(List<PartETag> list) {
        XmlWriter xmlWriter = new XmlWriter();
        xmlWriter.m63234a("CompleteMultipartUpload");
        if (list != null) {
            Collections.sort(list, new Comparator<PartETag>() { // from class: com.amazonaws.services.s3.model.transform.RequestXmlFactory.1
                /* renamed from: a */
                public int compare(PartETag partETag, PartETag partETag2) {
                    if (partETag.m62684a() < partETag2.m62684a()) {
                        return -1;
                    }
                    return partETag.m62684a() > partETag2.m62684a() ? 1 : 0;
                }
            });
            for (PartETag partETag : list) {
                xmlWriter.m63234a("Part");
                xmlWriter.m63234a("PartNumber").m63228b(Integer.toString(partETag.m62684a())).m63235a();
                xmlWriter.m63234a("ETag").m63228b(partETag.m62681b()).m63235a();
                xmlWriter.m63235a();
            }
        }
        xmlWriter.m63235a();
        return xmlWriter.m63229b();
    }

    /* renamed from: a */
    public static byte[] m62286a(RestoreObjectRequest restoreObjectRequest) throws AmazonClientException {
        XmlWriter xmlWriter = new XmlWriter();
        xmlWriter.m63234a("RestoreRequest");
        xmlWriter.m63234a("Days").m63228b(Integer.toString(restoreObjectRequest.m62550d())).m63235a();
        xmlWriter.m63235a();
        return xmlWriter.m63229b();
    }
}
