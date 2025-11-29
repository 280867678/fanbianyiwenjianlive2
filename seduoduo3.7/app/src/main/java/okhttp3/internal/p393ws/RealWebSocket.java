package okhttp3.internal.p393ws;

import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okhttp3.internal.Internal;
import okhttp3.internal.Util;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.p393ws.WebSocketReader;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;

/* renamed from: okhttp3.internal.ws.RealWebSocket */
/* loaded from: classes3.dex */
public final class RealWebSocket implements WebSocket, WebSocketReader.FrameCallback {

    /* renamed from: a */
    public static final List<Protocol> f42102a = Collections.singletonList(Protocol.HTTP_1_1);

    /* renamed from: b */
    public final WebSocketListener f42103b;

    /* renamed from: c */
    public final Random f42104c;

    /* renamed from: d */
    public final long f42105d;

    /* renamed from: e */
    public final String f42106e;

    /* renamed from: f */
    public Call f42107f;

    /* renamed from: g */
    public final Runnable f42108g;

    /* renamed from: h */
    public WebSocketReader f42109h;

    /* renamed from: i */
    public WebSocketWriter f42110i;

    /* renamed from: j */
    public ScheduledExecutorService f42111j;

    /* renamed from: k */
    public Streams f42112k;

    /* renamed from: l */
    public final ArrayDeque<ByteString> f42113l;

    /* renamed from: m */
    public final ArrayDeque<Object> f42114m;

    /* renamed from: n */
    public boolean f42115n;

    /* renamed from: o */
    public ScheduledFuture<?> f42116o;

    /* renamed from: p */
    public int f42117p;

    /* renamed from: q */
    public String f42118q;

    /* renamed from: r */
    public boolean f42119r;

    /* renamed from: s */
    public int f42120s;

    /* renamed from: t */
    public int f42121t;

    /* renamed from: u */
    public int f42122u;

    /* renamed from: v */
    public boolean f42123v;

    /* renamed from: okhttp3.internal.ws.RealWebSocket$CancelRunnable */
    /* loaded from: classes3.dex */
    final class CancelRunnable implements Runnable {
        public final /* synthetic */ RealWebSocket this$0;

        @Override // java.lang.Runnable
        public void run() {
            this.this$0.m2593a();
        }
    }

    /* renamed from: okhttp3.internal.ws.RealWebSocket$Close */
    /* loaded from: classes3.dex */
    static final class Close {
    }

    /* renamed from: okhttp3.internal.ws.RealWebSocket$Message */
    /* loaded from: classes3.dex */
    static final class Message {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: okhttp3.internal.ws.RealWebSocket$PingRunnable */
    /* loaded from: classes3.dex */
    public final class PingRunnable implements Runnable {
        public PingRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RealWebSocket.this.m2587d();
        }
    }

    /* renamed from: okhttp3.internal.ws.RealWebSocket$Streams */
    /* loaded from: classes3.dex */
    public static abstract class Streams implements Closeable {

        /* renamed from: a */
        public final boolean f42125a;

        /* renamed from: b */
        public final BufferedSource f42126b;

        /* renamed from: c */
        public final BufferedSink f42127c;

        public Streams(boolean z, BufferedSource bufferedSource, BufferedSink bufferedSink) {
            this.f42125a = z;
            this.f42126b = bufferedSource;
            this.f42127c = bufferedSink;
        }
    }

    /* renamed from: a */
    public void m2593a() {
        this.f42107f.cancel();
    }

    /* renamed from: b */
    public void m2589b() throws IOException {
        while (this.f42117p == -1) {
            this.f42109h.m2584a();
        }
    }

    @Override // okhttp3.internal.p393ws.WebSocketReader.FrameCallback
    /* renamed from: c */
    public synchronized void mo2574c(ByteString byteString) {
        this.f42122u++;
        this.f42123v = false;
    }

    /* renamed from: d */
    public void m2587d() {
        synchronized (this) {
            if (!this.f42119r) {
                WebSocketWriter webSocketWriter = this.f42110i;
                int i = this.f42123v ? this.f42120s : -1;
                this.f42120s++;
                this.f42123v = true;
                if (i != -1) {
                    m2592a(new SocketTimeoutException("sent ping but didn't receive pong within " + this.f42105d + "ms (after " + (i - 1) + " successful ping/pongs)"), (Response) null);
                    return;
                }
                try {
                    webSocketWriter.m2571a(ByteString.f42184b);
                } catch (IOException e) {
                    m2592a(e, (Response) null);
                }
            }
        }
    }

    /* renamed from: a */
    public void m2590a(Response response, Exchange exchange) throws IOException {
        if (response.m3130c() == 101) {
            String a = response.m3133a("Connection");
            if ("Upgrade".equalsIgnoreCase(a)) {
                String a2 = response.m3133a("Upgrade");
                if ("websocket".equalsIgnoreCase(a2)) {
                    String a3 = response.m3133a("Sec-WebSocket-Accept");
                    String c = ByteString.m2521d(this.f42106e + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11").mo2437f().mo2440c();
                    if (!c.equals(a3)) {
                        throw new ProtocolException("Expected 'Sec-WebSocket-Accept' header value '" + c + "' but was '" + a3 + "'");
                    } else if (exchange == null) {
                        throw new ProtocolException("Web Socket exchange missing: bad interceptor?");
                    }
                } else {
                    throw new ProtocolException("Expected 'Upgrade' header value 'websocket' but was '" + a2 + "'");
                }
            } else {
                throw new ProtocolException("Expected 'Connection' header value 'Upgrade' but was '" + a + "'");
            }
        } else {
            throw new ProtocolException("Expected HTTP 101 response but was '" + response.m3130c() + " " + response.m3126g() + "'");
        }
    }

    @Override // okhttp3.internal.p393ws.WebSocketReader.FrameCallback
    /* renamed from: b */
    public synchronized void mo2575b(ByteString byteString) {
        if (!this.f42119r && (!this.f42115n || !this.f42114m.isEmpty())) {
            this.f42113l.add(byteString);
            m2588c();
            this.f42121t++;
        }
    }

    /* renamed from: c */
    public final void m2588c() {
        ScheduledExecutorService scheduledExecutorService = this.f42111j;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.execute(this.f42108g);
        }
    }

    /* renamed from: okhttp3.internal.ws.RealWebSocket$1 */
    /* loaded from: classes3.dex */
    public class C52601 implements Callback {

        /* renamed from: a */
        public final /* synthetic */ Request f42124a;
        public final /* synthetic */ RealWebSocket this$0;

        @Override // okhttp3.Callback
        /* renamed from: a */
        public void mo227a(Call call, Response response) {
            Exchange a = Internal.f41690a.mo3075a(response);
            try {
                this.this$0.m2590a(response, a);
                Streams g = a.m2964g();
                try {
                    this.this$0.m2591a("OkHttp WebSocket " + this.f42124a.m3156g().m3258m(), g);
                    this.this$0.f42103b.m3085a(this.this$0, response);
                    this.this$0.m2589b();
                } catch (Exception e) {
                    this.this$0.m2592a(e, (Response) null);
                }
            } catch (IOException e2) {
                if (a != null) {
                    a.m2960k();
                }
                this.this$0.m2592a(e2, response);
                Util.m3071a(response);
            }
        }

        @Override // okhttp3.Callback
        /* renamed from: a */
        public void mo228a(Call call, IOException iOException) {
            this.this$0.m2592a(iOException, (Response) null);
        }
    }

    /* renamed from: a */
    public void m2591a(String str, Streams streams) throws IOException {
        synchronized (this) {
            this.f42112k = streams;
            this.f42110i = new WebSocketWriter(streams.f42125a, streams.f42127c, this.f42104c);
            this.f42111j = new ScheduledThreadPoolExecutor(1, Util.m3062a(str, false));
            if (this.f42105d != 0) {
                this.f42111j.scheduleAtFixedRate(new PingRunnable(), this.f42105d, this.f42105d, TimeUnit.MILLISECONDS);
            }
            if (!this.f42114m.isEmpty()) {
                m2588c();
            }
        }
        this.f42109h = new WebSocketReader(streams.f42125a, streams.f42126b, this);
    }

    @Override // okhttp3.internal.p393ws.WebSocketReader.FrameCallback
    /* renamed from: a */
    public void mo2577a(String str) throws IOException {
        this.f42103b.m3087a(this, str);
    }

    @Override // okhttp3.internal.p393ws.WebSocketReader.FrameCallback
    /* renamed from: a */
    public void mo2576a(ByteString byteString) throws IOException {
        this.f42103b.m3084a(this, byteString);
    }

    @Override // okhttp3.internal.p393ws.WebSocketReader.FrameCallback
    /* renamed from: a */
    public void mo2578a(int i, String str) {
        Streams streams;
        if (i != -1) {
            synchronized (this) {
                if (this.f42117p == -1) {
                    this.f42117p = i;
                    this.f42118q = str;
                    if (!this.f42115n || !this.f42114m.isEmpty()) {
                        streams = null;
                    } else {
                        streams = this.f42112k;
                        this.f42112k = null;
                        if (this.f42116o != null) {
                            this.f42116o.cancel(false);
                        }
                        this.f42111j.shutdown();
                    }
                } else {
                    throw new IllegalStateException("already closed");
                }
            }
            try {
                this.f42103b.m3083b(this, i, str);
                if (streams != null) {
                    this.f42103b.m3088a(this, i, str);
                }
            } finally {
                Util.m3071a(streams);
            }
        } else {
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: a */
    public void m2592a(Exception exc, Response response) {
        synchronized (this) {
            if (!this.f42119r) {
                this.f42119r = true;
                Streams streams = this.f42112k;
                this.f42112k = null;
                if (this.f42116o != null) {
                    this.f42116o.cancel(false);
                }
                if (this.f42111j != null) {
                    this.f42111j.shutdown();
                }
                try {
                    this.f42103b.m3086a(this, exc, response);
                } finally {
                    Util.m3071a(streams);
                }
            }
        }
    }
}
