package com.seven.movie.commonservice.content.bean;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import com.seven.movie.commonservice.community.bean.rep.UserInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Parcelize
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B}\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u0007\u0012\u0006\u0010\u0010\u001a\u00020\u0007\u0012\u0006\u0010\u0011\u001a\u00020\u0007\u0012\u0006\u0010\u0012\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0002\u0010\u0015J\t\u0010<\u001a\u00020\u0007HÖ\u0001J\u0006\u0010=\u001a\u00020>J\u0019\u0010?\u001a\u00020>2\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020\u0007HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001b\"\u0004\b#\u0010\u001dR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010\u000b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u001f\"\u0004\b)\u0010!R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001a\u0010\u000e\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u001f\"\u0004\b/\u0010!R\u001a\u0010\u000f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u001f\"\u0004\b1\u0010!R\u001a\u0010\u0010\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u001f\"\u0004\b3\u0010!R\u001a\u0010\u0011\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u001f\"\u0004\b5\u0010!R\u001a\u0010\u0012\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u001f\"\u0004\b7\u0010!R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;¨\u0006C"}, m104d2 = {"Lcom/seven/movie/commonservice/content/bean/CommentQueryPagep;", "Landroid/os/Parcelable;", "appendix", "Lcom/seven/movie/commonservice/content/bean/AppendVideoInfop;", "appendixContext", "", "appendixType", "", "commentContent", "gmtCreate", "", "id", "likeFlag", "", "likeNum", "parentId", "replyNum", "reportNum", "upId", "userVo", "Lcom/seven/movie/commonservice/community/bean/rep/UserInfo;", "(Lcom/seven/movie/commonservice/content/bean/AppendVideoInfop;Ljava/lang/String;ILjava/lang/String;JIZIIIIILcom/seven/movie/commonservice/community/bean/rep/UserInfo;)V", "getAppendix", "()Lcom/seven/movie/commonservice/content/bean/AppendVideoInfop;", "setAppendix", "(Lcom/seven/movie/commonservice/content/bean/AppendVideoInfop;)V", "getAppendixContext", "()Ljava/lang/String;", "setAppendixContext", "(Ljava/lang/String;)V", "getAppendixType", "()I", "setAppendixType", "(I)V", "getCommentContent", "setCommentContent", "getGmtCreate", "()J", "setGmtCreate", "(J)V", "getId", "setId", "getLikeFlag", "()Z", "setLikeFlag", "(Z)V", "getLikeNum", "setLikeNum", "getParentId", "setParentId", "getReplyNum", "setReplyNum", "getReportNum", "setReportNum", "getUpId", "setUpId", "getUserVo", "()Lcom/seven/movie/commonservice/community/bean/rep/UserInfo;", "setUserVo", "(Lcom/seven/movie/commonservice/community/bean/rep/UserInfo;)V", "describeContents", "likeComment", "", "writeToParcel", "parcel", "Landroid/os/Parcel;", "flags", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
@SuppressLint({"ParcelCreator"})
/* loaded from: classes10.dex */
public final class CommentQueryPagep implements Parcelable {
    public static final Parcelable.Creator CREATOR = new Creator();
    @Nullable
    private AppendVideoInfop appendix;
    @Nullable
    private String appendixContext;
    private int appendixType;
    @Nullable
    private String commentContent;
    private long gmtCreate;

    /* renamed from: id */
    private int f1924id;
    private boolean likeFlag;
    private int likeNum;
    private int parentId;
    private int replyNum;
    private int reportNum;
    private int upId;
    @Nullable
    private UserInfo userVo;

    @Metadata(m106bv = {1, 0, 3}, m103k = 3, m102mv = {1, 4, 0})
    /* loaded from: classes10.dex */
    public static class Creator implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final Object createFromParcel(@NotNull Parcel in) {
            Intrinsics.checkNotNullParameter(in, "in");
            return new CommentQueryPagep(in.readInt() != 0 ? (AppendVideoInfop) AppendVideoInfop.CREATOR.createFromParcel(in) : null, in.readString(), in.readInt(), in.readString(), in.readLong(), in.readInt(), in.readInt() != 0, in.readInt(), in.readInt(), in.readInt(), in.readInt(), in.readInt(), in.readInt() != 0 ? (UserInfo) UserInfo.CREATOR.createFromParcel(in) : null);
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public final Object[] newArray(int i) {
            return new CommentQueryPagep[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        AppendVideoInfop appendVideoInfop = this.appendix;
        if (appendVideoInfop != null) {
            parcel.writeInt(1);
            appendVideoInfop.writeToParcel(parcel, 0);
        } else {
            parcel.writeInt(0);
        }
        parcel.writeString(this.appendixContext);
        parcel.writeInt(this.appendixType);
        parcel.writeString(this.commentContent);
        parcel.writeLong(this.gmtCreate);
        parcel.writeInt(this.f1924id);
        parcel.writeInt(this.likeFlag ? 1 : 0);
        parcel.writeInt(this.likeNum);
        parcel.writeInt(this.parentId);
        parcel.writeInt(this.replyNum);
        parcel.writeInt(this.reportNum);
        parcel.writeInt(this.upId);
        UserInfo userInfo = this.userVo;
        if (userInfo != null) {
            parcel.writeInt(1);
            userInfo.writeToParcel(parcel, 0);
            return;
        }
        parcel.writeInt(0);
    }

    public CommentQueryPagep(@Nullable AppendVideoInfop appendVideoInfop, @Nullable String str, int i, @Nullable String str2, long j, int i2, boolean z, int i3, int i4, int i5, int i6, int i7, @Nullable UserInfo userInfo) {
        this.appendix = appendVideoInfop;
        this.appendixContext = str;
        this.appendixType = i;
        this.commentContent = str2;
        this.gmtCreate = j;
        this.f1924id = i2;
        this.likeFlag = z;
        this.likeNum = i3;
        this.parentId = i4;
        this.replyNum = i5;
        this.reportNum = i6;
        this.upId = i7;
        this.userVo = userInfo;
    }

    @Nullable
    public final AppendVideoInfop getAppendix() {
        return this.appendix;
    }

    public final void setAppendix(@Nullable AppendVideoInfop appendVideoInfop) {
        this.appendix = appendVideoInfop;
    }

    @Nullable
    public final String getAppendixContext() {
        return this.appendixContext;
    }

    public final void setAppendixContext(@Nullable String str) {
        this.appendixContext = str;
    }

    public final int getAppendixType() {
        return this.appendixType;
    }

    public final void setAppendixType(int i) {
        this.appendixType = i;
    }

    @Nullable
    public final String getCommentContent() {
        return this.commentContent;
    }

    public final void setCommentContent(@Nullable String str) {
        this.commentContent = str;
    }

    public final long getGmtCreate() {
        return this.gmtCreate;
    }

    public final void setGmtCreate(long j) {
        this.gmtCreate = j;
    }

    public final int getId() {
        return this.f1924id;
    }

    public final void setId(int i) {
        this.f1924id = i;
    }

    public final boolean getLikeFlag() {
        return this.likeFlag;
    }

    public final void setLikeFlag(boolean z) {
        this.likeFlag = z;
    }

    public final int getLikeNum() {
        return this.likeNum;
    }

    public final void setLikeNum(int i) {
        this.likeNum = i;
    }

    public final int getParentId() {
        return this.parentId;
    }

    public final void setParentId(int i) {
        this.parentId = i;
    }

    public final int getReplyNum() {
        return this.replyNum;
    }

    public final void setReplyNum(int i) {
        this.replyNum = i;
    }

    public final int getReportNum() {
        return this.reportNum;
    }

    public final void setReportNum(int i) {
        this.reportNum = i;
    }

    public final int getUpId() {
        return this.upId;
    }

    public final void setUpId(int i) {
        this.upId = i;
    }

    public /* synthetic */ CommentQueryPagep(AppendVideoInfop appendVideoInfop, String str, int i, String str2, long j, int i2, boolean z, int i3, int i4, int i5, int i6, int i7, UserInfo userInfo, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this((i8 & 1) != 0 ? null : appendVideoInfop, (i8 & 2) != 0 ? null : str, i, (i8 & 8) != 0 ? null : str2, j, i2, z, i3, i4, i5, i6, i7, (i8 & 4096) != 0 ? null : userInfo);
    }

    @Nullable
    public final UserInfo getUserVo() {
        return this.userVo;
    }

    public final void setUserVo(@Nullable UserInfo userInfo) {
        this.userVo = userInfo;
    }

    public final void likeComment() {
        if (this.likeFlag) {
            this.likeFlag = false;
            this.likeNum--;
            return;
        }
        this.likeFlag = true;
        this.likeNum++;
    }
}
