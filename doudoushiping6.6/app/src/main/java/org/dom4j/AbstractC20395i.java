package org.dom4j;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: org.dom4j.i */
/* loaded from: classes.dex */
public interface AbstractC20395i extends AbstractC20368b {
    void add(Namespace namespace);

    void add(AbstractC20362a aVar);

    void add(AbstractC20382c cVar);

    void add(AbstractC20440l lVar);

    void add(AbstractC20444p pVar);

    AbstractC20395i addAttribute(String str, String str2);

    AbstractC20395i addAttribute(QName qName, String str);

    AbstractC20395i addCDATA(String str);

    AbstractC20395i addComment(String str);

    AbstractC20395i addEntity(String str, String str2);

    AbstractC20395i addNamespace(String str, String str2);

    AbstractC20395i addProcessingInstruction(String str, String str2);

    AbstractC20395i addProcessingInstruction(String str, Map<String, String> map);

    AbstractC20395i addText(String str);

    List<Namespace> additionalNamespaces();

    void appendAttributes(AbstractC20395i iVar);

    AbstractC20362a attribute(int i);

    AbstractC20362a attribute(String str);

    AbstractC20362a attribute(QName qName);

    int attributeCount();

    Iterator<AbstractC20362a> attributeIterator();

    String attributeValue(String str);

    String attributeValue(String str, String str2);

    String attributeValue(QName qName);

    String attributeValue(QName qName, String str);

    List<AbstractC20362a> attributes();

    AbstractC20395i createCopy();

    AbstractC20395i createCopy(String str);

    AbstractC20395i createCopy(QName qName);

    List<Namespace> declaredNamespaces();

    AbstractC20395i element(String str);

    AbstractC20395i element(QName qName);

    Iterator<AbstractC20395i> elementIterator();

    Iterator<AbstractC20395i> elementIterator(String str);

    Iterator<AbstractC20395i> elementIterator(QName qName);

    String elementText(String str);

    String elementText(QName qName);

    String elementTextTrim(String str);

    String elementTextTrim(QName qName);

    List<AbstractC20395i> elements();

    List<AbstractC20395i> elements(String str);

    List<AbstractC20395i> elements(QName qName);

    Object getData();

    Namespace getNamespace();

    Namespace getNamespaceForPrefix(String str);

    Namespace getNamespaceForURI(String str);

    String getNamespacePrefix();

    String getNamespaceURI();

    List<Namespace> getNamespacesForURI(String str);

    QName getQName();

    QName getQName(String str);

    String getQualifiedName();

    @Override // org.dom4j.AbstractC20441m
    String getStringValue();

    @Override // org.dom4j.AbstractC20441m
    String getText();

    String getTextTrim();

    AbstractC20441m getXPathResult(int i);

    boolean hasMixedContent();

    boolean isRootElement();

    boolean isTextOnly();

    boolean remove(Namespace namespace);

    boolean remove(AbstractC20362a aVar);

    boolean remove(AbstractC20382c cVar);

    boolean remove(AbstractC20440l lVar);

    boolean remove(AbstractC20444p pVar);

    void setAttributeValue(String str, String str2);

    void setAttributeValue(QName qName, String str);

    void setAttributes(List<AbstractC20362a> list);

    void setData(Object obj);

    void setQName(QName qName);
}
