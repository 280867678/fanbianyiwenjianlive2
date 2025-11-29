package com.trend.lazyinject.lib.ipc;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.io.Serializable;

/* loaded from: classes2.dex */
public class IPCService extends Service {

    /* renamed from: a */
    public LazyInjectIPC f33978a;

    /* renamed from: b */
    public Binder f33979b;

    /* loaded from: classes2.dex */
    public class IPCBinder extends Binder {
        public IPCBinder() {
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            Bundle readBundle = parcel.readBundle(IPCBinder.class.getClassLoader());
            if (readBundle == null) {
                return true;
            }
            Class cls = (Class) readBundle.getSerializable("CTYPE");
            String string = readBundle.getString("PKEY");
            Serializable[] serializableArr = (Serializable[]) readBundle.getSerializable("ARGS");
            if (!(cls == null || string == null)) {
                Object obj = null;
                if (i == 1) {
                    obj = IPCService.this.f33978a.mo7412a(cls, string, serializableArr);
                } else if (i == 2) {
                    obj = IPCService.this.f33978a.mo7411b(cls, string, serializableArr);
                }
                if (i2 == 0 && obj != null) {
                    parcel2.writeSerializable((Serializable) obj);
                }
            }
            return true;
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f33979b;
    }

    @Override // android.app.Service
    public void onCreate() {
        this.f33978a = new InjectIPCService();
        this.f33979b = new IPCBinder();
    }
}
