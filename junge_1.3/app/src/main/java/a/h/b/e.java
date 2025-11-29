package a.h.b;

import android.util.Log;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class e implements Runnable {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f748b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f749c;

    public e(Object obj, Object obj2) {
        this.f748b = obj;
        this.f749c = obj2;
    }

    @Override // java.lang.Runnable
    public void run() {
        Boolean bool = Boolean.FALSE;
        try {
            Method method = f.f753d;
            if (method != null) {
                method.invoke(this.f748b, this.f749c, bool, "AppCompat recreation");
            } else {
                f.f754e.invoke(this.f748b, this.f749c, bool);
            }
        } catch (RuntimeException e2) {
            if (e2.getClass() == RuntimeException.class && e2.getMessage() != null && e2.getMessage().startsWith("Unable to stop")) {
                throw e2;
            }
        } catch (Throwable th) {
            Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th);
        }
    }
}
