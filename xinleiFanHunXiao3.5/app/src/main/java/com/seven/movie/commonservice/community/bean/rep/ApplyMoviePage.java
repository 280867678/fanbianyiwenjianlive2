package com.seven.movie.commonservice.community.bean.rep;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import com.common.use.util.GsonUtils;
import com.google.gson.reflect.TypeToken;
import com.seven.movie.commonservice.community.listener.EditListener;
import com.slzhibo.library.p115ui.view.widget.pop.basepopup.BasePopupFlag;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Parcelize
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b8\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002Bù\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0016\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0004¢\u0006\u0002\u0010\u001dJ\u0006\u0010Q\u001a\u00020RJ\u000e\u0010S\u001a\u00020R2\u0006\u0010T\u001a\u00020\u0004J\u0006\u0010U\u001a\u00020VJ\t\u0010W\u001a\u00020\u0004HÖ\u0001J\u0006\u0010X\u001a\u00020\u0004J\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00040\rJ\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00060[J\b\u0010\\\u001a\u00020]H\u0016J\u0006\u0010^\u001a\u00020]J\u000e\u0010_\u001a\u00020R2\u0006\u0010`\u001a\u00020\u0004J\u0016\u0010a\u001a\u00020R2\u000e\u0010b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\rJ\u0006\u0010c\u001a\u00020RJ\u0019\u0010d\u001a\u00020R2\u0006\u0010e\u001a\u00020f2\u0006\u0010g\u001a\u00020\u0004HÖ\u0001R\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\"\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\"\u001a\u0004\b'\u0010\u001f\"\u0004\b(\u0010!R\u001e\u0010\b\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\"\u001a\u0004\b)\u0010\u001f\"\u0004\b*\u0010!R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010$\"\u0004\b,\u0010&R\u001e\u0010\n\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\"\u001a\u0004\b-\u0010\u001f\"\u0004\b.\u0010!R\u001a\u0010\u000b\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001a\u0010\u001c\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00100\"\u0004\b4\u00102R\u0016\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010$\"\u0004\b6\u0010&R\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\"\u001a\u0004\b7\u0010\u001f\"\u0004\b8\u0010!R\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u0010\n\u0002\u0010=\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001a\u0010\u0012\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u00100\"\u0004\b?\u00102R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010$\"\u0004\bA\u0010&R\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\"\u001a\u0004\b\u0014\u0010\u001f\"\u0004\bB\u0010!R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010$\"\u0004\bD\u0010&R\u001e\u0010\u0015\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\"\u001a\u0004\bE\u0010\u001f\"\u0004\bF\u0010!R\u001a\u0010\u0016\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u00100\"\u0004\bH\u00102R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010$\"\u0004\bJ\u0010&R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u001e\u0010\u001a\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\"\u001a\u0004\bO\u0010\u001f\"\u0004\bP\u0010!¨\u0006h"}, m104d2 = {"Lcom/seven/movie/commonservice/community/bean/rep/ApplyMoviePage;", "Landroid/os/Parcelable;", "Lcom/seven/movie/commonservice/community/listener/EditListener;", "allBounty", "", "askContent", "", "askStatus", "askType", "auditRefushMsg", "auditStatus", "brandId", "communityData", "", "coverImg", "duration", "endTime", "", "id", "imgSet", "isLike", "replyId", "upId", "upTime", "userVo", "Lcom/seven/movie/commonservice/community/bean/rep/UserInfo;", "videoPayNum", "m3u8Format", "commentNum", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;ILjava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;ILjava/lang/String;Lcom/seven/movie/commonservice/community/bean/rep/UserInfo;Ljava/lang/Integer;Ljava/lang/String;I)V", "getAllBounty", "()Ljava/lang/Integer;", "setAllBounty", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getAskContent", "()Ljava/lang/String;", "setAskContent", "(Ljava/lang/String;)V", "getAskStatus", "setAskStatus", "getAskType", "setAskType", "getAuditRefushMsg", "setAuditRefushMsg", "getAuditStatus", "setAuditStatus", "getBrandId", "()I", "setBrandId", "(I)V", "getCommentNum", "setCommentNum", "getCoverImg", "setCoverImg", "getDuration", "setDuration", "getEndTime", "()Ljava/lang/Long;", "setEndTime", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getId", "setId", "getImgSet", "setImgSet", "setLike", "getM3u8Format", "setM3u8Format", "getReplyId", "setReplyId", "getUpId", "setUpId", "getUpTime", "setUpTime", "getUserVo", "()Lcom/seven/movie/commonservice/community/bean/rep/UserInfo;", "setUserVo", "(Lcom/seven/movie/commonservice/community/bean/rep/UserInfo;)V", "getVideoPayNum", "setVideoPayNum", "addCollect", "", "addMoney", "money", "convertPageResponse", "Lcom/seven/movie/commonservice/community/bean/rep/PageResponse;", "describeContents", "getAskMsgType", "getCommunityData", "getImageList", "", "isEnable", "", "isFinish", "setApplyMovie", "num", "setCommunityData", "datas", "subCollect", "writeToParcel", "parcel", "Landroid/os/Parcel;", "flags", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
@SuppressLint({"ParcelCreator"})
/* loaded from: classes10.dex */
public final class ApplyMoviePage implements Parcelable, EditListener {
    public static final Parcelable.Creator CREATOR = new Creator();
    @Nullable
    private Integer allBounty;
    @Nullable
    private String askContent;
    @Nullable
    private Integer askStatus;
    @Nullable
    private Integer askType;
    @Nullable
    private String auditRefushMsg;
    @Nullable
    private Integer auditStatus;
    private int brandId;
    private int commentNum;
    private List<Integer> communityData;
    @Nullable
    private String coverImg;
    @Nullable
    private Integer duration;
    @Nullable
    private Long endTime;

    /* renamed from: id */
    private int f1920id;
    @Nullable
    private String imgSet;
    @Nullable
    private Integer isLike;
    @Nullable
    private String m3u8Format;
    @Nullable
    private Integer replyId;
    private int upId;
    @Nullable
    private String upTime;
    @Nullable
    private UserInfo userVo;
    @Nullable
    private Integer videoPayNum;

    @Metadata(m106bv = {1, 0, 3}, m103k = 3, m102mv = {1, 4, 0})
    /* loaded from: classes10.dex */
    public static class Creator implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final Object createFromParcel(@NotNull Parcel in) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(in, "in");
            Integer valueOf = in.readInt() != 0 ? Integer.valueOf(in.readInt()) : null;
            String readString = in.readString();
            Integer valueOf2 = in.readInt() != 0 ? Integer.valueOf(in.readInt()) : null;
            Integer valueOf3 = in.readInt() != 0 ? Integer.valueOf(in.readInt()) : null;
            String readString2 = in.readString();
            Integer valueOf4 = in.readInt() != 0 ? Integer.valueOf(in.readInt()) : null;
            int readInt = in.readInt();
            if (in.readInt() != 0) {
                int readInt2 = in.readInt();
                arrayList = new ArrayList(readInt2);
                while (readInt2 != 0) {
                    arrayList.add(Integer.valueOf(in.readInt()));
                    readInt2--;
                }
            } else {
                arrayList = null;
            }
            return new ApplyMoviePage(valueOf, readString, valueOf2, valueOf3, readString2, valueOf4, readInt, arrayList, in.readString(), in.readInt() != 0 ? Integer.valueOf(in.readInt()) : null, in.readInt() != 0 ? Long.valueOf(in.readLong()) : null, in.readInt(), in.readString(), in.readInt() != 0 ? Integer.valueOf(in.readInt()) : null, in.readInt() != 0 ? Integer.valueOf(in.readInt()) : null, in.readInt(), in.readString(), in.readInt() != 0 ? (UserInfo) UserInfo.CREATOR.createFromParcel(in) : null, in.readInt() != 0 ? Integer.valueOf(in.readInt()) : null, in.readString(), in.readInt());
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public final Object[] newArray(int i) {
            return new ApplyMoviePage[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        Integer num = this.allBounty;
        if (num != null) {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        } else {
            parcel.writeInt(0);
        }
        parcel.writeString(this.askContent);
        Integer num2 = this.askStatus;
        if (num2 != null) {
            parcel.writeInt(1);
            parcel.writeInt(num2.intValue());
        } else {
            parcel.writeInt(0);
        }
        Integer num3 = this.askType;
        if (num3 != null) {
            parcel.writeInt(1);
            parcel.writeInt(num3.intValue());
        } else {
            parcel.writeInt(0);
        }
        parcel.writeString(this.auditRefushMsg);
        Integer num4 = this.auditStatus;
        if (num4 != null) {
            parcel.writeInt(1);
            parcel.writeInt(num4.intValue());
        } else {
            parcel.writeInt(0);
        }
        parcel.writeInt(this.brandId);
        List<Integer> list = this.communityData;
        if (list != null) {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            for (Integer num5 : list) {
                parcel.writeInt(num5.intValue());
            }
        } else {
            parcel.writeInt(0);
        }
        parcel.writeString(this.coverImg);
        Integer num6 = this.duration;
        if (num6 != null) {
            parcel.writeInt(1);
            parcel.writeInt(num6.intValue());
        } else {
            parcel.writeInt(0);
        }
        Long l = this.endTime;
        if (l != null) {
            parcel.writeInt(1);
            parcel.writeLong(l.longValue());
        } else {
            parcel.writeInt(0);
        }
        parcel.writeInt(this.f1920id);
        parcel.writeString(this.imgSet);
        Integer num7 = this.isLike;
        if (num7 != null) {
            parcel.writeInt(1);
            parcel.writeInt(num7.intValue());
        } else {
            parcel.writeInt(0);
        }
        Integer num8 = this.replyId;
        if (num8 != null) {
            parcel.writeInt(1);
            parcel.writeInt(num8.intValue());
        } else {
            parcel.writeInt(0);
        }
        parcel.writeInt(this.upId);
        parcel.writeString(this.upTime);
        UserInfo userInfo = this.userVo;
        if (userInfo != null) {
            parcel.writeInt(1);
            userInfo.writeToParcel(parcel, 0);
        } else {
            parcel.writeInt(0);
        }
        Integer num9 = this.videoPayNum;
        if (num9 != null) {
            parcel.writeInt(1);
            parcel.writeInt(num9.intValue());
        } else {
            parcel.writeInt(0);
        }
        parcel.writeString(this.m3u8Format);
        parcel.writeInt(this.commentNum);
    }

    public ApplyMoviePage(@Nullable Integer num, @Nullable String str, @Nullable Integer num2, @Nullable Integer num3, @Nullable String str2, @Nullable Integer num4, int i, @Nullable List<Integer> list, @Nullable String str3, @Nullable Integer num5, @Nullable Long l, int i2, @Nullable String str4, @Nullable Integer num6, @Nullable Integer num7, int i3, @Nullable String str5, @Nullable UserInfo userInfo, @Nullable Integer num8, @Nullable String str6, int i4) {
        this.allBounty = num;
        this.askContent = str;
        this.askStatus = num2;
        this.askType = num3;
        this.auditRefushMsg = str2;
        this.auditStatus = num4;
        this.brandId = i;
        this.communityData = list;
        this.coverImg = str3;
        this.duration = num5;
        this.endTime = l;
        this.f1920id = i2;
        this.imgSet = str4;
        this.isLike = num6;
        this.replyId = num7;
        this.upId = i3;
        this.upTime = str5;
        this.userVo = userInfo;
        this.videoPayNum = num8;
        this.m3u8Format = str6;
        this.commentNum = i4;
    }

    @Nullable
    public final Integer getAllBounty() {
        return this.allBounty;
    }

    public final void setAllBounty(@Nullable Integer num) {
        this.allBounty = num;
    }

    @Nullable
    public final String getAskContent() {
        return this.askContent;
    }

    public final void setAskContent(@Nullable String str) {
        this.askContent = str;
    }

    @Nullable
    public final Integer getAskStatus() {
        return this.askStatus;
    }

    public final void setAskStatus(@Nullable Integer num) {
        this.askStatus = num;
    }

    @Nullable
    public final Integer getAskType() {
        return this.askType;
    }

    public final void setAskType(@Nullable Integer num) {
        this.askType = num;
    }

    @Nullable
    public final String getAuditRefushMsg() {
        return this.auditRefushMsg;
    }

    public final void setAuditRefushMsg(@Nullable String str) {
        this.auditRefushMsg = str;
    }

    @Nullable
    public final Integer getAuditStatus() {
        return this.auditStatus;
    }

    public final void setAuditStatus(@Nullable Integer num) {
        this.auditStatus = num;
    }

    public final int getBrandId() {
        return this.brandId;
    }

    public final void setBrandId(int i) {
        this.brandId = i;
    }

    @Nullable
    public final String getCoverImg() {
        return this.coverImg;
    }

    public final void setCoverImg(@Nullable String str) {
        this.coverImg = str;
    }

    @Nullable
    public final Integer getDuration() {
        return this.duration;
    }

    public final void setDuration(@Nullable Integer num) {
        this.duration = num;
    }

    @Nullable
    public final Long getEndTime() {
        return this.endTime;
    }

    public final void setEndTime(@Nullable Long l) {
        this.endTime = l;
    }

    public final int getId() {
        return this.f1920id;
    }

    public final void setId(int i) {
        this.f1920id = i;
    }

    @Nullable
    public final String getImgSet() {
        return this.imgSet;
    }

    public final void setImgSet(@Nullable String str) {
        this.imgSet = str;
    }

    @Nullable
    public final Integer isLike() {
        return this.isLike;
    }

    public final void setLike(@Nullable Integer num) {
        this.isLike = num;
    }

    @Nullable
    public final Integer getReplyId() {
        return this.replyId;
    }

    public final void setReplyId(@Nullable Integer num) {
        this.replyId = num;
    }

    public final int getUpId() {
        return this.upId;
    }

    public final void setUpId(int i) {
        this.upId = i;
    }

    @Nullable
    public final String getUpTime() {
        return this.upTime;
    }

    public final void setUpTime(@Nullable String str) {
        this.upTime = str;
    }

    @Nullable
    public final UserInfo getUserVo() {
        return this.userVo;
    }

    public final void setUserVo(@Nullable UserInfo userInfo) {
        this.userVo = userInfo;
    }

    @Nullable
    public final Integer getVideoPayNum() {
        return this.videoPayNum;
    }

    public final void setVideoPayNum(@Nullable Integer num) {
        this.videoPayNum = num;
    }

    @Nullable
    public final String getM3u8Format() {
        return this.m3u8Format;
    }

    public final void setM3u8Format(@Nullable String str) {
        this.m3u8Format = str;
    }

    public /* synthetic */ ApplyMoviePage(Integer num, String str, Integer num2, Integer num3, String str2, Integer num4, int i, List list, String str3, Integer num5, Long l, int i2, String str4, Integer num6, Integer num7, int i3, String str5, UserInfo userInfo, Integer num8, String str6, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? null : num, (i5 & 2) != 0 ? null : str, (i5 & 4) != 0 ? null : num2, (i5 & 8) != 0 ? null : num3, (i5 & 16) != 0 ? null : str2, (i5 & 32) != 0 ? null : num4, i, (i5 & 128) != 0 ? null : list, (i5 & 256) != 0 ? null : str3, (i5 & 512) != 0 ? null : num5, (i5 & 1024) != 0 ? null : l, i2, (i5 & 4096) != 0 ? null : str4, (i5 & 8192) != 0 ? null : num6, (i5 & 16384) != 0 ? null : num7, i3, (65536 & i5) != 0 ? null : str5, (131072 & i5) != 0 ? null : userInfo, (262144 & i5) != 0 ? null : num8, (524288 & i5) != 0 ? null : str6, (i5 & 1048576) != 0 ? 0 : i4);
    }

    public final int getCommentNum() {
        return this.commentNum;
    }

    public final void setCommentNum(int i) {
        this.commentNum = i;
    }

    @NotNull
    public final List<String> getImageList() {
        String str = this.imgSet;
        if (str == null || str.length() == 0) {
            return new ArrayList();
        }
        try {
            Object fromJson = GsonUtils.fromJson(this.imgSet, new TypeToken<List<? extends String>>() { // from class: com.seven.movie.commonservice.community.bean.rep.ApplyMoviePage$getImageList$1
            }.getType());
            Intrinsics.checkNotNullExpressionValue(fromJson, "GsonUtils.fromJson<List<…<List<String>>() {}.type)");
            return (List) fromJson;
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList();
        }
    }

    @NotNull
    public final List<Integer> getCommunityData() {
        List<Integer> mutableListOf;
        List<Integer> list = this.communityData;
        if (list == null || list.isEmpty()) {
            mutableListOf = CollectionsKt__CollectionsKt.mutableListOf(0, 0, 0);
            this.communityData = mutableListOf;
            List<Integer> list2 = this.communityData;
            Intrinsics.checkNotNull(list2);
            return list2;
        }
        Intrinsics.checkNotNull(list);
        return list;
    }

    public final boolean isFinish() {
        Long l = this.endTime;
        return ((int) ((l != null ? l.longValue() : 0L) - System.currentTimeMillis())) <= 0;
    }

    public final void setCommunityData(@Nullable List<Integer> list) {
        List<Integer> mutableListOf;
        if (list == null || list.isEmpty()) {
            mutableListOf = CollectionsKt__CollectionsKt.mutableListOf(0, 0, 0);
            this.communityData = mutableListOf;
            return;
        }
        this.communityData = list;
    }

    @NotNull
    public final PageResponse convertPageResponse() {
        int i = this.f1920id;
        int i2 = this.upId;
        Integer num = this.askType;
        return new PageResponse(i, i2, num != null ? num.intValue() : 0, getAskMsgType(), this.brandId, "", this.askContent, 0, "", "", this.coverImg, "", this.duration, this.videoPayNum, 0, "", null, this.imgSet, this.upTime, this.userVo, null, this.isLike, null, this.m3u8Format, null, null, null, true, BasePopupFlag.AS_HEIGHT_AS_ANCHOR, null);
    }

    public final int getAskMsgType() {
        return getImageList().isEmpty() ^ true ? 1 : 2;
    }

    public final void addMoney(int i) {
        int intValue = getCommunityData().get(2).intValue() + i;
        List<Integer> list = this.communityData;
        if (list != null) {
            list.set(2, Integer.valueOf(intValue));
        }
    }

    public final void addCollect() {
        int intValue = getCommunityData().get(0).intValue() + 1;
        List<Integer> list = this.communityData;
        if (list != null) {
            list.set(0, Integer.valueOf(intValue));
        }
    }

    public final void subCollect() {
        int intValue = getCommunityData().get(0).intValue() - 1;
        List<Integer> list = this.communityData;
        if (list != null) {
            list.set(0, Integer.valueOf(intValue));
        }
    }

    public final void setApplyMovie(int i) {
        List<Integer> list = this.communityData;
        if (list != null) {
            list.set(1, Integer.valueOf(i));
        }
    }

    @Override // com.seven.movie.commonservice.community.listener.EditListener
    public boolean isEnable() {
        return this.commentNum == 0;
    }
}
