package p006b.p042i.p043a;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: b.i.a.a */
/* loaded from: classes.dex */
public abstract class AbstractC1153a implements Parcelable {

    /* renamed from: b */
    private final Parcelable f5813b;

    /* renamed from: a */
    public static final AbstractC1153a f5812a = new C1154a();
    public static final Parcelable.Creator<AbstractC1153a> CREATOR = new C1155b();

    /* renamed from: b.i.a.a$a */
    /* loaded from: classes.dex */
    static class C1154a extends AbstractC1153a {
        C1154a() {
            super((C1154a) null);
        }
    }

    /* renamed from: b.i.a.a$b */
    /* loaded from: classes.dex */
    static class C1155b implements Parcelable.ClassLoaderCreator<AbstractC1153a> {
        C1155b() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public AbstractC1153a createFromParcel(Parcel parcel) {
            return createFromParcel(parcel, null);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        /* renamed from: b */
        public AbstractC1153a createFromParcel(Parcel parcel, ClassLoader classLoader) {
            if (parcel.readParcelable(classLoader) == null) {
                return AbstractC1153a.f5812a;
            }
            throw new IllegalStateException("superState must be null");
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: c */
        public AbstractC1153a[] newArray(int i) {
            return new AbstractC1153a[i];
        }
    }

    private AbstractC1153a() {
        this.f5813b = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC1153a(Parcel parcel, ClassLoader classLoader) {
        Parcelable readParcelable = parcel.readParcelable(classLoader);
        this.f5813b = readParcelable == null ? f5812a : readParcelable;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC1153a(Parcelable parcelable) {
        if (parcelable != null) {
            this.f5813b = parcelable == f5812a ? null : parcelable;
            return;
        }
        throw new IllegalArgumentException("superState must not be null");
    }

    /* synthetic */ AbstractC1153a(C1154a c1154a) {
        this();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: l */
    public final Parcelable mo6138l() {
        return this.f5813b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f5813b, i);
    }
}
