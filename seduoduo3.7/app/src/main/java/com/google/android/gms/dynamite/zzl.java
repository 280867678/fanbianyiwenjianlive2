package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.common.zza;
import com.google.android.gms.internal.common.zzc;

/* loaded from: classes.dex */
public final class zzl extends zza implements zzk {
    public zzl(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2");
    }

    @Override // com.google.android.gms.dynamite.zzk
    /* renamed from: a */
    public final IObjectWrapper mo24646a(IObjectWrapper iObjectWrapper, String str, int i, IObjectWrapper iObjectWrapper2) throws RemoteException {
        Parcel b = m24637b();
        zzc.m24634a(b, iObjectWrapper);
        b.writeString(str);
        b.writeInt(i);
        zzc.m24634a(b, iObjectWrapper2);
        Parcel a = m24638a(2, b);
        IObjectWrapper a2 = IObjectWrapper.Stub.m24694a(a.readStrongBinder());
        a.recycle();
        return a2;
    }

    @Override // com.google.android.gms.dynamite.zzk
    /* renamed from: b */
    public final IObjectWrapper mo24645b(IObjectWrapper iObjectWrapper, String str, int i, IObjectWrapper iObjectWrapper2) throws RemoteException {
        Parcel b = m24637b();
        zzc.m24634a(b, iObjectWrapper);
        b.writeString(str);
        b.writeInt(i);
        zzc.m24634a(b, iObjectWrapper2);
        Parcel a = m24638a(3, b);
        IObjectWrapper a2 = IObjectWrapper.Stub.m24694a(a.readStrongBinder());
        a.recycle();
        return a2;
    }
}
