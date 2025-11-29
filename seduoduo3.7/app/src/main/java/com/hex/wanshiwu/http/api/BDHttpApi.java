package com.hex.wanshiwu.http.api;

import android.os.Build;
import com.fanchen.imovie.util.DeviceUtil;
import com.google.gson.JsonObject;
import com.hex.entity.AgentLastver;
import com.hex.entity.Banner;
import com.hex.entity.PayMake;
import com.hex.entity.PayParamList;
import com.hex.entity.PayQuery;
import com.hex.entity.UserLogin;
import com.hex.entity.Videosource;
import com.hex.wanshiwu.http.Result;
import com.hex.wanshiwu.http.RetrofitClient;
import com.hex.wanshiwu.http.RetrofitResultObserver;
import com.hex.wanshiwu.http.RxSchedulers;
import com.hex.wanshiwu.v2.model.p352ad.ADConfig;
import com.hex.wanshiwu.v2.password.model.ResetPasswordResponse;
import com.hex.wanshiwu.v2.splash.model.SplashConfig;
import com.hex.wanshiwu.util.MD5;
import com.hex.wanshiwu.util.RouterUtil;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import java.util.List;

/* loaded from: classes2.dex */
public class BDHttpApi {
    /* renamed from: a */
    public static void m14816a(RetrofitResultObserver<List<Banner>> retrofitResultObserver, String str) {
        Observable<Result<List<Banner>>> a = RetrofitClient.m14846a().m14838a(str);
        ObservableTransformer<? super Result<List<Banner>>, ? extends R> observableTransformer = RxSchedulers.f28661a;
        RxSchedulers.m14841a(observableTransformer);
        a.m5704a(observableTransformer).mo4970a(retrofitResultObserver);
    }

    /* renamed from: b */
    public static void m14813b(RetrofitResultObserver<List<Banner>> retrofitResultObserver, JsonObject jsonObject) {
        Observable<Result<List<Banner>>> d = RetrofitClient.m14846a().m14829d(jsonObject);
        ObservableTransformer<? super Result<List<Banner>>, ? extends R> observableTransformer = RxSchedulers.f28661a;
        RxSchedulers.m14841a(observableTransformer);
        d.m5704a(observableTransformer).mo4970a(retrofitResultObserver);
    }

    /* renamed from: c */
    public static void m14810c(RetrofitResultObserver<Videosource> retrofitResultObserver, JsonObject jsonObject) {
        Observable<Result<Videosource>> e = RetrofitClient.m14846a().m14826e(jsonObject);
        ObservableTransformer<? super Result<Videosource>, ? extends R> observableTransformer = RxSchedulers.f28661a;
        RxSchedulers.m14841a(observableTransformer);
        e.m5704a(observableTransformer).mo4970a(retrofitResultObserver);
    }

    /* renamed from: d */
    public static void m14808d(RetrofitResultObserver<SplashConfig> retrofitResultObserver) {
        String str = RouterUtil.f28737a;
        String a = DeviceUtil.m31529a();
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        String lowerCase = MD5.m14692a(str + a + currentTimeMillis + "*%^%^%@#$#4//").toLowerCase();
        JsonObject jsonObject = new JsonObject();
        jsonObject.m15404a("agentid", str);
        jsonObject.m15404a("devno", a);
        jsonObject.m15405a("timestamp", Long.valueOf(currentTimeMillis));
        jsonObject.m15404a("check", lowerCase);
        Observable<Result<SplashConfig>> f = RetrofitClient.m14846a().m14824f(jsonObject);
        ObservableTransformer<? super Result<SplashConfig>, ? extends R> observableTransformer = RxSchedulers.f28661a;
        RxSchedulers.m14841a(observableTransformer);
        f.m5704a(observableTransformer).mo4970a(retrofitResultObserver);
    }

    /* renamed from: a */
    public static void m14815a(RetrofitResultObserver<ResetPasswordResponse> retrofitResultObserver, String str, String str2) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.m15405a("userid", Integer.valueOf(RouterUtil.f28741e.userid));
        jsonObject.m15404a("old_pwd", str);
        jsonObject.m15404a("new_pwd", str2);
        AppApi a = RetrofitClient.m14846a();
        UserLogin userLogin = RouterUtil.f28741e;
        int i = userLogin.userid;
        String str3 = userLogin.token;
        Observable<Result<ResetPasswordResponse>> c = a.m14831c(jsonObject, i, str3, str3);
        ObservableTransformer<? super Result<ResetPasswordResponse>, ? extends R> observableTransformer = RxSchedulers.f28661a;
        RxSchedulers.m14841a(observableTransformer);
        c.m5704a(observableTransformer).mo4970a(retrofitResultObserver);
    }

    /* renamed from: b */
    public static void m14812b(RetrofitResultObserver<PayMake> retrofitResultObserver, JsonObject jsonObject, int i, String str) {
        Observable<Result<PayMake>> a = RetrofitClient.m14846a().m14839a(jsonObject, i, str, str);
        ObservableTransformer<? super Result<PayMake>, ? extends R> observableTransformer = RxSchedulers.f28661a;
        RxSchedulers.m14841a(observableTransformer);
        a.m5704a(observableTransformer).mo4970a(retrofitResultObserver);
    }

    /* renamed from: c */
    public static void m14809c(RetrofitResultObserver<PayParamList> retrofitResultObserver, JsonObject jsonObject, int i, String str) {
        Observable<Result<PayParamList>> b = RetrofitClient.m14846a().m14834b(jsonObject, i, str, str);
        ObservableTransformer<? super Result<PayParamList>, ? extends R> observableTransformer = RxSchedulers.f28661a;
        RxSchedulers.m14841a(observableTransformer);
        b.m5704a(observableTransformer).mo4970a(retrofitResultObserver);
    }

    /* renamed from: b */
    public static void m14814b(RetrofitResultObserver<List<String>> retrofitResultObserver) {
        String str = RouterUtil.f28737a;
        String a = DeviceUtil.m31529a();
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        String lowerCase = MD5.m14692a(str + a + currentTimeMillis + "*%^%^%@#$#4//").toLowerCase();
        JsonObject jsonObject = new JsonObject();
        jsonObject.m15404a("agentid", str);
        jsonObject.m15404a("devno", a);
        jsonObject.m15405a("timestamp", Long.valueOf(currentTimeMillis));
        jsonObject.m15404a("check", lowerCase);
        Observable<Result<List<String>>> g = RetrofitClient.m14846a().m14822g(jsonObject);
        ObservableTransformer<? super Result<List<String>>, ? extends R> observableTransformer = RxSchedulers.f28661a;
        RxSchedulers.m14841a(observableTransformer);
        g.m5704a(observableTransformer).mo4970a(retrofitResultObserver);
    }

    /* renamed from: c */
    public static void m14811c(RetrofitResultObserver<List<String>> retrofitResultObserver) {
        String str = RouterUtil.f28737a;
        String a = DeviceUtil.m31529a();
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        String lowerCase = MD5.m14692a(str + a + currentTimeMillis + "*%^%^%@#$#4//").toLowerCase();
        JsonObject jsonObject = new JsonObject();
        jsonObject.m15404a("agentid", str);
        jsonObject.m15404a("devno", a);
        jsonObject.m15405a("timestamp", Long.valueOf(currentTimeMillis));
        jsonObject.m15404a("check", lowerCase);
        Observable<Result<List<String>>> b = RetrofitClient.m14846a().m14835b(jsonObject);
        ObservableTransformer<? super Result<List<String>>, ? extends R> observableTransformer = RxSchedulers.f28661a;
        RxSchedulers.m14841a(observableTransformer);
        b.m5704a(observableTransformer).mo4970a(retrofitResultObserver);
    }

    /* renamed from: a */
    public static void m14818a(RetrofitResultObserver<AgentLastver> retrofitResultObserver, JsonObject jsonObject) {
        Observable<Result<AgentLastver>> a = RetrofitClient.m14846a().m14840a(jsonObject);
        ObservableTransformer<? super Result<AgentLastver>, ? extends R> observableTransformer = RxSchedulers.f28661a;
        RxSchedulers.m14841a(observableTransformer);
        a.m5704a(observableTransformer).mo4970a(retrofitResultObserver);
    }

    /* renamed from: a */
    public static void m14817a(RetrofitResultObserver<PayQuery> retrofitResultObserver, JsonObject jsonObject, int i, String str) {
        Observable<Result<PayQuery>> d = RetrofitClient.m14846a().m14828d(jsonObject, i, str, str);
        ObservableTransformer<? super Result<PayQuery>, ? extends R> observableTransformer = RxSchedulers.f28661a;
        RxSchedulers.m14841a(observableTransformer);
        d.m5704a(observableTransformer).mo4970a(retrofitResultObserver);
    }

    /* renamed from: a */
    public static void m14819a(RetrofitResultObserver<List<ADConfig>> retrofitResultObserver) {
        String str = RouterUtil.f28737a;
        String a = Build.VERSION.SDK_INT >= 26 ? DeviceUtil.m31529a() : "";
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        String lowerCase = MD5.m14692a(str + a + currentTimeMillis + "*%^%^%@#$#4//").toLowerCase();
        JsonObject jsonObject = new JsonObject();
        jsonObject.m15404a("agentid", str);
        jsonObject.m15404a("devno", a);
        jsonObject.m15405a("timestamp", Long.valueOf(currentTimeMillis));
        jsonObject.m15404a("check", lowerCase);
        Observable<Result<List<ADConfig>>> c = RetrofitClient.m14846a().m14832c(jsonObject);
        ObservableTransformer<? super Result<List<ADConfig>>, ? extends R> observableTransformer = RxSchedulers.f28661a;
        RxSchedulers.m14841a(observableTransformer);
        c.m5704a(observableTransformer).mo4970a(retrofitResultObserver);
    }
}
