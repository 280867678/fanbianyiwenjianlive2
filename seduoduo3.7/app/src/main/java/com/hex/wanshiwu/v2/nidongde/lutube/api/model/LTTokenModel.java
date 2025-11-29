package com.hex.wanshiwu.v2.nidongde.lutube.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LTTokenModel.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.api.model.LTTokenModel */
/* loaded from: classes2.dex */
public final class LTTokenModel {
    @NotNull
    public final String token;

    public LTTokenModel(@NotNull String token) {
        Intrinsics.m3923c(token, "token");
        this.token = token;
    }

    public static /* synthetic */ LTTokenModel copy$default(LTTokenModel lTTokenModel, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = lTTokenModel.token;
        }
        return lTTokenModel.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.token;
    }

    @NotNull
    public final LTTokenModel copy(@NotNull String token) {
        Intrinsics.m3923c(token, "token");
        return new LTTokenModel(token);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LTTokenModel) && Intrinsics.m3933a((Object) this.token, (Object) ((LTTokenModel) obj).token);
    }

    @NotNull
    public final String getToken() {
        return this.token;
    }

    public int hashCode() {
        return this.token.hashCode();
    }

    @NotNull
    public String toString() {
        return "LTTokenModel(token=" + this.token + ')';
    }
}
