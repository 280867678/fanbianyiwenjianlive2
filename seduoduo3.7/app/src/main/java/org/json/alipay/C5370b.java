package org.json.alipay;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: org.json.alipay.b */
/* loaded from: classes3.dex */
public class C5370b {

    /* renamed from: a */
    public static final Object f44414a = new C5371a((byte) 0);

    /* renamed from: b */
    public Map f44415b;

    /* renamed from: org.json.alipay.b$a */
    /* loaded from: classes3.dex */
    private static final class C5371a {
        public C5371a() {
        }

        public /* synthetic */ C5371a(byte b) {
            this();
        }

        public final Object clone() {
            return this;
        }

        public final boolean equals(Object obj) {
            return obj == null || obj == this;
        }

        public final String toString() {
            return "null";
        }
    }

    public C5370b() {
        this.f44415b = new HashMap();
    }

    public C5370b(String str) {
        this(new C5372c(str));
    }

    public C5370b(Map map) {
        this.f44415b = map == null ? new HashMap() : map;
    }

    public C5370b(C5372c cVar) {
        this();
        if (cVar.m294c() == '{') {
            while (true) {
                char c = cVar.m294c();
                if (c == 0) {
                    throw cVar.m296a("A JSONObject text must end with '}'");
                } else if (c != '}') {
                    cVar.m298a();
                    String obj = cVar.m293d().toString();
                    char c2 = cVar.m294c();
                    if (c2 == '=') {
                        if (cVar.m295b() != '>') {
                            cVar.m298a();
                        }
                    } else if (c2 != ':') {
                        throw cVar.m296a("Expected a ':' after a key");
                    }
                    Object d = cVar.m293d();
                    if (obj != null) {
                        if (d != null) {
                            m301b(d);
                            this.f44415b.put(obj, d);
                        } else {
                            this.f44415b.remove(obj);
                        }
                        char c3 = cVar.m294c();
                        if (c3 == ',' || c3 == ';') {
                            if (cVar.m294c() != '}') {
                                cVar.m298a();
                            } else {
                                return;
                            }
                        } else if (c3 != '}') {
                            throw cVar.m296a("Expected a ',' or '}'");
                        } else {
                            return;
                        }
                    } else {
                        throw new JSONException("Null key.");
                    }
                } else {
                    return;
                }
            }
        } else {
            throw cVar.m296a("A JSONObject text must begin with '{'");
        }
    }

    /* renamed from: a */
    public static String m303a(Object obj) {
        if (obj == null || obj.equals(null)) {
            return "null";
        }
        if (!(obj instanceof Number)) {
            return ((obj instanceof Boolean) || (obj instanceof C5370b) || (obj instanceof C5369a)) ? obj.toString() : obj instanceof Map ? new C5370b((Map) obj).toString() : obj instanceof Collection ? new C5369a((Collection) obj).toString() : obj.getClass().isArray() ? new C5369a(obj).toString() : m299c(obj.toString());
        }
        Number number = (Number) obj;
        if (number != null) {
            m301b(number);
            String obj2 = number.toString();
            if (obj2.indexOf(46) <= 0 || obj2.indexOf(101) >= 0 || obj2.indexOf(69) >= 0) {
                return obj2;
            }
            while (obj2.endsWith("0")) {
                obj2 = obj2.substring(0, obj2.length() - 1);
            }
            return obj2.endsWith(".") ? obj2.substring(0, obj2.length() - 1) : obj2;
        }
        throw new JSONException("Null pointer");
    }

    /* renamed from: b */
    public static void m301b(Object obj) {
        if (obj == null) {
            return;
        }
        if (obj instanceof Double) {
            Double d = (Double) obj;
            if (d.isInfinite() || d.isNaN()) {
                throw new JSONException("JSON does not allow non-finite numbers.");
            }
        } else if (obj instanceof Float) {
            Float f = (Float) obj;
            if (f.isInfinite() || f.isNaN()) {
                throw new JSONException("JSON does not allow non-finite numbers.");
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0084, code lost:
        if (r4 == '<') goto L34;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m299c(java.lang.String r8) {
        /*
            if (r8 == 0) goto L9f
            int r0 = r8.length()
            if (r0 != 0) goto La
            goto L9f
        La:
            int r0 = r8.length()
            java.lang.StringBuffer r1 = new java.lang.StringBuffer
            int r2 = r0 + 4
            r1.<init>(r2)
            r2 = 34
            r1.append(r2)
            r3 = 0
            r4 = 0
        L1c:
            if (r3 >= r0) goto L97
            char r5 = r8.charAt(r3)
            r6 = 12
            if (r5 == r6) goto L90
            r6 = 13
            if (r5 == r6) goto L8d
            r6 = 92
            if (r5 == r2) goto L86
            r7 = 47
            if (r5 == r7) goto L82
            if (r5 == r6) goto L86
            switch(r5) {
                case 8: goto L7c;
                case 9: goto L79;
                case 10: goto L76;
                default: goto L37;
            }
        L37:
            r4 = 32
            if (r5 < r4) goto L4b
            r4 = 128(0x80, float:1.794E-43)
            if (r5 < r4) goto L43
            r4 = 160(0xa0, float:2.24E-43)
            if (r5 < r4) goto L4b
        L43:
            r4 = 8192(0x2000, float:1.14794E-41)
            if (r5 < r4) goto L89
            r4 = 8448(0x2100, float:1.1838E-41)
            if (r5 >= r4) goto L89
        L4b:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r6 = "000"
            r4.<init>(r6)
            java.lang.String r6 = java.lang.Integer.toHexString(r5)
            r4.append(r6)
            java.lang.String r4 = r4.toString()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "\\u"
            r6.<init>(r7)
            int r7 = r4.length()
            int r7 = r7 + (-4)
            java.lang.String r4 = r4.substring(r7)
            r6.append(r4)
            java.lang.String r4 = r6.toString()
            goto L7e
        L76:
            java.lang.String r4 = "\\n"
            goto L7e
        L79:
            java.lang.String r4 = "\\t"
            goto L7e
        L7c:
            java.lang.String r4 = "\\b"
        L7e:
            r1.append(r4)
            goto L93
        L82:
            r7 = 60
            if (r4 != r7) goto L89
        L86:
            r1.append(r6)
        L89:
            r1.append(r5)
            goto L93
        L8d:
            java.lang.String r4 = "\\r"
            goto L7e
        L90:
            java.lang.String r4 = "\\f"
            goto L7e
        L93:
            int r3 = r3 + 1
            r4 = r5
            goto L1c
        L97:
            r1.append(r2)
            java.lang.String r8 = r1.toString()
            return r8
        L9f:
            java.lang.String r8 = "\"\""
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: org.json.alipay.C5370b.m299c(java.lang.String):java.lang.String");
    }

    /* renamed from: a */
    public final Object m302a(String str) {
        Object obj = str == null ? null : this.f44415b.get(str);
        if (obj != null) {
            return obj;
        }
        throw new JSONException("JSONObject[" + m299c(str) + "] not found.");
    }

    /* renamed from: a */
    public final Iterator m304a() {
        return this.f44415b.keySet().iterator();
    }

    /* renamed from: b */
    public final boolean m300b(String str) {
        return this.f44415b.containsKey(str);
    }

    public String toString() {
        try {
            Iterator a = m304a();
            StringBuffer stringBuffer = new StringBuffer("{");
            while (a.hasNext()) {
                if (stringBuffer.length() > 1) {
                    stringBuffer.append(',');
                }
                Object next = a.next();
                stringBuffer.append(m299c(next.toString()));
                stringBuffer.append(':');
                stringBuffer.append(m303a(this.f44415b.get(next)));
            }
            stringBuffer.append('}');
            return stringBuffer.toString();
        } catch (Exception unused) {
            return null;
        }
    }
}
