package com.ta.utdid2.b.a;

import android.util.Xml;
import com.amazonaws.services.s3.internal.Constants;
import com.slzhibo.library.http.utils.EncryptUtil;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

class e {
    public static final void a(Map map, OutputStream outputStream) throws XmlPullParserException, IOException {
        XmlSerializer aVar = new a();
        aVar.setOutput(outputStream, EncryptUtil.CHARSET);
        aVar.startDocument(null, Boolean.valueOf(true));
        aVar.setFeature(a.d(), true);
        a(map, null, aVar);
        aVar.endDocument();
    }

    public static final void a(Map map, String str, XmlSerializer xmlSerializer) throws XmlPullParserException, IOException {
        if (map == null) {
            map = Constants.NULL_VERSION_ID;
            xmlSerializer.startTag(null, map);
            xmlSerializer.endTag(null, map);
            return;
        }
        String str2 = "map";
        xmlSerializer.startTag(null, str2);
        if (str != null) {
            xmlSerializer.attribute(null, "name", str);
        }
        for (Entry entry : map.entrySet()) {
            a(entry.getValue(), (String) entry.getKey(), xmlSerializer);
        }
        xmlSerializer.endTag(null, str2);
    }

    public static final void a(List list, String str, XmlSerializer xmlSerializer) throws XmlPullParserException, IOException {
        if (list == null) {
            list = Constants.NULL_VERSION_ID;
            xmlSerializer.startTag(null, list);
            xmlSerializer.endTag(null, list);
            return;
        }
        String str2 = "list";
        xmlSerializer.startTag(null, str2);
        if (str != null) {
            xmlSerializer.attribute(null, "name", str);
        }
        str = list.size();
        for (int i = 0; i < str; i++) {
            a(list.get(i), null, xmlSerializer);
        }
        xmlSerializer.endTag(null, str2);
    }

    public static final void a(byte[] bArr, String str, XmlSerializer xmlSerializer) throws XmlPullParserException, IOException {
        if (bArr == null) {
            bArr = Constants.NULL_VERSION_ID;
            xmlSerializer.startTag(null, bArr);
            xmlSerializer.endTag(null, bArr);
            return;
        }
        String str2 = "byte-array";
        xmlSerializer.startTag(null, str2);
        if (str != null) {
            xmlSerializer.attribute(null, "name", str);
        }
        xmlSerializer.attribute(null, "num", Integer.toString(str));
        StringBuilder stringBuilder = new StringBuilder(bArr.length * 2);
        for (byte b : bArr) {
            int i = b >> 4;
            stringBuilder.append(i >= 10 ? (i + 97) - 10 : i + 48);
            int i2 = b & 255;
            stringBuilder.append(i2 >= 10 ? (i2 + 97) - 10 : i2 + 48);
        }
        xmlSerializer.text(stringBuilder.toString());
        xmlSerializer.endTag(null, str2);
    }

    public static final void a(int[] iArr, String str, XmlSerializer xmlSerializer) throws XmlPullParserException, IOException {
        if (iArr == null) {
            iArr = Constants.NULL_VERSION_ID;
            xmlSerializer.startTag(null, iArr);
            xmlSerializer.endTag(null, iArr);
            return;
        }
        String str2 = "int-array";
        xmlSerializer.startTag(null, str2);
        if (str != null) {
            xmlSerializer.attribute(null, "name", str);
        }
        xmlSerializer.attribute(null, "num", Integer.toString(str));
        for (int num : iArr) {
            String str3 = "item";
            xmlSerializer.startTag(null, str3);
            xmlSerializer.attribute(null, "value", Integer.toString(num));
            xmlSerializer.endTag(null, str3);
        }
        xmlSerializer.endTag(null, str2);
    }

    public static final void a(Object obj, String str, XmlSerializer xmlSerializer) throws XmlPullParserException, IOException {
        String str2 = "name";
        if (obj == null) {
            obj = Constants.NULL_VERSION_ID;
            xmlSerializer.startTag(null, obj);
            if (str != null) {
                xmlSerializer.attribute(null, str2, str);
            }
            xmlSerializer.endTag(null, obj);
            return;
        }
        String str3 = "string";
        if (obj instanceof String) {
            xmlSerializer.startTag(null, str3);
            if (str != null) {
                xmlSerializer.attribute(null, str2, str);
            }
            xmlSerializer.text(obj.toString());
            xmlSerializer.endTag(null, str3);
            return;
        }
        String str4;
        if (obj instanceof Integer) {
            str4 = "int";
        } else if (obj instanceof Long) {
            str4 = "long";
        } else if (obj instanceof Float) {
            str4 = "float";
        } else if (obj instanceof Double) {
            str4 = "double";
        } else if (obj instanceof Boolean) {
            str4 = "boolean";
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
            xmlSerializer.startTag(null, str3);
            if (str != null) {
                xmlSerializer.attribute(null, str2, str);
            }
            xmlSerializer.text(obj.toString());
            xmlSerializer.endTag(null, str3);
            return;
        } else {
            xmlSerializer = new StringBuilder();
            xmlSerializer.append("writeValueXml: unable to write value ");
            xmlSerializer.append(obj);
            throw new RuntimeException(xmlSerializer.toString());
        }
        xmlSerializer.startTag(null, str4);
        if (str != null) {
            xmlSerializer.attribute(null, str2, str);
        }
        xmlSerializer.attribute(null, "value", obj.toString());
        xmlSerializer.endTag(null, str4);
    }

    public static final HashMap a(InputStream inputStream) throws XmlPullParserException, IOException {
        XmlPullParser newPullParser = Xml.newPullParser();
        newPullParser.setInput(inputStream, null);
        return (HashMap) a(newPullParser, new String[1]);
    }

    public static final HashMap a(XmlPullParser xmlPullParser, String str, String[] strArr) throws XmlPullParserException, IOException {
        HashMap hashMap = new HashMap();
        int eventType = xmlPullParser.getEventType();
        while (true) {
            if (eventType != 2) {
                if (eventType == 3) {
                    break;
                }
            }
            Object b = b(xmlPullParser, strArr);
            if (strArr[0] != null) {
                hashMap.put(strArr[0], b);
            } else {
                strArr = new StringBuilder();
                strArr.append("Map value without name attribute: ");
                strArr.append(xmlPullParser.getName());
                throw new XmlPullParserException(strArr.toString());
            }
            eventType = xmlPullParser.next();
            if (eventType == 1) {
                strArr = new StringBuilder();
                strArr.append("Document ended before ");
                strArr.append(str);
                strArr.append(" end tag");
                throw new XmlPullParserException(strArr.toString());
            }
        }
        if (xmlPullParser.getName().equals(str) != null) {
            return hashMap;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Expected ");
        stringBuilder.append(str);
        stringBuilder.append(" end tag at: ");
        stringBuilder.append(xmlPullParser.getName());
        throw new XmlPullParserException(stringBuilder.toString());
    }

    public static final ArrayList a(XmlPullParser xmlPullParser, String str, String[] strArr) throws XmlPullParserException, IOException {
        ArrayList arrayList = new ArrayList();
        int eventType = xmlPullParser.getEventType();
        while (true) {
            if (eventType != 2) {
                if (eventType == 3) {
                    break;
                }
            }
            arrayList.add(b(xmlPullParser, strArr));
            eventType = xmlPullParser.next();
            if (eventType == 1) {
                strArr = new StringBuilder();
                strArr.append("Document ended before ");
                strArr.append(str);
                strArr.append(" end tag");
                throw new XmlPullParserException(strArr.toString());
            }
        }
        if (xmlPullParser.getName().equals(str) != null) {
            return arrayList;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Expected ");
        stringBuilder.append(str);
        stringBuilder.append(" end tag at: ");
        stringBuilder.append(xmlPullParser.getName());
        throw new XmlPullParserException(stringBuilder.toString());
    }

    public static final int[] a(org.xmlpull.v1.XmlPullParser r5, java.lang.String r6, java.lang.String[] r7) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r7 = "num";	 Catch:{ NullPointerException -> 0x00c4, NumberFormatException -> 0x00bc }
        r0 = 0;	 Catch:{ NullPointerException -> 0x00c4, NumberFormatException -> 0x00bc }
        r7 = r5.getAttributeValue(r0, r7);	 Catch:{ NullPointerException -> 0x00c4, NumberFormatException -> 0x00bc }
        r7 = java.lang.Integer.parseInt(r7);	 Catch:{ NullPointerException -> 0x00c4, NumberFormatException -> 0x00bc }
        r7 = new int[r7];
        r1 = 0;
        r2 = r5.getEventType();
    L_0x0012:
        r3 = 2;
        r4 = "item";
        if (r2 != r3) goto L_0x0059;
    L_0x0017:
        r2 = r5.getName();
        r2 = r2.equals(r4);
        if (r2 == 0) goto L_0x003e;
    L_0x0021:
        r2 = "value";	 Catch:{ NullPointerException -> 0x0036, NumberFormatException -> 0x002e }
        r2 = r5.getAttributeValue(r0, r2);	 Catch:{ NullPointerException -> 0x0036, NumberFormatException -> 0x002e }
        r2 = java.lang.Integer.parseInt(r2);	 Catch:{ NullPointerException -> 0x0036, NumberFormatException -> 0x002e }
        r7[r1] = r2;	 Catch:{ NullPointerException -> 0x0036, NumberFormatException -> 0x002e }
        goto L_0x0097;
    L_0x002e:
        r5 = new org.xmlpull.v1.XmlPullParserException;
        r6 = "Not a number in value attribute in item";
        r5.<init>(r6);
        throw r5;
    L_0x0036:
        r5 = new org.xmlpull.v1.XmlPullParserException;
        r6 = "Need value attribute in item";
        r5.<init>(r6);
        throw r5;
    L_0x003e:
        r6 = new org.xmlpull.v1.XmlPullParserException;
        r7 = new java.lang.StringBuilder;
        r7.<init>();
        r0 = "Expected item tag at: ";
        r7.append(r0);
        r5 = r5.getName();
        r7.append(r5);
        r5 = r7.toString();
        r6.<init>(r5);
        throw r6;
    L_0x0059:
        r3 = 3;
        if (r2 != r3) goto L_0x0097;
    L_0x005c:
        r2 = r5.getName();
        r2 = r2.equals(r6);
        if (r2 == 0) goto L_0x0067;
    L_0x0066:
        return r7;
    L_0x0067:
        r2 = r5.getName();
        r2 = r2.equals(r4);
        if (r2 == 0) goto L_0x0074;
    L_0x0071:
        r1 = r1 + 1;
        goto L_0x0097;
    L_0x0074:
        r7 = new org.xmlpull.v1.XmlPullParserException;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "Expected ";
        r0.append(r1);
        r0.append(r6);
        r6 = " end tag at: ";
        r0.append(r6);
        r5 = r5.getName();
        r0.append(r5);
        r5 = r0.toString();
        r7.<init>(r5);
        throw r7;
    L_0x0097:
        r2 = r5.next();
        r3 = 1;
        if (r2 == r3) goto L_0x00a0;
    L_0x009e:
        goto L_0x0012;
    L_0x00a0:
        r5 = new org.xmlpull.v1.XmlPullParserException;
        r7 = new java.lang.StringBuilder;
        r7.<init>();
        r0 = "Document ended before ";
        r7.append(r0);
        r7.append(r6);
        r6 = " end tag";
        r7.append(r6);
        r6 = r7.toString();
        r5.<init>(r6);
        throw r5;
    L_0x00bc:
        r5 = new org.xmlpull.v1.XmlPullParserException;
        r6 = "Not a number in num attribute in byte-array";
        r5.<init>(r6);
        throw r5;
    L_0x00c4:
        r5 = new org.xmlpull.v1.XmlPullParserException;
        r6 = "Need num attribute in byte-array";
        r5.<init>(r6);
        goto L_0x00cd;
    L_0x00cc:
        throw r5;
    L_0x00cd:
        goto L_0x00cc;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ta.utdid2.b.a.e.a(org.xmlpull.v1.XmlPullParser, java.lang.String, java.lang.String[]):int[]");
    }

    public static final java.lang.Object a(org.xmlpull.v1.XmlPullParser r2, java.lang.String[] r3) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = r2.getEventType();
    L_0x0004:
        r1 = 2;
        if (r0 != r1) goto L_0x000c;
    L_0x0007:
        r2 = b(r2, r3);
        return r2;
    L_0x000c:
        r1 = 3;
        if (r0 == r1) goto L_0x0058;
    L_0x000f:
        r1 = 4;
        if (r0 == r1) goto L_0x003d;
    L_0x0012:
        r0 = r2.next();	 Catch:{ Exception -> 0x0022 }
        r1 = 1;
        if (r0 == r1) goto L_0x001a;
    L_0x0019:
        goto L_0x0004;
    L_0x001a:
        r2 = new org.xmlpull.v1.XmlPullParserException;
        r3 = "Unexpected end of document";
        r2.<init>(r3);
        throw r2;
    L_0x0022:
        r3 = new org.xmlpull.v1.XmlPullParserException;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "Unexpected call next(): ";
        r0.append(r1);
        r2 = r2.getName();
        r0.append(r2);
        r2 = r0.toString();
        r3.<init>(r2);
        throw r3;
    L_0x003d:
        r3 = new org.xmlpull.v1.XmlPullParserException;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "Unexpected text: ";
        r0.append(r1);
        r2 = r2.getText();
        r0.append(r2);
        r2 = r0.toString();
        r3.<init>(r2);
        throw r3;
    L_0x0058:
        r3 = new org.xmlpull.v1.XmlPullParserException;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "Unexpected end tag at: ";
        r0.append(r1);
        r2 = r2.getName();
        r0.append(r2);
        r2 = r0.toString();
        r3.<init>(r2);
        goto L_0x0074;
    L_0x0073:
        throw r3;
    L_0x0074:
        goto L_0x0073;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ta.utdid2.b.a.e.a(org.xmlpull.v1.XmlPullParser, java.lang.String[]):java.lang.Object");
    }

    private static Object b(XmlPullParser xmlPullParser, String[] strArr) throws XmlPullParserException, IOException {
        StringBuilder stringBuilder;
        Object obj = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "name");
        String name = xmlPullParser.getName();
        String str;
        if (!name.equals(Constants.NULL_VERSION_ID)) {
            String str2 = "string";
            String str3;
            if (name.equals(str2)) {
                str3 = "";
                while (true) {
                    int next = xmlPullParser.next();
                    if (next == 1) {
                        throw new XmlPullParserException("Unexpected end of document in <string>");
                    } else if (next == 3) {
                        break;
                    } else if (next == 4) {
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append(str3);
                        stringBuilder2.append(xmlPullParser.getText());
                        str3 = stringBuilder2.toString();
                    } else if (next == 2) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("Unexpected start tag in <string>: ");
                        stringBuilder.append(xmlPullParser.getName());
                        throw new XmlPullParserException(stringBuilder.toString());
                    }
                }
                if (xmlPullParser.getName().equals(str2)) {
                    strArr[0] = attributeValue;
                    return str3;
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("Unexpected end tag in <string>: ");
                stringBuilder.append(xmlPullParser.getName());
                throw new XmlPullParserException(stringBuilder.toString());
            }
            str = "value";
            if (name.equals("int")) {
                obj = Integer.valueOf(Integer.parseInt(xmlPullParser.getAttributeValue(null, str)));
            } else if (name.equals("long")) {
                obj = Long.valueOf(xmlPullParser.getAttributeValue(null, str));
            } else if (name.equals("float")) {
                obj = Float.valueOf(xmlPullParser.getAttributeValue(null, str));
            } else if (name.equals("double")) {
                obj = Double.valueOf(xmlPullParser.getAttributeValue(null, str));
            } else if (name.equals("boolean")) {
                obj = Boolean.valueOf(xmlPullParser.getAttributeValue(null, str));
            } else {
                str3 = "int-array";
                if (name.equals(str3)) {
                    xmlPullParser.next();
                    xmlPullParser = a(xmlPullParser, str3, strArr);
                    strArr[0] = attributeValue;
                    return xmlPullParser;
                }
                str3 = "map";
                if (name.equals(str3)) {
                    xmlPullParser.next();
                    xmlPullParser = a(xmlPullParser, str3, strArr);
                    strArr[0] = attributeValue;
                    return xmlPullParser;
                }
                str3 = "list";
                if (name.equals(str3)) {
                    xmlPullParser.next();
                    xmlPullParser = a(xmlPullParser, str3, strArr);
                    strArr[0] = attributeValue;
                    return xmlPullParser;
                }
                strArr = new StringBuilder();
                strArr.append("Unknown tag: ");
                strArr.append(name);
                throw new XmlPullParserException(strArr.toString());
            }
        }
        while (true) {
            int next2 = xmlPullParser.next();
            if (next2 != 1) {
                str = ">: ";
                if (next2 == 3) {
                    break;
                } else if (next2 == 4) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Unexpected text in <");
                    stringBuilder.append(name);
                    stringBuilder.append(str);
                    stringBuilder.append(xmlPullParser.getName());
                    throw new XmlPullParserException(stringBuilder.toString());
                } else if (next2 == 2) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Unexpected start tag in <");
                    stringBuilder.append(name);
                    stringBuilder.append(str);
                    stringBuilder.append(xmlPullParser.getName());
                    throw new XmlPullParserException(stringBuilder.toString());
                }
            } else {
                strArr = new StringBuilder();
                strArr.append("Unexpected end of document in <");
                strArr.append(name);
                strArr.append(">");
                throw new XmlPullParserException(strArr.toString());
            }
        }
        if (xmlPullParser.getName().equals(name)) {
            strArr[0] = attributeValue;
            return obj;
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append("Unexpected end tag in <");
        stringBuilder.append(name);
        stringBuilder.append(str);
        stringBuilder.append(xmlPullParser.getName());
        throw new XmlPullParserException(stringBuilder.toString());
    }
}
