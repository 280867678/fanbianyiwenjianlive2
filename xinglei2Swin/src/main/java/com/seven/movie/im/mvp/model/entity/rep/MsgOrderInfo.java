package com.seven.movie.im.mvp.model.entity.rep;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import com.seven.movie.commonservice.cache.entity.ISessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.im.mvp.model.entity.req.MsgInfo;
import defpackage.C$r8$java8methods$utility$Integer$hashCode$II;
import defpackage.C$r8$java8methods$utility$Long$hashCode$IJ;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SuppressLint({"ParcelCreator"})
@Parcelize
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b;\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\b\u0018\u0000 P2\u00020\u0001:\u0001PB\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003¢\u0006\u0002\u0010\u0013J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00106\u001a\u00020\bHÆ\u0003J\t\u00107\u001a\u00020\bHÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0006HÆ\u0003J\t\u0010<\u001a\u00020\bHÆ\u0003J\t\u0010=\u001a\u00020\nHÆ\u0003J\t\u0010>\u001a\u00020\bHÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\bHÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\u0001\u0010B\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\b2\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u0003HÆ\u0001J\t\u0010C\u001a\u00020\bHÖ\u0001J\u0013\u0010D\u001a\u00020\u00062\b\u0010E\u001a\u0004\u0018\u00010FHÖ\u0003J\t\u0010G\u001a\u00020\bHÖ\u0001J\u0006\u0010H\u001a\u00020IJ\t\u0010J\u001a\u00020\u0003HÖ\u0001J\u0019\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020N2\u0006\u0010O\u001a\u00020\bHÖ\u0001R\u001a\u0010\u000e\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\u001a\u0010\u0012\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017R\u001a\u0010\r\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0015\"\u0004\b!\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\"\"\u0004\b#\u0010$R\u001a\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001d\"\u0004\b&\u0010\u001fR\u001a\u0010\u000f\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u001d\"\u0004\b(\u0010\u001fR\u001a\u0010\u0010\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u001d\"\u0004\b*\u0010\u001fR\u001a\u0010\t\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001a\u0010\u000b\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u001d\"\u0004\b0\u0010\u001fR\u001a\u0010\f\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0015\"\u0004\b2\u0010\u0017R\u001a\u0010\u0011\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u0015\"\u0004\b4\u0010\u0017¨\u0006Q"}, d2 = {"Lcom/seven/movie/im/mvp/model/entity/rep/MsgOrderInfo;", "Landroid/os/Parcelable;", "content", "", "imgPath", "isMe", "", "msgId", "", "sendTime", "", "type", "vodPath", "dataType", "avatarUrl", "msgSendStatus", "msgTag", "workCode", "coverPath", "(Ljava/lang/String;Ljava/lang/String;ZIJILjava/lang/String;ILjava/lang/String;IILjava/lang/String;Ljava/lang/String;)V", "getAvatarUrl", "()Ljava/lang/String;", "setAvatarUrl", "(Ljava/lang/String;)V", "getContent", "setContent", "getCoverPath", "setCoverPath", "getDataType", "()I", "setDataType", "(I)V", "getImgPath", "setImgPath", "()Z", "setMe", "(Z)V", "getMsgId", "setMsgId", "getMsgSendStatus", "setMsgSendStatus", "getMsgTag", "setMsgTag", "getSendTime", "()J", "setSendTime", "(J)V", "getType", "setType", "getVodPath", "setVodPath", "getWorkCode", "setWorkCode", "component1", "component10", "component11", "component12", "component13", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "equals", "other", "", "hashCode", "toMsgInfo", "Lcom/seven/movie/im/mvp/model/entity/req/MsgInfo;", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "Companion", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class MsgOrderInfo implements Parcelable {
    public static final android.os.Parcelable.Creator CREATOR = new Creator();
    public static final Companion Companion = new Companion();
    public static final int DATA_TYPE_FROM_TEXT = 10;
    public static final int DATA_TYPE_ME_TEXT = 20;
    public static final int MSG_SEND_STATUS_BLACKOUT = 4;
    public static final int MSG_SEND_STATUS_FAIL = 3;
    public static final int MSG_SEND_STATUS_NORMAL = 0;
    public static final int MSG_SEND_STATUS_SENDING = 1;
    public static final int MSG_SEND_STATUS_SUCCESS = 2;
    @NotNull
    private String avatarUrl;
    @Nullable
    private String content;
    @NotNull
    private String coverPath;
    private int dataType;
    @NotNull
    private String imgPath;
    private boolean isMe;
    private int msgId;
    private int msgSendStatus;
    private int msgTag;
    private long sendTime;
    private int type;
    @NotNull
    private String vodPath;
    @NotNull
    private String workCode;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/seven/movie/im/mvp/model/entity/rep/MsgOrderInfo$Companion;", "", "()V", "DATA_TYPE_FROM_TEXT", "", "DATA_TYPE_ME_TEXT", "MSG_SEND_STATUS_BLACKOUT", "MSG_SEND_STATUS_FAIL", "MSG_SEND_STATUS_NORMAL", "MSG_SEND_STATUS_SENDING", "MSG_SEND_STATUS_SUCCESS", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
    public static final class Companion {
        private Companion() {
        }
    }

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 0})
    public static class Creator implements android.os.Parcelable.Creator {
        @NotNull
        public final Object createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "in");
            return new MsgOrderInfo(parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readInt(), parcel.readLong(), parcel.readInt(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readString());
        }

        @NotNull
        public final Object[] newArray(int i) {
            return new MsgOrderInfo[i];
        }
    }

    public MsgOrderInfo() {
        this(null, null, false, 0, 0, 0, null, 0, null, 0, 0, null, null, 8191, null);
    }

    public static /* synthetic */ MsgOrderInfo copy$default(MsgOrderInfo msgOrderInfo, String str, String str2, boolean z, int i, long j, int i2, String str3, int i3, String str4, int i4, int i5, String str5, String str6, int i6, Object obj) {
        MsgOrderInfo msgOrderInfo2 = msgOrderInfo;
        int i7 = i6;
        return msgOrderInfo.copy((i7 & 1) != 0 ? msgOrderInfo2.content : str, (i7 & 2) != 0 ? msgOrderInfo2.imgPath : str2, (i7 & 4) != 0 ? msgOrderInfo2.isMe : z, (i7 & 8) != 0 ? msgOrderInfo2.msgId : i, (i7 & 16) != 0 ? msgOrderInfo2.sendTime : j, (i7 & 32) != 0 ? msgOrderInfo2.type : i2, (i7 & 64) != 0 ? msgOrderInfo2.vodPath : str3, (i7 & 128) != 0 ? msgOrderInfo2.dataType : i3, (i7 & 256) != 0 ? msgOrderInfo2.avatarUrl : str4, (i7 & 512) != 0 ? msgOrderInfo2.msgSendStatus : i4, (i7 & 1024) != 0 ? msgOrderInfo2.msgTag : i5, (i7 & 2048) != 0 ? msgOrderInfo2.workCode : str5, (i7 & 4096) != 0 ? msgOrderInfo2.coverPath : str6);
    }

    @Nullable
    public final String component1() {
        return this.content;
    }

    public final int component10() {
        return this.msgSendStatus;
    }

    public final int component11() {
        return this.msgTag;
    }

    @NotNull
    public final String component12() {
        return this.workCode;
    }

    @NotNull
    public final String component13() {
        return this.coverPath;
    }

    @NotNull
    public final String component2() {
        return this.imgPath;
    }

    public final boolean component3() {
        return this.isMe;
    }

    public final int component4() {
        return this.msgId;
    }

    public final long component5() {
        return this.sendTime;
    }

    public final int component6() {
        return this.type;
    }

    @NotNull
    public final String component7() {
        return this.vodPath;
    }

    public final int component8() {
        return this.dataType;
    }

    @NotNull
    public final String component9() {
        return this.avatarUrl;
    }

    @NotNull
    public final MsgOrderInfo copy(@Nullable String str, @NotNull String str2, boolean z, int i, long j, int i2, @NotNull String str3, int i3, @NotNull String str4, int i4, int i5, @NotNull String str5, @NotNull String str6) {
        String str7 = str2;
        Intrinsics.checkNotNullParameter(str7, "imgPath");
        String str8 = str3;
        Intrinsics.checkNotNullParameter(str8, "vodPath");
        String str9 = str4;
        Intrinsics.checkNotNullParameter(str9, "avatarUrl");
        String str10 = str5;
        Intrinsics.checkNotNullParameter(str10, "workCode");
        String str11 = str6;
        Intrinsics.checkNotNullParameter(str11, "coverPath");
        return new MsgOrderInfo(str, str7, z, i, j, i2, str8, i3, str9, i4, i5, str10, str11);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            if (obj instanceof MsgOrderInfo) {
                MsgOrderInfo msgOrderInfo = (MsgOrderInfo) obj;
                if (Intrinsics.areEqual(this.content, msgOrderInfo.content) && Intrinsics.areEqual(this.imgPath, msgOrderInfo.imgPath) && this.isMe == msgOrderInfo.isMe && this.msgId == msgOrderInfo.msgId && this.sendTime == msgOrderInfo.sendTime && this.type == msgOrderInfo.type && Intrinsics.areEqual(this.vodPath, msgOrderInfo.vodPath) && this.dataType == msgOrderInfo.dataType && Intrinsics.areEqual(this.avatarUrl, msgOrderInfo.avatarUrl) && this.msgSendStatus == msgOrderInfo.msgSendStatus && this.msgTag == msgOrderInfo.msgTag && Intrinsics.areEqual(this.workCode, msgOrderInfo.workCode) && Intrinsics.areEqual(this.coverPath, msgOrderInfo.coverPath)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this.content;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.imgPath;
        hashCode = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        int i2 = this.isMe;
        if (i2 != 0) {
            i2 = 1;
        }
        hashCode = (((((((hashCode + i2) * 31) + C$r8$java8methods$utility$Integer$hashCode$II.hashCode(this.msgId)) * 31) + C$r8$java8methods$utility$Long$hashCode$IJ.hashCode(this.sendTime)) * 31) + C$r8$java8methods$utility$Integer$hashCode$II.hashCode(this.type)) * 31;
        str2 = this.vodPath;
        hashCode = (((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + C$r8$java8methods$utility$Integer$hashCode$II.hashCode(this.dataType)) * 31;
        str2 = this.avatarUrl;
        hashCode = (((((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + C$r8$java8methods$utility$Integer$hashCode$II.hashCode(this.msgSendStatus)) * 31) + C$r8$java8methods$utility$Integer$hashCode$II.hashCode(this.msgTag)) * 31;
        str2 = this.workCode;
        hashCode = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        str2 = this.coverPath;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode + i;
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MsgOrderInfo(content=");
        stringBuilder.append(this.content);
        stringBuilder.append(", imgPath=");
        stringBuilder.append(this.imgPath);
        stringBuilder.append(", isMe=");
        stringBuilder.append(this.isMe);
        stringBuilder.append(", msgId=");
        stringBuilder.append(this.msgId);
        stringBuilder.append(", sendTime=");
        stringBuilder.append(this.sendTime);
        stringBuilder.append(", type=");
        stringBuilder.append(this.type);
        stringBuilder.append(", vodPath=");
        stringBuilder.append(this.vodPath);
        stringBuilder.append(", dataType=");
        stringBuilder.append(this.dataType);
        stringBuilder.append(", avatarUrl=");
        stringBuilder.append(this.avatarUrl);
        stringBuilder.append(", msgSendStatus=");
        stringBuilder.append(this.msgSendStatus);
        stringBuilder.append(", msgTag=");
        stringBuilder.append(this.msgTag);
        stringBuilder.append(", workCode=");
        stringBuilder.append(this.workCode);
        stringBuilder.append(", coverPath=");
        stringBuilder.append(this.coverPath);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public void writeToParcel(@NotNull Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.content);
        parcel.writeString(this.imgPath);
        parcel.writeInt(this.isMe);
        parcel.writeInt(this.msgId);
        parcel.writeLong(this.sendTime);
        parcel.writeInt(this.type);
        parcel.writeString(this.vodPath);
        parcel.writeInt(this.dataType);
        parcel.writeString(this.avatarUrl);
        parcel.writeInt(this.msgSendStatus);
        parcel.writeInt(this.msgTag);
        parcel.writeString(this.workCode);
        parcel.writeString(this.coverPath);
    }

    public MsgOrderInfo(@Nullable String str, @NotNull String str2, boolean z, int i, long j, int i2, @NotNull String str3, int i3, @NotNull String str4, int i4, int i5, @NotNull String str5, @NotNull String str6) {
        Intrinsics.checkNotNullParameter(str2, "imgPath");
        Intrinsics.checkNotNullParameter(str3, "vodPath");
        Intrinsics.checkNotNullParameter(str4, "avatarUrl");
        Intrinsics.checkNotNullParameter(str5, "workCode");
        Intrinsics.checkNotNullParameter(str6, "coverPath");
        this.content = str;
        this.imgPath = str2;
        this.isMe = z;
        this.msgId = i;
        this.sendTime = j;
        this.type = i2;
        this.vodPath = str3;
        this.dataType = i3;
        this.avatarUrl = str4;
        this.msgSendStatus = i4;
        this.msgTag = i5;
        this.workCode = str5;
        this.coverPath = str6;
    }

    @Nullable
    public final String getContent() {
        return this.content;
    }

    public final void setContent(@Nullable String str) {
        this.content = str;
    }

    @NotNull
    public final String getImgPath() {
        return this.imgPath;
    }

    public final void setImgPath(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.imgPath = str;
    }

    public final boolean isMe() {
        return this.isMe;
    }

    public final void setMe(boolean z) {
        this.isMe = z;
    }

    public final int getMsgId() {
        return this.msgId;
    }

    public final void setMsgId(int i) {
        this.msgId = i;
    }

    public final long getSendTime() {
        return this.sendTime;
    }

    public final void setSendTime(long j) {
        this.sendTime = j;
    }

    public final int getType() {
        return this.type;
    }

    public final void setType(int i) {
        this.type = i;
    }

    @NotNull
    public final String getVodPath() {
        return this.vodPath;
    }

    public final void setVodPath(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.vodPath = str;
    }

    public final int getDataType() {
        return this.dataType;
    }

    public final void setDataType(int i) {
        this.dataType = i;
    }

    @NotNull
    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    public final void setAvatarUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.avatarUrl = str;
    }

    public final int getMsgSendStatus() {
        return this.msgSendStatus;
    }

    public final void setMsgSendStatus(int i) {
        this.msgSendStatus = i;
    }

    public final int getMsgTag() {
        return this.msgTag;
    }

    public final void setMsgTag(int i) {
        this.msgTag = i;
    }

    @NotNull
    public final String getWorkCode() {
        return this.workCode;
    }

    public final void setWorkCode(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.workCode = str;
    }

    public /* synthetic */ MsgOrderInfo(String str, String str2, boolean z, int i, long j, int i2, String str3, int i3, String str4, int i4, int i5, String str5, String str6, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        int i7 = i6;
        String str7 = "";
        String str8 = (i7 & 1) != 0 ? str7 : str;
        String str9 = (i7 & 2) != 0 ? str7 : str2;
        int i8 = 0;
        boolean z2 = (i7 & 4) != 0 ? false : z;
        int i9 = (i7 & 8) != 0 ? 0 : i;
        long j2 = (i7 & 16) != 0 ? 0 : j;
        int i10 = (i7 & 32) != 0 ? 0 : i2;
        String str10 = (i7 & 64) != 0 ? str7 : str3;
        int i11 = (i7 & 128) != 0 ? 20 : i3;
        String str11 = (i7 & 256) != 0 ? str7 : str4;
        int i12 = (i7 & 512) != 0 ? 2 : i4;
        if ((i7 & 1024) == 0) {
            i8 = i5;
        }
        String str12 = (i7 & 2048) != 0 ? str7 : str5;
        if ((i7 & 4096) == 0) {
            str7 = str6;
        }
        this(str8, str9, z2, i9, j2, i10, str10, i11, str11, i12, i8, str12, str7);
    }

    @NotNull
    public final String getCoverPath() {
        return this.coverPath;
    }

    public final void setCoverPath(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.coverPath = str;
    }

    @NotNull
    public final MsgInfo toMsgInfo() {
        int userId;
        MsgInfo msgInfo = r1;
        MsgInfo msgInfo2 = new MsgInfo(null, null, null, null, 0, 0, 0, 0, 0, 0, null, 0, 0, 0, 0, false, 65535, null);
        String str = this.content;
        String str2 = "";
        String str3 = str != null ? str : str2;
        msgInfo2 = msgInfo;
        msgInfo2.setContent(str3);
        if (r0.isMe) {
            ISessionUser iSessionUser = SessionManager.getDefault();
            Intrinsics.checkNotNullExpressionValue(iSessionUser, "MMKVSessionManager.getDefault()");
            userId = iSessionUser.getUserId();
        } else {
            userId = 0;
        }
        msgInfo2.setFromUid(userId);
        userId = r0.type;
        if (userId == 0) {
            str3 = r0.content;
            if (str3 != null) {
                str2 = str3;
            }
            msgInfo2.setContent(str2);
        } else if (userId == 1) {
            msgInfo2.setImgPath(r0.imgPath);
        } else if (userId == 2) {
            msgInfo2.setVodPath(r0.vodPath);
            msgInfo2.setImgPath(r0.imgPath);
        } else if (userId != 3) {
            str3 = r0.content;
            if (str3 != null) {
                str2 = str3;
            }
            msgInfo2.setContent(str2);
        } else {
            str3 = r0.content;
            if (str3 != null) {
                str2 = str3;
            }
            msgInfo2.setContent(str2);
        }
        msgInfo2.setMsgSendStatus(r0.msgSendStatus);
        msgInfo2.setMsgId(r0.msgId);
        msgInfo2.setReadFlag(1);
        msgInfo2.setSendTime(r0.sendTime);
        msgInfo2.setToUid(0);
        msgInfo2.setAvatarUrl(r0.avatarUrl);
        msgInfo2.setChatType(101);
        msgInfo2.setType(r0.type);
        return msgInfo2;
    }
}
