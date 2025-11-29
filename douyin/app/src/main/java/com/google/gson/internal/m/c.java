package com.google.gson.internal.m;

import com.google.gson.JsonSyntaxException;
import com.google.gson.e;
import com.google.gson.internal.f;
import com.google.gson.internal.i;
import com.google.gson.s;
import com.google.gson.stream.JsonToken;
import com.google.gson.t;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* compiled from: DateTypeAdapter.java */
/* loaded from: classes.dex */
public final class c extends s<Date> {

    /* renamed from: b  reason: collision with root package name */
    public static final t f7245b = new a();

    /* renamed from: a  reason: collision with root package name */
    private final List<DateFormat> f7246a = new ArrayList();

    /* compiled from: DateTypeAdapter.java */
    /* loaded from: classes.dex */
    static class a implements t {
        a() {
        }

        @Override // com.google.gson.t
        public <T> s<T> a(e eVar, com.google.gson.u.a<T> aVar) {
            if (aVar.a() == Date.class) {
                return new c();
            }
            return null;
        }
    }

    public c() {
        this.f7246a.add(DateFormat.getDateTimeInstance(2, 2, Locale.US));
        if (!Locale.getDefault().equals(Locale.US)) {
            this.f7246a.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (f.c()) {
            this.f7246a.add(i.a(2, 2));
        }
    }

    private synchronized Date b(String str) {
        for (DateFormat dateFormat : this.f7246a) {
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

    @Override // com.google.gson.s
    public Date a(com.google.gson.stream.a aVar) throws IOException {
        if (aVar.f0() != JsonToken.NULL) {
            return b(aVar.e0());
        }
        aVar.d0();
        return null;
    }

    public synchronized void a(com.google.gson.stream.c cVar, Date date) throws IOException {
        if (date == null) {
            cVar.X();
        } else {
            cVar.h(this.f7246a.get(0).format(date));
        }
    }
}
