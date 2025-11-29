package com.seven.movie.commonservice.lvideo.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001BK\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003JO\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u0003HÖ\u0001J\t\u0010'\u001a\u00020(HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000eR\u001a\u0010\b\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u000eR\u001a\u0010\t\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u000e¨\u0006)"}, d2 = {"Lcom/seven/movie/commonservice/lvideo/bean/UpLevelLimit;", "", "applicationState", "", "longLimitNum", "longNum", "shortLimitNum", "shortNum", "upId", "upLevel", "(IIIIIII)V", "getApplicationState", "()I", "setApplicationState", "(I)V", "getLongLimitNum", "setLongLimitNum", "getLongNum", "setLongNum", "getShortLimitNum", "setShortLimitNum", "getShortNum", "setShortNum", "getUpId", "setUpId", "getUpLevel", "setUpLevel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "", "CommonService_release"}, k = 1, mv = {1, 4, 0})
public final class UpLevelLimit {
    private int applicationState;
    private int longLimitNum;
    private int longNum;
    private int shortLimitNum;
    private int shortNum;
    private int upId;
    private int upLevel;

    public UpLevelLimit() {
        this(0, 0, 0, 0, 0, 0, 0, 127, null);
    }

    public static /* synthetic */ UpLevelLimit copy$default(UpLevelLimit upLevelLimit, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i = upLevelLimit.applicationState;
        }
        if ((i8 & 2) != 0) {
            i2 = upLevelLimit.longLimitNum;
        }
        int i9 = i2;
        if ((i8 & 4) != 0) {
            i3 = upLevelLimit.longNum;
        }
        int i10 = i3;
        if ((i8 & 8) != 0) {
            i4 = upLevelLimit.shortLimitNum;
        }
        int i11 = i4;
        if ((i8 & 16) != 0) {
            i5 = upLevelLimit.shortNum;
        }
        int i12 = i5;
        if ((i8 & 32) != 0) {
            i6 = upLevelLimit.upId;
        }
        int i13 = i6;
        if ((i8 & 64) != 0) {
            i7 = upLevelLimit.upLevel;
        }
        return upLevelLimit.copy(i, i9, i10, i11, i12, i13, i7);
    }

    public final int component1() {
        return this.applicationState;
    }

    public final int component2() {
        return this.longLimitNum;
    }

    public final int component3() {
        return this.longNum;
    }

    public final int component4() {
        return this.shortLimitNum;
    }

    public final int component5() {
        return this.shortNum;
    }

    public final int component6() {
        return this.upId;
    }

    public final int component7() {
        return this.upLevel;
    }

    @NotNull
    public final UpLevelLimit copy(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        return new UpLevelLimit(i, i2, i3, i4, i5, i6, i7);
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            if (obj instanceof UpLevelLimit) {
                UpLevelLimit upLevelLimit = (UpLevelLimit) obj;
                if (this.applicationState == upLevelLimit.applicationState && this.longLimitNum == upLevelLimit.longLimitNum && this.longNum == upLevelLimit.longNum && this.shortLimitNum == upLevelLimit.shortLimitNum && this.shortNum == upLevelLimit.shortNum && this.upId == upLevelLimit.upId && this.upLevel == upLevelLimit.upLevel) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((((((this.applicationState * 31) + this.longLimitNum) * 31) + this.longNum) * 31) + this.shortLimitNum) * 31) + this.shortNum) * 31) + this.upId) * 31) + this.upLevel;
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UpLevelLimit(applicationState=");
        stringBuilder.append(this.applicationState);
        stringBuilder.append(", longLimitNum=");
        stringBuilder.append(this.longLimitNum);
        stringBuilder.append(", longNum=");
        stringBuilder.append(this.longNum);
        stringBuilder.append(", shortLimitNum=");
        stringBuilder.append(this.shortLimitNum);
        stringBuilder.append(", shortNum=");
        stringBuilder.append(this.shortNum);
        stringBuilder.append(", upId=");
        stringBuilder.append(this.upId);
        stringBuilder.append(", upLevel=");
        stringBuilder.append(this.upLevel);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public UpLevelLimit(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.applicationState = i;
        this.longLimitNum = i2;
        this.longNum = i3;
        this.shortLimitNum = i4;
        this.shortNum = i5;
        this.upId = i6;
        this.upLevel = i7;
    }

    public final int getApplicationState() {
        return this.applicationState;
    }

    public final void setApplicationState(int i) {
        this.applicationState = i;
    }

    public final int getLongLimitNum() {
        return this.longLimitNum;
    }

    public final void setLongLimitNum(int i) {
        this.longLimitNum = i;
    }

    public final int getLongNum() {
        return this.longNum;
    }

    public final void setLongNum(int i) {
        this.longNum = i;
    }

    public final int getShortLimitNum() {
        return this.shortLimitNum;
    }

    public final void setShortLimitNum(int i) {
        this.shortLimitNum = i;
    }

    public final int getShortNum() {
        return this.shortNum;
    }

    public final void setShortNum(int i) {
        this.shortNum = i;
    }

    public final int getUpId() {
        return this.upId;
    }

    public final void setUpId(int i) {
        this.upId = i;
    }

    public /* synthetic */ UpLevelLimit(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this((i8 & 1) != null ? null : i, (i8 & 2) != 0 ? 0 : i2, (i8 & 4) != 0 ? 0 : i3, (i8 & 8) != 0 ? 0 : i4, (i8 & 16) != 0 ? 0 : i5, (i8 & 32) != 0 ? 0 : i6, (i8 & 64) != 0 ? 0 : i7);
    }

    public final int getUpLevel() {
        return this.upLevel;
    }

    public final void setUpLevel(int i) {
        this.upLevel = i;
    }
}
