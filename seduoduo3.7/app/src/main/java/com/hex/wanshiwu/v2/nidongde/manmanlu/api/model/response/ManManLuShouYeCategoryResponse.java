package com.hex.wanshiwu.v2.nidongde.manmanlu.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ManManLuHanManComicsResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.manmanlu.api.model.response.ManManLuShouYeCategoryResponse */
/* loaded from: classes2.dex */
public final class ManManLuShouYeCategoryResponse {
    @NotNull

    /* renamed from: a */
    public final ManManLuShouYeCategory f30946a;
    @NotNull

    /* renamed from: b */
    public final List<ManManLuComic> f30947b;

    @NotNull
    /* renamed from: a */
    public final List<ManManLuComic> m12033a() {
        return this.f30947b;
    }

    @NotNull
    /* renamed from: b */
    public final ManManLuShouYeCategory m12032b() {
        return this.f30946a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ManManLuShouYeCategoryResponse)) {
            return false;
        }
        ManManLuShouYeCategoryResponse manManLuShouYeCategoryResponse = (ManManLuShouYeCategoryResponse) obj;
        return Intrinsics.m3933a(this.f30946a, manManLuShouYeCategoryResponse.f30946a) && Intrinsics.m3933a(this.f30947b, manManLuShouYeCategoryResponse.f30947b);
    }

    public int hashCode() {
        return (this.f30946a.hashCode() * 31) + this.f30947b.hashCode();
    }

    @NotNull
    public String toString() {
        return "ManManLuShouYeCategoryResponse(info=" + this.f30946a + ", data=" + this.f30947b + ')';
    }
}
