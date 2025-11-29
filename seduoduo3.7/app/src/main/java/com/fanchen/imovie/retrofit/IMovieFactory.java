package com.fanchen.imovie.retrofit;

import com.fanchen.imovie.annotation.JsoupSource;
import com.fanchen.imovie.annotation.JsoupType;
import com.fanchen.imovie.annotation.MethodType;
import com.fanchen.imovie.annotation.RetrofitType;
import com.fanchen.imovie.retrofit.coverter.BaiduResponseConverter;
import com.fanchen.imovie.retrofit.coverter.GsonRequestConverter;
import com.fanchen.imovie.retrofit.coverter.GsonResponseConverter;
import com.fanchen.imovie.retrofit.coverter.JsoupVideoResponseCoverter;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Converter;
import retrofit2.Retrofit;

/* loaded from: classes.dex */
public class IMovieFactory extends Converter.Factory {
    /* renamed from: a */
    public static IMovieFactory m31549a() {
        return new IMovieFactory();
    }

    /* renamed from: c */
    public Converter<ResponseBody, ?> m31548c(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        if (annotationArr != null) {
            Converter<ResponseBody, ?> converter = null;
            RetrofitType retrofitType = null;
            MethodType methodType = null;
            JsoupType jsoupType = null;
            for (Annotation annotation : annotationArr) {
                if (annotation instanceof RetrofitType) {
                    retrofitType = (RetrofitType) annotation;
                } else if (annotation instanceof MethodType) {
                    methodType = (MethodType) annotation;
                } else if (annotation instanceof JsoupType) {
                    jsoupType = (JsoupType) annotation;
                }
            }
            if (retrofitType != null) {
                JsoupSource isJsoupResponse = retrofitType.isJsoupResponse();
                if (retrofitType.isJsonResponse()) {
                    Gson gson = new Gson();
                    converter = new GsonResponseConverter(gson, gson.m15443a((TypeToken) TypeToken.get(type)));
                } else if (retrofitType.isBaiduResponse()) {
                    Gson gson2 = new Gson();
                    converter = new BaiduResponseConverter(gson2, gson2.m15443a((TypeToken) TypeToken.get(type)));
                } else if (!(methodType == null || jsoupType == null || isJsoupResponse != JsoupSource.TYPE_VIDEO)) {
                    converter = new JsoupVideoResponseCoverter(retrofit, methodType.value(), jsoupType.value());
                }
                if (converter != null) {
                    return converter;
                }
                throw new NullPointerException("RetrofitType  is inexistence");
            }
            throw new NullPointerException("RetrofitType == null");
        }
        throw new NullPointerException("annotations == null");
    }

    @Override // retrofit2.Converter.Factory
    /* renamed from: a */
    public Converter<ResponseBody, ?> mo108a(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        return m31548c(type, annotationArr, retrofit);
    }

    @Override // retrofit2.Converter.Factory
    /* renamed from: a */
    public Converter<?, RequestBody> mo107a(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, Retrofit retrofit) {
        if (annotationArr2 != null) {
            RetrofitType retrofitType = null;
            for (Annotation annotation : annotationArr2) {
                if (annotation instanceof RetrofitType) {
                    retrofitType = (RetrofitType) annotation;
                }
            }
            if (!retrofitType.isJsonRequest()) {
                return super.mo107a(type, annotationArr, annotationArr2, retrofit);
            }
            Gson gson = new Gson();
            return new GsonRequestConverter(gson, gson.m15443a((TypeToken) TypeToken.get(type)));
        }
        throw new NullPointerException("annotations == null");
    }
}
