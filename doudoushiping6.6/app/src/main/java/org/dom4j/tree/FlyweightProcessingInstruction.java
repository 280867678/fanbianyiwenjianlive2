package org.dom4j.tree;

import java.util.Collections;
import java.util.Map;
import org.dom4j.AbstractC20395i;
import org.dom4j.AbstractC20441m;

/* loaded from: classes.dex */
public class FlyweightProcessingInstruction extends AbstractProcessingInstruction {
    protected String target;
    protected String text;
    protected Map<String, String> values;

    public FlyweightProcessingInstruction() {
    }

    public FlyweightProcessingInstruction(String str, Map<String, String> map) {
        this.target = str;
        this.values = map;
        this.text = toString(map);
    }

    public FlyweightProcessingInstruction(String str, String str2) {
        this.target = str;
        this.text = str2;
        this.values = parseValues(str2);
    }

    @Override // org.dom4j.AbstractC20443o
    public String getTarget() {
        return this.target;
    }

    public void setTarget(String str) {
        throw new UnsupportedOperationException("This PI is read-only and cannot be modified");
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public String getText() {
        return this.text;
    }

    @Override // org.dom4j.AbstractC20443o
    public String getValue(String str) {
        String str2 = this.values.get(str);
        return str2 == null ? "" : str2;
    }

    @Override // org.dom4j.AbstractC20443o
    public Map<String, String> getValues() {
        return Collections.unmodifiableMap(this.values);
    }

    @Override // org.dom4j.tree.AbstractNode
    protected AbstractC20441m createXPathResult(AbstractC20395i iVar) {
        return new DefaultProcessingInstruction(iVar, getTarget(), getText());
    }
}
