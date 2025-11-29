package com.google.firebase.iid;

import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;

/* renamed from: com.google.firebase.iid.l */
/* loaded from: classes2.dex */
final class C4491l {

    /* renamed from: a */
    private final Messenger f25233a;

    /* renamed from: b */
    private final zzm f25234b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4491l(IBinder iBinder) throws RemoteException {
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if ("android.os.IMessenger".equals(interfaceDescriptor)) {
            this.f25233a = new Messenger(iBinder);
            this.f25234b = null;
        } else if ("com.google.android.gms.iid.IMessengerCompat".equals(interfaceDescriptor)) {
            this.f25234b = new zzm(iBinder);
            this.f25233a = null;
        } else {
            String valueOf = String.valueOf(interfaceDescriptor);
            Log.w("MessengerIpcClient", valueOf.length() != 0 ? "Invalid interface descriptor: ".concat(valueOf) : new String("Invalid interface descriptor: "));
            throw new RemoteException();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m16523a(Message message) throws RemoteException {
        Messenger messenger = this.f25233a;
        if (messenger != null) {
            messenger.send(message);
            return;
        }
        zzm zzmVar = this.f25234b;
        if (zzmVar != null) {
            zzmVar.m16473a(message);
            return;
        }
        throw new IllegalStateException("Both messengers are null");
    }
}
