package com.lody.virtual.server.p370am;

import android.os.IBinder;
import android.os.RemoteException;
import com.lody.virtual.remote.PendingIntentData;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.lody.virtual.server.am.PendingIntents */
/* loaded from: classes2.dex */
public final class PendingIntents {
    public final Map<IBinder, PendingIntentData> mLruHistory = new HashMap();

    public final void addPendingIntent(final IBinder iBinder, String str) {
        synchronized (this.mLruHistory) {
            try {
                iBinder.linkToDeath(new IBinder.DeathRecipient() { // from class: com.lody.virtual.server.am.PendingIntents.1
                    @Override // android.os.IBinder.DeathRecipient
                    public void binderDied() {
                        iBinder.unlinkToDeath(this, 0);
                        PendingIntents.this.mLruHistory.remove(iBinder);
                    }
                }, 0);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
            PendingIntentData pendingIntentData = this.mLruHistory.get(iBinder);
            if (pendingIntentData == null) {
                this.mLruHistory.put(iBinder, new PendingIntentData(str, iBinder));
            } else {
                pendingIntentData.creator = str;
            }
        }
    }

    public final PendingIntentData getPendingIntent(IBinder iBinder) {
        PendingIntentData pendingIntentData;
        synchronized (this.mLruHistory) {
            pendingIntentData = this.mLruHistory.get(iBinder);
        }
        return pendingIntentData;
    }

    public final void removePendingIntent(IBinder iBinder) {
        synchronized (this.mLruHistory) {
            this.mLruHistory.remove(iBinder);
        }
    }
}
