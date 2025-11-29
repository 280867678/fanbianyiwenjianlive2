package com.seven.movie.commonservice.im.bean;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import com.common.use.util.TimeUtils;
import com.seven.movie.commonservice.cache.entity.ISessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.slzhibo.library.utils.DateUtils;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Formatter;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SuppressLint({"ParcelCreator"})
@Parcelize
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b'\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001Ba\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\n¢\u0006\u0002\u0010\u000eJ\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\bHÆ\u0003J\t\u0010+\u001a\u00020\nHÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\nHÆ\u0003J\t\u0010.\u001a\u00020\nHÆ\u0003Je\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\nHÆ\u0001J\t\u00100\u001a\u00020\nHÖ\u0001J\u0013\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u000104HÖ\u0003J\u0012\u00105\u001a\u0004\u0018\u00010\u00032\u0006\u00106\u001a\u00020\nH\u0002J\b\u00107\u001a\u0004\u0018\u00010\u0003J\t\u00108\u001a\u00020\nHÖ\u0001J\u0006\u0010\u0006\u001a\u00020\u0003J\b\u00109\u001a\u00020\u0003H\u0016J\u0019\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0010\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0010\"\u0004\b\u0017\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\t\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010\u000b\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0010\"\u0004\b!\u0010\u0013R\u001a\u0010\f\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001d\"\u0004\b#\u0010\u001fR\u001a\u0010\r\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001d\"\u0004\b%\u0010\u001f¨\u0006?"}, d2 = {"Lcom/seven/movie/commonservice/im/bean/ChatInfo;", "Landroid/os/Parcelable;", "avatarUrl", "", "chatId", "id", "lastMsg", "lastMsgTime", "", "lastUid", "", "nickName", "noReadCount", "otherUid", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JILjava/lang/String;II)V", "getAvatarUrl", "()Ljava/lang/String;", "getChatId", "setChatId", "(Ljava/lang/String;)V", "getId", "setId", "getLastMsg", "setLastMsg", "getLastMsgTime", "()J", "setLastMsgTime", "(J)V", "getLastUid", "()I", "setLastUid", "(I)V", "getNickName", "setNickName", "getNoReadCount", "setNoReadCount", "getOtherUid", "setOtherUid", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "equals", "", "other", "", "forDayHourTime", "timeMs", "getTimeByNow", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "CommonService_release"}, k = 1, mv = {1, 4, 0})
public final class ChatInfo implements Parcelable {
    public static final android.os.Parcelable.Creator CREATOR = new Creator();
    @NotNull
    private final String avatarUrl;
    @NotNull
    private String chatId;
    @Nullable
    private String id;
    @NotNull
    private String lastMsg;
    private long lastMsgTime;
    private int lastUid;
    @NotNull
    private String nickName;
    private int noReadCount;
    private int otherUid;

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 0})
    public static class Creator implements android.os.Parcelable.Creator {
        @NotNull
        public final Object createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "in");
            return new ChatInfo(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readInt(), parcel.readString(), parcel.readInt(), parcel.readInt());
        }

        @NotNull
        public final Object[] newArray(int i) {
            return new ChatInfo[i];
        }
    }

    public ChatInfo() {
        this(null, null, null, null, 0, 0, null, 0, 0, 511, null);
    }

    public static /* synthetic */ ChatInfo copy$default(ChatInfo chatInfo, String str, String str2, String str3, String str4, long j, int i, String str5, int i2, int i3, int i4, Object obj) {
        ChatInfo chatInfo2 = chatInfo;
        int i5 = i4;
        return chatInfo.copy((i5 & 1) != 0 ? chatInfo2.avatarUrl : str, (i5 & 2) != 0 ? chatInfo2.chatId : str2, (i5 & 4) != 0 ? chatInfo2.id : str3, (i5 & 8) != 0 ? chatInfo2.lastMsg : str4, (i5 & 16) != 0 ? chatInfo2.lastMsgTime : j, (i5 & 32) != 0 ? chatInfo2.lastUid : i, (i5 & 64) != 0 ? chatInfo2.nickName : str5, (i5 & 128) != 0 ? chatInfo2.noReadCount : i2, (i5 & 256) != 0 ? chatInfo2.otherUid : i3);
    }

    @NotNull
    public final String component1() {
        return this.avatarUrl;
    }

    @NotNull
    public final String component2() {
        return this.chatId;
    }

    @Nullable
    public final String component3() {
        return this.id;
    }

    @NotNull
    public final String component4() {
        return this.lastMsg;
    }

    public final long component5() {
        return this.lastMsgTime;
    }

    public final int component6() {
        return this.lastUid;
    }

    @NotNull
    public final String component7() {
        return this.nickName;
    }

    public final int component8() {
        return this.noReadCount;
    }

    public final int component9() {
        return this.otherUid;
    }

    @NotNull
    public final ChatInfo copy(@NotNull String str, @NotNull String str2, @Nullable String str3, @NotNull String str4, long j, int i, @NotNull String str5, int i2, int i3) {
        String str6 = str;
        Intrinsics.checkNotNullParameter(str, "avatarUrl");
        String str7 = str2;
        Intrinsics.checkNotNullParameter(str2, "chatId");
        String str8 = str4;
        Intrinsics.checkNotNullParameter(str8, "lastMsg");
        String str9 = str5;
        Intrinsics.checkNotNullParameter(str9, "nickName");
        return new ChatInfo(str6, str7, str3, str8, j, i, str9, i2, i3);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            if (obj instanceof ChatInfo) {
                ChatInfo chatInfo = (ChatInfo) obj;
                if (Intrinsics.areEqual(this.avatarUrl, chatInfo.avatarUrl) && Intrinsics.areEqual(this.chatId, chatInfo.chatId) && Intrinsics.areEqual(this.id, chatInfo.id) && Intrinsics.areEqual(this.lastMsg, chatInfo.lastMsg) && this.lastMsgTime == chatInfo.lastMsgTime && this.lastUid == chatInfo.lastUid && Intrinsics.areEqual(this.nickName, chatInfo.nickName) && this.noReadCount == chatInfo.noReadCount && this.otherUid == chatInfo.otherUid) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this.avatarUrl;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.chatId;
        hashCode = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        str2 = this.id;
        hashCode = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        str2 = this.lastMsg;
        hashCode = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        long j = this.lastMsgTime;
        hashCode = (((hashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.lastUid) * 31;
        str2 = this.nickName;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return ((((hashCode + i) * 31) + this.noReadCount) * 31) + this.otherUid;
    }

    public void writeToParcel(@NotNull Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.avatarUrl);
        parcel.writeString(this.chatId);
        parcel.writeString(this.id);
        parcel.writeString(this.lastMsg);
        parcel.writeLong(this.lastMsgTime);
        parcel.writeInt(this.lastUid);
        parcel.writeString(this.nickName);
        parcel.writeInt(this.noReadCount);
        parcel.writeInt(this.otherUid);
    }

    public ChatInfo(@NotNull String str, @NotNull String str2, @Nullable String str3, @NotNull String str4, long j, int i, @NotNull String str5, int i2, int i3) {
        Intrinsics.checkNotNullParameter(str, "avatarUrl");
        Intrinsics.checkNotNullParameter(str2, "chatId");
        Intrinsics.checkNotNullParameter(str4, "lastMsg");
        Intrinsics.checkNotNullParameter(str5, "nickName");
        this.avatarUrl = str;
        this.chatId = str2;
        this.id = str3;
        this.lastMsg = str4;
        this.lastMsgTime = j;
        this.lastUid = i;
        this.nickName = str5;
        this.noReadCount = i2;
        this.otherUid = i3;
    }

    @NotNull
    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    @NotNull
    public final String getChatId() {
        return this.chatId;
    }

    public final void setChatId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.chatId = str;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    public final void setId(@Nullable String str) {
        this.id = str;
    }

    @NotNull
    public final String getLastMsg() {
        return this.lastMsg;
    }

    public final void setLastMsg(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.lastMsg = str;
    }

    public final long getLastMsgTime() {
        return this.lastMsgTime;
    }

    public final void setLastMsgTime(long j) {
        this.lastMsgTime = j;
    }

    public final int getLastUid() {
        return this.lastUid;
    }

    public final void setLastUid(int i) {
        this.lastUid = i;
    }

    @NotNull
    public final String getNickName() {
        return this.nickName;
    }

    public final void setNickName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nickName = str;
    }

    public final int getNoReadCount() {
        return this.noReadCount;
    }

    public final void setNoReadCount(int i) {
        this.noReadCount = i;
    }

    public /* synthetic */ ChatInfo(String str, String str2, String str3, String str4, long j, int i, String str5, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        int i5 = i4;
        String str6 = "";
        String str7 = (i5 & 1) != 0 ? str6 : str;
        String str8 = (i5 & 2) != 0 ? str6 : str2;
        String str9 = (i5 & 4) != 0 ? str6 : str3;
        String str10 = (i5 & 8) != 0 ? str6 : str4;
        long j2 = (i5 & 16) != 0 ? 0 : j;
        int i6 = 0;
        int i7 = (i5 & 32) != 0 ? 0 : i;
        if ((i5 & 64) == 0) {
            str6 = str5;
        }
        int i8 = (i5 & 128) != 0 ? 0 : i2;
        if ((i5 & 256) == 0) {
            i6 = i3;
        }
        this(str7, str8, str9, str10, j2, i7, str6, i8, i6);
    }

    public final int getOtherUid() {
        return this.otherUid;
    }

    public final void setOtherUid(int i) {
        this.otherUid = i;
    }

    @NotNull
    public final String lastMsg() {
        int i = this.lastUid;
        ISessionUser iSessionUser = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionUser, "MMKVSessionManager.getDefault()");
        if (i != iSessionUser.getUserId()) {
            return this.lastMsg;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("您：");
        stringBuilder.append(this.lastMsg);
        return stringBuilder.toString();
    }

    @Nullable
    public final String getTimeByNow() {
        long j = this.lastMsgTime;
        if (Long.toString(j).length() < 13) {
            j *= (long) 1000;
        }
        long currentTimeMillis = System.currentTimeMillis() - j;
        if (currentTimeMillis < ((long) 60000)) {
            return "刚刚";
        }
        if (currentTimeMillis < ((long) 3600000)) {
            long j2;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            Object[] objArr = new Object[]{Long.valueOf(currentTimeMillis / j2)};
            String format = String.format(Locale.getDefault(), "%d分钟前", Arrays.copyOf(objArr, objArr.length));
            Intrinsics.checkNotNullExpressionValue(format, "java.lang.String.format(locale, format, *args)");
            return format;
        }
        j2 = (long) 86400000;
        String str = DateUtils.C_DATE_PATTON_DEFAULT_1;
        if (currentTimeMillis >= j2) {
            return TimeUtils.millis2String(j, new SimpleDateFormat(str));
        }
        if (TimeUtils.isToday(j)) {
            format = TimeUtils.millis2String(j, new SimpleDateFormat("HH:mm"));
        } else {
            format = TimeUtils.millis2String(j, new SimpleDateFormat(str));
        }
        return format;
    }

    private final String forDayHourTime(int i) {
        if (i > 0) {
            if (i < 86400000) {
                i /= 1000;
                int i2 = i % 60;
                int i3 = (i / 60) % 60;
                i /= 3600;
                Formatter formatter = new Formatter(new StringBuilder(), Locale.getDefault());
                if (i > 0) {
                    i = formatter.format("%d:%02d", new Object[]{Integer.valueOf(i), Integer.valueOf(i3)}).toString();
                } else {
                    i = formatter.format("%02d:%02d", new Object[]{Integer.valueOf(i3), Integer.valueOf(i2)}).toString();
                }
                return i;
            }
        }
        return "00:00";
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ChatInfo(avatarUrl='");
        stringBuilder.append(this.avatarUrl);
        stringBuilder.append("', chatId='");
        stringBuilder.append(this.chatId);
        stringBuilder.append("', id='");
        stringBuilder.append(this.id);
        stringBuilder.append("',lastMsg='");
        stringBuilder.append(this.lastMsg);
        stringBuilder.append("', lastMsgTime=");
        stringBuilder.append(this.lastMsgTime);
        stringBuilder.append(", lastUid=");
        stringBuilder.append(this.lastUid);
        stringBuilder.append(", nickName='");
        stringBuilder.append(this.nickName);
        stringBuilder.append("', noReadCount=");
        stringBuilder.append(this.noReadCount);
        stringBuilder.append(", otherUid=");
        stringBuilder.append(this.otherUid);
        stringBuilder.append(')');
        return stringBuilder.toString();
    }
}
