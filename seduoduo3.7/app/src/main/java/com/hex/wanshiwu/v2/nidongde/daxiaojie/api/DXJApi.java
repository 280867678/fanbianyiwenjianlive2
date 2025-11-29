package com.hex.wanshiwu.v2.nidongde.daxiaojie.api;

import com.hex.wanshiwu.v2.nidongde.daxiaojie.api.model.response.DXJNavInfo;
import com.hex.wanshiwu.v2.nidongde.daxiaojie.api.model.response.DXJResponse;
import com.hex.wanshiwu.v2.nidongde.daxiaojie.api.model.response.DXJVideo;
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
import retrofit2.http.Url;

/* compiled from: DXJApi.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.daxiaojie.api.DXJApi */
/* loaded from: classes2.dex */
public interface DXJApi {
    @NotNull

    /* renamed from: a */
    public static final Companion f29567a = Companion.f29568a;

    /* compiled from: DXJApi.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.daxiaojie.api.DXJApi$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        @Nullable

        /* renamed from: c */
        public static DXJApi f29570c;

        /* renamed from: b */
        public static final /* synthetic */ KProperty<Object>[] f29569b = {Reflection.m3902a(new PropertyReference1Impl(Reflection.m3910a(Companion.class), "retrofitBuilder", "getRetrofitBuilder()Lretrofit2/Retrofit$Builder;"))};

        /* renamed from: a */
        public static final /* synthetic */ Companion f29568a = new Companion();
        @NotNull

        /* renamed from: d */
        public static final Lazy<Retrofit.Builder> f29571d = LazyJVM.m4423a(DXJApi$Companion$retrofitBuilder$2.f29572b);

        @Nullable
        /* renamed from: a */
        public final DXJApi m13824a() {
            return f29570c;
        }

        /* renamed from: b */
        public final Retrofit.Builder m13822b() {
            Retrofit.Builder value = f29571d.getValue();
            Intrinsics.m3926b(value, "<get-retrofitBuilder>(...)");
            return value;
        }

        /* renamed from: a */
        public final void m13823a(@NotNull String baseUrl) {
            Intrinsics.m3923c(baseUrl, "baseUrl");
            f29570c = (DXJApi) m13822b().m156a(baseUrl).m157a().m167a(DXJApi.class);
        }
    }

    @GET
    @NotNull
    /* renamed from: a */
    Single<DXJResponse<List<DXJVideo>>> m13826a(@Url @NotNull String str);

    @GET
    @NotNull
    /* renamed from: b */
    Single<DXJResponse<List<DXJNavInfo>>> m13825b(@Url @NotNull String str);
}
