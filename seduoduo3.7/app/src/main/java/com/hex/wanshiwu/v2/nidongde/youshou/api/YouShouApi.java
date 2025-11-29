package com.hex.wanshiwu.v2.nidongde.youshou.api;

import com.hex.wanshiwu.v2.nidongde.youshou.api.model.response.YouShouReMenData;
import com.hex.wanshiwu.v2.nidongde.youshou.api.model.response.YouShouResponse;
import com.hex.wanshiwu.v2.nidongde.youshou.api.model.response.YouShouTuiJian;
import com.hex.wanshiwu.v2.nidongde.youshou.api.model.response.YouShouTuiJianVideoBlock;
import com.hex.wanshiwu.v2.nidongde.youshou.api.model.response.YouShouVideo;
import com.hex.wanshiwu.v2.nidongde.youshou.util.YouShouGenerateRequestTokenUtil;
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
import retrofit2.http.GET;
import retrofit2.http.Query;

/* compiled from: YouShouApi.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.youshou.api.YouShouApi */
/* loaded from: classes2.dex */
public interface YouShouApi {
    @NotNull

    /* renamed from: a */
    public static final Companion f32072a = Companion.f32073a;

    /* compiled from: YouShouApi.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.youshou.api.YouShouApi$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        @Nullable

        /* renamed from: c */
        public static YouShouApi f32075c;

        /* renamed from: b */
        public static final /* synthetic */ KProperty<Object>[] f32074b = {Reflection.m3902a(new PropertyReference1Impl(Reflection.m3910a(Companion.class), "retrofitBuilder", "getRetrofitBuilder()Lretrofit2/Retrofit$Builder;"))};

        /* renamed from: a */
        public static final /* synthetic */ Companion f32073a = new Companion();
        @NotNull

        /* renamed from: d */
        public static final Lazy<Retrofit.Builder> f32076d = LazyJVM.m4423a(YouShouApi$Companion$retrofitBuilder$2.f32077b);

        @Nullable
        /* renamed from: a */
        public final YouShouApi m9531a() {
            return f32075c;
        }

        /* renamed from: b */
        public final Retrofit.Builder m9529b() {
            Retrofit.Builder value = f32076d.getValue();
            Intrinsics.m3926b(value, "<get-retrofitBuilder>(...)");
            return value;
        }

        /* renamed from: a */
        public final void m9530a(@NotNull String baseUrl) {
            Intrinsics.m3923c(baseUrl, "baseUrl");
            f32075c = (YouShouApi) m9529b().m156a(baseUrl).m157a().m167a(YouShouApi.class);
        }
    }

    @GET("/video-data/video-home")
    @NotNull
    /* renamed from: a */
    Single<YouShouResponse<YouShouTuiJian>> m9536a(@NotNull @Query("token") String str);

    @GET("/video-data/special-list")
    @NotNull
    /* renamed from: a */
    Single<YouShouResponse<YouShouReMenData>> m9535a(@NotNull @Query("token") String str, @Query("page") int i, @Query("row") int i2);

    @GET("/video-data/rank-video")
    @NotNull
    /* renamed from: a */
    Single<YouShouResponse<YouShouTuiJianVideoBlock>> m9534a(@NotNull @Query("token") String str, @Query("page") int i, @Query("row") int i2, @Query("type") int i3, @Query("tid") int i4);

    @GET("/video-data/search-video")
    @NotNull
    /* renamed from: a */
    Single<YouShouResponse<YouShouTuiJianVideoBlock>> m9533a(@NotNull @Query("token") String str, @Query("page") int i, @Query("row") int i2, @NotNull @Query("search") String str2);

    @GET("/video-data/like-list")
    @NotNull
    /* renamed from: a */
    Single<YouShouResponse<List<YouShouVideo>>> m9532a(@NotNull @Query("token") String str, @NotNull @Query("name") String str2);

    /* compiled from: YouShouApi.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.youshou.api.YouShouApi$DefaultImpls */
    /* loaded from: classes2.dex */
    public static final class DefaultImpls {
        /* renamed from: a */
        public static /* synthetic */ Single m9525a(YouShouApi youShouApi, String str, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    str = YouShouGenerateRequestTokenUtil.m9446b();
                    Intrinsics.m3926b(str, "generateRequestToken()");
                }
                return youShouApi.m9536a(str);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchTuiJian");
        }

        /* renamed from: a */
        public static /* synthetic */ Single m9528a(YouShouApi youShouApi, String str, int i, int i2, int i3, int i4, int i5, Object obj) {
            if (obj == null) {
                if ((i5 & 1) != 0) {
                    str = YouShouGenerateRequestTokenUtil.m9446b();
                    Intrinsics.m3926b(str, "generateRequestToken()");
                }
                return youShouApi.m9534a(str, i, (i5 & 4) != 0 ? 10 : i2, i3, i4);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchRankVideos");
        }

        /* renamed from: a */
        public static /* synthetic */ Single m9527a(YouShouApi youShouApi, String str, int i, int i2, int i3, Object obj) {
            if (obj == null) {
                if ((i3 & 1) != 0) {
                    str = YouShouGenerateRequestTokenUtil.m9446b();
                    Intrinsics.m3926b(str, "generateRequestToken()");
                }
                if ((i3 & 4) != 0) {
                    i2 = 10;
                }
                return youShouApi.m9535a(str, i, i2);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchReMen");
        }

        /* renamed from: a */
        public static /* synthetic */ Single m9526a(YouShouApi youShouApi, String str, int i, int i2, String str2, int i3, Object obj) {
            if (obj == null) {
                if ((i3 & 1) != 0) {
                    str = YouShouGenerateRequestTokenUtil.m9446b();
                    Intrinsics.m3926b(str, "generateRequestToken()");
                }
                if ((i3 & 4) != 0) {
                    i2 = 10;
                }
                return youShouApi.m9533a(str, i, i2, str2);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: search");
        }

        /* renamed from: a */
        public static /* synthetic */ Single m9524a(YouShouApi youShouApi, String str, String str2, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    str = YouShouGenerateRequestTokenUtil.m9446b();
                    Intrinsics.m3926b(str, "generateRequestToken()");
                }
                if ((i & 2) != 0) {
                    str2 = "";
                }
                return youShouApi.m9532a(str, str2);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchRandomLike");
        }
    }
}
