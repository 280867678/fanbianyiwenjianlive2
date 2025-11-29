package androidx.core.p030os;

import android.os.Parcel;
import android.os.Parcelable;

@Deprecated
/* renamed from: androidx.core.os.l */
/* loaded from: classes.dex */
public final class ParcelableCompat {
    @Deprecated
    /* renamed from: a */
    public static <T> Parcelable.Creator<T> m35487a(ParcelableCompatCreatorCallbacks<T> mVar) {
        return new C0420a(mVar);
    }

    /* compiled from: ParcelableCompat.java */
    /* renamed from: androidx.core.os.l$a */
    /* loaded from: classes.dex */
    static class C0420a<T> implements Parcelable.ClassLoaderCreator<T> {

        /* renamed from: a */
        private final ParcelableCompatCreatorCallbacks<T> f3557a;

        C0420a(ParcelableCompatCreatorCallbacks<T> mVar) {
            this.f3557a = mVar;
        }

        @Override // android.os.Parcelable.Creator
        public T createFromParcel(Parcel parcel) {
            return this.f3557a.mo3966a(parcel, null);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        public T createFromParcel(Parcel parcel, ClassLoader classLoader) {
            return this.f3557a.mo3966a(parcel, classLoader);
        }

        @Override // android.os.Parcelable.Creator
        public T[] newArray(int i) {
            return this.f3557a.mo3967a(i);
        }
    }

    private ParcelableCompat() {
    }
}
