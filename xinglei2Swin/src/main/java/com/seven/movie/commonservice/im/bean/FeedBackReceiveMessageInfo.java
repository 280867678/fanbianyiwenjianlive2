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
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b(\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B]\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010)\u001a\u00020\tHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003Ja\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\t\u0010/\u001a\u00020\tHÖ\u0001J\u0013\u00100\u001a\u00020\u00052\b\u00101\u001a\u0004\u0018\u000102HÖ\u0003J\t\u00103\u001a\u00020\tHÖ\u0001J\b\u00104\u001a\u00020\u0007H\u0016J\u0019\u00105\u001a\u0002062\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020\tHÖ\u0001R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\r\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001bR\u001a\u0010\b\u001a\u00020\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0010\"\u0004\b#\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0010\"\u0004\b%\u0010\u0012¨\u0006:"}, d2 = {"Lcom/seven/movie/commonservice/im/bean/FeedBackReceiveMessageInfo;", "Landroid/os/Parcelable;", "msgId", "", "isMe", "", "workCode", "", "type", "", "content", "imgPath", "vodPath", "sendTime", "(JZLjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getContent", "()Ljava/lang/String;", "setContent", "(Ljava/lang/String;)V", "getImgPath", "setImgPath", "()Z", "setMe", "(Z)V", "getMsgId", "()J", "setMsgId", "(J)V", "getSendTime", "setSendTime", "getType", "()I", "setType", "(I)V", "getVodPath", "setVodPath", "getWorkCode", "setWorkCode", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "CommonService_release"}, k = 1, mv = {1, 4, 0})
public final class FeedBackReceiveMessageInfo implements Parcelable {
    public static final android.os.Parcelable.Creator CREATOR = new Creator();
    @Nullable
    private String content;
    @Nullable
    private String imgPath;
    private boolean isMe;
    private long msgId;
    private long sendTime;
    private int type;
    @Nullable
    private String vodPath;
    @Nullable
    private String workCode;

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 0})
    public static class Creator implements android.os.Parcelable.Creator {
        @NotNull
        public final Object createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "in");
            return new FeedBackReceiveMessageInfo(parcel.readLong(), parcel.readInt() != 0, parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readLong());
        }

        @NotNull
        public final Object[] newArray(int i) {
            return new FeedBackReceiveMessageInfo[i];
        }
    }

    public FeedBackReceiveMessageInfo() {
        this(0, false, null, 0, null, null, null, 0, 255, null);
    }

    public static /* synthetic */ FeedBackReceiveMessageInfo copy$default(FeedBackReceiveMessageInfo feedBackReceiveMessageInfo, long j, boolean z, String str, int i, String str2, String str3, String str4, long j2, int i2, Object obj) {
        FeedBackReceiveMessageInfo feedBackReceiveMessageInfo2 = feedBackReceiveMessageInfo;
        int i3 = i2;
        return feedBackReceiveMessageInfo.copy((i3 & 1) != 0 ? feedBackReceiveMessageInfo2.msgId : j, (i3 & 2) != 0 ? feedBackReceiveMessageInfo2.isMe : z, (i3 & 4) != 0 ? feedBackReceiveMessageInfo2.workCode : str, (i3 & 8) != 0 ? feedBackReceiveMessageInfo2.type : i, (i3 & 16) != 0 ? feedBackReceiveMessageInfo2.content : str2, (i3 & 32) != 0 ? feedBackReceiveMessageInfo2.imgPath : str3, (i3 & 64) != 0 ? feedBackReceiveMessageInfo2.vodPath : str4, (i3 & 128) != 0 ? feedBackReceiveMessageInfo2.sendTime : j2);
    }

    public final long component1() {
        return this.msgId;
    }

    public final boolean component2() {
        return this.isMe;
    }

    @Nullable
    public final String component3() {
        return this.workCode;
    }

    public final int component4() {
        return this.type;
    }

    @Nullable
    public final String component5() {
        return this.content;
    }

    @Nullable
    public final String component6() {
        return this.imgPath;
    }

    @Nullable
    public final String component7() {
        return this.vodPath;
    }

    public final long component8() {
        return this.sendTime;
    }

    @NotNull
    public final FeedBackReceiveMessageInfo copy(long j, boolean z, @Nullable String str, int i, @Nullable String str2, @Nullable String str3, @Nullable String str4, long j2) {
        return new FeedBackReceiveMessageInfo(j, z, str, i, str2, str3, str4, j2);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            if (obj instanceof FeedBackReceiveMessageInfo) {
                FeedBackReceiveMessageInfo feedBackReceiveMessageInfo = (FeedBackReceiveMessageInfo) obj;
                if (this.msgId == feedBackReceiveMessageInfo.msgId && this.isMe == feedBackReceiveMessageInfo.isMe && Intrinsics.areEqual(this.workCode, feedBackReceiveMessageInfo.workCode) && this.type == feedBackReceiveMessageInfo.type && Intrinsics.areEqual(this.content, feedBackReceiveMessageInfo.content) && Intrinsics.areEqual(this.imgPath, feedBackReceiveMessageInfo.imgPath) && Intrinsics.areEqual(this.vodPath, feedBackReceiveMessageInfo.vodPath) && this.sendTime == feedBackReceiveMessageInfo.sendTime) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        long j = this.msgId;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        int i2 = this.isMe;
        if (i2 != 0) {
            i2 = 1;
        }
        i = (i + i2) * 31;
        String str = this.workCode;
        int i3 = 0;
        i = (((i + (str != null ? str.hashCode() : 0)) * 31) + this.type) * 31;
        str = this.content;
        i = (i + (str != null ? str.hashCode() : 0)) * 31;
        str = this.imgPath;
        i = (i + (str != null ? str.hashCode() : 0)) * 31;
        str = this.vodPath;
        if (str != null) {
            i3 = str.hashCode();
        }
        i = (i + i3) * 31;
        long j2 = this.sendTime;
        return i + ((int) (j2 ^ (j2 >>> 32)));
    }

    public void writeToParcel(@NotNull Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeLong(this.msgId);
        parcel.writeInt(this.isMe);
        parcel.writeString(this.workCode);
        parcel.writeInt(this.type);
        parcel.writeString(this.content);
        parcel.writeString(this.imgPath);
        parcel.writeString(this.vodPath);
        parcel.writeLong(this.sendTime);
    }

    public FeedBackReceiveMessageInfo(long j, boolean z, @Nullable String str, int i, @Nullable String str2, @Nullable String str3, @Nullable String str4, long j2) {
        this.msgId = j;
        this.isMe = z;
        this.workCode = str;
        this.type = i;
        this.content = str2;
        this.imgPath = str3;
        this.vodPath = str4;
        this.sendTime = j2;
    }

    public final long getMsgId() {
        return this.msgId;
    }

    public final void setMsgId(long j) {
        this.msgId = j;
    }

    public final boolean isMe() {
        return this.isMe;
    }

    public final void setMe(boolean z) {
        this.isMe = z;
    }

    @Nullable
    public final String getWorkCode() {
        return this.workCode;
    }

    public final void setWorkCode(@Nullable String str) {
        this.workCode = str;
    }

    public final int getType() {
        return this.type;
    }

    public final void setType(int i) {
        this.type = i;
    }

    @Nullable
    public final String getContent() {
        return this.content;
    }

    public final void setContent(@Nullable String str) {
        this.content = str;
    }

    @Nullable
    public final String getImgPath() {
        return this.imgPath;
    }

    public final void setImgPath(@Nullable String str) {
        this.imgPath = str;
    }

    @Nullable
    public final String getVodPath() {
        return this.vodPath;
    }

    public final void setVodPath(@Nullable String str) {
        this.vodPath = str;
    }

    public /* synthetic */ FeedBackReceiveMessageInfo(long j, boolean z, String str, int i, String str2, String str3, String str4, long j2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        int i3 = i2;
        long j3 = 0;
        long j4 = (i3 & 1) != 0 ? 0 : j;
        int i4 = 0;
        boolean z2 = (i3 & 2) != 0 ? false : z;
        String str5 = null;
        String str6 = (i3 & 4) != 0 ? null : str;
        if ((i3 & 8) == 0) {
            i4 = i;
        }
        String str7 = (i3 & 16) != 0 ? null : str2;
        String str8 = (i3 & 32) != 0 ? null : str3;
        if ((i3 & 64) == 0) {
            str5 = str4;
        }
        if ((i3 & 128) == 0) {
            j3 = j2;
        }
        this(j4, z2, str6, i4, str7, str8, str5, j3);
    }

    public final long getSendTime() {
        return this.sendTime;
    }

    public final void setSendTime(long j) {
        this.sendTime = j;
    }

    @NotNull
    public String toString() {
        return super.toString();
    }
}
