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
import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* renamed from: com.google.gson.internal.a.k */
/* loaded from: classes.dex */
public final class TimeTypeAdapter extends TypeAdapter<Time> {

    /* renamed from: a */
    public static final TypeAdapterFactory f23406a = new TypeAdapterFactory() { // from class: com.google.gson.internal.a.k.1
        @Override // com.google.gson.TypeAdapterFactory
        /* renamed from: a */
        public <T> TypeAdapter<T> mo13421a(Gson eVar, TypeToken<T> aVar) {
            if (aVar.m13879a() == Time.class) {
                return new TimeTypeAdapter();
            }
            return null;
        }
    };

    /* renamed from: b */
    private final DateFormat f23407b = new SimpleDateFormat("hh:mm:ss a");

    /* renamed from: a */
    public synchronized Time mo9774b(JsonReader aVar) throws IOException {
        if (aVar.mo13473f() == JsonToken.NULL) {
            aVar.mo13469j();
            return null;
        }
        try {
            return new Time(this.f23407b.parse(aVar.mo13471h()).getTime());
        } catch (ParseException e) {
            throw new JsonSyntaxException(e);
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public synchronized void mo9776a(JsonWriter cVar, Time time) throws IOException {
        cVar.mo13439b(time == null ? null : this.f23407b.format((Date) time));
    }
}
