package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.BinderC3101ba;
import com.google.android.gms.internal.measurement.C3069ab;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.dr */
/* loaded from: classes.dex */
public abstract class AbstractBinderC3584dr extends BinderC3101ba implements AbstractC3581do {
    public AbstractBinderC3584dr() {
        super("com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // com.google.android.gms.internal.measurement.BinderC3101ba
    /* renamed from: a */
    protected final boolean mo16481a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        switch (i) {
            case 1:
                mo16238a((zzan) C3069ab.m18224a(parcel, zzan.CREATOR), (zzm) C3069ab.m18224a(parcel, zzm.CREATOR));
                parcel2.writeNoException();
                return true;
            case 2:
                mo16235a((zzkj) C3069ab.m18224a(parcel, zzkj.CREATOR), (zzm) C3069ab.m18224a(parcel, zzm.CREATOR));
                parcel2.writeNoException();
                return true;
            case 3:
            case 8:
            default:
                return false;
            case 4:
                mo16234a((zzm) C3069ab.m18224a(parcel, zzm.CREATOR));
                parcel2.writeNoException();
                return true;
            case 5:
                mo16236a((zzan) C3069ab.m18224a(parcel, zzan.CREATOR), parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                return true;
            case 6:
                mo16223b((zzm) C3069ab.m18224a(parcel, zzm.CREATOR));
                parcel2.writeNoException();
                return true;
            case 7:
                List<zzkj> a = mo16233a((zzm) C3069ab.m18224a(parcel, zzm.CREATOR), C3069ab.m18226a(parcel));
                parcel2.writeNoException();
                parcel2.writeTypedList(a);
                return true;
            case 9:
                byte[] a2 = mo16237a((zzan) C3069ab.m18224a(parcel, zzan.CREATOR), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeByteArray(a2);
                return true;
            case 10:
                mo16240a(parcel.readLong(), parcel.readString(), parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                return true;
            case 11:
                String c = mo16221c((zzm) C3069ab.m18224a(parcel, zzm.CREATOR));
                parcel2.writeNoException();
                parcel2.writeString(c);
                return true;
            case 12:
                mo16231a((zzv) C3069ab.m18224a(parcel, zzv.CREATOR), (zzm) C3069ab.m18224a(parcel, zzm.CREATOR));
                parcel2.writeNoException();
                return true;
            case 13:
                mo16232a((zzv) C3069ab.m18224a(parcel, zzv.CREATOR));
                parcel2.writeNoException();
                return true;
            case 14:
                List<zzkj> a3 = mo16226a(parcel.readString(), parcel.readString(), C3069ab.m18226a(parcel), (zzm) C3069ab.m18224a(parcel, zzm.CREATOR));
                parcel2.writeNoException();
                parcel2.writeTypedList(a3);
                return true;
            case 15:
                List<zzkj> a4 = mo16227a(parcel.readString(), parcel.readString(), parcel.readString(), C3069ab.m18226a(parcel));
                parcel2.writeNoException();
                parcel2.writeTypedList(a4);
                return true;
            case 16:
                List<zzv> a5 = mo16229a(parcel.readString(), parcel.readString(), (zzm) C3069ab.m18224a(parcel, zzm.CREATOR));
                parcel2.writeNoException();
                parcel2.writeTypedList(a5);
                return true;
            case 17:
                List<zzv> a6 = mo16228a(parcel.readString(), parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeTypedList(a6);
                return true;
            case 18:
                mo16220d((zzm) C3069ab.m18224a(parcel, zzm.CREATOR));
                parcel2.writeNoException();
                return true;
        }
    }
}
