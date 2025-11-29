package cn.jiguang.common.app.entity;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;

/* loaded from: classes.dex */
public class ControlGroup implements Parcelable {
    public static final Parcelable.Creator<ControlGroup> CREATOR = new Parcelable.Creator<ControlGroup>() { // from class: cn.jiguang.common.app.entity.ControlGroup.1
        /* renamed from: a */
        public ControlGroup createFromParcel(Parcel parcel) {
            return new ControlGroup(parcel);
        }

        /* renamed from: a */
        public ControlGroup[] newArray(int i) {
            return new ControlGroup[i];
        }
    };

    /* renamed from: a */
    public final int f6008a;

    /* renamed from: b */
    public final String f6009b;

    /* renamed from: c */
    public final String f6010c;

    protected ControlGroup(Parcel parcel) {
        this.f6008a = parcel.readInt();
        this.f6009b = parcel.readString();
        this.f6010c = parcel.readString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public ControlGroup(String str) {
        String[] split = str.split(":");
        this.f6008a = Integer.parseInt(split[0]);
        this.f6009b = split[1];
        this.f6010c = split[2];
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return String.format(Locale.ENGLISH, "%d:%s:%s", Integer.valueOf(this.f6008a), this.f6009b, this.f6010c);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f6008a);
        parcel.writeString(this.f6009b);
        parcel.writeString(this.f6010c);
    }
}
