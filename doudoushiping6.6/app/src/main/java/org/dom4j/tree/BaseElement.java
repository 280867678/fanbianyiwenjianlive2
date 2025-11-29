package org.dom4j.tree;

import java.util.List;
import org.dom4j.AbstractC20362a;
import org.dom4j.AbstractC20368b;
import org.dom4j.AbstractC20392f;
import org.dom4j.AbstractC20395i;
import org.dom4j.AbstractC20441m;
import org.dom4j.Namespace;
import org.dom4j.QName;

/* loaded from: classes.dex */
public class BaseElement extends AbstractElement {
    protected List<AbstractC20362a> attributes;
    protected List<AbstractC20441m> content;
    private AbstractC20368b parentBranch;
    private QName qname;

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public boolean supportsParent() {
        return true;
    }

    public BaseElement(String str) {
        this.qname = getDocumentFactory().createQName(str);
    }

    public BaseElement(QName qName) {
        this.qname = qName;
    }

    public BaseElement(String str, Namespace namespace) {
        this.qname = getDocumentFactory().createQName(str, namespace);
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

    @Override // org.dom4j.AbstractC20368b
    public void clearContent() {
        contentList().clear();
    }

    @Override // org.dom4j.AbstractC20368b
    public void setContent(List<AbstractC20441m> list) {
        this.content = list;
        if (list instanceof C20454a) {
            this.content = ((C20454a) list).m6114a();
        }
    }

    @Override // org.dom4j.AbstractC20395i
    public void setAttributes(List<AbstractC20362a> list) {
        this.attributes = list;
        if (list instanceof C20454a) {
            this.attributes = ((C20454a) list).m6114a();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.dom4j.tree.AbstractBranch
    public List<AbstractC20441m> contentList() {
        if (this.content == null) {
            this.content = createContentList();
        }
        return this.content;
    }

    @Override // org.dom4j.tree.AbstractElement
    protected List<AbstractC20362a> attributeList() {
        if (this.attributes == null) {
            this.attributes = createAttributeList();
        }
        return this.attributes;
    }

    @Override // org.dom4j.tree.AbstractElement
    protected List<AbstractC20362a> attributeList(int i) {
        if (this.attributes == null) {
            this.attributes = createAttributeList(i);
        }
        return this.attributes;
    }

    protected void setAttributeList(List<AbstractC20362a> list) {
        this.attributes = list;
    }
}
