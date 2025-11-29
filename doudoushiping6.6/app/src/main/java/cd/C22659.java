package cd;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.p019v4.view.AbsSavedState;
import android.util.SparseArray;

/* renamed from: cd.̖̙̙̙̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22659 extends AbsSavedState {
    public static final Parcelable.Creator<C22659> CREATOR = new C22655();

    /* renamed from: ̙̖̙̙̙̗  reason: not valid java name and contains not printable characters */
    public SparseArray<Parcelable> f68564;

    public C22659(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        int readInt = parcel.readInt();
        int[] iArr = new int[readInt];
        parcel.readIntArray(iArr);
        Parcelable[] readParcelableArray = parcel.readParcelableArray(classLoader);
        this.f68564 = new SparseArray<>(readInt);
        for (int i = 0; i < readInt; i++) {
            this.f68564.append(iArr[i], readParcelableArray[i]);
        }
    }

    public C22659(Parcelable parcelable) {
        super(parcelable);
    }

    @Override // android.support.p019v4.view.AbsSavedState, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        SparseArray<Parcelable> sparseArray = this.f68564;
        int size = sparseArray != null ? sparseArray.size() : 0;
        parcel.writeInt(size);
        int[] iArr = new int[size];
        Parcelable[] parcelableArr = new Parcelable[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = this.f68564.keyAt(i2);
            parcelableArr[i2] = this.f68564.valueAt(i2);
        }
        parcel.writeIntArray(iArr);
        parcel.writeParcelableArray(parcelableArr, i);
    }
}
