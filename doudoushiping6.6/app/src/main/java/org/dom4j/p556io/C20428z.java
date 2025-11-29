package org.dom4j.p556io;

import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import javax.xml.transform.sax.SAXResult;
import org.xml.sax.ContentHandler;
import org.xml.sax.ext.LexicalHandler;

/* renamed from: org.dom4j.io.z */
/* loaded from: classes.dex */
public class C20428z extends SAXResult {

    /* renamed from: a */
    private C20397aa f62958a;

    public C20428z() {
        this(new C20397aa());
    }

    public C20428z(Writer writer) {
        this(new C20397aa(writer));
    }

    public C20428z(Writer writer, C20413m mVar) {
        this(new C20397aa(writer, mVar));
    }

    public C20428z(OutputStream outputStream) throws UnsupportedEncodingException {
        this(new C20397aa(outputStream));
    }

    public C20428z(OutputStream outputStream, C20413m mVar) throws UnsupportedEncodingException {
        this(new C20397aa(outputStream, mVar));
    }

    public C20428z(C20397aa aaVar) {
        super(aaVar);
        this.f62958a = aaVar;
        setLexicalHandler(aaVar);
    }

    /* renamed from: a */
    public C20397aa m6223a() {
        return this.f62958a;
    }

    /* renamed from: a */
    public void m6222a(C20397aa aaVar) {
        this.f62958a = aaVar;
        setHandler(this.f62958a);
        setLexicalHandler(this.f62958a);
    }

    @Override // javax.xml.transform.sax.SAXResult
    public ContentHandler getHandler() {
        return this.f62958a;
    }

    @Override // javax.xml.transform.sax.SAXResult
    public LexicalHandler getLexicalHandler() {
        return this.f62958a;
    }
}
