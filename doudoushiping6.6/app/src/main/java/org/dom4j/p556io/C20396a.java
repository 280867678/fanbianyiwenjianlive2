package org.dom4j.p556io;

import javax.xml.transform.sax.SAXResult;
import org.w3c.dom.Document;
import org.xml.sax.ContentHandler;
import org.xml.sax.ext.LexicalHandler;

/* renamed from: org.dom4j.io.a */
/* loaded from: classes.dex */
public class C20396a extends SAXResult {

    /* renamed from: a */
    private C20401c f62801a;

    public C20396a() {
        this(new C20401c());
    }

    public C20396a(C20401c cVar) {
        this.f62801a = cVar;
        super.setHandler(this.f62801a);
        super.setLexicalHandler(this.f62801a);
    }

    /* renamed from: a */
    public Document m6602a() {
        return this.f62801a.m6493a();
    }

    @Override // javax.xml.transform.sax.SAXResult
    public void setHandler(ContentHandler contentHandler) {
        if (contentHandler instanceof C20401c) {
            this.f62801a = (C20401c) contentHandler;
            super.setHandler(this.f62801a);
        }
    }

    @Override // javax.xml.transform.sax.SAXResult
    public void setLexicalHandler(LexicalHandler lexicalHandler) {
        if (lexicalHandler instanceof C20401c) {
            this.f62801a = (C20401c) lexicalHandler;
            super.setLexicalHandler(this.f62801a);
        }
    }
}
