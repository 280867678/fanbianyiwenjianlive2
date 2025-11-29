package com.hex.wanshiwu.v2.nidongde.aiqu.api;

import com.hex.wanshiwu.v2.nidongde.aiqu.api.model.AiQuCategoryDetailRequest;
import com.hex.wanshiwu.v2.nidongde.aiqu.api.model.AiQuCategoryModel;
import com.hex.wanshiwu.v2.nidongde.aiqu.api.model.AiQuHomeCategoryDetailRequest;
import com.hex.wanshiwu.v2.nidongde.aiqu.api.model.AiQuHomeCategoryModel;
import com.hex.wanshiwu.v2.nidongde.aiqu.api.model.AiQuRandomRequest;
import com.hex.wanshiwu.v2.nidongde.aiqu.api.model.AiQuRandomResponse;
import com.hex.wanshiwu.v2.nidongde.aiqu.api.model.AiQuResponse;
import com.hex.wanshiwu.v2.nidongde.aiqu.api.model.AiQuSearchRequest;
import com.hex.wanshiwu.v2.nidongde.aiqu.api.model.AiQuVideoModel;
import io.reactivex.Observable;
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
import retrofit2.http.POST;

/* compiled from: AiQuApi.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.aiqu.api.AiQuApi */
/* loaded from: classes2.dex */
public interface AiQuApi {
    @NotNull

    /* renamed from: a */
    public static final Companion f29269a = Companion.f29270a;

    /* compiled from: AiQuApi.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.aiqu.api.AiQuApi$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        @Nullable

        /* renamed from: c */
        public static AiQuApi f29272c;

        /* renamed from: b */
        public static final /* synthetic */ KProperty<Object>[] f29271b = {Reflection.m3902a(new PropertyReference1Impl(Reflection.m3910a(Companion.class), "retrofitBuilder", "getRetrofitBuilder()Lretrofit2/Retrofit$Builder;"))};

        /* renamed from: a */
        public static final /* synthetic */ Companion f29270a = new Companion();
        @NotNull

        /* renamed from: d */
        public static final Lazy<Retrofit.Builder> f29273d = LazyJVM.m4423a(AiQuApi$Companion$retrofitBuilder$2.f29274b);

        @Nullable
        /* renamed from: a */
        public final AiQuApi m14368a() {
            return f29272c;
        }

        /* renamed from: b */
        public final Retrofit.Builder m14366b() {
            Retrofit.Builder value = f29273d.getValue();
            Intrinsics.m3926b(value, "<get-retrofitBuilder>(...)");
            return value;
        }

        /* renamed from: a */
        public final void m14367a(@NotNull String baseUrl) {
            Intrinsics.m3923c(baseUrl, "baseUrl");
            f29272c = (AiQuApi) m14366b().m156a(baseUrl).m157a().m167a(AiQuApi.class);
        }
    }

    @POST("/App/Movie/sectionList")
    @NotNull
    /* renamed from: a */
    Observable<AiQuResponse<List<AiQuHomeCategoryModel>>> m14374a();

    @POST("/App/Movie/movieList")
    @NotNull
    /* renamed from: a */
    Observable<AiQuResponse<List<AiQuVideoModel>>> m14373a(@Body @NotNull AiQuCategoryDetailRequest aiQuCategoryDetailRequest);

    @POST("/App/Movie/sectionDetail")
    @NotNull
    /* renamed from: a */
    Observable<AiQuResponse<AiQuHomeCategoryModel>> m14372a(@Body @NotNull AiQuHomeCategoryDetailRequest aiQuHomeCategoryDetailRequest);

    @POST("/App/Movie/findList")
    @NotNull
    /* renamed from: a */
    Observable<AiQuResponse<AiQuRandomResponse>> m14371a(@Body @NotNull AiQuRandomRequest aiQuRandomRequest);

    @POST("/App/Movie/movieList")
    @NotNull
    /* renamed from: a */
    Observable<AiQuResponse<List<AiQuVideoModel>>> m14370a(@Body @NotNull AiQuSearchRequest aiQuSearchRequest);

    @POST("/App/Movie/classifyList")
    @NotNull
    /* renamed from: c */
    Observable<AiQuResponse<List<AiQuCategoryModel>>> m14369c();
}
