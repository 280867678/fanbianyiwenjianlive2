package p063c.p118i.p119a.p120a.p142k2.p146l;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p142k2.C2110a;
import p063c.p118i.p119a.p120a.p142k2.C2113b;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* renamed from: c.i.a.a.k2.l.c */
/* loaded from: classes.dex */
public final class C2135c implements C2110a.AbstractC2112b {
    public static final Parcelable.Creator<C2135c> CREATOR = new C2136a();

    /* renamed from: a */
    public final byte[] f9253a;

    /* renamed from: b */
    public final String f9254b;

    /* renamed from: c */
    public final String f9255c;

    /* renamed from: c.i.a.a.k2.l.c$a */
    /* loaded from: classes.dex */
    class C2136a implements Parcelable.Creator<C2135c> {
        C2136a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2135c createFromParcel(Parcel parcel) {
            return new C2135c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2135c[] newArray(int i) {
            return new C2135c[i];
        }
    }

    C2135c(Parcel parcel) {
        this.f9253a = (byte[]) C2445f.m17560e(parcel.createByteArray());
        this.f9254b = parcel.readString();
        this.f9255c = parcel.readString();
    }

    public C2135c(byte[] bArr, String str, String str2) {
        this.f9253a = bArr;
        this.f9254b = str;
        this.f9255c = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C2135c.class == obj.getClass()) {
            return Arrays.equals(this.f9253a, ((C2135c) obj).f9253a);
        }
        return false;
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.C2110a.AbstractC2112b
    /* renamed from: f */
    public /* synthetic */ C2521v0 mo11870f() {
        return C2113b.m18633b(this);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f9253a);
    }

    public String toString() {
        return String.format("ICY: title=\"%s\", url=\"%s\", rawMetadata.length=\"%s\"", this.f9254b, this.f9255c, Integer.valueOf(this.f9253a.length));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByteArray(this.f9253a);
        parcel.writeString(this.f9254b);
        parcel.writeString(this.f9255c);
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.C2110a.AbstractC2112b
    /* renamed from: z */
    public /* synthetic */ byte[] mo11869z() {
        return C2113b.m18634a(this);
    }
}
