package org.dom4j.p556io;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.io.StringWriter;
import java.io.Writer;
import java.util.Iterator;
import javax.xml.namespace.QName;
import javax.xml.stream.XMLEventFactory;
import javax.xml.stream.XMLOutputFactory;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.events.Attribute;
import javax.xml.stream.events.Characters;
import javax.xml.stream.events.Comment;
import javax.xml.stream.events.DTD;
import javax.xml.stream.events.EndDocument;
import javax.xml.stream.events.EndElement;
import javax.xml.stream.events.EntityReference;
import javax.xml.stream.events.ProcessingInstruction;
import javax.xml.stream.events.StartDocument;
import javax.xml.stream.events.StartElement;
import javax.xml.stream.util.XMLEventConsumer;
import org.dom4j.AbstractC20362a;
import org.dom4j.AbstractC20368b;
import org.dom4j.AbstractC20382c;
import org.dom4j.AbstractC20391e;
import org.dom4j.AbstractC20392f;
import org.dom4j.AbstractC20394h;
import org.dom4j.AbstractC20395i;
import org.dom4j.AbstractC20440l;
import org.dom4j.AbstractC20441m;
import org.dom4j.AbstractC20443o;
import org.dom4j.AbstractC20444p;
import org.dom4j.Namespace;

/* renamed from: org.dom4j.io.y */
/* loaded from: classes.dex */
public class C20425y {

    /* renamed from: a */
    private XMLEventConsumer f62951a;

    /* renamed from: b */
    private XMLEventFactory f62952b = XMLEventFactory.newInstance();

    /* renamed from: c */
    private XMLOutputFactory f62953c = XMLOutputFactory.newInstance();

    public C20425y() {
    }

    public C20425y(File file) throws XMLStreamException, IOException {
        this.f62951a = this.f62953c.createXMLEventWriter(new FileWriter(file));
    }

    public C20425y(Writer writer) throws XMLStreamException {
        this.f62951a = this.f62953c.createXMLEventWriter(writer);
    }

    public C20425y(OutputStream outputStream) throws XMLStreamException {
        this.f62951a = this.f62953c.createXMLEventWriter(outputStream);
    }

    public C20425y(XMLEventConsumer xMLEventConsumer) {
        this.f62951a = xMLEventConsumer;
    }

    /* renamed from: a */
    public XMLEventConsumer m6255a() {
        return this.f62951a;
    }

    /* renamed from: a */
    public void m6253a(XMLEventConsumer xMLEventConsumer) {
        this.f62951a = xMLEventConsumer;
    }

    /* renamed from: b */
    public XMLEventFactory m6238b() {
        return this.f62952b;
    }

    /* renamed from: a */
    public void m6254a(XMLEventFactory xMLEventFactory) {
        this.f62952b = xMLEventFactory;
    }

    /* renamed from: a */
    public void m6241a(AbstractC20441m mVar) throws XMLStreamException {
        switch (mVar.getNodeType()) {
            case 1:
                m6244a((AbstractC20395i) mVar);
                return;
            case 2:
                m6250a((AbstractC20362a) mVar);
                return;
            case 3:
                m6239a((AbstractC20444p) mVar);
                return;
            case 4:
                m6248a((AbstractC20382c) mVar);
                return;
            case 5:
                m6242a((AbstractC20440l) mVar);
                return;
            case 6:
            case 11:
            case 12:
            default:
                throw new XMLStreamException("Unsupported DOM4J Node: " + mVar);
            case 7:
                m6240a((AbstractC20443o) mVar);
                return;
            case 8:
                m6247a((AbstractC20391e) mVar);
                return;
            case 9:
                m6246a((AbstractC20392f) mVar);
                return;
            case 10:
                m6245a((AbstractC20394h) mVar);
                return;
            case 13:
                m6252a((Namespace) mVar);
                return;
        }
    }

    /* renamed from: a */
    public void m6249a(AbstractC20368b bVar) throws XMLStreamException {
        int nodeCount = bVar.nodeCount();
        for (int i = 0; i < nodeCount; i++) {
            m6241a(bVar.node(i));
        }
    }

    /* renamed from: a */
    public void m6244a(AbstractC20395i iVar) throws XMLStreamException {
        this.f62951a.add(m6231b(iVar));
        m6249a((AbstractC20368b) iVar);
        this.f62951a.add(m6226c(iVar));
    }

    /* renamed from: b */
    public StartElement m6231b(AbstractC20395i iVar) {
        return this.f62952b.createStartElement(m6251a(iVar.getQName()), new C20426a(iVar.attributeIterator()), new C20427b(iVar.declaredNamespaces().iterator()));
    }

    /* renamed from: c */
    public EndElement m6226c(AbstractC20395i iVar) {
        return this.f62952b.createEndElement(m6251a(iVar.getQName()), new C20427b(iVar.declaredNamespaces().iterator()));
    }

    /* renamed from: a */
    public void m6250a(AbstractC20362a aVar) throws XMLStreamException {
        this.f62951a.add(m6236b(aVar));
    }

    /* renamed from: b */
    public Attribute m6236b(AbstractC20362a aVar) {
        return this.f62952b.createAttribute(m6251a(aVar.getQName()), aVar.getValue());
    }

    /* renamed from: a */
    public void m6252a(Namespace namespace) throws XMLStreamException {
        this.f62951a.add(m6237b(namespace));
    }

    /* renamed from: b */
    public javax.xml.stream.events.Namespace m6237b(Namespace namespace) {
        return this.f62952b.createNamespace(namespace.getPrefix(), namespace.getURI());
    }

    /* renamed from: a */
    public void m6239a(AbstractC20444p pVar) throws XMLStreamException {
        this.f62951a.add(m6228b(pVar));
    }

    /* renamed from: b */
    public Characters m6228b(AbstractC20444p pVar) {
        return this.f62952b.createCharacters(pVar.getText());
    }

    /* renamed from: a */
    public void m6248a(AbstractC20382c cVar) throws XMLStreamException {
        this.f62951a.add(m6235b(cVar));
    }

    /* renamed from: b */
    public Characters m6235b(AbstractC20382c cVar) {
        return this.f62952b.createCData(cVar.getText());
    }

    /* renamed from: a */
    public void m6247a(AbstractC20391e eVar) throws XMLStreamException {
        this.f62951a.add(m6234b(eVar));
    }

    /* renamed from: b */
    public Comment m6234b(AbstractC20391e eVar) {
        return this.f62952b.createComment(eVar.getText());
    }

    /* renamed from: a */
    public void m6240a(AbstractC20443o oVar) throws XMLStreamException {
        this.f62951a.add(m6229b(oVar));
    }

    /* renamed from: b */
    public ProcessingInstruction m6229b(AbstractC20443o oVar) {
        return this.f62952b.createProcessingInstruction(oVar.getTarget(), oVar.getText());
    }

    /* renamed from: a */
    public void m6242a(AbstractC20440l lVar) throws XMLStreamException {
        this.f62951a.add(m6230b(lVar));
    }

    /* renamed from: b */
    private EntityReference m6230b(AbstractC20440l lVar) {
        return this.f62952b.createEntityReference(lVar.getName(), null);
    }

    /* renamed from: a */
    public void m6245a(AbstractC20394h hVar) throws XMLStreamException {
        this.f62951a.add(m6232b(hVar));
    }

    /* renamed from: b */
    public DTD m6232b(AbstractC20394h hVar) {
        StringWriter stringWriter = new StringWriter();
        try {
            hVar.write(stringWriter);
            return this.f62952b.createDTD(stringWriter.toString());
        } catch (IOException e) {
            throw new RuntimeException("Error writing DTD", e);
        }
    }

    /* renamed from: a */
    public void m6246a(AbstractC20392f fVar) throws XMLStreamException {
        this.f62951a.add(m6233b(fVar));
        m6249a((AbstractC20368b) fVar);
        this.f62951a.add(m6227c(fVar));
    }

    /* renamed from: b */
    public StartDocument m6233b(AbstractC20392f fVar) {
        String xMLEncoding = fVar.getXMLEncoding();
        if (xMLEncoding != null) {
            return this.f62952b.createStartDocument(xMLEncoding);
        }
        return this.f62952b.createStartDocument();
    }

    /* renamed from: c */
    public EndDocument m6227c(AbstractC20392f fVar) {
        return this.f62952b.createEndDocument();
    }

    /* renamed from: a */
    public QName m6251a(org.dom4j.QName qName) {
        return new QName(qName.getNamespaceURI(), qName.getName(), qName.getNamespacePrefix());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: org.dom4j.io.y$a */
    /* loaded from: classes.dex */
    public class C20426a implements Iterator<Attribute> {

        /* renamed from: b */
        private Iterator<AbstractC20362a> f62955b;

        public C20426a(Iterator<AbstractC20362a> it2) {
            this.f62955b = it2;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f62955b.hasNext();
        }

        /* renamed from: a */
        public Attribute next() {
            AbstractC20362a next = this.f62955b.next();
            return C20425y.this.f62952b.createAttribute(C20425y.this.m6251a(next.getQName()), next.getValue());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: org.dom4j.io.y$b */
    /* loaded from: classes.dex */
    public class C20427b implements Iterator<javax.xml.stream.events.Namespace> {

        /* renamed from: b */
        private Iterator<Namespace> f62957b;

        public C20427b(Iterator<Namespace> it2) {
            this.f62957b = it2;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f62957b.hasNext();
        }

        /* renamed from: a */
        public javax.xml.stream.events.Namespace next() {
            Namespace next = this.f62957b.next();
            return C20425y.this.f62952b.createNamespace(next.getPrefix(), next.getURI());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }
}
