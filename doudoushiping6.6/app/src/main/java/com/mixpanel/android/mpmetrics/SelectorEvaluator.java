package com.mixpanel.android.mpmetrics;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class SelectorEvaluator {

    /* renamed from: A */
    private static final String f26830A = "%";

    /* renamed from: B */
    private static final String f26831B = "==";

    /* renamed from: C */
    private static final String f26832C = "!=";

    /* renamed from: D */
    private static final String f26833D = ">";

    /* renamed from: E */
    private static final String f26834E = ">=";

    /* renamed from: F */
    private static final String f26835F = "<";

    /* renamed from: G */
    private static final String f26836G = "<=";

    /* renamed from: H */
    private static final String f26837H = "not";

    /* renamed from: I */
    private static final String f26838I = "defined";

    /* renamed from: J */
    private static final String f26839J = "not defined";

    /* renamed from: K */
    private static final String f26840K = "now";

    /* renamed from: M */
    private static Calendar f26841M = null;

    /* renamed from: a */
    private static final String f26842a = "yyyy-MM-dd'T'HH:mm:ss";

    /* renamed from: b */
    private static final String f26843b = "operator";

    /* renamed from: c */
    private static final String f26844c = "children";

    /* renamed from: d */
    private static final String f26845d = "property";

    /* renamed from: e */
    private static final String f26846e = "value";

    /* renamed from: f */
    private static final String f26847f = "event";

    /* renamed from: g */
    private static final String f26848g = "literal";

    /* renamed from: h */
    private static final String f26849h = "window";

    /* renamed from: i */
    private static final String f26850i = "unit";

    /* renamed from: j */
    private static final String f26851j = "hour";

    /* renamed from: k */
    private static final String f26852k = "day";

    /* renamed from: l */
    private static final String f26853l = "week";

    /* renamed from: m */
    private static final String f26854m = "month";

    /* renamed from: n */
    private static final String f26855n = "boolean";

    /* renamed from: o */
    private static final String f26856o = "datetime";

    /* renamed from: p */
    private static final String f26857p = "list";

    /* renamed from: q */
    private static final String f26858q = "number";

    /* renamed from: r */
    private static final String f26859r = "string";

    /* renamed from: s */
    private static final String f26860s = "and";

    /* renamed from: t */
    private static final String f26861t = "or";

    /* renamed from: u */
    private static final String f26862u = "in";

    /* renamed from: v */
    private static final String f26863v = "not in";

    /* renamed from: w */
    private static final String f26864w = "+";

    /* renamed from: x */
    private static final String f26865x = "-";

    /* renamed from: y */
    private static final String f26866y = "*";

    /* renamed from: z */
    private static final String f26867z = "/";

    /* renamed from: L */
    private final JSONObject f26868L;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public enum PropertyType {
        Array,
        Boolean,
        Datetime,
        Null,
        Number,
        Object,
        String,
        Unknown
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public SelectorEvaluator(JSONObject jSONObject) throws IllegalArgumentException {
        if (!jSONObject.has(f26843b) || !jSONObject.has(f26844c)) {
            throw new IllegalArgumentException("Missing required keys: operator children");
        }
        this.f26868L = jSONObject;
    }

    /* renamed from: a */
    static PropertyType m42939a(Object obj) {
        if (obj == null || obj.equals(JSONObject.NULL)) {
            return PropertyType.Null;
        }
        if (obj instanceof String) {
            return PropertyType.String;
        }
        if (obj instanceof JSONArray) {
            return PropertyType.Array;
        }
        if (obj instanceof JSONObject) {
            return PropertyType.Object;
        }
        if ((obj instanceof Double) || (obj instanceof Integer) || (obj instanceof Number)) {
            return PropertyType.Number;
        }
        if (obj instanceof Boolean) {
            return PropertyType.Boolean;
        }
        if (obj instanceof Date) {
            return PropertyType.Datetime;
        }
        return PropertyType.Unknown;
    }

    /* renamed from: b */
    static Double m42934b(Object obj) {
        int i = C83351.f26869a[m42939a(obj).ordinal()];
        if (i == 1) {
            return null;
        }
        if (i != 2) {
            double d = 0.0d;
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        return null;
                    }
                } else if (obj instanceof Double) {
                    return (Double) obj;
                } else {
                    if (obj instanceof Integer) {
                        return Double.valueOf(((Integer) obj).doubleValue());
                    }
                    if (obj instanceof Number) {
                        return Double.valueOf(((Number) obj).doubleValue());
                    }
                }
                try {
                    return Double.valueOf(Double.parseDouble((String) obj));
                } catch (NumberFormatException unused) {
                    return Double.valueOf(0.0d);
                }
            } else {
                if (((Boolean) obj).booleanValue()) {
                    d = 1.0d;
                }
                return Double.valueOf(d);
            }
        } else {
            Date date = (Date) obj;
            if (date.getTime() > 0) {
                return new Double(date.getTime());
            }
            return null;
        }
    }

    /* renamed from: c */
    static Boolean m42931c(Object obj) {
        boolean z = true;
        switch (m42939a(obj)) {
            case Null:
                return false;
            case Datetime:
                if (((Date) obj).getTime() <= 0) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case Boolean:
                return (Boolean) obj;
            case Number:
                if (m42934b(obj).doubleValue() == 0.0d) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case String:
                if (((String) obj).length() <= 0) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case Array:
                if (((JSONArray) obj).length() <= 0) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case Object:
                if (((JSONObject) obj).length() <= 0) {
                    z = false;
                }
                return Boolean.valueOf(z);
            default:
                return false;
        }
    }

    /* renamed from: a */
    static Double m42935a(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (jSONObject.has(f26843b) && jSONObject.getString(f26843b).equals(f26858q) && jSONObject.optJSONArray(f26844c) != null && jSONObject.getJSONArray(f26844c).length() == 1) {
            return m42934b(m42916q(jSONObject.getJSONArray(f26844c).getJSONObject(0), jSONObject2));
        }
        throw new IllegalArgumentException("Invalid node for cast operator: number");
    }

    /* renamed from: b */
    static Boolean m42932b(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (jSONObject.has(f26843b) && jSONObject.getString(f26843b).equals(f26855n) && jSONObject.optJSONArray(f26844c) != null && jSONObject.getJSONArray(f26844c).length() == 1) {
            return m42931c(m42916q(jSONObject.getJSONArray(f26844c).getJSONObject(0), jSONObject2));
        }
        throw new IllegalArgumentException("Invalid node for cast operator: boolean");
    }

    /* renamed from: c */
    static Date m42930c(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (!jSONObject.has(f26843b) || !jSONObject.getString(f26843b).equals(f26856o) || jSONObject.optJSONArray(f26844c) == null || jSONObject.getJSONArray(f26844c).length() != 1) {
            throw new IllegalArgumentException("Invalid node for cast operator: datetime");
        }
        Object q = m42916q(jSONObject.getJSONArray(f26844c).getJSONObject(0), jSONObject2);
        int i = C83351.f26869a[m42939a(q).ordinal()];
        if (i == 2) {
            return (Date) q;
        }
        if (i == 4) {
            return new Date(m42934b(q).longValue());
        }
        if (i != 5) {
            return null;
        }
        try {
            return new SimpleDateFormat(f26842a, Locale.US).parse((String) q);
        } catch (ParseException unused) {
            return null;
        }
    }

    /* renamed from: d */
    static JSONArray m42929d(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (!jSONObject.has(f26843b) || !jSONObject.getString(f26843b).equals(f26857p) || jSONObject.optJSONArray(f26844c) == null || jSONObject.getJSONArray(f26844c).length() != 1) {
            throw new IllegalArgumentException("Invalid node for cast operator: list");
        }
        Object q = m42916q(jSONObject.getJSONArray(f26844c).getJSONObject(0), jSONObject2);
        if (m42939a(q) == PropertyType.Array) {
            return (JSONArray) q;
        }
        return null;
    }

    /* renamed from: e */
    static String m42928e(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (!jSONObject.has(f26843b) || !jSONObject.getString(f26843b).equals(f26859r) || jSONObject.optJSONArray(f26844c) == null || jSONObject.getJSONArray(f26844c).length() != 1) {
            throw new IllegalArgumentException("Invalid node for cast operator: string");
        }
        Object q = m42916q(jSONObject.getJSONArray(f26844c).getJSONObject(0), jSONObject2);
        if (m42939a(q) == PropertyType.Datetime) {
            return new SimpleDateFormat(f26842a, Locale.US).format((Date) q);
        }
        if (q != null) {
            return q.toString();
        }
        return null;
    }

    /* renamed from: f */
    static Boolean m42927f(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (!jSONObject.has(f26843b) || !jSONObject.getString(f26843b).equals(f26860s) || jSONObject.optJSONArray(f26844c) == null || jSONObject.getJSONArray(f26844c).length() != 2) {
            throw new IllegalArgumentException("Invalid node for operator: and");
        }
        JSONArray jSONArray = jSONObject.getJSONArray(f26844c);
        boolean z = false;
        if (m42931c(m42916q(jSONArray.getJSONObject(0), jSONObject2)).booleanValue() && m42931c(m42916q(jSONArray.getJSONObject(1), jSONObject2)).booleanValue()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* renamed from: g */
    static Boolean m42926g(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (!jSONObject.has(f26843b) || !jSONObject.getString(f26843b).equals(f26861t) || jSONObject.optJSONArray(f26844c) == null || jSONObject.getJSONArray(f26844c).length() != 2) {
            throw new IllegalArgumentException("Invalid node for operator: or");
        }
        JSONArray jSONArray = jSONObject.getJSONArray(f26844c);
        boolean z = false;
        if (m42931c(m42916q(jSONArray.getJSONObject(0), jSONObject2)).booleanValue() || m42931c(m42916q(jSONArray.getJSONObject(1), jSONObject2)).booleanValue()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* renamed from: h */
    static Boolean m42925h(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (!jSONObject.has(f26843b) || ((!jSONObject.getString(f26843b).equals(f26862u) && !jSONObject.getString(f26843b).equals(f26863v)) || jSONObject.optJSONArray(f26844c) == null || jSONObject.getJSONArray(f26844c).length() != 2)) {
            throw new IllegalArgumentException("Invalid node for operator: (not) in");
        }
        JSONArray jSONArray = jSONObject.getJSONArray(f26844c);
        boolean z = false;
        Object q = m42916q(jSONArray.getJSONObject(0), jSONObject2);
        Object q2 = m42916q(jSONArray.getJSONObject(1), jSONObject2);
        Boolean bool = false;
        String obj = q.toString();
        int i = C83351.f26869a[m42939a(q2).ordinal()];
        if (i == 5) {
            bool = Boolean.valueOf(((String) q2).contains(obj));
        } else if (i == 6) {
            JSONArray jSONArray2 = (JSONArray) q2;
            int i2 = 0;
            while (true) {
                if (i2 >= jSONArray2.length()) {
                    break;
                } else if (obj.equals(jSONArray2.getString(i2))) {
                    bool = true;
                    break;
                } else {
                    i2++;
                }
            }
        }
        if (jSONObject.getString(f26843b).equals(f26862u)) {
            z = bool.booleanValue();
        } else if (!bool.booleanValue()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* renamed from: i */
    static Object m42924i(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (!jSONObject.has(f26843b) || !jSONObject.getString(f26843b).equals("+") || jSONObject.optJSONArray(f26844c) == null || jSONObject.getJSONArray(f26844c).length() != 2) {
            throw new IllegalArgumentException("Invalid node for operator: +");
        }
        JSONArray jSONArray = jSONObject.getJSONArray(f26844c);
        Object q = m42916q(jSONArray.getJSONObject(0), jSONObject2);
        Object q2 = m42916q(jSONArray.getJSONObject(1), jSONObject2);
        if (m42939a(q) == PropertyType.Number && m42939a(q2) == PropertyType.Number) {
            return Double.valueOf(m42934b(q).doubleValue() + m42934b(q2).doubleValue());
        }
        if (m42939a(q) != PropertyType.String || m42939a(q2) != PropertyType.String) {
            return null;
        }
        return q + ((String) q2);
    }

    /* renamed from: j */
    static Double m42923j(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (!jSONObject.has(f26843b) || ((!jSONObject.getString(f26843b).equals("-") && !jSONObject.getString(f26843b).equals("*") && !jSONObject.getString(f26843b).equals("/") && !jSONObject.getString(f26843b).equals(f26830A)) || jSONObject.optJSONArray(f26844c) == null || jSONObject.getJSONArray(f26844c).length() != 2)) {
            throw new IllegalArgumentException("Invalid node for arithmetic operator");
        }
        JSONArray jSONArray = jSONObject.getJSONArray(f26844c);
        Object q = m42916q(jSONArray.getJSONObject(0), jSONObject2);
        Object q2 = m42916q(jSONArray.getJSONObject(1), jSONObject2);
        if (m42939a(q) == PropertyType.Number && m42939a(q2) == PropertyType.Number) {
            double doubleValue = m42934b(q).doubleValue();
            double doubleValue2 = m42934b(q2).doubleValue();
            String string = jSONObject.getString(f26843b);
            char c = 65535;
            int hashCode = string.hashCode();
            if (hashCode != 37) {
                if (hashCode != 42) {
                    if (hashCode != 45) {
                        if (hashCode == 47 && string.equals("/")) {
                            c = 2;
                        }
                    } else if (string.equals("-")) {
                        c = 0;
                    }
                } else if (string.equals("*")) {
                    c = 1;
                }
            } else if (string.equals(f26830A)) {
                c = 3;
            }
            if (c == 0) {
                return Double.valueOf(doubleValue - doubleValue2);
            }
            if (c == 1) {
                return Double.valueOf(doubleValue * doubleValue2);
            }
            if (c != 2) {
                if (c != 3 || doubleValue2 == 0.0d) {
                    return null;
                }
                if (doubleValue == 0.0d) {
                    return Double.valueOf(0.0d);
                }
                if ((doubleValue >= 0.0d || doubleValue2 <= 0.0d) && (doubleValue <= 0.0d || doubleValue2 >= 0.0d)) {
                    return Double.valueOf(doubleValue % doubleValue2);
                }
                return Double.valueOf(-((Math.floor(doubleValue / doubleValue2) * doubleValue2) - doubleValue));
            } else if (doubleValue2 != 0.0d) {
                return Double.valueOf(doubleValue / doubleValue2);
            } else {
                return null;
            }
        }
        return null;
    }

    /* renamed from: a */
    private static boolean m42938a(Object obj, Object obj2) {
        if (m42939a(obj) != m42939a(obj2)) {
            return false;
        }
        switch (m42939a(obj)) {
            case Null:
                return true;
            case Datetime:
            case String:
            case Array:
                return obj.equals(obj2);
            case Boolean:
                return m42931c(obj).equals(m42931c(obj2));
            case Number:
                return m42934b(obj).equals(m42934b(obj2));
            default:
                return false;
        }
    }

    /* renamed from: k */
    static Boolean m42922k(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (!jSONObject.has(f26843b) || ((!jSONObject.getString(f26843b).equals(f26831B) && !jSONObject.getString(f26843b).equals(f26832C)) || jSONObject.optJSONArray(f26844c) == null || jSONObject.getJSONArray(f26844c).length() != 2)) {
            throw new IllegalArgumentException("Invalid node for equality operator");
        }
        JSONArray jSONArray = jSONObject.getJSONArray(f26844c);
        boolean z = false;
        Object q = m42916q(jSONArray.getJSONObject(0), jSONObject2);
        Object q2 = m42916q(jSONArray.getJSONObject(1), jSONObject2);
        Boolean bool = false;
        if (m42939a(q) == m42939a(q2)) {
            if (C83351.f26869a[m42939a(q).ordinal()] != 7) {
                bool = Boolean.valueOf(m42938a(q, q2));
            } else {
                JSONObject jSONObject3 = (JSONObject) q;
                JSONObject jSONObject4 = (JSONObject) q2;
                if (jSONObject3.length() == jSONObject4.length()) {
                    bool = true;
                    Iterator<String> keys = jSONObject3.keys();
                    while (true) {
                        if (!keys.hasNext()) {
                            break;
                        }
                        String next = keys.next();
                        if (!m42938a(jSONObject3.get(next), jSONObject4.opt(next))) {
                            bool = false;
                            break;
                        }
                    }
                }
            }
        }
        if (!jSONObject.getString(f26843b).equals(f26832C)) {
            z = bool.booleanValue();
        } else if (!bool.booleanValue()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0145  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static java.lang.Boolean m42921l(org.json.JSONObject r18, org.json.JSONObject r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 431
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mixpanel.android.mpmetrics.SelectorEvaluator.m42921l(org.json.JSONObject, org.json.JSONObject):java.lang.Boolean");
    }

    /* renamed from: m */
    static Boolean m42920m(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (!jSONObject.has(f26843b) || ((!jSONObject.getString(f26843b).equals(f26838I) && !jSONObject.getString(f26843b).equals(f26839J)) || jSONObject.optJSONArray(f26844c) == null || jSONObject.getJSONArray(f26844c).length() != 1)) {
            throw new IllegalArgumentException("Invalid node for (not) defined operator");
        }
        boolean z = m42916q(jSONObject.getJSONArray(f26844c).getJSONObject(0), jSONObject2) != null;
        if (!jSONObject.getString(f26843b).equals(f26838I)) {
            z = !z;
        }
        return Boolean.valueOf(z);
    }

    /* renamed from: n */
    static Boolean m42919n(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (!jSONObject.has(f26843b) || !jSONObject.getString(f26843b).equals(f26837H) || jSONObject.optJSONArray(f26844c) == null || jSONObject.getJSONArray(f26844c).length() != 1) {
            throw new IllegalArgumentException("Invalid node for operator: not");
        }
        Object q = m42916q(jSONObject.getJSONArray(f26844c).getJSONObject(0), jSONObject2);
        int i = C83351.f26869a[m42939a(q).ordinal()];
        if (i == 1) {
            return true;
        }
        if (i != 3) {
            return null;
        }
        return Boolean.valueOf(!m42931c(q).booleanValue());
    }

    /* renamed from: a */
    static Date m42936a(JSONObject jSONObject) throws JSONException {
        Calendar calendar;
        JSONObject optJSONObject = jSONObject.optJSONObject(f26849h);
        if (optJSONObject == null || !optJSONObject.has(f26846e) || !optJSONObject.has(f26850i)) {
            throw new IllegalArgumentException("Invalid window specification for value key " + jSONObject.toString());
        }
        Calendar calendar2 = f26841M;
        if (calendar2 == null) {
            calendar = Calendar.getInstance();
            calendar.setTime(new Date());
        } else {
            calendar = (Calendar) calendar2.clone();
        }
        char c = 65535;
        Integer valueOf = Integer.valueOf(optJSONObject.getInt(f26846e) * (-1));
        String string = optJSONObject.getString(f26850i);
        switch (string.hashCode()) {
            case 99228:
                if (string.equals("day")) {
                    c = 1;
                    break;
                }
                break;
            case 3208676:
                if (string.equals(f26851j)) {
                    c = 0;
                    break;
                }
                break;
            case 3645428:
                if (string.equals("week")) {
                    c = 2;
                    break;
                }
                break;
            case 104080000:
                if (string.equals("month")) {
                    c = 3;
                    break;
                }
                break;
        }
        if (c == 0) {
            calendar.add(10, valueOf.intValue());
        } else if (c == 1) {
            calendar.add(6, valueOf.intValue());
        } else if (c == 2) {
            calendar.add(6, valueOf.intValue() * 7);
        } else if (c == 3) {
            calendar.add(6, valueOf.intValue() * 30);
        } else {
            throw new IllegalArgumentException("Invalid unit specification for window " + optJSONObject.getString(f26850i));
        }
        return calendar.getTime();
    }

    /* renamed from: o */
    static Object m42918o(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (!jSONObject.has(f26845d) || !jSONObject.has(f26846e)) {
            throw new IllegalArgumentException("Missing required keys: property/value");
        }
        String string = jSONObject.getString(f26845d);
        char c = 65535;
        int hashCode = string.hashCode();
        if (hashCode != 96891546) {
            if (hashCode == 182460591 && string.equals(f26848g)) {
                c = 1;
            }
        } else if (string.equals("event")) {
            c = 0;
        }
        if (c == 0) {
            return jSONObject2.opt(jSONObject.getString(f26846e));
        }
        if (c != 1) {
            throw new IllegalArgumentException("Invalid operand: Invalid property type: " + jSONObject.getString(f26845d));
        } else if (m42939a(jSONObject.get(f26846e)) == PropertyType.String && jSONObject.getString(f26846e).equalsIgnoreCase(f26840K)) {
            return new Date();
        } else {
            Object obj = jSONObject.get(f26846e);
            return C83351.f26869a[m42939a(obj).ordinal()] != 7 ? obj : m42936a((JSONObject) obj);
        }
    }

    /* renamed from: p */
    static Object m42917p(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (jSONObject.has(f26843b)) {
            String string = jSONObject.getString(f26843b);
            char c = 65535;
            switch (string.hashCode()) {
                case -1039759982:
                    if (string.equals(f26863v)) {
                        c = 3;
                        break;
                    }
                    break;
                case -1034364087:
                    if (string.equals(f26858q)) {
                        c = 18;
                        break;
                    }
                    break;
                case -891985903:
                    if (string.equals(f26859r)) {
                        c = 19;
                        break;
                    }
                    break;
                case 37:
                    if (string.equals(f26830A)) {
                        c = '\b';
                        break;
                    }
                    break;
                case 42:
                    if (string.equals("*")) {
                        c = 6;
                        break;
                    }
                    break;
                case 43:
                    if (string.equals("+")) {
                        c = 4;
                        break;
                    }
                    break;
                case 45:
                    if (string.equals("-")) {
                        c = 5;
                        break;
                    }
                    break;
                case 47:
                    if (string.equals("/")) {
                        c = 7;
                        break;
                    }
                    break;
                case 60:
                    if (string.equals(f26835F)) {
                        c = '\r';
                        break;
                    }
                    break;
                case 62:
                    if (string.equals(f26833D)) {
                        c = 11;
                        break;
                    }
                    break;
                case 1084:
                    if (string.equals(f26832C)) {
                        c = '\n';
                        break;
                    }
                    break;
                case 1921:
                    if (string.equals(f26836G)) {
                        c = 14;
                        break;
                    }
                    break;
                case 1952:
                    if (string.equals(f26831B)) {
                        c = '\t';
                        break;
                    }
                    break;
                case 1983:
                    if (string.equals(f26834E)) {
                        c = '\f';
                        break;
                    }
                    break;
                case 3365:
                    if (string.equals(f26862u)) {
                        c = 2;
                        break;
                    }
                    break;
                case 3555:
                    if (string.equals(f26861t)) {
                        c = 1;
                        break;
                    }
                    break;
                case 96727:
                    if (string.equals(f26860s)) {
                        c = 0;
                        break;
                    }
                    break;
                case 109267:
                    if (string.equals(f26837H)) {
                        c = 22;
                        break;
                    }
                    break;
                case 3322014:
                    if (string.equals(f26857p)) {
                        c = 17;
                        break;
                    }
                    break;
                case 64711720:
                    if (string.equals(f26855n)) {
                        c = 15;
                        break;
                    }
                    break;
                case 1545035273:
                    if (string.equals(f26838I)) {
                        c = 20;
                        break;
                    }
                    break;
                case 1793702779:
                    if (string.equals(f26856o)) {
                        c = 16;
                        break;
                    }
                    break;
                case 1834754492:
                    if (string.equals(f26839J)) {
                        c = 21;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    return m42927f(jSONObject, jSONObject2);
                case 1:
                    return m42926g(jSONObject, jSONObject2);
                case 2:
                case 3:
                    return m42925h(jSONObject, jSONObject2);
                case 4:
                    return m42924i(jSONObject, jSONObject2);
                case 5:
                case 6:
                case 7:
                case '\b':
                    return m42923j(jSONObject, jSONObject2);
                case '\t':
                case '\n':
                    return m42922k(jSONObject, jSONObject2);
                case 11:
                case '\f':
                case '\r':
                case 14:
                    return m42921l(jSONObject, jSONObject2);
                case 15:
                    return m42932b(jSONObject, jSONObject2);
                case 16:
                    return m42930c(jSONObject, jSONObject2);
                case 17:
                    return m42929d(jSONObject, jSONObject2);
                case 18:
                    return m42935a(jSONObject, jSONObject2);
                case 19:
                    return m42928e(jSONObject, jSONObject2);
                case 20:
                case 21:
                    return m42920m(jSONObject, jSONObject2);
                case 22:
                    return m42919n(jSONObject, jSONObject2);
                default:
                    throw new IllegalArgumentException("Unknown operator: " + jSONObject.getString(f26843b));
            }
        } else {
            throw new IllegalArgumentException("Missing required keys: operator");
        }
    }

    /* renamed from: q */
    private static Object m42916q(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (jSONObject.has(f26845d)) {
            return m42918o(jSONObject, jSONObject2);
        }
        return m42917p(jSONObject, jSONObject2);
    }

    /* renamed from: b */
    public boolean m42933b(JSONObject jSONObject) throws JSONException {
        return m42931c(m42917p(this.f26868L, jSONObject)).booleanValue();
    }

    /* renamed from: a */
    static void m42937a(Calendar calendar, boolean z) {
        if (z) {
            f26841M = calendar;
        }
    }
}
