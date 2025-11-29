package com.hex.wanshiwu.v2.nidongde.qiyou.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: QiYouShouYeContentResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.qiyou.api.model.response.QiYouShouYeContentHeader */
/* loaded from: classes2.dex */
public final class QiYouShouYeContentHeader {
    @NotNull
    public final String title;
    public final int type;

    public QiYouShouYeContentHeader(@NotNull String title, int i) {
        Intrinsics.m3923c(title, "title");
        this.title = title;
        this.type = i;
    }

    public static /* synthetic */ QiYouShouYeContentHeader copy$default(QiYouShouYeContentHeader qiYouShouYeContentHeader, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = qiYouShouYeContentHeader.title;
        }
        if ((i2 & 2) != 0) {
            i = qiYouShouYeContentHeader.type;
        }
        return qiYouShouYeContentHeader.copy(str, i);
    }

    @NotNull
    public final String component1() {
        return this.title;
    }

    public final int component2() {
        return this.type;
    }

    @NotNull
    public final QiYouShouYeContentHeader copy(@NotNull String title, int i) {
        Intrinsics.m3923c(title, "title");
        return new QiYouShouYeContentHeader(title, i);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QiYouShouYeContentHeader)) {
            return false;
        }
        QiYouShouYeContentHeader qiYouShouYeContentHeader = (QiYouShouYeContentHeader) obj;
        return Intrinsics.m3933a((Object) this.title, (Object) qiYouShouYeContentHeader.title) && this.type == qiYouShouYeContentHeader.type;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.type).hashCode();
        return (this.title.hashCode() * 31) + hashCode;
    }

    @NotNull
    public String toString() {
        return "QiYouShouYeContentHeader(title=" + this.title + ", type=" + this.type + ')';
    }
}
