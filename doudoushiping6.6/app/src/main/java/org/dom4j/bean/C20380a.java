package org.dom4j.bean;

import java.util.AbstractList;
import org.dom4j.AbstractC20362a;
import org.dom4j.QName;

/* renamed from: org.dom4j.bean.a */
/* loaded from: classes.dex */
public class C20380a extends AbstractList<AbstractC20362a> {

    /* renamed from: a */
    private BeanElement f62734a;

    /* renamed from: b */
    private C20381b f62735b;

    /* renamed from: c */
    private BeanAttribute[] f62736c;

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        return false;
    }

    public C20380a(BeanElement beanElement, C20381b bVar) {
        this.f62734a = beanElement;
        this.f62735b = bVar;
        this.f62736c = new BeanAttribute[bVar.m6787a()];
    }

    public C20380a(BeanElement beanElement) {
        this.f62734a = beanElement;
        Object data = beanElement.getData();
        this.f62735b = C20381b.m6783a(data != null ? data.getClass() : null);
        this.f62736c = new BeanAttribute[this.f62735b.m6787a()];
    }

    /* renamed from: a */
    public BeanAttribute m6796a(String str) {
        return m6799a(this.f62735b.m6781a(str));
    }

    /* renamed from: a */
    public BeanAttribute m6795a(QName qName) {
        return m6799a(this.f62735b.m6780a(qName));
    }

    /* renamed from: a */
    public BeanAttribute m6799a(int i) {
        if (i < 0) {
            return null;
        }
        BeanAttribute[] beanAttributeArr = this.f62736c;
        if (i > beanAttributeArr.length) {
            return null;
        }
        BeanAttribute beanAttribute = beanAttributeArr[i];
        if (beanAttribute != null) {
            return beanAttribute;
        }
        BeanAttribute a = m6793a(this.f62734a, i);
        this.f62736c[i] = a;
        return a;
    }

    /* renamed from: a */
    public BeanElement m6800a() {
        return this.f62734a;
    }

    /* renamed from: b */
    public QName m6792b(int i) {
        return this.f62735b.m6786a(i);
    }

    /* renamed from: c */
    public Object m6790c(int i) {
        return this.f62735b.m6785a(i, this.f62734a.getData());
    }

    /* renamed from: a */
    public void m6798a(int i, Object obj) {
        this.f62735b.m6784a(i, this.f62734a.getData(), obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f62736c.length;
    }

    /* renamed from: d */
    public BeanAttribute get(int i) {
        BeanAttribute beanAttribute = this.f62736c[i];
        if (beanAttribute != null) {
            return beanAttribute;
        }
        BeanAttribute a = m6793a(this.f62734a, i);
        this.f62736c[i] = a;
        return a;
    }

    /* renamed from: a */
    public boolean m6794a(BeanAttribute beanAttribute) {
        throw new UnsupportedOperationException("add(Object) unsupported");
    }

    /* renamed from: a */
    public void m6797a(int i, BeanAttribute beanAttribute) {
        throw new UnsupportedOperationException("add(int,Object) unsupported");
    }

    /* renamed from: b */
    public BeanAttribute m6791b(int i, BeanAttribute beanAttribute) {
        throw new UnsupportedOperationException("set(int,Object) unsupported");
    }

    /* renamed from: e */
    public BeanAttribute remove(int i) {
        BeanAttribute d = get(i);
        d.setValue(null);
        return d;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        BeanAttribute[] beanAttributeArr;
        for (BeanAttribute beanAttribute : this.f62736c) {
            if (beanAttribute != null) {
                beanAttribute.setValue(null);
            }
        }
    }

    /* renamed from: a */
    protected BeanAttribute m6793a(BeanElement beanElement, int i) {
        return new BeanAttribute(this, i);
    }
}
