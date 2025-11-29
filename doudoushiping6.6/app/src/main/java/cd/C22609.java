package cd;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.p019v4.view.AbsSavedState;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̖̙̗̗̙̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22609 extends AbsSavedState {
    public static final Parcelable.Creator<C22609> CREATOR = new C22608();

    /* renamed from: ̙̙̖̖̙̙̖  reason: not valid java name and contains not printable characters */
    public boolean f68476;

    public C22609(Parcelable parcelable) {
        super(parcelable);
    }

    public C22609(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f68476 = ((Boolean) parcel.readValue(null)).booleanValue();
    }

    @Override // android.support.p019v4.view.AbsSavedState, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeValue(Boolean.valueOf(this.f68476));
    }

    public String toString() {
        return CryptoBox.decrypt("727CEC67F08597F4910AB1F8B4CDA572AC8B3C3E27E09299") + Integer.toHexString(System.identityHashCode(this)) + CryptoBox.decrypt("79325A772C8D4C9F8F288D97507B47CF") + this.f68476 + CryptoBox.decrypt("9526579BD975846F");
    }
}
