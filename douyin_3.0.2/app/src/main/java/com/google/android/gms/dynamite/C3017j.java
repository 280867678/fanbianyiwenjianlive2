package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.AbstractC2989d;
import com.google.android.gms.internal.p197b.C3030a;
import com.google.android.gms.internal.p197b.C3032c;

/* renamed from: com.google.android.gms.dynamite.j */
/* loaded from: classes.dex */
public final class C3017j extends C3030a implements AbstractC3016i {
    /* JADX INFO: Access modifiers changed from: package-private */
    public C3017j(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader");
    }

    @Override // com.google.android.gms.dynamite.AbstractC3016i
    /* renamed from: a */
    public final AbstractC2989d mo18288a(AbstractC2989d dVar, String str, int i) throws RemoteException {
        Parcel s = m18263s();
        C3032c.m18260a(s, dVar);
        s.writeString(str);
        s.writeInt(i);
        Parcel a = m18266a(2, s);
        AbstractC2989d a2 = AbstractC2989d.AbstractBinderC2990a.m18350a(a.readStrongBinder());
        a.recycle();
        return a2;
    }

    @Override // com.google.android.gms.dynamite.AbstractC3016i
    /* renamed from: a */
    public final int mo18287a(AbstractC2989d dVar, String str, boolean z) throws RemoteException {
        Parcel s = m18263s();
        C3032c.m18260a(s, dVar);
        s.writeString(str);
        C3032c.m18257a(s, z);
        Parcel a = m18266a(3, s);
        int readInt = a.readInt();
        a.recycle();
        return readInt;
    }

    @Override // com.google.android.gms.dynamite.AbstractC3016i
    /* renamed from: b */
    public final AbstractC2989d mo18286b(AbstractC2989d dVar, String str, int i) throws RemoteException {
        Parcel s = m18263s();
        C3032c.m18260a(s, dVar);
        s.writeString(str);
        s.writeInt(i);
        Parcel a = m18266a(4, s);
        AbstractC2989d a2 = AbstractC2989d.AbstractBinderC2990a.m18350a(a.readStrongBinder());
        a.recycle();
        return a2;
    }

    @Override // com.google.android.gms.dynamite.AbstractC3016i
    /* renamed from: b */
    public final int mo18285b(AbstractC2989d dVar, String str, boolean z) throws RemoteException {
        Parcel s = m18263s();
        C3032c.m18260a(s, dVar);
        s.writeString(str);
        C3032c.m18257a(s, z);
        Parcel a = m18266a(5, s);
        int readInt = a.readInt();
        a.recycle();
        return readInt;
    }

    @Override // com.google.android.gms.dynamite.AbstractC3016i
    /* renamed from: a */
    public final int mo18289a() throws RemoteException {
        Parcel a = m18266a(6, m18263s());
        int readInt = a.readInt();
        a.recycle();
        return readInt;
    }
}
