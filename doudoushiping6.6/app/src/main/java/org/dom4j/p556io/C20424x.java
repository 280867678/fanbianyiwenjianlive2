package org.dom4j.p556io;

import java.io.InputStream;
import java.io.Reader;
import java.util.Iterator;
import javax.xml.stream.XMLEventReader;
import javax.xml.stream.XMLInputFactory;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.events.Attribute;
import javax.xml.stream.events.Characters;
import javax.xml.stream.events.Comment;
import javax.xml.stream.events.EndElement;
import javax.xml.stream.events.EntityReference;
import javax.xml.stream.events.ProcessingInstruction;
import javax.xml.stream.events.StartDocument;
import javax.xml.stream.events.StartElement;
import javax.xml.stream.events.XMLEvent;
import org.dom4j.AbstractC20362a;
import org.dom4j.AbstractC20384d;
import org.dom4j.AbstractC20391e;
import org.dom4j.AbstractC20392f;
import org.dom4j.AbstractC20395i;
import org.dom4j.AbstractC20440l;
import org.dom4j.AbstractC20441m;
import org.dom4j.AbstractC20443o;
import org.dom4j.DocumentFactory;
import org.dom4j.Namespace;
import org.dom4j.QName;

/* renamed from: org.dom4j.io.x */
/* loaded from: classes.dex */
public class C20424x {

    /* renamed from: a */
    private DocumentFactory f62949a;

    /* renamed from: b */
    private XMLInputFactory f62950b;

    public C20424x() {
        this.f62950b = XMLInputFactory.newInstance();
        this.f62949a = DocumentFactory.getInstance();
    }

    public C20424x(DocumentFactory documentFactory) {
        this.f62950b = XMLInputFactory.newInstance();
        if (documentFactory != null) {
            this.f62949a = documentFactory;
        } else {
            this.f62949a = DocumentFactory.getInstance();
        }
    }

    /* renamed from: a */
    public void m6265a(DocumentFactory documentFactory) {
        if (documentFactory != null) {
            this.f62949a = documentFactory;
        } else {
            this.f62949a = DocumentFactory.getInstance();
        }
    }

    /* renamed from: a */
    public AbstractC20392f m6277a(InputStream inputStream) throws XMLStreamException {
        return m6276a(inputStream, (String) null);
    }

    /* renamed from: a */
    public AbstractC20392f m6275a(Reader reader) throws XMLStreamException {
        return m6274a(reader, (String) null);
    }

    /* renamed from: a */
    public AbstractC20392f m6276a(InputStream inputStream, String str) throws XMLStreamException {
        XMLEventReader createXMLEventReader = this.f62950b.createXMLEventReader(str, inputStream);
        try {
            return m6263b(createXMLEventReader);
        } finally {
            createXMLEventReader.close();
        }
    }

    /* renamed from: a */
    public AbstractC20392f m6274a(Reader reader, String str) throws XMLStreamException {
        XMLEventReader createXMLEventReader = this.f62950b.createXMLEventReader(str, reader);
        try {
            return m6263b(createXMLEventReader);
        } finally {
            createXMLEventReader.close();
        }
    }

    /* renamed from: a */
    public AbstractC20441m m6272a(XMLEventReader xMLEventReader) throws XMLStreamException {
        XMLEvent peek = xMLEventReader.peek();
        if (peek.isStartElement()) {
            return m6262c(xMLEventReader);
        }
        if (peek.isCharacters()) {
            return m6259f(xMLEventReader);
        }
        if (peek.isStartDocument()) {
            return m6263b(xMLEventReader);
        }
        if (peek.isProcessingInstruction()) {
            return m6256i(xMLEventReader);
        }
        if (peek.isEntityReference()) {
            return m6257h(xMLEventReader);
        }
        if (peek.isAttribute()) {
            return m6261d(xMLEventReader);
        }
        if (peek.isNamespace()) {
            return m6260e(xMLEventReader);
        }
        throw new XMLStreamException("Unsupported event: " + peek);
    }

    /* renamed from: b */
    public AbstractC20392f m6263b(XMLEventReader xMLEventReader) throws XMLStreamException {
        AbstractC20392f fVar = null;
        while (xMLEventReader.hasNext()) {
            int eventType = xMLEventReader.peek().getEventType();
            if (!(eventType == 4 || eventType == 6)) {
                if (eventType == 7) {
                    StartDocument startDocument = (StartDocument) xMLEventReader.nextEvent();
                    if (fVar != null) {
                        throw new XMLStreamException("Unexpected StartDocument event", startDocument.getLocation());
                    } else if (startDocument.encodingSet()) {
                        fVar = this.f62949a.createDocument(startDocument.getCharacterEncodingScheme());
                    } else {
                        fVar = this.f62949a.createDocument();
                    }
                } else if (eventType != 8) {
                    if (fVar == null) {
                        fVar = this.f62949a.createDocument();
                    }
                    fVar.add(m6272a(xMLEventReader));
                }
            }
            xMLEventReader.nextEvent();
        }
        return fVar;
    }

    /* renamed from: c */
    public AbstractC20395i m6262c(XMLEventReader xMLEventReader) throws XMLStreamException {
        XMLEvent peek = xMLEventReader.peek();
        if (peek.isStartElement()) {
            StartElement asStartElement = xMLEventReader.nextEvent().asStartElement();
            AbstractC20395i a = m6266a(asStartElement);
            while (xMLEventReader.hasNext()) {
                if (xMLEventReader.peek().isEndElement()) {
                    EndElement asEndElement = xMLEventReader.nextEvent().asEndElement();
                    if (asEndElement.getName().equals(asStartElement.getName())) {
                        return a;
                    }
                    throw new XMLStreamException("Expected " + asStartElement.getName() + " end-tag, but found" + asEndElement.getName());
                }
                a.add(m6272a(xMLEventReader));
            }
            throw new XMLStreamException("Unexpected end of stream while reading element content");
        }
        throw new XMLStreamException("Expected Element event, found: " + peek);
    }

    /* renamed from: d */
    public AbstractC20362a m6261d(XMLEventReader xMLEventReader) throws XMLStreamException {
        XMLEvent peek = xMLEventReader.peek();
        if (peek.isAttribute()) {
            return m6264a((AbstractC20395i) null, (Attribute) xMLEventReader.nextEvent());
        }
        throw new XMLStreamException("Expected Attribute event, found: " + peek);
    }

    /* renamed from: e */
    public Namespace m6260e(XMLEventReader xMLEventReader) throws XMLStreamException {
        XMLEvent peek = xMLEventReader.peek();
        if (peek.isNamespace()) {
            return m6268a((javax.xml.stream.events.Namespace) xMLEventReader.nextEvent());
        }
        throw new XMLStreamException("Expected Namespace event, found: " + peek);
    }

    /* renamed from: f */
    public AbstractC20384d m6259f(XMLEventReader xMLEventReader) throws XMLStreamException {
        XMLEvent peek = xMLEventReader.peek();
        if (peek.isCharacters()) {
            return m6271a(xMLEventReader.nextEvent().asCharacters());
        }
        throw new XMLStreamException("Expected Characters event, found: " + peek);
    }

    /* renamed from: g */
    public AbstractC20391e m6258g(XMLEventReader xMLEventReader) throws XMLStreamException {
        XMLEvent peek = xMLEventReader.peek();
        if (peek instanceof Comment) {
            return m6270a((Comment) xMLEventReader.nextEvent());
        }
        throw new XMLStreamException("Expected Comment event, found: " + peek);
    }

    /* renamed from: h */
    public AbstractC20440l m6257h(XMLEventReader xMLEventReader) throws XMLStreamException {
        XMLEvent peek = xMLEventReader.peek();
        if (peek.isEntityReference()) {
            return m6269a((EntityReference) xMLEventReader.nextEvent());
        }
        throw new XMLStreamException("Expected EntityRef event, found: " + peek);
    }

    /* renamed from: i */
    public AbstractC20443o m6256i(XMLEventReader xMLEventReader) throws XMLStreamException {
        XMLEvent peek = xMLEventReader.peek();
        if (peek.isProcessingInstruction()) {
            return m6267a((ProcessingInstruction) xMLEventReader.nextEvent());
        }
        throw new XMLStreamException("Expected PI event, found: " + peek);
    }

    /* renamed from: a */
    public AbstractC20395i m6266a(StartElement startElement) {
        AbstractC20395i createElement = this.f62949a.createElement(m6273a(startElement.getName()));
        Iterator attributes = startElement.getAttributes();
        while (attributes.hasNext()) {
            Attribute attribute = (Attribute) attributes.next();
            createElement.addAttribute(m6273a(attribute.getName()), attribute.getValue());
        }
        Iterator namespaces = startElement.getNamespaces();
        while (namespaces.hasNext()) {
            javax.xml.stream.events.Namespace namespace = (javax.xml.stream.events.Namespace) namespaces.next();
            createElement.addNamespace(namespace.getPrefix(), namespace.getNamespaceURI());
        }
        return createElement;
    }

    /* renamed from: a */
    public AbstractC20362a m6264a(AbstractC20395i iVar, Attribute attribute) {
        return this.f62949a.createAttribute(iVar, m6273a(attribute.getName()), attribute.getValue());
    }

    /* renamed from: a */
    public Namespace m6268a(javax.xml.stream.events.Namespace namespace) {
        return this.f62949a.createNamespace(namespace.getPrefix(), namespace.getNamespaceURI());
    }

    /* renamed from: a */
    public AbstractC20384d m6271a(Characters characters) {
        String data = characters.getData();
        if (characters.isCData()) {
            return this.f62949a.createCDATA(data);
        }
        return this.f62949a.createText(data);
    }

    /* renamed from: a */
    public AbstractC20391e m6270a(Comment comment) {
        return this.f62949a.createComment(comment.getText());
    }

    /* renamed from: a */
    public AbstractC20440l m6269a(EntityReference entityReference) {
        return this.f62949a.createEntity(entityReference.getName(), entityReference.getDeclaration().getReplacementText());
    }

    /* renamed from: a */
    public AbstractC20443o m6267a(ProcessingInstruction processingInstruction) {
        return this.f62949a.createProcessingInstruction(processingInstruction.getTarget(), processingInstruction.getData());
    }

    /* renamed from: a */
    public QName m6273a(javax.xml.namespace.QName qName) {
        return this.f62949a.createQName(qName.getLocalPart(), qName.getPrefix(), qName.getNamespaceURI());
    }
}
