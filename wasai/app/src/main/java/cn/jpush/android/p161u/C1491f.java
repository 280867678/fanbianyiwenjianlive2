package cn.jpush.android.p161u;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import cn.jpush.android.helper.Logger;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: cn.jpush.android.u.f */
/* loaded from: classes.dex */
public class C1491f {

    /* renamed from: a */
    private static volatile C1491f f7159a;

    /* renamed from: b */
    private static final Object f7160b = new Object();

    /* renamed from: c */
    private boolean f7161c = false;

    /* renamed from: d */
    private ConcurrentHashMap<Integer, AbstractC1490e> f7162d = new ConcurrentHashMap<>();

    /* renamed from: e */
    private Handler f7163e;

    /* renamed from: cn.jpush.android.u.f$a */
    /* loaded from: classes.dex */
    class HandlerC1492a extends Handler {
        public HandlerC1492a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                AbstractC1490e eVar = (AbstractC1490e) C1491f.this.f7162d.get(Integer.valueOf(message.what));
                if (eVar != null) {
                    if (eVar.f7158c != 1) {
                        C1491f.this.f7162d.remove(Integer.valueOf(message.what));
                    }
                    eVar.mo17755a(message);
                    Logger.m18398d("InAppTaskHandlerManager", "delay message task time up, action: " + message.what + ", actionType: " + eVar.f7158c + ", hbTime: " + C1484b.m17793a().m17778d());
                    if (eVar.f7158c == 1) {
                        Logger.m18398d("InAppTaskHandlerManager", "delay message task time up, send next delay task, hbTime: " + C1484b.m17793a().m17778d());
                        sendEmptyMessageDelayed(message.what, ((long) C1484b.m17793a().m17778d()) * 1000);
                        return;
                    }
                    return;
                }
                Logger.m18388w("InAppTaskHandlerManager", "miss task:" + message.what);
            } catch (Throwable th) {
                Logger.m18388w("InAppTaskHandlerManager", "handleMessage,e:" + th);
            }
        }
    }

    private C1491f() {
    }

    /* renamed from: a */
    public static C1491f m17754a() {
        if (f7159a == null) {
            synchronized (f7160b) {
                if (f7159a == null) {
                    f7159a = new C1491f();
                }
            }
        }
        return f7159a;
    }

    /* renamed from: a */
    public void m17752a(int i, long j, AbstractC1490e eVar) {
        if (this.f7163e != null) {
            Logger.m18398d("InAppTaskHandlerManager", "send delay hb message task, action: " + i + ", time: " + j + ", type: 1");
            eVar.f7157b = j;
            eVar.f7158c = 1;
            this.f7162d.put(Integer.valueOf(i), eVar);
            if (this.f7163e.hasMessages(i)) {
                Logger.m18388w("InAppTaskHandlerManager", "registerFixedAction,same action in handler,will replace");
                this.f7163e.removeMessages(i);
            }
            this.f7163e.sendEmptyMessageDelayed(i, j);
        }
    }

    /* renamed from: a */
    public boolean m17753a(int i) {
        Handler handler = this.f7163e;
        if (handler == null) {
            return false;
        }
        return handler.hasMessages(i);
    }

    /* renamed from: b */
    public synchronized void m17750b() {
        if (!this.f7161c) {
            Logger.m18398d("InAppTaskHandlerManager", "init task manager...");
            try {
                this.f7163e = new HandlerC1492a(Looper.getMainLooper());
            } catch (Exception unused) {
                this.f7163e = new HandlerC1492a(Looper.getMainLooper());
            }
            this.f7161c = true;
        }
    }

    /* renamed from: b */
    public void m17749b(int i) {
        if (this.f7163e != null) {
            this.f7162d.remove(Integer.valueOf(i));
            this.f7163e.removeMessages(i);
        }
    }

    /* renamed from: b */
    public void m17748b(int i, long j, AbstractC1490e eVar) {
        if (this.f7163e != null) {
            eVar.f7158c = 2;
            this.f7162d.put(Integer.valueOf(i), eVar);
            if (this.f7163e.hasMessages(i)) {
                Logger.m18398d("InAppTaskHandlerManager", "sendMsg,replace:" + i);
                this.f7163e.removeMessages(i);
            } else {
                Logger.m18398d("InAppTaskHandlerManager", "sendMsg,action=" + i);
            }
            this.f7163e.sendEmptyMessageDelayed(i, j);
        }
    }
}
