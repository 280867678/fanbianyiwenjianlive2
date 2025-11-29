package org.dom4j.p556io;

import javax.xml.transform.sax.SAXSource;
import org.dom4j.AbstractC20392f;
import org.dom4j.AbstractC20441m;
import org.xml.sax.InputSource;
import org.xml.sax.XMLFilter;
import org.xml.sax.XMLReader;

/* renamed from: org.dom4j.io.h */
/* loaded from: classes.dex */
public class C20407h extends SAXSource {

    /* renamed from: a */
    public static final String f62864a = "http://org.dom4j.io.DoucmentSource/feature";

    /* renamed from: b */
    private XMLReader f62865b = new C20423w();

    public C20407h(AbstractC20441m mVar) {
        m6442a(mVar.getDocument());
    }

    public C20407h(AbstractC20392f fVar) {
        m6442a(fVar);
    }

    /* renamed from: a */
    public AbstractC20392f m6443a() {
        return ((C20404f) getInputSource()).m6446a();
    }

    /* renamed from: a */
    public void m6442a(AbstractC20392f fVar) {
        super.setInputSource(new C20404f(fVar));
    }

    @Override // javax.xml.transform.sax.SAXSource
    public XMLReader getXMLReader() {
        return this.f62865b;
    }

    @Override // javax.xml.transform.sax.SAXSource
    public void setInputSource(InputSource inputSource) throws UnsupportedOperationException {
        if (inputSource instanceof C20404f) {
            super.setInputSource((C20404f) inputSource);
            return;
        }
        throw new UnsupportedOperationException();
    }

    @Override // javax.xml.transform.sax.SAXSource
    public void setXMLReader(XMLReader xMLReader) throws UnsupportedOperationException {
        if (xMLReader instanceof C20423w) {
            this.f62865b = (C20423w) xMLReader;
        } else if (xMLReader instanceof XMLFilter) {
            while (true) {
                XMLFilter xMLFilter = (XMLFilter) xMLReader;
                XMLReader parent = xMLFilter.getParent();
                if (parent instanceof XMLFilter) {
                    xMLReader = parent;
                } else {
                    xMLFilter.setParent(this.f62865b);
                    this.f62865b = xMLFilter;
                    return;
                }
            }
        } else {
            throw new UnsupportedOperationException();
        }
    }
}
