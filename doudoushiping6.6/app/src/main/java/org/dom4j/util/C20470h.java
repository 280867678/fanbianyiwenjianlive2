package org.dom4j.util;

import org.dom4j.AbstractC20395i;
import org.dom4j.C20393g;
import org.dom4j.QName;
import org.xml.sax.ErrorHandler;
import org.xml.sax.SAXParseException;

/* renamed from: org.dom4j.util.h */
/* loaded from: classes.dex */
public class C20470h implements ErrorHandler {

    /* renamed from: a */
    protected static final QName f63032a = QName.get("error");

    /* renamed from: b */
    protected static final QName f63033b = QName.get("fatalError");

    /* renamed from: c */
    protected static final QName f63034c = QName.get("warning");

    /* renamed from: d */
    private AbstractC20395i f63035d;

    /* renamed from: e */
    private QName f63036e;

    /* renamed from: f */
    private QName f63037f;

    /* renamed from: g */
    private QName f63038g;

    public C20470h() {
        this.f63036e = f63032a;
        this.f63037f = f63033b;
        this.f63038g = f63034c;
        this.f63035d = C20393g.m6675a("errors");
    }

    public C20470h(AbstractC20395i iVar) {
        this.f63036e = f63032a;
        this.f63037f = f63033b;
        this.f63038g = f63034c;
        this.f63035d = iVar;
    }

    @Override // org.xml.sax.ErrorHandler
    public void error(SAXParseException sAXParseException) {
        m6017a(this.f63035d.addElement(this.f63036e), sAXParseException);
    }

    @Override // org.xml.sax.ErrorHandler
    public void fatalError(SAXParseException sAXParseException) {
        m6017a(this.f63035d.addElement(this.f63037f), sAXParseException);
    }

    @Override // org.xml.sax.ErrorHandler
    public void warning(SAXParseException sAXParseException) {
        m6017a(this.f63035d.addElement(this.f63038g), sAXParseException);
    }

    /* renamed from: a */
    public AbstractC20395i m6020a() {
        return this.f63035d;
    }

    /* renamed from: a */
    public void m6018a(AbstractC20395i iVar) {
        this.f63035d = iVar;
    }

    /* renamed from: b */
    public QName m6016b() {
        return this.f63036e;
    }

    /* renamed from: a */
    public void m6019a(QName qName) {
        this.f63036e = qName;
    }

    /* renamed from: c */
    public QName m6014c() {
        return this.f63037f;
    }

    /* renamed from: b */
    public void m6015b(QName qName) {
        this.f63037f = qName;
    }

    /* renamed from: d */
    public QName m6012d() {
        return this.f63038g;
    }

    /* renamed from: c */
    public void m6013c(QName qName) {
        this.f63038g = qName;
    }

    /* renamed from: a */
    protected void m6017a(AbstractC20395i iVar, SAXParseException sAXParseException) {
        iVar.addAttribute("column", Integer.toString(sAXParseException.getColumnNumber()));
        iVar.addAttribute("line", Integer.toString(sAXParseException.getLineNumber()));
        String publicId = sAXParseException.getPublicId();
        if (publicId != null && publicId.length() > 0) {
            iVar.addAttribute("publicID", publicId);
        }
        String systemId = sAXParseException.getSystemId();
        if (systemId != null && systemId.length() > 0) {
            iVar.addAttribute("systemID", systemId);
        }
        iVar.addText(sAXParseException.getMessage());
    }
}
