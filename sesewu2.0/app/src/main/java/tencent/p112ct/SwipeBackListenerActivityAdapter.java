package tencent.p112ct;

import android.app.Activity;
import android.app.ActivityOptions;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import me.imid.swipebacklayout.lib.SwipeBackLayout;

/* renamed from: tencent.ct.c */
/* loaded from: classes.dex */
public class SwipeBackListenerActivityAdapter implements SwipeBackLayout.AbstractC0794c {

    /* renamed from: a */
    public final WeakReference<Activity> f7122a;

    public SwipeBackListenerActivityAdapter(Activity activity) {
        this.f7122a = new WeakReference<>(activity);
    }

    @Override // me.imid.swipebacklayout.lib.SwipeBackLayout.AbstractC0794c
    /* renamed from: a */
    public void mo9311a() {
        Activity activity = this.f7122a.get();
        if (activity != null && !activity.isFinishing()) {
            activity.finish();
            activity.overridePendingTransition(0, 0);
        }
    }

    @Override // me.imid.swipebacklayout.lib.SwipeBackLayout.AbstractC0793b
    /* renamed from: b */
    public void mo9310b() {
    }

    @Override // me.imid.swipebacklayout.lib.SwipeBackLayout.AbstractC0793b
    /* renamed from: c */
    public void mo9309c(int i) {
        Class<?>[] declaredClasses;
        Activity activity = this.f7122a.get();
        if (activity != null) {
            try {
                Method declaredMethod = Activity.class.getDeclaredMethod("getActivityOptions", new Class[0]);
                declaredMethod.setAccessible(true);
                Object invoke = declaredMethod.invoke(activity, new Object[0]);
                Class<?> cls = null;
                for (Class<?> cls2 : Activity.class.getDeclaredClasses()) {
                    if (cls2.getSimpleName().contains("TranslucentConversionListener")) {
                        cls = cls2;
                    }
                }
                Method declaredMethod2 = Activity.class.getDeclaredMethod("convertToTranslucent", cls, ActivityOptions.class);
                declaredMethod2.setAccessible(true);
                declaredMethod2.invoke(activity, null, invoke);
            } catch (Throwable unused) {
            }
        }
    }

    @Override // me.imid.swipebacklayout.lib.SwipeBackLayout.AbstractC0793b
    /* renamed from: d */
    public void mo9308d(int i, float f) {
    }
}
