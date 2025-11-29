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
import androidx.annotation.NonNull;
import com.coloros.ocs.base.common.api.Api;
import com.coloros.ocs.base.common.api.ColorApi;
import com.coloros.ocs.base.common.api.TaskListenerHolder;
import com.coloros.ocs.base.internal.ClientSettings;
import com.coloros.ocs.base.task.TaskImpl;
import com.coloros.ocs.mediaunit.IKaraokeService;
import java.util.ArrayList;

public final class MediaUnitClient extends ColorApi<Api.ApiOptions.NoOptions, MediaUnitClient> {
    private static final Api<Api.ApiOptions.NoOptions> API = new Api<>("MediaClient.API", CLIENT_BUILDER, CLIENT_KEY);
    private static final String BIND_SERVICE_ACTION = "com.coloros.opencapabilityservice";
    private static final String BIND_SERVICE_NAME = "com.coloros.ocs.opencapabilityservice.capability.karaoke.KaraokeService";
    private static final String BIND_SERVICE_PACKAGE_NAME = "com.coloros.ocs.opencapabilityservice";
    private static final Api.AbstractClientBuilder<MediaClient, Api.ApiOptions.NoOptions> CLIENT_BUILDER = new MediaClientBuilder();
    private static final Api.ClientKey<MediaClient> CLIENT_KEY = new Api.ClientKey<>();
    private static final String TAG = "MediaUnitClientImpl";
    private static MediaUnitClient sMediaUnitClient;
    private ServiceConnection mConnection;
    private Context mContext;
    private final IBinder mICallBack = new Binder();
    private IKaraokeService mService;

    @Override // com.coloros.ocs.base.common.api.ColorApi
    public int getVersion() {
        return 0;
    }

    @Override // com.coloros.ocs.base.common.api.ColorApi
    public boolean hasFeature(String str) {
        return true;
    }

    /* access modifiers changed from: protected */
    @Override // com.coloros.ocs.base.common.api.ColorApi
    public void init() {
    }

    private MediaUnitClient(@NonNull Context context) {
        super(context, API, (Api.ApiOptions) null, new ClientSettings(context.getPackageName(), 1, new ArrayList()));
        this.mContext = context;
        init();
    }

    protected static synchronized MediaUnitClient initialize(@NonNull Context context) {
        synchronized (MediaUnitClient.class) {
            if (sMediaUnitClient != null) {
                return sMediaUnitClient;
            }
            checkRuntimeEnvironment(context);
            return sMediaUnitClient;
        }
    }

    private static void checkRuntimeEnvironment(@NonNull Context context) {
        sMediaUnitClient = new MediaUnitClient(context);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void bindService() {
        this.mConnection = new ServiceConnection() {
            /* class com.coloros.ocs.mediaunit.MediaUnitClient.AnonymousClass1 */

            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                MediaUnitClient.this.mService = IKaraokeService.Stub.asInterface(iBinder);
                try {
                    MediaUnitClient.this.mService.requestAudioLoopback(MediaUnitClient.this.mICallBack, MediaUnitClient.this.mContext.getPackageName());
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }

            public void onServiceDisconnected(ComponentName componentName) {
                MediaUnitClient.this.mService = null;
            }
        };
        Intent intent = new Intent(BIND_SERVICE_ACTION);
        intent.setComponent(new ComponentName(BIND_SERVICE_PACKAGE_NAME, BIND_SERVICE_NAME));
        this.mContext.bindService(intent, this.mConnection, 1);
    }

    public int requestAudioLoopback() {
        Log.i(TAG, "requestAudioLoopback " + this.mICallBack);
        doRegisterListener(Looper.myLooper(), new TaskListenerHolder.SuccessNotifier<Void>() {
            /* class com.coloros.ocs.mediaunit.MediaUnitClient.AnonymousClass2 */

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
        }, new TaskListenerHolder.FailureNotifier<Void>() {
            /* class com.coloros.ocs.mediaunit.MediaUnitClient.AnonymousClass3 */

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.coloros.ocs.base.task.TaskImpl, int, java.lang.String] */
            @Override // com.coloros.ocs.base.common.api.TaskListenerHolder.FailureNotifier
            public void onNotifyListenerFailed(TaskImpl<Void> taskImpl, int i, String str) {
                Log.e(MediaUnitClient.TAG, "errorCode -- " + i);
            }
        });
        return 0;
    }

    public int abandonAudioLoopback() {
        doRegisterListener(Looper.myLooper(), new TaskListenerHolder.SuccessNotifier<Void>() {
            /* class com.coloros.ocs.mediaunit.MediaUnitClient.AnonymousClass4 */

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
        }, new TaskListenerHolder.FailureNotifier<Void>() {
            /* class com.coloros.ocs.mediaunit.MediaUnitClient.AnonymousClass5 */

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.coloros.ocs.base.task.TaskImpl, int, java.lang.String] */
            @Override // com.coloros.ocs.base.common.api.TaskListenerHolder.FailureNotifier
            public void onNotifyListenerFailed(TaskImpl<Void> taskImpl, int i, String str) {
                Log.e(MediaUnitClient.TAG, "errorCode -- " + i);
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
