package com.hex.wanshiwu.v2.nidongde.p358kh.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: KHZQLabelContent.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.kh.api.model.KHZQLabelContent */
/* loaded from: classes2.dex */
public final class KHZQLabelContent {
    @NotNull
    public final String contentNum;
    @NotNull
    public final String image;
    @NotNull
    public final String lableId;
    @NotNull
    public final String lableName;

    public KHZQLabelContent(@NotNull String lableId, @NotNull String lableName, @NotNull String image, @NotNull String contentNum) {
        Intrinsics.m3923c(lableId, "lableId");
        Intrinsics.m3923c(lableName, "lableName");
        Intrinsics.m3923c(image, "image");
        Intrinsics.m3923c(contentNum, "contentNum");
        this.lableId = lableId;
        this.lableName = lableName;
        this.image = image;
        this.contentNum = contentNum;
    }

    public static /* synthetic */ KHZQLabelContent copy$default(KHZQLabelContent kHZQLabelContent, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = kHZQLabelContent.lableId;
        }
        if ((i & 2) != 0) {
            str2 = kHZQLabelContent.lableName;
        }
        if ((i & 4) != 0) {
            str3 = kHZQLabelContent.image;
        }
        if ((i & 8) != 0) {
            str4 = kHZQLabelContent.contentNum;
        }
        return kHZQLabelContent.copy(str, str2, str3, str4);
    }

    @NotNull
    public final String component1() {
        return this.lableId;
    }

    @NotNull
    public final String component2() {
        return this.lableName;
    }

    @NotNull
    public final String component3() {
        return this.image;
    }

    @NotNull
    public final String component4() {
        return this.contentNum;
    }

    @NotNull
    public final KHZQLabelContent copy(@NotNull String lableId, @NotNull String lableName, @NotNull String image, @NotNull String contentNum) {
        Intrinsics.m3923c(lableId, "lableId");
        Intrinsics.m3923c(lableName, "lableName");
        Intrinsics.m3923c(image, "image");
        Intrinsics.m3923c(contentNum, "contentNum");
        return new KHZQLabelContent(lableId, lableName, image, contentNum);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KHZQLabelContent)) {
            return false;
        }
        KHZQLabelContent kHZQLabelContent = (KHZQLabelContent) obj;
        return Intrinsics.m3933a((Object) this.lableId, (Object) kHZQLabelContent.lableId) && Intrinsics.m3933a((Object) this.lableName, (Object) kHZQLabelContent.lableName) && Intrinsics.m3933a((Object) this.image, (Object) kHZQLabelContent.image) && Intrinsics.m3933a((Object) this.contentNum, (Object) kHZQLabelContent.contentNum);
    }

    @NotNull
    public final String getContentNum() {
        return this.contentNum;
    }

    @NotNull
    public final String getImage() {
        return this.image;
    }

    @NotNull
    public final String getLableId() {
        return this.lableId;
    }

    @NotNull
    public final String getLableName() {
        return this.lableName;
    }

    public int hashCode() {
        return (((((this.lableId.hashCode() * 31) + this.lableName.hashCode()) * 31) + this.image.hashCode()) * 31) + this.contentNum.hashCode();
    }

    @NotNull
    public String toString() {
        return "KHZQLabelContent(lableId=" + this.lableId + ", lableName=" + this.lableName + ", image=" + this.image + ", contentNum=" + this.contentNum + ')';
    }
}
