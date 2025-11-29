package com.hex.wanshiwu.v2.nidongde.qiyou.api.model.request;

import com.hex.wanshiwu.v2.nidongde.p361ks.util.KSSignUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: QiYouRequest.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.qiyou.api.model.request.QiYouRequest */
/* loaded from: classes2.dex */
public final class QiYouRequest {
    @NotNull
    public final String data;

    public QiYouRequest(@NotNull String data) {
        Intrinsics.m3923c(data, "data");
        this.data = data;
    }

    public static /* synthetic */ QiYouRequest copy$default(QiYouRequest qiYouRequest, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = qiYouRequest.data;
        }
        return qiYouRequest.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.data;
    }

    @NotNull
    public final QiYouRequest copy(@NotNull String data) {
        Intrinsics.m3923c(data, "data");
        return new QiYouRequest(data);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof QiYouRequest) && Intrinsics.m3933a((Object) this.data, (Object) ((QiYouRequest) obj).data);
    }

    @NotNull
    public final String getData() {
        return this.data;
    }

    @NotNull
    public final String getSign() {
        String b = KSSignUtil.m12786b(this.data, getTimestamp());
        Intrinsics.m3926b(b, "signQiYou(data, timestamp)");
        return b;
    }

    public final long getTimestamp() {
        return System.currentTimeMillis() / 1000;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    @NotNull
    public String toString() {
        return "QiYouRequest(data=" + this.data + ')';
    }
}
