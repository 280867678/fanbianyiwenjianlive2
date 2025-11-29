package com.tencent.qmsp.sdk.p042c;

import android.os.Bundle;
import android.util.Pair;
import com.tencent.cos.xml.p039s3.Base64Codec;
import com.tencent.qmsp.sdk.p040a.C3480b;
import com.tencent.qmsp.sdk.p045f.C3573k;
import java.io.File;
import java.util.LinkedList;
import java.util.List;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* renamed from: com.tencent.qmsp.sdk.c.i */
/* loaded from: classes2.dex */
public class C3528i {

    /* renamed from: c */
    public static final byte[][] f10511c = {new byte[]{20, 67, -74, 67, 2, 50, 117, -18}, new byte[]{51, 117, -95, 83, 39, 52, 121}, new byte[]{9, 121, -79, 101, 32, 47, 101, -28}, new byte[]{44, 116}, new byte[]{49, 105, -93, 69}, new byte[]{35, 124, -78, 71, Base64Codec.PAD}, new byte[]{53, 113, -89, 72}, new byte[]{43, 113, -66, 69}, new byte[]{51, 113, -65, 85, 43}, new byte[]{51, 117, -95}, new byte[]{20, 125, -96, 80, 96, 63, 118, -23}};

    /* renamed from: a */
    public List<C3529a> f10512a;

    /* renamed from: b */
    public int f10513b;

    /* renamed from: com.tencent.qmsp.sdk.c.i$a */
    /* loaded from: classes2.dex */
    public static class C3529a {

        /* renamed from: a */
        public int f10514a;

        /* renamed from: b */
        public int f10515b;

        /* renamed from: c */
        public int f10516c;

        /* renamed from: d */
        public String f10517d;

        /* renamed from: e */
        public String f10518e;
    }

    public C3528i() {
        this.f10513b = 1;
        Pair<Integer, List<C3529a>> a = m12263a(m12255c(), 1);
        if (a != null) {
            this.f10513b = ((Integer) a.first).intValue();
            this.f10512a = (List) a.second;
        }
        if (this.f10512a == null) {
            this.f10512a = new LinkedList();
        }
    }

    /* renamed from: a */
    private int m12261a(Element element) {
        try {
            NamedNodeMap attributes = element.getAttributes();
            if (attributes == null) {
                return 0;
            }
            for (int i = 0; i < attributes.getLength(); i++) {
                Node item = attributes.item(i);
                String nodeName = item.getNodeName();
                if (nodeName != null && nodeName.equalsIgnoreCase(m12257b(1))) {
                    return Integer.parseInt(item.getNodeValue());
                }
            }
            return 0;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    /* renamed from: a */
    private Pair<Integer, List<C3529a>> m12263a(String str, int i) {
        byte[] a = new C3541l().m12206a(str, null, 1);
        if (a != null) {
            return m12259a(a, i);
        }
        return null;
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0093: MOVE  (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:44:0x0093 */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0096 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private android.util.Pair<java.lang.Integer, java.util.List<com.tencent.qmsp.sdk.p042c.C3528i.C3529a>> m12259a(byte[] r9, int r10) {
        /*
            r8 = this;
            javax.xml.parsers.DocumentBuilderFactory r0 = javax.xml.parsers.DocumentBuilderFactory.newInstance()
            r1 = 0
            javax.xml.parsers.DocumentBuilder r0 = r0.newDocumentBuilder()     // Catch: all -> 0x0080, Exception -> 0x0082
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream     // Catch: all -> 0x0080, Exception -> 0x0082
            r2.<init>(r9)     // Catch: all -> 0x0080, Exception -> 0x0082
            org.w3c.dom.Document r9 = r0.parse(r2)     // Catch: Exception -> 0x007e, all -> 0x0092
            org.w3c.dom.Element r9 = r9.getDocumentElement()     // Catch: Exception -> 0x007e, all -> 0x0092
            int r0 = r8.m12261a(r9)     // Catch: Exception -> 0x007e, all -> 0x0092
            if (r0 == 0) goto L_0x006c
            if (r0 <= r10) goto L_0x001f
            goto L_0x006c
        L_0x001f:
            java.util.LinkedList r10 = new java.util.LinkedList     // Catch: Exception -> 0x007e, all -> 0x0092
            r10.<init>()     // Catch: Exception -> 0x007e, all -> 0x0092
            org.w3c.dom.NodeList r9 = r9.getChildNodes()     // Catch: Exception -> 0x007e, all -> 0x0092
            int r3 = r9.getLength()     // Catch: Exception -> 0x007e, all -> 0x0092
            r4 = 0
        L_0x002d:
            if (r4 >= r3) goto L_0x005a
            org.w3c.dom.Node r5 = r9.item(r4)     // Catch: Exception -> 0x007e, all -> 0x0092
            short r6 = r5.getNodeType()     // Catch: Exception -> 0x007e, all -> 0x0092
            r7 = 1
            if (r6 == r7) goto L_0x003b
            goto L_0x0057
        L_0x003b:
            java.lang.String r6 = r5.getNodeName()     // Catch: Exception -> 0x007e, all -> 0x0092
            if (r6 == 0) goto L_0x0057
            r7 = 2
            java.lang.String r7 = r8.m12257b(r7)     // Catch: Exception -> 0x007e, all -> 0x0092
            boolean r6 = r6.equalsIgnoreCase(r7)     // Catch: Exception -> 0x007e, all -> 0x0092
            if (r6 != 0) goto L_0x004d
            goto L_0x0057
        L_0x004d:
            com.tencent.qmsp.sdk.c.i$a r5 = r8.m12260a(r5)     // Catch: Exception -> 0x007e, all -> 0x0092
            if (r5 != 0) goto L_0x0054
            goto L_0x0057
        L_0x0054:
            r10.add(r5)     // Catch: Exception -> 0x007e, all -> 0x0092
        L_0x0057:
            int r4 = r4 + 1
            goto L_0x002d
        L_0x005a:
            android.util.Pair r9 = new android.util.Pair     // Catch: Exception -> 0x007e, all -> 0x0092
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: Exception -> 0x007e, all -> 0x0092
            r9.<init>(r0, r10)     // Catch: Exception -> 0x007e, all -> 0x0092
            r2.close()     // Catch: IOException -> 0x0067
            goto L_0x006b
        L_0x0067:
            r10 = move-exception
            r10.printStackTrace()
        L_0x006b:
            return r9
        L_0x006c:
            android.util.Pair r9 = new android.util.Pair     // Catch: Exception -> 0x007e, all -> 0x0092
            java.lang.Integer r10 = java.lang.Integer.valueOf(r0)     // Catch: Exception -> 0x007e, all -> 0x0092
            r9.<init>(r10, r1)     // Catch: Exception -> 0x007e, all -> 0x0092
            r2.close()     // Catch: IOException -> 0x0079
            goto L_0x007d
        L_0x0079:
            r10 = move-exception
            r10.printStackTrace()
        L_0x007d:
            return r9
        L_0x007e:
            r9 = move-exception
            goto L_0x0084
        L_0x0080:
            r9 = move-exception
            goto L_0x0094
        L_0x0082:
            r9 = move-exception
            r2 = r1
        L_0x0084:
            r9.printStackTrace()     // Catch: all -> 0x0092
            if (r2 == 0) goto L_0x0091
            r2.close()     // Catch: IOException -> 0x008d
            goto L_0x0091
        L_0x008d:
            r9 = move-exception
            r9.printStackTrace()
        L_0x0091:
            return r1
        L_0x0092:
            r9 = move-exception
            r1 = r2
        L_0x0094:
            if (r1 == 0) goto L_0x009e
            r1.close()     // Catch: IOException -> 0x009a
            goto L_0x009e
        L_0x009a:
            r10 = move-exception
            r10.printStackTrace()
        L_0x009e:
            goto L_0x00a0
        L_0x009f:
            throw r9
        L_0x00a0:
            goto L_0x009f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.qmsp.sdk.p042c.C3528i.m12259a(byte[], int):android.util.Pair");
    }

    /* renamed from: a */
    private C3529a m12260a(Node node) {
        try {
            NamedNodeMap attributes = node.getAttributes();
            if (attributes == null) {
                return null;
            }
            C3529a aVar = new C3529a();
            int length = attributes.getLength();
            int i = 0;
            for (int i2 = 0; i2 < length; i2++) {
                Node item = attributes.item(i2);
                if (item.getNodeType() == 2) {
                    String nodeName = item.getNodeName();
                    String nodeValue = item.getNodeValue();
                    if (!(nodeName == null || nodeValue == null)) {
                        if (nodeName.equalsIgnoreCase(m12257b(3))) {
                            aVar.f10514a = Integer.parseInt(nodeValue);
                        } else if (nodeName.equalsIgnoreCase(m12257b(4))) {
                            aVar.f10515b = Integer.parseInt(nodeValue);
                        } else if (nodeName.equalsIgnoreCase(m12257b(5))) {
                            aVar.f10516c = Integer.parseInt(nodeValue);
                        } else if (nodeName.equalsIgnoreCase(m12257b(6))) {
                            aVar.f10518e = nodeValue;
                        } else if (nodeName.equalsIgnoreCase(m12257b(9))) {
                            aVar.f10517d = nodeValue;
                        }
                        i++;
                    }
                }
            }
            if (i != 5) {
                return null;
            }
            m12256b(node);
            return aVar;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    private boolean m12262a(String str, int i, List<C3529a> list) {
        byte[] a = m12266a(i, list);
        if (a == null) {
            return false;
        }
        return new C3541l().m12205a(str, a, null, 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private byte[] m12266a(int r8, java.util.List<com.tencent.qmsp.sdk.p042c.C3528i.C3529a> r9) {
        /*
            r7 = this;
            r0 = 0
            org.xmlpull.v1.XmlSerializer r1 = android.util.Xml.newSerializer()     // Catch: all -> 0x00a2, Exception -> 0x00a4
            java.io.ByteArrayOutputStream r2 = new java.io.ByteArrayOutputStream     // Catch: all -> 0x00a2, Exception -> 0x00a4
            r2.<init>()     // Catch: all -> 0x00a2, Exception -> 0x00a4
            java.lang.String r3 = "UTF-8"
            r1.setOutput(r2, r3)     // Catch: Exception -> 0x00a0, all -> 0x00b4
            r3 = 1
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r3)     // Catch: Exception -> 0x00a0, all -> 0x00b4
            r1.startDocument(r0, r4)     // Catch: Exception -> 0x00a0, all -> 0x00b4
            r4 = 0
            java.lang.String r5 = r7.m12257b(r4)     // Catch: Exception -> 0x00a0, all -> 0x00b4
            r1.startTag(r0, r5)     // Catch: Exception -> 0x00a0, all -> 0x00b4
            java.lang.String r3 = r7.m12257b(r3)     // Catch: Exception -> 0x00a0, all -> 0x00b4
            java.lang.String r8 = java.lang.Integer.toString(r8)     // Catch: Exception -> 0x00a0, all -> 0x00b4
            r1.attribute(r0, r3, r8)     // Catch: Exception -> 0x00a0, all -> 0x00b4
            java.util.Iterator r8 = r9.iterator()     // Catch: Exception -> 0x00a0, all -> 0x00b4
        L_0x002e:
            boolean r9 = r8.hasNext()     // Catch: Exception -> 0x00a0, all -> 0x00b4
            if (r9 == 0) goto L_0x0089
            java.lang.Object r9 = r8.next()     // Catch: Exception -> 0x00a0, all -> 0x00b4
            com.tencent.qmsp.sdk.c.i$a r9 = (com.tencent.qmsp.sdk.p042c.C3528i.C3529a) r9     // Catch: Exception -> 0x00a0, all -> 0x00b4
            r3 = 2
            java.lang.String r5 = r7.m12257b(r3)     // Catch: Exception -> 0x00a0, all -> 0x00b4
            r1.startTag(r0, r5)     // Catch: Exception -> 0x00a0, all -> 0x00b4
            r5 = 3
            java.lang.String r5 = r7.m12257b(r5)     // Catch: Exception -> 0x00a0, all -> 0x00b4
            int r6 = r9.f10514a     // Catch: Exception -> 0x00a0, all -> 0x00b4
            java.lang.String r6 = java.lang.Integer.toString(r6)     // Catch: Exception -> 0x00a0, all -> 0x00b4
            r1.attribute(r0, r5, r6)     // Catch: Exception -> 0x00a0, all -> 0x00b4
            r5 = 4
            java.lang.String r5 = r7.m12257b(r5)     // Catch: Exception -> 0x00a0, all -> 0x00b4
            int r6 = r9.f10515b     // Catch: Exception -> 0x00a0, all -> 0x00b4
            java.lang.String r6 = java.lang.Integer.toString(r6)     // Catch: Exception -> 0x00a0, all -> 0x00b4
            r1.attribute(r0, r5, r6)     // Catch: Exception -> 0x00a0, all -> 0x00b4
            r5 = 5
            java.lang.String r5 = r7.m12257b(r5)     // Catch: Exception -> 0x00a0, all -> 0x00b4
            int r6 = r9.f10516c     // Catch: Exception -> 0x00a0, all -> 0x00b4
            java.lang.String r6 = java.lang.Integer.toString(r6)     // Catch: Exception -> 0x00a0, all -> 0x00b4
            r1.attribute(r0, r5, r6)     // Catch: Exception -> 0x00a0, all -> 0x00b4
            r5 = 9
            java.lang.String r5 = r7.m12257b(r5)     // Catch: Exception -> 0x00a0, all -> 0x00b4
            java.lang.String r6 = r9.f10517d     // Catch: Exception -> 0x00a0, all -> 0x00b4
            r1.attribute(r0, r5, r6)     // Catch: Exception -> 0x00a0, all -> 0x00b4
            r5 = 6
            java.lang.String r5 = r7.m12257b(r5)     // Catch: Exception -> 0x00a0, all -> 0x00b4
            java.lang.String r9 = r9.f10518e     // Catch: Exception -> 0x00a0, all -> 0x00b4
            r1.attribute(r0, r5, r9)     // Catch: Exception -> 0x00a0, all -> 0x00b4
            java.lang.String r9 = r7.m12257b(r3)     // Catch: Exception -> 0x00a0, all -> 0x00b4
            r1.endTag(r0, r9)     // Catch: Exception -> 0x00a0, all -> 0x00b4
            goto L_0x002e
        L_0x0089:
            java.lang.String r8 = r7.m12257b(r4)     // Catch: Exception -> 0x00a0, all -> 0x00b4
            r1.endTag(r0, r8)     // Catch: Exception -> 0x00a0, all -> 0x00b4
            r1.endDocument()     // Catch: Exception -> 0x00a0, all -> 0x00b4
            byte[] r8 = r2.toByteArray()     // Catch: Exception -> 0x00a0, all -> 0x00b4
            r2.close()     // Catch: IOException -> 0x009b
            goto L_0x009f
        L_0x009b:
            r9 = move-exception
            r9.printStackTrace()
        L_0x009f:
            return r8
        L_0x00a0:
            r8 = move-exception
            goto L_0x00a6
        L_0x00a2:
            r8 = move-exception
            goto L_0x00b6
        L_0x00a4:
            r8 = move-exception
            r2 = r0
        L_0x00a6:
            r8.printStackTrace()     // Catch: all -> 0x00b4
            if (r2 == 0) goto L_0x00b3
            r2.close()     // Catch: IOException -> 0x00af
            goto L_0x00b3
        L_0x00af:
            r8 = move-exception
            r8.printStackTrace()
        L_0x00b3:
            return r0
        L_0x00b4:
            r8 = move-exception
            r0 = r2
        L_0x00b6:
            if (r0 == 0) goto L_0x00c0
            r0.close()     // Catch: IOException -> 0x00bc
            goto L_0x00c0
        L_0x00bc:
            r9 = move-exception
            r9.printStackTrace()
        L_0x00c0:
            goto L_0x00c2
        L_0x00c1:
            throw r8
        L_0x00c2:
            goto L_0x00c1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.qmsp.sdk.p042c.C3528i.m12266a(int, java.util.List):byte[]");
    }

    /* renamed from: b */
    private Bundle m12256b(Node node) {
        NamedNodeMap attributes;
        Node namedItem;
        String nodeValue;
        Node namedItem2;
        String nodeValue2;
        try {
            Bundle bundle = new Bundle();
            NodeList childNodes = node.getChildNodes();
            int length = childNodes.getLength();
            for (int i = 0; i < length; i++) {
                Node item = childNodes.item(i);
                if (!(item.getNodeType() != 1 || (attributes = item.getAttributes()) == null || (namedItem = attributes.getNamedItem(m12257b(7))) == null || namedItem.getNodeType() != 2 || (nodeValue = namedItem.getNodeValue()) == null || (namedItem2 = attributes.getNamedItem(m12257b(8))) == null || namedItem2.getNodeType() != 2 || (nodeValue2 = namedItem2.getNodeValue()) == null)) {
                    bundle.putString(nodeValue, nodeValue2);
                }
            }
            return bundle;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    private String m12257b(int i) {
        return C3573k.m12111a(f10511c[i]);
    }

    /* renamed from: c */
    private String m12255c() {
        return C3480b.m12392a() + File.separator + m12257b(10);
    }

    /* renamed from: c */
    private boolean m12254c(int i) {
        return m12253d(i) != null;
    }

    /* renamed from: d */
    private C3529a m12253d(int i) {
        for (C3529a aVar : this.f10512a) {
            if (aVar.f10514a == i) {
                return aVar;
            }
        }
        return null;
    }

    /* renamed from: a */
    public C3529a m12267a(int i) {
        return m12253d(i);
    }

    /* renamed from: a */
    public void m12265a(int i, boolean z) {
        C3529a d = m12253d(i);
        if (d != null) {
            this.f10512a.remove(d);
            if (z) {
                m12262a(m12255c(), this.f10513b, this.f10512a);
            }
        }
    }

    /* renamed from: a */
    public boolean m12268a() {
        return m12262a(m12255c(), this.f10513b, this.f10512a);
    }

    /* renamed from: a */
    public boolean m12264a(C3529a aVar, boolean z) {
        if (m12254c(aVar.f10514a)) {
            return false;
        }
        this.f10512a.add(aVar);
        if (z) {
            return m12268a();
        }
        return true;
    }

    /* renamed from: b */
    public List<C3529a> m12258b() {
        return this.f10512a;
    }
}
