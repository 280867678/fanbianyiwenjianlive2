package com.hex.wanshiwu.v2.nidongde.p358kh.api;

import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.hex.wanshiwu.v2.nidongde.p358kh.util.KHApiDecrypt;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Converter;
import retrofit2.Retrofit;

/* renamed from: com.hex.wanshiwu.v2.nidongde.kh.api.KHCovertFactory */
/* loaded from: classes2.dex */
public final class KHCovertFactory extends Converter.Factory {

    /* renamed from: a */
    public final Gson f29998a;

    /* renamed from: com.hex.wanshiwu.v2.nidongde.kh.api.KHCovertFactory$KHResponseBodyCovert */
    /* loaded from: classes2.dex */
    static final class KHResponseBodyCovert<T> implements Converter<ResponseBody, T> {

        /* renamed from: a */
        public final Gson f29999a;

        /* renamed from: b */
        public final TypeAdapter<T> f30000b;

        public KHResponseBodyCovert(Gson gson, TypeAdapter<T> typeAdapter) {
            this.f29999a = gson;
            this.f30000b = typeAdapter;
        }

        /* renamed from: a */
        public T convert(ResponseBody responseBody) throws IOException {
            JsonReader a = this.f29999a.m15441a((Reader) new StringReader(KHApiDecrypt.m13085a(responseBody.m3096h())));
            try {
                T a2 = this.f30000b.mo15235a(a);
                if (a.mo15209aa() == JsonToken.END_DOCUMENT) {
                    return a2;
                }
                throw new JsonIOException("JSON document was not fully consumed.");
            } finally {
                responseBody.close();
            }
        }
    }

    public KHCovertFactory(Gson gson) {
        this.f29998a = gson;
    }

    /* renamed from: a */
    public static KHCovertFactory m13262a() {
        return m13261a(new Gson());
    }

    /* renamed from: a */
    public static KHCovertFactory m13261a(Gson gson) {
        if (gson != null) {
            return new KHCovertFactory(gson);
        }
        throw new NullPointerException("gson == null");
    }

    @Override // retrofit2.Converter.Factory
    /* renamed from: a */
    public Converter<ResponseBody, ?> mo108a(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        return new KHResponseBodyCovert(this.f29998a, this.f29998a.m15443a((TypeToken) TypeToken.get(type)));
    }

    @Override // retrofit2.Converter.Factory
    /* renamed from: a */
    public Converter<?, RequestBody> mo107a(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, Retrofit retrofit) {
        return new KHRequestBodyCovert(this.f29998a, this.f29998a.m15443a((TypeToken) TypeToken.get(type)));
    }
}
