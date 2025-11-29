package p067e.p119e.p120a.p121a.p123d.p124c;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.coloros.ocs.base.common.AuthResult;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import p067e.p119e.p120a.p121a.p122c.C4263a;
import p067e.p119e.p120a.p121a.p123d.p124c.C4269a;
import p067e.p119e.p120a.p121a.p126e.C4298a;

/* renamed from: e.e.a.a.d.c.k */
/* loaded from: classes.dex */
public class C4294k implements AbstractC4282d {

    /* renamed from: d */
    public static final String f13136d = "k";

    /* renamed from: a */
    public Lock f13137a = new ReentrantLock();

    /* renamed from: b */
    public C4269a f13138b;

    /* renamed from: c */
    public C4269a.AbstractC4275f f13139c;

    public C4294k(Context context, C4269a aVar, C4269a.AbstractC4273d dVar, C4298a aVar2) {
        C4263a.m9333d(f13136d, "init color client impl");
        this.f13138b = aVar;
        this.f13139c = this.f13138b.m9326a().mo9263a(context, Looper.getMainLooper(), aVar2, dVar);
    }

    @Override // p067e.p119e.p120a.p121a.p123d.p124c.AbstractC4282d
    /* renamed from: a */
    public <T> void mo9276a(C4285g<T> gVar) {
        C4269a.AbstractC4275f fVar = this.f13139c;
        if (fVar != null) {
            fVar.mo9318a(gVar);
        }
    }

    @Override // p067e.p119e.p120a.p121a.p123d.p124c.AbstractC4282d
    public void connect() {
        C4263a.m9336a(f13136d, "connect()");
        this.f13137a.lock();
        try {
            try {
                if (this.f13139c != null) {
                    this.f13139c.connect();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } finally {
            this.f13137a.unlock();
        }
    }

    @Override // p067e.p119e.p120a.p121a.p123d.p124c.AbstractC4282d
    public void disconnect() {
        this.f13137a.lock();
        try {
            try {
                if (this.f13139c != null && this.f13139c.isConnected()) {
                    this.f13139c.disconnect();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } finally {
            this.f13137a.unlock();
        }
    }

    @Override // p067e.p119e.p120a.p121a.p123d.p124c.AbstractC4282d
    public boolean isConnected() {
        C4269a.AbstractC4275f fVar = this.f13139c;
        if (fVar != null) {
            return fVar.isConnected();
        }
        return false;
    }

    @Override // p067e.p119e.p120a.p121a.p123d.p124c.AbstractC4282d
    /* renamed from: a */
    public AuthResult mo9278a() {
        C4269a.AbstractC4275f fVar = this.f13139c;
        if (fVar != null) {
            return fVar.mo9324a();
        }
        return null;
    }

    @Override // p067e.p119e.p120a.p121a.p123d.p124c.AbstractC4282d
    /* renamed from: a */
    public void mo9277a(AbstractC4284f fVar, Handler handler) {
        C4269a.AbstractC4275f fVar2 = this.f13139c;
        if (fVar2 != null) {
            fVar2.mo9319a(fVar, handler);
        }
    }

    @Override // p067e.p119e.p120a.p121a.p123d.p124c.AbstractC4282d
    /* renamed from: a */
    public void mo9275a(AbstractC4295l lVar) {
        C4269a.AbstractC4275f fVar = this.f13139c;
        if (fVar != null) {
            fVar.mo9316a(lVar);
        }
    }
}
