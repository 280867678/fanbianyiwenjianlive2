package com.seven.movie.community.mvp.model.entity.rep;

import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.community.bean.rep.PageResponse;
import com.seven.movie.commonservice.community.bean.rep.TagDto;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\bC\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BÅ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\u0018J\t\u0010F\u001a\u00020\u0003HÆ\u0003J\u0010\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010&J\u000b\u0010H\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0010\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010&J\u000b\u0010J\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000f\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010P\u001a\u00020\u0003HÆ\u0003J\t\u0010Q\u001a\u00020\u0003HÆ\u0003J\t\u0010R\u001a\u00020\u0003HÆ\u0003J\t\u0010S\u001a\u00020\u0003HÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010V\u001a\u00020\u0003HÆ\u0003J\t\u0010W\u001a\u00020\u0003HÆ\u0003J\u0006\u0010X\u001a\u00020YJÜ\u0001\u0010Z\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t2\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010[J\u0013\u0010\\\u001a\u00020]2\b\u0010^\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010_\u001a\u00020\u0003HÖ\u0001J\t\u0010`\u001a\u00020\tHÖ\u0001R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001e\"\u0004\b\"\u0010 R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001a\"\u0004\b$\u0010\u001cR\u001e\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010)\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u001a\"\u0004\b+\u0010\u001cR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u001e\"\u0004\b-\u0010 R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u001a\"\u0004\b/\u0010\u001cR\u001c\u0010\n\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u001a\"\u0004\b1\u0010\u001cR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u001e\"\u0004\b3\u0010 R\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u001e\"\u0004\b5\u0010 R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u001a\"\u0004\b7\u0010\u001cR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u001e\"\u0004\b9\u0010 R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u001a\"\u0004\b;\u0010\u001cR \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\u001e\"\u0004\bA\u0010 R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010\u001a\"\u0004\bC\u0010\u001cR\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010)\u001a\u0004\bD\u0010&\"\u0004\bE\u0010(¨\u0006a"}, m104d2 = {"Lcom/seven/movie/community/mvp/model/entity/rep/PageEditRep;", "", "id", "", "upId", "postsType", "postsMsgType", "brandId", "postsTitle", "", "postsContent", "postsStatus", "auditStatus", "duration", "coverImg", "videoPayNum", "imgSet", "auditRefushMsg", "tagIds", "tagList", "", "Lcom/seven/movie/commonservice/community/bean/rep/TagDto;", "upTime", "gmtModified", "(IIIIILjava/lang/String;Ljava/lang/String;IILjava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getAuditRefushMsg", "()Ljava/lang/String;", "setAuditRefushMsg", "(Ljava/lang/String;)V", "getAuditStatus", "()I", "setAuditStatus", "(I)V", "getBrandId", "setBrandId", "getCoverImg", "setCoverImg", "getDuration", "()Ljava/lang/Integer;", "setDuration", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getGmtModified", "setGmtModified", "getId", "setId", "getImgSet", "setImgSet", "getPostsContent", "setPostsContent", "getPostsMsgType", "setPostsMsgType", "getPostsStatus", "setPostsStatus", "getPostsTitle", "setPostsTitle", "getPostsType", "setPostsType", "getTagIds", "setTagIds", "getTagList", "()Ljava/util/List;", "setTagList", "(Ljava/util/List;)V", "getUpId", "setUpId", "getUpTime", "setUpTime", "getVideoPayNum", "setVideoPayNum", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "convertPageResponse", "Lcom/seven/movie/commonservice/community/bean/rep/PageResponse;", "copy", "(IIIIILjava/lang/String;Ljava/lang/String;IILjava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)Lcom/seven/movie/community/mvp/model/entity/rep/PageEditRep;", "equals", "", ApiConstant.SEARCH_RESULT.OTHER, "hashCode", "toString", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class PageEditRep {
    @Nullable
    private String auditRefushMsg;
    private int auditStatus;
    private int brandId;
    @Nullable
    private String coverImg;
    @Nullable
    private Integer duration;
    @Nullable
    private String gmtModified;

    /* renamed from: id */
    private int f2014id;
    @Nullable
    private String imgSet;
    @Nullable
    private String postsContent;
    private int postsMsgType;
    private int postsStatus;
    @Nullable
    private String postsTitle;
    private int postsType;
    @Nullable
    private String tagIds;
    @NotNull
    private List<TagDto> tagList;
    private int upId;
    @Nullable
    private String upTime;
    @Nullable
    private Integer videoPayNum;

    public final int component1() {
        return this.f2014id;
    }

    @Nullable
    public final Integer component10() {
        return this.duration;
    }

    @Nullable
    public final String component11() {
        return this.coverImg;
    }

    @Nullable
    public final Integer component12() {
        return this.videoPayNum;
    }

    @Nullable
    public final String component13() {
        return this.imgSet;
    }

    @Nullable
    public final String component14() {
        return this.auditRefushMsg;
    }

    @Nullable
    public final String component15() {
        return this.tagIds;
    }

    @NotNull
    public final List<TagDto> component16() {
        return this.tagList;
    }

    @Nullable
    public final String component17() {
        return this.upTime;
    }

    @Nullable
    public final String component18() {
        return this.gmtModified;
    }

    public final int component2() {
        return this.upId;
    }

    public final int component3() {
        return this.postsType;
    }

    public final int component4() {
        return this.postsMsgType;
    }

    public final int component5() {
        return this.brandId;
    }

    @Nullable
    public final String component6() {
        return this.postsTitle;
    }

    @Nullable
    public final String component7() {
        return this.postsContent;
    }

    public final int component8() {
        return this.postsStatus;
    }

    public final int component9() {
        return this.auditStatus;
    }

    @NotNull
    public final PageEditRep copy(int i, int i2, int i3, int i4, int i5, @Nullable String str, @Nullable String str2, int i6, int i7, @Nullable Integer num, @Nullable String str3, @Nullable Integer num2, @Nullable String str4, @Nullable String str5, @Nullable String str6, @NotNull List<TagDto> tagList, @Nullable String str7, @Nullable String str8) {
        Intrinsics.checkNotNullParameter(tagList, "tagList");
        return new PageEditRep(i, i2, i3, i4, i5, str, str2, i6, i7, num, str3, num2, str4, str5, str6, tagList, str7, str8);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PageEditRep)) {
            return false;
        }
        PageEditRep pageEditRep = (PageEditRep) obj;
        return this.f2014id == pageEditRep.f2014id && this.upId == pageEditRep.upId && this.postsType == pageEditRep.postsType && this.postsMsgType == pageEditRep.postsMsgType && this.brandId == pageEditRep.brandId && Intrinsics.areEqual(this.postsTitle, pageEditRep.postsTitle) && Intrinsics.areEqual(this.postsContent, pageEditRep.postsContent) && this.postsStatus == pageEditRep.postsStatus && this.auditStatus == pageEditRep.auditStatus && Intrinsics.areEqual(this.duration, pageEditRep.duration) && Intrinsics.areEqual(this.coverImg, pageEditRep.coverImg) && Intrinsics.areEqual(this.videoPayNum, pageEditRep.videoPayNum) && Intrinsics.areEqual(this.imgSet, pageEditRep.imgSet) && Intrinsics.areEqual(this.auditRefushMsg, pageEditRep.auditRefushMsg) && Intrinsics.areEqual(this.tagIds, pageEditRep.tagIds) && Intrinsics.areEqual(this.tagList, pageEditRep.tagList) && Intrinsics.areEqual(this.upTime, pageEditRep.upTime) && Intrinsics.areEqual(this.gmtModified, pageEditRep.gmtModified);
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        int hashCode7;
        hashCode = Integer.valueOf(this.f2014id).hashCode();
        hashCode2 = Integer.valueOf(this.upId).hashCode();
        hashCode3 = Integer.valueOf(this.postsType).hashCode();
        hashCode4 = Integer.valueOf(this.postsMsgType).hashCode();
        hashCode5 = Integer.valueOf(this.brandId).hashCode();
        int i = ((((((((hashCode * 31) + hashCode2) * 31) + hashCode3) * 31) + hashCode4) * 31) + hashCode5) * 31;
        String str = this.postsTitle;
        int i2 = 0;
        int hashCode8 = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.postsContent;
        int hashCode9 = str2 != null ? str2.hashCode() : 0;
        hashCode6 = Integer.valueOf(this.postsStatus).hashCode();
        hashCode7 = Integer.valueOf(this.auditStatus).hashCode();
        int i3 = (((((hashCode8 + hashCode9) * 31) + hashCode6) * 31) + hashCode7) * 31;
        Integer num = this.duration;
        int hashCode10 = (i3 + (num != null ? num.hashCode() : 0)) * 31;
        String str3 = this.coverImg;
        int hashCode11 = (hashCode10 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Integer num2 = this.videoPayNum;
        int hashCode12 = (hashCode11 + (num2 != null ? num2.hashCode() : 0)) * 31;
        String str4 = this.imgSet;
        int hashCode13 = (hashCode12 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.auditRefushMsg;
        int hashCode14 = (hashCode13 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.tagIds;
        int hashCode15 = (hashCode14 + (str6 != null ? str6.hashCode() : 0)) * 31;
        List<TagDto> list = this.tagList;
        int hashCode16 = (hashCode15 + (list != null ? list.hashCode() : 0)) * 31;
        String str7 = this.upTime;
        int hashCode17 = (hashCode16 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.gmtModified;
        if (str8 != null) {
            i2 = str8.hashCode();
        }
        return hashCode17 + i2;
    }

    @NotNull
    public String toString() {
        return "PageEditRep(id=" + this.f2014id + ", upId=" + this.upId + ", postsType=" + this.postsType + ", postsMsgType=" + this.postsMsgType + ", brandId=" + this.brandId + ", postsTitle=" + this.postsTitle + ", postsContent=" + this.postsContent + ", postsStatus=" + this.postsStatus + ", auditStatus=" + this.auditStatus + ", duration=" + this.duration + ", coverImg=" + this.coverImg + ", videoPayNum=" + this.videoPayNum + ", imgSet=" + this.imgSet + ", auditRefushMsg=" + this.auditRefushMsg + ", tagIds=" + this.tagIds + ", tagList=" + this.tagList + ", upTime=" + this.upTime + ", gmtModified=" + this.gmtModified + ")";
    }

    public PageEditRep(int i, int i2, int i3, int i4, int i5, @Nullable String str, @Nullable String str2, int i6, int i7, @Nullable Integer num, @Nullable String str3, @Nullable Integer num2, @Nullable String str4, @Nullable String str5, @Nullable String str6, @NotNull List<TagDto> tagList, @Nullable String str7, @Nullable String str8) {
        Intrinsics.checkNotNullParameter(tagList, "tagList");
        this.f2014id = i;
        this.upId = i2;
        this.postsType = i3;
        this.postsMsgType = i4;
        this.brandId = i5;
        this.postsTitle = str;
        this.postsContent = str2;
        this.postsStatus = i6;
        this.auditStatus = i7;
        this.duration = num;
        this.coverImg = str3;
        this.videoPayNum = num2;
        this.imgSet = str4;
        this.auditRefushMsg = str5;
        this.tagIds = str6;
        this.tagList = tagList;
        this.upTime = str7;
        this.gmtModified = str8;
    }

    public final int getId() {
        return this.f2014id;
    }

    public final void setId(int i) {
        this.f2014id = i;
    }

    public final int getUpId() {
        return this.upId;
    }

    public final void setUpId(int i) {
        this.upId = i;
    }

    public final int getPostsType() {
        return this.postsType;
    }

    public final void setPostsType(int i) {
        this.postsType = i;
    }

    public final int getPostsMsgType() {
        return this.postsMsgType;
    }

    public final void setPostsMsgType(int i) {
        this.postsMsgType = i;
    }

    public final int getBrandId() {
        return this.brandId;
    }

    public final void setBrandId(int i) {
        this.brandId = i;
    }

    @Nullable
    public final String getPostsTitle() {
        return this.postsTitle;
    }

    public final void setPostsTitle(@Nullable String str) {
        this.postsTitle = str;
    }

    @Nullable
    public final String getPostsContent() {
        return this.postsContent;
    }

    public final void setPostsContent(@Nullable String str) {
        this.postsContent = str;
    }

    public final int getPostsStatus() {
        return this.postsStatus;
    }

    public final void setPostsStatus(int i) {
        this.postsStatus = i;
    }

    public final int getAuditStatus() {
        return this.auditStatus;
    }

    public final void setAuditStatus(int i) {
        this.auditStatus = i;
    }

    @Nullable
    public final Integer getDuration() {
        return this.duration;
    }

    public final void setDuration(@Nullable Integer num) {
        this.duration = num;
    }

    @Nullable
    public final String getCoverImg() {
        return this.coverImg;
    }

    public final void setCoverImg(@Nullable String str) {
        this.coverImg = str;
    }

    @Nullable
    public final Integer getVideoPayNum() {
        return this.videoPayNum;
    }

    public final void setVideoPayNum(@Nullable Integer num) {
        this.videoPayNum = num;
    }

    @Nullable
    public final String getImgSet() {
        return this.imgSet;
    }

    public final void setImgSet(@Nullable String str) {
        this.imgSet = str;
    }

    @Nullable
    public final String getAuditRefushMsg() {
        return this.auditRefushMsg;
    }

    public final void setAuditRefushMsg(@Nullable String str) {
        this.auditRefushMsg = str;
    }

    @Nullable
    public final String getTagIds() {
        return this.tagIds;
    }

    public final void setTagIds(@Nullable String str) {
        this.tagIds = str;
    }

    public /* synthetic */ PageEditRep(int i, int i2, int i3, int i4, int i5, String str, String str2, int i6, int i7, Integer num, String str3, Integer num2, String str4, String str5, String str6, List list, String str7, String str8, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3, i4, i5, (i8 & 32) != 0 ? null : str, (i8 & 64) != 0 ? null : str2, i6, i7, (i8 & 512) != 0 ? null : num, (i8 & 1024) != 0 ? null : str3, (i8 & 2048) != 0 ? null : num2, (i8 & 4096) != 0 ? null : str4, (i8 & 8192) != 0 ? null : str5, (i8 & 16384) != 0 ? null : str6, (32768 & i8) != 0 ? new ArrayList() : list, (65536 & i8) != 0 ? null : str7, (i8 & 131072) != 0 ? null : str8);
    }

    @NotNull
    public final List<TagDto> getTagList() {
        return this.tagList;
    }

    public final void setTagList(@NotNull List<TagDto> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.tagList = list;
    }

    @Nullable
    public final String getUpTime() {
        return this.upTime;
    }

    public final void setUpTime(@Nullable String str) {
        this.upTime = str;
    }

    @Nullable
    public final String getGmtModified() {
        return this.gmtModified;
    }

    public final void setGmtModified(@Nullable String str) {
        this.gmtModified = str;
    }

    @NotNull
    public final PageResponse convertPageResponse() {
        return new PageResponse(this.f2014id, this.upId, this.postsType, this.postsMsgType, this.brandId, this.postsTitle, this.postsContent, 0, "", "", this.coverImg, "", this.duration, this.videoPayNum, 0, this.tagIds, this.tagList, this.imgSet, this.upTime, null, null, 0, null, null, null, null, null, false, 201326592, null);
    }
}
