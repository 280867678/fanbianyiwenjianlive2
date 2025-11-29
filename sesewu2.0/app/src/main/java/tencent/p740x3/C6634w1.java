package tencent.p740x3;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* renamed from: tencent.x3.w1 */
/* loaded from: classes.dex */
public final class C6634w1 {

    /* renamed from: c */
    public static C6634w1 f24789c;

    /* renamed from: a */
    public Application.ActivityLifecycleCallbacks f24790a;

    /* renamed from: b */
    public final List<AbstractC6636b> f24791b = new ArrayList();

    /* renamed from: tencent.x3.w1$a */
    /* loaded from: classes.dex */
    public class C6635a implements Application.ActivityLifecycleCallbacks {
        public C6635a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            activity.toString();
            for (AbstractC6636b bVar : C6634w1.this.f24791b) {
                bVar.mo1478a();
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            activity.toString();
            for (AbstractC6636b bVar : C6634w1.this.f24791b) {
                bVar.mo1475c(activity);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            activity.toString();
            for (AbstractC6636b bVar : C6634w1.this.f24791b) {
                bVar.mo1477a(activity);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            activity.toString();
            for (AbstractC6636b bVar : C6634w1.this.f24791b) {
                bVar.mo1476b(activity);
            }
        }
    }

    /* renamed from: tencent.x3.w1$b */
    /* loaded from: classes.dex */
    public interface AbstractC6636b {
        /* renamed from: a */
        void mo1478a();

        /* renamed from: a */
        void mo1477a(Activity activity);

        /* renamed from: b */
        void mo1476b(Activity activity);

        /* renamed from: c */
        void mo1475c(Activity activity);
    }

    /* renamed from: a */
    public static synchronized C6634w1 m1498a() {
        C6634w1 w1Var;
        synchronized (C6634w1.class) {
            if (f24789c == null) {
                f24789c = new C6634w1();
            }
            w1Var = f24789c;
        }
        return w1Var;
    }

    /* renamed from: b */
    public final void m1497b(Context context, Cursor cursor) {
        if (this.f24790a == null && context != null) {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext instanceof Application) {
                if (context instanceof Application) {
                    C6618v1 a = C6618v1.m1510a();
                    if (a.f24703e == null) {
                        if (cursor != null) {
                            cursor.moveToFirst();
                            a.f24699a = cursor.getLong(0);
                            a.f24700b = cursor.getLong(1);
                            a.f24701c = cursor.getLong(2);
                            cursor.close();
                        } else {
                            Runtime runtime = Runtime.getRuntime();
                            ActivityManager.MemoryInfo a2 = C6645x1.m1487a(applicationContext);
                            a.f24699a = C6618v1.f24698i;
                            a.f24700b = runtime.totalMemory() - runtime.freeMemory();
                            a.f24701c = a2.totalMem - a2.availMem;
                        }
                        a.f24703e = new C6607u1(a);
                        C6634w1 a3 = m1498a();
                        AbstractC6636b bVar = a.f24703e;
                        synchronized (a3.f24791b) {
                            a3.f24791b.add(bVar);
                        }
                    }
                }
                C6677z1 a4 = C6677z1.m1466a();
                if (a4.f24881a == null) {
                    long nanoTime = System.nanoTime();
                    a4.f24886f = nanoTime;
                    a4.f24885e = nanoTime;
                    a4.f24881a = new C6662y1(a4);
                    C6634w1 a5 = m1498a();
                    AbstractC6636b bVar2 = a4.f24881a;
                    synchronized (a5.f24791b) {
                        a5.f24791b.add(bVar2);
                    }
                }
                C6635a aVar = new C6635a();
                this.f24790a = aVar;
                ((Application) applicationContext).registerActivityLifecycleCallbacks(aVar);
            }
        }
    }
}
