package org.json.alipay;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private ArrayList f10594a;

    public a() {
        this.f10594a = new ArrayList();
    }

    public a(Object obj) {
        this();
        if (obj.getClass().isArray()) {
            int length = Array.getLength(obj);
            for (int i = 0; i < length; i++) {
                this.f10594a.add(Array.get(obj, i));
            }
            return;
        }
        throw new JSONException("JSONArray initial value should be a string or collection or array.");
    }

    public a(String str) {
        this(new c(str));
    }

    public a(Collection collection) {
        this.f10594a = collection == null ? new ArrayList() : new ArrayList(collection);
    }

    public a(c cVar) {
        this();
        char c2;
        Object obj;
        ArrayList arrayList;
        char c3 = cVar.c();
        if (c3 == '[') {
            c2 = ']';
        } else if (c3 == '(') {
            c2 = ')';
        } else {
            throw cVar.a("A JSONArray text must start with '['");
        }
        if (cVar.c() != ']') {
            do {
                cVar.a();
                char c4 = cVar.c();
                cVar.a();
                if (c4 == ',') {
                    arrayList = this.f10594a;
                    obj = null;
                } else {
                    arrayList = this.f10594a;
                    obj = cVar.d();
                }
                arrayList.add(obj);
                char c5 = cVar.c();
                if (c5 != ')') {
                    if (c5 != ',' && c5 != ';') {
                        if (c5 != ']') {
                            throw cVar.a("Expected a ',' or ']'");
                        }
                    }
                }
                if (c2 != c5) {
                    throw cVar.a("Expected a '" + new Character(c2) + "'");
                }
                return;
            } while (cVar.c() != ']');
        }
    }

    private String a(String str) {
        int size = this.f10594a.size();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                stringBuffer.append(str);
            }
            stringBuffer.append(b.a(this.f10594a.get(i)));
        }
        return stringBuffer.toString();
    }

    public final int a() {
        return this.f10594a.size();
    }

    public final Object a(int i) {
        Object obj = (i < 0 || i >= this.f10594a.size()) ? null : this.f10594a.get(i);
        if (obj != null) {
            return obj;
        }
        throw new JSONException("JSONArray[" + i + "] not found.");
    }

    public String toString() {
        try {
            return "[" + a(",") + ']';
        } catch (Exception unused) {
            return null;
        }
    }
}
