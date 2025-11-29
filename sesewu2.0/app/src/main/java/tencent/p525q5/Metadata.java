package tencent.p525q5;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.List;
import tencent.p679v4.Format;
import tencent.p679v4.MediaMetadata;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.q5.a */
/* loaded from: classes.dex */
public final class Metadata implements Parcelable {
    public static final Parcelable.Creator<Metadata> CREATOR = new C4476a();

    /* renamed from: a */
    public final AbstractC4477b[] f17734a;

    /* compiled from: Metadata.java */
    /* renamed from: tencent.q5.a$a */
    /* loaded from: classes.dex */
    public class C4476a implements Parcelable.Creator<Metadata> {
        @Override // android.os.Parcelable.Creator
        public Metadata createFromParcel(Parcel parcel) {
            return new Metadata(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public Metadata[] newArray(int i) {
            return new Metadata[i];
        }
    }

    /* compiled from: Metadata.java */
    /* renamed from: tencent.q5.a$b */
    /* loaded from: classes.dex */
    public interface AbstractC4477b extends Parcelable {
        /* renamed from: f */
        default void mo2532f(MediaMetadata.C5728b bVar) {
        }

        /* renamed from: m */
        default Format mo3585m() {
            return null;
        }

        /* renamed from: r */
        default byte[] mo3584r() {
            return null;
        }
    }

    public Metadata(AbstractC4477b... bVarArr) {
        this.f17734a = bVarArr;
    }

    /* renamed from: a */
    public Metadata m4720a(AbstractC4477b... bVarArr) {
        if (bVarArr.length == 0) {
            return this;
        }
        AbstractC4477b[] bVarArr2 = this.f17734a;
        int i = C6958m0.f26345a;
        Object[] copyOf = Arrays.copyOf(bVarArr2, bVarArr2.length + bVarArr.length);
        System.arraycopy(bVarArr, 0, copyOf, bVarArr2.length, bVarArr.length);
        return new Metadata((AbstractC4477b[]) copyOf);
    }

    /* renamed from: b */
    public Metadata m4719b(Metadata aVar) {
        return aVar == null ? this : m4720a(aVar.f17734a);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Metadata.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f17734a, ((Metadata) obj).f17734a);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f17734a);
    }

    public String toString() {
        String valueOf = String.valueOf(Arrays.toString(this.f17734a));
        return valueOf.length() != 0 ? "entries=".concat(valueOf) : new String("entries=");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f17734a.length);
        for (AbstractC4477b bVar : this.f17734a) {
            parcel.writeParcelable(bVar, 0);
        }
    }

    public Metadata(List<? extends AbstractC4477b> list) {
        this.f17734a = (AbstractC4477b[]) list.toArray(new AbstractC4477b[0]);
    }

    public Metadata(Parcel parcel) {
        this.f17734a = new AbstractC4477b[parcel.readInt()];
        int i = 0;
        while (true) {
            AbstractC4477b[] bVarArr = this.f17734a;
            if (i < bVarArr.length) {
                bVarArr[i] = (AbstractC4477b) parcel.readParcelable(AbstractC4477b.class.getClassLoader());
                i++;
            } else {
                return;
            }
        }
    }
}
