package com.hex.wanshiwu.v2.nidongde.ningmeng.api;

import com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.request.NMAutoRegisterModel;
import com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.request.NMCommonRequestPageModel;
import com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.request.NMRequestChannelVideosModel;
import com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.request.NMRequestVideoByLabel;
import com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.request.NMSearchRequestPageModel;
import com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.response.NMAutoRegisterResponse;
import com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.response.NMResponse;
import com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.response.NingMengChannel;
import com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.response.NingMengLabel;
import com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.response.NingMengStyle;
import com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.response.NingMengVideo;
import io.reactivex.Single;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyJVM;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Retrofit;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Url;

/* compiled from: NingMengApi.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.ningmeng.api.NingMengApi */
/* loaded from: classes2.dex */
public interface NingMengApi {
    @NotNull

    /* renamed from: a */
    public static final Companion f31044a = Companion.f31045a;

    /* compiled from: NingMengApi.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.ningmeng.api.NingMengApi$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        @Nullable

        /* renamed from: c */
        public static NingMengApi f31047c;

        /* renamed from: b */
        public static final /* synthetic */ KProperty<Object>[] f31046b = {Reflection.m3902a(new PropertyReference1Impl(Reflection.m3910a(Companion.class), "retrofitBuilder", "getRetrofitBuilder()Lretrofit2/Retrofit$Builder;"))};

        /* renamed from: a */
        public static final /* synthetic */ Companion f31045a = new Companion();
        @NotNull

        /* renamed from: d */
        public static final Lazy<Retrofit.Builder> f31048d = LazyJVM.m4423a(NingMengApi$Companion$retrofitBuilder$2.f31049b);

        @Nullable
        /* renamed from: a */
        public final NingMengApi m11818a() {
            return f31047c;
        }

        /* renamed from: b */
        public final Retrofit.Builder m11816b() {
            Retrofit.Builder value = f31048d.getValue();
            Intrinsics.m3926b(value, "<get-retrofitBuilder>(...)");
            return value;
        }

        /* renamed from: a */
        public final void m11817a(@NotNull String baseUrl) {
            Intrinsics.m3923c(baseUrl, "baseUrl");
            f31047c = (NingMengApi) m11816b().m156a(baseUrl).m157a().m167a(NingMengApi.class);
        }
    }

    @GET("/videosite/video-channel/get/all")
    @NotNull
    /* renamed from: a */
    Single<NMResponse<List<NingMengChannel>>> m11826a();

    @POST("/videosite/user/visitor/auto-register")
    @NotNull
    /* renamed from: a */
    Single<NMResponse<NMAutoRegisterResponse>> m11825a(@Body @NotNull NMAutoRegisterModel nMAutoRegisterModel);

    @POST("/videosite/video-label/get/hot")
    @NotNull
    /* renamed from: a */
    Single<NMResponse<List<NingMengLabel>>> m11824a(@Body @NotNull NMCommonRequestPageModel nMCommonRequestPageModel);

    @POST("/videosite/video/get/channel-video")
    @NotNull
    /* renamed from: a */
    Single<NMResponse<List<NingMengVideo>>> m11823a(@Body @NotNull NMRequestChannelVideosModel nMRequestChannelVideosModel);

    @POST("/videosite/video/get/find-by-label")
    @NotNull
    /* renamed from: a */
    Single<NMResponse<List<NingMengVideo>>> m11822a(@Body @NotNull NMRequestVideoByLabel nMRequestVideoByLabel);

    @POST("/videosite/video/get/search")
    @NotNull
    /* renamed from: a */
    Single<NMResponse<List<NingMengVideo>>> m11821a(@Body @NotNull NMSearchRequestPageModel nMSearchRequestPageModel);

    @POST
    @NotNull
    /* renamed from: a */
    Single<NMResponse<List<NingMengVideo>>> m11820a(@Url @NotNull String str, @Body @NotNull NMCommonRequestPageModel nMCommonRequestPageModel);

    @GET("/videosite/video-label/get/all")
    @NotNull
    /* renamed from: b */
    Single<NMResponse<List<NingMengStyle>>> m11819b();
}
