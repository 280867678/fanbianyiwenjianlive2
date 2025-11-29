package com.hex.wanshiwu.v2.nidongde.maomi.api;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.ResponseBody;
import retrofit2.Converter;
import retrofit2.Retrofit;

/* renamed from: com.hex.wanshiwu.v2.nidongde.maomi.api.MMCovertFactory */
/* loaded from: classes2.dex */
public final class MMCovertFactory extends Converter.Factory {

    /* renamed from: a */
    public final Gson f30976a;

    public MMCovertFactory(Gson gson) {
        this.f30976a = gson;
    }

    /* renamed from: a */
    public static MMCovertFactory m11955a() {
        return m11954a(new Gson());
    }

    /* renamed from: a */
    public static MMCovertFactory m11954a(Gson gson) {
        if (gson != null) {
            return new MMCovertFactory(gson);
        }
        throw new NullPointerException("gson == null");
    }

    @Override // retrofit2.Converter.Factory
    /* renamed from: a */
    public Converter<ResponseBody, ?> mo108a(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        return new MMResponseBodyCovert(this.f30976a, this.f30976a.m15443a((TypeToken) TypeToken.get(type)));
    }
}
