package com.hex.wanshiwu.v2.nidongde.qiyou.api;

import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSResponse;
import com.hex.wanshiwu.v2.nidongde.qiyou.api.model.response.QiYouShouYeContentResponse;
import com.hex.wanshiwu.v2.nidongde.qiyou.api.model.response.QiYouSystemConfig;
import com.hex.wanshiwu.v2.nidongde.qiyou.api.model.response.QiYouVideo;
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
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* compiled from: QiYouApi.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.qiyou.api.QiYouApi */
/* loaded from: classes2.dex */
public interface QiYouApi {
    @NotNull

    /* renamed from: a */
    public static final Companion f31126a = Companion.f31127a;

    /* compiled from: QiYouApi.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.qiyou.api.QiYouApi$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        @Nullable

        /* renamed from: c */
        public static QiYouApi f31129c;

        /* renamed from: b */
        public static final /* synthetic */ KProperty<Object>[] f31128b = {Reflection.m3902a(new PropertyReference1Impl(Reflection.m3910a(Companion.class), "retrofitBuilder", "getRetrofitBuilder()Lretrofit2/Retrofit$Builder;"))};

        /* renamed from: a */
        public static final /* synthetic */ Companion f31127a = new Companion();
        @NotNull

        /* renamed from: d */
        public static final Lazy<Retrofit.Builder> f31130d = LazyJVM.m4423a(QiYouApi$Companion$retrofitBuilder$2.f31131b);

        @Nullable
        /* renamed from: a */
        public final QiYouApi m11604a() {
            return f31129c;
        }

        /* renamed from: b */
        public final Retrofit.Builder m11602b() {
            Retrofit.Builder value = f31130d.getValue();
            Intrinsics.m3926b(value, "<get-retrofitBuilder>(...)");
            return value;
        }

        /* renamed from: a */
        public final void m11603a(@NotNull String baseUrl) {
            Intrinsics.m3923c(baseUrl, "baseUrl");
            f31129c = (QiYouApi) m11602b().m156a(baseUrl).m157a().m167a(QiYouApi.class);
        }
    }

    @FormUrlEncoded
    @POST("/api.php")
    @NotNull
    /* renamed from: a */
    Single<KSResponse<List<QiYouVideo>>> m11607a(@Field("timestamp") long j, @Field("data") @NotNull String str, @Field("sign") @NotNull String str2);

    @FormUrlEncoded
    @POST("/api.php")
    @NotNull
    /* renamed from: b */
    Single<KSResponse<List<QiYouShouYeContentResponse>>> m11606b(@Field("timestamp") long j, @Field("data") @NotNull String str, @Field("sign") @NotNull String str2);

    @FormUrlEncoded
    @POST("/api.php")
    @NotNull
    /* renamed from: c */
    Single<KSResponse<QiYouSystemConfig>> m11605c(@Field("timestamp") long j, @Field("data") @NotNull String str, @Field("sign") @NotNull String str2);
}
