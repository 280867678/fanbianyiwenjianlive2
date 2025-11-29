package mtopsdk.xstate;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import f.b.c.e;
import mtopsdk.xstate.d.a;

/* loaded from: classes.dex */
public class XStateService extends Service {

    /* renamed from: c  reason: collision with root package name */
    private static final String f12971c = "mtopsdk.XStateService";

    /* renamed from: a  reason: collision with root package name */
    a.AbstractBinderC0349a f12972a = null;

    /* renamed from: b  reason: collision with root package name */
    Object f12973b = new Object();

    /* loaded from: classes.dex */
    class a extends a.AbstractBinderC0349a {
        public a() {
        }

        @Override // mtopsdk.xstate.d.a
        public void E() throws RemoteException {
            f.a();
        }

        @Override // mtopsdk.xstate.d.a
        public void c(String str, String str2) throws RemoteException {
            f.a(str, str2);
        }

        @Override // mtopsdk.xstate.d.a
        public String e(String str) throws RemoteException {
            return f.a(str);
        }

        @Override // mtopsdk.xstate.d.a
        public String f(String str) throws RemoteException {
            return f.b(str);
        }

        @Override // mtopsdk.xstate.d.a
        public void init() throws RemoteException {
            f.a(XStateService.this.getBaseContext());
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        synchronized (this.f12973b) {
            if (this.f12972a == null) {
                this.f12972a = new a();
                try {
                    this.f12972a.init();
                } catch (RemoteException e2) {
                    e.a(f12971c, "[onBind]init() exception", e2);
                } catch (Throwable th) {
                    e.a(f12971c, "[onBind]init() error", th);
                }
            }
        }
        if (e.a(e.a.InfoEnable)) {
            e.c(f12971c, "[onBind] XStateService  stub= " + this.f12972a.hashCode());
        }
        return this.f12972a;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        synchronized (this.f12973b) {
            if (this.f12972a != null) {
                try {
                    this.f12972a.E();
                } catch (RemoteException e2) {
                    e.a(f12971c, "[onDestroy]unInit() exception", e2);
                } catch (Throwable th) {
                    e.a(f12971c, "[onDestroy]unInit() error", th);
                }
            }
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i2, int i3) {
        return 2;
    }
}
