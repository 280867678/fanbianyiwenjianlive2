package com.hex.wanshiwu.v2.nidongde.lsj.api.model.response;

import com.google.gson.reflect.TypeToken;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.lsj.util.LSJResponseDecryptUtil;
import com.hex.wanshiwu.util.GsonUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LSJEncryptResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJEncryptResponse */
/* loaded from: classes2.dex */
public final class LSJEncryptResponse {
    public final int code;
    @NotNull
    public final String encData;
    @NotNull
    public final String msg;

    public LSJEncryptResponse(int i, @NotNull String msg, @NotNull String encData) {
        Intrinsics.m3923c(msg, "msg");
        Intrinsics.m3923c(encData, "encData");
        this.code = i;
        this.msg = msg;
        this.encData = encData;
    }

    public static /* synthetic */ LSJEncryptResponse copy$default(LSJEncryptResponse lSJEncryptResponse, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = lSJEncryptResponse.code;
        }
        if ((i2 & 2) != 0) {
            str = lSJEncryptResponse.msg;
        }
        if ((i2 & 4) != 0) {
            str2 = lSJEncryptResponse.encData;
        }
        return lSJEncryptResponse.copy(i, str, str2);
    }

    public final int component1() {
        return this.code;
    }

    @NotNull
    public final String component2() {
        return this.msg;
    }

    @NotNull
    public final String component3() {
        return this.encData;
    }

    @NotNull
    public final LSJEncryptResponse copy(int i, @NotNull String msg, @NotNull String encData) {
        Intrinsics.m3923c(msg, "msg");
        Intrinsics.m3923c(encData, "encData");
        return new LSJEncryptResponse(i, msg, encData);
    }

    public final <T> T deserialization(@NotNull TypeToken<T> typeToken) {
        Intrinsics.m3923c(typeToken, "typeToken");
        return (T) GsonUtil.m14694a(getDecryptContent(), typeToken.getType());
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LSJEncryptResponse)) {
            return false;
        }
        LSJEncryptResponse lSJEncryptResponse = (LSJEncryptResponse) obj;
        return this.code == lSJEncryptResponse.code && Intrinsics.m3933a((Object) this.msg, (Object) lSJEncryptResponse.msg) && Intrinsics.m3933a((Object) this.encData, (Object) lSJEncryptResponse.encData);
    }

    public final int getCode() {
        return this.code;
    }

    @NotNull
    public final String getDecryptContent() {
        String a = LSJResponseDecryptUtil.m12452a(AppConst.LSJConfig.f28817b, this.encData);
        Intrinsics.m3926b(a, "decrypt(AppConst.LSJConfig.TOKEN, encData)");
        return a;
    }

    @NotNull
    public final String getEncData() {
        return this.encData;
    }

    @NotNull
    public final String getMsg() {
        return this.msg;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.code).hashCode();
        return (((hashCode * 31) + this.msg.hashCode()) * 31) + this.encData.hashCode();
    }

    @NotNull
    public String toString() {
        return "LSJEncryptResponse(code=" + this.code + ", msg=" + this.msg + ", encData=" + this.encData + ')';
    }
}
