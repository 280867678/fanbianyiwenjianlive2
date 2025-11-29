package org.dom4j.bean;

import java.beans.IntrospectionException;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import org.dom4j.DocumentFactory;
import org.dom4j.QName;

/* renamed from: org.dom4j.bean.b */
/* loaded from: classes.dex */
public class C20381b {

    /* renamed from: a */
    protected static final Object[] f62737a = new Object[0];

    /* renamed from: b */
    private static Map<Class<?>, C20381b> f62738b = new HashMap();

    /* renamed from: c */
    private static final DocumentFactory f62739c = BeanDocumentFactory.getInstance();

    /* renamed from: d */
    private Class<?> f62740d;

    /* renamed from: e */
    private PropertyDescriptor[] f62741e;

    /* renamed from: f */
    private QName[] f62742f;

    /* renamed from: g */
    private Method[] f62743g;

    /* renamed from: h */
    private Method[] f62744h;

    /* renamed from: i */
    private Map<Object, Integer> f62745i = new HashMap();

    /* renamed from: a */
    protected void m6782a(Exception exc) {
    }

    public C20381b(Class<?> cls) {
        this.f62740d = cls;
        if (cls != null) {
            try {
                this.f62741e = Introspector.getBeanInfo(cls).getPropertyDescriptors();
            } catch (IntrospectionException e) {
                m6782a((Exception) e);
            }
        }
        if (this.f62741e == null) {
            this.f62741e = new PropertyDescriptor[0];
        }
        int length = this.f62741e.length;
        this.f62742f = new QName[length];
        this.f62743g = new Method[length];
        this.f62744h = new Method[length];
        for (int i = 0; i < length; i++) {
            PropertyDescriptor propertyDescriptor = this.f62741e[i];
            String name = propertyDescriptor.getName();
            QName createQName = f62739c.createQName(name);
            this.f62742f[i] = createQName;
            this.f62743g[i] = propertyDescriptor.getReadMethod();
            this.f62744h[i] = propertyDescriptor.getWriteMethod();
            this.f62745i.put(name, Integer.valueOf(i));
            this.f62745i.put(createQName, Integer.valueOf(i));
        }
    }

    /* renamed from: a */
    public static C20381b m6783a(Class<?> cls) {
        C20381b bVar = f62738b.get(cls);
        if (bVar != null) {
            return bVar;
        }
        C20381b bVar2 = new C20381b(cls);
        f62738b.put(cls, bVar2);
        return bVar2;
    }

    /* renamed from: a */
    public int m6787a() {
        return this.f62741e.length;
    }

    /* renamed from: a */
    public C20380a m6779a(BeanElement beanElement) {
        return new C20380a(beanElement, this);
    }

    /* renamed from: a */
    public QName m6786a(int i) {
        return this.f62742f[i];
    }

    /* renamed from: a */
    public int m6781a(String str) {
        Integer num = this.f62745i.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    /* renamed from: a */
    public int m6780a(QName qName) {
        Integer num = this.f62745i.get(qName);
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    /* renamed from: a */
    public Object m6785a(int i, Object obj) {
        try {
            return this.f62743g[i].invoke(obj, f62737a);
        } catch (Exception e) {
            m6782a(e);
            return null;
        }
    }

    /* renamed from: a */
    public void m6784a(int i, Object obj, Object obj2) {
        try {
            this.f62744h[i].invoke(obj, obj2);
        } catch (Exception e) {
            m6782a(e);
        }
    }
}
