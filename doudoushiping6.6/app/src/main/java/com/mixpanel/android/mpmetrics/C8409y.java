package com.mixpanel.android.mpmetrics;

import com.mixpanel.android.util.C8435f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.xml.transform.OutputKeys;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.mixpanel.android.mpmetrics.y */
/* loaded from: classes3.dex */
public class C8409y {

    /* renamed from: a */
    public static final int f27164a = 1;

    /* renamed from: b */
    public static final int f27165b = 2;

    /* renamed from: c */
    public static final int f27166c = 3;

    /* renamed from: d */
    public static final int f27167d = 4;

    /* renamed from: i */
    private static final String f27168i = "MixpanelAPI.Tweaks";

    /* renamed from: e */
    private final ConcurrentMap<String, C8423b> f27169e = new ConcurrentHashMap();

    /* renamed from: f */
    private final ConcurrentMap<String, C8423b> f27170f = new ConcurrentHashMap();

    /* renamed from: g */
    private final ConcurrentMap<String, C8423b> f27171g = new ConcurrentHashMap();

    /* renamed from: h */
    private final List<AbstractC8422a> f27172h = new ArrayList();

    /* renamed from: com.mixpanel.android.mpmetrics.y$a */
    /* loaded from: classes3.dex */
    public interface AbstractC8422a {
        /* renamed from: a */
        void mo42304a();
    }

    public synchronized void addOnTweakDeclaredListener(AbstractC8422a aVar) {
        if (aVar != null) {
            this.f27172h.add(aVar);
        } else {
            throw new NullPointerException("listener cannot be null");
        }
    }

    /* renamed from: a */
    public synchronized void m42464a(String str, Object obj) {
        if (!this.f27169e.containsKey(str)) {
            C8435f.m42387d(f27168i, "Attempt to set a tweak \"" + str + "\" which has never been defined.");
            return;
        }
        this.f27169e.put(str, this.f27169e.get(str).m42442a(obj));
    }

    /* renamed from: b */
    public synchronized boolean m42458b(String str, Object obj) {
        if (!this.f27169e.containsKey(str)) {
            return false;
        }
        return !this.f27169e.get(str).f27198b.equals(obj);
    }

    /* renamed from: a */
    public synchronized Map<String, C8423b> m42477a() {
        return new HashMap(this.f27169e);
    }

    /* renamed from: b */
    public synchronized Map<String, C8423b> m42459b() {
        return new HashMap(this.f27170f);
    }

    /* renamed from: com.mixpanel.android.mpmetrics.y$b */
    /* loaded from: classes3.dex */
    public static class C8423b {

        /* renamed from: a */
        public final int f27197a;

        /* renamed from: b */
        private final Object f27198b;

        /* renamed from: c */
        private final Object f27199c;

        /* renamed from: d */
        private final Number f27200d;

        /* renamed from: e */
        private final Number f27201e;

        /* renamed from: f */
        private final String f27202f;

        private C8423b(int i, Object obj, Number number, Number number2, Object obj2, String str) {
            this.f27197a = i;
            this.f27202f = str;
            this.f27200d = number;
            this.f27201e = number2;
            if (!(this.f27200d == null || this.f27201e == null)) {
                if (!m42439b(obj)) {
                    obj = Long.valueOf(Math.min(Math.max(((Number) obj).longValue(), this.f27200d.longValue()), this.f27201e.longValue()));
                    C8435f.m42387d(C8409y.f27168i, "Attempt to define a tweak \"" + this.f27202f + "\" with default value " + obj + " out of its bounds [" + this.f27200d + ", " + this.f27201e + "]Tweak \"" + this.f27202f + "\" new default value: " + obj + ".");
                }
                if (!m42439b(obj2)) {
                    obj2 = Long.valueOf(Math.min(Math.max(((Number) obj2).longValue(), this.f27200d.longValue()), this.f27201e.longValue()));
                    C8435f.m42387d(C8409y.f27168i, "Attempt to define a tweak \"" + this.f27202f + "\" with value " + obj + " out of its bounds [" + this.f27200d + ", " + this.f27201e + "]Tweak \"" + this.f27202f + "\" new value: " + obj2 + ".");
                }
            }
            this.f27199c = obj;
            this.f27198b = obj2;
        }

        /* renamed from: b */
        private boolean m42439b(Object obj) {
            try {
                Number number = (Number) obj;
                if (Math.min(Math.max(number.longValue(), this.f27200d.longValue()), this.f27201e.longValue()) != this.f27200d.longValue()) {
                    return Math.min(Math.max(number.longValue(), this.f27200d.longValue()), this.f27201e.longValue()) != this.f27201e.longValue();
                }
                return false;
            } catch (ClassCastException unused) {
                return true;
            }
        }

        /* renamed from: a */
        public C8423b m42442a(Object obj) {
            return new C8423b(this.f27197a, this.f27199c, this.f27200d, this.f27201e, obj, this.f27202f);
        }

        /* renamed from: a */
        public String m42444a() {
            String str;
            try {
                str = (String) this.f27199c;
            } catch (ClassCastException unused) {
                str = null;
            }
            try {
                return (String) this.f27198b;
            } catch (ClassCastException unused2) {
                return str;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Number] */
        /* renamed from: b */
        public Number m42440b() {
            int i = 0;
            Object obj = this.f27199c;
            if (obj != null) {
                try {
                    i = (Number) obj;
                } catch (ClassCastException unused) {
                }
            }
            Object obj2 = this.f27198b;
            if (obj2 == null) {
                return i;
            }
            try {
                return (Number) obj2;
            } catch (ClassCastException unused2) {
                return i;
            }
        }

        /* renamed from: c */
        public Boolean m42438c() {
            Boolean bool = false;
            Object obj = this.f27199c;
            if (obj != null) {
                try {
                    bool = (Boolean) obj;
                } catch (ClassCastException unused) {
                }
            }
            Object obj2 = this.f27198b;
            if (obj2 == null) {
                return bool;
            }
            try {
                return (Boolean) obj2;
            } catch (ClassCastException unused2) {
                return bool;
            }
        }

        /* renamed from: d */
        public Number m42437d() {
            return this.f27200d;
        }

        /* renamed from: e */
        public Number m42436e() {
            return this.f27201e;
        }

        /* renamed from: f */
        public Object m42435f() {
            return this.f27199c;
        }

        /* renamed from: g */
        public Object m42434g() {
            return this.f27198b;
        }

        /* renamed from: a */
        public static C8423b m42441a(JSONObject jSONObject) {
            String string;
            String string2;
            Object obj;
            Number number;
            Number number2;
            Object obj2;
            int i;
            Number number3;
            Number number4;
            Object obj3;
            Object obj4;
            int i2;
            try {
                string = jSONObject.getString("name");
                string2 = jSONObject.getString("type");
            } catch (JSONException unused) {
            }
            if ("number".equals(string2)) {
                String string3 = jSONObject.getString(OutputKeys.ENCODING);
                if ("d".equals(string3)) {
                    i2 = 2;
                    obj4 = Double.valueOf(jSONObject.getDouble("value"));
                    obj3 = Double.valueOf(jSONObject.getDouble("default"));
                    if (!jSONObject.isNull("minimum")) {
                        number4 = Double.valueOf(jSONObject.getDouble("minimum"));
                    } else {
                        number4 = null;
                    }
                    if (!jSONObject.isNull("maximum")) {
                        number3 = Double.valueOf(jSONObject.getDouble("maximum"));
                        number = number3;
                        obj = obj4;
                        number2 = number4;
                        obj2 = obj3;
                        i = i2;
                    }
                    number3 = null;
                    number = number3;
                    obj = obj4;
                    number2 = number4;
                    obj2 = obj3;
                    i = i2;
                } else if (!"l".equals(string3)) {
                    return null;
                } else {
                    obj4 = Long.valueOf(jSONObject.getLong("value"));
                    i2 = 3;
                    obj3 = Long.valueOf(jSONObject.getLong("default"));
                    if (!jSONObject.isNull("minimum")) {
                        number4 = Long.valueOf(jSONObject.getLong("minimum"));
                    } else {
                        number4 = null;
                    }
                    if (!jSONObject.isNull("maximum")) {
                        number3 = Long.valueOf(jSONObject.getLong("maximum"));
                        number = number3;
                        obj = obj4;
                        number2 = number4;
                        obj2 = obj3;
                        i = i2;
                    }
                    number3 = null;
                    number = number3;
                    obj = obj4;
                    number2 = number4;
                    obj2 = obj3;
                    i = i2;
                }
            } else if ("boolean".equals(string2)) {
                obj = Boolean.valueOf(jSONObject.getBoolean("value"));
                obj2 = Boolean.valueOf(jSONObject.getBoolean("default"));
                number2 = null;
                number = null;
                i = 1;
            } else {
                if ("string".equals(string2)) {
                    String string4 = jSONObject.getString("value");
                    obj2 = jSONObject.getString("default");
                    number2 = null;
                    number = null;
                    obj = string4;
                    i = 4;
                }
                return null;
            }
            return new C8423b(i, obj2, number2, number, obj, string);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public AbstractC8408x<String> m42462a(final String str, String str2) {
        m42463a(str, str2, null, null, 4);
        return new AbstractC8408x<String>() { // from class: com.mixpanel.android.mpmetrics.y.1
            /* renamed from: b */
            public String mo42446a() {
                return C8409y.this.m42475a(str).m42444a();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public AbstractC8408x<Double> m42473a(final String str, double d) {
        m42463a(str, Double.valueOf(d), null, null, 2);
        return new AbstractC8408x<Double>() { // from class: com.mixpanel.android.mpmetrics.y.5
            /* renamed from: b */
            public Double mo42446a() {
                return Double.valueOf(C8409y.this.m42475a(str).m42440b().doubleValue());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public AbstractC8408x<Double> m42472a(final String str, double d, double d2, double d3) {
        m42463a(str, Double.valueOf(d), Double.valueOf(d2), Double.valueOf(d3), 2);
        return new AbstractC8408x<Double>() { // from class: com.mixpanel.android.mpmetrics.y.6
            /* renamed from: b */
            public Double mo42446a() {
                return Double.valueOf(C8409y.this.m42475a(str).m42440b().doubleValue());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public AbstractC8408x<Float> m42471a(final String str, float f) {
        m42463a(str, Float.valueOf(f), null, null, 2);
        return new AbstractC8408x<Float>() { // from class: com.mixpanel.android.mpmetrics.y.7
            /* renamed from: b */
            public Float mo42446a() {
                return Float.valueOf(C8409y.this.m42475a(str).m42440b().floatValue());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public AbstractC8408x<Float> m42470a(final String str, float f, float f2, float f3) {
        m42463a(str, Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3), 2);
        return new AbstractC8408x<Float>() { // from class: com.mixpanel.android.mpmetrics.y.8
            /* renamed from: b */
            public Float mo42446a() {
                return Float.valueOf(C8409y.this.m42475a(str).m42440b().floatValue());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public AbstractC8408x<Long> m42467a(final String str, long j) {
        m42463a(str, Long.valueOf(j), null, null, 3);
        return new AbstractC8408x<Long>() { // from class: com.mixpanel.android.mpmetrics.y.9
            /* renamed from: b */
            public Long mo42446a() {
                return Long.valueOf(C8409y.this.m42475a(str).m42440b().longValue());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public AbstractC8408x<Long> m42466a(final String str, long j, long j2, long j3) {
        m42463a(str, Long.valueOf(j), Long.valueOf(j2), Long.valueOf(j3), 3);
        return new AbstractC8408x<Long>() { // from class: com.mixpanel.android.mpmetrics.y.10
            /* renamed from: b */
            public Long mo42446a() {
                return Long.valueOf(C8409y.this.m42475a(str).m42440b().longValue());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public AbstractC8408x<Integer> m42469a(final String str, int i) {
        m42463a(str, Integer.valueOf(i), null, null, 3);
        return new AbstractC8408x<Integer>() { // from class: com.mixpanel.android.mpmetrics.y.11
            /* renamed from: b */
            public Integer mo42446a() {
                return Integer.valueOf(C8409y.this.m42475a(str).m42440b().intValue());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public AbstractC8408x<Integer> m42468a(final String str, int i, int i2, int i3) {
        m42463a(str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), 3);
        return new AbstractC8408x<Integer>() { // from class: com.mixpanel.android.mpmetrics.y.12
            /* renamed from: b */
            public Integer mo42446a() {
                return Integer.valueOf(C8409y.this.m42475a(str).m42440b().intValue());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public AbstractC8408x<Byte> m42474a(final String str, byte b) {
        m42463a(str, Byte.valueOf(b), null, null, 3);
        return new AbstractC8408x<Byte>() { // from class: com.mixpanel.android.mpmetrics.y.2
            /* renamed from: b */
            public Byte mo42446a() {
                return Byte.valueOf(C8409y.this.m42475a(str).m42440b().byteValue());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public AbstractC8408x<Short> m42461a(final String str, short s) {
        m42463a(str, Short.valueOf(s), null, null, 3);
        return new AbstractC8408x<Short>() { // from class: com.mixpanel.android.mpmetrics.y.3
            /* renamed from: b */
            public Short mo42446a() {
                return Short.valueOf(C8409y.this.m42475a(str).m42440b().shortValue());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public AbstractC8408x<Boolean> m42460a(final String str, boolean z) {
        m42463a(str, Boolean.valueOf(z), null, null, 1);
        return new AbstractC8408x<Boolean>() { // from class: com.mixpanel.android.mpmetrics.y.4
            /* renamed from: b */
            public Boolean mo42446a() {
                return C8409y.this.m42475a(str).m42438c();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public synchronized C8423b m42475a(String str) {
        return this.f27169e.get(str);
    }

    /* renamed from: a */
    public void m42465a(String str, C8423b bVar) {
        if (str != null && bVar != null) {
            this.f27171g.put(str, bVar);
        }
    }

    /* renamed from: a */
    public void m42463a(String str, Object obj, Number number, Number number2, int i) {
        C8423b bVar;
        if (str == null) {
            C8435f.m42387d(f27168i, "Attempt to define a null tweak");
        } else if (this.f27169e.containsKey(str)) {
            C8435f.m42387d(f27168i, "Attempt to define a tweak \"" + str + "\" twice with the same name");
        } else {
            if (this.f27171g.containsKey(str)) {
                bVar = this.f27171g.get(str);
                this.f27171g.remove(str);
            } else {
                bVar = new C8423b(i, obj, number, number2, obj, str);
            }
            this.f27169e.put(str, bVar);
            this.f27170f.put(str, bVar);
            int size = this.f27172h.size();
            for (int i2 = 0; i2 < size; i2++) {
                this.f27172h.get(i2).mo42304a();
            }
        }
    }
}
