package com.hex.wanshiwu.v2.nidongde.wowo.api;

import com.google.gson.JsonObject;
import com.hex.wanshiwu.v2.nidongde.engine.wowoshequ.model.request.WoWoSheQuSearchRequest;
import com.hex.wanshiwu.v2.nidongde.wowo.api.model.WoWoCategoryListResponse;
import com.hex.wanshiwu.v2.nidongde.wowo.api.model.WoWoHomeIndexResponse;
import com.hex.wanshiwu.v2.nidongde.wowo.api.model.WoWoSearchResponse;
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
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.POST;

/* compiled from: WoWoApi.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.wowo.api.WoWoApi */
/* loaded from: classes2.dex */
public interface WoWoApi {
    @NotNull

    /* renamed from: a */
    public static final Companion f31612a = Companion.f31613a;

    /* compiled from: WoWoApi.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.wowo.api.WoWoApi$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        @Nullable

        /* renamed from: c */
        public static WoWoApi f31615c;

        /* renamed from: b */
        public static final /* synthetic */ KProperty<Object>[] f31614b = {Reflection.m3902a(new PropertyReference1Impl(Reflection.m3910a(Companion.class), "retrofitBuilder", "getRetrofitBuilder()Lretrofit2/Retrofit$Builder;"))};

        /* renamed from: a */
        public static final /* synthetic */ Companion f31613a = new Companion();
        @NotNull

        /* renamed from: d */
        public static final Lazy<Retrofit.Builder> f31616d = LazyJVM.m4423a(WoWoApi$Companion$retrofitBuilder$2.f31617b);

        @Nullable
        /* renamed from: a */
        public final WoWoApi m10629a() {
            return f31615c;
        }

        /* renamed from: b */
        public final Retrofit.Builder m10627b() {
            Retrofit.Builder value = f31616d.getValue();
            Intrinsics.m3926b(value, "<get-retrofitBuilder>(...)");
            return value;
        }

        /* renamed from: a */
        public final void m10628a(@NotNull String baseUrl) {
            Intrinsics.m3923c(baseUrl, "baseUrl");
            f31615c = (WoWoApi) m10627b().m156a(baseUrl).m157a().m167a(WoWoApi.class);
        }
    }

    @POST("/openapi/indexInfo")
    @NotNull
    /* renamed from: a */
    Observable<WoWoHomeIndexResponse> m10631a();

    @POST("/openapi/getVideoByStarId")
    @NotNull
    /* renamed from: a */
    Observable<WoWoCategoryListResponse> m10630a(@Header("token") @NotNull String str, @Body @NotNull JsonObject jsonObject);

    @POST("/openapi/selectOPenVideo")
    @NotNull
    Observable<WoWoSearchResponse> search(@Header("token") @NotNull String str, @Body @NotNull WoWoSheQuSearchRequest woWoSheQuSearchRequest);
}
