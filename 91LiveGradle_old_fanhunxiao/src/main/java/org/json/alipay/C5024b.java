package org.json.alipay;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: org.json.alipay.b */
public class C5024b {

    /* renamed from: a */
    public static final Object f3040a = new C5025a((byte) 0);

    /* renamed from: b */
    private Map f3041b;

    /* renamed from: org.json.alipay.b$a */
    private static final class C5025a {
        private C5025a() {
        }

        /* synthetic */ C5025a(byte b) {
            this();
        }

        /* access modifiers changed from: protected */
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

    public C5024b() {
        this.f3041b = new HashMap();
    }

    public C5024b(String str) {
        this(new C5026c(str));
    }

    public C5024b(Map map) {
        this.f3041b = map == null ? new HashMap() : map;
    }

    public C5024b(C5026c cVar) {
        this();
        if (cVar.mo58960c() == '{') {
            while (true) {
                char c = cVar.mo58960c();
                if (c == 0) {
                    throw cVar.mo58957a("A JSONObject text must end with '}'");
                } else if (c != '}') {
                    cVar.mo58958a();
                    String obj = cVar.mo58961d().toString();
                    char c2 = cVar.mo58960c();
                    if (c2 == '=') {
                        if (cVar.mo58959b() != '>') {
                            cVar.mo58958a();
                        }
                    } else if (c2 != ':') {
                        throw cVar.mo58957a("Expected a ':' after a key");
                    }
                    Object d = cVar.mo58961d();
                    if (obj != null) {
                        if (d != null) {
                            m3332b(d);
                            this.f3041b.put(obj, d);
                        } else {
                            this.f3041b.remove(obj);
                        }
                        char c3 = cVar.mo58960c();
                        if (c3 == ',' || c3 == ';') {
                            if (cVar.mo58960c() != '}') {
                                cVar.mo58958a();
                            } else {
                                return;
                            }
                        } else if (c3 != '}') {
                            throw cVar.mo58957a("Expected a ',' or '}'");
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
            throw cVar.mo58957a("A JSONObject text must begin with '{'");
        }
    }

    /* renamed from: a */
    static String m3331a(Object obj) {
        if (obj == null || obj.equals(null)) {
            return "null";
        }
        if (!(obj instanceof Number)) {
            return ((obj instanceof Boolean) || (obj instanceof C5024b) || (obj instanceof C5023a)) ? obj.toString() : obj instanceof Map ? new C5024b((Map) obj).toString() : obj instanceof Collection ? new C5023a((Collection) obj).toString() : obj.getClass().isArray() ? new C5023a(obj).toString() : m3333c(obj.toString());
        }
        Number number = (Number) obj;
        if (number != null) {
            m3332b(number);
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
    private static void m3332b(Object obj) {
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

    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0084, code lost:
        if (r4 == '<') goto L_0x0086;
     */
    /* renamed from: c */
    public static String m3333c(String str) {
        String str2;
        if (str == null || str.length() == 0) {
            return "\"\"";
        }
        int length = str.length();
        StringBuffer stringBuffer = new StringBuffer(length + 4);
        stringBuffer.append('\"');
        int i = 0;
        char c = 0;
        while (i < length) {
            char charAt = str.charAt(i);
            if (charAt == '\f') {
                str2 = "\\f";
            } else if (charAt != '\r') {
                if (charAt != '\"') {
                    if (charAt != '/') {
                        if (charAt != '\\') {
                            switch (charAt) {
                                case '\b':
                                    str2 = "\\b";
                                    break;
                                case '\t':
                                    str2 = "\\t";
                                    break;
                                case '\n':
                                    str2 = "\\n";
                                    break;
                                default:
                                    if (charAt < ' ' || ((charAt >= 128 && charAt < 160) || (charAt >= 8192 && charAt < 8448))) {
                                        String str3 = "000" + Integer.toHexString(charAt);
                                        str2 = "\\u" + str3.substring(str3.length() - 4);
                                        break;
                                    }
                                    stringBuffer.append(charAt);
                                    i++;
                                    c = charAt;
                            }
                        }
                    }
                }
                stringBuffer.append('\\');
                stringBuffer.append(charAt);
                i++;
                c = charAt;
            } else {
                str2 = "\\r";
            }
            stringBuffer.append(str2);
            i++;
            c = charAt;
        }
        stringBuffer.append('\"');
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public final Object mo58950a(String str) {
        Object obj = str == null ? null : this.f3041b.get(str);
        if (obj != null) {
            return obj;
        }
        throw new JSONException("JSONObject[" + m3333c(str) + "] not found.");
    }

    /* renamed from: a */
    public final Iterator mo58951a() {
        return this.f3041b.keySet().iterator();
    }

    /* renamed from: b */
    public final boolean mo58952b(String str) {
        return this.f3041b.containsKey(str);
    }

    public String toString() {
        try {
            Iterator a = mo58951a();
            StringBuffer stringBuffer = new StringBuffer("{");
            while (a.hasNext()) {
                if (stringBuffer.length() > 1) {
                    stringBuffer.append(',');
                }
                Object next = a.next();
                stringBuffer.append(m3333c(next.toString()));
                stringBuffer.append(':');
                stringBuffer.append(m3331a(this.f3041b.get(next)));
            }
            stringBuffer.append('}');
            return stringBuffer.toString();
        } catch (Exception unused) {
            return null;
        }
    }
}
