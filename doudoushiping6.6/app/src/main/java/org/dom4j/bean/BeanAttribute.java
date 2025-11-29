package org.dom4j.bean;

import org.dom4j.AbstractC20395i;
import org.dom4j.QName;
import org.dom4j.tree.AbstractAttribute;

/* loaded from: classes.dex */
public class BeanAttribute extends AbstractAttribute {
    private final C20380a beanList;
    private final int index;

    public BeanAttribute(C20380a aVar, int i) {
        this.beanList = aVar;
        this.index = i;
    }

    @Override // org.dom4j.AbstractC20362a
    public QName getQName() {
        return this.beanList.m6792b(this.index);
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public AbstractC20395i getParent() {
        return this.beanList.m6800a();
    }

    @Override // org.dom4j.AbstractC20362a
    public String getValue() {
        Object data = getData();
        if (data != null) {
            return data.toString();
        }
        return null;
    }

    @Override // org.dom4j.tree.AbstractAttribute, org.dom4j.AbstractC20362a
    public void setValue(String str) {
        this.beanList.m6798a(this.index, str);
    }

    @Override // org.dom4j.tree.AbstractAttribute, org.dom4j.AbstractC20362a
    public Object getData() {
        return this.beanList.m6790c(this.index);
    }

    @Override // org.dom4j.tree.AbstractAttribute, org.dom4j.AbstractC20362a
    public void setData(Object obj) {
        this.beanList.m6798a(this.index, obj);
    }
}
