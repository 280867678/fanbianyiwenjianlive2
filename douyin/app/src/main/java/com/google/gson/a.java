package com.google.gson;

import com.google.gson.internal.f;
import com.google.gson.internal.i;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.c;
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
/* compiled from: DefaultDateTypeAdapter.java */
/* loaded from: classes.dex */
public final class a extends s<Date> {

    /* renamed from: c  reason: collision with root package name */
    private static final String f7178c = "DefaultDateTypeAdapter";

    /* renamed from: a  reason: collision with root package name */
    private final Class<? extends Date> f7179a;

    /* renamed from: b  reason: collision with root package name */
    private final List<DateFormat> f7180b;

    a(Class<? extends Date> cls) {
        this.f7180b = new ArrayList();
        this.f7179a = a(cls);
        this.f7180b.add(DateFormat.getDateTimeInstance(2, 2, Locale.US));
        if (!Locale.getDefault().equals(Locale.US)) {
            this.f7180b.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (f.c()) {
            this.f7180b.add(i.a(2, 2));
        }
    }

    private Date b(String str) {
        synchronized (this.f7180b) {
            for (DateFormat dateFormat : this.f7180b) {
                try {
                    return dateFormat.parse(str);
                } catch (ParseException unused) {
                }
            }
            try {
                return com.google.gson.internal.m.o.a.a(str, new ParsePosition(0));
            } catch (ParseException e) {
                throw new JsonSyntaxException(str, e);
            }
        }
    }

    public String toString() {
        DateFormat dateFormat = this.f7180b.get(0);
        if (dateFormat instanceof SimpleDateFormat) {
            return "DefaultDateTypeAdapter(" + ((SimpleDateFormat) dateFormat).toPattern() + ')';
        }
        return "DefaultDateTypeAdapter(" + dateFormat.getClass().getSimpleName() + ')';
    }

    private static Class<? extends Date> a(Class<? extends Date> cls) {
        if (cls == Date.class || cls == java.sql.Date.class || cls == Timestamp.class) {
            return cls;
        }
        throw new IllegalArgumentException("Date type must be one of " + Date.class + ", " + Timestamp.class + ", or " + java.sql.Date.class + " but was " + cls);
    }

    public void a(c cVar, Date date) throws IOException {
        if (date == null) {
            cVar.X();
            return;
        }
        synchronized (this.f7180b) {
            cVar.h(this.f7180b.get(0).format(date));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(Class<? extends Date> cls, String str) {
        this.f7180b = new ArrayList();
        this.f7179a = a(cls);
        this.f7180b.add(new SimpleDateFormat(str, Locale.US));
        if (!Locale.getDefault().equals(Locale.US)) {
            this.f7180b.add(new SimpleDateFormat(str));
        }
    }

    @Override // com.google.gson.s
    public Date a(com.google.gson.stream.a aVar) throws IOException {
        if (aVar.f0() == JsonToken.NULL) {
            aVar.d0();
            return null;
        }
        Date b2 = b(aVar.e0());
        Class<? extends Date> cls = this.f7179a;
        if (cls == Date.class) {
            return b2;
        }
        if (cls == Timestamp.class) {
            return new Timestamp(b2.getTime());
        }
        if (cls == java.sql.Date.class) {
            return new java.sql.Date(b2.getTime());
        }
        throw new AssertionError();
    }

    a(Class<? extends Date> cls, int i) {
        this.f7180b = new ArrayList();
        this.f7179a = a(cls);
        this.f7180b.add(DateFormat.getDateInstance(i, Locale.US));
        if (!Locale.getDefault().equals(Locale.US)) {
            this.f7180b.add(DateFormat.getDateInstance(i));
        }
        if (f.c()) {
            this.f7180b.add(i.d(i));
        }
    }

    public a(int i, int i2) {
        this(Date.class, i, i2);
    }

    public a(Class<? extends Date> cls, int i, int i2) {
        this.f7180b = new ArrayList();
        this.f7179a = a(cls);
        this.f7180b.add(DateFormat.getDateTimeInstance(i, i2, Locale.US));
        if (!Locale.getDefault().equals(Locale.US)) {
            this.f7180b.add(DateFormat.getDateTimeInstance(i, i2));
        }
        if (f.c()) {
            this.f7180b.add(i.a(i, i2));
        }
    }
}
