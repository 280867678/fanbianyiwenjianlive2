package com.hex.wanshiwu.v2.nidongde.yabo.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: YaBoHotWordsResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.yabo.api.model.YaBoHotWord */
/* loaded from: classes2.dex */
public final class YaBoHotWord {
    @NotNull
    public final String title;

    public YaBoHotWord(@NotNull String title) {
        Intrinsics.m3923c(title, "title");
        this.title = title;
    }

    public static /* synthetic */ YaBoHotWord copy$default(YaBoHotWord yaBoHotWord, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = yaBoHotWord.title;
        }
        return yaBoHotWord.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.title;
    }

    @NotNull
    public final YaBoHotWord copy(@NotNull String title) {
        Intrinsics.m3923c(title, "title");
        return new YaBoHotWord(title);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof YaBoHotWord) && Intrinsics.m3933a((Object) this.title, (Object) ((YaBoHotWord) obj).title);
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.title.hashCode();
    }

    @NotNull
    public String toString() {
        return "YaBoHotWord(title=" + this.title + ')';
    }
}
