package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzb;
import com.google.android.gms.internal.measurement.zzc;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public abstract class zzeo extends zzc implements zzep {
    public zzeo() {
        super("com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // com.google.android.gms.internal.measurement.zzc
    /* renamed from: a */
    public final boolean mo22623a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        switch (i) {
            case 1:
                mo22365a((zzar) zzb.m24575a(parcel, zzar.CREATOR), (zzn) zzb.m24575a(parcel, zzn.CREATOR));
                parcel2.writeNoException();
                return true;
            case 2:
                mo22361a((zzkw) zzb.m24575a(parcel, zzkw.CREATOR), (zzn) zzb.m24575a(parcel, zzn.CREATOR));
                parcel2.writeNoException();
                return true;
            case 3:
            case 8:
            default:
                return false;
            case 4:
                mo22360a((zzn) zzb.m24575a(parcel, zzn.CREATOR));
                parcel2.writeNoException();
                return true;
            case 5:
                mo22363a((zzar) zzb.m24575a(parcel, zzar.CREATOR), parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                return true;
            case 6:
                mo22348b((zzn) zzb.m24575a(parcel, zzn.CREATOR));
                parcel2.writeNoException();
                return true;
            case 7:
                List<zzkw> a = mo22358a((zzn) zzb.m24575a(parcel, zzn.CREATOR), zzb.m24577a(parcel));
                parcel2.writeNoException();
                parcel2.writeTypedList(a);
                return true;
            case 9:
                byte[] a2 = mo22364a((zzar) zzb.m24575a(parcel, zzar.CREATOR), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeByteArray(a2);
                return true;
            case 10:
                mo22367a(parcel.readLong(), parcel.readString(), parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                return true;
            case 11:
                String d = mo22345d((zzn) zzb.m24575a(parcel, zzn.CREATOR));
                parcel2.writeNoException();
                parcel2.writeString(d);
                return true;
            case 12:
                mo22356a((zzw) zzb.m24575a(parcel, zzw.CREATOR), (zzn) zzb.m24575a(parcel, zzn.CREATOR));
                parcel2.writeNoException();
                return true;
            case 13:
                mo22357a((zzw) zzb.m24575a(parcel, zzw.CREATOR));
                parcel2.writeNoException();
                return true;
            case 14:
                List<zzkw> a3 = mo22351a(parcel.readString(), parcel.readString(), zzb.m24577a(parcel), (zzn) zzb.m24575a(parcel, zzn.CREATOR));
                parcel2.writeNoException();
                parcel2.writeTypedList(a3);
                return true;
            case 15:
                List<zzkw> a4 = mo22352a(parcel.readString(), parcel.readString(), parcel.readString(), zzb.m24577a(parcel));
                parcel2.writeNoException();
                parcel2.writeTypedList(a4);
                return true;
            case 16:
                List<zzw> a5 = mo22354a(parcel.readString(), parcel.readString(), (zzn) zzb.m24575a(parcel, zzn.CREATOR));
                parcel2.writeNoException();
                parcel2.writeTypedList(a5);
                return true;
            case 17:
                List<zzw> a6 = mo22353a(parcel.readString(), parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeTypedList(a6);
                return true;
            case 18:
                mo22344e((zzn) zzb.m24575a(parcel, zzn.CREATOR));
                parcel2.writeNoException();
                return true;
            case 19:
                mo22366a((Bundle) zzb.m24575a(parcel, Bundle.CREATOR), (zzn) zzb.m24575a(parcel, zzn.CREATOR));
                parcel2.writeNoException();
                return true;
            case 20:
                mo22346c((zzn) zzb.m24575a(parcel, zzn.CREATOR));
                parcel2.writeNoException();
                return true;
        }
    }
}
