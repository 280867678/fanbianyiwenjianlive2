package com.hex.wanshiwu.v2.nidongde.manmanlu.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ManManLuTokenResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.manmanlu.api.model.response.ManManLuTokenResponse */
/* loaded from: classes2.dex */
public final class ManManLuTokenResponse {
    @NotNull

    /* renamed from: a */
    public final String f30948a;
    @NotNull

    /* renamed from: b */
    public final String f30949b;

    @NotNull
    /* renamed from: a */
    public final String m12031a() {
        return this.f30948a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ManManLuTokenResponse)) {
            return false;
        }
        ManManLuTokenResponse manManLuTokenResponse = (ManManLuTokenResponse) obj;
        return Intrinsics.m3933a((Object) this.f30948a, (Object) manManLuTokenResponse.f30948a) && Intrinsics.m3933a((Object) this.f30949b, (Object) manManLuTokenResponse.f30949b);
    }

    public int hashCode() {
        return (this.f30948a.hashCode() * 31) + this.f30949b.hashCode();
    }

    @NotNull
    public String toString() {
        return "ManManLuTokenResponse(token=" + this.f30948a + ", universal_id=" + this.f30949b + ')';
    }
}
