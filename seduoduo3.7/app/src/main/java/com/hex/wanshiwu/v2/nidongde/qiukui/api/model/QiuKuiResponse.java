package com.hex.wanshiwu.v2.nidongde.qiukui.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: QiuKuiResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.qiukui.api.model.QiuKuiResponse */
/* loaded from: classes2.dex */
public final class QiuKuiResponse<T> {
    public final int code;
    @NotNull
    public final String msg;
    public final T rescont;

    public QiuKuiResponse(int i, @NotNull String msg, T t) {
        Intrinsics.m3923c(msg, "msg");
        this.code = i;
        this.msg = msg;
        this.rescont = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QiuKuiResponse copy$default(QiuKuiResponse qiuKuiResponse, int i, String str, Object obj, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            i = qiuKuiResponse.code;
        }
        if ((i2 & 2) != 0) {
            str = qiuKuiResponse.msg;
        }
        if ((i2 & 4) != 0) {
            obj = qiuKuiResponse.rescont;
        }
        return qiuKuiResponse.copy(i, str, obj);
    }

    public final int component1() {
        return this.code;
    }

    @NotNull
    public final String component2() {
        return this.msg;
    }

    public final T component3() {
        return this.rescont;
    }

    @NotNull
    public final QiuKuiResponse<T> copy(int i, @NotNull String msg, T t) {
        Intrinsics.m3923c(msg, "msg");
        return new QiuKuiResponse<>(i, msg, t);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QiuKuiResponse)) {
            return false;
        }
        QiuKuiResponse qiuKuiResponse = (QiuKuiResponse) obj;
        return this.code == qiuKuiResponse.code && Intrinsics.m3933a((Object) this.msg, (Object) qiuKuiResponse.msg) && Intrinsics.m3933a(this.rescont, qiuKuiResponse.rescont);
    }

    public final int getCode() {
        return this.code;
    }

    @NotNull
    public final String getMsg() {
        return this.msg;
    }

    public final T getRescont() {
        return this.rescont;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.code).hashCode();
        int hashCode2 = ((hashCode * 31) + this.msg.hashCode()) * 31;
        T t = this.rescont;
        return hashCode2 + (t == null ? 0 : t.hashCode());
    }

    @NotNull
    public String toString() {
        return "QiuKuiResponse(code=" + this.code + ", msg=" + this.msg + ", rescont=" + this.rescont + ')';
    }
}
