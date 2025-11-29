package org.dom4j.tree;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import javax.xml.XMLConstants;
import org.dom4j.AbstractC20362a;
import org.dom4j.AbstractC20368b;
import org.dom4j.AbstractC20392f;
import org.dom4j.AbstractC20395i;
import org.dom4j.AbstractC20441m;
import org.dom4j.AbstractC20443o;
import org.dom4j.DocumentFactory;
import org.dom4j.IllegalAddException;
import org.dom4j.Namespace;
import org.dom4j.QName;

/* loaded from: classes.dex */
public class DefaultElement extends AbstractElement {

    /* renamed from: n */
    private static final transient DocumentFactory f63006n = DocumentFactory.getInstance();
    private Object attributes;
    private Object content;
    private AbstractC20368b parentBranch;
    private QName qname;

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public boolean supportsParent() {
        return true;
    }

    public DefaultElement(String str) {
        this.qname = f63006n.createQName(str);
    }

    public DefaultElement(QName qName) {
        this.qname = qName;
    }

    public DefaultElement(QName qName, int i) {
        this.qname = qName;
        if (i > 1) {
            this.attributes = new ArrayList(i);
        }
    }

    public DefaultElement(String str, Namespace namespace) {
        this.qname = f63006n.createQName(str, namespace);
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public AbstractC20395i getParent() {
        AbstractC20368b bVar = this.parentBranch;
        if (bVar instanceof AbstractC20395i) {
            return (AbstractC20395i) bVar;
        }
        return null;
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public void setParent(AbstractC20395i iVar) {
        if ((this.parentBranch instanceof AbstractC20395i) || iVar != null) {
            this.parentBranch = iVar;
        }
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public AbstractC20392f getDocument() {
        AbstractC20368b bVar = this.parentBranch;
        if (bVar instanceof AbstractC20392f) {
            return (AbstractC20392f) bVar;
        }
        if (bVar instanceof AbstractC20395i) {
            return ((AbstractC20395i) bVar).getDocument();
        }
        return null;
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public void setDocument(AbstractC20392f fVar) {
        if ((this.parentBranch instanceof AbstractC20392f) || fVar != null) {
            this.parentBranch = fVar;
        }
    }

    @Override // org.dom4j.AbstractC20395i
    public QName getQName() {
        return this.qname;
    }

    @Override // org.dom4j.AbstractC20395i
    public void setQName(QName qName) {
        this.qname = qName;
    }

    @Override // org.dom4j.tree.AbstractBranch, org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public String getText() {
        Object obj = this.content;
        if (obj instanceof List) {
            return super.getText();
        }
        return obj != null ? getContentAsText(obj) : "";
    }

    @Override // org.dom4j.tree.AbstractElement, org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public String getStringValue() {
        Object obj = this.content;
        if (!(obj instanceof List)) {
            return obj != null ? getContentAsStringValue(obj) : "";
        }
        List<AbstractC20441m> list = (List) obj;
        int size = list.size();
        if (size <= 0) {
            return "";
        }
        if (size == 1) {
            return getContentAsStringValue(list.get(0));
        }
        StringBuilder sb = new StringBuilder();
        for (AbstractC20441m mVar : list) {
            String contentAsStringValue = getContentAsStringValue(mVar);
            if (contentAsStringValue.length() > 0) {
                sb.append(contentAsStringValue);
            }
        }
        return sb.toString();
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public Object clone() {
        DefaultElement defaultElement = (DefaultElement) super.clone();
        if (defaultElement != this) {
            defaultElement.content = null;
            defaultElement.attributes = null;
            defaultElement.appendAttributes(this);
            defaultElement.appendContent(this);
        }
        return defaultElement;
    }

    @Override // org.dom4j.tree.AbstractElement, org.dom4j.AbstractC20395i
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
        Object obj = this.content;
        if (obj instanceof List) {
            for (AbstractC20441m mVar : (List) obj) {
                if (mVar instanceof Namespace) {
                    Namespace namespace = (Namespace) mVar;
                    if (str.equals(namespace.getPrefix())) {
                        return namespace;
                    }
                }
            }
        } else if (obj instanceof Namespace) {
            Namespace namespace2 = (Namespace) obj;
            if (str.equals(namespace2.getPrefix())) {
                return namespace2;
            }
        }
        AbstractC20395i parent = getParent();
        if (!(parent == null || (namespaceForPrefix = parent.getNamespaceForPrefix(str)) == null)) {
            return namespaceForPrefix;
        }
        if (str.length() <= 0) {
            return Namespace.NO_NAMESPACE;
        }
        return null;
    }

    @Override // org.dom4j.tree.AbstractElement, org.dom4j.AbstractC20395i
    public Namespace getNamespaceForURI(String str) {
        if (str == null || str.length() <= 0) {
            return Namespace.NO_NAMESPACE;
        }
        if (str.equals(getNamespaceURI())) {
            return getNamespace();
        }
        Object obj = this.content;
        if (obj instanceof List) {
            for (AbstractC20441m mVar : (List) obj) {
                if (mVar instanceof Namespace) {
                    Namespace namespace = (Namespace) mVar;
                    if (str.equals(namespace.getURI())) {
                        return namespace;
                    }
                }
            }
        } else if (obj instanceof Namespace) {
            Namespace namespace2 = (Namespace) obj;
            if (str.equals(namespace2.getURI())) {
                return namespace2;
            }
        }
        AbstractC20395i parent = getParent();
        if (parent != null) {
            return parent.getNamespaceForURI(str);
        }
        return null;
    }

    @Override // org.dom4j.tree.AbstractElement, org.dom4j.AbstractC20395i
    public List<Namespace> declaredNamespaces() {
        BackedList createResultList = createResultList();
        Object obj = this.content;
        if (obj instanceof List) {
            for (AbstractC20441m mVar : (List) obj) {
                if (mVar instanceof Namespace) {
                    createResultList.addLocal((Namespace) mVar);
                }
            }
        } else if (obj instanceof Namespace) {
            createResultList.addLocal((Namespace) obj);
        }
        return createResultList;
    }

    @Override // org.dom4j.tree.AbstractElement, org.dom4j.AbstractC20395i
    public List<Namespace> additionalNamespaces() {
        Object obj = this.content;
        if (obj instanceof List) {
            BackedList createResultList = createResultList();
            for (AbstractC20441m mVar : (List) obj) {
                if (mVar instanceof Namespace) {
                    Namespace namespace = (Namespace) mVar;
                    if (!namespace.equals(getNamespace())) {
                        createResultList.addLocal(namespace);
                    }
                }
            }
            return createResultList;
        } else if (!(obj instanceof Namespace)) {
            return createEmptyList();
        } else {
            Namespace namespace2 = (Namespace) obj;
            if (namespace2.equals(getNamespace())) {
                return createEmptyList();
            }
            return createSingleResultList(namespace2);
        }
    }

    @Override // org.dom4j.tree.AbstractElement
    public List<Namespace> additionalNamespaces(String str) {
        Object obj = this.content;
        if (obj instanceof List) {
            BackedList createResultList = createResultList();
            for (AbstractC20441m mVar : (List) obj) {
                if (mVar instanceof Namespace) {
                    Namespace namespace = (Namespace) mVar;
                    if (!str.equals(namespace.getURI())) {
                        createResultList.addLocal(namespace);
                    }
                }
            }
            return createResultList;
        }
        if (obj instanceof Namespace) {
            Namespace namespace2 = (Namespace) obj;
            if (!str.equals(namespace2.getURI())) {
                return createSingleResultList(namespace2);
            }
        }
        return createEmptyList();
    }

    @Override // org.dom4j.tree.AbstractElement, org.dom4j.AbstractC20368b
    public List<AbstractC20443o> processingInstructions() {
        Object obj = this.content;
        if (obj instanceof List) {
            BackedList createResultList = createResultList();
            for (AbstractC20441m mVar : (List) obj) {
                if (mVar instanceof AbstractC20443o) {
                    createResultList.addLocal((AbstractC20443o) mVar);
                }
            }
            return createResultList;
        } else if (obj instanceof AbstractC20443o) {
            return createSingleResultList((AbstractC20443o) obj);
        } else {
            return createEmptyList();
        }
    }

    @Override // org.dom4j.tree.AbstractElement, org.dom4j.AbstractC20368b
    public List<AbstractC20443o> processingInstructions(String str) {
        Object obj = this.content;
        if (obj instanceof List) {
            BackedList createResultList = createResultList();
            for (AbstractC20441m mVar : (List) obj) {
                if (mVar instanceof AbstractC20443o) {
                    AbstractC20443o oVar = (AbstractC20443o) mVar;
                    if (str.equals(oVar.getName())) {
                        createResultList.addLocal(oVar);
                    }
                }
            }
            return createResultList;
        }
        if (obj instanceof AbstractC20443o) {
            AbstractC20443o oVar2 = (AbstractC20443o) obj;
            if (str.equals(oVar2.getName())) {
                return createSingleResultList(oVar2);
            }
        }
        return createEmptyList();
    }

    @Override // org.dom4j.tree.AbstractElement, org.dom4j.AbstractC20368b
    public AbstractC20443o processingInstruction(String str) {
        Object obj = this.content;
        if (obj instanceof List) {
            for (AbstractC20441m mVar : (List) obj) {
                if (mVar instanceof AbstractC20443o) {
                    AbstractC20443o oVar = (AbstractC20443o) mVar;
                    if (str.equals(oVar.getName())) {
                        return oVar;
                    }
                }
            }
            return null;
        } else if (!(obj instanceof AbstractC20443o)) {
            return null;
        } else {
            AbstractC20443o oVar2 = (AbstractC20443o) obj;
            if (str.equals(oVar2.getName())) {
                return oVar2;
            }
            return null;
        }
    }

    @Override // org.dom4j.tree.AbstractElement, org.dom4j.AbstractC20368b
    public boolean removeProcessingInstruction(String str) {
        Object obj = this.content;
        if (obj instanceof List) {
            Iterator it2 = ((List) obj).iterator();
            while (it2.hasNext()) {
                AbstractC20441m mVar = (AbstractC20441m) it2.next();
                if ((mVar instanceof AbstractC20443o) && str.equals(((AbstractC20443o) mVar).getName())) {
                    it2.remove();
                    return true;
                }
            }
            return false;
        } else if (!(obj instanceof AbstractC20443o) || !str.equals(((AbstractC20443o) obj).getName())) {
            return false;
        } else {
            this.content = null;
            return true;
        }
    }

    @Override // org.dom4j.tree.AbstractElement, org.dom4j.AbstractC20395i
    public AbstractC20395i element(String str) {
        Object obj = this.content;
        if (obj instanceof List) {
            for (AbstractC20441m mVar : (List) obj) {
                if (mVar instanceof AbstractC20395i) {
                    AbstractC20395i iVar = (AbstractC20395i) mVar;
                    if (str.equals(iVar.getName())) {
                        return iVar;
                    }
                }
            }
            return null;
        } else if (!(obj instanceof AbstractC20395i)) {
            return null;
        } else {
            AbstractC20395i iVar2 = (AbstractC20395i) obj;
            if (str.equals(iVar2.getName())) {
                return iVar2;
            }
            return null;
        }
    }

    @Override // org.dom4j.tree.AbstractElement, org.dom4j.AbstractC20395i
    public AbstractC20395i element(QName qName) {
        Object obj = this.content;
        if (obj instanceof List) {
            for (AbstractC20441m mVar : (List) obj) {
                if (mVar instanceof AbstractC20395i) {
                    AbstractC20395i iVar = (AbstractC20395i) mVar;
                    if (qName.equals(iVar.getQName())) {
                        return iVar;
                    }
                }
            }
            return null;
        } else if (!(obj instanceof AbstractC20395i)) {
            return null;
        } else {
            AbstractC20395i iVar2 = (AbstractC20395i) obj;
            if (qName.equals(iVar2.getQName())) {
                return iVar2;
            }
            return null;
        }
    }

    @Override // org.dom4j.tree.AbstractElement
    public AbstractC20395i element(String str, Namespace namespace) {
        return element(getDocumentFactory().createQName(str, namespace));
    }

    @Override // org.dom4j.AbstractC20368b
    public void setContent(List<AbstractC20441m> list) {
        contentRemoved();
        if (list instanceof C20454a) {
            list = ((C20454a) list).m6114a();
        }
        if (list == null) {
            this.content = null;
            return;
        }
        List<AbstractC20441m> createContentList = createContentList(list.size());
        for (AbstractC20441m mVar : list) {
            AbstractC20395i parent = mVar.getParent();
            if (!(parent == null || parent == this)) {
                mVar = (AbstractC20441m) mVar.clone();
            }
            createContentList.add(mVar);
            childAdded(mVar);
        }
        this.content = createContentList;
    }

    @Override // org.dom4j.AbstractC20368b
    public void clearContent() {
        if (this.content != null) {
            contentRemoved();
            this.content = null;
        }
    }

    @Override // org.dom4j.tree.AbstractElement, org.dom4j.tree.AbstractBranch, org.dom4j.AbstractC20368b
    public AbstractC20441m node(int i) {
        AbstractC20441m mVar = null;
        if (i < 0) {
            return null;
        }
        Object obj = this.content;
        if (obj instanceof List) {
            List list = (List) obj;
            if (i >= list.size()) {
                return null;
            }
            return (AbstractC20441m) list.get(i);
        }
        if (i == 0) {
            mVar = (AbstractC20441m) obj;
        }
        return mVar;
    }

    @Override // org.dom4j.tree.AbstractElement, org.dom4j.tree.AbstractBranch, org.dom4j.AbstractC20368b
    public int indexOf(AbstractC20441m mVar) {
        Object obj = this.content;
        if (obj instanceof List) {
            return ((List) obj).indexOf(mVar);
        }
        return (obj == null || !obj.equals(mVar)) ? -1 : 0;
    }

    @Override // org.dom4j.tree.AbstractElement, org.dom4j.tree.AbstractBranch, org.dom4j.AbstractC20368b
    public int nodeCount() {
        Object obj = this.content;
        if (obj instanceof List) {
            return ((List) obj).size();
        }
        return obj != null ? 1 : 0;
    }

    @Override // org.dom4j.tree.AbstractElement, org.dom4j.tree.AbstractBranch, org.dom4j.AbstractC20368b
    public Iterator<AbstractC20441m> nodeIterator() {
        Object obj = this.content;
        if (obj instanceof List) {
            return ((List) obj).iterator();
        }
        if (obj != null) {
            return createSingleIterator((AbstractC20441m) obj);
        }
        return Collections.emptyList().iterator();
    }

    @Override // org.dom4j.tree.AbstractElement, org.dom4j.AbstractC20395i
    public List<AbstractC20362a> attributes() {
        return new C20454a(this, attributeList());
    }

    public void setAttributes(List<AbstractC20362a> list) {
        if (list instanceof C20454a) {
            list = ((C20454a) list).m6114a();
        }
        this.attributes = list;
    }

    @Override // org.dom4j.tree.AbstractElement, org.dom4j.AbstractC20395i
    public Iterator<AbstractC20362a> attributeIterator() {
        Object obj = this.attributes;
        if (obj instanceof List) {
            return ((List) obj).iterator();
        }
        if (obj != null) {
            return createSingleIterator((AbstractC20362a) obj);
        }
        return Collections.emptyList().iterator();
    }

    @Override // org.dom4j.tree.AbstractElement, org.dom4j.AbstractC20395i
    public AbstractC20362a attribute(int i) {
        Object obj = this.attributes;
        if (obj instanceof List) {
            return (AbstractC20362a) ((List) obj).get(i);
        }
        if (obj == null || i != 0) {
            return null;
        }
        return (AbstractC20362a) obj;
    }

    @Override // org.dom4j.tree.AbstractElement, org.dom4j.AbstractC20395i
    public int attributeCount() {
        Object obj = this.attributes;
        if (obj instanceof List) {
            return ((List) obj).size();
        }
        return obj != null ? 1 : 0;
    }

    @Override // org.dom4j.tree.AbstractElement, org.dom4j.AbstractC20395i
    public AbstractC20362a attribute(String str) {
        Object obj = this.attributes;
        if (obj instanceof List) {
            for (AbstractC20362a aVar : (List) obj) {
                if (str.equals(aVar.getName())) {
                    return aVar;
                }
            }
            return null;
        } else if (obj == null) {
            return null;
        } else {
            AbstractC20362a aVar2 = (AbstractC20362a) obj;
            if (str.equals(aVar2.getName())) {
                return aVar2;
            }
            return null;
        }
    }

    @Override // org.dom4j.tree.AbstractElement, org.dom4j.AbstractC20395i
    public AbstractC20362a attribute(QName qName) {
        Object obj = this.attributes;
        if (obj instanceof List) {
            for (AbstractC20362a aVar : (List) obj) {
                if (qName.equals(aVar.getQName())) {
                    return aVar;
                }
            }
            return null;
        } else if (obj == null) {
            return null;
        } else {
            AbstractC20362a aVar2 = (AbstractC20362a) obj;
            if (qName.equals(aVar2.getQName())) {
                return aVar2;
            }
            return null;
        }
    }

    @Override // org.dom4j.tree.AbstractElement
    public AbstractC20362a attribute(String str, Namespace namespace) {
        return attribute(getDocumentFactory().createQName(str, namespace));
    }

    @Override // org.dom4j.tree.AbstractElement, org.dom4j.AbstractC20395i
    public void add(AbstractC20362a aVar) {
        if (aVar.getParent() != null) {
            throw new IllegalAddException((AbstractC20395i) this, (AbstractC20441m) aVar, "The Attribute already has an existing parent \"" + aVar.getParent().getQualifiedName() + "\"");
        } else if (aVar.getValue() == null) {
            AbstractC20362a attribute = attribute(aVar.getQName());
            if (attribute != null) {
                remove(attribute);
            }
        } else {
            if (this.attributes == null) {
                this.attributes = aVar;
            } else {
                attributeList().add(aVar);
            }
            childAdded(aVar);
        }
    }

    @Override // org.dom4j.tree.AbstractElement, org.dom4j.AbstractC20395i
    public boolean remove(AbstractC20362a aVar) {
        AbstractC20362a attribute;
        Object obj = this.attributes;
        boolean z = true;
        if (obj instanceof List) {
            List list = (List) obj;
            boolean remove = list.remove(aVar);
            if (remove || (attribute = attribute(aVar.getQName())) == null) {
                z = remove;
            } else {
                list.remove(attribute);
            }
        } else {
            if (obj != null) {
                if (aVar.equals(obj)) {
                    this.attributes = null;
                } else if (aVar.getQName().equals(((AbstractC20362a) obj).getQName())) {
                    this.attributes = null;
                }
            }
            z = false;
        }
        if (z) {
            childRemoved(aVar);
        }
        return z;
    }

    @Override // org.dom4j.tree.AbstractElement
    protected void addNewNode(AbstractC20441m mVar) {
        Object obj = this.content;
        if (obj == null) {
            this.content = mVar;
        } else if (obj instanceof List) {
            ((List) obj).add(mVar);
        } else {
            List<AbstractC20441m> createContentList = createContentList();
            createContentList.add((AbstractC20441m) obj);
            createContentList.add(mVar);
            this.content = createContentList;
        }
        childAdded(mVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0019  */
    @Override // org.dom4j.tree.AbstractElement, org.dom4j.tree.AbstractBranch
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean removeNode(org.dom4j.AbstractC20441m r3) {
        /*
            r2 = this;
            java.lang.Object r0 = r2.content
            if (r0 == 0) goto L16
            if (r0 != r3) goto Lb
            r0 = 0
            r2.content = r0
            r0 = 1
            goto L17
        Lb:
            boolean r1 = r0 instanceof java.util.List
            if (r1 == 0) goto L16
            java.util.List r0 = (java.util.List) r0
            boolean r0 = r0.remove(r3)
            goto L17
        L16:
            r0 = 0
        L17:
            if (r0 == 0) goto L1c
            r2.childRemoved(r3)
        L1c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.dom4j.tree.DefaultElement.removeNode(org.dom4j.m):boolean");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.dom4j.tree.AbstractBranch
    public List<AbstractC20441m> contentList() {
        Object obj = this.content;
        if (obj instanceof List) {
            return (List) obj;
        }
        List<AbstractC20441m> createContentList = createContentList();
        if (obj != null) {
            createContentList.add((AbstractC20441m) obj);
        }
        this.content = createContentList;
        return createContentList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.dom4j.tree.AbstractElement
    public List<AbstractC20362a> attributeList() {
        Object obj = this.attributes;
        if (obj instanceof List) {
            return (List) obj;
        }
        if (obj != null) {
            List<AbstractC20362a> createAttributeList = createAttributeList();
            createAttributeList.add((AbstractC20362a) obj);
            this.attributes = createAttributeList;
            return createAttributeList;
        }
        List<AbstractC20362a> createAttributeList2 = createAttributeList();
        this.attributes = createAttributeList2;
        return createAttributeList2;
    }

    @Override // org.dom4j.tree.AbstractElement
    protected List<AbstractC20362a> attributeList(int i) {
        Object obj = this.attributes;
        if (obj instanceof List) {
            return (List) obj;
        }
        if (obj != null) {
            List<AbstractC20362a> createAttributeList = createAttributeList(i);
            createAttributeList.add((AbstractC20362a) obj);
            this.attributes = createAttributeList;
            return createAttributeList;
        }
        List<AbstractC20362a> createAttributeList2 = createAttributeList(i);
        this.attributes = createAttributeList2;
        return createAttributeList2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setAttributeList(List<AbstractC20362a> list) {
        this.attributes = list;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.dom4j.tree.AbstractElement, org.dom4j.tree.AbstractNode
    public DocumentFactory getDocumentFactory() {
        DocumentFactory documentFactory = this.qname.getDocumentFactory();
        return documentFactory != null ? documentFactory : f63006n;
    }
}
