package com.amazonaws.services.p092s3.model.transform;

import com.amazonaws.services.p092s3.internal.Constants;
import com.amazonaws.services.p092s3.internal.XmlWriter;
import com.amazonaws.services.p092s3.model.RequestPaymentConfiguration;
import javax.xml.XMLConstants;

/* renamed from: com.amazonaws.services.s3.model.transform.RequestPaymentConfigurationXmlFactory */
/* loaded from: classes2.dex */
public class RequestPaymentConfigurationXmlFactory {
    /* renamed from: a */
    public byte[] m62287a(RequestPaymentConfiguration requestPaymentConfiguration) {
        XmlWriter xmlWriter = new XmlWriter();
        xmlWriter.m63232a("RequestPaymentConfiguration", XMLConstants.XMLNS_ATTRIBUTE, Constants.f8360m);
        RequestPaymentConfiguration.Payer a = requestPaymentConfiguration.m62580a();
        if (a != null) {
            XmlWriter a2 = xmlWriter.m63234a("Payer");
            a2.m63228b(a.toString());
            a2.m63235a();
        }
        xmlWriter.m63235a();
        return xmlWriter.m63229b();
    }
}
