package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.AbstractC2989d;
import com.google.android.gms.internal.p197b.C3030a;

/* renamed from: com.google.android.gms.common.internal.bf */
/* loaded from: classes.dex */
public final class C2842bf extends C3030a implements AbstractC2840bd {
    /* JADX INFO: Access modifiers changed from: package-private */
    public C2842bf(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.ICertData");
    }

    @Override // com.google.android.gms.common.internal.AbstractC2840bd
    /* renamed from: a */
    public final AbstractC2989d mo18662a() throws RemoteException {
        Parcel a = m18266a(1, m18263s());
        AbstractC2989d a2 = AbstractC2989d.AbstractBinderC2990a.m18350a(a.readStrongBinder());
        a.recycle();
        return a2;
    }

    @Override // com.google.android.gms.common.internal.AbstractC2840bd
    /* renamed from: b */
    public final int mo18660b() throws RemoteException {
        Parcel a = m18266a(2, m18263s());
        int readInt = a.readInt();
        a.recycle();
        return readInt;
    }
}
