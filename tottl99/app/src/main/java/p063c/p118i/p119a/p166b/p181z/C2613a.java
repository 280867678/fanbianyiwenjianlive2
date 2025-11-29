package p063c.p118i.p119a.p166b.p181z;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p006b.p020d.C0921g;
import p006b.p042i.p043a.AbstractC1153a;

/* renamed from: c.i.a.b.z.a */
/* loaded from: classes.dex */
public class C2613a extends AbstractC1153a {
    public static final Parcelable.Creator<C2613a> CREATOR = new C2614a();

    /* renamed from: c */
    public final C0921g<String, Bundle> f11973c;

    /* renamed from: c.i.a.b.z.a$a */
    /* loaded from: classes.dex */
    static class C2614a implements Parcelable.ClassLoaderCreator<C2613a> {
        C2614a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2613a createFromParcel(Parcel parcel) {
            return new C2613a(parcel, null, null);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        /* renamed from: b */
        public C2613a createFromParcel(Parcel parcel, ClassLoader classLoader) {
            return new C2613a(parcel, classLoader, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: c */
        public C2613a[] newArray(int i) {
            return new C2613a[i];
        }
    }

    private C2613a(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        int readInt = parcel.readInt();
        String[] strArr = new String[readInt];
        parcel.readStringArray(strArr);
        Bundle[] bundleArr = new Bundle[readInt];
        parcel.readTypedArray(bundleArr, Bundle.CREATOR);
        this.f11973c = new C0921g<>(readInt);
        for (int i = 0; i < readInt; i++) {
            this.f11973c.put(strArr[i], bundleArr[i]);
        }
    }

    /* synthetic */ C2613a(Parcel parcel, ClassLoader classLoader, C2614a c2614a) {
        this(parcel, classLoader);
    }

    public C2613a(Parcelable parcelable) {
        super(parcelable);
        this.f11973c = new C0921g<>();
    }

    public String toString() {
        return "ExtendableSavedState{" + Integer.toHexString(System.identityHashCode(this)) + " states=" + this.f11973c + "}";
    }

    @Override // p006b.p042i.p043a.AbstractC1153a, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        int size = this.f11973c.size();
        parcel.writeInt(size);
        String[] strArr = new String[size];
        Bundle[] bundleArr = new Bundle[size];
        for (int i2 = 0; i2 < size; i2++) {
            strArr[i2] = this.f11973c.mo5384i(i2);
            bundleArr[i2] = this.f11973c.mo5389m(i2);
        }
        parcel.writeStringArray(strArr);
        parcel.writeTypedArray(bundleArr, 0);
    }
}
