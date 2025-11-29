package com.seven.movie.commonservice.p071im.bean;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.util.UriUtil;
import com.seven.movie.commonservice.api.ApiConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Parcelize
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b'\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u000eJ\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u000bHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0007HÆ\u0003Jk\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\t\u00101\u001a\u00020\u000bHÖ\u0001J\u0013\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u000105HÖ\u0003J\t\u00106\u001a\u00020\u000bHÖ\u0001J\b\u00107\u001a\u00020\u0007H\u0016J\u0019\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\u000bHÖ\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u0012R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0016\"\u0004\b\u001e\u0010\u0018R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0016\"\u0004\b \u0010\u0018R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0010\"\u0004\b&\u0010\u0012¨\u0006="}, m104d2 = {"Lcom/seven/movie/commonservice/im/bean/SocketMessageInfo;", "Landroid/os/Parcelable;", "msgId", "", "fromUid", "toUid", "chatId", "", UriUtil.LOCAL_CONTENT_SCHEME, "sendTime", "type", "", "imgPath", "vodPath", "(JJJLjava/lang/String;Ljava/lang/String;JILjava/lang/String;Ljava/lang/String;)V", "getChatId", "()Ljava/lang/String;", "setChatId", "(Ljava/lang/String;)V", "getContent", "setContent", "getFromUid", "()J", "setFromUid", "(J)V", "getImgPath", "setImgPath", "getMsgId", "setMsgId", "getSendTime", "setSendTime", "getToUid", "setToUid", "getType", "()I", "setType", "(I)V", "getVodPath", "setVodPath", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "equals", "", ApiConstant.SEARCH_RESULT.OTHER, "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
@SuppressLint({"ParcelCreator"})
/* renamed from: com.seven.movie.commonservice.im.bean.SocketMessageInfo */
/* loaded from: classes10.dex */
public final class SocketMessageInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = new Creator();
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

    @Metadata(m106bv = {1, 0, 3}, m103k = 3, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.commonservice.im.bean.SocketMessageInfo$Creator */
    /* loaded from: classes10.dex */
    public static class Creator implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final Object createFromParcel(@NotNull Parcel in) {
            Intrinsics.checkNotNullParameter(in, "in");
            return new SocketMessageInfo(in.readLong(), in.readLong(), in.readLong(), in.readString(), in.readString(), in.readLong(), in.readInt(), in.readString(), in.readString());
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public final Object[] newArray(int i) {
            return new SocketMessageInfo[i];
        }
    }

    public SocketMessageInfo() {
        this(0L, 0L, 0L, null, null, 0L, 0, null, null, 511, null);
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

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SocketMessageInfo)) {
            return false;
        }
        SocketMessageInfo socketMessageInfo = (SocketMessageInfo) obj;
        return this.msgId == socketMessageInfo.msgId && this.fromUid == socketMessageInfo.fromUid && this.toUid == socketMessageInfo.toUid && Intrinsics.areEqual(this.chatId, socketMessageInfo.chatId) && Intrinsics.areEqual(this.content, socketMessageInfo.content) && this.sendTime == socketMessageInfo.sendTime && this.type == socketMessageInfo.type && Intrinsics.areEqual(this.imgPath, socketMessageInfo.imgPath) && Intrinsics.areEqual(this.vodPath, socketMessageInfo.vodPath);
    }

    public int hashCode() {
        long j = this.msgId;
        long j2 = this.fromUid;
        long j3 = this.toUid;
        int i = ((((((int) (j ^ (j >>> 32))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        String str = this.chatId;
        int i2 = 0;
        int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.content;
        int hashCode2 = str2 != null ? str2.hashCode() : 0;
        long j4 = this.sendTime;
        int i3 = (((((hashCode + hashCode2) * 31) + ((int) (j4 ^ (j4 >>> 32)))) * 31) + this.type) * 31;
        String str3 = this.imgPath;
        int hashCode3 = (i3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.vodPath;
        if (str4 != null) {
            i2 = str4.hashCode();
        }
        return hashCode3 + i2;
    }

    @Override // android.os.Parcelable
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
        this((i2 & 1) != 0 ? 0L : j, (i2 & 2) != 0 ? 0L : j2, (i2 & 4) != 0 ? 0L : j3, (i2 & 8) != 0 ? null : str, (i2 & 16) != 0 ? null : str2, (i2 & 32) == 0 ? j4 : 0L, (i2 & 64) != 0 ? 0 : i, (i2 & 128) != 0 ? null : str3, (i2 & 256) == 0 ? str4 : null);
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
        return "SocketMessageInfo(msgId=" + this.msgId + ", fromUid=" + this.fromUid + ", toUid=" + this.toUid + ", chatId=" + this.chatId + ", content=" + this.content + ", sendTime=" + this.sendTime + ", type=" + this.type + ", imgPath=" + this.imgPath + ", vodPath=" + this.vodPath + ')';
    }
}
