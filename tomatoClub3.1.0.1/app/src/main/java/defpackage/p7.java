package defpackage;

import android.annotation.TargetApi;
import android.app.Application;
import android.content.Context;

/* renamed from: p7  reason: default package */
/* loaded from: classes.dex */
public class p7 extends o7 {
    private Application c;
    private int d;
    private Application.ActivityLifecycleCallbacks e;

    public p7(Context context, t7 t7Var) {
        super(context, t7Var);
        c8.a(p7.class);
        this.c = (Application) context.getApplicationContext();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ int b(p7 p7Var) {
        int i = p7Var.d;
        p7Var.d = i + 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ int c(p7 p7Var) {
        int i = p7Var.d;
        p7Var.d = i - 1;
        return i;
    }

    @Override // defpackage.o7
    @TargetApi(14)
    public void a() {
        this.d = 0;
        this.e = new q7(this);
        this.c.registerActivityLifecycleCallbacks(this.e);
    }

    @Override // defpackage.o7
    @TargetApi(14)
    public void b() {
        this.d = 0;
        Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = this.e;
        if (activityLifecycleCallbacks != null) {
            this.c.unregisterActivityLifecycleCallbacks(activityLifecycleCallbacks);
            this.e = null;
        }
    }
}
