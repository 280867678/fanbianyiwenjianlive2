package com.ta.utdid2.b.a;

import android.util.Xml;
import com.duoduo.ui.widgets.KeyboardListenRelativeLayout;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* loaded from: classes.dex */
class e {
    public static final void a(Map map, OutputStream outputStream) throws XmlPullParserException, IOException {
        a aVar = new a();
        aVar.setOutput(outputStream, m5201("\uee14⡰頇ￒ\uee59").intern());
        aVar.startDocument(null, true);
        aVar.setFeature(a.d(), true);
        a(map, (String) null, (XmlSerializer) aVar);
        aVar.endDocument();
    }

    private static Object b(XmlPullParser xmlPullParser, String[] strArr) throws XmlPullParserException, IOException {
        int next;
        String intern;
        Object obj = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, m5201("\uee0f⡥頌ﾚ").intern());
        String name = xmlPullParser.getName();
        if (!name.equals(m5201("\uee0f⡱頍ﾓ").intern())) {
            String intern2 = m5201("\uee12⡰頓ﾖ\uee0f⡣").intern();
            if (name.equals(intern2)) {
                String str = "";
                while (true) {
                    int next2 = xmlPullParser.next();
                    if (next2 == 1) {
                        throw new XmlPullParserException(m5201("\uee34⡪頄ﾇ\uee11⡡頂ﾋ\uee04⡠顁ﾚ\uee0f⡠顁ﾐ\uee07⠤項ﾐ\uee02⡱頌ﾚ\uee0f⡰顁ﾖ\uee0f⠤顝ﾌ\uee15⡶須ﾑ\uee06⠺").intern());
                    } else if (next2 == 3) {
                        if (xmlPullParser.getName().equals(intern2)) {
                            strArr[0] = attributeValue;
                            return str;
                        }
                        throw new XmlPullParserException(m5201("\uee34⡪頄ﾇ\uee11⡡頂ﾋ\uee04⡠顁ﾚ\uee0f⡠顁ﾋ\uee00⡣顁ﾖ\uee0f⠤顝ﾌ\uee15⡶須ﾑ\uee06⠺顛\uffdf").intern() + xmlPullParser.getName());
                    } else if (next2 == 4) {
                        str = str + xmlPullParser.getText();
                    } else if (next2 == 2) {
                        throw new XmlPullParserException(m5201("\uee34⡪頄ﾇ\uee11⡡頂ﾋ\uee04⡠顁ﾌ\uee15⡥頓ﾋ\uee41⡰頀ﾘ\uee41⡭頏\uffdf\uee5d⡷頕ﾍ\uee08⡪順\uffc1\uee5b⠤").intern() + xmlPullParser.getName());
                    }
                }
            } else {
                boolean equals = name.equals(m5201("\uee08⡪頕").intern());
                String intern3 = m5201("\uee17⡥頍ﾊ\uee04").intern();
                if (equals) {
                    obj = Integer.valueOf(Integer.parseInt(xmlPullParser.getAttributeValue(null, intern3)));
                } else if (name.equals(m5201("\uee0d⡫頏ﾘ").intern())) {
                    obj = Long.valueOf(xmlPullParser.getAttributeValue(null, intern3));
                } else if (name.equals(m5201("\uee07⡨頎ﾞ\uee15").intern())) {
                    obj = Float.valueOf(xmlPullParser.getAttributeValue(null, intern3));
                } else if (name.equals(m5201("\uee05⡫頔ﾝ\uee0d⡡").intern())) {
                    obj = Double.valueOf(xmlPullParser.getAttributeValue(null, intern3));
                } else if (name.equals(m5201("\uee03⡫頎ﾓ\uee04⡥頏").intern())) {
                    obj = Boolean.valueOf(xmlPullParser.getAttributeValue(null, intern3));
                } else {
                    String intern4 = m5201("\uee08⡪頕ￒ\uee00⡶頓ﾞ\uee18").intern();
                    if (name.equals(intern4)) {
                        xmlPullParser.next();
                        int[] a2 = m5204a(xmlPullParser, intern4, strArr);
                        strArr[0] = attributeValue;
                        return a2;
                    }
                    String intern5 = m5201("\uee0c⡥頑").intern();
                    if (name.equals(intern5)) {
                        xmlPullParser.next();
                        HashMap a3 = m5203a(xmlPullParser, intern5, strArr);
                        strArr[0] = attributeValue;
                        return a3;
                    }
                    String intern6 = m5201("\uee0d⡭頒ﾋ").intern();
                    if (name.equals(intern6)) {
                        xmlPullParser.next();
                        ArrayList a4 = a(xmlPullParser, intern6, strArr);
                        strArr[0] = attributeValue;
                        return a4;
                    }
                    throw new XmlPullParserException(m5201("\uee34⡪頊ﾑ\uee0e⡳頏\uffdf\uee15⡥順ￅ\uee41").intern() + name);
                }
            }
        }
        do {
            next = xmlPullParser.next();
            if (next != 1) {
                intern = m5201("\uee5f⠾顁").intern();
                if (next == 3) {
                    if (xmlPullParser.getName().equals(name)) {
                        strArr[0] = attributeValue;
                        return obj;
                    }
                    throw new XmlPullParserException(m5201("\uee34⡪頄ﾇ\uee11⡡頂ﾋ\uee04⡠顁ﾚ\uee0f⡠顁ﾋ\uee00⡣顁ﾖ\uee0f⠤顝").intern() + name + intern + xmlPullParser.getName());
                } else if (next == 4) {
                    throw new XmlPullParserException(m5201("\uee34⡪頄ﾇ\uee11⡡頂ﾋ\uee04⡠顁ﾋ\uee04⡼頕\uffdf\uee08⡪顁ￃ").intern() + name + intern + xmlPullParser.getName());
                }
            } else {
                throw new XmlPullParserException(m5201("\uee34⡪頄ﾇ\uee11⡡頂ﾋ\uee04⡠顁ﾚ\uee0f⡠顁ﾐ\uee07⠤項ﾐ\uee02⡱頌ﾚ\uee0f⡰顁ﾖ\uee0f⠤顝").intern() + name + m5201("\uee5f").intern());
            }
        } while (next != 2);
        throw new XmlPullParserException(m5201("\uee34⡪頄ﾇ\uee11⡡頂ﾋ\uee04⡠顁ﾌ\uee15⡥頓ﾋ\uee41⡰頀ﾘ\uee41⡭頏\uffdf\uee5d").intern() + name + intern + xmlPullParser.getName());
    }

    /* renamed from: ًٌٌٌٍٍٍٍٍَََُُُِِّّّْٕٕٕٟٟٖٗٔٝٚٛٗٙٚٗٗٛٞٚ  reason: not valid java name and contains not printable characters */
    private static String m5201(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 61025));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 10244));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 39009));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٌٌٌٌٍََُُِّْْٕٕٕٖٖٟٜٞٓٞ٘ٓٓٔ٘ٝٚٓٓٓٚٝٗ  reason: not valid java name and contains not printable characters */
    private static int m5202(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-788304432);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public static final void a(Map map, String str, XmlSerializer xmlSerializer) throws XmlPullParserException, IOException {
        if (map == null) {
            String intern = m5201("\uee0f⡱頍ﾓ").intern();
            xmlSerializer.startTag(null, intern);
            xmlSerializer.endTag(null, intern);
            return;
        }
        String intern2 = m5201("\uee0c⡥頑").intern();
        xmlSerializer.startTag(null, intern2);
        if (str != null) {
            xmlSerializer.attribute(null, m5201("\uee0f⡥頌ﾚ").intern(), str);
        }
        for (Map.Entry entry : map.entrySet()) {
            a(entry.getValue(), (String) entry.getKey(), xmlSerializer);
        }
        xmlSerializer.endTag(null, intern2);
    }

    public static final void a(List list, String str, XmlSerializer xmlSerializer) throws XmlPullParserException, IOException {
        if (list == null) {
            String intern = m5201("\uee0f⡱頍ﾓ").intern();
            xmlSerializer.startTag(null, intern);
            xmlSerializer.endTag(null, intern);
            return;
        }
        String intern2 = m5201("\uee0d⡭頒ﾋ").intern();
        xmlSerializer.startTag(null, intern2);
        if (str != null) {
            xmlSerializer.attribute(null, m5201("\uee0f⡥頌ﾚ").intern(), str);
        }
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            a(list.get(i2), (String) null, xmlSerializer);
        }
        xmlSerializer.endTag(null, intern2);
    }

    public static final void a(byte[] bArr, String str, XmlSerializer xmlSerializer) throws XmlPullParserException, IOException {
        if (bArr == null) {
            String intern = m5201("\uee0f⡱頍ﾓ").intern();
            xmlSerializer.startTag(null, intern);
            xmlSerializer.endTag(null, intern);
            return;
        }
        String intern2 = m5201("\uee03⡽頕ﾚ\uee4c⡥頓ﾍ\uee00⡽").intern();
        xmlSerializer.startTag(null, intern2);
        if (str != null) {
            xmlSerializer.attribute(null, m5201("\uee0f⡥頌ﾚ").intern(), str);
        }
        xmlSerializer.attribute(null, m5201("\uee0f⡱頌").intern(), Integer.toString(bArr.length));
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b2 : bArr) {
            int i2 = b2 >> 4;
            sb.append(i2 >= 10 ? (i2 + 97) - 10 : i2 + 48);
            int i3 = b2 & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT;
            sb.append(i3 >= 10 ? (i3 + 97) - 10 : i3 + 48);
        }
        xmlSerializer.text(sb.toString());
        xmlSerializer.endTag(null, intern2);
    }

    public static final void a(int[] iArr, String str, XmlSerializer xmlSerializer) throws XmlPullParserException, IOException {
        if (iArr == null) {
            String intern = m5201("\uee0f⡱頍ﾓ").intern();
            xmlSerializer.startTag(null, intern);
            xmlSerializer.endTag(null, intern);
            return;
        }
        String intern2 = m5201("\uee08⡪頕ￒ\uee00⡶頓ﾞ\uee18").intern();
        xmlSerializer.startTag(null, intern2);
        if (str != null) {
            xmlSerializer.attribute(null, m5201("\uee0f⡥頌ﾚ").intern(), str);
        }
        xmlSerializer.attribute(null, m5201("\uee0f⡱頌").intern(), Integer.toString(iArr.length));
        for (int i2 : iArr) {
            String intern3 = m5201("\uee08⡰頄ﾒ").intern();
            xmlSerializer.startTag(null, intern3);
            xmlSerializer.attribute(null, m5201("\uee17⡥頍ﾊ\uee04").intern(), Integer.toString(i2));
            xmlSerializer.endTag(null, intern3);
        }
        xmlSerializer.endTag(null, intern2);
    }

    public static final void a(Object obj, String str, XmlSerializer xmlSerializer) throws XmlPullParserException, IOException {
        String str2;
        String intern = m5201("\uee0f⡥頌ﾚ").intern();
        if (obj == null) {
            String intern2 = m5201("\uee0f⡱頍ﾓ").intern();
            xmlSerializer.startTag(null, intern2);
            if (str != null) {
                xmlSerializer.attribute(null, intern, str);
            }
            xmlSerializer.endTag(null, intern2);
            return;
        }
        boolean z = obj instanceof String;
        String intern3 = m5201("\uee12⡰頓ﾖ\uee0f⡣").intern();
        if (z) {
            xmlSerializer.startTag(null, intern3);
            if (str != null) {
                xmlSerializer.attribute(null, intern, str);
            }
            xmlSerializer.text(obj.toString());
            xmlSerializer.endTag(null, intern3);
            return;
        }
        if (obj instanceof Integer) {
            str2 = m5201("\uee08⡪頕").intern();
        } else if (obj instanceof Long) {
            str2 = m5201("\uee0d⡫頏ﾘ").intern();
        } else if (obj instanceof Float) {
            str2 = m5201("\uee07⡨頎ﾞ\uee15").intern();
        } else if (obj instanceof Double) {
            str2 = m5201("\uee05⡫頔ﾝ\uee0d⡡").intern();
        } else if (obj instanceof Boolean) {
            str2 = m5201("\uee03⡫頎ﾓ\uee04⡥頏").intern();
        } else if (obj instanceof byte[]) {
            a((byte[]) obj, str, xmlSerializer);
            return;
        } else if (obj instanceof int[]) {
            a((int[]) obj, str, xmlSerializer);
            return;
        } else if (obj instanceof Map) {
            a((Map) obj, str, xmlSerializer);
            return;
        } else if (obj instanceof List) {
            a((List) obj, str, xmlSerializer);
            return;
        } else if (obj instanceof CharSequence) {
            xmlSerializer.startTag(null, intern3);
            if (str != null) {
                xmlSerializer.attribute(null, intern, str);
            }
            xmlSerializer.text(obj.toString());
            xmlSerializer.endTag(null, intern3);
            return;
        } else {
            throw new RuntimeException(m5201("\uee16⡶須ﾋ\uee04⡒頀ﾓ\uee14⡡頹ﾒ\uee0d⠾顁ﾊ\uee0f⡥頃ﾓ\uee04⠤頕ﾐ\uee41⡳頓ﾖ\uee15⡡顁ﾉ\uee00⡨頔ﾚ\uee41").intern() + obj);
        }
        xmlSerializer.startTag(null, str2);
        if (str != null) {
            xmlSerializer.attribute(null, intern, str);
        }
        xmlSerializer.attribute(null, m5201("\uee17⡥頍ﾊ\uee04").intern(), obj.toString());
        xmlSerializer.endTag(null, str2);
    }

    public static final HashMap a(InputStream inputStream) throws XmlPullParserException, IOException {
        XmlPullParser newPullParser = Xml.newPullParser();
        newPullParser.setInput(inputStream, null);
        return (HashMap) a(newPullParser, new String[1]);
    }

    /* renamed from: a  reason: collision with other method in class */
    public static final HashMap m5203a(XmlPullParser xmlPullParser, String str, String[] strArr) throws XmlPullParserException, IOException {
        HashMap hashMap = new HashMap();
        int eventType = xmlPullParser.getEventType();
        do {
            if (eventType == 2) {
                Object b2 = b(xmlPullParser, strArr);
                if (strArr[0] != null) {
                    hashMap.put(strArr[0], b2);
                } else {
                    throw new XmlPullParserException(m5201("\uee2c⡥頑\uffdf\uee17⡥頍ﾊ\uee04⠤頖ﾖ\uee15⡬頎ﾊ\uee15⠤頏ﾞ\uee0c⡡顁ﾞ\uee15⡰頓ﾖ\uee03⡱頕ﾚ\uee5b⠤").intern() + xmlPullParser.getName());
                }
            } else if (eventType == 3) {
                if (xmlPullParser.getName().equals(str)) {
                    return hashMap;
                }
                throw new XmlPullParserException(m5201("\uee24⡼頑ﾚ\uee02⡰頄ﾛ\uee41").intern() + str + m5201("\uee41⡡頏ﾛ\uee41⡰頀ﾘ\uee41⡥頕ￅ\uee41").intern() + xmlPullParser.getName());
            }
            eventType = xmlPullParser.next();
        } while (eventType != 1);
        throw new XmlPullParserException(m5201("\uee25⡫頂ﾊ\uee0c⡡頏ﾋ\uee41⡡頏ﾛ\uee04⡠顁ﾝ\uee04⡢頎ﾍ\uee04⠤").intern() + str + m5201("\uee41⡡頏ﾛ\uee41⡰頀ﾘ").intern());
    }

    public static final ArrayList a(XmlPullParser xmlPullParser, String str, String[] strArr) throws XmlPullParserException, IOException {
        ArrayList arrayList = new ArrayList();
        int eventType = xmlPullParser.getEventType();
        do {
            if (eventType == 2) {
                arrayList.add(b(xmlPullParser, strArr));
            } else if (eventType == 3) {
                if (xmlPullParser.getName().equals(str)) {
                    return arrayList;
                }
                throw new XmlPullParserException(m5201("\uee24⡼頑ﾚ\uee02⡰頄ﾛ\uee41").intern() + str + m5201("\uee41⡡頏ﾛ\uee41⡰頀ﾘ\uee41⡥頕ￅ\uee41").intern() + xmlPullParser.getName());
            }
            eventType = xmlPullParser.next();
        } while (eventType != 1);
        throw new XmlPullParserException(m5201("\uee25⡫頂ﾊ\uee0c⡡頏ﾋ\uee41⡡頏ﾛ\uee04⡠顁ﾝ\uee04⡢頎ﾍ\uee04⠤").intern() + str + m5201("\uee41⡡頏ﾛ\uee41⡰頀ﾘ").intern());
    }

    /* renamed from: a  reason: collision with other method in class */
    public static final int[] m5204a(XmlPullParser xmlPullParser, String str, String[] strArr) throws XmlPullParserException, IOException {
        try {
            int[] iArr = new int[Integer.parseInt(xmlPullParser.getAttributeValue(null, m5201("\uee0f⡱頌").intern()))];
            int i2 = 0;
            int eventType = xmlPullParser.getEventType();
            do {
                String intern = m5201("\uee08⡰頄ﾒ").intern();
                if (eventType == 2) {
                    if (xmlPullParser.getName().equals(intern)) {
                        try {
                            iArr[i2] = Integer.parseInt(xmlPullParser.getAttributeValue(null, m5201("\uee17⡥頍ﾊ\uee04").intern()));
                        } catch (NullPointerException unused) {
                            throw new XmlPullParserException(m5201("\uee2f⡡頄ﾛ\uee41⡲頀ﾓ\uee14⡡顁ﾞ\uee15⡰頓ﾖ\uee03⡱頕ﾚ\uee41⡭頏\uffdf\uee08⡰頄ﾒ").intern());
                        } catch (NumberFormatException unused2) {
                            throw new XmlPullParserException(m5201("\uee2f⡫頕\uffdf\uee00⠤頏ﾊ\uee0c⡦頄ﾍ\uee41⡭頏\uffdf\uee17⡥頍ﾊ\uee04⠤頀ﾋ\uee15⡶須ﾝ\uee14⡰頄\uffdf\uee08⡪顁ﾖ\uee15⡡頌").intern());
                        }
                    } else {
                        throw new XmlPullParserException(m5201("\uee24⡼頑ﾚ\uee02⡰頄ﾛ\uee41⡭頕ﾚ\uee0c⠤頕ﾞ\uee06⠤頀ﾋ\uee5b⠤").intern() + xmlPullParser.getName());
                    }
                } else if (eventType == 3) {
                    if (xmlPullParser.getName().equals(str)) {
                        return iArr;
                    }
                    if (xmlPullParser.getName().equals(intern)) {
                        i2++;
                    } else {
                        throw new XmlPullParserException(m5201("\uee24⡼頑ﾚ\uee02⡰頄ﾛ\uee41").intern() + str + m5201("\uee41⡡頏ﾛ\uee41⡰頀ﾘ\uee41⡥頕ￅ\uee41").intern() + xmlPullParser.getName());
                    }
                }
                eventType = xmlPullParser.next();
            } while (eventType != 1);
            throw new XmlPullParserException(m5201("\uee25⡫頂ﾊ\uee0c⡡頏ﾋ\uee41⡡頏ﾛ\uee04⡠顁ﾝ\uee04⡢頎ﾍ\uee04⠤").intern() + str + m5201("\uee41⡡頏ﾛ\uee41⡰頀ﾘ").intern());
        } catch (NullPointerException unused3) {
            throw new XmlPullParserException(m5201("\uee2f⡡頄ﾛ\uee41⡪頔ﾒ\uee41⡥頕ﾋ\uee13⡭頃ﾊ\uee15⡡顁ﾖ\uee0f⠤頃ﾆ\uee15⡡題ﾞ\uee13⡶頀ﾆ").intern());
        } catch (NumberFormatException unused4) {
            throw new XmlPullParserException(m5201("\uee2f⡫頕\uffdf\uee00⠤頏ﾊ\uee0c⡦頄ﾍ\uee41⡭頏\uffdf\uee0f⡱頌\uffdf\uee00⡰頕ﾍ\uee08⡦頔ﾋ\uee04⠤須ﾑ\uee41⡦領ﾋ\uee04⠩頀ﾍ\uee13⡥領").intern());
        }
    }

    public static final Object a(XmlPullParser xmlPullParser, String[] strArr) throws XmlPullParserException, IOException {
        int eventType = xmlPullParser.getEventType();
        while (eventType != 2) {
            if (eventType == 3) {
                throw new XmlPullParserException(m5201("\uee34⡪頄ﾇ\uee11⡡頂ﾋ\uee04⡠顁ﾚ\uee0f⡠顁ﾋ\uee00⡣顁ﾞ\uee15⠾顁").intern() + xmlPullParser.getName());
            } else if (eventType != 4) {
                try {
                    eventType = xmlPullParser.next();
                    if (eventType == 1) {
                        throw new XmlPullParserException(m5201("\uee34⡪頄ﾇ\uee11⡡頂ﾋ\uee04⡠顁ﾚ\uee0f⡠顁ﾐ\uee07⠤項ﾐ\uee02⡱頌ﾚ\uee0f⡰").intern());
                    }
                } catch (Exception unused) {
                    throw new XmlPullParserException(m5201("\uee34⡪頄ﾇ\uee11⡡頂ﾋ\uee04⡠顁ﾜ\uee00⡨頍\uffdf\uee0f⡡頙ﾋ\uee49⠭顛\uffdf").intern() + xmlPullParser.getName());
                }
            } else {
                throw new XmlPullParserException(m5201("\uee34⡪頄ﾇ\uee11⡡頂ﾋ\uee04⡠顁ﾋ\uee04⡼頕ￅ\uee41").intern() + xmlPullParser.getText());
            }
        }
        return b(xmlPullParser, strArr);
    }
}
