package org.json.alipay;

import com.seven.movie.commonres.utils.CommonUtils;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;

/* renamed from: org.json.alipay.a */
/* loaded from: classes14.dex */
public class C9886a {

    /* renamed from: a */
    private ArrayList f4654a;

    public C9886a() {
        this.f4654a = new ArrayList();
    }

    public C9886a(Object obj) {
        this();
        if (obj.getClass().isArray()) {
            int length = Array.getLength(obj);
            for (int i = 0; i < length; i++) {
                this.f4654a.add(Array.get(obj, i));
            }
            return;
        }
        throw new JSONException("JSONArray initial value should be a string or collection or array.");
    }

    public C9886a(String str) {
        this(new C9889c(str));
    }

    public C9886a(Collection collection) {
        this.f4654a = collection == null ? new ArrayList() : new ArrayList(collection);
    }

    public C9886a(C9889c cVar) {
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
                    arrayList = this.f4654a;
                    obj = null;
                } else {
                    arrayList = this.f4654a;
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
        int size = this.f4654a.size();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                stringBuffer.append(str);
            }
            stringBuffer.append(C9887b.m56a(this.f4654a.get(i)));
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public final int m60a() {
        return this.f4654a.size();
    }

    /* renamed from: a */
    public final Object m59a(int i) {
        Object obj = (i < 0 || i >= this.f4654a.size()) ? null : this.f4654a.get(i);
        if (obj != null) {
            return obj;
        }
        throw new JSONException("JSONArray[" + i + "] not found.");
    }

    public String toString() {
        try {
            return "[" + m58a(CommonUtils.COMMA_STR) + ']';
        } catch (Exception unused) {
            return null;
        }
    }
}
