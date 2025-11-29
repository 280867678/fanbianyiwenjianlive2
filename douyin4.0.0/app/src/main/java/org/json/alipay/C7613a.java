package org.json.alipay;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;

/* renamed from: org.json.alipay.a */
/* loaded from: classes2.dex */
public class C7613a {

    /* renamed from: a */
    private ArrayList f37529a;

    public C7613a() {
        this.f37529a = new ArrayList();
    }

    public C7613a(Object obj) {
        this();
        if (obj.getClass().isArray()) {
            int length = Array.getLength(obj);
            for (int i = 0; i < length; i++) {
                this.f37529a.add(Array.get(obj, i));
            }
            return;
        }
        throw new JSONException("JSONArray initial value should be a string or collection or array.");
    }

    public C7613a(String str) {
        this(new C7616c(str));
    }

    public C7613a(Collection collection) {
        this.f37529a = collection == null ? new ArrayList() : new ArrayList(collection);
    }

    public C7613a(C7616c cVar) {
        this();
        char c;
        Object obj;
        ArrayList arrayList;
        char c2 = cVar.m590c();
        if (c2 == '[') {
            c = ']';
        } else if (c2 == '(') {
            c = ')';
        } else {
            throw cVar.m592a("A JSONArray text must start with '['");
        }
        if (cVar.m590c() != ']') {
            do {
                cVar.m594a();
                if (cVar.m590c() == ',') {
                    cVar.m594a();
                    arrayList = this.f37529a;
                    obj = null;
                } else {
                    cVar.m594a();
                    arrayList = this.f37529a;
                    obj = cVar.m589d();
                }
                arrayList.add(obj);
                char c3 = cVar.m590c();
                if (c3 != ')') {
                    if (c3 != ',' && c3 != ';') {
                        if (c3 != ']') {
                            throw cVar.m592a("Expected a ',' or ']'");
                        }
                    }
                }
                if (c != c3) {
                    throw cVar.m592a("Expected a '" + new Character(c) + "'");
                }
                return;
            } while (cVar.m590c() != ']');
        }
    }

    /* renamed from: a */
    private String m601a(String str) {
        int size = this.f37529a.size();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                stringBuffer.append(str);
            }
            stringBuffer.append(C7614b.m599a(this.f37529a.get(i)));
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public final int m603a() {
        return this.f37529a.size();
    }

    /* renamed from: a */
    public final Object m602a(int i) {
        Object obj = (i < 0 || i >= this.f37529a.size()) ? null : this.f37529a.get(i);
        if (obj != null) {
            return obj;
        }
        throw new JSONException("JSONArray[" + i + "] not found.");
    }

    public String toString() {
        try {
            return "[" + m601a(",") + ']';
        } catch (Exception unused) {
            return null;
        }
    }
}
