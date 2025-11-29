package org.dom4j.p555c;

import java.util.ArrayList;
import java.util.Iterator;
import javax.xml.XMLConstants;
import org.dom4j.AbstractC20362a;
import org.dom4j.AbstractC20395i;
import org.dom4j.DocumentFactory;
import org.dom4j.QName;
import org.dom4j.tree.AbstractElement;
import org.gjt.xpp.XmlPullParserException;
import org.gjt.xpp.XmlStartTag;

/* renamed from: org.dom4j.c.a */
/* loaded from: classes.dex */
public class C20383a implements XmlStartTag {

    /* renamed from: a */
    private AbstractC20395i f62746a;

    /* renamed from: b */
    private DocumentFactory f62747b = DocumentFactory.getInstance();

    public C20383a() {
    }

    public C20383a(AbstractC20395i iVar) {
        this.f62746a = iVar;
    }

    /* renamed from: a */
    public void m6778a() {
        this.f62746a = null;
    }

    /* renamed from: b */
    public int m6770b() {
        AbstractC20395i iVar = this.f62746a;
        if (iVar != null) {
            return iVar.attributeCount();
        }
        return 0;
    }

    /* renamed from: a */
    public String m6777a(int i) {
        AbstractC20362a attribute;
        AbstractC20395i iVar = this.f62746a;
        if (iVar == null || (attribute = iVar.attribute(i)) == null) {
            return null;
        }
        return attribute.getNamespaceURI();
    }

    /* renamed from: b */
    public String m6769b(int i) {
        AbstractC20362a attribute;
        AbstractC20395i iVar = this.f62746a;
        if (iVar == null || (attribute = iVar.attribute(i)) == null) {
            return null;
        }
        return attribute.getName();
    }

    /* renamed from: c */
    public String m6767c(int i) {
        AbstractC20362a attribute;
        String namespacePrefix;
        AbstractC20395i iVar = this.f62746a;
        if (iVar == null || (attribute = iVar.attribute(i)) == null || (namespacePrefix = attribute.getNamespacePrefix()) == null || namespacePrefix.length() <= 0) {
            return null;
        }
        return namespacePrefix;
    }

    /* renamed from: d */
    public String m6765d(int i) {
        AbstractC20362a attribute;
        AbstractC20395i iVar = this.f62746a;
        if (iVar == null || (attribute = iVar.attribute(i)) == null) {
            return null;
        }
        return attribute.getQualifiedName();
    }

    /* renamed from: e */
    public String m6763e(int i) {
        AbstractC20362a attribute;
        AbstractC20395i iVar = this.f62746a;
        if (iVar == null || (attribute = iVar.attribute(i)) == null) {
            return null;
        }
        return attribute.getValue();
    }

    /* renamed from: a */
    public String m6776a(String str) {
        AbstractC20395i iVar = this.f62746a;
        if (iVar == null) {
            return null;
        }
        Iterator<AbstractC20362a> attributeIterator = iVar.attributeIterator();
        while (attributeIterator.hasNext()) {
            AbstractC20362a next = attributeIterator.next();
            if (str.equals(next.getQualifiedName())) {
                return next.getValue();
            }
        }
        return null;
    }

    /* renamed from: a */
    public String m6775a(String str, String str2) {
        AbstractC20395i iVar = this.f62746a;
        if (iVar == null) {
            return null;
        }
        Iterator<AbstractC20362a> attributeIterator = iVar.attributeIterator();
        while (attributeIterator.hasNext()) {
            AbstractC20362a next = attributeIterator.next();
            if (str.equals(next.getNamespaceURI()) && str2.equals(next.getName())) {
                return next.getValue();
            }
        }
        return null;
    }

    /* renamed from: f */
    public boolean m6761f(int i) {
        AbstractC20362a attribute;
        AbstractC20395i iVar = this.f62746a;
        if (iVar == null || (attribute = iVar.attribute(i)) == null) {
            return false;
        }
        return XMLConstants.XMLNS_ATTRIBUTE.equals(attribute.getNamespacePrefix());
    }

    /* renamed from: a */
    public void m6773a(String str, String str2, String str3, String str4) throws XmlPullParserException {
        this.f62746a.addAttribute(QName.get(str3, str), str4);
    }

    /* renamed from: a */
    public void m6772a(String str, String str2, String str3, String str4, boolean z) throws XmlPullParserException {
        if (z) {
            int indexOf = str3.indexOf(58);
            this.f62746a.addNamespace(indexOf > 0 ? str3.substring(0, indexOf) : "", str);
            return;
        }
        this.f62746a.addAttribute(QName.get(str3, str), str4);
    }

    /* renamed from: g */
    public void m6759g(int i) throws XmlPullParserException {
        AbstractC20395i iVar = this.f62746a;
        if (iVar instanceof AbstractElement) {
            ((AbstractElement) iVar).ensureAttributesCapacity(i);
        }
    }

    /* renamed from: c */
    public void m6768c() throws XmlPullParserException {
        AbstractC20395i iVar = this.f62746a;
        if (iVar != null) {
            iVar.setAttributes(new ArrayList());
        }
    }

    /* renamed from: d */
    public String m6766d() {
        return this.f62746a.getName();
    }

    /* renamed from: e */
    public String m6764e() {
        return this.f62746a.getNamespaceURI();
    }

    /* renamed from: f */
    public String m6762f() {
        return this.f62746a.getNamespacePrefix();
    }

    /* renamed from: g */
    public String m6760g() {
        return this.f62746a.getQualifiedName();
    }

    /* renamed from: a */
    public void m6774a(String str, String str2, String str3) {
        this.f62746a = this.f62747b.createElement(str3, str);
    }

    /* renamed from: h */
    public void m6758h() {
        this.f62746a = null;
    }

    /* renamed from: i */
    public DocumentFactory m6757i() {
        return this.f62747b;
    }

    /* renamed from: a */
    public void m6771a(DocumentFactory documentFactory) {
        this.f62747b = documentFactory;
    }

    /* renamed from: j */
    public AbstractC20395i m6756j() {
        return this.f62746a;
    }
}
