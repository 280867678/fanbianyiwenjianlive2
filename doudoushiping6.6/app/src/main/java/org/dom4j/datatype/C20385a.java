package org.dom4j.datatype;

import com.sun.msv.datatype.xsd.XSDatatype;
import java.util.HashMap;
import java.util.Map;
import org.dom4j.AbstractC20395i;
import org.dom4j.DocumentFactory;
import org.dom4j.QName;

/* renamed from: org.dom4j.datatype.a */
/* loaded from: classes.dex */
class C20385a {

    /* renamed from: a */
    protected Map<QName, DocumentFactory> f62752a = new HashMap();

    /* renamed from: b */
    protected Map<QName, XSDatatype> f62753b = new HashMap();

    /* renamed from: c */
    protected Map<AbstractC20395i, QName> f62754c = new HashMap();

    /* renamed from: d */
    protected Map<AbstractC20395i, DocumentFactory> f62755d = new HashMap();

    /* renamed from: e */
    protected DocumentFactory f62756e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C20385a(DocumentFactory documentFactory) {
        this.f62756e = documentFactory;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m6752a(QName qName, DocumentFactory documentFactory) {
        this.f62752a.put(qName, documentFactory);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m6753a(QName qName, XSDatatype xSDatatype) {
        this.f62753b.put(qName, xSDatatype);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m6750a(AbstractC20395i iVar, QName qName, DocumentFactory documentFactory) {
        this.f62754c.put(iVar, qName);
        this.f62755d.put(iVar, documentFactory);
    }

    /* renamed from: a */
    void m6755a() {
        for (AbstractC20395i iVar : this.f62754c.keySet()) {
            QName a = m6751a(iVar);
            QName qName = this.f62754c.get(iVar);
            if (this.f62752a.containsKey(qName)) {
                a.setDocumentFactory(this.f62752a.get(qName));
            } else if (this.f62753b.containsKey(qName)) {
                XSDatatype xSDatatype = this.f62753b.get(qName);
                DocumentFactory documentFactory = this.f62755d.get(iVar);
                if (documentFactory instanceof DatatypeElementFactory) {
                    ((DatatypeElementFactory) documentFactory).setChildElementXSDatatype(a, xSDatatype);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m6749b() {
        m6755a();
    }

    /* renamed from: a */
    private QName m6751a(AbstractC20395i iVar) {
        return m6754a(iVar.attributeValue("name"));
    }

    /* renamed from: a */
    private QName m6754a(String str) {
        return this.f62756e.createQName(str);
    }
}
