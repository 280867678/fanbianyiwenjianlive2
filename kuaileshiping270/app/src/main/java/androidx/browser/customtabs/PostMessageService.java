package androidx.browser.customtabs;

import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.exoplayer2.util.OooO;
import com.google.android.exoplayer2.util.OooOO0O;

/* loaded from: classes3.dex */
public class PostMessageService extends Service {
    public OooOO0O.OooO00o mBinder = new OooOO0O.OooO00o() { // from class: androidx.browser.customtabs.PostMessageService.1
        @Override // com.google.android.exoplayer2.util.OooOO0O
        public void onMessageChannelReady(OooO oooO, Bundle bundle) throws RemoteException {
            oooO.onMessageChannelReady(bundle);
        }

        @Override // com.google.android.exoplayer2.util.OooOO0O
        public void onPostMessage(OooO oooO, String str, Bundle bundle) throws RemoteException {
            oooO.onPostMessage(str, bundle);
        }
    };

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.mBinder;
    }
}
