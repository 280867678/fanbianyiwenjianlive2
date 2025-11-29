package p006b.p042i.p043a;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: b.i.a.a */
/* loaded from: classes.dex */
public abstract class AbstractC1179a implements Parcelable {

    /* renamed from: b */
    private final Parcelable f5804b;

    /* renamed from: a */
    public static final AbstractC1179a f5803a = new C1180a();
    public static final Parcelable.Creator<AbstractC1179a> CREATOR = new C1181b();

    /* renamed from: b.i.a.a$a */
    /* loaded from: classes.dex */
    static class C1180a extends AbstractC1179a {
        C1180a() {
            super((C1180a) null);
        }
    }

    /* renamed from: b.i.a.a$b */
    /* loaded from: classes.dex */
    static class C1181b implements Parcelable.ClassLoaderCreator<AbstractC1179a> {
        C1181b() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public AbstractC1179a createFromParcel(Parcel parcel) {
            return createFromParcel(parcel, null);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        /* renamed from: b */
        public AbstractC1179a createFromParcel(Parcel parcel, ClassLoader classLoader) {
            if (parcel.readParcelable(classLoader) == null) {
                return AbstractC1179a.f5803a;
            }
            throw new IllegalStateException("superState must be null");
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: c */
        public AbstractC1179a[] newArray(int i) {
            return new AbstractC1179a[i];
        }
    }

    private AbstractC1179a() {
        this.f5804b = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC1179a(Parcel parcel, ClassLoader classLoader) {
        Parcelable readParcelable = parcel.readParcelable(classLoader);
        this.f5804b = readParcelable == null ? f5803a : readParcelable;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC1179a(Parcelable parcelable) {
        if (parcelable != null) {
            this.f5804b = parcelable == f5803a ? null : parcelable;
            return;
        }
        throw new IllegalArgumentException("superState must not be null");
    }

    /* synthetic */ AbstractC1179a(C1180a c1180a) {
        this();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: n */
    public final Parcelable m22495n() {
        return this.f5804b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f5804b, i);
    }
}
