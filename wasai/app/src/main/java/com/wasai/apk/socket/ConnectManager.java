package com.wasai.apk.socket;

import android.content.Context;
import android.os.PowerManager;
import android.text.TextUtils;
import com.p168a.p169a.JSON;
import com.p168a.p169a.JSONObject;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.ChatUserInfo;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p429d.SharedPreferenceHelper;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.C6047k;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.socket.domain.SocketResponse;
import com.wasai.apk.socket.domain.UserLoginReq;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.lang.ref.WeakReference;
import java.net.InetSocketAddress;
import java.nio.charset.Charset;
import java.util.HashMap;
import org.apache.mina.core.service.IoHandlerAdapter;
import org.apache.mina.core.session.IoSession;
import org.apache.mina.filter.codec.ProtocolCodecFilter;
import org.apache.mina.filter.logging.LoggingFilter;
import org.apache.mina.transport.socket.nio.NioSocketConnector;

/* loaded from: classes2.dex */
public class ConnectManager {
    public static final String BROADCAST_ACTION = "com.wasai.apk.socket";
    static long ConnectTimeOut = 0;
    public static final String MESSAGE = "message";

    /* renamed from: ip */
    private String f23243ip;
    private InetSocketAddress mAddress;
    private ConnectConfig mConfig;
    private NioSocketConnector mConnection;
    private WeakReference<Context> mContext;
    private IoSession mSession;
    String TAG = "-socket-";
    private final long TimeOutUnit = 5000;
    private final long MaxTimeOut = 1800000;

    public void onConnectChanged() {
    }

    public void onSessionOpened() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ConnectManager(ConnectConfig connectConfig) {
        this.mContext = new WeakReference<>(connectConfig.getContext());
        this.mConfig = connectConfig;
    }

    private void init() {
        NioSocketConnector nioSocketConnector = this.mConnection;
        if (nioSocketConnector != null) {
            nioSocketConnector.dispose();
            this.mConnection = null;
            this.mSession = null;
        }
        this.f23243ip = SharedPreferenceHelper.m4309r(AppManager.m4489h());
        C6047k.m3849b("yxb", "tcp login ip:" + this.f23243ip);
        if (!TextUtils.isEmpty(this.f23243ip)) {
            this.mAddress = new InetSocketAddress(this.f23243ip, this.mConfig.getPort());
            this.mConnection = new NioSocketConnector();
            this.mConnection.setDefaultRemoteAddress(this.mAddress);
            this.mConnection.getSessionConfig().setReadBufferSize(this.mConfig.getReadBufferSize());
            this.mConnection.getFilterChain().addLast("logger", new LoggingFilter());
            this.mConnection.getFilterChain().addLast("codec", new ProtocolCodecFilter(new ByteArrayCodecFactory(Charset.forName("UTF-8"))));
            WeakReference<Context> weakReference = this.mContext;
            if (weakReference != null) {
                this.mConnection.setHandler(new DefaultHandler(weakReference.get()));
            }
            this.mConnection.setConnectTimeoutMillis(20000L);
            DoKeepAliveFilter doKeepAliveFilter = new DoKeepAliveFilter(new HeartBeatMessageFactory());
            doKeepAliveFilter.setForwardEvent(true);
            this.mConnection.getFilterChain().addLast("heartbeat", doKeepAliveFilter);
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("ip", "");
        hashMap.put("userId", String.valueOf(AppManager.m4489h().m4491f().t_id));
        OkHttpUtils.m387e().m380a(ChatApi.f21906cV).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<String[]>>() { // from class: com.wasai.apk.socket.ConnectManager.1
            public void onResponse(BaseResponse<String[]> baseResponse, int i) {
                if (baseResponse != null && baseResponse.m_istatus == 1) {
                    String[] strArr = baseResponse.m_object;
                    if (strArr.length > 0 && !TextUtils.isEmpty(strArr[0])) {
                        ConnectManager.this.f23243ip = strArr[0];
                        ConnectManager connectManager = ConnectManager.this;
                        connectManager.mAddress = new InetSocketAddress(connectManager.f23243ip, ConnectManager.this.mConfig.getPort());
                        ConnectManager.this.mConnection = new NioSocketConnector();
                        ConnectManager.this.mConnection.setDefaultRemoteAddress(ConnectManager.this.mAddress);
                        ConnectManager.this.mConnection.getSessionConfig().setReadBufferSize(ConnectManager.this.mConfig.getReadBufferSize());
                        ConnectManager.this.mConnection.getFilterChain().addLast("logger", new LoggingFilter());
                        ConnectManager.this.mConnection.getFilterChain().addLast("codec", new ProtocolCodecFilter(new ByteArrayCodecFactory(Charset.forName("UTF-8"))));
                        if (ConnectManager.this.mContext != null) {
                            NioSocketConnector nioSocketConnector2 = ConnectManager.this.mConnection;
                            ConnectManager connectManager2 = ConnectManager.this;
                            nioSocketConnector2.setHandler(new DefaultHandler((Context) connectManager2.mContext.get()));
                        }
                        ConnectManager.this.mConnection.setConnectTimeoutMillis(20000L);
                        DoKeepAliveFilter doKeepAliveFilter2 = new DoKeepAliveFilter(new HeartBeatMessageFactory());
                        doKeepAliveFilter2.setForwardEvent(true);
                        ConnectManager.this.mConnection.getFilterChain().addLast("heartbeat", doKeepAliveFilter2);
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class DefaultHandler extends IoHandlerAdapter {
        private Context context;

        DefaultHandler(Context context) {
            this.context = context;
        }

        @Override // org.apache.mina.core.service.IoHandlerAdapter, org.apache.mina.core.service.IoHandler
        public void sessionOpened(IoSession ioSession) {
            C6047k.m3849b(ConnectManager.this.TAG, "sessionOpened");
            ConnectManager.this.mSession = ioSession;
            ConnectManager.this.sendLoginMsg();
            ConnectManager.this.onSessionOpened();
        }

        @Override // org.apache.mina.core.service.IoHandlerAdapter, org.apache.mina.core.service.IoHandler
        public void sessionClosed(IoSession ioSession) {
            C6047k.m3849b(ConnectManager.this.TAG, "sessionClosed");
            ConnectManager.this.mSession = null;
            ConnectManager.this.onConnectChanged();
        }

        @Override // org.apache.mina.core.service.IoHandlerAdapter, org.apache.mina.core.service.IoHandler
        public void messageReceived(IoSession ioSession, Object obj) {
            if (this.context != null) {
                String trim = obj.toString().trim();
                String str = ConnectManager.this.TAG;
                C6047k.m3849b(str, "messageReceived: " + trim);
                if (!TextUtils.isEmpty(trim)) {
                    try {
                        SocketResponse socketResponse = (SocketResponse) JSON.m17440a(trim, SocketResponse.class);
                        if (socketResponse.mid == 30002) {
                            C6047k.m3849b(ConnectManager.this.TAG, "connect done");
                            ConnectManager.ConnectTimeOut = 0L;
                            ConnectManager.this.onConnectChanged();
                            C6047k.m3849b("yxb", "tcp LOGIN_SUCCESS:" + ConnectManager.this.f23243ip);
                            SharedPreferenceHelper.m4314m(AppManager.m4489h(), ConnectManager.this.f23243ip);
                            return;
                        }
                        ConnectManager.this.openPage(this.context, trim, socketResponse);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }

    public final void sendLoginMsg() {
        C6047k.m3849b(this.TAG, "sendLoginMsg");
        ChatUserInfo f = AppManager.m4489h().m4491f();
        if (this.mSession != null && f.t_id != 0) {
            UserLoginReq userLoginReq = new UserLoginReq();
            userLoginReq.setUserId(f.t_id);
            userLoginReq.setT_is_vip(f.t_is_vip);
            userLoginReq.setT_role(f.t_role);
            userLoginReq.setT_sex(f.t_sex);
            userLoginReq.setMid(30001);
            this.mSession.write(JSONObject.m17447a(userLoginReq));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void connect() {
        if (AppManager.m4489h().m4491f().t_id == 0) {
            C6047k.m3849b(this.TAG, "connect unavailable...");
            return;
        }
        C6047k.m3849b(this.TAG, "connect");
        onConnectChanged();
        try {
            init();
            this.mConnection.connect().awaitUninterruptibly();
        } catch (Exception e) {
            e.printStackTrace();
        }
        setTimeOut();
    }

    private void setTimeOut() {
        if (!isSocketConnect()) {
            ConnectTimeOut += 5000;
            if (ConnectTimeOut >= 1800000) {
                ConnectTimeOut = 1800000L;
            }
            C6047k.m3849b(this.TAG, "resetTimeOut: " + ConnectTimeOut);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void disConnect() {
        NioSocketConnector nioSocketConnector = this.mConnection;
        if (nioSocketConnector != null) {
            nioSocketConnector.dispose();
            this.mConnection = null;
        }
        this.mSession = null;
        this.mAddress = null;
        this.mContext = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isSocketConnect() {
        IoSession ioSession = this.mSession;
        return ioSession != null && ioSession.isActive() && this.mSession.isConnected();
    }

    public final boolean isConnected() {
        return isSocketConnect();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(10:36|3|(4:8|(2:10|(1:14))(2:15|(3:19|(1:21)(1:22)|23))|35|34)|24|(1:26)(1:27)|28|38|29|35|34) */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0095, code lost:
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0096, code lost:
        r7.printStackTrace();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void openPage(android.content.Context r7, java.lang.String r8, com.wasai.apk.socket.domain.SocketResponse r9) {
        /*
            r6 = this;
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r1 = "com.wasai.apk.socket"
            r0.<init>(r1)
            java.lang.String r1 = "message"
            r0.putExtra(r1, r8)
            r7.sendBroadcast(r0)
            int r8 = r9.mid     // Catch: Exception -> 0x009a
            r0 = 30004(0x7534, float:4.2045E-41)
            r1 = 1
            r2 = 0
            r3 = 30008(0x7538, float:4.205E-41)
            if (r8 == r0) goto L_0x0056
            int r8 = r9.mid     // Catch: Exception -> 0x009a
            if (r8 != r3) goto L_0x001e
            goto L_0x0056
        L_0x001e:
            int r8 = r9.mid     // Catch: Exception -> 0x009a
            r0 = 30012(0x753c, float:4.2056E-41)
            if (r8 != r0) goto L_0x0039
            java.lang.String r7 = r9.msgContent     // Catch: Exception -> 0x009a
            com.wasai.apk.base.AppManager r8 = com.wasai.apk.base.AppManager.m4489h()     // Catch: Exception -> 0x009a
            if (r8 == 0) goto L_0x009e
            boolean r8 = android.text.TextUtils.isEmpty(r7)     // Catch: Exception -> 0x009a
            if (r8 != 0) goto L_0x009e
            com.wasai.apk.base.AppManager r8 = com.wasai.apk.base.AppManager.m4489h()     // Catch: Exception -> 0x009a
            r8.f22024a = r7     // Catch: Exception -> 0x009a
            goto L_0x009e
        L_0x0039:
            int r8 = r9.mid     // Catch: Exception -> 0x009a
            r0 = 30016(0x7540, float:4.2061E-41)
            if (r8 == r0) goto L_0x0045
            int r8 = r9.mid     // Catch: Exception -> 0x009a
            r3 = 30015(0x753f, float:4.206E-41)
            if (r8 != r3) goto L_0x009e
        L_0x0045:
            r6.screenOn()     // Catch: Exception -> 0x009a
            int r8 = r9.connectUserId     // Catch: Exception -> 0x009a
            int r3 = r9.roomId     // Catch: Exception -> 0x009a
            int r9 = r9.mid     // Catch: Exception -> 0x009a
            if (r9 != r0) goto L_0x0051
            goto L_0x0052
        L_0x0051:
            r1 = 0
        L_0x0052:
            com.wasai.apk.activity.AudioChatActivity.startReceive(r7, r8, r3, r1)     // Catch: Exception -> 0x009a
            goto L_0x009e
        L_0x0056:
            r6.screenOn()     // Catch: Exception -> 0x009a
            int r8 = r9.roomId     // Catch: Exception -> 0x009a
            int r0 = r9.connectUserId     // Catch: Exception -> 0x009a
            android.content.Intent r4 = new android.content.Intent     // Catch: Exception -> 0x009a
            java.lang.Class<com.wasai.apk.activity.WaitActorActivity> r5 = com.wasai.apk.activity.WaitActorActivity.class
            r4.<init>(r7, r5)     // Catch: Exception -> 0x009a
            r5 = 268435456(0x10000000, float:2.5243549E-29)
            r4.addFlags(r5)     // Catch: Exception -> 0x009a
            java.lang.String r5 = "room_id"
            r4.putExtra(r5, r8)     // Catch: Exception -> 0x009a
            java.lang.String r5 = "pass_user_id"
            r4.putExtra(r5, r0)     // Catch: Exception -> 0x009a
            java.lang.String r0 = "room_id"
            r4.putExtra(r0, r8)     // Catch: Exception -> 0x009a
            java.lang.String r8 = "is_link_user"
            int r9 = r9.mid     // Catch: Exception -> 0x009a
            if (r9 != r3) goto L_0x007f
            goto L_0x0080
        L_0x007f:
            r1 = 0
        L_0x0080:
            r4.putExtra(r8, r1)     // Catch: Exception -> 0x009a
            java.util.UUID r8 = java.util.UUID.randomUUID()     // Catch: CanceledException -> 0x0095, Exception -> 0x009a
            int r8 = r8.hashCode()     // Catch: CanceledException -> 0x0095, Exception -> 0x009a
            r9 = 134217728(0x8000000, float:3.85186E-34)
            android.app.PendingIntent r7 = android.app.PendingIntent.getActivity(r7, r8, r4, r9)     // Catch: CanceledException -> 0x0095, Exception -> 0x009a
            r7.send()     // Catch: CanceledException -> 0x0095, Exception -> 0x009a
            goto L_0x009e
        L_0x0095:
            r7 = move-exception
            r7.printStackTrace()     // Catch: Exception -> 0x009a
            goto L_0x009e
        L_0x009a:
            r7 = move-exception
            r7.printStackTrace()
        L_0x009e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wasai.apk.socket.ConnectManager.openPage(android.content.Context, java.lang.String, com.wasai.apk.socket.domain.SocketResponse):void");
    }

    private void screenOn() {
        try {
            PowerManager powerManager = (PowerManager) AppManager.m4489h().getSystemService("power");
            if (!powerManager.isInteractive()) {
                PowerManager.WakeLock newWakeLock = powerManager.newWakeLock(268435466, "app:bright");
                newWakeLock.acquire(1000L);
                newWakeLock.release();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
