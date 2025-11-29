package b.b.a.a.n;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new C0042a();

    /* renamed from: b  reason: collision with root package name */
    public final o f2141b;

    /* renamed from: c  reason: collision with root package name */
    public final o f2142c;

    /* renamed from: d  reason: collision with root package name */
    public final o f2143d;

    /* renamed from: e  reason: collision with root package name */
    public final b f2144e;

    /* renamed from: f  reason: collision with root package name */
    public final int f2145f;

    /* renamed from: g  reason: collision with root package name */
    public final int f2146g;

    /* renamed from: b.b.a.a.n.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0042a implements Parcelable.Creator<a> {
        @Override // android.os.Parcelable.Creator
        public a createFromParcel(Parcel parcel) {
            return new a((o) parcel.readParcelable(o.class.getClassLoader()), (o) parcel.readParcelable(o.class.getClassLoader()), (o) parcel.readParcelable(o.class.getClassLoader()), (b) parcel.readParcelable(b.class.getClassLoader()), null);
        }

        @Override // android.os.Parcelable.Creator
        public a[] newArray(int i) {
            return new a[i];
        }
    }

    /* loaded from: classes.dex */
    public interface b extends Parcelable {
        boolean c(long j);
    }

    public a(o oVar, o oVar2, o oVar3, b bVar, C0042a aVar) {
        this.f2141b = oVar;
        this.f2142c = oVar2;
        this.f2143d = oVar3;
        this.f2144e = bVar;
        if (oVar.f2182b.compareTo(oVar3.f2182b) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        } else if (oVar3.f2182b.compareTo(oVar2.f2182b) <= 0) {
            this.f2146g = oVar.i(oVar2) + 1;
            this.f2145f = (oVar2.f2185e - oVar.f2185e) + 1;
        } else {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f2141b.equals(aVar.f2141b) && this.f2142c.equals(aVar.f2142c) && this.f2143d.equals(aVar.f2143d) && this.f2144e.equals(aVar.f2144e);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f2141b, this.f2142c, this.f2143d, this.f2144e});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f2141b, 0);
        parcel.writeParcelable(this.f2142c, 0);
        parcel.writeParcelable(this.f2143d, 0);
        parcel.writeParcelable(this.f2144e, 0);
    }
}
