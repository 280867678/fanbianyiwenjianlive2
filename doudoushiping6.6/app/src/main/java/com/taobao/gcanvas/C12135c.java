package com.taobao.gcanvas;

import android.os.Build;
import android.util.Log;
import com.taobao.gcanvas.p348b.C12118c;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* renamed from: com.taobao.gcanvas.c */
/* loaded from: classes5.dex */
public class C12135c {

    /* renamed from: a */
    private static final String f41183a = "/system/etc/system_fonts.xml";

    /* renamed from: b */
    private static final String f41184b = "/system/etc/fonts.xml";

    /* renamed from: c */
    private static final String f41185c = "/system/etc/fallback_fonts.xml";

    /* renamed from: d */
    private static final String f41186d = "DroidSansFallback.ttf";

    /* renamed from: e */
    private static final String f41187e = "/system/fonts/";

    /* renamed from: f */
    private boolean f41188f;

    /* renamed from: g */
    private HashMap<List<String>, List<String>> f41189g = null;

    /* renamed from: h */
    private List<String> f41190h = null;

    /* renamed from: d */
    public String m31192d() {
        return f41187e;
    }

    public C12135c() {
        this.f41188f = false;
        if (!this.f41188f) {
            m31190f();
            m31191e();
            this.f41188f = true;
        }
    }

    /* renamed from: a */
    public HashMap<List<String>, List<String>> m31197a() {
        return this.f41189g;
    }

    /* renamed from: b */
    public List<String> m31195b() {
        return this.f41190h;
    }

    /* renamed from: c */
    public String m31193c() {
        return new File("/system/fonts/DroidSansFallbackBBK.ttf").exists() ? "DroidSansFallbackBBK.ttf" : new File("/system/fonts/NotoSansHans-Regular.otf").exists() ? "NotoSansHans-Regular.otf" : new File("/system/fonts/NotoSansSC-Regular.otf").exists() ? "NotoSansSC-Regular.otf" : new File("/system/fonts/NotoSansCJK-Regular.ttc").exists() ? "NotoSansCJK-Regular.ttc" : new File("/system/fonts/DroidSansFallback.ttf").exists() ? f41186d : "DroidSans.ttf";
    }

    /* renamed from: e */
    private void m31191e() {
        try {
            DocumentBuilder newDocumentBuilder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
            File file = new File(f41185c);
            if (file.exists()) {
                m31194b(newDocumentBuilder.parse(file));
            }
        } catch (Exception e) {
            Log.e("GFontConfigParser", "readFallbackConfigFile " + e.getMessage());
        }
    }

    /* renamed from: f */
    private void m31190f() {
        Document document;
        try {
            DocumentBuilder newDocumentBuilder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
            if (Build.VERSION.SDK_INT >= 21) {
                document = newDocumentBuilder.parse(new File(f41184b));
            } else {
                document = newDocumentBuilder.parse(new File(f41183a));
            }
            m31196a(document);
        } catch (Exception e) {
            C12118c.m31266d("GFontConfigParser", "readConfigFile exception:" + e.getMessage());
        }
    }

    /* renamed from: a */
    private void m31196a(Document document) throws Exception {
        Node node;
        NodeList nodeList;
        HashMap<List<String>, List<String>> hashMap = this.f41189g;
        if (hashMap == null) {
            this.f41189g = new HashMap<>();
        } else {
            hashMap.clear();
        }
        Element documentElement = document.getDocumentElement();
        if (!documentElement.getTagName().equals("familyset")) {
            C12118c.m31263e("GFontConfigParser", "Can't find familyset.");
        } else if (Build.VERSION.SDK_INT >= 21) {
            NodeList elementsByTagName = documentElement.getElementsByTagName("family");
            int length = elementsByTagName.getLength();
            for (int i = 0; i < length; i++) {
                Node item = elementsByTagName.item(i);
                item.getAttributes();
                Node namedItem = item.getAttributes().getNamedItem("name");
                if (namedItem != null) {
                    NodeList elementsByTagName2 = ((Element) item).getElementsByTagName("font");
                    if (elementsByTagName2 == null) {
                        C12118c.m31263e("GFontConfigParser", "nameset or fileset is invalid.");
                        return;
                    }
                    int length2 = elementsByTagName2.getLength();
                    ArrayList<String> arrayList = new ArrayList();
                    arrayList.add(namedItem.getNodeValue());
                    ArrayList arrayList2 = new ArrayList();
                    for (int i2 = 0; i2 < length2; i2++) {
                        Node item2 = elementsByTagName2.item(i2);
                        if (item2 instanceof Element) {
                            arrayList2.add(((Element) item2).getTextContent());
                        }
                    }
                    NodeList elementsByTagName3 = documentElement.getElementsByTagName("alias");
                    int length3 = elementsByTagName3.getLength();
                    for (int i3 = 0; i3 < length3; i3++) {
                        Node item3 = elementsByTagName3.item(i3);
                        Node namedItem2 = item3.getAttributes().getNamedItem("name");
                        Node namedItem3 = item3.getAttributes().getNamedItem("to");
                        if (!(namedItem2 == null || namedItem3 == null)) {
                            ArrayList arrayList3 = new ArrayList();
                            for (String str : arrayList) {
                                elementsByTagName = elementsByTagName;
                                length = length;
                                if (str.equals(namedItem3.getNodeValue())) {
                                    arrayList3.add(namedItem2.getNodeValue());
                                }
                            }
                            arrayList.addAll(arrayList3);
                        }
                        elementsByTagName = elementsByTagName;
                        length = length;
                        this.f41189g.put(arrayList, arrayList2);
                    }
                    elementsByTagName = elementsByTagName;
                    length = length;
                    this.f41189g.put(arrayList, arrayList2);
                } else {
                    return;
                }
            }
        } else {
            NodeList elementsByTagName4 = documentElement.getElementsByTagName("family");
            int length4 = elementsByTagName4.getLength();
            for (int i4 = 0; i4 < length4; i4++) {
                Node item4 = elementsByTagName4.item(i4);
                Node node2 = null;
                if (item4 instanceof Element) {
                    Element element = (Element) item4;
                    NodeList elementsByTagName5 = element.getElementsByTagName("nameset");
                    NodeList elementsByTagName6 = element.getElementsByTagName("fileset");
                    if (elementsByTagName5 == null || elementsByTagName6 == null || elementsByTagName5.getLength() != 1 || elementsByTagName6.getLength() != 1) {
                        C12118c.m31263e("GFontConfigParser", "nameset or fileset node doesn't exist.");
                        return;
                    } else {
                        node2 = elementsByTagName5.item(0);
                        node = elementsByTagName6.item(0);
                    }
                } else {
                    node = null;
                }
                if (node2 == null || node == null) {
                    C12118c.m31263e("GFontConfigParser", "nameset or fileset is invalid.");
                    return;
                }
                NodeList childNodes = node2.getChildNodes();
                NodeList childNodes2 = node.getChildNodes();
                if (childNodes == null || childNodes2 == null) {
                    C12118c.m31263e("GFontConfigParser", "nameset or fileset is empty.");
                    return;
                }
                int length5 = childNodes.getLength();
                int length6 = childNodes2.getLength();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                int i5 = 0;
                while (i5 < length6) {
                    Node item5 = childNodes2.item(i5);
                    if (item5 instanceof Element) {
                        Element element2 = (Element) item5;
                        nodeList = elementsByTagName4;
                        if (element2.getTagName().equals("file")) {
                            arrayList5.add(element2.getTextContent());
                        }
                    } else {
                        nodeList = elementsByTagName4;
                    }
                    i5++;
                    elementsByTagName4 = nodeList;
                }
                elementsByTagName4 = elementsByTagName4;
                for (int i6 = 0; i6 < length5; i6++) {
                    Node item6 = childNodes.item(i6);
                    if (item6 instanceof Element) {
                        Element element3 = (Element) item6;
                        if (element3.getTagName().equals("name")) {
                            arrayList4.add(element3.getTextContent());
                        }
                    }
                }
                this.f41189g.put(arrayList4, arrayList5);
            }
        }
    }

    /* renamed from: b */
    private void m31194b(Document document) throws Exception {
        List<String> list = this.f41190h;
        if (list == null) {
            this.f41190h = new ArrayList();
        } else {
            list.clear();
        }
        Element documentElement = document.getDocumentElement();
        if (!documentElement.getTagName().equals("familyset")) {
            C12118c.m31263e("GFontConfigParser", "Can't find familyset.");
            return;
        }
        NodeList elementsByTagName = documentElement.getElementsByTagName("family");
        int length = elementsByTagName.getLength();
        for (int i = 0; i < length; i++) {
            Node item = elementsByTagName.item(i);
            Node node = null;
            if (item instanceof Element) {
                NodeList elementsByTagName2 = ((Element) item).getElementsByTagName("fileset");
                if (elementsByTagName2 == null || elementsByTagName2.getLength() != 1) {
                    C12118c.m31263e("GFontConfigParser", "nameset or fileset node doesn't exist.");
                    return;
                }
                node = elementsByTagName2.item(0);
            }
            if (node == null) {
                C12118c.m31263e("GFontConfigParser", "nameset or fileset is invalid.");
                return;
            }
            NodeList childNodes = node.getChildNodes();
            if (childNodes == null) {
                C12118c.m31263e("GFontConfigParser", "nameset or fileset is empty.");
                return;
            }
            int length2 = childNodes.getLength();
            for (int i2 = 0; i2 < length2; i2++) {
                Node item2 = childNodes.item(i2);
                if (item2 instanceof Element) {
                    Element element = (Element) item2;
                    if (element.getTagName().equals("file")) {
                        this.f41190h.add(element.getTextContent());
                    }
                }
            }
        }
    }
}
