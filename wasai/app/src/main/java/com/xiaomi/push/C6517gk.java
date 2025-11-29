package com.xiaomi.push;

import android.text.TextUtils;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.tencent.connect.common.Constants;
import com.tencent.qcloud.tim.uikit.utils.TUIKitConstants;
import com.wasai.apk.socket.ConnectManager;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6503ga;
import com.xiaomi.push.C6508ge;
import com.xiaomi.push.C6512gg;
import com.xiaomi.push.service.C6671av;
import com.xiaomi.push.service.C6689be;
import com.xiaomi.push.service.C6721f;
import java.io.ByteArrayInputStream;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* renamed from: com.xiaomi.push.gk */
/* loaded from: classes2.dex */
public class C6517gk {

    /* renamed from: a */
    private static XmlPullParser f24775a;

    /* renamed from: a */
    public static C6500fz m1738a(String str, String str2, XmlPullParser xmlPullParser) {
        Object a = C6516gj.m1744a().m1741a("all", "xm:chat");
        if (a == null || !(a instanceof C6721f)) {
            return null;
        }
        return ((C6721f) a).m537b(xmlPullParser);
    }

    /* renamed from: a */
    public static C6503ga m1732a(XmlPullParser xmlPullParser, AbstractC6485fl flVar) {
        String attributeValue = xmlPullParser.getAttributeValue("", "id");
        String attributeValue2 = xmlPullParser.getAttributeValue("", "to");
        String attributeValue3 = xmlPullParser.getAttributeValue("", TUIKitConstants.ProfileType.FROM);
        String attributeValue4 = xmlPullParser.getAttributeValue("", "chid");
        C6503ga.C6504a a = C6503ga.C6504a.m1794a(xmlPullParser.getAttributeValue("", "type"));
        HashMap hashMap = new HashMap();
        boolean z = false;
        for (int i = 0; i < xmlPullParser.getAttributeCount(); i++) {
            String attributeName = xmlPullParser.getAttributeName(i);
            hashMap.put(attributeName, xmlPullParser.getAttributeValue("", attributeName));
        }
        C6503ga gaVar = null;
        C6512gg ggVar = null;
        while (!z) {
            int next = xmlPullParser.next();
            if (next == 2) {
                String name = xmlPullParser.getName();
                String namespace = xmlPullParser.getNamespace();
                if (name.equals("error")) {
                    ggVar = m1734a(xmlPullParser);
                } else {
                    gaVar = new C6503ga();
                    gaVar.m1773a(m1738a(name, namespace, xmlPullParser));
                }
            } else if (next == 3 && xmlPullParser.getName().equals("iq")) {
                z = true;
            }
        }
        if (gaVar == null) {
            if (C6503ga.C6504a.f24688a == a || C6503ga.C6504a.f24689b == a) {
                C6518gl glVar = new C6518gl();
                glVar.m1766k(attributeValue);
                glVar.m1762m(attributeValue3);
                glVar.m1760n(attributeValue2);
                glVar.m1796a(C6503ga.C6504a.f24691d);
                glVar.m1764l(attributeValue4);
                glVar.m1772a(new C6512gg(C6512gg.C6513a.f24751e));
                flVar.mo1871a(glVar);
                AbstractC6188c.m3163d("iq usage error. send packet in packet parser.");
                return null;
            }
            gaVar = new C6519gm();
        }
        gaVar.m1766k(attributeValue);
        gaVar.m1762m(attributeValue2);
        gaVar.m1764l(attributeValue4);
        gaVar.m1760n(attributeValue3);
        gaVar.m1796a(a);
        gaVar.m1772a(ggVar);
        gaVar.m1795a(hashMap);
        return gaVar;
    }

    /* renamed from: a */
    public static AbstractC6506gc m1737a(XmlPullParser xmlPullParser) {
        String str;
        boolean z = false;
        String str2 = null;
        if ("1".equals(xmlPullParser.getAttributeValue("", "s"))) {
            String attributeValue = xmlPullParser.getAttributeValue("", "chid");
            String attributeValue2 = xmlPullParser.getAttributeValue("", "id");
            String attributeValue3 = xmlPullParser.getAttributeValue("", TUIKitConstants.ProfileType.FROM);
            String attributeValue4 = xmlPullParser.getAttributeValue("", "to");
            String attributeValue5 = xmlPullParser.getAttributeValue("", "type");
            C6671av.C6673b a = C6671av.m655a().m644a(attributeValue, attributeValue4);
            if (a == null) {
                a = C6671av.m655a().m644a(attributeValue, attributeValue3);
            }
            if (a != null) {
                AbstractC6506gc gcVar = null;
                while (!z) {
                    int next = xmlPullParser.next();
                    if (next == 2) {
                        if (!"s".equals(xmlPullParser.getName())) {
                            throw new C6497fw("error while receiving a encrypted message with wrong format");
                        } else if (xmlPullParser.next() == 4) {
                            String text = xmlPullParser.getText();
                            if ("5".equals(attributeValue) || Constants.VIA_SHARE_TYPE_INFO.equals(attributeValue)) {
                                C6505gb gbVar = new C6505gb();
                                gbVar.m1764l(attributeValue);
                                gbVar.m1791b(true);
                                gbVar.m1760n(attributeValue3);
                                gbVar.m1762m(attributeValue4);
                                gbVar.m1766k(attributeValue2);
                                gbVar.m1783f(attributeValue5);
                                String[] strArr = null;
                                C6500fz fzVar = new C6500fz("s", null, strArr, strArr);
                                fzVar.m1817a(text);
                                gbVar.m1773a(fzVar);
                                return gbVar;
                            }
                            m1731a(C6689be.m604a(C6689be.m607a(a.f25909h, attributeValue2), text));
                            f24775a.next();
                            gcVar = m1737a(f24775a);
                        } else {
                            throw new C6497fw("error while receiving a encrypted message with wrong format");
                        }
                    } else if (next == 3 && xmlPullParser.getName().equals(ConnectManager.MESSAGE)) {
                        z = true;
                    }
                }
                if (gcVar != null) {
                    return gcVar;
                }
                throw new C6497fw("error while receiving a encrypted message with wrong format");
            }
            throw new C6497fw("the channel id is wrong while receiving a encrypted message");
        }
        C6505gb gbVar2 = new C6505gb();
        String attributeValue6 = xmlPullParser.getAttributeValue("", "id");
        if (attributeValue6 == null) {
            attributeValue6 = "ID_NOT_AVAILABLE";
        }
        gbVar2.m1766k(attributeValue6);
        gbVar2.m1762m(xmlPullParser.getAttributeValue("", "to"));
        gbVar2.m1760n(xmlPullParser.getAttributeValue("", TUIKitConstants.ProfileType.FROM));
        gbVar2.m1764l(xmlPullParser.getAttributeValue("", "chid"));
        gbVar2.mo1750a(xmlPullParser.getAttributeValue("", "appid"));
        try {
            str = xmlPullParser.getAttributeValue("", "transient");
        } catch (Exception unused) {
            str = null;
        }
        try {
            String attributeValue7 = xmlPullParser.getAttributeValue("", "seq");
            if (!TextUtils.isEmpty(attributeValue7)) {
                gbVar2.m1792b(attributeValue7);
            }
        } catch (Exception unused2) {
        }
        try {
            String attributeValue8 = xmlPullParser.getAttributeValue("", "mseq");
            if (!TextUtils.isEmpty(attributeValue8)) {
                gbVar2.m1789c(attributeValue8);
            }
        } catch (Exception unused3) {
        }
        try {
            String attributeValue9 = xmlPullParser.getAttributeValue("", "fseq");
            if (!TextUtils.isEmpty(attributeValue9)) {
                gbVar2.m1787d(attributeValue9);
            }
        } catch (Exception unused4) {
        }
        try {
            String attributeValue10 = xmlPullParser.getAttributeValue("", "status");
            if (!TextUtils.isEmpty(attributeValue10)) {
                gbVar2.m1785e(attributeValue10);
            }
        } catch (Exception unused5) {
        }
        gbVar2.m1793a(!TextUtils.isEmpty(str) && str.equalsIgnoreCase("true"));
        gbVar2.m1783f(xmlPullParser.getAttributeValue("", "type"));
        String b = m1730b(xmlPullParser);
        if (b == null || "".equals(b.trim())) {
            AbstractC6506gc.m1756q();
        } else {
            gbVar2.m1777j(b);
        }
        while (!z) {
            int next2 = xmlPullParser.next();
            if (next2 == 2) {
                String name = xmlPullParser.getName();
                String namespace = xmlPullParser.getNamespace();
                if (TextUtils.isEmpty(namespace)) {
                    namespace = "xm";
                }
                if (name.equals("subject")) {
                    m1730b(xmlPullParser);
                    gbVar2.m1781g(m1733a(xmlPullParser));
                } else if (name.equals("body")) {
                    String attributeValue11 = xmlPullParser.getAttributeValue("", "encode");
                    String a2 = m1733a(xmlPullParser);
                    if (!TextUtils.isEmpty(attributeValue11)) {
                        gbVar2.mo1770a(a2, attributeValue11);
                    } else {
                        gbVar2.m1779h(a2);
                    }
                } else if (name.equals("thread")) {
                    if (str2 == null) {
                        str2 = xmlPullParser.nextText();
                    }
                } else if (name.equals("error")) {
                    gbVar2.m1772a(m1734a(xmlPullParser));
                } else {
                    gbVar2.m1773a(m1738a(name, namespace, xmlPullParser));
                }
            } else if (next2 == 3 && xmlPullParser.getName().equals(ConnectManager.MESSAGE)) {
                z = true;
            }
        }
        gbVar2.m1778i(str2);
        return gbVar2;
    }

    /* renamed from: a */
    public static C6508ge m1736a(XmlPullParser xmlPullParser) {
        C6508ge.EnumC6510b bVar = C6508ge.EnumC6510b.available;
        String attributeValue = xmlPullParser.getAttributeValue("", "type");
        if (attributeValue != null && !attributeValue.equals("")) {
            try {
                bVar = C6508ge.EnumC6510b.valueOf(attributeValue);
            } catch (IllegalArgumentException unused) {
                PrintStream printStream = System.err;
                printStream.println("Found invalid presence type " + attributeValue);
            }
        }
        C6508ge geVar = new C6508ge(bVar);
        geVar.m1762m(xmlPullParser.getAttributeValue("", "to"));
        geVar.m1760n(xmlPullParser.getAttributeValue("", TUIKitConstants.ProfileType.FROM));
        geVar.m1764l(xmlPullParser.getAttributeValue("", "chid"));
        String attributeValue2 = xmlPullParser.getAttributeValue("", "id");
        if (attributeValue2 == null) {
            attributeValue2 = "ID_NOT_AVAILABLE";
        }
        geVar.m1766k(attributeValue2);
        boolean z = false;
        while (!z) {
            int next = xmlPullParser.next();
            if (next == 2) {
                String name = xmlPullParser.getName();
                String namespace = xmlPullParser.getNamespace();
                if (name.equals("status")) {
                    geVar.mo1750a(xmlPullParser.nextText());
                } else if (name.equals("priority")) {
                    try {
                        geVar.m1753a(Integer.parseInt(xmlPullParser.nextText()));
                    } catch (NumberFormatException unused2) {
                    } catch (IllegalArgumentException unused3) {
                        geVar.m1753a(0);
                    }
                } else if (name.equals("show")) {
                    String nextText = xmlPullParser.nextText();
                    try {
                        geVar.m1752a(C6508ge.EnumC6509a.valueOf(nextText));
                    } catch (IllegalArgumentException unused4) {
                        PrintStream printStream2 = System.err;
                        printStream2.println("Found invalid presence mode " + nextText);
                    }
                } else if (name.equals("error")) {
                    geVar.m1772a(m1734a(xmlPullParser));
                } else {
                    geVar.m1773a(m1738a(name, namespace, xmlPullParser));
                }
            } else if (next == 3 && xmlPullParser.getName().equals("presence")) {
                z = true;
            }
        }
        return geVar;
    }

    /* renamed from: a */
    public static C6511gf m1735a(XmlPullParser xmlPullParser) {
        C6511gf gfVar = null;
        boolean z = false;
        while (!z) {
            int next = xmlPullParser.next();
            if (next == 2) {
                gfVar = new C6511gf(xmlPullParser.getName());
            } else if (next == 3 && xmlPullParser.getName().equals("error")) {
                z = true;
            }
        }
        return gfVar;
    }

    /* renamed from: a */
    public static C6512gg m1734a(XmlPullParser xmlPullParser) {
        String str = "-1";
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        String str2 = null;
        String str3 = null;
        for (int i = 0; i < xmlPullParser.getAttributeCount(); i++) {
            if (xmlPullParser.getAttributeName(i).equals(JThirdPlatFormInterface.KEY_CODE)) {
                str = xmlPullParser.getAttributeValue("", JThirdPlatFormInterface.KEY_CODE);
            }
            if (xmlPullParser.getAttributeName(i).equals("type")) {
                str2 = xmlPullParser.getAttributeValue("", "type");
            }
            if (xmlPullParser.getAttributeName(i).equals("reason")) {
                str3 = xmlPullParser.getAttributeValue("", "reason");
            }
        }
        String str4 = null;
        String str5 = null;
        while (!z) {
            int next = xmlPullParser.next();
            if (next == 2) {
                if (xmlPullParser.getName().equals("text")) {
                    str5 = xmlPullParser.nextText();
                } else {
                    String name = xmlPullParser.getName();
                    String namespace = xmlPullParser.getNamespace();
                    if ("urn:ietf:params:xml:ns:xmpp-stanzas".equals(namespace)) {
                        str4 = name;
                    } else {
                        arrayList.add(m1738a(name, namespace, xmlPullParser));
                    }
                }
            } else if (next == 3) {
                if (xmlPullParser.getName().equals("error")) {
                    z = true;
                }
            } else if (next == 4) {
                str5 = xmlPullParser.getText();
            }
        }
        return new C6512gg(Integer.parseInt(str), str2 == null ? "cancel" : str2, str3, str4, str5, arrayList);
    }

    /* renamed from: a */
    private static String m1733a(XmlPullParser xmlPullParser) {
        String str = "";
        int depth = xmlPullParser.getDepth();
        while (true) {
            if (xmlPullParser.next() == 3 && xmlPullParser.getDepth() == depth) {
                return str;
            }
            str = str + xmlPullParser.getText();
        }
    }

    /* renamed from: a */
    private static void m1731a(byte[] bArr) {
        if (f24775a == null) {
            try {
                f24775a = XmlPullParserFactory.newInstance().newPullParser();
                f24775a.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
            } catch (XmlPullParserException e) {
                e.printStackTrace();
            }
        }
        f24775a.setInput(new InputStreamReader(new ByteArrayInputStream(bArr)));
    }

    /* renamed from: b */
    private static String m1730b(XmlPullParser xmlPullParser) {
        for (int i = 0; i < xmlPullParser.getAttributeCount(); i++) {
            String attributeName = xmlPullParser.getAttributeName(i);
            if ("xml:lang".equals(attributeName) || ("lang".equals(attributeName) && "xml".equals(xmlPullParser.getAttributePrefix(i)))) {
                return xmlPullParser.getAttributeValue(i);
            }
        }
        return null;
    }
}
