package com.hex.wanshiwu.v2.nidongde.xfb.api;

import com.hex.wanshiwu.v2.nidongde.xfb.api.model.XFBVideosResponse;
import io.reactivex.Observable;
import java.util.Map;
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
import retrofit2.http.HeaderMap;
import retrofit2.http.Url;

/* compiled from: XFBApi.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xfb.api.XFBApi */
/* loaded from: classes2.dex */
public interface XFBApi {
    @NotNull

    /* renamed from: a */
    public static final Companion f31690a = Companion.f31691a;

    /* compiled from: XFBApi.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.xfb.api.XFBApi$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        @Nullable

        /* renamed from: c */
        public static XFBApi f31693c;

        /* renamed from: b */
        public static final /* synthetic */ KProperty<Object>[] f31692b = {Reflection.m3902a(new PropertyReference1Impl(Reflection.m3910a(Companion.class), "retrofitBuilder", "getRetrofitBuilder()Lretrofit2/Retrofit$Builder;"))};

        /* renamed from: a */
        public static final /* synthetic */ Companion f31691a = new Companion();
        @NotNull

        /* renamed from: d */
        public static final Lazy<Retrofit.Builder> f31694d = LazyJVM.m4423a(XFBApi$Companion$retrofitBuilder$2.f31695b);

        @Nullable
        /* renamed from: a */
        public final XFBApi m10436a() {
            return f31693c;
        }

        /* renamed from: b */
        public final Retrofit.Builder m10434b() {
            Retrofit.Builder value = f31694d.getValue();
            Intrinsics.m3926b(value, "<get-retrofitBuilder>(...)");
            return value;
        }

        /* renamed from: a */
        public final void m10435a(@NotNull String baseUrl) {
            Intrinsics.m3923c(baseUrl, "baseUrl");
            f31693c = (XFBApi) m10434b().m156a(baseUrl).m157a().m167a(XFBApi.class);
        }
    }

    @GET
    @NotNull
    /* renamed from: a */
    Observable<XFBVideosResponse> m10438a(@Url @NotNull String str, @HeaderMap @NotNull Map<String, String> map);

    @GET
    @NotNull
    /* renamed from: b */
    Observable<XFBVideosResponse> m10437b(@Url @NotNull String str, @HeaderMap @NotNull Map<String, String> map);
}
