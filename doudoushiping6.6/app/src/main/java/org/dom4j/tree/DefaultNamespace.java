package org.dom4j.tree;

import org.dom4j.AbstractC20395i;
import org.dom4j.Namespace;

/* loaded from: classes.dex */
public class DefaultNamespace extends Namespace {
    private AbstractC20395i parent;

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public boolean isReadOnly() {
        return false;
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public boolean supportsParent() {
        return true;
    }

    public DefaultNamespace(String str, String str2) {
        super(str, str2);
    }

    public DefaultNamespace(AbstractC20395i iVar, String str, String str2) {
        super(str, str2);
        this.parent = iVar;
    }

    @Override // org.dom4j.Namespace
    protected int createHashCode() {
        int createHashCode = super.createHashCode();
        AbstractC20395i iVar = this.parent;
        return iVar != null ? createHashCode ^ iVar.hashCode() : createHashCode;
    }

    @Override // org.dom4j.Namespace
    public boolean equals(Object obj) {
        if (!(obj instanceof DefaultNamespace) || ((DefaultNamespace) obj).parent != this.parent) {
            return false;
        }
        return super.equals(obj);
    }

    @Override // org.dom4j.Namespace
    public int hashCode() {
        return super.hashCode();
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public AbstractC20395i getParent() {
        return this.parent;
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public void setParent(AbstractC20395i iVar) {
        this.parent = iVar;
    }
}
