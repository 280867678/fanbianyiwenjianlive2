package org.dom4j.tree;

import java.util.Iterator;
import java.util.List;
import org.dom4j.AbstractC20392f;
import org.dom4j.AbstractC20394h;
import org.dom4j.AbstractC20395i;
import org.dom4j.AbstractC20441m;
import org.dom4j.AbstractC20443o;
import org.dom4j.DocumentFactory;
import org.dom4j.IllegalAddException;
import org.xml.sax.EntityResolver;

/* loaded from: classes.dex */
public class DefaultDocument extends AbstractDocument {
    private List<AbstractC20441m> content;
    private AbstractC20394h docType;
    private DocumentFactory documentFactory = DocumentFactory.getInstance();

    /* renamed from: n */
    private transient EntityResolver f63005n;
    private String name;
    private AbstractC20395i rootElement;

    public DefaultDocument() {
    }

    public DefaultDocument(String str) {
        this.name = str;
    }

    public DefaultDocument(AbstractC20395i iVar) {
        this.rootElement = iVar;
    }

    public DefaultDocument(AbstractC20394h hVar) {
        this.docType = hVar;
    }

    public DefaultDocument(AbstractC20395i iVar, AbstractC20394h hVar) {
        this.rootElement = iVar;
        this.docType = hVar;
    }

    public DefaultDocument(String str, AbstractC20395i iVar, AbstractC20394h hVar) {
        this.name = str;
        this.rootElement = iVar;
        this.docType = hVar;
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public String getName() {
        return this.name;
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public void setName(String str) {
        this.name = str;
    }

    @Override // org.dom4j.AbstractC20392f
    public AbstractC20395i getRootElement() {
        return this.rootElement;
    }

    @Override // org.dom4j.AbstractC20392f
    public AbstractC20394h getDocType() {
        return this.docType;
    }

    @Override // org.dom4j.AbstractC20392f
    public void setDocType(AbstractC20394h hVar) {
        this.docType = hVar;
    }

    @Override // org.dom4j.AbstractC20392f
    public AbstractC20392f addDocType(String str, String str2, String str3) {
        setDocType(getDocumentFactory().createDocType(str, str2, str3));
        return this;
    }

    @Override // org.dom4j.tree.AbstractDocument, org.dom4j.AbstractC20392f
    public String getXMLEncoding() {
        return this.encoding;
    }

    @Override // org.dom4j.AbstractC20392f
    public EntityResolver getEntityResolver() {
        return this.f63005n;
    }

    @Override // org.dom4j.AbstractC20392f
    public void setEntityResolver(EntityResolver entityResolver) {
        this.f63005n = entityResolver;
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public Object clone() {
        DefaultDocument defaultDocument = (DefaultDocument) super.clone();
        defaultDocument.rootElement = null;
        defaultDocument.content = null;
        defaultDocument.appendContent(this);
        return defaultDocument;
    }

    @Override // org.dom4j.AbstractC20368b
    public List<AbstractC20443o> processingInstructions() {
        BackedList createResultList = createResultList();
        for (AbstractC20441m mVar : contentList()) {
            if (mVar instanceof AbstractC20443o) {
                createResultList.add((BackedList) ((AbstractC20443o) mVar));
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
                    createResultList.add((BackedList) oVar);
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

    @Override // org.dom4j.AbstractC20368b
    public void setContent(List<AbstractC20441m> list) {
        this.rootElement = null;
        contentRemoved();
        if (list instanceof C20454a) {
            list = ((C20454a) list).m6114a();
        }
        if (list == null) {
            this.content = null;
            return;
        }
        List<AbstractC20441m> createContentList = createContentList(list.size());
        Iterator<AbstractC20441m> it2 = list.iterator();
        while (it2.hasNext()) {
            AbstractC20441m next = it2.next();
            AbstractC20392f document = next.getDocument();
            if (!(document == null || document == this)) {
                next = (AbstractC20441m) next.clone();
            }
            if (next instanceof AbstractC20395i) {
                if (this.rootElement == null) {
                    this.rootElement = (AbstractC20395i) next;
                } else {
                    throw new IllegalAddException("A document may only contain one root element: " + list);
                }
            }
            createContentList.add(next);
            childAdded(next);
        }
        this.content = createContentList;
    }

    @Override // org.dom4j.AbstractC20368b
    public void clearContent() {
        contentRemoved();
        this.content = null;
        this.rootElement = null;
    }

    public void setDocumentFactory(DocumentFactory documentFactory) {
        this.documentFactory = documentFactory;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.dom4j.tree.AbstractBranch
    public List<AbstractC20441m> contentList() {
        if (this.content == null) {
            this.content = createContentList();
            AbstractC20395i iVar = this.rootElement;
            if (iVar != null) {
                this.content.add(iVar);
            }
        }
        return this.content;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.dom4j.tree.AbstractBranch
    public void addNode(AbstractC20441m mVar) {
        if (mVar != null) {
            AbstractC20392f document = mVar.getDocument();
            if (document == null || document == this) {
                contentList().add(mVar);
                childAdded(mVar);
                return;
            }
            throw new IllegalAddException(this, mVar, "The Node already has an existing document: " + document);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.dom4j.tree.AbstractBranch
    public void addNode(int i, AbstractC20441m mVar) {
        if (mVar != null) {
            AbstractC20392f document = mVar.getDocument();
            if (document == null || document == this) {
                contentList().add(i, mVar);
                childAdded(mVar);
                return;
            }
            throw new IllegalAddException(this, mVar, "The Node already has an existing document: " + document);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.dom4j.tree.AbstractBranch
    public boolean removeNode(AbstractC20441m mVar) {
        if (mVar == this.rootElement) {
            this.rootElement = null;
        }
        if (!contentList().remove(mVar)) {
            return false;
        }
        childRemoved(mVar);
        return true;
    }

    @Override // org.dom4j.tree.AbstractDocument
    protected void rootElementAdded(AbstractC20395i iVar) {
        this.rootElement = iVar;
        iVar.setDocument(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.dom4j.tree.AbstractNode
    public DocumentFactory getDocumentFactory() {
        return this.documentFactory;
    }
}
