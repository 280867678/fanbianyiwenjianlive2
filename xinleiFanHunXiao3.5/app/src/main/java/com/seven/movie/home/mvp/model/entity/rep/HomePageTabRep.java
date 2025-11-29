package com.seven.movie.home.mvp.model.entity.rep;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import com.seven.movie.commonservice.api.ApiConstant;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Parcelize
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bs\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0006¢\u0006\u0002\u0010\u000fJ\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010,\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0017J\u000f\u0010-\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010/\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u00100\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u00101\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0017J\t\u00102\u001a\u00020\u0006HÆ\u0003J|\u00103\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u0006HÆ\u0001¢\u0006\u0002\u00104J\t\u00105\u001a\u00020\u0006HÖ\u0001J\u0013\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u000109HÖ\u0003J\t\u0010:\u001a\u00020\u0006HÖ\u0001J\u0006\u0010;\u001a\u000207J\u0006\u0010<\u001a\u000207J\u0006\u0010=\u001a\u000207J\t\u0010>\u001a\u00020\u0003HÖ\u0001J\u0019\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020\u0006HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001e\u0010\r\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019R\u001a\u0010\u000e\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u001d\"\u0004\b\u001e\u0010\u001fR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0011\"\u0004\b%\u0010\u0013R\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b&\u0010\u0017\"\u0004\b'\u0010\u0019R\u001e\u0010\f\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b(\u0010\u0017\"\u0004\b)\u0010\u0019¨\u0006D"}, m104d2 = {"Lcom/seven/movie/home/mvp/model/entity/rep/HomePageTabRep;", "Landroid/os/Parcelable;", "bgImg", "", "bgImgSelect", "id", "", "itemList", "", "Lcom/seven/movie/home/mvp/model/entity/rep/PageItem;", "name", "orderNum", "yellowState", "flag", "isGame", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;I)V", "getBgImg", "()Ljava/lang/String;", "setBgImg", "(Ljava/lang/String;)V", "getBgImgSelect", "setBgImgSelect", "getFlag", "()Ljava/lang/Integer;", "setFlag", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getId", "setId", "()I", "setGame", "(I)V", "getItemList", "()Ljava/util/List;", "setItemList", "(Ljava/util/List;)V", "getName", "setName", "getOrderNum", "setOrderNum", "getYellowState", "setYellowState", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;I)Lcom/seven/movie/home/mvp/model/entity/rep/HomePageTabRep;", "describeContents", "equals", "", ApiConstant.SEARCH_RESULT.OTHER, "", "hashCode", "isGamePage", "isLivePage", "isSupportYellowState", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "module_home_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
@SuppressLint({"ParcelCreator"})
/* loaded from: classes12.dex */
public final class HomePageTabRep implements Parcelable {
    public static final Parcelable.Creator CREATOR = new Creator();
    @Nullable
    private String bgImg;
    @Nullable
    private String bgImgSelect;
    @Nullable
    private Integer flag;
    @Nullable

    /* renamed from: id */
    private Integer f2183id;
    private int isGame;
    @NotNull
    private List<PageItem> itemList;
    @Nullable
    private String name;
    @Nullable
    private Integer orderNum;
    @Nullable
    private Integer yellowState;

    @Metadata(m106bv = {1, 0, 3}, m103k = 3, m102mv = {1, 4, 0})
    /* loaded from: classes12.dex */
    public static class Creator implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final Object createFromParcel(@NotNull Parcel in) {
            Intrinsics.checkNotNullParameter(in, "in");
            String readString = in.readString();
            String readString2 = in.readString();
            Integer valueOf = in.readInt() != 0 ? Integer.valueOf(in.readInt()) : null;
            int readInt = in.readInt();
            ArrayList arrayList = new ArrayList(readInt);
            while (readInt != 0) {
                arrayList.add((PageItem) PageItem.CREATOR.createFromParcel(in));
                readInt--;
            }
            return new HomePageTabRep(readString, readString2, valueOf, arrayList, in.readString(), in.readInt() != 0 ? Integer.valueOf(in.readInt()) : null, in.readInt() != 0 ? Integer.valueOf(in.readInt()) : null, in.readInt() != 0 ? Integer.valueOf(in.readInt()) : null, in.readInt());
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public final Object[] newArray(int i) {
            return new HomePageTabRep[i];
        }
    }

    public HomePageTabRep() {
        this(null, null, null, null, null, null, null, null, 0, 511, null);
    }

    @Nullable
    public final String component1() {
        return this.bgImg;
    }

    @Nullable
    public final String component2() {
        return this.bgImgSelect;
    }

    @Nullable
    public final Integer component3() {
        return this.f2183id;
    }

    @NotNull
    public final List<PageItem> component4() {
        return this.itemList;
    }

    @Nullable
    public final String component5() {
        return this.name;
    }

    @Nullable
    public final Integer component6() {
        return this.orderNum;
    }

    @Nullable
    public final Integer component7() {
        return this.yellowState;
    }

    @Nullable
    public final Integer component8() {
        return this.flag;
    }

    public final int component9() {
        return this.isGame;
    }

    @NotNull
    public final HomePageTabRep copy(@Nullable String str, @Nullable String str2, @Nullable Integer num, @NotNull List<PageItem> itemList, @Nullable String str3, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4, int i) {
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        return new HomePageTabRep(str, str2, num, itemList, str3, num2, num3, num4, i);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HomePageTabRep)) {
            return false;
        }
        HomePageTabRep homePageTabRep = (HomePageTabRep) obj;
        return Intrinsics.areEqual(this.bgImg, homePageTabRep.bgImg) && Intrinsics.areEqual(this.bgImgSelect, homePageTabRep.bgImgSelect) && Intrinsics.areEqual(this.f2183id, homePageTabRep.f2183id) && Intrinsics.areEqual(this.itemList, homePageTabRep.itemList) && Intrinsics.areEqual(this.name, homePageTabRep.name) && Intrinsics.areEqual(this.orderNum, homePageTabRep.orderNum) && Intrinsics.areEqual(this.yellowState, homePageTabRep.yellowState) && Intrinsics.areEqual(this.flag, homePageTabRep.flag) && this.isGame == homePageTabRep.isGame;
    }

    public int hashCode() {
        int hashCode;
        String str = this.bgImg;
        int i = 0;
        int hashCode2 = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.bgImgSelect;
        int hashCode3 = (hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Integer num = this.f2183id;
        int hashCode4 = (hashCode3 + (num != null ? num.hashCode() : 0)) * 31;
        List<PageItem> list = this.itemList;
        int hashCode5 = (hashCode4 + (list != null ? list.hashCode() : 0)) * 31;
        String str3 = this.name;
        int hashCode6 = (hashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Integer num2 = this.orderNum;
        int hashCode7 = (hashCode6 + (num2 != null ? num2.hashCode() : 0)) * 31;
        Integer num3 = this.yellowState;
        int hashCode8 = (hashCode7 + (num3 != null ? num3.hashCode() : 0)) * 31;
        Integer num4 = this.flag;
        if (num4 != null) {
            i = num4.hashCode();
        }
        hashCode = Integer.valueOf(this.isGame).hashCode();
        return ((hashCode8 + i) * 31) + hashCode;
    }

    @NotNull
    public String toString() {
        return "HomePageTabRep(bgImg=" + this.bgImg + ", bgImgSelect=" + this.bgImgSelect + ", id=" + this.f2183id + ", itemList=" + this.itemList + ", name=" + this.name + ", orderNum=" + this.orderNum + ", yellowState=" + this.yellowState + ", flag=" + this.flag + ", isGame=" + this.isGame + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.bgImg);
        parcel.writeString(this.bgImgSelect);
        Integer num = this.f2183id;
        if (num != null) {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        } else {
            parcel.writeInt(0);
        }
        List<PageItem> list = this.itemList;
        parcel.writeInt(list.size());
        for (PageItem pageItem : list) {
            pageItem.writeToParcel(parcel, 0);
        }
        parcel.writeString(this.name);
        Integer num2 = this.orderNum;
        if (num2 != null) {
            parcel.writeInt(1);
            parcel.writeInt(num2.intValue());
        } else {
            parcel.writeInt(0);
        }
        Integer num3 = this.yellowState;
        if (num3 != null) {
            parcel.writeInt(1);
            parcel.writeInt(num3.intValue());
        } else {
            parcel.writeInt(0);
        }
        Integer num4 = this.flag;
        if (num4 != null) {
            parcel.writeInt(1);
            parcel.writeInt(num4.intValue());
        } else {
            parcel.writeInt(0);
        }
        parcel.writeInt(this.isGame);
    }

    public HomePageTabRep(@Nullable String str, @Nullable String str2, @Nullable Integer num, @NotNull List<PageItem> itemList, @Nullable String str3, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4, int i) {
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        this.bgImg = str;
        this.bgImgSelect = str2;
        this.f2183id = num;
        this.itemList = itemList;
        this.name = str3;
        this.orderNum = num2;
        this.yellowState = num3;
        this.flag = num4;
        this.isGame = i;
    }

    @Nullable
    public final String getBgImg() {
        return this.bgImg;
    }

    public final void setBgImg(@Nullable String str) {
        this.bgImg = str;
    }

    @Nullable
    public final String getBgImgSelect() {
        return this.bgImgSelect;
    }

    public final void setBgImgSelect(@Nullable String str) {
        this.bgImgSelect = str;
    }

    public /* synthetic */ HomePageTabRep(String str, String str2, Integer num, List list, String str3, Integer num2, Integer num3, Integer num4, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? 0 : num, (i2 & 8) != 0 ? new ArrayList() : list, (i2 & 16) == 0 ? str3 : null, (i2 & 32) != 0 ? 0 : num2, (i2 & 64) != 0 ? 0 : num3, (i2 & 128) != 0 ? 0 : num4, (i2 & 256) == 0 ? i : 0);
    }

    @Nullable
    public final Integer getId() {
        return this.f2183id;
    }

    public final void setId(@Nullable Integer num) {
        this.f2183id = num;
    }

    @NotNull
    public final List<PageItem> getItemList() {
        return this.itemList;
    }

    public final void setItemList(@NotNull List<PageItem> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.itemList = list;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    public final void setName(@Nullable String str) {
        this.name = str;
    }

    @Nullable
    public final Integer getOrderNum() {
        return this.orderNum;
    }

    public final void setOrderNum(@Nullable Integer num) {
        this.orderNum = num;
    }

    @Nullable
    public final Integer getYellowState() {
        return this.yellowState;
    }

    public final void setYellowState(@Nullable Integer num) {
        this.yellowState = num;
    }

    @Nullable
    public final Integer getFlag() {
        return this.flag;
    }

    public final void setFlag(@Nullable Integer num) {
        this.flag = num;
    }

    public final int isGame() {
        return this.isGame;
    }

    public final void setGame(int i) {
        this.isGame = i;
    }

    public final boolean isGamePage() {
        return this.isGame == 1;
    }

    public final boolean isLivePage() {
        Integer num = this.flag;
        return num != null && num.intValue() == 1;
    }

    public final boolean isSupportYellowState() {
        Integer num = this.yellowState;
        return num != null && num.intValue() == 0;
    }
}
