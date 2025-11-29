package com.seven.movie.im.mvp.model.entity.req;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import com.seven.movie.commonservice.cache.entity.ISessionUser;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.im.mvp.model.entity.rep.MsgOrderInfo;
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
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u001d\n\u0002\u0010\u0000\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\b\u0018\u0000 c2\u00020\u0001:\u0001cB¯\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\b\u0012\b\b\u0002\u0010\u0012\u001a\u00020\b\u0012\b\b\u0002\u0010\u0013\u001a\u00020\b\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015¢\u0006\u0002\u0010\u0016J\u0006\u0010D\u001a\u00020\u0000J\u0006\u0010\u000f\u001a\u00020\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010F\u001a\u00020\bHÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010H\u001a\u00020\bHÆ\u0003J\t\u0010I\u001a\u00020\bHÆ\u0003J\t\u0010J\u001a\u00020\bHÆ\u0003J\t\u0010K\u001a\u00020\bHÆ\u0003J\t\u0010L\u001a\u00020\u0015HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010P\u001a\u00020\bHÆ\u0003J\t\u0010Q\u001a\u00020\bHÆ\u0003J\t\u0010R\u001a\u00020\bHÆ\u0003J\t\u0010S\u001a\u00020\fHÆ\u0003J\t\u0010T\u001a\u00020\bHÆ\u0003J³\u0001\u0010U\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0010\u001a\u00020\b2\b\b\u0002\u0010\u0011\u001a\u00020\b2\b\b\u0002\u0010\u0012\u001a\u00020\b2\b\b\u0002\u0010\u0013\u001a\u00020\b2\b\b\u0002\u0010\u0014\u001a\u00020\u0015HÆ\u0001J\u0006\u0010\u000e\u001a\u00020\bJ\t\u0010V\u001a\u00020\bHÖ\u0001J\u0013\u0010W\u001a\u00020\u00152\b\u0010X\u001a\u0004\u0018\u000103HÖ\u0003J\t\u0010Y\u001a\u00020\bHÖ\u0001J\u0006\u0010\n\u001a\u00020\bJ\u000e\u0010Z\u001a\u00020[2\u0006\u0010\\\u001a\u00020\u0003J\t\u0010]\u001a\u00020\u0003HÖ\u0001J\u0019\u0010^\u001a\u00020_2\u0006\u0010`\u001a\u00020a2\u0006\u0010b\u001a\u00020\bHÖ\u0001R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001c\u0010\u001aR\u001a\u0010\u0012\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0018\"\u0004\b\"\u0010\u001aR\u001a\u0010\u000e\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001e\"\u0004\b$\u0010 R\u001a\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001e\"\u0004\b&\u0010 R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0018\"\u0004\b(\u0010\u001aR\u001a\u0010\u0014\u001a\u00020\u0015X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010)\"\u0004\b*\u0010+R\u001a\u0010\t\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u001e\"\u0004\b-\u0010 R\u001a\u0010\u0010\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u001e\"\u0004\b/\u0010 R\u001a\u0010\u0013\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u001e\"\u0004\b1\u0010 R\u001c\u00102\u001a\u0004\u0018\u000103X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001a\u0010\n\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u001e\"\u0004\b9\u0010 R\u001a\u0010\u000b\u001a\u00020\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001a\u0010\r\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u001e\"\u0004\b?\u0010 R\u001a\u0010\u0011\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\u001e\"\u0004\bA\u0010 R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010\u0018\"\u0004\bC\u0010\u001a¨\u0006d"}, d2 = {"Lcom/seven/movie/im/mvp/model/entity/req/MsgInfo;", "Landroid/os/Parcelable;", "chatId", "", "content", "vodPath", "imgPath", "fromUid", "", "msgId", "readFlag", "sendTime", "", "toUid", "dataType", "avatarUrl", "msgSendStatus", "type", "chatType", "msgTag", "isExpiredMsg", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIJIILjava/lang/String;IIIIZ)V", "getAvatarUrl", "()Ljava/lang/String;", "setAvatarUrl", "(Ljava/lang/String;)V", "getChatId", "setChatId", "getChatType", "()I", "setChatType", "(I)V", "getContent", "setContent", "getDataType", "setDataType", "getFromUid", "setFromUid", "getImgPath", "setImgPath", "()Z", "setExpiredMsg", "(Z)V", "getMsgId", "setMsgId", "getMsgSendStatus", "setMsgSendStatus", "getMsgTag", "setMsgTag", "otherTypeData", "", "getOtherTypeData", "()Ljava/lang/Object;", "setOtherTypeData", "(Ljava/lang/Object;)V", "getReadFlag", "setReadFlag", "getSendTime", "()J", "setSendTime", "(J)V", "getToUid", "setToUid", "getType", "setType", "getVodPath", "setVodPath", "addFinishMsg", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "equals", "other", "hashCode", "toMsgOrderInfo", "Lcom/seven/movie/im/mvp/model/entity/rep/MsgOrderInfo;", "workCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "Companion", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class MsgInfo implements Parcelable {
    public static final int CHAT_TYPE_ORDER = 101;
    public static final int CHAT_TYPE_USER = 100;
    public static final android.os.Parcelable.Creator CREATOR = new Creator();
    public static final Companion Companion = new Companion();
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

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/seven/movie/im/mvp/model/entity/req/MsgInfo$Companion;", "", "()V", "CHAT_TYPE_ORDER", "", "CHAT_TYPE_USER", "DATA_TYPE_FROM_IMAGE", "DATA_TYPE_FROM_SYSTEM", "DATA_TYPE_FROM_TEXT", "DATA_TYPE_FROM_VIDEO", "DATA_TYPE_ME_IMAGE", "DATA_TYPE_ME_SYSTEM", "DATA_TYPE_ME_TEXT", "DATA_TYPE_ME_VIDEO", "DATA_TYPE_ORDER_FINISH", "MSG_SEND_STATUS_BLACKOUT", "MSG_SEND_STATUS_FAIL", "MSG_SEND_STATUS_NORMAL", "MSG_SEND_STATUS_SENDING", "MSG_SEND_STATUS_SUCCESS", "TYPE_MSG_FINISH", "TYPE_MSG_IMAGE", "TYPE_MSG_SYSTEM", "TYPE_MSG_TEXT", "TYPE_MSG_VIDEO", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
    public static final class Companion {
        private Companion() {
        }
    }

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 0})
    public static class Creator implements android.os.Parcelable.Creator {
        @NotNull
        public final Object createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "in");
            return new MsgInfo(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readLong(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt() != 0);
        }

        @NotNull
        public final Object[] newArray(int i) {
            return new MsgInfo[i];
        }
    }

    public MsgInfo() {
        this(null, null, null, null, 0, 0, 0, 0, 0, 0, null, 0, 0, 0, 0, false, 65535, null);
    }

    public static /* synthetic */ MsgInfo copy$default(MsgInfo msgInfo, String str, String str2, String str3, String str4, int i, int i2, int i3, long j, int i4, int i5, String str5, int i6, int i7, int i8, int i9, boolean z, int i10, Object obj) {
        MsgInfo msgInfo2 = msgInfo;
        int i11 = i10;
        return msgInfo.copy((i11 & 1) != 0 ? msgInfo2.chatId : str, (i11 & 2) != 0 ? msgInfo2.content : str2, (i11 & 4) != 0 ? msgInfo2.vodPath : str3, (i11 & 8) != 0 ? msgInfo2.imgPath : str4, (i11 & 16) != 0 ? msgInfo2.fromUid : i, (i11 & 32) != 0 ? msgInfo2.msgId : i2, (i11 & 64) != 0 ? msgInfo2.readFlag : i3, (i11 & 128) != 0 ? msgInfo2.sendTime : j, (i11 & 256) != 0 ? msgInfo2.toUid : i4, (i11 & 512) != 0 ? msgInfo2.dataType : i5, (i11 & 1024) != 0 ? msgInfo2.avatarUrl : str5, (i11 & 2048) != 0 ? msgInfo2.msgSendStatus : i6, (i11 & 4096) != 0 ? msgInfo2.type : i7, (i11 & 8192) != 0 ? msgInfo2.chatType : i8, (i11 & 16384) != 0 ? msgInfo2.msgTag : i9, (i11 & 32768) != 0 ? msgInfo2.isExpiredMsg : z);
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

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            if (obj instanceof MsgInfo) {
                MsgInfo msgInfo = (MsgInfo) obj;
                if (Intrinsics.areEqual(this.chatId, msgInfo.chatId) && Intrinsics.areEqual(this.content, msgInfo.content) && Intrinsics.areEqual(this.vodPath, msgInfo.vodPath) && Intrinsics.areEqual(this.imgPath, msgInfo.imgPath) && this.fromUid == msgInfo.fromUid && this.msgId == msgInfo.msgId && this.readFlag == msgInfo.readFlag && this.sendTime == msgInfo.sendTime && this.toUid == msgInfo.toUid && this.dataType == msgInfo.dataType && Intrinsics.areEqual(this.avatarUrl, msgInfo.avatarUrl) && this.msgSendStatus == msgInfo.msgSendStatus && this.type == msgInfo.type && this.chatType == msgInfo.chatType && this.msgTag == msgInfo.msgTag && this.isExpiredMsg == msgInfo.isExpiredMsg) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this.chatId;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.content;
        hashCode = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        str2 = this.vodPath;
        hashCode = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        str2 = this.imgPath;
        hashCode = (((((((((((((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + C$r8$java8methods$utility$Integer$hashCode$II.hashCode(this.fromUid)) * 31) + C$r8$java8methods$utility$Integer$hashCode$II.hashCode(this.msgId)) * 31) + C$r8$java8methods$utility$Integer$hashCode$II.hashCode(this.readFlag)) * 31) + C$r8$java8methods$utility$Long$hashCode$IJ.hashCode(this.sendTime)) * 31) + C$r8$java8methods$utility$Integer$hashCode$II.hashCode(this.toUid)) * 31) + C$r8$java8methods$utility$Integer$hashCode$II.hashCode(this.dataType)) * 31;
        str2 = this.avatarUrl;
        if (str2 != null) {
            i = str2.hashCode();
        }
        hashCode = (((((((((hashCode + i) * 31) + C$r8$java8methods$utility$Integer$hashCode$II.hashCode(this.msgSendStatus)) * 31) + C$r8$java8methods$utility$Integer$hashCode$II.hashCode(this.type)) * 31) + C$r8$java8methods$utility$Integer$hashCode$II.hashCode(this.chatType)) * 31) + C$r8$java8methods$utility$Integer$hashCode$II.hashCode(this.msgTag)) * 31;
        i = this.isExpiredMsg;
        if (i != 0) {
            i = 1;
        }
        return hashCode + i;
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MsgInfo(chatId=");
        stringBuilder.append(this.chatId);
        stringBuilder.append(", content=");
        stringBuilder.append(this.content);
        stringBuilder.append(", vodPath=");
        stringBuilder.append(this.vodPath);
        stringBuilder.append(", imgPath=");
        stringBuilder.append(this.imgPath);
        stringBuilder.append(", fromUid=");
        stringBuilder.append(this.fromUid);
        stringBuilder.append(", msgId=");
        stringBuilder.append(this.msgId);
        stringBuilder.append(", readFlag=");
        stringBuilder.append(this.readFlag);
        stringBuilder.append(", sendTime=");
        stringBuilder.append(this.sendTime);
        stringBuilder.append(", toUid=");
        stringBuilder.append(this.toUid);
        stringBuilder.append(", dataType=");
        stringBuilder.append(this.dataType);
        stringBuilder.append(", avatarUrl=");
        stringBuilder.append(this.avatarUrl);
        stringBuilder.append(", msgSendStatus=");
        stringBuilder.append(this.msgSendStatus);
        stringBuilder.append(", type=");
        stringBuilder.append(this.type);
        stringBuilder.append(", chatType=");
        stringBuilder.append(this.chatType);
        stringBuilder.append(", msgTag=");
        stringBuilder.append(this.msgTag);
        stringBuilder.append(", isExpiredMsg=");
        stringBuilder.append(this.isExpiredMsg);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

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
        parcel.writeInt(this.isExpiredMsg);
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

    public /* synthetic */ MsgInfo(String str, String str2, String str3, String str4, int i, int i2, int i3, long j, int i4, int i5, String str5, int i6, int i7, int i8, int i9, boolean z, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        int i11 = i10;
        String str6 = "";
        String str7 = (i11 & 1) != 0 ? str6 : str;
        String str8 = (i11 & 2) != 0 ? str6 : str2;
        String str9 = (i11 & 4) != 0 ? str6 : str3;
        String str10 = (i11 & 8) != 0 ? str6 : str4;
        int i12 = (i11 & 16) != 0 ? 0 : i;
        int i13 = (i11 & 32) != 0 ? 0 : i2;
        int i14 = (i11 & 64) != 0 ? -1 : i3;
        long j2 = (i11 & 128) != 0 ? 0 : j;
        int i15 = (i11 & 256) != 0 ? 0 : i4;
        int i16 = (i11 & 512) != 0 ? 20 : i5;
        if ((i11 & 1024) == 0) {
            str6 = str5;
        }
        this(str7, str8, str9, str10, i12, i13, i14, j2, i15, i16, str6, (i11 & 2048) != 0 ? 2 : i6, (i11 & 4096) != 0 ? 0 : i7, (i11 & 8192) != 0 ? 100 : i8, (i11 & 16384) != 0 ? false : i9, (i11 & 32768) != 0 ? false : z);
    }

    public final boolean isExpiredMsg() {
        return this.isExpiredMsg;
    }

    public final void setExpiredMsg(boolean z) {
        this.isExpiredMsg = z;
    }

    @Nullable
    public final Object getOtherTypeData() {
        return this.otherTypeData;
    }

    public final void setOtherTypeData(@Nullable Object obj) {
        this.otherTypeData = obj;
    }

    public final int readFlag() {
        ISessionUser iSessionUser = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionUser, "MMKVSessionManager.getDefault()");
        if (iSessionUser.getUserId() == this.fromUid) {
            return 1;
        }
        return this.readFlag;
    }

    public final int dataType() {
        if (this.type == 100) {
            return 100;
        }
        ISessionUser iSessionUser = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionUser, "MMKVSessionManager.getDefault()");
        int i = 20;
        int i2;
        if (iSessionUser.getUserId() == this.fromUid) {
            i2 = this.type;
            if (i2 != 0) {
                if (i2 == 1) {
                    i = 21;
                } else if (i2 == 2) {
                    i = 22;
                } else if (i2 == 3) {
                    i = 23;
                }
            }
        } else {
            i2 = this.type;
            if (i2 != 0) {
                if (i2 == 1) {
                    i = 11;
                } else if (i2 == 2) {
                    i = 12;
                } else if (i2 == 3) {
                    i = 13;
                }
            }
            i = 10;
        }
        return i;
    }

    @NotNull
    public final String avatarUrl() {
        ISessionUser iSessionUser = SessionManager.getDefault();
        String str = "MMKVSessionManager.getDefault()";
        Intrinsics.checkNotNullExpressionValue(iSessionUser, str);
        String str2 = "";
        String avatarPath;
        if (iSessionUser.getUserId() == this.fromUid) {
            iSessionUser = SessionManager.getDefault();
            Intrinsics.checkNotNullExpressionValue(iSessionUser, str);
            SessionUser sessionUser = iSessionUser.getSessionUser();
            if (sessionUser != null) {
                avatarPath = sessionUser.getAvatarPath();
                if (avatarPath != null) {
                    return avatarPath;
                }
            }
            avatarPath = str2;
            return avatarPath;
        }
        avatarPath = this.avatarUrl;
        if (avatarPath == null) {
            avatarPath = str2;
        }
        return avatarPath;
    }

    @NotNull
    public final MsgInfo addFinishMsg() {
        MsgInfo msgInfo = r0;
        MsgInfo msgInfo2 = new MsgInfo(null, null, null, null, 0, 0, 0, 0, 0, 0, null, 0, 0, 0, 0, false, 65535, null);
        MsgInfo msgInfo3 = msgInfo;
        msgInfo3.msgId = Integer.MAX_VALUE;
        msgInfo3.type = 100;
        return msgInfo3;
    }

    @NotNull
    public final MsgOrderInfo toMsgOrderInfo(@NotNull String str) {
        String str2 = str;
        Intrinsics.checkNotNullParameter(str2, "workCode");
        MsgOrderInfo msgOrderInfo = new MsgOrderInfo(null, null, false, 0, 0, 0, null, 0, null, 0, 0, null, null, 8191, null);
        msgOrderInfo.setContent(this.content);
        if (this.fromUid != 0) {
            msgOrderInfo.setMe(true);
        }
        int i = r0.type;
        if (i != 0) {
            String str3 = "";
            String str4;
            if (i == 1) {
                str4 = r0.imgPath;
                if (str4 == null) {
                    str4 = str3;
                }
                msgOrderInfo.setImgPath(str4);
            } else if (i == 2) {
                str4 = r0.vodPath;
                if (str4 == null) {
                    str4 = str3;
                }
                msgOrderInfo.setVodPath(str4);
                str4 = r0.imgPath;
                if (str4 == null) {
                    str4 = str3;
                }
                msgOrderInfo.setImgPath(str4);
            } else if (i != 3) {
                msgOrderInfo.setContent(r0.content);
            } else {
                msgOrderInfo.setContent(r0.content);
            }
        } else {
            msgOrderInfo.setContent(r0.content);
        }
        msgOrderInfo.setMsgSendStatus(r0.msgSendStatus);
        msgOrderInfo.setWorkCode(str2);
        msgOrderInfo.setMsgId(r0.msgId);
        msgOrderInfo.setSendTime(r0.sendTime);
        msgOrderInfo.setType(r0.type);
        return msgOrderInfo;
    }
}
