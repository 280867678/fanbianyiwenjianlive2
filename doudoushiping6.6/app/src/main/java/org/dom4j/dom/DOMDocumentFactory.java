package org.dom4j.dom;

import java.util.Map;
import org.dom4j.AbstractC20362a;
import org.dom4j.AbstractC20382c;
import org.dom4j.AbstractC20391e;
import org.dom4j.AbstractC20392f;
import org.dom4j.AbstractC20394h;
import org.dom4j.AbstractC20395i;
import org.dom4j.AbstractC20440l;
import org.dom4j.AbstractC20443o;
import org.dom4j.AbstractC20444p;
import org.dom4j.DocumentFactory;
import org.dom4j.Namespace;
import org.dom4j.QName;
import org.dom4j.util.AbstractC20468f;
import org.fourthline.cling.model.UserConstants;
import org.w3c.dom.DOMException;
import org.w3c.dom.DOMImplementation;
import org.w3c.dom.Document;
import org.w3c.dom.DocumentType;

/* loaded from: classes.dex */
public class DOMDocumentFactory extends DocumentFactory implements DOMImplementation {

    /* renamed from: a */
    private static AbstractC20468f<DOMDocumentFactory> f62772a;

    static {
        Class<?> cls = null;
        try {
            try {
                cls = Class.forName(System.getProperty("org.dom4j.dom.DOMDocumentFactory.singleton.strategy", "org.dom4j.util.SimpleSingleton"));
            } catch (Exception unused) {
                cls = Class.forName("org.dom4j.util.SimpleSingleton");
            }
        } catch (Exception unused2) {
        }
        try {
            f62772a = (AbstractC20468f) cls.newInstance();
            f62772a.mo6024a(DOMDocumentFactory.class.getName());
        } catch (Exception unused3) {
        }
    }

    public static DocumentFactory getInstance() {
        return f62772a.mo6023b();
    }

    @Override // org.dom4j.DocumentFactory
    public AbstractC20392f createDocument() {
        DOMDocument dOMDocument = new DOMDocument();
        dOMDocument.setDocumentFactory(this);
        return dOMDocument;
    }

    @Override // org.dom4j.DocumentFactory
    public AbstractC20394h createDocType(String str, String str2, String str3) {
        return new DOMDocumentType(str, str2, str3);
    }

    @Override // org.dom4j.DocumentFactory
    public AbstractC20395i createElement(QName qName) {
        return new DOMElement(qName);
    }

    public AbstractC20395i createElement(QName qName, int i) {
        return new DOMElement(qName, i);
    }

    @Override // org.dom4j.DocumentFactory
    public AbstractC20362a createAttribute(AbstractC20395i iVar, QName qName, String str) {
        return new DOMAttribute(qName, str);
    }

    @Override // org.dom4j.DocumentFactory
    public AbstractC20382c createCDATA(String str) {
        return new DOMCDATA(str);
    }

    @Override // org.dom4j.DocumentFactory
    public AbstractC20391e createComment(String str) {
        return new DOMComment(str);
    }

    @Override // org.dom4j.DocumentFactory
    public AbstractC20444p createText(String str) {
        return new DOMText(str);
    }

    public AbstractC20440l createEntity(String str) {
        return new DOMEntityReference(str);
    }

    @Override // org.dom4j.DocumentFactory
    public AbstractC20440l createEntity(String str, String str2) {
        return new DOMEntityReference(str, str2);
    }

    @Override // org.dom4j.DocumentFactory
    public Namespace createNamespace(String str, String str2) {
        return new DOMNamespace(str, str2);
    }

    @Override // org.dom4j.DocumentFactory
    public AbstractC20443o createProcessingInstruction(String str, String str2) {
        return new DOMProcessingInstruction(str, str2);
    }

    @Override // org.dom4j.DocumentFactory
    public AbstractC20443o createProcessingInstruction(String str, Map<String, String> map) {
        return new DOMProcessingInstruction(str, map);
    }

    @Override // org.w3c.dom.DOMImplementation
    public boolean hasFeature(String str, String str2) {
        if ("XML".equalsIgnoreCase(str) || "Core".equalsIgnoreCase(str)) {
            return str2 == null || str2.length() == 0 || "1.0".equals(str2) || UserConstants.PRODUCT_TOKEN_VERSION.equals(str2);
        }
        return false;
    }

    @Override // org.w3c.dom.DOMImplementation
    public DocumentType createDocumentType(String str, String str2, String str3) throws DOMException {
        return new DOMDocumentType(str, str2, str3);
    }

    @Override // org.w3c.dom.DOMImplementation
    public Document createDocument(String str, String str2, DocumentType documentType) throws DOMException {
        DOMDocument dOMDocument;
        if (documentType != null) {
            dOMDocument = new DOMDocument(asDocumentType(documentType));
        } else {
            dOMDocument = new DOMDocument();
        }
        dOMDocument.addElement(createQName(str2, str));
        return dOMDocument;
    }

    protected DOMDocumentType asDocumentType(DocumentType documentType) {
        if (documentType instanceof DOMDocumentType) {
            return (DOMDocumentType) documentType;
        }
        return new DOMDocumentType(documentType.getName(), documentType.getPublicId(), documentType.getSystemId());
    }

    @Override // org.w3c.dom.DOMImplementation
    public Object getFeature(String str, String str2) {
        C20388b.m6721a();
        return null;
    }
}
