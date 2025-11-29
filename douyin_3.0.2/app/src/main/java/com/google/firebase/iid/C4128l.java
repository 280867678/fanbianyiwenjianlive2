package com.google.firebase.iid;

import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;

/* renamed from: com.google.firebase.iid.l */
/* loaded from: classes.dex */
final class C4128l {

    /* renamed from: a */
    private final Messenger f23207a;

    /* renamed from: b */
    private final zzm f23208b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4128l(IBinder iBinder) throws RemoteException {
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if ("android.os.IMessenger".equals(interfaceDescriptor)) {
            this.f23207a = new Messenger(iBinder);
            this.f23208b = null;
        } else if ("com.google.android.gms.iid.IMessengerCompat".equals(interfaceDescriptor)) {
            this.f23208b = new zzm(iBinder);
            this.f23207a = null;
        } else {
            String valueOf = String.valueOf(interfaceDescriptor);
            Log.w("MessengerIpcClient", valueOf.length() != 0 ? "Invalid interface descriptor: ".concat(valueOf) : new String("Invalid interface descriptor: "));
            throw new RemoteException();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m13938a(Message message) throws RemoteException {
        Messenger messenger = this.f23207a;
        if (messenger != null) {
            messenger.send(message);
            return;
        }
        zzm zzmVar = this.f23208b;
        if (zzmVar != null) {
            zzmVar.m13888a(message);
            return;
        }
        throw new IllegalStateException("Both messengers are null");
    }
}
