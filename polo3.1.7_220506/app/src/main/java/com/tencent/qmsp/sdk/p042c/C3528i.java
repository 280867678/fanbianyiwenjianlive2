package com.tencent.qmsp.sdk.p042c;

import android.os.Bundle;
import android.util.Pair;
import android.util.Xml;
import com.tencent.cos.xml.p039s3.Base64Codec;
import com.tencent.qmsp.sdk.p040a.C3480b;
import com.tencent.qmsp.sdk.p045f.C3573k;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.LinkedList;
import java.util.List;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xmlpull.v1.XmlSerializer;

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
    */
    private Pair<Integer, List<C3529a>> m12259a(byte[] bArr, int i) {
        Throwable th;
        Exception e;
        ByteArrayInputStream byteArrayInputStream;
        String nodeName;
        C3529a a;
        ByteArrayInputStream byteArrayInputStream2 = null;
        try {
            try {
                DocumentBuilder newDocumentBuilder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
                byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    Element documentElement = newDocumentBuilder.parse(byteArrayInputStream).getDocumentElement();
                    int a2 = m12261a(documentElement);
                    if (a2 != 0 && a2 <= i) {
                        LinkedList linkedList = new LinkedList();
                        NodeList childNodes = documentElement.getChildNodes();
                        int length = childNodes.getLength();
                        for (int i2 = 0; i2 < length; i2++) {
                            Node item = childNodes.item(i2);
                            if (item.getNodeType() == 1 && (nodeName = item.getNodeName()) != null && nodeName.equalsIgnoreCase(m12257b(2)) && (a = m12260a(item)) != null) {
                                linkedList.add(a);
                            }
                        }
                        Pair<Integer, List<C3529a>> pair = new Pair<>(Integer.valueOf(a2), linkedList);
                        try {
                            byteArrayInputStream.close();
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                        return pair;
                    }
                    Pair<Integer, List<C3529a>> pair2 = new Pair<>(Integer.valueOf(a2), null);
                    try {
                        byteArrayInputStream.close();
                    } catch (IOException e3) {
                        e3.printStackTrace();
                    }
                    return pair2;
                } catch (Exception e4) {
                    e = e4;
                    e.printStackTrace();
                    if (byteArrayInputStream != null) {
                        try {
                            byteArrayInputStream.close();
                        } catch (IOException e5) {
                            e5.printStackTrace();
                        }
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                if (byteArrayInputStream2 != null) {
                    try {
                        byteArrayInputStream2.close();
                    } catch (IOException e6) {
                        e6.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Exception e7) {
            e = e7;
            byteArrayInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            if (byteArrayInputStream2 != null) {
            }
            throw th;
        }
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
    */
    private byte[] m12266a(int i, List<C3529a> list) {
        Throwable th;
        Exception e;
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            XmlSerializer newSerializer = Xml.newSerializer();
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                try {
                    newSerializer.setOutput(byteArrayOutputStream, "UTF-8");
                    newSerializer.startDocument(null, true);
                    newSerializer.startTag(null, m12257b(0));
                    newSerializer.attribute(null, m12257b(1), Integer.toString(i));
                    for (C3529a aVar : list) {
                        newSerializer.startTag(null, m12257b(2));
                        newSerializer.attribute(null, m12257b(3), Integer.toString(aVar.f10514a));
                        newSerializer.attribute(null, m12257b(4), Integer.toString(aVar.f10515b));
                        newSerializer.attribute(null, m12257b(5), Integer.toString(aVar.f10516c));
                        newSerializer.attribute(null, m12257b(9), aVar.f10517d);
                        newSerializer.attribute(null, m12257b(6), aVar.f10518e);
                        newSerializer.endTag(null, m12257b(2));
                    }
                    newSerializer.endTag(null, m12257b(0));
                    newSerializer.endDocument();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                    return byteArray;
                } catch (Exception e3) {
                    e = e3;
                    e.printStackTrace();
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (IOException e4) {
                            e4.printStackTrace();
                        }
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                if (byteArrayOutputStream != null) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException e5) {
                        e5.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Exception e6) {
            e = e6;
            byteArrayOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            if (byteArrayOutputStream != null) {
            }
            throw th;
        }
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
