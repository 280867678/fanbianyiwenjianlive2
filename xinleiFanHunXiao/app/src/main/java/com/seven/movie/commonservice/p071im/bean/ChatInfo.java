package com.seven.movie.commonservice.p071im.bean;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import com.common.use.util.TimeUtils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.slzhibo.library.utils.DateUtils;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Formatter;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Parcelize
@Metadata(m233bv = {1, 0, 3}, m232d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b'\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\n¢\u0006\u0002\u0010\u000eJ\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\bHÆ\u0003J\t\u0010+\u001a\u00020\nHÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\nHÆ\u0003J\t\u0010.\u001a\u00020\nHÆ\u0003Je\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\nHÆ\u0001J\t\u00100\u001a\u00020\nHÖ\u0001J\u0013\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u000104HÖ\u0003J\u0012\u00105\u001a\u0004\u0018\u00010\u00032\u0006\u00106\u001a\u00020\nH\u0002J\b\u00107\u001a\u0004\u0018\u00010\u0003J\t\u00108\u001a\u00020\nHÖ\u0001J\u0006\u0010\u0006\u001a\u00020\u0003J\b\u00109\u001a\u00020\u0003H\u0016J\u0019\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0010\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0010\"\u0004\b\u0017\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0010\"\u0004\b!\u0010\u0013R\u001a\u0010\f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001d\"\u0004\b#\u0010\u001fR\u001a\u0010\r\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001d\"\u0004\b%\u0010\u001f¨\u0006?"}, m231d2 = {"Lcom/seven/movie/commonservice/im/bean/ChatInfo;", "Landroid/os/Parcelable;", "avatarUrl", "", "chatId", "id", "lastMsg", "lastMsgTime", "", "lastUid", "", "nickName", "noReadCount", "otherUid", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JILjava/lang/String;II)V", "getAvatarUrl", "()Ljava/lang/String;", "getChatId", "setChatId", "(Ljava/lang/String;)V", "getId", "setId", "getLastMsg", "setLastMsg", "getLastMsgTime", "()J", "setLastMsgTime", "(J)V", "getLastUid", "()I", "setLastUid", "(I)V", "getNickName", "setNickName", "getNoReadCount", "setNoReadCount", "getOtherUid", "setOtherUid", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "equals", "", ApiConstant.SEARCH_RESULT.OTHER, "", "forDayHourTime", "timeMs", "getTimeByNow", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "CommonService_release"}, m230k = 1, m229mv = {1, 4, 0})
@SuppressLint({"ParcelCreator"})
/* renamed from: com.seven.movie.commonservice.im.bean.ChatInfo */
/* loaded from: classes10.dex */
public final class ChatInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = new Creator();
    @NotNull
    private final String avatarUrl;
    @NotNull
    private String chatId;
    @Nullable

    /* renamed from: id */
    private String f1944id;
    @NotNull
    private String lastMsg;
    private long lastMsgTime;
    private int lastUid;
    @NotNull
    private String nickName;
    private int noReadCount;
    private int otherUid;

    @Metadata(m233bv = {1, 0, 3}, m230k = 3, m229mv = {1, 4, 0})
    /* renamed from: com.seven.movie.commonservice.im.bean.ChatInfo$Creator */
    /* loaded from: classes10.dex */
    public static class Creator implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final Object createFromParcel(@NotNull Parcel in) {
            Intrinsics.checkNotNullParameter(in, "in");
            return new ChatInfo(in.readString(), in.readString(), in.readString(), in.readString(), in.readLong(), in.readInt(), in.readString(), in.readInt(), in.readInt());
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public final Object[] newArray(int i) {
            return new ChatInfo[i];
        }
    }

    public ChatInfo() {
        this(null, null, null, null, 0L, 0, null, 0, 0, 511, null);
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
        return this.f1944id;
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
    public final ChatInfo copy(@NotNull String avatarUrl, @NotNull String chatId, @Nullable String str, @NotNull String lastMsg, long j, int i, @NotNull String nickName, int i2, int i3) {
        Intrinsics.checkNotNullParameter(avatarUrl, "avatarUrl");
        Intrinsics.checkNotNullParameter(chatId, "chatId");
        Intrinsics.checkNotNullParameter(lastMsg, "lastMsg");
        Intrinsics.checkNotNullParameter(nickName, "nickName");
        return new ChatInfo(avatarUrl, chatId, str, lastMsg, j, i, nickName, i2, i3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChatInfo)) {
            return false;
        }
        ChatInfo chatInfo = (ChatInfo) obj;
        return Intrinsics.areEqual(this.avatarUrl, chatInfo.avatarUrl) && Intrinsics.areEqual(this.chatId, chatInfo.chatId) && Intrinsics.areEqual(this.f1944id, chatInfo.f1944id) && Intrinsics.areEqual(this.lastMsg, chatInfo.lastMsg) && this.lastMsgTime == chatInfo.lastMsgTime && this.lastUid == chatInfo.lastUid && Intrinsics.areEqual(this.nickName, chatInfo.nickName) && this.noReadCount == chatInfo.noReadCount && this.otherUid == chatInfo.otherUid;
    }

    public int hashCode() {
        String str = this.avatarUrl;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.chatId;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f1944id;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.lastMsg;
        int hashCode4 = str4 != null ? str4.hashCode() : 0;
        long j = this.lastMsgTime;
        int i2 = (((((hashCode3 + hashCode4) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.lastUid) * 31;
        String str5 = this.nickName;
        if (str5 != null) {
            i = str5.hashCode();
        }
        return ((((i2 + i) * 31) + this.noReadCount) * 31) + this.otherUid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.avatarUrl);
        parcel.writeString(this.chatId);
        parcel.writeString(this.f1944id);
        parcel.writeString(this.lastMsg);
        parcel.writeLong(this.lastMsgTime);
        parcel.writeInt(this.lastUid);
        parcel.writeString(this.nickName);
        parcel.writeInt(this.noReadCount);
        parcel.writeInt(this.otherUid);
    }

    public ChatInfo(@NotNull String avatarUrl, @NotNull String chatId, @Nullable String str, @NotNull String lastMsg, long j, int i, @NotNull String nickName, int i2, int i3) {
        Intrinsics.checkNotNullParameter(avatarUrl, "avatarUrl");
        Intrinsics.checkNotNullParameter(chatId, "chatId");
        Intrinsics.checkNotNullParameter(lastMsg, "lastMsg");
        Intrinsics.checkNotNullParameter(nickName, "nickName");
        this.avatarUrl = avatarUrl;
        this.chatId = chatId;
        this.f1944id = str;
        this.lastMsg = lastMsg;
        this.lastMsgTime = j;
        this.lastUid = i;
        this.nickName = nickName;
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
        return this.f1944id;
    }

    public final void setId(@Nullable String str) {
        this.f1944id = str;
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

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public /* synthetic */ ChatInfo(java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, long r16, int r18, java.lang.String r19, int r20, int r21, int r22, kotlin.jvm.internal.DefaultConstructorMarker r23) {
        /*
            r11 = this;
            r0 = r22
            r1 = r0 & 1
            java.lang.String r2 = ""
            if (r1 == 0) goto La
            r1 = r2
            goto Lb
        La:
            r1 = r12
        Lb:
            r3 = r0 & 2
            if (r3 == 0) goto L11
            r3 = r2
            goto L12
        L11:
            r3 = r13
        L12:
            r4 = r0 & 4
            if (r4 == 0) goto L18
            r4 = r2
            goto L19
        L18:
            r4 = r14
        L19:
            r5 = r0 & 8
            if (r5 == 0) goto L1f
            r5 = r2
            goto L20
        L1f:
            r5 = r15
        L20:
            r6 = r0 & 16
            if (r6 == 0) goto L27
            r6 = 0
            goto L29
        L27:
            r6 = r16
        L29:
            r8 = r0 & 32
            r9 = 0
            if (r8 == 0) goto L30
            r8 = 0
            goto L32
        L30:
            r8 = r18
        L32:
            r10 = r0 & 64
            if (r10 == 0) goto L37
            goto L39
        L37:
            r2 = r19
        L39:
            r10 = r0 & 128(0x80, float:1.794E-43)
            if (r10 == 0) goto L3f
            r10 = 0
            goto L41
        L3f:
            r10 = r20
        L41:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L46
            goto L48
        L46:
            r9 = r21
        L48:
            r12 = r11
            r13 = r1
            r14 = r3
            r15 = r4
            r16 = r5
            r17 = r6
            r19 = r8
            r20 = r2
            r21 = r10
            r22 = r9
            r12.<init>(r13, r14, r15, r16, r17, r19, r20, r21, r22)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonservice.p071im.bean.ChatInfo.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, long, int, java.lang.String, int, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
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
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        if (i != sessionManager.getUserId()) {
            return this.lastMsg;
        }
        return "您：" + this.lastMsg;
    }

    @Nullable
    public final String getTimeByNow() {
        long j = this.lastMsgTime;
        if (Long.toString(j).length() < 13) {
            j *= 1000;
        }
        long currentTimeMillis = System.currentTimeMillis() - j;
        long j2 = 60000;
        if (currentTimeMillis < j2) {
            return "刚刚";
        }
        if (currentTimeMillis < 3600000) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            Locale locale = Locale.getDefault();
            Object[] objArr = {Long.valueOf(currentTimeMillis / j2)};
            String format = String.format(locale, "%d分钟前", Arrays.copyOf(objArr, objArr.length));
            Intrinsics.checkNotNullExpressionValue(format, "java.lang.String.format(locale, format, *args)");
            return format;
        } else if (currentTimeMillis >= 86400000) {
            return TimeUtils.millis2String(j, new SimpleDateFormat(DateUtils.C_DATE_PATTON_DEFAULT_1));
        } else {
            if (TimeUtils.isToday(j)) {
                return TimeUtils.millis2String(j, new SimpleDateFormat("HH:mm"));
            }
            return TimeUtils.millis2String(j, new SimpleDateFormat(DateUtils.C_DATE_PATTON_DEFAULT_1));
        }
    }

    private final String forDayHourTime(int i) {
        if (i <= 0 || i >= 86400000) {
            return "00:00";
        }
        int i2 = i / 1000;
        int i3 = i2 % 60;
        int i4 = (i2 / 60) % 60;
        int i5 = i2 / 3600;
        Formatter formatter = new Formatter(new StringBuilder(), Locale.getDefault());
        return i5 > 0 ? formatter.format("%d:%02d", Integer.valueOf(i5), Integer.valueOf(i4)).toString() : formatter.format("%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i3)).toString();
    }

    @NotNull
    public String toString() {
        return "ChatInfo(avatarUrl='" + this.avatarUrl + "', chatId='" + this.chatId + "', id='" + this.f1944id + "',lastMsg='" + this.lastMsg + "', lastMsgTime=" + this.lastMsgTime + ", lastUid=" + this.lastUid + ", nickName='" + this.nickName + "', noReadCount=" + this.noReadCount + ", otherUid=" + this.otherUid + ')';
    }
}
