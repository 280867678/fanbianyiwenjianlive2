package e.e.a.a.d.c;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.coloros.ocs.base.common.AuthResult;
import e.e.a.a.d.c.a;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes.dex */
public class k implements d {

    /* renamed from: d  reason: collision with root package name */
    public static final String f8667d = "k";

    /* renamed from: a  reason: collision with root package name */
    public Lock f8668a = new ReentrantLock();

    /* renamed from: b  reason: collision with root package name */
    public a f8669b;

    /* renamed from: c  reason: collision with root package name */
    public a.f f8670c;

    public k(Context context, a aVar, a.d dVar, e.e.a.a.e.a aVar2) {
        e.e.a.a.c.a.d(f8667d, "init color client impl");
        this.f8669b = aVar;
        this.f8670c = this.f8669b.a().a(context, Looper.getMainLooper(), aVar2, dVar);
    }

    @Override // e.e.a.a.d.c.d
    public <T> void a(g<T> gVar) {
        a.f fVar = this.f8670c;
        if (fVar != null) {
            fVar.a(gVar);
        }
    }

    @Override // e.e.a.a.d.c.d
    public void connect() {
        e.e.a.a.c.a.a(f8667d, "connect()");
        this.f8668a.lock();
        try {
            try {
                if (this.f8670c != null) {
                    this.f8670c.connect();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        } finally {
            this.f8668a.unlock();
        }
    }

    @Override // e.e.a.a.d.c.d
    public void disconnect() {
        this.f8668a.lock();
        try {
            try {
                if (this.f8670c != null && this.f8670c.isConnected()) {
                    this.f8670c.disconnect();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        } finally {
            this.f8668a.unlock();
        }
    }

    @Override // e.e.a.a.d.c.d
    public boolean isConnected() {
        a.f fVar = this.f8670c;
        if (fVar != null) {
            return fVar.isConnected();
        }
        return false;
    }

    @Override // e.e.a.a.d.c.d
    public AuthResult a() {
        a.f fVar = this.f8670c;
        if (fVar != null) {
            return fVar.a();
        }
        return null;
    }

    @Override // e.e.a.a.d.c.d
    public void a(f fVar, Handler handler) {
        a.f fVar2 = this.f8670c;
        if (fVar2 != null) {
            fVar2.a(fVar, handler);
        }
    }

    @Override // e.e.a.a.d.c.d
    public void a(l lVar) {
        a.f fVar = this.f8670c;
        if (fVar != null) {
            fVar.a(lVar);
        }
    }
}
