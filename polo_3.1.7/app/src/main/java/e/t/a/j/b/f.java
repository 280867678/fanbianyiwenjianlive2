package e.t.a.j.b;

import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.blankj.utilcode.util.NetworkUtils;
import com.example.websocket.com.neovisionaries.ws.client.WebSocket;
import com.example.websocket.com.neovisionaries.ws.client.WebSocketAdapter;
import com.example.websocket.com.neovisionaries.ws.client.WebSocketException;
import com.example.websocket.com.neovisionaries.ws.client.WebSocketFactory;
import com.example.websocket.com.neovisionaries.ws.client.WebSocketFrame;
import com.slzhibo.library.http.utils.EncryptUtil;
import com.slzhibo.library.model.GiftItemEntity;
import com.slzhibo.library.model.SendMessageEntity;
import com.slzhibo.library.websocket.nvwebsocket.WsStatus;
import e.t.a.i.g;
import e.t.a.i.p;
import e.t.a.j.b.f;
import f.a.a0.e;
import f.a.m;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: WsManager.java */
/* loaded from: classes2.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    public volatile long f14091a;

    /* renamed from: b  reason: collision with root package name */
    public WsStatus f14092b;

    /* renamed from: c  reason: collision with root package name */
    public WebSocket f14093c;

    /* renamed from: d  reason: collision with root package name */
    public Handler f14094d;

    /* renamed from: e  reason: collision with root package name */
    public HandlerThread f14095e;

    /* renamed from: f  reason: collision with root package name */
    public AtomicInteger f14096f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f14097g;

    /* renamed from: h  reason: collision with root package name */
    public String f14098h;

    /* renamed from: i  reason: collision with root package name */
    public g f14099i;
    public h j;
    public boolean k;
    public e.t.a.j.a.b l;
    public e.t.a.j.a.a m;
    public boolean n;
    public f.a.y.b o;
    public f.a.y.b p;
    public f.a.y.b q;
    public ScheduledExecutorService r;
    public Runnable s;

    /* compiled from: WsManager.java */
    /* loaded from: classes2.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f.this.c();
            try {
                f.this.f14093c = new WebSocketFactory().createSocket(f.this.f14098h, 30000).setFrameQueueSize(5).addListener(new c()).connectAsynchronously();
            } catch (IOException e2) {
                e2.printStackTrace();
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }

    /* compiled from: WsManager.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public static final f f14101a = new f(null);
    }

    /* compiled from: WsManager.java */
    /* loaded from: classes2.dex */
    public class c extends WebSocketAdapter {
        public c() {
        }

        public /* synthetic */ void a(Long l) throws Exception {
            f.this.k();
        }

        public /* synthetic */ void b(Long l) throws Exception {
            f.this.k();
        }

        @Override // com.example.websocket.com.neovisionaries.ws.client.WebSocketAdapter, com.example.websocket.com.neovisionaries.ws.client.WebSocketListener
        public void onConnectError(WebSocket webSocket, WebSocketException webSocketException) throws Exception {
            super.onConnectError(webSocket, webSocketException);
            f.this.a(WsStatus.CONNECT_FAIL);
            if (f.this.l != null) {
                f.this.l.a(f.this.n, webSocketException.getLocalizedMessage());
            }
            if (!f.this.k) {
                f.this.q = m.e(2L, TimeUnit.SECONDS).b(new e() { // from class: e.t.a.j.b.a
                    @Override // f.a.a0.e
                    public final void accept(Object obj) {
                        f.c.this.a((Long) obj);
                    }
                });
            }
        }

        @Override // com.example.websocket.com.neovisionaries.ws.client.WebSocketAdapter, com.example.websocket.com.neovisionaries.ws.client.WebSocketListener
        public void onConnected(WebSocket webSocket, Map<String, List<String>> map) throws Exception {
            super.onConnected(webSocket, map);
            f.this.m();
            f.this.a(WsStatus.CONNECT_SUCCESS);
            f.this.a();
            if (f.this.l != null) {
                f.this.l.a(f.this.n);
            }
        }

        @Override // com.example.websocket.com.neovisionaries.ws.client.WebSocketAdapter, com.example.websocket.com.neovisionaries.ws.client.WebSocketListener
        public void onDisconnected(WebSocket webSocket, WebSocketFrame webSocketFrame, WebSocketFrame webSocketFrame2, boolean z) throws Exception {
            f.this.a(WsStatus.CONNECT_FAIL);
            if (!f.this.k) {
                if (f.this.l != null) {
                    f.this.l.a(f.this.n, "onDisconnected");
                }
                f.this.p = m.e(2L, TimeUnit.SECONDS).b(new e() { // from class: e.t.a.j.b.b
                    @Override // f.a.a0.e
                    public final void accept(Object obj) {
                        f.c.this.b((Long) obj);
                    }
                });
            } else if (f.this.l != null) {
                f.this.l.onClose();
            }
            super.onDisconnected(webSocket, webSocketFrame, webSocketFrame2, z);
        }

        @Override // com.example.websocket.com.neovisionaries.ws.client.WebSocketAdapter, com.example.websocket.com.neovisionaries.ws.client.WebSocketListener
        public void onTextMessage(WebSocket webSocket, String str) throws Exception {
            super.onTextMessage(webSocket, str);
            if (f.this.f14099i != null) {
                String DESDecrypt = EncryptUtil.DESDecrypt(g.a().f13871d, str);
                f.this.f14099i.a(DESDecrypt);
                p.a("socket 接收：" + DESDecrypt);
            }
        }
    }

    public /* synthetic */ f(a aVar) {
        this();
    }

    public static f r() {
        return b.f14101a;
    }

    public /* synthetic */ void h() {
        if (this.j != null && e() == WsStatus.CONNECT_SUCCESS) {
            this.j.a("ping");
        }
    }

    public void i() {
        g gVar = this.f14099i;
        if (gVar != null) {
            gVar.c();
        }
    }

    public void j() {
        this.f14097g = true;
        g gVar = this.f14099i;
        if (gVar != null) {
            gVar.d();
        }
    }

    public void k() {
        if (!NetworkUtils.c()) {
            this.f14096f.set(0);
            a(WsStatus.CONNECT_FAIL);
            e.t.a.j.a.b bVar = this.l;
            if (bVar != null) {
                bVar.b();
            }
        } else if (e() == WsStatus.CONNECT_FAIL) {
            p();
            this.f14096f.incrementAndGet();
            if (this.f14096f.get() > 1) {
                e.t.a.j.a.b bVar2 = this.l;
                if (bVar2 != null) {
                    bVar2.b();
                    return;
                }
                return;
            }
            a(WsStatus.CONNECTING);
            this.n = true;
            if (this.l != null) {
                c();
                this.l.a();
            }
        }
    }

    public void l() {
        this.f14096f.set(0);
    }

    public final void m() {
        if (g()) {
            this.r = new ScheduledThreadPoolExecutor(1);
            this.r.scheduleAtFixedRate(new Runnable() { // from class: e.t.a.j.b.d
                @Override // java.lang.Runnable
                public final void run() {
                    f.this.h();
                }
            }, 0L, this.f14091a, TimeUnit.MILLISECONDS);
        }
    }

    public void n() {
        ScheduledExecutorService scheduledExecutorService = this.r;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdown();
        }
    }

    public final void o() {
        if (this.j == null) {
            this.j = new h(this);
            this.j.a();
        }
        if (this.f14099i == null) {
            this.f14099i = new g(this);
            this.f14099i.e();
        }
        HandlerThread handlerThread = this.f14095e;
        if (handlerThread == null || !handlerThread.isAlive()) {
            this.f14095e = new HandlerThread("reConn");
            this.f14095e.setPriority(4);
            this.f14095e.start();
            this.f14094d = new Handler(this.f14095e.getLooper());
        }
    }

    public final void p() {
        n();
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0056, code lost:
        if (r4.l != null) goto L_0x0069;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0067, code lost:
        if (r4.l == null) goto L_0x006b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0069, code lost:
        r4.l = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006b, code lost:
        c();
        r4.k = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0070, code lost:
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void q() {
        /*
            r4 = this;
            r0 = 1
            r1 = 0
            f.a.y.b r2 = r4.o     // Catch: all -> 0x0059, Exception -> 0x005b
            r4.a(r2)     // Catch: all -> 0x0059, Exception -> 0x005b
            r4.o = r1     // Catch: all -> 0x0059, Exception -> 0x005b
            f.a.y.b r2 = r4.p     // Catch: all -> 0x0059, Exception -> 0x005b
            r4.a(r2)     // Catch: all -> 0x0059, Exception -> 0x005b
            f.a.y.b r2 = r4.q     // Catch: all -> 0x0059, Exception -> 0x005b
            r4.a(r2)     // Catch: all -> 0x0059, Exception -> 0x005b
            android.os.HandlerThread r2 = r4.f14095e     // Catch: all -> 0x0059, Exception -> 0x005b
            if (r2 == 0) goto L_0x0028
            int r2 = android.os.Build.VERSION.SDK_INT     // Catch: all -> 0x0059, Exception -> 0x005b
            r3 = 18
            if (r2 < r3) goto L_0x0023
            android.os.HandlerThread r2 = r4.f14095e     // Catch: all -> 0x0059, Exception -> 0x005b
            r2.quitSafely()     // Catch: all -> 0x0059, Exception -> 0x005b
            goto L_0x0028
        L_0x0023:
            android.os.HandlerThread r2 = r4.f14095e     // Catch: all -> 0x0059, Exception -> 0x005b
            r2.quit()     // Catch: all -> 0x0059, Exception -> 0x005b
        L_0x0028:
            android.os.Handler r2 = r4.f14094d     // Catch: all -> 0x0059, Exception -> 0x005b
            if (r2 == 0) goto L_0x0033
            android.os.Handler r2 = r4.f14094d     // Catch: all -> 0x0059, Exception -> 0x005b
            r2.removeCallbacksAndMessages(r1)     // Catch: all -> 0x0059, Exception -> 0x005b
            r4.f14094d = r1     // Catch: all -> 0x0059, Exception -> 0x005b
        L_0x0033:
            r4.p()     // Catch: all -> 0x0059, Exception -> 0x005b
            r4.r = r1     // Catch: all -> 0x0059, Exception -> 0x005b
            e.t.a.j.b.h r2 = r4.j     // Catch: all -> 0x0059, Exception -> 0x005b
            if (r2 == 0) goto L_0x0043
            e.t.a.j.b.h r2 = r4.j     // Catch: all -> 0x0059, Exception -> 0x005b
            r2.b()     // Catch: all -> 0x0059, Exception -> 0x005b
            r4.j = r1     // Catch: all -> 0x0059, Exception -> 0x005b
        L_0x0043:
            e.t.a.j.b.g r2 = r4.f14099i     // Catch: all -> 0x0059, Exception -> 0x005b
            if (r2 == 0) goto L_0x004e
            e.t.a.j.b.g r2 = r4.f14099i     // Catch: all -> 0x0059, Exception -> 0x005b
            r2.f()     // Catch: all -> 0x0059, Exception -> 0x005b
            r4.f14099i = r1     // Catch: all -> 0x0059, Exception -> 0x005b
        L_0x004e:
            e.t.a.j.a.a r2 = r4.m
            if (r2 == 0) goto L_0x0054
            r4.m = r1
        L_0x0054:
            e.t.a.j.a.b r2 = r4.l
            if (r2 == 0) goto L_0x006b
            goto L_0x0069
        L_0x0059:
            r2 = move-exception
            goto L_0x0071
        L_0x005b:
            r2 = move-exception
            r2.printStackTrace()     // Catch: all -> 0x0059
            e.t.a.j.a.a r2 = r4.m
            if (r2 == 0) goto L_0x0065
            r4.m = r1
        L_0x0065:
            e.t.a.j.a.b r2 = r4.l
            if (r2 == 0) goto L_0x006b
        L_0x0069:
            r4.l = r1
        L_0x006b:
            r4.c()
            r4.k = r0
            return
        L_0x0071:
            e.t.a.j.a.a r3 = r4.m
            if (r3 == 0) goto L_0x0077
            r4.m = r1
        L_0x0077:
            e.t.a.j.a.b r3 = r4.l
            if (r3 == 0) goto L_0x007d
            r4.l = r1
        L_0x007d:
            r4.c()
            r4.k = r0
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: e.t.a.j.b.f.q():void");
    }

    public void setOnWebSocketListener(e.t.a.j.a.b bVar) {
        this.l = bVar;
    }

    public f() {
        this.f14091a = 30000L;
        this.f14092b = WsStatus.INIT;
        this.f14096f = new AtomicInteger(0);
        this.f14098h = "";
        this.k = false;
        this.s = new a();
    }

    public void c() {
        if (this.f14093c != null) {
            a(WsStatus.CLOSE);
            this.f14093c.clearListeners();
            this.f14093c.disconnect();
            this.f14093c = null;
        }
    }

    public e.t.a.j.a.a d() {
        return this.m;
    }

    public WsStatus e() {
        return this.f14092b;
    }

    public boolean f() {
        return this.f14097g;
    }

    public final boolean g() {
        ScheduledExecutorService scheduledExecutorService = this.r;
        return scheduledExecutorService == null || scheduledExecutorService.isShutdown();
    }

    public void l(SendMessageEntity sendMessageEntity) {
        if (this.j != null && sendMessageEntity != null) {
            this.j.a(e.l(sendMessageEntity));
        }
    }

    public void b(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f14098h = str;
        }
        if (this.o == null) {
            this.o = m.e(5L, TimeUnit.SECONDS).a(f.a.f0.b.b()).b(new e() { // from class: e.t.a.j.b.c
                @Override // f.a.a0.e
                public final void accept(Object obj) {
                    f.this.a((Long) obj);
                }
            });
        }
        this.f14094d.post(this.s);
    }

    public void d(SendMessageEntity sendMessageEntity) {
        if (this.j != null && sendMessageEntity != null) {
            this.j.a(e.d(sendMessageEntity));
        }
    }

    public void e(SendMessageEntity sendMessageEntity) {
        if (this.j != null && sendMessageEntity != null) {
            this.j.a(e.e(sendMessageEntity));
        }
    }

    public void f(SendMessageEntity sendMessageEntity) {
        if (this.j != null && sendMessageEntity != null) {
            this.j.a(e.g(sendMessageEntity));
        }
    }

    public void g(SendMessageEntity sendMessageEntity) {
        if (this.j != null && sendMessageEntity != null) {
            this.j.a(e.f(sendMessageEntity));
        }
    }

    public void h(SendMessageEntity sendMessageEntity) {
        if (this.j != null && sendMessageEntity != null) {
            this.j.a(e.h(sendMessageEntity));
        }
    }

    public void i(SendMessageEntity sendMessageEntity) {
        if (this.j != null && sendMessageEntity != null) {
            this.j.a(e.i(sendMessageEntity));
        }
    }

    public void a(e.t.a.j.a.a aVar, String str, long j) {
        try {
            if (!TextUtils.isEmpty(str)) {
                this.f14098h = str;
            }
            this.f14097g = true;
            this.k = false;
            this.n = false;
            this.f14091a = j;
            this.m = aVar;
            c();
            this.f14093c = new WebSocketFactory().createSocket(this.f14098h, 30000).setFrameQueueSize(5).addListener(new c()).connectAsynchronously();
            a(WsStatus.CONNECTING);
            o();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void j(SendMessageEntity sendMessageEntity) {
        if (this.j != null && sendMessageEntity != null) {
            this.j.a(e.j(sendMessageEntity));
        }
    }

    public void c(SendMessageEntity sendMessageEntity) {
        if (this.j != null && sendMessageEntity != null) {
            this.j.a(e.c(sendMessageEntity));
        }
    }

    public void b() {
        g gVar = this.f14099i;
        if (gVar != null) {
            gVar.a();
        }
    }

    public void b(GiftItemEntity giftItemEntity) {
        g gVar = this.f14099i;
        if (gVar != null) {
            gVar.b(giftItemEntity);
        }
    }

    public void b(SendMessageEntity sendMessageEntity) {
        if (this.j != null && sendMessageEntity != null) {
            this.j.a(e.b(sendMessageEntity));
        }
    }

    public void k(SendMessageEntity sendMessageEntity) {
        if (this.j != null && sendMessageEntity != null) {
            this.j.a(e.k(sendMessageEntity));
        }
    }

    public void a(WsStatus wsStatus) {
        this.f14092b = wsStatus;
    }

    public /* synthetic */ void a(Long l) throws Exception {
        if (e() == WsStatus.CONNECTING) {
            this.f14096f.set(0);
            p();
            a(WsStatus.CONNECT_FAIL);
            e.t.a.j.a.b bVar = this.l;
            if (bVar != null) {
                bVar.b();
            }
        }
        this.o = null;
    }

    public final void a() {
        this.f14096f.set(0);
        this.f14094d.removeCallbacks(this.s);
    }

    public void a(String str) {
        WebSocket webSocket;
        if (str != null && (webSocket = this.f14093c) != null && webSocket.isOpen()) {
            try {
                p.a("socket 发送：" + str);
                if (TextUtils.equals(str, "ping")) {
                    this.f14093c.sendText(str);
                } else {
                    this.f14093c.sendText(EncryptUtil.DESEncrypt(g.a().f13871d, str));
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public void a(boolean z) {
        this.f14097g = z;
    }

    public final void a(f.a.y.b bVar) {
        if (bVar != null && !bVar.isDisposed()) {
            bVar.dispose();
        }
    }

    public void a(GiftItemEntity giftItemEntity) {
        g gVar = this.f14099i;
        if (gVar != null) {
            gVar.a(giftItemEntity);
        }
    }

    public void a(SendMessageEntity sendMessageEntity) {
        if (this.j != null && sendMessageEntity != null) {
            this.j.a(e.a(sendMessageEntity));
        }
    }
}
