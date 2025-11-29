package com.google.gson;

import com.google.gson.internal.JavaVersion;
import com.google.gson.internal.PreJava9DateFormatProvider;
import com.google.gson.internal.p220a.p221a.ISO8601Utils;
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
/* loaded from: classes.dex */
public final class DefaultDateTypeAdapter extends TypeAdapter<Date> {

    /* renamed from: a */
    private static final String f23255a = "DefaultDateTypeAdapter";

    /* renamed from: b */
    private final Class<? extends Date> f23256b;

    /* renamed from: c */
    private final List<DateFormat> f23257c;

    DefaultDateTypeAdapter(Class<? extends Date> cls) {
        this.f23257c = new ArrayList();
        this.f23256b = m13881a(cls);
        this.f23257c.add(DateFormat.getDateTimeInstance(2, 2, Locale.US));
        if (!Locale.getDefault().equals(Locale.US)) {
            this.f23257c.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (JavaVersion.m13569b()) {
            this.f23257c.add(PreJava9DateFormatProvider.m13563a(2, 2));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public DefaultDateTypeAdapter(Class<? extends Date> cls, String str) {
        this.f23257c = new ArrayList();
        this.f23256b = m13881a(cls);
        this.f23257c.add(new SimpleDateFormat(str, Locale.US));
        if (!Locale.getDefault().equals(Locale.US)) {
            this.f23257c.add(new SimpleDateFormat(str));
        }
    }

    DefaultDateTypeAdapter(Class<? extends Date> cls, int i) {
        this.f23257c = new ArrayList();
        this.f23256b = m13881a(cls);
        this.f23257c.add(DateFormat.getDateInstance(i, Locale.US));
        if (!Locale.getDefault().equals(Locale.US)) {
            this.f23257c.add(DateFormat.getDateInstance(i));
        }
        if (JavaVersion.m13569b()) {
            this.f23257c.add(PreJava9DateFormatProvider.m13564a(i));
        }
    }

    public DefaultDateTypeAdapter(int i, int i2) {
        this(Date.class, i, i2);
    }

    public DefaultDateTypeAdapter(Class<? extends Date> cls, int i, int i2) {
        this.f23257c = new ArrayList();
        this.f23256b = m13881a(cls);
        this.f23257c.add(DateFormat.getDateTimeInstance(i, i2, Locale.US));
        if (!Locale.getDefault().equals(Locale.US)) {
            this.f23257c.add(DateFormat.getDateTimeInstance(i, i2));
        }
        if (JavaVersion.m13569b()) {
            this.f23257c.add(PreJava9DateFormatProvider.m13563a(i, i2));
        }
    }

    /* renamed from: a */
    private static Class<? extends Date> m13881a(Class<? extends Date> cls) {
        if (cls == Date.class || cls == java.sql.Date.class || cls == Timestamp.class) {
            return cls;
        }
        throw new IllegalArgumentException("Date type must be one of " + Date.class + ", " + Timestamp.class + ", or " + java.sql.Date.class + " but was " + cls);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9776a(JsonWriter cVar, Date date) throws IOException {
        if (date == null) {
            cVar.mo13429f();
            return;
        }
        synchronized (this.f23257c) {
            cVar.mo13439b(this.f23257c.get(0).format(date));
        }
    }

    /* renamed from: a */
    public Date mo9774b(JsonReader aVar) throws IOException {
        if (aVar.mo13473f() == JsonToken.NULL) {
            aVar.mo13469j();
            return null;
        }
        Date b = m13880b(aVar.mo13471h());
        Class<? extends Date> cls = this.f23256b;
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
    private Date m13880b(String str) {
        synchronized (this.f23257c) {
            for (DateFormat dateFormat : this.f23257c) {
                try {
                    return dateFormat.parse(str);
                } catch (ParseException unused) {
                }
            }
            try {
                return ISO8601Utils.m13725a(str, new ParsePosition(0));
            } catch (ParseException e) {
                throw new JsonSyntaxException(str, e);
            }
        }
    }

    public String toString() {
        DateFormat dateFormat = this.f23257c.get(0);
        if (dateFormat instanceof SimpleDateFormat) {
            return "DefaultDateTypeAdapter(" + ((SimpleDateFormat) dateFormat).toPattern() + ')';
        }
        return "DefaultDateTypeAdapter(" + dateFormat.getClass().getSimpleName() + ')';
    }
}
