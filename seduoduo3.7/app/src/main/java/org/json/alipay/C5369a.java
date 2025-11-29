package org.json.alipay;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;

/* renamed from: org.json.alipay.a */
/* loaded from: classes3.dex */
public class C5369a {

    /* renamed from: a */
    public ArrayList f44413a;

    public C5369a() {
        this.f44413a = new ArrayList();
    }

    public C5369a(Object obj) {
        this();
        if (obj.getClass().isArray()) {
            int length = Array.getLength(obj);
            for (int i = 0; i < length; i++) {
                this.f44413a.add(Array.get(obj, i));
            }
            return;
        }
        throw new JSONException("JSONArray initial value should be a string or collection or array.");
    }

    public C5369a(String str) {
        this(new C5372c(str));
    }

    public C5369a(Collection collection) {
        this.f44413a = collection == null ? new ArrayList() : new ArrayList(collection);
    }

    public C5369a(C5372c cVar) {
        this();
        char c;
        Object obj;
        ArrayList arrayList;
        char c2 = cVar.m294c();
        if (c2 == '[') {
            c = ']';
        } else if (c2 == '(') {
            c = ')';
        } else {
            throw cVar.m296a("A JSONArray text must start with '['");
        }
        if (cVar.m294c() != ']') {
            do {
                cVar.m298a();
                if (cVar.m294c() == ',') {
                    cVar.m298a();
                    arrayList = this.f44413a;
                    obj = null;
                } else {
                    cVar.m298a();
                    arrayList = this.f44413a;
                    obj = cVar.m293d();
                }
                arrayList.add(obj);
                char c3 = cVar.m294c();
                if (c3 != ')') {
                    if (c3 != ',' && c3 != ';') {
                        if (c3 != ']') {
                            throw cVar.m296a("Expected a ',' or ']'");
                        }
                    }
                }
                if (c != c3) {
                    throw cVar.m296a("Expected a '" + new Character(c) + "'");
                }
                return;
            } while (cVar.m294c() != ']');
        }
    }

    /* renamed from: a */
    private String m305a(String str) {
        int size = this.f44413a.size();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                stringBuffer.append(str);
            }
            stringBuffer.append(C5370b.m303a(this.f44413a.get(i)));
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public final int m307a() {
        return this.f44413a.size();
    }

    /* renamed from: a */
    public final Object m306a(int i) {
        Object obj = (i < 0 || i >= this.f44413a.size()) ? null : this.f44413a.get(i);
        if (obj != null) {
            return obj;
        }
        throw new JSONException("JSONArray[" + i + "] not found.");
    }

    public String toString() {
        try {
            return "[" + m305a(",") + ']';
        } catch (Exception unused) {
            return null;
        }
    }
}
