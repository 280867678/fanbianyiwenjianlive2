package com.niming.weipa.model;

import androidx.annotation.Keep;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: CoinPackage.kt */
@Keep
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b$\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0006HÆ\u0003J\t\u0010&\u001a\u00020\u0006HÆ\u0003J\t\u0010'\u001a\u00020\u0006HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010)\u001a\u00020\u0006HÆ\u0003J\t\u0010*\u001a\u00020\fHÆ\u0003J[\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010,\u001a\u00020\f2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020\u0003HÖ\u0001J\t\u0010/\u001a\u00020\u0006HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\n\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0013\"\u0004\b\u0019\u0010\u0015R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0013\"\u0004\b\u001e\u0010\u0015R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0013\"\u0004\b \u0010\u0015R\u001a\u0010\b\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0013\"\u0004\b\"\u0010\u0015¨\u00060"}, m3936d2 = {"Lcom/niming/weipa/model/CoinPackage;", "", "id", "", "coins", FirebaseAnalytics.C4012b.f22937z, "", "intro", "sort", "remark", "created_at", "isSelected", "", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getCoins", "()I", "setCoins", "(I)V", "getCreated_at", "()Ljava/lang/String;", "setCreated_at", "(Ljava/lang/String;)V", "getId", "setId", "getIntro", "setIntro", "()Z", "setSelected", "(Z)V", "getPrice", "setPrice", "getRemark", "setRemark", "getSort", "setSort", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* loaded from: classes2.dex */
public final class CoinPackage {
    private int coins;
    @NotNull
    private String created_at;

    /* renamed from: id */
    private int f27027id;
    @NotNull
    private String intro;
    private boolean isSelected;
    @NotNull
    private String price;
    @Nullable
    private String remark;
    @NotNull
    private String sort;

    public final int component1() {
        return this.f27027id;
    }

    public final int component2() {
        return this.coins;
    }

    @NotNull
    public final String component3() {
        return this.price;
    }

    @NotNull
    public final String component4() {
        return this.intro;
    }

    @NotNull
    public final String component5() {
        return this.sort;
    }

    @Nullable
    public final String component6() {
        return this.remark;
    }

    @NotNull
    public final String component7() {
        return this.created_at;
    }

    public final boolean component8() {
        return this.isSelected;
    }

    @NotNull
    public final CoinPackage copy(int i, int i2, @NotNull String price, @NotNull String intro, @NotNull String sort, @Nullable String str, @NotNull String created_at, boolean z) {
        Intrinsics.checkParameterIsNotNull(price, "price");
        Intrinsics.checkParameterIsNotNull(intro, "intro");
        Intrinsics.checkParameterIsNotNull(sort, "sort");
        Intrinsics.checkParameterIsNotNull(created_at, "created_at");
        return new CoinPackage(i, i2, price, intro, sort, str, created_at, z);
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            if (obj instanceof CoinPackage) {
                CoinPackage coinPackage = (CoinPackage) obj;
                if (this.f27027id == coinPackage.f27027id) {
                    if ((this.coins == coinPackage.coins) && Intrinsics.areEqual(this.price, coinPackage.price) && Intrinsics.areEqual(this.intro, coinPackage.intro) && Intrinsics.areEqual(this.sort, coinPackage.sort) && Intrinsics.areEqual(this.remark, coinPackage.remark) && Intrinsics.areEqual(this.created_at, coinPackage.created_at)) {
                        if (this.isSelected == coinPackage.isSelected) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i = ((this.f27027id * 31) + this.coins) * 31;
        String str = this.price;
        int i2 = 0;
        int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.intro;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.sort;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.remark;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.created_at;
        if (str5 != null) {
            i2 = str5.hashCode();
        }
        int i3 = (hashCode4 + i2) * 31;
        boolean z = this.isSelected;
        if (z) {
            z = true;
        }
        int i4 = z ? 1 : 0;
        int i5 = z ? 1 : 0;
        return i3 + i4;
    }

    @NotNull
    public String toString() {
        return "CoinPackage(id=" + this.f27027id + ", coins=" + this.coins + ", price=" + this.price + ", intro=" + this.intro + ", sort=" + this.sort + ", remark=" + this.remark + ", created_at=" + this.created_at + ", isSelected=" + this.isSelected + ")";
    }

    public CoinPackage(int i, int i2, @NotNull String price, @NotNull String intro, @NotNull String sort, @Nullable String str, @NotNull String created_at, boolean z) {
        Intrinsics.checkParameterIsNotNull(price, "price");
        Intrinsics.checkParameterIsNotNull(intro, "intro");
        Intrinsics.checkParameterIsNotNull(sort, "sort");
        Intrinsics.checkParameterIsNotNull(created_at, "created_at");
        this.f27027id = i;
        this.coins = i2;
        this.price = price;
        this.intro = intro;
        this.sort = sort;
        this.remark = str;
        this.created_at = created_at;
        this.isSelected = z;
    }

    public final int getId() {
        return this.f27027id;
    }

    public final void setId(int i) {
        this.f27027id = i;
    }

    public final int getCoins() {
        return this.coins;
    }

    public final void setCoins(int i) {
        this.coins = i;
    }

    @NotNull
    public final String getPrice() {
        return this.price;
    }

    public final void setPrice(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.price = str;
    }

    @NotNull
    public final String getIntro() {
        return this.intro;
    }

    public final void setIntro(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.intro = str;
    }

    @NotNull
    public final String getSort() {
        return this.sort;
    }

    public final void setSort(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.sort = str;
    }

    @Nullable
    public final String getRemark() {
        return this.remark;
    }

    public final void setRemark(@Nullable String str) {
        this.remark = str;
    }

    @NotNull
    public final String getCreated_at() {
        return this.created_at;
    }

    public final void setCreated_at(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.created_at = str;
    }

    public /* synthetic */ CoinPackage(int i, int i2, String str, String str2, String str3, String str4, String str5, boolean z, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, str, str2, str3, (i3 & 32) != 0 ? "" : str4, str5, (i3 & 128) != 0 ? false : z);
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setSelected(boolean z) {
        this.isSelected = z;
    }
}
