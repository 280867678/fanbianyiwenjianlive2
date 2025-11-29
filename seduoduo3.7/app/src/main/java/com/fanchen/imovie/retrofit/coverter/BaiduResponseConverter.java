package com.fanchen.imovie.retrofit.coverter;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;

/* loaded from: classes.dex */
public class BaiduResponseConverter extends StringResponseConverter {

    /* renamed from: b */
    public final Gson f12846b;

    /* renamed from: c */
    public final TypeAdapter<?> f12847c;

    public BaiduResponseConverter(Gson gson, TypeAdapter<?> typeAdapter) {
        this.f12846b = gson;
        this.f12847c = typeAdapter;
    }

    @Override // com.fanchen.imovie.retrofit.coverter.StringResponseConverter
    /* renamed from: a */
    public Object mo31540a(String str) throws IOException {
        if (str.length() > 20) {
            str = str.substring(17, str.length() - 2);
        }
        StringReader stringReader = new StringReader(str);
        try {
            return this.f12847c.mo15235a(this.f12846b.m15441a((Reader) stringReader));
        } finally {
            stringReader.close();
        }
    }

    @Override // com.fanchen.imovie.retrofit.coverter.StringResponseConverter
    /* renamed from: a */
    public String mo31541a() {
        return "GBK";
    }
}
