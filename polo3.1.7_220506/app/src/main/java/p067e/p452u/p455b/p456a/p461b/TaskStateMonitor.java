package p067e.p452u.p455b.p456a.p461b;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.tencent.cos.xml.BeaconService;
import com.tencent.cos.xml.model.CosXmlResult;
import com.tencent.cos.xml.transfer.COSXMLTask;
import com.tencent.cos.xml.transfer.TransferState;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* renamed from: e.u.b.a.b.a */
/* loaded from: classes2.dex */
public final class TaskStateMonitor implements Runnable {

    /* renamed from: e */
    public static TaskStateMonitor f20387e;

    /* renamed from: f */
    public static Handler f20388f;

    /* renamed from: b */
    public Looper f20389b;

    /* renamed from: d */
    public volatile boolean f20391d = false;

    /* renamed from: c */
    public ExecutorService f20390c = Executors.newSingleThreadExecutor();

    /* compiled from: TaskStateMonitor.java */
    /* renamed from: e.u.b.a.b.a$a */
    /* loaded from: classes2.dex */
    public class HandlerC6078a extends Handler {
        public HandlerC6078a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                C6079b bVar = (C6079b) message.obj;
                TaskStateMonitor.this.m953a(bVar.f20393a, bVar.f20394b, bVar.f20395c, bVar.f20396d, false);
            } else if (i == 2) {
                C6079b bVar2 = (C6079b) message.obj;
                TaskStateMonitor.this.m953a(bVar2.f20393a, bVar2.f20394b, bVar2.f20395c, (CosXmlResult) null, false);
            } else if (i == 3) {
                TaskStateMonitor.this.m949d();
            } else if (i == 4) {
                C6079b bVar3 = (C6079b) message.obj;
                TaskStateMonitor.this.m953a(bVar3.f20393a, bVar3.f20394b, bVar3.f20395c, bVar3.f20396d, true);
            } else if (i == 5) {
                C6079b bVar4 = (C6079b) message.obj;
                TaskStateMonitor.this.m953a(bVar4.f20393a, bVar4.f20394b, bVar4.f20395c, bVar4.f20396d, false);
            }
        }
    }

    /* compiled from: TaskStateMonitor.java */
    /* renamed from: e.u.b.a.b.a$b */
    /* loaded from: classes2.dex */
    public class C6079b {

        /* renamed from: a */
        public COSXMLTask f20393a;

        /* renamed from: b */
        public volatile TransferState f20394b;

        /* renamed from: c */
        public Exception f20395c;

        /* renamed from: d */
        public CosXmlResult f20396d;

        public C6079b(TaskStateMonitor aVar) {
        }

        public /* synthetic */ C6079b(TaskStateMonitor aVar, HandlerC6078a aVar2) {
            this(aVar);
        }
    }

    /* renamed from: f */
    public static TaskStateMonitor m947f() {
        synchronized (TaskStateMonitor.class) {
            if (f20387e == null) {
                f20387e = new TaskStateMonitor();
            }
            f20387e.m951b();
        }
        return f20387e;
    }

    /* renamed from: b */
    public final void m951b() {
        if (!this.f20391d) {
            this.f20390c.submit(this);
            this.f20391d = true;
        }
    }

    /* renamed from: c */
    public void m950c() {
        f20388f.removeCallbacksAndMessages(null);
        Looper a = m955a();
        if (a != null) {
            if (Build.VERSION.SDK_INT >= 18) {
                a.quitSafely();
            } else {
                a.quit();
            }
        }
        this.f20391d = false;
    }

    /* renamed from: d */
    public final void m949d() {
        m950c();
    }

    /* renamed from: e */
    public final void m948e() throws NoSuchFieldException, IllegalAccessException, ClassNotFoundException, InvocationTargetException, InstantiationException {
        Constructor<?>[] declaredConstructors;
        Field declaredField = Looper.class.getDeclaredField("mQueue");
        declaredField.setAccessible(true);
        for (Constructor<?> constructor : Class.forName("android.os.MessageQueue").getDeclaredConstructors()) {
            constructor.setAccessible(true);
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            int length = parameterTypes.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                } else if (parameterTypes[i].getName().equalsIgnoreCase("boolean")) {
                    declaredField.set(this.f20389b, constructor.newInstance(true));
                    break;
                } else {
                    i++;
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this) {
            this.f20389b = Looper.myLooper();
            if (this.f20389b != null) {
                notifyAll();
            }
        }
        if (this.f20389b == null) {
            Looper.prepare();
            synchronized (this) {
                this.f20389b = Looper.myLooper();
                notifyAll();
            }
        }
        try {
            m948e();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            BeaconService.getInstance().reportError("TaskStateMonitor", e);
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
            BeaconService.getInstance().reportError("TaskStateMonitor", e2);
        } catch (InstantiationException e3) {
            e3.printStackTrace();
            BeaconService.getInstance().reportError("TaskStateMonitor", e3);
        } catch (NoSuchFieldException e4) {
            e4.printStackTrace();
            BeaconService.getInstance().reportError("TaskStateMonitor", e4);
        } catch (InvocationTargetException e5) {
            e5.printStackTrace();
            BeaconService.getInstance().reportError("TaskStateMonitor", e5);
        }
        f20388f = new HandlerC6078a(m955a());
        Looper.loop();
    }

    /* renamed from: a */
    public Looper m955a() {
        if (!Thread.currentThread().isAlive()) {
            return null;
        }
        synchronized (this) {
            while (Thread.currentThread().isAlive() && this.f20389b == null) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                }
            }
        }
        return this.f20389b;
    }

    /* renamed from: a */
    public void m953a(COSXMLTask cOSXMLTask, TransferState transferState, Exception exc, CosXmlResult cosXmlResult, boolean z) {
        cOSXMLTask.updateState(transferState, exc, cosXmlResult, z);
    }

    /* renamed from: a */
    public void m954a(COSXMLTask cOSXMLTask, TransferState transferState, Exception exc, CosXmlResult cosXmlResult, int i) {
        Handler handler = f20388f;
        if (handler != null) {
            Message obtainMessage = handler.obtainMessage();
            obtainMessage.what = i;
            C6079b bVar = new C6079b(this, null);
            bVar.f20393a = cOSXMLTask;
            bVar.f20394b = transferState;
            bVar.f20395c = exc;
            bVar.f20396d = cosXmlResult;
            obtainMessage.obj = bVar;
            f20388f.sendMessage(obtainMessage);
        }
    }
}
