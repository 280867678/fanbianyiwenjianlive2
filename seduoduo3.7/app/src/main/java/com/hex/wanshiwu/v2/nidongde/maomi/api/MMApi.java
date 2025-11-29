package com.hex.wanshiwu.v2.nidongde.maomi.api;

import com.hex.wanshiwu.v2.nidongde.maomi.model.MMCollectionContentModel;
import com.hex.wanshiwu.v2.nidongde.maomi.model.MMCollectionModel;
import com.hex.wanshiwu.v2.nidongde.maomi.model.MMIndexVideoModel;
import com.hex.wanshiwu.v2.nidongde.maomi.model.MMNovelModel;
import com.hex.wanshiwu.v2.nidongde.maomi.model.MMResponse;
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
import retrofit2.http.GET;
import retrofit2.http.Query;

/* compiled from: MMApi.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.maomi.api.MMApi */
/* loaded from: classes2.dex */
public interface MMApi {
    @NotNull

    /* renamed from: a */
    public static final Companion f30970a = Companion.f30971a;

    /* compiled from: MMApi.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.maomi.api.MMApi$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        @Nullable

        /* renamed from: c */
        public static MMApi f30973c;

        /* renamed from: b */
        public static final /* synthetic */ KProperty<Object>[] f30972b = {Reflection.m3902a(new PropertyReference1Impl(Reflection.m3910a(Companion.class), "retrofitBuilder", "getRetrofitBuilder()Lretrofit2/Retrofit$Builder;"))};

        /* renamed from: a */
        public static final /* synthetic */ Companion f30971a = new Companion();
        @NotNull

        /* renamed from: d */
        public static final Lazy<Retrofit.Builder> f30974d = LazyJVM.m4423a(MMApi$Companion$retrofitBuilder$2.f30975b);

        @Nullable
        /* renamed from: a */
        public final MMApi m11958a() {
            return f30973c;
        }

        /* renamed from: b */
        public final Retrofit.Builder m11956b() {
            Retrofit.Builder value = f30974d.getValue();
            Intrinsics.m3926b(value, "<get-retrofitBuilder>(...)");
            return value;
        }

        /* renamed from: a */
        public final void m11957a(@NotNull String baseUrl) {
            Intrinsics.m3923c(baseUrl, "baseUrl");
            f30973c = (MMApi) m11956b().m156a(baseUrl).m157a().m167a(MMApi.class);
        }
    }

    @GET("/api/v2/video/index")
    @NotNull
    /* renamed from: a */
    Observable<MMResponse<List<MMIndexVideoModel>>> m11962a();

    @GET("/api/special/video")
    @NotNull
    /* renamed from: a */
    Observable<MMResponse<MMCollectionContentModel>> m11961a(@NotNull @Query("params") String str);

    @GET("/api/v2/special/more")
    @NotNull
    /* renamed from: b */
    Observable<MMResponse<List<MMCollectionModel>>> m11960b();

    @GET("/api/v2/novels/index")
    @NotNull
    /* renamed from: b */
    Observable<MMResponse<List<MMNovelModel>>> m11959b(@NotNull @Query("params") String str);
}
