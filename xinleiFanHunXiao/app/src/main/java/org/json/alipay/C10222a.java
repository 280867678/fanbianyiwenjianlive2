package org.json.alipay;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;

/* renamed from: org.json.alipay.a */
/* loaded from: classes12.dex */
public class C10222a {

    /* renamed from: a */
    private ArrayList f5618a;

    public C10222a() {
        this.f5618a = new ArrayList();
    }

    public C10222a(Object obj) {
        this();
        if (obj.getClass().isArray()) {
            int length = Array.getLength(obj);
            for (int i = 0; i < length; i++) {
                this.f5618a.add(Array.get(obj, i));
            }
            return;
        }
        throw new JSONException("JSONArray initial value should be a string or collection or array.");
    }

    public C10222a(String str) {
        this(new C10225c(str));
    }

    public C10222a(Collection collection) {
        this.f5618a = collection == null ? new ArrayList() : new ArrayList(collection);
    }

    public C10222a(C10225c cVar) {
        this();
        char c;
        Object obj;
        ArrayList arrayList;
        char c2 = cVar.m47c();
        if (c2 == '[') {
            c = ']';
        } else if (c2 == '(') {
            c = ')';
        } else {
            throw cVar.m49a("A JSONArray text must start with '['");
        }
        if (cVar.m47c() != ']') {
            do {
                cVar.m51a();
                char c3 = cVar.m47c();
                cVar.m51a();
                if (c3 == ',') {
                    arrayList = this.f5618a;
                    obj = null;
                } else {
                    arrayList = this.f5618a;
                    obj = cVar.m46d();
                }
                arrayList.add(obj);
                char c4 = cVar.m47c();
                if (c4 != ')') {
                    if (c4 != ',' && c4 != ';') {
                        if (c4 != ']') {
                            throw cVar.m49a("Expected a ',' or ']'");
                        }
                    }
                }
                if (c != c4) {
                    throw cVar.m49a("Expected a '" + new Character(c) + "'");
                }
                return;
            } while (cVar.m47c() != ']');
        }
    }

    /* renamed from: a */
    private String m58a(String str) {
        int size = this.f5618a.size();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                stringBuffer.append(str);
            }
            stringBuffer.append(C10223b.m56a(this.f5618a.get(i)));
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public final int m60a() {
        return this.f5618a.size();
    }

    /* renamed from: a */
    public final Object m59a(int i) {
        Object obj = (i < 0 || i >= this.f5618a.size()) ? null : this.f5618a.get(i);
        if (obj != null) {
            return obj;
        }
        throw new JSONException("JSONArray[" + i + "] not found.");
    }

    public String toString() {
        try {
            return "[" + m58a(",") + ']';
        } catch (Exception unused) {
            return null;
        }
    }
}
