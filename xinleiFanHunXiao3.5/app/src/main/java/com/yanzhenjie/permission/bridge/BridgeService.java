package com.yanzhenjie.permission.bridge;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.yanzhenjie.permission.bridge.IBridge;
import com.yanzhenjie.permission.source.ContextSource;
import com.yanzhenjie.permission.source.Source;

/* loaded from: classes10.dex */
public class BridgeService extends Service {
    private IBridge.Stub mStub = new IBridge.Stub() { // from class: com.yanzhenjie.permission.bridge.BridgeService.1
        private Source mSource;

        {
            this.mSource = new ContextSource(BridgeService.this);
        }

        @Override // com.yanzhenjie.permission.bridge.IBridge
        public void requestAppDetails(String str) throws RemoteException {
            BridgeActivity.requestAppDetails(this.mSource, str);
        }

        @Override // com.yanzhenjie.permission.bridge.IBridge
        public void requestPermission(String str, String[] strArr) throws RemoteException {
            BridgeActivity.requestPermission(this.mSource, str, strArr);
        }

        @Override // com.yanzhenjie.permission.bridge.IBridge
        public void requestInstall(String str) throws RemoteException {
            BridgeActivity.requestInstall(this.mSource, str);
        }

        @Override // com.yanzhenjie.permission.bridge.IBridge
        public void requestOverlay(String str) throws RemoteException {
            BridgeActivity.requestOverlay(this.mSource, str);
        }

        @Override // com.yanzhenjie.permission.bridge.IBridge
        public void requestAlertWindow(String str) throws RemoteException {
            BridgeActivity.requestAlertWindow(this.mSource, str);
        }

        @Override // com.yanzhenjie.permission.bridge.IBridge
        public void requestNotify(String str) throws RemoteException {
            BridgeActivity.requestNotify(this.mSource, str);
        }

        @Override // com.yanzhenjie.permission.bridge.IBridge
        public void requestNotificationListener(String str) throws RemoteException {
            BridgeActivity.requestNotificationListener(this.mSource, str);
        }

        @Override // com.yanzhenjie.permission.bridge.IBridge
        public void requestWriteSetting(String str) throws RemoteException {
            BridgeActivity.requestWriteSetting(this.mSource, str);
        }
    };

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        return this.mStub.asBinder();
    }
}
