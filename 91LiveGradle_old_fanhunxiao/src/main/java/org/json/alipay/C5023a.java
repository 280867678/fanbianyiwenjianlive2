package org.json.alipay;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;

/* renamed from: org.json.alipay.a */
public class C5023a {

    /* renamed from: a */
    private ArrayList f3039a;

    public C5023a() {
        this.f3039a = new ArrayList();
    }

    public C5023a(Object obj) {
        this();
        if (obj.getClass().isArray()) {
            int length = Array.getLength(obj);
            for (int i = 0; i < length; i++) {
                this.f3039a.add(Array.get(obj, i));
            }
            return;
        }
        throw new JSONException("JSONArray initial value should be a string or collection or array.");
    }

    public C5023a(String str) {
        this(new C5026c(str));
    }

    public C5023a(Collection collection) {
        this.f3039a = collection == null ? new ArrayList() : new ArrayList(collection);
    }

    public C5023a(C5026c cVar) {
        this();
        char c;
        Object obj;
        ArrayList arrayList;
        char c2 = cVar.mo58960c();
        if (c2 == '[') {
            c = ']';
        } else if (c2 == '(') {
            c = ')';
        } else {
            throw cVar.mo58957a("A JSONArray text must start with '['");
        }
        if (cVar.mo58960c() != ']') {
            do {
                cVar.mo58958a();
                char c3 = cVar.mo58960c();
                cVar.mo58958a();
                if (c3 == ',') {
                    arrayList = this.f3039a;
                    obj = null;
                } else {
                    arrayList = this.f3039a;
                    obj = cVar.mo58961d();
                }
                arrayList.add(obj);
                char c4 = cVar.mo58960c();
                if (c4 != ')') {
                    if (c4 != ',' && c4 != ';') {
                        if (c4 != ']') {
                            throw cVar.mo58957a("Expected a ',' or ']'");
                        }
                    }
                }
                if (c != c4) {
                    throw cVar.mo58957a("Expected a '" + new Character(c) + "'");
                }
                return;
            } while (cVar.mo58960c() != ']');
        }
    }

    /* renamed from: a */
    private String m3328a(String str) {
        int size = this.f3039a.size();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                stringBuffer.append(str);
            }
            stringBuffer.append(C5024b.m3331a(this.f3039a.get(i)));
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public final int mo58947a() {
        return this.f3039a.size();
    }

    /* renamed from: a */
    public final Object mo58948a(int i) {
        Object obj = (i < 0 || i >= this.f3039a.size()) ? null : this.f3039a.get(i);
        if (obj != null) {
            return obj;
        }
        throw new JSONException("JSONArray[" + i + "] not found.");
    }

    public String toString() {
        try {
            return "[" + m3328a(",") + ']';
        } catch (Exception unused) {
            return null;
        }
    }
}
