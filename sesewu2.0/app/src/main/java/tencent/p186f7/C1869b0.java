package tencent.p186f7;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import tencent.p090c7.C1256c;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.f7.b0 */
/* loaded from: classes.dex */
public final class C1869b0 implements Parcelable.Creator<C1872d> {
    /* renamed from: a */
    public static void m8673a(C1872d dVar, Parcel parcel, int i) {
        int r0 = C5817h0.m2425r0(parcel, 20293);
        int i2 = dVar.f8977a;
        parcel.writeInt(262145);
        parcel.writeInt(i2);
        int i3 = dVar.f8978b;
        parcel.writeInt(262146);
        parcel.writeInt(i3);
        int i4 = dVar.f8979c;
        parcel.writeInt(262147);
        parcel.writeInt(i4);
        C5817h0.m2432o0(parcel, 4, dVar.f8980d, false);
        C5817h0.m2438m0(parcel, 5, dVar.f8981e, false);
        C5817h0.m2429p0(parcel, 6, dVar.f8982f, i, false);
        C5817h0.m2441l0(parcel, 7, dVar.f8983g, false);
        C5817h0.m2435n0(parcel, 8, dVar.f8984h, i, false);
        C5817h0.m2429p0(parcel, 10, dVar.f8985i, i, false);
        C5817h0.m2429p0(parcel, 11, dVar.f8986j, i, false);
        boolean z = dVar.f8987k;
        parcel.writeInt(262156);
        parcel.writeInt(z ? 1 : 0);
        int i5 = dVar.f8988l;
        parcel.writeInt(262157);
        parcel.writeInt(i5);
        boolean z2 = dVar.f8989m;
        parcel.writeInt(262158);
        parcel.writeInt(z2 ? 1 : 0);
        C5817h0.m2432o0(parcel, 15, dVar.f8990n, false);
        C5817h0.m2508J0(parcel, r0);
    }

    @Override // android.os.Parcelable.Creator
    public final C1872d createFromParcel(Parcel parcel) {
        int j0 = C5817h0.m2447j0(parcel);
        int i = 0;
        String str = null;
        int i2 = 0;
        int i3 = 0;
        boolean z = false;
        int i4 = 0;
        boolean z2 = false;
        IBinder iBinder = null;
        Scope[] scopeArr = null;
        Bundle bundle = null;
        Account account = null;
        C1256c[] cVarArr = null;
        C1256c[] cVarArr2 = null;
        String str2 = null;
        while (parcel.dataPosition() < j0) {
            int readInt = parcel.readInt();
            switch ((char) readInt) {
                case 1:
                    i = C5817h0.m2481X(parcel, readInt);
                    break;
                case 2:
                    i2 = C5817h0.m2481X(parcel, readInt);
                    break;
                case 3:
                    i3 = C5817h0.m2481X(parcel, readInt);
                    break;
                case 4:
                    str = C5817h0.m2523C(parcel, readInt);
                    break;
                case 5:
                    iBinder = C5817h0.m2483W(parcel, readInt);
                    break;
                case 6:
                    scopeArr = (Scope[]) C5817h0.m2521D(parcel, readInt, Scope.CREATOR);
                    break;
                case 7:
                    bundle = C5817h0.m2410z(parcel, readInt);
                    break;
                case '\b':
                    account = (Account) C5817h0.m2525B(parcel, readInt, Account.CREATOR);
                    break;
                case '\t':
                default:
                    C5817h0.m2453h0(parcel, readInt);
                    break;
                case '\n':
                    cVarArr = (C1256c[]) C5817h0.m2521D(parcel, readInt, C1256c.CREATOR);
                    break;
                case 11:
                    cVarArr2 = (C1256c[]) C5817h0.m2521D(parcel, readInt, C1256c.CREATOR);
                    break;
                case '\f':
                    z = C5817h0.m2485V(parcel, readInt);
                    break;
                case '\r':
                    i4 = C5817h0.m2481X(parcel, readInt);
                    break;
                case 14:
                    z2 = C5817h0.m2485V(parcel, readInt);
                    break;
                case 15:
                    str2 = C5817h0.m2523C(parcel, readInt);
                    break;
            }
        }
        C5817h0.m2517F(parcel, j0);
        return new C1872d(i, i2, i3, str, iBinder, scopeArr, bundle, account, cVarArr, cVarArr2, z, i4, z2, str2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ C1872d[] newArray(int i) {
        return new C1872d[i];
    }
}
