package com.lody.virtual.helper.ipcbus;

import android.os.Binder;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public class TransformBinder extends Binder {
    public Object server;
    public ServerInterface serverInterface;

    public TransformBinder(ServerInterface serverInterface, Object obj) {
        this.serverInterface = serverInterface;
        this.server = obj;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1598968902) {
            parcel2.writeString(this.serverInterface.getInterfaceName());
            return true;
        }
        IPCMethod iPCMethod = this.serverInterface.getIPCMethod(i);
        if (iPCMethod == null) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        try {
            iPCMethod.handleTransact(this.server, parcel, parcel2);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return true;
    }
}
