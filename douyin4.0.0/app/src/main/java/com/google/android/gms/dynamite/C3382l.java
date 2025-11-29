package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.AbstractC3352d;
import com.google.android.gms.internal.p217b.C3393a;
import com.google.android.gms.internal.p217b.C3395c;

/* renamed from: com.google.android.gms.dynamite.l */
/* loaded from: classes.dex */
public final class C3382l extends C3393a implements AbstractC3381k {
    /* JADX INFO: Access modifiers changed from: package-private */
    public C3382l(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2");
    }

    @Override // com.google.android.gms.dynamite.AbstractC3381k
    /* renamed from: a */
    public final AbstractC3352d mo20869a(AbstractC3352d dVar, String str, int i, AbstractC3352d dVar2) throws RemoteException {
        Parcel s = m20848s();
        C3395c.m20845a(s, dVar);
        s.writeString(str);
        s.writeInt(i);
        C3395c.m20845a(s, dVar2);
        Parcel a = m20851a(2, s);
        AbstractC3352d a2 = AbstractC3352d.AbstractBinderC3353a.m20935a(a.readStrongBinder());
        a.recycle();
        return a2;
    }

    @Override // com.google.android.gms.dynamite.AbstractC3381k
    /* renamed from: b */
    public final AbstractC3352d mo20868b(AbstractC3352d dVar, String str, int i, AbstractC3352d dVar2) throws RemoteException {
        Parcel s = m20848s();
        C3395c.m20845a(s, dVar);
        s.writeString(str);
        s.writeInt(i);
        C3395c.m20845a(s, dVar2);
        Parcel a = m20851a(3, s);
        AbstractC3352d a2 = AbstractC3352d.AbstractBinderC3353a.m20935a(a.readStrongBinder());
        a.recycle();
        return a2;
    }
}
