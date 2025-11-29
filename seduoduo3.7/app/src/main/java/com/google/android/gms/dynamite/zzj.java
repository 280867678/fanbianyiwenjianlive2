package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.common.zza;
import com.google.android.gms.internal.common.zzc;

/* loaded from: classes.dex */
public final class zzj extends zza implements zzi {
    public zzj(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader");
    }

    @Override // com.google.android.gms.dynamite.zzi
    /* renamed from: a */
    public final IObjectWrapper mo24651a(IObjectWrapper iObjectWrapper, String str, int i) throws RemoteException {
        Parcel b = m24637b();
        zzc.m24634a(b, iObjectWrapper);
        b.writeString(str);
        b.writeInt(i);
        Parcel a = m24638a(2, b);
        IObjectWrapper a2 = IObjectWrapper.Stub.m24694a(a.readStrongBinder());
        a.recycle();
        return a2;
    }

    @Override // com.google.android.gms.dynamite.zzi
    /* renamed from: b */
    public final int mo24648b(IObjectWrapper iObjectWrapper, String str, boolean z) throws RemoteException {
        Parcel b = m24637b();
        zzc.m24634a(b, iObjectWrapper);
        b.writeString(str);
        zzc.m24631a(b, z);
        Parcel a = m24638a(3, b);
        int readInt = a.readInt();
        a.recycle();
        return readInt;
    }

    @Override // com.google.android.gms.dynamite.zzi
    /* renamed from: k */
    public final int mo24647k() throws RemoteException {
        Parcel a = m24638a(6, m24637b());
        int readInt = a.readInt();
        a.recycle();
        return readInt;
    }

    @Override // com.google.android.gms.dynamite.zzi
    /* renamed from: a */
    public final int mo24650a(IObjectWrapper iObjectWrapper, String str, boolean z) throws RemoteException {
        Parcel b = m24637b();
        zzc.m24634a(b, iObjectWrapper);
        b.writeString(str);
        zzc.m24631a(b, z);
        Parcel a = m24638a(5, b);
        int readInt = a.readInt();
        a.recycle();
        return readInt;
    }

    @Override // com.google.android.gms.dynamite.zzi
    /* renamed from: b */
    public final IObjectWrapper mo24649b(IObjectWrapper iObjectWrapper, String str, int i) throws RemoteException {
        Parcel b = m24637b();
        zzc.m24634a(b, iObjectWrapper);
        b.writeString(str);
        b.writeInt(i);
        Parcel a = m24638a(4, b);
        IObjectWrapper a2 = IObjectWrapper.Stub.m24694a(a.readStrongBinder());
        a.recycle();
        return a2;
    }
}
