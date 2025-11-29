package p007b.p012b.p013a;

import android.util.Log;
import com.koushikdutta.async.AsyncServer;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.channels.SelectionKey;
import java.nio.channels.ServerSocketChannel;
import p007b.p012b.p013a.p014a.AbstractC0608d;
import p007b.p012b.p013a.p021e.C0697e;

/* access modifiers changed from: package-private */
/* renamed from: b.b.a.i */
public class RunnableC0702i implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ InetAddress f317a;

    /* renamed from: b */
    public final /* synthetic */ int f318b;

    /* renamed from: c */
    public final /* synthetic */ AbstractC0608d f319c;

    /* renamed from: d */
    public final /* synthetic */ AsyncServer.C2136c f320d;

    /* renamed from: e */
    public final /* synthetic */ AsyncServer f321e;

    public RunnableC0702i(AsyncServer asyncServer, InetAddress inetAddress, int i, AbstractC0608d dVar, AsyncServer.C2136c cVar) {
        this.f321e = asyncServer;
        this.f317a = inetAddress;
        this.f318b = i;
        this.f319c = dVar;
        this.f320d = cVar;
    }

    public void run() {
        C0598H h;
        ServerSocketChannel serverSocketChannel;
        IOException e;
        try {
            serverSocketChannel = ServerSocketChannel.open();
            try {
                h = new C0598H(serverSocketChannel);
                try {
                    serverSocketChannel.socket().bind(this.f317a == null ? new InetSocketAddress(this.f318b) : new InetSocketAddress(this.f317a, this.f318b));
                    SelectionKey a = h.mo11261a(this.f321e.f1553g.mo11252a());
                    a.attach(this.f319c);
                    AbstractC0608d dVar = this.f319c;
                    AsyncServer.C2136c cVar = this.f320d;
                    T t = (T) new C0701h(this, serverSocketChannel, h, a);
                    cVar.f1564a = t;
                    dVar.mo11273a((AbstractC0704k) t);
                } catch (IOException e2) {
                    e = e2;
                    Log.e("NIO", "wtf", e);
                    C0697e.m330a(h, serverSocketChannel);
                    this.f319c.mo11271a(e);
                }
            } catch (IOException e3) {
                h = null;
                e = e3;
                Log.e("NIO", "wtf", e);
                C0697e.m330a(h, serverSocketChannel);
                this.f319c.mo11271a(e);
            }
        } catch (IOException e4) {
            h = null;
            e = e4;
            serverSocketChannel = null;
            Log.e("NIO", "wtf", e);
            C0697e.m330a(h, serverSocketChannel);
            this.f319c.mo11271a(e);
        }
    }
}
