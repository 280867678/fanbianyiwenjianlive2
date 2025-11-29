package org.dom4j.tree;

import java.io.IOException;
import java.io.Serializable;
import java.io.Writer;
import java.util.List;
import org.dom4j.AbstractC20392f;
import org.dom4j.AbstractC20395i;
import org.dom4j.AbstractC20441m;
import org.dom4j.AbstractC20442n;
import org.dom4j.AbstractC20447s;
import org.dom4j.DocumentFactory;
import org.dom4j.p553b.AbstractC20374d;

/* loaded from: classes.dex */
public abstract class AbstractNode implements Serializable, Cloneable, AbstractC20441m {
    protected static final String[] NODE_TYPE_NAMES = {"Node", "Element", "Attribute", "Text", "CDATA", "Entity", "Entity", "ProcessingInstruction", "Comment", "Document", "DocumentType", "DocumentFragment", "Notation", "Namespace", "Unknown"};

    /* renamed from: n */
    private static final DocumentFactory f63004n = DocumentFactory.getInstance();

    public String getName() {
        return null;
    }

    public short getNodeType() {
        return (short) 14;
    }

    public AbstractC20395i getParent() {
        return null;
    }

    public String getText() {
        return null;
    }

    public boolean hasContent() {
        return false;
    }

    public boolean isReadOnly() {
        return true;
    }

    @Override // org.dom4j.AbstractC20441m
    public void setDocument(AbstractC20392f fVar) {
    }

    public void setParent(AbstractC20395i iVar) {
    }

    public boolean supportsParent() {
        return false;
    }

    @Override // org.dom4j.AbstractC20441m
    public String getNodeTypeName() {
        short nodeType = getNodeType();
        if (nodeType < 0) {
            return "Unknown";
        }
        String[] strArr = NODE_TYPE_NAMES;
        return nodeType >= strArr.length ? "Unknown" : strArr[nodeType];
    }

    public AbstractC20392f getDocument() {
        AbstractC20395i parent = getParent();
        if (parent != null) {
            return parent.getDocument();
        }
        return null;
    }

    @Override // org.dom4j.AbstractC20441m
    public String getPath() {
        return getPath(null);
    }

    @Override // org.dom4j.AbstractC20441m
    public String getUniquePath() {
        return getUniquePath(null);
    }

    @Override // org.dom4j.AbstractC20441m
    public Object clone() {
        if (isReadOnly()) {
            return this;
        }
        try {
            AbstractC20441m mVar = (AbstractC20441m) super.clone();
            mVar.setParent(null);
            mVar.setDocument(null);
            return mVar;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("This should never happen. Caught: " + e);
        }
    }

    @Override // org.dom4j.AbstractC20441m
    public AbstractC20441m detach() {
        AbstractC20395i parent = getParent();
        if (parent != null) {
            parent.remove(this);
        } else {
            AbstractC20392f document = getDocument();
            if (document != null) {
                document.remove(this);
            }
        }
        setParent(null);
        setDocument(null);
        return this;
    }

    public void setName(String str) {
        throw new UnsupportedOperationException("This node cannot be modified");
    }

    public String getStringValue() {
        return getText();
    }

    public void setText(String str) {
        throw new UnsupportedOperationException("This node cannot be modified");
    }

    public void write(Writer writer) throws IOException {
        writer.write(asXML());
    }

    @Override // org.dom4j.AbstractC20441m
    public Object selectObject(String str) {
        return createXPath(str).evaluate(this);
    }

    @Override // org.dom4j.AbstractC20441m
    public List<AbstractC20441m> selectNodes(String str) {
        return createXPath(str).selectNodes(this);
    }

    @Override // org.dom4j.AbstractC20441m
    public List<AbstractC20441m> selectNodes(String str, String str2) {
        return selectNodes(str, str2, false);
    }

    @Override // org.dom4j.AbstractC20441m
    public List<AbstractC20441m> selectNodes(String str, String str2, boolean z) {
        return createXPath(str).selectNodes(this, createXPath(str2), z);
    }

    @Override // org.dom4j.AbstractC20441m
    public AbstractC20441m selectSingleNode(String str) {
        return createXPath(str).selectSingleNode(this);
    }

    @Override // org.dom4j.AbstractC20441m
    public String valueOf(String str) {
        return createXPath(str).valueOf(this);
    }

    @Override // org.dom4j.AbstractC20441m
    public Number numberValueOf(String str) {
        return createXPath(str).numberValueOf(this);
    }

    @Override // org.dom4j.AbstractC20441m
    public boolean matches(String str) {
        return createXPathFilter(str).matches(this);
    }

    @Override // org.dom4j.AbstractC20441m
    public AbstractC20447s createXPath(String str) {
        return getDocumentFactory().createXPath(str);
    }

    public AbstractC20442n createXPathFilter(String str) {
        return getDocumentFactory().createXPathFilter(str);
    }

    public AbstractC20374d createPattern(String str) {
        return getDocumentFactory().createPattern(str);
    }

    public AbstractC20441m asXPathResult(AbstractC20395i iVar) {
        return supportsParent() ? this : createXPathResult(iVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public DocumentFactory getDocumentFactory() {
        return f63004n;
    }

    protected AbstractC20441m createXPathResult(AbstractC20395i iVar) {
        throw new RuntimeException("asXPathResult() not yet implemented fully for: " + this);
    }
}
