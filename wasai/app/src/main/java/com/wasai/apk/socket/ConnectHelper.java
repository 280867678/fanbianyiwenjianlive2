package com.wasai.apk.socket;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.p429d.SharedPreferenceHelper;
import com.wasai.apk.p431f.OnCommonListener;
import com.wasai.apk.p436j.C6047k;
import com.wasai.apk.socket.ConnectConfig;

/* loaded from: classes2.dex */
public class ConnectHelper {
    private static ConnectHelper connectHelper;
    private ConnectThread connectThread;
    private volatile ServiceHandler mServiceHandler;
    private OnCommonListener<Boolean> onLineListener;
    private Handler handler = new Handler(Looper.getMainLooper());
    private final int CHECK = 0;
    private final int CONNECT = 1;
    private final long INTERVAL = 10000;

    public static ConnectHelper get() {
        if (connectHelper == null) {
            connectHelper = new ConnectHelper();
        }
        return connectHelper;
    }

    private ConnectHelper() {
    }

    public final synchronized void start() {
        if (this.connectThread == null && AppManager.m4489h().m4491f().t_id != 0) {
            synchronized (ConnectHelper.class) {
                if (this.connectThread == null && AppManager.m4489h().m4491f().t_id != 0) {
                    C6047k.m3851a("start mina");
                    this.connectThread = new ConnectThread("mina", AppManager.m4489h());
                    this.connectThread.start();
                    this.mServiceHandler = new ServiceHandler(this.connectThread.getLooper());
                    this.mServiceHandler.sendEmptyMessage(1);
                }
            }
        }
    }

    public final synchronized void onDestroy() {
        synchronized (ConnectHelper.class) {
            if (this.connectThread != null) {
                this.connectThread.disConnection();
                this.connectThread.quitSafely();
                this.connectThread = null;
            }
            if (this.mServiceHandler != null) {
                this.mServiceHandler.removeCallbacksAndMessages(null);
                this.mServiceHandler = null;
            }
        }
    }

    public final void checkConnect() {
        if ((!get().isRunning() || !get().isConnected()) && AppManager.m4489h().m4491f().t_id != 0) {
            get().resConnect();
            C6047k.m3851a("checkConnect unconnected");
        }
    }

    public final void checkLogin() {
        if (isConnected()) {
            this.connectThread.mManager.sendLoginMsg();
        }
    }

    public final boolean isConnected() {
        ConnectThread connectThread = this.connectThread;
        return (connectThread == null || connectThread.mManager == null || !this.connectThread.mManager.isConnected()) ? false : true;
    }

    public final boolean isRunning() {
        ConnectThread connectThread = this.connectThread;
        return connectThread != null && connectThread.isAlive() && !this.connectThread.isInterrupted() && this.mServiceHandler != null;
    }

    public final void resConnect() {
        if (!isConnected()) {
            synchronized (ConnectHelper.class) {
                if (!isConnected()) {
                    C6047k.m3851a("resConnect");
                    try {
                        if (!isRunning()) {
                            onDestroy();
                            start();
                        } else {
                            this.mServiceHandler.sendEmptyMessage(1);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        onDestroy();
                        start();
                    }
                }
            }
        }
    }

    public final void setOnLineListener(OnCommonListener<Boolean> aVar) {
        this.onLineListener = aVar;
        notifyOnlineState();
    }

    public final void notifyOnlineState() {
        if (this.onLineListener != null) {
            this.handler.post(new Runnable() { // from class: com.wasai.apk.socket.ConnectHelper.1
                @Override // java.lang.Runnable
                public void run() {
                    if (ConnectHelper.this.onLineListener != null) {
                        ConnectHelper.this.onLineListener.mo3663a(Boolean.valueOf(ConnectHelper.this.isConnected()));
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class ConnectThread extends HandlerThread {
        ConnectManager mManager;

        ConnectThread(String str, Context context) {
            super(str);
            this.mManager = new ConnectManager(new ConnectConfig.Builder(context).setIp(SharedPreferenceHelper.m4309r(context)).setReadBufferSize(2048).setConnectionTimeout(20000L).build()) { // from class: com.wasai.apk.socket.ConnectHelper.ConnectThread.1
                @Override // com.wasai.apk.socket.ConnectManager
                public void onConnectChanged() {
                    ConnectHelper.this.notifyOnlineState();
                }

                @Override // com.wasai.apk.socket.ConnectManager
                public void onSessionOpened() {
                    if (ConnectHelper.this.mServiceHandler != null) {
                        ConnectHelper.this.mServiceHandler.removeCallbacksAndMessages(null);
                        ConnectHelper.this.mServiceHandler.sendEmptyMessage(0);
                    }
                }
            };
        }

        ConnectManager getManager() {
            return this.mManager;
        }

        void disConnection() {
            this.mManager.disConnect();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public final class ServiceHandler extends Handler {
        ServiceHandler(Looper looper) {
            super(looper);
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x003b  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x00ac  */
        @Override // android.os.Handler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void handleMessage(android.os.Message r7) {
            /*
                r6 = this;
                int r7 = r7.what
                r0 = 1
                r1 = 10000(0x2710, double:4.9407E-320)
                r3 = 0
                switch(r7) {
                    case 0: goto L_0x00b0;
                    case 1: goto L_0x000b;
                    default: goto L_0x0009;
                }
            L_0x0009:
                goto L_0x00d0
            L_0x000b:
                r7 = 0
                r6.removeCallbacksAndMessages(r7)
                com.wasai.apk.socket.ConnectHelper r7 = com.wasai.apk.socket.ConnectHelper.this     // Catch: Exception -> 0x0033
                com.wasai.apk.socket.ConnectHelper$ConnectThread r7 = com.wasai.apk.socket.ConnectHelper.access$200(r7)     // Catch: Exception -> 0x0033
                com.wasai.apk.socket.ConnectManager r7 = r7.getManager()     // Catch: Exception -> 0x0033
                boolean r4 = r7.isSocketConnect()     // Catch: Exception -> 0x0033
                if (r4 != 0) goto L_0x002c
                com.wasai.apk.socket.ConnectHelper r5 = com.wasai.apk.socket.ConnectHelper.this     // Catch: Exception -> 0x0031
                com.wasai.apk.socket.ConnectHelper$ConnectThread r5 = com.wasai.apk.socket.ConnectHelper.access$200(r5)     // Catch: Exception -> 0x0031
                com.wasai.apk.socket.ConnectManager r5 = r5.getManager()     // Catch: Exception -> 0x0031
                r5.connect()     // Catch: Exception -> 0x0031
            L_0x002c:
                boolean r7 = r7.isSocketConnect()     // Catch: Exception -> 0x0031
                goto L_0x0039
            L_0x0031:
                r7 = move-exception
                goto L_0x0035
            L_0x0033:
                r7 = move-exception
                r4 = 0
            L_0x0035:
                r7.printStackTrace()
                r7 = r4
            L_0x0039:
                if (r7 != 0) goto L_0x00ac
                long r3 = com.wasai.apk.socket.ConnectManager.ConnectTimeOut
                int r7 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                if (r7 < 0) goto L_0x00a6
                java.lang.String r7 = "yxb"
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r2 = "upload fail tcp ip:"
                r1.append(r2)
                com.wasai.apk.base.AppManager r2 = com.wasai.apk.base.AppManager.m4489h()
                java.lang.String r2 = com.wasai.apk.p429d.SharedPreferenceHelper.m4309r(r2)
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                com.wasai.apk.p436j.C6047k.m3849b(r7, r1)
                java.util.HashMap r7 = new java.util.HashMap
                r7.<init>()
                java.lang.String r1 = "ip"
                com.wasai.apk.base.AppManager r2 = com.wasai.apk.base.AppManager.m4489h()
                java.lang.String r2 = com.wasai.apk.p429d.SharedPreferenceHelper.m4309r(r2)
                r7.put(r1, r2)
                java.lang.String r1 = "userId"
                com.wasai.apk.base.AppManager r2 = com.wasai.apk.base.AppManager.m4489h()
                com.wasai.apk.bean.ChatUserInfo r2 = r2.m4491f()
                int r2 = r2.t_id
                java.lang.String r2 = java.lang.String.valueOf(r2)
                r7.put(r1, r2)
                com.zhy.a.a.a.c r1 = com.zhy.p455a.p456a.OkHttpUtils.m387e()
                java.lang.String r2 = com.wasai.apk.p427b.ChatApi.f21906cV
                com.zhy.a.a.a.b r1 = r1.m380a(r2)
                com.zhy.a.a.a.c r1 = (com.zhy.p455a.p456a.p457a.PostFormBuilder) r1
                java.lang.String r2 = "param"
                java.lang.String r7 = com.wasai.apk.p436j.ParamUtil.m3839a(r7)
                com.zhy.a.a.a.c r7 = r1.m377a(r2, r7)
                com.zhy.a.a.d.e r7 = r7.m378a()
                com.wasai.apk.socket.ConnectHelper$ServiceHandler$1 r1 = new com.wasai.apk.socket.ConnectHelper$ServiceHandler$1
                r1.<init>()
                r7.m350b(r1)
            L_0x00a6:
                long r1 = com.wasai.apk.socket.ConnectManager.ConnectTimeOut
                r6.sendEmptyMessageDelayed(r0, r1)
                goto L_0x00d0
            L_0x00ac:
                r6.sendEmptyMessageDelayed(r3, r1)
                goto L_0x00d0
            L_0x00b0:
                r6.removeMessages(r3)
                com.wasai.apk.socket.ConnectHelper r7 = com.wasai.apk.socket.ConnectHelper.this     // Catch: Exception -> 0x00c9
                com.wasai.apk.socket.ConnectHelper$ConnectThread r7 = com.wasai.apk.socket.ConnectHelper.access$200(r7)     // Catch: Exception -> 0x00c9
                com.wasai.apk.socket.ConnectManager r7 = r7.getManager()     // Catch: Exception -> 0x00c9
                if (r7 == 0) goto L_0x00cd
                boolean r7 = r7.isSocketConnect()     // Catch: Exception -> 0x00c9
                if (r7 != 0) goto L_0x00cd
                r6.sendEmptyMessage(r0)     // Catch: Exception -> 0x00c9
                goto L_0x00cd
            L_0x00c9:
                r7 = move-exception
                r7.printStackTrace()
            L_0x00cd:
                r6.sendEmptyMessageDelayed(r3, r1)
            L_0x00d0:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wasai.apk.socket.ConnectHelper.ServiceHandler.handleMessage(android.os.Message):void");
        }
    }
}
