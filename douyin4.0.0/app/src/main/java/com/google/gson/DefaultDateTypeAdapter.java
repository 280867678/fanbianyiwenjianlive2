package com.google.gson;

import com.google.gson.internal.JavaVersion;
import com.google.gson.internal.PreJava9DateFormatProvider;
import com.google.gson.internal.p240a.p241a.ISO8601Utils;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.gson.a */
/* loaded from: classes2.dex */
public final class DefaultDateTypeAdapter extends TypeAdapter<Date> {

    /* renamed from: a */
    private static final String f25281a = "DefaultDateTypeAdapter";

    /* renamed from: b */
    private final Class<? extends Date> f25282b;

    /* renamed from: c */
    private final List<DateFormat> f25283c;

    DefaultDateTypeAdapter(Class<? extends Date> cls) {
        this.f25283c = new ArrayList();
        this.f25282b = m16466a(cls);
        this.f25283c.add(DateFormat.getDateTimeInstance(2, 2, Locale.US));
        if (!Locale.getDefault().equals(Locale.US)) {
            this.f25283c.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (JavaVersion.m16154b()) {
            this.f25283c.add(PreJava9DateFormatProvider.m16148a(2, 2));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public DefaultDateTypeAdapter(Class<? extends Date> cls, String str) {
        this.f25283c = new ArrayList();
        this.f25282b = m16466a(cls);
        this.f25283c.add(new SimpleDateFormat(str, Locale.US));
        if (!Locale.getDefault().equals(Locale.US)) {
            this.f25283c.add(new SimpleDateFormat(str));
        }
    }

    DefaultDateTypeAdapter(Class<? extends Date> cls, int i) {
        this.f25283c = new ArrayList();
        this.f25282b = m16466a(cls);
        this.f25283c.add(DateFormat.getDateInstance(i, Locale.US));
        if (!Locale.getDefault().equals(Locale.US)) {
            this.f25283c.add(DateFormat.getDateInstance(i));
        }
        if (JavaVersion.m16154b()) {
            this.f25283c.add(PreJava9DateFormatProvider.m16149a(i));
        }
    }

    public DefaultDateTypeAdapter(int i, int i2) {
        this(Date.class, i, i2);
    }

    public DefaultDateTypeAdapter(Class<? extends Date> cls, int i, int i2) {
        this.f25283c = new ArrayList();
        this.f25282b = m16466a(cls);
        this.f25283c.add(DateFormat.getDateTimeInstance(i, i2, Locale.US));
        if (!Locale.getDefault().equals(Locale.US)) {
            this.f25283c.add(DateFormat.getDateTimeInstance(i, i2));
        }
        if (JavaVersion.m16154b()) {
            this.f25283c.add(PreJava9DateFormatProvider.m16148a(i, i2));
        }
    }

    /* renamed from: a */
    private static Class<? extends Date> m16466a(Class<? extends Date> cls) {
        if (cls == Date.class || cls == java.sql.Date.class || cls == Timestamp.class) {
            return cls;
        }
        throw new IllegalArgumentException("Date type must be one of " + Date.class + ", " + Timestamp.class + ", or " + java.sql.Date.class + " but was " + cls);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo12166a(JsonWriter cVar, Date date) throws IOException {
        if (date == null) {
            cVar.mo16014f();
            return;
        }
        synchronized (this.f25283c) {
            cVar.mo16024b(this.f25283c.get(0).format(date));
        }
    }

    /* renamed from: a */
    public Date mo12164b(JsonReader aVar) throws IOException {
        if (aVar.mo16058f() == JsonToken.NULL) {
            aVar.mo16054j();
            return null;
        }
        Date b = m16465b(aVar.mo16056h());
        Class<? extends Date> cls = this.f25282b;
        if (cls == Date.class) {
            return b;
        }
        if (cls == Timestamp.class) {
            return new Timestamp(b.getTime());
        }
        if (cls == java.sql.Date.class) {
            return new java.sql.Date(b.getTime());
        }
        throw new AssertionError();
    }

    /* renamed from: b */
    private Date m16465b(String str) {
        synchronized (this.f25283c) {
            for (DateFormat dateFormat : this.f25283c) {
                try {
                    return dateFormat.parse(str);
                } catch (ParseException unused) {
                }
            }
            try {
                return ISO8601Utils.m16310a(str, new ParsePosition(0));
            } catch (ParseException e) {
                throw new JsonSyntaxException(str, e);
            }
        }
    }

    public String toString() {
        DateFormat dateFormat = this.f25283c.get(0);
        if (dateFormat instanceof SimpleDateFormat) {
            return "DefaultDateTypeAdapter(" + ((SimpleDateFormat) dateFormat).toPattern() + ')';
        }
        return "DefaultDateTypeAdapter(" + dateFormat.getClass().getSimpleName() + ')';
    }
}
