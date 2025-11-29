package com.hex.wanshiwu.v2.nidongde.manmanlu.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ManManLuHanManComicsResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.manmanlu.api.model.response.ManManLuHanManComicsResponse */
/* loaded from: classes2.dex */
public final class ManManLuHanManComicsResponse {
    @NotNull

    /* renamed from: a */
    public final ManManLuComicsResponse f30933a;
    @NotNull

    /* renamed from: b */
    public final ManManLuComicsResponse f30934b;
    @NotNull

    /* renamed from: c */
    public final ManManLuComicsResponse f30935c;
    @NotNull

    /* renamed from: d */
    public final ManManLuComicsResponse f30936d;
    @NotNull

    /* renamed from: e */
    public final ManManLuComicsResponse f30937e;
    @NotNull

    /* renamed from: f */
    public final List<ManManLuShouYeCategoryResponse> f30938f;

    @NotNull
    /* renamed from: a */
    public final List<ManManLuShouYeCategoryResponse> m12045a() {
        return this.f30938f;
    }

    @NotNull
    /* renamed from: b */
    public final ManManLuComicsResponse m12044b() {
        return this.f30934b;
    }

    @NotNull
    /* renamed from: c */
    public final ManManLuComicsResponse m12043c() {
        return this.f30933a;
    }

    @NotNull
    /* renamed from: d */
    public final ManManLuComicsResponse m12042d() {
        return this.f30936d;
    }

    @NotNull
    /* renamed from: e */
    public final ManManLuComicsResponse m12041e() {
        return this.f30937e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ManManLuHanManComicsResponse)) {
            return false;
        }
        ManManLuHanManComicsResponse manManLuHanManComicsResponse = (ManManLuHanManComicsResponse) obj;
        return Intrinsics.m3933a(this.f30933a, manManLuHanManComicsResponse.f30933a) && Intrinsics.m3933a(this.f30934b, manManLuHanManComicsResponse.f30934b) && Intrinsics.m3933a(this.f30935c, manManLuHanManComicsResponse.f30935c) && Intrinsics.m3933a(this.f30936d, manManLuHanManComicsResponse.f30936d) && Intrinsics.m3933a(this.f30937e, manManLuHanManComicsResponse.f30937e) && Intrinsics.m3933a(this.f30938f, manManLuHanManComicsResponse.f30938f);
    }

    public int hashCode() {
        return (((((((((this.f30933a.hashCode() * 31) + this.f30934b.hashCode()) * 31) + this.f30935c.hashCode()) * 31) + this.f30936d.hashCode()) * 31) + this.f30937e.hashCode()) * 31) + this.f30938f.hashCode();
    }

    @NotNull
    public String toString() {
        return "ManManLuHanManComicsResponse(new=" + this.f30933a + ", korea_serial=" + this.f30934b + ", korea_end=" + this.f30935c + ", ranking=" + this.f30936d + ", recommend=" + this.f30937e + ", category=" + this.f30938f + ')';
    }
}
