package tencent.p556r5;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;
import tencent.p525q5.Metadata;

/* renamed from: tencent.r5.a */
/* loaded from: classes.dex */
public final class AppInfoTable implements Metadata.AbstractC4477b {
    public static final Parcelable.Creator<AppInfoTable> CREATOR = new C4759a();

    /* renamed from: a */
    public final int f18558a;

    /* renamed from: b */
    public final String f18559b;

    /* compiled from: AppInfoTable.java */
    /* renamed from: tencent.r5.a$a */
    /* loaded from: classes.dex */
    public class C4759a implements Parcelable.Creator<AppInfoTable> {
        @Override // android.os.Parcelable.Creator
        public AppInfoTable createFromParcel(Parcel parcel) {
            String readString = parcel.readString();
            Objects.requireNonNull(readString);
            return new AppInfoTable(parcel.readInt(), readString);
        }

        @Override // android.os.Parcelable.Creator
        public AppInfoTable[] newArray(int i) {
            return new AppInfoTable[i];
        }
    }

    public AppInfoTable(int i, String str) {
        this.f18558a = i;
        this.f18559b = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        int i = this.f18558a;
        String str = this.f18559b;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 33);
        sb.append("Ait(controlCode=");
        sb.append(i);
        sb.append(",url=");
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f18559b);
        parcel.writeInt(this.f18558a);
    }
}
