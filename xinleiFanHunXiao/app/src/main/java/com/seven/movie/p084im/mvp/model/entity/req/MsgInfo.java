package com.seven.movie.p084im.mvp.model.entity.req;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.util.UriUtil;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.p084im.mvp.model.entity.rep.MsgOrderInfo;
import com.slzhibo.library.utils.LogConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Parcelize
@Metadata(m233bv = {1, 0, 3}, m232d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u001d\n\u0002\u0010\u0000\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 c2\u00020\u0001:\u0001cB¯\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\b\u0012\b\b\u0002\u0010\u0012\u001a\u00020\b\u0012\b\b\u0002\u0010\u0013\u001a\u00020\b\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015¢\u0006\u0002\u0010\u0016J\u0006\u0010D\u001a\u00020\u0000J\u0006\u0010\u000f\u001a\u00020\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010F\u001a\u00020\bHÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010H\u001a\u00020\bHÆ\u0003J\t\u0010I\u001a\u00020\bHÆ\u0003J\t\u0010J\u001a\u00020\bHÆ\u0003J\t\u0010K\u001a\u00020\bHÆ\u0003J\t\u0010L\u001a\u00020\u0015HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010P\u001a\u00020\bHÆ\u0003J\t\u0010Q\u001a\u00020\bHÆ\u0003J\t\u0010R\u001a\u00020\bHÆ\u0003J\t\u0010S\u001a\u00020\fHÆ\u0003J\t\u0010T\u001a\u00020\bHÆ\u0003J³\u0001\u0010U\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0010\u001a\u00020\b2\b\b\u0002\u0010\u0011\u001a\u00020\b2\b\b\u0002\u0010\u0012\u001a\u00020\b2\b\b\u0002\u0010\u0013\u001a\u00020\b2\b\b\u0002\u0010\u0014\u001a\u00020\u0015HÆ\u0001J\u0006\u0010\u000e\u001a\u00020\bJ\t\u0010V\u001a\u00020\bHÖ\u0001J\u0013\u0010W\u001a\u00020\u00152\b\u0010X\u001a\u0004\u0018\u000103HÖ\u0003J\t\u0010Y\u001a\u00020\bHÖ\u0001J\u0006\u0010\n\u001a\u00020\bJ\u000e\u0010Z\u001a\u00020[2\u0006\u0010\\\u001a\u00020\u0003J\t\u0010]\u001a\u00020\u0003HÖ\u0001J\u0019\u0010^\u001a\u00020_2\u0006\u0010`\u001a\u00020a2\u0006\u0010b\u001a\u00020\bHÖ\u0001R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001c\u0010\u001aR\u001a\u0010\u0012\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0018\"\u0004\b\"\u0010\u001aR\u001a\u0010\u000e\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001e\"\u0004\b$\u0010 R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001e\"\u0004\b&\u0010 R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0018\"\u0004\b(\u0010\u001aR\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010)\"\u0004\b*\u0010+R\u001a\u0010\t\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u001e\"\u0004\b-\u0010 R\u001a\u0010\u0010\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u001e\"\u0004\b/\u0010 R\u001a\u0010\u0013\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u001e\"\u0004\b1\u0010 R\u001c\u00102\u001a\u0004\u0018\u000103X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001a\u0010\n\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u001e\"\u0004\b9\u0010 R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001a\u0010\r\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u001e\"\u0004\b?\u0010 R\u001a\u0010\u0011\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\u001e\"\u0004\bA\u0010 R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010\u0018\"\u0004\bC\u0010\u001a¨\u0006d"}, m231d2 = {"Lcom/seven/movie/im/mvp/model/entity/req/MsgInfo;", "Landroid/os/Parcelable;", "chatId", "", UriUtil.LOCAL_CONTENT_SCHEME, "vodPath", "imgPath", "fromUid", "", "msgId", "readFlag", "sendTime", "", "toUid", "dataType", "avatarUrl", "msgSendStatus", "type", LogConstants.CHAT_TYPE, "msgTag", "isExpiredMsg", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIJIILjava/lang/String;IIIIZ)V", "getAvatarUrl", "()Ljava/lang/String;", "setAvatarUrl", "(Ljava/lang/String;)V", "getChatId", "setChatId", "getChatType", "()I", "setChatType", "(I)V", "getContent", "setContent", "getDataType", "setDataType", "getFromUid", "setFromUid", "getImgPath", "setImgPath", "()Z", "setExpiredMsg", "(Z)V", "getMsgId", "setMsgId", "getMsgSendStatus", "setMsgSendStatus", "getMsgTag", "setMsgTag", "otherTypeData", "", "getOtherTypeData", "()Ljava/lang/Object;", "setOtherTypeData", "(Ljava/lang/Object;)V", "getReadFlag", "setReadFlag", "getSendTime", "()J", "setSendTime", "(J)V", "getToUid", "setToUid", "getType", "setType", "getVodPath", "setVodPath", "addFinishMsg", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "equals", ApiConstant.SEARCH_RESULT.OTHER, "hashCode", "toMsgOrderInfo", "Lcom/seven/movie/im/mvp/model/entity/rep/MsgOrderInfo;", "workCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "Companion", "module_im_hlwRelease"}, m230k = 1, m229mv = {1, 4, 0})
@SuppressLint({"ParcelCreator"})
/* renamed from: com.seven.movie.im.mvp.model.entity.req.MsgInfo */
/* loaded from: classes12.dex */
public final class MsgInfo implements Parcelable {
    public static final int CHAT_TYPE_ORDER = 101;
    public static final int CHAT_TYPE_USER = 100;
    public static final int DATA_TYPE_FROM_IMAGE = 11;
    public static final int DATA_TYPE_FROM_SYSTEM = 13;
    public static final int DATA_TYPE_FROM_TEXT = 10;
    public static final int DATA_TYPE_FROM_VIDEO = 12;
    public static final int DATA_TYPE_ME_IMAGE = 21;
    public static final int DATA_TYPE_ME_SYSTEM = 23;
    public static final int DATA_TYPE_ME_TEXT = 20;
    public static final int DATA_TYPE_ME_VIDEO = 22;
    public static final int DATA_TYPE_ORDER_FINISH = 100;
    public static final int MSG_SEND_STATUS_BLACKOUT = 4;
    public static final int MSG_SEND_STATUS_FAIL = 3;
    public static final int MSG_SEND_STATUS_NORMAL = 0;
    public static final int MSG_SEND_STATUS_SENDING = 1;
    public static final int MSG_SEND_STATUS_SUCCESS = 2;
    public static final int TYPE_MSG_FINISH = 100;
    public static final int TYPE_MSG_IMAGE = 1;
    public static final int TYPE_MSG_SYSTEM = 3;
    public static final int TYPE_MSG_TEXT = 0;
    public static final int TYPE_MSG_VIDEO = 2;
    @Nullable
    private String avatarUrl;
    @Nullable
    private String chatId;
    private int chatType;
    @Nullable
    private String content;
    private int dataType;
    private int fromUid;
    @Nullable
    private String imgPath;
    private boolean isExpiredMsg;
    private int msgId;
    private int msgSendStatus;
    private int msgTag;
    @Nullable
    private Object otherTypeData;
    private int readFlag;
    private long sendTime;
    private int toUid;
    private int type;
    @Nullable
    private String vodPath;
    public static final Companion Companion = new Companion(null);
    public static final Parcelable.Creator CREATOR = new Creator();

    @Metadata(m233bv = {1, 0, 3}, m230k = 3, m229mv = {1, 4, 0})
    /* renamed from: com.seven.movie.im.mvp.model.entity.req.MsgInfo$Creator */
    /* loaded from: classes12.dex */
    public static class Creator implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final Object createFromParcel(@NotNull Parcel in) {
            Intrinsics.checkNotNullParameter(in, "in");
            return new MsgInfo(in.readString(), in.readString(), in.readString(), in.readString(), in.readInt(), in.readInt(), in.readInt(), in.readLong(), in.readInt(), in.readInt(), in.readString(), in.readInt(), in.readInt(), in.readInt(), in.readInt(), in.readInt() != 0);
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public final Object[] newArray(int i) {
            return new MsgInfo[i];
        }
    }

    public MsgInfo() {
        this(null, null, null, null, 0, 0, 0, 0L, 0, 0, null, 0, 0, 0, 0, false, 65535, null);
    }

    @Nullable
    public final String component1() {
        return this.chatId;
    }

    public final int component10() {
        return this.dataType;
    }

    @Nullable
    public final String component11() {
        return this.avatarUrl;
    }

    public final int component12() {
        return this.msgSendStatus;
    }

    public final int component13() {
        return this.type;
    }

    public final int component14() {
        return this.chatType;
    }

    public final int component15() {
        return this.msgTag;
    }

    public final boolean component16() {
        return this.isExpiredMsg;
    }

    @Nullable
    public final String component2() {
        return this.content;
    }

    @Nullable
    public final String component3() {
        return this.vodPath;
    }

    @Nullable
    public final String component4() {
        return this.imgPath;
    }

    public final int component5() {
        return this.fromUid;
    }

    public final int component6() {
        return this.msgId;
    }

    public final int component7() {
        return this.readFlag;
    }

    public final long component8() {
        return this.sendTime;
    }

    public final int component9() {
        return this.toUid;
    }

    @NotNull
    public final MsgInfo copy(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i, int i2, int i3, long j, int i4, int i5, @Nullable String str5, int i6, int i7, int i8, int i9, boolean z) {
        return new MsgInfo(str, str2, str3, str4, i, i2, i3, j, i4, i5, str5, i6, i7, i8, i9, z);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MsgInfo)) {
            return false;
        }
        MsgInfo msgInfo = (MsgInfo) obj;
        return Intrinsics.areEqual(this.chatId, msgInfo.chatId) && Intrinsics.areEqual(this.content, msgInfo.content) && Intrinsics.areEqual(this.vodPath, msgInfo.vodPath) && Intrinsics.areEqual(this.imgPath, msgInfo.imgPath) && this.fromUid == msgInfo.fromUid && this.msgId == msgInfo.msgId && this.readFlag == msgInfo.readFlag && this.sendTime == msgInfo.sendTime && this.toUid == msgInfo.toUid && this.dataType == msgInfo.dataType && Intrinsics.areEqual(this.avatarUrl, msgInfo.avatarUrl) && this.msgSendStatus == msgInfo.msgSendStatus && this.type == msgInfo.type && this.chatType == msgInfo.chatType && this.msgTag == msgInfo.msgTag && this.isExpiredMsg == msgInfo.isExpiredMsg;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        int hashCode7;
        int hashCode8;
        int hashCode9;
        int hashCode10;
        String str = this.chatId;
        int i = 0;
        int hashCode11 = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.content;
        int hashCode12 = (hashCode11 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.vodPath;
        int hashCode13 = (hashCode12 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.imgPath;
        int hashCode14 = str4 != null ? str4.hashCode() : 0;
        hashCode = Integer.valueOf(this.fromUid).hashCode();
        hashCode2 = Integer.valueOf(this.msgId).hashCode();
        hashCode3 = Integer.valueOf(this.readFlag).hashCode();
        hashCode4 = Long.valueOf(this.sendTime).hashCode();
        hashCode5 = Integer.valueOf(this.toUid).hashCode();
        hashCode6 = Integer.valueOf(this.dataType).hashCode();
        int i2 = (((((((((((((hashCode13 + hashCode14) * 31) + hashCode) * 31) + hashCode2) * 31) + hashCode3) * 31) + hashCode4) * 31) + hashCode5) * 31) + hashCode6) * 31;
        String str5 = this.avatarUrl;
        if (str5 != null) {
            i = str5.hashCode();
        }
        hashCode7 = Integer.valueOf(this.msgSendStatus).hashCode();
        hashCode8 = Integer.valueOf(this.type).hashCode();
        hashCode9 = Integer.valueOf(this.chatType).hashCode();
        hashCode10 = Integer.valueOf(this.msgTag).hashCode();
        int i3 = (((((((((i2 + i) * 31) + hashCode7) * 31) + hashCode8) * 31) + hashCode9) * 31) + hashCode10) * 31;
        boolean z = this.isExpiredMsg;
        if (z) {
            z = true;
        }
        int i4 = z ? 1 : 0;
        int i5 = z ? 1 : 0;
        return i3 + i4;
    }

    @NotNull
    public String toString() {
        return "MsgInfo(chatId=" + this.chatId + ", content=" + this.content + ", vodPath=" + this.vodPath + ", imgPath=" + this.imgPath + ", fromUid=" + this.fromUid + ", msgId=" + this.msgId + ", readFlag=" + this.readFlag + ", sendTime=" + this.sendTime + ", toUid=" + this.toUid + ", dataType=" + this.dataType + ", avatarUrl=" + this.avatarUrl + ", msgSendStatus=" + this.msgSendStatus + ", type=" + this.type + ", chatType=" + this.chatType + ", msgTag=" + this.msgTag + ", isExpiredMsg=" + this.isExpiredMsg + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.chatId);
        parcel.writeString(this.content);
        parcel.writeString(this.vodPath);
        parcel.writeString(this.imgPath);
        parcel.writeInt(this.fromUid);
        parcel.writeInt(this.msgId);
        parcel.writeInt(this.readFlag);
        parcel.writeLong(this.sendTime);
        parcel.writeInt(this.toUid);
        parcel.writeInt(this.dataType);
        parcel.writeString(this.avatarUrl);
        parcel.writeInt(this.msgSendStatus);
        parcel.writeInt(this.type);
        parcel.writeInt(this.chatType);
        parcel.writeInt(this.msgTag);
        parcel.writeInt(this.isExpiredMsg ? 1 : 0);
    }

    public MsgInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i, int i2, int i3, long j, int i4, int i5, @Nullable String str5, int i6, int i7, int i8, int i9, boolean z) {
        this.chatId = str;
        this.content = str2;
        this.vodPath = str3;
        this.imgPath = str4;
        this.fromUid = i;
        this.msgId = i2;
        this.readFlag = i3;
        this.sendTime = j;
        this.toUid = i4;
        this.dataType = i5;
        this.avatarUrl = str5;
        this.msgSendStatus = i6;
        this.type = i7;
        this.chatType = i8;
        this.msgTag = i9;
        this.isExpiredMsg = z;
    }

    @Nullable
    public final String getChatId() {
        return this.chatId;
    }

    public final void setChatId(@Nullable String str) {
        this.chatId = str;
    }

    @Nullable
    public final String getContent() {
        return this.content;
    }

    public final void setContent(@Nullable String str) {
        this.content = str;
    }

    @Nullable
    public final String getVodPath() {
        return this.vodPath;
    }

    public final void setVodPath(@Nullable String str) {
        this.vodPath = str;
    }

    @Nullable
    public final String getImgPath() {
        return this.imgPath;
    }

    public final void setImgPath(@Nullable String str) {
        this.imgPath = str;
    }

    public final int getFromUid() {
        return this.fromUid;
    }

    public final void setFromUid(int i) {
        this.fromUid = i;
    }

    public final int getMsgId() {
        return this.msgId;
    }

    public final void setMsgId(int i) {
        this.msgId = i;
    }

    public final int getReadFlag() {
        return this.readFlag;
    }

    public final void setReadFlag(int i) {
        this.readFlag = i;
    }

    public final long getSendTime() {
        return this.sendTime;
    }

    public final void setSendTime(long j) {
        this.sendTime = j;
    }

    public final int getToUid() {
        return this.toUid;
    }

    public final void setToUid(int i) {
        this.toUid = i;
    }

    public final int getDataType() {
        return this.dataType;
    }

    public final void setDataType(int i) {
        this.dataType = i;
    }

    @Nullable
    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    public final void setAvatarUrl(@Nullable String str) {
        this.avatarUrl = str;
    }

    public final int getMsgSendStatus() {
        return this.msgSendStatus;
    }

    public final void setMsgSendStatus(int i) {
        this.msgSendStatus = i;
    }

    public final int getType() {
        return this.type;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final int getChatType() {
        return this.chatType;
    }

    public final void setChatType(int i) {
        this.chatType = i;
    }

    public final int getMsgTag() {
        return this.msgTag;
    }

    public final void setMsgTag(int i) {
        this.msgTag = i;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public /* synthetic */ MsgInfo(java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, int r22, int r23, int r24, long r25, int r27, int r28, java.lang.String r29, int r30, int r31, int r32, int r33, boolean r34, int r35, kotlin.jvm.internal.DefaultConstructorMarker r36) {
        /*
            Method dump skipped, instructions count: 177
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.p084im.mvp.model.entity.req.MsgInfo.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, int, int, long, int, int, java.lang.String, int, int, int, int, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public final boolean isExpiredMsg() {
        return this.isExpiredMsg;
    }

    public final void setExpiredMsg(boolean z) {
        this.isExpiredMsg = z;
    }

    @Metadata(m233bv = {1, 0, 3}, m232d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, m231d2 = {"Lcom/seven/movie/im/mvp/model/entity/req/MsgInfo$Companion;", "", "()V", "CHAT_TYPE_ORDER", "", "CHAT_TYPE_USER", "DATA_TYPE_FROM_IMAGE", "DATA_TYPE_FROM_SYSTEM", "DATA_TYPE_FROM_TEXT", "DATA_TYPE_FROM_VIDEO", "DATA_TYPE_ME_IMAGE", "DATA_TYPE_ME_SYSTEM", "DATA_TYPE_ME_TEXT", "DATA_TYPE_ME_VIDEO", "DATA_TYPE_ORDER_FINISH", "MSG_SEND_STATUS_BLACKOUT", "MSG_SEND_STATUS_FAIL", "MSG_SEND_STATUS_NORMAL", "MSG_SEND_STATUS_SENDING", "MSG_SEND_STATUS_SUCCESS", "TYPE_MSG_FINISH", "TYPE_MSG_IMAGE", "TYPE_MSG_SYSTEM", "TYPE_MSG_TEXT", "TYPE_MSG_VIDEO", "module_im_hlwRelease"}, m230k = 1, m229mv = {1, 4, 0})
    /* renamed from: com.seven.movie.im.mvp.model.entity.req.MsgInfo$Companion */
    /* loaded from: classes12.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Nullable
    public final Object getOtherTypeData() {
        return this.otherTypeData;
    }

    public final void setOtherTypeData(@Nullable Object obj) {
        this.otherTypeData = obj;
    }

    public final int readFlag() {
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        if (sessionManager.getUserId() == this.fromUid) {
            return 1;
        }
        return this.readFlag;
    }

    public final int dataType() {
        if (this.type == 100) {
            return 100;
        }
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        if (sessionManager.getUserId() == this.fromUid) {
            int i = this.type;
            if (i == 0) {
                return 20;
            }
            if (i == 1) {
                return 21;
            }
            if (i != 2) {
                return i != 3 ? 20 : 23;
            }
            return 22;
        }
        int i2 = this.type;
        if (i2 != 0) {
            if (i2 == 1) {
                return 11;
            }
            if (i2 == 2) {
                return 12;
            }
            if (i2 == 3) {
                return 13;
            }
        }
        return 10;
    }

    @NotNull
    public final String avatarUrl() {
        String avatarPath;
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        if (sessionManager.getUserId() == this.fromUid) {
            SessionManager sessionManager2 = SessionManager.getDefault();
            Intrinsics.checkNotNullExpressionValue(sessionManager2, "MMKVSessionManager.getDefault()");
            SessionUser sessionUser = sessionManager2.getSessionUser();
            return (sessionUser == null || (avatarPath = sessionUser.getAvatarPath()) == null) ? "" : avatarPath;
        }
        String str = this.avatarUrl;
        return str != null ? str : "";
    }

    @NotNull
    public final MsgInfo addFinishMsg() {
        MsgInfo msgInfo = new MsgInfo(null, null, null, null, 0, 0, 0, 0L, 0, 0, null, 0, 0, 0, 0, false, 65535, null);
        msgInfo.msgId = Integer.MAX_VALUE;
        msgInfo.type = 100;
        return msgInfo;
    }

    @NotNull
    public final MsgOrderInfo toMsgOrderInfo(@NotNull String workCode) {
        Intrinsics.checkNotNullParameter(workCode, "workCode");
        MsgOrderInfo msgOrderInfo = new MsgOrderInfo(null, null, false, 0, 0L, 0, null, 0, null, 0, 0, null, null, 8191, null);
        msgOrderInfo.setContent(this.content);
        if (this.fromUid != 0) {
            msgOrderInfo.setMe(true);
        }
        int i = this.type;
        if (i == 0) {
            msgOrderInfo.setContent(this.content);
        } else if (i == 1) {
            String str = this.imgPath;
            if (str == null) {
                str = "";
            }
            msgOrderInfo.setImgPath(str);
        } else if (i == 2) {
            String str2 = this.vodPath;
            if (str2 == null) {
                str2 = "";
            }
            msgOrderInfo.setVodPath(str2);
            String str3 = this.imgPath;
            if (str3 == null) {
                str3 = "";
            }
            msgOrderInfo.setImgPath(str3);
        } else if (i != 3) {
            msgOrderInfo.setContent(this.content);
        } else {
            msgOrderInfo.setContent(this.content);
        }
        msgOrderInfo.setMsgSendStatus(this.msgSendStatus);
        msgOrderInfo.setWorkCode(workCode);
        msgOrderInfo.setMsgId(this.msgId);
        msgOrderInfo.setSendTime(this.sendTime);
        msgOrderInfo.setType(this.type);
        return msgOrderInfo;
    }
}
