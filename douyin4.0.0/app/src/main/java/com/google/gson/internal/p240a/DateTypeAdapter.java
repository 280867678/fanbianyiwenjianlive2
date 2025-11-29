package com.google.gson.internal.p240a;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.JavaVersion;
import com.google.gson.internal.PreJava9DateFormatProvider;
import com.google.gson.internal.p240a.p241a.ISO8601Utils;
import com.google.gson.p239a.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* renamed from: com.google.gson.internal.a.c */
/* loaded from: classes2.dex */
public final class DateTypeAdapter extends TypeAdapter<Date> {

    /* renamed from: a */
    public static final TypeAdapterFactory f25390a = new TypeAdapterFactory() { // from class: com.google.gson.internal.a.c.1
        @Override // com.google.gson.TypeAdapterFactory
        /* renamed from: a */
        public <T> TypeAdapter<T> mo16006a(Gson eVar, TypeToken<T> aVar) {
            if (aVar.m16464a() == Date.class) {
                return new DateTypeAdapter();
            }
            return null;
        }
    };

    /* renamed from: b */
    private final List<DateFormat> f25391b = new ArrayList();

    public DateTypeAdapter() {
        this.f25391b.add(DateFormat.getDateTimeInstance(2, 2, Locale.US));
        if (!Locale.getDefault().equals(Locale.US)) {
            this.f25391b.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (JavaVersion.m16154b()) {
            this.f25391b.add(PreJava9DateFormatProvider.m16148a(2, 2));
        }
    }

    /* renamed from: a */
    public Date mo12164b(JsonReader aVar) throws IOException {
        if (aVar.mo16058f() != JsonToken.NULL) {
            return m16301b(aVar.mo16056h());
        }
        aVar.mo16054j();
        return null;
    }

    /* renamed from: b */
    private synchronized Date m16301b(String str) {
        for (DateFormat dateFormat : this.f25391b) {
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

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public synchronized void mo12166a(JsonWriter cVar, Date date) throws IOException {
        if (date == null) {
            cVar.mo16014f();
        } else {
            cVar.mo16024b(this.f25391b.get(0).format(date));
        }
    }
}
