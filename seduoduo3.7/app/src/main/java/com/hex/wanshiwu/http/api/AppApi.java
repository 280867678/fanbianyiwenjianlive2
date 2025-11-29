package com.hex.wanshiwu.http.api;

import com.google.gson.JsonObject;
import com.hex.entity.AgentLastver;
import com.hex.entity.Banner;
import com.hex.entity.PayMake;
import com.hex.entity.PayParamList;
import com.hex.entity.PayQuery;
import com.hex.entity.Videosource;
import com.hex.wanshiwu.http.Result;
import com.hex.wanshiwu.v2.model.p352ad.ADConfig;
import com.hex.wanshiwu.v2.password.model.ResetPasswordResponse;
import com.hex.wanshiwu.v2.repository.SPRepo;
import com.hex.wanshiwu.v2.splash.model.SplashConfig;
import io.reactivex.Observable;
import java.util.List;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Query;
import retrofit2.http.Url;

/* loaded from: classes2.dex */
public interface AppApi {

    /* renamed from: a */
    public static final String f28662a = SPRepo.m9034S().m9011f();

    /* renamed from: b */
    public static final String f28663b = SPRepo.m9034S().m9013e();

    @POST("/service/agent/lastver")
    /* renamed from: a */
    Observable<Result<AgentLastver>> m14840a(@Body JsonObject jsonObject);

    @POST("/service/pay/make")
    /* renamed from: a */
    Observable<Result<PayMake>> m14839a(@Body JsonObject jsonObject, @Header("uid") int i, @Header("token") String str, @Header("auth") String str2);

    @POST("/service/agent/advert")
    /* renamed from: a */
    Observable<Result<List<Banner>>> m14838a(@Query("agentid") String str);

    @POST
    /* renamed from: a */
    Observable<ResponseBody> m14837a(@Url String str, @Body JsonObject jsonObject);

    @POST("/v3/service/user/reg")
    /* renamed from: a */
    Call<ResponseBody> m14836a(@Header("ckey") String str, @Body RequestBody requestBody);

    @POST("/service/navigate/domains")
    /* renamed from: b */
    Observable<Result<List<String>>> m14835b(@Body JsonObject jsonObject);

    @POST("/service/pay/param/list")
    /* renamed from: b */
    Observable<Result<PayParamList>> m14834b(@Body JsonObject jsonObject, @Header("uid") int i, @Header("token") String str, @Header("auth") String str2);

    @POST("/v2/service/user/report")
    /* renamed from: b */
    Observable<ResponseBody> m14833b(@Header("ckey") String str, @Body RequestBody requestBody);

    @POST("/service/itemadvert/list")
    /* renamed from: c */
    Observable<Result<List<ADConfig>>> m14832c(@Body JsonObject jsonObject);

    @POST("/service/user/modpwd")
    /* renamed from: c */
    Observable<Result<ResetPasswordResponse>> m14831c(@Body JsonObject jsonObject, @Header("uid") int i, @Header("token") String str, @Header("auth") String str2);

    @POST("/v3/service/gray/apk/list")
    /* renamed from: c */
    Observable<ResponseBody> m14830c(@Header("ckey") String str, @Body RequestBody requestBody);

    @POST("/service/banner/list")
    /* renamed from: d */
    Observable<Result<List<Banner>>> m14829d(@Body JsonObject jsonObject);

    @POST("/service/pay/query")
    /* renamed from: d */
    Observable<Result<PayQuery>> m14828d(@Body JsonObject jsonObject, @Header("uid") int i, @Header("token") String str, @Header("auth") String str2);

    @POST("/v2/service/user/login")
    /* renamed from: d */
    Observable<ResponseBody> m14827d(@Header("ckey") String str, @Body RequestBody requestBody);

    @POST("/service/video/source/list")
    /* renamed from: e */
    Observable<Result<Videosource>> m14826e(@Body JsonObject jsonObject);

    @POST("/v3/service/popad/list")
    /* renamed from: e */
    Observable<ResponseBody> m14825e(@Header("ckey") String str, @Body RequestBody requestBody);

    @POST("/service/splash/list")
    /* renamed from: f */
    Observable<Result<SplashConfig>> m14824f(@Body JsonObject jsonObject);

    @POST("/v2/service/user/login")
    /* renamed from: f */
    Call<ResponseBody> m14823f(@Header("ckey") String str, @Body RequestBody requestBody);

    @POST("/service/domain/list")
    /* renamed from: g */
    Observable<Result<List<String>>> m14822g(@Body JsonObject jsonObject);

    @POST("/v3/service/app/items")
    /* renamed from: g */
    Observable<ResponseBody> m14821g(@Header("ckey") String str, @Body RequestBody requestBody);

    @POST("/v2/service/user/reg")
    /* renamed from: h */
    Observable<ResponseBody> m14820h(@Header("ckey") String str, @Body RequestBody requestBody);
}
