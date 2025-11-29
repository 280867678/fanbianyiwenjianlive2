package e.u.b.a.b;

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

/* compiled from: TaskStateMonitor.java */
/* loaded from: classes2.dex */
public final class a implements Runnable {

    /* renamed from: e  reason: collision with root package name */
    public static a f14126e;

    /* renamed from: f  reason: collision with root package name */
    public static Handler f14127f;

    /* renamed from: b  reason: collision with root package name */
    public Looper f14128b;

    /* renamed from: d  reason: collision with root package name */
    public volatile boolean f14130d = false;

    /* renamed from: c  reason: collision with root package name */
    public ExecutorService f14129c = Executors.newSingleThreadExecutor();

    /* compiled from: TaskStateMonitor.java */
    /* renamed from: e.u.b.a.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class HandlerC0166a extends Handler {
        public HandlerC0166a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i2 = message.what;
            if (i2 == 1) {
                b bVar = (b) message.obj;
                a.this.a(bVar.f14132a, bVar.f14133b, bVar.f14134c, bVar.f14135d, false);
            } else if (i2 == 2) {
                b bVar2 = (b) message.obj;
                a.this.a(bVar2.f14132a, bVar2.f14133b, bVar2.f14134c, (CosXmlResult) null, false);
            } else if (i2 == 3) {
                a.this.d();
            } else if (i2 == 4) {
                b bVar3 = (b) message.obj;
                a.this.a(bVar3.f14132a, bVar3.f14133b, bVar3.f14134c, bVar3.f14135d, true);
            } else if (i2 == 5) {
                b bVar4 = (b) message.obj;
                a.this.a(bVar4.f14132a, bVar4.f14133b, bVar4.f14134c, bVar4.f14135d, false);
            }
        }
    }

    /* compiled from: TaskStateMonitor.java */
    /* loaded from: classes2.dex */
    public class b {

        /* renamed from: a  reason: collision with root package name */
        public COSXMLTask f14132a;

        /* renamed from: b  reason: collision with root package name */
        public volatile TransferState f14133b;

        /* renamed from: c  reason: collision with root package name */
        public Exception f14134c;

        /* renamed from: d  reason: collision with root package name */
        public CosXmlResult f14135d;

        public b(a aVar) {
        }

        public /* synthetic */ b(a aVar, HandlerC0166a aVar2) {
            this(aVar);
        }
    }

    public static a f() {
        synchronized (a.class) {
            if (f14126e == null) {
                f14126e = new a();
            }
            f14126e.b();
        }
        return f14126e;
    }

    public final void b() {
        if (!this.f14130d) {
            this.f14129c.submit(this);
            this.f14130d = true;
        }
    }

    public void c() {
        f14127f.removeCallbacksAndMessages(null);
        Looper a2 = a();
        if (a2 != null) {
            if (Build.VERSION.SDK_INT >= 18) {
                a2.quitSafely();
            } else {
                a2.quit();
            }
        }
        this.f14130d = false;
    }

    public final void d() {
        c();
    }

    public final void e() throws NoSuchFieldException, IllegalAccessException, ClassNotFoundException, InvocationTargetException, InstantiationException {
        Constructor<?>[] declaredConstructors;
        Field declaredField = Looper.class.getDeclaredField("mQueue");
        declaredField.setAccessible(true);
        for (Constructor<?> constructor : Class.forName("android.os.MessageQueue").getDeclaredConstructors()) {
            constructor.setAccessible(true);
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            int length = parameterTypes.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                } else if (parameterTypes[i2].getName().equalsIgnoreCase("boolean")) {
                    declaredField.set(this.f14128b, constructor.newInstance(true));
                    break;
                } else {
                    i2++;
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this) {
            this.f14128b = Looper.myLooper();
            if (this.f14128b != null) {
                notifyAll();
            }
        }
        if (this.f14128b == null) {
            Looper.prepare();
            synchronized (this) {
                this.f14128b = Looper.myLooper();
                notifyAll();
            }
        }
        try {
            e();
        } catch (ClassNotFoundException e2) {
            e2.printStackTrace();
            BeaconService.getInstance().reportError("TaskStateMonitor", e2);
        } catch (IllegalAccessException e3) {
            e3.printStackTrace();
            BeaconService.getInstance().reportError("TaskStateMonitor", e3);
        } catch (InstantiationException e4) {
            e4.printStackTrace();
            BeaconService.getInstance().reportError("TaskStateMonitor", e4);
        } catch (NoSuchFieldException e5) {
            e5.printStackTrace();
            BeaconService.getInstance().reportError("TaskStateMonitor", e5);
        } catch (InvocationTargetException e6) {
            e6.printStackTrace();
            BeaconService.getInstance().reportError("TaskStateMonitor", e6);
        }
        f14127f = new HandlerC0166a(a());
        Looper.loop();
    }

    public Looper a() {
        if (!Thread.currentThread().isAlive()) {
            return null;
        }
        synchronized (this) {
            while (Thread.currentThread().isAlive() && this.f14128b == null) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                }
            }
        }
        return this.f14128b;
    }

    public void a(COSXMLTask cOSXMLTask, TransferState transferState, Exception exc, CosXmlResult cosXmlResult, boolean z) {
        cOSXMLTask.updateState(transferState, exc, cosXmlResult, z);
    }

    public void a(COSXMLTask cOSXMLTask, TransferState transferState, Exception exc, CosXmlResult cosXmlResult, int i2) {
        Handler handler = f14127f;
        if (handler != null) {
            Message obtainMessage = handler.obtainMessage();
            obtainMessage.what = i2;
            b bVar = new b(this, null);
            bVar.f14132a = cOSXMLTask;
            bVar.f14133b = transferState;
            bVar.f14134c = exc;
            bVar.f14135d = cosXmlResult;
            obtainMessage.obj = bVar;
            f14127f.sendMessage(obtainMessage);
        }
    }
}
