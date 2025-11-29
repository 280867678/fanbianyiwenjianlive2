package org.dom4j.tree;

import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.util.List;
import java.util.Map;
import org.dom4j.AbstractC20392f;
import org.dom4j.AbstractC20394h;
import org.dom4j.AbstractC20395i;
import org.dom4j.AbstractC20441m;
import org.dom4j.AbstractC20445q;
import org.dom4j.IllegalAddException;
import org.dom4j.QName;
import org.dom4j.p556io.C20397aa;
import org.dom4j.p556io.C20413m;

/* loaded from: classes.dex */
public abstract class AbstractDocument extends AbstractBranch implements AbstractC20392f {
    protected String encoding;

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public AbstractC20441m asXPathResult(AbstractC20395i iVar) {
        return this;
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public AbstractC20392f getDocument() {
        return this;
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public short getNodeType() {
        return (short) 9;
    }

    @Override // org.dom4j.AbstractC20441m
    public String getPath(AbstractC20395i iVar) {
        return "/";
    }

    @Override // org.dom4j.AbstractC20441m
    public String getUniquePath(AbstractC20395i iVar) {
        return "/";
    }

    @Override // org.dom4j.AbstractC20392f
    public String getXMLEncoding() {
        return null;
    }

    protected abstract void rootElementAdded(AbstractC20395i iVar);

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public String getStringValue() {
        AbstractC20395i rootElement = getRootElement();
        return rootElement != null ? rootElement.getStringValue() : "";
    }

    @Override // org.dom4j.AbstractC20441m
    public String asXML() {
        C20413m mVar = new C20413m();
        mVar.m6400b(this.encoding);
        try {
            StringWriter stringWriter = new StringWriter();
            C20397aa aaVar = new C20397aa(stringWriter, mVar);
            aaVar.m6589a((AbstractC20392f) this);
            aaVar.m6563f();
            return stringWriter.toString();
        } catch (IOException e) {
            throw new RuntimeException("IOException while generating textual representation: " + e.getMessage());
        }
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public void write(Writer writer) throws IOException {
        C20413m mVar = new C20413m();
        mVar.m6400b(this.encoding);
        new C20397aa(writer, mVar).m6589a((AbstractC20392f) this);
    }

    @Override // org.dom4j.AbstractC20441m
    public void accept(AbstractC20445q qVar) {
        qVar.mo6150a(this);
        AbstractC20394h docType = getDocType();
        if (docType != null) {
            qVar.mo6149a(docType);
        }
        List<AbstractC20441m> content = content();
        if (content != null) {
            for (AbstractC20441m mVar : content) {
                mVar.accept(qVar);
            }
        }
    }

    public String toString() {
        return super.toString() + " [Document: name " + getName() + "]";
    }

    @Override // org.dom4j.AbstractC20368b
    public void normalize() {
        AbstractC20395i rootElement = getRootElement();
        if (rootElement != null) {
            rootElement.normalize();
        }
    }

    @Override // org.dom4j.AbstractC20392f
    public AbstractC20392f addComment(String str) {
        add(getDocumentFactory().createComment(str));
        return this;
    }

    @Override // org.dom4j.AbstractC20392f
    public AbstractC20392f addProcessingInstruction(String str, String str2) {
        add(getDocumentFactory().createProcessingInstruction(str, str2));
        return this;
    }

    @Override // org.dom4j.AbstractC20392f
    public AbstractC20392f addProcessingInstruction(String str, Map<String, String> map) {
        add(getDocumentFactory().createProcessingInstruction(str, map));
        return this;
    }

    @Override // org.dom4j.tree.AbstractBranch, org.dom4j.AbstractC20368b
    public AbstractC20395i addElement(String str) {
        AbstractC20395i createElement = getDocumentFactory().createElement(str);
        add(createElement);
        return createElement;
    }

    @Override // org.dom4j.tree.AbstractBranch, org.dom4j.AbstractC20368b
    public AbstractC20395i addElement(String str, String str2) {
        AbstractC20395i createElement = getDocumentFactory().createElement(str, str2);
        add(createElement);
        return createElement;
    }

    @Override // org.dom4j.tree.AbstractBranch, org.dom4j.AbstractC20368b
    public AbstractC20395i addElement(QName qName) {
        AbstractC20395i createElement = getDocumentFactory().createElement(qName);
        add(createElement);
        return createElement;
    }

    @Override // org.dom4j.AbstractC20392f
    public void setRootElement(AbstractC20395i iVar) {
        clearContent();
        if (iVar != null) {
            super.add(iVar);
            rootElementAdded(iVar);
        }
    }

    @Override // org.dom4j.tree.AbstractBranch, org.dom4j.AbstractC20368b
    public void add(AbstractC20395i iVar) {
        checkAddElementAllowed(iVar);
        super.add(iVar);
        rootElementAdded(iVar);
    }

    @Override // org.dom4j.tree.AbstractBranch, org.dom4j.AbstractC20368b
    public boolean remove(AbstractC20395i iVar) {
        boolean remove = super.remove(iVar);
        if (getRootElement() != null && remove) {
            setRootElement(null);
        }
        iVar.setDocument(null);
        return remove;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.dom4j.tree.AbstractBranch
    public void childAdded(AbstractC20441m mVar) {
        if (mVar != null) {
            mVar.setDocument(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.dom4j.tree.AbstractBranch
    public void childRemoved(AbstractC20441m mVar) {
        if (mVar != null) {
            mVar.setDocument(null);
        }
    }

    protected void checkAddElementAllowed(AbstractC20395i iVar) {
        AbstractC20395i rootElement = getRootElement();
        if (rootElement != null) {
            throw new IllegalAddException(this, iVar, "Cannot add another element to this Document as it already has a root element of: " + rootElement.getQualifiedName());
        }
    }

    @Override // org.dom4j.AbstractC20392f
    public void setXMLEncoding(String str) {
        this.encoding = str;
    }
}
