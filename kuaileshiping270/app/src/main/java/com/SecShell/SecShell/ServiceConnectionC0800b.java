package com.SecShell.SecShell;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;

/* renamed from: com.SecShell.SecShell.b */
/* loaded from: classes2.dex */
class ServiceConnectionC0800b implements ServiceConnection {
    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            int[] iArr = new int[0];
            try {
                C0794H.access$002(new Messenger(iBinder));
                Message obtain = Message.obtain((Handler) null, 1000);
                obtain.replyTo = C0794H.access$100();
                C0794H.access$000().send(obtain);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        } catch (Exception ex1) {
            throw ex1;
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        try {
            int[] iArr = new int[0];
        } catch (Exception ex1) {
            throw ex1;
        }
    }
}
