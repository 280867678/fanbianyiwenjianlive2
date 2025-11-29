package androidx.core.p033os;

import android.os.Parcel;
import android.os.Parcelable;

@Deprecated
/* renamed from: androidx.core.os.l */
/* loaded from: classes.dex */
public final class ParcelableCompat {
    @Deprecated
    /* renamed from: a */
    public static <T> Parcelable.Creator<T> m39259a(ParcelableCompatCreatorCallbacks<T> mVar) {
        return new C0540a(mVar);
    }

    /* compiled from: ParcelableCompat.java */
    /* renamed from: androidx.core.os.l$a */
    /* loaded from: classes.dex */
    static class C0540a<T> implements Parcelable.ClassLoaderCreator<T> {

        /* renamed from: a */
        private final ParcelableCompatCreatorCallbacks<T> f4931a;

        C0540a(ParcelableCompatCreatorCallbacks<T> mVar) {
            this.f4931a = mVar;
        }

        @Override // android.os.Parcelable.Creator
        public T createFromParcel(Parcel parcel) {
            return this.f4931a.mo3970a(parcel, null);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        public T createFromParcel(Parcel parcel, ClassLoader classLoader) {
            return this.f4931a.mo3970a(parcel, classLoader);
        }

        @Override // android.os.Parcelable.Creator
        public T[] newArray(int i) {
            return this.f4931a.mo3971a(i);
        }
    }

    private ParcelableCompat() {
    }
}
