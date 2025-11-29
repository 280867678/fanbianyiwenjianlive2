package com.seven.movie.home.mvp.model.entity.rep;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.C$r8$java8methods$utility$Integer$hashCode$II;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SuppressLint({"ParcelCreator"})
@Parcelize
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001Bs\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0006¢\u0006\u0002\u0010\u000fJ\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010,\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0017J\u000f\u0010-\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010/\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u00100\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u00101\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0017J\t\u00102\u001a\u00020\u0006HÆ\u0003J|\u00103\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u0006HÆ\u0001¢\u0006\u0002\u00104J\t\u00105\u001a\u00020\u0006HÖ\u0001J\u0013\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u000109HÖ\u0003J\t\u0010:\u001a\u00020\u0006HÖ\u0001J\u0006\u0010;\u001a\u000207J\u0006\u0010<\u001a\u000207J\u0006\u0010=\u001a\u000207J\t\u0010>\u001a\u00020\u0003HÖ\u0001J\u0019\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020\u0006HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001e\u0010\r\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019R\u001a\u0010\u000e\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u001d\"\u0004\b\u001e\u0010\u001fR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0011\"\u0004\b%\u0010\u0013R\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b&\u0010\u0017\"\u0004\b'\u0010\u0019R\u001e\u0010\f\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b(\u0010\u0017\"\u0004\b)\u0010\u0019¨\u0006D"}, d2 = {"Lcom/seven/movie/home/mvp/model/entity/rep/HomePageTabRep;", "Landroid/os/Parcelable;", "bgImg", "", "bgImgSelect", "id", "", "itemList", "", "Lcom/seven/movie/home/mvp/model/entity/rep/PageItem;", "name", "orderNum", "yellowState", "flag", "isGame", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;I)V", "getBgImg", "()Ljava/lang/String;", "setBgImg", "(Ljava/lang/String;)V", "getBgImgSelect", "setBgImgSelect", "getFlag", "()Ljava/lang/Integer;", "setFlag", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getId", "setId", "()I", "setGame", "(I)V", "getItemList", "()Ljava/util/List;", "setItemList", "(Ljava/util/List;)V", "getName", "setName", "getOrderNum", "setOrderNum", "getYellowState", "setYellowState", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;I)Lcom/seven/movie/home/mvp/model/entity/rep/HomePageTabRep;", "describeContents", "equals", "", "other", "", "hashCode", "isGamePage", "isLivePage", "isSupportYellowState", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class HomePageTabRep implements Parcelable {
    public static final android.os.Parcelable.Creator CREATOR = new Creator();
    @Nullable
    private String bgImg;
    @Nullable
    private String bgImgSelect;
    @Nullable
    private Integer flag;
    @Nullable
    private Integer id;
    private int isGame;
    @NotNull
    private List<PageItem> itemList;
    @Nullable
    private String name;
    @Nullable
    private Integer orderNum;
    @Nullable
    private Integer yellowState;

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 0})
    public static class Creator implements android.os.Parcelable.Creator {
        @NotNull
        public final Object createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "in");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            Integer valueOf = parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null;
            int readInt = parcel.readInt();
            ArrayList arrayList = new ArrayList(readInt);
            while (readInt != 0) {
                arrayList.add((PageItem) PageItem.CREATOR.createFromParcel(parcel));
                readInt--;
            }
            return new HomePageTabRep(readString, readString2, valueOf, arrayList, parcel.readString(), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readInt());
        }

        @NotNull
        public final Object[] newArray(int i) {
            return new HomePageTabRep[i];
        }
    }

    public HomePageTabRep() {
        this(null, null, null, null, null, null, null, null, 0, 511, null);
    }

    public static /* synthetic */ HomePageTabRep copy$default(HomePageTabRep homePageTabRep, String str, String str2, Integer num, List list, String str3, Integer num2, Integer num3, Integer num4, int i, int i2, Object obj) {
        HomePageTabRep homePageTabRep2 = homePageTabRep;
        int i3 = i2;
        return homePageTabRep.copy((i3 & 1) != 0 ? homePageTabRep2.bgImg : str, (i3 & 2) != 0 ? homePageTabRep2.bgImgSelect : str2, (i3 & 4) != 0 ? homePageTabRep2.id : num, (i3 & 8) != 0 ? homePageTabRep2.itemList : list, (i3 & 16) != 0 ? homePageTabRep2.name : str3, (i3 & 32) != 0 ? homePageTabRep2.orderNum : num2, (i3 & 64) != 0 ? homePageTabRep2.yellowState : num3, (i3 & 128) != 0 ? homePageTabRep2.flag : num4, (i3 & 256) != 0 ? homePageTabRep2.isGame : i);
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
        return this.id;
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
    public final HomePageTabRep copy(@Nullable String str, @Nullable String str2, @Nullable Integer num, @NotNull List<PageItem> list, @Nullable String str3, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4, int i) {
        List<PageItem> list2 = list;
        Intrinsics.checkNotNullParameter(list, "itemList");
        return new HomePageTabRep(str, str2, num, list2, str3, num2, num3, num4, i);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            if (obj instanceof HomePageTabRep) {
                HomePageTabRep homePageTabRep = (HomePageTabRep) obj;
                if (Intrinsics.areEqual(this.bgImg, homePageTabRep.bgImg) && Intrinsics.areEqual(this.bgImgSelect, homePageTabRep.bgImgSelect) && Intrinsics.areEqual(this.id, homePageTabRep.id) && Intrinsics.areEqual(this.itemList, homePageTabRep.itemList) && Intrinsics.areEqual(this.name, homePageTabRep.name) && Intrinsics.areEqual(this.orderNum, homePageTabRep.orderNum) && Intrinsics.areEqual(this.yellowState, homePageTabRep.yellowState) && Intrinsics.areEqual(this.flag, homePageTabRep.flag) && this.isGame == homePageTabRep.isGame) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this.bgImg;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.bgImgSelect;
        hashCode = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        Integer num = this.id;
        hashCode = (hashCode + (num != null ? num.hashCode() : 0)) * 31;
        List list = this.itemList;
        hashCode = (hashCode + (list != null ? list.hashCode() : 0)) * 31;
        str2 = this.name;
        hashCode = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        num = this.orderNum;
        hashCode = (hashCode + (num != null ? num.hashCode() : 0)) * 31;
        num = this.yellowState;
        hashCode = (hashCode + (num != null ? num.hashCode() : 0)) * 31;
        num = this.flag;
        if (num != null) {
            i = num.hashCode();
        }
        return ((hashCode + i) * 31) + C$r8$java8methods$utility$Integer$hashCode$II.hashCode(this.isGame);
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("HomePageTabRep(bgImg=");
        stringBuilder.append(this.bgImg);
        stringBuilder.append(", bgImgSelect=");
        stringBuilder.append(this.bgImgSelect);
        stringBuilder.append(", id=");
        stringBuilder.append(this.id);
        stringBuilder.append(", itemList=");
        stringBuilder.append(this.itemList);
        stringBuilder.append(", name=");
        stringBuilder.append(this.name);
        stringBuilder.append(", orderNum=");
        stringBuilder.append(this.orderNum);
        stringBuilder.append(", yellowState=");
        stringBuilder.append(this.yellowState);
        stringBuilder.append(", flag=");
        stringBuilder.append(this.flag);
        stringBuilder.append(", isGame=");
        stringBuilder.append(this.isGame);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public void writeToParcel(@NotNull Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.bgImg);
        parcel.writeString(this.bgImgSelect);
        Integer num = this.id;
        if (num != null) {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        } else {
            parcel.writeInt(0);
        }
        Collection<PageItem> collection = this.itemList;
        parcel.writeInt(collection.size());
        for (PageItem writeToParcel : collection) {
            writeToParcel.writeToParcel(parcel, 0);
        }
        parcel.writeString(this.name);
        num = this.orderNum;
        if (num != null) {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        } else {
            parcel.writeInt(0);
        }
        num = this.yellowState;
        if (num != null) {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        } else {
            parcel.writeInt(0);
        }
        num = this.flag;
        if (num != null) {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        } else {
            parcel.writeInt(0);
        }
        parcel.writeInt(this.isGame);
    }

    public HomePageTabRep(@Nullable String str, @Nullable String str2, @Nullable Integer num, @NotNull List<PageItem> list, @Nullable String str3, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4, int i) {
        Intrinsics.checkNotNullParameter(list, "itemList");
        this.bgImg = str;
        this.bgImgSelect = str2;
        this.id = num;
        this.itemList = list;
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
        int i3 = i2;
        String str4 = null;
        String str5 = (i3 & 1) != 0 ? null : str;
        String str6 = (i3 & 2) != 0 ? null : str2;
        int i4 = 0;
        Integer valueOf = (i3 & 4) != 0 ? Integer.valueOf(0) : num;
        ArrayList arrayList = (i3 & 8) != 0 ? new ArrayList() : list;
        if ((i3 & 16) == 0) {
            str4 = str3;
        }
        Integer valueOf2 = (i3 & 32) != 0 ? Integer.valueOf(0) : num2;
        Integer valueOf3 = (i3 & 64) != 0 ? Integer.valueOf(0) : num3;
        Integer valueOf4 = (i3 & 128) != 0 ? Integer.valueOf(0) : num4;
        if ((i3 & 256) == 0) {
            i4 = i;
        }
        this(str5, str6, valueOf, arrayList, str4, valueOf2, valueOf3, valueOf4, i4);
    }

    @Nullable
    public final Integer getId() {
        return this.id;
    }

    public final void setId(@Nullable Integer num) {
        this.id = num;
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
        if (num != null) {
            if (num.intValue() == 1) {
                return true;
            }
        }
        return false;
    }

    public final boolean isSupportYellowState() {
        Integer num = this.yellowState;
        if (num != null) {
            if (num.intValue() == 0) {
                return true;
            }
        }
        return false;
    }
}
