package com.hex.wanshiwu.v2.nidongde.avfan.api.model.response;

import com.hex.wanshiwu.v2.config.AppConst;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AVFYuanChuangResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.AVFYuanChuangModel */
/* loaded from: classes2.dex */
public final class AVFYuanChuangModel {
    public final int contentId;
    @NotNull
    public final String contentName;
    @NotNull
    public final String headImg;
    @NotNull
    public final String info;
    @NotNull
    public final List<AVFVideo> videoList;
    public final int videoNum;

    public AVFYuanChuangModel(int i, @NotNull String contentName, @NotNull String headImg, @NotNull String info, int i2, @NotNull List<AVFVideo> videoList) {
        Intrinsics.m3923c(contentName, "contentName");
        Intrinsics.m3923c(headImg, "headImg");
        Intrinsics.m3923c(info, "info");
        Intrinsics.m3923c(videoList, "videoList");
        this.contentId = i;
        this.contentName = contentName;
        this.headImg = headImg;
        this.info = info;
        this.videoNum = i2;
        this.videoList = videoList;
    }

    public static /* synthetic */ AVFYuanChuangModel copy$default(AVFYuanChuangModel aVFYuanChuangModel, int i, String str, String str2, String str3, int i2, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = aVFYuanChuangModel.contentId;
        }
        if ((i3 & 2) != 0) {
            str = aVFYuanChuangModel.contentName;
        }
        String str4 = str;
        if ((i3 & 4) != 0) {
            str2 = aVFYuanChuangModel.headImg;
        }
        String str5 = str2;
        if ((i3 & 8) != 0) {
            str3 = aVFYuanChuangModel.info;
        }
        String str6 = str3;
        if ((i3 & 16) != 0) {
            i2 = aVFYuanChuangModel.videoNum;
        }
        int i4 = i2;
        List<AVFVideo> list2 = list;
        if ((i3 & 32) != 0) {
            list2 = aVFYuanChuangModel.videoList;
        }
        return aVFYuanChuangModel.copy(i, str4, str5, str6, i4, list2);
    }

    public final int component1() {
        return this.contentId;
    }

    @NotNull
    public final String component2() {
        return this.contentName;
    }

    @NotNull
    public final String component3() {
        return this.headImg;
    }

    @NotNull
    public final String component4() {
        return this.info;
    }

    public final int component5() {
        return this.videoNum;
    }

    @NotNull
    public final List<AVFVideo> component6() {
        return this.videoList;
    }

    @NotNull
    public final AVFYuanChuangModel copy(int i, @NotNull String contentName, @NotNull String headImg, @NotNull String info, int i2, @NotNull List<AVFVideo> videoList) {
        Intrinsics.m3923c(contentName, "contentName");
        Intrinsics.m3923c(headImg, "headImg");
        Intrinsics.m3923c(info, "info");
        Intrinsics.m3923c(videoList, "videoList");
        return new AVFYuanChuangModel(i, contentName, headImg, info, i2, videoList);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AVFYuanChuangModel)) {
            return false;
        }
        AVFYuanChuangModel aVFYuanChuangModel = (AVFYuanChuangModel) obj;
        return this.contentId == aVFYuanChuangModel.contentId && Intrinsics.m3933a((Object) this.contentName, (Object) aVFYuanChuangModel.contentName) && Intrinsics.m3933a((Object) this.headImg, (Object) aVFYuanChuangModel.headImg) && Intrinsics.m3933a((Object) this.info, (Object) aVFYuanChuangModel.info) && this.videoNum == aVFYuanChuangModel.videoNum && Intrinsics.m3933a(this.videoList, aVFYuanChuangModel.videoList);
    }

    @NotNull
    public final String getActorImg() {
        return "LSJ_IMG:" + ((Object) AppConst.AVFConfig.f28758f) + '/' + this.headImg;
    }

    public final int getContentId() {
        return this.contentId;
    }

    @NotNull
    public final String getContentName() {
        return this.contentName;
    }

    @NotNull
    public final String getHeadImg() {
        return this.headImg;
    }

    @NotNull
    public final String getInfo() {
        return this.info;
    }

    @NotNull
    public final List<AVFVideo> getVideoList() {
        return this.videoList;
    }

    public final int getVideoNum() {
        return this.videoNum;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        hashCode = Integer.valueOf(this.contentId).hashCode();
        hashCode2 = Integer.valueOf(this.videoNum).hashCode();
        return (((((((((hashCode * 31) + this.contentName.hashCode()) * 31) + this.headImg.hashCode()) * 31) + this.info.hashCode()) * 31) + hashCode2) * 31) + this.videoList.hashCode();
    }

    @NotNull
    public String toString() {
        return "AVFYuanChuangModel(contentId=" + this.contentId + ", contentName=" + this.contentName + ", headImg=" + this.headImg + ", info=" + this.info + ", videoNum=" + this.videoNum + ", videoList=" + this.videoList + ')';
    }
}
