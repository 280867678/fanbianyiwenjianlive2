package com.niming.weipa.model;

import androidx.annotation.Keep;
import com.alipay.sdk.widget.C1509d;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: CoinDetailModel.kt */
@Keep
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003JE\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u0005HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006'"}, m3936d2 = {"Lcom/niming/weipa/model/CoinDetailModel;", "", FileDownloadModel.f25357c, "", "user_id", "", "title", "coins", "updated_at", "created_at", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "get_id", "()Ljava/lang/String;", "set_id", "(Ljava/lang/String;)V", "getCoins", "setCoins", "getCreated_at", "setCreated_at", "getTitle", C1509d.f10052f, "getUpdated_at", "setUpdated_at", "getUser_id", "()I", "setUser_id", "(I)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* loaded from: classes2.dex */
public final class CoinDetailModel {
    @NotNull
    private String _id;
    @NotNull
    private String coins;
    @NotNull
    private String created_at;
    @NotNull
    private String title;
    @NotNull
    private String updated_at;
    private int user_id;

    @NotNull
    public static /* synthetic */ CoinDetailModel copy$default(CoinDetailModel coinDetailModel, String str, int i, String str2, String str3, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = coinDetailModel._id;
        }
        if ((i2 & 2) != 0) {
            i = coinDetailModel.user_id;
        }
        if ((i2 & 4) != 0) {
            str2 = coinDetailModel.title;
        }
        if ((i2 & 8) != 0) {
            str3 = coinDetailModel.coins;
        }
        if ((i2 & 16) != 0) {
            str4 = coinDetailModel.updated_at;
        }
        if ((i2 & 32) != 0) {
            str5 = coinDetailModel.created_at;
        }
        return coinDetailModel.copy(str, i, str2, str3, str4, str5);
    }

    @NotNull
    public final String component1() {
        return this._id;
    }

    public final int component2() {
        return this.user_id;
    }

    @NotNull
    public final String component3() {
        return this.title;
    }

    @NotNull
    public final String component4() {
        return this.coins;
    }

    @NotNull
    public final String component5() {
        return this.updated_at;
    }

    @NotNull
    public final String component6() {
        return this.created_at;
    }

    @NotNull
    public final CoinDetailModel copy(@NotNull String _id, int i, @NotNull String title, @NotNull String coins, @NotNull String updated_at, @NotNull String created_at) {
        Intrinsics.checkParameterIsNotNull(_id, "_id");
        Intrinsics.checkParameterIsNotNull(title, "title");
        Intrinsics.checkParameterIsNotNull(coins, "coins");
        Intrinsics.checkParameterIsNotNull(updated_at, "updated_at");
        Intrinsics.checkParameterIsNotNull(created_at, "created_at");
        return new CoinDetailModel(_id, i, title, coins, updated_at, created_at);
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            if (obj instanceof CoinDetailModel) {
                CoinDetailModel coinDetailModel = (CoinDetailModel) obj;
                if (Intrinsics.areEqual(this._id, coinDetailModel._id)) {
                    if (!(this.user_id == coinDetailModel.user_id) || !Intrinsics.areEqual(this.title, coinDetailModel.title) || !Intrinsics.areEqual(this.coins, coinDetailModel.coins) || !Intrinsics.areEqual(this.updated_at, coinDetailModel.updated_at) || !Intrinsics.areEqual(this.created_at, coinDetailModel.created_at)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this._id;
        int i = 0;
        int hashCode = (((str != null ? str.hashCode() : 0) * 31) + this.user_id) * 31;
        String str2 = this.title;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.coins;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.updated_at;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.created_at;
        if (str5 != null) {
            i = str5.hashCode();
        }
        return hashCode4 + i;
    }

    @NotNull
    public String toString() {
        return "CoinDetailModel(_id=" + this._id + ", user_id=" + this.user_id + ", title=" + this.title + ", coins=" + this.coins + ", updated_at=" + this.updated_at + ", created_at=" + this.created_at + ")";
    }

    public CoinDetailModel(@NotNull String _id, int i, @NotNull String title, @NotNull String coins, @NotNull String updated_at, @NotNull String created_at) {
        Intrinsics.checkParameterIsNotNull(_id, "_id");
        Intrinsics.checkParameterIsNotNull(title, "title");
        Intrinsics.checkParameterIsNotNull(coins, "coins");
        Intrinsics.checkParameterIsNotNull(updated_at, "updated_at");
        Intrinsics.checkParameterIsNotNull(created_at, "created_at");
        this._id = _id;
        this.user_id = i;
        this.title = title;
        this.coins = coins;
        this.updated_at = updated_at;
        this.created_at = created_at;
    }

    @NotNull
    public final String get_id() {
        return this._id;
    }

    public final void set_id(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this._id = str;
    }

    public final int getUser_id() {
        return this.user_id;
    }

    public final void setUser_id(int i) {
        this.user_id = i;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final void setTitle(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.title = str;
    }

    @NotNull
    public final String getCoins() {
        return this.coins;
    }

    public final void setCoins(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.coins = str;
    }

    @NotNull
    public final String getUpdated_at() {
        return this.updated_at;
    }

    public final void setUpdated_at(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.updated_at = str;
    }

    @NotNull
    public final String getCreated_at() {
        return this.created_at;
    }

    public final void setCreated_at(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.created_at = str;
    }
}
