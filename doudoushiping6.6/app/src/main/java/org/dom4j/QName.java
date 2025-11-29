package org.dom4j;

import com.xiaomi.mipush.sdk.C16737c;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.regex.Pattern;
import org.dom4j.tree.C20461h;
import org.dom4j.util.AbstractC20468f;

/* loaded from: classes.dex */
public class QName implements Serializable {

    /* renamed from: a */
    private static AbstractC20468f<C20461h> f62681a = null;

    /* renamed from: b */
    private static final String f62682b = "_A-Za-zÀ-ÖØ-öø-˿Ͱ-ͽ\u037f-\u1fff\u200c-\u200d⁰-\u218fⰀ-\u2fef、-\ud7ff豈-\ufdcfﷰ-�";

    /* renamed from: c */
    private static final String f62683c = "_A-Za-zÀ-ÖØ-öø-˿Ͱ-ͽ\u037f-\u1fff\u200c-\u200d⁰-\u218fⰀ-\u2fef、-\ud7ff豈-\ufdcfﷰ-�-.0-9·̀-ͯ‿-⁀";
    private DocumentFactory documentFactory;

    /* renamed from: h */
    private transient Namespace f62688h;
    private int hashCode;
    private String name;
    private String qualifiedName;

    /* renamed from: e */
    private static final Pattern f62685e = Pattern.compile("[:_A-Za-zÀ-ÖØ-öø-˿Ͱ-ͽ\u037f-\u1fff\u200c-\u200d⁰-\u218fⰀ-\u2fef、-\ud7ff豈-\ufdcfﷰ-�][:_A-Za-zÀ-ÖØ-öø-˿Ͱ-ͽ\u037f-\u1fff\u200c-\u200d⁰-\u218fⰀ-\u2fef、-\ud7ff豈-\ufdcfﷰ-�-.0-9·̀-ͯ‿-⁀]*");

    /* renamed from: d */
    private static final String f62684d = "[_A-Za-zÀ-ÖØ-öø-˿Ͱ-ͽ\u037f-\u1fff\u200c-\u200d⁰-\u218fⰀ-\u2fef、-\ud7ff豈-\ufdcfﷰ-�][_A-Za-zÀ-ÖØ-öø-˿Ͱ-ͽ\u037f-\u1fff\u200c-\u200d⁰-\u218fⰀ-\u2fef、-\ud7ff豈-\ufdcfﷰ-�-.0-9·̀-ͯ‿-⁀]*";

    /* renamed from: f */
    private static final Pattern f62686f = Pattern.compile(f62684d);

    /* renamed from: g */
    private static final Pattern f62687g = Pattern.compile("(?:[_A-Za-zÀ-ÖØ-öø-˿Ͱ-ͽ\u037f-\u1fff\u200c-\u200d⁰-\u218fⰀ-\u2fef、-\ud7ff豈-\ufdcfﷰ-�][_A-Za-zÀ-ÖØ-öø-˿Ͱ-ͽ\u037f-\u1fff\u200c-\u200d⁰-\u218fⰀ-\u2fef、-\ud7ff豈-\ufdcfﷰ-�-.0-9·̀-ͯ‿-⁀]*:)?[_A-Za-zÀ-ÖØ-öø-˿Ͱ-ͽ\u037f-\u1fff\u200c-\u200d⁰-\u218fⰀ-\u2fef、-\ud7ff豈-\ufdcfﷰ-�][_A-Za-zÀ-ÖØ-öø-˿Ͱ-ͽ\u037f-\u1fff\u200c-\u200d⁰-\u218fⰀ-\u2fef、-\ud7ff豈-\ufdcfﷰ-�-.0-9·̀-ͯ‿-⁀]*");

    static {
        Class<?> cls = null;
        try {
            try {
                cls = Class.forName(System.getProperty("org.dom4j.QName.singleton.strategy", "org.dom4j.util.SimpleSingleton"));
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            cls = Class.forName("org.dom4j.util.SimpleSingleton");
        }
        try {
            f62681a = (AbstractC20468f) cls.newInstance();
            f62681a.mo6024a(C20461h.class.getName());
        } catch (Exception unused3) {
        }
    }

    public QName(String str) {
        this(str, Namespace.NO_NAMESPACE);
    }

    public QName(String str, Namespace namespace) {
        this.name = str == null ? "" : str;
        this.f62688h = namespace == null ? Namespace.NO_NAMESPACE : namespace;
        if (this.f62688h.equals(Namespace.NO_NAMESPACE)) {
            m6892a(this.name);
        } else {
            validateNCName(this.name);
        }
    }

    public QName(String str, Namespace namespace, String str2) {
        this.name = str == null ? "" : str;
        this.qualifiedName = str2;
        this.f62688h = namespace == null ? Namespace.NO_NAMESPACE : namespace;
        validateNCName(this.name);
        m6891b(this.qualifiedName);
    }

    public static QName get(String str) {
        return m6893a().m6075a(str);
    }

    public static QName get(String str, Namespace namespace) {
        return m6893a().m6073a(str, namespace);
    }

    public static QName get(String str, String str2, String str3) {
        if ((str2 == null || str2.length() == 0) && str3 == null) {
            return get(str);
        }
        if (str2 == null || str2.length() == 0) {
            return m6893a().m6073a(str, Namespace.get(str3));
        }
        if (str3 == null) {
            return get(str);
        }
        return m6893a().m6073a(str, Namespace.get(str2, str3));
    }

    public static QName get(String str, String str2) {
        if (str2 == null) {
            return m6893a().m6075a(str);
        }
        return m6893a().m6074a(str, str2);
    }

    public static QName get(String str, Namespace namespace, String str2) {
        return m6893a().m6072a(str, namespace, str2);
    }

    public String getName() {
        return this.name;
    }

    public String getQualifiedName() {
        if (this.qualifiedName == null) {
            String namespacePrefix = getNamespacePrefix();
            if (namespacePrefix == null || namespacePrefix.length() <= 0) {
                this.qualifiedName = this.name;
            } else {
                this.qualifiedName = namespacePrefix + C16737c.f52579I + this.name;
            }
        }
        return this.qualifiedName;
    }

    public Namespace getNamespace() {
        return this.f62688h;
    }

    public String getNamespacePrefix() {
        Namespace namespace = this.f62688h;
        return namespace == null ? "" : namespace.getPrefix();
    }

    public String getNamespaceURI() {
        Namespace namespace = this.f62688h;
        return namespace == null ? "" : namespace.getURI();
    }

    public int hashCode() {
        if (this.hashCode == 0) {
            this.hashCode = getName().hashCode() ^ getNamespaceURI().hashCode();
            if (this.hashCode == 0) {
                this.hashCode = 47806;
            }
        }
        return this.hashCode;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof QName) {
            QName qName = (QName) obj;
            return hashCode() == qName.hashCode() && getName().equals(qName.getName()) && getNamespaceURI().equals(qName.getNamespaceURI());
        }
        return false;
    }

    public String toString() {
        return super.toString() + " [name: " + getName() + " namespace: \"" + getNamespace() + "\"]";
    }

    public DocumentFactory getDocumentFactory() {
        return this.documentFactory;
    }

    public void setDocumentFactory(DocumentFactory documentFactory) {
        this.documentFactory = documentFactory;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.f62688h.getPrefix());
        objectOutputStream.writeObject(this.f62688h.getURI());
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        this.f62688h = Namespace.get((String) objectInputStream.readObject(), (String) objectInputStream.readObject());
    }

    /* renamed from: a */
    private static C20461h m6893a() {
        return f62681a.mo6023b();
    }

    /* renamed from: a */
    private static void m6892a(String str) {
        if (!f62685e.matcher(str).matches()) {
            throw new IllegalArgumentException(String.format("Illegal character in name: '%s'.", str));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static void validateNCName(String str) {
        if (!f62686f.matcher(str).matches()) {
            throw new IllegalArgumentException(String.format("Illegal character in local name: '%s'.", str));
        }
    }

    /* renamed from: b */
    private static void m6891b(String str) {
        if (!f62687g.matcher(str).matches()) {
            throw new IllegalArgumentException(String.format("Illegal character in qualified name: '%s'.", str));
        }
    }
}
