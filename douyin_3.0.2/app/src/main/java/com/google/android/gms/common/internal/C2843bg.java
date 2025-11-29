package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.p197b.C3030a;
import com.google.android.gms.internal.p197b.C3032c;

/* renamed from: com.google.android.gms.common.internal.bg */
/* loaded from: classes.dex */
public final class C2843bg extends C3030a implements AbstractC2885r {
    /* JADX INFO: Access modifiers changed from: package-private */
    public C2843bg(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IGmsCallbacks");
    }

    @Override // com.google.android.gms.common.internal.AbstractC2885r
    /* renamed from: a */
    public final void mo18832a(int i, IBinder iBinder, Bundle bundle) throws RemoteException {
        Parcel s = m18263s();
        s.writeInt(i);
        s.writeStrongBinder(iBinder);
        C3032c.m18258a(s, bundle);
        m18265b(1, s);
    }

    @Override // com.google.android.gms.common.internal.AbstractC2885r
    /* renamed from: a */
    public final void mo18833a(int i, Bundle bundle) throws RemoteException {
        Parcel s = m18263s();
        s.writeInt(i);
        C3032c.m18258a(s, bundle);
        m18265b(2, s);
    }

    @Override // com.google.android.gms.common.internal.AbstractC2885r
    /* renamed from: a */
    public final void mo18831a(int i, IBinder iBinder, zzb zzbVar) throws RemoteException {
        Parcel s = m18263s();
        s.writeInt(i);
        s.writeStrongBinder(iBinder);
        C3032c.m18258a(s, zzbVar);
        m18265b(3, s);
    }
}
