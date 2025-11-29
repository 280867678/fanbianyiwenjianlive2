package razerdp.basepopup;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import razerdp.util.C21697c;
import razerdp.util.log.PopupLog;

/* renamed from: razerdp.basepopup.d */
/* loaded from: classes.dex */
public final class C21649d {

    /* renamed from: a */
    C21651a f67254a;

    /* renamed from: b */
    private WeakReference<Activity> f67255b;

    /* renamed from: c */
    private int f67256c;

    /* renamed from: a */
    static /* synthetic */ int m676a(C21649d dVar) {
        int i = dVar.f67256c;
        dVar.f67256c = i + 1;
        return i;
    }

    /* renamed from: b */
    static /* synthetic */ int m672b(C21649d dVar) {
        int i = dVar.f67256c;
        dVar.f67256c = i - 1;
        return i;
    }

    /* renamed from: razerdp.basepopup.d$a */
    /* loaded from: classes.dex */
    class C21651a implements AbstractC21648c {

        /* renamed from: c */
        private static final String f67258c = "razerdp.basepopup.e";

        /* renamed from: d */
        private static final String f67259d = "razerdp.basepopup.BasePopupSupporterLifeCycle";

        /* renamed from: e */
        private static final String f67260e = "razerdp.basepopup.BasePopupSupporterX";

        /* renamed from: b */
        private List<AbstractC21648c> f67262b = new ArrayList();

        C21651a(Context context) {
            try {
                if (C21649d.this.m677a(f67258c)) {
                    this.f67262b.add((AbstractC21648c) Class.forName(f67258c).newInstance());
                }
                if (C21649d.this.m677a(f67259d)) {
                    this.f67262b.add((AbstractC21648c) Class.forName(f67259d).newInstance());
                }
                if (C21649d.this.m677a(f67260e)) {
                    this.f67262b.add((AbstractC21648c) Class.forName(f67260e).newInstance());
                }
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
            } catch (IllegalAccessException e2) {
                e2.printStackTrace();
            } catch (InstantiationException e3) {
                e3.printStackTrace();
            }
            PopupLog.m446a(this.f67262b);
        }

        @Override // razerdp.basepopup.AbstractC21648c
        /* renamed from: a */
        public View mo669a(BasePopupWindow basePopupWindow, Activity activity) {
            if (C21697c.m469a(this.f67262b)) {
                return null;
            }
            for (AbstractC21648c cVar : this.f67262b) {
                View a = cVar.mo669a(basePopupWindow, activity);
                if (a != null) {
                    return a;
                }
            }
            return null;
        }

        @Override // razerdp.basepopup.AbstractC21648c
        /* renamed from: a */
        public BasePopupWindow mo668a(BasePopupWindow basePopupWindow, Object obj) {
            if (C21697c.m469a(this.f67262b)) {
                return null;
            }
            for (AbstractC21648c cVar : this.f67262b) {
                if (basePopupWindow.lifeCycleObserver != null) {
                    return basePopupWindow;
                }
                cVar.mo668a(basePopupWindow, obj);
            }
            return basePopupWindow;
        }

        @Override // razerdp.basepopup.AbstractC21648c
        /* renamed from: b */
        public BasePopupWindow mo667b(BasePopupWindow basePopupWindow, Object obj) {
            if (C21697c.m469a(this.f67262b)) {
                return null;
            }
            for (AbstractC21648c cVar : this.f67262b) {
                if (basePopupWindow.lifeCycleObserver == null) {
                    return basePopupWindow;
                }
                cVar.mo667b(basePopupWindow, obj);
            }
            return basePopupWindow;
        }
    }

    /* renamed from: razerdp.basepopup.d$b */
    /* loaded from: classes.dex */
    private static class C21652b {

        /* renamed from: a */
        private static C21649d f67263a = new C21649d();

        private C21652b() {
        }
    }

    private C21649d() {
        this.f67256c = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m678a(Context context) {
        if (this.f67254a == null) {
            if (context instanceof Application) {
                m679a((Application) context);
            } else {
                m679a((Application) context.getApplicationContext());
            }
            this.f67254a = new C21651a(context);
        }
    }

    /* renamed from: a */
    public Activity m680a() {
        WeakReference<Activity> weakReference = this.f67255b;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    /* renamed from: b */
    public boolean m673b() {
        Object[] objArr = new Object[1];
        objArr[0] = Boolean.valueOf(this.f67256c <= 0);
        PopupLog.m444a("isAppOnBackground", objArr);
        return this.f67256c <= 0;
    }

    /* renamed from: a */
    private void m679a(Application application) {
        application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: razerdp.basepopup.d.1
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) {
                C21649d.m676a(C21649d.this);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
                C21649d.this.f67255b = new WeakReference(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity) {
                C21649d.m672b(C21649d.this);
            }
        });
    }

    /* renamed from: c */
    public static C21649d m671c() {
        return C21652b.f67263a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m677a(String str) {
        try {
            Class.forName(str);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
