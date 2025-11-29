package b.b.a.a.z;

import a.e.h;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class a extends a.j.a.a {
    public static final Parcelable.Creator<a> CREATOR = new C0048a();

    /* renamed from: d  reason: collision with root package name */
    public final h<String, Bundle> f2411d;

    /* renamed from: b.b.a.a.z.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0048a implements Parcelable.ClassLoaderCreator<a> {
        @Override // android.os.Parcelable.Creator
        public Object createFromParcel(Parcel parcel) {
            return new a(parcel, null, null);
        }

        @Override // android.os.Parcelable.Creator
        public Object[] newArray(int i) {
            return new a[i];
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        public a createFromParcel(Parcel parcel, ClassLoader classLoader) {
            return new a(parcel, classLoader, null);
        }
    }

    public a(Parcel parcel, ClassLoader classLoader, C0048a aVar) {
        super(parcel, classLoader);
        int readInt = parcel.readInt();
        String[] strArr = new String[readInt];
        parcel.readStringArray(strArr);
        Bundle[] bundleArr = new Bundle[readInt];
        parcel.readTypedArray(bundleArr, Bundle.CREATOR);
        this.f2411d = new h<>(readInt);
        for (int i = 0; i < readInt; i++) {
            this.f2411d.put(strArr[i], bundleArr[i]);
        }
    }

    public String toString() {
        StringBuilder i = b.a.a.a.a.i("ExtendableSavedState{");
        i.append(Integer.toHexString(System.identityHashCode(this)));
        i.append(" states=");
        i.append(this.f2411d);
        i.append("}");
        return i.toString();
    }

    @Override // a.j.a.a, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f980b, i);
        int i2 = this.f2411d.f601d;
        parcel.writeInt(i2);
        String[] strArr = new String[i2];
        Bundle[] bundleArr = new Bundle[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            strArr[i3] = this.f2411d.h(i3);
            bundleArr[i3] = this.f2411d.k(i3);
        }
        parcel.writeStringArray(strArr);
        parcel.writeTypedArray(bundleArr, 0);
    }
}
