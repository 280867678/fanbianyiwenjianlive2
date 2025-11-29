package com.hex.wanshiwu.v2.nidongde.xiaozhu.api;

import com.hex.wanshiwu.v2.nidongde.xiaozhu.api.model.XiaoZhuChannelContentResponse;
import com.hex.wanshiwu.v2.nidongde.xiaozhu.api.model.XiaoZhuChannelsResponse;
import com.hex.wanshiwu.v2.nidongde.xiaozhu.api.model.XiaoZhuGroupContentResponse;
import com.hex.wanshiwu.v2.nidongde.xiaozhu.api.model.XiaoZhuGroupsResponse;
import io.reactivex.Observable;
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
import retrofit2.http.Path;
import retrofit2.http.Query;

/* compiled from: XiaoZhuApi.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiaozhu.api.XiaoZhuApi */
/* loaded from: classes2.dex */
public interface XiaoZhuApi {
    @NotNull

    /* renamed from: a */
    public static final Companion f31834a = Companion.f31835a;

    /* compiled from: XiaoZhuApi.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.xiaozhu.api.XiaoZhuApi$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        @Nullable

        /* renamed from: c */
        public static XiaoZhuApi f31837c;

        /* renamed from: b */
        public static final /* synthetic */ KProperty<Object>[] f31836b = {Reflection.m3902a(new PropertyReference1Impl(Reflection.m3910a(Companion.class), "retrofitBuilder", "getRetrofitBuilder()Lretrofit2/Retrofit$Builder;"))};

        /* renamed from: a */
        public static final /* synthetic */ Companion f31835a = new Companion();
        @NotNull

        /* renamed from: d */
        public static final Lazy<Retrofit.Builder> f31838d = LazyJVM.m4423a(XiaoZhuApi$Companion$retrofitBuilder$2.f31839b);

        @Nullable
        /* renamed from: a */
        public final XiaoZhuApi m10081a() {
            return f31837c;
        }

        /* renamed from: b */
        public final Retrofit.Builder m10079b() {
            Retrofit.Builder value = f31838d.getValue();
            Intrinsics.m3926b(value, "<get-retrofitBuilder>(...)");
            return value;
        }

        /* renamed from: a */
        public final void m10080a(@NotNull String baseUrl) {
            Intrinsics.m3923c(baseUrl, "baseUrl");
            f31837c = (XiaoZhuApi) m10079b().m156a(baseUrl).m157a().m167a(XiaoZhuApi.class);
        }
    }

    /* compiled from: XiaoZhuApi.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.xiaozhu.api.XiaoZhuApi$DefaultImpls */
    /* loaded from: classes2.dex */
    public static final class DefaultImpls {
        /* renamed from: a */
        public static /* synthetic */ Observable m10078a(XiaoZhuApi xiaoZhuApi, int i, int i2, int i3, Object obj) {
            if (obj == null) {
                if ((i3 & 1) != 0) {
                    i = 0;
                }
                if ((i3 & 2) != 0) {
                    i2 = 1000;
                }
                return xiaoZhuApi.m10087a(i, i2);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchGroups");
        }

        /* renamed from: a */
        public static /* synthetic */ Observable m10076a(XiaoZhuApi xiaoZhuApi, int i, int i2, String str, int i3, Object obj) {
            if (obj == null) {
                if ((i3 & 1) != 0) {
                    i = 0;
                }
                if ((i3 & 2) != 0) {
                    i2 = 100;
                }
                if ((i3 & 4) != 0) {
                    str = "valid";
                }
                return xiaoZhuApi.m10084a(i, i2, str);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchChannels");
        }

        /* renamed from: a */
        public static /* synthetic */ Observable m10077a(XiaoZhuApi xiaoZhuApi, int i, int i2, int i3, String str, String str2, int i4, Object obj) {
            if (obj == null) {
                int i5 = (i4 & 2) != 0 ? 0 : i2;
                int i6 = (i4 & 4) != 0 ? 20 : i3;
                if ((i4 & 8) != 0) {
                    str = "valid";
                }
                String str3 = str;
                if ((i4 & 16) != 0) {
                    str2 = "latest";
                }
                return xiaoZhuApi.m10086a(i, i5, i6, str3, str2);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchChannelContent");
        }
    }

    @GET("/v1/groups")
    @NotNull
    /* renamed from: a */
    Observable<XiaoZhuGroupsResponse> m10087a(@Query("lower") int i, @Query("upper") int i2);

    @GET("/v1/channels/{channelId}/videos")
    @NotNull
    /* renamed from: a */
    Observable<XiaoZhuChannelContentResponse> m10086a(@Path("channelId") int i, @Query("lower") int i2, @Query("upper") int i3, @NotNull @Query("status") String str, @NotNull @Query("sort_type") String str2);

    @GET("/v1/groups/{groupid}/videos")
    @NotNull
    /* renamed from: a */
    Observable<XiaoZhuGroupContentResponse> m10085a(@Path("groupid") int i, @Query("lower") int i2, @Query("upper") int i3, @NotNull @Query("status") String str, @NotNull @Query("sort_type") String str2, @Nullable @Query("viewsVip_sort") String str3, @Nullable @Query("latestVip_sort") String str4);

    @GET("/v1/channels")
    @NotNull
    /* renamed from: a */
    Observable<XiaoZhuChannelsResponse> m10084a(@Query("lower") int i, @Query("upper") int i2, @NotNull @Query("status") String str);

    @GET("/v1/videos")
    @NotNull
    /* renamed from: a */
    Observable<XiaoZhuChannelContentResponse> m10083a(@Query("lower") int i, @Query("upper") int i2, @NotNull @Query("status") String str, @NotNull @Query("keyword") String str2);

    @GET("/v1/videos")
    @NotNull
    /* renamed from: a */
    Observable<XiaoZhuGroupContentResponse> m10082a(@Query("lower") int i, @Query("upper") int i2, @NotNull @Query("status") String str, @NotNull @Query("sort_type") String str2, @Nullable @Query("viewsVip_sort") String str3, @Nullable @Query("latestVip_sort") String str4);
}
