package com.hex.wanshiwu.v2.nidongde.lsj.api.model.response;

import com.hex.wanshiwu.v2.config.AppConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LSJCategoriesResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJCategory */
/* loaded from: classes2.dex */
public final class LSJCategory {
    public final int choiceId;
    @NotNull
    public final String choiceTitle;
    @NotNull
    public final String coverImg;
    @NotNull

    /* renamed from: id */
    public final String f30452id;
    public final int newVideoNum;
    public final int videoNum;

    public LSJCategory(@NotNull String id, int i, @NotNull String choiceTitle, @NotNull String coverImg, int i2, int i3) {
        Intrinsics.m3923c(id, "id");
        Intrinsics.m3923c(choiceTitle, "choiceTitle");
        Intrinsics.m3923c(coverImg, "coverImg");
        this.f30452id = id;
        this.choiceId = i;
        this.choiceTitle = choiceTitle;
        this.coverImg = coverImg;
        this.videoNum = i2;
        this.newVideoNum = i3;
    }

    public static /* synthetic */ LSJCategory copy$default(LSJCategory lSJCategory, String str, int i, String str2, String str3, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = lSJCategory.f30452id;
        }
        if ((i4 & 2) != 0) {
            i = lSJCategory.choiceId;
        }
        int i5 = i;
        if ((i4 & 4) != 0) {
            str2 = lSJCategory.choiceTitle;
        }
        String str4 = str2;
        if ((i4 & 8) != 0) {
            str3 = lSJCategory.coverImg;
        }
        String str5 = str3;
        if ((i4 & 16) != 0) {
            i2 = lSJCategory.videoNum;
        }
        int i6 = i2;
        if ((i4 & 32) != 0) {
            i3 = lSJCategory.newVideoNum;
        }
        return lSJCategory.copy(str, i5, str4, str5, i6, i3);
    }

    @NotNull
    public final String component1() {
        return this.f30452id;
    }

    public final int component2() {
        return this.choiceId;
    }

    @NotNull
    public final String component3() {
        return this.choiceTitle;
    }

    @NotNull
    public final String component4() {
        return this.coverImg;
    }

    public final int component5() {
        return this.videoNum;
    }

    public final int component6() {
        return this.newVideoNum;
    }

    @NotNull
    public final LSJCategory copy(@NotNull String id, int i, @NotNull String choiceTitle, @NotNull String coverImg, int i2, int i3) {
        Intrinsics.m3923c(id, "id");
        Intrinsics.m3923c(choiceTitle, "choiceTitle");
        Intrinsics.m3923c(coverImg, "coverImg");
        return new LSJCategory(id, i, choiceTitle, coverImg, i2, i3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LSJCategory)) {
            return false;
        }
        LSJCategory lSJCategory = (LSJCategory) obj;
        return Intrinsics.m3933a((Object) this.f30452id, (Object) lSJCategory.f30452id) && this.choiceId == lSJCategory.choiceId && Intrinsics.m3933a((Object) this.choiceTitle, (Object) lSJCategory.choiceTitle) && Intrinsics.m3933a((Object) this.coverImg, (Object) lSJCategory.coverImg) && this.videoNum == lSJCategory.videoNum && this.newVideoNum == lSJCategory.newVideoNum;
    }

    public final int getChoiceId() {
        return this.choiceId;
    }

    @NotNull
    public final String getChoiceTitle() {
        return this.choiceTitle;
    }

    @NotNull
    public final String getCoverImg() {
        return this.coverImg;
    }

    @NotNull
    public final String getCoverImgUrl() {
        return "LSJ_IMG:" + ((Object) AppConst.LSJConfig.f28820e) + '/' + this.coverImg + "?m=1&w=600";
    }

    @NotNull
    public final String getId() {
        return this.f30452id;
    }

    public final int getNewVideoNum() {
        return this.newVideoNum;
    }

    public final int getVideoNum() {
        return this.videoNum;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        hashCode = Integer.valueOf(this.choiceId).hashCode();
        hashCode2 = Integer.valueOf(this.videoNum).hashCode();
        hashCode3 = Integer.valueOf(this.newVideoNum).hashCode();
        return (((((((((this.f30452id.hashCode() * 31) + hashCode) * 31) + this.choiceTitle.hashCode()) * 31) + this.coverImg.hashCode()) * 31) + hashCode2) * 31) + hashCode3;
    }

    @NotNull
    public String toString() {
        return "LSJCategory(id=" + this.f30452id + ", choiceId=" + this.choiceId + ", choiceTitle=" + this.choiceTitle + ", coverImg=" + this.coverImg + ", videoNum=" + this.videoNum + ", newVideoNum=" + this.newVideoNum + ')';
    }
}
