package com.hex.wanshiwu.v2.nidongde.manmanlu.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ManManLuHanManComicsResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.manmanlu.api.model.response.ManManLuComicsResponse */
/* loaded from: classes2.dex */
public final class ManManLuComicsResponse {
    @NotNull

    /* renamed from: a */
    public final List<ManManLuComic> f30930a;

    @NotNull
    /* renamed from: a */
    public final List<ManManLuComic> m12047a() {
        return this.f30930a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ManManLuComicsResponse) && Intrinsics.m3933a(this.f30930a, ((ManManLuComicsResponse) obj).f30930a);
    }

    public int hashCode() {
        return this.f30930a.hashCode();
    }

    @NotNull
    public String toString() {
        return "ManManLuComicsResponse(data=" + this.f30930a + ')';
    }
}
