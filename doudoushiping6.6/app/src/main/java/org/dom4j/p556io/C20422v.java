package org.dom4j.p556io;

import java.io.IOException;
import org.dom4j.AbstractC20392f;
import org.xml.sax.ErrorHandler;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import org.xml.sax.helpers.DefaultHandler;

/* renamed from: org.dom4j.io.v */
/* loaded from: classes.dex */
public class C20422v {

    /* renamed from: a */
    private XMLReader f62935a;

    /* renamed from: b */
    private ErrorHandler f62936b;

    public C20422v() {
    }

    public C20422v(XMLReader xMLReader) {
        this.f62935a = xMLReader;
    }

    /* renamed from: a */
    public void m6313a(AbstractC20392f fVar) throws SAXException {
        if (fVar != null) {
            XMLReader a = m6314a();
            ErrorHandler errorHandler = this.f62936b;
            if (errorHandler != null) {
                a.setErrorHandler(errorHandler);
            }
            try {
                a.parse(new C20404f(fVar));
            } catch (IOException e) {
                throw new RuntimeException("Caught and exception that should never happen: " + e);
            }
        }
    }

    /* renamed from: a */
    public XMLReader m6314a() throws SAXException {
        if (this.f62935a == null) {
            this.f62935a = m6309c();
            m6308d();
        }
        return this.f62935a;
    }

    /* renamed from: a */
    public void m6311a(XMLReader xMLReader) throws SAXException {
        this.f62935a = xMLReader;
        m6308d();
    }

    /* renamed from: b */
    public ErrorHandler m6310b() {
        return this.f62936b;
    }

    /* renamed from: a */
    public void m6312a(ErrorHandler errorHandler) {
        this.f62936b = errorHandler;
    }

    /* renamed from: c */
    protected XMLReader m6309c() throws SAXException {
        return C20417q.m6344a(true);
    }

    /* renamed from: d */
    protected void m6308d() throws SAXException {
        if (this.f62935a.getContentHandler() == null) {
            this.f62935a.setContentHandler(new DefaultHandler());
        }
        this.f62935a.setFeature("http://xml.org/sax/features/validation", true);
        this.f62935a.setFeature("http://xml.org/sax/features/namespaces", true);
        this.f62935a.setFeature("http://xml.org/sax/features/namespace-prefixes", false);
    }
}
