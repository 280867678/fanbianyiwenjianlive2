package com.google.gson;

import com.google.gson.internal.JavaVersion;
import com.google.gson.internal.PreJava9DateFormatProvider;
import com.google.gson.internal.bind.util.ISO8601Utils;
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

/* loaded from: classes2.dex */
public final class DefaultDateTypeAdapter extends TypeAdapter<Date> {

    /* renamed from: a */
    public final Class<? extends Date> f27620a;

    /* renamed from: b */
    public final List<DateFormat> f27621b = new ArrayList();

    public DefaultDateTypeAdapter(Class<? extends Date> cls, String str) {
        m15458a(cls);
        this.f27620a = cls;
        this.f27621b.add(new SimpleDateFormat(str, Locale.US));
        if (!Locale.getDefault().equals(Locale.US)) {
            this.f27621b.add(new SimpleDateFormat(str));
        }
    }

    public String toString() {
        DateFormat dateFormat = this.f27621b.get(0);
        if (dateFormat instanceof SimpleDateFormat) {
            return "DefaultDateTypeAdapter(" + ((SimpleDateFormat) dateFormat).toPattern() + ')';
        }
        return "DefaultDateTypeAdapter(" + dateFormat.getClass().getSimpleName() + ')';
    }

    /* renamed from: a */
    public static Class<? extends Date> m15458a(Class<? extends Date> cls) {
        if (cls == Date.class || cls == java.sql.Date.class || cls == Timestamp.class) {
            return cls;
        }
        throw new IllegalArgumentException("Date type must be one of " + Date.class + ", " + Timestamp.class + ", or " + java.sql.Date.class + " but was " + cls);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo15233a(JsonWriter jsonWriter, Date date) throws IOException {
        if (date == null) {
            jsonWriter.mo15187S();
            return;
        }
        synchronized (this.f27621b) {
            jsonWriter.mo15163g(this.f27621b.get(0).format(date));
        }
    }

    public DefaultDateTypeAdapter(Class<? extends Date> cls, int i, int i2) {
        m15458a(cls);
        this.f27620a = cls;
        this.f27621b.add(DateFormat.getDateTimeInstance(i, i2, Locale.US));
        if (!Locale.getDefault().equals(Locale.US)) {
            this.f27621b.add(DateFormat.getDateTimeInstance(i, i2));
        }
        if (JavaVersion.m15348c()) {
            this.f27621b.add(PreJava9DateFormatProvider.m15308a(i, i2));
        }
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Date mo15235a(JsonReader jsonReader) throws IOException {
        if (jsonReader.mo15209aa() == JsonToken.NULL) {
            jsonReader.mo15217X();
            return null;
        }
        Date a = m15457a(jsonReader.mo15216Y());
        Class<? extends Date> cls = this.f27620a;
        if (cls == Date.class) {
            return a;
        }
        if (cls == Timestamp.class) {
            return new Timestamp(a.getTime());
        }
        if (cls == java.sql.Date.class) {
            return new java.sql.Date(a.getTime());
        }
        throw new AssertionError();
    }

    /* renamed from: a */
    public final Date m15457a(String str) {
        synchronized (this.f27621b) {
            for (DateFormat dateFormat : this.f27621b) {
                try {
                    return dateFormat.parse(str);
                } catch (ParseException unused) {
                }
            }
            try {
                return ISO8601Utils.m15229a(str, new ParsePosition(0));
            } catch (ParseException e) {
                throw new JsonSyntaxException(str, e);
            }
        }
    }
}
