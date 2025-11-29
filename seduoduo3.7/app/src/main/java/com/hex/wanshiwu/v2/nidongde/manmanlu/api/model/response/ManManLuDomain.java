package com.hex.wanshiwu.v2.nidongde.manmanlu.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ManManLuHostsResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.manmanlu.api.model.response.ManManLuDomain */
/* loaded from: classes2.dex */
public final class ManManLuDomain {
    @NotNull

    /* renamed from: a */
    public final String f30931a;

    /* renamed from: b */
    public final int f30932b;

    @NotNull
    /* renamed from: a */
    public final String m12046a() {
        return this.f30931a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ManManLuDomain)) {
            return false;
        }
        ManManLuDomain manManLuDomain = (ManManLuDomain) obj;
        return Intrinsics.m3933a((Object) this.f30931a, (Object) manManLuDomain.f30931a) && this.f30932b == manManLuDomain.f30932b;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.f30932b).hashCode();
        return (this.f30931a.hashCode() * 31) + hashCode;
    }

    @NotNull
    public String toString() {
        return "ManManLuDomain(url=" + this.f30931a + ", status=" + this.f30932b + ')';
    }
}
