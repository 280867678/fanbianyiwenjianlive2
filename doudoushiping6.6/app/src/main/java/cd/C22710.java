package cd;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: cd.̗̖̗̖̗̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22710 implements Parcelable {
    public static final Parcelable.Creator<C22710> CREATOR = new C22716();

    /* renamed from: ̗̙̗̙̗̗̙  reason: not valid java name and contains not printable characters */
    public int f68745;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public C22710() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22710(Parcel parcel) {
        this.f68745 = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f68745);
    }
}
