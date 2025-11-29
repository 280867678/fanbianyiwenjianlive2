package org.dom4j.util;

import java.util.Map;
import org.dom4j.AbstractC20362a;
import org.dom4j.AbstractC20382c;
import org.dom4j.AbstractC20391e;
import org.dom4j.AbstractC20392f;
import org.dom4j.AbstractC20394h;
import org.dom4j.AbstractC20395i;
import org.dom4j.AbstractC20440l;
import org.dom4j.AbstractC20442n;
import org.dom4j.AbstractC20443o;
import org.dom4j.AbstractC20444p;
import org.dom4j.AbstractC20447s;
import org.dom4j.DocumentFactory;
import org.dom4j.Namespace;
import org.dom4j.QName;
import org.dom4j.p553b.AbstractC20374d;
import org.jaxen.VariableContext;

/* renamed from: org.dom4j.util.d */
/* loaded from: classes.dex */
public abstract class AbstractC20466d {

    /* renamed from: a */
    private DocumentFactory f63029a;

    public AbstractC20466d() {
        this.f63029a = DocumentFactory.getInstance();
    }

    public AbstractC20466d(DocumentFactory documentFactory) {
        this.f63029a = documentFactory;
    }

    /* renamed from: a */
    public AbstractC20392f m6050a() {
        return this.f63029a.createDocument();
    }

    /* renamed from: a */
    public AbstractC20392f m6041a(AbstractC20395i iVar) {
        return this.f63029a.createDocument(iVar);
    }

    /* renamed from: a */
    public AbstractC20394h m6047a(String str, String str2, String str3) {
        return this.f63029a.createDocType(str, str2, str3);
    }

    /* renamed from: a */
    public AbstractC20395i m6042a(QName qName) {
        return this.f63029a.createElement(qName);
    }

    /* renamed from: a */
    public AbstractC20395i m6049a(String str) {
        return this.f63029a.createElement(str);
    }

    /* renamed from: a */
    public AbstractC20362a m6039a(AbstractC20395i iVar, QName qName, String str) {
        return this.f63029a.createAttribute(iVar, qName, str);
    }

    /* renamed from: a */
    public AbstractC20362a m6040a(AbstractC20395i iVar, String str, String str2) {
        return this.f63029a.createAttribute(iVar, str, str2);
    }

    /* renamed from: b */
    public AbstractC20382c m6037b(String str) {
        return this.f63029a.createCDATA(str);
    }

    /* renamed from: c */
    public AbstractC20391e m6033c(String str) {
        return this.f63029a.createComment(str);
    }

    /* renamed from: d */
    public AbstractC20444p m6031d(String str) {
        return this.f63029a.createText(str);
    }

    /* renamed from: a */
    public AbstractC20440l m6048a(String str, String str2) {
        return this.f63029a.createEntity(str, str2);
    }

    /* renamed from: b */
    public Namespace m6036b(String str, String str2) {
        return this.f63029a.createNamespace(str, str2);
    }

    /* renamed from: c */
    public AbstractC20443o m6032c(String str, String str2) {
        return this.f63029a.createProcessingInstruction(str, str2);
    }

    /* renamed from: a */
    public AbstractC20443o m6046a(String str, Map<String, String> map) {
        return this.f63029a.createProcessingInstruction(str, map);
    }

    /* renamed from: a */
    public QName m6045a(String str, Namespace namespace) {
        return this.f63029a.createQName(str, namespace);
    }

    /* renamed from: e */
    public QName m6029e(String str) {
        return this.f63029a.createQName(str);
    }

    /* renamed from: b */
    public QName m6035b(String str, String str2, String str3) {
        return this.f63029a.createQName(str, str2, str3);
    }

    /* renamed from: d */
    public QName m6030d(String str, String str2) {
        return this.f63029a.createQName(str, str2);
    }

    /* renamed from: f */
    public AbstractC20447s m6028f(String str) {
        return this.f63029a.createXPath(str);
    }

    /* renamed from: a */
    public AbstractC20447s m6044a(String str, VariableContext variableContext) {
        return this.f63029a.createXPath(str, variableContext);
    }

    /* renamed from: b */
    public AbstractC20442n m6034b(String str, VariableContext variableContext) {
        return this.f63029a.createXPathFilter(str, variableContext);
    }

    /* renamed from: g */
    public AbstractC20442n m6027g(String str) {
        return this.f63029a.createXPathFilter(str);
    }

    /* renamed from: h */
    public AbstractC20374d m6026h(String str) {
        return this.f63029a.createPattern(str);
    }

    /* renamed from: b */
    protected DocumentFactory m6038b() {
        return this.f63029a;
    }

    /* renamed from: a */
    protected void m6043a(DocumentFactory documentFactory) {
        if (documentFactory == null) {
            documentFactory = DocumentFactory.getInstance();
        }
        this.f63029a = documentFactory;
    }
}
