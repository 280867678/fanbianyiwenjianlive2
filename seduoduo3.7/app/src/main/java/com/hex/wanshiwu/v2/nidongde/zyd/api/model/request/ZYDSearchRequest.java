package com.hex.wanshiwu.v2.nidongde.zyd.api.model.request;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ZYDSearchRequest.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.zyd.api.model.request.ZYDSearchRequest */
/* loaded from: classes2.dex */
public final class ZYDSearchRequest {
    @NotNull
    public final String key_word;
    @NotNull
    public final String limit;
    @NotNull
    public final String page;

    public ZYDSearchRequest(@NotNull String key_word, @NotNull String page, @NotNull String limit) {
        Intrinsics.m3923c(key_word, "key_word");
        Intrinsics.m3923c(page, "page");
        Intrinsics.m3923c(limit, "limit");
        this.key_word = key_word;
        this.page = page;
        this.limit = limit;
    }

    public static /* synthetic */ ZYDSearchRequest copy$default(ZYDSearchRequest zYDSearchRequest, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = zYDSearchRequest.key_word;
        }
        if ((i & 2) != 0) {
            str2 = zYDSearchRequest.page;
        }
        if ((i & 4) != 0) {
            str3 = zYDSearchRequest.limit;
        }
        return zYDSearchRequest.copy(str, str2, str3);
    }

    @NotNull
    public final String component1() {
        return this.key_word;
    }

    @NotNull
    public final String component2() {
        return this.page;
    }

    @NotNull
    public final String component3() {
        return this.limit;
    }

    @NotNull
    public final ZYDSearchRequest copy(@NotNull String key_word, @NotNull String page, @NotNull String limit) {
        Intrinsics.m3923c(key_word, "key_word");
        Intrinsics.m3923c(page, "page");
        Intrinsics.m3923c(limit, "limit");
        return new ZYDSearchRequest(key_word, page, limit);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZYDSearchRequest)) {
            return false;
        }
        ZYDSearchRequest zYDSearchRequest = (ZYDSearchRequest) obj;
        return Intrinsics.m3933a((Object) this.key_word, (Object) zYDSearchRequest.key_word) && Intrinsics.m3933a((Object) this.page, (Object) zYDSearchRequest.page) && Intrinsics.m3933a((Object) this.limit, (Object) zYDSearchRequest.limit);
    }

    @NotNull
    public final String getKey_word() {
        return this.key_word;
    }

    @NotNull
    public final String getLimit() {
        return this.limit;
    }

    @NotNull
    public final String getPage() {
        return this.page;
    }

    public int hashCode() {
        return (((this.key_word.hashCode() * 31) + this.page.hashCode()) * 31) + this.limit.hashCode();
    }

    @NotNull
    public String toString() {
        return "ZYDSearchRequest(key_word=" + this.key_word + ", page=" + this.page + ", limit=" + this.limit + ')';
    }

    public /* synthetic */ ZYDSearchRequest(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? "10" : str3);
    }
}
