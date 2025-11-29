package tencent.p209g;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import tencent.p583s1.outline;

@SuppressLint({"BanParcelableUsage"})
/* renamed from: tencent.g.a */
/* loaded from: classes.dex */
public final class ActivityResult implements Parcelable {
    public static final Parcelable.Creator<ActivityResult> CREATOR = new C2063a();

    /* renamed from: a */
    public final int f9466a;

    /* renamed from: b */
    public final Intent f9467b;

    /* compiled from: ActivityResult.java */
    /* renamed from: tencent.g.a$a */
    /* loaded from: classes.dex */
    public class C2063a implements Parcelable.Creator<ActivityResult> {
        @Override // android.os.Parcelable.Creator
        public ActivityResult createFromParcel(Parcel parcel) {
            return new ActivityResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public ActivityResult[] newArray(int i) {
            return new ActivityResult[i];
        }
    }

    public ActivityResult(int i, Intent intent) {
        this.f9466a = i;
        this.f9467b = intent;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        String str;
        StringBuilder T = outline.m3646T("ActivityResult{resultCode=");
        int i = this.f9466a;
        if (i != -1) {
            str = i != 0 ? String.valueOf(i) : "RESULT_CANCELED";
        } else {
            str = "RESULT_OK";
        }
        T.append(str);
        T.append(", data=");
        T.append(this.f9467b);
        T.append('}');
        return T.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f9466a);
        parcel.writeInt(this.f9467b == null ? 0 : 1);
        Intent intent = this.f9467b;
        if (intent != null) {
            intent.writeToParcel(parcel, i);
        }
    }

    public ActivityResult(Parcel parcel) {
        this.f9466a = parcel.readInt();
        this.f9467b = parcel.readInt() == 0 ? null : (Intent) Intent.CREATOR.createFromParcel(parcel);
    }
}
