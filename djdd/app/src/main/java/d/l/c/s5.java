package d.l.c;

import android.text.TextUtils;
import com.ali.auth.third.core.model.Constants;
import com.heytap.mcssdk.n.d;
import com.jg.bh.BH;
import com.xiaomi.push.service.m;
import com.xiaomi.push.service.v;
import com.xiaomi.push.service.x0;
import d.l.a.a.a.c;
import d.l.c.i5;
import d.l.c.m5;
import d.l.c.o5;
import java.io.ByteArrayInputStream;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* loaded from: classes.dex */
public class s5 {

    /* renamed from: a  reason: collision with root package name */
    private static XmlPullParser f10829a;

    public static h5 a(String str, String str2, XmlPullParser xmlPullParser) {
        Object a2 = r5.a().m5889a("all", "xm:chat");
        if (a2 == null || !(a2 instanceof x0)) {
            return null;
        }
        return ((x0) a2).a(xmlPullParser);
    }

    public static i5 a(XmlPullParser xmlPullParser, s4 s4Var) {
        String attributeValue = xmlPullParser.getAttributeValue("", "id");
        String attributeValue2 = xmlPullParser.getAttributeValue("", "to");
        String attributeValue3 = xmlPullParser.getAttributeValue("", "from");
        String attributeValue4 = xmlPullParser.getAttributeValue("", "chid");
        i5.a a2 = i5.a.a(xmlPullParser.getAttributeValue("", d.TYPE));
        HashMap hashMap = new HashMap();
        boolean z = false;
        for (int i2 = 0; i2 < xmlPullParser.getAttributeCount(); i2++) {
            String attributeName = xmlPullParser.getAttributeName(i2);
            hashMap.put(attributeName, xmlPullParser.getAttributeValue("", attributeName));
        }
        i5 i5Var = null;
        o5 o5Var = null;
        while (!z) {
            int next = xmlPullParser.next();
            if (next == 2) {
                String name = xmlPullParser.getName();
                String namespace = xmlPullParser.getNamespace();
                if (name.equals("error")) {
                    o5Var = m5907a(xmlPullParser);
                } else {
                    i5Var = new i5();
                    i5Var.a(a(name, namespace, xmlPullParser));
                }
            } else if (next == 3 && xmlPullParser.getName().equals("iq")) {
                z = true;
            }
        }
        if (i5Var == null) {
            if (i5.a.f10354a == a2 || i5.a.f10355b == a2) {
                t5 t5Var = new t5();
                t5Var.b(attributeValue);
                t5Var.d(attributeValue3);
                t5Var.e(attributeValue2);
                t5Var.a(i5.a.f10357d);
                t5Var.c(attributeValue4);
                t5Var.a(new o5(o5.a.f10691e));
                s4Var.a(t5Var);
                c.d("iq usage error. send packet in packet parser.");
                return null;
            }
            i5Var = new u5();
        }
        i5Var.b(attributeValue);
        i5Var.d(attributeValue2);
        i5Var.c(attributeValue4);
        i5Var.e(attributeValue3);
        i5Var.a(a2);
        i5Var.a(o5Var);
        i5Var.a(hashMap);
        return i5Var;
    }

    public static k5 a(XmlPullParser xmlPullParser) {
        String str;
        boolean z = false;
        String str2 = null;
        if (BH.BH_TAG.equals(xmlPullParser.getAttributeValue("", "s"))) {
            String attributeValue = xmlPullParser.getAttributeValue("", "chid");
            String attributeValue2 = xmlPullParser.getAttributeValue("", "id");
            String attributeValue3 = xmlPullParser.getAttributeValue("", "from");
            String attributeValue4 = xmlPullParser.getAttributeValue("", "to");
            String attributeValue5 = xmlPullParser.getAttributeValue("", d.TYPE);
            m.b a2 = m.a().a(attributeValue, attributeValue4);
            if (a2 == null) {
                a2 = m.a().a(attributeValue, attributeValue3);
            }
            if (a2 != null) {
                k5 k5Var = null;
                while (!z) {
                    int next = xmlPullParser.next();
                    if (next == 2) {
                        if (!"s".equals(xmlPullParser.getName())) {
                            throw new d5("error while receiving a encrypted message with wrong format");
                        } else if (xmlPullParser.next() == 4) {
                            String text = xmlPullParser.getText();
                            if ("5".equals(attributeValue) || BH.BASE_STATION.equals(attributeValue)) {
                                j5 j5Var = new j5();
                                j5Var.c(attributeValue);
                                j5Var.b(true);
                                j5Var.e(attributeValue3);
                                j5Var.d(attributeValue4);
                                j5Var.b(attributeValue2);
                                j5Var.k(attributeValue5);
                                h5 h5Var = new h5("s", null, null, null);
                                h5Var.m5719a(text);
                                j5Var.a(h5Var);
                                return j5Var;
                            }
                            a(v.a(v.a(a2.i, attributeValue2), text));
                            f10829a.next();
                            k5Var = a(f10829a);
                        } else {
                            throw new d5("error while receiving a encrypted message with wrong format");
                        }
                    } else if (next == 3 && xmlPullParser.getName().equals("message")) {
                        z = true;
                    }
                }
                if (k5Var != null) {
                    return k5Var;
                }
                throw new d5("error while receiving a encrypted message with wrong format");
            }
            throw new d5("the channel id is wrong while receiving a encrypted message");
        }
        j5 j5Var2 = new j5();
        String attributeValue6 = xmlPullParser.getAttributeValue("", "id");
        if (attributeValue6 == null) {
            attributeValue6 = "ID_NOT_AVAILABLE";
        }
        j5Var2.b(attributeValue6);
        j5Var2.d(xmlPullParser.getAttributeValue("", "to"));
        j5Var2.e(xmlPullParser.getAttributeValue("", "from"));
        j5Var2.c(xmlPullParser.getAttributeValue("", "chid"));
        j5Var2.a(xmlPullParser.getAttributeValue("", "appid"));
        try {
            str = xmlPullParser.getAttributeValue("", "transient");
        } catch (Exception unused) {
            str = null;
        }
        try {
            String attributeValue7 = xmlPullParser.getAttributeValue("", "seq");
            if (!TextUtils.isEmpty(attributeValue7)) {
                j5Var2.g(attributeValue7);
            }
        } catch (Exception unused2) {
        }
        try {
            String attributeValue8 = xmlPullParser.getAttributeValue("", "mseq");
            if (!TextUtils.isEmpty(attributeValue8)) {
                j5Var2.h(attributeValue8);
            }
        } catch (Exception unused3) {
        }
        try {
            String attributeValue9 = xmlPullParser.getAttributeValue("", "fseq");
            if (!TextUtils.isEmpty(attributeValue9)) {
                j5Var2.i(attributeValue9);
            }
        } catch (Exception unused4) {
        }
        try {
            String attributeValue10 = xmlPullParser.getAttributeValue("", "status");
            if (!TextUtils.isEmpty(attributeValue10)) {
                j5Var2.j(attributeValue10);
            }
        } catch (Exception unused5) {
        }
        j5Var2.a(!TextUtils.isEmpty(str) && str.equalsIgnoreCase(Constants.SERVICE_SCOPE_FLAG_VALUE));
        j5Var2.k(xmlPullParser.getAttributeValue("", d.TYPE));
        String b2 = b(xmlPullParser);
        if (b2 == null || "".equals(b2.trim())) {
            k5.k();
        } else {
            j5Var2.o(b2);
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
                    b(xmlPullParser);
                    j5Var2.l(m5908a(xmlPullParser));
                } else if (name.equals("body")) {
                    String attributeValue11 = xmlPullParser.getAttributeValue("", "encode");
                    String a3 = m5908a(xmlPullParser);
                    if (!TextUtils.isEmpty(attributeValue11)) {
                        j5Var2.a(a3, attributeValue11);
                    } else {
                        j5Var2.m(a3);
                    }
                } else if (name.equals("thread")) {
                    if (str2 == null) {
                        str2 = xmlPullParser.nextText();
                    }
                } else if (name.equals("error")) {
                    j5Var2.a(m5907a(xmlPullParser));
                } else {
                    j5Var2.a(a(name, namespace, xmlPullParser));
                }
            } else if (next2 == 3 && xmlPullParser.getName().equals("message")) {
                z = true;
            }
        }
        j5Var2.n(str2);
        return j5Var2;
    }

    /* renamed from: a  reason: collision with other method in class */
    public static m5 m5905a(XmlPullParser xmlPullParser) {
        m5.b bVar = m5.b.available;
        String attributeValue = xmlPullParser.getAttributeValue("", d.TYPE);
        if (attributeValue != null && !attributeValue.equals("")) {
            try {
                bVar = m5.b.valueOf(attributeValue);
            } catch (IllegalArgumentException unused) {
                PrintStream printStream = System.err;
                printStream.println("Found invalid presence type " + attributeValue);
            }
        }
        m5 m5Var = new m5(bVar);
        m5Var.d(xmlPullParser.getAttributeValue("", "to"));
        m5Var.e(xmlPullParser.getAttributeValue("", "from"));
        m5Var.c(xmlPullParser.getAttributeValue("", "chid"));
        String attributeValue2 = xmlPullParser.getAttributeValue("", "id");
        if (attributeValue2 == null) {
            attributeValue2 = "ID_NOT_AVAILABLE";
        }
        m5Var.b(attributeValue2);
        boolean z = false;
        while (!z) {
            int next = xmlPullParser.next();
            if (next == 2) {
                String name = xmlPullParser.getName();
                String namespace = xmlPullParser.getNamespace();
                if (name.equals("status")) {
                    m5Var.a(xmlPullParser.nextText());
                } else if (name.equals(d.PRIORITY)) {
                    try {
                        m5Var.a(Integer.parseInt(xmlPullParser.nextText()));
                    } catch (NumberFormatException unused2) {
                    } catch (IllegalArgumentException unused3) {
                        m5Var.a(0);
                    }
                } else if (name.equals("show")) {
                    String nextText = xmlPullParser.nextText();
                    try {
                        m5Var.a(m5.a.valueOf(nextText));
                    } catch (IllegalArgumentException unused4) {
                        PrintStream printStream2 = System.err;
                        printStream2.println("Found invalid presence mode " + nextText);
                    }
                } else if (name.equals("error")) {
                    m5Var.a(m5907a(xmlPullParser));
                } else {
                    m5Var.a(a(name, namespace, xmlPullParser));
                }
            } else if (next == 3 && xmlPullParser.getName().equals("presence")) {
                z = true;
            }
        }
        return m5Var;
    }

    /* renamed from: a  reason: collision with other method in class */
    public static n5 m5906a(XmlPullParser xmlPullParser) {
        n5 n5Var = null;
        boolean z = false;
        while (!z) {
            int next = xmlPullParser.next();
            if (next == 2) {
                n5Var = new n5(xmlPullParser.getName());
            } else if (next == 3 && xmlPullParser.getName().equals("error")) {
                z = true;
            }
        }
        return n5Var;
    }

    /* renamed from: a  reason: collision with other method in class */
    public static o5 m5907a(XmlPullParser xmlPullParser) {
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        String str = "-1";
        String str2 = null;
        String str3 = null;
        for (int i2 = 0; i2 < xmlPullParser.getAttributeCount(); i2++) {
            if (xmlPullParser.getAttributeName(i2).equals("code")) {
                str = xmlPullParser.getAttributeValue("", "code");
            }
            if (xmlPullParser.getAttributeName(i2).equals(d.TYPE)) {
                str2 = xmlPullParser.getAttributeValue("", d.TYPE);
            }
            if (xmlPullParser.getAttributeName(i2).equals("reason")) {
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
                        arrayList.add(a(name, namespace, xmlPullParser));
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
        return new o5(Integer.parseInt(str), str2 == null ? "cancel" : str2, str3, str4, str5, arrayList);
    }

    /* renamed from: a  reason: collision with other method in class */
    private static String m5908a(XmlPullParser xmlPullParser) {
        int depth = xmlPullParser.getDepth();
        String str = "";
        while (true) {
            if (xmlPullParser.next() == 3 && xmlPullParser.getDepth() == depth) {
                return str;
            }
            str = str + xmlPullParser.getText();
        }
    }

    private static void a(byte[] bArr) {
        if (f10829a == null) {
            try {
                f10829a = XmlPullParserFactory.newInstance().newPullParser();
                f10829a.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
            } catch (XmlPullParserException e2) {
                e2.printStackTrace();
            }
        }
        f10829a.setInput(new InputStreamReader(new ByteArrayInputStream(bArr)));
    }

    private static String b(XmlPullParser xmlPullParser) {
        for (int i2 = 0; i2 < xmlPullParser.getAttributeCount(); i2++) {
            String attributeName = xmlPullParser.getAttributeName(i2);
            if ("xml:lang".equals(attributeName) || ("lang".equals(attributeName) && "xml".equals(xmlPullParser.getAttributePrefix(i2)))) {
                return xmlPullParser.getAttributeValue(i2);
            }
        }
        return null;
    }
}
