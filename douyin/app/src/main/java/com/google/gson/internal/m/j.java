package com.google.gson.internal.m;

import com.google.gson.JsonSyntaxException;
import com.google.gson.e;
import com.google.gson.s;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.c;
import com.google.gson.t;
import java.io.IOException;
import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

/* compiled from: SqlDateTypeAdapter.java */
/* loaded from: classes.dex */
public final class j extends s<Date> {

    /* renamed from: b  reason: collision with root package name */
    public static final t f7260b = new a();

    /* renamed from: a  reason: collision with root package name */
    private final DateFormat f7261a = new SimpleDateFormat("MMM d, yyyy");

    /* compiled from: SqlDateTypeAdapter.java */
    /* loaded from: classes.dex */
    static class a implements t {
        a() {
        }

        @Override // com.google.gson.t
        public <T> s<T> a(e eVar, com.google.gson.u.a<T> aVar) {
            if (aVar.a() == Date.class) {
                return new j();
            }
            return null;
        }
    }

    @Override // com.google.gson.s
    public synchronized Date a(com.google.gson.stream.a aVar) throws IOException {
        if (aVar.f0() == JsonToken.NULL) {
            aVar.d0();
            return null;
        }
        try {
            return new Date(this.f7261a.parse(aVar.e0()).getTime());
        } catch (ParseException e) {
            throw new JsonSyntaxException(e);
        }
    }

    public synchronized void a(c cVar, Date date) throws IOException {
        cVar.h(date == null ? null : this.f7261a.format((java.util.Date) date));
    }
}
