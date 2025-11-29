package cn.jiguang.p107bm;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p103bi.C1106h;
import com.p416ut.device.AidConstants;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: cn.jiguang.bm.b */
/* loaded from: classes.dex */
public class C1127b {

    /* renamed from: a */
    private static volatile C1127b f5926a;

    /* renamed from: b */
    private static final Object f5927b = new Object();

    /* renamed from: c */
    private boolean f5928c = false;

    /* renamed from: d */
    private ConcurrentHashMap<Integer, AbstractC1126a> f5929d = new ConcurrentHashMap<>();

    /* renamed from: e */
    private Handler f5930e;

    /* renamed from: f */
    private HandlerThread f5931f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: cn.jiguang.bm.b$a */
    /* loaded from: classes.dex */
    public class HandlerC1129a extends Handler {
        public HandlerC1129a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                AbstractC1126a aVar = (AbstractC1126a) C1127b.this.f5929d.get(Integer.valueOf(message.what));
                if (aVar != null) {
                    aVar.mo18996a(message);
                    if (aVar.f5925c == 1) {
                        sendEmptyMessageDelayed(message.what, C1106h.m19962a().m19935f() * AidConstants.EVENT_REQUEST_STARTED);
                    } else {
                        C1127b.this.f5929d.remove(Integer.valueOf(message.what));
                    }
                } else {
                    C1037c.m20337g("TaskHandlerManager_xxx", "miss task:" + message.what);
                }
            } catch (Throwable th) {
                C1037c.m20337g("TaskHandlerManager_xxx", "handleMessage,e:" + th);
            }
        }
    }

    private C1127b() {
    }

    /* renamed from: a */
    public static C1127b m19834a() {
        if (f5926a == null) {
            synchronized (f5927b) {
                if (f5926a == null) {
                    f5926a = new C1127b();
                }
            }
        }
        return f5926a;
    }

    /* renamed from: a */
    public void m19832a(int i, long j, AbstractC1126a aVar) {
        if (this.f5930e != null) {
            aVar.f5924b = j;
            aVar.f5925c = 1;
            this.f5929d.put(Integer.valueOf(i), aVar);
            if (this.f5930e.hasMessages(i)) {
                C1037c.m20337g("TaskHandlerManager_xxx", "registerFixedAction,same action in handler,will replace");
                this.f5930e.removeMessages(i);
            }
            this.f5930e.sendEmptyMessageDelayed(i, j);
        }
    }

    /* renamed from: a */
    public synchronized void m19831a(Context context) {
        if (!this.f5928c) {
            if (context == null) {
                C1037c.m20344c("TaskHandlerManager_xxx", "init context is null");
                return;
            }
            C1037c.m20344c("TaskHandlerManager_xxx", "init task manager...");
            try {
                if (this.f5931f == null || !this.f5931f.isAlive()) {
                    this.f5931f = new HandlerThread("jg_tsk_thread") { // from class: cn.jiguang.bm.b.1
                        @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
                        public void run() {
                            try {
                                super.run();
                            } catch (RuntimeException e) {
                                C1037c.m20335i("TaskHandlerManager_xxx", "handler thread run e:" + e + "  t=" + Thread.currentThread().getName() + "_" + Thread.currentThread().getId());
                            }
                        }
                    };
                    this.f5931f.start();
                }
                this.f5930e = new HandlerC1129a(this.f5931f.getLooper() == null ? Looper.getMainLooper() : this.f5931f.getLooper());
            } catch (Exception unused) {
                this.f5930e = new HandlerC1129a(Looper.getMainLooper());
            }
            this.f5928c = true;
        }
    }

    /* renamed from: a */
    public boolean m19833a(int i) {
        Handler handler = this.f5930e;
        if (handler == null) {
            return false;
        }
        return handler.hasMessages(i);
    }

    /* renamed from: b */
    public void m19829b(int i) {
        if (this.f5930e != null) {
            this.f5929d.remove(Integer.valueOf(i));
            this.f5930e.removeMessages(i);
        }
    }

    /* renamed from: b */
    public void m19828b(int i, long j, AbstractC1126a aVar) {
        if (this.f5930e != null) {
            aVar.f5925c = 2;
            this.f5929d.put(Integer.valueOf(i), aVar);
            if (this.f5930e.hasMessages(i)) {
                C1037c.m20344c("TaskHandlerManager_xxx", "sendMsg,replace:" + i);
                this.f5930e.removeMessages(i);
            } else {
                C1037c.m20344c("TaskHandlerManager_xxx", "sendMsg,action=" + i);
            }
            this.f5930e.sendEmptyMessageDelayed(i, j);
        }
    }
}
