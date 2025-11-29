package com.taobao.gcanvas;

import android.os.Build.VERSION;
import android.util.Log;
import com.seven.movie.commonservice.api.ApiConstant.SMALL_WEB;
import com.taobao.gcanvas.util.GLog;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class GFontConfigParser {
    private static final String FALLBACK_FONT = "DroidSansFallback.ttf";
    private static final String FALLBACK_FONTS_FILE = "/system/etc/fallback_fonts.xml";
    private static final String SYSTEM_FONTS_FILE = "/system/etc/system_fonts.xml";
    private static final String SYSTEM_FONTS_FILE_LOLLIPOP = "/system/etc/fonts.xml";
    private static final String SYSTEM_FONT_LOCATION = "/system/fonts/";
    private List<String> mFallbackFonts = null;
    private HashMap<List<String>, List<String>> mFontFamilies = null;
    private boolean mIsInitialized = false;

    public String getSystemFontLocation() {
        return SYSTEM_FONT_LOCATION;
    }

    public GFontConfigParser() {
        if (!this.mIsInitialized) {
            readConfigFile();
            readFallbackConfigFile();
            this.mIsInitialized = true;
        }
    }

    public HashMap<List<String>, List<String>> getFontFamilies() {
        return this.mFontFamilies;
    }

    public List<String> getFallbackFontsList() {
        return this.mFallbackFonts;
    }

    public String getFallbackFont() {
        if (new File("/system/fonts/DroidSansFallbackBBK.ttf").exists()) {
            return "DroidSansFallbackBBK.ttf";
        }
        if (new File("/system/fonts/NotoSansHans-Regular.otf").exists()) {
            return "NotoSansHans-Regular.otf";
        }
        if (new File("/system/fonts/NotoSansSC-Regular.otf").exists()) {
            return "NotoSansSC-Regular.otf";
        }
        if (new File("/system/fonts/NotoSansCJK-Regular.ttc").exists()) {
            return "NotoSansCJK-Regular.ttc";
        }
        return new File("/system/fonts/DroidSansFallback.ttf").exists() ? FALLBACK_FONT : "DroidSans.ttf";
    }

    private void readFallbackConfigFile() {
        try {
            DocumentBuilder newDocumentBuilder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
            File file = new File(FALLBACK_FONTS_FILE);
            if (file.exists()) {
                parseFallbackXML(newDocumentBuilder.parse(file));
            }
        } catch (Exception e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("readFallbackConfigFile ");
            stringBuilder.append(e.getMessage());
            Log.e("GFontConfigParser", stringBuilder.toString());
        }
    }

    private void readConfigFile() {
        try {
            Document parse;
            DocumentBuilder newDocumentBuilder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
            if (VERSION.SDK_INT >= 21) {
                parse = newDocumentBuilder.parse(new File(SYSTEM_FONTS_FILE_LOLLIPOP));
            } else {
                parse = newDocumentBuilder.parse(new File(SYSTEM_FONTS_FILE));
            }
            parseXML(parse);
        } catch (Exception e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("readConfigFile exception:");
            stringBuilder.append(e.getMessage());
            GLog.e("GFontConfigParser", stringBuilder.toString());
        }
    }

    private void parseXML(Document document) throws Exception {
        HashMap hashMap = this.mFontFamilies;
        if (hashMap == null) {
            r0.mFontFamilies = new HashMap();
        } else {
            hashMap.clear();
        }
        Element documentElement = document.getDocumentElement();
        String str = "GFontConfigParser";
        if (documentElement.getTagName().equals("familyset")) {
            String str2 = "nameset or fileset is invalid.";
            String str3 = "family";
            String str4 = "name";
            int i;
            Node node;
            int length;
            Node item;
            if (VERSION.SDK_INT < 21) {
                NodeList elementsByTagName = documentElement.getElementsByTagName(str3);
                int length2 = elementsByTagName.getLength();
                i = 0;
                while (i < length2) {
                    Element element;
                    NodeList elementsByTagName2;
                    NodeList elementsByTagName3;
                    Node item2 = elementsByTagName.item(i);
                    node = null;
                    if (item2 instanceof Element) {
                        element = (Element) item2;
                        elementsByTagName2 = element.getElementsByTagName("nameset");
                        elementsByTagName3 = element.getElementsByTagName("fileset");
                        if (!(elementsByTagName2 == null || elementsByTagName3 == null || elementsByTagName2.getLength() != 1)) {
                            if (elementsByTagName3.getLength() == 1) {
                                node = elementsByTagName2.item(0);
                                item2 = elementsByTagName3.item(0);
                            }
                        }
                        GLog.w(str, "nameset or fileset node doesn't exist.");
                        return;
                    }
                    item2 = null;
                    if (node != null) {
                        if (item2 != null) {
                            elementsByTagName2 = node.getChildNodes();
                            elementsByTagName3 = item2.getChildNodes();
                            if (elementsByTagName2 != null) {
                                if (elementsByTagName3 != null) {
                                    NodeList nodeList;
                                    int length3 = elementsByTagName2.getLength();
                                    length = elementsByTagName3.getLength();
                                    List arrayList = new ArrayList();
                                    List arrayList2 = new ArrayList();
                                    int i2 = 0;
                                    while (i2 < length) {
                                        item = elementsByTagName3.item(i2);
                                        if (item instanceof Element) {
                                            Element element2 = (Element) item;
                                            nodeList = elementsByTagName;
                                            if (element2.getTagName().equals("file")) {
                                                arrayList2.add(element2.getTextContent());
                                            }
                                        } else {
                                            nodeList = elementsByTagName;
                                        }
                                        i2++;
                                        elementsByTagName = nodeList;
                                    }
                                    nodeList = elementsByTagName;
                                    for (int i3 = 0; i3 < length3; i3++) {
                                        item2 = elementsByTagName2.item(i3);
                                        if (item2 instanceof Element) {
                                            element = (Element) item2;
                                            if (element.getTagName().equals(str4)) {
                                                arrayList.add(element.getTextContent());
                                            }
                                        }
                                    }
                                    r0.mFontFamilies.put(arrayList, arrayList2);
                                    i++;
                                    elementsByTagName = nodeList;
                                }
                            }
                            GLog.w(str, "nameset or fileset is empty.");
                            return;
                        }
                    }
                    GLog.w(str, str2);
                    break;
                }
            }
            NodeList elementsByTagName4 = documentElement.getElementsByTagName(str3);
            i = elementsByTagName4.getLength();
            int i4 = 0;
            while (i4 < i) {
                node = elementsByTagName4.item(i4);
                node.getAttributes();
                Node namedItem = node.getAttributes().getNamedItem(str4);
                if (namedItem == null) {
                    break;
                }
                NodeList elementsByTagName5 = ((Element) node).getElementsByTagName("font");
                if (elementsByTagName5 == null) {
                    GLog.w(str, str2);
                    break;
                }
                int i5;
                Node item3;
                NodeList nodeList2;
                int i6;
                length = elementsByTagName5.getLength();
                List<String> arrayList3 = new ArrayList();
                arrayList3.add(namedItem.getNodeValue());
                List arrayList4 = new ArrayList();
                for (i5 = 0; i5 < length; i5++) {
                    item3 = elementsByTagName5.item(i5);
                    if (item3 instanceof Element) {
                        arrayList4.add(((Element) item3).getTextContent());
                    }
                }
                elementsByTagName5 = documentElement.getElementsByTagName(SMALL_WEB.ALIAS);
                length = elementsByTagName5.getLength();
                i5 = 0;
                while (i5 < length) {
                    item3 = elementsByTagName5.item(i5);
                    item = item3.getAttributes().getNamedItem(str4);
                    Node namedItem2 = item3.getAttributes().getNamedItem("to");
                    if (item == null) {
                        break;
                    } else if (namedItem2 == null) {
                        break;
                    } else {
                        Collection arrayList5 = new ArrayList();
                        for (String equals : arrayList3) {
                            nodeList2 = elementsByTagName4;
                            i6 = i;
                            if (equals.equals(namedItem2.getNodeValue())) {
                                arrayList5.add(item.getNodeValue());
                            }
                            i = i6;
                            elementsByTagName4 = nodeList2;
                        }
                        nodeList2 = elementsByTagName4;
                        i6 = i;
                        arrayList3.addAll(arrayList5);
                        i5++;
                    }
                }
                nodeList2 = elementsByTagName4;
                i6 = i;
                r0.mFontFamilies.put(arrayList3, arrayList4);
                i4++;
                i = i6;
                elementsByTagName4 = nodeList2;
            }
            return;
        }
        GLog.w(str, "Can't find familyset.");
    }

    private void parseFallbackXML(Document document) throws Exception {
        List list = this.mFallbackFonts;
        if (list == null) {
            this.mFallbackFonts = new ArrayList();
        } else {
            list.clear();
        }
        document = document.getDocumentElement();
        String str = "GFontConfigParser";
        if (document.getTagName().equals("familyset")) {
            document = document.getElementsByTagName("family");
            int length = document.getLength();
            for (int i = 0; i < length; i++) {
                NodeList elementsByTagName;
                Node item = document.item(i);
                Node node = null;
                if (item instanceof Element) {
                    elementsByTagName = ((Element) item).getElementsByTagName("fileset");
                    if (elementsByTagName != null) {
                        if (elementsByTagName.getLength() == 1) {
                            node = elementsByTagName.item(0);
                        }
                    }
                    GLog.w(str, "nameset or fileset node doesn't exist.");
                    return;
                }
                if (node == null) {
                    GLog.w(str, "nameset or fileset is invalid.");
                    return;
                }
                elementsByTagName = node.getChildNodes();
                if (elementsByTagName == null) {
                    GLog.w(str, "nameset or fileset is empty.");
                    return;
                }
                int length2 = elementsByTagName.getLength();
                for (int i2 = 0; i2 < length2; i2++) {
                    Node item2 = elementsByTagName.item(i2);
                    if (item2 instanceof Element) {
                        Element element = (Element) item2;
                        if (element.getTagName().equals("file")) {
                            this.mFallbackFonts.add(element.getTextContent());
                        }
                    }
                }
            }
            return;
        }
        GLog.w(str, "Can't find familyset.");
    }
}
