package com.hex.wanshiwu.v2.nidongde.hongxing.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: HXSearchTuiJianResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.hongxing.api.model.HXSearchTuiJianResponse */
/* loaded from: classes2.dex */
public final class HXSearchTuiJianResponse {
    @NotNull
    public final List<HXVideo> hot_list;
    @NotNull
    public final List<String> key_words;

    public HXSearchTuiJianResponse(@NotNull List<HXVideo> hot_list, @NotNull List<String> key_words) {
        Intrinsics.m3923c(hot_list, "hot_list");
        Intrinsics.m3923c(key_words, "key_words");
        this.hot_list = hot_list;
        this.key_words = key_words;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HXSearchTuiJianResponse copy$default(HXSearchTuiJianResponse hXSearchTuiJianResponse, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = hXSearchTuiJianResponse.hot_list;
        }
        if ((i & 2) != 0) {
            list2 = hXSearchTuiJianResponse.key_words;
        }
        return hXSearchTuiJianResponse.copy(list, list2);
    }

    @NotNull
    public final List<HXVideo> component1() {
        return this.hot_list;
    }

    @NotNull
    public final List<String> component2() {
        return this.key_words;
    }

    @NotNull
    public final HXSearchTuiJianResponse copy(@NotNull List<HXVideo> hot_list, @NotNull List<String> key_words) {
        Intrinsics.m3923c(hot_list, "hot_list");
        Intrinsics.m3923c(key_words, "key_words");
        return new HXSearchTuiJianResponse(hot_list, key_words);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HXSearchTuiJianResponse)) {
            return false;
        }
        HXSearchTuiJianResponse hXSearchTuiJianResponse = (HXSearchTuiJianResponse) obj;
        return Intrinsics.m3933a(this.hot_list, hXSearchTuiJianResponse.hot_list) && Intrinsics.m3933a(this.key_words, hXSearchTuiJianResponse.key_words);
    }

    @NotNull
    public final List<HXVideo> getHot_list() {
        return this.hot_list;
    }

    @NotNull
    public final List<String> getKey_words() {
        return this.key_words;
    }

    public int hashCode() {
        return (this.hot_list.hashCode() * 31) + this.key_words.hashCode();
    }

    @NotNull
    public String toString() {
        return "HXSearchTuiJianResponse(hot_list=" + this.hot_list + ", key_words=" + this.key_words + ')';
    }
}
