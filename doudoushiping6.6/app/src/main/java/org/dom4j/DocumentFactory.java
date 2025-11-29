package org.dom4j;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.PrintStream;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import org.dom4j.p553b.AbstractC20374d;
import org.dom4j.tree.C20461h;
import org.dom4j.tree.DefaultAttribute;
import org.dom4j.tree.DefaultCDATA;
import org.dom4j.tree.DefaultComment;
import org.dom4j.tree.DefaultDocument;
import org.dom4j.tree.DefaultDocumentType;
import org.dom4j.tree.DefaultElement;
import org.dom4j.tree.DefaultEntity;
import org.dom4j.tree.DefaultProcessingInstruction;
import org.dom4j.tree.DefaultText;
import org.dom4j.util.AbstractC20468f;
import org.dom4j.util.C20467e;
import org.dom4j.xpath.C20472a;
import org.dom4j.xpath.DefaultXPath;
import org.jaxen.VariableContext;

/* loaded from: classes.dex */
public class DocumentFactory implements Serializable {

    /* renamed from: a */
    private static AbstractC20468f<DocumentFactory> f62680a;
    protected transient C20461h cache;
    private Map<String, String> xpathNamespaceURIs;

    /* renamed from: a */
    private static AbstractC20468f<DocumentFactory> m6894a() {
        AbstractC20468f<DocumentFactory> fVar;
        String str = "org.dom4j.DocumentFactory";
        try {
            str = System.getProperty("org.dom4j.factory", str);
        } catch (Exception unused) {
        }
        try {
            fVar = (AbstractC20468f) Class.forName(System.getProperty("org.dom4j.DocumentFactory.singleton.strategy", "org.dom4j.util.SimpleSingleton")).newInstance();
        } catch (Exception unused2) {
            fVar = new C20467e<>();
        }
        fVar.mo6024a(str);
        return fVar;
    }

    public DocumentFactory() {
        init();
    }

    public static synchronized DocumentFactory getInstance() {
        DocumentFactory b;
        synchronized (DocumentFactory.class) {
            if (f62680a == null) {
                f62680a = m6894a();
            }
            b = f62680a.mo6023b();
        }
        return b;
    }

    public AbstractC20392f createDocument() {
        DefaultDocument defaultDocument = new DefaultDocument();
        defaultDocument.setDocumentFactory(this);
        return defaultDocument;
    }

    public AbstractC20392f createDocument(String str) {
        AbstractC20392f createDocument = createDocument();
        createDocument.setXMLEncoding(str);
        return createDocument;
    }

    public AbstractC20392f createDocument(AbstractC20395i iVar) {
        AbstractC20392f createDocument = createDocument();
        createDocument.setRootElement(iVar);
        return createDocument;
    }

    public AbstractC20394h createDocType(String str, String str2, String str3) {
        return new DefaultDocumentType(str, str2, str3);
    }

    public AbstractC20395i createElement(QName qName) {
        return new DefaultElement(qName);
    }

    public AbstractC20395i createElement(String str) {
        return createElement(createQName(str));
    }

    public AbstractC20395i createElement(String str, String str2) {
        return createElement(createQName(str, str2));
    }

    public AbstractC20362a createAttribute(AbstractC20395i iVar, QName qName, String str) {
        return new DefaultAttribute(qName, str);
    }

    public AbstractC20362a createAttribute(AbstractC20395i iVar, String str, String str2) {
        return createAttribute(iVar, createQName(str), str2);
    }

    public AbstractC20382c createCDATA(String str) {
        return new DefaultCDATA(str);
    }

    public AbstractC20391e createComment(String str) {
        return new DefaultComment(str);
    }

    public AbstractC20444p createText(String str) {
        if (str != null) {
            return new DefaultText(str);
        }
        throw new IllegalArgumentException("Adding text to an XML document must not be null");
    }

    public AbstractC20440l createEntity(String str, String str2) {
        return new DefaultEntity(str, str2);
    }

    public Namespace createNamespace(String str, String str2) {
        return Namespace.get(str, str2);
    }

    public AbstractC20443o createProcessingInstruction(String str, String str2) {
        return new DefaultProcessingInstruction(str, str2);
    }

    public AbstractC20443o createProcessingInstruction(String str, Map<String, String> map) {
        return new DefaultProcessingInstruction(str, map);
    }

    public QName createQName(String str, Namespace namespace) {
        return this.cache.m6073a(str, namespace);
    }

    public QName createQName(String str) {
        return this.cache.m6075a(str);
    }

    public QName createQName(String str, String str2, String str3) {
        return this.cache.m6073a(str, Namespace.get(str2, str3));
    }

    public QName createQName(String str, String str2) {
        return this.cache.m6074a(str, str2);
    }

    public AbstractC20447s createXPath(String str) throws InvalidXPathException {
        DefaultXPath defaultXPath = new DefaultXPath(str);
        Map<String, String> map = this.xpathNamespaceURIs;
        if (map != null) {
            defaultXPath.setNamespaceURIs(map);
        }
        return defaultXPath;
    }

    public AbstractC20447s createXPath(String str, VariableContext variableContext) {
        AbstractC20447s createXPath = createXPath(str);
        createXPath.setVariableContext(variableContext);
        return createXPath;
    }

    public AbstractC20442n createXPathFilter(String str, VariableContext variableContext) {
        AbstractC20447s createXPath = createXPath(str);
        createXPath.setVariableContext(variableContext);
        return createXPath;
    }

    public AbstractC20442n createXPathFilter(String str) {
        return createXPath(str);
    }

    public AbstractC20374d createPattern(String str) {
        return new C20472a(str);
    }

    public List<QName> getQNames() {
        return this.cache.m6076a();
    }

    public Map<String, String> getXPathNamespaceURIs() {
        return this.xpathNamespaceURIs;
    }

    public void setXPathNamespaceURIs(Map<String, String> map) {
        this.xpathNamespaceURIs = map;
    }

    protected static DocumentFactory createSingleton(String str) {
        try {
            return (DocumentFactory) Class.forName(str, true, DocumentFactory.class.getClassLoader()).newInstance();
        } catch (Throwable unused) {
            PrintStream printStream = System.out;
            printStream.println("WARNING: Cannot load DocumentFactory: " + str);
            return new DocumentFactory();
        }
    }

    protected QName intern(QName qName) {
        return this.cache.m6070a(qName);
    }

    protected C20461h createQNameCache() {
        return new C20461h(this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        init();
    }

    protected void init() {
        this.cache = createQNameCache();
    }
}
