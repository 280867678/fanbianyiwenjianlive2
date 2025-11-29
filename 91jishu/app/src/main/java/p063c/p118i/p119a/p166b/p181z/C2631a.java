package p063c.p118i.p119a.p166b.p181z;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p006b.p020d.C0939g;
import p006b.p042i.p043a.AbstractC1171a;

/* renamed from: c.i.a.b.z.a */
/* loaded from: classes.dex */
public class C2631a extends AbstractC1171a {
    public static final Parcelable.Creator<C2631a> CREATOR = new C2632a();

    /* renamed from: c */
    public final C0939g<String, Bundle> f11979c;

    /* renamed from: c.i.a.b.z.a$a */
    /* loaded from: classes.dex */
    static class C2632a implements Parcelable.ClassLoaderCreator<C2631a> {
        C2632a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2631a createFromParcel(Parcel parcel) {
            return new C2631a(parcel, null, null);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        /* renamed from: b */
        public C2631a createFromParcel(Parcel parcel, ClassLoader classLoader) {
            return new C2631a(parcel, classLoader, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: c */
        public C2631a[] newArray(int i) {
            return new C2631a[i];
        }
    }

    private C2631a(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        int readInt = parcel.readInt();
        String[] strArr = new String[readInt];
        parcel.readStringArray(strArr);
        Bundle[] bundleArr = new Bundle[readInt];
        parcel.readTypedArray(bundleArr, Bundle.CREATOR);
        this.f11979c = new C0939g<>(readInt);
        for (int i = 0; i < readInt; i++) {
            this.f11979c.put(strArr[i], bundleArr[i]);
        }
    }

    /* synthetic */ C2631a(Parcel parcel, ClassLoader classLoader, C2632a c2632a) {
        this(parcel, classLoader);
    }

    public C2631a(Parcelable parcelable) {
        super(parcelable);
        this.f11979c = new C0939g<>();
    }

    public String toString() {
        return "ExtendableSavedState{" + Integer.toHexString(System.identityHashCode(this)) + " states=" + this.f11979c + "}";
    }

    @Override // p006b.p042i.p043a.AbstractC1171a, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        int size = this.f11979c.size();
        parcel.writeInt(size);
        String[] strArr = new String[size];
        Bundle[] bundleArr = new Bundle[size];
        for (int i2 = 0; i2 < size; i2++) {
            strArr[i2] = this.f11979c.m22528i(i2);
            bundleArr[i2] = this.f11979c.m22527m(i2);
        }
        parcel.writeStringArray(strArr);
        parcel.writeTypedArray(bundleArr, 0);
    }
}
