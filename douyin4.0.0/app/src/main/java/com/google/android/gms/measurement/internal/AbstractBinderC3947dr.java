package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.BinderC3464ba;
import com.google.android.gms.internal.measurement.C3432ab;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.dr */
/* loaded from: classes.dex */
public abstract class AbstractBinderC3947dr extends BinderC3464ba implements AbstractC3944do {
    public AbstractBinderC3947dr() {
        super("com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // com.google.android.gms.internal.measurement.BinderC3464ba
    /* renamed from: a */
    protected final boolean mo19066a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        switch (i) {
            case 1:
                mo18823a((zzan) C3432ab.m20809a(parcel, zzan.CREATOR), (zzm) C3432ab.m20809a(parcel, zzm.CREATOR));
                parcel2.writeNoException();
                return true;
            case 2:
                mo18820a((zzkj) C3432ab.m20809a(parcel, zzkj.CREATOR), (zzm) C3432ab.m20809a(parcel, zzm.CREATOR));
                parcel2.writeNoException();
                return true;
            case 3:
            case 8:
            default:
                return false;
            case 4:
                mo18819a((zzm) C3432ab.m20809a(parcel, zzm.CREATOR));
                parcel2.writeNoException();
                return true;
            case 5:
                mo18821a((zzan) C3432ab.m20809a(parcel, zzan.CREATOR), parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                return true;
            case 6:
                mo18808b((zzm) C3432ab.m20809a(parcel, zzm.CREATOR));
                parcel2.writeNoException();
                return true;
            case 7:
                List<zzkj> a = mo18818a((zzm) C3432ab.m20809a(parcel, zzm.CREATOR), C3432ab.m20811a(parcel));
                parcel2.writeNoException();
                parcel2.writeTypedList(a);
                return true;
            case 9:
                byte[] a2 = mo18822a((zzan) C3432ab.m20809a(parcel, zzan.CREATOR), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeByteArray(a2);
                return true;
            case 10:
                mo18825a(parcel.readLong(), parcel.readString(), parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                return true;
            case 11:
                String c = mo18806c((zzm) C3432ab.m20809a(parcel, zzm.CREATOR));
                parcel2.writeNoException();
                parcel2.writeString(c);
                return true;
            case 12:
                mo18816a((zzv) C3432ab.m20809a(parcel, zzv.CREATOR), (zzm) C3432ab.m20809a(parcel, zzm.CREATOR));
                parcel2.writeNoException();
                return true;
            case 13:
                mo18817a((zzv) C3432ab.m20809a(parcel, zzv.CREATOR));
                parcel2.writeNoException();
                return true;
            case 14:
                List<zzkj> a3 = mo18811a(parcel.readString(), parcel.readString(), C3432ab.m20811a(parcel), (zzm) C3432ab.m20809a(parcel, zzm.CREATOR));
                parcel2.writeNoException();
                parcel2.writeTypedList(a3);
                return true;
            case 15:
                List<zzkj> a4 = mo18812a(parcel.readString(), parcel.readString(), parcel.readString(), C3432ab.m20811a(parcel));
                parcel2.writeNoException();
                parcel2.writeTypedList(a4);
                return true;
            case 16:
                List<zzv> a5 = mo18814a(parcel.readString(), parcel.readString(), (zzm) C3432ab.m20809a(parcel, zzm.CREATOR));
                parcel2.writeNoException();
                parcel2.writeTypedList(a5);
                return true;
            case 17:
                List<zzv> a6 = mo18813a(parcel.readString(), parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeTypedList(a6);
                return true;
            case 18:
                mo18805d((zzm) C3432ab.m20809a(parcel, zzm.CREATOR));
                parcel2.writeNoException();
                return true;
        }
    }
}
