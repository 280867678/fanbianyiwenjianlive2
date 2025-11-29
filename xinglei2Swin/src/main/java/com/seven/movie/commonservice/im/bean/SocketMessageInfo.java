package com.seven.movie.commonservice.im.bean;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SuppressLint({"ParcelCreator"})
@Parcelize
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b'\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001Bg\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u000eJ\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u000bHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0007HÆ\u0003Jk\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\t\u00101\u001a\u00020\u000bHÖ\u0001J\u0013\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u000105HÖ\u0003J\t\u00106\u001a\u00020\u000bHÖ\u0001J\b\u00107\u001a\u00020\u0007H\u0016J\u0019\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\u000bHÖ\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u0012R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018R\u001a\u0010\t\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0016\"\u0004\b\u001e\u0010\u0018R\u001a\u0010\u0005\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0016\"\u0004\b \u0010\u0018R\u001a\u0010\n\u001a\u00020\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0010\"\u0004\b&\u0010\u0012¨\u0006="}, d2 = {"Lcom/seven/movie/commonservice/im/bean/SocketMessageInfo;", "Landroid/os/Parcelable;", "msgId", "", "fromUid", "toUid", "chatId", "", "content", "sendTime", "type", "", "imgPath", "vodPath", "(JJJLjava/lang/String;Ljava/lang/String;JILjava/lang/String;Ljava/lang/String;)V", "getChatId", "()Ljava/lang/String;", "setChatId", "(Ljava/lang/String;)V", "getContent", "setContent", "getFromUid", "()J", "setFromUid", "(J)V", "getImgPath", "setImgPath", "getMsgId", "setMsgId", "getSendTime", "setSendTime", "getToUid", "setToUid", "getType", "()I", "setType", "(I)V", "getVodPath", "setVodPath", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "CommonService_release"}, k = 1, mv = {1, 4, 0})
public final class SocketMessageInfo implements Parcelable {
    public static final android.os.Parcelable.Creator CREATOR = new Creator();
    @Nullable
    private String chatId;
    @Nullable
    private String content;
    private long fromUid;
    @Nullable
    private String imgPath;
    private long msgId;
    private long sendTime;
    private long toUid;
    private int type;
    @Nullable
    private String vodPath;

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 0})
    public static class Creator implements android.os.Parcelable.Creator {
        @NotNull
        public final Object createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "in");
            return new SocketMessageInfo(parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readInt(), parcel.readString(), parcel.readString());
        }

        @NotNull
        public final Object[] newArray(int i) {
            return new SocketMessageInfo[i];
        }
    }

    public SocketMessageInfo() {
        this(0, 0, 0, null, null, 0, 0, null, null, 511, null);
    }

    public static /* synthetic */ SocketMessageInfo copy$default(SocketMessageInfo socketMessageInfo, long j, long j2, long j3, String str, String str2, long j4, int i, String str3, String str4, int i2, Object obj) {
        SocketMessageInfo socketMessageInfo2 = socketMessageInfo;
        int i3 = i2;
        return socketMessageInfo.copy((i3 & 1) != 0 ? socketMessageInfo2.msgId : j, (i3 & 2) != 0 ? socketMessageInfo2.fromUid : j2, (i3 & 4) != 0 ? socketMessageInfo2.toUid : j3, (i3 & 8) != 0 ? socketMessageInfo2.chatId : str, (i3 & 16) != 0 ? socketMessageInfo2.content : str2, (i3 & 32) != 0 ? socketMessageInfo2.sendTime : j4, (i3 & 64) != 0 ? socketMessageInfo2.type : i, (i3 & 128) != 0 ? socketMessageInfo2.imgPath : str3, (i3 & 256) != 0 ? socketMessageInfo2.vodPath : str4);
    }

    public final long component1() {
        return this.msgId;
    }

    public final long component2() {
        return this.fromUid;
    }

    public final long component3() {
        return this.toUid;
    }

    @Nullable
    public final String component4() {
        return this.chatId;
    }

    @Nullable
    public final String component5() {
        return this.content;
    }

    public final long component6() {
        return this.sendTime;
    }

    public final int component7() {
        return this.type;
    }

    @Nullable
    public final String component8() {
        return this.imgPath;
    }

    @Nullable
    public final String component9() {
        return this.vodPath;
    }

    @NotNull
    public final SocketMessageInfo copy(long j, long j2, long j3, @Nullable String str, @Nullable String str2, long j4, int i, @Nullable String str3, @Nullable String str4) {
        return new SocketMessageInfo(j, j2, j3, str, str2, j4, i, str3, str4);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            if (obj instanceof SocketMessageInfo) {
                SocketMessageInfo socketMessageInfo = (SocketMessageInfo) obj;
                if (this.msgId == socketMessageInfo.msgId && this.fromUid == socketMessageInfo.fromUid && this.toUid == socketMessageInfo.toUid && Intrinsics.areEqual(this.chatId, socketMessageInfo.chatId) && Intrinsics.areEqual(this.content, socketMessageInfo.content) && this.sendTime == socketMessageInfo.sendTime && this.type == socketMessageInfo.type && Intrinsics.areEqual(this.imgPath, socketMessageInfo.imgPath) && Intrinsics.areEqual(this.vodPath, socketMessageInfo.vodPath)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        long j = this.msgId;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.fromUid;
        i = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        j2 = this.toUid;
        i = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str = this.chatId;
        int i2 = 0;
        i = (i + (str != null ? str.hashCode() : 0)) * 31;
        str = this.content;
        i = (i + (str != null ? str.hashCode() : 0)) * 31;
        long j3 = this.sendTime;
        i = (((i + ((int) (j3 ^ (j3 >>> 32)))) * 31) + this.type) * 31;
        str = this.imgPath;
        i = (i + (str != null ? str.hashCode() : 0)) * 31;
        str = this.vodPath;
        if (str != null) {
            i2 = str.hashCode();
        }
        return i + i2;
    }

    public void writeToParcel(@NotNull Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeLong(this.msgId);
        parcel.writeLong(this.fromUid);
        parcel.writeLong(this.toUid);
        parcel.writeString(this.chatId);
        parcel.writeString(this.content);
        parcel.writeLong(this.sendTime);
        parcel.writeInt(this.type);
        parcel.writeString(this.imgPath);
        parcel.writeString(this.vodPath);
    }

    public SocketMessageInfo(long j, long j2, long j3, @Nullable String str, @Nullable String str2, long j4, int i, @Nullable String str3, @Nullable String str4) {
        this.msgId = j;
        this.fromUid = j2;
        this.toUid = j3;
        this.chatId = str;
        this.content = str2;
        this.sendTime = j4;
        this.type = i;
        this.imgPath = str3;
        this.vodPath = str4;
    }

    public final long getMsgId() {
        return this.msgId;
    }

    public final void setMsgId(long j) {
        this.msgId = j;
    }

    public final long getFromUid() {
        return this.fromUid;
    }

    public final void setFromUid(long j) {
        this.fromUid = j;
    }

    public final long getToUid() {
        return this.toUid;
    }

    public final void setToUid(long j) {
        this.toUid = j;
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

    @Nullable
    public final String getImgPath() {
        return this.imgPath;
    }

    public final void setImgPath(@Nullable String str) {
        this.imgPath = str;
    }

    public /* synthetic */ SocketMessageInfo(long j, long j2, long j3, String str, String str2, long j4, int i, String str3, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        int i3 = i2;
        long j5 = 0;
        long j6 = (i3 & 1) != 0 ? 0 : j;
        long j7 = (i3 & 2) != 0 ? 0 : j2;
        long j8 = (i3 & 4) != 0 ? 0 : j3;
        String str5 = null;
        String str6 = (i3 & 8) != 0 ? null : str;
        String str7 = (i3 & 16) != 0 ? null : str2;
        if ((i3 & 32) == 0) {
            j5 = j4;
        }
        int i4 = (i3 & 64) != 0 ? 0 : i;
        String str8 = (i3 & 128) != 0 ? null : str3;
        if ((i3 & 256) == 0) {
            str5 = str4;
        }
        this(j6, j7, j8, str6, str7, j5, i4, str8, str5);
    }

    @Nullable
    public final String getVodPath() {
        return this.vodPath;
    }

    public final void setVodPath(@Nullable String str) {
        this.vodPath = str;
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SocketMessageInfo(msgId=");
        stringBuilder.append(this.msgId);
        stringBuilder.append(", fromUid=");
        stringBuilder.append(this.fromUid);
        stringBuilder.append(", toUid=");
        stringBuilder.append(this.toUid);
        stringBuilder.append(", chatId=");
        stringBuilder.append(this.chatId);
        stringBuilder.append(", content=");
        stringBuilder.append(this.content);
        stringBuilder.append(", sendTime=");
        stringBuilder.append(this.sendTime);
        stringBuilder.append(", type=");
        stringBuilder.append(this.type);
        stringBuilder.append(", imgPath=");
        stringBuilder.append(this.imgPath);
        stringBuilder.append(", vodPath=");
        stringBuilder.append(this.vodPath);
        stringBuilder.append(')');
        return stringBuilder.toString();
    }
}
