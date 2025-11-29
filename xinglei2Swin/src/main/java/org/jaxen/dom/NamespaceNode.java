package org.jaxen.dom;

import java.util.HashMap;
import org.w3c.dom.DOMException;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.UserDataHandler;

public class NamespaceNode implements Node {
    public static final short NAMESPACE_NODE = (short) 13;
    static /* synthetic */ Class class$java$lang$String;
    static /* synthetic */ Class class$org$w3c$dom$Node;
    private String name;
    private Node parent;
    private HashMap userData = new HashMap();
    private String value;

    private static class EmptyNodeList implements NodeList {
        public int getLength() {
            return 0;
        }

        public Node item(int i) {
            return null;
        }

        private EmptyNodeList() {
        }
    }

    public NamedNodeMap getAttributes() {
        return null;
    }

    public Object getFeature(String str, String str2) {
        return null;
    }

    public Node getFirstChild() {
        return null;
    }

    public Node getLastChild() {
        return null;
    }

    public String getNamespaceURI() {
        return null;
    }

    public Node getNextSibling() {
        return null;
    }

    public short getNodeType() {
        return (short) 13;
    }

    public String getPrefix() {
        return null;
    }

    public Node getPreviousSibling() {
        return null;
    }

    public boolean hasAttributes() {
        return false;
    }

    public boolean hasChildNodes() {
        return false;
    }

    public boolean isSupported(String str, String str2) {
        return false;
    }

    public void normalize() {
    }

    public NamespaceNode(Node node, String str, String str2) {
        this.parent = node;
        this.name = str;
        this.value = str2;
    }

    NamespaceNode(Node node, Node node2) {
        String nodeName = node2.getNodeName();
        if (nodeName.equals("xmlns")) {
            this.name = "";
        } else if (nodeName.startsWith("xmlns:")) {
            this.name = nodeName.substring(6);
        } else {
            this.name = nodeName;
        }
        this.parent = node;
        this.value = node2.getNodeValue();
    }

    public String getNodeName() {
        return this.name;
    }

    public String getNodeValue() {
        return this.value;
    }

    public void setNodeValue(String str) throws DOMException {
        disallowModification();
    }

    public Node getParentNode() {
        return this.parent;
    }

    public NodeList getChildNodes() {
        return new EmptyNodeList();
    }

    public Document getOwnerDocument() {
        Node node = this.parent;
        if (node == null) {
            return null;
        }
        return node.getOwnerDocument();
    }

    public Node insertBefore(Node node, Node node2) throws DOMException {
        disallowModification();
        return null;
    }

    public Node replaceChild(Node node, Node node2) throws DOMException {
        disallowModification();
        return null;
    }

    public Node removeChild(Node node) throws DOMException {
        disallowModification();
        return null;
    }

    public Node appendChild(Node node) throws DOMException {
        disallowModification();
        return null;
    }

    public Node cloneNode(boolean z) {
        return new NamespaceNode(this.parent, this.name, this.value);
    }

    public void setPrefix(String str) throws DOMException {
        disallowModification();
    }

    public String getLocalName() {
        return this.name;
    }

    private void disallowModification() throws DOMException {
        throw new DOMException((short) 7, "Namespace node may not be modified");
    }

    public int hashCode() {
        return (hashCode(this.parent) + hashCode(this.name)) + hashCode(this.value);
    }

    public boolean equals(Object obj) {
        boolean z = true;
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof NamespaceNode)) {
            return false;
        }
        NamespaceNode namespaceNode = (NamespaceNode) obj;
        if (!equals(this.parent, namespaceNode.getParentNode()) || !equals(this.name, namespaceNode.getNodeName()) || equals(this.value, namespaceNode.getNodeValue()) == null) {
            z = false;
        }
        return z;
    }

    private int hashCode(Object obj) {
        return obj == null ? null : obj.hashCode();
    }

    private boolean equals(Object obj, Object obj2) {
        return (!(obj == null && obj2 == null) && (obj == null || obj.equals(obj2) == null)) ? null : true;
    }

    static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (String str2) {
            throw new NoClassDefFoundError(str2.getMessage());
        }
    }

    public java.lang.String getBaseURI() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r3 = this;
        r0 = class$org$w3c$dom$Node;
        if (r0 != 0) goto L_0x000c;
    L_0x0004:
        r0 = "org.w3c.dom.Node";
        r0 = class$(r0);
        class$org$w3c$dom$Node = r0;
    L_0x000c:
        r1 = 0;
        r1 = new java.lang.Class[r1];	 Catch:{ Exception -> 0x0020 }
        r2 = "getBaseURI";	 Catch:{ Exception -> 0x0020 }
        r0 = r0.getMethod(r2, r1);	 Catch:{ Exception -> 0x0020 }
        r2 = r3.getParentNode();	 Catch:{ Exception -> 0x0020 }
        r0 = r0.invoke(r2, r1);	 Catch:{ Exception -> 0x0020 }
        r0 = (java.lang.String) r0;	 Catch:{ Exception -> 0x0020 }
        return r0;
    L_0x0020:
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jaxen.dom.NamespaceNode.getBaseURI():java.lang.String");
    }

    public short compareDocumentPosition(Node node) throws DOMException {
        throw new DOMException((short) 9, "DOM level 3 interfaces are not fully implemented in Jaxen's NamespaceNode class");
    }

    public String getTextContent() {
        return this.value;
    }

    public void setTextContent(String str) throws DOMException {
        disallowModification();
    }

    public boolean isSameNode(org.w3c.dom.Node r8) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r7 = this;
        r0 = r7.isEqualNode(r8);
        r1 = r7.getParentNode();
        r8 = r8.getParentNode();
        r2 = 0;
        r3 = 1;
        r4 = class$org$w3c$dom$Node;	 Catch:{ NoSuchMethodException -> 0x0040, InvocationTargetException -> 0x003b, IllegalAccessException -> 0x0036 }
        if (r4 != 0) goto L_0x001b;	 Catch:{ NoSuchMethodException -> 0x0040, InvocationTargetException -> 0x003b, IllegalAccessException -> 0x0036 }
    L_0x0012:
        r4 = "org.w3c.dom.Node";	 Catch:{ NoSuchMethodException -> 0x0040, InvocationTargetException -> 0x003b, IllegalAccessException -> 0x0036 }
        r4 = class$(r4);	 Catch:{ NoSuchMethodException -> 0x0040, InvocationTargetException -> 0x003b, IllegalAccessException -> 0x0036 }
        class$org$w3c$dom$Node = r4;	 Catch:{ NoSuchMethodException -> 0x0040, InvocationTargetException -> 0x003b, IllegalAccessException -> 0x0036 }
        goto L_0x001d;	 Catch:{ NoSuchMethodException -> 0x0040, InvocationTargetException -> 0x003b, IllegalAccessException -> 0x0036 }
    L_0x001b:
        r4 = class$org$w3c$dom$Node;	 Catch:{ NoSuchMethodException -> 0x0040, InvocationTargetException -> 0x003b, IllegalAccessException -> 0x0036 }
    L_0x001d:
        r5 = new java.lang.Class[r3];	 Catch:{ NoSuchMethodException -> 0x0040, InvocationTargetException -> 0x003b, IllegalAccessException -> 0x0036 }
        r5[r2] = r4;	 Catch:{ NoSuchMethodException -> 0x0040, InvocationTargetException -> 0x003b, IllegalAccessException -> 0x0036 }
        r6 = "isEqual";	 Catch:{ NoSuchMethodException -> 0x0040, InvocationTargetException -> 0x003b, IllegalAccessException -> 0x0036 }
        r4 = r4.getMethod(r6, r5);	 Catch:{ NoSuchMethodException -> 0x0040, InvocationTargetException -> 0x003b, IllegalAccessException -> 0x0036 }
        r5 = new java.lang.Object[r3];	 Catch:{ NoSuchMethodException -> 0x0040, InvocationTargetException -> 0x003b, IllegalAccessException -> 0x0036 }
        r5[r2] = r8;	 Catch:{ NoSuchMethodException -> 0x0040, InvocationTargetException -> 0x003b, IllegalAccessException -> 0x0036 }
        r4 = r4.invoke(r1, r5);	 Catch:{ NoSuchMethodException -> 0x0040, InvocationTargetException -> 0x003b, IllegalAccessException -> 0x0036 }
        r4 = (java.lang.Boolean) r4;	 Catch:{ NoSuchMethodException -> 0x0040, InvocationTargetException -> 0x003b, IllegalAccessException -> 0x0036 }
        r8 = r4.booleanValue();	 Catch:{ NoSuchMethodException -> 0x0040, InvocationTargetException -> 0x003b, IllegalAccessException -> 0x0036 }
        goto L_0x0044;
    L_0x0036:
        r8 = r1.equals(r8);
        goto L_0x0044;
    L_0x003b:
        r8 = r1.equals(r8);
        goto L_0x0044;
    L_0x0040:
        r8 = r1.equals(r8);
    L_0x0044:
        if (r0 == 0) goto L_0x0049;
    L_0x0046:
        if (r8 == 0) goto L_0x0049;
    L_0x0048:
        r2 = 1;
    L_0x0049:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jaxen.dom.NamespaceNode.isSameNode(org.w3c.dom.Node):boolean");
    }

    public java.lang.String lookupPrefix(java.lang.String r7) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r6 = this;
        r0 = "Cannot lookup prefixes in DOM 2";
        r1 = class$org$w3c$dom$Node;	 Catch:{ NoSuchMethodException -> 0x0045, InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
        if (r1 != 0) goto L_0x000f;	 Catch:{ NoSuchMethodException -> 0x0045, InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
    L_0x0006:
        r1 = "org.w3c.dom.Node";	 Catch:{ NoSuchMethodException -> 0x0045, InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
        r1 = class$(r1);	 Catch:{ NoSuchMethodException -> 0x0045, InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
        class$org$w3c$dom$Node = r1;	 Catch:{ NoSuchMethodException -> 0x0045, InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
        goto L_0x0011;	 Catch:{ NoSuchMethodException -> 0x0045, InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
    L_0x000f:
        r1 = class$org$w3c$dom$Node;	 Catch:{ NoSuchMethodException -> 0x0045, InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
    L_0x0011:
        r2 = 1;	 Catch:{ NoSuchMethodException -> 0x0045, InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
        r3 = new java.lang.Class[r2];	 Catch:{ NoSuchMethodException -> 0x0045, InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
        r4 = class$java$lang$String;	 Catch:{ NoSuchMethodException -> 0x0045, InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
        if (r4 != 0) goto L_0x0021;	 Catch:{ NoSuchMethodException -> 0x0045, InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
    L_0x0018:
        r4 = "java.lang.String";	 Catch:{ NoSuchMethodException -> 0x0045, InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
        r4 = class$(r4);	 Catch:{ NoSuchMethodException -> 0x0045, InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
        class$java$lang$String = r4;	 Catch:{ NoSuchMethodException -> 0x0045, InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
        goto L_0x0023;	 Catch:{ NoSuchMethodException -> 0x0045, InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
    L_0x0021:
        r4 = class$java$lang$String;	 Catch:{ NoSuchMethodException -> 0x0045, InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
    L_0x0023:
        r5 = 0;	 Catch:{ NoSuchMethodException -> 0x0045, InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
        r3[r5] = r4;	 Catch:{ NoSuchMethodException -> 0x0045, InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
        r4 = "lookupPrefix";	 Catch:{ NoSuchMethodException -> 0x0045, InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
        r1 = r1.getMethod(r4, r3);	 Catch:{ NoSuchMethodException -> 0x0045, InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
        r2 = new java.lang.String[r2];	 Catch:{ NoSuchMethodException -> 0x0045, InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
        r2[r5] = r7;	 Catch:{ NoSuchMethodException -> 0x0045, InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
        r7 = r6.parent;	 Catch:{ NoSuchMethodException -> 0x0045, InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
        r7 = r1.invoke(r7, r2);	 Catch:{ NoSuchMethodException -> 0x0045, InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
        r7 = (java.lang.String) r7;	 Catch:{ NoSuchMethodException -> 0x0045, InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
        return r7;
    L_0x0039:
        r7 = new java.lang.UnsupportedOperationException;
        r7.<init>(r0);
        throw r7;
    L_0x003f:
        r7 = new java.lang.UnsupportedOperationException;
        r7.<init>(r0);
        throw r7;
    L_0x0045:
        r7 = new java.lang.UnsupportedOperationException;
        r7.<init>(r0);
        throw r7;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jaxen.dom.NamespaceNode.lookupPrefix(java.lang.String):java.lang.String");
    }

    public boolean isDefaultNamespace(String str) {
        return str.equals(lookupNamespaceURI(null));
    }

    public java.lang.String lookupNamespaceURI(java.lang.String r7) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r6 = this;
        r0 = "Cannot lookup namespace URIs in DOM 2";
        r1 = class$org$w3c$dom$Node;	 Catch:{ NoSuchMethodException -> 0x0045, InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
        if (r1 != 0) goto L_0x000f;	 Catch:{ NoSuchMethodException -> 0x0045, InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
    L_0x0006:
        r1 = "org.w3c.dom.Node";	 Catch:{ NoSuchMethodException -> 0x0045, InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
        r1 = class$(r1);	 Catch:{ NoSuchMethodException -> 0x0045, InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
        class$org$w3c$dom$Node = r1;	 Catch:{ NoSuchMethodException -> 0x0045, InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
        goto L_0x0011;	 Catch:{ NoSuchMethodException -> 0x0045, InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
    L_0x000f:
        r1 = class$org$w3c$dom$Node;	 Catch:{ NoSuchMethodException -> 0x0045, InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
    L_0x0011:
        r2 = 1;	 Catch:{ NoSuchMethodException -> 0x0045, InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
        r3 = new java.lang.Class[r2];	 Catch:{ NoSuchMethodException -> 0x0045, InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
        r4 = class$java$lang$String;	 Catch:{ NoSuchMethodException -> 0x0045, InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
        if (r4 != 0) goto L_0x0021;	 Catch:{ NoSuchMethodException -> 0x0045, InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
    L_0x0018:
        r4 = "java.lang.String";	 Catch:{ NoSuchMethodException -> 0x0045, InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
        r4 = class$(r4);	 Catch:{ NoSuchMethodException -> 0x0045, InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
        class$java$lang$String = r4;	 Catch:{ NoSuchMethodException -> 0x0045, InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
        goto L_0x0023;	 Catch:{ NoSuchMethodException -> 0x0045, InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
    L_0x0021:
        r4 = class$java$lang$String;	 Catch:{ NoSuchMethodException -> 0x0045, InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
    L_0x0023:
        r5 = 0;	 Catch:{ NoSuchMethodException -> 0x0045, InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
        r3[r5] = r4;	 Catch:{ NoSuchMethodException -> 0x0045, InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
        r4 = "lookupNamespaceURI";	 Catch:{ NoSuchMethodException -> 0x0045, InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
        r1 = r1.getMethod(r4, r3);	 Catch:{ NoSuchMethodException -> 0x0045, InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
        r2 = new java.lang.String[r2];	 Catch:{ NoSuchMethodException -> 0x0045, InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
        r2[r5] = r7;	 Catch:{ NoSuchMethodException -> 0x0045, InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
        r7 = r6.parent;	 Catch:{ NoSuchMethodException -> 0x0045, InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
        r7 = r1.invoke(r7, r2);	 Catch:{ NoSuchMethodException -> 0x0045, InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
        r7 = (java.lang.String) r7;	 Catch:{ NoSuchMethodException -> 0x0045, InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
        return r7;
    L_0x0039:
        r7 = new java.lang.UnsupportedOperationException;
        r7.<init>(r0);
        throw r7;
    L_0x003f:
        r7 = new java.lang.UnsupportedOperationException;
        r7.<init>(r0);
        throw r7;
    L_0x0045:
        r7 = new java.lang.UnsupportedOperationException;
        r7.<init>(r0);
        throw r7;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jaxen.dom.NamespaceNode.lookupNamespaceURI(java.lang.String):java.lang.String");
    }

    public boolean isEqualNode(Node node) {
        boolean z = false;
        if (node.getNodeType() == getNodeType()) {
            NamespaceNode namespaceNode = (NamespaceNode) node;
            if (namespaceNode.name == null && this.name != null) {
                return false;
            }
            if (namespaceNode.name != null && this.name == null) {
                return false;
            }
            if (namespaceNode.value == null && this.value != null) {
                return false;
            }
            if (namespaceNode.value != null && this.value == null) {
                return false;
            }
            if (namespaceNode.name == null && this.name == null) {
                return namespaceNode.value.equals(this.value);
            }
            if (namespaceNode.name.equals(this.name) && namespaceNode.value.equals(this.value) != null) {
                z = true;
            }
        }
        return z;
    }

    public Object setUserData(String str, Object obj, UserDataHandler userDataHandler) {
        userDataHandler = getUserData(str);
        this.userData.put(str, obj);
        return userDataHandler;
    }

    public Object getUserData(String str) {
        return this.userData.get(str);
    }
}
