package tencent.p209g;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;

@SuppressLint({"BanParcelableUsage"})
/* renamed from: tencent.g.f */
/* loaded from: classes.dex */
public final class IntentSenderRequest implements Parcelable {
    public static final Parcelable.Creator<IntentSenderRequest> CREATOR = new C2067a();

    /* renamed from: a */
    public final IntentSender f9481a;

    /* renamed from: b */
    public final Intent f9482b;

    /* renamed from: c */
    public final int f9483c;

    /* renamed from: d */
    public final int f9484d;

    /* compiled from: IntentSenderRequest.java */
    /* renamed from: tencent.g.f$a */
    /* loaded from: classes.dex */
    public class C2067a implements Parcelable.Creator<IntentSenderRequest> {
        @Override // android.os.Parcelable.Creator
        public IntentSenderRequest createFromParcel(Parcel parcel) {
            return new IntentSenderRequest(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public IntentSenderRequest[] newArray(int i) {
            return new IntentSenderRequest[i];
        }
    }

    public IntentSenderRequest(IntentSender intentSender, Intent intent, int i, int i2) {
        this.f9481a = intentSender;
        this.f9482b = intent;
        this.f9483c = i;
        this.f9484d = i2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f9481a, i);
        parcel.writeParcelable(this.f9482b, i);
        parcel.writeInt(this.f9483c);
        parcel.writeInt(this.f9484d);
    }

    public IntentSenderRequest(Parcel parcel) {
        this.f9481a = (IntentSender) parcel.readParcelable(IntentSender.class.getClassLoader());
        this.f9482b = (Intent) parcel.readParcelable(Intent.class.getClassLoader());
        this.f9483c = parcel.readInt();
        this.f9484d = parcel.readInt();
    }
}
