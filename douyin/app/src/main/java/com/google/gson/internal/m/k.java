package com.google.gson.internal.m;

import com.google.gson.JsonSyntaxException;
import com.google.gson.e;
import com.google.gson.s;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.c;
import com.google.gson.t;
import java.io.IOException;
import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* compiled from: TimeTypeAdapter.java */
/* loaded from: classes.dex */
public final class k extends s<Time> {

    /* renamed from: b  reason: collision with root package name */
    public static final t f7262b = new a();

    /* renamed from: a  reason: collision with root package name */
    private final DateFormat f7263a = new SimpleDateFormat("hh:mm:ss a");

    /* compiled from: TimeTypeAdapter.java */
    /* loaded from: classes.dex */
    static class a implements t {
        a() {
        }

        @Override // com.google.gson.t
        public <T> s<T> a(e eVar, com.google.gson.u.a<T> aVar) {
            if (aVar.a() == Time.class) {
                return new k();
            }
            return null;
        }
    }

    @Override // com.google.gson.s
    public synchronized Time a(com.google.gson.stream.a aVar) throws IOException {
        if (aVar.f0() == JsonToken.NULL) {
            aVar.d0();
            return null;
        }
        try {
            return new Time(this.f7263a.parse(aVar.e0()).getTime());
        } catch (ParseException e) {
            throw new JsonSyntaxException(e);
        }
    }

    public synchronized void a(c cVar, Time time) throws IOException {
        cVar.h(time == null ? null : this.f7263a.format((Date) time));
    }
}
