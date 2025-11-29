package com.google.firebase.iid;

import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;

/* loaded from: classes.dex */
final class m {

    /* renamed from: a  reason: collision with root package name */
    private final Messenger f7122a;

    /* renamed from: b  reason: collision with root package name */
    private final zzm f7123b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public m(IBinder iBinder) throws RemoteException {
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if ("android.os.IMessenger".equals(interfaceDescriptor)) {
            this.f7122a = new Messenger(iBinder);
            this.f7123b = null;
        } else if ("com.google.android.gms.iid.IMessengerCompat".equals(interfaceDescriptor)) {
            this.f7123b = new zzm(iBinder);
            this.f7122a = null;
        } else {
            String valueOf = String.valueOf(interfaceDescriptor);
            Log.w("MessengerIpcClient", valueOf.length() != 0 ? "Invalid interface descriptor: ".concat(valueOf) : new String("Invalid interface descriptor: "));
            throw new RemoteException();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(Message message) throws RemoteException {
        Messenger messenger = this.f7122a;
        if (messenger != null) {
            messenger.send(message);
            return;
        }
        zzm zzmVar = this.f7123b;
        if (zzmVar != null) {
            zzmVar.a(message);
            return;
        }
        throw new IllegalStateException("Both messengers are null");
    }
}
