package org.dom4j.p556io;

import org.dom4j.DocumentFactory;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;

/* renamed from: org.dom4j.io.u */
/* loaded from: classes.dex */
class C20421u extends SAXReader {

    /* renamed from: a */
    private C20397aa f62933a;

    /* renamed from: b */
    private boolean f62934b;

    public C20421u() {
    }

    public C20421u(boolean z) {
        super(z);
    }

    public C20421u(DocumentFactory documentFactory) {
        super(documentFactory);
    }

    public C20421u(DocumentFactory documentFactory, boolean z) {
        super(documentFactory, z);
    }

    public C20421u(XMLReader xMLReader) {
        super(xMLReader);
    }

    public C20421u(XMLReader xMLReader, boolean z) {
        super(xMLReader, z);
    }

    public C20421u(String str) throws SAXException {
        super(str);
    }

    public C20421u(String str, boolean z) throws SAXException {
        super(str, z);
    }

    /* renamed from: a */
    public void m6318a(C20397aa aaVar) {
        this.f62933a = aaVar;
    }

    /* renamed from: a */
    public boolean m6319a() {
        return this.f62934b;
    }

    /* renamed from: a */
    public void m6316a(boolean z) {
        this.f62934b = z;
    }

    @Override // org.dom4j.p556io.SAXReader
    /* renamed from: a */
    protected C20416p mo6317a(XMLReader xMLReader) {
        C20419s sVar = new C20419s(m6611j(), m6604q());
        sVar.m6323a(this.f62933a);
        return sVar;
    }

    /* renamed from: b */
    protected C20397aa m6315b() {
        return this.f62933a;
    }
}
