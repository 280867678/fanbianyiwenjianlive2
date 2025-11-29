package com.fanchen.imovie.retrofit.coverter;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;

/* loaded from: classes.dex */
public class GsonResponseConverter extends StringResponseConverter {

    /* renamed from: b */
    public final Gson f12852b;

    /* renamed from: c */
    public final TypeAdapter<?> f12853c;

    public GsonResponseConverter(Gson gson, TypeAdapter<?> typeAdapter) {
        this.f12852b = gson;
        this.f12853c = typeAdapter;
    }

    @Override // com.fanchen.imovie.retrofit.coverter.StringResponseConverter
    /* renamed from: a */
    public Object mo31540a(String str) throws IOException {
        StringReader stringReader = new StringReader(str);
        try {
            return this.f12853c.mo15235a(this.f12852b.m15441a((Reader) stringReader));
        } finally {
            stringReader.close();
        }
    }
}
