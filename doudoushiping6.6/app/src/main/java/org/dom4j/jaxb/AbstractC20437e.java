package org.dom4j.jaxb;

import java.io.StringReader;
import javax.xml.bind.Element;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;
import javax.xml.transform.stream.StreamSource;
import org.dom4j.AbstractC20395i;
import org.dom4j.dom.DOMDocument;

/* renamed from: org.dom4j.jaxb.e */
/* loaded from: classes.dex */
abstract class AbstractC20437e {

    /* renamed from: a */
    private String f62973a;

    /* renamed from: b */
    private ClassLoader f62974b;

    /* renamed from: c */
    private JAXBContext f62975c;

    /* renamed from: d */
    private Marshaller f62976d;

    /* renamed from: e */
    private Unmarshaller f62977e;

    public AbstractC20437e(String str) {
        this.f62973a = str;
    }

    public AbstractC20437e(String str, ClassLoader classLoader) {
        this.f62973a = str;
        this.f62974b = classLoader;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public AbstractC20395i m6177a(Element element) throws JAXBException {
        DOMDocument dOMDocument = new DOMDocument();
        m6178a().marshal(element, dOMDocument);
        return dOMDocument.getRootElement();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public Element m6176a(AbstractC20395i iVar) throws JAXBException {
        return (Element) m6175b().unmarshal(new StreamSource(new StringReader(iVar.asXML())));
    }

    /* renamed from: a */
    private Marshaller m6178a() throws JAXBException {
        if (this.f62976d == null) {
            this.f62976d = m6174c().createMarshaller();
        }
        return this.f62976d;
    }

    /* renamed from: b */
    private Unmarshaller m6175b() throws JAXBException {
        if (this.f62977e == null) {
            this.f62977e = m6174c().createUnmarshaller();
        }
        return this.f62977e;
    }

    /* renamed from: c */
    private JAXBContext m6174c() throws JAXBException {
        if (this.f62975c == null) {
            ClassLoader classLoader = this.f62974b;
            if (classLoader == null) {
                this.f62975c = JAXBContext.newInstance(this.f62973a);
            } else {
                this.f62975c = JAXBContext.newInstance(this.f62973a, classLoader);
            }
        }
        return this.f62975c;
    }
}
