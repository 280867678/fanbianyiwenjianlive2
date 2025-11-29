package org.fourthline.cling.support.messagebox.parser;

import javax.xml.xpath.XPath;
import org.seamless.xml.AbstractC21513c;
import org.w3c.dom.Element;

/* loaded from: classes.dex */
public class MessageElement extends AbstractC21513c<MessageElement, MessageElement> {
    public static final String XPATH_PREFIX = "m";

    public MessageElement(XPath xPath, Element element) {
        super(xPath, element);
    }

    @Override // org.seamless.xml.AbstractC21513c
    protected String prefix(String str) {
        return "m:" + str;
    }

    @Override // org.seamless.xml.AbstractC21513c
    protected AbstractC21513c<MessageElement, MessageElement>.AbstractC21515b<MessageElement> createParentBuilder(AbstractC21513c cVar) {
        return new AbstractC21513c<MessageElement, MessageElement>.AbstractC21515b<MessageElement>(cVar) { // from class: org.fourthline.cling.support.messagebox.parser.MessageElement.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // org.seamless.xml.AbstractC21513c.AbstractC21515b
            public MessageElement build(Element element) {
                return new MessageElement(MessageElement.this.getXpath(), element);
            }
        };
    }

    @Override // org.seamless.xml.AbstractC21513c
    protected AbstractC21513c<MessageElement, MessageElement>.AbstractC21514a<MessageElement> createChildBuilder(AbstractC21513c cVar) {
        return new AbstractC21513c<MessageElement, MessageElement>.AbstractC21514a<MessageElement>(cVar) { // from class: org.fourthline.cling.support.messagebox.parser.MessageElement.2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // org.seamless.xml.AbstractC21513c.AbstractC21514a
            public MessageElement[] newChildrenArray(int i) {
                return new MessageElement[i];
            }

            @Override // org.seamless.xml.AbstractC21513c.AbstractC21515b
            public MessageElement build(Element element) {
                return new MessageElement(MessageElement.this.getXpath(), element);
            }
        };
    }
}
