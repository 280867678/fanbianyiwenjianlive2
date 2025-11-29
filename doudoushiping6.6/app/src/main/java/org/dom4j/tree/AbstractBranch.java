package org.dom4j.tree;

import com.tomatolive.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.StringTokenizer;
import org.dom4j.AbstractC20368b;
import org.dom4j.AbstractC20391e;
import org.dom4j.AbstractC20395i;
import org.dom4j.AbstractC20441m;
import org.dom4j.AbstractC20443o;
import org.dom4j.IllegalAddException;
import org.dom4j.Namespace;
import org.dom4j.QName;

/* loaded from: classes.dex */
public abstract class AbstractBranch extends AbstractNode implements AbstractC20368b {
    protected static final int DEFAULT_CONTENT_LIST_SIZE = 5;

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void addNode(int i, AbstractC20441m mVar);

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void addNode(AbstractC20441m mVar);

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void childAdded(AbstractC20441m mVar);

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void childRemoved(AbstractC20441m mVar);

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract List<AbstractC20441m> contentList();

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public boolean isReadOnly() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract boolean removeNode(AbstractC20441m mVar);

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public boolean hasContent() {
        return nodeCount() > 0;
    }

    @Override // org.dom4j.AbstractC20368b
    public List<AbstractC20441m> content() {
        return new C20454a(this, contentList());
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public String getText() {
        List<AbstractC20441m> contentList = contentList();
        if (contentList == null) {
            return "";
        }
        int size = contentList.size();
        if (size < 1) {
            return "";
        }
        String contentAsText = getContentAsText(contentList.get(0));
        if (size == 1) {
            return contentAsText;
        }
        StringBuilder sb = new StringBuilder(contentAsText);
        for (int i = 1; i < size; i++) {
            sb.append(getContentAsText(contentList.get(i)));
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String getContentAsText(Object obj) {
        if (!(obj instanceof AbstractC20441m)) {
            return obj instanceof String ? (String) obj : "";
        }
        AbstractC20441m mVar = (AbstractC20441m) obj;
        short nodeType = mVar.getNodeType();
        return (nodeType == 3 || nodeType == 4 || nodeType == 5) ? mVar.getText() : "";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String getContentAsStringValue(Object obj) {
        if (!(obj instanceof AbstractC20441m)) {
            return obj instanceof String ? (String) obj : "";
        }
        AbstractC20441m mVar = (AbstractC20441m) obj;
        short nodeType = mVar.getNodeType();
        return (nodeType == 1 || nodeType == 3 || nodeType == 4 || nodeType == 5) ? mVar.getStringValue() : "";
    }

    public String getTextTrim() {
        String text = getText();
        StringBuilder sb = new StringBuilder();
        StringTokenizer stringTokenizer = new StringTokenizer(text);
        while (stringTokenizer.hasMoreTokens()) {
            sb.append(stringTokenizer.nextToken());
            if (stringTokenizer.hasMoreTokens()) {
                sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            }
        }
        return sb.toString();
    }

    @Override // org.dom4j.AbstractC20368b
    public void setProcessingInstructions(List<AbstractC20443o> list) {
        for (AbstractC20443o oVar : list) {
            addNode(oVar);
        }
    }

    @Override // org.dom4j.AbstractC20368b
    public AbstractC20395i addElement(String str) {
        AbstractC20395i createElement = getDocumentFactory().createElement(str);
        add(createElement);
        return createElement;
    }

    @Override // org.dom4j.AbstractC20368b
    public AbstractC20395i addElement(String str, String str2) {
        AbstractC20395i createElement = getDocumentFactory().createElement(str, str2);
        add(createElement);
        return createElement;
    }

    @Override // org.dom4j.AbstractC20368b
    public AbstractC20395i addElement(QName qName) {
        AbstractC20395i createElement = getDocumentFactory().createElement(qName);
        add(createElement);
        return createElement;
    }

    public AbstractC20395i addElement(String str, String str2, String str3) {
        return addElement(getDocumentFactory().createQName(str, Namespace.get(str2, str3)));
    }

    @Override // org.dom4j.AbstractC20368b
    public void add(AbstractC20441m mVar) {
        short nodeType = mVar.getNodeType();
        if (nodeType == 1) {
            add((AbstractC20395i) mVar);
        } else if (nodeType == 7) {
            add((AbstractC20443o) mVar);
        } else if (nodeType != 8) {
            invalidNodeTypeAddException(mVar);
        } else {
            add((AbstractC20391e) mVar);
        }
    }

    @Override // org.dom4j.AbstractC20368b
    public boolean remove(AbstractC20441m mVar) {
        short nodeType = mVar.getNodeType();
        if (nodeType == 1) {
            return remove((AbstractC20395i) mVar);
        }
        if (nodeType == 7) {
            return remove((AbstractC20443o) mVar);
        }
        if (nodeType == 8) {
            return remove((AbstractC20391e) mVar);
        }
        invalidNodeTypeAddException(mVar);
        return false;
    }

    @Override // org.dom4j.AbstractC20368b
    public void add(AbstractC20391e eVar) {
        addNode(eVar);
    }

    @Override // org.dom4j.AbstractC20368b
    public void add(AbstractC20395i iVar) {
        addNode(iVar);
    }

    @Override // org.dom4j.AbstractC20368b
    public void add(AbstractC20443o oVar) {
        addNode(oVar);
    }

    @Override // org.dom4j.AbstractC20368b
    public boolean remove(AbstractC20391e eVar) {
        return removeNode(eVar);
    }

    @Override // org.dom4j.AbstractC20368b
    public boolean remove(AbstractC20395i iVar) {
        return removeNode(iVar);
    }

    @Override // org.dom4j.AbstractC20368b
    public boolean remove(AbstractC20443o oVar) {
        return removeNode(oVar);
    }

    @Override // org.dom4j.AbstractC20368b
    public AbstractC20395i elementByID(String str) {
        int nodeCount = nodeCount();
        for (int i = 0; i < nodeCount; i++) {
            AbstractC20441m node = node(i);
            if (node instanceof AbstractC20395i) {
                AbstractC20395i iVar = (AbstractC20395i) node;
                String elementID = elementID(iVar);
                if (elementID != null && elementID.equals(str)) {
                    return iVar;
                }
                AbstractC20395i elementByID = iVar.elementByID(str);
                if (elementByID != null) {
                    return elementByID;
                }
            }
        }
        return null;
    }

    @Override // org.dom4j.AbstractC20368b
    public void appendContent(AbstractC20368b bVar) {
        int nodeCount = bVar.nodeCount();
        for (int i = 0; i < nodeCount; i++) {
            add((AbstractC20441m) bVar.node(i).clone());
        }
    }

    @Override // org.dom4j.AbstractC20368b
    public AbstractC20441m node(int i) {
        return contentList().get(i);
    }

    @Override // org.dom4j.AbstractC20368b
    public int nodeCount() {
        return contentList().size();
    }

    @Override // org.dom4j.AbstractC20368b
    public int indexOf(AbstractC20441m mVar) {
        return contentList().indexOf(mVar);
    }

    @Override // org.dom4j.AbstractC20368b
    public Iterator<AbstractC20441m> nodeIterator() {
        return contentList().iterator();
    }

    protected String elementID(AbstractC20395i iVar) {
        return iVar.attributeValue("ID");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public List<AbstractC20441m> createContentList() {
        return new ArrayList(5);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public List<AbstractC20441m> createContentList(int i) {
        return new ArrayList(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public <T extends AbstractC20441m> BackedList<T> createResultList() {
        return new BackedList<>(this, contentList());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public <T extends AbstractC20441m> List<T> createSingleResultList(T t) {
        BackedList backedList = new BackedList(this, contentList(), 1);
        backedList.addLocal(t);
        return backedList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public <T extends AbstractC20441m> List<T> createEmptyList() {
        return new BackedList(this, contentList(), 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void contentRemoved() {
        for (AbstractC20441m mVar : contentList()) {
            childRemoved(mVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void invalidNodeTypeAddException(AbstractC20441m mVar) {
        throw new IllegalAddException("Invalid node type. Cannot add node: " + mVar + " to this branch: " + this);
    }
}
