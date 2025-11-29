package com.hex.wanshiwu.v2.nidongde.qiyou.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: QiYouShouYeContentResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.qiyou.api.model.response.QiYouShouYeContentResponse */
/* loaded from: classes2.dex */
public final class QiYouShouYeContentResponse {
    @Nullable
    public final QiYouShouYeContentHeader header;

    /* renamed from: id */
    public final int f31137id;
    @NotNull
    public final List<QiYouVideo> items;
    @NotNull
    public final String type;

    public QiYouShouYeContentResponse(int i, @NotNull String type, @Nullable QiYouShouYeContentHeader qiYouShouYeContentHeader, @NotNull List<QiYouVideo> items) {
        Intrinsics.m3923c(type, "type");
        Intrinsics.m3923c(items, "items");
        this.f31137id = i;
        this.type = type;
        this.header = qiYouShouYeContentHeader;
        this.items = items;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QiYouShouYeContentResponse copy$default(QiYouShouYeContentResponse qiYouShouYeContentResponse, int i, String str, QiYouShouYeContentHeader qiYouShouYeContentHeader, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = qiYouShouYeContentResponse.f31137id;
        }
        if ((i2 & 2) != 0) {
            str = qiYouShouYeContentResponse.type;
        }
        if ((i2 & 4) != 0) {
            qiYouShouYeContentHeader = qiYouShouYeContentResponse.header;
        }
        if ((i2 & 8) != 0) {
            list = qiYouShouYeContentResponse.items;
        }
        return qiYouShouYeContentResponse.copy(i, str, qiYouShouYeContentHeader, list);
    }

    public final int component1() {
        return this.f31137id;
    }

    @NotNull
    public final String component2() {
        return this.type;
    }

    @Nullable
    public final QiYouShouYeContentHeader component3() {
        return this.header;
    }

    @NotNull
    public final List<QiYouVideo> component4() {
        return this.items;
    }

    @NotNull
    public final QiYouShouYeContentResponse copy(int i, @NotNull String type, @Nullable QiYouShouYeContentHeader qiYouShouYeContentHeader, @NotNull List<QiYouVideo> items) {
        Intrinsics.m3923c(type, "type");
        Intrinsics.m3923c(items, "items");
        return new QiYouShouYeContentResponse(i, type, qiYouShouYeContentHeader, items);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QiYouShouYeContentResponse)) {
            return false;
        }
        QiYouShouYeContentResponse qiYouShouYeContentResponse = (QiYouShouYeContentResponse) obj;
        return this.f31137id == qiYouShouYeContentResponse.f31137id && Intrinsics.m3933a((Object) this.type, (Object) qiYouShouYeContentResponse.type) && Intrinsics.m3933a(this.header, qiYouShouYeContentResponse.header) && Intrinsics.m3933a(this.items, qiYouShouYeContentResponse.items);
    }

    @Nullable
    public final QiYouShouYeContentHeader getHeader() {
        return this.header;
    }

    public final int getId() {
        return this.f31137id;
    }

    @NotNull
    public final List<QiYouVideo> getItems() {
        return this.items;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.f31137id).hashCode();
        int hashCode2 = ((hashCode * 31) + this.type.hashCode()) * 31;
        QiYouShouYeContentHeader qiYouShouYeContentHeader = this.header;
        return ((hashCode2 + (qiYouShouYeContentHeader == null ? 0 : qiYouShouYeContentHeader.hashCode())) * 31) + this.items.hashCode();
    }

    @NotNull
    public String toString() {
        return "QiYouShouYeContentResponse(id=" + this.f31137id + ", type=" + this.type + ", header=" + this.header + ", items=" + this.items + ')';
    }
}
