package b.b.a;

import com.koushikdutta.async.AsyncServer;
import java.util.PriorityQueue;

/* renamed from: b.b.a.f  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public class C0123f extends Thread {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ G f119a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PriorityQueue f120b;
    public final /* synthetic */ AsyncServer c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0123f(AsyncServer asyncServer, String str, G g, PriorityQueue priorityQueue) {
        super(str);
        this.c = asyncServer;
        this.f119a = g;
        this.f120b = priorityQueue;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        ThreadLocal threadLocal;
        ThreadLocal threadLocal2;
        try {
            threadLocal2 = AsyncServer.e;
            threadLocal2.set(this.c);
            AsyncServer.b(this.c, this.f119a, this.f120b);
        } finally {
            threadLocal = AsyncServer.e;
            threadLocal.remove();
        }
    }
}
