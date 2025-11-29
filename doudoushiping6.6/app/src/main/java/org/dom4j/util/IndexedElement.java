package org.dom4j.util;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.dom4j.AbstractC20362a;
import org.dom4j.AbstractC20395i;
import org.dom4j.AbstractC20441m;
import org.dom4j.QName;
import org.dom4j.tree.BackedList;
import org.dom4j.tree.DefaultElement;

/* loaded from: classes.dex */
public class IndexedElement extends DefaultElement {
    private Map<Object, AbstractC20362a> attributeIndex;
    private Map<Object, Object> elementIndex;

    public IndexedElement(String str) {
        super(str);
    }

    public IndexedElement(QName qName) {
        super(qName);
    }

    public IndexedElement(QName qName, int i) {
        super(qName, i);
    }

    @Override // org.dom4j.tree.DefaultElement, org.dom4j.tree.AbstractElement, org.dom4j.AbstractC20395i
    public AbstractC20362a attribute(String str) {
        return attributeIndex().get(str);
    }

    @Override // org.dom4j.tree.DefaultElement, org.dom4j.tree.AbstractElement, org.dom4j.AbstractC20395i
    public AbstractC20362a attribute(QName qName) {
        return attributeIndex().get(qName);
    }

    @Override // org.dom4j.tree.DefaultElement, org.dom4j.tree.AbstractElement, org.dom4j.AbstractC20395i
    public AbstractC20395i element(String str) {
        return asElement(elementIndex().get(str));
    }

    @Override // org.dom4j.tree.DefaultElement, org.dom4j.tree.AbstractElement, org.dom4j.AbstractC20395i
    public AbstractC20395i element(QName qName) {
        return asElement(elementIndex().get(qName));
    }

    @Override // org.dom4j.tree.AbstractElement, org.dom4j.AbstractC20395i
    public List<AbstractC20395i> elements(String str) {
        return asElementList(elementIndex().get(str));
    }

    @Override // org.dom4j.tree.AbstractElement, org.dom4j.AbstractC20395i
    public List<AbstractC20395i> elements(QName qName) {
        return asElementList(elementIndex().get(qName));
    }

    protected AbstractC20395i asElement(Object obj) {
        if (obj instanceof AbstractC20395i) {
            return (AbstractC20395i) obj;
        }
        if (obj == null) {
            return null;
        }
        List list = (List) obj;
        if (list.size() >= 1) {
            return (AbstractC20395i) list.get(0);
        }
        return null;
    }

    protected List<AbstractC20395i> asElementList(Object obj) {
        if (obj instanceof AbstractC20395i) {
            return createSingleResultList((AbstractC20395i) obj);
        }
        if (obj == null) {
            return createEmptyList();
        }
        BackedList createResultList = createResultList();
        for (AbstractC20395i iVar : (List) obj) {
            createResultList.addLocal(iVar);
        }
        return createResultList;
    }

    protected Iterator<AbstractC20395i> asElementIterator(Object obj) {
        return asElementList(obj).iterator();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.dom4j.tree.AbstractElement, org.dom4j.tree.AbstractBranch
    public void addNode(AbstractC20441m mVar) {
        super.addNode(mVar);
        if (this.elementIndex != null && (mVar instanceof AbstractC20395i)) {
            addToElementIndex((AbstractC20395i) mVar);
        } else if (this.attributeIndex != null && (mVar instanceof AbstractC20362a)) {
            addToAttributeIndex((AbstractC20362a) mVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.dom4j.tree.DefaultElement, org.dom4j.tree.AbstractElement, org.dom4j.tree.AbstractBranch
    public boolean removeNode(AbstractC20441m mVar) {
        if (!super.removeNode(mVar)) {
            return false;
        }
        if (this.elementIndex != null && (mVar instanceof AbstractC20395i)) {
            removeFromElementIndex((AbstractC20395i) mVar);
            return true;
        } else if (this.attributeIndex == null || !(mVar instanceof AbstractC20362a)) {
            return true;
        } else {
            removeFromAttributeIndex((AbstractC20362a) mVar);
            return true;
        }
    }

    protected Map<Object, AbstractC20362a> attributeIndex() {
        if (this.attributeIndex == null) {
            this.attributeIndex = createAttributeIndex();
            Iterator<AbstractC20362a> attributeIterator = attributeIterator();
            while (attributeIterator.hasNext()) {
                addToAttributeIndex(attributeIterator.next());
            }
        }
        return this.attributeIndex;
    }

    protected Map<Object, Object> elementIndex() {
        if (this.elementIndex == null) {
            this.elementIndex = createElementIndex();
            Iterator<AbstractC20395i> elementIterator = elementIterator();
            while (elementIterator.hasNext()) {
                addToElementIndex(elementIterator.next());
            }
        }
        return this.elementIndex;
    }

    protected Map<Object, AbstractC20362a> createAttributeIndex() {
        return createIndex();
    }

    protected Map<Object, Object> createElementIndex() {
        return createIndex();
    }

    protected void addToElementIndex(AbstractC20395i iVar) {
        QName qName = iVar.getQName();
        String name = qName.getName();
        addToElementIndex(qName, iVar);
        addToElementIndex(name, iVar);
    }

    protected void addToElementIndex(Object obj, AbstractC20395i iVar) {
        Object obj2 = this.elementIndex.get(obj);
        if (obj2 == null) {
            this.elementIndex.put(obj, iVar);
        } else if (obj2 instanceof List) {
            ((List) obj2).add(iVar);
        } else {
            List createList = createList();
            createList.add((AbstractC20395i) obj2);
            createList.add(iVar);
            this.elementIndex.put(obj, createList);
        }
    }

    protected void removeFromElementIndex(AbstractC20395i iVar) {
        QName qName = iVar.getQName();
        String name = qName.getName();
        removeFromElementIndex(qName, iVar);
        removeFromElementIndex(name, iVar);
    }

    protected void removeFromElementIndex(Object obj, AbstractC20395i iVar) {
        Object obj2 = this.elementIndex.get(obj);
        if (obj2 instanceof List) {
            ((List) obj2).remove(iVar);
        } else {
            this.elementIndex.remove(obj);
        }
    }

    protected void addToAttributeIndex(AbstractC20362a aVar) {
        QName qName = aVar.getQName();
        String name = qName.getName();
        addToAttributeIndex(qName, aVar);
        addToAttributeIndex(name, aVar);
    }

    protected void addToAttributeIndex(Object obj, AbstractC20362a aVar) {
        if (this.attributeIndex.get(obj) != null) {
            this.attributeIndex.put(obj, aVar);
        }
    }

    protected void removeFromAttributeIndex(AbstractC20362a aVar) {
        QName qName = aVar.getQName();
        String name = qName.getName();
        removeFromAttributeIndex(qName, aVar);
        removeFromAttributeIndex(name, aVar);
    }

    protected void removeFromAttributeIndex(Object obj, AbstractC20362a aVar) {
        AbstractC20362a aVar2 = this.attributeIndex.get(obj);
        if (aVar2 != null && aVar2.equals(aVar)) {
            this.attributeIndex.remove(obj);
        }
    }

    protected <T> Map<Object, T> createIndex() {
        return new HashMap();
    }

    protected <T extends AbstractC20441m> List<T> createList() {
        return new ArrayList();
    }
}
