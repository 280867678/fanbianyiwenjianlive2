package com.limit.cache.bean;

import android.os.Parcel;
import android.os.Parcelable;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class ObSubGame implements Parcelable {
    public static final Parcelable.Creator<ObSubGame> CREATOR = new Creator();

    /* renamed from: id */
    private final String f23109id;
    private final String img;
    private int img_res;
    private final String ob_type_code;
    private final String zhName;

    /* loaded from: classes.dex */
    public static final class Creator implements Parcelable.Creator<ObSubGame> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        /* renamed from: createFromParcel */
        public final ObSubGame mo27689createFromParcel(Parcel parcel) {
            C7603l.m1980e(parcel, "parcel");
            return new ObSubGame(parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        /* renamed from: newArray */
        public final ObSubGame[] mo27690newArray(int i) {
            return new ObSubGame[i];
        }
    }

    public ObSubGame(String str, String str2, int i, String str3, String str4) {
        C7603l.m1980e(str, "id");
        C7603l.m1980e(str2, "img");
        C7603l.m1980e(str3, "zhName");
        C7603l.m1980e(str4, "ob_type_code");
        this.f23109id = str;
        this.img = str2;
        this.img_res = i;
        this.zhName = str3;
        this.ob_type_code = str4;
    }

    public static /* synthetic */ ObSubGame copy$default(ObSubGame obSubGame, String str, String str2, int i, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = obSubGame.f23109id;
        }
        if ((i2 & 2) != 0) {
            str2 = obSubGame.img;
        }
        String str5 = str2;
        if ((i2 & 4) != 0) {
            i = obSubGame.img_res;
        }
        int i3 = i;
        if ((i2 & 8) != 0) {
            str3 = obSubGame.zhName;
        }
        String str6 = str3;
        if ((i2 & 16) != 0) {
            str4 = obSubGame.ob_type_code;
        }
        return obSubGame.copy(str, str5, i3, str6, str4);
    }

    public final String component1() {
        return this.f23109id;
    }

    public final String component2() {
        return this.img;
    }

    public final int component3() {
        return this.img_res;
    }

    public final String component4() {
        return this.zhName;
    }

    public final String component5() {
        return this.ob_type_code;
    }

    public final ObSubGame copy(String str, String str2, int i, String str3, String str4) {
        C7603l.m1980e(str, "id");
        C7603l.m1980e(str2, "img");
        C7603l.m1980e(str3, "zhName");
        C7603l.m1980e(str4, "ob_type_code");
        return new ObSubGame(str, str2, i, str3, str4);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ObSubGame)) {
            return false;
        }
        ObSubGame obSubGame = (ObSubGame) obj;
        return C7603l.m1984a(this.f23109id, obSubGame.f23109id) && C7603l.m1984a(this.img, obSubGame.img) && this.img_res == obSubGame.img_res && C7603l.m1984a(this.zhName, obSubGame.zhName) && C7603l.m1984a(this.ob_type_code, obSubGame.ob_type_code);
    }

    public final String getId() {
        return this.f23109id;
    }

    public final String getImg() {
        return this.img;
    }

    public final int getImg_res() {
        return this.img_res;
    }

    public final String getOb_type_code() {
        return this.ob_type_code;
    }

    public final String getZhName() {
        return this.zhName;
    }

    public int hashCode() {
        return (((((((this.f23109id.hashCode() * 31) + this.img.hashCode()) * 31) + this.img_res) * 31) + this.zhName.hashCode()) * 31) + this.ob_type_code.hashCode();
    }

    public final void setImg_res(int i) {
        this.img_res = i;
    }

    public String toString() {
        return "ObSubGame(id=" + this.f23109id + ", img=" + this.img + ", img_res=" + this.img_res + ", zhName=" + this.zhName + ", ob_type_code=" + this.ob_type_code + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C7603l.m1980e(parcel, "out");
        parcel.writeString(this.f23109id);
        parcel.writeString(this.img);
        parcel.writeInt(this.img_res);
        parcel.writeString(this.zhName);
        parcel.writeString(this.ob_type_code);
    }
}
