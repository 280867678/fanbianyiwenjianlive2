package com.fanchen.imovie.retrofit.coverter;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.Charset;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.Buffer;
import retrofit2.Converter;

/* loaded from: classes.dex */
public class GsonRequestConverter<T> implements Converter<T, RequestBody> {

    /* renamed from: a */
    public static final MediaType f12848a = MediaType.m3229b("application/json; charset=UTF-8");

    /* renamed from: b */
    public static final Charset f12849b = Charset.forName("UTF-8");

    /* renamed from: c */
    public final Gson f12850c;

    /* renamed from: d */
    public final TypeAdapter<T> f12851d;

    public GsonRequestConverter(Gson gson, TypeAdapter<T> typeAdapter) {
        this.f12850c = gson;
        this.f12851d = typeAdapter;
    }

    @Override // retrofit2.Converter
    /* renamed from: convert  reason: avoid collision after fix types in other method */
    public RequestBody convert2(T t) throws IOException {
        Buffer buffer = new Buffer();
        JsonWriter a = this.f12850c.m15439a((Writer) new OutputStreamWriter(buffer.m2538d(), f12849b));
        this.f12851d.mo15233a(a, t);
        a.close();
        return RequestBody.m3143a(f12848a, buffer.m2536e());
    }
}
