package e;

import d.b;
import d.g.e;
import d.g.i;
import d.j.b.d;
import e.j0.c;
import e.j0.h.f;
import e.w;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class c0 {

    /* renamed from: a  reason: collision with root package name */
    public e f2975a;

    /* renamed from: b  reason: collision with root package name */
    public final x f2976b;

    /* renamed from: c  reason: collision with root package name */
    public final String f2977c;

    /* renamed from: d  reason: collision with root package name */
    public final w f2978d;

    /* renamed from: e  reason: collision with root package name */
    public final d0 f2979e;

    /* renamed from: f  reason: collision with root package name */
    public final Map<Class<?>, Object> f2980f;

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public x f2981a;

        /* renamed from: b  reason: collision with root package name */
        public String f2982b;

        /* renamed from: c  reason: collision with root package name */
        public w.a f2983c;

        /* renamed from: d  reason: collision with root package name */
        public d0 f2984d;

        /* renamed from: e  reason: collision with root package name */
        public Map<Class<?>, Object> f2985e;

        public a() {
            this.f2985e = new LinkedHashMap();
            this.f2982b = "GET";
            this.f2983c = new w.a();
        }

        public a(c0 c0Var) {
            LinkedHashMap linkedHashMap;
            d.d(c0Var, "request");
            this.f2985e = new LinkedHashMap();
            this.f2981a = c0Var.f2976b;
            this.f2982b = c0Var.f2977c;
            this.f2984d = c0Var.f2979e;
            if (c0Var.f2980f.isEmpty()) {
                linkedHashMap = new LinkedHashMap();
            } else {
                Map<Class<?>, Object> map = c0Var.f2980f;
                d.d(map, "$this$toMutableMap");
                linkedHashMap = new LinkedHashMap(map);
            }
            this.f2985e = linkedHashMap;
            this.f2983c = c0Var.f2978d.c();
        }

        public c0 a() {
            Map map;
            x xVar = this.f2981a;
            if (xVar != null) {
                String str = this.f2982b;
                w b2 = this.f2983c.b();
                d0 d0Var = this.f2984d;
                Map<Class<?>, Object> map2 = this.f2985e;
                byte[] bArr = c.f3038a;
                d.d(map2, "$this$toImmutableMap");
                if (map2.isEmpty()) {
                    map = i.f2898b;
                } else {
                    map = Collections.unmodifiableMap(new LinkedHashMap(map2));
                    d.c(map, "Collections.unmodifiableMap(LinkedHashMap(this))");
                }
                return new c0(xVar, str, b2, d0Var, map);
            }
            throw new IllegalStateException("url == null".toString());
        }

        public a b(String str, String str2) {
            d.d(str, "name");
            d.d(str2, "value");
            w.a aVar = this.f2983c;
            aVar.getClass();
            d.d(str, "name");
            d.d(str2, "value");
            w.b bVar = w.f3403c;
            bVar.a(str);
            bVar.b(str2, str);
            aVar.c(str);
            aVar.a(str, str2);
            return this;
        }

        public a c(String str, d0 d0Var) {
            d.d(str, "method");
            boolean z = false;
            if (str.length() > 0) {
                if (d0Var == null) {
                    d.d(str, "method");
                    if (d.a(str, "POST") || d.a(str, "PUT") || d.a(str, "PATCH") || d.a(str, "PROPPATCH") || d.a(str, "REPORT")) {
                        z = true;
                    }
                    if (!(!z)) {
                        throw new IllegalArgumentException(b.a.a.a.a.f("method ", str, " must have a request body.").toString());
                    }
                } else if (!f.a(str)) {
                    throw new IllegalArgumentException(b.a.a.a.a.f("method ", str, " must not have a request body.").toString());
                }
                this.f2982b = str;
                this.f2984d = d0Var;
                return this;
            }
            throw new IllegalArgumentException("method.isEmpty() == true".toString());
        }

        public a d(String str) {
            d.d(str, "name");
            this.f2983c.c(str);
            return this;
        }

        public a e(x xVar) {
            d.d(xVar, "url");
            this.f2981a = xVar;
            return this;
        }
    }

    public c0(x xVar, String str, w wVar, d0 d0Var, Map<Class<?>, ? extends Object> map) {
        d.d(xVar, "url");
        d.d(str, "method");
        d.d(wVar, "headers");
        d.d(map, "tags");
        this.f2976b = xVar;
        this.f2977c = str;
        this.f2978d = wVar;
        this.f2979e = d0Var;
        this.f2980f = map;
    }

    public final e a() {
        e eVar = this.f2975a;
        if (eVar != null) {
            return eVar;
        }
        e b2 = e.n.b(this.f2978d);
        this.f2975a = b2;
        return b2;
    }

    public final String b(String str) {
        d.d(str, "name");
        return this.f2978d.a(str);
    }

    public String toString() {
        StringBuilder i = b.a.a.a.a.i("Request{method=");
        i.append(this.f2977c);
        i.append(", url=");
        i.append(this.f2976b);
        if (this.f2978d.size() != 0) {
            i.append(", headers=[");
            int i2 = 0;
            Iterator<b<? extends String, ? extends String>> it = this.f2978d.iterator();
            while (true) {
                d.j.b.a aVar = (d.j.b.a) it;
                if (!aVar.hasNext()) {
                    i.append(']');
                    break;
                }
                Object next = aVar.next();
                i2++;
                if (i2 >= 0) {
                    b bVar = (b) next;
                    String str = (String) bVar.f2879b;
                    String str2 = (String) bVar.f2880c;
                    if (i2 > 0) {
                        i.append(", ");
                    }
                    i.append(str);
                    i.append(':');
                    i.append(str2);
                } else {
                    e.i();
                    throw null;
                }
            }
        }
        if (!this.f2980f.isEmpty()) {
            i.append(", tags=");
            i.append(this.f2980f);
        }
        i.append('}');
        String sb = i.toString();
        d.c(sb, "StringBuilder().apply(builderAction).toString()");
        return sb;
    }
}
