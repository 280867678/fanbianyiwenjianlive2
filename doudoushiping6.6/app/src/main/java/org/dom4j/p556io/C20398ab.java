package org.dom4j.p556io;

import com.tomatolive.library.utils.ConstantUtils;
import java.io.BufferedReader;
import java.io.CharArrayReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.URL;
import org.dom4j.AbstractC20392f;
import org.dom4j.AbstractC20395i;
import org.dom4j.AbstractC20429j;
import org.dom4j.DocumentException;
import org.dom4j.DocumentFactory;
import org.dom4j.QName;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* renamed from: org.dom4j.io.ab */
/* loaded from: classes.dex */
public class C20398ab {

    /* renamed from: a */
    private DocumentFactory f62824a;

    /* renamed from: b */
    private XmlPullParser f62825b;

    /* renamed from: c */
    private XmlPullParserFactory f62826c;

    /* renamed from: d */
    private C20403e f62827d;

    public C20398ab() {
    }

    public C20398ab(DocumentFactory documentFactory) {
        this.f62824a = documentFactory;
    }

    /* renamed from: a */
    public AbstractC20392f m6541a(File file) throws DocumentException, IOException, XmlPullParserException {
        return m6537a(new BufferedReader(new FileReader(file)), file.getAbsolutePath());
    }

    /* renamed from: a */
    public AbstractC20392f m6534a(URL url) throws DocumentException, IOException, XmlPullParserException {
        return m6537a(m6527b(url.openStream()), url.toExternalForm());
    }

    /* renamed from: a */
    public AbstractC20392f m6536a(String str) throws DocumentException, IOException, XmlPullParserException {
        if (str.indexOf(58) >= 0) {
            return m6534a(new URL(str));
        }
        return m6541a(new File(str));
    }

    /* renamed from: a */
    public AbstractC20392f m6540a(InputStream inputStream) throws DocumentException, IOException, XmlPullParserException {
        return m6538a(m6527b(inputStream));
    }

    /* renamed from: a */
    public AbstractC20392f m6538a(Reader reader) throws DocumentException, IOException, XmlPullParserException {
        m6542a().setInput(reader);
        return m6524d();
    }

    /* renamed from: a */
    public AbstractC20392f m6529a(char[] cArr) throws DocumentException, IOException, XmlPullParserException {
        m6542a().setInput(new CharArrayReader(cArr));
        return m6524d();
    }

    /* renamed from: a */
    public AbstractC20392f m6539a(InputStream inputStream, String str) throws DocumentException, IOException, XmlPullParserException {
        return m6537a(m6527b(inputStream), str);
    }

    /* renamed from: a */
    public AbstractC20392f m6537a(Reader reader, String str) throws DocumentException, IOException, XmlPullParserException {
        AbstractC20392f a = m6538a(reader);
        a.setName(str);
        return a;
    }

    /* renamed from: a */
    public XmlPullParser m6542a() throws XmlPullParserException {
        if (this.f62825b == null) {
            this.f62825b = m6528b().newPullParser();
        }
        return this.f62825b;
    }

    /* renamed from: b */
    public XmlPullParserFactory m6528b() throws XmlPullParserException {
        if (this.f62826c == null) {
            this.f62826c = XmlPullParserFactory.newInstance();
        }
        this.f62826c.setNamespaceAware(true);
        return this.f62826c;
    }

    /* renamed from: a */
    public void m6530a(XmlPullParserFactory xmlPullParserFactory) {
        this.f62826c = xmlPullParserFactory;
    }

    /* renamed from: c */
    public DocumentFactory m6525c() {
        if (this.f62824a == null) {
            this.f62824a = DocumentFactory.getInstance();
        }
        return this.f62824a;
    }

    /* renamed from: a */
    public void m6533a(DocumentFactory documentFactory) {
        this.f62824a = documentFactory;
    }

    /* renamed from: a */
    public void m6535a(String str, AbstractC20429j jVar) {
        m6523e().m6452a(str, jVar);
    }

    /* renamed from: b */
    public void m6526b(String str) {
        m6523e().m6453a(str);
    }

    /* renamed from: a */
    public void m6531a(AbstractC20429j jVar) {
        m6523e().m6451a(jVar);
    }

    /* renamed from: d */
    protected AbstractC20392f m6524d() throws DocumentException, IOException, XmlPullParserException {
        QName qName;
        QName qName2;
        DocumentFactory c = m6525c();
        AbstractC20392f createDocument = c.createDocument();
        XmlPullParser a = m6542a();
        a.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
        AbstractC20395i iVar = null;
        while (true) {
            switch (a.nextToken()) {
                case 1:
                    return createDocument;
                case 2:
                    if (a.getPrefix() == null) {
                        qName = c.createQName(a.getName(), a.getNamespace());
                    } else {
                        qName = c.createQName(a.getName(), a.getPrefix(), a.getNamespace());
                    }
                    AbstractC20395i createElement = c.createElement(qName);
                    int namespaceCount = a.getNamespaceCount(a.getDepth());
                    for (int namespaceCount2 = a.getNamespaceCount(a.getDepth() - 1); namespaceCount2 < namespaceCount; namespaceCount2++) {
                        if (a.getNamespacePrefix(namespaceCount2) != null) {
                            createElement.addNamespace(a.getNamespacePrefix(namespaceCount2), a.getNamespaceUri(namespaceCount2));
                        }
                    }
                    for (int i = 0; i < a.getAttributeCount(); i++) {
                        if (a.getAttributePrefix(i) == null) {
                            qName2 = c.createQName(a.getAttributeName(i));
                        } else {
                            qName2 = c.createQName(a.getAttributeName(i), a.getAttributePrefix(i), a.getAttributeNamespace(i));
                        }
                        createElement.addAttribute(qName2, a.getAttributeValue(i));
                    }
                    if (iVar != null) {
                        iVar.add(createElement);
                    } else {
                        createDocument.add(createElement);
                    }
                    iVar = createElement;
                    break;
                case 3:
                    if (iVar != null) {
                        iVar = iVar.getParent();
                        break;
                    } else {
                        break;
                    }
                case 4:
                    String text = a.getText();
                    if (iVar != null) {
                        iVar.addText(text);
                        break;
                    } else {
                        throw new DocumentException("Cannot have text content outside of the root document");
                    }
                case 5:
                    if (iVar != null) {
                        iVar.addCDATA(a.getText());
                        break;
                    } else {
                        throw new DocumentException("Cannot have text content outside of the root document");
                    }
                case 8:
                    String text2 = a.getText();
                    int indexOf = text2.indexOf(ConstantUtils.PLACEHOLDER_STR_ONE);
                    if (indexOf >= 0) {
                        createDocument.addProcessingInstruction(text2.substring(0, indexOf), text2.substring(indexOf + 1));
                        break;
                    } else {
                        createDocument.addProcessingInstruction(text2, "");
                        break;
                    }
                case 9:
                    if (iVar != null) {
                        iVar.addComment(a.getText());
                        break;
                    } else {
                        createDocument.addComment(a.getText());
                        break;
                    }
            }
        }
    }

    /* renamed from: e */
    protected C20403e m6523e() {
        if (this.f62827d == null) {
            this.f62827d = new C20403e();
        }
        return this.f62827d;
    }

    /* renamed from: a */
    protected void m6532a(C20403e eVar) {
        this.f62827d = eVar;
    }

    /* renamed from: b */
    protected Reader m6527b(InputStream inputStream) throws IOException {
        return new BufferedReader(new InputStreamReader(inputStream));
    }
}
