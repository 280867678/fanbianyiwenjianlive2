package com.p168a.p169a.p172c.p173a;

import com.p168a.p169a.JSONException;
import com.p168a.p169a.p172c.DefaultJSONParser;
import com.p168a.p169a.p172c.JSONScanner;
import java.lang.reflect.Type;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.Date;

/* renamed from: com.a.a.c.a.w */
/* loaded from: classes.dex */
public class SqlDateDeserializer extends AbstractDateDeserializer implements ObjectDeserializer {

    /* renamed from: a */
    public static final SqlDateDeserializer f7529a = new SqlDateDeserializer();

    /* renamed from: b */
    public static final SqlDateDeserializer f7530b = new SqlDateDeserializer(true);

    /* renamed from: c */
    private boolean f7531c;

    @Override // com.p168a.p169a.p172c.p173a.ObjectDeserializer
    /* renamed from: b_ */
    public int mo16970b_() {
        return 2;
    }

    public SqlDateDeserializer() {
        this.f7531c = false;
    }

    public SqlDateDeserializer(boolean z) {
        this.f7531c = false;
        this.f7531c = true;
    }

    @Override // com.p168a.p169a.p172c.p173a.AbstractDateDeserializer
    /* renamed from: a */
    protected <T> T mo16971a(DefaultJSONParser aVar, Type type, Object obj, Object obj2) {
        long j;
        if (this.f7531c) {
            return (T) m17235b(aVar, type, obj, obj2);
        }
        if (obj2 == null) {
            return null;
        }
        if (obj2 instanceof Date) {
            return (T) new java.sql.Date(((Date) obj2).getTime());
        }
        if (obj2 instanceof Number) {
            return (T) new java.sql.Date(((Number) obj2).longValue());
        }
        if (obj2 instanceof String) {
            String str = (String) obj2;
            if (str.length() == 0) {
                return null;
            }
            JSONScanner fVar = new JSONScanner(str);
            try {
                if (fVar.m17176J()) {
                    j = fVar.m17229D().getTimeInMillis();
                } else {
                    try {
                        return (T) new java.sql.Date(aVar.m17328b().parse(str).getTime());
                    } catch (ParseException unused) {
                        j = Long.parseLong(str);
                    }
                }
                fVar.close();
                return (T) new java.sql.Date(j);
            } finally {
                fVar.close();
            }
        } else {
            throw new JSONException("parse error : " + obj2);
        }
    }

    /* renamed from: b */
    protected <T> T m17235b(DefaultJSONParser aVar, Type type, Object obj, Object obj2) {
        long j;
        if (obj2 == null) {
            return null;
        }
        if (obj2 instanceof Date) {
            return (T) new Timestamp(((Date) obj2).getTime());
        }
        if (obj2 instanceof Number) {
            return (T) new Timestamp(((Number) obj2).longValue());
        }
        if (obj2 instanceof String) {
            String str = (String) obj2;
            if (str.length() == 0) {
                return null;
            }
            JSONScanner fVar = new JSONScanner(str);
            try {
                if (fVar.m17176J()) {
                    j = fVar.m17229D().getTimeInMillis();
                } else {
                    try {
                        return (T) new Timestamp(aVar.m17328b().parse(str).getTime());
                    } catch (ParseException unused) {
                        j = Long.parseLong(str);
                    }
                }
                fVar.close();
                return (T) new Timestamp(j);
            } finally {
                fVar.close();
            }
        } else {
            throw new JSONException("parse error");
        }
    }
}
