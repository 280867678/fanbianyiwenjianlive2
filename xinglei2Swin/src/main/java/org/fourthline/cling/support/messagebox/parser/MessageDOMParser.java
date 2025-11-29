package org.fourthline.cling.support.messagebox.parser;

import java.util.HashMap;
import javax.xml.xpath.XPath;
import org.seamless.xml.DOMParser;
import org.seamless.xml.NamespaceContextMap;
import org.w3c.dom.Document;

public class MessageDOMParser extends DOMParser<MessageDOM> {
    protected MessageDOM createDOM(Document document) {
        return new MessageDOM(document);
    }

    public NamespaceContextMap createDefaultNamespaceContext(String... strArr) {
        HashMap anonymousClass1 = new NamespaceContextMap() {
            protected String getDefaultNamespaceURI() {
                return MessageDOM.NAMESPACE_URI;
            }
        };
        for (Object put : strArr) {
            anonymousClass1.put(put, MessageDOM.NAMESPACE_URI);
        }
        return anonymousClass1;
    }

    public XPath createXPath() {
        return super.createXPath(createDefaultNamespaceContext(MessageElement.XPATH_PREFIX));
    }
}
