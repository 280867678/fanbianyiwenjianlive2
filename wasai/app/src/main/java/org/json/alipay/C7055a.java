package org.json.alipay;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;

/* renamed from: org.json.alipay.a */
/* loaded from: classes2.dex */
public class C7055a {

    /* renamed from: a */
    private ArrayList f26413a;

    public C7055a() {
        this.f26413a = new ArrayList();
    }

    public C7055a(Object obj) {
        this();
        if (obj.getClass().isArray()) {
            int length = Array.getLength(obj);
            for (int i = 0; i < length; i++) {
                this.f26413a.add(Array.get(obj, i));
            }
            return;
        }
        throw new JSONException("JSONArray initial value should be a string or collection or array.");
    }

    public C7055a(String str) {
        this(new C7058c(str));
    }

    public C7055a(Collection collection) {
        this.f26413a = collection == null ? new ArrayList() : new ArrayList(collection);
    }

    public C7055a(C7058c cVar) {
        this();
        char c;
        Object obj;
        ArrayList arrayList;
        char c2 = cVar.m49c();
        if (c2 == '[') {
            c = ']';
        } else if (c2 == '(') {
            c = ')';
        } else {
            throw cVar.m51a("A JSONArray text must start with '['");
        }
        if (cVar.m49c() != ']') {
            do {
                cVar.m53a();
                if (cVar.m49c() == ',') {
                    cVar.m53a();
                    arrayList = this.f26413a;
                    obj = null;
                } else {
                    cVar.m53a();
                    arrayList = this.f26413a;
                    obj = cVar.m48d();
                }
                arrayList.add(obj);
                char c3 = cVar.m49c();
                if (c3 != ')') {
                    if (c3 != ',' && c3 != ';') {
                        if (c3 != ']') {
                            throw cVar.m51a("Expected a ',' or ']'");
                        }
                    }
                }
                if (c != c3) {
                    throw cVar.m51a("Expected a '" + new Character(c) + "'");
                }
                return;
            } while (cVar.m49c() != ']');
        }
    }

    /* renamed from: a */
    private String m60a(String str) {
        int size = this.f26413a.size();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                stringBuffer.append(str);
            }
            stringBuffer.append(C7056b.m58a(this.f26413a.get(i)));
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public final int m62a() {
        return this.f26413a.size();
    }

    /* renamed from: a */
    public final Object m61a(int i) {
        Object obj = (i < 0 || i >= this.f26413a.size()) ? null : this.f26413a.get(i);
        if (obj != null) {
            return obj;
        }
        throw new JSONException("JSONArray[" + i + "] not found.");
    }

    public String toString() {
        try {
            return "[" + m60a(",") + ']';
        } catch (Exception unused) {
            return null;
        }
    }
}
