package com.qq.ssw.v2.nidongde.avfan.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: AVFYuanChuangResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.avfan.api.model.response.AVFYuanChuangModel */
/* loaded from: classes.dex */
public final class AVFYuanChuangModel {
    private final int contentId;
    private final String contentName;
    private final String headImg;
    private String imgBaseUrl;
    private final String info;
    private final List<AVFVideo> videoList;
    private final int videoNum;

    public AVFYuanChuangModel(int i, String str, String str2, String str3, int i2, List<AVFVideo> list, String str4) {
        C5964j.m2153e(str, "contentName");
        C5964j.m2153e(str2, "headImg");
        C5964j.m2153e(str3, "info");
        C5964j.m2153e(list, "videoList");
        C5964j.m2153e(str4, "imgBaseUrl");
        this.contentId = i;
        this.contentName = str;
        this.headImg = str2;
        this.info = str3;
        this.videoNum = i2;
        this.videoList = list;
        this.imgBaseUrl = str4;
    }

    public static /* synthetic */ AVFYuanChuangModel copy$default(AVFYuanChuangModel aVFYuanChuangModel, int i, String str, String str2, String str3, int i2, List list, String str4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = aVFYuanChuangModel.contentId;
        }
        if ((i3 & 2) != 0) {
            str = aVFYuanChuangModel.contentName;
        }
        String str5 = str;
        if ((i3 & 4) != 0) {
            str2 = aVFYuanChuangModel.headImg;
        }
        String str6 = str2;
        if ((i3 & 8) != 0) {
            str3 = aVFYuanChuangModel.info;
        }
        String str7 = str3;
        if ((i3 & 16) != 0) {
            i2 = aVFYuanChuangModel.videoNum;
        }
        int i4 = i2;
        List<AVFVideo> list2 = list;
        if ((i3 & 32) != 0) {
            list2 = aVFYuanChuangModel.videoList;
        }
        List list3 = list2;
        if ((i3 & 64) != 0) {
            str4 = aVFYuanChuangModel.imgBaseUrl;
        }
        return aVFYuanChuangModel.copy(i, str5, str6, str7, i4, list3, str4);
    }

    public final int component1() {
        return this.contentId;
    }

    public final String component2() {
        return this.contentName;
    }

    public final String component3() {
        return this.headImg;
    }

    public final String component4() {
        return this.info;
    }

    public final int component5() {
        return this.videoNum;
    }

    public final List<AVFVideo> component6() {
        return this.videoList;
    }

    public final String component7() {
        return this.imgBaseUrl;
    }

    public final AVFYuanChuangModel copy(int i, String str, String str2, String str3, int i2, List<AVFVideo> list, String str4) {
        C5964j.m2153e(str, "contentName");
        C5964j.m2153e(str2, "headImg");
        C5964j.m2153e(str3, "info");
        C5964j.m2153e(list, "videoList");
        C5964j.m2153e(str4, "imgBaseUrl");
        return new AVFYuanChuangModel(i, str, str2, str3, i2, list, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AVFYuanChuangModel)) {
            return false;
        }
        AVFYuanChuangModel aVFYuanChuangModel = (AVFYuanChuangModel) obj;
        return this.contentId == aVFYuanChuangModel.contentId && C5964j.m2157a(this.contentName, aVFYuanChuangModel.contentName) && C5964j.m2157a(this.headImg, aVFYuanChuangModel.headImg) && C5964j.m2157a(this.info, aVFYuanChuangModel.info) && this.videoNum == aVFYuanChuangModel.videoNum && C5964j.m2157a(this.videoList, aVFYuanChuangModel.videoList) && C5964j.m2157a(this.imgBaseUrl, aVFYuanChuangModel.imgBaseUrl);
    }

    public final String getActorImg() {
        StringBuilder T = outline.m3646T("LSJ_IMG:");
        T.append(this.imgBaseUrl);
        T.append('/');
        T.append(this.headImg);
        return T.toString();
    }

    public final int getContentId() {
        return this.contentId;
    }

    public final String getContentName() {
        return this.contentName;
    }

    public final String getHeadImg() {
        return this.headImg;
    }

    public final String getImgBaseUrl() {
        return this.imgBaseUrl;
    }

    public final String getInfo() {
        return this.info;
    }

    public final List<AVFVideo> getVideoList() {
        return this.videoList;
    }

    public final int getVideoNum() {
        return this.videoNum;
    }

    public int hashCode() {
        return this.imgBaseUrl.hashCode() + outline.m3632d0(this.videoList, outline.m3637b(this.videoNum, outline.m3647S(this.info, outline.m3647S(this.headImg, outline.m3647S(this.contentName, Integer.hashCode(this.contentId) * 31, 31), 31), 31), 31), 31);
    }

    public final void setImgBaseUrl(String str) {
        C5964j.m2153e(str, "<set-?>");
        this.imgBaseUrl = str;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("AVFYuanChuangModel(contentId=");
        T.append(this.contentId);
        T.append(", contentName=");
        T.append(this.contentName);
        T.append(", headImg=");
        T.append(this.headImg);
        T.append(", info=");
        T.append(this.info);
        T.append(", videoNum=");
        T.append(this.videoNum);
        T.append(", videoList=");
        T.append(this.videoList);
        T.append(", imgBaseUrl=");
        return outline.m3654L(T, this.imgBaseUrl, ')');
    }

    public /* synthetic */ AVFYuanChuangModel(int i, String str, String str2, String str3, int i2, List list, String str4, int i3, DefaultConstructorMarker fVar) {
        this(i, str, str2, str3, i2, list, (i3 & 64) != 0 ? "" : str4);
    }
}
