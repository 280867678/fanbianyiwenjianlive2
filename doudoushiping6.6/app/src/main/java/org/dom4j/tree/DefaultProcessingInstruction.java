package org.dom4j.tree;

import java.util.Map;
import org.dom4j.AbstractC20395i;

/* loaded from: classes.dex */
public class DefaultProcessingInstruction extends FlyweightProcessingInstruction {
    private AbstractC20395i parent;

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public boolean isReadOnly() {
        return false;
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public boolean supportsParent() {
        return true;
    }

    public DefaultProcessingInstruction(String str, Map<String, String> map) {
        super(str, map);
    }

    public DefaultProcessingInstruction(String str, String str2) {
        super(str, str2);
    }

    public DefaultProcessingInstruction(AbstractC20395i iVar, String str, String str2) {
        super(str, str2);
        this.parent = iVar;
    }

    @Override // org.dom4j.tree.FlyweightProcessingInstruction, org.dom4j.AbstractC20443o
    public void setTarget(String str) {
        this.target = str;
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public void setText(String str) {
        this.text = str;
        this.values = parseValues(str);
    }

    @Override // org.dom4j.tree.AbstractProcessingInstruction, org.dom4j.AbstractC20443o
    public void setValues(Map<String, String> map) {
        this.values = map;
        this.text = toString(map);
    }

    @Override // org.dom4j.tree.AbstractProcessingInstruction, org.dom4j.AbstractC20443o
    public void setValue(String str, String str2) {
        this.values.put(str, str2);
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
