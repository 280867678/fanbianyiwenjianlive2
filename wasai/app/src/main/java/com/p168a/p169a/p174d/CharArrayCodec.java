package com.p168a.p169a.p174d;

import com.p168a.p169a.JSON;
import com.p168a.p169a.JSONException;
import com.p168a.p169a.p172c.DefaultJSONParser;
import com.p168a.p169a.p172c.JSONLexer;
import com.p168a.p169a.p172c.p173a.ObjectDeserializer;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: com.a.a.d.p */
/* loaded from: classes.dex */
public class CharArrayCodec implements ObjectDeserializer {
    @Override // com.p168a.p169a.p172c.p173a.ObjectDeserializer
    /* renamed from: b_ */
    public int mo16970b_() {
        return 4;
    }

    @Override // com.p168a.p169a.p172c.p173a.ObjectDeserializer
    /* renamed from: a */
    public <T> T mo16974a(DefaultJSONParser aVar, Type type, Object obj) {
        return (T) m16975a(aVar);
    }

    /* renamed from: a */
    public static <T> T m16975a(DefaultJSONParser aVar) {
        boolean z;
        JSONLexer cVar = aVar.f7456d;
        if (cVar.mo17222a() == 4) {
            String l = cVar.mo17152l();
            cVar.mo17221a(16);
            return (T) l.toCharArray();
        } else if (cVar.mo17222a() == 2) {
            Number j = cVar.mo17191j();
            cVar.mo17221a(16);
            return (T) j.toString().toCharArray();
        } else {
            Object m = aVar.m17310m();
            if (m instanceof String) {
                return (T) ((String) m).toCharArray();
            }
            if (m instanceof Collection) {
                Collection<String> collection = (Collection) m;
                Iterator it2 = collection.iterator();
                while (true) {
                    z = true;
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next = it2.next();
                    if ((next instanceof String) && ((String) next).length() != 1) {
                        z = false;
                        break;
                    }
                }
                if (z) {
                    char[] cArr = new char[collection.size()];
                    int i = 0;
                    for (String str : collection) {
                        i++;
                        cArr[i] = str.charAt(0);
                    }
                    return cArr;
                }
                throw new JSONException("can not cast to char[]");
            } else if (m == null) {
                return null;
            } else {
                return (T) JSON.m17447a(m).toCharArray();
            }
        }
    }
}
