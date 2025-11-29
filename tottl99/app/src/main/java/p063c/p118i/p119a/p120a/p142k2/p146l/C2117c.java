package p063c.p118i.p119a.p120a.p142k2.p146l;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p142k2.C2092a;
import p063c.p118i.p119a.p120a.p142k2.C2095b;
import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* renamed from: c.i.a.a.k2.l.c */
/* loaded from: classes.dex */
public final class C2117c implements C2092a.AbstractC2094b {
    public static final Parcelable.Creator<C2117c> CREATOR = new C2118a();

    /* renamed from: a */
    public final byte[] f9247a;

    /* renamed from: b */
    public final String f9248b;

    /* renamed from: c */
    public final String f9249c;

    /* renamed from: c.i.a.a.k2.l.c$a */
    /* loaded from: classes.dex */
    class C2118a implements Parcelable.Creator<C2117c> {
        C2118a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2117c createFromParcel(Parcel parcel) {
            return new C2117c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2117c[] newArray(int i) {
            return new C2117c[i];
        }
    }

    C2117c(Parcel parcel) {
        this.f9247a = (byte[]) C2427f.m11766e(parcel.createByteArray());
        this.f9248b = parcel.readString();
        this.f9249c = parcel.readString();
    }

    public C2117c(byte[] bArr, String str, String str2) {
        this.f9247a = bArr;
        this.f9248b = str;
        this.f9249c = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C2117c.class == obj.getClass()) {
            return Arrays.equals(this.f9247a, ((C2117c) obj).f9247a);
        }
        return false;
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.C2092a.AbstractC2094b
    /* renamed from: f */
    public /* synthetic */ C2503v0 mo7981f() {
        return C2095b.m10204b(this);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f9247a);
    }

    public String toString() {
        return String.format("ICY: title=\"%s\", url=\"%s\", rawMetadata.length=\"%s\"", this.f9248b, this.f9249c, Integer.valueOf(this.f9247a.length));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByteArray(this.f9247a);
        parcel.writeString(this.f9248b);
        parcel.writeString(this.f9249c);
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.C2092a.AbstractC2094b
    /* renamed from: z */
    public /* synthetic */ byte[] mo7982z() {
        return C2095b.m10203a(this);
    }
}
