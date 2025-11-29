package d.e.a.a;

import android.os.Handler;
import com.duoduo.dj.App;
import com.duoduo.util.u;
import d.e.a.a.d;
import java.util.ArrayList;

/* compiled from: MsgMgr.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private static final String f7762a = "MsgMgr";

    /* renamed from: e  reason: collision with root package name */
    static boolean f7766e;

    /* renamed from: b  reason: collision with root package name */
    static final c f7763b = new c();

    /* renamed from: c  reason: collision with root package name */
    static final long f7764c = App.g();

    /* renamed from: d  reason: collision with root package name */
    static final Handler f7765d = App.f();

    /* renamed from: f  reason: collision with root package name */
    static ArrayList<ArrayList<d.e.a.a.a>> f7767f = new ArrayList<>(d.e.a.a.b.values().length);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MsgMgr.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AbstractRunnableC0197c f7768a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f7769b;

        a(AbstractRunnableC0197c cVar, String str) {
            this.f7768a = cVar;
            this.f7769b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f7768a.run();
            } catch (Throwable th) {
                u.a(false, "同步跨线程调用崩溃，崩溃栈信息为：\r\n" + u.a(th) + "\r\n同步调用来源栈信息：\r\n" + this.f7769b);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MsgMgr.java */
    /* loaded from: classes.dex */
    public class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AbstractRunnableC0197c f7771a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f7772b;

        b(AbstractRunnableC0197c cVar, String str) {
            this.f7771a = cVar;
            this.f7772b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            long currentTimeMillis = System.currentTimeMillis();
            try {
                this.f7771a.run();
            } catch (Throwable th) {
                u.a(false, "异步调用崩溃，崩溃栈信息为：\r\n" + u.a(th) + "\r\n异步调用来源栈信息：\r\n" + this.f7772b);
            }
            long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
            if (currentTimeMillis2 > 150 && Thread.currentThread().getId() == App.g()) {
                com.duoduo.util.v0.a.e(c.f7762a, this.f7772b);
                com.duoduo.util.v0.a.e(c.f7762a, "消息执行超时，time=" + currentTimeMillis2);
            }
        }
    }

    /* compiled from: MsgMgr.java */
    /* renamed from: d.e.a.a.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static abstract class AbstractRunnableC0197c<T extends d.e.a.a.a> implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        protected T f7774a;

        /* renamed from: b  reason: collision with root package name */
        public d.e.a.a.b f7775b = d.e.a.a.b.OBSERVER_ID_RESERVE;

        /* renamed from: c  reason: collision with root package name */
        public boolean f7776c = false;

        public abstract void a();

        protected final void b() {
            if (this.f7776c) {
                synchronized (this) {
                    notify();
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!c.f7766e) {
                int ordinal = this.f7775b.ordinal();
                ArrayList<d.e.a.a.a> arrayList = c.f7767f.get(ordinal);
                d.a b2 = d.e.a.a.d.b(ordinal, arrayList.size());
                while (true) {
                    int i2 = b2.f7782b;
                    if (i2 >= b2.f7783c) {
                        break;
                    }
                    this.f7774a = (T) arrayList.get(i2);
                    a();
                    b2.f7782b++;
                }
                this.f7774a = null;
                d.e.a.a.d.a();
            }
            b();
        }
    }

    static {
        for (int i2 = 0; i2 < d.e.a.a.b.values().length; i2++) {
            f7767f.add(new ArrayList<>());
        }
    }

    c() {
    }

    public static c b() {
        return f7763b;
    }

    public void a(d.e.a.a.b bVar, d.e.a.a.a aVar) {
        u.a(bVar.a(), aVar);
        u.b();
        ArrayList<d.e.a.a.a> arrayList = f7767f.get(bVar.ordinal());
        if (!arrayList.contains(aVar)) {
            arrayList.add(aVar);
            d.e.a.a.d.a(bVar.ordinal());
            return;
        }
        u.a(false, "已经attach过了");
    }

    /* compiled from: MsgMgr.java */
    /* loaded from: classes.dex */
    public static abstract class d extends AbstractRunnableC0197c<d.e.a.a.a> {

        /* renamed from: d  reason: collision with root package name */
        protected int f7777d;

        public d(int i2) {
            this();
            this.f7777d = i2;
        }

        @Override // d.e.a.a.c.AbstractRunnableC0197c
        public abstract void a();

        @Override // d.e.a.a.c.AbstractRunnableC0197c, java.lang.Runnable
        public final void run() {
            a();
            b();
        }

        public d() {
        }
    }

    public void b(d.e.a.a.b bVar, d.e.a.a.a aVar) {
        u.a(bVar.a(), aVar);
        u.b();
        ArrayList<d.e.a.a.a> arrayList = f7767f.get(bVar.ordinal());
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (arrayList.get(i2) == aVar) {
                arrayList.remove(aVar);
                d.e.a.a.d.a(bVar.ordinal(), i2);
                return;
            }
        }
        u.a(false, "没有attach就要detach或者detach多次");
    }

    public <T extends d.e.a.a.a> void a(d.e.a.a.b bVar, int i2, AbstractRunnableC0197c<T> cVar) {
        if (App.p()) {
            u.a(false, "模块release函数不允许发通知了，需要的话应该在IAppObserver_PrepareExitApp里做");
        }
        cVar.f7775b = bVar;
        a(f7765d, i2, cVar);
    }

    public <T extends d.e.a.a.a> void b(d.e.a.a.b bVar, AbstractRunnableC0197c<T> cVar) {
        if (App.p()) {
            u.a(false, "模块release函数不允许发通知了，需要的话应该在IAppObserver_PrepareExitApp里做");
        }
        cVar.f7775b = bVar;
        a(f7765d, cVar);
    }

    public <T extends d.e.a.a.a> void a(d.e.a.a.b bVar, AbstractRunnableC0197c<T> cVar) {
        if (App.p()) {
            u.a(false, "模块release函数不允许发通知了，需要的话应该在IAppObserver_PrepareExitApp里做");
        }
        cVar.f7775b = bVar;
        a(f7765d, 0, cVar);
    }

    public void b(d dVar) {
        a(f7765d, (AbstractRunnableC0197c) dVar);
    }

    public void a(int i2, d dVar) {
        a(f7765d, i2, dVar);
    }

    public void a(d dVar) {
        a(f7765d, dVar);
    }

    public <T extends d.e.a.a.a> void a(Handler handler, AbstractRunnableC0197c<T> cVar) {
        long currentTimeMillis = System.currentTimeMillis();
        if (handler.getLooper().getThread().getId() == Thread.currentThread().getId()) {
            cVar.run();
        } else {
            cVar.f7776c = true;
            try {
                synchronized (cVar) {
                    if (com.duoduo.util.b.IS_DEBUG) {
                        handler.post(new a(cVar, u.a()));
                    } else {
                        handler.post(cVar);
                    }
                    cVar.wait();
                }
                cVar.f7776c = false;
            } catch (InterruptedException e2) {
                e2.printStackTrace();
            }
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (currentTimeMillis2 > 150 && Thread.currentThread().getId() == App.g()) {
            com.duoduo.util.v0.a.e(f7762a, u.a());
            com.duoduo.util.v0.a.e(f7762a, "同步消息执行超时，time=" + currentTimeMillis2);
        }
    }

    public <T extends d.e.a.a.a> void a(Handler handler, int i2, AbstractRunnableC0197c<T> cVar) {
        if (com.duoduo.util.b.IS_DEBUG) {
            handler.postDelayed(new b(cVar, u.a()), i2);
        } else {
            handler.postDelayed(cVar, i2);
        }
    }

    public void a(Handler handler, d dVar) {
        a(handler, 0, dVar);
    }

    public void a() {
        f7766e = true;
    }
}
