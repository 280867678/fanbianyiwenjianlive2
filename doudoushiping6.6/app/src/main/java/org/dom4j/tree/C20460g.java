package org.dom4j.tree;

import com.xiaomi.mipush.sdk.C16737c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.dom4j.DocumentFactory;
import org.dom4j.Namespace;
import org.dom4j.QName;

/* renamed from: org.dom4j.tree.g */
/* loaded from: classes.dex */
public class C20460g {

    /* renamed from: a */
    private DocumentFactory f63016a;

    /* renamed from: b */
    private ArrayList<Namespace> f63017b;

    /* renamed from: c */
    private ArrayList<Map<String, QName>> f63018c;

    /* renamed from: d */
    private Map<String, QName> f63019d;

    /* renamed from: e */
    private Map<String, QName> f63020e;

    /* renamed from: f */
    private Namespace f63021f;

    public C20460g() {
        this.f63017b = new ArrayList<>();
        this.f63018c = new ArrayList<>();
        this.f63020e = new HashMap();
        this.f63016a = DocumentFactory.getInstance();
    }

    public C20460g(DocumentFactory documentFactory) {
        this.f63017b = new ArrayList<>();
        this.f63018c = new ArrayList<>();
        this.f63020e = new HashMap();
        this.f63016a = documentFactory;
    }

    /* renamed from: a */
    public void m6090a(Namespace namespace) {
        this.f63017b.add(namespace);
        this.f63018c.add(null);
        this.f63019d = null;
        String prefix = namespace.getPrefix();
        if (prefix == null || prefix.length() == 0) {
            this.f63021f = namespace;
        }
    }

    /* renamed from: a */
    public Namespace m6098a() {
        return m6088b(this.f63017b.size() - 1);
    }

    /* renamed from: b */
    public int m6089b() {
        return this.f63017b.size();
    }

    /* renamed from: c */
    public void m6083c() {
        this.f63017b.clear();
        this.f63018c.clear();
        this.f63020e.clear();
        this.f63019d = null;
    }

    /* renamed from: a */
    public Namespace m6097a(int i) {
        return this.f63017b.get(i);
    }

    /* renamed from: a */
    public Namespace m6096a(String str) {
        if (str == null) {
            str = "";
        }
        for (int size = this.f63017b.size() - 1; size >= 0; size--) {
            Namespace namespace = this.f63017b.get(size);
            if (str.equals(namespace.getPrefix())) {
                return namespace;
            }
        }
        return null;
    }

    /* renamed from: b */
    public String m6087b(String str) {
        Namespace a = m6096a(str);
        if (a != null) {
            return a.getURI();
        }
        return null;
    }

    /* renamed from: b */
    public boolean m6084b(Namespace namespace) {
        Namespace namespace2;
        String prefix = namespace.getPrefix();
        if (prefix == null || prefix.length() == 0) {
            namespace2 = m6079e();
        } else {
            namespace2 = m6096a(prefix);
        }
        if (namespace2 == null) {
            return false;
        }
        if (namespace2 == namespace) {
            return true;
        }
        return namespace.getURI().equals(namespace2.getURI());
    }

    /* renamed from: a */
    public QName m6094a(String str, String str2, String str3) {
        if (str2 == null) {
            str2 = str3;
        } else if (str3 == null) {
            str3 = str2;
        }
        String str4 = "";
        if (str == null) {
            str = str4;
        }
        int indexOf = str3.indexOf(C16737c.f52579I);
        if (indexOf > 0) {
            str4 = str3.substring(0, indexOf);
            if (str2.trim().length() == 0) {
                str2 = str3.substring(indexOf + 1);
            }
        } else if (str2.trim().length() == 0) {
            str2 = str3;
        }
        return m6092a(str2, str3, m6081c(str4, str), str4);
    }

    /* renamed from: b */
    public QName m6085b(String str, String str2, String str3) {
        Namespace namespace;
        if (str3 == null) {
            str3 = str2;
        }
        Map<String, QName> g = m6077g();
        QName qName = g.get(str3);
        if (qName != null) {
            return qName;
        }
        if (str2 == null) {
            str2 = str3;
        }
        String str4 = "";
        if (str == null) {
            str = str4;
        }
        int indexOf = str3.indexOf(C16737c.f52579I);
        if (indexOf > 0) {
            str4 = str3.substring(0, indexOf);
            namespace = m6081c(str4, str);
            if (str2.trim().length() == 0) {
                str2 = str3.substring(indexOf + 1);
            }
        } else {
            namespace = Namespace.NO_NAMESPACE;
            if (str2.trim().length() == 0) {
                str2 = str3;
            }
        }
        QName a = m6092a(str2, str3, namespace, str4);
        g.put(str3, a);
        return a;
    }

    /* renamed from: a */
    public void m6095a(String str, String str2) {
        if (str2 == null) {
            str2 = "";
        }
        m6090a(m6081c(str, str2));
    }

    /* renamed from: b */
    public Namespace m6086b(String str, String str2) {
        Namespace c = m6081c(str, str2);
        m6090a(c);
        return c;
    }

    /* renamed from: c */
    public Namespace m6082c(String str) {
        if (str == null) {
            str = "";
        }
        Namespace namespace = null;
        int size = this.f63017b.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            Namespace namespace2 = this.f63017b.get(size);
            if (str.equals(namespace2.getPrefix())) {
                m6088b(size);
                namespace = namespace2;
                break;
            }
            size--;
        }
        if (namespace == null) {
            System.out.println("Warning: missing namespace prefix ignored: " + str);
        }
        return namespace;
    }

    public String toString() {
        return super.toString() + " Stack: " + this.f63017b.toString();
    }

    /* renamed from: d */
    public DocumentFactory m6080d() {
        return this.f63016a;
    }

    /* renamed from: a */
    public void m6091a(DocumentFactory documentFactory) {
        this.f63016a = documentFactory;
    }

    /* renamed from: e */
    public Namespace m6079e() {
        if (this.f63021f == null) {
            this.f63021f = m6078f();
        }
        return this.f63021f;
    }

    /* renamed from: a */
    protected QName m6092a(String str, String str2, Namespace namespace, String str3) {
        if (str3 == null || str3.length() == 0) {
            this.f63021f = null;
        }
        return m6093a(str, str2, namespace);
    }

    /* renamed from: a */
    protected QName m6093a(String str, String str2, Namespace namespace) {
        return this.f63016a.createQName(str, namespace);
    }

    /* renamed from: c */
    protected Namespace m6081c(String str, String str2) {
        return this.f63016a.createNamespace(str, str2);
    }

    /* renamed from: f */
    protected Namespace m6078f() {
        for (int size = this.f63017b.size() - 1; size >= 0; size--) {
            Namespace namespace = this.f63017b.get(size);
            if (namespace != null && (namespace.getPrefix() == null || namespace.getPrefix().length() == 0)) {
                return namespace;
            }
        }
        return null;
    }

    /* renamed from: b */
    protected Namespace m6088b(int i) {
        Namespace remove = this.f63017b.remove(i);
        this.f63018c.remove(i);
        this.f63021f = null;
        this.f63019d = null;
        return remove;
    }

    /* renamed from: g */
    protected Map<String, QName> m6077g() {
        if (this.f63019d == null) {
            int size = this.f63017b.size() - 1;
            if (size < 0) {
                this.f63019d = this.f63020e;
            } else {
                this.f63019d = this.f63018c.get(size);
                if (this.f63019d == null) {
                    this.f63019d = new HashMap();
                    this.f63018c.set(size, this.f63019d);
                }
            }
        }
        return this.f63019d;
    }
}
