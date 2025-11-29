package com.coloros.ocs.mediaunit;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Binder;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.coloros.ocs.base.common.api.Api;
import com.coloros.ocs.base.common.api.ColorApi;
import com.coloros.ocs.base.common.api.TaskListenerHolder;
import com.coloros.ocs.base.internal.ClientSettings;
import com.coloros.ocs.base.task.TaskImpl;
import com.coloros.ocs.mediaunit.IKaraokeService;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class MediaUnitClient extends ColorApi<Object, MediaUnitClient> {
    private static MediaUnitClient sMediaUnitClient;
    private ServiceConnection mConnection;
    private Context mContext;
    private final IBinder mICallBack = new Binder();
    private IKaraokeService mService;
    private static final Api.ClientKey<MediaClient> CLIENT_KEY = new Api.ClientKey<>();
    private static final Api.AbstractClientBuilder<MediaClient, Object> CLIENT_BUILDER = new MediaClientBuilder();
    private static final Api<Object> API = new Api<>("MediaClient.API", CLIENT_BUILDER, CLIENT_KEY);

    protected void init() {
    }

    private MediaUnitClient(Context context) {
        super(context, API, null, new ClientSettings(context.getPackageName(), 1, new ArrayList()));
        this.mContext = context;
        init();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static synchronized MediaUnitClient initialize(Context context) {
        synchronized (MediaUnitClient.class) {
            if (sMediaUnitClient != null) {
                return sMediaUnitClient;
            }
            checkRuntimeEnvironment(context);
            return sMediaUnitClient;
        }
    }

    private static void checkRuntimeEnvironment(Context context) {
        sMediaUnitClient = new MediaUnitClient(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bindService() {
        this.mConnection = new ServiceConnection() { // from class: com.coloros.ocs.mediaunit.MediaUnitClient.1
            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                MediaUnitClient.this.mService = IKaraokeService.Stub.asInterface(iBinder);
                try {
                    MediaUnitClient.this.mService.requestAudioLoopback(MediaUnitClient.this.mICallBack, MediaUnitClient.this.mContext.getPackageName());
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                MediaUnitClient.this.mService = null;
            }
        };
        Intent intent = new Intent("com.coloros.opencapabilityservice");
        intent.setComponent(new ComponentName("com.coloros.ocs.opencapabilityservice", "com.coloros.ocs.opencapabilityservice.capability.karaoke.KaraokeService"));
        this.mContext.bindService(intent, this.mConnection, 1);
    }

    public int requestAudioLoopback() {
        Log.i("MediaUnitClientImpl", "requestAudioLoopback " + this.mICallBack);
        doRegisterListener(Looper.myLooper(), new TaskListenerHolder.SuccessNotifier<Void>() { // from class: com.coloros.ocs.mediaunit.MediaUnitClient.2
            @Override // com.coloros.ocs.base.common.api.TaskListenerHolder.SuccessNotifier
            public void notifyListener(TaskImpl<Void> taskImpl) {
                if (MediaUnitClient.this.mService == null) {
                    MediaUnitClient.this.bindService();
                    return;
                }
                try {
                    MediaUnitClient.this.mService.requestAudioLoopback(MediaUnitClient.this.mICallBack, MediaUnitClient.this.mContext.getPackageName());
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        }, new TaskListenerHolder.FailureNotifier<Void>(this) { // from class: com.coloros.ocs.mediaunit.MediaUnitClient.3
            @Override // com.coloros.ocs.base.common.api.TaskListenerHolder.FailureNotifier
            public void onNotifyListenerFailed(TaskImpl<Void> taskImpl, int i, String str) {
                Log.e("MediaUnitClientImpl", "errorCode -- " + i);
            }
        });
        return 0;
    }

    public int abandonAudioLoopback() {
        doRegisterListener(Looper.myLooper(), new TaskListenerHolder.SuccessNotifier<Void>() { // from class: com.coloros.ocs.mediaunit.MediaUnitClient.4
            @Override // com.coloros.ocs.base.common.api.TaskListenerHolder.SuccessNotifier
            public void notifyListener(TaskImpl<Void> taskImpl) {
                if (MediaUnitClient.this.mService != null) {
                    try {
                        MediaUnitClient.this.mService.abandonAudioLoopback(MediaUnitClient.this.mContext.getPackageName());
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                }
            }
        }, new TaskListenerHolder.FailureNotifier<Void>(this) { // from class: com.coloros.ocs.mediaunit.MediaUnitClient.5
            @Override // com.coloros.ocs.base.common.api.TaskListenerHolder.FailureNotifier
            public void onNotifyListenerFailed(TaskImpl<Void> taskImpl, int i, String str) {
                Log.e("MediaUnitClientImpl", "errorCode -- " + i);
            }
        });
        return 0;
    }

    private void destroy() {
        this.mContext.unbindService(this.mConnection);
    }

    public static void release() {
        sMediaUnitClient.destroy();
    }
}
