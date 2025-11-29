package com.hex.wanshiwu.v2.nidongde.p358kh.api;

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

/* renamed from: com.hex.wanshiwu.v2.nidongde.kh.api.KHRequestBodyCovert */
/* loaded from: classes2.dex */
public final class KHRequestBodyCovert<T> implements Converter<T, RequestBody> {

    /* renamed from: a */
    public static final MediaType f30005a = MediaType.m3232a("application/json; charset=UTF-8");

    /* renamed from: b */
    public static final Charset f30006b = Charset.forName("UTF-8");

    /* renamed from: c */
    public final Gson f30007c;

    /* renamed from: d */
    public final TypeAdapter<T> f30008d;

    public KHRequestBodyCovert(Gson gson, TypeAdapter<T> typeAdapter) {
        this.f30007c = gson;
        this.f30008d = typeAdapter;
    }

    @Override // retrofit2.Converter
    /* renamed from: convert  reason: avoid collision after fix types in other method */
    public RequestBody convert2(T t) throws IOException {
        Buffer buffer = new Buffer();
        JsonWriter a = this.f30007c.m15439a((Writer) new OutputStreamWriter(buffer.m2538d(), f30006b));
        this.f30008d.mo15233a(a, t);
        a.close();
        return RequestBody.m3143a(f30005a, buffer.m2536e());
    }
}
