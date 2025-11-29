package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
@SuppressLint({"BanParcelableUsage"})
/* renamed from: androidx.fragment.app.l */
/* loaded from: classes.dex */
public final class C0569l implements Parcelable {
    public static final Parcelable.Creator<C0569l> CREATOR = new C0570a();

    /* renamed from: a */
    ArrayList<C0573n> f3140a;

    /* renamed from: b */
    ArrayList<String> f3141b;

    /* renamed from: c */
    C0541b[] f3142c;

    /* renamed from: d */
    int f3143d;

    /* renamed from: e */
    String f3144e;

    /* renamed from: androidx.fragment.app.l$a */
    /* loaded from: classes.dex */
    static class C0570a implements Parcelable.Creator<C0569l> {
        C0570a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C0569l createFromParcel(Parcel parcel) {
            return new C0569l(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C0569l[] newArray(int i) {
            return new C0569l[i];
        }
    }

    public C0569l() {
        this.f3144e = null;
    }

    public C0569l(Parcel parcel) {
        this.f3144e = null;
        this.f3140a = parcel.createTypedArrayList(C0573n.CREATOR);
        this.f3141b = parcel.createStringArrayList();
        this.f3142c = (C0541b[]) parcel.createTypedArray(C0541b.CREATOR);
        this.f3143d = parcel.readInt();
        this.f3144e = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.f3140a);
        parcel.writeStringList(this.f3141b);
        parcel.writeTypedArray(this.f3142c, i);
        parcel.writeInt(this.f3143d);
        parcel.writeString(this.f3144e);
    }
}
