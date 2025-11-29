package com.hex.wanshiwu.v2.nidongde.manmanlu.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ManManLuHanManComicsResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.manmanlu.api.model.response.ManManLuShouYeCategory */
/* loaded from: classes2.dex */
public final class ManManLuShouYeCategory {
    @NotNull

    /* renamed from: a */
    public final String f30944a;
    @NotNull

    /* renamed from: b */
    public final String f30945b;

    @NotNull
    /* renamed from: a */
    public final String m12035a() {
        return this.f30944a;
    }

    @NotNull
    /* renamed from: b */
    public final String m12034b() {
        return this.f30945b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ManManLuShouYeCategory)) {
            return false;
        }
        ManManLuShouYeCategory manManLuShouYeCategory = (ManManLuShouYeCategory) obj;
        return Intrinsics.m3933a((Object) this.f30944a, (Object) manManLuShouYeCategory.f30944a) && Intrinsics.m3933a((Object) this.f30945b, (Object) manManLuShouYeCategory.f30945b);
    }

    public int hashCode() {
        return (this.f30944a.hashCode() * 31) + this.f30945b.hashCode();
    }

    @NotNull
    public String toString() {
        return "ManManLuShouYeCategory(name=" + this.f30944a + ", tag=" + this.f30945b + ')';
    }
}
