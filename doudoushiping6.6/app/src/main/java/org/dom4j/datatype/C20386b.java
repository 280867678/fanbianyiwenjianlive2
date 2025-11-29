package org.dom4j.datatype;

import com.sun.msv.datatype.xsd.DatatypeFactory;
import com.sun.msv.datatype.xsd.TypeIncubator;
import com.sun.msv.datatype.xsd.XSDatatype;
import java.io.PrintStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.xml.XMLConstants;
import org.dom4j.AbstractC20362a;
import org.dom4j.AbstractC20392f;
import org.dom4j.AbstractC20395i;
import org.dom4j.DocumentFactory;
import org.dom4j.Namespace;
import org.dom4j.QName;
import org.dom4j.p556io.SAXReader;
import org.dom4j.util.C20463a;
import org.relaxng.datatype.DatatypeException;
import org.relaxng.datatype.ValidationContext;
import org.xml.sax.EntityResolver;
import org.xml.sax.InputSource;

/* renamed from: org.dom4j.datatype.b */
/* loaded from: classes.dex */
public class C20386b {

    /* renamed from: a */
    private static final Namespace f62757a = Namespace.get("xsd", XMLConstants.W3C_XML_SCHEMA_NS_URI);

    /* renamed from: b */
    private static final QName f62758b = QName.get("element", f62757a);

    /* renamed from: c */
    private static final QName f62759c = QName.get("attribute", f62757a);

    /* renamed from: d */
    private static final QName f62760d = QName.get("simpleType", f62757a);

    /* renamed from: e */
    private static final QName f62761e = QName.get("complexType", f62757a);

    /* renamed from: f */
    private static final QName f62762f = QName.get("restriction", f62757a);

    /* renamed from: g */
    private static final QName f62763g = QName.get("sequence", f62757a);

    /* renamed from: h */
    private static final QName f62764h = QName.get("choice", f62757a);

    /* renamed from: i */
    private static final QName f62765i = QName.get("all", f62757a);

    /* renamed from: j */
    private static final QName f62766j = QName.get("include", f62757a);

    /* renamed from: k */
    private DatatypeDocumentFactory f62767k;

    /* renamed from: l */
    private Map<String, XSDatatype> f62768l;

    /* renamed from: m */
    private C20385a f62769m;

    /* renamed from: n */
    private Namespace f62770n;

    public C20386b() {
        this(DatatypeDocumentFactory.singleton);
    }

    public C20386b(DatatypeDocumentFactory datatypeDocumentFactory) {
        this.f62768l = new HashMap();
        this.f62767k = datatypeDocumentFactory;
        this.f62769m = new C20385a(datatypeDocumentFactory);
    }

    /* renamed from: a */
    public void m6745a(AbstractC20392f fVar) {
        this.f62770n = null;
        m6738b(fVar);
    }

    /* renamed from: a */
    public void m6744a(AbstractC20392f fVar, Namespace namespace) {
        this.f62770n = namespace;
        m6738b(fVar);
    }

    /* renamed from: b */
    private synchronized void m6738b(AbstractC20392f fVar) {
        AbstractC20395i rootElement = fVar.getRootElement();
        if (rootElement != null) {
            for (AbstractC20395i iVar : rootElement.elements(f62766j)) {
                String attributeValue = iVar.attributeValue("schemaLocation");
                EntityResolver entityResolver = fVar.getEntityResolver();
                if (entityResolver != null) {
                    try {
                        InputSource resolveEntity = entityResolver.resolveEntity(null, attributeValue);
                        if (resolveEntity != null) {
                            m6745a(new SAXReader().m6634a(resolveEntity));
                        } else {
                            throw new InvalidSchemaException("Could not resolve the schema URI: " + attributeValue);
                        }
                    } catch (Exception e) {
                        PrintStream printStream = System.out;
                        printStream.println("Failed to load schema: " + attributeValue);
                        PrintStream printStream2 = System.out;
                        printStream2.println("Caught: " + e);
                        e.printStackTrace();
                        throw new InvalidSchemaException("Failed to load schema: " + attributeValue);
                    }
                } else {
                    throw new InvalidSchemaException("No EntityResolver available");
                }
            }
            for (AbstractC20395i iVar2 : rootElement.elements(f62758b)) {
                m6742a(iVar2, this.f62767k);
            }
            for (AbstractC20395i iVar3 : rootElement.elements(f62760d)) {
                m6734c(iVar3);
            }
            for (AbstractC20395i iVar4 : rootElement.elements(f62761e)) {
                m6743a(iVar4);
            }
            this.f62769m.m6749b();
        }
    }

    /* renamed from: a */
    private void m6742a(AbstractC20395i iVar, DocumentFactory documentFactory) {
        DatatypeElementFactory datatypeElementFactory;
        XSDatatype d;
        String attributeValue = iVar.attributeValue("name");
        String attributeValue2 = iVar.attributeValue("type");
        QName qName = null;
        if (attributeValue != null) {
            qName = m6739b(attributeValue);
            datatypeElementFactory = m6746a(qName);
        } else {
            datatypeElementFactory = null;
        }
        if (attributeValue2 != null) {
            XSDatatype a = m6747a(attributeValue2);
            if (a == null || datatypeElementFactory == null) {
                this.f62769m.m6750a(iVar, m6739b(attributeValue2), documentFactory);
            } else {
                datatypeElementFactory.setChildElementXSDatatype(qName, a);
            }
        } else {
            AbstractC20395i element = iVar.element(f62760d);
            if (!(element == null || (d = m6733d(element)) == null || datatypeElementFactory == null)) {
                datatypeElementFactory.setChildElementXSDatatype(qName, d);
            }
            AbstractC20395i element2 = iVar.element(f62761e);
            if (!(element2 == null || datatypeElementFactory == null)) {
                m6741a(element2, datatypeElementFactory);
            }
            if (datatypeElementFactory != null) {
                Iterator<AbstractC20395i> elementIterator = iVar.elementIterator(f62759c);
                if (elementIterator.hasNext()) {
                    do {
                        m6740a(iVar, datatypeElementFactory, elementIterator.next());
                    } while (elementIterator.hasNext());
                }
            }
        }
    }

    /* renamed from: a */
    private void m6743a(AbstractC20395i iVar) {
        AbstractC20362a attribute = iVar.attribute("name");
        if (attribute != null) {
            QName b = m6739b(attribute.getText());
            DatatypeElementFactory a = m6746a(b);
            m6741a(iVar, a);
            this.f62769m.m6752a(b, a);
        }
    }

    /* renamed from: a */
    private void m6741a(AbstractC20395i iVar, DatatypeElementFactory datatypeElementFactory) {
        Iterator<AbstractC20395i> elementIterator = iVar.elementIterator(f62759c);
        while (elementIterator.hasNext()) {
            AbstractC20395i next = elementIterator.next();
            QName b = m6739b(next.attributeValue("name"));
            XSDatatype b2 = m6737b(next);
            if (b2 != null) {
                datatypeElementFactory.setAttributeXSDatatype(b, b2);
            }
        }
        AbstractC20395i element = iVar.element(f62763g);
        if (element != null) {
            m6736b(element, datatypeElementFactory);
        }
        AbstractC20395i element2 = iVar.element(f62764h);
        if (element2 != null) {
            m6736b(element2, datatypeElementFactory);
        }
        AbstractC20395i element3 = iVar.element(f62765i);
        if (element3 != null) {
            m6736b(element3, datatypeElementFactory);
        }
    }

    /* renamed from: b */
    private void m6736b(AbstractC20395i iVar, DatatypeElementFactory datatypeElementFactory) {
        Iterator<AbstractC20395i> elementIterator = iVar.elementIterator(f62758b);
        while (elementIterator.hasNext()) {
            m6742a(elementIterator.next(), (DocumentFactory) datatypeElementFactory);
        }
    }

    /* renamed from: a */
    private void m6740a(AbstractC20395i iVar, DatatypeElementFactory datatypeElementFactory, AbstractC20395i iVar2) {
        String attributeValue = iVar2.attributeValue("name");
        QName b = m6739b(attributeValue);
        XSDatatype b2 = m6737b(iVar2);
        if (b2 != null) {
            datatypeElementFactory.setAttributeXSDatatype(b, b2);
            return;
        }
        String attributeValue2 = iVar2.attributeValue("type");
        PrintStream printStream = System.out;
        printStream.println("Warning: Couldn't find XSDatatype for type: " + attributeValue2 + " attribute: " + attributeValue);
    }

    /* renamed from: b */
    private XSDatatype m6737b(AbstractC20395i iVar) {
        String attributeValue = iVar.attributeValue("type");
        if (attributeValue != null) {
            return m6747a(attributeValue);
        }
        AbstractC20395i element = iVar.element(f62760d);
        if (element != null) {
            return m6733d(element);
        }
        String attributeValue2 = iVar.attributeValue("name");
        throw new InvalidSchemaException("The attribute: " + attributeValue2 + " has no type attribute and does not contain a <simpleType/> element");
    }

    /* renamed from: c */
    private void m6734c(AbstractC20395i iVar) {
        AbstractC20362a attribute = iVar.attribute("name");
        if (attribute != null) {
            this.f62769m.m6753a(m6739b(attribute.getText()), m6733d(iVar));
        }
    }

    /* renamed from: d */
    private XSDatatype m6733d(AbstractC20395i iVar) {
        AbstractC20395i element = iVar.element(f62762f);
        if (element != null) {
            String attributeValue = element.attributeValue("base");
            if (attributeValue != null) {
                XSDatatype a = m6747a(attributeValue);
                if (a != null) {
                    return m6748a(a, element);
                }
                m6735c("Invalid base type: " + attributeValue + " when trying to build restriction: " + element);
                return null;
            }
            AbstractC20395i element2 = iVar.element(f62760d);
            if (element2 != null) {
                return m6733d(element2);
            }
            m6735c("The simpleType element: " + iVar + " must contain a base attribute or simpleType element");
            return null;
        }
        m6735c("No <restriction>. Could not create XSDatatype for simpleType: " + iVar);
        return null;
    }

    /* renamed from: a */
    private XSDatatype m6748a(XSDatatype xSDatatype, AbstractC20395i iVar) {
        TypeIncubator typeIncubator = new TypeIncubator(xSDatatype);
        try {
            Iterator<AbstractC20395i> elementIterator = iVar.elementIterator();
            while (elementIterator.hasNext()) {
                AbstractC20395i next = elementIterator.next();
                typeIncubator.addFacet(next.getName(), next.attributeValue("value"), C20463a.m6064a(next, "fixed"), (ValidationContext) null);
            }
            return typeIncubator.derive("", (String) null);
        } catch (DatatypeException e) {
            m6735c("Invalid restriction: " + e.getMessage() + " when trying to build restriction: " + iVar);
            return null;
        }
    }

    /* renamed from: a */
    private DatatypeElementFactory m6746a(QName qName) {
        DatatypeElementFactory elementFactory = this.f62767k.getElementFactory(qName);
        if (elementFactory != null) {
            return elementFactory;
        }
        DatatypeElementFactory datatypeElementFactory = new DatatypeElementFactory(qName);
        qName.setDocumentFactory(datatypeElementFactory);
        return datatypeElementFactory;
    }

    /* renamed from: a */
    private XSDatatype m6747a(String str) {
        XSDatatype xSDatatype = this.f62768l.get(str);
        if (xSDatatype == null) {
            int indexOf = str.indexOf(58);
            if (indexOf >= 0) {
                try {
                    xSDatatype = DatatypeFactory.getTypeByName(str.substring(indexOf + 1));
                } catch (DatatypeException unused) {
                }
            }
            if (xSDatatype == null) {
                try {
                    xSDatatype = DatatypeFactory.getTypeByName(str);
                } catch (DatatypeException unused2) {
                }
            }
            if (xSDatatype == null) {
                xSDatatype = this.f62769m.f62753b.get(m6739b(str));
            }
            if (xSDatatype != null) {
                this.f62768l.put(str, xSDatatype);
            }
        }
        return xSDatatype;
    }

    /* renamed from: b */
    private QName m6739b(String str) {
        Namespace namespace = this.f62770n;
        if (namespace == null) {
            return this.f62767k.createQName(str);
        }
        return this.f62767k.createQName(str, namespace);
    }

    /* renamed from: c */
    private void m6735c(String str) {
        throw new InvalidSchemaException(str);
    }
}
