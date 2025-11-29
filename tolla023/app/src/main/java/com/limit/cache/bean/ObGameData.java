package com.limit.cache.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.p490wr.p491xf0493707.R;
import java.util.ArrayList;
import java.util.Iterator;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class ObGameData implements Parcelable {
    public static final Parcelable.Creator<ObGameData> CREATOR = new Creator();
    private final String code;
    private final String img_index;
    private final String img_logo;
    private final String img_logo_pick;
    private int img_res;
    private int img_res_pick;
    private final String name;
    private final ArrayList<ObSubGame> sub;
    private final int type;

    /* loaded from: classes.dex */
    public static final class Creator implements Parcelable.Creator<ObGameData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        /* renamed from: createFromParcel */
        public final ObGameData mo27687createFromParcel(Parcel parcel) {
            C7603l.m1980e(parcel, "parcel");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            int readInt = parcel.readInt();
            int readInt2 = parcel.readInt();
            String readString3 = parcel.readString();
            String readString4 = parcel.readString();
            int readInt3 = parcel.readInt();
            String readString5 = parcel.readString();
            int readInt4 = parcel.readInt();
            ArrayList arrayList = new ArrayList(readInt4);
            for (int i = 0; i != readInt4; i++) {
                arrayList.add(ObSubGame.CREATOR.createFromParcel(parcel));
            }
            return new ObGameData(readString, readString2, readInt, readInt2, readString3, readString4, readInt3, readString5, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        /* renamed from: newArray */
        public final ObGameData[] mo27688newArray(int i) {
            return new ObGameData[i];
        }
    }

    public ObGameData(String str, String str2, int i, int i2, String str3, String str4, int i3, String str5, ArrayList<ObSubGame> arrayList) {
        C7603l.m1980e(str, "name");
        C7603l.m1980e(str2, "img_index");
        C7603l.m1980e(str3, "img_logo");
        C7603l.m1980e(str4, "img_logo_pick");
        C7603l.m1980e(str5, "code");
        C7603l.m1980e(arrayList, "sub");
        this.name = str;
        this.img_index = str2;
        this.img_res = i;
        this.img_res_pick = i2;
        this.img_logo = str3;
        this.img_logo_pick = str4;
        this.type = i3;
        this.code = str5;
        this.sub = arrayList;
    }

    public /* synthetic */ ObGameData(String str, String str2, int i, int i2, String str3, String str4, int i3, String str5, ArrayList arrayList, int i4, C7598g c7598g) {
        this(str, str2, (i4 & 4) != 0 ? R.drawable.icon_sport : i, (i4 & 8) != 0 ? R.drawable.icon_sport_select : i2, str3, str4, i3, str5, arrayList);
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.img_index;
    }

    public final int component3() {
        return this.img_res;
    }

    public final int component4() {
        return this.img_res_pick;
    }

    public final String component5() {
        return this.img_logo;
    }

    public final String component6() {
        return this.img_logo_pick;
    }

    public final int component7() {
        return this.type;
    }

    public final String component8() {
        return this.code;
    }

    public final ArrayList<ObSubGame> component9() {
        return this.sub;
    }

    public final ObGameData copy(String str, String str2, int i, int i2, String str3, String str4, int i3, String str5, ArrayList<ObSubGame> arrayList) {
        C7603l.m1980e(str, "name");
        C7603l.m1980e(str2, "img_index");
        C7603l.m1980e(str3, "img_logo");
        C7603l.m1980e(str4, "img_logo_pick");
        C7603l.m1980e(str5, "code");
        C7603l.m1980e(arrayList, "sub");
        return new ObGameData(str, str2, i, i2, str3, str4, i3, str5, arrayList);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ObGameData)) {
            return false;
        }
        ObGameData obGameData = (ObGameData) obj;
        return C7603l.m1984a(this.name, obGameData.name) && C7603l.m1984a(this.img_index, obGameData.img_index) && this.img_res == obGameData.img_res && this.img_res_pick == obGameData.img_res_pick && C7603l.m1984a(this.img_logo, obGameData.img_logo) && C7603l.m1984a(this.img_logo_pick, obGameData.img_logo_pick) && this.type == obGameData.type && C7603l.m1984a(this.code, obGameData.code) && C7603l.m1984a(this.sub, obGameData.sub);
    }

    public final String getCode() {
        return this.code;
    }

    public final String getImg_index() {
        return this.img_index;
    }

    public final String getImg_logo() {
        return this.img_logo;
    }

    public final String getImg_logo_pick() {
        return this.img_logo_pick;
    }

    public final int getImg_res() {
        return this.img_res;
    }

    public final int getImg_res_pick() {
        return this.img_res_pick;
    }

    public final String getName() {
        return this.name;
    }

    public final ArrayList<ObSubGame> getSub() {
        return this.sub;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        return (((((((((((((((this.name.hashCode() * 31) + this.img_index.hashCode()) * 31) + this.img_res) * 31) + this.img_res_pick) * 31) + this.img_logo.hashCode()) * 31) + this.img_logo_pick.hashCode()) * 31) + this.type) * 31) + this.code.hashCode()) * 31) + this.sub.hashCode();
    }

    public final void setImg_res(int i) {
        this.img_res = i;
    }

    public final void setImg_res_pick(int i) {
        this.img_res_pick = i;
    }

    public String toString() {
        return "ObGameData(name=" + this.name + ", img_index=" + this.img_index + ", img_res=" + this.img_res + ", img_res_pick=" + this.img_res_pick + ", img_logo=" + this.img_logo + ", img_logo_pick=" + this.img_logo_pick + ", type=" + this.type + ", code=" + this.code + ", sub=" + this.sub + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C7603l.m1980e(parcel, "out");
        parcel.writeString(this.name);
        parcel.writeString(this.img_index);
        parcel.writeInt(this.img_res);
        parcel.writeInt(this.img_res_pick);
        parcel.writeString(this.img_logo);
        parcel.writeString(this.img_logo_pick);
        parcel.writeInt(this.type);
        parcel.writeString(this.code);
        ArrayList<ObSubGame> arrayList = this.sub;
        parcel.writeInt(arrayList.size());
        Iterator<ObSubGame> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(parcel, i);
        }
    }
}
