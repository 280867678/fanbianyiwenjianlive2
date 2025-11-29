package com.lody.virtual.server.p370am;

import android.app.IServiceConnection;
import android.app.Notification;
import android.content.Intent;
import android.content.pm.ServiceInfo;
import android.os.Binder;
import android.os.IBinder;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.lody.virtual.server.am.ServiceRecord */
/* loaded from: classes2.dex */
public class ServiceRecord extends Binder {
    public long activeSince;
    public final List<IntentBindRecord> bindings = new ArrayList();
    public int foregroundId;
    public Notification foregroundNoti;
    public long lastActivityTime;
    public ProcessRecord process;
    public ServiceInfo serviceInfo;
    public int startId;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.lody.virtual.server.am.ServiceRecord$DeathRecipient */
    /* loaded from: classes2.dex */
    public static class DeathRecipient implements IBinder.DeathRecipient {
        public final IntentBindRecord bindRecord;
        public final IServiceConnection connection;

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            this.bindRecord.removeConnection(this.connection);
            this.connection.asBinder().unlinkToDeath(this, 0);
        }

        public DeathRecipient(IntentBindRecord intentBindRecord, IServiceConnection iServiceConnection) {
            this.bindRecord = intentBindRecord;
            this.connection = iServiceConnection;
        }
    }

    /* renamed from: com.lody.virtual.server.am.ServiceRecord$IntentBindRecord */
    /* loaded from: classes2.dex */
    public static class IntentBindRecord {
        public IBinder binder;
        public final List<IServiceConnection> connections = Collections.synchronizedList(new ArrayList());
        public boolean doRebind = false;
        public Intent intent;

        public void addConnection(IServiceConnection iServiceConnection) {
            if (!containConnection(iServiceConnection)) {
                this.connections.add(iServiceConnection);
                try {
                    iServiceConnection.asBinder().linkToDeath(new DeathRecipient(this, iServiceConnection), 0);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        }

        public boolean containConnection(IServiceConnection iServiceConnection) {
            for (IServiceConnection iServiceConnection2 : this.connections) {
                if (iServiceConnection2.asBinder() == iServiceConnection.asBinder()) {
                    return true;
                }
            }
            return false;
        }

        public void removeConnection(IServiceConnection iServiceConnection) {
            synchronized (this.connections) {
                Iterator<IServiceConnection> it = this.connections.iterator();
                while (it.hasNext()) {
                    if (it.next().asBinder() == iServiceConnection.asBinder()) {
                        it.remove();
                    }
                }
            }
        }
    }

    public void addToBoundIntent(Intent intent, IServiceConnection iServiceConnection) {
        IntentBindRecord peekBinding = peekBinding(intent);
        if (peekBinding == null) {
            peekBinding = new IntentBindRecord();
            peekBinding.intent = intent;
            synchronized (this.bindings) {
                this.bindings.add(peekBinding);
            }
        }
        peekBinding.addConnection(iServiceConnection);
    }

    public boolean containConnection(IServiceConnection iServiceConnection) {
        for (IntentBindRecord intentBindRecord : this.bindings) {
            if (intentBindRecord.containConnection(iServiceConnection)) {
                return true;
            }
        }
        return false;
    }

    public int getClientCount() {
        return this.bindings.size();
    }

    public int getConnectionCount() {
        int i;
        synchronized (this.bindings) {
            i = 0;
            for (IntentBindRecord intentBindRecord : this.bindings) {
                i += intentBindRecord.connections.size();
            }
        }
        return i;
    }

    public IntentBindRecord peekBinding(Intent intent) {
        synchronized (this.bindings) {
            for (IntentBindRecord intentBindRecord : this.bindings) {
                if (intentBindRecord.intent.filterEquals(intent)) {
                    return intentBindRecord;
                }
            }
            return null;
        }
    }
}
