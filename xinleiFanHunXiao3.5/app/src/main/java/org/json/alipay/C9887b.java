package org.json.alipay;

import com.amazonaws.services.p025s3.internal.Constants;
import com.seven.movie.common.utils.IOUtils;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.text.Typography;

/* renamed from: org.json.alipay.b */
/* loaded from: classes14.dex */
public class C9887b {

    /* renamed from: a */
    public static final Object f4655a = new C9888a((byte) 0);

    /* renamed from: b */
    private Map f4656b;

    /* renamed from: org.json.alipay.b$a */
    /* loaded from: classes14.dex */
    private static final class C9888a {
        private C9888a() {
        }

        /* synthetic */ C9888a(byte b) {
            this();
        }

        protected final Object clone() {
            return this;
        }

        public final boolean equals(Object obj) {
            return obj == null || obj == this;
        }

        public final String toString() {
            return Constants.NULL_VERSION_ID;
        }
    }

    public C9887b() {
        this.f4656b = new HashMap();
    }

    public C9887b(String str) {
        this(new C9889c(str));
    }

    public C9887b(Map map) {
        this.f4656b = map == null ? new HashMap() : map;
    }

    public C9887b(C9889c cVar) {
        this();
        if (cVar.m47c() == '{') {
            while (true) {
                char c = cVar.m47c();
                if (c == 0) {
                    throw cVar.m49a("A JSONObject text must end with '}'");
                } else if (c != '}') {
                    cVar.m51a();
                    String obj = cVar.m46d().toString();
                    char c2 = cVar.m47c();
                    if (c2 == '=') {
                        if (cVar.m48b() != '>') {
                            cVar.m51a();
                        }
                    } else if (c2 != ':') {
                        throw cVar.m49a("Expected a ':' after a key");
                    }
                    Object d = cVar.m46d();
                    if (obj != null) {
                        if (d != null) {
                            m54b(d);
                            this.f4656b.put(obj, d);
                        } else {
                            this.f4656b.remove(obj);
                        }
                        char c3 = cVar.m47c();
                        if (c3 == ',' || c3 == ';') {
                            if (cVar.m47c() != '}') {
                                cVar.m51a();
                            } else {
                                return;
                            }
                        } else if (c3 != '}') {
                            throw cVar.m49a("Expected a ',' or '}'");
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
            throw cVar.m49a("A JSONObject text must begin with '{'");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m56a(Object obj) {
        if (obj == null || obj.equals(null)) {
            return Constants.NULL_VERSION_ID;
        }
        if (!(obj instanceof Number)) {
            return ((obj instanceof Boolean) || (obj instanceof C9887b) || (obj instanceof C9886a)) ? obj.toString() : obj instanceof Map ? new C9887b((Map) obj).toString() : obj instanceof Collection ? new C9886a((Collection) obj).toString() : obj.getClass().isArray() ? new C9886a(obj).toString() : m52c(obj.toString());
        }
        Number number = (Number) obj;
        if (number != null) {
            m54b(number);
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
    private static void m54b(Object obj) {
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
        if (r4 == '<') goto L_0x0086;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m52c(String str) {
        String str2;
        if (str == null || str.length() == 0) {
            return "\"\"";
        }
        int length = str.length();
        StringBuffer stringBuffer = new StringBuffer(length + 4);
        stringBuffer.append(Typography.quote);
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
                                    break;
                            }
                        }
                    }
                    i++;
                    c = charAt;
                }
                stringBuffer.append(IOUtils.DIR_SEPARATOR_WINDOWS);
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
        stringBuffer.append(Typography.quote);
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public final Object m55a(String str) {
        Object obj = str == null ? null : this.f4656b.get(str);
        if (obj != null) {
            return obj;
        }
        throw new JSONException("JSONObject[" + m52c(str) + "] not found.");
    }

    /* renamed from: a */
    public final Iterator m57a() {
        return this.f4656b.keySet().iterator();
    }

    /* renamed from: b */
    public final boolean m53b(String str) {
        return this.f4656b.containsKey(str);
    }

    public String toString() {
        try {
            Iterator a = m57a();
            StringBuffer stringBuffer = new StringBuffer("{");
            while (a.hasNext()) {
                if (stringBuffer.length() > 1) {
                    stringBuffer.append(',');
                }
                Object next = a.next();
                stringBuffer.append(m52c(next.toString()));
                stringBuffer.append(':');
                stringBuffer.append(m56a(this.f4656b.get(next)));
            }
            stringBuffer.append('}');
            return stringBuffer.toString();
        } catch (Exception unused) {
            return null;
        }
    }
}
