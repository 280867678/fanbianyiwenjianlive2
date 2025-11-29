package me.listenzz.navigation;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.DrawableRes;

public class TabBarItem implements Parcelable {
    public static final Parcelable.Creator<TabBarItem> CREATOR = new Parcelable.Creator<TabBarItem>() {
        /* class me.listenzz.navigation.TabBarItem.AnonymousClass1 */

        @Override // android.os.Parcelable.Creator
        public TabBarItem createFromParcel(Parcel parcel) {
            return new TabBarItem(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public TabBarItem[] newArray(int i) {
            return new TabBarItem[i];
        }
    };
    @DrawableRes
    public final int iconRes;
    public final String iconUri;
    @DrawableRes
    public final int selectedIconRes;
    public final String selectedIconUri;
    public final String title;

    public int describeContents() {
        return 0;
    }

    public TabBarItem(@DrawableRes int i, @DrawableRes int i2, String str) {
        this.title = str;
        this.iconRes = i;
        this.selectedIconRes = i2;
        this.iconUri = null;
        this.selectedIconUri = null;
    }

    public TabBarItem(@DrawableRes int i, String str) {
        this.title = str;
        this.iconRes = i;
        this.selectedIconRes = -1;
        this.iconUri = null;
        this.selectedIconUri = null;
    }

    public TabBarItem(String str, String str2, String str3) {
        this.title = str3;
        this.iconRes = -1;
        this.selectedIconRes = -1;
        this.iconUri = str;
        this.selectedIconUri = str2;
    }

    public TabBarItem(String str, String str2) {
        this.title = str2;
        this.iconRes = -1;
        this.selectedIconRes = -1;
        this.iconUri = str;
        this.selectedIconUri = null;
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.title);
        parcel.writeString(this.iconUri);
        parcel.writeString(this.selectedIconUri);
        parcel.writeInt(this.iconRes);
        parcel.writeInt(this.selectedIconRes);
    }

    protected TabBarItem(Parcel parcel) {
        this.title = parcel.readString();
        this.iconUri = parcel.readString();
        this.selectedIconUri = parcel.readString();
        this.iconRes = parcel.readInt();
        this.selectedIconRes = parcel.readInt();
    }
}
