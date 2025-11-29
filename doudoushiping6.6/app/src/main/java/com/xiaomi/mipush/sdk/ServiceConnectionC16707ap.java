package com.xiaomi.mipush.sdk;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.mipush.sdk.ap */
/* loaded from: classes3.dex */
public class ServiceConnectionC16707ap implements ServiceConnection {

    /* renamed from: a */
    final /* synthetic */ C16702al f52512a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ServiceConnectionC16707ap(C16702al alVar) {
        this.f52512a = alVar;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        List<Message> list;
        List list2;
        Messenger messenger;
        synchronized (this.f52512a) {
            this.f52512a.f52500e = new Messenger(iBinder);
            this.f52512a.f52503j = false;
            list = this.f52512a.f52502i;
            for (Message message : list) {
                try {
                    messenger = this.f52512a.f52500e;
                    messenger.send(message);
                } catch (RemoteException e) {
                    AbstractC16662c.m22020a(e);
                }
            }
            list2 = this.f52512a.f52502i;
            list2.clear();
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        this.f52512a.f52500e = null;
        this.f52512a.f52503j = false;
    }
}
