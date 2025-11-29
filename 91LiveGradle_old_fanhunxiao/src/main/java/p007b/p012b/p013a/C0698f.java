package p007b.p012b.p013a;

import com.koushikdutta.async.AsyncServer;
import java.util.PriorityQueue;

/* access modifiers changed from: package-private */
/* renamed from: b.b.a.f */
public class C0698f extends Thread {

    /* renamed from: a */
    public final /* synthetic */ C0597G f313a;

    /* renamed from: b */
    public final /* synthetic */ PriorityQueue f314b;

    /* renamed from: c */
    public final /* synthetic */ AsyncServer f315c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0698f(AsyncServer asyncServer, String str, C0597G g, PriorityQueue priorityQueue) {
        super(str);
        this.f315c = asyncServer;
        this.f313a = g;
        this.f314b = priorityQueue;
    }

    public void run() {
        try {
            AsyncServer.f1552e.set(this.f315c);
            AsyncServer.m1951b(this.f315c, this.f313a, this.f314b);
        } finally {
            AsyncServer.f1552e.remove();
        }
    }
}
