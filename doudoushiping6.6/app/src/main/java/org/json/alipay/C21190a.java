package org.json.alipay;

import com.xiaomi.mipush.sdk.C16737c;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;

/* renamed from: org.json.alipay.a */
/* loaded from: classes.dex */
public class C21190a {

    /* renamed from: a */
    private ArrayList f65789a;

    public C21190a() {
        this.f65789a = new ArrayList();
    }

    public C21190a(Object obj) {
        this();
        if (obj.getClass().isArray()) {
            int length = Array.getLength(obj);
            for (int i = 0; i < length; i++) {
                this.f65789a.add(Array.get(obj, i));
            }
            return;
        }
        throw new JSONException("JSONArray initial value should be a string or collection or array.");
    }

    public C21190a(String str) {
        this(new C21193c(str));
    }

    public C21190a(Collection collection) {
        this.f65789a = collection == null ? new ArrayList() : new ArrayList(collection);
    }

    public C21190a(C21193c cVar) {
        this();
        char c;
        Object obj;
        ArrayList arrayList;
        char c2 = cVar.m2552c();
        if (c2 == '[') {
            c = ']';
        } else if (c2 == '(') {
            c = ')';
        } else {
            throw cVar.m2554a("A JSONArray text must start with '['");
        }
        if (cVar.m2552c() != ']') {
            do {
                cVar.m2556a();
                if (cVar.m2552c() == ',') {
                    cVar.m2556a();
                    arrayList = this.f65789a;
                    obj = null;
                } else {
                    cVar.m2556a();
                    arrayList = this.f65789a;
                    obj = cVar.m2551d();
                }
                arrayList.add(obj);
                char c3 = cVar.m2552c();
                if (c3 != ')') {
                    if (c3 != ',' && c3 != ';') {
                        if (c3 != ']') {
                            throw cVar.m2554a("Expected a ',' or ']'");
                        }
                    }
                }
                if (c != c3) {
                    throw cVar.m2554a("Expected a '" + new Character(c) + "'");
                }
                return;
            } while (cVar.m2552c() != ']');
        }
    }

    /* renamed from: a */
    private String m2563a(String str) {
        int size = this.f65789a.size();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                stringBuffer.append(str);
            }
            stringBuffer.append(C21191b.m2561a(this.f65789a.get(i)));
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public final int m2565a() {
        return this.f65789a.size();
    }

    /* renamed from: a */
    public final Object m2564a(int i) {
        Object obj = (i < 0 || i >= this.f65789a.size()) ? null : this.f65789a.get(i);
        if (obj != null) {
            return obj;
        }
        throw new JSONException("JSONArray[" + i + "] not found.");
    }

    public String toString() {
        try {
            return "[" + m2563a(C16737c.f52602r) + ']';
        } catch (Exception unused) {
            return null;
        }
    }
}
