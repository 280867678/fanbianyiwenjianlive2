package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.AbstractC3352d;
import com.google.android.gms.internal.p217b.C3393a;

/* renamed from: com.google.android.gms.common.internal.bf */
/* loaded from: classes.dex */
public final class C3205bf extends C3393a implements AbstractC3203bd {
    /* JADX INFO: Access modifiers changed from: package-private */
    public C3205bf(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.ICertData");
    }

    @Override // com.google.android.gms.common.internal.AbstractC3203bd
    /* renamed from: a */
    public final AbstractC3352d mo21247a() throws RemoteException {
        Parcel a = m20851a(1, m20848s());
        AbstractC3352d a2 = AbstractC3352d.AbstractBinderC3353a.m20935a(a.readStrongBinder());
        a.recycle();
        return a2;
    }

    @Override // com.google.android.gms.common.internal.AbstractC3203bd
    /* renamed from: b */
    public final int mo21245b() throws RemoteException {
        Parcel a = m20851a(2, m20848s());
        int readInt = a.readInt();
        a.recycle();
        return readInt;
    }
}
