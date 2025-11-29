package tencent.p147e0;

import android.util.Log;
import java.lang.reflect.Method;

/* compiled from: ActivityRecreator.java */
/* renamed from: tencent.e0.c */
/* loaded from: classes.dex */
public class RunnableC1682c implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Object f8128a;

    /* renamed from: b */
    public final /* synthetic */ Object f8129b;

    public RunnableC1682c(Object obj, Object obj2) {
        this.f8128a = obj;
        this.f8129b = obj2;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            Method method = ActivityRecreator.f8114d;
            if (method != null) {
                method.invoke(this.f8128a, this.f8129b, Boolean.FALSE, "AppCompat recreation");
            } else {
                ActivityRecreator.f8115e.invoke(this.f8128a, this.f8129b, Boolean.FALSE);
            }
        } catch (RuntimeException e) {
            if (e.getClass() == RuntimeException.class && e.getMessage() != null && e.getMessage().startsWith("Unable to stop")) {
                throw e;
            }
        } catch (Throwable th) {
            Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th);
        }
    }
}
