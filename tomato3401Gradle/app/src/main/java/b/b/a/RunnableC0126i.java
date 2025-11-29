package b.b.a;

import android.util.Log;
import b.b.a.a.d;
import b.b.a.e.e;
import com.koushikdutta.async.AsyncServer;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.channels.SelectionKey;
import java.nio.channels.ServerSocketChannel;

/* renamed from: b.b.a.i  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public class RunnableC0126i implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ InetAddress f122a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f123b;
    public final /* synthetic */ d c;
    public final /* synthetic */ AsyncServer.c d;
    public final /* synthetic */ AsyncServer e;

    public RunnableC0126i(AsyncServer asyncServer, InetAddress inetAddress, int i, d dVar, AsyncServer.c cVar) {
        this.e = asyncServer;
        this.f122a = inetAddress;
        this.f123b = i;
        this.c = dVar;
        this.d = cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [T, b.b.a.k, b.b.a.h] */
    @Override // java.lang.Runnable
    public void run() {
        H h;
        ServerSocketChannel serverSocketChannel;
        IOException e;
        G g;
        try {
            serverSocketChannel = ServerSocketChannel.open();
            try {
                h = new H(serverSocketChannel);
            } catch (IOException e2) {
                e = e2;
                h = null;
            }
            try {
                serverSocketChannel.socket().bind(this.f122a == null ? new InetSocketAddress(this.f123b) : new InetSocketAddress(this.f122a, this.f123b));
                g = this.e.g;
                SelectionKey a2 = h.a(g.a());
                a2.attach(this.c);
                d dVar = this.c;
                AsyncServer.c cVar = this.d;
                ?? hVar = new C0125h(this, serverSocketChannel, h, a2);
                cVar.f573a = hVar;
                dVar.a((AbstractC0128k) hVar);
            } catch (IOException e3) {
                e = e3;
                Log.e("NIO", "wtf", e);
                e.a(h, serverSocketChannel);
                this.c.a(e);
            }
        } catch (IOException e4) {
            e = e4;
            h = null;
            serverSocketChannel = null;
        }
    }
}
