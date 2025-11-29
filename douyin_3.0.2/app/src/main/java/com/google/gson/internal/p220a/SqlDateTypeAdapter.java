package com.google.gson.internal.p220a;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.p219a.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

/* renamed from: com.google.gson.internal.a.j */
/* loaded from: classes.dex */
public final class SqlDateTypeAdapter extends TypeAdapter<Date> {

    /* renamed from: a */
    public static final TypeAdapterFactory f23404a = new TypeAdapterFactory() { // from class: com.google.gson.internal.a.j.1
        @Override // com.google.gson.TypeAdapterFactory
        /* renamed from: a */
        public <T> TypeAdapter<T> mo13421a(Gson eVar, TypeToken<T> aVar) {
            if (aVar.m13879a() == Date.class) {
                return new SqlDateTypeAdapter();
            }
            return null;
        }
    };

    /* renamed from: b */
    private final DateFormat f23405b = new SimpleDateFormat("MMM d, yyyy");

    /* renamed from: a */
    public synchronized Date mo9774b(JsonReader aVar) throws IOException {
        if (aVar.mo13473f() == JsonToken.NULL) {
            aVar.mo13469j();
            return null;
        }
        try {
            return new Date(this.f23405b.parse(aVar.mo13471h()).getTime());
        } catch (ParseException e) {
            throw new JsonSyntaxException(e);
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public synchronized void mo9776a(JsonWriter cVar, Date date) throws IOException {
        cVar.mo13439b(date == null ? null : this.f23405b.format((java.util.Date) date));
    }
}
