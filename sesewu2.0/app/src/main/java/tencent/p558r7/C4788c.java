package tencent.p558r7;

import android.os.Parcel;
import android.os.Parcelable;
import tencent.p217g7.AbstractC2140a;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.c */
/* loaded from: classes.dex */
public final class C4788c extends AbstractC2140a {
    public static final Parcelable.Creator<C4788c> CREATOR = new C4800d();

    /* renamed from: a */
    public String f18736a;

    /* renamed from: b */
    public String f18737b;

    /* renamed from: c */
    public C4895ka f18738c;

    /* renamed from: d */
    public long f18739d;

    /* renamed from: e */
    public boolean f18740e;

    /* renamed from: f */
    public String f18741f;

    /* renamed from: g */
    public final C5016v f18742g;

    /* renamed from: h */
    public long f18743h;

    /* renamed from: i */
    public C5016v f18744i;

    /* renamed from: j */
    public final long f18745j;

    /* renamed from: k */
    public final C5016v f18746k;

    public C4788c(C4788c cVar) {
        this.f18736a = cVar.f18736a;
        this.f18737b = cVar.f18737b;
        this.f18738c = cVar.f18738c;
        this.f18739d = cVar.f18739d;
        this.f18740e = cVar.f18740e;
        this.f18741f = cVar.f18741f;
        this.f18742g = cVar.f18742g;
        this.f18743h = cVar.f18743h;
        this.f18744i = cVar.f18744i;
        this.f18745j = cVar.f18745j;
        this.f18746k = cVar.f18746k;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r0 = C5817h0.m2425r0(parcel, 20293);
        C5817h0.m2432o0(parcel, 2, this.f18736a, false);
        C5817h0.m2432o0(parcel, 3, this.f18737b, false);
        C5817h0.m2435n0(parcel, 4, this.f18738c, i, false);
        long j = this.f18739d;
        parcel.writeInt(524293);
        parcel.writeLong(j);
        boolean z = this.f18740e;
        parcel.writeInt(262150);
        parcel.writeInt(z ? 1 : 0);
        C5817h0.m2432o0(parcel, 7, this.f18741f, false);
        C5817h0.m2435n0(parcel, 8, this.f18742g, i, false);
        long j2 = this.f18743h;
        parcel.writeInt(524297);
        parcel.writeLong(j2);
        C5817h0.m2435n0(parcel, 10, this.f18744i, i, false);
        long j3 = this.f18745j;
        parcel.writeInt(524299);
        parcel.writeLong(j3);
        C5817h0.m2435n0(parcel, 12, this.f18746k, i, false);
        C5817h0.m2508J0(parcel, r0);
    }

    public C4788c(String str, String str2, C4895ka kaVar, long j, boolean z, String str3, C5016v vVar, long j2, C5016v vVar2, long j3, C5016v vVar3) {
        this.f18736a = str;
        this.f18737b = str2;
        this.f18738c = kaVar;
        this.f18739d = j;
        this.f18740e = z;
        this.f18741f = str3;
        this.f18742g = vVar;
        this.f18743h = j2;
        this.f18744i = vVar2;
        this.f18745j = j3;
        this.f18746k = vVar3;
    }
}
