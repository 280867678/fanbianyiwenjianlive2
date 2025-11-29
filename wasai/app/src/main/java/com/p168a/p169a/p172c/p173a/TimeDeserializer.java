package com.p168a.p169a.p172c.p173a;

import com.p168a.p169a.JSONException;
import com.p168a.p169a.p172c.DefaultJSONParser;
import com.p168a.p169a.p172c.JSONLexer;
import com.p168a.p169a.p172c.JSONScanner;
import java.lang.reflect.Type;
import java.sql.Time;

/* renamed from: com.a.a.c.a.z */
/* loaded from: classes.dex */
public class TimeDeserializer implements ObjectDeserializer {

    /* renamed from: a */
    public static final TimeDeserializer f7533a = new TimeDeserializer();

    @Override // com.p168a.p169a.p172c.p173a.ObjectDeserializer
    /* renamed from: b_ */
    public int mo16970b_() {
        return 2;
    }

    @Override // com.p168a.p169a.p172c.p173a.ObjectDeserializer
    /* renamed from: a */
    public <T> T mo16974a(DefaultJSONParser aVar, Type type, Object obj) {
        long j;
        JSONLexer cVar = aVar.f7456d;
        if (cVar.mo17222a() == 16) {
            cVar.mo17221a(4);
            if (cVar.mo17222a() == 4) {
                cVar.mo17206c(2);
                if (cVar.mo17222a() == 2) {
                    long q = cVar.mo17185q();
                    cVar.mo17221a(13);
                    if (cVar.mo17222a() == 13) {
                        cVar.mo17221a(16);
                        return (T) new Time(q);
                    }
                    throw new JSONException("syntax error");
                }
                throw new JSONException("syntax error");
            }
            throw new JSONException("syntax error");
        }
        T t = (T) aVar.m17310m();
        if (t == null) {
            return null;
        }
        if (t instanceof Time) {
            return t;
        }
        if (t instanceof Number) {
            return (T) new Time(((Number) t).longValue());
        }
        if (t instanceof String) {
            String str = (String) t;
            if (str.length() == 0) {
                return null;
            }
            JSONScanner fVar = new JSONScanner(str);
            if (fVar.m17176J()) {
                j = fVar.m17229D().getTimeInMillis();
            } else {
                boolean z = false;
                int i = 0;
                while (true) {
                    if (i >= str.length()) {
                        z = true;
                        break;
                    }
                    char charAt = str.charAt(i);
                    if (charAt < '0' || charAt > '9') {
                        break;
                    }
                    i++;
                }
                if (!z) {
                    fVar.close();
                    return (T) Time.valueOf(str);
                }
                j = Long.parseLong(str);
            }
            fVar.close();
            return (T) new Time(j);
        }
        throw new JSONException("parse error");
    }
}
