package org.fourthline.cling.support.messagebox.parser;

import javax.xml.xpath.XPath;
import org.seamless.xml.AbstractC21512b;
import org.w3c.dom.Document;

/* loaded from: classes.dex */
public class MessageDOM extends AbstractC21512b {
    public static final String NAMESPACE_URI = "urn:samsung-com:messagebox-1-0";

    @Override // org.seamless.xml.AbstractC21512b
    public String getRootElementNamespace() {
        return NAMESPACE_URI;
    }

    public MessageDOM(Document document) {
        super(document);
    }

    @Override // org.seamless.xml.AbstractC21512b
    public MessageElement getRoot(XPath xPath) {
        return new MessageElement(xPath, getW3CDocument().getDocumentElement());
    }

    @Override // org.seamless.xml.AbstractC21512b
    public MessageDOM copy() {
        return new MessageDOM((Document) getW3CDocument().cloneNode(true));
    }

    public MessageElement createRoot(XPath xPath, String str) {
        super.createRoot(str);
        return getRoot(xPath);
    }
}
