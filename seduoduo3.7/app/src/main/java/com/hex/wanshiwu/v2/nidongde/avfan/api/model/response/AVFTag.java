package com.hex.wanshiwu.v2.nidongde.avfan.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AVFTagResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.AVFTag */
/* loaded from: classes2.dex */
public final class AVFTag {
    public final int tagsId;
    @NotNull
    public final String tagsTitle;

    public AVFTag(@NotNull String tagsTitle, int i) {
        Intrinsics.m3923c(tagsTitle, "tagsTitle");
        this.tagsTitle = tagsTitle;
        this.tagsId = i;
    }

    public static /* synthetic */ AVFTag copy$default(AVFTag aVFTag, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = aVFTag.tagsTitle;
        }
        if ((i2 & 2) != 0) {
            i = aVFTag.tagsId;
        }
        return aVFTag.copy(str, i);
    }

    @NotNull
    public final String component1() {
        return this.tagsTitle;
    }

    public final int component2() {
        return this.tagsId;
    }

    @NotNull
    public final AVFTag copy(@NotNull String tagsTitle, int i) {
        Intrinsics.m3923c(tagsTitle, "tagsTitle");
        return new AVFTag(tagsTitle, i);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AVFTag)) {
            return false;
        }
        AVFTag aVFTag = (AVFTag) obj;
        return Intrinsics.m3933a((Object) this.tagsTitle, (Object) aVFTag.tagsTitle) && this.tagsId == aVFTag.tagsId;
    }

    public final int getTagsId() {
        return this.tagsId;
    }

    @NotNull
    public final String getTagsTitle() {
        return this.tagsTitle;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.tagsId).hashCode();
        return (this.tagsTitle.hashCode() * 31) + hashCode;
    }

    @NotNull
    public String toString() {
        return "AVFTag(tagsTitle=" + this.tagsTitle + ", tagsId=" + this.tagsId + ')';
    }
}
