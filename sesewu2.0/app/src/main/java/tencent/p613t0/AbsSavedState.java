package tencent.p613t0;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: tencent.t0.a */
/* loaded from: classes.dex */
public abstract class AbsSavedState implements Parcelable {

    /* renamed from: a */
    public final Parcelable f20428a;

    /* renamed from: b */
    public static final AbsSavedState f20427b = new C5384a();
    public static final Parcelable.Creator<AbsSavedState> CREATOR = new C5385b();

    /* compiled from: AbsSavedState.java */
    /* renamed from: tencent.t0.a$a */
    /* loaded from: classes.dex */
    public static class C5384a extends AbsSavedState {
        public C5384a() {
            super((C5384a) null);
        }
    }

    public AbsSavedState(C5384a aVar) {
        this.f20428a = null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f20428a, i);
    }

    /* compiled from: AbsSavedState.java */
    /* renamed from: tencent.t0.a$b */
    /* loaded from: classes.dex */
    public static class C5385b implements Parcelable.ClassLoaderCreator<AbsSavedState> {
        @Override // android.os.Parcelable.Creator
        public Object createFromParcel(Parcel parcel) {
            if (parcel.readParcelable(null) == null) {
                return AbsSavedState.f20427b;
            }
            throw new IllegalStateException("superState must be null");
        }

        @Override // android.os.Parcelable.Creator
        public Object[] newArray(int i) {
            return new AbsSavedState[i];
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        public AbsSavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
            if (parcel.readParcelable(classLoader) == null) {
                return AbsSavedState.f20427b;
            }
            throw new IllegalStateException("superState must be null");
        }
    }

    public AbsSavedState(Parcelable parcelable) {
        if (parcelable != null) {
            this.f20428a = parcelable == f20427b ? null : parcelable;
            return;
        }
        throw new IllegalArgumentException("superState must not be null");
    }

    public AbsSavedState(Parcel parcel, ClassLoader classLoader) {
        Parcelable readParcelable = parcel.readParcelable(classLoader);
        this.f20428a = readParcelable == null ? f20427b : readParcelable;
    }
}
