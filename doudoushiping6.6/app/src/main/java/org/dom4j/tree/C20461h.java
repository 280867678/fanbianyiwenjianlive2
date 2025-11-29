package org.dom4j.tree;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import org.dom4j.DocumentFactory;
import org.dom4j.Namespace;
import org.dom4j.QName;

/* renamed from: org.dom4j.tree.h */
/* loaded from: classes.dex */
public class C20461h {

    /* renamed from: a */
    protected Map<String, QName> f63022a = Collections.synchronizedMap(new WeakHashMap());

    /* renamed from: b */
    protected Map<Namespace, Map<String, QName>> f63023b = Collections.synchronizedMap(new WeakHashMap());

    /* renamed from: c */
    private DocumentFactory f63024c;

    public C20461h() {
    }

    public C20461h(DocumentFactory documentFactory) {
        this.f63024c = documentFactory;
    }

    /* renamed from: a */
    public List<QName> m6076a() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.f63022a) {
            arrayList.addAll(this.f63022a.values());
        }
        synchronized (this.f63023b) {
            for (Map<String, QName> map : this.f63023b.values()) {
                arrayList.addAll(map.values());
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public QName m6075a(String str) {
        QName qName;
        if (str != null) {
            qName = this.f63022a.get(str);
        } else {
            qName = null;
            str = "";
        }
        if (qName != null) {
            return qName;
        }
        QName b = m6068b(str);
        b.setDocumentFactory(this.f63024c);
        this.f63022a.put(str, b);
        return b;
    }

    /* renamed from: a */
    public QName m6073a(String str, Namespace namespace) {
        QName qName;
        Map<String, QName> a = m6071a(namespace);
        if (str != null) {
            qName = a.get(str);
        } else {
            qName = null;
            str = "";
        }
        if (qName != null) {
            return qName;
        }
        QName b = m6067b(str, namespace);
        b.setDocumentFactory(this.f63024c);
        a.put(str, b);
        return b;
    }

    /* renamed from: a */
    public QName m6072a(String str, Namespace namespace, String str2) {
        QName qName;
        Map<String, QName> a = m6071a(namespace);
        if (str != null) {
            qName = a.get(str);
        } else {
            qName = null;
            str = "";
        }
        if (qName != null) {
            return qName;
        }
        QName b = m6066b(str, namespace, str2);
        b.setDocumentFactory(this.f63024c);
        a.put(str, b);
        return b;
    }

    /* renamed from: a */
    public QName m6074a(String str, String str2) {
        int indexOf = str.indexOf(58);
        if (indexOf < 0) {
            return m6073a(str, Namespace.get(str2));
        }
        if (indexOf != 0) {
            return m6073a(str.substring(indexOf + 1), Namespace.get(str.substring(0, indexOf), str2));
        }
        throw new IllegalArgumentException("Qualified name cannot start with ':'.");
    }

    /* renamed from: a */
    public QName m6070a(QName qName) {
        return m6072a(qName.getName(), qName.getNamespace(), qName.getQualifiedName());
    }

    /* renamed from: a */
    protected Map<String, QName> m6071a(Namespace namespace) {
        if (namespace == Namespace.NO_NAMESPACE) {
            return this.f63022a;
        }
        Map<String, QName> map = null;
        if (namespace != null) {
            map = this.f63023b.get(namespace);
        }
        if (map != null) {
            return map;
        }
        Map<String, QName> b = m6069b();
        this.f63023b.put(namespace, b);
        return b;
    }

    /* renamed from: b */
    protected Map<String, QName> m6069b() {
        return Collections.synchronizedMap(new HashMap());
    }

    /* renamed from: b */
    protected QName m6068b(String str) {
        return new QName(str);
    }

    /* renamed from: b */
    protected QName m6067b(String str, Namespace namespace) {
        return new QName(str, namespace);
    }

    /* renamed from: b */
    protected QName m6066b(String str, Namespace namespace, String str2) {
        return new QName(str, namespace, str2);
    }
}
