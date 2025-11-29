package tencent.p090c7;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import tencent.p186f7.C1883i;
import tencent.p217g7.AbstractC2140a;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.c7.c */
/* loaded from: classes.dex */
public class C1256c extends AbstractC2140a {
    public static final Parcelable.Creator<C1256c> CREATOR = new C1262i();

    /* renamed from: a */
    public final String f6599a;
    @Deprecated

    /* renamed from: b */
    public final int f6600b;

    /* renamed from: c */
    public final long f6601c;

    public C1256c(String str, int i, long j) {
        this.f6599a = str;
        this.f6600b = i;
        this.f6601c = j;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1256c) {
            C1256c cVar = (C1256c) obj;
            String str = this.f6599a;
            if (((str != null && str.equals(cVar.f6599a)) || (this.f6599a == null && cVar.f6599a == null)) && m9500w() == cVar.m9500w()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f6599a, Long.valueOf(m9500w())});
    }

    public final String toString() {
        C1883i iVar = new C1883i(this);
        iVar.m8668a("name", this.f6599a);
        iVar.m8668a("version", Long.valueOf(m9500w()));
        return iVar.toString();
    }

    /* renamed from: w */
    public long m9500w() {
        long j = this.f6601c;
        return j == -1 ? this.f6600b : j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r0 = C5817h0.m2425r0(parcel, 20293);
        C5817h0.m2432o0(parcel, 1, this.f6599a, false);
        int i2 = this.f6600b;
        parcel.writeInt(262146);
        parcel.writeInt(i2);
        long w = m9500w();
        parcel.writeInt(524291);
        parcel.writeLong(w);
        C5817h0.m2508J0(parcel, r0);
    }
}
