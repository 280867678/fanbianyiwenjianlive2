package com.wasai.apk.socket;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.ServiceNumBean;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p429d.RecordUploader;
import com.wasai.apk.p429d.SharedPreferenceHelper;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.C6047k;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.ttt.QiNiuChecker;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.HashMap;

/* loaded from: classes2.dex */
public class ConnectService extends Service {
    private final int CHECK = 0;
    private final long INTERVAL = 10000;
    private HandlerThread connectThread;
    private volatile ServiceHandler mServiceHandler;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (Build.VERSION.SDK_INT >= 26) {
            String str = getPackageName() + ".channelid";
            NotificationChannel notificationChannel = new NotificationChannel(str, getPackageName() + ".channel", 4);
            NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
            if (notificationManager != null) {
                notificationManager.createNotificationChannel(notificationChannel);
            }
            startForeground(1, new Notification.Builder(getApplicationContext(), str).build());
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        if (this.connectThread == null) {
            this.connectThread = new HandlerThread("live");
            this.connectThread.start();
            this.mServiceHandler = new ServiceHandler(this.connectThread.getLooper());
            this.mServiceHandler.sendEmptyMessageDelayed(0, 10000L);
            this.mServiceHandler.post(new Runnable() { // from class: com.wasai.apk.socket.ConnectService.1
                @Override // java.lang.Runnable
                public void run() {
                    AppManager.m4489h().m4485l();
                    AppManager.m4489h().m4484m();
                    ConnectService.this.getQQNumber();
                    RecordUploader.m4365a().m4362b();
                    QiNiuChecker.m3683a().m3673b();
                }
            });
        }
        C6047k.m3851a(" -------------服务 onStartCommand");
        startConnect();
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getQQNumber() {
        C6047k.m3851a(" -------------服务 getQQNumber");
        HashMap hashMap = new HashMap();
        hashMap.put("userId", Integer.valueOf(AppManager.m4489h().m4491f().t_id));
        OkHttpUtils.m387e().m380a(ChatApi.f21848bQ).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<ServiceNumBean>>() { // from class: com.wasai.apk.socket.ConnectService.2
            public void onResponse(BaseResponse<ServiceNumBean> baseResponse, int i) {
                if (baseResponse != null && baseResponse.m_istatus == 1 && !TextUtils.isEmpty(baseResponse.m_object.t_service_qq)) {
                    String str = baseResponse.m_object.t_service_qq;
                    C6047k.m3851a("QQ客服: " + str);
                    String h = SharedPreferenceHelper.m4325h(ConnectService.this.getApplicationContext());
                    if (!TextUtils.isEmpty(str) && !h.equals(str)) {
                        SharedPreferenceHelper.m4328f(ConnectService.this.getApplicationContext(), str);
                    }
                }
            }
        });
    }

    private void startConnect() {
        ConnectHelper.get().start();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        HandlerThread handlerThread = this.connectThread;
        if (handlerThread != null) {
            handlerThread.quit();
            this.connectThread = null;
        }
    }

    /* loaded from: classes2.dex */
    class ServiceHandler extends Handler {
        ServiceHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            ConnectService.this.mServiceHandler.sendEmptyMessageDelayed(0, 10000L);
        }
    }
}
