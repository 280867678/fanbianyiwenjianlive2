package p067e.p304t.p305a.p449j.p451b;

import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.blankj.utilcode.util.NetworkUtils;
import com.example.websocket.com.neovisionaries.p012ws.client.WebSocket;
import com.example.websocket.com.neovisionaries.p012ws.client.WebSocketAdapter;
import com.example.websocket.com.neovisionaries.p012ws.client.WebSocketException;
import com.example.websocket.com.neovisionaries.p012ws.client.WebSocketFactory;
import com.example.websocket.com.neovisionaries.p012ws.client.WebSocketFrame;
import com.slzhibo.library.http.utils.EncryptUtil;
import com.slzhibo.library.model.GiftItemEntity;
import com.slzhibo.library.model.SendMessageEntity;
import com.slzhibo.library.websocket.nvwebsocket.WsStatus;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import p067e.p304t.p305a.p432i.CommonTransferUtils;
import p067e.p304t.p305a.p432i.LogManager;
import p067e.p304t.p305a.p449j.p450a.BackgroundSocketCallBack;
import p067e.p304t.p305a.p449j.p450a.OnWebSocketStatusListener;
import p067e.p304t.p305a.p449j.p451b.WsManager;
import p481f.p482a.Observable;
import p481f.p482a.p483a0.Consumer;
import p481f.p482a.p501f0.Schedulers;
import p481f.p482a.p507y.Disposable;

/* renamed from: e.t.a.j.b.f */
/* loaded from: classes2.dex */
public class WsManager {

    /* renamed from: a */
    public volatile long f20342a;

    /* renamed from: b */
    public WsStatus f20343b;

    /* renamed from: c */
    public WebSocket f20344c;

    /* renamed from: d */
    public Handler f20345d;

    /* renamed from: e */
    public HandlerThread f20346e;

    /* renamed from: f */
    public AtomicInteger f20347f;

    /* renamed from: g */
    public boolean f20348g;

    /* renamed from: h */
    public String f20349h;

    /* renamed from: i */
    public WsReceiver f20350i;

    /* renamed from: j */
    public WsSender f20351j;

    /* renamed from: k */
    public boolean f20352k;

    /* renamed from: l */
    public OnWebSocketStatusListener f20353l;

    /* renamed from: m */
    public BackgroundSocketCallBack f20354m;

    /* renamed from: n */
    public boolean f20355n;

    /* renamed from: o */
    public Disposable f20356o;

    /* renamed from: p */
    public Disposable f20357p;

    /* renamed from: q */
    public Disposable f20358q;

    /* renamed from: r */
    public ScheduledExecutorService f20359r;

    /* renamed from: s */
    public Runnable f20360s;

    /* compiled from: WsManager.java */
    /* renamed from: e.t.a.j.b.f$a */
    /* loaded from: classes2.dex */
    public class RunnableC6073a implements Runnable {
        public RunnableC6073a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            WsManager.this.m1033c();
            try {
                WsManager.this.f20344c = new WebSocketFactory().createSocket(WsManager.this.f20349h, 30000).setFrameQueueSize(5).addListener(new C6075c()).connectAsynchronously();
            } catch (IOException e) {
                e.printStackTrace();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* compiled from: WsManager.java */
    /* renamed from: e.t.a.j.b.f$b */
    /* loaded from: classes2.dex */
    public static class C6074b {

        /* renamed from: a */
        public static final WsManager f20362a = new WsManager(null);
    }

    /* compiled from: WsManager.java */
    /* renamed from: e.t.a.j.b.f$c */
    /* loaded from: classes2.dex */
    public class C6075c extends WebSocketAdapter {
        public C6075c() {
        }

        /* renamed from: a */
        public /* synthetic */ void m1001a(Long l) throws Exception {
            WsManager.this.m1012k();
        }

        /* renamed from: b */
        public /* synthetic */ void m1000b(Long l) throws Exception {
            WsManager.this.m1012k();
        }

        @Override // com.example.websocket.com.neovisionaries.p012ws.client.WebSocketAdapter, com.example.websocket.com.neovisionaries.p012ws.client.WebSocketListener
        public void onConnectError(WebSocket webSocket, WebSocketException webSocketException) throws Exception {
            super.onConnectError(webSocket, webSocketException);
            WsManager.this.m1048a(WsStatus.CONNECT_FAIL);
            if (WsManager.this.f20353l != null) {
                WsManager.this.f20353l.mo1081a(WsManager.this.f20355n, webSocketException.getLocalizedMessage());
            }
            if (!WsManager.this.f20352k) {
                WsManager.this.f20358q = Observable.m477e(2L, TimeUnit.SECONDS).m494b(new Consumer() { // from class: e.t.a.j.b.a
                    @Override // p481f.p482a.p483a0.Consumer
                    public final void accept(Object obj) {
                        WsManager.C6075c.this.m1001a((Long) obj);
                    }
                });
            }
        }

        @Override // com.example.websocket.com.neovisionaries.p012ws.client.WebSocketAdapter, com.example.websocket.com.neovisionaries.p012ws.client.WebSocketListener
        public void onConnected(WebSocket webSocket, Map<String, List<String>> map) throws Exception {
            super.onConnected(webSocket, map);
            WsManager.this.m1008m();
            WsManager.this.m1048a(WsStatus.CONNECT_SUCCESS);
            WsManager.this.m1051a();
            if (WsManager.this.f20353l != null) {
                WsManager.this.f20353l.mo1082a(WsManager.this.f20355n);
            }
        }

        @Override // com.example.websocket.com.neovisionaries.p012ws.client.WebSocketAdapter, com.example.websocket.com.neovisionaries.p012ws.client.WebSocketListener
        public void onDisconnected(WebSocket webSocket, WebSocketFrame webSocketFrame, WebSocketFrame webSocketFrame2, boolean z) throws Exception {
            WsManager.this.m1048a(WsStatus.CONNECT_FAIL);
            if (!WsManager.this.f20352k) {
                if (WsManager.this.f20353l != null) {
                    WsManager.this.f20353l.mo1081a(WsManager.this.f20355n, "onDisconnected");
                }
                WsManager.this.f20357p = Observable.m477e(2L, TimeUnit.SECONDS).m494b(new Consumer() { // from class: e.t.a.j.b.b
                    @Override // p481f.p482a.p483a0.Consumer
                    public final void accept(Object obj) {
                        WsManager.C6075c.this.m1000b((Long) obj);
                    }
                });
            } else if (WsManager.this.f20353l != null) {
                WsManager.this.f20353l.onClose();
            }
            super.onDisconnected(webSocket, webSocketFrame, webSocketFrame2, z);
        }

        @Override // com.example.websocket.com.neovisionaries.p012ws.client.WebSocketAdapter, com.example.websocket.com.neovisionaries.p012ws.client.WebSocketListener
        public void onTextMessage(WebSocket webSocket, String str) throws Exception {
            super.onTextMessage(webSocket, str);
            if (WsManager.this.f20350i != null) {
                String DESDecrypt = EncryptUtil.DESDecrypt(CommonTransferUtils.m1583a().f20073d, str);
                WsManager.this.f20350i.m996a(DESDecrypt);
                LogManager.m1149a("socket 接收：" + DESDecrypt);
            }
        }
    }

    public /* synthetic */ WsManager(RunnableC6073a aVar) {
        this();
    }

    /* renamed from: r */
    public static WsManager m1003r() {
        return C6074b.f20362a;
    }

    /* renamed from: h */
    public /* synthetic */ void m1018h() {
        if (this.f20351j != null && m1027e() == WsStatus.CONNECT_SUCCESS) {
            this.f20351j.m987a("ping");
        }
    }

    /* renamed from: i */
    public void m1016i() {
        WsReceiver gVar = this.f20350i;
        if (gVar != null) {
            gVar.m993c();
        }
    }

    /* renamed from: j */
    public void m1014j() {
        this.f20348g = true;
        WsReceiver gVar = this.f20350i;
        if (gVar != null) {
            gVar.m992d();
        }
    }

    /* renamed from: k */
    public void m1012k() {
        if (!NetworkUtils.m21364c()) {
            this.f20347f.set(0);
            m1048a(WsStatus.CONNECT_FAIL);
            OnWebSocketStatusListener bVar = this.f20353l;
            if (bVar != null) {
                bVar.mo1080b();
            }
        } else if (m1027e() == WsStatus.CONNECT_FAIL) {
            m1005p();
            this.f20347f.incrementAndGet();
            if (this.f20347f.get() > 1) {
                OnWebSocketStatusListener bVar2 = this.f20353l;
                if (bVar2 != null) {
                    bVar2.mo1080b();
                    return;
                }
                return;
            }
            m1048a(WsStatus.CONNECTING);
            this.f20355n = true;
            if (this.f20353l != null) {
                m1033c();
                this.f20353l.mo1083a();
            }
        }
    }

    /* renamed from: l */
    public void m1010l() {
        this.f20347f.set(0);
    }

    /* renamed from: m */
    public final void m1008m() {
        if (m1021g()) {
            this.f20359r = new ScheduledThreadPoolExecutor(1);
            this.f20359r.scheduleAtFixedRate(new Runnable() { // from class: e.t.a.j.b.d
                @Override // java.lang.Runnable
                public final void run() {
                    WsManager.this.m1018h();
                }
            }, 0L, this.f20342a, TimeUnit.MILLISECONDS);
        }
    }

    /* renamed from: n */
    public void m1007n() {
        ScheduledExecutorService scheduledExecutorService = this.f20359r;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdown();
        }
    }

    /* renamed from: o */
    public final void m1006o() {
        if (this.f20351j == null) {
            this.f20351j = new WsSender(this);
            this.f20351j.m989a();
        }
        if (this.f20350i == null) {
            this.f20350i = new WsReceiver(this);
            this.f20350i.m991e();
        }
        HandlerThread handlerThread = this.f20346e;
        if (handlerThread == null || !handlerThread.isAlive()) {
            this.f20346e = new HandlerThread("reConn");
            this.f20346e.setPriority(4);
            this.f20346e.start();
            this.f20345d = new Handler(this.f20346e.getLooper());
        }
    }

    /* renamed from: p */
    public final void m1005p() {
        m1007n();
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0056, code lost:
        if (r4.f20353l != null) goto L_0x0069;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0067, code lost:
        if (r4.f20353l == null) goto L_0x006b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0069, code lost:
        r4.f20353l = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006b, code lost:
        m1033c();
        r4.f20352k = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0070, code lost:
        return;
     */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m1004q() {
        /*
            r4 = this;
            r0 = 1
            r1 = 0
            f.a.y.b r2 = r4.f20356o     // Catch: all -> 0x0059, Exception -> 0x005b
            r4.m1043a(r2)     // Catch: all -> 0x0059, Exception -> 0x005b
            r4.f20356o = r1     // Catch: all -> 0x0059, Exception -> 0x005b
            f.a.y.b r2 = r4.f20357p     // Catch: all -> 0x0059, Exception -> 0x005b
            r4.m1043a(r2)     // Catch: all -> 0x0059, Exception -> 0x005b
            f.a.y.b r2 = r4.f20358q     // Catch: all -> 0x0059, Exception -> 0x005b
            r4.m1043a(r2)     // Catch: all -> 0x0059, Exception -> 0x005b
            android.os.HandlerThread r2 = r4.f20346e     // Catch: all -> 0x0059, Exception -> 0x005b
            if (r2 == 0) goto L_0x0028
            int r2 = android.os.Build.VERSION.SDK_INT     // Catch: all -> 0x0059, Exception -> 0x005b
            r3 = 18
            if (r2 < r3) goto L_0x0023
            android.os.HandlerThread r2 = r4.f20346e     // Catch: all -> 0x0059, Exception -> 0x005b
            r2.quitSafely()     // Catch: all -> 0x0059, Exception -> 0x005b
            goto L_0x0028
        L_0x0023:
            android.os.HandlerThread r2 = r4.f20346e     // Catch: all -> 0x0059, Exception -> 0x005b
            r2.quit()     // Catch: all -> 0x0059, Exception -> 0x005b
        L_0x0028:
            android.os.Handler r2 = r4.f20345d     // Catch: all -> 0x0059, Exception -> 0x005b
            if (r2 == 0) goto L_0x0033
            android.os.Handler r2 = r4.f20345d     // Catch: all -> 0x0059, Exception -> 0x005b
            r2.removeCallbacksAndMessages(r1)     // Catch: all -> 0x0059, Exception -> 0x005b
            r4.f20345d = r1     // Catch: all -> 0x0059, Exception -> 0x005b
        L_0x0033:
            r4.m1005p()     // Catch: all -> 0x0059, Exception -> 0x005b
            r4.f20359r = r1     // Catch: all -> 0x0059, Exception -> 0x005b
            e.t.a.j.b.h r2 = r4.f20351j     // Catch: all -> 0x0059, Exception -> 0x005b
            if (r2 == 0) goto L_0x0043
            e.t.a.j.b.h r2 = r4.f20351j     // Catch: all -> 0x0059, Exception -> 0x005b
            r2.m986b()     // Catch: all -> 0x0059, Exception -> 0x005b
            r4.f20351j = r1     // Catch: all -> 0x0059, Exception -> 0x005b
        L_0x0043:
            e.t.a.j.b.g r2 = r4.f20350i     // Catch: all -> 0x0059, Exception -> 0x005b
            if (r2 == 0) goto L_0x004e
            e.t.a.j.b.g r2 = r4.f20350i     // Catch: all -> 0x0059, Exception -> 0x005b
            r2.m990f()     // Catch: all -> 0x0059, Exception -> 0x005b
            r4.f20350i = r1     // Catch: all -> 0x0059, Exception -> 0x005b
        L_0x004e:
            e.t.a.j.a.a r2 = r4.f20354m
            if (r2 == 0) goto L_0x0054
            r4.f20354m = r1
        L_0x0054:
            e.t.a.j.a.b r2 = r4.f20353l
            if (r2 == 0) goto L_0x006b
            goto L_0x0069
        L_0x0059:
            r2 = move-exception
            goto L_0x0071
        L_0x005b:
            r2 = move-exception
            r2.printStackTrace()     // Catch: all -> 0x0059
            e.t.a.j.a.a r2 = r4.f20354m
            if (r2 == 0) goto L_0x0065
            r4.f20354m = r1
        L_0x0065:
            e.t.a.j.a.b r2 = r4.f20353l
            if (r2 == 0) goto L_0x006b
        L_0x0069:
            r4.f20353l = r1
        L_0x006b:
            r4.m1033c()
            r4.f20352k = r0
            return
        L_0x0071:
            e.t.a.j.a.a r3 = r4.f20354m
            if (r3 == 0) goto L_0x0077
            r4.f20354m = r1
        L_0x0077:
            e.t.a.j.a.b r3 = r4.f20353l
            if (r3 == 0) goto L_0x007d
            r4.f20353l = r1
        L_0x007d:
            r4.m1033c()
            r4.f20352k = r0
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p067e.p304t.p305a.p449j.p451b.WsManager.m1004q():void");
    }

    public void setOnWebSocketListener(OnWebSocketStatusListener bVar) {
        this.f20353l = bVar;
    }

    public WsManager() {
        this.f20342a = 30000L;
        this.f20343b = WsStatus.INIT;
        this.f20347f = new AtomicInteger(0);
        this.f20349h = "";
        this.f20352k = false;
        this.f20360s = new RunnableC6073a();
    }

    /* renamed from: c */
    public void m1033c() {
        if (this.f20344c != null) {
            m1048a(WsStatus.CLOSE);
            this.f20344c.clearListeners();
            this.f20344c.disconnect();
            this.f20344c = null;
        }
    }

    /* renamed from: d */
    public BackgroundSocketCallBack m1030d() {
        return this.f20354m;
    }

    /* renamed from: e */
    public WsStatus m1027e() {
        return this.f20343b;
    }

    /* renamed from: f */
    public boolean m1024f() {
        return this.f20348g;
    }

    /* renamed from: g */
    public final boolean m1021g() {
        ScheduledExecutorService scheduledExecutorService = this.f20359r;
        return scheduledExecutorService == null || scheduledExecutorService.isShutdown();
    }

    /* renamed from: l */
    public void m1009l(SendMessageEntity sendMessageEntity) {
        if (this.f20351j != null && sendMessageEntity != null) {
            this.f20351j.m987a(MessageHelper.m1052l(sendMessageEntity));
        }
    }

    /* renamed from: b */
    public void m1034b(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f20349h = str;
        }
        if (this.f20356o == null) {
            this.f20356o = Observable.m477e(5L, TimeUnit.SECONDS).m507a(Schedulers.m549b()).m494b(new Consumer() { // from class: e.t.a.j.b.c
                @Override // p481f.p482a.p483a0.Consumer
                public final void accept(Object obj) {
                    WsManager.this.m1042a((Long) obj);
                }
            });
        }
        this.f20345d.post(this.f20360s);
    }

    /* renamed from: d */
    public void m1029d(SendMessageEntity sendMessageEntity) {
        if (this.f20351j != null && sendMessageEntity != null) {
            this.f20351j.m987a(MessageHelper.m1060d(sendMessageEntity));
        }
    }

    /* renamed from: e */
    public void m1026e(SendMessageEntity sendMessageEntity) {
        if (this.f20351j != null && sendMessageEntity != null) {
            this.f20351j.m987a(MessageHelper.m1059e(sendMessageEntity));
        }
    }

    /* renamed from: f */
    public void m1023f(SendMessageEntity sendMessageEntity) {
        if (this.f20351j != null && sendMessageEntity != null) {
            this.f20351j.m987a(MessageHelper.m1057g(sendMessageEntity));
        }
    }

    /* renamed from: g */
    public void m1020g(SendMessageEntity sendMessageEntity) {
        if (this.f20351j != null && sendMessageEntity != null) {
            this.f20351j.m987a(MessageHelper.m1058f(sendMessageEntity));
        }
    }

    /* renamed from: h */
    public void m1017h(SendMessageEntity sendMessageEntity) {
        if (this.f20351j != null && sendMessageEntity != null) {
            this.f20351j.m987a(MessageHelper.m1056h(sendMessageEntity));
        }
    }

    /* renamed from: i */
    public void m1015i(SendMessageEntity sendMessageEntity) {
        if (this.f20351j != null && sendMessageEntity != null) {
            this.f20351j.m987a(MessageHelper.m1055i(sendMessageEntity));
        }
    }

    /* renamed from: a */
    public void m1047a(BackgroundSocketCallBack aVar, String str, long j) {
        try {
            if (!TextUtils.isEmpty(str)) {
                this.f20349h = str;
            }
            this.f20348g = true;
            this.f20352k = false;
            this.f20355n = false;
            this.f20342a = j;
            this.f20354m = aVar;
            m1033c();
            this.f20344c = new WebSocketFactory().createSocket(this.f20349h, 30000).setFrameQueueSize(5).addListener(new C6075c()).connectAsynchronously();
            m1048a(WsStatus.CONNECTING);
            m1006o();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: j */
    public void m1013j(SendMessageEntity sendMessageEntity) {
        if (this.f20351j != null && sendMessageEntity != null) {
            this.f20351j.m987a(MessageHelper.m1054j(sendMessageEntity));
        }
    }

    /* renamed from: c */
    public void m1032c(SendMessageEntity sendMessageEntity) {
        if (this.f20351j != null && sendMessageEntity != null) {
            this.f20351j.m987a(MessageHelper.m1061c(sendMessageEntity));
        }
    }

    /* renamed from: b */
    public void m1039b() {
        WsReceiver gVar = this.f20350i;
        if (gVar != null) {
            gVar.m999a();
        }
    }

    /* renamed from: b */
    public void m1038b(GiftItemEntity giftItemEntity) {
        WsReceiver gVar = this.f20350i;
        if (gVar != null) {
            gVar.m994b(giftItemEntity);
        }
    }

    /* renamed from: b */
    public void m1037b(SendMessageEntity sendMessageEntity) {
        if (this.f20351j != null && sendMessageEntity != null) {
            this.f20351j.m987a(MessageHelper.m1065b(sendMessageEntity));
        }
    }

    /* renamed from: k */
    public void m1011k(SendMessageEntity sendMessageEntity) {
        if (this.f20351j != null && sendMessageEntity != null) {
            this.f20351j.m987a(MessageHelper.m1053k(sendMessageEntity));
        }
    }

    /* renamed from: a */
    public void m1048a(WsStatus wsStatus) {
        this.f20343b = wsStatus;
    }

    /* renamed from: a */
    public /* synthetic */ void m1042a(Long l) throws Exception {
        if (m1027e() == WsStatus.CONNECTING) {
            this.f20347f.set(0);
            m1005p();
            m1048a(WsStatus.CONNECT_FAIL);
            OnWebSocketStatusListener bVar = this.f20353l;
            if (bVar != null) {
                bVar.mo1080b();
            }
        }
        this.f20356o = null;
    }

    /* renamed from: a */
    public final void m1051a() {
        this.f20347f.set(0);
        this.f20345d.removeCallbacks(this.f20360s);
    }

    /* renamed from: a */
    public void m1041a(String str) {
        WebSocket webSocket;
        if (str != null && (webSocket = this.f20344c) != null && webSocket.isOpen()) {
            try {
                LogManager.m1149a("socket 发送：" + str);
                if (TextUtils.equals(str, "ping")) {
                    this.f20344c.sendText(str);
                } else {
                    this.f20344c.sendText(EncryptUtil.DESEncrypt(CommonTransferUtils.m1583a().f20073d, str));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public void m1040a(boolean z) {
        this.f20348g = z;
    }

    /* renamed from: a */
    public final void m1043a(Disposable bVar) {
        if (bVar != null && !bVar.isDisposed()) {
            bVar.dispose();
        }
    }

    /* renamed from: a */
    public void m1050a(GiftItemEntity giftItemEntity) {
        WsReceiver gVar = this.f20350i;
        if (gVar != null) {
            gVar.m997a(giftItemEntity);
        }
    }

    /* renamed from: a */
    public void m1049a(SendMessageEntity sendMessageEntity) {
        if (this.f20351j != null && sendMessageEntity != null) {
            this.f20351j.m987a(MessageHelper.m1077a(sendMessageEntity));
        }
    }
}
