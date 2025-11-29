package com.google.gson.internal.p240a;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.p239a.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* renamed from: com.google.gson.internal.a.k */
/* loaded from: classes2.dex */
public final class TimeTypeAdapter extends TypeAdapter<Time> {

    /* renamed from: a */
    public static final TypeAdapterFactory f25432a = new TypeAdapterFactory() { // from class: com.google.gson.internal.a.k.1
        @Override // com.google.gson.TypeAdapterFactory
        /* renamed from: a */
        public <T> TypeAdapter<T> mo16006a(Gson eVar, TypeToken<T> aVar) {
            if (aVar.m16464a() == Time.class) {
                return new TimeTypeAdapter();
            }
            return null;
        }
    };

    /* renamed from: b */
    private final DateFormat f25433b = new SimpleDateFormat("hh:mm:ss a");

    /* renamed from: a */
    public synchronized Time mo12164b(JsonReader aVar) throws IOException {
        if (aVar.mo16058f() == JsonToken.NULL) {
            aVar.mo16054j();
            return null;
        }
        try {
            return new Time(this.f25433b.parse(aVar.mo16056h()).getTime());
        } catch (ParseException e) {
            throw new JsonSyntaxException(e);
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public synchronized void mo12166a(JsonWriter cVar, Time time) throws IOException {
        cVar.mo16024b(time == null ? null : this.f25433b.format((Date) time));
    }
}
