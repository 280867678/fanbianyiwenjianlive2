package org.dom4j.tree;

import com.xiaomi.mipush.sdk.C16737c;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.xml.XMLConstants;
import org.dom4j.AbstractC20362a;
import org.dom4j.AbstractC20382c;
import org.dom4j.AbstractC20384d;
import org.dom4j.AbstractC20391e;
import org.dom4j.AbstractC20392f;
import org.dom4j.AbstractC20395i;
import org.dom4j.AbstractC20440l;
import org.dom4j.AbstractC20441m;
import org.dom4j.AbstractC20443o;
import org.dom4j.AbstractC20444p;
import org.dom4j.AbstractC20445q;
import org.dom4j.DocumentFactory;
import org.dom4j.IllegalAddException;
import org.dom4j.Namespace;
import org.dom4j.QName;
import org.dom4j.p556io.C20397aa;
import org.dom4j.p556io.C20413m;
import org.xml.sax.Attributes;

/* loaded from: classes.dex */
public abstract class AbstractElement extends AbstractBranch implements AbstractC20395i {
    protected static final boolean USE_STRINGVALUE_SEPARATOR = false;
    protected static final boolean VERBOSE_TOSTRING = false;

    /* renamed from: n */
    private static final DocumentFactory f63003n = DocumentFactory.getInstance();

    protected abstract List<AbstractC20362a> attributeList();

    protected abstract List<AbstractC20362a> attributeList(int i);

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public short getNodeType() {
        return (short) 1;
    }

    public void setData(Object obj) {
    }

    @Override // org.dom4j.AbstractC20395i
    public boolean isRootElement() {
        AbstractC20392f document = getDocument();
        return document != null && document.getRootElement() == this;
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public void setName(String str) {
        setQName(getDocumentFactory().createQName(str));
    }

    public void setNamespace(Namespace namespace) {
        setQName(getDocumentFactory().createQName(getName(), namespace));
    }

    public String getXPathNameStep() {
        String namespaceURI = getNamespaceURI();
        if (namespaceURI == null || namespaceURI.length() == 0) {
            return getName();
        }
        String namespacePrefix = getNamespacePrefix();
        if (namespacePrefix != null && namespacePrefix.length() != 0) {
            return getQualifiedName();
        }
        return "*[name()='" + getName() + "']";
    }

    @Override // org.dom4j.AbstractC20441m
    public String getPath(AbstractC20395i iVar) {
        if (this == iVar) {
            return ".";
        }
        AbstractC20395i parent = getParent();
        if (parent == null) {
            return "/" + getXPathNameStep();
        } else if (parent == iVar) {
            return getXPathNameStep();
        } else {
            return parent.getPath(iVar) + "/" + getXPathNameStep();
        }
    }

    @Override // org.dom4j.AbstractC20441m
    public String getUniquePath(AbstractC20395i iVar) {
        int indexOf;
        AbstractC20395i parent = getParent();
        if (parent == null) {
            return "/" + getXPathNameStep();
        }
        StringBuilder sb = new StringBuilder();
        if (parent != iVar) {
            sb.append(parent.getUniquePath(iVar));
            sb.append("/");
        }
        sb.append(getXPathNameStep());
        List<AbstractC20395i> elements = parent.elements(getQName());
        if (elements.size() > 1 && (indexOf = elements.indexOf(this)) >= 0) {
            sb.append("[");
            sb.append(Integer.toString(indexOf + 1));
            sb.append("]");
        }
        return sb.toString();
    }

    @Override // org.dom4j.AbstractC20441m
    public String asXML() {
        try {
            StringWriter stringWriter = new StringWriter();
            C20397aa aaVar = new C20397aa(stringWriter, new C20413m());
            aaVar.m6576b((AbstractC20395i) this);
            aaVar.m6563f();
            return stringWriter.toString();
        } catch (IOException e) {
            throw new RuntimeException("IOException while generating textual representation: " + e.getMessage());
        }
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public void write(Writer writer) throws IOException {
        new C20397aa(writer, new C20413m()).m6576b((AbstractC20395i) this);
    }

    @Override // org.dom4j.AbstractC20441m
    public void accept(AbstractC20445q qVar) {
        qVar.mo6148a(this);
        int attributeCount = attributeCount();
        for (int i = 0; i < attributeCount; i++) {
            qVar.mo6153a(attribute(i));
        }
        int nodeCount = nodeCount();
        for (int i2 = 0; i2 < nodeCount; i2++) {
            node(i2).accept(qVar);
        }
    }

    public String toString() {
        String namespaceURI = getNamespaceURI();
        if (namespaceURI == null || namespaceURI.length() <= 0) {
            return super.toString() + " [Element: <" + getQualifiedName() + " attributes: " + attributeList() + "/>]";
        }
        return super.toString() + " [Element: <" + getQualifiedName() + " uri: " + namespaceURI + " attributes: " + attributeList() + "/>]";
    }

    @Override // org.dom4j.AbstractC20395i
    public Namespace getNamespace() {
        return getQName().getNamespace();
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public String getName() {
        return getQName().getName();
    }

    @Override // org.dom4j.AbstractC20395i
    public String getNamespacePrefix() {
        return getQName().getNamespacePrefix();
    }

    public String getNamespaceURI() {
        return getQName().getNamespaceURI();
    }

    @Override // org.dom4j.AbstractC20395i
    public String getQualifiedName() {
        return getQName().getQualifiedName();
    }

    public Object getData() {
        return getText();
    }

    @Override // org.dom4j.tree.AbstractBranch, org.dom4j.AbstractC20368b
    public AbstractC20441m node(int i) {
        AbstractC20441m mVar;
        if (i >= 0) {
            List<AbstractC20441m> contentList = contentList();
            if (i < contentList.size() && (mVar = contentList.get(i)) != null) {
                return mVar;
            }
        }
        return null;
    }

    @Override // org.dom4j.tree.AbstractBranch, org.dom4j.AbstractC20368b
    public int indexOf(AbstractC20441m mVar) {
        return contentList().indexOf(mVar);
    }

    @Override // org.dom4j.tree.AbstractBranch, org.dom4j.AbstractC20368b
    public int nodeCount() {
        return contentList().size();
    }

    @Override // org.dom4j.tree.AbstractBranch, org.dom4j.AbstractC20368b
    public Iterator<AbstractC20441m> nodeIterator() {
        return contentList().iterator();
    }

    @Override // org.dom4j.AbstractC20395i
    public AbstractC20395i element(String str) {
        for (AbstractC20441m mVar : contentList()) {
            if (mVar instanceof AbstractC20395i) {
                AbstractC20395i iVar = (AbstractC20395i) mVar;
                if (str.equals(iVar.getName())) {
                    return iVar;
                }
            }
        }
        return null;
    }

    @Override // org.dom4j.AbstractC20395i
    public AbstractC20395i element(QName qName) {
        for (AbstractC20441m mVar : contentList()) {
            if (mVar instanceof AbstractC20395i) {
                AbstractC20395i iVar = (AbstractC20395i) mVar;
                if (qName.equals(iVar.getQName())) {
                    return iVar;
                }
            }
        }
        return null;
    }

    public AbstractC20395i element(String str, Namespace namespace) {
        return element(getDocumentFactory().createQName(str, namespace));
    }

    @Override // org.dom4j.AbstractC20395i
    public List<AbstractC20395i> elements() {
        BackedList createResultList = createResultList();
        for (AbstractC20441m mVar : contentList()) {
            if (mVar instanceof AbstractC20395i) {
                createResultList.addLocal((AbstractC20395i) mVar);
            }
        }
        return createResultList;
    }

    @Override // org.dom4j.AbstractC20395i
    public List<AbstractC20395i> elements(String str) {
        BackedList createResultList = createResultList();
        for (AbstractC20441m mVar : contentList()) {
            if (mVar instanceof AbstractC20395i) {
                AbstractC20395i iVar = (AbstractC20395i) mVar;
                if (str.equals(iVar.getName())) {
                    createResultList.addLocal(iVar);
                }
            }
        }
        return createResultList;
    }

    @Override // org.dom4j.AbstractC20395i
    public List<AbstractC20395i> elements(QName qName) {
        BackedList createResultList = createResultList();
        for (AbstractC20441m mVar : contentList()) {
            if (mVar instanceof AbstractC20395i) {
                AbstractC20395i iVar = (AbstractC20395i) mVar;
                if (qName.equals(iVar.getQName())) {
                    createResultList.addLocal(iVar);
                }
            }
        }
        return createResultList;
    }

    public List<AbstractC20395i> elements(String str, Namespace namespace) {
        return elements(getDocumentFactory().createQName(str, namespace));
    }

    @Override // org.dom4j.AbstractC20395i
    public Iterator<AbstractC20395i> elementIterator() {
        return elements().iterator();
    }

    @Override // org.dom4j.AbstractC20395i
    public Iterator<AbstractC20395i> elementIterator(String str) {
        return elements(str).iterator();
    }

    @Override // org.dom4j.AbstractC20395i
    public Iterator<AbstractC20395i> elementIterator(QName qName) {
        return elements(qName).iterator();
    }

    public Iterator<AbstractC20395i> elementIterator(String str, Namespace namespace) {
        return elementIterator(getDocumentFactory().createQName(str, namespace));
    }

    @Override // org.dom4j.AbstractC20395i
    public List<AbstractC20362a> attributes() {
        return new C20454a(this, attributeList());
    }

    @Override // org.dom4j.AbstractC20395i
    public Iterator<AbstractC20362a> attributeIterator() {
        return attributeList().iterator();
    }

    @Override // org.dom4j.AbstractC20395i
    public AbstractC20362a attribute(int i) {
        return attributeList().get(i);
    }

    @Override // org.dom4j.AbstractC20395i
    public int attributeCount() {
        return attributeList().size();
    }

    public AbstractC20362a attribute(String str) {
        for (AbstractC20362a aVar : attributeList()) {
            if (str.equals(aVar.getName())) {
                return aVar;
            }
        }
        return null;
    }

    public AbstractC20362a attribute(QName qName) {
        for (AbstractC20362a aVar : attributeList()) {
            if (qName.equals(aVar.getQName())) {
                return aVar;
            }
        }
        return null;
    }

    public AbstractC20362a attribute(String str, Namespace namespace) {
        return attribute(getDocumentFactory().createQName(str, namespace));
    }

    public void setAttributes(Attributes attributes, C20460g gVar, boolean z) {
        int length = attributes.getLength();
        if (length > 0) {
            DocumentFactory documentFactory = getDocumentFactory();
            if (length == 1) {
                String qName = attributes.getQName(0);
                if (z || !qName.startsWith(XMLConstants.XMLNS_ATTRIBUTE)) {
                    String uri = attributes.getURI(0);
                    String localName = attributes.getLocalName(0);
                    add(documentFactory.createAttribute(this, gVar.m6085b(uri, localName, qName), attributes.getValue(0)));
                    return;
                }
                return;
            }
            List<AbstractC20362a> attributeList = attributeList(length);
            attributeList.clear();
            for (int i = 0; i < length; i++) {
                String qName2 = attributes.getQName(i);
                if (z || !qName2.startsWith(XMLConstants.XMLNS_ATTRIBUTE)) {
                    String uri2 = attributes.getURI(i);
                    String localName2 = attributes.getLocalName(i);
                    AbstractC20362a createAttribute = documentFactory.createAttribute(this, gVar.m6085b(uri2, localName2, qName2), attributes.getValue(i));
                    attributeList.add(createAttribute);
                    childAdded(createAttribute);
                }
            }
        }
    }

    @Override // org.dom4j.AbstractC20395i
    public String attributeValue(String str) {
        AbstractC20362a attribute = attribute(str);
        if (attribute == null) {
            return null;
        }
        return attribute.getValue();
    }

    @Override // org.dom4j.AbstractC20395i
    public String attributeValue(QName qName) {
        AbstractC20362a attribute = attribute(qName);
        if (attribute == null) {
            return null;
        }
        return attribute.getValue();
    }

    @Override // org.dom4j.AbstractC20395i
    public String attributeValue(String str, String str2) {
        String attributeValue = attributeValue(str);
        return attributeValue != null ? attributeValue : str2;
    }

    @Override // org.dom4j.AbstractC20395i
    public String attributeValue(QName qName, String str) {
        String attributeValue = attributeValue(qName);
        return attributeValue != null ? attributeValue : str;
    }

    @Override // org.dom4j.AbstractC20395i
    public void setAttributeValue(String str, String str2) {
        addAttribute(str, str2);
    }

    @Override // org.dom4j.AbstractC20395i
    public void setAttributeValue(QName qName, String str) {
        addAttribute(qName, str);
    }

    @Override // org.dom4j.AbstractC20395i
    public void add(AbstractC20362a aVar) {
        if (aVar.getParent() != null) {
            throw new IllegalAddException((AbstractC20395i) this, (AbstractC20441m) aVar, "The Attribute already has an existing parent \"" + aVar.getParent().getQualifiedName() + "\"");
        } else if (aVar.getValue() == null) {
            AbstractC20362a attribute = attribute(aVar.getQName());
            if (attribute != null) {
                remove(attribute);
            }
        } else {
            attributeList().add(aVar);
            childAdded(aVar);
        }
    }

    @Override // org.dom4j.AbstractC20395i
    public boolean remove(AbstractC20362a aVar) {
        List<AbstractC20362a> attributeList = attributeList();
        boolean remove = attributeList.remove(aVar);
        if (remove) {
            childRemoved(aVar);
            return remove;
        }
        AbstractC20362a attribute = attribute(aVar.getQName());
        if (attribute == null) {
            return remove;
        }
        attributeList.remove(attribute);
        return true;
    }

    @Override // org.dom4j.AbstractC20368b
    public List<AbstractC20443o> processingInstructions() {
        BackedList createResultList = createResultList();
        for (AbstractC20441m mVar : contentList()) {
            if (mVar instanceof AbstractC20443o) {
                createResultList.addLocal((AbstractC20443o) mVar);
            }
        }
        return createResultList;
    }

    @Override // org.dom4j.AbstractC20368b
    public List<AbstractC20443o> processingInstructions(String str) {
        BackedList createResultList = createResultList();
        for (AbstractC20441m mVar : contentList()) {
            if (mVar instanceof AbstractC20443o) {
                AbstractC20443o oVar = (AbstractC20443o) mVar;
                if (str.equals(oVar.getName())) {
                    createResultList.addLocal(oVar);
                }
            }
        }
        return createResultList;
    }

    @Override // org.dom4j.AbstractC20368b
    public AbstractC20443o processingInstruction(String str) {
        for (AbstractC20441m mVar : contentList()) {
            if (mVar instanceof AbstractC20443o) {
                AbstractC20443o oVar = (AbstractC20443o) mVar;
                if (str.equals(oVar.getName())) {
                    return oVar;
                }
            }
        }
        return null;
    }

    @Override // org.dom4j.AbstractC20368b
    public boolean removeProcessingInstruction(String str) {
        Iterator<AbstractC20441m> it2 = contentList().iterator();
        while (it2.hasNext()) {
            AbstractC20441m next = it2.next();
            if ((next instanceof AbstractC20443o) && str.equals(((AbstractC20443o) next).getName())) {
                it2.remove();
                return true;
            }
        }
        return false;
    }

    @Override // org.dom4j.AbstractC20395i
    public AbstractC20441m getXPathResult(int i) {
        AbstractC20441m node = node(i);
        return (node == null || node.supportsParent()) ? node : node.asXPathResult(this);
    }

    public AbstractC20395i addAttribute(String str, String str2) {
        AbstractC20362a attribute = attribute(str);
        if (str2 != null) {
            if (attribute == null) {
                add(getDocumentFactory().createAttribute(this, str, str2));
            } else if (attribute.isReadOnly()) {
                remove(attribute);
                add(getDocumentFactory().createAttribute(this, str, str2));
            } else {
                attribute.setValue(str2);
            }
        } else if (attribute != null) {
            remove(attribute);
        }
        return this;
    }

    public AbstractC20395i addAttribute(QName qName, String str) {
        AbstractC20362a attribute = attribute(qName);
        if (str != null) {
            if (attribute == null) {
                add(getDocumentFactory().createAttribute(this, qName, str));
            } else if (attribute.isReadOnly()) {
                remove(attribute);
                add(getDocumentFactory().createAttribute(this, qName, str));
            } else {
                attribute.setValue(str);
            }
        } else if (attribute != null) {
            remove(attribute);
        }
        return this;
    }

    @Override // org.dom4j.AbstractC20395i
    public AbstractC20395i addCDATA(String str) {
        addNewNode(getDocumentFactory().createCDATA(str));
        return this;
    }

    @Override // org.dom4j.AbstractC20395i
    public AbstractC20395i addComment(String str) {
        addNewNode(getDocumentFactory().createComment(str));
        return this;
    }

    @Override // org.dom4j.tree.AbstractBranch, org.dom4j.AbstractC20368b
    public AbstractC20395i addElement(String str) {
        Namespace namespace;
        String str2;
        AbstractC20395i iVar;
        DocumentFactory documentFactory = getDocumentFactory();
        int indexOf = str.indexOf(C16737c.f52579I);
        if (indexOf > 0) {
            String substring = str.substring(0, indexOf);
            str2 = str.substring(indexOf + 1);
            namespace = getNamespaceForPrefix(substring);
            if (namespace == null) {
                throw new IllegalAddException("No such namespace prefix: " + substring + " is in scope on: " + this + " so cannot add element: " + str);
            }
        } else {
            namespace = getNamespaceForPrefix("");
            str2 = str;
        }
        if (namespace != null) {
            iVar = documentFactory.createElement(documentFactory.createQName(str2, namespace));
        } else {
            iVar = documentFactory.createElement(str);
        }
        addNewNode(iVar);
        return iVar;
    }

    @Override // org.dom4j.AbstractC20395i
    public AbstractC20395i addEntity(String str, String str2) {
        addNewNode(getDocumentFactory().createEntity(str, str2));
        return this;
    }

    @Override // org.dom4j.AbstractC20395i
    public AbstractC20395i addNamespace(String str, String str2) {
        addNewNode(getDocumentFactory().createNamespace(str, str2));
        return this;
    }

    @Override // org.dom4j.AbstractC20395i
    public AbstractC20395i addProcessingInstruction(String str, String str2) {
        addNewNode(getDocumentFactory().createProcessingInstruction(str, str2));
        return this;
    }

    @Override // org.dom4j.AbstractC20395i
    public AbstractC20395i addProcessingInstruction(String str, Map<String, String> map) {
        addNewNode(getDocumentFactory().createProcessingInstruction(str, map));
        return this;
    }

    public AbstractC20395i addText(String str) {
        addNewNode(getDocumentFactory().createText(str));
        return this;
    }

    @Override // org.dom4j.tree.AbstractBranch, org.dom4j.AbstractC20368b
    public void add(AbstractC20441m mVar) {
        short nodeType = mVar.getNodeType();
        if (nodeType == 1) {
            add((AbstractC20395i) mVar);
        } else if (nodeType == 2) {
            add((AbstractC20362a) mVar);
        } else if (nodeType == 3) {
            add((AbstractC20444p) mVar);
        } else if (nodeType == 4) {
            add((AbstractC20382c) mVar);
        } else if (nodeType == 5) {
            add((AbstractC20440l) mVar);
        } else if (nodeType == 7) {
            add((AbstractC20443o) mVar);
        } else if (nodeType == 8) {
            add((AbstractC20391e) mVar);
        } else if (nodeType != 13) {
            invalidNodeTypeAddException(mVar);
        } else {
            add((Namespace) mVar);
        }
    }

    @Override // org.dom4j.tree.AbstractBranch, org.dom4j.AbstractC20368b
    public boolean remove(AbstractC20441m mVar) {
        short nodeType = mVar.getNodeType();
        if (nodeType == 1) {
            return remove((AbstractC20395i) mVar);
        }
        if (nodeType == 2) {
            return remove((AbstractC20362a) mVar);
        }
        if (nodeType == 3) {
            return remove((AbstractC20444p) mVar);
        }
        if (nodeType == 4) {
            return remove((AbstractC20382c) mVar);
        }
        if (nodeType == 5) {
            return remove((AbstractC20440l) mVar);
        }
        if (nodeType == 7) {
            return remove((AbstractC20443o) mVar);
        }
        if (nodeType == 8) {
            return remove((AbstractC20391e) mVar);
        }
        if (nodeType != 13) {
            return false;
        }
        return remove((Namespace) mVar);
    }

    @Override // org.dom4j.AbstractC20395i
    public void add(AbstractC20382c cVar) {
        addNode(cVar);
    }

    @Override // org.dom4j.tree.AbstractBranch, org.dom4j.AbstractC20368b
    public void add(AbstractC20391e eVar) {
        addNode(eVar);
    }

    @Override // org.dom4j.tree.AbstractBranch, org.dom4j.AbstractC20368b
    public void add(AbstractC20395i iVar) {
        addNode(iVar);
    }

    @Override // org.dom4j.AbstractC20395i
    public void add(AbstractC20440l lVar) {
        addNode(lVar);
    }

    @Override // org.dom4j.AbstractC20395i
    public void add(Namespace namespace) {
        addNode(namespace);
    }

    @Override // org.dom4j.tree.AbstractBranch, org.dom4j.AbstractC20368b
    public void add(AbstractC20443o oVar) {
        addNode(oVar);
    }

    @Override // org.dom4j.AbstractC20395i
    public void add(AbstractC20444p pVar) {
        addNode(pVar);
    }

    @Override // org.dom4j.AbstractC20395i
    public boolean remove(AbstractC20382c cVar) {
        return removeNode(cVar);
    }

    @Override // org.dom4j.tree.AbstractBranch, org.dom4j.AbstractC20368b
    public boolean remove(AbstractC20391e eVar) {
        return removeNode(eVar);
    }

    @Override // org.dom4j.tree.AbstractBranch, org.dom4j.AbstractC20368b
    public boolean remove(AbstractC20395i iVar) {
        return removeNode(iVar);
    }

    @Override // org.dom4j.AbstractC20395i
    public boolean remove(AbstractC20440l lVar) {
        return removeNode(lVar);
    }

    @Override // org.dom4j.AbstractC20395i
    public boolean remove(Namespace namespace) {
        return removeNode(namespace);
    }

    @Override // org.dom4j.tree.AbstractBranch, org.dom4j.AbstractC20368b
    public boolean remove(AbstractC20443o oVar) {
        return removeNode(oVar);
    }

    @Override // org.dom4j.AbstractC20395i
    public boolean remove(AbstractC20444p pVar) {
        return removeNode(pVar);
    }

    @Override // org.dom4j.AbstractC20395i
    public boolean hasMixedContent() {
        List<AbstractC20441m> contentList = contentList();
        if (contentList != null && !contentList.isEmpty() && contentList.size() >= 2) {
            Class<?> cls = null;
            for (AbstractC20441m mVar : contentList) {
                Class<?> cls2 = mVar.getClass();
                if (cls2 != cls) {
                    if (cls != null) {
                        return true;
                    }
                    cls = cls2;
                }
            }
        }
        return false;
    }

    @Override // org.dom4j.AbstractC20395i
    public boolean isTextOnly() {
        List<AbstractC20441m> contentList = contentList();
        if (contentList != null && !contentList.isEmpty()) {
            for (AbstractC20441m mVar : contentList) {
                if (!(mVar instanceof AbstractC20384d)) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public void setText(String str) {
        List<AbstractC20441m> contentList = contentList();
        if (contentList != null) {
            Iterator<AbstractC20441m> it2 = contentList.iterator();
            while (it2.hasNext()) {
                short nodeType = it2.next().getNodeType();
                if (nodeType == 3 || nodeType == 4 || nodeType == 5) {
                    it2.remove();
                }
            }
        }
        addText(str);
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public String getStringValue() {
        List<AbstractC20441m> contentList = contentList();
        int size = contentList.size();
        if (size <= 0) {
            return "";
        }
        if (size == 1) {
            return getContentAsStringValue(contentList.get(0));
        }
        StringBuilder sb = new StringBuilder();
        for (AbstractC20441m mVar : contentList) {
            String contentAsStringValue = getContentAsStringValue(mVar);
            if (contentAsStringValue.length() > 0) {
                sb.append(contentAsStringValue);
            }
        }
        return sb.toString();
    }

    @Override // org.dom4j.AbstractC20368b
    public void normalize() {
        List<AbstractC20441m> contentList = contentList();
        AbstractC20444p pVar = null;
        int i = 0;
        while (true) {
            while (i < contentList.size()) {
                AbstractC20441m mVar = contentList.get(i);
                if (mVar instanceof AbstractC20444p) {
                    AbstractC20444p pVar2 = (AbstractC20444p) mVar;
                    if (pVar != null) {
                        pVar.appendText(pVar2.getText());
                        remove(pVar2);
                    } else {
                        String text = pVar2.getText();
                        if (text == null || text.length() <= 0) {
                            remove(pVar2);
                        } else {
                            i++;
                            pVar = pVar2;
                        }
                    }
                } else {
                    if (mVar instanceof AbstractC20395i) {
                        ((AbstractC20395i) mVar).normalize();
                    }
                    i++;
                }
            }
            return;
        }
    }

    @Override // org.dom4j.AbstractC20395i
    public String elementText(String str) {
        AbstractC20395i element = element(str);
        if (element != null) {
            return element.getText();
        }
        return null;
    }

    @Override // org.dom4j.AbstractC20395i
    public String elementText(QName qName) {
        AbstractC20395i element = element(qName);
        if (element != null) {
            return element.getText();
        }
        return null;
    }

    @Override // org.dom4j.AbstractC20395i
    public String elementTextTrim(String str) {
        AbstractC20395i element = element(str);
        if (element != null) {
            return element.getTextTrim();
        }
        return null;
    }

    @Override // org.dom4j.AbstractC20395i
    public String elementTextTrim(QName qName) {
        AbstractC20395i element = element(qName);
        if (element != null) {
            return element.getTextTrim();
        }
        return null;
    }

    @Override // org.dom4j.AbstractC20395i
    public void appendAttributes(AbstractC20395i iVar) {
        int attributeCount = iVar.attributeCount();
        for (int i = 0; i < attributeCount; i++) {
            AbstractC20362a attribute = iVar.attribute(i);
            if (attribute.supportsParent()) {
                addAttribute(attribute.getQName(), attribute.getValue());
            } else {
                add(attribute);
            }
        }
    }

    @Override // org.dom4j.AbstractC20395i
    public AbstractC20395i createCopy() {
        AbstractC20395i createElement = createElement(getQName());
        createElement.appendAttributes(this);
        createElement.appendContent(this);
        return createElement;
    }

    @Override // org.dom4j.AbstractC20395i
    public AbstractC20395i createCopy(String str) {
        AbstractC20395i createElement = createElement(str);
        createElement.appendAttributes(this);
        createElement.appendContent(this);
        return createElement;
    }

    @Override // org.dom4j.AbstractC20395i
    public AbstractC20395i createCopy(QName qName) {
        AbstractC20395i createElement = createElement(qName);
        createElement.appendAttributes(this);
        createElement.appendContent(this);
        return createElement;
    }

    @Override // org.dom4j.AbstractC20395i
    public QName getQName(String str) {
        String str2;
        int indexOf = str.indexOf(C16737c.f52579I);
        if (indexOf > 0) {
            str2 = str.substring(0, indexOf);
            str = str.substring(indexOf + 1);
        } else {
            str2 = "";
        }
        Namespace namespaceForPrefix = getNamespaceForPrefix(str2);
        if (namespaceForPrefix != null) {
            return getDocumentFactory().createQName(str, namespaceForPrefix);
        }
        return getDocumentFactory().createQName(str);
    }

    @Override // org.dom4j.AbstractC20395i
    public Namespace getNamespaceForPrefix(String str) {
        Namespace namespaceForPrefix;
        if (str == null) {
            str = "";
        }
        if (str.equals(getNamespacePrefix())) {
            return getNamespace();
        }
        if (str.equals(XMLConstants.XML_NS_PREFIX)) {
            return Namespace.XML_NAMESPACE;
        }
        for (AbstractC20441m mVar : contentList()) {
            if (mVar instanceof Namespace) {
                Namespace namespace = (Namespace) mVar;
                if (str.equals(namespace.getPrefix())) {
                    return namespace;
                }
            }
        }
        AbstractC20395i parent = getParent();
        if (!(parent == null || (namespaceForPrefix = parent.getNamespaceForPrefix(str)) == null)) {
            return namespaceForPrefix;
        }
        if (str.length() == 0) {
            return Namespace.NO_NAMESPACE;
        }
        return null;
    }

    @Override // org.dom4j.AbstractC20395i
    public Namespace getNamespaceForURI(String str) {
        if (str == null || str.length() <= 0) {
            return Namespace.NO_NAMESPACE;
        }
        if (str.equals(getNamespaceURI())) {
            return getNamespace();
        }
        for (AbstractC20441m mVar : contentList()) {
            if (mVar instanceof Namespace) {
                Namespace namespace = (Namespace) mVar;
                if (str.equals(namespace.getURI())) {
                    return namespace;
                }
            }
        }
        return null;
    }

    @Override // org.dom4j.AbstractC20395i
    public List<Namespace> getNamespacesForURI(String str) {
        BackedList createResultList = createResultList();
        for (AbstractC20441m mVar : contentList()) {
            if (mVar instanceof Namespace) {
                Namespace namespace = (Namespace) mVar;
                if (namespace.getURI().equals(str)) {
                    createResultList.addLocal(namespace);
                }
            }
        }
        return createResultList;
    }

    @Override // org.dom4j.AbstractC20395i
    public List<Namespace> declaredNamespaces() {
        BackedList createResultList = createResultList();
        for (AbstractC20441m mVar : contentList()) {
            if (mVar instanceof Namespace) {
                createResultList.addLocal((Namespace) mVar);
            }
        }
        return createResultList;
    }

    @Override // org.dom4j.AbstractC20395i
    public List<Namespace> additionalNamespaces() {
        BackedList createResultList = createResultList();
        for (AbstractC20441m mVar : contentList()) {
            if (mVar instanceof Namespace) {
                Namespace namespace = (Namespace) mVar;
                if (!namespace.equals(getNamespace())) {
                    createResultList.addLocal(namespace);
                }
            }
        }
        return createResultList;
    }

    public List<Namespace> additionalNamespaces(String str) {
        BackedList createResultList = createResultList();
        for (AbstractC20441m mVar : contentList()) {
            if (mVar instanceof Namespace) {
                Namespace namespace = (Namespace) mVar;
                if (!str.equals(namespace.getURI())) {
                    createResultList.addLocal(namespace);
                }
            }
        }
        return createResultList;
    }

    public void ensureAttributesCapacity(int i) {
        if (i > 1) {
            List<AbstractC20362a> attributeList = attributeList();
            if (attributeList instanceof ArrayList) {
                ((ArrayList) attributeList).ensureCapacity(i);
            }
        }
    }

    protected AbstractC20395i createElement(String str) {
        return getDocumentFactory().createElement(str);
    }

    protected AbstractC20395i createElement(QName qName) {
        return getDocumentFactory().createElement(qName);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.dom4j.tree.AbstractBranch
    public void addNode(AbstractC20441m mVar) {
        if (mVar.getParent() == null) {
            addNewNode(mVar);
            return;
        }
        throw new IllegalAddException((AbstractC20395i) this, mVar, "The Node already has an existing parent of \"" + mVar.getParent().getQualifiedName() + "\"");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.dom4j.tree.AbstractBranch
    public void addNode(int i, AbstractC20441m mVar) {
        if (mVar.getParent() == null) {
            addNewNode(i, mVar);
            return;
        }
        throw new IllegalAddException((AbstractC20395i) this, mVar, "The Node already has an existing parent of \"" + mVar.getParent().getQualifiedName() + "\"");
    }

    protected void addNewNode(AbstractC20441m mVar) {
        contentList().add(mVar);
        childAdded(mVar);
    }

    protected void addNewNode(int i, AbstractC20441m mVar) {
        contentList().add(i, mVar);
        childAdded(mVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.dom4j.tree.AbstractBranch
    public boolean removeNode(AbstractC20441m mVar) {
        boolean remove = contentList().remove(mVar);
        if (remove) {
            childRemoved(mVar);
        }
        return remove;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.dom4j.tree.AbstractBranch
    public void childAdded(AbstractC20441m mVar) {
        if (mVar != null) {
            mVar.setParent(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.dom4j.tree.AbstractBranch
    public void childRemoved(AbstractC20441m mVar) {
        if (mVar != null) {
            mVar.setParent(null);
            mVar.setDocument(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.dom4j.tree.AbstractNode
    public DocumentFactory getDocumentFactory() {
        DocumentFactory documentFactory;
        QName qName = getQName();
        return (qName == null || (documentFactory = qName.getDocumentFactory()) == null) ? f63003n : documentFactory;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public List<AbstractC20362a> createAttributeList() {
        return createAttributeList(5);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public List<AbstractC20362a> createAttributeList(int i) {
        return new ArrayList(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public <T> Iterator<T> createSingleIterator(T t) {
        return new C20462i(t);
    }
}
