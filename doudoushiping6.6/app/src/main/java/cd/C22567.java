package cd;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.p019v4.view.AbsSavedState;

/* renamed from: cd.̖̙̖̗̗̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22567 extends AbsSavedState {
    public static final Parcelable.Creator<C22567> CREATOR = new C22566();

    /* renamed from: ̖̖̖̙̙̗̗  reason: not valid java name and contains not printable characters */
    public int f68427;

    /* renamed from: ̙̖̖̙̙̖̖  reason: not valid java name and contains not printable characters */
    public boolean f68428;

    public C22567(Parcel parcel) {
        this(parcel, null);
    }

    public C22567(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f68427 = parcel.readInt();
        this.f68428 = parcel.readInt() != 0;
    }

    public C22567(Parcelable parcelable) {
        super(parcelable);
    }

    @Override // android.support.p019v4.view.AbsSavedState, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.f68427);
        parcel.writeInt(this.f68428 ? 1 : 0);
    }
}
