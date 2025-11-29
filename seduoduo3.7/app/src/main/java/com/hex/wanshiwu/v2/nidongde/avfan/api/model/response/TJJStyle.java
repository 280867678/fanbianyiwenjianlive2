package com.hex.wanshiwu.v2.nidongde.avfan.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: TJJStyleResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.TJJStyle */
/* loaded from: classes2.dex */
public final class TJJStyle {
    @NotNull
    public final String tagsTitle;

    public TJJStyle(@NotNull String tagsTitle) {
        Intrinsics.m3923c(tagsTitle, "tagsTitle");
        this.tagsTitle = tagsTitle;
    }

    public static /* synthetic */ TJJStyle copy$default(TJJStyle tJJStyle, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tJJStyle.tagsTitle;
        }
        return tJJStyle.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.tagsTitle;
    }

    @NotNull
    public final TJJStyle copy(@NotNull String tagsTitle) {
        Intrinsics.m3923c(tagsTitle, "tagsTitle");
        return new TJJStyle(tagsTitle);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TJJStyle) && Intrinsics.m3933a((Object) this.tagsTitle, (Object) ((TJJStyle) obj).tagsTitle);
    }

    @NotNull
    public final String getTagsTitle() {
        return this.tagsTitle;
    }

    public int hashCode() {
        return this.tagsTitle.hashCode();
    }

    @NotNull
    public String toString() {
        return "TJJStyle(tagsTitle=" + this.tagsTitle + ')';
    }
}
