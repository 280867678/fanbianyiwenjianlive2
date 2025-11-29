package p006b.p042i.p043a;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: b.i.a.a */
/* loaded from: classes.dex */
public abstract class AbstractC1171a implements Parcelable {

    /* renamed from: b */
    private final Parcelable f5819b;

    /* renamed from: a */
    public static final AbstractC1171a f5818a = new C1172a();
    public static final Parcelable.Creator<AbstractC1171a> CREATOR = new C1173b();

    /* renamed from: b.i.a.a$a */
    /* loaded from: classes.dex */
    static class C1172a extends AbstractC1171a {
        C1172a() {
            super((C1172a) null);
        }
    }

    /* renamed from: b.i.a.a$b */
    /* loaded from: classes.dex */
    static class C1173b implements Parcelable.ClassLoaderCreator<AbstractC1171a> {
        C1173b() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public AbstractC1171a createFromParcel(Parcel parcel) {
            return createFromParcel(parcel, null);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        /* renamed from: b */
        public AbstractC1171a createFromParcel(Parcel parcel, ClassLoader classLoader) {
            if (parcel.readParcelable(classLoader) == null) {
                return AbstractC1171a.f5818a;
            }
            throw new IllegalStateException("superState must be null");
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: c */
        public AbstractC1171a[] newArray(int i) {
            return new AbstractC1171a[i];
        }
    }

    private AbstractC1171a() {
        this.f5819b = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC1171a(Parcel parcel, ClassLoader classLoader) {
        Parcelable readParcelable = parcel.readParcelable(classLoader);
        this.f5819b = readParcelable == null ? f5818a : readParcelable;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC1171a(Parcelable parcelable) {
        if (parcelable != null) {
            this.f5819b = parcelable == f5818a ? null : parcelable;
            return;
        }
        throw new IllegalArgumentException("superState must not be null");
    }

    /* synthetic */ AbstractC1171a(C1172a c1172a) {
        this();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: l */
    public final Parcelable m21450l() {
        return this.f5819b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f5819b, i);
    }
}
