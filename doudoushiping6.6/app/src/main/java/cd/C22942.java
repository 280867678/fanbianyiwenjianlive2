package cd;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: cd.̗̙̖̙̙̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22942 implements Parcelable {
    public static final Parcelable.Creator<C22942> CREATOR = new C22941();
    boolean isOpen;

    /* renamed from: ̖̗̗̖̗̗  reason: not valid java name and contains not printable characters */
    int f69621;

    /* renamed from: ̖̗̗̗̗̗  reason: not valid java name and contains not printable characters */
    Bundle f69622;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f69621);
        parcel.writeInt(this.isOpen ? 1 : 0);
        if (this.isOpen) {
            parcel.writeBundle(this.f69622);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̖ */
    public static C22942 m68774(Parcel parcel, ClassLoader classLoader) {
        C22942 r0 = new C22942();
        r0.f69621 = parcel.readInt();
        boolean z = true;
        if (parcel.readInt() != 1) {
            z = false;
        }
        r0.isOpen = z;
        if (r0.isOpen) {
            r0.f69622 = parcel.readBundle(classLoader);
        }
        return r0;
    }
}
