package com.hex.wanshiwu.http;

import com.fanchen.imovie.AbstractMovieApplication;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.hex.wanshiwu.http.api.AppApi;
import com.hex.wanshiwu.v2.core.net.DefaultUserAgentInterceptor;
import com.hex.wanshiwu.v2.core.net.IgnoreSSLSocketClient;
import com.hex.wanshiwu.v2.nidongde.engine.lutube.LutubeInterceptor;
import com.hex.wanshiwu.v2.repository.SPRepo;
import java.lang.reflect.Type;
import java.util.concurrent.TimeUnit;
import okhttp3.Cache;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;

/* loaded from: classes2.dex */
public class RetrofitClient {

    /* renamed from: a */
    public static OkHttpClient f28656a;

    /* renamed from: b */
    public static AppApi f28657b;

    /* renamed from: c */
    public static GsonBuilder f28658c = new GsonBuilder().m15416c().m15420a("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'").m15417b();

    /* loaded from: classes2.dex */
    public static class Deserializer<T> implements JsonDeserializer<Result<T>> {
        @Override // com.google.gson.JsonDeserializer
        /* renamed from: a */
        public Result<T> mo14845a(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            return (Result) new Gson().m15447a(jsonElement, type);
        }
    }

    static {
        f28656a = new OkHttpClient();
        f28658c.m15418a(Result.class, new Deserializer());
        OkHttpClient.Builder a = new OkHttpClient().m3195r().m3181c(25L, TimeUnit.SECONDS).m3182b(25L, TimeUnit.SECONDS).m3180d(25L, TimeUnit.SECONDS).m3183a(true).m3185a(new Cache(AbstractMovieApplication.getAppContext().getCacheDir(), 10485760L)).m3186a(IgnoreSSLSocketClient.m14516a());
        HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor(new HttpLoggingInterceptor.Logger() { // from class: com.hex.wanshiwu.http.RetrofitClient.1
            @Override // okhttp3.logging.HttpLoggingInterceptor.Logger
            /* renamed from: a */
            public void mo2567a(String str) {
            }
        });
        httpLoggingInterceptor.m2569a(HttpLoggingInterceptor.Level.BODY);
        a.m3184a(new LutubeInterceptor());
        a.m3184a(new DefaultUserAgentInterceptor());
        a.m3184a(httpLoggingInterceptor).m3188a();
        f28656a = a.m3188a();
    }

    /* renamed from: a */
    public static AppApi m14846a() {
        if (f28657b == null) {
            synchronized (RetrofitClient.class) {
                f28657b = (AppApi) new Retrofit.Builder().m156a(SPRepo.m9034S().m9013e()).m153a(f28656a).m151a(GsonConverterFactory.m109a(f28658c.m15421a())).m152a(RxJava2CallAdapterFactory.m112a()).m157a().m167a(AppApi.class);
            }
        }
        return f28657b;
    }
}
