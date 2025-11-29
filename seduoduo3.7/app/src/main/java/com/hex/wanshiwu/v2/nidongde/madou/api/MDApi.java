package com.hex.wanshiwu.v2.nidongde.madou.api;

import com.hex.wanshiwu.v2.nidongde.madou.api.model.response.MDLoginResponse;
import com.hex.wanshiwu.v2.nidongde.madou.api.model.response.MDNavInfoResponse;
import com.hex.wanshiwu.v2.nidongde.madou.api.model.response.MDResponse;
import com.hex.wanshiwu.v2.nidongde.madou.api.model.response.MDVideo;
import com.hex.wanshiwu.v2.nidongde.madou.api.model.response.MDVideoListResponse;
import com.hex.wanshiwu.v2.nidongde.madou.api.model.response.MDVideoWithCategoryResponse;
import io.reactivex.Single;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyJVM;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Retrofit;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.Url;

/* compiled from: MDApi.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.madou.api.MDApi */
/* loaded from: classes2.dex */
public interface MDApi {
    @NotNull

    /* renamed from: a */
    public static final Companion f30786a = Companion.f30787a;

    /* compiled from: MDApi.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.madou.api.MDApi$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        @Nullable

        /* renamed from: c */
        public static MDApi f30789c;

        /* renamed from: b */
        public static final /* synthetic */ KProperty<Object>[] f30788b = {Reflection.m3902a(new PropertyReference1Impl(Reflection.m3910a(Companion.class), "retrofitBuilder", "getRetrofitBuilder()Lretrofit2/Retrofit$Builder;"))};

        /* renamed from: a */
        public static final /* synthetic */ Companion f30787a = new Companion();
        @NotNull

        /* renamed from: d */
        public static final Lazy<Retrofit.Builder> f30790d = LazyJVM.m4423a(MDApi$Companion$retrofitBuilder$2.f30791b);

        @Nullable
        /* renamed from: a */
        public final MDApi m12212a() {
            return f30789c;
        }

        /* renamed from: b */
        public final Retrofit.Builder m12210b() {
            Retrofit.Builder value = f30790d.getValue();
            Intrinsics.m3926b(value, "<get-retrofitBuilder>(...)");
            return value;
        }

        /* renamed from: a */
        public final void m12211a(@NotNull String baseUrl) {
            Intrinsics.m3923c(baseUrl, "baseUrl");
            f30789c = (MDApi) m12210b().m156a(baseUrl).m157a().m167a(MDApi.class);
        }
    }

    @POST
    @NotNull
    /* renamed from: a */
    Single<MDResponse<MDLoginResponse>> m12217a(@Url @NotNull String str, @Body @NotNull RequestBody requestBody);

    @POST
    @NotNull
    /* renamed from: b */
    Single<MDResponse<List<MDVideo>>> m12216b(@Url @NotNull String str, @Body @NotNull RequestBody requestBody);

    @POST
    @NotNull
    /* renamed from: c */
    Single<MDResponse<MDVideoWithCategoryResponse>> m12215c(@Url @NotNull String str, @Body @NotNull RequestBody requestBody);

    @POST
    @NotNull
    /* renamed from: d */
    Single<MDResponse<MDNavInfoResponse>> m12214d(@Url @NotNull String str, @Body @NotNull RequestBody requestBody);

    @POST
    @NotNull
    /* renamed from: e */
    Single<MDResponse<MDVideoListResponse>> m12213e(@Url @NotNull String str, @Body @NotNull RequestBody requestBody);

    @POST
    @NotNull
    Single<MDResponse<List<MDVideo>>> search(@Url @NotNull String str, @Body @NotNull RequestBody requestBody);
}
