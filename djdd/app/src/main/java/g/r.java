package g;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import javax.annotation.Nullable;

/* compiled from: EventListener.java */
/* loaded from: classes.dex */
public abstract class r {
    public static final r NONE = new a();

    /* compiled from: EventListener.java */
    /* loaded from: classes.dex */
    class a extends r {
        a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EventListener.java */
    /* loaded from: classes.dex */
    public class b implements c {
        b() {
        }

        @Override // g.r.c
        public r a(e eVar) {
            return r.this;
        }
    }

    /* compiled from: EventListener.java */
    /* loaded from: classes.dex */
    public interface c {
        r a(e eVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static c a(r rVar) {
        return new b();
    }

    public void a(e eVar) {
    }

    public void a(e eVar, long j2) {
    }

    public void a(e eVar, c0 c0Var) {
    }

    public void a(e eVar, e0 e0Var) {
    }

    public void a(e eVar, j jVar) {
    }

    public void a(e eVar, @Nullable t tVar) {
    }

    public void a(e eVar, IOException iOException) {
    }

    public void a(e eVar, String str) {
    }

    public void a(e eVar, String str, List<InetAddress> list) {
    }

    public void a(e eVar, InetSocketAddress inetSocketAddress, Proxy proxy) {
    }

    public void a(e eVar, InetSocketAddress inetSocketAddress, Proxy proxy, @Nullable a0 a0Var) {
    }

    public void a(e eVar, InetSocketAddress inetSocketAddress, Proxy proxy, @Nullable a0 a0Var, IOException iOException) {
    }

    public void b(e eVar) {
    }

    public void b(e eVar, long j2) {
    }

    public void b(e eVar, j jVar) {
    }

    public void c(e eVar) {
    }

    public void d(e eVar) {
    }

    public void e(e eVar) {
    }

    public void f(e eVar) {
    }

    public void g(e eVar) {
    }
}
