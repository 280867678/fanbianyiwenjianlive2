package com.niming.weipa.model;

import androidx.annotation.Keep;
import com.alipay.sdk.widget.C1509d;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MoneyDetailModel.kt */
@Keep
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b%\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0002\u0010\fJ\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003JY\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020\u0005HÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u000e\"\u0004\b\u001a\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u000e\"\u0004\b\u001c\u0010\u0010R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u000e\"\u0004\b\u001e\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0016\"\u0004\b \u0010\u0018¨\u0006/"}, m3936d2 = {"Lcom/niming/weipa/model/MoneyDetailModel;", "", FileDownloadModel.f25357c, "", "user_id", "", "title", "balance", "status", "updated_at", "created_at", "status_name", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "get_id", "()Ljava/lang/String;", "set_id", "(Ljava/lang/String;)V", "getBalance", "setBalance", "getCreated_at", "setCreated_at", "getStatus", "()I", "setStatus", "(I)V", "getStatus_name", "setStatus_name", "getTitle", C1509d.f10052f, "getUpdated_at", "setUpdated_at", "getUser_id", "setUser_id", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* loaded from: classes2.dex */
public final class MoneyDetailModel {
    @NotNull
    private String _id;
    @NotNull
    private String balance;
    @NotNull
    private String created_at;
    private int status;
    @NotNull
    private String status_name;
    @NotNull
    private String title;
    @NotNull
    private String updated_at;
    private int user_id;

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
        return this.balance;
    }

    public final int component5() {
        return this.status;
    }

    @NotNull
    public final String component6() {
        return this.updated_at;
    }

    @NotNull
    public final String component7() {
        return this.created_at;
    }

    @NotNull
    public final String component8() {
        return this.status_name;
    }

    @NotNull
    public final MoneyDetailModel copy(@NotNull String _id, int i, @NotNull String title, @NotNull String balance, int i2, @NotNull String updated_at, @NotNull String created_at, @NotNull String status_name) {
        Intrinsics.checkParameterIsNotNull(_id, "_id");
        Intrinsics.checkParameterIsNotNull(title, "title");
        Intrinsics.checkParameterIsNotNull(balance, "balance");
        Intrinsics.checkParameterIsNotNull(updated_at, "updated_at");
        Intrinsics.checkParameterIsNotNull(created_at, "created_at");
        Intrinsics.checkParameterIsNotNull(status_name, "status_name");
        return new MoneyDetailModel(_id, i, title, balance, i2, updated_at, created_at, status_name);
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            if (obj instanceof MoneyDetailModel) {
                MoneyDetailModel moneyDetailModel = (MoneyDetailModel) obj;
                if (Intrinsics.areEqual(this._id, moneyDetailModel._id)) {
                    if ((this.user_id == moneyDetailModel.user_id) && Intrinsics.areEqual(this.title, moneyDetailModel.title) && Intrinsics.areEqual(this.balance, moneyDetailModel.balance)) {
                        if (!(this.status == moneyDetailModel.status) || !Intrinsics.areEqual(this.updated_at, moneyDetailModel.updated_at) || !Intrinsics.areEqual(this.created_at, moneyDetailModel.created_at) || !Intrinsics.areEqual(this.status_name, moneyDetailModel.status_name)) {
                        }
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
        String str3 = this.balance;
        int hashCode3 = (((hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.status) * 31;
        String str4 = this.updated_at;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.created_at;
        int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.status_name;
        if (str6 != null) {
            i = str6.hashCode();
        }
        return hashCode5 + i;
    }

    @NotNull
    public String toString() {
        return "MoneyDetailModel(_id=" + this._id + ", user_id=" + this.user_id + ", title=" + this.title + ", balance=" + this.balance + ", status=" + this.status + ", updated_at=" + this.updated_at + ", created_at=" + this.created_at + ", status_name=" + this.status_name + ")";
    }

    public MoneyDetailModel(@NotNull String _id, int i, @NotNull String title, @NotNull String balance, int i2, @NotNull String updated_at, @NotNull String created_at, @NotNull String status_name) {
        Intrinsics.checkParameterIsNotNull(_id, "_id");
        Intrinsics.checkParameterIsNotNull(title, "title");
        Intrinsics.checkParameterIsNotNull(balance, "balance");
        Intrinsics.checkParameterIsNotNull(updated_at, "updated_at");
        Intrinsics.checkParameterIsNotNull(created_at, "created_at");
        Intrinsics.checkParameterIsNotNull(status_name, "status_name");
        this._id = _id;
        this.user_id = i;
        this.title = title;
        this.balance = balance;
        this.status = i2;
        this.updated_at = updated_at;
        this.created_at = created_at;
        this.status_name = status_name;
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
    public final String getBalance() {
        return this.balance;
    }

    public final void setBalance(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.balance = str;
    }

    public final int getStatus() {
        return this.status;
    }

    public final void setStatus(int i) {
        this.status = i;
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

    @NotNull
    public final String getStatus_name() {
        return this.status_name;
    }

    public final void setStatus_name(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.status_name = str;
    }
}
