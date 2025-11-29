package com.hex.wanshiwu.v2.nidongde.maomi.api;

import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.hex.wanshiwu.v2.nidongde.engine.maomi.MaoMi;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import okhttp3.ResponseBody;
import retrofit2.Converter;

/* renamed from: com.hex.wanshiwu.v2.nidongde.maomi.api.MMResponseBodyCovert */
/* loaded from: classes2.dex */
public final class MMResponseBodyCovert<T> implements Converter<ResponseBody, T> {

    /* renamed from: a */
    public final Gson f30977a;

    /* renamed from: b */
    public final TypeAdapter<T> f30978b;

    public MMResponseBodyCovert(Gson gson, TypeAdapter<T> typeAdapter) {
        this.f30977a = gson;
        this.f30978b = typeAdapter;
    }

    /* renamed from: a */
    public T convert(ResponseBody responseBody) throws IOException {
        JsonReader a = this.f30977a.m15441a((Reader) new StringReader(MaoMi.m13760a(responseBody.m3096h())));
        try {
            T a2 = this.f30978b.mo15235a(a);
            if (a.mo15209aa() == JsonToken.END_DOCUMENT) {
                return a2;
            }
            throw new JsonIOException("JSON document was not fully consumed.");
        } finally {
            responseBody.close();
        }
    }
}
