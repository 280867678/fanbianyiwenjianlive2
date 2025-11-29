package com.google.gson.internal.p220a;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.JavaVersion;
import com.google.gson.internal.PreJava9DateFormatProvider;
import com.google.gson.internal.p220a.p221a.ISO8601Utils;
import com.google.gson.p219a.TypeToken;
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
/* loaded from: classes.dex */
public final class DateTypeAdapter extends TypeAdapter<Date> {

    /* renamed from: a */
    public static final TypeAdapterFactory f23364a = new TypeAdapterFactory() { // from class: com.google.gson.internal.a.c.1
        @Override // com.google.gson.TypeAdapterFactory
        /* renamed from: a */
        public <T> TypeAdapter<T> mo13421a(Gson eVar, TypeToken<T> aVar) {
            if (aVar.m13879a() == Date.class) {
                return new DateTypeAdapter();
            }
            return null;
        }
    };

    /* renamed from: b */
    private final List<DateFormat> f23365b = new ArrayList();

    public DateTypeAdapter() {
        this.f23365b.add(DateFormat.getDateTimeInstance(2, 2, Locale.US));
        if (!Locale.getDefault().equals(Locale.US)) {
            this.f23365b.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (JavaVersion.m13569b()) {
            this.f23365b.add(PreJava9DateFormatProvider.m13563a(2, 2));
        }
    }

    /* renamed from: a */
    public Date mo9774b(JsonReader aVar) throws IOException {
        if (aVar.mo13473f() != JsonToken.NULL) {
            return m13716b(aVar.mo13471h());
        }
        aVar.mo13469j();
        return null;
    }

    /* renamed from: b */
    private synchronized Date m13716b(String str) {
        for (DateFormat dateFormat : this.f23365b) {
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

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public synchronized void mo9776a(JsonWriter cVar, Date date) throws IOException {
        if (date == null) {
            cVar.mo13429f();
        } else {
            cVar.mo13439b(this.f23365b.get(0).format(date));
        }
    }
}
