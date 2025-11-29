package com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model;

import com.google.gson.reflect.TypeToken;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.util.FGDecrypt;
import com.hex.wanshiwu.util.GsonUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: FGEncryptResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model.FGEncryptResponse */
/* loaded from: classes2.dex */
public final class FGEncryptResponse {
    @NotNull
    public final String data;
    public final int errcode;

    public FGEncryptResponse(int i, @NotNull String data) {
        Intrinsics.m3923c(data, "data");
        this.errcode = i;
        this.data = data;
    }

    public static /* synthetic */ FGEncryptResponse copy$default(FGEncryptResponse fGEncryptResponse, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = fGEncryptResponse.errcode;
        }
        if ((i2 & 2) != 0) {
            str = fGEncryptResponse.data;
        }
        return fGEncryptResponse.copy(i, str);
    }

    public final int component1() {
        return this.errcode;
    }

    @NotNull
    public final String component2() {
        return this.data;
    }

    @NotNull
    public final FGEncryptResponse copy(int i, @NotNull String data) {
        Intrinsics.m3923c(data, "data");
        return new FGEncryptResponse(i, data);
    }

    public final <T> T deserialization(@NotNull TypeToken<T> typeToken) {
        Intrinsics.m3923c(typeToken, "typeToken");
        return (T) GsonUtil.m14694a(getDecryptContent(), typeToken.getType());
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FGEncryptResponse)) {
            return false;
        }
        FGEncryptResponse fGEncryptResponse = (FGEncryptResponse) obj;
        return this.errcode == fGEncryptResponse.errcode && Intrinsics.m3933a((Object) this.data, (Object) fGEncryptResponse.data);
    }

    @NotNull
    public final String getData() {
        return this.data;
    }

    @NotNull
    public final String getDecryptContent() {
        String c = FGDecrypt.m13584c(this.data);
        Intrinsics.m3926b(c, "decryptResponse(data)");
        return c;
    }

    public final int getErrcode() {
        return this.errcode;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.errcode).hashCode();
        return (hashCode * 31) + this.data.hashCode();
    }

    @NotNull
    public String toString() {
        return "FGEncryptResponse(errcode=" + this.errcode + ", data=" + this.data + ')';
    }
}
