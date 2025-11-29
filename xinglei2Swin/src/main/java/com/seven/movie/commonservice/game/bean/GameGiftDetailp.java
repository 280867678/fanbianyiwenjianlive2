package com.seven.movie.commonservice.game.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J5\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0006HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\""}, d2 = {"Lcom/seven/movie/commonservice/game/bean/GameGiftDetailp;", "", "activityImg", "", "activityName", "amount", "", "expiresTime", "", "(Ljava/lang/String;Ljava/lang/String;IJ)V", "getActivityImg", "()Ljava/lang/String;", "setActivityImg", "(Ljava/lang/String;)V", "getActivityName", "setActivityName", "getAmount", "()I", "setAmount", "(I)V", "getExpiresTime", "()J", "setExpiresTime", "(J)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "CommonService_release"}, k = 1, mv = {1, 4, 0})
public final class GameGiftDetailp {
    @Nullable
    private String activityImg;
    @Nullable
    private String activityName;
    private int amount;
    private long expiresTime;

    public GameGiftDetailp() {
        this(null, null, 0, 0, 15, null);
    }

    public static /* synthetic */ GameGiftDetailp copy$default(GameGiftDetailp gameGiftDetailp, String str, String str2, int i, long j, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = gameGiftDetailp.activityImg;
        }
        if ((i2 & 2) != 0) {
            str2 = gameGiftDetailp.activityName;
        }
        String str3 = str2;
        if ((i2 & 4) != 0) {
            i = gameGiftDetailp.amount;
        }
        int i3 = i;
        if ((i2 & 8) != 0) {
            j = gameGiftDetailp.expiresTime;
        }
        return gameGiftDetailp.copy(str, str3, i3, j);
    }

    @Nullable
    public final String component1() {
        return this.activityImg;
    }

    @Nullable
    public final String component2() {
        return this.activityName;
    }

    public final int component3() {
        return this.amount;
    }

    public final long component4() {
        return this.expiresTime;
    }

    @NotNull
    public final GameGiftDetailp copy(@Nullable String str, @Nullable String str2, int i, long j) {
        return new GameGiftDetailp(str, str2, i, j);
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            if (obj instanceof GameGiftDetailp) {
                GameGiftDetailp gameGiftDetailp = (GameGiftDetailp) obj;
                if (Intrinsics.areEqual(this.activityImg, gameGiftDetailp.activityImg) && Intrinsics.areEqual(this.activityName, gameGiftDetailp.activityName) && this.amount == gameGiftDetailp.amount && this.expiresTime == gameGiftDetailp.expiresTime) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this.activityImg;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.activityName;
        if (str2 != null) {
            i = str2.hashCode();
        }
        hashCode = (((hashCode + i) * 31) + this.amount) * 31;
        long j = this.expiresTime;
        return hashCode + ((int) (j ^ (j >>> 32)));
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("GameGiftDetailp(activityImg=");
        stringBuilder.append(this.activityImg);
        stringBuilder.append(", activityName=");
        stringBuilder.append(this.activityName);
        stringBuilder.append(", amount=");
        stringBuilder.append(this.amount);
        stringBuilder.append(", expiresTime=");
        stringBuilder.append(this.expiresTime);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public GameGiftDetailp(@Nullable String str, @Nullable String str2, int i, long j) {
        this.activityImg = str;
        this.activityName = str2;
        this.amount = i;
        this.expiresTime = j;
    }

    @Nullable
    public final String getActivityImg() {
        return this.activityImg;
    }

    public final void setActivityImg(@Nullable String str) {
        this.activityImg = str;
    }

    @Nullable
    public final String getActivityName() {
        return this.activityName;
    }

    public final void setActivityName(@Nullable String str) {
        this.activityName = str;
    }

    public final int getAmount() {
        return this.amount;
    }

    public final void setAmount(int i) {
        this.amount = i;
    }

    public /* synthetic */ GameGiftDetailp(String str, String str2, int i, long j, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        String str3 = null;
        defaultConstructorMarker = (i2 & 1) != null ? null : str;
        if ((i2 & 2) == null) {
            str3 = str2;
        }
        int i3 = (i2 & 4) != null ? 0 : i;
        if ((i2 & 8) != null) {
            j = 0;
        }
        this(defaultConstructorMarker, str3, i3, j);
    }

    public final long getExpiresTime() {
        return this.expiresTime;
    }

    public final void setExpiresTime(long j) {
        this.expiresTime = j;
    }
}
