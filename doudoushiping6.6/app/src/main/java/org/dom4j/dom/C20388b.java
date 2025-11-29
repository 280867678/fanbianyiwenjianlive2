package org.dom4j.dom;

import java.io.PrintStream;
import java.util.List;
import org.dom4j.AbstractC20368b;
import org.dom4j.AbstractC20384d;
import org.dom4j.AbstractC20392f;
import org.dom4j.AbstractC20394h;
import org.dom4j.AbstractC20395i;
import org.dom4j.AbstractC20441m;
import org.w3c.dom.Attr;
import org.w3c.dom.DOMException;
import org.w3c.dom.Document;
import org.w3c.dom.DocumentType;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.Text;

/* renamed from: org.dom4j.dom.b */
/* loaded from: classes.dex */
public class C20388b {

    /* renamed from: b */
    static final /* synthetic */ boolean f62776b = !C20388b.class.desiredAssertionStatus();

    /* renamed from: a */
    public static final NodeList f62775a = new C20390a();

    /* renamed from: org.dom4j.dom.b$a */
    /* loaded from: classes.dex */
    public static class C20390a implements NodeList {
        @Override // org.w3c.dom.NodeList
        public int getLength() {
            return 0;
        }

        @Override // org.w3c.dom.NodeList
        public Node item(int i) {
            return null;
        }
    }

    /* renamed from: a */
    public static String m6709a(AbstractC20441m mVar) {
        return null;
    }

    /* renamed from: a */
    public static boolean m6707a(AbstractC20441m mVar, String str, String str2) {
        return false;
    }

    /* renamed from: b */
    public static String m6699b(AbstractC20441m mVar) {
        return null;
    }

    /* renamed from: b */
    public static boolean m6697b(AbstractC20441m mVar, String str, String str2) {
        return false;
    }

    /* renamed from: b */
    public static boolean m6694b(Node node, Node node2) {
        return node == node2;
    }

    /* renamed from: c */
    public static String m6692c(AbstractC20441m mVar) {
        return null;
    }

    /* renamed from: g */
    public static Node m6688g(AbstractC20441m mVar) {
        return null;
    }

    /* renamed from: h */
    public static Node m6687h(AbstractC20441m mVar) {
        return null;
    }

    /* renamed from: k */
    public static NamedNodeMap m6684k(AbstractC20441m mVar) {
        return null;
    }

    /* renamed from: m */
    public static boolean m6682m(AbstractC20441m mVar) {
        return false;
    }

    protected C20388b() {
    }

    /* renamed from: a */
    public static void m6708a(AbstractC20441m mVar, String str) throws DOMException {
        m6721a();
    }

    /* renamed from: d */
    public static String m6691d(AbstractC20441m mVar) throws DOMException {
        return mVar.getText();
    }

    /* renamed from: b */
    public static void m6698b(AbstractC20441m mVar, String str) throws DOMException {
        mVar.setText(str);
    }

    /* renamed from: e */
    public static Node m6690e(AbstractC20441m mVar) {
        return m6679p(mVar.getParent());
    }

    /* renamed from: f */
    public static NodeList m6689f(AbstractC20441m mVar) {
        return f62775a;
    }

    /* renamed from: i */
    public static Node m6686i(AbstractC20441m mVar) {
        int indexOf;
        AbstractC20395i parent = mVar.getParent();
        if (parent == null || (indexOf = parent.indexOf(mVar)) <= 0) {
            return null;
        }
        return m6679p(parent.node(indexOf - 1));
    }

    /* renamed from: j */
    public static Node m6685j(AbstractC20441m mVar) {
        int indexOf;
        int i;
        AbstractC20395i parent = mVar.getParent();
        if (parent == null || (indexOf = parent.indexOf(mVar)) < 0 || (i = indexOf + 1) >= parent.nodeCount()) {
            return null;
        }
        return m6679p(parent.node(i));
    }

    /* renamed from: l */
    public static Document m6683l(AbstractC20441m mVar) {
        return m6711a(mVar.getDocument());
    }

    /* renamed from: a */
    public static Node m6705a(AbstractC20441m mVar, Node node, Node node2) throws DOMException {
        if (!(mVar instanceof AbstractC20368b)) {
            throw new DOMException((short) 3, "Children not allowed for this node: " + mVar);
        } else if (f62776b || (node instanceof AbstractC20441m)) {
            AbstractC20368b bVar = (AbstractC20368b) mVar;
            List<AbstractC20441m> content = bVar.content();
            int indexOf = content.indexOf(node2);
            if (indexOf < 0) {
                bVar.add((AbstractC20441m) node);
            } else {
                content.add(indexOf, (AbstractC20441m) node);
            }
            return node;
        } else {
            throw new AssertionError();
        }
    }

    /* renamed from: b */
    public static Node m6695b(AbstractC20441m mVar, Node node, Node node2) throws DOMException {
        if (mVar instanceof AbstractC20368b) {
            List<AbstractC20441m> content = ((AbstractC20368b) mVar).content();
            if (f62776b || (node instanceof AbstractC20441m)) {
                int indexOf = content.indexOf(node2);
                if (indexOf >= 0) {
                    content.set(indexOf, (AbstractC20441m) node);
                    return node2;
                }
                throw new DOMException((short) 8, "Tried to replace a non existing child for node: " + mVar);
            }
            throw new AssertionError();
        }
        throw new DOMException((short) 3, "Children not allowed for this node: " + mVar);
    }

    /* renamed from: a */
    public static Node m6706a(AbstractC20441m mVar, Node node) throws DOMException {
        if (mVar instanceof AbstractC20368b) {
            ((AbstractC20368b) mVar).remove((AbstractC20441m) node);
            return node;
        }
        throw new DOMException((short) 3, "Children not allowed for this node: " + mVar);
    }

    /* renamed from: b */
    public static Node m6696b(AbstractC20441m mVar, Node node) throws DOMException {
        if (mVar instanceof AbstractC20368b) {
            AbstractC20368b bVar = (AbstractC20368b) mVar;
            Node parentNode = node.getParentNode();
            if (parentNode != null) {
                parentNode.removeChild(node);
            }
            bVar.add((AbstractC20441m) node);
            return node;
        }
        throw new DOMException((short) 3, "Children not allowed for this node: " + mVar);
    }

    /* renamed from: a */
    public static Node m6704a(AbstractC20441m mVar, boolean z) {
        return m6679p((AbstractC20441m) mVar.clone());
    }

    /* renamed from: n */
    public static void m6681n(AbstractC20441m mVar) {
        m6721a();
    }

    /* renamed from: o */
    public static boolean m6680o(AbstractC20441m mVar) {
        return mVar != null && (mVar instanceof AbstractC20395i) && ((AbstractC20395i) mVar).attributeCount() > 0;
    }

    /* renamed from: a */
    public static String m6716a(AbstractC20384d dVar) throws DOMException {
        return dVar.getText();
    }

    /* renamed from: a */
    public static void m6712a(AbstractC20384d dVar, String str) throws DOMException {
        dVar.setText(str);
    }

    /* renamed from: b */
    public static int m6702b(AbstractC20384d dVar) {
        String text = dVar.getText();
        if (text != null) {
            return text.length();
        }
        return 0;
    }

    /* renamed from: a */
    public static String m6715a(AbstractC20384d dVar, int i, int i2) throws DOMException {
        if (i2 >= 0) {
            String text = dVar.getText();
            int length = text != null ? text.length() : 0;
            if (i < 0 || i >= length) {
                throw new DOMException((short) 1, "No text at offset: " + i);
            }
            int i3 = i2 + i;
            if (i3 > length) {
                return text.substring(i);
            }
            return text.substring(i, i3);
        }
        throw new DOMException((short) 1, "Illegal value for count: " + i2);
    }

    /* renamed from: b */
    public static void m6700b(AbstractC20384d dVar, String str) throws DOMException {
        if (!dVar.isReadOnly()) {
            String text = dVar.getText();
            if (text == null) {
                dVar.setText(str);
                return;
            }
            dVar.setText(text + str);
            return;
        }
        throw new DOMException((short) 7, "CharacterData node is read only: " + dVar);
    }

    /* renamed from: a */
    public static void m6713a(AbstractC20384d dVar, int i, String str) throws DOMException {
        if (!dVar.isReadOnly()) {
            String text = dVar.getText();
            if (text == null) {
                dVar.setText(str);
                return;
            }
            int length = text.length();
            if (i < 0 || i > length) {
                throw new DOMException((short) 1, "No text at offset: " + i);
            }
            StringBuilder sb = new StringBuilder(text);
            sb.insert(i, str);
            dVar.setText(sb.toString());
            return;
        }
        throw new DOMException((short) 7, "CharacterData node is read only: " + dVar);
    }

    /* renamed from: b */
    public static void m6701b(AbstractC20384d dVar, int i, int i2) throws DOMException {
        if (dVar.isReadOnly()) {
            throw new DOMException((short) 7, "CharacterData node is read only: " + dVar);
        } else if (i2 >= 0) {
            String text = dVar.getText();
            if (text != null) {
                int length = text.length();
                if (i < 0 || i >= length) {
                    throw new DOMException((short) 1, "No text at offset: " + i);
                }
                StringBuilder sb = new StringBuilder(text);
                sb.delete(i, i2 + i);
                dVar.setText(sb.toString());
            }
        } else {
            throw new DOMException((short) 1, "Illegal value for count: " + i2);
        }
    }

    /* renamed from: a */
    public static void m6714a(AbstractC20384d dVar, int i, int i2, String str) throws DOMException {
        if (dVar.isReadOnly()) {
            throw new DOMException((short) 7, "CharacterData node is read only: " + dVar);
        } else if (i2 >= 0) {
            String text = dVar.getText();
            if (text != null) {
                int length = text.length();
                if (i < 0 || i >= length) {
                    throw new DOMException((short) 1, "No text at offset: " + i);
                }
                StringBuilder sb = new StringBuilder(text);
                sb.replace(i, i2 + i, str);
                dVar.setText(sb.toString());
            }
        } else {
            throw new DOMException((short) 1, "Illegal value for count: " + i2);
        }
    }

    /* renamed from: a */
    public static void m6718a(List<? super AbstractC20395i> list, AbstractC20368b bVar, String str) {
        boolean equals = "*".equals(str);
        int nodeCount = bVar.nodeCount();
        for (int i = 0; i < nodeCount; i++) {
            AbstractC20441m node = bVar.node(i);
            if (node instanceof AbstractC20395i) {
                AbstractC20395i iVar = (AbstractC20395i) node;
                if (equals || str.equals(iVar.getName())) {
                    list.add(iVar);
                }
                m6718a(list, iVar, str);
            }
        }
    }

    /* renamed from: a */
    public static void m6717a(List<? super AbstractC20395i> list, AbstractC20368b bVar, String str, String str2) {
        boolean equals = "*".equals(str);
        boolean equals2 = "*".equals(str2);
        int nodeCount = bVar.nodeCount();
        for (int i = 0; i < nodeCount; i++) {
            AbstractC20441m node = bVar.node(i);
            if (node instanceof AbstractC20395i) {
                AbstractC20395i iVar = (AbstractC20395i) node;
                if ((equals || (((str == null || str.length() == 0) && (iVar.getNamespaceURI() == null || iVar.getNamespaceURI().length() == 0)) || (str != null && str.equals(iVar.getNamespaceURI())))) && (equals2 || str2.equals(iVar.getName()))) {
                    list.add(iVar);
                }
                m6717a(list, iVar, str, str2);
            }
        }
    }

    /* renamed from: a */
    public static NodeList m6719a(final List<AbstractC20441m> list) {
        return new NodeList() { // from class: org.dom4j.dom.b.1
            @Override // org.w3c.dom.NodeList
            public Node item(int i) {
                if (i >= getLength()) {
                    return null;
                }
                return C20388b.m6679p((AbstractC20441m) list.get(i));
            }

            @Override // org.w3c.dom.NodeList
            public int getLength() {
                return list.size();
            }
        };
    }

    /* renamed from: p */
    public static Node m6679p(AbstractC20441m mVar) {
        if (mVar == null) {
            return null;
        }
        if (mVar instanceof Node) {
            return (Node) mVar;
        }
        PrintStream printStream = System.out;
        printStream.println("Cannot convert: " + mVar + " into a W3C DOM Node");
        m6721a();
        return null;
    }

    /* renamed from: a */
    public static Document m6711a(AbstractC20392f fVar) {
        if (fVar == null) {
            return null;
        }
        if (fVar instanceof Document) {
            return (Document) fVar;
        }
        m6721a();
        return null;
    }

    /* renamed from: a */
    public static DocumentType m6710a(AbstractC20394h hVar) {
        if (hVar == null) {
            return null;
        }
        if (hVar instanceof DocumentType) {
            return (DocumentType) hVar;
        }
        m6721a();
        return null;
    }

    /* renamed from: c */
    public static Text m6693c(AbstractC20384d dVar) {
        if (dVar == null) {
            return null;
        }
        if (dVar instanceof Text) {
            return (Text) dVar;
        }
        m6721a();
        return null;
    }

    /* renamed from: q */
    public static Element m6678q(AbstractC20441m mVar) {
        if (mVar == null) {
            return null;
        }
        if (mVar instanceof Element) {
            return (Element) mVar;
        }
        m6721a();
        return null;
    }

    /* renamed from: r */
    public static Attr m6677r(AbstractC20441m mVar) {
        if (mVar == null) {
            return null;
        }
        if (mVar instanceof Attr) {
            return (Attr) mVar;
        }
        m6721a();
        return null;
    }

    /* renamed from: a */
    public static void m6721a() {
        throw new DOMException((short) 9, "Not supported yet");
    }

    /* renamed from: a */
    public static boolean m6720a(String str, String str2) {
        if (str == null && str2 == null) {
            return true;
        }
        if (str == null || str2 == null) {
            return false;
        }
        return str.equals(str2);
    }

    /* renamed from: a */
    public static boolean m6703a(Node node, Node node2) {
        if (node == null && node2 == null) {
            return true;
        }
        return node != null && node2 != null && node.getNodeType() == node2.getNodeType() && m6720a(node.getNodeName(), node2.getNodeName()) && m6720a(node.getLocalName(), node2.getLocalName()) && m6720a(node.getNamespaceURI(), node2.getNamespaceURI()) && m6720a(node.getPrefix(), node2.getPrefix()) && m6720a(node.getNodeValue(), node2.getNodeValue());
    }
}
