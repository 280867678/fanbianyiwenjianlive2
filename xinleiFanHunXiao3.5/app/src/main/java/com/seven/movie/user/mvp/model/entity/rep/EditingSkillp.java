package com.seven.movie.user.mvp.model.entity.rep;

import com.alipay.sdk.widget.C1065j;
import com.amazonaws.mobileconnectors.p024s3.transferutility.TransferTable;
import com.seven.movie.commonservice.api.ApiConstant;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b5\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003¢\u0006\u0002\u0010\u0011J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0005HÆ\u0003J\t\u00105\u001a\u00020\u0005HÆ\u0003J\t\u00106\u001a\u00020\bHÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\bHÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\bHÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\u0081\u0001\u0010<\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u0003HÆ\u0001J\u0013\u0010=\u001a\u00020>2\b\u0010?\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010@\u001a\u00020\u0003HÖ\u0001J\t\u0010A\u001a\u00020\bHÖ\u0001R\u001a\u0010\u000e\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u000f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0013\"\u0004\b\u001f\u0010\u0015R\u001a\u0010\n\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0013\"\u0004\b%\u0010\u0015R\u001a\u0010\r\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0013\"\u0004\b'\u0010\u0015R\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0013\"\u0004\b)\u0010\u0015R\u001a\u0010\f\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010!\"\u0004\b+\u0010#R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010!\"\u0004\b-\u0010#R\u001a\u0010\u0010\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0013\"\u0004\b/\u0010\u0015¨\u0006B"}, m104d2 = {"Lcom/seven/movie/user/mvp/model/entity/rep/EditingSkillp;", "", "id", "", "gmtCreate", "Ljava/util/Date;", "gmtModified", "title", "", "orderNum", "imgUrl", "targetType", "targetValue", TransferTable.COLUMN_STATE, "brandId", "channelId", "type", "(ILjava/util/Date;Ljava/util/Date;Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;IIII)V", "getBrandId", "()I", "setBrandId", "(I)V", "getChannelId", "setChannelId", "getGmtCreate", "()Ljava/util/Date;", "setGmtCreate", "(Ljava/util/Date;)V", "getGmtModified", "setGmtModified", "getId", "setId", "getImgUrl", "()Ljava/lang/String;", "setImgUrl", "(Ljava/lang/String;)V", "getOrderNum", "setOrderNum", "getState", "setState", "getTargetType", "setTargetType", "getTargetValue", "setTargetValue", "getTitle", C1065j.f695d, "getType", "setType", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", ApiConstant.SEARCH_RESULT.OTHER, "hashCode", "toString", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class EditingSkillp {
    private int brandId;
    private int channelId;
    @NotNull
    private Date gmtCreate;
    @NotNull
    private Date gmtModified;

    /* renamed from: id */
    private int f3046id;
    @NotNull
    private String imgUrl;
    private int orderNum;
    private int state;
    private int targetType;
    @NotNull
    private String targetValue;
    @NotNull
    private String title;
    private int type;

    public final int component1() {
        return this.f3046id;
    }

    public final int component10() {
        return this.brandId;
    }

    public final int component11() {
        return this.channelId;
    }

    public final int component12() {
        return this.type;
    }

    @NotNull
    public final Date component2() {
        return this.gmtCreate;
    }

    @NotNull
    public final Date component3() {
        return this.gmtModified;
    }

    @NotNull
    public final String component4() {
        return this.title;
    }

    public final int component5() {
        return this.orderNum;
    }

    @NotNull
    public final String component6() {
        return this.imgUrl;
    }

    public final int component7() {
        return this.targetType;
    }

    @NotNull
    public final String component8() {
        return this.targetValue;
    }

    public final int component9() {
        return this.state;
    }

    @NotNull
    public final EditingSkillp copy(int i, @NotNull Date gmtCreate, @NotNull Date gmtModified, @NotNull String title, int i2, @NotNull String imgUrl, int i3, @NotNull String targetValue, int i4, int i5, int i6, int i7) {
        Intrinsics.checkNotNullParameter(gmtCreate, "gmtCreate");
        Intrinsics.checkNotNullParameter(gmtModified, "gmtModified");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(imgUrl, "imgUrl");
        Intrinsics.checkNotNullParameter(targetValue, "targetValue");
        return new EditingSkillp(i, gmtCreate, gmtModified, title, i2, imgUrl, i3, targetValue, i4, i5, i6, i7);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EditingSkillp)) {
            return false;
        }
        EditingSkillp editingSkillp = (EditingSkillp) obj;
        return this.f3046id == editingSkillp.f3046id && Intrinsics.areEqual(this.gmtCreate, editingSkillp.gmtCreate) && Intrinsics.areEqual(this.gmtModified, editingSkillp.gmtModified) && Intrinsics.areEqual(this.title, editingSkillp.title) && this.orderNum == editingSkillp.orderNum && Intrinsics.areEqual(this.imgUrl, editingSkillp.imgUrl) && this.targetType == editingSkillp.targetType && Intrinsics.areEqual(this.targetValue, editingSkillp.targetValue) && this.state == editingSkillp.state && this.brandId == editingSkillp.brandId && this.channelId == editingSkillp.channelId && this.type == editingSkillp.type;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        int hashCode7;
        hashCode = Integer.valueOf(this.f3046id).hashCode();
        int i = hashCode * 31;
        Date date = this.gmtCreate;
        int i2 = 0;
        int hashCode8 = (i + (date != null ? date.hashCode() : 0)) * 31;
        Date date2 = this.gmtModified;
        int hashCode9 = (hashCode8 + (date2 != null ? date2.hashCode() : 0)) * 31;
        String str = this.title;
        int hashCode10 = str != null ? str.hashCode() : 0;
        hashCode2 = Integer.valueOf(this.orderNum).hashCode();
        int i3 = (((hashCode9 + hashCode10) * 31) + hashCode2) * 31;
        String str2 = this.imgUrl;
        int hashCode11 = str2 != null ? str2.hashCode() : 0;
        hashCode3 = Integer.valueOf(this.targetType).hashCode();
        int i4 = (((i3 + hashCode11) * 31) + hashCode3) * 31;
        String str3 = this.targetValue;
        if (str3 != null) {
            i2 = str3.hashCode();
        }
        hashCode4 = Integer.valueOf(this.state).hashCode();
        hashCode5 = Integer.valueOf(this.brandId).hashCode();
        hashCode6 = Integer.valueOf(this.channelId).hashCode();
        hashCode7 = Integer.valueOf(this.type).hashCode();
        return ((((((((i4 + i2) * 31) + hashCode4) * 31) + hashCode5) * 31) + hashCode6) * 31) + hashCode7;
    }

    @NotNull
    public String toString() {
        return "EditingSkillp(id=" + this.f3046id + ", gmtCreate=" + this.gmtCreate + ", gmtModified=" + this.gmtModified + ", title=" + this.title + ", orderNum=" + this.orderNum + ", imgUrl=" + this.imgUrl + ", targetType=" + this.targetType + ", targetValue=" + this.targetValue + ", state=" + this.state + ", brandId=" + this.brandId + ", channelId=" + this.channelId + ", type=" + this.type + ")";
    }

    public EditingSkillp(int i, @NotNull Date gmtCreate, @NotNull Date gmtModified, @NotNull String title, int i2, @NotNull String imgUrl, int i3, @NotNull String targetValue, int i4, int i5, int i6, int i7) {
        Intrinsics.checkNotNullParameter(gmtCreate, "gmtCreate");
        Intrinsics.checkNotNullParameter(gmtModified, "gmtModified");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(imgUrl, "imgUrl");
        Intrinsics.checkNotNullParameter(targetValue, "targetValue");
        this.f3046id = i;
        this.gmtCreate = gmtCreate;
        this.gmtModified = gmtModified;
        this.title = title;
        this.orderNum = i2;
        this.imgUrl = imgUrl;
        this.targetType = i3;
        this.targetValue = targetValue;
        this.state = i4;
        this.brandId = i5;
        this.channelId = i6;
        this.type = i7;
    }

    public final int getId() {
        return this.f3046id;
    }

    public final void setId(int i) {
        this.f3046id = i;
    }

    @NotNull
    public final Date getGmtCreate() {
        return this.gmtCreate;
    }

    public final void setGmtCreate(@NotNull Date date) {
        Intrinsics.checkNotNullParameter(date, "<set-?>");
        this.gmtCreate = date;
    }

    @NotNull
    public final Date getGmtModified() {
        return this.gmtModified;
    }

    public final void setGmtModified(@NotNull Date date) {
        Intrinsics.checkNotNullParameter(date, "<set-?>");
        this.gmtModified = date;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final void setTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    public final int getOrderNum() {
        return this.orderNum;
    }

    public final void setOrderNum(int i) {
        this.orderNum = i;
    }

    @NotNull
    public final String getImgUrl() {
        return this.imgUrl;
    }

    public final void setImgUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.imgUrl = str;
    }

    public final int getTargetType() {
        return this.targetType;
    }

    public final void setTargetType(int i) {
        this.targetType = i;
    }

    @NotNull
    public final String getTargetValue() {
        return this.targetValue;
    }

    public final void setTargetValue(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.targetValue = str;
    }

    public final int getState() {
        return this.state;
    }

    public final void setState(int i) {
        this.state = i;
    }

    public final int getBrandId() {
        return this.brandId;
    }

    public final void setBrandId(int i) {
        this.brandId = i;
    }

    public final int getChannelId() {
        return this.channelId;
    }

    public final void setChannelId(int i) {
        this.channelId = i;
    }

    public final int getType() {
        return this.type;
    }

    public final void setType(int i) {
        this.type = i;
    }
}
