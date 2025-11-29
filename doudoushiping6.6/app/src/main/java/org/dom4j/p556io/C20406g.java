package org.dom4j.p556io;

import javax.xml.transform.sax.SAXResult;
import org.dom4j.AbstractC20392f;
import org.xml.sax.ContentHandler;
import org.xml.sax.ext.LexicalHandler;

/* renamed from: org.dom4j.io.g */
/* loaded from: classes.dex */
public class C20406g extends SAXResult {

    /* renamed from: a */
    private C20416p f62863a;

    public C20406g() {
        this(new C20416p());
    }

    public C20406g(C20416p pVar) {
        this.f62863a = pVar;
        super.setHandler(this.f62863a);
        super.setLexicalHandler(this.f62863a);
    }

    /* renamed from: a */
    public AbstractC20392f m6444a() {
        return this.f62863a.m6373a();
    }

    @Override // javax.xml.transform.sax.SAXResult
    public void setHandler(ContentHandler contentHandler) {
        if (contentHandler instanceof C20416p) {
            this.f62863a = (C20416p) contentHandler;
            super.setHandler(this.f62863a);
        }
    }

    @Override // javax.xml.transform.sax.SAXResult
    public void setLexicalHandler(LexicalHandler lexicalHandler) {
        if (lexicalHandler instanceof C20416p) {
            this.f62863a = (C20416p) lexicalHandler;
            super.setLexicalHandler(this.f62863a);
        }
    }
}
