package com.hex.wanshiwu.v2.nidongde.manmanlu.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ManManLuResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.manmanlu.api.model.response.ManManLuResponse */
/* loaded from: classes2.dex */
public final class ManManLuResponse<T> {

    /* renamed from: a */
    public final T f30943a;

    /* renamed from: a */
    public final T m12036a() {
        return this.f30943a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ManManLuResponse) && Intrinsics.m3933a(this.f30943a, ((ManManLuResponse) obj).f30943a);
    }

    public int hashCode() {
        T t = this.f30943a;
        if (t == null) {
            return 0;
        }
        return t.hashCode();
    }

    @NotNull
    public String toString() {
        return "ManManLuResponse(success=" + this.f30943a + ')';
    }
}
