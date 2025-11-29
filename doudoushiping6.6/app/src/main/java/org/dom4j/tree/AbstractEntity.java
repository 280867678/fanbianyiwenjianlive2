package org.dom4j.tree;

import com.alipay.sdk.p086g.C2773a;
import com.alipay.sdk.util.C2794j;
import java.io.IOException;
import java.io.Writer;
import org.dom4j.AbstractC20395i;
import org.dom4j.AbstractC20440l;
import org.dom4j.AbstractC20445q;

/* loaded from: classes.dex */
public abstract class AbstractEntity extends AbstractNode implements AbstractC20440l {
    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public short getNodeType() {
        return (short) 5;
    }

    @Override // org.dom4j.AbstractC20441m
    public String getPath(AbstractC20395i iVar) {
        AbstractC20395i parent = getParent();
        if (parent == null || parent == iVar) {
            return "text()";
        }
        return parent.getPath(iVar) + "/text()";
    }

    @Override // org.dom4j.AbstractC20441m
    public String getUniquePath(AbstractC20395i iVar) {
        AbstractC20395i parent = getParent();
        if (parent == null || parent == iVar) {
            return "text()";
        }
        return parent.getUniquePath(iVar) + "/text()";
    }

    public String toString() {
        return super.toString() + " [Entity: &" + getName() + ";]";
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public String getStringValue() {
        return C2773a.f5664b + getName() + C2794j.f5764b;
    }

    @Override // org.dom4j.AbstractC20441m
    public String asXML() {
        return C2773a.f5664b + getName() + C2794j.f5764b;
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public void write(Writer writer) throws IOException {
        writer.write(C2773a.f5664b);
        writer.write(getName());
        writer.write(C2794j.f5764b);
    }

    @Override // org.dom4j.AbstractC20441m
    public void accept(AbstractC20445q qVar) {
        qVar.mo6147a(this);
    }
}
