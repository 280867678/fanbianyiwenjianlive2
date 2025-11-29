package android.support.p025v4.p029c;

import android.os.Parcel;
import android.os.Parcelable;

@Deprecated
/* renamed from: android.support.v4.c.e */
/* loaded from: classes.dex */
public final class ParcelableCompat {
    @Deprecated
    /* renamed from: a */
    public static <T> Parcelable.Creator<T> m24477a(ParcelableCompatCreatorCallbacks<T> fVar) {
        return new C0304a(fVar);
    }

    /* compiled from: ParcelableCompat.java */
    /* renamed from: android.support.v4.c.e$a */
    /* loaded from: classes.dex */
    static class C0304a<T> implements Parcelable.ClassLoaderCreator<T> {

        /* renamed from: a */
        private final ParcelableCompatCreatorCallbacks<T> f1895a;

        C0304a(ParcelableCompatCreatorCallbacks<T> fVar) {
            this.f1895a = fVar;
        }

        @Override // android.os.Parcelable.Creator
        public T createFromParcel(Parcel parcel) {
            return this.f1895a.mo3353a(parcel, null);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        public T createFromParcel(Parcel parcel, ClassLoader classLoader) {
            return this.f1895a.mo3353a(parcel, classLoader);
        }

        @Override // android.os.Parcelable.Creator
        public T[] newArray(int i) {
            return this.f1895a.mo3354a(i);
        }
    }
}
