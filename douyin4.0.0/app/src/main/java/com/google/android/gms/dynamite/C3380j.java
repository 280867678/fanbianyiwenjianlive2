package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.AbstractC3352d;
import com.google.android.gms.internal.p217b.C3393a;
import com.google.android.gms.internal.p217b.C3395c;

/* renamed from: com.google.android.gms.dynamite.j */
/* loaded from: classes.dex */
public final class C3380j extends C3393a implements AbstractC3379i {
    /* JADX INFO: Access modifiers changed from: package-private */
    public C3380j(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader");
    }

    @Override // com.google.android.gms.dynamite.AbstractC3379i
    /* renamed from: a */
    public final AbstractC3352d mo20873a(AbstractC3352d dVar, String str, int i) throws RemoteException {
        Parcel s = m20848s();
        C3395c.m20845a(s, dVar);
        s.writeString(str);
        s.writeInt(i);
        Parcel a = m20851a(2, s);
        AbstractC3352d a2 = AbstractC3352d.AbstractBinderC3353a.m20935a(a.readStrongBinder());
        a.recycle();
        return a2;
    }

    @Override // com.google.android.gms.dynamite.AbstractC3379i
    /* renamed from: a */
    public final int mo20872a(AbstractC3352d dVar, String str, boolean z) throws RemoteException {
        Parcel s = m20848s();
        C3395c.m20845a(s, dVar);
        s.writeString(str);
        C3395c.m20842a(s, z);
        Parcel a = m20851a(3, s);
        int readInt = a.readInt();
        a.recycle();
        return readInt;
    }

    @Override // com.google.android.gms.dynamite.AbstractC3379i
    /* renamed from: b */
    public final AbstractC3352d mo20871b(AbstractC3352d dVar, String str, int i) throws RemoteException {
        Parcel s = m20848s();
        C3395c.m20845a(s, dVar);
        s.writeString(str);
        s.writeInt(i);
        Parcel a = m20851a(4, s);
        AbstractC3352d a2 = AbstractC3352d.AbstractBinderC3353a.m20935a(a.readStrongBinder());
        a.recycle();
        return a2;
    }

    @Override // com.google.android.gms.dynamite.AbstractC3379i
    /* renamed from: b */
    public final int mo20870b(AbstractC3352d dVar, String str, boolean z) throws RemoteException {
        Parcel s = m20848s();
        C3395c.m20845a(s, dVar);
        s.writeString(str);
        C3395c.m20842a(s, z);
        Parcel a = m20851a(5, s);
        int readInt = a.readInt();
        a.recycle();
        return readInt;
    }

    @Override // com.google.android.gms.dynamite.AbstractC3379i
    /* renamed from: a */
    public final int mo20874a() throws RemoteException {
        Parcel a = m20851a(6, m20848s());
        int readInt = a.readInt();
        a.recycle();
        return readInt;
    }
}
