package com.seven.movie.p084im.mvp.model.entity.rep;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.util.UriUtil;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.p084im.mvp.model.entity.req.MsgInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Parcelize
@Metadata(m233bv = {1, 0, 3}, m232d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b;\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 P2\u00020\u0001:\u0001PB\u0089\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003¢\u0006\u0002\u0010\u0013J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00106\u001a\u00020\bHÆ\u0003J\t\u00107\u001a\u00020\bHÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0006HÆ\u0003J\t\u0010<\u001a\u00020\bHÆ\u0003J\t\u0010=\u001a\u00020\nHÆ\u0003J\t\u0010>\u001a\u00020\bHÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\bHÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\u008d\u0001\u0010B\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\b2\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u0003HÆ\u0001J\t\u0010C\u001a\u00020\bHÖ\u0001J\u0013\u0010D\u001a\u00020\u00062\b\u0010E\u001a\u0004\u0018\u00010FHÖ\u0003J\t\u0010G\u001a\u00020\bHÖ\u0001J\u0006\u0010H\u001a\u00020IJ\t\u0010J\u001a\u00020\u0003HÖ\u0001J\u0019\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020N2\u0006\u0010O\u001a\u00020\bHÖ\u0001R\u001a\u0010\u000e\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\u001a\u0010\u0012\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017R\u001a\u0010\r\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0015\"\u0004\b!\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\"\"\u0004\b#\u0010$R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001d\"\u0004\b&\u0010\u001fR\u001a\u0010\u000f\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u001d\"\u0004\b(\u0010\u001fR\u001a\u0010\u0010\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u001d\"\u0004\b*\u0010\u001fR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001a\u0010\u000b\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u001d\"\u0004\b0\u0010\u001fR\u001a\u0010\f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0015\"\u0004\b2\u0010\u0017R\u001a\u0010\u0011\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u0015\"\u0004\b4\u0010\u0017¨\u0006Q"}, m231d2 = {"Lcom/seven/movie/im/mvp/model/entity/rep/MsgOrderInfo;", "Landroid/os/Parcelable;", UriUtil.LOCAL_CONTENT_SCHEME, "", "imgPath", "isMe", "", "msgId", "", "sendTime", "", "type", "vodPath", "dataType", "avatarUrl", "msgSendStatus", "msgTag", "workCode", "coverPath", "(Ljava/lang/String;Ljava/lang/String;ZIJILjava/lang/String;ILjava/lang/String;IILjava/lang/String;Ljava/lang/String;)V", "getAvatarUrl", "()Ljava/lang/String;", "setAvatarUrl", "(Ljava/lang/String;)V", "getContent", "setContent", "getCoverPath", "setCoverPath", "getDataType", "()I", "setDataType", "(I)V", "getImgPath", "setImgPath", "()Z", "setMe", "(Z)V", "getMsgId", "setMsgId", "getMsgSendStatus", "setMsgSendStatus", "getMsgTag", "setMsgTag", "getSendTime", "()J", "setSendTime", "(J)V", "getType", "setType", "getVodPath", "setVodPath", "getWorkCode", "setWorkCode", "component1", "component10", "component11", "component12", "component13", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "equals", ApiConstant.SEARCH_RESULT.OTHER, "", "hashCode", "toMsgInfo", "Lcom/seven/movie/im/mvp/model/entity/req/MsgInfo;", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "Companion", "module_im_hlwRelease"}, m230k = 1, m229mv = {1, 4, 0})
@SuppressLint({"ParcelCreator"})
/* renamed from: com.seven.movie.im.mvp.model.entity.rep.MsgOrderInfo */
/* loaded from: classes12.dex */
public final class MsgOrderInfo implements Parcelable {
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
    public static final Companion Companion = new Companion(null);
    public static final Parcelable.Creator CREATOR = new Creator();

    @Metadata(m233bv = {1, 0, 3}, m230k = 3, m229mv = {1, 4, 0})
    /* renamed from: com.seven.movie.im.mvp.model.entity.rep.MsgOrderInfo$Creator */
    /* loaded from: classes12.dex */
    public static class Creator implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final Object createFromParcel(@NotNull Parcel in) {
            Intrinsics.checkNotNullParameter(in, "in");
            return new MsgOrderInfo(in.readString(), in.readString(), in.readInt() != 0, in.readInt(), in.readLong(), in.readInt(), in.readString(), in.readInt(), in.readString(), in.readInt(), in.readInt(), in.readString(), in.readString());
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public final Object[] newArray(int i) {
            return new MsgOrderInfo[i];
        }
    }

    public MsgOrderInfo() {
        this(null, null, false, 0, 0L, 0, null, 0, null, 0, 0, null, null, 8191, null);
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
    public final MsgOrderInfo copy(@Nullable String str, @NotNull String imgPath, boolean z, int i, long j, int i2, @NotNull String vodPath, int i3, @NotNull String avatarUrl, int i4, int i5, @NotNull String workCode, @NotNull String coverPath) {
        Intrinsics.checkNotNullParameter(imgPath, "imgPath");
        Intrinsics.checkNotNullParameter(vodPath, "vodPath");
        Intrinsics.checkNotNullParameter(avatarUrl, "avatarUrl");
        Intrinsics.checkNotNullParameter(workCode, "workCode");
        Intrinsics.checkNotNullParameter(coverPath, "coverPath");
        return new MsgOrderInfo(str, imgPath, z, i, j, i2, vodPath, i3, avatarUrl, i4, i5, workCode, coverPath);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MsgOrderInfo)) {
            return false;
        }
        MsgOrderInfo msgOrderInfo = (MsgOrderInfo) obj;
        return Intrinsics.areEqual(this.content, msgOrderInfo.content) && Intrinsics.areEqual(this.imgPath, msgOrderInfo.imgPath) && this.isMe == msgOrderInfo.isMe && this.msgId == msgOrderInfo.msgId && this.sendTime == msgOrderInfo.sendTime && this.type == msgOrderInfo.type && Intrinsics.areEqual(this.vodPath, msgOrderInfo.vodPath) && this.dataType == msgOrderInfo.dataType && Intrinsics.areEqual(this.avatarUrl, msgOrderInfo.avatarUrl) && this.msgSendStatus == msgOrderInfo.msgSendStatus && this.msgTag == msgOrderInfo.msgTag && Intrinsics.areEqual(this.workCode, msgOrderInfo.workCode) && Intrinsics.areEqual(this.coverPath, msgOrderInfo.coverPath);
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        String str = this.content;
        int i = 0;
        int hashCode7 = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.imgPath;
        int hashCode8 = (hashCode7 + (str2 != null ? str2.hashCode() : 0)) * 31;
        boolean z = this.isMe;
        if (z) {
            z = true;
        }
        int i2 = z ? 1 : 0;
        int i3 = z ? 1 : 0;
        hashCode = Integer.valueOf(this.msgId).hashCode();
        hashCode2 = Long.valueOf(this.sendTime).hashCode();
        hashCode3 = Integer.valueOf(this.type).hashCode();
        int i4 = (((((((hashCode8 + i2) * 31) + hashCode) * 31) + hashCode2) * 31) + hashCode3) * 31;
        String str3 = this.vodPath;
        int hashCode9 = str3 != null ? str3.hashCode() : 0;
        hashCode4 = Integer.valueOf(this.dataType).hashCode();
        int i5 = (((i4 + hashCode9) * 31) + hashCode4) * 31;
        String str4 = this.avatarUrl;
        int hashCode10 = str4 != null ? str4.hashCode() : 0;
        hashCode5 = Integer.valueOf(this.msgSendStatus).hashCode();
        hashCode6 = Integer.valueOf(this.msgTag).hashCode();
        int i6 = (((((i5 + hashCode10) * 31) + hashCode5) * 31) + hashCode6) * 31;
        String str5 = this.workCode;
        int hashCode11 = (i6 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.coverPath;
        if (str6 != null) {
            i = str6.hashCode();
        }
        return hashCode11 + i;
    }

    @NotNull
    public String toString() {
        return "MsgOrderInfo(content=" + this.content + ", imgPath=" + this.imgPath + ", isMe=" + this.isMe + ", msgId=" + this.msgId + ", sendTime=" + this.sendTime + ", type=" + this.type + ", vodPath=" + this.vodPath + ", dataType=" + this.dataType + ", avatarUrl=" + this.avatarUrl + ", msgSendStatus=" + this.msgSendStatus + ", msgTag=" + this.msgTag + ", workCode=" + this.workCode + ", coverPath=" + this.coverPath + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.content);
        parcel.writeString(this.imgPath);
        parcel.writeInt(this.isMe ? 1 : 0);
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

    public MsgOrderInfo(@Nullable String str, @NotNull String imgPath, boolean z, int i, long j, int i2, @NotNull String vodPath, int i3, @NotNull String avatarUrl, int i4, int i5, @NotNull String workCode, @NotNull String coverPath) {
        Intrinsics.checkNotNullParameter(imgPath, "imgPath");
        Intrinsics.checkNotNullParameter(vodPath, "vodPath");
        Intrinsics.checkNotNullParameter(avatarUrl, "avatarUrl");
        Intrinsics.checkNotNullParameter(workCode, "workCode");
        Intrinsics.checkNotNullParameter(coverPath, "coverPath");
        this.content = str;
        this.imgPath = imgPath;
        this.isMe = z;
        this.msgId = i;
        this.sendTime = j;
        this.type = i2;
        this.vodPath = vodPath;
        this.dataType = i3;
        this.avatarUrl = avatarUrl;
        this.msgSendStatus = i4;
        this.msgTag = i5;
        this.workCode = workCode;
        this.coverPath = coverPath;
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

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public /* synthetic */ MsgOrderInfo(java.lang.String r16, java.lang.String r17, boolean r18, int r19, long r20, int r22, java.lang.String r23, int r24, java.lang.String r25, int r26, int r27, java.lang.String r28, java.lang.String r29, int r30, kotlin.jvm.internal.DefaultConstructorMarker r31) {
        /*
            r15 = this;
            r0 = r30
            r1 = r0 & 1
            java.lang.String r2 = ""
            if (r1 == 0) goto La
            r1 = r2
            goto Lc
        La:
            r1 = r16
        Lc:
            r3 = r0 & 2
            if (r3 == 0) goto L12
            r3 = r2
            goto L14
        L12:
            r3 = r17
        L14:
            r4 = r0 & 4
            r5 = 0
            if (r4 == 0) goto L1b
            r4 = 0
            goto L1d
        L1b:
            r4 = r18
        L1d:
            r6 = r0 & 8
            if (r6 == 0) goto L23
            r6 = 0
            goto L25
        L23:
            r6 = r19
        L25:
            r7 = r0 & 16
            if (r7 == 0) goto L2c
            r7 = 0
            goto L2e
        L2c:
            r7 = r20
        L2e:
            r9 = r0 & 32
            if (r9 == 0) goto L34
            r9 = 0
            goto L36
        L34:
            r9 = r22
        L36:
            r10 = r0 & 64
            if (r10 == 0) goto L3c
            r10 = r2
            goto L3e
        L3c:
            r10 = r23
        L3e:
            r11 = r0 & 128(0x80, float:1.794E-43)
            if (r11 == 0) goto L45
            r11 = 20
            goto L47
        L45:
            r11 = r24
        L47:
            r12 = r0 & 256(0x100, float:3.59E-43)
            if (r12 == 0) goto L4d
            r12 = r2
            goto L4f
        L4d:
            r12 = r25
        L4f:
            r13 = r0 & 512(0x200, float:7.175E-43)
            if (r13 == 0) goto L55
            r13 = 2
            goto L57
        L55:
            r13 = r26
        L57:
            r14 = r0 & 1024(0x400, float:1.435E-42)
            if (r14 == 0) goto L5c
            goto L5e
        L5c:
            r5 = r27
        L5e:
            r14 = r0 & 2048(0x800, float:2.87E-42)
            if (r14 == 0) goto L64
            r14 = r2
            goto L66
        L64:
            r14 = r28
        L66:
            r0 = r0 & 4096(0x1000, float:5.74E-42)
            if (r0 == 0) goto L6b
            goto L6d
        L6b:
            r2 = r29
        L6d:
            r16 = r15
            r17 = r1
            r18 = r3
            r19 = r4
            r20 = r6
            r21 = r7
            r23 = r9
            r24 = r10
            r25 = r11
            r26 = r12
            r27 = r13
            r28 = r5
            r29 = r14
            r30 = r2
            r16.<init>(r17, r18, r19, r20, r21, r23, r24, r25, r26, r27, r28, r29, r30)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.p084im.mvp.model.entity.rep.MsgOrderInfo.<init>(java.lang.String, java.lang.String, boolean, int, long, int, java.lang.String, int, java.lang.String, int, int, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    @NotNull
    public final String getCoverPath() {
        return this.coverPath;
    }

    public final void setCoverPath(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.coverPath = str;
    }

    @Metadata(m233bv = {1, 0, 3}, m232d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m231d2 = {"Lcom/seven/movie/im/mvp/model/entity/rep/MsgOrderInfo$Companion;", "", "()V", "DATA_TYPE_FROM_TEXT", "", "DATA_TYPE_ME_TEXT", "MSG_SEND_STATUS_BLACKOUT", "MSG_SEND_STATUS_FAIL", "MSG_SEND_STATUS_NORMAL", "MSG_SEND_STATUS_SENDING", "MSG_SEND_STATUS_SUCCESS", "module_im_hlwRelease"}, m230k = 1, m229mv = {1, 4, 0})
    /* renamed from: com.seven.movie.im.mvp.model.entity.rep.MsgOrderInfo$Companion */
    /* loaded from: classes12.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @NotNull
    public final MsgInfo toMsgInfo() {
        int i;
        MsgInfo msgInfo = new MsgInfo(null, null, null, null, 0, 0, 0, 0L, 0, 0, null, 0, 0, 0, 0, false, 65535, null);
        String str = this.content;
        String str2 = "";
        msgInfo.setContent(str != null ? str : str2);
        if (this.isMe) {
            SessionManager sessionManager = SessionManager.getDefault();
            Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
            i = sessionManager.getUserId();
        } else {
            i = 0;
        }
        msgInfo.setFromUid(i);
        int i2 = this.type;
        if (i2 == 0) {
            String str3 = this.content;
            if (str3 != null) {
                str2 = str3;
            }
            msgInfo.setContent(str2);
        } else if (i2 == 1) {
            msgInfo.setImgPath(this.imgPath);
        } else if (i2 == 2) {
            msgInfo.setVodPath(this.vodPath);
            msgInfo.setImgPath(this.imgPath);
        } else if (i2 != 3) {
            String str4 = this.content;
            if (str4 != null) {
                str2 = str4;
            }
            msgInfo.setContent(str2);
        } else {
            String str5 = this.content;
            if (str5 != null) {
                str2 = str5;
            }
            msgInfo.setContent(str2);
        }
        msgInfo.setMsgSendStatus(this.msgSendStatus);
        msgInfo.setMsgId(this.msgId);
        msgInfo.setReadFlag(1);
        msgInfo.setSendTime(this.sendTime);
        msgInfo.setToUid(0);
        msgInfo.setAvatarUrl(this.avatarUrl);
        msgInfo.setChatType(101);
        msgInfo.setType(this.type);
        return msgInfo;
    }
}
