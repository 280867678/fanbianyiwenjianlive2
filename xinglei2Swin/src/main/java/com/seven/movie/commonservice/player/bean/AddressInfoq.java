package com.seven.movie.commonservice.player.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/seven/movie/commonservice/player/bean/AddressInfoq;", "", "playType", "", "vodId", "searchKey", "", "(IILjava/lang/String;)V", "getPlayType", "()I", "setPlayType", "(I)V", "getSearchKey", "()Ljava/lang/String;", "setSearchKey", "(Ljava/lang/String;)V", "getVodId", "setVodId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "CommonService_release"}, k = 1, mv = {1, 4, 0})
public final class AddressInfoq {
    private int playType;
    @NotNull
    private String searchKey;
    private int vodId;

    public AddressInfoq() {
        this(0, 0, null, 7, null);
    }

    public static /* synthetic */ AddressInfoq copy$default(AddressInfoq addressInfoq, int i, int i2, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = addressInfoq.playType;
        }
        if ((i3 & 2) != 0) {
            i2 = addressInfoq.vodId;
        }
        if ((i3 & 4) != 0) {
            str = addressInfoq.searchKey;
        }
        return addressInfoq.copy(i, i2, str);
    }

    public final int component1() {
        return this.playType;
    }

    public final int component2() {
        return this.vodId;
    }

    @NotNull
    public final String component3() {
        return this.searchKey;
    }

    @NotNull
    public final AddressInfoq copy(int i, int i2, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "searchKey");
        return new AddressInfoq(i, i2, str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            if (obj instanceof AddressInfoq) {
                AddressInfoq addressInfoq = (AddressInfoq) obj;
                if (this.playType == addressInfoq.playType && this.vodId == addressInfoq.vodId && Intrinsics.areEqual(this.searchKey, addressInfoq.searchKey)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i = ((this.playType * 31) + this.vodId) * 31;
        String str = this.searchKey;
        return i + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AddressInfoq(playType=");
        stringBuilder.append(this.playType);
        stringBuilder.append(", vodId=");
        stringBuilder.append(this.vodId);
        stringBuilder.append(", searchKey=");
        stringBuilder.append(this.searchKey);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public AddressInfoq(int i, int i2, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "searchKey");
        this.playType = i;
        this.vodId = i2;
        this.searchKey = str;
    }

    public final int getPlayType() {
        return this.playType;
    }

    public final void setPlayType(int i) {
        this.playType = i;
    }

    public final int getVodId() {
        return this.vodId;
    }

    public final void setVodId(int i) {
        this.vodId = i;
    }

    public /* synthetic */ AddressInfoq(int i, int i2, String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 1) != null) {
            i = 0;
        }
        if ((i3 & 2) != null) {
            i2 = 0;
        }
        if ((i3 & 4) != 0) {
            str = "";
        }
        this(i, i2, str);
    }

    @NotNull
    public final String getSearchKey() {
        return this.searchKey;
    }

    public final void setSearchKey(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.searchKey = str;
    }
}
