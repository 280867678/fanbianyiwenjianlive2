package com.p168a.p169a.p172c.p173a;

import com.p168a.p169a.JSON;
import com.p168a.p169a.JSONException;
import com.p168a.p169a.p172c.DefaultJSONParser;
import com.p168a.p169a.p172c.Feature;
import com.p168a.p169a.p172c.JSONLexer;
import com.p168a.p169a.p172c.JSONScanner;
import java.lang.reflect.Type;
import java.text.ParseException;
import java.text.SimpleDateFormat;

/* renamed from: com.a.a.c.a.b */
/* loaded from: classes.dex */
public abstract class AbstractDateDeserializer extends ContextObjectDeserializer implements ObjectDeserializer {
    /* renamed from: a */
    protected abstract <T> T mo16971a(DefaultJSONParser aVar, Type type, Object obj, Object obj2);

    @Override // com.p168a.p169a.p172c.p173a.ContextObjectDeserializer, com.p168a.p169a.p172c.p173a.ObjectDeserializer
    /* renamed from: a */
    public <T> T mo16974a(DefaultJSONParser aVar, Type type, Object obj) {
        return (T) mo17246a(aVar, type, obj, null, 0);
    }

    @Override // com.p168a.p169a.p172c.p173a.ContextObjectDeserializer
    /* renamed from: a */
    public <T> T mo17246a(DefaultJSONParser aVar, Type type, Object obj, String str, int i) {
        SimpleDateFormat simpleDateFormat;
        JSONLexer cVar = aVar.f7456d;
        Object obj2 = null;
        if (cVar.mo17222a() == 2) {
            obj2 = Long.valueOf(cVar.mo17185q());
            cVar.mo17221a(16);
        } else if (cVar.mo17222a() == 4) {
            String l = cVar.mo17152l();
            if (str != null) {
                try {
                    simpleDateFormat = new SimpleDateFormat(str, JSON.f7381b);
                } catch (IllegalArgumentException unused) {
                    if (str.equals("yyyy-MM-ddTHH:mm:ss.SSS")) {
                        str = "yyyy-MM-dd'T'HH:mm:ss.SSS";
                        simpleDateFormat = new SimpleDateFormat(str);
                    } else if (str.equals("yyyy-MM-ddTHH:mm:ss")) {
                        str = "yyyy-MM-dd'T'HH:mm:ss";
                        simpleDateFormat = new SimpleDateFormat(str);
                    } else {
                        simpleDateFormat = null;
                    }
                }
                try {
                    obj2 = simpleDateFormat.parse(l);
                } catch (ParseException unused2) {
                    if (str.equals("yyyy-MM-dd'T'HH:mm:ss.SSS") && l.length() == 19) {
                        try {
                            obj2 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss").parse(l);
                        } catch (ParseException unused3) {
                        }
                    }
                }
            }
            if (obj2 == null) {
                cVar.mo17221a(16);
                if (cVar.mo17220a(Feature.AllowISO8601DateFormat)) {
                    JSONScanner fVar = new JSONScanner(l);
                    obj2 = l;
                    if (fVar.m17176J()) {
                        obj2 = fVar.m17229D().getTime();
                    }
                    fVar.close();
                } else {
                    obj2 = l;
                }
            }
        } else if (cVar.mo17222a() == 8) {
            cVar.mo17205d();
        } else if (cVar.mo17222a() == 12) {
            cVar.mo17205d();
            if (cVar.mo17222a() == 4) {
                if (JSON.f7382c.equals(cVar.mo17152l())) {
                    cVar.mo17205d();
                    aVar.m17327b(17);
                    Class<?> a = aVar.m17319d().m17140a(cVar.mo17152l(), (Class<?>) null);
                    if (a != null) {
                        type = a;
                    }
                    aVar.m17327b(4);
                    aVar.m17327b(16);
                }
                cVar.mo17206c(2);
                if (cVar.mo17222a() == 2) {
                    long q = cVar.mo17185q();
                    cVar.mo17205d();
                    obj2 = Long.valueOf(q);
                    aVar.m17327b(13);
                } else {
                    throw new JSONException("syntax error : " + cVar.mo17212b());
                }
            } else {
                throw new JSONException("syntax error");
            }
        } else if (aVar.m17318e() == 2) {
            aVar.m17347a(0);
            aVar.m17327b(16);
            if (cVar.mo17222a() != 4) {
                throw new JSONException("syntax error");
            } else if ("val".equals(cVar.mo17152l())) {
                cVar.mo17205d();
                aVar.m17327b(17);
                obj2 = aVar.m17310m();
                aVar.m17327b(13);
            } else {
                throw new JSONException("syntax error");
            }
        } else {
            obj2 = aVar.m17310m();
        }
        return (T) mo16971a(aVar, type, obj, obj2);
    }
}
