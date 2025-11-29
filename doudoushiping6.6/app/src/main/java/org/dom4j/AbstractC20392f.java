package org.dom4j;

import java.util.Map;
import org.xml.sax.EntityResolver;

/* renamed from: org.dom4j.f */
/* loaded from: classes.dex */
public interface AbstractC20392f extends AbstractC20368b {
    AbstractC20392f addComment(String str);

    AbstractC20392f addDocType(String str, String str2, String str3);

    AbstractC20392f addProcessingInstruction(String str, String str2);

    AbstractC20392f addProcessingInstruction(String str, Map<String, String> map);

    AbstractC20394h getDocType();

    EntityResolver getEntityResolver();

    AbstractC20395i getRootElement();

    String getXMLEncoding();

    void setDocType(AbstractC20394h hVar);

    void setEntityResolver(EntityResolver entityResolver);

    void setRootElement(AbstractC20395i iVar);

    void setXMLEncoding(String str);
}
