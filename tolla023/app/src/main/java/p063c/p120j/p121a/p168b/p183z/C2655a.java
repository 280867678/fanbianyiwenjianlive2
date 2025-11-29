package p063c.p120j.p121a.p168b.p183z;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p006b.p020d.C0947g;
import p006b.p042i.p043a.AbstractC1179a;

/* renamed from: c.j.a.b.z.a */
/* loaded from: classes.dex */
public class C2655a extends AbstractC1179a {
    public static final Parcelable.Creator<C2655a> CREATOR = new C2656a();

    /* renamed from: c */
    public final C0947g<String, Bundle> f12007c;

    /* renamed from: c.j.a.b.z.a$a */
    /* loaded from: classes.dex */
    static class C2656a implements Parcelable.ClassLoaderCreator<C2655a> {
        C2656a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2655a createFromParcel(Parcel parcel) {
            return new C2655a(parcel, null, null);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        /* renamed from: b */
        public C2655a createFromParcel(Parcel parcel, ClassLoader classLoader) {
            return new C2655a(parcel, classLoader, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: c */
        public C2655a[] newArray(int i) {
            return new C2655a[i];
        }
    }

    private C2655a(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        int readInt = parcel.readInt();
        String[] strArr = new String[readInt];
        parcel.readStringArray(strArr);
        Bundle[] bundleArr = new Bundle[readInt];
        parcel.readTypedArray(bundleArr, Bundle.CREATOR);
        this.f12007c = new C0947g<>(readInt);
        for (int i = 0; i < readInt; i++) {
            this.f12007c.put(strArr[i], bundleArr[i]);
        }
    }

    /* synthetic */ C2655a(Parcel parcel, ClassLoader classLoader, C2656a c2656a) {
        this(parcel, classLoader);
    }

    public C2655a(Parcelable parcelable) {
        super(parcelable);
        this.f12007c = new C0947g<>();
    }

    public String toString() {
        return "ExtendableSavedState{" + Integer.toHexString(System.identityHashCode(this)) + " states=" + this.f12007c + "}";
    }

    @Override // p006b.p042i.p043a.AbstractC1179a, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        int size = this.f12007c.size();
        parcel.writeInt(size);
        String[] strArr = new String[size];
        Bundle[] bundleArr = new Bundle[size];
        for (int i2 = 0; i2 < size; i2++) {
            strArr[i2] = this.f12007c.m23573i(i2);
            bundleArr[i2] = this.f12007c.m23572m(i2);
        }
        parcel.writeStringArray(strArr);
        parcel.writeTypedArray(bundleArr, 0);
    }
}
