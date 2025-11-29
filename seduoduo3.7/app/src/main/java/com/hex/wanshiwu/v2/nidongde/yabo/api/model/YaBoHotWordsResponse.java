package com.hex.wanshiwu.v2.nidongde.yabo.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: YaBoHotWordsResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.yabo.api.model.YaBoHotWordsResponse */
/* loaded from: classes2.dex */
public final class YaBoHotWordsResponse {
    @NotNull
    public final List<YaBoHotWord> hot;

    public YaBoHotWordsResponse(@NotNull List<YaBoHotWord> hot) {
        Intrinsics.m3923c(hot, "hot");
        this.hot = hot;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ YaBoHotWordsResponse copy$default(YaBoHotWordsResponse yaBoHotWordsResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = yaBoHotWordsResponse.hot;
        }
        return yaBoHotWordsResponse.copy(list);
    }

    @NotNull
    public final List<YaBoHotWord> component1() {
        return this.hot;
    }

    @NotNull
    public final YaBoHotWordsResponse copy(@NotNull List<YaBoHotWord> hot) {
        Intrinsics.m3923c(hot, "hot");
        return new YaBoHotWordsResponse(hot);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof YaBoHotWordsResponse) && Intrinsics.m3933a(this.hot, ((YaBoHotWordsResponse) obj).hot);
    }

    @NotNull
    public final List<YaBoHotWord> getHot() {
        return this.hot;
    }

    public int hashCode() {
        return this.hot.hashCode();
    }

    @NotNull
    public String toString() {
        return "YaBoHotWordsResponse(hot=" + this.hot + ')';
    }
}
