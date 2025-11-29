package me.jessyan.autosize;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;

public class DisplayMetricsInfo implements Parcelable {
    public static final Creator<DisplayMetricsInfo> CREATOR = new Creator<DisplayMetricsInfo>() {
        public DisplayMetricsInfo createFromParcel(Parcel parcel) {
            return new DisplayMetricsInfo(parcel);
        }

        public DisplayMetricsInfo[] newArray(int i) {
            return new DisplayMetricsInfo[i];
        }
    };
    private float density;
    private int densityDpi;
    private float scaledDensity;
    private int screenHeightDp;
    private int screenWidthDp;
    private float xdpi;

    public int describeContents() {
        return 0;
    }

    public DisplayMetricsInfo(float f, int i, float f2, float f3) {
        this.density = f;
        this.densityDpi = i;
        this.scaledDensity = f2;
        this.xdpi = f3;
    }

    public DisplayMetricsInfo(float f, int i, float f2, float f3, int i2, int i3) {
        this.density = f;
        this.densityDpi = i;
        this.scaledDensity = f2;
        this.xdpi = f3;
        this.screenWidthDp = i2;
        this.screenHeightDp = i3;
    }

    public float getDensity() {
        return this.density;
    }

    public void setDensity(float f) {
        this.density = f;
    }

    public int getDensityDpi() {
        return this.densityDpi;
    }

    public void setDensityDpi(int i) {
        this.densityDpi = i;
    }

    public float getScaledDensity() {
        return this.scaledDensity;
    }

    public void setScaledDensity(float f) {
        this.scaledDensity = f;
    }

    public float getXdpi() {
        return this.xdpi;
    }

    public void setXdpi(float f) {
        this.xdpi = f;
    }

    public int getScreenWidthDp() {
        return this.screenWidthDp;
    }

    public void setScreenWidthDp(int i) {
        this.screenWidthDp = i;
    }

    public int getScreenHeightDp() {
        return this.screenHeightDp;
    }

    public void setScreenHeightDp(int i) {
        this.screenHeightDp = i;
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.density);
        parcel.writeInt(this.densityDpi);
        parcel.writeFloat(this.scaledDensity);
        parcel.writeFloat(this.xdpi);
        parcel.writeInt(this.screenWidthDp);
        parcel.writeInt(this.screenHeightDp);
    }

    protected DisplayMetricsInfo(Parcel parcel) {
        this.density = parcel.readFloat();
        this.densityDpi = parcel.readInt();
        this.scaledDensity = parcel.readFloat();
        this.xdpi = parcel.readFloat();
        this.screenWidthDp = parcel.readInt();
        this.screenHeightDp = parcel.readInt();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DisplayMetricsInfo{density=");
        stringBuilder.append(this.density);
        stringBuilder.append(", densityDpi=");
        stringBuilder.append(this.densityDpi);
        stringBuilder.append(", scaledDensity=");
        stringBuilder.append(this.scaledDensity);
        stringBuilder.append(", xdpi=");
        stringBuilder.append(this.xdpi);
        stringBuilder.append(", screenWidthDp=");
        stringBuilder.append(this.screenWidthDp);
        stringBuilder.append(", screenHeightDp=");
        stringBuilder.append(this.screenHeightDp);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
