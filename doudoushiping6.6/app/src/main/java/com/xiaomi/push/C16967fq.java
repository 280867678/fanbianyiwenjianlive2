package com.xiaomi.push;

import android.text.TextUtils;
import co.tinode.tinodesdk.p041db.TopicDb;
import com.google.android.exoplayer2.text.p214f.C6639b;
import com.one.cucumber.constants.AbstractC8888a;
import com.umeng.commonsdk.proguard.C16041ao;
import com.umeng.socialize.net.dplus.C16398a;
import com.umeng.socialize.p421e.p425d.C16323b;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C16956fh;
import com.xiaomi.push.C16962fm;
import com.xiaomi.push.C16985ge;
import com.xiaomi.push.service.C17128ag;
import com.xiaomi.push.service.C17145av;
import com.xiaomi.push.service.C17168bj;
import io.fabric.sdk.android.services.settings.C17720u;
import java.io.ByteArrayInputStream;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import javax.xml.XMLConstants;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* renamed from: com.xiaomi.push.fq */
/* loaded from: classes5.dex */
public class C16967fq {

    /* renamed from: a */
    private static XmlPullParser f53418a;

    /* renamed from: a */
    public static C16955fg m20498a(String str, String str2, XmlPullParser xmlPullParser) {
        Object a = C16966fp.m20504a().m20503a("all", "xm:chat");
        if (a == null || !(a instanceof C17168bj)) {
            return null;
        }
        return ((C17168bj) a).m19353b(xmlPullParser);
    }

    /* renamed from: a */
    public static C16956fh m20496a(XmlPullParser xmlPullParser, AbstractC16936ep epVar) {
        String attributeValue = xmlPullParser.getAttributeValue("", "id");
        String attributeValue2 = xmlPullParser.getAttributeValue("", "to");
        String attributeValue3 = xmlPullParser.getAttributeValue("", "from");
        String attributeValue4 = xmlPullParser.getAttributeValue("", "chid");
        C16956fh.C16957a a = C16956fh.C16957a.m20553a(xmlPullParser.getAttributeValue("", "type"));
        HashMap hashMap = new HashMap();
        boolean z = false;
        for (int i = 0; i < xmlPullParser.getAttributeCount(); i++) {
            String attributeName = xmlPullParser.getAttributeName(i);
            hashMap.put(attributeName, xmlPullParser.getAttributeValue("", attributeName));
        }
        C16956fh fhVar = null;
        C16962fm fmVar = null;
        while (!z) {
            int next = xmlPullParser.next();
            if (next == 2) {
                String name = xmlPullParser.getName();
                String namespace = xmlPullParser.getNamespace();
                if (name.equals("error")) {
                    fmVar = m20492d(xmlPullParser);
                } else {
                    fhVar = new C16956fh();
                    fhVar.m20532a(m20498a(name, namespace, xmlPullParser));
                }
            } else if (next == 3 && xmlPullParser.getName().equals("iq")) {
                z = true;
            }
        }
        if (fhVar == null) {
            if (C16956fh.C16957a.f53350a == a || C16956fh.C16957a.f53351b == a) {
                C16968fr frVar = new C16968fr();
                frVar.m20527k(attributeValue);
                frVar.m20523m(attributeValue3);
                frVar.m20521n(attributeValue2);
                frVar.m20555a(C16956fh.C16957a.f53353d);
                frVar.m20525l(attributeValue4);
                frVar.m20531a(new C16962fm(C16962fm.C16963a.f53394e));
                epVar.mo20664a(frVar);
                AbstractC16662c.m22013d("iq usage error. send packet in packet parser.");
                return null;
            }
            fhVar = new C16969fs();
        }
        fhVar.m20527k(attributeValue);
        fhVar.m20523m(attributeValue2);
        fhVar.m20525l(attributeValue4);
        fhVar.m20521n(attributeValue3);
        fhVar.m20555a(a);
        fhVar.m20531a(fmVar);
        fhVar.m20554a(hashMap);
        return fhVar;
    }

    /* renamed from: a */
    public static AbstractC16959fj m20497a(XmlPullParser xmlPullParser) {
        String str;
        boolean z = false;
        String str2 = null;
        if ("1".equals(xmlPullParser.getAttributeValue("", C16041ao.f49863ap))) {
            String attributeValue = xmlPullParser.getAttributeValue("", "chid");
            String attributeValue2 = xmlPullParser.getAttributeValue("", "id");
            String attributeValue3 = xmlPullParser.getAttributeValue("", "from");
            String attributeValue4 = xmlPullParser.getAttributeValue("", "to");
            String attributeValue5 = xmlPullParser.getAttributeValue("", "type");
            C17145av.C17147b b = C17145av.m19409a().m19400b(attributeValue, attributeValue4);
            if (b == null) {
                b = C17145av.m19409a().m19400b(attributeValue, attributeValue3);
            }
            if (b != null) {
                AbstractC16959fj fjVar = null;
                while (!z) {
                    int next = xmlPullParser.next();
                    if (next == 2) {
                        if (!C16041ao.f49863ap.equals(xmlPullParser.getName())) {
                            throw new C16973fw("error while receiving a encrypted message with wrong format");
                        } else if (xmlPullParser.next() == 4) {
                            String text = xmlPullParser.getText();
                            if ("5".equals(attributeValue) || AbstractC8888a.f28876f.equals(attributeValue)) {
                                C16958fi fiVar = new C16958fi();
                                fiVar.m20525l(attributeValue);
                                fiVar.m20547b(true);
                                fiVar.m20521n(attributeValue3);
                                fiVar.m20523m(attributeValue4);
                                fiVar.m20527k(attributeValue2);
                                fiVar.m20540f(attributeValue5);
                                String[] strArr = null;
                                C16955fg fgVar = new C16955fg(C16041ao.f49863ap, null, strArr, strArr);
                                fgVar.m20560b(text);
                                fiVar.m20532a(fgVar);
                                return fiVar;
                            }
                            m20495a(C17128ag.m19459a(C17128ag.m19462a(b.f54624i, attributeValue2), text));
                            f53418a.next();
                            fjVar = m20497a(f53418a);
                        } else {
                            throw new C16973fw("error while receiving a encrypted message with wrong format");
                        }
                    } else if (next == 3 && xmlPullParser.getName().equals(C17720u.f56325aw)) {
                        z = true;
                    }
                }
                if (fjVar != null) {
                    return fjVar;
                }
                throw new C16973fw("error while receiving a encrypted message with wrong format");
            }
            throw new C16973fw("the channel id is wrong while receiving a encrypted message");
        }
        C16958fi fiVar2 = new C16958fi();
        String attributeValue6 = xmlPullParser.getAttributeValue("", "id");
        if (attributeValue6 == null) {
            attributeValue6 = "ID_NOT_AVAILABLE";
        }
        fiVar2.m20527k(attributeValue6);
        fiVar2.m20523m(xmlPullParser.getAttributeValue("", "to"));
        fiVar2.m20521n(xmlPullParser.getAttributeValue("", "from"));
        fiVar2.m20525l(xmlPullParser.getAttributeValue("", "chid"));
        fiVar2.m20551a(xmlPullParser.getAttributeValue("", "appid"));
        try {
            str = xmlPullParser.getAttributeValue("", "transient");
        } catch (Exception unused) {
            str = null;
        }
        try {
            String attributeValue7 = xmlPullParser.getAttributeValue("", TopicDb.COLUMN_NAME_SEQ);
            if (!TextUtils.isEmpty(attributeValue7)) {
                fiVar2.m20548b(attributeValue7);
            }
        } catch (Exception unused2) {
        }
        try {
            String attributeValue8 = xmlPullParser.getAttributeValue("", "mseq");
            if (!TextUtils.isEmpty(attributeValue8)) {
                fiVar2.m20546c(attributeValue8);
            }
        } catch (Exception unused3) {
        }
        try {
            String attributeValue9 = xmlPullParser.getAttributeValue("", "fseq");
            if (!TextUtils.isEmpty(attributeValue9)) {
                fiVar2.m20544d(attributeValue9);
            }
        } catch (Exception unused4) {
        }
        try {
            String attributeValue10 = xmlPullParser.getAttributeValue("", "status");
            if (!TextUtils.isEmpty(attributeValue10)) {
                fiVar2.m20542e(attributeValue10);
            }
        } catch (Exception unused5) {
        }
        fiVar2.m20549a(!TextUtils.isEmpty(str) && str.equalsIgnoreCase("true"));
        fiVar2.m20540f(xmlPullParser.getAttributeValue("", "type"));
        String f = m20490f(xmlPullParser);
        if (f == null || "".equals(f.trim())) {
            AbstractC16959fj.m20511u();
        } else {
            fiVar2.m20533j(f);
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
                    m20490f(xmlPullParser);
                    fiVar2.m20538g(m20491e(xmlPullParser));
                } else if (name.equals(C6639b.f21507c)) {
                    String attributeValue11 = xmlPullParser.getAttributeValue("", "encode");
                    String e = m20491e(xmlPullParser);
                    if (!TextUtils.isEmpty(attributeValue11)) {
                        fiVar2.m20550a(e, attributeValue11);
                    } else {
                        fiVar2.m20536h(e);
                    }
                } else if (name.equals("thread")) {
                    if (str2 == null) {
                        str2 = xmlPullParser.nextText();
                    }
                } else if (name.equals("error")) {
                    fiVar2.m20531a(m20492d(xmlPullParser));
                } else {
                    fiVar2.m20532a(m20498a(name, namespace, xmlPullParser));
                }
            } else if (next2 == 3 && xmlPullParser.getName().equals(C17720u.f56325aw)) {
                z = true;
            }
        }
        fiVar2.m20534i(str2);
        return fiVar2;
    }

    /* renamed from: a */
    private static void m20495a(byte[] bArr) {
        if (f53418a == null) {
            try {
                f53418a = XmlPullParserFactory.newInstance().newPullParser();
                f53418a.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
            } catch (XmlPullParserException e) {
                e.printStackTrace();
            }
        }
        f53418a.setInput(new InputStreamReader(new ByteArrayInputStream(bArr)));
    }

    /* renamed from: b */
    public static C16985ge m20494b(XmlPullParser xmlPullParser) {
        C16985ge.EnumC16987b bVar = C16985ge.EnumC16987b.available;
        String attributeValue = xmlPullParser.getAttributeValue("", "type");
        if (attributeValue != null && !attributeValue.equals("")) {
            try {
                bVar = C16985ge.EnumC16987b.valueOf(attributeValue);
            } catch (IllegalArgumentException unused) {
                PrintStream printStream = System.err;
                printStream.println("Found invalid presence type " + attributeValue);
            }
        }
        C16985ge geVar = new C16985ge(bVar);
        geVar.m20523m(xmlPullParser.getAttributeValue("", "to"));
        geVar.m20521n(xmlPullParser.getAttributeValue("", "from"));
        geVar.m20525l(xmlPullParser.getAttributeValue("", "chid"));
        String attributeValue2 = xmlPullParser.getAttributeValue("", "id");
        if (attributeValue2 == null) {
            attributeValue2 = "ID_NOT_AVAILABLE";
        }
        geVar.m20527k(attributeValue2);
        boolean z = false;
        while (!z) {
            int next = xmlPullParser.next();
            if (next == 2) {
                String name = xmlPullParser.getName();
                String namespace = xmlPullParser.getNamespace();
                if (name.equals("status")) {
                    geVar.m20431a(xmlPullParser.nextText());
                } else if (name.equals("priority")) {
                    try {
                        geVar.m20434a(Integer.parseInt(xmlPullParser.nextText()));
                    } catch (NumberFormatException unused2) {
                    } catch (IllegalArgumentException unused3) {
                        geVar.m20434a(0);
                    }
                } else if (name.equals("show")) {
                    String nextText = xmlPullParser.nextText();
                    try {
                        geVar.m20433a(C16985ge.EnumC16986a.valueOf(nextText));
                    } catch (IllegalArgumentException unused4) {
                        PrintStream printStream2 = System.err;
                        printStream2.println("Found invalid presence mode " + nextText);
                    }
                } else if (name.equals("error")) {
                    geVar.m20531a(m20492d(xmlPullParser));
                } else {
                    geVar.m20532a(m20498a(name, namespace, xmlPullParser));
                }
            } else if (next == 3 && xmlPullParser.getName().equals("presence")) {
                z = true;
            }
        }
        return geVar;
    }

    /* renamed from: c */
    public static C16961fl m20493c(XmlPullParser xmlPullParser) {
        C16961fl flVar = null;
        boolean z = false;
        while (!z) {
            int next = xmlPullParser.next();
            if (next == 2) {
                flVar = new C16961fl(xmlPullParser.getName());
            } else if (next == 3 && xmlPullParser.getName().equals("error")) {
                z = true;
            }
        }
        return flVar;
    }

    /* renamed from: d */
    public static C16962fm m20492d(XmlPullParser xmlPullParser) {
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        String str = "-1";
        String str2 = null;
        String str3 = null;
        for (int i = 0; i < xmlPullParser.getAttributeCount(); i++) {
            if (xmlPullParser.getAttributeName(i).equals(C16323b.f50960t)) {
                str = xmlPullParser.getAttributeValue("", C16323b.f50960t);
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
                        arrayList.add(m20498a(name, namespace, xmlPullParser));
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
        return new C16962fm(Integer.parseInt(str), str2 == null ? C16398a.f51289W : str2, str3, str4, str5, arrayList);
    }

    /* renamed from: e */
    private static String m20491e(XmlPullParser xmlPullParser) {
        int depth = xmlPullParser.getDepth();
        String str = "";
        while (true) {
            if (xmlPullParser.next() == 3 && xmlPullParser.getDepth() == depth) {
                return str;
            }
            str = str + xmlPullParser.getText();
        }
    }

    /* renamed from: f */
    private static String m20490f(XmlPullParser xmlPullParser) {
        for (int i = 0; i < xmlPullParser.getAttributeCount(); i++) {
            String attributeName = xmlPullParser.getAttributeName(i);
            if ("xml:lang".equals(attributeName) || ("lang".equals(attributeName) && XMLConstants.XML_NS_PREFIX.equals(xmlPullParser.getAttributePrefix(i)))) {
                return xmlPullParser.getAttributeValue(i);
            }
        }
        return null;
    }
}
