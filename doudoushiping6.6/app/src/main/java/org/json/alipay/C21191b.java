package org.json.alipay;

import com.amazonaws.services.p092s3.internal.Constants;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: org.json.alipay.b */
/* loaded from: classes.dex */
public class C21191b {

    /* renamed from: a */
    public static final Object f65790a = new C21192a((byte) 0);

    /* renamed from: b */
    private Map f65791b;

    /* renamed from: org.json.alipay.b$a */
    /* loaded from: classes.dex */
    private static final class C21192a {
        private C21192a() {
        }

        /* synthetic */ C21192a(byte b) {
            this();
        }

        protected final Object clone() {
            return this;
        }

        public final boolean equals(Object obj) {
            return obj == null || obj == this;
        }

        public final String toString() {
            return Constants.f8361n;
        }
    }

    public C21191b() {
        this.f65791b = new HashMap();
    }

    public C21191b(String str) {
        this(new C21193c(str));
    }

    public C21191b(Map map) {
        this.f65791b = map == null ? new HashMap() : map;
    }

    public C21191b(C21193c cVar) {
        this();
        if (cVar.m2552c() == '{') {
            while (true) {
                char c = cVar.m2552c();
                if (c == 0) {
                    throw cVar.m2554a("A JSONObject text must end with '}'");
                } else if (c != '}') {
                    cVar.m2556a();
                    String obj = cVar.m2551d().toString();
                    char c2 = cVar.m2552c();
                    if (c2 == '=') {
                        if (cVar.m2553b() != '>') {
                            cVar.m2556a();
                        }
                    } else if (c2 != ':') {
                        throw cVar.m2554a("Expected a ':' after a key");
                    }
                    Object d = cVar.m2551d();
                    if (obj != null) {
                        if (d != null) {
                            m2559b(d);
                            this.f65791b.put(obj, d);
                        } else {
                            this.f65791b.remove(obj);
                        }
                        char c3 = cVar.m2552c();
                        if (c3 == ',' || c3 == ';') {
                            if (cVar.m2552c() != '}') {
                                cVar.m2556a();
                            } else {
                                return;
                            }
                        } else if (c3 != '}') {
                            throw cVar.m2554a("Expected a ',' or '}'");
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
            throw cVar.m2554a("A JSONObject text must begin with '{'");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m2561a(Object obj) {
        if (obj == null || obj.equals(null)) {
            return Constants.f8361n;
        }
        if (!(obj instanceof Number)) {
            return ((obj instanceof Boolean) || (obj instanceof C21191b) || (obj instanceof C21190a)) ? obj.toString() : obj instanceof Map ? new C21191b((Map) obj).toString() : obj instanceof Collection ? new C21190a((Collection) obj).toString() : obj.getClass().isArray() ? new C21190a(obj).toString() : m2557c(obj.toString());
        }
        Number number = (Number) obj;
        if (number != null) {
            m2559b(number);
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
    private static void m2559b(Object obj) {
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
    public static java.lang.String m2557c(java.lang.String r8) {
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
        throw new UnsupportedOperationException("Method not decompiled: org.json.alipay.C21191b.m2557c(java.lang.String):java.lang.String");
    }

    /* renamed from: a */
    public final Object m2560a(String str) {
        Object obj = str == null ? null : this.f65791b.get(str);
        if (obj != null) {
            return obj;
        }
        throw new JSONException("JSONObject[" + m2557c(str) + "] not found.");
    }

    /* renamed from: a */
    public final Iterator m2562a() {
        return this.f65791b.keySet().iterator();
    }

    /* renamed from: b */
    public final boolean m2558b(String str) {
        return this.f65791b.containsKey(str);
    }

    public String toString() {
        try {
            Iterator a = m2562a();
            StringBuffer stringBuffer = new StringBuffer("{");
            while (a.hasNext()) {
                if (stringBuffer.length() > 1) {
                    stringBuffer.append(',');
                }
                Object next = a.next();
                stringBuffer.append(m2557c(next.toString()));
                stringBuffer.append(':');
                stringBuffer.append(m2561a(this.f65791b.get(next)));
            }
            stringBuffer.append('}');
            return stringBuffer.toString();
        } catch (Exception unused) {
            return null;
        }
    }
}
